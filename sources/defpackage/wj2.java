package defpackage;

import java.io.IOException;
import java.io.InputStream;
public final class wj2 extends InputStream {
    public final x93 a;
    public final byte[] b = new byte[1];
    public long c;

    public wj2(x93 x93Var, da3 da3Var) {
        this.a = x93Var;
        try {
            this.c = x93Var.open(da3Var);
        } catch (IOException e) {
            cub.c(e);
            throw null;
        }
    }

    @Override
    public final int available() {
        return (int) this.c;
    }

    @Override
    public final void close() {
        this.a.close();
    }

    @Override
    public final int read() {
        x93 x93Var = this.a;
        byte[] bArr = this.b;
        int read = x93Var.read(bArr, 0, 1);
        this.c--;
        if (read == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int read = this.a.read(bArr, i, i2);
        this.c -= read;
        return read;
    }
}
