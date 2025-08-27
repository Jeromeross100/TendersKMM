package di

import network.HttpClientFactory
import org.koin.core.module.Module
import org.koin.dsl.module
import tenders.api.TendersApi
import tenders.data.TendersRepository
import tenders.api.TendersApiImpl

val sharedModule: Module = module {
    single { HttpClientFactory().create() }
    single<TendersApi> { TendersApiImpl(get()) }
    single { TendersRepository(get()) }
}
