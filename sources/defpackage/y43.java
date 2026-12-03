package defpackage;

import android.content.Context;
import android.credentials.CreateCredentialRequest;
import android.credentials.CredentialManager;
import android.credentials.CredentialOption;
import android.credentials.GetCredentialRequest;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.util.concurrent.Executor;
public final class y43 implements j43 {
    public final CredentialManager a;

    public y43(Context context) {
        context.getClass();
        this.a = (CredentialManager) context.getSystemService("credential");
    }

    @Override
    public final boolean isAvailableOnDevice() {
        if (Build.VERSION.SDK_INT >= 34 && this.a != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void onCreateCredential(Context context, z23 z23Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var) {
        context.getClass();
        if9 if9Var = (if9) f43Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            if9Var.a(new s23("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        x43 x43Var = new x43(if9Var, (r33) z23Var, this);
        credentialManager.getClass();
        Bundle bundle = z23Var.a;
        x23 x23Var = z23Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", x23Var.b);
        String str = x23Var.c;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, 2131230868));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, z23Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, x43Var);
    }

    @Override
    public final void onGetCredential(Context context, ky4 ky4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            f43Var.a(new hy4("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        x43 x43Var = new x43(f43Var, this);
        credentialManager.getClass();
        Bundle k = zt2.k("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        k.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", ky4Var.b);
        k.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(k);
        for (i43 i43Var : ky4Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(i43Var.a, i43Var.b, i43Var.c).setIsSystemProviderRequired(false).setAllowedProviders(i43Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, x43Var);
    }
}
