package com.aici.learning

import android.app.Activity
import android.accounts.AccountManager
import com.google.android.gms.auth.api.identity.RevokeAccessRequest
import android.accounts.Account
import com.google.android.gms.auth.api.identity.AuthorizationRequest
import com.google.android.gms.auth.api.identity.AuthorizationResult
import com.google.android.gms.auth.api.identity.Identity
import com.google.android.gms.common.api.Scope

object YouTubeAuthManager {

    private const val YOUTUBE_SCOPE =
        "https://www.googleapis.com/auth/youtube.force-ssl"

    const val REQUEST_CODE = 9001

    fun getAuthorizationRequest(
        selectAccount: Boolean = false
    ): AuthorizationRequest {


        return AuthorizationRequest.Builder()
            .setRequestedScopes(
                listOf(
                    Scope(YOUTUBE_SCOPE)
                )
            )
            .apply {
                if (selectAccount) {
                    setPrompt(2)
                }
            }
            .build()

    }

    fun getAuthorizationClient(activity: Activity) =
        Identity.getAuthorizationClient(activity)


    fun getGoogleAccounts(activity: Activity): Array<Account> =
        AccountManager.get(activity).getAccountsByType("com.google")



    fun revokeYouTubeAccess(
        activity: Activity,
        account: Account
    ) = getAuthorizationClient(activity).revokeAccess(
        RevokeAccessRequest.builder()
            .setScopes(listOf(Scope(YOUTUBE_SCOPE)))
            .setAccount(account)
            .build()
    )



    fun getAccessTokenFromResult(
        activity: Activity,
        data: android.content.Intent?
    ): String? {

        if (data == null) {
            return null
        }

        val result: AuthorizationResult =
            getAuthorizationClient(activity)
                .getAuthorizationResultFromIntent(data)


        return result.accessToken
    }
}