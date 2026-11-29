package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class wwa extends FrameLayout {
    public final int[] a;
    public final xwa b;

    public wwa(xwa xwaVar, Context context) {
        super(context);
        this.b = xwaVar;
        this.a = new int[2];
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        xwa xwaVar = this.b;
        tj5 tj5Var = xwaVar.i;
        if (tj5Var != null && tj5Var.d.getChildCount() >= 2 && xwaVar.u != null && (frameLayout = xwaVar.n) != null) {
            int[] iArr = this.a;
            frameLayout.getLocationInWindow(iArr);
            float translationX = iArr[0] - xwaVar.n.getTranslationX();
            float translationY = iArr[1] - xwaVar.n.getTranslationY();
            View childAt = tj5Var.d.getChildAt(1);
            childAt.getLocationInWindow(iArr);
            float translationY2 = iArr[1] - childAt.getTranslationY();
            ei5 ei5Var = xwaVar.u;
            ei5Var.setTranslationY(((translationY2 - translationY) - ei5Var.getMeasuredHeight()) - tj5Var.getMeasuredHeight());
            xwaVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((iArr[0] - childAt.getTranslationX()) - translationX)) - hm.L(12.0f));
        }
    }
}
