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
                return ((bb7) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((px7) obj).e;
            case 3:
                return ((px7) obj).e;
            case 4:
                bb7 bb7Var = ((qbb) obj).b;
                if (bb7Var == null) {
                    return 0L;
                }
                return bb7Var.k.date;
            case 5:
                return ((o3d) obj).I;
            default:
                return ((o3d) obj).J;
        }
    }
}
