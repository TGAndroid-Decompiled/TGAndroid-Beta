package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class xb extends f8f {
    public final byte T;
    public final Object U;

    public xb(a1b a1bVar, ch9 ch9Var, Context context, int i, ps8 ps8Var, ule uleVar) {
        super(ch9Var, context, i, 0, true, ps8Var, uleVar);
        this.T = (byte) 4;
        this.U = a1bVar;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        hg6 hg6Var;
        mg6 mg6Var;
        byte b = this.T;
        Object obj = this.U;
        switch (b) {
            case 2:
                super.t(ci9Var, i);
                if8 if8Var = (if8) obj;
                if (if8Var.H) {
                    View view = ci9Var.a;
                    if ((view instanceof hg6) && (mg6Var = (hg6Var = (hg6) view).O) != null && mg6Var.a == if8Var.y) {
                        hg6Var.a();
                        if8Var.H = false;
                        return;
                    }
                    return;
                }
                return;
            case 3:
            default:
                super.t(ci9Var, i);
                return;
            case 4:
                super.t(ci9Var, i);
                View view2 = ci9Var.a;
                if (view2 instanceof y0b) {
                    y0b y0bVar = (y0b) view2;
                    w0b w0bVar = y0bVar.w;
                    boolean W0 = ((a1b) obj).W0(w0bVar);
                    y0bVar.c.f(W0, false);
                    y0bVar.r.a(W0, false);
                    y0bVar.setOnClickListener(new rz8(this, w0bVar, (byte) 19));
                    return;
                }
                return;
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        ule uleVar;
        ule uleVar2;
        byte b = this.T;
        Object obj = this.U;
        switch (b) {
            case 0:
                dc dcVar = (dc) obj;
                if (i == 42) {
                    bm5 bm5Var = new bm5(dcVar.getParentActivity(), yle.F6, 21, 0, false, dc.J0(dcVar));
                    bm5Var.setHeight(25);
                    return new ci9(bm5Var);
                }
                return super.x(viewGroup, i);
            case 1:
                bi1 bi1Var = (bi1) obj;
                if (i == 42) {
                    bm5 bm5Var2 = new bm5(bi1Var.getParentActivity(), yle.F6, 21, 0, false, bi1.K0(bi1Var));
                    bm5Var2.setHeight(25);
                    return new ci9(bm5Var2);
                }
                return super.x(viewGroup, i);
            case 2:
            case 4:
            default:
                return super.x(viewGroup, i);
            case 3:
                gn9 gn9Var = (gn9) obj;
                if (i == 0) {
                    return new ci9(new bm5(gn9Var.getContext(), yle.F6, 13, 12, 4, false, false, gn9Var.K0));
                }
                if (i == 42) {
                    return new ci9(new bm5(gn9Var.getContext(), yle.F6, 13, 12, 4, false, true, gn9Var.K0));
                }
                return super.x(viewGroup, i);
            case 5:
                l9b l9bVar = (l9b) obj;
                if (i == 42) {
                    Activity parentActivity = l9bVar.getParentActivity();
                    int i2 = yle.F6;
                    uleVar = ((e) l9bVar).resourceProvider;
                    bm5 bm5Var3 = new bm5(parentActivity, i2, 21, 0, false, uleVar);
                    bm5Var3.setHeight(25);
                    return new ci9(bm5Var3);
                }
                return super.x(viewGroup, i);
            case 6:
                wfe wfeVar = (wfe) obj;
                if (i == 42) {
                    Activity parentActivity2 = wfeVar.getParentActivity();
                    int i3 = yle.F6;
                    uleVar2 = ((e) wfeVar).resourceProvider;
                    bm5 bm5Var4 = new bm5(parentActivity2, i3, 21, 0, false, uleVar2);
                    bm5Var4.setHeight(25);
                    return new ci9(bm5Var4);
                }
                return super.x(viewGroup, i);
            case 7:
                r8f r8fVar = (r8f) obj;
                if (i == 0) {
                    return new ci9(new bm5(r8fVar.getContext(), yle.F6, 13, 12, 4, false, false, r8fVar.K0));
                }
                return super.x(viewGroup, i);
        }
    }

    @Override
    public final void y(ci9 ci9Var) {
        hg6 hg6Var;
        mg6 mg6Var;
        switch (this.T) {
            case 2:
                super.y(ci9Var);
                if8 if8Var = (if8) this.U;
                if (if8Var.H) {
                    View view = ci9Var.a;
                    if ((view instanceof hg6) && (mg6Var = (hg6Var = (hg6) view).O) != null && mg6Var.a == if8Var.y) {
                        hg6Var.a();
                        if8Var.H = false;
                        return;
                    }
                    return;
                }
                return;
            default:
                super.y(ci9Var);
                return;
        }
    }

    public xb(KeyEvent.Callback callback, ch9 ch9Var, Context context, int i, nbf nbfVar, ule uleVar, byte b) {
        super(ch9Var, context, i, 0, false, nbfVar, uleVar);
        this.T = b;
        this.U = callback;
    }

    public xb(z85 z85Var, ch9 ch9Var, Activity activity, int i, int i2, nbf nbfVar, ule uleVar, byte b) {
        super(ch9Var, activity, i, i2, true, nbfVar, uleVar);
        this.T = b;
        this.U = z85Var;
    }
}
