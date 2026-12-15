package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class w69 implements bb4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public ao4 i;
    public db4 j;
    public boolean k;
    public final c3c a = new c3c(0);
    public final s68 c = new s68(4096);
    public final SparseArray b = new SparseArray();
    public final u69 d = new u69((byte) 0);

    @Override
    public final int b(cb4 cb4Var, e31 e31Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        by3 by3Var;
        u69 u69Var = this.d;
        c3c c3cVar = u69Var.b;
        this.j.getClass();
        long j5 = ((yd3) cb4Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !u69Var.d) {
            s68 s68Var = u69Var.c;
            if (!u69Var.f) {
                yd3 yd3Var = (yd3) cb4Var;
                long j7 = yd3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (yd3Var.d != j8) {
                    e31Var.a = j8;
                    return 1;
                }
                s68Var.K(min);
                yd3Var.f = 0;
                yd3Var.f(s68Var.a, 0, min, false);
                int i2 = s68Var.b;
                int i3 = s68Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (u69.b(i3, s68Var.a) == 442) {
                        s68Var.N(i3 + 4);
                        long c = u69.c(s68Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                u69Var.h = j6;
                u69Var.f = true;
                return 0;
            } else if (u69Var.h == -9223372036854775807L) {
                u69Var.a((yd3) cb4Var);
                return 0;
            } else if (!u69Var.e) {
                yd3 yd3Var2 = (yd3) cb4Var;
                int min2 = (int) Math.min(20000L, yd3Var2.c);
                if (yd3Var2.d != 0) {
                    e31Var.a = 0L;
                    return 1;
                }
                s68Var.K(min2);
                yd3Var2.f = 0;
                yd3Var2.f(s68Var.a, 0, min2, false);
                int i4 = s68Var.b;
                int i5 = s68Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (u69.b(i4, s68Var.a) == 442) {
                        s68Var.N(i4 + 4);
                        long c2 = u69.c(s68Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                u69Var.g = j6;
                u69Var.e = true;
                return 0;
            } else {
                long j9 = u69Var.g;
                if (j9 == -9223372036854775807L) {
                    u69Var.a((yd3) cb4Var);
                    return 0;
                }
                u69Var.i = c3cVar.c(u69Var.h) - c3cVar.b(j9);
                u69Var.a((yd3) cb4Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = u69Var.i;
            if (j10 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                ao4 ao4Var = new ao4(new Object(), new xt4(c3cVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = ao4Var;
                this.j.w0(ao4Var.a);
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
        ao4 ao4Var2 = this.i;
        if (ao4Var2 != null && ao4Var2.c != null) {
            return ao4Var2.a((yd3) cb4Var, e31Var);
        }
        yd3 yd3Var3 = (yd3) cb4Var;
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
        s68 s68Var2 = this.c;
        if (!yd3Var3.f(s68Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        s68Var2.N(r2);
        int m = s68Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            yd3Var3.f(s68Var2.a, r2, 10, r2);
            s68Var2.N(9);
            yd3Var3.l((s68Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            yd3Var3.f(s68Var2.a, r2, 2, r2);
            s68Var2.N(r2);
            yd3Var3.l(s68Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            yd3Var3.l(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            v69 v69Var = (v69) sparseArray.get(i6);
            if (!this.e) {
                if (v69Var == null) {
                    if (i6 == 189) {
                        by3Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = yd3Var3.d;
                    } else if ((m & 224) == 192) {
                        by3Var = new oo7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = yd3Var3.d;
                    } else if ((m & 240) == 224) {
                        by3Var = new ik5(null, "video/mp2p");
                        this.g = r3;
                        this.h = yd3Var3.d;
                    } else {
                        by3Var = null;
                    }
                    if (by3Var != null) {
                        by3Var.h(this.j, new tgc(i6, 256));
                        v69Var = new v69(by3Var, this.a);
                        sparseArray.put(i6, v69Var);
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
            yd3Var3.f(s68Var2.a, r2, 2, r2);
            s68Var2.N(r2);
            int H = s68Var2.H() + 6;
            if (v69Var == null) {
                yd3Var3.l(H, r2);
                return r2;
            }
            s68Var2.K(H);
            yd3Var3.d(s68Var2.a, r2, H, r2);
            s68Var2.N(6);
            by3 by3Var2 = v69Var.a;
            nf1 nf1Var = v69Var.c;
            s68Var2.k(r2, 3, nf1Var.b);
            nf1Var.l(r2);
            nf1Var.n(8);
            v69Var.d = nf1Var.e();
            v69Var.e = nf1Var.e();
            nf1Var.n(6);
            s68Var2.k(r2, nf1Var.f(8), nf1Var.b);
            nf1Var.l(r2);
            c3c c3cVar2 = v69Var.b;
            if (v69Var.d) {
                nf1Var.n(4);
                nf1Var.n(r3);
                nf1Var.n(r3);
                long f = (nf1Var.f(3) << 30) | (nf1Var.f(15) << 15) | nf1Var.f(15);
                nf1Var.n(r3);
                if (!v69Var.f && v69Var.e) {
                    nf1Var.n(4);
                    nf1Var.n(r3);
                    nf1Var.n(r3);
                    nf1Var.n(r3);
                    c3cVar2.b((nf1Var.f(3) << 30) | (nf1Var.f(15) << 15) | nf1Var.f(15));
                    v69Var.f = r3;
                }
                j3 = c3cVar2.b(f);
            } else {
                j3 = j;
            }
            by3Var2.g(4, j3);
            by3Var2.b(s68Var2);
            by3Var2.e();
            s68Var2.M(s68Var2.a.length);
            return r2;
        }
    }

    @Override
    public final boolean c(cb4 cb4Var) {
        byte[] bArr = new byte[14];
        yd3 yd3Var = (yd3) cb4Var;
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
        c3c c3cVar = this.a;
        boolean z2 = true;
        if (c3cVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = c3cVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            c3cVar.g(j2);
        }
        ao4 ao4Var = this.i;
        if (ao4Var != null) {
            ao4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                v69 v69Var = (v69) sparseArray.valueAt(i);
                v69Var.f = false;
                v69Var.a.d();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override
    public final void f(db4 db4Var) {
        this.j = db4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ((v69) sparseArray.valueAt(i)).a.f();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final bb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
