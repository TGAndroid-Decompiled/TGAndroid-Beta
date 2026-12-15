package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class w3b extends FrameLayout {
    public final x3b a;

    public w3b(x3b x3bVar, Context context) {
        super(context);
        this.a = x3bVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt;
        super.onLayout(z, i, i2, i3, i4);
        x3b x3bVar = this.a;
        jo5 jo5Var = x3bVar.i;
        if (jo5Var != null && jo5Var.d.getChildCount() >= 2 && x3bVar.u != null && x3bVar.n != null) {
            View childAt2 = jo5Var.d.getChildAt(1);
            float f = 0.0f;
            float f2 = 0.0f;
            while (childAt2 != null) {
                if (childAt2 != x3bVar.n) {
                    f += childAt2.getLeft() - childAt2.getScrollX();
                    f2 += childAt2.getTop() - childAt2.getScrollY();
                    if (childAt2.getParent() instanceof View) {
                        childAt2 = (View) childAt2.getParent();
                    } else {
                        childAt2 = null;
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) x3bVar.u.getLayoutParams();
                    x3bVar.u.setTranslationY(((f2 - x3bVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - x3bVar.u.getMeasuredHeight());
                    x3bVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + ((f - x3bVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - bm.M(12.0f));
                    return;
                }
            }
        }
    }
}
