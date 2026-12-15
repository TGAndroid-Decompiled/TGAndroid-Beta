package defpackage;

import android.view.View;
public final class zm6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final an6 d;
    public long a = System.currentTimeMillis();
    public final ym6 c = new ym6(this, (byte) 0);

    public zm6(an6 an6Var) {
        this.d = an6Var;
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
