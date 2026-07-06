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
public final class ProgramRepository_Factory implements Factory<ProgramRepository> {
  private final Provider<ApiService> apiServiceProvider;

  public ProgramRepository_Factory(Provider<ApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public ProgramRepository get() {
    return newInstance(apiServiceProvider.get());
  }

  public static ProgramRepository_Factory create(Provider<ApiService> apiServiceProvider) {
    return new ProgramRepository_Factory(apiServiceProvider);
  }

  public static ProgramRepository newInstance(ApiService apiService) {
    return new ProgramRepository(apiService);
  }
}
