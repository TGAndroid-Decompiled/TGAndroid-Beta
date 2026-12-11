package defpackage;

import java.util.function.ToLongFunction;
public final class yh implements ToLongFunction {
    public final byte a;

    public yh(byte b) {
        this.a = b;
    }

    @Override
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((ca7) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((ow7) obj).e;
            case 3:
                return ((ow7) obj).e;
            case 4:
                ca7 ca7Var = ((z9b) obj).b;
                if (ca7Var == null) {
                    return 0L;
                }
                return ca7Var.k.date;
            case 5:
                return ((j1d) obj).I;
            default:
                return ((j1d) obj).J;
        }
    }
}
