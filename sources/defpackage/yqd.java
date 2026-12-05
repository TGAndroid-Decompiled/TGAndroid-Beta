package defpackage;

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class yqd {
    public static final ui6 i = new ui6("SessionTransController", null);
    public final me1 a;
    public vga f;
    public ua1 g;
    public bha h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final qf9 c = new qf9(Looper.getMainLooper(), (byte) 3);
    public final kqd d = new kqd(this, (byte) 0);

    public yqd(me1 me1Var) {
        this.a = me1Var;
    }

    public final kg9 a() {
        vga vgaVar = this.f;
        ui6 ui6Var = i;
        if (vgaVar == null) {
            ui6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        ne1 c = vgaVar.c();
        if (c == null) {
            ui6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        n4f.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        boolean z;
        ua1 ua1Var = this.g;
        if (ua1Var != null) {
            ua1Var.d = true;
            wa1 wa1Var = ua1Var.b;
            if (wa1Var != null && wa1Var.b.cancel(true)) {
                ua1Var.a = null;
                ua1Var.b = null;
                ua1Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            wze wzeVar = (wze) it.next();
            byte b = this.e;
            switch (wzeVar.a) {
                case 0:
                    c5f.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    c5f c5fVar = (c5f) wzeVar.b;
                    c5fVar.c();
                    ugf b2 = c5fVar.c.b(c5fVar.g);
                    igf m = jgf.m(b2.d());
                    m.c();
                    jgf.v((jgf) m.b, b);
                    m.c();
                    jgf.w((jgf) m.b, i2);
                    b2.e((jgf) m.a());
                    c5fVar.a.a((wgf) b2.a(), 232);
                    c5fVar.i = false;
                    break;
                default:
                    cl8 cl8Var = new cl8(11);
                    cl8Var.b = Integer.valueOf(i2);
                    rn2 rn2Var = (rn2) wzeVar.b;
                    if (((ojd) rn2Var.c).c == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cl8Var.c = Boolean.valueOf(z);
                    rn2.L(rn2Var, new uuf(cl8Var));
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
