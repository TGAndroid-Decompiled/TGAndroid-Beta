package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class xjg {
    public static final zl6 i = new zl6("SessionTransController", null);
    public final cf1 a;
    public bka f;
    public kb1 g;
    public hka h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final yi9 c = new yi9(Looper.getMainLooper(), (byte) 3);
    public final ijg d = new ijg(this, (byte) 0);

    public xjg(cf1 cf1Var) {
        this.a = cf1Var;
    }

    public final sj9 a() {
        bka bkaVar = this.f;
        zl6 zl6Var = i;
        if (bkaVar == null) {
            zl6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        df1 c = bkaVar.c();
        if (c == null) {
            zl6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        ryh.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        boolean z;
        kb1 kb1Var = this.g;
        if (kb1Var != null) {
            kb1Var.d = true;
            mb1 mb1Var = kb1Var.b;
            if (mb1Var != null && mb1Var.b.cancel(true)) {
                kb1Var.a = null;
                kb1Var.b = null;
                kb1Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            tsh tshVar = (tsh) it.next();
            byte b = this.e;
            switch (tshVar.a) {
                case 0:
                    zxh.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    zxh zxhVar = (zxh) tshVar.b;
                    zxhVar.c();
                    s9i b2 = zxhVar.c.b(zxhVar.g);
                    g9i m = h9i.m(b2.d());
                    m.c();
                    h9i.v((h9i) m.b, b);
                    m.c();
                    h9i.w((h9i) m.b, i2);
                    b2.e((h9i) m.a());
                    zxhVar.a.a((u9i) b2.a(), 232);
                    zxhVar.i = false;
                    break;
                default:
                    so8 so8Var = new so8(11);
                    so8Var.b = Integer.valueOf(i2);
                    vn2 vn2Var = (vn2) tshVar.b;
                    if (((scg) vn2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    so8Var.c = Boolean.valueOf(z);
                    vn2.O(vn2Var, new rni(so8Var));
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
