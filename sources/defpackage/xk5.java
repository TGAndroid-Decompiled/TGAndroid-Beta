package defpackage;

import java.util.Collections;
public final class xk5 implements zy3 {
    public final r9a a;
    public String b;
    public e0f c;
    public wk5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final zr7 g = new zr7(32);
    public final zr7 h = new zr7(33);
    public final zr7 i = new zr7(34);
    public final zr7 j = new zr7(39);
    public final zr7 k = new zr7(40);
    public long m = -9223372036854775807L;
    public final r88 n = new r88();

    public xk5(r9a r9aVar) {
        this.a = r9aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        tz4 tz4Var = this.a.d;
        wk5 wk5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (wk5Var.j && wk5Var.g) {
            wk5Var.m = wk5Var.c;
            wk5Var.j = false;
        } else if (wk5Var.h || wk5Var.g) {
            if (z && wk5Var.i) {
                wk5Var.a(i + ((int) (j - wk5Var.b)));
            }
            wk5Var.k = wk5Var.b;
            wk5Var.l = wk5Var.e;
            wk5Var.m = wk5Var.c;
            wk5Var.i = true;
        }
        if (!this.e) {
            zr7 zr7Var = this.g;
            zr7Var.b(i2);
            zr7 zr7Var2 = this.h;
            zr7Var2.b(i2);
            zr7 zr7Var3 = this.i;
            zr7Var3.b(i2);
            if (zr7Var.c && zr7Var2.c && zr7Var3.c) {
                String str = this.b;
                int i3 = zr7Var.e;
                byte[] bArr = new byte[zr7Var2.e + i3 + zr7Var3.e];
                System.arraycopy(zr7Var.d, 0, bArr, 0, i3);
                System.arraycopy(zr7Var2.d, 0, bArr, zr7Var.e, zr7Var2.e);
                System.arraycopy(zr7Var3.d, 0, bArr, zr7Var.e + zr7Var2.e, zr7Var3.e);
                String str2 = null;
                es7 i4 = thg.i(zr7Var2.d, 3, zr7Var2.e, null);
                bs7 bs7Var = i4.b;
                if (bs7Var != null) {
                    str2 = mm2.a(bs7Var.a, bs7Var.c, bs7Var.d, bs7Var.f, bs7Var.b, bs7Var.e);
                }
                dt4 dt4Var = new dt4();
                dt4Var.a = str;
                dt4Var.r = xn7.n("video/mp2t");
                dt4Var.s = xn7.n("video/hevc");
                dt4Var.k = str2;
                dt4Var.z = i4.f;
                dt4Var.A = i4.g;
                dt4Var.C = i4.h;
                dt4Var.D = i4.i;
                dt4Var.K = new xn2(i4.l, i4.m, i4.n, null, i4.d + 8, i4.e + 8);
                dt4Var.H = i4.j;
                dt4Var.u = i4.k;
                dt4Var.L = i4.a + 1;
                dt4Var.v = Collections.singletonList(bArr);
                et4 et4Var = new et4(dt4Var);
                this.c.g(et4Var);
                int i5 = et4Var.v;
                if (i5 != -1) {
                    z2 = true;
                }
                wyh.q(z2);
                tz4Var.o(i5);
                this.e = true;
            }
        }
        zr7 zr7Var4 = this.j;
        boolean b = zr7Var4.b(i2);
        r88 r88Var = this.n;
        if (b) {
            r88Var.L(thg.m(zr7Var4.e, zr7Var4.d), zr7Var4.d);
            r88Var.O(5);
            tz4Var.a(j2, r88Var);
        }
        zr7 zr7Var5 = this.k;
        if (zr7Var5.b(i2)) {
            r88Var.L(thg.m(zr7Var5.e, zr7Var5.d), zr7Var5.d);
            r88Var.O(5);
            tz4Var.a(j2, r88Var);
        }
    }

    public final void b(int i, int i2, byte[] bArr) {
        boolean z;
        wk5 wk5Var = this.d;
        if (wk5Var.f) {
            int i3 = wk5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                wk5Var.g = z;
                wk5Var.f = false;
            } else {
                wk5Var.d = (i2 - i) + i3;
            }
        }
        if (!this.e) {
            this.g.a(i, i2, bArr);
            this.h.a(i, i2, bArr);
            this.i.a(i, i2, bArr);
        }
        this.j.a(i, i2, bArr);
        this.k.a(i, i2, bArr);
    }

    public final void c(int i, int i2, long j, long j2) {
        boolean z;
        wk5 wk5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        wk5Var.g = false;
        wk5Var.h = false;
        wk5Var.e = j2;
        wk5Var.d = 0;
        wk5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (wk5Var.i && !wk5Var.j) {
                if (z2) {
                    wk5Var.a(i);
                }
                wk5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                wk5Var.h = !wk5Var.j;
                wk5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        wk5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        wk5Var.f = z3;
        if (!this.e) {
            this.g.d(i2);
            this.h.d(i2);
            this.i.d(i2);
        }
        this.j.d(i2);
        this.k.d(i2);
    }

    @Override
    public final void e(r88 r88Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = lbf.a;
        while (r88Var.a() > 0) {
            int i3 = r88Var.b;
            int i4 = r88Var.c;
            byte[] bArr = r88Var.a;
            this.l += r88Var.a();
            this.c.e(r88Var.a(), r88Var);
            while (i3 < i4) {
                int b = thg.b(bArr, i3, i4, this.f);
                if (b == i4) {
                    b(i3, i4, bArr);
                    return;
                }
                int i5 = (bArr[b + 3] & 126) >> 1;
                if (b > 0 && bArr[b - 1] == 0) {
                    b--;
                    i = 4;
                } else {
                    i = 3;
                }
                int i6 = b;
                int i7 = i;
                int i8 = i6 - i3;
                if (i8 > 0) {
                    b(i3, i6, bArr);
                }
                int i9 = i4 - i6;
                long j = this.l - i9;
                if (i8 < 0) {
                    i2 = -i8;
                } else {
                    i2 = 0;
                }
                a(i9, i2, j, this.m);
                c(i9, i5, j, this.m);
                i3 = i6 + i7;
            }
        }
    }

    @Override
    public final void g() {
        this.l = 0L;
        this.m = -9223372036854775807L;
        thg.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        wk5 wk5Var = this.d;
        if (wk5Var != null) {
            wk5Var.f = false;
            wk5Var.g = false;
            wk5Var.h = false;
            wk5Var.i = false;
            wk5Var.j = false;
        }
    }

    @Override
    public final void i() {
        this.c.getClass();
        String str = lbf.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        c(0, 48, this.l, this.m);
    }

    @Override
    public final void j(int i, long j) {
        this.m = j;
    }

    @Override
    public final void k(zb4 zb4Var, g5f g5fVar) {
        g5fVar.a();
        g5fVar.b();
        this.b = g5fVar.e;
        g5fVar.b();
        e0f Z0 = zb4Var.Z0(g5fVar.d, 2);
        this.c = Z0;
        this.d = new wk5(Z0);
        this.a.b(zb4Var, g5fVar);
    }

    @Override
    public final void h() {
    }
}
