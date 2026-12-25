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
public final class y73 implements k73 {
    public final CredentialManager a;

    public y73(Context context) {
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
    public final void onCreateCredential(Context context, z53 z53Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var) {
        context.getClass();
        m3a m3aVar = (m3a) g73Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            m3aVar.b(new s53("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        x73 x73Var = new x73(m3aVar, (r63) z53Var, this);
        credentialManager.getClass();
        Bundle bundle = z53Var.a;
        x53 x53Var = z53Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", x53Var.b);
        String str = x53Var.c;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, 2131230868));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, z53Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, x73Var);
    }

    @Override
    public final void onGetCredential(Context context, w45 w45Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            g73Var.b(new t45("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        x73 x73Var = new x73(g73Var, this);
        credentialManager.getClass();
        Bundle m = yw2.m("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        m.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", w45Var.b);
        m.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(m);
        for (j73 j73Var : w45Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(j73Var.a, j73Var.b, j73Var.c).setIsSystemProviderRequired(false).setAllowedProviders(j73Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, x73Var);
    }
}
