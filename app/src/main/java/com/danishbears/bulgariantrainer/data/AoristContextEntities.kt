package com.danishbears.bulgariantrainer.data

import androidx.room.*

@Entity(tableName="aorist_context_catalogs")
internal data class AoristContextCatalogEntity(@PrimaryKey val datasetId:String,val document:String,val version:Long=0)
@Entity(tableName="aorist_context_receipts")
internal data class AoristContextReceiptEntity(@PrimaryKey val requestId:String,val fileHash:String,val summary:String)
@Dao internal interface AoristContextDao {
    @Query("SELECT * FROM aorist_context_catalogs ORDER BY datasetId") suspend fun catalogs():List<AoristContextCatalogEntity>
    @Query("SELECT * FROM aorist_context_catalogs WHERE datasetId=:id") suspend fun catalog(id:String):AoristContextCatalogEntity?
    @Upsert suspend fun save(value:AoristContextCatalogEntity)
    @Query("SELECT * FROM aorist_context_receipts WHERE requestId=:id") suspend fun receipt(id:String):AoristContextReceiptEntity?
    @Query("SELECT * FROM aorist_context_receipts") suspend fun receipts():List<AoristContextReceiptEntity>
    @Insert suspend fun insertReceipt(value:AoristContextReceiptEntity)
}
