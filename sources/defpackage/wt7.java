package defpackage;

import java.nio.charset.CharsetEncoder;
public final class wt7 {
    public final int a;
    public final byte b;
    public final boolean c;
    public final int d;
    public final wt7 e;
    public final int f;

    public wt7(String str, int i, int i2, nz3 nz3Var, int i3, wt7 wt7Var) {
        boolean z;
        CharsetEncoder[] charsetEncoderArr = nz3Var.a;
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
        this.e = wt7Var;
        if (!z) {
            if (i2 == 2) {
                i4 = str.substring(i, i + 2).getBytes(charsetEncoderArr[i3].charset()).length;
            } else {
                i4 = String.valueOf(str.charAt(i)).getBytes(charsetEncoderArr[i3].charset()).length;
            }
        }
        i4 = (wt7Var != null ? wt7Var.d : 0) != i3 ? i4 + 3 : i4;
        this.f = wt7Var != null ? i4 + wt7Var.f : i4;
    }
}
