package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class yf3 extends fg3 implements Comparable {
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
    public final cg3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public yf3(int r8, defpackage.a0f r9, int r10, defpackage.cg3 r11, int r12, boolean r13, defpackage.wf3 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf3.<init>(int, a0f, int, cg3, int, boolean, wf3, int):void");
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final boolean b(fg3 fg3Var) {
        int i;
        String str;
        yf3 yf3Var = (yf3) fg3Var;
        et4 et4Var = yf3Var.d;
        this.n.getClass();
        et4 et4Var2 = this.d;
        int i2 = et4Var2.N;
        if (i2 != -1 && i2 == et4Var.N) {
            if ((this.H || ((str = et4Var2.t) != null && TextUtils.equals(str, et4Var.t))) && (i = et4Var2.P) != -1 && i == et4Var.P && this.Q == yf3Var.Q && this.R == yf3Var.R) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int compareTo(yf3 yf3Var) {
        q48 q48Var;
        q48 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = hg3.l;
            q48Var = a;
        } else {
            q48 q48Var2 = hg3.l;
            q48Var = q48Var2;
            a = q48Var2.a();
        }
        boolean z3 = yf3Var.r;
        int i = yf3Var.O;
        mr2 d = mr2.a.d(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(yf3Var.w);
        qs7 qs7Var = qs7.c;
        mr2 c = d.c(valueOf, valueOf2, qs7Var).a(this.s, yf3Var.s).a(this.x, yf3Var.x).c(Integer.valueOf(this.y), Integer.valueOf(yf3Var.y), qs7Var).d(this.L, yf3Var.L).d(this.I, yf3Var.I).c(Integer.valueOf(this.J), Integer.valueOf(yf3Var.J), qs7Var).a(this.K, yf3Var.K).d(z2, yf3Var.f).c(Integer.valueOf(this.P), Integer.valueOf(yf3Var.P), qs7Var);
        boolean z4 = this.n.F;
        int i2 = this.O;
        if (z4) {
            c = c.c(Integer.valueOf(i2), Integer.valueOf(i), q48Var.a());
        }
        mr2 c2 = c.d(this.Q, yf3Var.Q).d(this.R, yf3Var.R).d(this.S, yf3Var.S).c(Integer.valueOf(this.M), Integer.valueOf(yf3Var.M), a).c(Integer.valueOf(this.N), Integer.valueOf(yf3Var.N), a);
        if (Objects.equals(this.h, yf3Var.h)) {
            c2 = c2.c(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return c2.f();
    }
}
