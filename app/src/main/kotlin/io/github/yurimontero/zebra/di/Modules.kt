package io.github.yurimontero.zebra.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.github.yurimontero.zebra.scanner.ConfigurationManager
import io.github.yurimontero.zebra.scanner.QueryManager

@Module
@InstallIn(SingletonComponent::class)
object Modules {

    @Provides
    fun provideConfigurationManager() = ConfigurationManager()

    @Provides
    fun provideQueryManager() = QueryManager()

}
