package defpackage;

import java.io.Serializable;
public abstract class z2f {
    public static mib a(mib mibVar) {
        if (!(mibVar instanceof oib)) {
            if (mibVar instanceof nib) {
                return mibVar;
            }
            if (mibVar instanceof Serializable) {
                return new nib(mibVar);
            }
            return new oib(mibVar);
        }
        return mibVar;
    }
}
