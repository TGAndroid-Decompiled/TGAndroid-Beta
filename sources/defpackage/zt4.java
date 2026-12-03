package defpackage;
public final class zt4 {
    public final v7c a;
    public w7c d;
    public pe3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public er4 l;
    public er4 m;
    public boolean n;
    public final q7c b = new q7c();
    public final d38 c = new d38();
    public final d38 j = new d38(1);
    public final d38 k = new d38();

    public zt4(v7c v7cVar, w7c w7cVar, pe3 pe3Var, er4 er4Var) {
        this.a = v7cVar;
        this.d = w7cVar;
        this.e = pe3Var;
        this.m = er4Var;
        if (jad.e(er4Var.t)) {
            this.l = er4Var;
        }
        this.d = w7cVar;
        this.e = pe3Var;
        if (this.l == null) {
            v7cVar.g(this.m);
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

    public final p7c b() {
        if (this.n) {
            q7c q7cVar = this.b;
            pe3 pe3Var = q7cVar.a;
            String str = hic.a;
            int i = pe3Var.a;
            p7c p7cVar = q7cVar.m;
            if (p7cVar == null) {
                p7c[] p7cVarArr = this.d.a.n;
                if (p7cVarArr == null) {
                    p7cVar = null;
                } else {
                    p7cVar = p7cVarArr[i];
                }
            }
            if (p7cVar != null && p7cVar.a) {
                return p7cVar;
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
        d38 d38Var;
        boolean z;
        boolean z2;
        int i3;
        p7c b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        q7c q7cVar = this.b;
        if (i4 != 0) {
            d38Var = q7cVar.n;
        } else {
            byte[] bArr = b.e;
            String str = hic.a;
            int length = bArr.length;
            d38 d38Var2 = this.k;
            d38Var2.L(length, bArr);
            i4 = bArr.length;
            d38Var = d38Var2;
        }
        int i5 = this.f;
        if (q7cVar.k && q7cVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        d38 d38Var3 = this.j;
        byte[] bArr2 = d38Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        d38Var3.N(0);
        v7c v7cVar = this.a;
        v7cVar.b(d38Var3, 1, 1);
        v7cVar.b(d38Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        d38 d38Var4 = this.c;
        if (!z) {
            d38Var4.K(8);
            byte[] bArr3 = d38Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            v7cVar.b(d38Var4, 8, 1);
            return i4 + 9;
        }
        d38 d38Var5 = q7cVar.n;
        int H = d38Var5.H();
        d38Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            d38Var4.K(i6);
            byte[] bArr4 = d38Var4.a;
            d38Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            d38Var4 = d38Var5;
        }
        v7cVar.b(d38Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        q7c q7cVar = this.b;
        q7cVar.d = 0;
        q7cVar.p = 0L;
        q7cVar.q = false;
        q7cVar.k = false;
        q7cVar.o = false;
        q7cVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
