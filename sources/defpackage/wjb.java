package defpackage;

import java.io.EOFException;
public final class wjb implements c7c {
    public final c7c a;
    public final tjb b;
    public vjb g;
    public jq4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = mhc.b;
    public final n28 c = new n28();

    public wjb(c7c c7cVar, tjb tjbVar) {
        this.a = c7cVar;
        this.b = tjbVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.b7c r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wjb.a(long, int, int, int, b7c):void");
    }

    @Override
    public final void b(n28 n28Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(n28Var, i, i2);
            return;
        }
        h(i);
        n28Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(f83 f83Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(f83Var, i, z);
        }
        h(i);
        int read = f83Var.read(this.f, this.e, i);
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
    public final void e(int i, n28 n28Var) {
        psb.b(this, n28Var, i);
    }

    @Override
    public final int f(f83 f83Var, int i, boolean z) {
        return c(f83Var, i, z);
    }

    @Override
    public final void g(jq4 jq4Var) {
        boolean z;
        vjb vjbVar;
        jq4Var.t.getClass();
        String str = jq4Var.t;
        if (pj7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        y1f.f(z);
        boolean equals = jq4Var.equals(this.h);
        tjb tjbVar = this.b;
        if (!equals) {
            this.h = jq4Var;
            if (tjbVar.i(jq4Var)) {
                vjbVar = tjbVar.v(jq4Var);
            } else {
                vjbVar = null;
            }
            this.g = vjbVar;
        }
        vjb vjbVar2 = this.g;
        c7c c7cVar = this.a;
        if (vjbVar2 == null) {
            c7cVar.g(jq4Var);
            return;
        }
        iq4 a = jq4Var.a();
        a.s = pj7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = tjbVar.B(jq4Var);
        psb.w(a, c7cVar);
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
