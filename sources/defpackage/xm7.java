package defpackage;
public final class xm7 {
    public final char a;
    public final int b;
    public final xm7 c;
    public final int d;

    public xm7(char c, yv3 yv3Var, int i, xm7 xm7Var) {
        char c2;
        int length;
        int i2;
        if (c == 65535) {
            c2 = 1000;
        } else {
            c2 = c;
        }
        this.a = c2;
        this.b = i;
        this.c = xm7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(yv3Var.a[i].charset()).length;
        }
        if (xm7Var == null) {
            i2 = 0;
        } else {
            i2 = xm7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = xm7Var != null ? length + xm7Var.d : length;
    }
}
