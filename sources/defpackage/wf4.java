package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class wf4 {
    public static wf4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public wf4(Context context) {
        this.d = context;
    }

    public static wf4 c() {
        wf4 wf4Var = e;
        if (wf4Var == null) {
            ?? obj = new Object();
            e = obj;
            return obj;
        }
        return wf4Var;
    }

    public final xf4 a() {
        boolean z;
        ?? obj = new Object();
        boolean z2 = this.c;
        obj.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        obj.b = z3 ? 1 : 0;
        boolean z4 = false;
        obj.c = 0;
        obj.d = false;
        obj.e = this.b;
        obj.f = -1.0f;
        if (!z2 && z3) {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        } else {
            z = true;
        }
        if (obj.b == 2 && obj.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new xf4(new u2e((Context) this.d, (zpe) obj));
        }
        to6.k("Invalid build options");
        return null;
    }

    public final qkd b(String str) {
        d();
        qkd qkdVar = (qkd) ((HashMap) this.d).get(str);
        if (qkdVar == null) {
            return null;
        }
        qkdVar.a = Math.max(qkdVar.a, System.currentTimeMillis());
        e();
        return qkdVar;
    }

    public final void d() {
        if (!this.a && !this.b) {
            this.b = true;
            if (((HashMap) this.d) == null) {
                this.d = new HashMap();
            }
            Utilities.e.b(new nkd(this, (byte) 1));
        }
    }

    public final void e() {
        cn.r(new nkd(this, (byte) 0));
        if (this.c) {
            return;
        }
        nkd nkdVar = new nkd(this, (byte) 0);
        boolean z = e41.a;
        cn.h3(nkdVar, 1000L);
    }

    public final void f(int i) {
        if (i != 0 && i != 1 && i != 2) {
            StringBuilder sb = new StringBuilder(34);
            sb.append("Invalid landmark type: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        this.a = i;
    }

    public final void g(int i) {
        if (i != 0 && i != 1 && i != 2) {
            StringBuilder sb = new StringBuilder(25);
            sb.append("Invalid mode: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        this.c = i;
    }
}
