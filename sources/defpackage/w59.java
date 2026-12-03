package defpackage;

import java.io.InputStream;
import java.io.RandomAccessFile;
public final class w59 extends InputStream {
    public int a;
    public int b;
    public final y59 c;

    public w59(y59 y59Var, v59 v59Var) {
        this.c = y59Var;
        this.a = y59Var.d(v59Var.b + 4);
        this.b = v59Var.c;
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
                    y59 y59Var = this.c;
                    int d = y59Var.d(i4);
                    int i5 = d + i2;
                    int i6 = y59Var.b;
                    RandomAccessFile randomAccessFile = y59Var.a;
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
                    this.a = y59Var.d(this.a + i2);
                    this.b -= i2;
                    return i2;
                }
                return -1;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        g7d.j("buffer");
        return 0;
    }

    @Override
    public final int read() {
        y59 y59Var = this.c;
        RandomAccessFile randomAccessFile = y59Var.a;
        if (this.b == 0) {
            return -1;
        }
        randomAccessFile.seek(this.a);
        int read = randomAccessFile.read();
        this.a = y59Var.d(this.a + 1);
        this.b--;
        return read;
    }
}
