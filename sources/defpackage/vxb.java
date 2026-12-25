package defpackage;

import java.io.EOFException;
public final class vxb implements llc {
    public final llc a;
    public final sxb b;
    public uxb g;
    public gx4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = swc.b;
    public final yd8 c = new yd8();

    public vxb(llc llcVar, sxb sxbVar) {
        this.a = llcVar;
        this.b = sxbVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.klc r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vxb.a(long, int, int, int, klc):void");
    }

    @Override
    public final void b(yd8 yd8Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(yd8Var, i, i2);
            return;
        }
        h(i);
        yd8Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(cc3 cc3Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(cc3Var, i, z);
        }
        h(i);
        int read = cc3Var.read(this.f, this.e, i);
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
    public final void e(int i, yd8 yd8Var) {
        bxb.e(this, yd8Var, i);
    }

    @Override
    public final int f(cc3 cc3Var, int i, boolean z) {
        return c(cc3Var, i, z);
    }

    @Override
    public final void g(gx4 gx4Var) {
        boolean z;
        uxb uxbVar;
        gx4Var.t.getClass();
        String str = gx4Var.t;
        if (lt7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        boolean equals = gx4Var.equals(this.h);
        sxb sxbVar = this.b;
        if (!equals) {
            this.h = gx4Var;
            if (sxbVar.t(gx4Var)) {
                uxbVar = sxbVar.M(gx4Var);
            } else {
                uxbVar = null;
            }
            this.g = uxbVar;
        }
        uxb uxbVar2 = this.g;
        llc llcVar = this.a;
        if (uxbVar2 == null) {
            llcVar.g(gx4Var);
            return;
        }
        fx4 a = gx4Var.a();
        a.s = lt7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = sxbVar.V0(gx4Var);
        bxb.t(a, llcVar);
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
