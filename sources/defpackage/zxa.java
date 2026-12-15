package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class zxa implements w30 {
    public float b;
    public float c;
    public s30 d;
    public s30 e;
    public s30 f;
    public s30 g;
    public boolean h;
    public yxa i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override
    public final boolean a() {
        boolean z;
        if (this.n) {
            yxa yxaVar = this.i;
            if (yxaVar != null) {
                if (yxaVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                o7f.p(z);
                if (yxaVar.i.o() * yxaVar.k * yxaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer b() {
        boolean z;
        yxa yxaVar = this.i;
        if (yxaVar != null) {
            wxa wxaVar = yxaVar.i;
            int i = yxaVar.b;
            boolean z2 = true;
            if (yxaVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            o7f.p(z);
            int o = wxaVar.o() * yxaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                if (yxaVar.k < 0) {
                    z2 = false;
                }
                o7f.p(z2);
                int min = Math.min(byteBuffer.remaining() / (wxaVar.o() * i), yxaVar.k);
                wxaVar.b(min, byteBuffer);
                yxaVar.k -= min;
                System.arraycopy(wxaVar.h(), min * i, wxaVar.h(), 0, yxaVar.k * i);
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
                this.i = new yxa(i, i2, f, f2, i3, z);
            } else {
                yxa yxaVar = this.i;
                if (yxaVar != null) {
                    yxaVar.j = 0;
                    yxaVar.k = 0;
                    yxaVar.l = 0;
                    yxaVar.m = 0;
                    yxaVar.n = 0;
                    yxaVar.o = 0;
                    yxaVar.p = 0;
                    yxaVar.q = 0.0d;
                    yxaVar.i.flush();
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
        yxa yxaVar = this.i;
        yxaVar.getClass();
        this.l += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = yxaVar.b;
        wxa wxaVar = yxaVar.i;
        int o = remaining / (wxaVar.o() * i);
        wxaVar.p(o);
        wxaVar.a(remaining, byteBuffer);
        yxaVar.j += o;
        yxaVar.b();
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
        yxa yxaVar = this.i;
        if (yxaVar != null) {
            int i2 = yxaVar.j;
            float f = yxaVar.c;
            float f2 = yxaVar.d;
            int i3 = yxaVar.k + ((int) (((((((i2 - i) / (f / f2)) + yxaVar.o) + yxaVar.q) + yxaVar.l) / (yxaVar.e * f2)) + 0.5d));
            yxaVar.q = 0.0d;
            wxa wxaVar = yxaVar.i;
            int i4 = yxaVar.h << 1;
            wxaVar.p(i2 + i4);
            wxaVar.c(i2 * yxaVar.b, i4);
            yxaVar.j += i4;
            yxaVar.b();
            if (yxaVar.k > i3) {
                yxaVar.k = Math.max(i3, 0);
            }
            yxaVar.j = 0;
            yxaVar.o = 0;
            yxaVar.l = 0;
        }
        this.n = true;
    }

    @Override
    public final long g(long j) {
        if (this.m >= 1024) {
            long j2 = this.l;
            yxa yxaVar = this.i;
            yxaVar.getClass();
            long o = j2 - (yxaVar.i.o() * (yxaVar.j * yxaVar.b));
            int i = this.g.a;
            int i2 = this.f.a;
            long j3 = this.m;
            if (i == i2) {
                return smc.b0(j, j3, o, RoundingMode.DOWN);
            }
            return smc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
