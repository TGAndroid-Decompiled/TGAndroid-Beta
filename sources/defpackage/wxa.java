package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class wxa extends FrameLayout {
    public final int[] a;
    public final xxa b;

    public wxa(xxa xxaVar, Context context) {
        super(context);
        this.b = xxaVar;
        this.a = new int[2];
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        xxa xxaVar = this.b;
        ck5 ck5Var = xxaVar.i;
        if (ck5Var != null && ck5Var.d.getChildCount() >= 2 && xxaVar.u != null && (frameLayout = xxaVar.n) != null) {
            int[] iArr = this.a;
            frameLayout.getLocationInWindow(iArr);
            float translationX = iArr[0] - xxaVar.n.getTranslationX();
            float translationY = iArr[1] - xxaVar.n.getTranslationY();
            View childAt = ck5Var.d.getChildAt(1);
            childAt.getLocationInWindow(iArr);
            float translationY2 = iArr[1] - childAt.getTranslationY();
            ni5 ni5Var = xxaVar.u;
            ni5Var.setTranslationY(((translationY2 - translationY) - ni5Var.getMeasuredHeight()) - ck5Var.getMeasuredHeight());
            xxaVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((iArr[0] - childAt.getTranslationX()) - translationX)) - hl.M(12.0f));
        }
    }
}
