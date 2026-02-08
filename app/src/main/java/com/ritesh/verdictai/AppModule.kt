package com.ritesh.verdictai

import android.content.Context
import com.ritesh.verdictai.data.local.history.CaseDao
import com.ritesh.verdictai.data.local.history.CaseDatabase
import com.ritesh.verdictai.data.repository.CaseRepositoryImp
import com.ritesh.verdictai.repository.CaseRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideCaseDatabase(@ApplicationContext context: Context): CaseDatabase{
        return CaseDatabase.getDatabase(context)
    }

    @Provides
    @Singleton
    fun provideCaseDao(db: CaseDatabase): CaseDao{
        return db.caseDao()
    }

    @Provides
    @Singleton
    fun provideCaseRepository(dao: CaseDao): CaseRepository{
        return CaseRepositoryImp(dao)
    }
}