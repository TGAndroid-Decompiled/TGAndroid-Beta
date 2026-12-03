package defpackage;
public final class yr8 {
    public final sp4 a;
    public final long b;

    public yr8(as8 as8Var, sp4 sp4Var) {
        long length;
        long j;
        this.a = sp4Var;
        long length2 = ((as8Var.b.length() + as8Var.a.length()) << 1) + 128;
        f66 f66Var = (f66) sp4Var.b;
        if (f66Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) f66Var.b).length << 2) + 64;
            if (((int[]) f66Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) f66Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
