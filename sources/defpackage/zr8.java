package defpackage;
public final class zr8 {
    public final tp4 a;
    public final long b;

    public zr8(bs8 bs8Var, tp4 tp4Var) {
        long length;
        long j;
        this.a = tp4Var;
        long length2 = ((bs8Var.b.length() + bs8Var.a.length()) << 1) + 128;
        g66 g66Var = (g66) tp4Var.b;
        if (g66Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) g66Var.b).length << 2) + 64;
            if (((int[]) g66Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) g66Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
