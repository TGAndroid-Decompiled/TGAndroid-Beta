package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;
public abstract class xhh {
    public static final void b(xhh xhhVar, byte[] bArr, int i) {
        try {
            y6g y6gVar = new y6g(i, bArr);
            xhhVar.a(y6gVar);
            ByteBuffer byteBuffer = (ByteBuffer) y6gVar.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            v8f.h("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(y6g y6gVar);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        cqh cqhVar = (cqh) this;
        String str = cqhVar.x;
        String str2 = cqhVar.r;
        String str3 = cqhVar.n;
        String str4 = cqhVar.h;
        byte[] bArr = cqhVar.e;
        long j = cqhVar.a;
        int i4 = 0;
        if (j != 0) {
            i = y6g.l(j) + y6g.m(1);
        } else {
            i = 0;
        }
        hqh[] hqhVarArr = cqhVar.d;
        if (hqhVarArr != null && hqhVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                hqh[] hqhVarArr2 = cqhVar.d;
                if (i5 >= hqhVarArr2.length) {
                    break;
                }
                hqh hqhVar = hqhVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = zxg.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += y6g.n(bArr.length) + bArr.length + y6g.m(4);
        }
        if (!Arrays.equals(cqhVar.f, bArr2)) {
            byte[] bArr3 = cqhVar.f;
            i += y6g.n(bArr3.length) + bArr3.length + y6g.m(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += y6g.g(8, str4);
        }
        int i6 = cqhVar.c;
        if (i6 != 0) {
            int m = y6g.m(11);
            if (i6 >= 0) {
                i3 = y6g.n(i6);
            } else {
                i3 = 10;
            }
            i += i3 + m;
        }
        if (str3 != null && !str3.equals("")) {
            i += y6g.g(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += y6g.g(14, str2);
        }
        long j2 = cqhVar.s;
        if (j2 != 180000) {
            i += y6g.l((j2 << 1) ^ (j2 >> 63)) + y6g.m(15);
        }
        long j3 = cqhVar.b;
        if (j3 != 0) {
            i += y6g.l(j3) + y6g.m(17);
        }
        if (!Arrays.equals(cqhVar.w, bArr2)) {
            byte[] bArr4 = cqhVar.w;
            i += y6g.n(bArr4.length) + bArr4.length + y6g.m(18);
        }
        int[] iArr2 = cqhVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = cqhVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = y6g.n(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += y6g.g(24, str);
        }
        if (cqhVar.H) {
            return y6g.m(25) + 1 + i;
        }
        return i;
    }

    public final xhh d() {
        xhh xhhVar = (xhh) super.clone();
        Object obj = vih.a;
        return xhhVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            kki.a(null, this, new StringBuffer(), stringBuffer);
            return stringBuffer.toString();
        } catch (IllegalAccessException e) {
            valueOf = String.valueOf(e.getMessage());
            if (valueOf.length() == 0) {
                return new String("Error printing proto: ");
            }
            return "Error printing proto: ".concat(valueOf);
        } catch (InvocationTargetException e2) {
            valueOf = String.valueOf(e2.getMessage());
            if (valueOf.length() == 0) {
                return new String("Error printing proto: ");
            }
            return "Error printing proto: ".concat(valueOf);
        }
    }
}
