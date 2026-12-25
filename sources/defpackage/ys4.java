package defpackage;

import java.util.List;
public final class ys4 implements rf4 {
    public tf4 f;
    public llc g;
    public ct7 i;
    public bt4 j;
    public int k;
    public int l;
    public xs4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final yd8 b = new yd8(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final u41 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.sf4 r32, defpackage.u41 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ys4.b(sf4, u41):int");
    }

    @Override
    public final boolean c(sf4 sf4Var) {
        vg3 vg3Var = (vg3) sf4Var;
        u9f.a(vg3Var, false, false);
        yd8 yd8Var = new yd8(4);
        vg3Var.h(yd8Var.a, 0, 4, false);
        if (yd8Var.C() != 1716281667) {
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
            xs4 xs4Var = this.m;
            if (xs4Var != null) {
                xs4Var.d(j2);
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
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override
    public final void f(tf4 tf4Var) {
        this.f = tf4Var;
        this.g = tf4Var.m1(0, 1);
        tf4Var.Z();
    }

    @Override
    public final rf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
