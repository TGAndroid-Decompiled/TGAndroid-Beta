package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class yz8 implements n84 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public zk4 i;
    public p84 j;
    public boolean k;
    public final kvb a = new kvb(0);
    public final b08 c = new b08(4096);
    public final SparseArray b = new SparseArray();
    public final wz8 d = new wz8((byte) 0);

    @Override
    public final int b(o84 o84Var, w11 w11Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        jv3 jv3Var;
        wz8 wz8Var = this.d;
        kvb kvbVar = wz8Var.b;
        this.j.getClass();
        long j5 = ((lb3) o84Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !wz8Var.d) {
            b08 b08Var = wz8Var.c;
            if (!wz8Var.f) {
                lb3 lb3Var = (lb3) o84Var;
                long j7 = lb3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (lb3Var.d != j8) {
                    w11Var.a = j8;
                    return 1;
                }
                b08Var.K(min);
                lb3Var.f = 0;
                lb3Var.d(b08Var.a, 0, min, false);
                int i2 = b08Var.b;
                int i3 = b08Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (wz8.b(i3, b08Var.a) == 442) {
                        b08Var.N(i3 + 4);
                        long c = wz8.c(b08Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                wz8Var.h = j6;
                wz8Var.f = true;
                return 0;
            } else if (wz8Var.h == -9223372036854775807L) {
                wz8Var.a((lb3) o84Var);
                return 0;
            } else if (!wz8Var.e) {
                lb3 lb3Var2 = (lb3) o84Var;
                int min2 = (int) Math.min(20000L, lb3Var2.c);
                if (lb3Var2.d != 0) {
                    w11Var.a = 0L;
                    return 1;
                }
                b08Var.K(min2);
                lb3Var2.f = 0;
                lb3Var2.d(b08Var.a, 0, min2, false);
                int i4 = b08Var.b;
                int i5 = b08Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (wz8.b(i4, b08Var.a) == 442) {
                        b08Var.N(i4 + 4);
                        long c2 = wz8.c(b08Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                wz8Var.g = j6;
                wz8Var.e = true;
                return 0;
            } else {
                long j9 = wz8Var.g;
                if (j9 == -9223372036854775807L) {
                    wz8Var.a((lb3) o84Var);
                    return 0;
                }
                wz8Var.i = kvbVar.c(wz8Var.h) - kvbVar.b(j9);
                wz8Var.a((lb3) o84Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = wz8Var.i;
            if (j10 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                zk4 zk4Var = new zk4(new Object(), new vn4(kvbVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = zk4Var;
                this.j.m0(zk4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.m0(new qc0(j10));
            }
        } else {
            j = 0;
            r3 = 1;
            r2 = 0;
        }
        zk4 zk4Var2 = this.i;
        if (zk4Var2 != null && zk4Var2.c != null) {
            return zk4Var2.a((lb3) o84Var, w11Var);
        }
        lb3 lb3Var3 = (lb3) o84Var;
        lb3Var3.f = r2;
        if (i != 0) {
            j2 = j5 - lb3Var3.e();
        } else {
            j2 = -1;
        }
        if (j2 != -1 && j2 < 4) {
            g();
            return -1;
        }
        b08 b08Var2 = this.c;
        if (!lb3Var3.d(b08Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        b08Var2.N(r2);
        int m = b08Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            lb3Var3.d(b08Var2.a, r2, 10, r2);
            b08Var2.N(9);
            lb3Var3.m((b08Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            lb3Var3.d(b08Var2.a, r2, 2, r2);
            b08Var2.N(r2);
            lb3Var3.m(b08Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            lb3Var3.m(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            xz8 xz8Var = (xz8) sparseArray.get(i6);
            if (!this.e) {
                if (xz8Var == null) {
                    if (i6 == 189) {
                        jv3Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = lb3Var3.d;
                    } else if ((m & 224) == 192) {
                        jv3Var = new lj7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = lb3Var3.d;
                    } else if ((m & 240) == 224) {
                        jv3Var = new xe5(null, "video/mp2p");
                        this.g = r3;
                        this.h = lb3Var3.d;
                    } else {
                        jv3Var = null;
                    }
                    if (jv3Var != null) {
                        jv3Var.h(this.j, new b9c(i6, 256));
                        xz8Var = new xz8(jv3Var, this.a);
                        sparseArray.put(i6, xz8Var);
                    }
                }
                if (this.f && this.g) {
                    j4 = this.h + 8192;
                } else {
                    j4 = 1048576;
                }
                if (lb3Var3.d > j4) {
                    this.e = r3;
                    this.j.D();
                }
            }
            lb3Var3.d(b08Var2.a, r2, 2, r2);
            b08Var2.N(r2);
            int H = b08Var2.H() + 6;
            if (xz8Var == null) {
                lb3Var3.m(H, r2);
                return r2;
            }
            b08Var2.K(H);
            lb3Var3.c(b08Var2.a, r2, H, r2);
            b08Var2.N(6);
            jv3 jv3Var2 = xz8Var.a;
            be1 be1Var = xz8Var.c;
            b08Var2.k(r2, 3, be1Var.b);
            be1Var.l(r2);
            be1Var.n(8);
            xz8Var.d = be1Var.e();
            xz8Var.e = be1Var.e();
            be1Var.n(6);
            b08Var2.k(r2, be1Var.f(8), be1Var.b);
            be1Var.l(r2);
            kvb kvbVar2 = xz8Var.b;
            if (xz8Var.d) {
                be1Var.n(4);
                be1Var.n(r3);
                be1Var.n(r3);
                long f = (be1Var.f(3) << 30) | (be1Var.f(15) << 15) | be1Var.f(15);
                be1Var.n(r3);
                if (!xz8Var.f && xz8Var.e) {
                    be1Var.n(4);
                    be1Var.n(r3);
                    be1Var.n(r3);
                    be1Var.n(r3);
                    kvbVar2.b((be1Var.f(3) << 30) | (be1Var.f(15) << 15) | be1Var.f(15));
                    xz8Var.f = r3;
                }
                j3 = kvbVar2.b(f);
            } else {
                j3 = j;
            }
            jv3Var2.g(4, j3);
            jv3Var2.b(b08Var2);
            jv3Var2.e();
            b08Var2.M(b08Var2.a.length);
            return r2;
        }
    }

    @Override
    public final boolean c(o84 o84Var) {
        byte[] bArr = new byte[14];
        lb3 lb3Var = (lb3) o84Var;
        lb3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            lb3Var.a(bArr[13] & 7, false);
            lb3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        kvb kvbVar = this.a;
        boolean z2 = true;
        if (kvbVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = kvbVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            kvbVar.g(j2);
        }
        zk4 zk4Var = this.i;
        if (zk4Var != null) {
            zk4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                xz8 xz8Var = (xz8) sparseArray.valueAt(i);
                xz8Var.f = false;
                xz8Var.a.d();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        this.j = p84Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ((xz8) sparseArray.valueAt(i)).a.f();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final n84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
