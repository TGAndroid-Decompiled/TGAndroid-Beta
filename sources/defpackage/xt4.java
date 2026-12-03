package defpackage;
public final class xt4 {
    public final u7c a;
    public v7c d;
    public oe3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public cr4 l;
    public cr4 m;
    public boolean n;
    public final p7c b = new p7c();
    public final c38 c = new c38();
    public final c38 j = new c38(1);
    public final c38 k = new c38();

    public xt4(u7c u7cVar, v7c v7cVar, oe3 oe3Var, cr4 cr4Var) {
        this.a = u7cVar;
        this.d = v7cVar;
        this.e = oe3Var;
        this.m = cr4Var;
        if (jad.e(cr4Var.t)) {
            this.l = cr4Var;
        }
        this.d = v7cVar;
        this.e = oe3Var;
        if (this.l == null) {
            u7cVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i;
        if (!this.n) {
            i = this.d.g[this.f];
        } else if (this.b.j[this.f]) {
            i = 1;
        } else {
            i = 0;
        }
        if (b() != null) {
            return i | 1073741824;
        }
        return i;
    }

    public final o7c b() {
        if (this.n) {
            p7c p7cVar = this.b;
            oe3 oe3Var = p7cVar.a;
            String str = gic.a;
            int i = oe3Var.a;
            o7c o7cVar = p7cVar.m;
            if (o7cVar == null) {
                o7c[] o7cVarArr = this.d.a.n;
                if (o7cVarArr == null) {
                    o7cVar = null;
                } else {
                    o7cVar = o7cVarArr[i];
                }
            }
            if (o7cVar != null && o7cVar.a) {
                return o7cVar;
            }
        }
        return null;
    }

    public final boolean c() {
        this.f++;
        if (!this.n) {
            return false;
        }
        int i = this.g + 1;
        this.g = i;
        int[] iArr = this.b.g;
        int i2 = this.h;
        if (i != iArr[i2]) {
            return true;
        }
        this.h = i2 + 1;
        this.g = 0;
        return false;
    }

    public final int d(int i, int i2) {
        c38 c38Var;
        boolean z;
        boolean z2;
        int i3;
        o7c b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        p7c p7cVar = this.b;
        if (i4 != 0) {
            c38Var = p7cVar.n;
        } else {
            byte[] bArr = b.e;
            String str = gic.a;
            int length = bArr.length;
            c38 c38Var2 = this.k;
            c38Var2.L(length, bArr);
            i4 = bArr.length;
            c38Var = c38Var2;
        }
        int i5 = this.f;
        if (p7cVar.k && p7cVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        c38 c38Var3 = this.j;
        byte[] bArr2 = c38Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        c38Var3.N(0);
        u7c u7cVar = this.a;
        u7cVar.b(c38Var3, 1, 1);
        u7cVar.b(c38Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        c38 c38Var4 = this.c;
        if (!z) {
            c38Var4.K(8);
            byte[] bArr3 = c38Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            u7cVar.b(c38Var4, 8, 1);
            return i4 + 9;
        }
        c38 c38Var5 = p7cVar.n;
        int H = c38Var5.H();
        c38Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            c38Var4.K(i6);
            byte[] bArr4 = c38Var4.a;
            c38Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            c38Var4 = c38Var5;
        }
        u7cVar.b(c38Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        p7c p7cVar = this.b;
        p7cVar.d = 0;
        p7cVar.p = 0L;
        p7cVar.q = false;
        p7cVar.k = false;
        p7cVar.o = false;
        p7cVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
