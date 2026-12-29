package defpackage;

import android.view.View;
public final class xw7 implements View.OnAttachStateChangeListener {
    public final ww7 a;
    public final int b;
    public final ex7 c;

    public xw7(ex7 ex7Var, ww7 ww7Var, int i) {
        this.c = ex7Var;
        this.a = ww7Var;
        this.b = i;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.c.a(this.a, this.b);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        this.c.n(this.a, this.b);
    }
}
