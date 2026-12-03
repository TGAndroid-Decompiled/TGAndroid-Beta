package defpackage;

import android.view.View;
public final class yt implements Runnable {
    public final byte a = 0;
    public final ow b;
    public final View c;

    public yt(ow owVar, View view) {
        this.b = owVar;
        this.c = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.c;
        ow owVar = this.b;
        switch (b) {
            case 0:
                view.post(new yt(owVar, view));
                return;
            default:
                owVar.J.clear();
                owVar.L.set(null);
                view.invalidate();
                return;
        }
    }

    public yt(View view, ow owVar) {
        this.c = view;
        this.b = owVar;
    }
}
