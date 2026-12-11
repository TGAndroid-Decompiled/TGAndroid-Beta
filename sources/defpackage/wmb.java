package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class wmb implements la4 {
    public final bnb a;
    public final sr4 b;
    public final ArrayList c;
    public dac f;
    public na4 g;
    public xu5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = nkc.b;
    public final o58 d = new o58();

    public wmb(bnb bnbVar, sr4 sr4Var) {
        sr4 sr4Var2;
        this.a = bnbVar;
        if (sr4Var != null) {
            rr4 a = sr4Var.a();
            a.s = tl7.n("application/x-media3-cues");
            a.k = sr4Var.t;
            a.T = bnbVar.s();
            sr4Var2 = new sr4(a);
        } else {
            sr4Var2 = null;
        }
        this.b = sr4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = nkc.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.ma4 r20, defpackage.e31 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wmb.b(ma4, e31):int");
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        byte b = this.j;
        byte b2 = 1;
        if (b != 0 && b != 5) {
            z = true;
        } else {
            z = false;
        }
        g5f.p(z);
        this.l = j2;
        byte b3 = this.j;
        if (b3 == 2) {
            this.j = (byte) 1;
        } else {
            b2 = b3;
        }
        if (b2 == 4) {
            this.j = (byte) 3;
        }
    }

    @Override
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override
    public final void f(na4 na4Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        g5f.p(z);
        this.g = na4Var;
        dac o0 = na4Var.o0(0, 3);
        this.f = o0;
        sr4 sr4Var = this.b;
        if (sr4Var != null) {
            o0.g(sr4Var);
            na4Var.B();
            xu5 xu5Var = new xu5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = xu5Var;
            na4Var.Q0(xu5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(vmb vmbVar) {
        this.f.getClass();
        byte[] bArr = vmbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        o58 o58Var = this.d;
        o58Var.L(length2, bArr);
        this.f.e(length, o58Var);
        this.f.a(vmbVar.a, 1, length, 0, null);
    }

    @Override
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override
    public final la4 a() {
        return this;
    }
}
