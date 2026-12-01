package defpackage;

import android.os.SystemClock;
import j$.util.Objects;
public final class zib {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final aa0 g;

    public zib(aa0 aa0Var, int i) {
        this.g = aa0Var;
        this.a = i;
    }

    public final void a() {
        Object l;
        long j;
        aa0 aa0Var = this.g;
        zwb zwbVar = (zwb) aa0Var.e;
        zlb zlbVar = (zlb) aa0Var.f;
        z74 z74Var = (z74) aa0Var.a;
        cxb y0 = z74Var.y0();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(z74Var.A());
        }
        int k0 = z74Var.k0();
        int L = z74Var.L();
        long k = z74Var.k();
        if (l != null && k0 == -1) {
            y0.g(l, zwbVar);
            k -= jhc.i0(zwbVar.e);
            j = jhc.i0(zwbVar.d);
        } else if (k0 != -1) {
            j = z74Var.getDuration();
        } else {
            j = -9223372036854775807L;
        }
        boolean g = z74Var.g();
        if (g && j != -9223372036854775807L && k >= j) {
            ((xlb) aa0Var.d).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = this.e;
            int i = this.a;
            if (z && Objects.equals(l, this.b) && k0 == this.c && L == this.d) {
                if (elapsedRealtime - this.f >= i) {
                    ((u74) aa0Var.c).a.t1(new l74(2, new bjb(3, i), 1003));
                    return;
                }
                return;
            }
            this.e = true;
            this.f = elapsedRealtime;
            this.b = l;
            this.c = k0;
            this.d = L;
            zlbVar.g(3);
            zlbVar.a.sendEmptyMessageDelayed(3, i);
            return;
        }
        zlbVar.g(3);
        if (g && j != -9223372036854775807L) {
            zlbVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil(((float) (j - k)) / z74Var.i().a));
        }
        this.e = false;
    }
}
