package com.danishbears.bulgariantrainer.data

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

/** Preserve all existing rows and IDs; context content is empty until explicit import. */
internal val MIGRATION_11_12=object:Migration(11,12) {
    override fun migrate(db:SupportSQLiteDatabase) {
        db.execSQL("CREATE TABLE IF NOT EXISTS aorist_context_catalogs (datasetId TEXT NOT NULL PRIMARY KEY,document TEXT NOT NULL,version INTEGER NOT NULL)")
        db.execSQL("CREATE TABLE IF NOT EXISTS aorist_context_receipts (requestId TEXT NOT NULL PRIMARY KEY,fileHash TEXT NOT NULL,summary TEXT NOT NULL)")
        db.execSQL("ALTER TABLE aorist_questions ADD COLUMN contextKey TEXT")
        db.execSQL("ALTER TABLE aorist_questions ADD COLUMN contextSnapshot TEXT")
        db.execSQL("DROP INDEX index_aorist_questions_sessionId_formId")
        db.execSQL("CREATE UNIQUE INDEX index_aorist_questions_sessionId_formId_contextKey ON aorist_questions(sessionId,formId,contextKey)")
        db.execSQL("CREATE UNIQUE INDEX index_aorist_questions_sessionId_contextKey ON aorist_questions(sessionId,contextKey)")
    }
}
