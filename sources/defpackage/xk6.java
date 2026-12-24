package defpackage;

import android.widget.AbsListView;
public final class xk6 implements AbsListView.OnScrollListener {
    public final yk6 a;

    public xk6(yk6 yk6Var) {
        this.a = yk6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        yk6 yk6Var = this.a;
        wk6 wk6Var = yk6Var.K;
        or orVar = yk6Var.S;
        if (i == 1 && orVar.getInputMethodMode() != 2 && orVar.getContentView() != null) {
            yk6Var.O.removeCallbacks(wk6Var);
            wk6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
