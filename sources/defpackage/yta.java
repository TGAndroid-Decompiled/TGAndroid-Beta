package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class yta implements m30 {
    public float b;
    public float c;
    public i30 d;
    public i30 e;
    public i30 f;
    public i30 g;
    public boolean h;
    public xta i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override
    public final boolean a() {
        boolean z;
        if (this.n) {
            xta xtaVar = this.i;
            if (xtaVar != null) {
                if (xtaVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                v2f.p(z);
                if (xtaVar.i.o() * xtaVar.k * xtaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer b() {
        boolean z;
        xta xtaVar = this.i;
        if (xtaVar != null) {
            vta vtaVar = xtaVar.i;
            int i = xtaVar.b;
            boolean z2 = true;
            if (xtaVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            v2f.p(z);
            int o = vtaVar.o() * xtaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                if (xtaVar.k < 0) {
                    z2 = false;
                }
                v2f.p(z2);
                int min = Math.min(byteBuffer.remaining() / (vtaVar.o() * i), xtaVar.k);
                vtaVar.b(min, byteBuffer);
                xtaVar.k -= min;
                System.arraycopy(vtaVar.h(), min * i, vtaVar.h(), 0, xtaVar.k * i);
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
                this.i = new xta(i, i2, f, f2, i3, z);
            } else {
                xta xtaVar = this.i;
                if (xtaVar != null) {
                    xtaVar.j = 0;
                    xtaVar.k = 0;
                    xtaVar.l = 0;
                    xtaVar.m = 0;
                    xtaVar.n = 0;
                    xtaVar.o = 0;
                    xtaVar.p = 0;
                    xtaVar.q = 0.0d;
                    xtaVar.i.flush();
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
        xta xtaVar = this.i;
        xtaVar.getClass();
        this.l += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = xtaVar.b;
        vta vtaVar = xtaVar.i;
        int o = remaining / (vtaVar.o() * i);
        vtaVar.p(o);
        vtaVar.a(remaining, byteBuffer);
        xtaVar.j += o;
        xtaVar.b();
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
        xta xtaVar = this.i;
        if (xtaVar != null) {
            int i2 = xtaVar.j;
            float f = xtaVar.c;
            float f2 = xtaVar.d;
            int i3 = xtaVar.k + ((int) (((((((i2 - i) / (f / f2)) + xtaVar.o) + xtaVar.q) + xtaVar.l) / (xtaVar.e * f2)) + 0.5d));
            xtaVar.q = 0.0d;
            vta vtaVar = xtaVar.i;
            int i4 = xtaVar.h << 1;
            vtaVar.p(i2 + i4);
            vtaVar.c(i2 * xtaVar.b, i4);
            xtaVar.j += i4;
            xtaVar.b();
            if (xtaVar.k > i3) {
                xtaVar.k = Math.max(i3, 0);
            }
            xtaVar.j = 0;
            xtaVar.o = 0;
            xtaVar.l = 0;
        }
        this.n = true;
    }

    @Override
    public final long g(long j) {
        if (this.m >= 1024) {
            long j2 = this.l;
            xta xtaVar = this.i;
            xtaVar.getClass();
            long o = j2 - (xtaVar.i.o() * (xtaVar.j * xtaVar.b));
            int i = this.g.a;
            int i2 = this.f.a;
            long j3 = this.m;
            if (i == i2) {
                return gic.b0(j, j3, o, RoundingMode.DOWN);
            }
            return gic.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
