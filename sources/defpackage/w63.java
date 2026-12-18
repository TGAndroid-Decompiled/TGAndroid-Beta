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
public final class w63 implements i63 {
    public final CredentialManager a;

    public w63(Context context) {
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
    public final void onCreateCredential(Context context, y43 y43Var, CancellationSignal cancellationSignal, Executor executor, e63 e63Var) {
        context.getClass();
        y2a y2aVar = (y2a) e63Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            y2aVar.b(new s43("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        v63 v63Var = new v63(y2aVar, (q53) y43Var, this);
        credentialManager.getClass();
        Bundle bundle = y43Var.a;
        j5 j5Var = y43Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", j5Var.a);
        String str = j5Var.b;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, 2131230868));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, y43Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, v63Var);
    }

    @Override
    public final void onGetCredential(Context context, u35 u35Var, CancellationSignal cancellationSignal, Executor executor, e63 e63Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            e63Var.b(new r35("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        v63 v63Var = new v63(e63Var, this);
        credentialManager.getClass();
        Bundle m = xv2.m("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        m.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", u35Var.b);
        m.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(m);
        for (h63 h63Var : u35Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(h63Var.a, h63Var.b, h63Var.c).setIsSystemProviderRequired(false).setAllowedProviders(h63Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, v63Var);
    }
}
