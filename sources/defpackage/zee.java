package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class zee {
    public static final iee d;
    public final cee a;
    public final Character b;
    public volatile zee c;

    static {
        new oee("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new oee("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new zee("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new zee("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new iee(new cee("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public zee(cee ceeVar, Character ch) {
        this.a = ceeVar;
        if (ch != null) {
            byte[] bArr = ceeVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                kr5.i(b8f.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        a8f.b(0, i, bArr.length);
        while (i2 < i) {
            cee ceeVar = this.a;
            b(i2, Math.min(ceeVar.f, i - i2), sb, bArr);
            i2 += ceeVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        a8f.b(i, i + i2, bArr.length);
        cee ceeVar = this.a;
        int i3 = ceeVar.f;
        int i4 = ceeVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(ceeVar.b[((int) (j >>> ((i7 - i4) - i5))) & ceeVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (ceeVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        q09.c();
    }

    public final String c(int i, byte[] bArr) {
        a8f.b(0, i, bArr.length);
        cee ceeVar = this.a;
        int i2 = ceeVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(ceeVar.e * r9f.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            l07.e(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zee) {
            zee zeeVar = (zee) obj;
            if (this.a.equals(zeeVar.a) && Objects.equals(this.b, zeeVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ Objects.hashCode(this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        cee ceeVar = this.a;
        sb.append(ceeVar);
        if (8 % ceeVar.d != 0) {
            Character ch = this.b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public zee(String str, String str2) {
        this(new cee(str, str2.toCharArray()), (Character) '=');
    }
}
