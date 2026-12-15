package defpackage;

import android.net.Uri;
import java.util.Map;
public final class zr5 implements ca3 {
    public final ca3 a;
    public final int b;
    public final e59 c;
    public final byte[] d;
    public int e;

    public zr5(ca3 ca3Var, int i, e59 e59Var) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        k7f.f(z);
        this.a = ca3Var;
        this.b = i;
        this.c = e59Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override
    public final void addTransferListener(bdc bdcVar) {
        bdcVar.getClass();
        this.a.addTransferListener(bdcVar);
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override
    public final long open(ia3 ia3Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        long max;
        int i3 = this.e;
        ca3 ca3Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (ca3Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = ca3Var.read(bArr3, i4, i6);
                        if (read != -1) {
                            i4 += read;
                            i6 -= read;
                        }
                    }
                    while (true) {
                        if (i5 <= 0) {
                            break;
                        } else if (bArr3[i5 - 1] == 0) {
                            i5--;
                        } else {
                            s68 s68Var = new s68(i5, bArr3);
                            e59 e59Var = this.c;
                            if (!e59Var.y) {
                                max = e59Var.s;
                            } else {
                                max = Math.max(e59Var.E.o(true), e59Var.s);
                            }
                            long j = max;
                            int a = s68Var.a();
                            dcc dccVar = e59Var.x;
                            dccVar.getClass();
                            dccVar.e(a, s68Var);
                            dccVar.a(j, 1, a, 0, null);
                            e59Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = ca3Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
