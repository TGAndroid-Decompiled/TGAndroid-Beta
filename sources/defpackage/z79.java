package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class z79 implements xb4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public wo4 i;
    public zb4 j;
    public boolean k;
    public final bre a = new bre(0);
    public final r88 c = new r88(4096);
    public final SparseArray b = new SparseArray();
    public final x79 d = new x79((byte) 0);

    @Override
    public final int b(yb4 yb4Var, p31 p31Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        zy3 zy3Var;
        x79 x79Var = this.d;
        bre breVar = x79Var.b;
        this.j.getClass();
        long j5 = ((td3) yb4Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !x79Var.d) {
            r88 r88Var = x79Var.c;
            if (!x79Var.f) {
                td3 td3Var = (td3) yb4Var;
                long j7 = td3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (td3Var.d != j8) {
                    p31Var.a = j8;
                    return 1;
                }
                r88Var.K(min);
                td3Var.f = 0;
                td3Var.i(r88Var.a, 0, min, false);
                int i2 = r88Var.b;
                int i3 = r88Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (x79.b(i3, r88Var.a) == 442) {
                        r88Var.N(i3 + 4);
                        long c = x79.c(r88Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                x79Var.h = j6;
                x79Var.f = true;
                return 0;
            } else if (x79Var.h == -9223372036854775807L) {
                x79Var.a((td3) yb4Var);
                return 0;
            } else if (!x79Var.e) {
                td3 td3Var2 = (td3) yb4Var;
                int min2 = (int) Math.min(20000L, td3Var2.c);
                if (td3Var2.d != 0) {
                    p31Var.a = 0L;
                    return 1;
                }
                r88Var.K(min2);
                td3Var2.f = 0;
                td3Var2.i(r88Var.a, 0, min2, false);
                int i4 = r88Var.b;
                int i5 = r88Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (x79.b(i4, r88Var.a) == 442) {
                        r88Var.N(i4 + 4);
                        long c2 = x79.c(r88Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                x79Var.g = j6;
                x79Var.e = true;
                return 0;
            } else {
                long j9 = x79Var.g;
                if (j9 == -9223372036854775807L) {
                    x79Var.a((td3) yb4Var);
                    return 0;
                }
                x79Var.i = breVar.c(x79Var.h) - breVar.b(j9);
                x79Var.a((td3) yb4Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = x79Var.i;
            if (j10 != -9223372036854775807L) {
                r2 = 0;
                r3 = 1;
                j = 0;
                wo4 wo4Var = new wo4(new yji((byte) 14), new kf4(breVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = wo4Var;
                this.j.h1(wo4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.h1(new pe0(j10));
            }
        } else {
            j = 0;
            r3 = 1;
            r2 = 0;
        }
        wo4 wo4Var2 = this.i;
        if (wo4Var2 != null && wo4Var2.c != null) {
            return wo4Var2.a((td3) yb4Var, p31Var);
        }
        td3 td3Var3 = (td3) yb4Var;
        td3Var3.f = r2;
        if (i != 0) {
            j2 = j5 - td3Var3.l();
        } else {
            j2 = -1;
        }
        if (j2 != -1 && j2 < 4) {
            g();
            return -1;
        }
        r88 r88Var2 = this.c;
        if (!td3Var3.i(r88Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        r88Var2.N(r2);
        int m = r88Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            td3Var3.i(r88Var2.a, r2, 10, r2);
            r88Var2.N(9);
            td3Var3.h((r88Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            td3Var3.i(r88Var2.a, r2, 2, r2);
            r88Var2.N(r2);
            td3Var3.h(r88Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            td3Var3.h(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            y79 y79Var = (y79) sparseArray.get(i6);
            if (!this.e) {
                if (y79Var == null) {
                    if (i6 == 189) {
                        zy3Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = td3Var3.d;
                    } else if ((m & 224) == 192) {
                        zy3Var = new vp7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = td3Var3.d;
                    } else if ((m & 240) == 224) {
                        zy3Var = new pk5(null, "video/mp2p");
                        this.g = r3;
                        this.h = td3Var3.d;
                    } else {
                        zy3Var = null;
                    }
                    if (zy3Var != null) {
                        zy3Var.k(this.j, new g5f(i6, 256));
                        y79Var = new y79(zy3Var, this.a);
                        sparseArray.put(i6, y79Var);
                    }
                }
                if (this.f && this.g) {
                    j4 = this.h + 8192;
                } else {
                    j4 = 1048576;
                }
                if (td3Var3.d > j4) {
                    this.e = r3;
                    this.j.z0();
                }
            }
            td3Var3.i(r88Var2.a, r2, 2, r2);
            r88Var2.N(r2);
            int H = r88Var2.H() + 6;
            if (y79Var == null) {
                td3Var3.h(H, r2);
                return r2;
            }
            r88Var2.K(H);
            td3Var3.g(r88Var2.a, r2, H, r2);
            r88Var2.N(6);
            zy3 zy3Var2 = y79Var.a;
            pf1 pf1Var = y79Var.c;
            r88Var2.k(r2, 3, pf1Var.b);
            pf1Var.l(r2);
            pf1Var.n(8);
            y79Var.d = pf1Var.e();
            y79Var.e = pf1Var.e();
            pf1Var.n(6);
            r88Var2.k(r2, pf1Var.f(8), pf1Var.b);
            pf1Var.l(r2);
            bre breVar2 = y79Var.b;
            if (y79Var.d) {
                pf1Var.n(4);
                pf1Var.n(r3);
                pf1Var.n(r3);
                long f = (pf1Var.f(3) << 30) | (pf1Var.f(15) << 15) | pf1Var.f(15);
                pf1Var.n(r3);
                if (!y79Var.f && y79Var.e) {
                    pf1Var.n(4);
                    pf1Var.n(r3);
                    pf1Var.n(r3);
                    pf1Var.n(r3);
                    breVar2.b((pf1Var.f(3) << 30) | (pf1Var.f(15) << 15) | pf1Var.f(15));
                    y79Var.f = r3;
                }
                j3 = breVar2.b(f);
            } else {
                j3 = j;
            }
            zy3Var2.j(4, j3);
            zy3Var2.e(r88Var2);
            zy3Var2.h();
            r88Var2.M(r88Var2.a.length);
            return r2;
        }
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        byte[] bArr = new byte[14];
        td3 td3Var = (td3) yb4Var;
        td3Var.i(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            td3Var.a(bArr[13] & 7, false);
            td3Var.i(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        bre breVar = this.a;
        boolean z2 = true;
        if (breVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = breVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            breVar.g(j2);
        }
        wo4 wo4Var = this.i;
        if (wo4Var != null) {
            wo4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                y79 y79Var = (y79) sparseArray.valueAt(i);
                y79Var.f = false;
                y79Var.a.g();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        this.j = zb4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ((y79) sparseArray.valueAt(i)).a.i();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final xb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
