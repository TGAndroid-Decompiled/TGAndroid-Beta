package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
public final class yi2 implements tx9, fda, rd6, vd6 {
    public final rx9[] E;
    public final ni2 F;
    public ti2 G;
    public kq4 H;
    public j73 I;
    public long J;
    public long K;
    public int L;
    public ah0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final kq4[] c;
    public final boolean[] d;
    public final vb3 e;
    public final j73 f;
    public final jp h;
    public final qcf n;
    public final v07 r;
    public final z31 s;
    public final ArrayList w;
    public final List x;
    public final rx9 y;

    public yi2(int i, int[] iArr, kq4[] kq4VarArr, vb3 vb3Var, j73 j73Var, v07 v07Var, long j, xs3 xs3Var, us3 us3Var, qcf qcfVar, jp jpVar, boolean z, long j2, ke9 ke9Var) {
        v07 v07Var2;
        this.a = i;
        this.b = iArr;
        this.c = kq4VarArr;
        this.e = vb3Var;
        this.f = j73Var;
        this.h = jpVar;
        this.n = qcfVar;
        if (ke9Var != null) {
            v07Var2 = new v07(ke9Var, (byte) 5);
        } else {
            v07Var2 = new v07("ChunkSampleStream");
        }
        this.r = v07Var2;
        this.s = new z31((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new rx9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        rx9[] rx9VarArr = new rx9[i2];
        xs3Var.getClass();
        rx9 rx9Var = new rx9(v07Var, xs3Var, us3Var);
        this.y = rx9Var;
        iArr2[0] = i;
        rx9VarArr[0] = rx9Var;
        int i3 = 0;
        while (i3 < length) {
            rx9 rx9Var2 = new rx9(v07Var, null, null);
            this.E[i3] = rx9Var2;
            int i4 = i3 + 1;
            rx9VarArr[i4] = rx9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new ni2(iArr2, rx9VarArr, (byte) 8);
        this.J = j;
        this.K = j;
        this.R = Long.MIN_VALUE;
        this.N = z;
        if (z && j2 != -9223372036854775807L) {
            this.N = false;
            this.O = j2 < j;
        }
    }

    public final void A() {
        int B = B(this.y.v(), this.L - 1);
        while (true) {
            int i = this.L;
            if (i <= B) {
                this.L = i + 1;
                ah0 ah0Var = (ah0) this.w.get(i);
                kq4 kq4Var = ah0Var.d;
                if (!kq4Var.equals(this.H)) {
                    this.h.i(this.a, kq4Var, ah0Var.e, ah0Var.f, ah0Var.h);
                }
                this.H = kq4Var;
            } else {
                return;
            }
        }
    }

    public final int B(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.w;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((ah0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }

    public final void C(j73 j73Var) {
        rx9[] rx9VarArr;
        this.I = j73Var;
        rx9 rx9Var = this.y;
        rx9Var.l();
        rs3 rs3Var = rx9Var.h;
        if (rs3Var != null) {
            rs3Var.c(rx9Var.e);
            rx9Var.h = null;
            rx9Var.g = null;
        }
        for (rx9 rx9Var2 : this.E) {
            rx9Var2.l();
            rs3 rs3Var2 = rx9Var2.h;
            if (rs3Var2 != null) {
                rs3Var2.c(rx9Var2.e);
                rx9Var2.h = null;
                rx9Var2.g = null;
            }
        }
        this.r.g0(this);
    }

    @Override
    public final void W0(ud6 ud6Var, long j, long j2, int i) {
        ti2 ti2Var = (ti2) ud6Var;
        od6 od6Var = new od6(ti2Var.a, ti2Var.b, j);
        if (i != 0) {
            a7b a7bVar = ti2Var.r;
            od6Var.d = a7bVar.c;
            od6Var.e = a7bVar.d;
            od6Var.f = j2;
            od6Var.g = a7bVar.b;
        }
        this.h.u(new pd6(od6Var), ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, i);
    }

    @Override
    public final int a() {
        if (this.N) {
            return 2;
        }
        if (this.O) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void b() {
        rx9[] rx9VarArr;
        rx9 rx9Var = this.y;
        rx9Var.G(true);
        rs3 rs3Var = rx9Var.h;
        if (rs3Var != null) {
            rs3Var.c(rx9Var.e);
            rx9Var.h = null;
            rx9Var.g = null;
        }
        for (rx9 rx9Var2 : this.E) {
            rx9Var2.G(true);
            rs3 rs3Var2 = rx9Var2.h;
            if (rs3Var2 != null) {
                rs3Var2.c(rx9Var2.e);
                rx9Var2.h = null;
                rx9Var2.g = null;
            }
        }
        for (tb3 tb3Var : this.e.h) {
            a41 a41Var = tb3Var.a;
            if (a41Var != null) {
                a41Var.a.release();
            }
        }
        j73 j73Var = this.I;
        if (j73Var != null) {
            synchronized (j73Var) {
                tk8 tk8Var = (tk8) j73Var.E.remove(this);
                if (tk8Var != null) {
                    rx9 rx9Var3 = tk8Var.a;
                    rx9Var3.G(true);
                    rs3 rs3Var3 = rx9Var3.h;
                    if (rs3Var3 != null) {
                        rs3Var3.c(null);
                        rx9Var3.h = null;
                        rx9Var3.g = null;
                    }
                }
            }
        }
    }

    @Override
    public final long e() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return v().n;
    }

    @Override
    public final boolean f() {
        return this.r.Z();
    }

    @Override
    public final defpackage.sd6 f2(defpackage.ud6 r28, long r29, long r31, java.io.IOException r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi2.f2(ud6, long, long, java.io.IOException, int):sd6");
    }

    @Override
    public final void g() {
        v07 v07Var = this.r;
        v07Var.g();
        this.y.C();
        if (!v07Var.Z()) {
            vb3 vb3Var = this.e;
            uh0 uh0Var = vb3Var.l;
            if (uh0Var == null) {
                vb3Var.a.g();
                return;
            }
            throw uh0Var;
        }
    }

    @Override
    public final void g0(ud6 ud6Var, long j, long j2) {
        ti2 ti2Var = (ti2) ud6Var;
        this.G = null;
        vb3 vb3Var = this.e;
        tb3[] tb3VarArr = vb3Var.h;
        if (ti2Var instanceof rs5) {
            int e = vb3Var.i.e(((rs5) ti2Var).d);
            tb3 tb3Var = tb3VarArr[e];
            if (tb3Var.d == null) {
                a41 a41Var = tb3Var.a;
                a41Var.getClass();
                ui2 a = a41Var.a();
                if (a != null) {
                    pg9 pg9Var = tb3Var.b;
                    tb3VarArr[e] = new tb3(tb3Var.e, pg9Var, tb3Var.c, tb3Var.a, tb3Var.f, new bi2(a, pg9Var.c, (byte) 1));
                }
            }
        }
        tk8 tk8Var = vb3Var.g;
        if (tk8Var != null) {
            long j3 = tk8Var.d;
            if (j3 == -9223372036854775807L || ti2Var.n > j3) {
                tk8Var.d = ti2Var.n;
            }
            tk8Var.e.h = true;
        }
        od6 od6Var = new od6(ti2Var.a, ti2Var.b, j);
        a7b a7bVar = ti2Var.r;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        this.n.getClass();
        this.h.q(pd6Var, ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n);
        this.f.z(this);
    }

    @Override
    public final boolean i() {
        if (!y() && this.y.A(this.S)) {
            return true;
        }
        return false;
    }

    @Override
    public final int m(long j) {
        boolean z;
        if (!this.P && z()) {
            z = true;
        } else {
            z = false;
        }
        if (y() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        rx9 rx9Var = this.y;
        int x = rx9Var.x(j, z2);
        ah0 ah0Var = this.M;
        if (ah0Var != null) {
            x = Math.min(x, ah0Var.d(0) - rx9Var.v());
        }
        rx9Var.L(x);
        A();
        return x;
    }

    @Override
    public final int p(jl4 jl4Var, ya3 ya3Var, int i) {
        boolean z;
        if (!this.P && z()) {
            z = true;
        } else {
            z = false;
        }
        if (!y() && !z && !this.Q) {
            ah0 ah0Var = this.M;
            rx9 rx9Var = this.y;
            if (ah0Var == null || ah0Var.d(0) > rx9Var.v()) {
                A();
                return rx9Var.F(jl4Var, ya3Var, i, this.S);
            }
            return -3;
        }
        return -3;
    }

    @Override
    public final boolean r(defpackage.de6 r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi2.r(de6):boolean");
    }

    @Override
    public final long s() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.J;
        }
        long j = this.K;
        ah0 v = v();
        if (!v.c()) {
            ArrayList arrayList = this.w;
            if (arrayList.size() > 1) {
                v = (ah0) m00.g(2, arrayList);
            } else {
                v = null;
            }
        }
        if (v != null) {
            j = Math.max(j, v.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override
    public final void t(long j) {
        int size;
        boolean z;
        v07 v07Var = this.r;
        if (!v07Var.V() && !y()) {
            boolean Z = v07Var.Z();
            List list = this.x;
            vb3 vb3Var = this.e;
            boolean z2 = false;
            ArrayList arrayList = this.w;
            if (Z) {
                ti2 ti2Var = this.G;
                ti2Var.getClass();
                boolean z3 = ti2Var instanceof ah0;
                if (!z3 || !x(arrayList.size() - 1)) {
                    long j2 = this.R;
                    if (j2 == Long.MIN_VALUE || ti2Var.h < j2) {
                        if (vb3Var.l == null) {
                            z2 = vb3Var.i.g(j, ti2Var, list);
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    v07Var.w();
                    if (z3) {
                        this.M = (ah0) ti2Var;
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = arrayList.size();
            if (vb3Var.l == null && vb3Var.i.length() >= 2) {
                size = vb3Var.i.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size2, size);
            if (this.R != Long.MIN_VALUE) {
                z = false;
                while (min > 0 && ((ah0) arrayList.get(min - 1)).h >= this.R) {
                    min--;
                    z = true;
                }
            } else {
                z = false;
            }
            if (min < arrayList.size()) {
                x1f.p(!v07Var.Z());
                int size3 = arrayList.size();
                while (true) {
                    if (min < size3) {
                        if (!x(min)) {
                            break;
                        }
                        min++;
                    } else {
                        min = -1;
                        break;
                    }
                }
                if (min != -1) {
                    long j3 = v().n;
                    ah0 u = u(min);
                    if (arrayList.isEmpty()) {
                        this.J = this.K;
                    }
                    this.S = false;
                    this.h.B(u.h, this.a, j3);
                }
            }
            if (z) {
                this.J = -9223372036854775807L;
                this.S = true;
            }
        }
    }

    public final ah0 u(int i) {
        ArrayList arrayList = this.w;
        ah0 ah0Var = (ah0) arrayList.get(i);
        jhc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(ah0Var.d(0));
        while (true) {
            rx9[] rx9VarArr = this.E;
            if (i2 < rx9VarArr.length) {
                rx9 rx9Var = rx9VarArr[i2];
                i2++;
                rx9Var.o(ah0Var.d(i2));
            } else {
                return ah0Var;
            }
        }
    }

    public final ah0 v() {
        return (ah0) m00.g(1, this.w);
    }

    @Override
    public final void w(ud6 ud6Var, long j, long j2, boolean z) {
        ti2 ti2Var = (ti2) ud6Var;
        this.G = null;
        this.M = null;
        od6 od6Var = new od6(ti2Var.a, ti2Var.b, j);
        a7b a7bVar = ti2Var.r;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        this.n.getClass();
        this.h.o(pd6Var, ti2Var.c, this.a, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n);
        if (!z) {
            if (y()) {
                this.y.G(false);
                for (rx9 rx9Var : this.E) {
                    rx9Var.G(false);
                }
            } else if (ti2Var instanceof ah0) {
                ArrayList arrayList = this.w;
                u(arrayList.size() - 1);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
            }
            this.f.z(this);
        }
    }

    public final boolean x(int i) {
        int v;
        ah0 ah0Var = (ah0) this.w.get(i);
        if (this.y.v() <= ah0Var.d(0)) {
            int i2 = 0;
            do {
                rx9[] rx9VarArr = this.E;
                if (i2 >= rx9VarArr.length) {
                    return false;
                }
                v = rx9VarArr[i2].v();
                i2++;
            } while (v <= ah0Var.d(i2));
            return true;
        }
        return true;
    }

    public final boolean y() {
        if (this.J != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final boolean z() {
        if ((this.N || this.O) && !this.S && !this.r.V()) {
            return true;
        }
        return false;
    }
}
