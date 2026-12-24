package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class xza implements w30 {
    public float b;
    public float c;
    public s30 d;
    public s30 e;
    public s30 f;
    public s30 g;
    public boolean h;
    public wza i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override
    public final boolean a() {
        boolean z;
        if (this.n) {
            wza wzaVar = this.i;
            if (wzaVar != null) {
                if (wzaVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                vaf.p(z);
                if (wzaVar.i.o() * wzaVar.k * wzaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer b() {
        boolean z;
        wza wzaVar = this.i;
        if (wzaVar != null) {
            uza uzaVar = wzaVar.i;
            int i = wzaVar.b;
            boolean z2 = true;
            if (wzaVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            vaf.p(z);
            int o = uzaVar.o() * wzaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                if (wzaVar.k < 0) {
                    z2 = false;
                }
                vaf.p(z2);
                int min = Math.min(byteBuffer.remaining() / (uzaVar.o() * i), wzaVar.k);
                uzaVar.b(min, byteBuffer);
                wzaVar.k -= min;
                System.arraycopy(uzaVar.h(), min * i, uzaVar.h(), 0, wzaVar.k * i);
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
                this.i = new wza(i, i2, f, f2, i3, z);
            } else {
                wza wzaVar = this.i;
                if (wzaVar != null) {
                    wzaVar.j = 0;
                    wzaVar.k = 0;
                    wzaVar.l = 0;
                    wzaVar.m = 0;
                    wzaVar.n = 0;
                    wzaVar.o = 0;
                    wzaVar.p = 0;
                    wzaVar.q = 0.0d;
                    wzaVar.i.flush();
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
        wza wzaVar = this.i;
        wzaVar.getClass();
        this.l += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = wzaVar.b;
        uza uzaVar = wzaVar.i;
        int o = remaining / (uzaVar.o() * i);
        uzaVar.p(o);
        uzaVar.a(remaining, byteBuffer);
        wzaVar.j += o;
        wzaVar.b();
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
        wza wzaVar = this.i;
        if (wzaVar != null) {
            int i2 = wzaVar.j;
            float f = wzaVar.c;
            float f2 = wzaVar.d;
            int i3 = wzaVar.k + ((int) (((((((i2 - i) / (f / f2)) + wzaVar.o) + wzaVar.q) + wzaVar.l) / (wzaVar.e * f2)) + 0.5d));
            wzaVar.q = 0.0d;
            uza uzaVar = wzaVar.i;
            int i4 = wzaVar.h << 1;
            uzaVar.p(i2 + i4);
            uzaVar.c(i2 * wzaVar.b, i4);
            wzaVar.j += i4;
            wzaVar.b();
            if (wzaVar.k > i3) {
                wzaVar.k = Math.max(i3, 0);
            }
            wzaVar.j = 0;
            wzaVar.o = 0;
            wzaVar.l = 0;
        }
        this.n = true;
    }

    @Override
    public final long g(long j) {
        if (this.m >= 1024) {
            long j2 = this.l;
            wza wzaVar = this.i;
            wzaVar.getClass();
            long o = j2 - (wzaVar.i.o() * (wzaVar.j * wzaVar.b));
            int i = this.g.a;
            int i2 = this.f.a;
            long j3 = this.m;
            if (i == i2) {
                return spc.b0(j, j3, o, RoundingMode.DOWN);
            }
            return spc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
