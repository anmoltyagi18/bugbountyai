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
public final class ReportRepository_Factory implements Factory<ReportRepository> {
  private final Provider<ApiService> apiServiceProvider;

  public ReportRepository_Factory(Provider<ApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public ReportRepository get() {
    return newInstance(apiServiceProvider.get());
  }

  public static ReportRepository_Factory create(Provider<ApiService> apiServiceProvider) {
    return new ReportRepository_Factory(apiServiceProvider);
  }

  public static ReportRepository newInstance(ApiService apiService) {
    return new ReportRepository(apiService);
  }
}
