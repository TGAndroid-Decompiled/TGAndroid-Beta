package defpackage;

import android.net.Uri;
import java.util.Map;
public final class xr5 implements ca3 {
    public final ca3 a;
    public final int b;
    public final b59 c;
    public final byte[] d;
    public int e;

    public xr5(ca3 ca3Var, int i, b59 b59Var) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        a7f.f(z);
        this.a = ca3Var;
        this.b = i;
        this.c = b59Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override
    public final void addTransferListener(ucc uccVar) {
        uccVar.getClass();
        this.a.addTransferListener(uccVar);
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
                            p68 p68Var = new p68(i5, bArr3);
                            b59 b59Var = this.c;
                            if (!b59Var.y) {
                                max = b59Var.s;
                            } else {
                                max = Math.max(b59Var.E.o(true), b59Var.s);
                            }
                            long j = max;
                            int a = p68Var.a();
                            wbc wbcVar = b59Var.x;
                            wbcVar.getClass();
                            wbcVar.e(a, p68Var);
                            wbcVar.a(j, 1, a, 0, null);
                            b59Var.y = true;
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
