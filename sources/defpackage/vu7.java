package defpackage;

import java.io.EOFException;
import java.util.List;
public final class vu7 implements rf4 {
    public static final rs7 w = new rs7((byte) 1);
    public final int a;
    public final long b;
    public final yd8 c;
    public final lv7 d;
    public final z35 e;
    public final ci3 f;
    public final jv3 g;
    public tf4 h;
    public llc i;
    public llc j;
    public int k;
    public ct7 l;
    public ct7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public nga s;
    public boolean t;
    public boolean u;
    public long v;

    public vu7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new yd8(10);
        this.d = new Object();
        this.e = new z35();
        this.n = -9223372036854775807L;
        this.f = new ci3((byte) 14);
        jv3 jv3Var = new jv3();
        this.g = jv3Var;
        this.j = jv3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.sf4 r50, defpackage.u41 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu7.b(sf4, u41):int");
    }

    @Override
    public final boolean c(sf4 sf4Var) {
        return j((vg3) sf4Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        nga ngaVar = this.s;
        if (ngaVar instanceof w16) {
            re reVar = ((w16) ngaVar).d.b;
            int i = reVar.b;
            if (i == 0 || j2 - reVar.n0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override
    public final void f(tf4 tf4Var) {
        this.h = tf4Var;
        llc m1 = tf4Var.m1(0, 1);
        this.i = m1;
        this.j = m1;
        this.h.Z();
    }

    public final gy2 g(vg3 vg3Var) {
        yd8 yd8Var = this.c;
        boolean z = false;
        vg3Var.h(yd8Var.a, 0, 4, false);
        yd8Var.N(0);
        int m = yd8Var.m();
        lv7 lv7Var = this.d;
        lv7Var.a(m);
        long j = vg3Var.c;
        long j2 = vg3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new gy2(j, j2, lv7Var.f, lv7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        nga ngaVar = this.s;
        if ((ngaVar instanceof gy2) && ((fy2) ngaVar).c()) {
            long j = this.q;
            if (j != -1 && j != this.s.a()) {
                gy2 gy2Var = (gy2) this.s;
                this.s = new gy2(this.q, gy2Var.b, gy2Var.e, gy2Var.c, gy2Var.g, false, gy2Var.i);
                tf4 tf4Var = this.h;
                tf4Var.getClass();
                tf4Var.z1(this.s);
                llc llcVar = this.i;
                llcVar.getClass();
                llcVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.vg3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu7.i(vg3):boolean");
    }

    public final boolean j(vg3 vg3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        by5 by5Var;
        vg3Var.f = 0;
        if (vg3Var.d == 0) {
            int i3 = this.a;
            if ((i3 & 8) == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i3 & 16) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2) {
                by5Var = w;
            } else if (z3) {
                by5Var = dy5.c;
            } else {
                by5Var = null;
            }
            ct7 P0 = this.f.P0(vg3Var, by5Var, 131072);
            this.l = P0;
            if (P0 != null) {
                this.e.b(P0);
            }
            i = (int) vg3Var.m();
            if (!z) {
                vg3Var.i(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (i(vg3Var)) {
                if (i4 <= 0) {
                    h();
                    throw new EOFException();
                }
            } else {
                yd8 yd8Var = this.c;
                yd8Var.N(0);
                int m = yd8Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = k2e.a(m)) == -1) {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        h();
                        throw new EOFException();
                    }
                    if (z) {
                        vg3Var.f = 0;
                        vg3Var.a(i + i6, false);
                    } else {
                        vg3Var.i(1, false);
                    }
                    i4 = 0;
                    i5 = i6;
                    i2 = 0;
                } else {
                    i4++;
                    if (i4 == 1) {
                        this.d.a(m);
                        i2 = m;
                    } else if (i4 == 4) {
                        break;
                    }
                    vg3Var.a(a - 4, false);
                }
            }
        }
        if (z) {
            vg3Var.i(i + i5, false);
        } else {
            vg3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override
    public final rf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public vu7(int i) {
        this(i, -9223372036854775807L);
    }
}
