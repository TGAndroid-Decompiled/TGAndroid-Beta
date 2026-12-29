package defpackage;

import java.nio.charset.CharsetEncoder;
public final class yn7 {
    public final int a;
    public final byte b;
    public final boolean c;
    public final int d;
    public final yn7 e;
    public final int f;

    public yn7(String str, int i, int i2, nw3 nw3Var, int i3, yn7 yn7Var) {
        boolean z;
        CharsetEncoder[] charsetEncoderArr = nw3Var.a;
        this.a = i;
        this.b = i2;
        int i4 = 1;
        if (i2 == 1 && str.charAt(i) == 65535) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        this.d = i3;
        this.e = yn7Var;
        if (!z) {
            if (i2 == 2) {
                i4 = str.substring(i, i + 2).getBytes(charsetEncoderArr[i3].charset()).length;
            } else {
                i4 = String.valueOf(str.charAt(i)).getBytes(charsetEncoderArr[i3].charset()).length;
            }
        }
        i4 = (yn7Var != null ? yn7Var.d : 0) != i3 ? i4 + 3 : i4;
        this.f = yn7Var != null ? i4 + yn7Var.f : i4;
    }
}
