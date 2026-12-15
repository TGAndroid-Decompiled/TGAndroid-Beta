package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class y3b extends FrameLayout {
    public final z3b a;

    public y3b(z3b z3bVar, Context context) {
        super(context);
        this.a = z3bVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt;
        super.onLayout(z, i, i2, i3, i4);
        z3b z3bVar = this.a;
        lo5 lo5Var = z3bVar.i;
        if (lo5Var != null && lo5Var.d.getChildCount() >= 2 && z3bVar.u != null && z3bVar.n != null) {
            View childAt2 = lo5Var.d.getChildAt(1);
            float f = 0.0f;
            float f2 = 0.0f;
            while (childAt2 != null) {
                if (childAt2 != z3bVar.n) {
                    f += childAt2.getLeft() - childAt2.getScrollX();
                    f2 += childAt2.getTop() - childAt2.getScrollY();
                    if (childAt2.getParent() instanceof View) {
                        childAt2 = (View) childAt2.getParent();
                    } else {
                        childAt2 = null;
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) z3bVar.u.getLayoutParams();
                    z3bVar.u.setTranslationY(((f2 - z3bVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - z3bVar.u.getMeasuredHeight());
                    z3bVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((f - z3bVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - bm.M(12.0f));
                    return;
                }
            }
        }
    }
}
