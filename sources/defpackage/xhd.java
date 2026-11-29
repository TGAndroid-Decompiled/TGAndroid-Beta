package defpackage;

import android.content.Context;
public final class xhd implements Runnable {
    public final byte a;
    public final tid b;

    public xhd(tid tidVar, byte b) {
        this.a = b;
        this.b = tidVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tid tidVar = this.b;
        switch (b) {
            case 0:
                ufb ufbVar = tidVar.e;
                iy6 iy6Var = (iy6) ufbVar.c;
                if (iy6Var == null) {
                    iy6Var = iy6.d((Context) ufbVar.b);
                    ufbVar.c = iy6Var;
                }
                iy6Var.h(tidVar);
                return;
            default:
                tidVar.n();
                return;
        }
    }
}
