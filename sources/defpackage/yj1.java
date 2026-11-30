package defpackage;

import java.util.Arrays;
public final class yj1 {
    public final byte a;
    public char[] b;
    public int c;

    public final void a(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = this.b;
        if (cArr.length <= i3) {
            int i4 = i << 1;
            if (i3 < i4) {
                i3 = i4;
            }
            this.b = Arrays.copyOf(cArr, i3);
        }
    }

    public final void b() {
        xj1 xj1Var = xj1.c;
        char[] cArr = this.b;
        xj1Var.getClass();
        cArr.getClass();
        synchronized (xj1Var) {
            int i = xj1Var.b;
            if (cArr.length + i < qs.a) {
                xj1Var.b = i + cArr.length;
                xj1Var.a.addLast(cArr);
            }
        }
    }

    public final void c(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        a(this.c, length);
        str.getChars(0, str.length(), this.b, this.c);
        this.c += length;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return new String(this.b, 0, this.c);
            default:
                return new String(this.b, 0, this.c);
        }
    }
}
