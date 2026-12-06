package defpackage;

import java.io.EOFException;
public final class wq3 implements p9c {
    public final byte[] a = new byte[4096];

    @Override
    public final void b(r48 r48Var, int i, int i2) {
        r48Var.O(i);
    }

    @Override
    public final int c(d93 d93Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = d93Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return read;
    }

    @Override
    public final void e(int i, r48 r48Var) {
        pvb.b(this, r48Var, i);
    }

    @Override
    public final int f(d93 d93Var, int i, boolean z) {
        return c(d93Var, i, z);
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void g(or4 or4Var) {
    }

    @Override
    public final void a(long j, int i, int i2, int i3, o9c o9cVar) {
    }
}
