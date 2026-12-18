package defpackage;

import java.io.IOException;
import java.io.InputStream;
public final class zk2 extends InputStream {
    public final ib3 a;
    public final byte[] b = new byte[1];
    public long c;

    public zk2(ib3 ib3Var, ob3 ob3Var) {
        this.a = ib3Var;
        try {
            this.c = ib3Var.open(ob3Var);
        } catch (IOException e) {
            nhc.n(e);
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
        ib3 ib3Var = this.a;
        byte[] bArr = this.b;
        int read = ib3Var.read(bArr, 0, 1);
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
