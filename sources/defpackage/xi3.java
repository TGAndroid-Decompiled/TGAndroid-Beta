package defpackage;
public final class xi3 extends zi3 implements Comparable {
    public final boolean H;
    public final boolean e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final int r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public xi3(int i, v5e v5eVar, int i2, wi3 wi3Var, int i3, String str, String str2) {
        super(i, v5eVar, i2);
        boolean z;
        boolean z2;
        tq9 tq9Var;
        int i4;
        int i5;
        int bitCount;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        this.f = de9.c(i3, false);
        int i6 = this.d.e;
        int i7 = wi3Var.C;
        tq9 tq9Var2 = wi3Var.y;
        int i8 = i6 & (~i7);
        if ((i8 & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if ((i8 & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.n = z2;
        if (str2 != null) {
            tq9Var = t06.u(str2);
        } else if (tq9Var2.isEmpty()) {
            tq9Var = t06.u("");
        } else {
            tq9Var = tq9Var2;
        }
        int i9 = 0;
        while (true) {
            if (i9 < tq9Var.d) {
                i4 = bj3.g(this.d, (String) tq9Var.get(i9), wi3Var.D);
                if (i4 > 0) {
                    break;
                }
                i9++;
            } else {
                i4 = 0;
                i9 = Integer.MAX_VALUE;
                break;
            }
        }
        this.r = i9;
        this.s = i4;
        if (str2 != null) {
            i5 = 1088;
        } else {
            i5 = wi3Var.A;
        }
        int i10 = this.d.f;
        qa8 qa8Var = bj3.l;
        if (i10 != 0 && i10 == i5) {
            bitCount = Integer.MAX_VALUE;
        } else {
            bitCount = Integer.bitCount(i10 & i5);
        }
        this.w = bitCount;
        cx4 cx4Var = this.d;
        if ((cx4Var.f & 1088) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.H = z3;
        int f = bj3.f(cx4Var, wi3Var.z);
        this.x = f;
        if (bj3.h(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int g = bj3.g(this.d, str, z4);
        this.y = g;
        if (i4 <= 0 && ((!tq9Var2.isEmpty() || bitCount <= 0) && ((!tq9Var2.isEmpty() || f == Integer.MAX_VALUE) && !this.h && ((!this.n || g <= 0) && !wi3Var.x)))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (de9.c(i3, wi3Var.B0) && z5) {
            z6 = true;
        }
        this.e = z6;
    }

    @Override
    public final int a() {
        return this.e ? 1 : 0;
    }

    @Override
    public final boolean b(zi3 zi3Var) {
        xi3 xi3Var = (xi3) zi3Var;
        return false;
    }

    @Override
    public final int compareTo(xi3 xi3Var) {
        au2 d = au2.a.d(this.f, xi3Var.f);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(xi3Var.r);
        ry7 ry7Var = ry7.b;
        ry7 ry7Var2 = ry7.c;
        au2 c = d.c(valueOf, valueOf2, ry7Var2);
        int i = xi3Var.s;
        int i2 = this.s;
        au2 a = c.a(i2, i);
        int i3 = xi3Var.w;
        int i4 = this.w;
        au2 d2 = a.a(i4, i3).c(Integer.valueOf(this.x), Integer.valueOf(xi3Var.x), ry7Var2).d(this.h, xi3Var.h);
        Boolean valueOf3 = Boolean.valueOf(this.n);
        Boolean valueOf4 = Boolean.valueOf(xi3Var.n);
        if (i2 != 0) {
            ry7Var = ry7Var2;
        }
        au2 a2 = d2.c(valueOf3, valueOf4, ry7Var).a(this.y, xi3Var.y);
        if (i4 == 0) {
            a2 = a2.e(this.H, xi3Var.H);
        }
        return a2.f();
    }
}
