package defpackage;

import android.content.Context;
public final class wmd implements Runnable {
    public final byte a;
    public final snd b;

    public wmd(snd sndVar, byte b) {
        this.a = b;
        this.b = sndVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        snd sndVar = this.b;
        switch (b) {
            case 0:
                wqb wqbVar = sndVar.e;
                t07 t07Var = (t07) wqbVar.c;
                if (t07Var == null) {
                    t07Var = t07.d((Context) wqbVar.b);
                    wqbVar.c = t07Var;
                }
                t07Var.h(sndVar);
                return;
            default:
                sndVar.n();
                return;
        }
    }
}
