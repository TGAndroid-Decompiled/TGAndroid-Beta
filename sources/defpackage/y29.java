package defpackage;
public final class y29 {
    public final at4 a;
    public final long b;

    public y29(a39 a39Var, at4 at4Var) {
        long length;
        long j;
        this.a = at4Var;
        long length2 = ((a39Var.b.length() + a39Var.a.length()) << 1) + 128;
        lf6 lf6Var = (lf6) at4Var.b;
        if (lf6Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) lf6Var.b).length << 2) + 64;
            if (((int[]) lf6Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) lf6Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
