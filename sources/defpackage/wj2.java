package defpackage;

import java.io.IOException;
import java.io.InputStream;
public final class wj2 extends InputStream {
    public final ca3 a;
    public final byte[] b = new byte[1];
    public long c;

    public wj2(ca3 ca3Var, ia3 ia3Var) {
        this.a = ca3Var;
        try {
            this.c = ca3Var.open(ia3Var);
        } catch (IOException e) {
            irb.c(e);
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
        ca3 ca3Var = this.a;
        byte[] bArr = this.b;
        int read = ca3Var.read(bArr, 0, 1);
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
