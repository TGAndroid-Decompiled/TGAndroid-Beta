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
public final class w23 extends y23 {
    public final Context e;
    public p23 f;
    public Executor g;
    public CancellationSignal h;
    public final y13 i;

    public w23(Context context) {
        context.getClass();
        this.e = context;
        this.i = new y13(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    public final defpackage.ey4 d(defpackage.qna r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w23.d(qna):ey4");
    }

    public final p23 e() {
        p23 p23Var = this.f;
        if (p23Var != null) {
            return p23Var;
        }
        lv5.f("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        lv5.f("executor");
        throw null;
    }

    public final void g(dy4 dy4Var, CancellationSignal cancellationSignal, Executor executor, p23 p23Var) {
        boolean z;
        dy4Var.getClass();
        p23Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = p23Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (m33.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        aj0 aj0Var = new aj0(false);
        xi0 xi0Var = new xi0(false, null, null, true, null, null, false);
        zi0 zi0Var = new zi0(false, null, null);
        yi0 yi0Var = new yi0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        zi0 zi0Var2 = zi0Var;
        yi0 yi0Var2 = yi0Var;
        boolean z2 = false;
        for (r23 r23Var : dy4Var.a) {
            if ((r23Var instanceof iy4) && !z2) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = t29.a;
                    yi0Var2 = new yi0(((iy4) r23Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = t29.a;
                    JSONObject jSONObject = new JSONObject(((iy4) r23Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() != 0) {
                        zi0Var2 = new zi0(true, n7i.a(jSONObject), optString);
                    } else {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                }
                z2 = true;
            }
        }
        if (j > 241217000) {
            z = dy4Var.b;
        } else {
            z = false;
        }
        lhg a = t0i.a(context);
        new xi0(false, null, null, true, null, null, false);
        bj0 bj0Var = new bj0(aj0Var, xi0Var, a.l, false, 0, zi0Var2, yi0Var2, z);
        wqe b = xqe.b();
        b.c = new sa4[]{new sa4("auth_api_credentials_begin_sign_in", 8L)};
        b.a = new w6b(a, bj0Var);
        b.b = false;
        b.d = (char) 1553;
        a.e(0, b.a()).addOnSuccessListener(new mm2(new u23(cancellationSignal, this, (byte) 0), (byte) 9)).addOnFailureListener(new y72(this, cancellationSignal, (byte) 13));
    }
}
