package defpackage;

import android.view.View;
public final class yl6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final zl6 d;
    public long a = System.currentTimeMillis();
    public final xl6 c = new xl6(this, (byte) 0);

    public yl6(zl6 zl6Var) {
        this.d = zl6Var;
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
