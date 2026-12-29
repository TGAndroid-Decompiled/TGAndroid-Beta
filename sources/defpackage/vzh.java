package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;
public abstract class vzh {
    public static void a(int i, int i2, Intent intent, Executor executor, d43 d43Var, CancellationSignal cancellationSignal) {
        u05 u05Var;
        String string;
        Bundle bundle;
        boolean z = n43.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        int i3 = n43.d;
        if (i2 != -1) {
            r05 q05Var = new q05(ijh.a(i2), (byte) 2);
            if (i2 == 0) {
                q05Var = new o05("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!b53.a(cancellationSignal)) {
                executor.execute(new x43(d43Var, q05Var, (byte) 2));
            }
        } else if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!b53.a(cancellationSignal)) {
                executor.execute(new g33(d43Var, (byte) 10));
            }
        } else {
            int i4 = Build.VERSION.SDK_INT;
            r05 r05Var = null;
            if (i4 >= 34) {
                u05Var = u4.g(intent);
            } else {
                Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) {
                    u05Var = null;
                } else {
                    u05Var = new u05(hjh.a(string, bundle));
                }
            }
            if (u05Var != null) {
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!b53.a(cancellationSignal)) {
                    executor.execute(new n99(d43Var, u05Var, (byte) 29));
                    return;
                }
                return;
            }
            if (i4 >= 34) {
                r05Var = u4.f(intent);
            } else {
                int i5 = r05.a;
                Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                if (bundleExtra2 != null) {
                    String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                    if (string2 != null) {
                        r05Var = chh.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    } else {
                        ej6.j("Bundle was missing exception type.");
                        return;
                    }
                }
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (b53.a(cancellationSignal)) {
                return;
            }
            executor.execute(new x43(d43Var, r05Var, (byte) 1));
        }
    }
}
