package defpackage;

import j$.util.Objects;
public class xg0 {
    public static final vg0 d;
    public final ug0 a;
    public final Character b;
    public volatile xg0 c;

    static {
        new wg0("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new wg0("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new xg0("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new xg0("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new vg0(new ug0("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public xg0(ug0 ug0Var, Character ch) {
        boolean z;
        ug0Var.getClass();
        this.a = ug0Var;
        if (ch != null) {
            char charValue = ch.charValue();
            byte[] bArr = ug0Var.g;
            if (charValue < bArr.length && bArr[charValue] != -1) {
                z = false;
                kze.h(z, "Padding character %s was already in alphabet", ch);
                this.b = ch;
            }
        }
        z = true;
        kze.h(z, "Padding character %s was already in alphabet", ch);
        this.b = ch;
    }

    public final void a(int i, int i2, StringBuilder sb, byte[] bArr) {
        boolean z;
        kze.n(i, i + i2, bArr.length);
        ug0 ug0Var = this.a;
        int i3 = ug0Var.f;
        int i4 = ug0Var.d;
        int i5 = 0;
        if (i2 <= i3) {
            z = true;
        } else {
            z = false;
        }
        kze.f(z);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | (bArr[i + i6] & 255)) << 8;
        }
        int i7 = ((i2 + 1) << 3) - i4;
        while (i5 < (i2 << 3)) {
            sb.append(ug0Var.b[((int) (j >>> (i7 - i5))) & ug0Var.c]);
            i5 += i4;
        }
        Character ch = this.b;
        if (ch != null) {
            while (i5 < (ug0Var.f << 3)) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    public void b(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        kze.n(0, i, bArr.length);
        while (i2 < i) {
            ug0 ug0Var = this.a;
            a(i2, Math.min(ug0Var.f, i - i2), sb, bArr);
            i2 += ug0Var.f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xg0) {
            xg0 xg0Var = (xg0) obj;
            if (this.a.equals(xg0Var.a) && Objects.equals(this.b, xg0Var.b)) {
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
        ug0 ug0Var = this.a;
        sb.append(ug0Var);
        if (8 % ug0Var.d != 0) {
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

    public xg0(String str, String str2) {
        this(new ug0(str, str2.toCharArray()), (Character) '=');
    }
}
