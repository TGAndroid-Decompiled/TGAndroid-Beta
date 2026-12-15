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
                return ((xa7) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((lx7) obj).e;
            case 3:
                return ((lx7) obj).e;
            case 4:
                xa7 xa7Var = ((mbb) obj).b;
                if (xa7Var == null) {
                    return 0L;
                }
                return xa7Var.k.date;
            case 5:
                return ((d3d) obj).I;
            default:
                return ((d3d) obj).J;
        }
    }
}
