package defpackage;

import java.io.EOFException;
public final class zq3 implements jac {
    public final byte[] a = new byte[4096];

    @Override
    public final void b(z58 z58Var, int i, int i2) {
        z58Var.O(i);
    }

    @Override
    public final int c(i93 i93Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = i93Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return read;
    }

    @Override
    public final void e(int i, z58 z58Var) {
        kwb.b(this, z58Var, i);
    }

    @Override
    public final int f(i93 i93Var, int i, boolean z) {
        return c(i93Var, i, z);
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void g(ur4 ur4Var) {
    }

    @Override
    public final void a(long j, int i, int i2, int i3, iac iacVar) {
    }
}
