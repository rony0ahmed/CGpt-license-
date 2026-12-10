# Google Sheets License Setup

1. Create a Google Sheet and open Extensions → Apps Script.
2. Paste the project's `Code.gs`. Set `ADMIN_SECRET` and `APP_SECRET` to long, unique values.
3. Deploy → New deployment → Web app; Execute as: Me; Who has access: Anyone.
4. Copy the deployed `/exec` URL.
5. In `app/src/main/java/com/example/license/RemoteLicenseConfig.kt`, set `SHEET_WEB_APP_URL` to that URL and `APP_SECRET` to the exact same secret as Code.gs.
6. Build and install the Android app. Use the Sheet's `Licenses` tab to manage keys.

## Sheet columns
`keyCode, plan, durationDays, status, maxDevices, boundDeviceIds, ownerUid, ownerEmail, createdByUid, expiresAtEpochMs, note, createdAt, updatedAt`

Create licenses using the Apps Script POST API or manually enter rows. `status` values: `unused`, `active`, `revoked`.

## API
- GET `?action=status&keyCode=KEY&appSecret=SECRET`
- POST JSON `{action:'activate',appSecret,keyCode,deviceId,uid,email,expiresAtEpochMs}`
- Admin POST actions: `create`, `revoke`, `delete`; admin GET `?action=list&adminSecret=SECRET`.

Important: Do not put the admin secret in the Android app. Only the app secret is included in the client.
