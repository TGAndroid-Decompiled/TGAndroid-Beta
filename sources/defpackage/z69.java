package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class z69 implements cb4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public bo4 i;
    public eb4 j;
    public boolean k;
    public final g3c a = new g3c(0);
    public final v68 c = new v68(4096);
    public final SparseArray b = new SparseArray();
    public final x69 d = new x69((byte) 0);

    @Override
    public final int b(db4 db4Var, e31 e31Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        cy3 cy3Var;
        x69 x69Var = this.d;
        g3c g3cVar = x69Var.b;
        this.j.getClass();
        long j5 = ((yd3) db4Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !x69Var.d) {
            v68 v68Var = x69Var.c;
            if (!x69Var.f) {
                yd3 yd3Var = (yd3) db4Var;
                long j7 = yd3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (yd3Var.d != j8) {
                    e31Var.a = j8;
                    return 1;
                }
                v68Var.K(min);
                yd3Var.f = 0;
                yd3Var.f(v68Var.a, 0, min, false);
                int i2 = v68Var.b;
                int i3 = v68Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (x69.b(i3, v68Var.a) == 442) {
                        v68Var.N(i3 + 4);
                        long c = x69.c(v68Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                x69Var.h = j6;
                x69Var.f = true;
                return 0;
            } else if (x69Var.h == -9223372036854775807L) {
                x69Var.a((yd3) db4Var);
                return 0;
            } else if (!x69Var.e) {
                yd3 yd3Var2 = (yd3) db4Var;
                int min2 = (int) Math.min(20000L, yd3Var2.c);
                if (yd3Var2.d != 0) {
                    e31Var.a = 0L;
                    return 1;
                }
                v68Var.K(min2);
                yd3Var2.f = 0;
                yd3Var2.f(v68Var.a, 0, min2, false);
                int i4 = v68Var.b;
                int i5 = v68Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (x69.b(i4, v68Var.a) == 442) {
                        v68Var.N(i4 + 4);
                        long c2 = x69.c(v68Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                x69Var.g = j6;
                x69Var.e = true;
                return 0;
            } else {
                long j9 = x69Var.g;
                if (j9 == -9223372036854775807L) {
                    x69Var.a((yd3) db4Var);
                    return 0;
                }
                x69Var.i = g3cVar.c(x69Var.h) - g3cVar.b(j9);
                x69Var.a((yd3) db4Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = x69Var.i;
            if (j10 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                bo4 bo4Var = new bo4(new Object(), new yt4(g3cVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = bo4Var;
                this.j.w0(bo4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.w0(new zd0(j10));
            }
        } else {
            j = 0;
            r3 = 1;
            r2 = 0;
        }
        bo4 bo4Var2 = this.i;
        if (bo4Var2 != null && bo4Var2.c != null) {
            return bo4Var2.a((yd3) db4Var, e31Var);
        }
        yd3 yd3Var3 = (yd3) db4Var;
        yd3Var3.f = r2;
        if (i != 0) {
            j2 = j5 - yd3Var3.g();
        } else {
            j2 = -1;
        }
        if (j2 != -1 && j2 < 4) {
            g();
            return -1;
        }
        v68 v68Var2 = this.c;
        if (!yd3Var3.f(v68Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        v68Var2.N(r2);
        int m = v68Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            yd3Var3.f(v68Var2.a, r2, 10, r2);
            v68Var2.N(9);
            yd3Var3.l((v68Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            yd3Var3.f(v68Var2.a, r2, 2, r2);
            v68Var2.N(r2);
            yd3Var3.l(v68Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            yd3Var3.l(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            y69 y69Var = (y69) sparseArray.get(i6);
            if (!this.e) {
                if (y69Var == null) {
                    if (i6 == 189) {
                        cy3Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = yd3Var3.d;
                    } else if ((m & 224) == 192) {
                        cy3Var = new ro7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = yd3Var3.d;
                    } else if ((m & 240) == 224) {
                        cy3Var = new lk5(null, "video/mp2p");
                        this.g = r3;
                        this.h = yd3Var3.d;
                    } else {
                        cy3Var = null;
                    }
                    if (cy3Var != null) {
                        cy3Var.h(this.j, new xgc(i6, 256));
                        y69Var = new y69(cy3Var, this.a);
                        sparseArray.put(i6, y69Var);
                    }
                }
                if (this.f && this.g) {
                    j4 = this.h + 8192;
                } else {
                    j4 = 1048576;
                }
                if (yd3Var3.d > j4) {
                    this.e = r3;
                    this.j.C();
                }
            }
            yd3Var3.f(v68Var2.a, r2, 2, r2);
            v68Var2.N(r2);
            int H = v68Var2.H() + 6;
            if (y69Var == null) {
                yd3Var3.l(H, r2);
                return r2;
            }
            v68Var2.K(H);
            yd3Var3.d(v68Var2.a, r2, H, r2);
            v68Var2.N(6);
            cy3 cy3Var2 = y69Var.a;
            nf1 nf1Var = y69Var.c;
            v68Var2.k(r2, 3, nf1Var.b);
            nf1Var.l(r2);
            nf1Var.n(8);
            y69Var.d = nf1Var.e();
            y69Var.e = nf1Var.e();
            nf1Var.n(6);
            v68Var2.k(r2, nf1Var.f(8), nf1Var.b);
            nf1Var.l(r2);
            g3c g3cVar2 = y69Var.b;
            if (y69Var.d) {
                nf1Var.n(4);
                nf1Var.n(r3);
                nf1Var.n(r3);
                long f = (nf1Var.f(3) << 30) | (nf1Var.f(15) << 15) | nf1Var.f(15);
                nf1Var.n(r3);
                if (!y69Var.f && y69Var.e) {
                    nf1Var.n(4);
                    nf1Var.n(r3);
                    nf1Var.n(r3);
                    nf1Var.n(r3);
                    g3cVar2.b((nf1Var.f(3) << 30) | (nf1Var.f(15) << 15) | nf1Var.f(15));
                    y69Var.f = r3;
                }
                j3 = g3cVar2.b(f);
            } else {
                j3 = j;
            }
            cy3Var2.g(4, j3);
            cy3Var2.b(v68Var2);
            cy3Var2.e();
            v68Var2.M(v68Var2.a.length);
            return r2;
        }
    }

    @Override
    public final boolean c(db4 db4Var) {
        byte[] bArr = new byte[14];
        yd3 yd3Var = (yd3) db4Var;
        yd3Var.f(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            yd3Var.a(bArr[13] & 7, false);
            yd3Var.f(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        g3c g3cVar = this.a;
        boolean z2 = true;
        if (g3cVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = g3cVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            g3cVar.g(j2);
        }
        bo4 bo4Var = this.i;
        if (bo4Var != null) {
            bo4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                y69 y69Var = (y69) sparseArray.valueAt(i);
                y69Var.f = false;
                y69Var.a.d();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        this.j = eb4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ((y69) sparseArray.valueAt(i)).a.f();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final cb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
