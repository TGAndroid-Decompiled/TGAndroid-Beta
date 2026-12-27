package defpackage;

import android.content.Context;
public final class wlf implements Runnable {
    public final byte a;
    public final smf b;

    public wlf(smf smfVar, byte b) {
        this.a = b;
        this.b = smfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        smf smfVar = this.b;
        switch (b) {
            case 0:
                x5b x5bVar = smfVar.e;
                n97 n97Var = (n97) x5bVar.c;
                if (n97Var == null) {
                    n97Var = n97.d((Context) x5bVar.b);
                    x5bVar.c = n97Var;
                }
                n97Var.h(smfVar);
                return;
            default:
                smfVar.n();
                return;
        }
    }
}
