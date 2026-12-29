package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class z3b extends FrameLayout {
    public final a4b a;

    public z3b(a4b a4bVar, Context context) {
        super(context);
        this.a = a4bVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt;
        super.onLayout(z, i, i2, i3, i4);
        a4b a4bVar = this.a;
        oo5 oo5Var = a4bVar.i;
        if (oo5Var != null && oo5Var.d.getChildCount() >= 2 && a4bVar.u != null && a4bVar.n != null) {
            View childAt2 = oo5Var.d.getChildAt(1);
            float f = 0.0f;
            float f2 = 0.0f;
            while (childAt2 != null) {
                if (childAt2 != a4bVar.n) {
                    f += childAt2.getLeft() - childAt2.getScrollX();
                    f2 += childAt2.getTop() - childAt2.getScrollY();
                    if (childAt2.getParent() instanceof View) {
                        childAt2 = (View) childAt2.getParent();
                    } else {
                        childAt2 = null;
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) a4bVar.u.getLayoutParams();
                    a4bVar.u.setTranslationY(((f2 - a4bVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - a4bVar.u.getMeasuredHeight());
                    a4bVar.u.q(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((f - a4bVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - nm.M(12.0f));
                    return;
                }
            }
        }
    }
}
