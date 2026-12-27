package defpackage;

import java.util.function.ToLongFunction;
public final class zi implements ToLongFunction {
    public final byte a;

    public zi(byte b) {
        this.a = b;
    }

    @Override
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((vh7) obj).d1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((b58) obj).e;
            case 3:
                return ((b58) obj).e;
            case 4:
                vh7 vh7Var = ((clb) obj).b;
                if (vh7Var == null) {
                    return 0L;
                }
                return vh7Var.k.date;
            case 5:
                return ((tze) obj).I;
            default:
                return ((tze) obj).J;
        }
    }
}
