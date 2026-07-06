package com.bountyai.ui.screens.programs;

import com.bountyai.data.repository.ProgramRepository;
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
public final class ProgramsViewModel_Factory implements Factory<ProgramsViewModel> {
  private final Provider<ProgramRepository> repositoryProvider;

  public ProgramsViewModel_Factory(Provider<ProgramRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ProgramsViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static ProgramsViewModel_Factory create(Provider<ProgramRepository> repositoryProvider) {
    return new ProgramsViewModel_Factory(repositoryProvider);
  }

  public static ProgramsViewModel newInstance(ProgramRepository repository) {
    return new ProgramsViewModel(repository);
  }
}
