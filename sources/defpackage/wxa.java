package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class wxa implements w30 {
    public float b;
    public float c;
    public s30 d;
    public s30 e;
    public s30 f;
    public s30 g;
    public boolean h;
    public vxa i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override
    public final boolean a() {
        boolean z;
        if (this.n) {
            vxa vxaVar = this.i;
            if (vxaVar != null) {
                if (vxaVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                k7f.p(z);
                if (vxaVar.i.o() * vxaVar.k * vxaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer b() {
        boolean z;
        vxa vxaVar = this.i;
        if (vxaVar != null) {
            txa txaVar = vxaVar.i;
            int i = vxaVar.b;
            boolean z2 = true;
            if (vxaVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            k7f.p(z);
            int o = txaVar.o() * vxaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                if (vxaVar.k < 0) {
                    z2 = false;
                }
                k7f.p(z2);
                int min = Math.min(byteBuffer.remaining() / (txaVar.o() * i), vxaVar.k);
                txaVar.b(min, byteBuffer);
                vxaVar.k -= min;
                System.arraycopy(txaVar.h(), min * i, txaVar.h(), 0, vxaVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = w30.a;
        return byteBuffer2;
    }

    @Override
    public final void c(u30 u30Var) {
        boolean z;
        if (isActive()) {
            s30 s30Var = this.d;
            this.f = s30Var;
            s30 s30Var2 = this.e;
            this.g = s30Var2;
            if (this.h) {
                int i = s30Var.a;
                int i2 = s30Var.b;
                float f = this.b;
                float f2 = this.c;
                int i3 = s30Var2.a;
                if (s30Var.c == 4) {
                    z = true;
                } else {
                    z = false;
                }
                this.i = new vxa(i, i2, f, f2, i3, z);
            } else {
                vxa vxaVar = this.i;
                if (vxaVar != null) {
                    vxaVar.j = 0;
                    vxaVar.k = 0;
                    vxaVar.l = 0;
                    vxaVar.m = 0;
                    vxaVar.n = 0;
                    vxaVar.o = 0;
                    vxaVar.p = 0;
                    vxaVar.q = 0.0d;
                    vxaVar.i.flush();
                }
            }
        }
        this.k = w30.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override
    public final void d(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        vxa vxaVar = this.i;
        vxaVar.getClass();
        this.l += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = vxaVar.b;
        txa txaVar = vxaVar.i;
        int o = remaining / (txaVar.o() * i);
        txaVar.p(o);
        txaVar.a(remaining, byteBuffer);
        vxaVar.j += o;
        vxaVar.b();
    }

    @Override
    public final s30 e(s30 s30Var) {
        int i = s30Var.c;
        if (i != 2 && i != 4) {
            throw new v30(s30Var);
        }
        int i2 = s30Var.a;
        this.d = s30Var;
        s30 s30Var2 = new s30(i2, s30Var.b, i);
        this.e = s30Var2;
        this.h = true;
        return s30Var2;
    }

    @Override
    public final void f() {
        int i;
        vxa vxaVar = this.i;
        if (vxaVar != null) {
            int i2 = vxaVar.j;
            float f = vxaVar.c;
            float f2 = vxaVar.d;
            int i3 = vxaVar.k + ((int) (((((((i2 - i) / (f / f2)) + vxaVar.o) + vxaVar.q) + vxaVar.l) / (vxaVar.e * f2)) + 0.5d));
            vxaVar.q = 0.0d;
            txa txaVar = vxaVar.i;
            int i4 = vxaVar.h << 1;
            txaVar.p(i2 + i4);
            txaVar.c(i2 * vxaVar.b, i4);
            vxaVar.j += i4;
            vxaVar.b();
            if (vxaVar.k > i3) {
                vxaVar.k = Math.max(i3, 0);
            }
            vxaVar.j = 0;
            vxaVar.o = 0;
            vxaVar.l = 0;
        }
        this.n = true;
    }

    @Override
    public final long g(long j) {
        if (this.m >= 1024) {
            long j2 = this.l;
            vxa vxaVar = this.i;
            vxaVar.getClass();
            long o = j2 - (vxaVar.i.o() * (vxaVar.j * vxaVar.b));
            int i = this.g.a;
            int i2 = this.f.a;
            long j3 = this.m;
            if (i == i2) {
                return nmc.b0(j, j3, o, RoundingMode.DOWN);
            }
            return nmc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
        }
        return (long) (j / this.b);
    }

    @Override
    public final boolean isActive() {
        if (this.e.a != -1) {
            if (Math.abs(this.b - 1.0f) >= 1.0E-4f || Math.abs(this.c - 1.0f) >= 1.0E-4f || this.e.a != this.d.a) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void reset() {
        this.b = 1.0f;
        this.c = 1.0f;
        s30 s30Var = s30.e;
        this.d = s30Var;
        this.e = s30Var;
        this.f = s30Var;
        this.g = s30Var;
        ByteBuffer byteBuffer = w30.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
