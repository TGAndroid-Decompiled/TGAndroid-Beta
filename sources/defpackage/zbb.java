package defpackage;

import android.view.ViewTreeObserver;
import android.widget.TextView;
public final class zbb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final TextView a;
    public final vhb b;
    public final TextView c;
    public final ck9 d;

    public zbb(ck9 ck9Var, TextView textView, vhb vhbVar, TextView textView2) {
        this.d = ck9Var;
        this.a = textView;
        this.b = vhbVar;
        this.c = textView2;
    }

    @Override
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = ol.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        ck9 ck9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(tye.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(tye.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            ck9Var.requestLayout();
        }
        ck9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
