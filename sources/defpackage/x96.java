package defpackage;

import android.widget.AbsListView;
public final class x96 implements AbsListView.OnScrollListener {
    public final y96 a;

    public x96(y96 y96Var) {
        this.a = y96Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        y96 y96Var = this.a;
        w96 w96Var = y96Var.H;
        np npVar = y96Var.P;
        if (i == 1 && npVar.getInputMethodMode() != 2 && npVar.getContentView() != null) {
            y96Var.L.removeCallbacks(w96Var);
            w96Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
