package com.bountyai.domain.usecase;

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
public final class GetProgramsUseCase_Factory implements Factory<GetProgramsUseCase> {
  private final Provider<ProgramRepository> repositoryProvider;

  public GetProgramsUseCase_Factory(Provider<ProgramRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetProgramsUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetProgramsUseCase_Factory create(Provider<ProgramRepository> repositoryProvider) {
    return new GetProgramsUseCase_Factory(repositoryProvider);
  }

  public static GetProgramsUseCase newInstance(ProgramRepository repository) {
    return new GetProgramsUseCase(repository);
  }
}
