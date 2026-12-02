package defpackage;
public final class zh5 implements dx3 {
    public final z4a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public v7c j;
    public yh5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final ao7 d = new ao7(7);
    public final ao7 e = new ao7(8);
    public final ao7 f = new ao7(6);
    public long m = -9223372036854775807L;
    public final d38 o = new d38();

    public zh5(z4a z4aVar, boolean z, boolean z2) {
        this.a = z4aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zh5.a(int, int, long, long):void");
    }

    @Override
    public final void b(d38 d38Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = hic.a;
        int i3 = d38Var.b;
        int i4 = d38Var.c;
        byte[] bArr = d38Var.a;
        this.g += d38Var.a();
        this.j.e(d38Var.a(), d38Var);
        while (true) {
            int b = lmd.b(bArr, i3, i4, this.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zh5.c(int, int, byte[]):void");
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        lmd.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        yh5 yh5Var = this.k;
        if (yh5Var != null) {
            yh5Var.k = false;
            yh5Var.o = false;
            xh5 xh5Var = yh5Var.n;
            xh5Var.b = false;
            xh5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = hic.a;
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
    public final void h(ha4 ha4Var, jcc jccVar) {
        jccVar.a();
        jccVar.b();
        this.i = jccVar.e;
        jccVar.b();
        v7c e0 = ha4Var.e0(jccVar.d, 2);
        this.j = e0;
        this.k = new yh5(e0, this.b, this.c);
        this.a.b(ha4Var, jccVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        yh5 yh5Var = this.k;
        boolean z = this.n;
        yh5Var.i = i;
        yh5Var.l = j2;
        yh5Var.j = j;
        yh5Var.s = z;
        if (!yh5Var.b || i != 1) {
            if (yh5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        xh5 xh5Var = yh5Var.m;
        yh5Var.m = yh5Var.n;
        yh5Var.n = xh5Var;
        xh5Var.b = false;
        xh5Var.a = false;
        yh5Var.h = 0;
        yh5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
