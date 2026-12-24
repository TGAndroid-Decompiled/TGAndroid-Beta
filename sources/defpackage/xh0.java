package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
public final class xh0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public xh0(mp2 mp2Var) {
        this.c = 0;
        Charset charset = l46.a;
        this.d = mp2Var;
        mp2Var.b = this;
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
        if (((mp2) this.d).b() == i) {
            return;
        }
        throw z46.e();
    }

    public final void B(int i) {
        if ((this.a & 7) == i) {
            return;
        }
        throw z46.b();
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
        mp2 mp2Var = (mp2) this.d;
        if (!mp2Var.c() && (i = this.a) != this.b) {
            return mp2Var.x(i);
        }
        return false;
    }

    public final synchronized void E() {
        int max = Math.max(0, ayc.g(this.a, 65536) - this.b);
        int i = this.c;
        if (max >= i) {
            return;
        }
        Arrays.fill((il[]) this.d, max, i, (Object) null);
        this.c = max;
    }

    public final synchronized il a() {
        il ilVar;
        int i = this.b + 1;
        this.b = i;
        int i2 = this.c;
        if (i2 > 0) {
            int i3 = i2 - 1;
            this.c = i3;
            ilVar = ((il[]) this.d)[i3];
            ilVar.getClass();
            ((il[]) this.d)[this.c] = null;
        } else {
            il ilVar2 = new il(0, new byte[65536]);
            il[] ilVarArr = (il[]) this.d;
            if (i > ilVarArr.length) {
                this.d = (il[]) Arrays.copyOf(ilVarArr, ilVarArr.length << 1);
            }
            ilVar = ilVar2;
        }
        return ilVar;
    }

    public final yh0 b() {
        return ((yh0[]) this.d)[this.a];
    }

    public final int c() {
        int i = this.c;
        if (i != 0) {
            this.a = i;
            this.c = 0;
        } else {
            i = ((mp2) this.d).u();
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
            byte[] bArr2 = ((yh0[]) this.d)[i4 / i2].a;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public final void e(Object obj, jca jcaVar, if4 if4Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            jcaVar.i(obj, this, if4Var);
            if (this.a == this.b) {
                return;
            }
            throw new IOException("Failed to parse the message.");
        } finally {
            this.b = i;
        }
    }

    public final void f(Object obj, jca jcaVar, if4 if4Var) {
        mp2 mp2Var = (mp2) this.d;
        int v = mp2Var.v();
        if (mp2Var.a < 100) {
            int e = mp2Var.e(v);
            mp2Var.a++;
            jcaVar.i(obj, this, if4Var);
            mp2Var.a(0);
            mp2Var.a--;
            mp2Var.d(e);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void g(k46 k46Var) {
        int u;
        mp2 mp2Var = (mp2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = mp2Var.b() + mp2Var.v();
                do {
                    k46Var.add(Boolean.valueOf(mp2Var.f()));
                } while (mp2Var.b() < b);
                A(b);
                return;
            }
            throw z46.b();
        }
        do {
            k46Var.add(Boolean.valueOf(mp2Var.f()));
            if (mp2Var.c()) {
                return;
            }
            u = mp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final q81 h() {
        B(2);
        return ((mp2) this.d).g();
    }

    public final void i(k46 k46Var) {
        int u;
        mp2 mp2Var = (mp2) this.d;
        if ((this.a & 7) == 2) {
            do {
                k46Var.add(h());
                if (mp2Var.c()) {
                    return;
                }
                u = mp2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw z46.b();
    }

    public final void j(k46 k46Var) {
        int u;
        mp2 mp2Var = (mp2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = mp2Var.v();
                G(v);
                int b = mp2Var.b() + v;
                do {
                    k46Var.add(Double.valueOf(mp2Var.h()));
                } while (mp2Var.b() < b);
                return;
            }
            throw z46.b();
        }
        do {
            k46Var.add(Double.valueOf(mp2Var.h()));
            if (mp2Var.c()) {
                return;
            }
            u = mp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void k(k46 k46Var) {
        int u;
        mp2 mp2Var = (mp2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = mp2Var.b() + mp2Var.v();
                do {
                    k46Var.add(Integer.valueOf(mp2Var.i()));
                } while (mp2Var.b() < b);
                A(b);
                return;
            }
            throw z46.b();
        }
        do {
            k46Var.add(Integer.valueOf(mp2Var.i()));
            if (mp2Var.c()) {
                return;
            }
            u = mp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final Object l(erd erdVar, Class cls, if4 if4Var) {
        mp2 mp2Var = (mp2) this.d;
        switch (erdVar.ordinal()) {
            case 0:
                B(1);
                return Double.valueOf(mp2Var.h());
            case 1:
                B(5);
                return Float.valueOf(mp2Var.l());
            case 2:
                B(0);
                return Long.valueOf(mp2Var.n());
            case 3:
                B(0);
                return Long.valueOf(mp2Var.w());
            case 4:
                B(0);
                return Integer.valueOf(mp2Var.m());
            case 5:
                B(1);
                return Long.valueOf(mp2Var.k());
            case 6:
                B(5);
                return Integer.valueOf(mp2Var.j());
            case 7:
                B(0);
                return Boolean.valueOf(mp2Var.f());
            case 8:
                B(2);
                return mp2Var.t();
            case 9:
            default:
                wo6.j("unsupported field type.");
                return null;
            case 10:
                B(2);
                jca a = ge9.c.a(cls);
                h45 a2 = a.a();
                f(a2, a, if4Var);
                a.c(a2);
                return a2;
            case 11:
                return h();
            case 12:
                B(0);
                return Integer.valueOf(mp2Var.v());
            case 13:
                B(0);
                return Integer.valueOf(mp2Var.i());
            case 14:
                B(5);
                return Integer.valueOf(mp2Var.o());
            case 15:
                B(1);
                return Long.valueOf(mp2Var.p());
            case 16:
                B(0);
                return Integer.valueOf(mp2Var.q());
            case 17:
                B(0);
                return Long.valueOf(mp2Var.r());
        }
    }

    public final void m(k46 k46Var) {
        int u;
        mp2 mp2Var = (mp2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    k46Var.add(Integer.valueOf(mp2Var.j()));
                    if (!mp2Var.c()) {
                        u = mp2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw z46.b();
        }
        int v = mp2Var.v();
        F(v);
        int b = mp2Var.b() + v;
        do {
            k46Var.add(Integer.valueOf(mp2Var.j()));
        } while (mp2Var.b() < b);
    }

    public final void n(k46 k46Var) {
        int u;
        mp2 mp2Var = (mp2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = mp2Var.v();
                G(v);
                int b = mp2Var.b() + v;
                do {
                    k46Var.add(Long.valueOf(mp2Var.k()));
                } while (mp2Var.b() < b);
                return;
            }
            throw z46.b();
        }
        do {
            k46Var.add(Long.valueOf(mp2Var.k()));
            if (mp2Var.c()) {
                return;
            }
            u = mp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void o(k46 k46Var) {
        int u;
        mp2 mp2Var = (mp2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    k46Var.add(Float.valueOf(mp2Var.l()));
                    if (!mp2Var.c()) {
                        u = mp2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw z46.b();
        }
        int v = mp2Var.v();
        F(v);
        int b = mp2Var.b() + v;
        do {
            k46Var.add(Float.valueOf(mp2Var.l()));
        } while (mp2Var.b() < b);
    }

    public final void p(k46 k46Var) {
        int u;
        mp2 mp2Var = (mp2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = mp2Var.b() + mp2Var.v();
                do {
                    k46Var.add(Integer.valueOf(mp2Var.m()));
                } while (mp2Var.b() < b);
                A(b);
                return;
            }
            throw z46.b();
        }
        do {
            k46Var.add(Integer.valueOf(mp2Var.m()));
            if (mp2Var.c()) {
                return;
            }
            u = mp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void q(k46 k46Var) {
        int u;
        mp2 mp2Var = (mp2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = mp2Var.b() + mp2Var.v();
                do {
                    k46Var.add(Long.valueOf(mp2Var.n()));
                } while (mp2Var.b() < b);
                A(b);
                return;
            }
            throw z46.b();
        }
        do {
            k46Var.add(Long.valueOf(mp2Var.n()));
            if (mp2Var.c()) {
                return;
            }
            u = mp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void r(k46 k46Var) {
        int u;
        mp2 mp2Var = (mp2) this.d;
        int i = this.a & 7;
        if (i != 2) {
            if (i == 5) {
                do {
                    k46Var.add(Integer.valueOf(mp2Var.o()));
                    if (!mp2Var.c()) {
                        u = mp2Var.u();
                    } else {
                        return;
                    }
                } while (u == this.a);
                this.c = u;
                return;
            }
            throw z46.b();
        }
        int v = mp2Var.v();
        F(v);
        int b = mp2Var.b() + v;
        do {
            k46Var.add(Integer.valueOf(mp2Var.o()));
        } while (mp2Var.b() < b);
    }

    public final void s(k46 k46Var) {
        int u;
        mp2 mp2Var = (mp2) this.d;
        int i = this.a & 7;
        if (i != 1) {
            if (i == 2) {
                int v = mp2Var.v();
                G(v);
                int b = mp2Var.b() + v;
                do {
                    k46Var.add(Long.valueOf(mp2Var.p()));
                } while (mp2Var.b() < b);
                return;
            }
            throw z46.b();
        }
        do {
            k46Var.add(Long.valueOf(mp2Var.p()));
            if (mp2Var.c()) {
                return;
            }
            u = mp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void t(k46 k46Var) {
        int u;
        mp2 mp2Var = (mp2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = mp2Var.b() + mp2Var.v();
                do {
                    k46Var.add(Integer.valueOf(mp2Var.q()));
                } while (mp2Var.b() < b);
                A(b);
                return;
            }
            throw z46.b();
        }
        do {
            k46Var.add(Integer.valueOf(mp2Var.q()));
            if (mp2Var.c()) {
                return;
            }
            u = mp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void u(k46 k46Var) {
        int u;
        mp2 mp2Var = (mp2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = mp2Var.b() + mp2Var.v();
                do {
                    k46Var.add(Long.valueOf(mp2Var.r()));
                } while (mp2Var.b() < b);
                A(b);
                return;
            }
            throw z46.b();
        }
        do {
            k46Var.add(Long.valueOf(mp2Var.r()));
            if (mp2Var.c()) {
                return;
            }
            u = mp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void v(k46 k46Var, boolean z) {
        String s;
        int u;
        mp2 mp2Var = (mp2) this.d;
        if ((this.a & 7) == 2) {
            do {
                if (z) {
                    B(2);
                    s = mp2Var.t();
                } else {
                    B(2);
                    s = mp2Var.s();
                }
                k46Var.add(s);
                if (mp2Var.c()) {
                    return;
                }
                u = mp2Var.u();
            } while (u == this.a);
            this.c = u;
            return;
        }
        throw z46.b();
    }

    public final void w(k46 k46Var) {
        int u;
        mp2 mp2Var = (mp2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = mp2Var.b() + mp2Var.v();
                do {
                    k46Var.add(Integer.valueOf(mp2Var.v()));
                } while (mp2Var.b() < b);
                A(b);
                return;
            }
            throw z46.b();
        }
        do {
            k46Var.add(Integer.valueOf(mp2Var.v()));
            if (mp2Var.c()) {
                return;
            }
            u = mp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final void x(k46 k46Var) {
        int u;
        mp2 mp2Var = (mp2) this.d;
        int i = this.a & 7;
        if (i != 0) {
            if (i == 2) {
                int b = mp2Var.b() + mp2Var.v();
                do {
                    k46Var.add(Long.valueOf(mp2Var.w()));
                } while (mp2Var.b() < b);
                A(b);
                return;
            }
            throw z46.b();
        }
        do {
            k46Var.add(Long.valueOf(mp2Var.w()));
            if (mp2Var.c()) {
                return;
            }
            u = mp2Var.u();
        } while (u == this.a);
        this.c = u;
    }

    public final synchronized void y(il ilVar) {
        int i = this.c;
        this.c = i + 1;
        ((il[]) this.d)[i] = ilVar;
        this.b--;
    }

    public final synchronized void z(q11 q11Var) {
        while (q11Var != null) {
            int i = this.c;
            this.c = i + 1;
            il ilVar = (il) q11Var.c;
            ilVar.getClass();
            ((il[]) this.d)[i] = ilVar;
            this.b--;
            q11Var = (q11) q11Var.d;
            if (q11Var == null || ((il) q11Var.c) == null) {
                q11Var = null;
            }
        }
    }

    public xh0() {
        this.c = 0;
        this.d = new il[100];
    }
}
