package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class zta implements m30 {
    public float b;
    public float c;
    public i30 d;
    public i30 e;
    public i30 f;
    public i30 g;
    public boolean h;
    public yta i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override
    public final boolean a() {
        boolean z;
        if (this.n) {
            yta ytaVar = this.i;
            if (ytaVar != null) {
                if (ytaVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                w2f.p(z);
                if (ytaVar.i.o() * ytaVar.k * ytaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer b() {
        boolean z;
        yta ytaVar = this.i;
        if (ytaVar != null) {
            wta wtaVar = ytaVar.i;
            int i = ytaVar.b;
            boolean z2 = true;
            if (ytaVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            w2f.p(z);
            int o = wtaVar.o() * ytaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                if (ytaVar.k < 0) {
                    z2 = false;
                }
                w2f.p(z2);
                int min = Math.min(byteBuffer.remaining() / (wtaVar.o() * i), ytaVar.k);
                wtaVar.b(min, byteBuffer);
                ytaVar.k -= min;
                System.arraycopy(wtaVar.h(), min * i, wtaVar.h(), 0, ytaVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = m30.a;
        return byteBuffer2;
    }

    @Override
    public final void c(k30 k30Var) {
        boolean z;
        if (isActive()) {
            i30 i30Var = this.d;
            this.f = i30Var;
            i30 i30Var2 = this.e;
            this.g = i30Var2;
            if (this.h) {
                int i = i30Var.a;
                int i2 = i30Var.b;
                float f = this.b;
                float f2 = this.c;
                int i3 = i30Var2.a;
                if (i30Var.c == 4) {
                    z = true;
                } else {
                    z = false;
                }
                this.i = new yta(i, i2, f, f2, i3, z);
            } else {
                yta ytaVar = this.i;
                if (ytaVar != null) {
                    ytaVar.j = 0;
                    ytaVar.k = 0;
                    ytaVar.l = 0;
                    ytaVar.m = 0;
                    ytaVar.n = 0;
                    ytaVar.o = 0;
                    ytaVar.p = 0;
                    ytaVar.q = 0.0d;
                    ytaVar.i.flush();
                }
            }
        }
        this.k = m30.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override
    public final void d(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        yta ytaVar = this.i;
        ytaVar.getClass();
        this.l += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = ytaVar.b;
        wta wtaVar = ytaVar.i;
        int o = remaining / (wtaVar.o() * i);
        wtaVar.p(o);
        wtaVar.a(remaining, byteBuffer);
        ytaVar.j += o;
        ytaVar.b();
    }

    @Override
    public final i30 e(i30 i30Var) {
        int i = i30Var.c;
        if (i != 2 && i != 4) {
            throw new l30(i30Var);
        }
        int i2 = i30Var.a;
        this.d = i30Var;
        i30 i30Var2 = new i30(i2, i30Var.b, i);
        this.e = i30Var2;
        this.h = true;
        return i30Var2;
    }

    @Override
    public final void f() {
        int i;
        yta ytaVar = this.i;
        if (ytaVar != null) {
            int i2 = ytaVar.j;
            float f = ytaVar.c;
            float f2 = ytaVar.d;
            int i3 = ytaVar.k + ((int) (((((((i2 - i) / (f / f2)) + ytaVar.o) + ytaVar.q) + ytaVar.l) / (ytaVar.e * f2)) + 0.5d));
            ytaVar.q = 0.0d;
            wta wtaVar = ytaVar.i;
            int i4 = ytaVar.h << 1;
            wtaVar.p(i2 + i4);
            wtaVar.c(i2 * ytaVar.b, i4);
            ytaVar.j += i4;
            ytaVar.b();
            if (ytaVar.k > i3) {
                ytaVar.k = Math.max(i3, 0);
            }
            ytaVar.j = 0;
            ytaVar.o = 0;
            ytaVar.l = 0;
        }
        this.n = true;
    }

    @Override
    public final long g(long j) {
        if (this.m >= 1024) {
            long j2 = this.l;
            yta ytaVar = this.i;
            ytaVar.getClass();
            long o = j2 - (ytaVar.i.o() * (ytaVar.j * ytaVar.b));
            int i = this.g.a;
            int i2 = this.f.a;
            long j3 = this.m;
            if (i == i2) {
                return hic.b0(j, j3, o, RoundingMode.DOWN);
            }
            return hic.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
        i30 i30Var = i30.e;
        this.d = i30Var;
        this.e = i30Var;
        this.f = i30Var;
        this.g = i30Var;
        ByteBuffer byteBuffer = m30.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
