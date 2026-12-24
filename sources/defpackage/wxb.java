package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class wxb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final kc0 g;

    public wxb(kc0 kc0Var, int i) {
        this.g = kc0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        kc0 kc0Var = this.g;
        tcc tccVar = (tcc) kc0Var.e;
        h1c h1cVar = (h1c) kc0Var.f;
        ae4 ae4Var = (ae4) kc0Var.a;
        wcc y0 = ae4Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(ae4Var.A());
        }
        int k0 = ae4Var.k0();
        int L = ae4Var.L();
        long k = ae4Var.k();
        if (l != null && k0 == -1) {
            y0.g(l, tccVar);
            k -= ayc.n0(tccVar.e);
            j = ayc.n0(tccVar.d);
        } else if (k0 != -1) {
            j = ae4Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean g = ae4Var.g();
        if (g && j != -9223372036854775807L && k >= j) {
            ((f1c) kc0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i) {
                    ((ud4) kc0Var.c).a.w1(new jd4(2, new yxb(3, i), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            h1cVar.i(3);
            h1cVar.k(3, i);
            return;
        }
        h1cVar.i(3);
        if (g && j != -9223372036854775807L) {
            h1cVar.k(3, (int) Math.ceil(((float) (j - k)) / ae4Var.j().a));
        }
        this.e = false;
    }
}
