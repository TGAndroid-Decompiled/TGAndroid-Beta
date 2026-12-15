package defpackage;
public final class xd6 {
    public static xx5 a(long j, Object obj) {
        int i;
        xx5 xx5Var = (xx5) jkc.h(j, obj);
        if (!((t3) xx5Var).a) {
            int size = xx5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            u59 j2 = ((u59) xx5Var).j(i);
            jkc.o(j, obj, j2);
            return j2;
        }
        return xx5Var;
    }
}
