package defpackage;

import android.os.Build;
public final class yy extends tbd {
    public final byte J;
    public final Object K;

    public yy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override
    public final kbd b(kbd kbdVar) {
        abd wadVar;
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (kbdVar != null && !((gz) obj).i(kbdVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        wadVar = new zad(kbdVar);
                    } else if (i >= 30) {
                        wadVar = new yad(kbdVar);
                    } else if (i >= 29) {
                        wadVar = new xad(kbdVar);
                    } else {
                        wadVar = new wad(kbdVar);
                    }
                    wadVar.c(8, xv5.e);
                    return wadVar.b();
                }
                return kbdVar;
            default:
                return ((hw1) obj).R6(kbdVar);
        }
    }
}
