package com.bountyai.data.repository;

import com.bountyai.data.remote.ApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class ReconRepository_Factory implements Factory<ReconRepository> {
  private final Provider<ApiService> apiServiceProvider;

  public ReconRepository_Factory(Provider<ApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public ReconRepository get() {
    return newInstance(apiServiceProvider.get());
  }

  public static ReconRepository_Factory create(Provider<ApiService> apiServiceProvider) {
    return new ReconRepository_Factory(apiServiceProvider);
  }

  public static ReconRepository newInstance(ApiService apiService) {
    return new ReconRepository(apiService);
  }
}
