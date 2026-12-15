package defpackage;

import java.util.function.ToLongFunction;
public final class zh implements ToLongFunction {
    public final byte a;

    public zh(byte b) {
        this.a = b;
    }

    @Override
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((ab7) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((ox7) obj).e;
            case 3:
                return ((ox7) obj).e;
            case 4:
                ab7 ab7Var = ((pbb) obj).b;
                if (ab7Var == null) {
                    return 0L;
                }
                return ab7Var.k.date;
            case 5:
                return ((m3d) obj).I;
            default:
                return ((m3d) obj).J;
        }
    }
}
