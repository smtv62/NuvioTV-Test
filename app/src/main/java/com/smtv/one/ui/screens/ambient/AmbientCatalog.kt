package com.smtv.one.ui.screens.ambient

import com.smtv.one.domain.model.Addon
import com.smtv.one.domain.model.CatalogDescriptor
import com.smtv.one.domain.model.catalogRowLegacyKey

data class AmbientCatalog(
    val key: String,
    val title: String,
    val source: String,
    val addon: Addon,
    val catalog: CatalogDescriptor
)

internal fun List<Addon>.ambientCatalogs(): List<AmbientCatalog> = flatMap { addon ->
    addon.catalogs
        .filterNot { catalog -> catalog.extra.any { it.isRequired } }
        .map { catalog ->
            AmbientCatalog(
                key = catalogRowLegacyKey(addon.id, catalog.apiType, catalog.id),
                title = catalog.name,
                source = addon.displayName,
                addon = addon,
                catalog = catalog
            )
        }
}
