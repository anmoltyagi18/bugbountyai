package com.bountyai.domain.usecase;

import com.bountyai.data.repository.ReconRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class StartReconUseCase_Factory implements Factory<StartReconUseCase> {
  private final Provider<ReconRepository> repositoryProvider;

  public StartReconUseCase_Factory(Provider<ReconRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public StartReconUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static StartReconUseCase_Factory create(Provider<ReconRepository> repositoryProvider) {
    return new StartReconUseCase_Factory(repositoryProvider);
  }

  public static StartReconUseCase newInstance(ReconRepository repository) {
    return new StartReconUseCase(repository);
  }
}
