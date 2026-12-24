package defpackage;

import android.os.Build;
public final class zy extends jhd {
    public final byte J;
    public final Object K;

    public zy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override
    public final bhd b(bhd bhdVar) {
        rgd ngdVar;
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (bhdVar != null && !((hz) obj).i(bhdVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        ngdVar = new qgd(bhdVar);
                    } else if (i >= 30) {
                        ngdVar = new pgd(bhdVar);
                    } else if (i >= 29) {
                        ngdVar = new ogd(bhdVar);
                    } else {
                        ngdVar = new ngd(bhdVar);
                    }
                    ngdVar.c(8, hx5.e);
                    return ngdVar.b();
                }
                return bhdVar;
            default:
                return ((zv1) obj).P6(bhdVar);
        }
    }
}
