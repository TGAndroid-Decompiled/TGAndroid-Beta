package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class yf3 extends fg3 implements Comparable {
    public final boolean E;
    public final boolean F;
    public final int G;
    public final int H;
    public final boolean I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final byte e;
    public final boolean f;
    public final String h;
    public final cg3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public yf3(int r8, defpackage.zbc r9, int r10, defpackage.cg3 r11, int r12, boolean r13, defpackage.wf3 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf3.<init>(int, zbc, int, cg3, int, boolean, wf3, int):void");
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
        hs4 hs4Var = yf3Var.d;
        this.n.getClass();
        hs4 hs4Var2 = this.d;
        int i2 = hs4Var2.N;
        if (i2 != -1 && i2 == hs4Var.N) {
            if ((this.E || ((str = hs4Var2.t) != null && TextUtils.equals(str, hs4Var.t))) && (i = hs4Var2.P) != -1 && i == hs4Var.P && this.N == yf3Var.N && this.O == yf3Var.O) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int compareTo(yf3 yf3Var) {
        r28 r28Var;
        r28 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = hg3.l;
            r28Var = a;
        } else {
            r28 r28Var2 = hg3.l;
            r28Var = r28Var2;
            a = r28Var2.a();
        }
        boolean z3 = yf3Var.r;
        int i = yf3Var.L;
        as2 c = as2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(yf3Var.w);
        dr7 dr7Var = dr7.c;
        as2 b = c.b(valueOf, valueOf2, dr7Var).a(this.s, yf3Var.s).a(this.x, yf3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(yf3Var.y), dr7Var).c(this.I, yf3Var.I).c(this.F, yf3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(yf3Var.G), dr7Var).a(this.H, yf3Var.H).c(z2, yf3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(yf3Var.M), dr7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), r28Var.a());
        }
        as2 b2 = b.c(this.N, yf3Var.N).c(this.O, yf3Var.O).c(this.P, yf3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(yf3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(yf3Var.K), a);
        if (Objects.equals(this.h, yf3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
