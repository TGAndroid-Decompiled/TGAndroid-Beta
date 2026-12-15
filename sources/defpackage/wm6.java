package defpackage;

import android.view.View;
public final class wm6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final xm6 d;
    public long a = System.currentTimeMillis();
    public final vm6 c = new vm6(this, (byte) 0);

    public wm6(xm6 xm6Var) {
        this.d = xm6Var;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.b = true;
        view.post(this.c);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        this.b = false;
        view.removeCallbacks(this.c);
    }
}
