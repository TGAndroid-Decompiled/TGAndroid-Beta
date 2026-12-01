package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class xya extends FrameLayout {
    public final int[] a;
    public final yya b;

    public xya(yya yyaVar, Context context) {
        super(context);
        this.b = yyaVar;
        this.a = new int[2];
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        yya yyaVar = this.b;
        zk5 zk5Var = yyaVar.i;
        if (zk5Var != null && zk5Var.d.getChildCount() >= 2 && yyaVar.u != null && (frameLayout = yyaVar.n) != null) {
            int[] iArr = this.a;
            frameLayout.getLocationInWindow(iArr);
            float translationX = iArr[0] - yyaVar.n.getTranslationX();
            float translationY = iArr[1] - yyaVar.n.getTranslationY();
            View childAt = zk5Var.d.getChildAt(1);
            childAt.getLocationInWindow(iArr);
            float translationY2 = iArr[1] - childAt.getTranslationY();
            kj5 kj5Var = yyaVar.u;
            kj5Var.setTranslationY(((translationY2 - translationY) - kj5Var.getMeasuredHeight()) - zk5Var.getMeasuredHeight());
            yyaVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((iArr[0] - childAt.getTranslationX()) - translationX)) - gl.M(12.0f));
        }
    }
}
