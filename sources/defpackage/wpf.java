package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class wpf {
    public static final lr6 i = new lr6("SessionTransController", null);
    public final kg1 a;
    public psa f;
    public rc1 g;
    public vsa h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final lq9 c = new lq9(Looper.getMainLooper(), (byte) 3);
    public final ipf d = new ipf(this, (byte) 0);

    public wpf(kg1 kg1Var) {
        this.a = kg1Var;
    }

    public final fr9 a() {
        psa psaVar = this.f;
        lr6 lr6Var = i;
        if (psaVar == null) {
            lr6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        lg1 c = psaVar.c();
        if (c == null) {
            lr6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        g4h.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        boolean z;
        rc1 rc1Var = this.g;
        if (rc1Var != null) {
            rc1Var.d = true;
            tc1 tc1Var = rc1Var.b;
            if (tc1Var != null && tc1Var.b.cancel(true)) {
                rc1Var.a = null;
                rc1Var.b = null;
                rc1Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            syg sygVar = (syg) it.next();
            byte b = this.e;
            switch (sygVar.a) {
                case 0:
                    y3h.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    y3h y3hVar = (y3h) sygVar.b;
                    y3hVar.c();
                    qfh b2 = y3hVar.c.b(y3hVar.g);
                    efh m = ffh.m(b2.d());
                    m.c();
                    ffh.v((ffh) m.b, b);
                    m.c();
                    ffh.w((ffh) m.b, i2);
                    b2.e((ffh) m.a());
                    y3hVar.a.a((sfh) b2.a(), 232);
                    y3hVar.i = false;
                    break;
                default:
                    kv8 kv8Var = new kv8(11);
                    kv8Var.b = Integer.valueOf(i2);
                    jq2 jq2Var = (jq2) sygVar.b;
                    if (((rif) jq2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    kv8Var.c = Boolean.valueOf(z);
                    jq2.K(jq2Var, new qth(kv8Var));
                    break;
            }
        }
        c();
    }

    public final void c() {
        this.c.removeCallbacks(this.d);
        this.e = (byte) 0;
        this.h = null;
    }
}
