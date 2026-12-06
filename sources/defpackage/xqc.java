package defpackage;

import android.view.View;
import java.lang.ref.WeakReference;
public final class xqc {
    public final WeakReference a;

    public xqc(View view) {
        this.a = new WeakReference(view);
    }

    public final void a(float f) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
    }

    public final void b() {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
    }

    public final void d(arc arcVar) {
        View view = (View) this.a.get();
        if (view != null) {
            if (arcVar != null) {
                view.animate().setListener(new li8((Object) arcVar, view, (byte) 22));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void e(float f) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
    }
}
