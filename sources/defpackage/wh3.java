package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class wh3 extends di3 implements Comparable {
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
    public final ai3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public wh3(int r8, defpackage.nkc r9, int r10, defpackage.ai3 r11, int r12, boolean r13, defpackage.uh3 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh3.<init>(int, nkc, int, ai3, int, boolean, uh3, int):void");
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final boolean b(di3 di3Var) {
        int i;
        String str;
        wh3 wh3Var = (wh3) di3Var;
        ew4 ew4Var = wh3Var.d;
        this.n.getClass();
        ew4 ew4Var2 = this.d;
        int i2 = ew4Var2.N;
        if (i2 != -1 && i2 == ew4Var.N) {
            if ((this.H || ((str = ew4Var2.t) != null && TextUtils.equals(str, ew4Var.t))) && (i = ew4Var2.P) != -1 && i == ew4Var.P && this.Q == wh3Var.Q && this.R == wh3Var.R) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int compareTo(wh3 wh3Var) {
        f98 f98Var;
        f98 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = fi3.l;
            f98Var = a;
        } else {
            f98 f98Var2 = fi3.l;
            f98Var = f98Var2;
            a = f98Var2.a();
        }
        boolean z3 = wh3Var.r;
        int i = wh3Var.O;
        ft2 d = ft2.a.d(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(wh3Var.w);
        jx7 jx7Var = jx7.c;
        ft2 c = d.c(valueOf, valueOf2, jx7Var).a(this.s, wh3Var.s).a(this.x, wh3Var.x).c(Integer.valueOf(this.y), Integer.valueOf(wh3Var.y), jx7Var).d(this.L, wh3Var.L).d(this.I, wh3Var.I).c(Integer.valueOf(this.J), Integer.valueOf(wh3Var.J), jx7Var).a(this.K, wh3Var.K).d(z2, wh3Var.f).c(Integer.valueOf(this.P), Integer.valueOf(wh3Var.P), jx7Var);
        boolean z4 = this.n.F;
        int i2 = this.O;
        if (z4) {
            c = c.c(Integer.valueOf(i2), Integer.valueOf(i), f98Var.a());
        }
        ft2 c2 = c.d(this.Q, wh3Var.Q).d(this.R, wh3Var.R).d(this.S, wh3Var.S).c(Integer.valueOf(this.M), Integer.valueOf(wh3Var.M), a).c(Integer.valueOf(this.N), Integer.valueOf(wh3Var.N), a);
        if (Objects.equals(this.h, wh3Var.h)) {
            c2 = c2.c(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return c2.f();
    }
}
