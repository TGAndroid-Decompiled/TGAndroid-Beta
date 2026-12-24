package defpackage;
public final class zn7 {
    public final char a;
    public final int b;
    public final zn7 c;
    public final int d;

    public zn7(char c, zv3 zv3Var, int i, zn7 zn7Var) {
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
        this.c = zn7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(zv3Var.a[i].charset()).length;
        }
        if (zn7Var == null) {
            i2 = 0;
        } else {
            i2 = zn7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = zn7Var != null ? length + zn7Var.d : length;
    }
}
