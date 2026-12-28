package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class xf3 extends eg3 implements Comparable {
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
    public final bg3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public xf3(int r8, defpackage.wwe r9, int r10, defpackage.bg3 r11, int r12, boolean r13, defpackage.vf3 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf3.<init>(int, wwe, int, bg3, int, boolean, vf3, int):void");
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final boolean b(eg3 eg3Var) {
        int i;
        String str;
        xf3 xf3Var = (xf3) eg3Var;
        dt4 dt4Var = xf3Var.d;
        this.n.getClass();
        dt4 dt4Var2 = this.d;
        int i2 = dt4Var2.N;
        if (i2 != -1 && i2 == dt4Var.N) {
            if ((this.H || ((str = dt4Var2.t) != null && TextUtils.equals(str, dt4Var.t))) && (i = dt4Var2.P) != -1 && i == dt4Var.P && this.Q == xf3Var.Q && this.R == xf3Var.R) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int compareTo(xf3 xf3Var) {
        z28 z28Var;
        z28 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = gg3.l;
            z28Var = a;
        } else {
            z28 z28Var2 = gg3.l;
            z28Var = z28Var2;
            a = z28Var2.a();
        }
        boolean z3 = xf3Var.r;
        int i = xf3Var.O;
        lr2 d = lr2.a.d(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(xf3Var.w);
        lr7 lr7Var = lr7.c;
        lr2 c = d.c(valueOf, valueOf2, lr7Var).a(this.s, xf3Var.s).a(this.x, xf3Var.x).c(Integer.valueOf(this.y), Integer.valueOf(xf3Var.y), lr7Var).d(this.L, xf3Var.L).d(this.I, xf3Var.I).c(Integer.valueOf(this.J), Integer.valueOf(xf3Var.J), lr7Var).a(this.K, xf3Var.K).d(z2, xf3Var.f).c(Integer.valueOf(this.P), Integer.valueOf(xf3Var.P), lr7Var);
        boolean z4 = this.n.F;
        int i2 = this.O;
        if (z4) {
            c = c.c(Integer.valueOf(i2), Integer.valueOf(i), z28Var.a());
        }
        lr2 c2 = c.d(this.Q, xf3Var.Q).d(this.R, xf3Var.R).d(this.S, xf3Var.S).c(Integer.valueOf(this.M), Integer.valueOf(xf3Var.M), a).c(Integer.valueOf(this.N), Integer.valueOf(xf3Var.N), a);
        if (Objects.equals(this.h, xf3Var.h)) {
            c2 = c2.c(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return c2.f();
    }
}
