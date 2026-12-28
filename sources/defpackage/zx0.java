package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
public final class zx0 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public zx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        byte b = this.a;
        int i10 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                ny0 ny0Var = (ny0) obj;
                ur0 ur0Var = ny0Var.r0;
                ey0 ey0Var = ny0Var.x;
                ey0Var.setSwipeOffsetY(ey0Var.getHeight());
                ny0Var.f.setAlpha(1.0f);
                if (ny0Var.L0 != Float.MAX_VALUE) {
                    ey0Var.setSwipeOffsetAnimationDisallowed(true);
                    ey0Var.setOffsetY(ny0Var.L0);
                    ey0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                ny0Var.H.l(true, true);
                cp cpVar = new cp((int[]) null);
                cpVar.d();
                if (!ny0Var.K0 && !ny0Var.p()) {
                    xxa xxaVar = new xxa((Object) ey0Var, (mp4) o32.f0, 0.0f);
                    yxa yxaVar = new yxa(0.0f);
                    yxaVar.a(0.75f);
                    yxaVar.b(500.0f);
                    xxaVar.m = yxaVar;
                    xxaVar.a(new yx0(cpVar, (byte) 0));
                    xxaVar.h();
                } else {
                    ey0Var.e(ey0Var.getTopActionBarOffsetY() + (-ey0Var.getOffsetY()), false, new nt0(cpVar, (byte) 7));
                }
                ey0Var.O = true;
                if (ny0Var.i0 && ur0Var != null) {
                    ur0Var.setAlpha(0.0f);
                    ur0Var.animate().alpha(1.0f).setDuration(220L).start();
                    return;
                }
                return;
            case 1:
                ((x51) obj).u0();
                return;
            case 2:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.J;
                View view2 = searchView.R;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.L.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = dgf.a(searchView);
                    if (searchView.j0) {
                        i10 = resources.getDimensionPixelSize(2131165225) + resources.getDimensionPixelSize(2131165226);
                    }
                    searchAutoComplete.getDropDownBackground().getPadding(rect);
                    int i11 = rect.left;
                    if (a) {
                        i9 = -i11;
                    } else {
                        i9 = paddingLeft - (i11 + i10);
                    }
                    searchAutoComplete.setDropDownHorizontalOffset(i9);
                    searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + i10) - paddingLeft);
                    return;
                }
                return;
            case 3:
                ((daa) obj).W0();
                return;
            default:
                r7 r7Var = ((uqa) obj).e0;
                if (r7Var != null) {
                    r7Var.setTranslationX(((View) r7Var.getParent()).getMeasuredWidth() - r7Var.getRight());
                    return;
                }
                return;
        }
    }
}
