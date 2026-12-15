package defpackage;

import android.os.Build;
public final class zy extends xdd {
    public final byte J;
    public final Object K;

    public zy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override
    public final pdd b(pdd pddVar) {
        fdd bddVar;
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (pddVar != null && !((hz) obj).i(pddVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        bddVar = new edd(pddVar);
                    } else if (i >= 30) {
                        bddVar = new ddd(pddVar);
                    } else if (i >= 29) {
                        bddVar = new cdd(pddVar);
                    } else {
                        bddVar = new bdd(pddVar);
                    }
                    bddVar.c(8, vw5.e);
                    return bddVar.b();
                }
                return pddVar;
            default:
                return ((gw1) obj).P6(pddVar);
        }
    }
}
