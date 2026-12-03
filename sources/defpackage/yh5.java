package defpackage;
public final class yh5 implements dx3 {
    public final y4a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public u7c j;
    public xh5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final zn7 d = new zn7(7);
    public final zn7 e = new zn7(8);
    public final zn7 f = new zn7(6);
    public long m = -9223372036854775807L;
    public final c38 o = new c38();

    public yh5(y4a y4aVar, boolean z, boolean z2) {
        this.a = y4aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh5.a(int, int, long, long):void");
    }

    @Override
    public final void b(c38 c38Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = gic.a;
        int i3 = c38Var.b;
        int i4 = c38Var.c;
        byte[] bArr = c38Var.a;
        this.g += c38Var.a();
        this.j.e(c38Var.a(), c38Var);
        while (true) {
            int b = kmd.b(bArr, i3, i4, this.h);
            if (b == i4) {
                c(i3, i4, bArr);
                return;
            }
            int i5 = bArr[b + 3] & 31;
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
                c(i3, i6, bArr);
            }
            int i9 = i4 - i6;
            long j = this.g - i9;
            if (i8 < 0) {
                i2 = -i8;
            } else {
                i2 = 0;
            }
            a(i9, i2, j, this.m);
            i(j, i5, this.m);
            i3 = i6 + i7;
        }
    }

    public final void c(int r17, int r18, byte[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh5.c(int, int, byte[]):void");
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        kmd.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        xh5 xh5Var = this.k;
        if (xh5Var != null) {
            xh5Var.k = false;
            xh5Var.o = false;
            wh5 wh5Var = xh5Var.n;
            wh5Var.b = false;
            wh5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = gic.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override
    public final void g(int i, long j) {
        boolean z;
        this.m = j;
        boolean z2 = this.n;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.n = z2 | z;
    }

    @Override
    public final void h(ga4 ga4Var, icc iccVar) {
        iccVar.a();
        iccVar.b();
        this.i = iccVar.e;
        iccVar.b();
        u7c e0 = ga4Var.e0(iccVar.d, 2);
        this.j = e0;
        this.k = new xh5(e0, this.b, this.c);
        this.a.b(ga4Var, iccVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        xh5 xh5Var = this.k;
        boolean z = this.n;
        xh5Var.i = i;
        xh5Var.l = j2;
        xh5Var.j = j;
        xh5Var.s = z;
        if (!xh5Var.b || i != 1) {
            if (xh5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        wh5 wh5Var = xh5Var.m;
        xh5Var.m = xh5Var.n;
        xh5Var.n = wh5Var;
        wh5Var.b = false;
        wh5Var.a = false;
        xh5Var.h = 0;
        xh5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
