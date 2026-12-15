package defpackage;

import java.io.Serializable;
public abstract class xaf {
    public static npb a(npb npbVar) {
        if (!(npbVar instanceof ppb)) {
            if (npbVar instanceof opb) {
                return npbVar;
            }
            if (npbVar instanceof Serializable) {
                return new opb(npbVar);
            }
            return new ppb(npbVar);
        }
        return npbVar;
    }
}
