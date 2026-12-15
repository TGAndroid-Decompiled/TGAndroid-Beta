package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class xxa implements w30 {
    public float b;
    public float c;
    public s30 d;
    public s30 e;
    public s30 f;
    public s30 g;
    public boolean h;
    public wxa i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override
    public final boolean a() {
        boolean z;
        if (this.n) {
            wxa wxaVar = this.i;
            if (wxaVar != null) {
                if (wxaVar.k >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                m7f.p(z);
                if (wxaVar.i.o() * wxaVar.k * wxaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer b() {
        boolean z;
        wxa wxaVar = this.i;
        if (wxaVar != null) {
            uxa uxaVar = wxaVar.i;
            int i = wxaVar.b;
            boolean z2 = true;
            if (wxaVar.k >= 0) {
                z = true;
            } else {
                z = false;
            }
            m7f.p(z);
            int o = uxaVar.o() * wxaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                if (wxaVar.k < 0) {
                    z2 = false;
                }
                m7f.p(z2);
                int min = Math.min(byteBuffer.remaining() / (uxaVar.o() * i), wxaVar.k);
                uxaVar.b(min, byteBuffer);
                wxaVar.k -= min;
                System.arraycopy(uxaVar.h(), min * i, uxaVar.h(), 0, wxaVar.k * i);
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
                this.i = new wxa(i, i2, f, f2, i3, z);
            } else {
                wxa wxaVar = this.i;
                if (wxaVar != null) {
                    wxaVar.j = 0;
                    wxaVar.k = 0;
                    wxaVar.l = 0;
                    wxaVar.m = 0;
                    wxaVar.n = 0;
                    wxaVar.o = 0;
                    wxaVar.p = 0;
                    wxaVar.q = 0.0d;
                    wxaVar.i.flush();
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
        wxa wxaVar = this.i;
        wxaVar.getClass();
        this.l += byteBuffer.remaining();
        int remaining = byteBuffer.remaining();
        int i = wxaVar.b;
        uxa uxaVar = wxaVar.i;
        int o = remaining / (uxaVar.o() * i);
        uxaVar.p(o);
        uxaVar.a(remaining, byteBuffer);
        wxaVar.j += o;
        wxaVar.b();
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
        wxa wxaVar = this.i;
        if (wxaVar != null) {
            int i2 = wxaVar.j;
            float f = wxaVar.c;
            float f2 = wxaVar.d;
            int i3 = wxaVar.k + ((int) (((((((i2 - i) / (f / f2)) + wxaVar.o) + wxaVar.q) + wxaVar.l) / (wxaVar.e * f2)) + 0.5d));
            wxaVar.q = 0.0d;
            uxa uxaVar = wxaVar.i;
            int i4 = wxaVar.h << 1;
            uxaVar.p(i2 + i4);
            uxaVar.c(i2 * wxaVar.b, i4);
            wxaVar.j += i4;
            wxaVar.b();
            if (wxaVar.k > i3) {
                wxaVar.k = Math.max(i3, 0);
            }
            wxaVar.j = 0;
            wxaVar.o = 0;
            wxaVar.l = 0;
        }
        this.n = true;
    }

    @Override
    public final long g(long j) {
        if (this.m >= 1024) {
            long j2 = this.l;
            wxa wxaVar = this.i;
            wxaVar.getClass();
            long o = j2 - (wxaVar.i.o() * (wxaVar.j * wxaVar.b));
            int i = this.g.a;
            int i2 = this.f.a;
            long j3 = this.m;
            if (i == i2) {
                return pmc.b0(j, j3, o, RoundingMode.DOWN);
            }
            return pmc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
