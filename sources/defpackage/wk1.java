package defpackage;

import java.util.Arrays;
public final class wk1 {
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
        vk1 vk1Var = vk1.c;
        char[] cArr = this.b;
        vk1Var.getClass();
        cArr.getClass();
        synchronized (vk1Var) {
            int i = vk1Var.b;
            if (cArr.length + i < rt.a) {
                vk1Var.b = i + cArr.length;
                vk1Var.a.addLast(cArr);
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
