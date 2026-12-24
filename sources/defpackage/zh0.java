package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public abstract class zh0 implements h50 {
    public d50 b;
    public d50 c;
    public d50 d;
    public d50 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public zh0() {
        ByteBuffer byteBuffer = h50.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        d50 d50Var = d50.e;
        this.d = d50Var;
        this.e = d50Var;
        this.b = d50Var;
        this.c = d50Var;
    }

    public d50 a(d50 d50Var) {
        if (d50Var.c == 2) {
            if (d50Var.a == -1) {
                return d50.e;
            }
            return d50Var;
        }
        throw new g50(d50Var);
    }

    @Override
    public boolean c() {
        if (this.h && this.g == h50.a) {
            return true;
        }
        return false;
    }

    @Override
    public ByteBuffer d() {
        ByteBuffer byteBuffer = this.g;
        this.g = h50.a;
        return byteBuffer;
    }

    @Override
    public final void e(f50 f50Var) {
        this.g = h50.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        b();
    }

    @Override
    public final d50 g(d50 d50Var) {
        this.d = d50Var;
        this.e = a(d50Var);
        if (isActive()) {
            return this.e;
        }
        return d50.e;
    }

    @Override
    public final void h() {
        this.h = true;
        j();
    }

    @Override
    public boolean isActive() {
        if (this.e != d50.e) {
            return true;
        }
        return false;
    }

    public final ByteBuffer l(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override
    public final void reset() {
        ByteBuffer byteBuffer = h50.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        d50 d50Var = d50.e;
        this.d = d50Var;
        this.e = d50Var;
        this.b = d50Var;
        this.c = d50Var;
        k();
    }

    public void b() {
    }

    public void j() {
    }

    public void k() {
    }

    @Override
    public long i(long j) {
        return j;
    }
}
