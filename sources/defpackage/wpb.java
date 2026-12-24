package defpackage;

import android.view.ViewTreeObserver;
import android.widget.TextView;
public final class wpb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final TextView a;
    public final zvb b;
    public final TextView c;
    public final ew9 d;

    public wpb(ew9 ew9Var, TextView textView, zvb zvbVar, TextView textView2) {
        this.d = ew9Var;
        this.a = textView;
        this.b = zvbVar;
        this.c = textView2;
    }

    @Override
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = cn.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        ew9 ew9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(mgf.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(mgf.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            ew9Var.requestLayout();
        }
        ew9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
