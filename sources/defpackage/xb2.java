package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xb2 extends ipb {
    public final byte S = 2;
    public final View T;

    public xb2(vuc vucVar) {
        super(null, false);
        this.T = vucVar;
    }

    @Override
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                yb2 yb2Var = (yb2) view;
                yb2Var.L.getOrCreateStoryViewer().H(yb2Var.getContext(), j, new ye1(this, (byte) 23));
                return;
            case 1:
                ((yj9) view).b(j);
                return;
            default:
                vuc vucVar = (vuc) view;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.getOrCreateStoryViewer().getClass();
                    R.getOrCreateStoryViewer().H(vucVar.getContext(), j, cpb.a((un9) vucVar.getParent()));
                    return;
                }
                return;
        }
    }

    public xb2(yj9 yj9Var, z6c z6cVar) {
        super(z6cVar, false);
        this.T = yj9Var;
    }

    public xb2(yb2 yb2Var) {
        super(null, true);
        this.T = yb2Var;
    }
}
