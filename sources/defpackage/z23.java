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
public final class z23 extends b33 {
    public final Context e;
    public s23 f;
    public Executor g;
    public CancellationSignal h;
    public final a23 i;

    public z23(Context context) {
        context.getClass();
        this.e = context;
        this.i = new a23(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    public final defpackage.tw4 d(defpackage.roa r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z23.d(roa):tw4");
    }

    public final s23 e() {
        s23 s23Var = this.f;
        if (s23Var != null) {
            return s23Var;
        }
        xt5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        xt5.e("executor");
        throw null;
    }

    public final void g(sw4 sw4Var, CancellationSignal cancellationSignal, Executor executor, s23 s23Var) {
        boolean z;
        sw4Var.getClass();
        s23Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = s23Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (o33.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        hh0 hh0Var = new hh0(false);
        eh0 eh0Var = new eh0(false, null, null, true, null, null, false);
        gh0 gh0Var = new gh0(false, null, null);
        fh0 fh0Var = new fh0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        gh0 gh0Var2 = gh0Var;
        fh0 fh0Var2 = fh0Var;
        boolean z2 = false;
        for (u23 u23Var : sw4Var.a) {
            if ((u23Var instanceof xw4) && !z2) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = k19.a;
                    fh0Var2 = new fh0(((xw4) u23Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = k19.a;
                    JSONObject jSONObject = new JSONObject(((xw4) u23Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() != 0) {
                        gh0Var2 = new gh0(true, p1f.a(jSONObject), optString);
                    } else {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                }
                z2 = true;
            }
        }
        if (j > 241217000) {
            z = sw4Var.b;
        } else {
            z = false;
        }
        xcd a = iue.a(context);
        new eh0(false, null, null, true, null, null, false);
        ih0 ih0Var = new ih0(hh0Var, eh0Var, a.l, false, 0, gh0Var2, fh0Var2, z);
        tnb b = unb.b();
        b.c = new l94[]{new l94("auth_api_credentials_begin_sign_in", 8L)};
        b.a = new eb9(a, ih0Var);
        b.b = false;
        b.d = (char) 1553;
        a.e(0, b.a()).addOnSuccessListener(new hu2(new x23(cancellationSignal, this, (byte) 0), (byte) 7)).addOnFailureListener(new x72(this, cancellationSignal, (byte) 13));
    }
}
