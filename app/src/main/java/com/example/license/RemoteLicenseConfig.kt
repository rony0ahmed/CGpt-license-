package com.example.license

/** Configure with the deployed Google Apps Script Web App URL and matching app secret. */
object RemoteLicenseConfig {
  const val SHEET_WEB_APP_URL = "https://script.google.com/macros/s/AKfycbwtZJsbz655veFrgWQy7RVrFgsqptg7bbMue02J5Rzm1hySUvus4_SusZJ0g8eiM0z38w/exec"
  const val APP_SECRET = "app-8521790f0d84f256df6f0975"
  @Volatile private var remoteUpdateRequired: Boolean = false
  fun resolveKeyEndpoint(): String = SHEET_WEB_APP_URL
  fun resolveUpdateManifestEndpoint(): String = SHEET_WEB_APP_URL
  fun isUpdateBlocked(): Boolean = remoteUpdateRequired
  fun setUpdateBlocked(blocked: Boolean) { remoteUpdateRequired = blocked }
}
