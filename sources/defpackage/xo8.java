package defpackage;
public final class xo8 {
    public final rn4 a;
    public final long b;

    public xo8(zo8 zo8Var, rn4 rn4Var) {
        long length;
        long j;
        this.a = rn4Var;
        long length2 = ((zo8Var.b.length() + zo8Var.a.length()) << 1) + 128;
        l36 l36Var = (l36) rn4Var.b;
        if (l36Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) l36Var.b).length << 2) + 64;
            if (((int[]) l36Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) l36Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
