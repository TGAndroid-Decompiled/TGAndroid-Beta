package defpackage;

import java.io.Serializable;
public abstract class zaf {
    public static rpb a(rpb rpbVar) {
        if (!(rpbVar instanceof tpb)) {
            if (rpbVar instanceof spb) {
                return rpbVar;
            }
            if (rpbVar instanceof Serializable) {
                return new spb(rpbVar);
            }
            return new tpb(rpbVar);
        }
        return rpbVar;
    }
}
