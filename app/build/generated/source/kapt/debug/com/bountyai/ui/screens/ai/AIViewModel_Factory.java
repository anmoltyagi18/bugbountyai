package com.bountyai.ui.screens.ai;

import com.bountyai.data.repository.ReportRepository;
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
public final class AIViewModel_Factory implements Factory<AIViewModel> {
  private final Provider<ReportRepository> repositoryProvider;

  public AIViewModel_Factory(Provider<ReportRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public AIViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static AIViewModel_Factory create(Provider<ReportRepository> repositoryProvider) {
    return new AIViewModel_Factory(repositoryProvider);
  }

  public static AIViewModel newInstance(ReportRepository repository) {
    return new AIViewModel(repository);
  }
}
