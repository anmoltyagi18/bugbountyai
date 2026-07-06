package com.bountyai.domain.usecase;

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
public final class GenerateReportUseCase_Factory implements Factory<GenerateReportUseCase> {
  private final Provider<ReportRepository> repositoryProvider;

  public GenerateReportUseCase_Factory(Provider<ReportRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GenerateReportUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GenerateReportUseCase_Factory create(
      Provider<ReportRepository> repositoryProvider) {
    return new GenerateReportUseCase_Factory(repositoryProvider);
  }

  public static GenerateReportUseCase newInstance(ReportRepository repository) {
    return new GenerateReportUseCase(repository);
  }
}
