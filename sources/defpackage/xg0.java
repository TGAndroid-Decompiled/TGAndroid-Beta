package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public abstract class xg0 implements l40 {
    public h40 b;
    public h40 c;
    public h40 d;
    public h40 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public xg0() {
        ByteBuffer byteBuffer = l40.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        h40 h40Var = h40.e;
        this.d = h40Var;
        this.e = h40Var;
        this.b = h40Var;
        this.c = h40Var;
    }

    public h40 a(h40 h40Var) {
        if (h40Var.c == 2) {
            if (h40Var.a == -1) {
                return h40.e;
            }
            return h40Var;
        }
        throw new k40(h40Var);
    }

    @Override
    public boolean d() {
        if (this.h && this.g == l40.a) {
            return true;
        }
        return false;
    }

    @Override
    public ByteBuffer e() {
        ByteBuffer byteBuffer = this.g;
        this.g = l40.a;
        return byteBuffer;
    }

    @Override
    public final void f(j40 j40Var) {
        this.g = l40.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        b();
    }

    @Override
    public final h40 h(h40 h40Var) {
        this.d = h40Var;
        this.e = a(h40Var);
        if (isActive()) {
            return this.e;
        }
        return h40.e;
    }

    @Override
    public final void i() {
        this.h = true;
        c();
    }

    @Override
    public boolean isActive() {
        if (this.e != h40.e) {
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
        ByteBuffer byteBuffer = l40.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        h40 h40Var = h40.e;
        this.d = h40Var;
        this.e = h40Var;
        this.b = h40Var;
        this.c = h40Var;
        k();
    }

    public void b() {
    }

    public void c() {
    }

    public void k() {
    }

    @Override
    public long j(long j) {
        return j;
    }
}
