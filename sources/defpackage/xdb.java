package defpackage;

import android.view.ViewTreeObserver;
import android.widget.TextView;
public final class xdb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final TextView a;
    public final rjb b;
    public final TextView c;
    public final tl9 d;

    public xdb(tl9 tl9Var, TextView textView, rjb rjbVar, TextView textView2) {
        this.d = tl9Var;
        this.a = textView;
        this.b = rjbVar;
        this.c = textView2;
    }

    @Override
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = ul.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        tl9 tl9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(n0f.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(n0f.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            tl9Var.requestLayout();
        }
        tl9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
