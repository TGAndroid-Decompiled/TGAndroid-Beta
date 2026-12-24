package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zb2 extends hqb {
    public final byte S = 0;
    public final View T;

    public zb2(ewc ewcVar) {
        super(null, false);
        this.T = ewcVar;
    }

    @Override
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                ac2 ac2Var = (ac2) view;
                ac2Var.L.getOrCreateStoryViewer().H(ac2Var.getContext(), j, new af1(this, (byte) 23));
                return;
            case 1:
                ((zk9) view).b(j);
                return;
            default:
                ewc ewcVar = (ewc) view;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.getOrCreateStoryViewer().getClass();
                    R.getOrCreateStoryViewer().H(ewcVar.getContext(), j, cqb.a((uo9) ewcVar.getParent()));
                    return;
                }
                return;
        }
    }

    public zb2(zk9 zk9Var, h8c h8cVar) {
        super(h8cVar, false);
        this.T = zk9Var;
    }

    public zb2(ac2 ac2Var) {
        super(null, true);
        this.T = ac2Var;
    }
}
