package defpackage;

import android.view.View;
public final class x28 implements View.OnAttachStateChangeListener {
    public final w28 a;
    public final int b;
    public final e38 c;

    public x28(e38 e38Var, w28 w28Var, int i) {
        this.c = e38Var;
        this.a = w28Var;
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
