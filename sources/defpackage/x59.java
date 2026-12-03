package defpackage;

import java.io.InputStream;
import java.io.RandomAccessFile;
public final class x59 extends InputStream {
    public int a;
    public int b;
    public final z59 c;

    public x59(z59 z59Var, w59 w59Var) {
        this.c = z59Var;
        this.a = z59Var.d(w59Var.b + 4);
        this.b = w59Var.c;
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            if ((i | i2) >= 0 && i2 <= bArr.length - i) {
                int i3 = this.b;
                if (i3 > 0) {
                    if (i2 > i3) {
                        i2 = i3;
                    }
                    int i4 = this.a;
                    z59 z59Var = this.c;
                    int d = z59Var.d(i4);
                    int i5 = d + i2;
                    int i6 = z59Var.b;
                    RandomAccessFile randomAccessFile = z59Var.a;
                    if (i5 <= i6) {
                        randomAccessFile.seek(d);
                        randomAccessFile.readFully(bArr, i, i2);
                    } else {
                        int i7 = i6 - d;
                        randomAccessFile.seek(d);
                        randomAccessFile.readFully(bArr, i, i7);
                        randomAccessFile.seek(16L);
                        randomAccessFile.readFully(bArr, i + i7, i2 - i7);
                    }
                    this.a = z59Var.d(this.a + i2);
                    this.b -= i2;
                    return i2;
                }
                return -1;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        h7d.j("buffer");
        return 0;
    }

    @Override
    public final int read() {
        z59 z59Var = this.c;
        RandomAccessFile randomAccessFile = z59Var.a;
        if (this.b == 0) {
            return -1;
        }
        randomAccessFile.seek(this.a);
        int read = randomAccessFile.read();
        this.a = z59Var.d(this.a + 1);
        this.b--;
        return read;
    }
}
