package defpackage;

import java.io.Serializable;
public abstract class wmf {
    public static oyb a(oyb oybVar) {
        if (!(oybVar instanceof qyb)) {
            if (oybVar instanceof pyb) {
                return oybVar;
            }
            if (oybVar instanceof Serializable) {
                return new pyb(oybVar);
            }
            return new qyb(oybVar);
        }
        return oybVar;
    }
}
