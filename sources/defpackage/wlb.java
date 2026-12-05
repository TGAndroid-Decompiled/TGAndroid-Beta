package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class wlb implements ea4 {
    public final bmb a;
    public final mr4 b;
    public final ArrayList c;
    public j9c f;
    public ga4 g;
    public nt5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = wjc.b;
    public final l48 d = new l48();

    public wlb(bmb bmbVar, mr4 mr4Var) {
        mr4 mr4Var2;
        this.a = bmbVar;
        if (mr4Var != null) {
            lr4 a = mr4Var.a();
            a.s = uk7.n("application/x-media3-cues");
            a.k = mr4Var.t;
            a.T = bmbVar.p();
            mr4Var2 = new mr4(a);
        } else {
            mr4Var2 = null;
        }
        this.b = mr4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = wjc.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.fa4 r20, defpackage.u21 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wlb.b(fa4, u21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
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
        q4f.p(z);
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
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        q4f.p(z);
        this.g = ga4Var;
        j9c e0 = ga4Var.e0(0, 3);
        this.f = e0;
        mr4 mr4Var = this.b;
        if (mr4Var != null) {
            e0.g(mr4Var);
            ga4Var.B();
            nt5 nt5Var = new nt5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = nt5Var;
            ga4Var.m0(nt5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(vlb vlbVar) {
        this.f.getClass();
        byte[] bArr = vlbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        l48 l48Var = this.d;
        l48Var.L(length2, bArr);
        this.f.e(length, l48Var);
        this.f.a(vlbVar.a, 1, length, 0, null);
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
    public final ea4 a() {
        return this;
    }
}
