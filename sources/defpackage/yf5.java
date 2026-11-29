package defpackage;
public final class yf5 implements fw3 {
    public final h2a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public y4c j;
    public xf5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final dm7 d = new dm7(7);
    public final dm7 e = new dm7(8);
    public final dm7 f = new dm7(6);
    public long m = -9223372036854775807L;
    public final n08 o = new n08();

    public yf5(h2a h2aVar, boolean z, boolean z2) {
        this.a = h2aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf5.a(int, int, long, long):void");
    }

    @Override
    public final void b(n08 n08Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = ifc.a;
        int i3 = n08Var.b;
        int i4 = n08Var.c;
        byte[] bArr = n08Var.a;
        this.g += n08Var.a();
        this.j.e(n08Var.a(), n08Var);
        while (true) {
            int b = bjd.b(bArr, i3, i4, this.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf5.c(int, int, byte[]):void");
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        bjd.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        xf5 xf5Var = this.k;
        if (xf5Var != null) {
            xf5Var.k = false;
            xf5Var.o = false;
            wf5 wf5Var = xf5Var.n;
            wf5Var.b = false;
            wf5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = ifc.a;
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
    public final void h(j94 j94Var, m9c m9cVar) {
        m9cVar.a();
        m9cVar.b();
        this.i = m9cVar.e;
        m9cVar.b();
        y4c e0 = j94Var.e0(m9cVar.d, 2);
        this.j = e0;
        this.k = new xf5(e0, this.b, this.c);
        this.a.b(j94Var, m9cVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        xf5 xf5Var = this.k;
        boolean z = this.n;
        xf5Var.i = i;
        xf5Var.l = j2;
        xf5Var.j = j;
        xf5Var.s = z;
        if (!xf5Var.b || i != 1) {
            if (xf5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        wf5 wf5Var = xf5Var.m;
        xf5Var.m = xf5Var.n;
        xf5Var.n = wf5Var;
        wf5Var.b = false;
        wf5Var.a = false;
        xf5Var.h = 0;
        xf5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
