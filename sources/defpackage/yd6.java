package defpackage;
public final class yd6 {
    public static yx5 a(long j, Object obj) {
        int i;
        yx5 yx5Var = (yx5) lkc.h(j, obj);
        if (!((t3) yx5Var).a) {
            int size = yx5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            v59 j2 = ((v59) yx5Var).j(i);
            lkc.o(j, obj, j2);
            return j2;
        }
        return yx5Var;
    }
}
