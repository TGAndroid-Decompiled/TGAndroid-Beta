package defpackage;

import android.view.View;
public final class wn6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final xn6 d;
    public long a = System.currentTimeMillis();
    public final vn6 c = new vn6(this, (byte) 0);

    public wn6(xn6 xn6Var) {
        this.d = xn6Var;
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
