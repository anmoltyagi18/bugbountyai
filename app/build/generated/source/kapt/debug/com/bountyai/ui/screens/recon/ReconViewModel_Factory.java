package com.bountyai.ui.screens.recon;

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
public final class ReconViewModel_Factory implements Factory<ReconViewModel> {
  private final Provider<ReconRepository> repositoryProvider;

  public ReconViewModel_Factory(Provider<ReconRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ReconViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static ReconViewModel_Factory create(Provider<ReconRepository> repositoryProvider) {
    return new ReconViewModel_Factory(repositoryProvider);
  }

  public static ReconViewModel newInstance(ReconRepository repository) {
    return new ReconViewModel(repository);
  }
}
