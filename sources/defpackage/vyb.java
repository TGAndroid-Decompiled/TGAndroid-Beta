package defpackage;

import java.io.EOFException;
public final class vyb implements z5e {
    public final z5e a;
    public final syb b;
    public uyb g;
    public cx4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = ghe.b;
    public final te8 c = new te8();

    public vyb(z5e z5eVar, syb sybVar) {
        this.a = z5eVar;
        this.b = sybVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.y5e r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vyb.a(long, int, int, int, y5e):void");
    }

    @Override
    public final void b(te8 te8Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(te8Var, i, i2);
            return;
        }
        h(i);
        te8Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(wb3 wb3Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(wb3Var, i, z);
        }
        h(i);
        int read = wb3Var.read(this.f, this.e, i);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        this.e += read;
        return read;
    }

    @Override
    public final void e(int i, te8 te8Var) {
        ayb.e(this, te8Var, i);
    }

    @Override
    public final int f(wb3 wb3Var, int i, boolean z) {
        return c(wb3Var, i, z);
    }

    @Override
    public final void g(cx4 cx4Var) {
        boolean z;
        uyb uybVar;
        cx4Var.t.getClass();
        String str = cx4Var.t;
        if (vt7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        i4h.f(z);
        boolean equals = cx4Var.equals(this.h);
        syb sybVar = this.b;
        if (!equals) {
            this.h = cx4Var;
            if (sybVar.t(cx4Var)) {
                uybVar = sybVar.Y(cx4Var);
            } else {
                uybVar = null;
            }
            this.g = uybVar;
        }
        uyb uybVar2 = this.g;
        z5e z5eVar = this.a;
        if (uybVar2 == null) {
            z5eVar.g(cx4Var);
            return;
        }
        bx4 a = cx4Var.a();
        a.s = vt7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = sybVar.V0(cx4Var);
        ayb.t(a, z5eVar);
    }

    public final void h(int i) {
        byte[] bArr;
        int length = this.f.length;
        int i2 = this.e;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.d;
        int max = Math.max(i3 << 1, i + i3);
        byte[] bArr2 = this.f;
        if (max <= bArr2.length) {
            bArr = bArr2;
        } else {
            bArr = new byte[max];
        }
        System.arraycopy(bArr2, this.d, bArr, 0, i3);
        this.d = 0;
        this.e = i3;
        this.f = bArr;
    }

    @Override
    public final void d(long j) {
    }
}
