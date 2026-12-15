package defpackage;

import android.os.Build;
public final class zy extends zdd {
    public final byte J;
    public final Object K;

    public zy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override
    public final rdd b(rdd rddVar) {
        hdd dddVar;
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (rddVar != null && !((hz) obj).i(rddVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        dddVar = new gdd(rddVar);
                    } else if (i >= 30) {
                        dddVar = new fdd(rddVar);
                    } else if (i >= 29) {
                        dddVar = new edd(rddVar);
                    } else {
                        dddVar = new ddd(rddVar);
                    }
                    dddVar.c(8, xw5.e);
                    return dddVar.b();
                }
                return rddVar;
            default:
                return ((gw1) obj).P6(rddVar);
        }
    }
}
