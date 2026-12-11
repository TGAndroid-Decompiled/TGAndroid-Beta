package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;
public class zke {
    public static final ike d;
    public final cke a;
    public final Character b;
    public volatile zke c;

    static {
        new oke("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new oke("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new zke("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new zke("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new ike(new cke("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public zke(cke ckeVar, Character ch) {
        this.a = ckeVar;
        if (ch != null) {
            byte[] bArr = ckeVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                ih6.i(ief.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        hef.b(0, i, bArr.length);
        while (i2 < i) {
            cke ckeVar = this.a;
            b(i2, Math.min(ckeVar.f, i - i2), sb, bArr);
            i2 += ckeVar.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        hef.b(i, i + i2, bArr.length);
        cke ckeVar = this.a;
        int i3 = ckeVar.f;
        int i4 = ckeVar.d;
        if (i2 <= i3) {
            int i5 = 0;
            long j = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                j = (j | (bArr[i + i6] & 255)) << 8;
            }
            int i7 = (i2 + 1) << 3;
            while (i5 < (i2 << 3)) {
                sb.append(ckeVar.b[((int) (j >>> ((i7 - i4) - i5))) & ckeVar.c]);
                i5 += i4;
            }
            if (this.b != null) {
                while (i5 < (ckeVar.f << 3)) {
                    sb.append('=');
                    i5 += i4;
                }
                return;
            }
            return;
        }
        dc8.i();
    }

    public final String c(int i, byte[] bArr) {
        hef.b(0, i, bArr.length);
        cke ckeVar = this.a;
        int i2 = ckeVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(ckeVar.e * zff.a(i, i2));
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            k47.b(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zke) {
            zke zkeVar = (zke) obj;
            if (this.a.equals(zkeVar.a) && Objects.equals(this.b, zkeVar.b)) {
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
        cke ckeVar = this.a;
        sb.append(ckeVar);
        if (8 % ckeVar.d != 0) {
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

    public zke(String str, String str2) {
        this(new cke(str, str2.toCharArray()), (Character) '=');
    }
}
