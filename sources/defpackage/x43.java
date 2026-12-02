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
public final class x43 implements i43 {
    public final CredentialManager a;

    public x43(Context context) {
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
    public final void onCreateCredential(Context context, y23 y23Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var) {
        context.getClass();
        if9 if9Var = (if9) e43Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            if9Var.a(new r23("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        w43 w43Var = new w43(if9Var, (q33) y23Var, this);
        credentialManager.getClass();
        Bundle bundle = y23Var.a;
        w23 w23Var = y23Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", w23Var.b);
        String str = w23Var.c;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, 2131230868));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, y23Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, w43Var);
    }

    @Override
    public final void onGetCredential(Context context, jy4 jy4Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            e43Var.a(new gy4("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        w43 w43Var = new w43(e43Var, this);
        credentialManager.getClass();
        Bundle l = wt2.l("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        l.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", jy4Var.b);
        l.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(l);
        for (h43 h43Var : jy4Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(h43Var.a, h43Var.b, h43Var.c).setIsSystemProviderRequired(false).setAllowedProviders(h43Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, w43Var);
    }
}
