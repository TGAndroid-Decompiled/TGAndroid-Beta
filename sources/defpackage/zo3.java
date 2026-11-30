package defpackage;

import java.io.EOFException;
public final class zo3 implements o4c {
    public final byte[] a = new byte[4096];

    @Override
    public final void b(b08 b08Var, int i, int i2) {
        b08Var.O(i);
    }

    @Override
    public final int c(i73 i73Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = i73Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return read;
    }

    @Override
    public final void e(int i, b08 b08Var) {
        mqb.b(this, b08Var, i);
    }

    @Override
    public final int f(i73 i73Var, int i, boolean z) {
        return c(i73Var, i, z);
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void g(ip4 ip4Var) {
    }

    @Override
    public final void a(long j, int i, int i2, int i3, n4c n4cVar) {
    }
}
