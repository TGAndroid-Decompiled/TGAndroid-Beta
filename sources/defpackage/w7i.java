package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;
public abstract class w7i {
    public static void a(int i, int i2, Intent intent, Executor executor, p23 p23Var, CancellationSignal cancellationSignal) {
        ey4 ey4Var;
        String string;
        Bundle bundle;
        boolean z = y23.c;
        if (i != z) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        int i3 = y23.d;
        if (i2 != -1) {
            by4 ay4Var = new ay4(orh.a(i2), (byte) 2);
            if (i2 == 0) {
                ay4Var = new yx4("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!m33.a(cancellationSignal)) {
                executor.execute(new i33(p23Var, ay4Var, (byte) 2));
            }
        } else if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (!m33.a(cancellationSignal)) {
                executor.execute(new s13(p23Var, (byte) 10));
            }
        } else {
            int i4 = Build.VERSION.SDK_INT;
            by4 by4Var = null;
            if (i4 >= 34) {
                ey4Var = w4.g(intent);
            } else {
                Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) {
                    ey4Var = null;
                } else {
                    ey4Var = new ey4(nrh.a(string, bundle));
                }
            }
            if (ey4Var != null) {
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m33.a(cancellationSignal)) {
                    executor.execute(new e49(p23Var, ey4Var, (byte) 29));
                    return;
                }
                return;
            }
            if (i4 >= 34) {
                by4Var = w4.f(intent);
            } else {
                int i5 = by4.a;
                Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                if (bundleExtra2 != null) {
                    String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                    if (string2 != null) {
                        by4Var = jqh.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    } else {
                        qf6.j("Bundle was missing exception type.");
                        return;
                    }
                }
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (m33.a(cancellationSignal)) {
                return;
            }
            executor.execute(new i33(p23Var, by4Var, (byte) 1));
        }
    }
}
