package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class w16 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final x16 c;

    public w16(x16 x16Var, boolean z, View view) {
        this.c = x16Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        x16 x16Var = this.c;
        if (z) {
            x16Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(x16Var.j);
        view2.addOnLayoutChangeListener(x16Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        x16 x16Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(x16Var.j);
        view2.removeOnLayoutChangeListener(x16Var.i);
    }
}
