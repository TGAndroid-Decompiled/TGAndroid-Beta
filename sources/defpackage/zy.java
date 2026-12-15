package defpackage;

import android.os.Build;
public final class zy extends mdd {
    public final byte J;
    public final Object K;

    public zy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override
    public final edd b(edd eddVar) {
        ucd qcdVar;
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (eddVar != null && !((hz) obj).i(eddVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        qcdVar = new tcd(eddVar);
                    } else if (i >= 30) {
                        qcdVar = new scd(eddVar);
                    } else if (i >= 29) {
                        qcdVar = new rcd(eddVar);
                    } else {
                        qcdVar = new qcd(eddVar);
                    }
                    qcdVar.c(8, sw5.e);
                    return qcdVar.b();
                }
                return eddVar;
            default:
                return ((gw1) obj).P6(eddVar);
        }
    }
}
