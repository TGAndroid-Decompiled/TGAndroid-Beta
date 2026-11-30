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
public final class x23 extends z23 {
    public final Context e;
    public q23 f;
    public Executor g;
    public CancellationSignal h;
    public final z13 i;

    public x23(Context context) {
        context.getClass();
        this.e = context;
        this.i = new z13(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    public final defpackage.yv4 d(defpackage.kna r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x23.d(kna):yv4");
    }

    public final q23 e() {
        q23 q23Var = this.f;
        if (q23Var != null) {
            return q23Var;
        }
        us5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        us5.e("executor");
        throw null;
    }

    public final void g(xv4 xv4Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var) {
        boolean z;
        xv4Var.getClass();
        q23Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = q23Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (m33.a(cancellationSignal)) {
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
        for (s23 s23Var : xv4Var.a) {
            if ((s23Var instanceof cw4) && !z2) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = b09.a;
                    fh0Var2 = new fh0(((cw4) s23Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = b09.a;
                    JSONObject jSONObject = new JSONObject(((cw4) s23Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() != 0) {
                        gh0Var2 = new gh0(true, vze.a(jSONObject), optString);
                    } else {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                }
                z2 = true;
            }
        }
        if (j > 241217000) {
            z = xv4Var.b;
        } else {
            z = false;
        }
        ebd a = hse.a(context);
        new eh0(false, null, null, true, null, null, false);
        ih0 ih0Var = new ih0(hh0Var, eh0Var, a.l, false, 0, gh0Var2, fh0Var2, z);
        lmb b = mmb.b();
        b.c = new j94[]{new j94("auth_api_credentials_begin_sign_in", 8L)};
        b.a = new r29(a, ih0Var);
        b.b = false;
        b.d = (char) 1553;
        a.e(0, b.a()).addOnSuccessListener(new qt2(new v23(cancellationSignal, this, (byte) 0), (byte) 8)).addOnFailureListener(new w72(this, cancellationSignal, (byte) 13));
    }
}
