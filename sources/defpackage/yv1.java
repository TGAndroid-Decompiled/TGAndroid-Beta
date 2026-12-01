package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class yv1 extends LinearLayout {
    public final zv1[] a;

    public yv1(Context context) {
        super(context);
        this.a = new zv1[2];
    }

    public final void a(cs1 cs1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = cs1Var;
            addView(cs1Var, layoutParams);
        }
    }

    public zv1[] getButtons() {
        return this.a;
    }
}
