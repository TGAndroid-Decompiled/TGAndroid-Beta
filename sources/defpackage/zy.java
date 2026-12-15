package defpackage;

import android.os.Build;
public final class zy extends vdd {
    public final byte J;
    public final Object K;

    public zy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override
    public final ndd b(ndd nddVar) {
        ddd zcdVar;
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (nddVar != null && !((hz) obj).i(nddVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        zcdVar = new cdd(nddVar);
                    } else if (i >= 30) {
                        zcdVar = new bdd(nddVar);
                    } else if (i >= 29) {
                        zcdVar = new add(nddVar);
                    } else {
                        zcdVar = new zcd(nddVar);
                    }
                    zcdVar.c(8, uw5.e);
                    return zcdVar.b();
                }
                return nddVar;
            default:
                return ((gw1) obj).P6(nddVar);
        }
    }
}
