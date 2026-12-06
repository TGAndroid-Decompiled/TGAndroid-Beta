package defpackage;

import android.net.Uri;
import java.util.Map;
public final class zp5 implements l93 {
    public final l93 a;
    public final int b;
    public final z29 c;
    public final byte[] d;
    public int e;

    public zp5(l93 l93Var, int i, z29 z29Var) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        this.a = l93Var;
        this.b = i;
        this.c = z29Var;
        this.d = new byte[1];
        this.e = i;
    }

    @Override
    public final void addTransferListener(nac nacVar) {
        nacVar.getClass();
        this.a.addTransferListener(nacVar);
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
    public final long open(r93 r93Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        long max;
        int i3 = this.e;
        l93 l93Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.d;
            int i4 = 0;
            if (l93Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int read = l93Var.read(bArr3, i4, i6);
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
                            r48 r48Var = new r48(i5, bArr3);
                            z29 z29Var = this.c;
                            if (!z29Var.y) {
                                max = z29Var.s;
                            } else {
                                max = Math.max(z29Var.E.m(true), z29Var.s);
                            }
                            long j = max;
                            int a = r48Var.a();
                            p9c p9cVar = z29Var.x;
                            p9cVar.getClass();
                            p9cVar.e(a, r48Var);
                            p9cVar.a(j, 1, a, 0, null);
                            z29Var.y = true;
                        }
                    }
                }
                i3 = this.b;
                this.e = i3;
            }
            return -1;
        }
        int read2 = l93Var.read(bArr, i, Math.min(i3, i2));
        if (read2 != -1) {
            this.e -= read2;
        }
        return read2;
    }
}
