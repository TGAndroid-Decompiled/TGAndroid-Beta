package defpackage;

import android.os.Build;
public final class zy extends bcd {
    public final byte J;
    public final Object K;

    public zy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override
    public final sbd b(sbd sbdVar) {
        ibd ebdVar;
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (sbdVar != null && !((iz) obj).i(sbdVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        ebdVar = new hbd(sbdVar);
                    } else if (i >= 30) {
                        ebdVar = new gbd(sbdVar);
                    } else if (i >= 29) {
                        ebdVar = new fbd(sbdVar);
                    } else {
                        ebdVar = new ebd(sbdVar);
                    }
                    ebdVar.c(8, yv5.e);
                    return ebdVar.b();
                }
                return sbdVar;
            default:
                return ((kw1) obj).Q6(sbdVar);
        }
    }
}
