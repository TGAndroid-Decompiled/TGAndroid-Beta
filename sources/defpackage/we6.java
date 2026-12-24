package defpackage;

import android.widget.AbsListView;
public final class we6 implements AbsListView.OnScrollListener {
    public final xe6 a;

    public we6(xe6 xe6Var) {
        this.a = xe6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        xe6 xe6Var = this.a;
        ve6 ve6Var = xe6Var.H;
        nq nqVar = xe6Var.P;
        if (i == 1 && nqVar.getInputMethodMode() != 2 && nqVar.getContentView() != null) {
            xe6Var.L.removeCallbacks(ve6Var);
            ve6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
