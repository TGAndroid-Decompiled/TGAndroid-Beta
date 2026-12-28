package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
public final class y0a {
    public final bl2 a;
    public final int b;
    public final z68 c;
    public j01 d;
    public j01 e;
    public j01 f;
    public long g;

    public y0a(bl2 bl2Var) {
        this.a = bl2Var;
        synchronized (bl2Var) {
            ((ve3) bl2Var.d).c.getClass();
        }
        this.b = 65536;
        this.c = new z68(32);
        j01 j01Var = new j01(0L, 65536);
        this.d = j01Var;
        this.e = j01Var;
        this.f = j01Var;
    }

    public static j01 d(j01 j01Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= j01Var.b) {
            j01Var = (j01) j01Var.d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (j01Var.b - j));
            tk tkVar = (tk) j01Var.c;
            byteBuffer.put(tkVar.a, ((int) (j - j01Var.a)) + tkVar.b, min);
            i -= min;
            j += min;
            if (j == j01Var.b) {
                j01Var = (j01) j01Var.d;
            }
        }
        return j01Var;
    }

    public static j01 e(j01 j01Var, long j, byte[] bArr, int i) {
        while (j >= j01Var.b) {
            j01Var = (j01) j01Var.d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (j01Var.b - j));
            tk tkVar = (tk) j01Var.c;
            System.arraycopy(tkVar.a, ((int) (j - j01Var.a)) + tkVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == j01Var.b) {
                j01Var = (j01) j01Var.d;
            }
        }
        return j01Var;
    }

    public static j01 f(j01 j01Var, wb3 wb3Var, hf1 hf1Var, z68 z68Var) {
        boolean z;
        if (wb3Var.getFlag(1073741824)) {
            long j = hf1Var.b;
            int i = 1;
            z68Var.K(1);
            j01 e = e(j01Var, j, z68Var.a, 1);
            long j2 = j + 1;
            byte b = z68Var.a[0];
            if ((b & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = b & Byte.MAX_VALUE;
            d63 d63Var = wb3Var.b;
            byte[] bArr = d63Var.a;
            if (bArr == null) {
                d63Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            j01Var = e(e, j2, d63Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                z68Var.K(2);
                j01Var = e(j01Var, j3, z68Var.a, 2);
                j3 += 2;
                i = z68Var.H();
            }
            int[] iArr = d63Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = d63Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                z68Var.K(i3);
                j01Var = e(j01Var, j3, z68Var.a, i3);
                j3 += i3;
                z68Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = z68Var.H();
                    iArr2[i4] = z68Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = hf1Var.a - ((int) (j3 - hf1Var.b));
            }
            zwe zweVar = (zwe) hf1Var.c;
            String str = t7f.a;
            byte[] bArr2 = zweVar.b;
            byte[] bArr3 = d63Var.a;
            byte b2 = zweVar.a;
            int i5 = zweVar.c;
            int i6 = zweVar.d;
            d63Var.f = i;
            d63Var.d = iArr;
            d63Var.e = iArr2;
            d63Var.b = bArr2;
            d63Var.a = bArr3;
            d63Var.c = b2;
            d63Var.g = i5;
            d63Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = d63Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                c63 c63Var = d63Var.j;
                c63Var.getClass();
                c63Var.a(i5, i6);
            }
            long j4 = hf1Var.b;
            int i7 = (int) (j3 - j4);
            hf1Var.b = j4 + i7;
            hf1Var.a -= i7;
        }
        if (wb3Var.hasSupplementalData()) {
            z68Var.K(4);
            j01 e2 = e(j01Var, hf1Var.b, z68Var.a, 4);
            int E = z68Var.E();
            hf1Var.b += 4;
            hf1Var.a -= 4;
            wb3Var.b(E);
            j01 d = d(e2, hf1Var.b, wb3Var.c, E);
            hf1Var.b += E;
            int i8 = hf1Var.a - E;
            hf1Var.a = i8;
            ByteBuffer byteBuffer = wb3Var.f;
            if (byteBuffer != null && byteBuffer.capacity() >= i8) {
                wb3Var.f.clear();
            } else {
                wb3Var.f = ByteBuffer.allocate(i8);
            }
            return d(d, hf1Var.b, wb3Var.f, hf1Var.a);
        }
        wb3Var.b(hf1Var.a);
        return d(j01Var, hf1Var.b, wb3Var.c, hf1Var.a);
    }

    public final void a(j01 j01Var) {
        if (((tk) j01Var.c) == null) {
            return;
        }
        bl2 bl2Var = this.a;
        synchronized (bl2Var) {
            ((ve3) bl2Var.d).c.z(j01Var);
            j01 j01Var2 = j01Var;
            while (j01Var2 != null) {
                tk tkVar = (tk) j01Var2.c;
                tkVar.getClass();
                bl2Var.G(tkVar);
                j01Var2 = (j01) j01Var2.d;
                if (j01Var2 == null || ((tk) j01Var2.c) == null) {
                    j01Var2 = null;
                }
            }
        }
        j01Var.c = null;
        j01Var.d = null;
    }

    public final void b(long j) {
        j01 j01Var;
        if (j != -1) {
            while (true) {
                j01Var = this.d;
                if (j < j01Var.b) {
                    break;
                }
                bl2 bl2Var = this.a;
                tk tkVar = (tk) j01Var.c;
                synchronized (bl2Var) {
                    ((ve3) bl2Var.d).c.y(tkVar);
                    bl2Var.G(tkVar);
                }
                j01 j01Var2 = this.d;
                j01Var2.c = null;
                j01Var2.d = null;
                this.d = (j01) j01Var2.d;
            }
            if (this.e.a < j01Var.a) {
                this.e = j01Var;
            }
        }
    }

    public final int c(int i) {
        tk a;
        j01 j01Var = this.f;
        if (((tk) j01Var.c) == null) {
            bl2 bl2Var = this.a;
            synchronized (bl2Var) {
                a = ((ve3) bl2Var.d).c.a();
                ((HashMap) bl2Var.b).put(a, (uo8) bl2Var.c);
                ue3 ue3Var = (ue3) ((ve3) bl2Var.d).p.get((uo8) bl2Var.c);
                if (ue3Var != null) {
                    ue3Var.a();
                }
            }
            j01 j01Var2 = new j01(this.f.b, this.b);
            j01Var.c = a;
            j01Var.d = j01Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
