package defpackage;

import java.io.EOFException;
public final class yq3 implements dac {
    public final byte[] a = new byte[4096];

    @Override
    public final void b(o58 o58Var, int i, int i2) {
        o58Var.O(i);
    }

    @Override
    public final int c(g93 g93Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = g93Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return read;
    }

    @Override
    public final void e(int i, o58 o58Var) {
        gwb.b(this, o58Var, i);
    }

    @Override
    public final int f(g93 g93Var, int i, boolean z) {
        return c(g93Var, i, z);
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void g(sr4 sr4Var) {
    }

    @Override
    public final void a(long j, int i, int i2, int i3, cac cacVar) {
    }
}
