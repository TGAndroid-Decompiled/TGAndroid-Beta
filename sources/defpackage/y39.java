package defpackage;
public final class y39 {
    public final ct4 a;
    public final long b;

    public y39(a49 a49Var, ct4 ct4Var) {
        long length;
        long j;
        this.a = ct4Var;
        long length2 = ((a49Var.b.length() + a49Var.a.length()) << 1) + 128;
        of6 of6Var = (of6) ct4Var.b;
        if (of6Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) of6Var.b).length << 2) + 64;
            if (((int[]) of6Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) of6Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
