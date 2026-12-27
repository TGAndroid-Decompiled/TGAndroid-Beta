package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public abstract class wh0 implements f50 {
    public b50 b;
    public b50 c;
    public b50 d;
    public b50 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public wh0() {
        ByteBuffer byteBuffer = f50.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        b50 b50Var = b50.e;
        this.d = b50Var;
        this.e = b50Var;
        this.b = b50Var;
        this.c = b50Var;
    }

    public b50 a(b50 b50Var) {
        if (b50Var.c == 2) {
            if (b50Var.a == -1) {
                return b50.e;
            }
            return b50Var;
        }
        throw new e50(b50Var);
    }

    @Override
    public boolean c() {
        if (this.h && this.g == f50.a) {
            return true;
        }
        return false;
    }

    @Override
    public ByteBuffer d() {
        ByteBuffer byteBuffer = this.g;
        this.g = f50.a;
        return byteBuffer;
    }

    @Override
    public final void e(d50 d50Var) {
        this.g = f50.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        b();
    }

    @Override
    public final b50 g(b50 b50Var) {
        this.d = b50Var;
        this.e = a(b50Var);
        if (isActive()) {
            return this.e;
        }
        return b50.e;
    }

    @Override
    public final void h() {
        this.h = true;
        j();
    }

    @Override
    public boolean isActive() {
        if (this.e != b50.e) {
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
        ByteBuffer byteBuffer = f50.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        b50 b50Var = b50.e;
        this.d = b50Var;
        this.e = b50Var;
        this.b = b50Var;
        this.c = b50Var;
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
