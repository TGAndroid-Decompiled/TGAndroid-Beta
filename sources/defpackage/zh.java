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
                return ((db7) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((rx7) obj).e;
            case 3:
                return ((rx7) obj).e;
            case 4:
                db7 db7Var = ((sbb) obj).b;
                if (db7Var == null) {
                    return 0L;
                }
                return db7Var.k.date;
            case 5:
                return ((q3d) obj).I;
            default:
                return ((q3d) obj).J;
        }
    }
}
