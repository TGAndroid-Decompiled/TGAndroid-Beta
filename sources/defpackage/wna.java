package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public final class wna implements l40 {
    public long b;
    public long c;
    public h40 d;
    public h40 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public ByteBuffer h;
    public long i;
    public long j;
    public boolean k;

    @Override
    public final boolean d() {
        if (this.k && this.i >= this.j && !this.h.hasRemaining()) {
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer e() {
        boolean z;
        if (this.k && !this.h.hasRemaining()) {
            long j = this.i;
            long j2 = this.j;
            if (j < j2) {
                long j3 = (j2 - j) * this.d.d;
                if (j3 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                a7i.q(z);
                if (this.g.capacity() == 0) {
                    this.g = ByteBuffer.allocateDirect(this.d.d << 12).order(ByteOrder.nativeOrder());
                }
                this.g.clear();
                if (j3 < this.g.capacity()) {
                    this.g.limit((int) j3);
                }
                this.i += this.g.remaining() / this.d.d;
                return this.g;
            }
        }
        ByteBuffer byteBuffer = this.h;
        this.h = l40.a;
        return byteBuffer;
    }

    @Override
    public final void f(j40 j40Var) {
        h40 h40Var = this.e;
        this.d = h40Var;
        long j = this.c;
        this.b = j;
        this.j = pjf.s(h40Var.a, j);
        this.i = 0L;
        ByteBuffer byteBuffer = l40.a;
        this.g = byteBuffer;
        this.f = byteBuffer;
        this.h = byteBuffer;
        boolean z = false;
        this.k = false;
        a7i.q((!isActive() || j40Var.a == 0) ? true : true);
    }

    @Override
    public final void g(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        this.i += byteBuffer.remaining() / this.d.d;
        int remaining = byteBuffer.remaining();
        if (this.f.capacity() < remaining) {
            this.f = ByteBuffer.allocateDirect(remaining).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        this.f.put(byteBuffer).flip();
        this.h = this.f;
    }

    @Override
    public final h40 h(h40 h40Var) {
        if (pjf.P(h40Var.c)) {
            this.e = h40Var;
            return h40Var;
        }
        throw new k40(h40Var);
    }

    @Override
    public final void i() {
        this.k = true;
    }

    @Override
    public final boolean isActive() {
        if (!this.d.equals(h40.e) && this.b != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final void reset() {
        h40 h40Var = h40.e;
        this.e = h40Var;
        this.d = h40Var;
        this.j = 0L;
        this.b = -9223372036854775807L;
        this.c = -9223372036854775807L;
        this.i = 0L;
        ByteBuffer byteBuffer = l40.a;
        this.g = byteBuffer;
        this.f = byteBuffer;
        this.k = false;
    }

    @Override
    public final long j(long j) {
        return j;
    }
}
