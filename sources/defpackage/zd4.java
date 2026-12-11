package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Arrays;
public final class zd4 extends k55 implements gd9 {
    public static final zo l = new zo("Fido.FIDO2_API", new cx5((byte) 22), new Object());
    public static final zo m = new zo("IdentityCredentials.API", new cx5((byte) 0), new Object());
    public static final zo n = new zo("ClientNotification.API", new cx5((byte) 5), new Object());
    public static final zo o = new zo("ClientTelemetry.API", new cx5((byte) 6), new Object());
    public static final zo p = new zo("ModuleInstall.API", new cx5((byte) 4), new Object());
    public static final zo q = new zo("SmsRetriever.API", new cx5((byte) 11), new Object());
    public static final zo r = new zo("LocationServices.API", new cx5((byte) 14), new Object());
    public static final zo s = new zo("RecaptchaBase.API", new cx5((byte) 19), new Object());
    public static final zo t = new zo("CloudMessaging.API", new cx5((byte) 17), new Object());
    public static final zo u = new zo("CastApi.API", new cx5((byte) 20), new Object());
    public static byte v = 1;

    public zd4(Context context, j55 j55Var) {
        super(context, l5d.a, k5d.a, j55Var);
    }

    public final Task f(f18... f18VarArr) {
        boolean z;
        if (f18VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        f5f.a("Please provide at least one OptionalModuleApi.", z);
        for (f18 f18Var : f18VarArr) {
            f5f.i(f18Var, "Requested API must not be null.");
        }
        ep b = ep.b(Arrays.asList(f18VarArr), false);
        if (b.a.isEmpty()) {
            return Tasks.forResult(new km7(0, true));
        }
        esb b2 = fsb.b();
        b2.c = new hb4[]{srd.a};
        b2.d = (char) 27301;
        b2.b = false;
        b2.a = new qec(this, b, false, (byte) 9);
        return e(0, b2.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        esb b = fsb.b();
        b.c = new hb4[]{hsd.a};
        b.a = new ykd(getCredentialRequest, (byte) 8);
        b.d = (char) 32701;
        Task e = e(0, b.a());
        e.getClass();
        return e;
    }

    public final Intent h() {
        int l2 = l();
        int i = l2 - 1;
        if (l2 != 0) {
            wo woVar = this.e;
            Context context = this.a;
            if (i != 2) {
                if (i != 3) {
                    whd.a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a = whd.a(context, (GoogleSignInOptions) woVar);
                    a.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a;
                }
                return whd.a(context, (GoogleSignInOptions) woVar);
            }
            whd.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a2 = whd.a(context, (GoogleSignInOptions) woVar);
            a2.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a2;
        }
        throw null;
    }

    public final Task i(rsb rsbVar) {
        esb b = fsb.b();
        b.c = new hb4[]{rrd.a};
        b.b = false;
        b.a = new q79(rsbVar, (byte) 26);
        return e(2, b.a());
    }

    public final void j(LocationRequest locationRequest, u55 u55Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            f5f.i(looper, "invalid null looper");
        }
        sd6 R = av4.R(looper, u55Var, u55.class.getSimpleName());
        ny nyVar = new ny(this, R);
        qec qecVar = new qec(nyVar, locationRequest, false, (byte) 12);
        ?? obj = new Object();
        obj.e = true;
        obj.a = qecVar;
        obj.b = nyVar;
        obj.c = R;
        obj.f = (short) 2436;
        b(obj.a());
    }

    public final Task k() {
        boolean z;
        BasePendingResult basePendingResult;
        if (l() == 3) {
            z = true;
        } else {
            z = false;
        }
        whd.a.a("Signing out", new Object[0]);
        whd.b(this.a);
        mfd mfdVar = this.i;
        if (z) {
            BasePendingResult kabVar = new kab(mfdVar, (byte) 0);
            kabVar.a(Status.e);
            basePendingResult = kabVar;
        } else {
            uhd uhdVar = new uhd(mfdVar, (byte) 0);
            mfdVar.b.d(1, uhdVar);
            basePendingResult = uhdVar;
        }
        return spd.a(basePendingResult, new rrf((byte) 29));
    }

    public final synchronized int l() {
        byte b;
        b = v;
        if (b == 1) {
            Context context = this.a;
            l55 l55Var = l55.e;
            int c = l55Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                v = (byte) 4;
            } else if (l55Var.a(c, context, null) == null && fv3.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
                b = 3;
                v = (byte) 3;
            } else {
                b = 2;
                v = (byte) 2;
            }
        }
        return b;
    }

    public final Task m(String[] strArr) {
        esb b = fsb.b();
        b.a = new ykd(this, strArr);
        b.c = new hb4[]{csd.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}
