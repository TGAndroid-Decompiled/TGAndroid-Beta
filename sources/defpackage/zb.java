package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class zb extends kgf {
    public final byte T;
    public final Object U;

    public zb(iua iuaVar, rb9 rb9Var, Context context, int i, un8 un8Var, wue wueVar) {
        super(rb9Var, context, i, 0, true, un8Var, wueVar);
        this.T = (byte) 4;
        this.U = iuaVar;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        tc6 tc6Var;
        yc6 yc6Var;
        byte b = this.T;
        Object obj = this.U;
        switch (b) {
            case 2:
                super.t(rc9Var, i);
                ra8 ra8Var = (ra8) obj;
                if (ra8Var.H) {
                    View view = rc9Var.a;
                    if ((view instanceof tc6) && (yc6Var = (tc6Var = (tc6) view).O) != null && yc6Var.a == ra8Var.y) {
                        tc6Var.a();
                        ra8Var.H = false;
                        return;
                    }
                    return;
                }
                return;
            case 3:
            default:
                super.t(rc9Var, i);
                return;
            case 4:
                super.t(rc9Var, i);
                View view2 = rc9Var.a;
                if (view2 instanceof gua) {
                    gua guaVar = (gua) view2;
                    eua euaVar = guaVar.w;
                    boolean W0 = ((iua) obj).W0(euaVar);
                    guaVar.c.f(W0, false);
                    guaVar.r.a(W0, false);
                    guaVar.setOnClickListener(new su8(this, euaVar, (byte) 18));
                    return;
                }
                return;
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        wue wueVar;
        wue wueVar2;
        byte b = this.T;
        Object obj = this.U;
        switch (b) {
            case 0:
                fc fcVar = (fc) obj;
                if (i == 42) {
                    xi5 xi5Var = new xi5(fcVar.getParentActivity(), ave.F6, 21, 0, false, fc.J0(fcVar));
                    xi5Var.setHeight(25);
                    return new rc9(xi5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                mh1 mh1Var = (mh1) obj;
                if (i == 42) {
                    xi5 xi5Var2 = new xi5(mh1Var.getParentActivity(), ave.F6, 21, 0, false, mh1.K0(mh1Var));
                    xi5Var2.setHeight(25);
                    return new rc9(xi5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            case 4:
            default:
                return super.x(viewGroup, i);
            case 3:
                th9 th9Var = (th9) obj;
                if (i == 0) {
                    return new rc9(new xi5(th9Var.getContext(), ave.F6, 13, 12, 4, false, false, th9Var.K0));
                }
                if (i == 42) {
                    return new rc9(new xi5(th9Var.getContext(), ave.F6, 13, 12, 4, false, true, th9Var.K0));
                }
                return super.x(viewGroup, i);
            case 5:
                n2b n2bVar = (n2b) obj;
                if (i == 42) {
                    Activity parentActivity = n2bVar.getParentActivity();
                    int i2 = ave.F6;
                    wueVar = ((e) n2bVar).resourceProvider;
                    xi5 xi5Var3 = new xi5(parentActivity, i2, 21, 0, false, wueVar);
                    xi5Var3.setHeight(25);
                    return new rc9(xi5Var3);
                }
                return super.x(viewGroup, i);
            case 6:
                zoe zoeVar = (zoe) obj;
                if (i == 42) {
                    Activity parentActivity2 = zoeVar.getParentActivity();
                    int i3 = ave.F6;
                    wueVar2 = ((e) zoeVar).resourceProvider;
                    xi5 xi5Var4 = new xi5(parentActivity2, i3, 21, 0, false, wueVar2);
                    xi5Var4.setHeight(25);
                    return new rc9(xi5Var4);
                }
                return super.x(viewGroup, i);
            case 7:
                ugf ugfVar = (ugf) obj;
                if (i == 0) {
                    return new rc9(new xi5(ugfVar.getContext(), ave.F6, 13, 12, 4, false, false, ugfVar.K0));
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(rc9 rc9Var) {
        tc6 tc6Var;
        yc6 yc6Var;
        switch (this.T) {
            case 2:
                super.y(rc9Var);
                ra8 ra8Var = (ra8) this.U;
                if (ra8Var.H) {
                    View view = rc9Var.a;
                    if ((view instanceof tc6) && (yc6Var = (tc6Var = (tc6) view).O) != null && yc6Var.a == ra8Var.y) {
                        tc6Var.a();
                        ra8Var.H = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(rc9Var);
                return;
        }
    }

    public zb(KeyEvent.Callback callback, rb9 rb9Var, Context context, int i, rjf rjfVar, wue wueVar, byte b) {
        super(rb9Var, context, i, 0, false, rjfVar, wueVar);
        this.T = b;
        this.U = callback;
    }

    public zb(e65 e65Var, rb9 rb9Var, Activity activity, int i, int i2, rjf rjfVar, wue wueVar, byte b) {
        super(rb9Var, activity, i, i2, true, rjfVar, wueVar);
        this.T = b;
        this.U = e65Var;
    }
}
