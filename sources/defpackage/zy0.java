package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
public final class zy0 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public zy0(Object obj, byte b) {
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
                nz0 nz0Var = (nz0) obj;
                ss0 ss0Var = nz0Var.r0;
                ez0 ez0Var = nz0Var.x;
                ez0Var.setSwipeOffsetY(ez0Var.getHeight());
                nz0Var.f.setAlpha(1.0f);
                if (nz0Var.L0 != Float.MAX_VALUE) {
                    ez0Var.setSwipeOffsetAnimationDisallowed(true);
                    ez0Var.setOffsetY(nz0Var.L0);
                    ez0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                nz0Var.H.l(true, true);
                pp ppVar = new pp((int[]) null);
                ppVar.d();
                if (!nz0Var.K0 && !nz0Var.p()) {
                    z8b z8bVar = new z8b((Object) ez0Var, (kt4) m52.f0, 0.0f);
                    a9b a9bVar = new a9b(0.0f);
                    a9bVar.a(0.75f);
                    a9bVar.b(500.0f);
                    z8bVar.m = a9bVar;
                    z8bVar.a(new yy0(ppVar, (byte) 0));
                    z8bVar.h();
                } else {
                    ez0Var.e(ez0Var.getTopActionBarOffsetY() + (-ez0Var.getOffsetY()), false, new lu0(ppVar, (byte) 7));
                }
                ez0Var.O = true;
                if (nz0Var.i0 && ss0Var != null) {
                    ss0Var.setAlpha(0.0f);
                    ss0Var.animate().alpha(1.0f).setDuration(220L).start();
                    return;
                }
                return;
            case 1:
                ((a71) obj).u0();
                return;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.J;
                View view2 = searchView.R;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.L.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = ppe.a(searchView);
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
        }
    }
}
