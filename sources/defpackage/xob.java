package defpackage;

import java.io.EOFException;
public final class xob implements fcc {
    public final fcc a;
    public final uob b;
    public wob g;
    public is4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = pmc.b;
    public final t68 c = new t68();

    public xob(fcc fccVar, uob uobVar) {
        this.a = fccVar;
        this.b = uobVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.ecc r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xob.a(long, int, int, int, ecc):void");
    }

    @Override
    public final void b(t68 t68Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(t68Var, i, i2);
            return;
        }
        h(i);
        t68Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(u93 u93Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(u93Var, i, z);
        }
        h(i);
        int read = u93Var.read(this.f, this.e, i);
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
    public final void e(int i, t68 t68Var) {
        l4c.b(this, t68Var, i);
    }

    @Override
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override
    public final void g(is4 is4Var) {
        boolean z;
        wob wobVar;
        is4Var.t.getClass();
        String str = is4Var.t;
        if (um7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        m7f.f(z);
        boolean equals = is4Var.equals(this.h);
        uob uobVar = this.b;
        if (!equals) {
            this.h = is4Var;
            if (uobVar.g(is4Var)) {
                wobVar = uobVar.p(is4Var);
            } else {
                wobVar = null;
            }
            this.g = wobVar;
        }
        wob wobVar2 = this.g;
        fcc fccVar = this.a;
        if (wobVar2 == null) {
            fccVar.g(is4Var);
            return;
        }
        hs4 a = is4Var.a();
        a.s = um7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = uobVar.y(is4Var);
        l4c.v(a, fccVar);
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
