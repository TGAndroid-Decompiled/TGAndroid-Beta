package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
public final class z4c implements o77 {
    public u67 a;
    public y67 b;
    public final Toolbar c;

    public z4c(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override
    public final boolean b(rlb rlbVar) {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean f(y67 y67Var) {
        Toolbar toolbar = this.c;
        View view = toolbar.r;
        if (view instanceof hn2) {
            ((hn2) view).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.r);
        toolbar.removeView(toolbar.n);
        toolbar.r = null;
        ArrayList arrayList = toolbar.V;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.b = null;
        toolbar.requestLayout();
        y67Var.C = false;
        y67Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override
    public final boolean i(y67 y67Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = y67Var.getActionView();
        toolbar.r = actionView;
        this.b = y67Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            a5c h = Toolbar.h();
            h.a = (toolbar.E & 112) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((a5c) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.V.add(childAt);
            }
        }
        toolbar.requestLayout();
        y67Var.C = true;
        y67Var.n.p(false);
        View view = toolbar.r;
        if (view instanceof hn2) {
            ((hn2) view).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override
    public final void j() {
        if (this.b != null) {
            u67 u67Var = this.a;
            if (u67Var != null) {
                int size = u67Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            f(this.b);
        }
    }

    @Override
    public final void k(Context context, u67 u67Var) {
        y67 y67Var;
        u67 u67Var2 = this.a;
        if (u67Var2 != null && (y67Var = this.b) != null) {
            u67Var2.d(y67Var);
        }
        this.a = u67Var;
    }

    @Override
    public final void e(u67 u67Var, boolean z) {
    }
}
