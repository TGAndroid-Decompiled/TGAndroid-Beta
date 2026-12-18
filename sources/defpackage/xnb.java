package defpackage;

import android.view.ViewTreeObserver;
import android.widget.TextView;
public final class xnb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final TextView a;
    public final ytb b;
    public final TextView c;
    public final nu9 d;

    public xnb(nu9 nu9Var, TextView textView, ytb ytbVar, TextView textView2) {
        this.d = nu9Var;
        this.a = textView;
        this.b = ytbVar;
        this.c = textView2;
    }

    @Override
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = cm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        nu9 nu9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(zdf.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(zdf.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            nu9Var.requestLayout();
        }
        nu9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
