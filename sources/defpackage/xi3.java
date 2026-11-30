package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class xi3 extends hq9 {
    public boolean T;
    public fk3 U;
    public final zj3 V;
    public final Context W;
    public final gk3 a0;

    public xi3(gk3 gk3Var, Context context, zj3 zj3Var, Context context2) {
        super(context);
        this.a0 = gk3Var;
        this.V = zj3Var;
        this.W = context2;
        this.e = 0.0f;
        this.n = new pn((int[]) null);
        this.N = true;
    }

    @Override
    public final void d(boolean z) {
        fk3 fk3Var = this.U;
        fk3Var.c.G = true;
        fk3Var.d.N(this.U.a, c());
        fk3 fk3Var2 = this.U;
        fk3Var2.d.H = false;
        fk3Var2.H.H = false;
        gk3 gk3Var = this.a0;
        gk3Var.T4(false, true);
        this.U.a.setClipChildren(true);
        this.U.a.invalidate();
        this.U.d.f();
        this.U.H.f();
        this.U.a.E1(null, 0.0f, z);
        gk3Var.E = false;
        this.V.requestLayout();
        if (!c()) {
            gk3Var.R = true;
            if (gk3Var.O != 0.0f) {
                gk3Var.S = true;
            }
            View view = gk3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        mj3 mj3Var = gk3Var.D0;
        if (mj3Var != null) {
            mj3Var.T();
        }
        gk3Var.r5(false, true);
        gk3Var.Y2();
        gk3Var.p5();
    }

    @Override
    public final void e(boolean z) {
        int i;
        float f;
        n05 n05Var;
        int i2;
        gk3 gk3Var = this.a0;
        gk3Var.E = true;
        gk3Var.F = z;
        this.V.requestLayout();
        fk3 fk3Var = gk3Var.f0[0];
        this.U = fk3Var;
        if (fk3Var.G == null) {
            fk3Var.G = new ra9(this.W, null);
            n05Var = ((e) gk3Var).glassEngine;
            n05Var.b(this.U.G);
            this.U.G.setLayoutManager(new wi3(this, this.U));
            fk3 fk3Var2 = this.U;
            int i3 = this.U.s;
            int i4 = gk3Var.Y2;
            boolean z2 = gk3Var.n2;
            ArrayList arrayList = gk3Var.K2;
            i2 = ((e) gk3Var).currentAccount;
            fk3Var2.H = new rk3(gk3Var, this.W, i3, i4, z2, arrayList, i2, gk3Var.H);
            fk3 fk3Var3 = this.U;
            rk3 rk3Var = fk3Var3.H;
            rk3Var.T = true;
            fk3Var3.G.setAdapter(rk3Var);
            fk3 fk3Var4 = this.U;
            fk3Var4.addView(fk3Var4.G);
        }
        if (!z) {
            gk3Var.R = false;
            if (gk3Var.x3() && this.U.s == 0) {
                i = 1;
            } else {
                i = 0;
            }
            ub9 M = this.U.a.M(i, false);
            if (M != null && M.a.getTop() >= this.U.a.getPaddingTop()) {
                f = 0.0f;
            } else {
                f = -gk3Var.p3();
            }
            gk3Var.V4(f);
        }
        this.U.a.F0();
        fk3 fk3Var5 = this.U;
        rk3 rk3Var2 = fk3Var5.H;
        rk3Var2.h = fk3Var5.s;
        rk3Var2.f();
        fk3 fk3Var6 = this.U;
        fk3Var6.d.N(fk3Var6.a, false);
        fk3 fk3Var7 = this.U;
        fk3Var7.d.H = true;
        fk3Var7.H.H = true;
        fk3Var7.c.H = false;
        gk3Var.T4(true, true);
        gk3Var.A3(this.T);
        this.U.d.f();
        this.U.H.f();
        float f2 = gk3Var.O;
        if (z) {
            f2 = -f2;
        }
        fk3 fk3Var8 = this.U;
        fk3Var8.a.E1(fk3Var8.G, f2, false);
        this.U.a.setClipChildren(false);
        this.U.a.F0();
        gk3Var.Y2();
        gk3Var.p5();
    }

    @Override
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        gk3 gk3Var = this.a0;
        aVar = ((e) gk3Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) gk3Var).actionBar;
            if (aVar2.getOccupyStatusBar()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void setOpenProgress(float f) {
        boolean z;
        a aVar;
        a aVar2;
        ck3 ck3Var;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        float f2 = 0.0f;
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (this.T != z) {
            this.T = z;
        }
        gk3 gk3Var = this.a0;
        View view = gk3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) gk3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) gk3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) gk3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) gk3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) gk3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) gk3Var).actionBar;
            ImageView backButton = aVar3.getBackButton();
            if (f != 1.0f) {
                f2 = 1.0f;
            }
            backButton.setAlpha(f2);
        }
        if (gk3Var.Y2 != 0 || gk3Var.a3 != 0) {
            Paint paint = gk3Var.h1;
            int i = xrb.d6;
            paint.setColor(fn2.f(f, gk3Var.getThemedColor(i), gk3Var.getThemedColor(i)));
        }
        fk3 fk3Var = this.U;
        if (fk3Var != null) {
            fk3Var.a.setOpenRightFragmentProgress(f);
        }
        gk3Var.X2();
        gk3Var.c3();
        gk3Var.P2();
        gk3Var.Z2();
        fk3 fk3Var2 = gk3Var.f0[0];
        if (fk3Var2 != null && (ck3Var = fk3Var2.a) != null) {
            ck3Var.requestLayout();
        }
        View view2 = gk3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
