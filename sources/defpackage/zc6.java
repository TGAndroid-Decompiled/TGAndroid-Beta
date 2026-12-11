package defpackage;
public final class zc6 {
    public static zw5 a(long j, Object obj) {
        int i;
        zw5 zw5Var = (zw5) jic.h(j, obj);
        if (!((t3) zw5Var).a) {
            int size = zw5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            p49 j2 = ((p49) zw5Var).j(i);
            jic.o(j, obj, j2);
            return j2;
        }
        return zw5Var;
    }
}
