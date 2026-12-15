package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;
public abstract class z8f {
    public static void a(int i, int i2, Intent intent, Executor executor, a53 a53Var, CancellationSignal cancellationSignal) {
        rz4 rz4Var;
        String string;
        Bundle bundle;
        boolean z = k53.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        f53 f53Var = k53.a;
        if (i2 != -1) {
            oz4 nz4Var = new nz4(bre.a(i2), (byte) 2);
            if (i2 == 0) {
                nz4Var = new lz4("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!y53.a(cancellationSignal)) {
                executor.execute(new u53(a53Var, nz4Var, (byte) 2));
            }
        } else if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!y53.a(cancellationSignal)) {
                executor.execute(new d43(a53Var, (byte) 10));
            }
        } else {
            int i3 = Build.VERSION.SDK_INT;
            oz4 oz4Var = null;
            if (i3 >= 34) {
                rz4Var = u4.d(intent);
            } else {
                Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) {
                    rz4Var = null;
                } else {
                    rz4Var = new rz4(xqe.a(string, bundle));
                }
            }
            if (rz4Var != null) {
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!y53.a(cancellationSignal)) {
                    executor.execute(new dk9(a53Var, rz4Var, (byte) 12));
                    return;
                }
                return;
            }
            if (i3 >= 34) {
                oz4Var = u4.c(intent);
            } else {
                int i4 = oz4.a;
                Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                if (bundleExtra2 != null) {
                    String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                    if (string2 != null) {
                        oz4Var = soe.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    } else {
                        gi6.j("Bundle was missing exception type.");
                        return;
                    }
                }
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (y53.a(cancellationSignal)) {
                return;
            }
            executor.execute(new u53(a53Var, oz4Var, (byte) 1));
        }
    }
}
