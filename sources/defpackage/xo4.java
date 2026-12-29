package defpackage;

import java.util.List;
public final class xo4 implements xb4 {
    public zb4 f;
    public e0f g;
    public on7 i;
    public zo4 j;
    public int k;
    public int l;
    public wo4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final r88 b = new r88(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final p31 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.yb4 r32, defpackage.p31 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xo4.b(yb4, p31):int");
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        td3 td3Var = (td3) yb4Var;
        voh.a(td3Var, false, false);
        r88 r88Var = new r88(4);
        td3Var.i(r88Var.a, 0, 4, false);
        if (r88Var.C() != 1716281667) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        long j3 = 0;
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            wo4 wo4Var = this.m;
            if (wo4Var != null) {
                wo4Var.d(j2);
            }
        }
        if (j2 != 0) {
            j3 = -1;
        }
        this.o = j3;
        this.n = 0;
        this.b.K(0);
    }

    @Override
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        this.f = zb4Var;
        this.g = zb4Var.Z0(0, 1);
        zb4Var.z0();
    }

    @Override
    public final xb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
