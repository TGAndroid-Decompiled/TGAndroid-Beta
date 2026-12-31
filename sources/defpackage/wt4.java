package defpackage;

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
public final class wt4 implements ViewTreeObserver.OnDrawListener {
    public final byte a;
    public final View b;

    public wt4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((yt4) view).e.incrementAndGet();
                return;
            default:
                bd bdVar = (bd) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((ed9) bdVar.b).iterator();
                    while (it.hasNext()) {
                        ((b35) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    bdVar.forceLayout();
                }
        }
    }
}
