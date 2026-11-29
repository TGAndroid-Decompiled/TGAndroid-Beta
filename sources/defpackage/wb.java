package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class wb extends ncc {
    public final byte Q;
    public final Object R;

    public wb(KeyEvent.Callback callback, u99 u99Var, Context context, int i, kfc kfcVar, wqb wqbVar, byte b) {
        super(u99Var, context, i, 0, false, kfcVar, wqbVar);
        this.Q = b;
        this.R = callback;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        hb6 hb6Var;
        mb6 mb6Var;
        switch (this.Q) {
            case 2:
                super.t(xa9Var, i);
                k78 k78Var = (k78) this.R;
                if (k78Var.E) {
                    View view = xa9Var.a;
                    if ((view instanceof hb6) && (mb6Var = (hb6Var = (hb6) view).L) != null && mb6Var.a == k78Var.y) {
                        hb6Var.a();
                        k78Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.t(xa9Var, i);
                return;
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        wqb wqbVar;
        wqb wqbVar2;
        wqb wqbVar3;
        byte b = this.Q;
        Object obj = this.R;
        switch (b) {
            case 0:
                cc ccVar = (cc) obj;
                if (i == 42) {
                    Activity parentActivity = ccVar.getParentActivity();
                    int i2 = brb.L6;
                    wqbVar = ((e) ccVar).resourceProvider;
                    fh5 fh5Var = new fh5(parentActivity, i2, 21, 0, false, wqbVar);
                    fh5Var.setHeight(25);
                    return new xa9(fh5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                nh1 nh1Var = (nh1) obj;
                if (i == 42) {
                    fh5 fh5Var2 = new fh5(nh1Var.getParentActivity(), brb.L6, 21, 0, false, nh1.C0(nh1Var));
                    fh5Var2.setHeight(25);
                    return new xa9(fh5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            default:
                return super.x(viewGroup, i);
            case 3:
                gg9 gg9Var = (gg9) obj;
                if (i == 0) {
                    return new xa9(new fh5(gg9Var.getContext(), brb.L6, 13, 12, 4, false, false, gg9Var.J0));
                }
                if (i == 42) {
                    return new xa9(new fh5(gg9Var.getContext(), brb.L6, 13, 12, 4, false, true, gg9Var.J0));
                }
                return super.x(viewGroup, i);
            case 4:
                h2b h2bVar = (h2b) obj;
                if (i == 42) {
                    Activity parentActivity2 = h2bVar.getParentActivity();
                    int i3 = brb.L6;
                    wqbVar2 = ((e) h2bVar).resourceProvider;
                    fh5 fh5Var3 = new fh5(parentActivity2, i3, 21, 0, false, wqbVar2);
                    fh5Var3.setHeight(25);
                    return new xa9(fh5Var3);
                }
                return super.x(viewGroup, i);
            case 5:
                tkb tkbVar = (tkb) obj;
                if (i == 42) {
                    Activity parentActivity3 = tkbVar.getParentActivity();
                    int i4 = brb.L6;
                    wqbVar3 = ((e) tkbVar).resourceProvider;
                    fh5 fh5Var4 = new fh5(parentActivity3, i4, 21, 0, false, wqbVar3);
                    fh5Var4.setHeight(25);
                    return new xa9(fh5Var4);
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(xa9 xa9Var) {
        hb6 hb6Var;
        mb6 mb6Var;
        switch (this.Q) {
            case 2:
                super.y(xa9Var);
                k78 k78Var = (k78) this.R;
                if (k78Var.E) {
                    View view = xa9Var.a;
                    if ((view instanceof hb6) && (mb6Var = (hb6Var = (hb6) view).L) != null && mb6Var.a == k78Var.y) {
                        hb6Var.a();
                        k78Var.E = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(xa9Var);
                return;
        }
    }

    public wb(e35 e35Var, u99 u99Var, Activity activity, int i, int i2, kfc kfcVar, wqb wqbVar, byte b) {
        super(u99Var, activity, i, i2, true, kfcVar, wqbVar);
        this.Q = b;
        this.R = e35Var;
    }
}
