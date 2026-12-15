package defpackage;

import android.view.View;
public final class xm6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final ym6 d;
    public long a = System.currentTimeMillis();
    public final wm6 c = new wm6(this, (byte) 0);

    public xm6(ym6 ym6Var) {
        this.d = ym6Var;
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
