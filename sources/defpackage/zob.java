package defpackage;

import java.io.EOFException;
public final class zob implements hcc {
    public final hcc a;
    public final wob b;
    public yob g;
    public is4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = smc.b;
    public final v68 c = new v68();

    public zob(hcc hccVar, wob wobVar) {
        this.a = hccVar;
        this.b = wobVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.gcc r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zob.a(long, int, int, int, gcc):void");
    }

    @Override
    public final void b(v68 v68Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(v68Var, i, i2);
            return;
        }
        h(i);
        v68Var.k(this.e, i, this.f);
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
    public final void e(int i, v68 v68Var) {
        n4c.b(this, v68Var, i);
    }

    @Override
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override
    public final void g(is4 is4Var) {
        boolean z;
        yob yobVar;
        is4Var.t.getClass();
        String str = is4Var.t;
        if (wm7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        o7f.f(z);
        boolean equals = is4Var.equals(this.h);
        wob wobVar = this.b;
        if (!equals) {
            this.h = is4Var;
            if (wobVar.g(is4Var)) {
                yobVar = wobVar.p(is4Var);
            } else {
                yobVar = null;
            }
            this.g = yobVar;
        }
        yob yobVar2 = this.g;
        hcc hccVar = this.a;
        if (yobVar2 == null) {
            hccVar.g(is4Var);
            return;
        }
        hs4 a = is4Var.a();
        a.s = wm7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = wobVar.y(is4Var);
        n4c.v(a, hccVar);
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
