package defpackage;

import android.net.Uri;
import java.util.Map;
public final class xx5 implements kc3 {
    public final kc3 a;
    public final int b;
    public final rc9 c;
    public final byte[] d;
    public int e;

    public xx5(kc3 kc3Var, int i, rc9 rc9Var) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        this.a = kc3Var;
        this.b = i;
        this.c = rc9Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override
    public final void addTransferListener(kmc kmcVar) {
        kmcVar.getClass();
        this.a.addTransferListener(kmcVar);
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
    public final long open(qc3 qc3Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        long max;
        int i3 = this.e;
        kc3 kc3Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (kc3Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = kc3Var.read(bArr3, i4, i6);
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
                            yd8 yd8Var = new yd8(i5, bArr3);
                            rc9 rc9Var = this.c;
                            if (!rc9Var.y) {
                                max = rc9Var.s;
                            } else {
                                max = Math.max(rc9Var.H.o(true), rc9Var.s);
                            }
                            long j = max;
                            int a = yd8Var.a();
                            llc llcVar = rc9Var.x;
                            llcVar.getClass();
                            llcVar.e(a, yd8Var);
                            llcVar.a(j, 1, a, 0, null);
                            rc9Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = kc3Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
