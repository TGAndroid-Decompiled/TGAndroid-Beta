package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class yo3 extends d4a {
    public boolean W;
    public fq3 a0;
    public final zp3 b0;
    public final Context c0;
    public final gq3 d0;

    public yo3(gq3 gq3Var, Context context, zp3 zp3Var, Context context2) {
        super(context);
        this.d0 = gq3Var;
        this.b0 = zp3Var;
        this.c0 = context2;
        this.e = 0.0f;
        this.n = new rp((int[]) null);
        this.Q = true;
    }

    @Override
    public final void d(boolean z) {
        fq3 fq3Var = this.a0;
        fq3Var.c.G = true;
        fq3Var.d.N(this.a0.a, c());
        fq3 fq3Var2 = this.a0;
        fq3Var2.d.K = false;
        fq3Var2.K.K = false;
        gq3 gq3Var = this.d0;
        gq3Var.c5(false, true);
        this.a0.a.setClipChildren(true);
        this.a0.a.invalidate();
        this.a0.d.f();
        this.a0.K.f();
        this.a0.a.J1(null, 0.0f, z);
        gq3Var.H = false;
        this.b0.requestLayout();
        if (!c()) {
            gq3Var.U = true;
            if (gq3Var.R != 0.0f) {
                gq3Var.V = true;
            }
            View view = gq3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        np3 np3Var = gq3Var.G0;
        if (np3Var != null) {
            np3Var.S();
        }
        gq3Var.A5(false, true);
        gq3Var.g3();
        gq3Var.y5();
    }

    @Override
    public final void e(boolean z) {
        int i;
        float f;
        ka5 ka5Var;
        int i2;
        gq3 gq3Var = this.d0;
        gq3Var.H = true;
        gq3Var.I = z;
        this.b0.requestLayout();
        fq3 fq3Var = gq3Var.i0[0];
        this.a0 = fq3Var;
        if (fq3Var.J == null) {
            fq3Var.J = new uo9(this.c0, null);
            ka5Var = ((e) gq3Var).glassEngine;
            ka5Var.b(this.a0.J);
            this.a0.J.setLayoutManager(new xo3(this, this.a0));
            fq3 fq3Var2 = this.a0;
            int i3 = this.a0.s;
            int i4 = gq3Var.b3;
            boolean z2 = gq3Var.q2;
            ArrayList arrayList = gq3Var.N2;
            i2 = ((e) gq3Var).currentAccount;
            fq3Var2.K = new rq3(gq3Var, this.c0, i3, i4, z2, arrayList, i2, gq3Var.K);
            fq3 fq3Var3 = this.a0;
            rq3 rq3Var = fq3Var3.K;
            rq3Var.W = true;
            fq3Var3.J.setAdapter(rq3Var);
            fq3 fq3Var4 = this.a0;
            fq3Var4.addView(fq3Var4.J);
        }
        if (!z) {
            gq3Var.U = false;
            if (gq3Var.F3() && this.a0.s == 0) {
                i = 1;
            } else {
                i = 0;
            }
            vp9 O = this.a0.a.O(i, false);
            if (O != null && O.a.getTop() >= this.a0.a.getPaddingTop()) {
                f = 0.0f;
            } else {
                f = -gq3Var.x3();
            }
            gq3Var.e5(f);
        }
        this.a0.a.I0();
        fq3 fq3Var5 = this.a0;
        rq3 rq3Var2 = fq3Var5.K;
        rq3Var2.h = fq3Var5.s;
        rq3Var2.f();
        fq3 fq3Var6 = this.a0;
        fq3Var6.d.N(fq3Var6.a, false);
        fq3 fq3Var7 = this.a0;
        fq3Var7.d.K = true;
        fq3Var7.K.K = true;
        fq3Var7.c.H = false;
        gq3Var.c5(true, true);
        gq3Var.I3(this.W);
        this.a0.d.f();
        this.a0.K.f();
        float f2 = gq3Var.R;
        if (z) {
            f2 = -f2;
        }
        fq3 fq3Var8 = this.a0;
        fq3Var8.a.J1(fq3Var8.J, f2, false);
        this.a0.a.setClipChildren(false);
        this.a0.a.I0();
        gq3Var.g3();
        gq3Var.y5();
    }

    @Override
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        gq3 gq3Var = this.d0;
        aVar = ((e) gq3Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) gq3Var).actionBar;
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
        cq3 cq3Var;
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
        if (this.W != z) {
            this.W = z;
        }
        gq3 gq3Var = this.d0;
        View view = gq3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) gq3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) gq3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) gq3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) gq3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) gq3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) gq3Var).actionBar;
            ImageView backButton = aVar3.getBackButton();
            if (f != 1.0f) {
                f2 = 1.0f;
            }
            backButton.setAlpha(f2);
        }
        if (gq3Var.b3 != 0 || gq3Var.d3 != 0) {
            Paint paint = gq3Var.k1;
            int i = l8c.X5;
            paint.setColor(or2.f(f, gq3Var.getThemedColor(i), gq3Var.getThemedColor(i)));
        }
        fq3 fq3Var = this.a0;
        if (fq3Var != null) {
            fq3Var.a.setOpenRightFragmentProgress(f);
        }
        gq3Var.f3();
        gq3Var.k3();
        gq3Var.X2();
        gq3Var.h3();
        fq3 fq3Var2 = gq3Var.i0[0];
        if (fq3Var2 != null && (cq3Var = fq3Var2.a) != null) {
            cq3Var.requestLayout();
        }
        View view2 = gq3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
