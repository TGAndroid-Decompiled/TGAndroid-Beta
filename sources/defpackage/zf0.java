package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
public final class zf0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public zf0(mm2 mm2Var) {
        this.c = 0;
        Charset charset = jv5.a;
        this.d = mm2Var;
        mm2Var.b = this;
    }

    public static void F(int i) {
        if ((i & 3) == 0) {
            return;
        }
        throw new IOException("Failed to parse the message.");
    }

    public static void G(int i) {
        if ((i & 7) == 0) {
            return;
        }
        throw new IOException("Failed to parse the message.");
    }

    public final void A(int i) {
        if (((mm2) this.d).b() == i) {
            return;
        }
        throw vv5.e();
    }

    public final void B(int i) {
        if ((this.a & 7) == i) {
            return;
        }
        throw vv5.b();
    }

    public final synchronized void C(int i) {
        boolean z;
        if (i < this.a) {
            z = true;
        } else {
            z = false;
        }
        this.a = i;
        if (z) {
            E();
        }
    }

    public final boolean D() {
        int i;
        mm2 mm2Var = (mm2) this.d;
        if (!mm2Var.c() && (i = this.a) != this.b) {
            return mm2Var.x(i);
        }
        return false;
    }

    public final synchronized void E() {
        int max = Math.max(0, gic.g(this.a, 65536) - this.b);
        int i = this.c;
        if (max >= i) {
            return;
        }
        Arrays.fill((uj[]) this.d, max, i, (Object) null);
        this.c = max;
    }

    public final synchronized uj a() {
        uj ujVar;
        int i = this.b + 1;
        this.b = i;
        int i2 = this.c;
        if (i2 > 0) {
            int i3 = i2 - 1;
            this.c = i3;
            ujVar = ((uj[]) this.d)[i3];
            ujVar.getClass();
            ((uj[]) this.d)[this.c] = null;
        } else {
            uj ujVar2 = new uj(0, new byte[65536]);
            uj[] ujVarArr = (uj[]) this.d;
            if (i > ujVarArr.length) {
                this.d = (uj[]) Arrays.copyOf(ujVarArr, ujVarArr.length << 1);
            }
            ujVar = ujVar2;
        }
        return ujVar;
    }

    public final ag0 b() {
        return ((ag0[]) this.d)[this.a];
    }

    public final int c() {
        int i = this.c;
        if (i != 0) {
            this.a = i;
            this.c = 0;
        } else {
            i = ((mm2) this.d).u();
            this.a = i;
        }
        if (i != 0 && i != this.b) {
            return i >>> 3;
        }
        return Integer.MAX_VALUE;
    }

    public final byte[][] d(int i, int i2) {
        int i3 = this.b * i2;
        byte[][] bArr = (byte[][]) Array.newInstance(Byte.TYPE, i3, this.c * i);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = (i3 - i4) - 1;
            byte[] bArr2 = ((ag0[]) this.d)[i4 / i2].a;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public final void e(Object obj, oz9 oz9Var, w94 w94Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            oz9Var.h(obj, this, w94Var);
            if (this.a == this.b) {
                return;
            }
            throw new IOException("Failed to parse the message.");
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, oz9 oz9Var, w94 w94Var) {
        mm2 mm2Var = (mm2) this.d;
        int v = mm2Var.v();
        if (mm2Var.a < 100) {
            int e = mm2Var.e(v);
            mm2Var.a++;
            oz9Var.h(obj, this, w94Var);
            mm2Var.a(0);
            mm2Var.a--;
            mm2Var.d(e);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void g(iv5 iv5Var) {
        int u;
        mm2 mm2Var = (mm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = mm2Var.b() + mm2Var.v();
                do {
                    iv5Var.add(Boolean.valueOf(mm2Var.f()));
                } while (mm2Var.b() < b);
                A(b);
                return;
            }
            throw vv5.b();
        }
        do {
            iv5Var.add(Boolean.valueOf(mm2Var.f()));
            if (mm2Var.c()) {
                return;
            }
            u = mm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final l61 h() {
        B(2);
        return ((mm2) this.d).g();
    }

    public final void i(iv5 iv5Var) {
        int u;
        mm2 mm2Var = (mm2) this.d;
        if ((this.a & 7) == 2) {
            do {
                iv5Var.add(h());
                if (mm2Var.c()) {
                    return;
                }
                u = mm2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw vv5.b();
    }

    public final void j(iv5 iv5Var) {
        int u;
        mm2 mm2Var = (mm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = mm2Var.v();
                G(v);
                int b = mm2Var.b() + v;
                do {
                    iv5Var.add(Double.valueOf(mm2Var.h()));
                } while (mm2Var.b() < b);
                return;
            }
            throw vv5.b();
        }
        do {
            iv5Var.add(Double.valueOf(mm2Var.h()));
            if (mm2Var.c()) {
                return;
            }
            u = mm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void k(iv5 iv5Var) {
        int u;
        mm2 mm2Var = (mm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = mm2Var.b() + mm2Var.v();
                do {
                    iv5Var.add(Integer.valueOf(mm2Var.i()));
                } while (mm2Var.b() < b);
                A(b);
                return;
            }
            throw vv5.b();
        }
        do {
            iv5Var.add(Integer.valueOf(mm2Var.i()));
            if (mm2Var.c()) {
                return;
            }
            u = mm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final Object l(s9d s9dVar, Class cls, w94 w94Var) {
        mm2 mm2Var = (mm2) this.d;
        switch (s9dVar.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(mm2Var.h());
            case 1:
                B(5);
                return Float.valueOf(mm2Var.l());
            case 2:
                B(0);
                return Long.valueOf(mm2Var.n());
            case 3:
                B(0);
                return Long.valueOf(mm2Var.w());
            case 4:
                B(0);
                return Integer.valueOf(mm2Var.m());
            case 5:
                B(1);
                return Long.valueOf(mm2Var.k());
            case 6:
                B(5);
                return Integer.valueOf(mm2Var.j());
            case 7:
                B(0);
                return Boolean.valueOf(mm2Var.f());
            case 8:
                B(2);
                return mm2Var.t();
            case 9:
            default:
                nf6.i("unsupported field type.");
                return null;
            case 10:
                B(2);
                oz9 a = x19.c.a(cls);
                rx4 a2 = a.a();
                f(a2, a, w94Var);
                a.c(a2);
                return a2;
            case 11:
                return h();
            case 12:
                B(0);
                return Integer.valueOf(mm2Var.v());
            case 13:
                B(0);
                return Integer.valueOf(mm2Var.i());
            case 14:
                B(5);
                return Integer.valueOf(mm2Var.o());
            case 15:
                B(1);
                return Long.valueOf(mm2Var.p());
            case 16:
                B(0);
                return Integer.valueOf(mm2Var.q());
            case 17:
                B(0);
                return Long.valueOf(mm2Var.r());
        }
    }

    public final void m(iv5 iv5Var) {
        int u;
        mm2 mm2Var = (mm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    iv5Var.add(Integer.valueOf(mm2Var.j()));
                    if (!mm2Var.c()) {
                        u = mm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw vv5.b();
        }
        int v = mm2Var.v();
        F(v);
        int b = mm2Var.b() + v;
        do {
            iv5Var.add(Integer.valueOf(mm2Var.j()));
        } while (mm2Var.b() < b);
    }

    public final void n(iv5 iv5Var) {
        int u;
        mm2 mm2Var = (mm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = mm2Var.v();
                G(v);
                int b = mm2Var.b() + v;
                do {
                    iv5Var.add(Long.valueOf(mm2Var.k()));
                } while (mm2Var.b() < b);
                return;
            }
            throw vv5.b();
        }
        do {
            iv5Var.add(Long.valueOf(mm2Var.k()));
            if (mm2Var.c()) {
                return;
            }
            u = mm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void o(iv5 iv5Var) {
        int u;
        mm2 mm2Var = (mm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    iv5Var.add(Float.valueOf(mm2Var.l()));
                    if (!mm2Var.c()) {
                        u = mm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw vv5.b();
        }
        int v = mm2Var.v();
        F(v);
        int b = mm2Var.b() + v;
        do {
            iv5Var.add(Float.valueOf(mm2Var.l()));
        } while (mm2Var.b() < b);
    }

    public final void p(iv5 iv5Var) {
        int u;
        mm2 mm2Var = (mm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = mm2Var.b() + mm2Var.v();
                do {
                    iv5Var.add(Integer.valueOf(mm2Var.m()));
                } while (mm2Var.b() < b);
                A(b);
                return;
            }
            throw vv5.b();
        }
        do {
            iv5Var.add(Integer.valueOf(mm2Var.m()));
            if (mm2Var.c()) {
                return;
            }
            u = mm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void q(iv5 iv5Var) {
        int u;
        mm2 mm2Var = (mm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = mm2Var.b() + mm2Var.v();
                do {
                    iv5Var.add(Long.valueOf(mm2Var.n()));
                } while (mm2Var.b() < b);
                A(b);
                return;
            }
            throw vv5.b();
        }
        do {
            iv5Var.add(Long.valueOf(mm2Var.n()));
            if (mm2Var.c()) {
                return;
            }
            u = mm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void r(iv5 iv5Var) {
        int u;
        mm2 mm2Var = (mm2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    iv5Var.add(Integer.valueOf(mm2Var.o()));
                    if (!mm2Var.c()) {
                        u = mm2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw vv5.b();
        }
        int v = mm2Var.v();
        F(v);
        int b = mm2Var.b() + v;
        do {
            iv5Var.add(Integer.valueOf(mm2Var.o()));
        } while (mm2Var.b() < b);
    }

    public final void s(iv5 iv5Var) {
        int u;
        mm2 mm2Var = (mm2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = mm2Var.v();
                G(v);
                int b = mm2Var.b() + v;
                do {
                    iv5Var.add(Long.valueOf(mm2Var.p()));
                } while (mm2Var.b() < b);
                return;
            }
            throw vv5.b();
        }
        do {
            iv5Var.add(Long.valueOf(mm2Var.p()));
            if (mm2Var.c()) {
                return;
            }
            u = mm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void t(iv5 iv5Var) {
        int u;
        mm2 mm2Var = (mm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = mm2Var.b() + mm2Var.v();
                do {
                    iv5Var.add(Integer.valueOf(mm2Var.q()));
                } while (mm2Var.b() < b);
                A(b);
                return;
            }
            throw vv5.b();
        }
        do {
            iv5Var.add(Integer.valueOf(mm2Var.q()));
            if (mm2Var.c()) {
                return;
            }
            u = mm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void u(iv5 iv5Var) {
        int u;
        mm2 mm2Var = (mm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = mm2Var.b() + mm2Var.v();
                do {
                    iv5Var.add(Long.valueOf(mm2Var.r()));
                } while (mm2Var.b() < b);
                A(b);
                return;
            }
            throw vv5.b();
        }
        do {
            iv5Var.add(Long.valueOf(mm2Var.r()));
            if (mm2Var.c()) {
                return;
            }
            u = mm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void v(iv5 iv5Var, boolean z) {
        String s;
        int u;
        mm2 mm2Var = (mm2) this.d;
        if ((this.a & 7) == 2) {
            do {
                if (z) {
                    B(2);
                    s = mm2Var.t();
                } else {
                    B(2);
                    s = mm2Var.s();
                }
                iv5Var.add(s);
                if (mm2Var.c()) {
                    return;
                }
                u = mm2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw vv5.b();
    }

    public final void w(iv5 iv5Var) {
        int u;
        mm2 mm2Var = (mm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = mm2Var.b() + mm2Var.v();
                do {
                    iv5Var.add(Integer.valueOf(mm2Var.v()));
                } while (mm2Var.b() < b);
                A(b);
                return;
            }
            throw vv5.b();
        }
        do {
            iv5Var.add(Integer.valueOf(mm2Var.v()));
            if (mm2Var.c()) {
                return;
            }
            u = mm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void x(iv5 iv5Var) {
        int u;
        mm2 mm2Var = (mm2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = mm2Var.b() + mm2Var.v();
                do {
                    iv5Var.add(Long.valueOf(mm2Var.w()));
                } while (mm2Var.b() < b);
                A(b);
                return;
            }
            throw vv5.b();
        }
        do {
            iv5Var.add(Long.valueOf(mm2Var.w()));
            if (mm2Var.c()) {
                return;
            }
            u = mm2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final synchronized void y(uj ujVar) {
        int i = this.c;
        this.c = i + 1;
        ((uj[]) this.d)[i] = ujVar;
        this.b--;
    }

    public final synchronized void z(rz0 rz0Var) {
        while (rz0Var != null) {
            int i = this.c;
            this.c = i + 1;
            uj ujVar = (uj) rz0Var.c;
            ujVar.getClass();
            ((uj[]) this.d)[i] = ujVar;
            this.b--;
            rz0Var = (rz0) rz0Var.d;
            if (rz0Var == null || ((uj) rz0Var.c) == null) {
                rz0Var = null;
            }
        }
    }

    public zf0() {
        this.c = 0;
        this.d = new uj[100];
    }
}
