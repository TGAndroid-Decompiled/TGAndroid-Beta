package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public abstract class yg0 implements g40 {
    public c40 b;
    public c40 c;
    public c40 d;
    public c40 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public yg0() {
        ByteBuffer byteBuffer = g40.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        c40 c40Var = c40.e;
        this.d = c40Var;
        this.e = c40Var;
        this.b = c40Var;
        this.c = c40Var;
    }

    public c40 a(c40 c40Var) {
        if (c40Var.c == 2) {
            if (c40Var.a == -1) {
                return c40.e;
            }
            return c40Var;
        }
        throw new f40(c40Var);
    }

    @Override
    public boolean c() {
        if (this.h && this.g == g40.a) {
            return true;
        }
        return false;
    }

    @Override
    public ByteBuffer d() {
        ByteBuffer byteBuffer = this.g;
        this.g = g40.a;
        return byteBuffer;
    }

    @Override
    public final void e(e40 e40Var) {
        this.g = g40.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        b();
    }

    @Override
    public final c40 g(c40 c40Var) {
        this.d = c40Var;
        this.e = a(c40Var);
        if (isActive()) {
            return this.e;
        }
        return c40.e;
    }

    @Override
    public final void h() {
        this.h = true;
        j();
    }

    @Override
    public boolean isActive() {
        if (this.e != c40.e) {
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
        ByteBuffer byteBuffer = g40.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        c40 c40Var = c40.e;
        this.d = c40Var;
        this.e = c40Var;
        this.b = c40Var;
        this.c = c40Var;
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
