package defpackage;

import android.view.View;
public final class xp8 implements View.OnAttachStateChangeListener {
    public final yp8 a;

    public xp8(yp8 yp8Var) {
        this.a = yp8Var;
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
