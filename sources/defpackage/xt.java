package defpackage;

import android.view.View;
public final class xt implements Runnable {
    public final byte a = 0;
    public final nw b;
    public final View c;

    public xt(nw nwVar, View view) {
        this.b = nwVar;
        this.c = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.c;
        nw nwVar = this.b;
        switch (b) {
            case 0:
                view.post(new xt(nwVar, view));
                return;
            default:
                nwVar.J.clear();
                nwVar.L.set(null);
                view.invalidate();
                return;
        }
    }

    public xt(View view, nw nwVar) {
        this.c = view;
        this.b = nwVar;
    }
}
