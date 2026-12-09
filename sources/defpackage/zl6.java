package defpackage;

import android.view.View;
public final class zl6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final am6 d;
    public long a = System.currentTimeMillis();
    public final yl6 c = new yl6(this, (byte) 0);

    public zl6(am6 am6Var) {
        this.d = am6Var;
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
