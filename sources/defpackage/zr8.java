package defpackage;
public final class zr8 {
    public final up4 a;
    public final long b;

    public zr8(bs8 bs8Var, up4 up4Var) {
        long length;
        long j;
        this.a = up4Var;
        long length2 = ((bs8Var.b.length() + bs8Var.a.length()) << 1) + 128;
        h66 h66Var = (h66) up4Var.b;
        if (h66Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) h66Var.b).length << 2) + 64;
            if (((int[]) h66Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) h66Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
