package defpackage;

import android.view.View;
public final class wr7 implements View.OnAttachStateChangeListener {
    public final vr7 a;
    public final int b;
    public final ds7 c;

    public wr7(ds7 ds7Var, vr7 vr7Var, int i) {
        this.c = ds7Var;
        this.a = vr7Var;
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
