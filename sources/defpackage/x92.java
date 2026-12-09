package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class x92 extends efb {
    public final byte S = 1;
    public final View T;

    public x92(kjc kjcVar) {
        super(null, false);
        this.T = kjcVar;
    }

    @Override
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                y92 y92Var = (y92) view;
                y92Var.I.getOrCreateStoryViewer().H(y92Var.getContext(), j, new cf1(this, (byte) 21));
                return;
            case 1:
                ((kb9) view).b(j);
                return;
            default:
                kjc kjcVar = (kjc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(kjcVar.getContext(), j, zeb.a((hf9) kjcVar.getParent()));
                    return;
                }
                return;
        }
    }

    public x92(kb9 kb9Var, iwb iwbVar) {
        super(iwbVar, false);
        this.T = kb9Var;
    }

    public x92(y92 y92Var) {
        super(null, true);
        this.T = y92Var;
    }
}
