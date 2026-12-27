package defpackage;

import android.view.View;
public final class wx8 implements View.OnAttachStateChangeListener {
    public final xx8 a;

    public wx8(xx8 xx8Var) {
        this.a = xx8Var;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.c.d();
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        this.a.c.e();
    }
}
