package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;
public final class w43 extends y43 {
    public final Context e;
    public p43 f;
    public Executor g;
    public CancellationSignal h;
    public final y33 i;

    public w43(Context context) {
        context.getClass();
        this.e = context;
        this.i = new y33(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    public final defpackage.dz4 d(defpackage.eta r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w43.d(eta):dz4");
    }

    public final p43 e() {
        p43 p43Var = this.f;
        if (p43Var != null) {
            return p43Var;
        }
        hx5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        hx5.e("executor");
        throw null;
    }

    public final void g(cz4 cz4Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var) {
        boolean z;
        cz4Var.getClass();
        p43Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = p43Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (m53.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        pi0 pi0Var = new pi0(false);
        mi0 mi0Var = new mi0(false, null, null, true, null, null, false);
        oi0 oi0Var = new oi0(false, null, null);
        ni0 ni0Var = new ni0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        oi0 oi0Var2 = oi0Var;
        ni0 ni0Var2 = ni0Var;
        boolean z2 = false;
        for (r43 r43Var : cz4Var.a) {
            if ((r43Var instanceof hz4) && !z2) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = f69.a;
                    ni0Var2 = new ni0(((hz4) r43Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = f69.a;
                    JSONObject jSONObject = new JSONObject(((hz4) r43Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() != 0) {
                        oi0Var2 = new oi0(true, k6f.a(jSONObject), optString);
                    } else {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                }
                z2 = true;
            }
        }
        if (j > 241217000) {
            z = cz4Var.b;
        } else {
            z = false;
        }
        nhd a = zye.a(context);
        new mi0(false, null, null, true, null, null, false);
        qi0 qi0Var = new qi0(pi0Var, mi0Var, a.l, false, 0, oi0Var2, ni0Var2, z);
        isb b = jsb.b();
        b.c = new ib4[]{new ib4("auth_api_credentials_begin_sign_in", 8L)};
        b.a = new ehd(a, qi0Var);
        b.b = false;
        b.d = (char) 1553;
        a.e(0, b.a()).addOnSuccessListener(new nv2(new u43(cancellationSignal, this, (byte) 0), (byte) 8)).addOnFailureListener(new n92(this, cancellationSignal, (byte) 13));
    }
}
