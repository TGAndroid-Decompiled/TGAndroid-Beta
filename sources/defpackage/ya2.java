package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ya2 extends job {
    public final byte S = 1;
    public final View T;

    public ya2(wtc wtcVar) {
        super(null, false);
        this.T = wtcVar;
    }

    @Override
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                za2 za2Var = (za2) view;
                za2Var.L.getOrCreateStoryViewer().H(za2Var.getContext(), j, new wf1(this, (byte) 20));
                return;
            case 1:
                ((ej9) view).b(j);
                return;
            default:
                wtc wtcVar = (wtc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(wtcVar.getContext(), j, dob.a((bn9) wtcVar.getParent()));
                    return;
                }
                return;
        }
    }

    public ya2(ej9 ej9Var, f6c f6cVar) {
        super(f6cVar, false);
        this.T = ej9Var;
    }

    public ya2(za2 za2Var) {
        super(null, true);
        this.T = za2Var;
    }
}
