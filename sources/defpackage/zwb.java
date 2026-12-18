package defpackage;

import java.io.EOFException;
public final class zwb implements rkc {
    public final rkc a;
    public final wwb b;
    public ywb g;
    public ew4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = ovc.b;
    public final jd8 c = new jd8();

    public zwb(rkc rkcVar, wwb wwbVar) {
        this.a = rkcVar;
        this.b = wwbVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.qkc r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zwb.a(long, int, int, int, qkc):void");
    }

    @Override
    public final void b(jd8 jd8Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(jd8Var, i, i2);
            return;
        }
        h(i);
        jd8Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(ab3 ab3Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(ab3Var, i, z);
        }
        h(i);
        int read = ab3Var.read(this.f, this.e, i);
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
    public final void e(int i, jd8 jd8Var) {
        cyb.d(this, jd8Var, i);
    }

    @Override
    public final int f(ab3 ab3Var, int i, boolean z) {
        return c(ab3Var, i, z);
    }

    @Override
    public final void g(ew4 ew4Var) {
        boolean z;
        ywb ywbVar;
        ew4Var.t.getClass();
        String str = ew4Var.t;
        if (ns7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        boolean equals = ew4Var.equals(this.h);
        wwb wwbVar = this.b;
        if (!equals) {
            this.h = ew4Var;
            if (wwbVar.s(ew4Var)) {
                ywbVar = wwbVar.M(ew4Var);
            } else {
                ywbVar = null;
            }
            this.g = ywbVar;
        }
        ywb ywbVar2 = this.g;
        rkc rkcVar = this.a;
        if (ywbVar2 == null) {
            rkcVar.g(ew4Var);
            return;
        }
        dw4 a = ew4Var.a();
        a.s = ns7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = wwbVar.b1(ew4Var);
        cyb.t(a, rkcVar);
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
