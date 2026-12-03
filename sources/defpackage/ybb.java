package defpackage;

import android.view.ViewTreeObserver;
import android.widget.TextView;
public final class ybb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final TextView a;
    public final uhb b;
    public final TextView c;
    public final bk9 d;

    public ybb(bk9 bk9Var, TextView textView, uhb uhbVar, TextView textView2) {
        this.d = bk9Var;
        this.a = textView;
        this.b = uhbVar;
        this.c = textView2;
    }

    @Override
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = ol.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        bk9 bk9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(sye.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(sye.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            bk9Var.requestLayout();
        }
        bk9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
