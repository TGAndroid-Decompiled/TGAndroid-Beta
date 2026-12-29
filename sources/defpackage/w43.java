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
public final class w43 implements h43 {
    public final CredentialManager a;

    public w43(Context context) {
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
    public final void onCreateCredential(Context context, y23 y23Var, CancellationSignal cancellationSignal, Executor executor, d43 d43Var) {
        context.getClass();
        sw9 sw9Var = (sw9) d43Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            sw9Var.r(new s23("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        v43 v43Var = new v43(sw9Var, (p33) y23Var, this);
        credentialManager.getClass();
        Bundle bundle = y23Var.a;
        i5 i5Var = y23Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", i5Var.b);
        String str = i5Var.c;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, 2131230868));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, y23Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, v43Var);
    }

    @Override
    public final void onGetCredential(Context context, t05 t05Var, CancellationSignal cancellationSignal, Executor executor, d43 d43Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            d43Var.r(new q05("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        v43 v43Var = new v43(d43Var, this);
        credentialManager.getClass();
        Bundle m = eu2.m("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        m.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", t05Var.b);
        m.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(m);
        for (g43 g43Var : t05Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(g43Var.a, g43Var.b, g43Var.c).setIsSystemProviderRequired(false).setAllowedProviders(g43Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, v43Var);
    }
}
