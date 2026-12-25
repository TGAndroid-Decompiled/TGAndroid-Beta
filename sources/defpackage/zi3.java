package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class zi3 extends gj3 implements Comparable {
    public final boolean H;
    public final boolean I;
    public final int J;
    public final int K;
    public final boolean L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final boolean Q;
    public final boolean R;
    public final boolean S;
    public final byte e;
    public final boolean f;
    public final String h;
    public final dj3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public zi3(int r8, defpackage.hlc r9, int r10, defpackage.dj3 r11, int r12, boolean r13, defpackage.xi3 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zi3.<init>(int, hlc, int, dj3, int, boolean, xi3, int):void");
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final boolean b(gj3 gj3Var) {
        int i;
        String str;
        zi3 zi3Var = (zi3) gj3Var;
        gx4 gx4Var = zi3Var.d;
        this.n.getClass();
        gx4 gx4Var2 = this.d;
        int i2 = gx4Var2.N;
        if (i2 != -1 && i2 == gx4Var.N) {
            if ((this.H || ((str = gx4Var2.t) != null && TextUtils.equals(str, gx4Var.t))) && (i = gx4Var2.P) != -1 && i == gx4Var.P && this.Q == zi3Var.Q && this.R == zi3Var.R) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int compareTo(zi3 zi3Var) {
        x98 x98Var;
        x98 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = ij3.l;
            x98Var = a;
        } else {
            x98 x98Var2 = ij3.l;
            x98Var = x98Var2;
            a = x98Var2.a();
        }
        boolean z3 = zi3Var.r;
        int i = zi3Var.O;
        gu2 d = gu2.a.d(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(zi3Var.w);
        gy7 gy7Var = gy7.c;
        gu2 c = d.c(valueOf, valueOf2, gy7Var).a(this.s, zi3Var.s).a(this.x, zi3Var.x).c(Integer.valueOf(this.y), Integer.valueOf(zi3Var.y), gy7Var).d(this.L, zi3Var.L).d(this.I, zi3Var.I).c(Integer.valueOf(this.J), Integer.valueOf(zi3Var.J), gy7Var).a(this.K, zi3Var.K).d(z2, zi3Var.f).c(Integer.valueOf(this.P), Integer.valueOf(zi3Var.P), gy7Var);
        boolean z4 = this.n.F;
        int i2 = this.O;
        if (z4) {
            c = c.c(Integer.valueOf(i2), Integer.valueOf(i), x98Var.a());
        }
        gu2 c2 = c.d(this.Q, zi3Var.Q).d(this.R, zi3Var.R).d(this.S, zi3Var.S).c(Integer.valueOf(this.M), Integer.valueOf(zi3Var.M), a).c(Integer.valueOf(this.N), Integer.valueOf(zi3Var.N), a);
        if (Objects.equals(this.h, zi3Var.h)) {
            c2 = c2.c(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return c2.f();
    }
}
