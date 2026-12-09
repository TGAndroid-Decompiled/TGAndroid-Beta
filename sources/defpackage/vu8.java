package defpackage;
public final class vu8 {
    public final kt4 a;
    public final long b;

    public vu8(xu8 xu8Var, kt4 kt4Var) {
        long length;
        long j;
        this.a = kt4Var;
        long length2 = ((xu8Var.b.length() + xu8Var.a.length()) << 1) + 128;
        c86 c86Var = (c86) kt4Var.b;
        if (c86Var == null) {
            j = 1024;
        } else {
            long length3 = (((int[]) c86Var.b).length << 2) + 64;
            if (((int[]) c86Var.c) == null) {
                length = 0;
            } else {
                length = ((int[]) c86Var.c).length << 2;
            }
            j = length + length3;
        }
        this.b = length2 + j;
    }
}
