package defpackage;

import java.io.EOFException;
public final class ymb implements axe {
    public final axe a;
    public final vmb b;
    public xmb g;
    public dt4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = t7f.b;
    public final z68 c = new z68();

    public ymb(axe axeVar, vmb vmbVar) {
        this.a = axeVar;
        this.b = vmbVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.zwe r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ymb.a(long, int, int, int, zwe):void");
    }

    @Override
    public final void b(z68 z68Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(z68Var, i, i2);
            return;
        }
        h(i);
        z68Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(z83 z83Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(z83Var, i, z);
        }
        h(i);
        int read = z83Var.read(this.f, this.e, i);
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
    public final void e(int i, z68 z68Var) {
        emb.f(this, z68Var, i);
    }

    @Override
    public final int f(z83 z83Var, int i, boolean z) {
        return c(z83Var, i, z);
    }

    @Override
    public final void g(dt4 dt4Var) {
        boolean z;
        xmb xmbVar;
        dt4Var.t.getClass();
        String str = dt4Var.t;
        if (sm7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        boolean equals = dt4Var.equals(this.h);
        vmb vmbVar = this.b;
        if (!equals) {
            this.h = dt4Var;
            if (vmbVar.h(dt4Var)) {
                xmbVar = vmbVar.m(dt4Var);
            } else {
                xmbVar = null;
            }
            this.g = xmbVar;
        }
        xmb xmbVar2 = this.g;
        axe axeVar = this.a;
        if (xmbVar2 == null) {
            axeVar.g(dt4Var);
            return;
        }
        ct4 a = dt4Var.a();
        a.s = sm7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = vmbVar.x(dt4Var);
        emb.u(a, axeVar);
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
