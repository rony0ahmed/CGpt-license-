package com.example.license

/** Configure with the deployed Google Apps Script Web App URL and matching app secret. */
object RemoteLicenseConfig {
  const val SHEET_WEB_APP_URL = "PASTE_GOOGLE_APPS_SCRIPT_WEB_APP_URL_HERE"
  const val APP_SECRET = "CHANGE_ME_APP_SECRET"
  @Volatile private var remoteUpdateRequired: Boolean = false
  fun resolveKeyEndpoint(): String = SHEET_WEB_APP_URL
  fun resolveUpdateManifestEndpoint(): String = SHEET_WEB_APP_URL
  fun isUpdateBlocked(): Boolean = remoteUpdateRequired
  fun setUpdateBlocked(blocked: Boolean) { remoteUpdateRequired = blocked }
}
