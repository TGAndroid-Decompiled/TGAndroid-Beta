package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class x6a extends wl6 {
    public static final ArrayList c0 = new ArrayList();
    public static final ArrayList d0 = new ArrayList();
    public d8a R;
    public boolean S;
    public s6a T;
    public long U;
    public long V;
    public long W;
    public c8a X;
    public w6a Y;
    public volatile int Z;
    public volatile int a0;
    public yl6 b0;

    public static void I(c8a c8aVar, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = c0;
            if (i >= arrayList3.size()) {
                break;
            }
            x6a x6aVar = (x6a) arrayList3.get(i);
            if (x6aVar.X == c8aVar) {
                x6aVar.Y = new w6a(x6aVar, c8aVar);
            }
            d8a d8aVar = x6aVar.R;
            if (d8aVar != null) {
                arrayList.add(d8aVar);
                arrayList2.add(x6aVar.Y);
            }
            i++;
        }
        ArrayList arrayList4 = new ArrayList(d0);
        int size = arrayList4.size() + arrayList.size();
        if (size == 0) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        t6a t6aVar = new t6a(new int[]{size}, runnable, (byte) 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((d8a) arrayList.get(i2)).l((c8a) arrayList2.get(i2), t6aVar);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            d8a d8aVar2 = (d8a) arrayList4.get(i3);
            d8aVar2.getClass();
            if (!d8aVar2.b.post(new w7a(d8aVar2, t6aVar, (byte) 1))) {
                t6aVar.run();
            }
        }
    }

    public final void J() {
        long min;
        if (this.w) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.U;
        if (j == 0) {
            min = 4000;
        } else {
            min = Math.min(j << 1, 60000L);
        }
        this.U = min;
        this.V = min + elapsedRealtime;
        this.W = elapsedRealtime;
        n();
    }

    public final void K() {
        if (!this.w) {
            this.S = true;
            if (this.T == null && !this.I) {
                long elapsedRealtime = this.V - SystemClock.elapsedRealtime();
                if (elapsedRealtime > 0) {
                    pj4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
                    s6a s6aVar = new s6a(this, (byte) 0);
                    this.T = s6aVar;
                    cm.g3(s6aVar, elapsedRealtime);
                    return;
                }
                J();
            }
        }
    }

    public final void L(c8a c8aVar) {
        w6a w6aVar;
        if (this.X != c8aVar) {
            this.X = c8aVar;
            if (c8aVar != null) {
                w6aVar = new w6a(this, c8aVar);
            } else {
                w6aVar = null;
            }
            this.Y = w6aVar;
            d8a d8aVar = this.R;
            if (d8aVar != null) {
                d8aVar.l(w6aVar, null);
            }
        }
    }

    @Override
    public final void a() {
        d8a d8aVar = this.R;
        if (d8aVar != null) {
            d8aVar.b.post(new iu(d8aVar, this.K, (byte) 6));
        }
    }

    @Override
    public final void d() {
        L(null);
    }

    @Override
    public final boolean q() {
        return true;
    }

    @Override
    public final void t() {
        s6a s6aVar = this.T;
        if (s6aVar != null) {
            cm.r(s6aVar);
            this.T = null;
        }
        this.S = false;
        d8a d8aVar = this.R;
        if (d8aVar != null) {
            this.R = null;
            this.Y = null;
            d0.add(d8aVar);
            u6a u6aVar = new u6a(d8aVar, (byte) 0);
            if (!d8aVar.b.post(new w7a(d8aVar, u6aVar, (byte) 1))) {
                u6aVar.run();
            }
        }
        c0.remove(this);
    }

    @Override
    public final void v() {
        if (this.U != 0 && SystemClock.elapsedRealtime() - this.W >= 60000) {
            this.U = 0L;
            this.V = 0L;
        }
    }

    @Override
    public final void w(TLRPC.TL_error tL_error) {
        cm.f3(new ay9(this, tL_error, (byte) 16));
    }

    @Override
    public final void x() {
        K();
    }

    @Override
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        cm.f3(new s6a(this, (byte) 1));
    }

    @Override
    public final void z(boolean z) {
        d8a d8aVar = this.R;
        if (d8aVar != null) {
            d8aVar.k(z);
        }
    }
}
