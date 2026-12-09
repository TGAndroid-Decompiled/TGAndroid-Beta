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
                return ((pa7) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((bx7) obj).e;
            case 3:
                return ((bx7) obj).e;
            case 4:
                pa7 pa7Var = ((eab) obj).b;
                if (pa7Var == null) {
                    return 0L;
                }
                return pa7Var.k.date;
            case 5:
                return ((s1d) obj).I;
            default:
                return ((s1d) obj).J;
        }
    }
}
