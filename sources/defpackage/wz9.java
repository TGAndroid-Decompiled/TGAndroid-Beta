package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class wz9 {
    public final f27 a;
    public final int b;
    public final r48 c;
    public xz0 d;
    public xz0 e;
    public xz0 f;
    public long g;

    public wz9(f27 f27Var) {
        this.a = f27Var;
        synchronized (f27Var) {
            fg0 fg0Var = ((je3) f27Var.d).c;
        }
        this.b = 65536;
        this.c = new r48(32);
        xz0 xz0Var = new xz0(0L, 65536);
        this.d = xz0Var;
        this.e = xz0Var;
        this.f = xz0Var;
    }

    public static xz0 d(xz0 xz0Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= xz0Var.b) {
            xz0Var = (xz0) xz0Var.d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (xz0Var.b - j));
            bk bkVar = (bk) xz0Var.c;
            byteBuffer.put(bkVar.a, ((int) (j - xz0Var.a)) + bkVar.b, min);
            i -= min;
            j += min;
            if (j == xz0Var.b) {
                xz0Var = (xz0) xz0Var.d;
            }
        }
        return xz0Var;
    }

    public static xz0 e(xz0 xz0Var, long j, byte[] bArr, int i) {
        while (j >= xz0Var.b) {
            xz0Var = (xz0) xz0Var.d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (xz0Var.b - j));
            bk bkVar = (bk) xz0Var.c;
            System.arraycopy(bkVar.a, ((int) (j - xz0Var.a)) + bkVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == xz0Var.b) {
                xz0Var = (xz0) xz0Var.d;
            }
        }
        return xz0Var;
    }

    public static xz0 f(xz0 xz0Var, wb3 wb3Var, xe1 xe1Var, r48 r48Var) {
        boolean z;
        if (wb3Var.getFlag(1073741824)) {
            long j = xe1Var.b;
            int i = 1;
            r48Var.K(1);
            xz0 e = e(xz0Var, j, r48Var.a, 1);
            long j2 = j + 1;
            byte b = r48Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            j63 j63Var = wb3Var.b;
            byte[] bArr = j63Var.a;
            if (bArr == null) {
                j63Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            xz0Var = e(e, j2, j63Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                r48Var.K(2);
                xz0Var = e(xz0Var, j3, r48Var.a, 2);
                j3 += 2;
                i = r48Var.H();
            }
            int[] iArr = j63Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = j63Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                r48Var.K(i3);
                xz0Var = e(xz0Var, j3, r48Var.a, i3);
                j3 += i3;
                r48Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = r48Var.H();
                    iArr2[i4] = r48Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = xe1Var.a - ((int) (j3 - xe1Var.b));
            }
            o9c o9cVar = (o9c) xe1Var.c;
            String str = dkc.a;
            byte[] bArr2 = o9cVar.b;
            byte[] bArr3 = j63Var.a;
            byte b2 = o9cVar.a;
            int i5 = o9cVar.c;
            int i6 = o9cVar.d;
            j63Var.f = i;
            j63Var.d = iArr;
            j63Var.e = iArr2;
            j63Var.b = bArr2;
            j63Var.a = bArr3;
            j63Var.c = b2;
            j63Var.g = i5;
            j63Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = j63Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                i63 i63Var = j63Var.j;
                i63Var.getClass();
                i63Var.a(i5, i6);
            }
            long j4 = xe1Var.b;
            int i7 = (int) (j3 - j4);
            xe1Var.b = j4 + i7;
            xe1Var.a -= i7;
        }
        if (wb3Var.hasSupplementalData()) {
            r48Var.K(4);
            xz0 e2 = e(xz0Var, xe1Var.b, r48Var.a, 4);
            int E = r48Var.E();
            xe1Var.b += 4;
            xe1Var.a -= 4;
            wb3Var.c(E);
            xz0 d = d(e2, xe1Var.b, wb3Var.c, E);
            xe1Var.b += E;
            int i8 = xe1Var.a - E;
            xe1Var.a = i8;
            ByteBuffer byteBuffer = wb3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                wb3Var.f.clear();
            } else {
                wb3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, xe1Var.b, wb3Var.f, xe1Var.a);
        }
        wb3Var.c(xe1Var.a);
        return d(xz0Var, xe1Var.b, wb3Var.c, xe1Var.a);
    }

    public final void a(xz0 xz0Var) {
        if (((bk) xz0Var.c) == null) {
            return;
        }
        f27 f27Var = this.a;
        synchronized (f27Var) {
            ((je3) f27Var.d).c.z(xz0Var);
            xz0 xz0Var2 = xz0Var;
            while (xz0Var2 != null) {
                bk bkVar = (bk) xz0Var2.c;
                bkVar.getClass();
                f27Var.g0(bkVar);
                xz0Var2 = (xz0) xz0Var2.d;
                if (xz0Var2 == null || ((bk) xz0Var2.c) == null) {
                    xz0Var2 = null;
                }
            }
        }
        xz0Var.c = null;
        xz0Var.d = null;
    }

    public final void b(long j) {
        xz0 xz0Var;
        if (j != -1) {
            while (true) {
                xz0Var = this.d;
                if (j < xz0Var.b) {
                    break;
                }
                f27 f27Var = this.a;
                bk bkVar = (bk) xz0Var.c;
                synchronized (f27Var) {
                    ((je3) f27Var.d).c.y(bkVar);
                    f27Var.g0(bkVar);
                }
                xz0 xz0Var2 = this.d;
                xz0Var2.c = null;
                xz0Var2.d = null;
                this.d = (xz0) xz0Var2.d;
            }
            if (this.e.a < xz0Var.a) {
                this.e = xz0Var;
            }
        }
    }

    public final int c(int i) {
        bk a;
        xz0 xz0Var = this.f;
        if (((bk) xz0Var.c) == null) {
            f27 f27Var = this.a;
            synchronized (f27Var) {
                a = ((je3) f27Var.d).c.a();
                ((HashMap) f27Var.b).put(a, (cn8) f27Var.c);
                ie3 ie3Var = (ie3) ((je3) f27Var.d).o.get((cn8) f27Var.c);
                if (ie3Var != null) {
                    ie3Var.a();
                }
            }
            xz0 xz0Var2 = new xz0(this.f.b, this.b);
            xz0Var.c = a;
            xz0Var.d = xz0Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
