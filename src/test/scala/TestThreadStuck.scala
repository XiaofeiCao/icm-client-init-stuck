package com.azure.xiaofei

import com.azure.core.credential.TokenRequestContext
import com.azure.core.management.AzureEnvironment
import com.azure.core.management.profile.AzureProfile
import com.azure.identity.{AzureCliCredentialBuilder, DefaultAzureCredentialBuilder}
import com.azure.resourcemanager.AzureResourceManager
import com.azure.resourcemanager.resources.fluentcore.utils.HttpPipelineProvider
import org.scalatest.funsuite.AnyFunSuite

import java.util.concurrent.{ExecutorService, Executors}
import scala.concurrent.duration.Duration
import scala.concurrent.{Await, ExecutionContext, Future}

class TestThreadStuck extends AnyFunSuite {
  test("Reproduce thread stuck issue"):

    val underlying: ExecutorService = Executors.newFixedThreadPool(1000)

    implicit val ec: ExecutionContext = ExecutionContext.fromExecutorService(underlying)

    val tenantId = sys.env("AZURE_TENANT_ID")
    val subscriptionId = sys.env("AZURE_SUBSCRIPTION_ID")
    val tc = new AzureCliCredentialBuilder().build()
    val environment = AzureEnvironment.AZURE
    tc.getTokenSync(new TokenRequestContext().addScopes("https://management.azure.com/.default").setTenantId(tenantId))

    val clientCreationFutures = (1 to 1000).map { _ =>
      Future {

        val profile = new AzureProfile(tenantId, subscriptionId, environment)

        AzureResourceManager.authenticate(HttpPipelineProvider.buildHttpPipeline(tc, profile), profile)
          .withSubscription(subscriptionId)
      }
    }
    val futSeq = Future.sequence(clientCreationFutures)
    val allClients = Await.result(futSeq, Duration.Inf)
}
