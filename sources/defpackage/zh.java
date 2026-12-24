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
                return ((fc7) obj).d1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((uy7) obj).e;
            case 3:
                return ((uy7) obj).e;
            case 4:
                fc7 fc7Var = ((mdb) obj).b;
                if (fc7Var == null) {
                    return 0L;
                }
                return fc7Var.k.date;
            case 5:
                return ((w6d) obj).I;
            default:
                return ((w6d) obj).J;
        }
    }
}
