package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
public final class vzb implements d47 {
    public j37 a;
    public n37 b;
    public final Toolbar c;

    public vzb(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override
    public final boolean b(qgb qgbVar) {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean e(n37 n37Var) {
        Toolbar toolbar = this.c;
        View view = toolbar.r;
        if (view instanceof vl2) {
            ((vl2) view).onActionViewCollapsed();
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
        n37Var.C = false;
        n37Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override
    public final boolean i(n37 n37Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = n37Var.getActionView();
        toolbar.r = actionView;
        this.b = n37Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            wzb h = Toolbar.h();
            h.a = (toolbar.E & 112) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((wzb) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.V.add(childAt);
            }
        }
        toolbar.requestLayout();
        n37Var.C = true;
        n37Var.n.p(false);
        View view = toolbar.r;
        if (view instanceof vl2) {
            ((vl2) view).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override
    public final void j() {
        if (this.b != null) {
            j37 j37Var = this.a;
            if (j37Var != null) {
                int size = j37Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            e(this.b);
        }
    }

    @Override
    public final void k(Context context, j37 j37Var) {
        n37 n37Var;
        j37 j37Var2 = this.a;
        if (j37Var2 != null && (n37Var = this.b) != null) {
            j37Var2.d(n37Var);
        }
        this.a = j37Var;
    }

    @Override
    public final void f(j37 j37Var, boolean z) {
    }
}
