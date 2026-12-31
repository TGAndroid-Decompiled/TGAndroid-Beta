package defpackage;

import android.view.View;
public final class wu implements Runnable {
    public final byte a = 0;
    public final gx b;
    public final View c;

    public wu(gx gxVar, View view) {
        this.b = gxVar;
        this.c = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.c;
        gx gxVar = this.b;
        switch (b) {
            case 0:
                view.post(new wu(gxVar, view));
                return;
            default:
                gxVar.M.clear();
                gxVar.O.set(null);
                view.invalidate();
                return;
        }
    }

    public wu(View view, gx gxVar) {
        this.c = view;
        this.b = gxVar;
    }
}
