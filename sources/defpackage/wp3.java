package defpackage;

import java.io.EOFException;
public final class wp3 implements y4c {
    public final byte[] a = new byte[4096];

    @Override
    public final void b(n08 n08Var, int i, int i2) {
        n08Var.O(i);
    }

    @Override
    public final int c(h83 h83Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = h83Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return read;
    }

    @Override
    public final void e(int i, n08 n08Var) {
        yqb.b(this, n08Var, i);
    }

    @Override
    public final int f(h83 h83Var, int i, boolean z) {
        return c(h83Var, i, z);
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void g(np4 np4Var) {
    }

    @Override
    public final void a(long j, int i, int i2, int i3, x4c x4cVar) {
    }
}
