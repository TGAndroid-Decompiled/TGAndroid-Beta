package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.a;
public final class yi5 extends kj1 {
    public dj1 D0;
    public float E0;
    public boolean F0;

    public yi5(long j) {
        super(j);
        this.d = true;
    }

    public static a u1(yi5 yi5Var) {
        return yi5Var.actionBar;
    }

    public static a v1(yi5 yi5Var) {
        return yi5Var.actionBar;
    }

    @Override
    public final void H0() {
        G0();
        ch9 ch9Var = this.Q;
        if (ch9Var != null) {
            ch9Var.setBackgroundColor(getThemedColor(yle.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null && (frameLayout.getBackground() instanceof wo2)) {
            Drawable drawable = ((wo2) this.S.getBackground()).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(yle.u0(yle.X5, this.resourceProvider));
                this.S.invalidate();
            }
        }
    }

    @Override
    public final void J0() {
        ov ovVar = new ov(this, getParentActivity(), this.resourceProvider, (byte) 25);
        this.Q = ovVar;
        ovVar.setOnScrollListener(new fq2(this, (byte) 19));
        this.Q.setSections(true);
    }

    @Override
    public final int L0() {
        return getMessagesController().r4.q2.f();
    }

    @Override
    public final int M0() {
        return 2131749083;
    }

    @Override
    public final int N0() {
        return 2131749085;
    }

    @Override
    public final int Q0() {
        return 2131749081;
    }

    @Override
    public final int R0() {
        return getMessagesController().r4.u2.f();
    }

    @Override
    public final int S0() {
        return 2131749082;
    }

    @Override
    public final int T0() {
        return getMessagesController().r4.v2.f();
    }

    @Override
    public final int U0() {
        return 4;
    }

    @Override
    public final int V0() {
        return getMessagesController().r4.w2.f();
    }

    @Override
    public final int W0() {
        return 2131749046;
    }

    @Override
    public final int X0() {
        return 2131749040;
    }

    @Override
    public final int Y0() {
        return 2131749041;
    }

    @Override
    public final int Z0() {
        return 2131749026;
    }

    @Override
    public final int a1() {
        return getMessagesController().r4.t2.f();
    }

    @Override
    public final int b1() {
        return 2131749027;
    }

    @Override
    public final View createView(Context context) {
        View createView = super.createView(context);
        o1(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle("");
        ((ViewGroup) createView).addView(this.actionBar);
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new wi5(this, (FrameLayout) createView));
        return createView;
    }

    @Override
    public final boolean d1() {
        return qe2.c0(getMessagesController().O0(Long.valueOf(-this.a)));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == ex7.V && ((dxb) objArr[0]).id == (-this.a)) {
            q1();
        }
    }

    @Override
    public final void i1(final int i) {
        if (this.c != null && !this.F0) {
            this.F0 = true;
            mk7.w1(this.currentAccount).I0().b(this.a, this.c, new ubf() {
                @Override
                public final void a(Object obj) {
                    yi5.this.w1(i, (ki1) obj);
                }
            });
        }
    }

    @Override
    public final void m1(boolean z) {
        int i;
        super.m1(z);
        dj1 dj1Var = this.D0;
        if (dj1Var != null) {
            TextView textView = dj1Var.d;
            ujd ujdVar = this.c;
            if (ujdVar != null) {
                i = ujdVar.boosts;
            } else {
                i = 0;
            }
            textView.setText(nm.X2(fj6.G(i, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override
    public final void o1(boolean z) {
        super.o1(z);
        this.actionBar.setBackgroundColor(0);
        wo2 wo2Var = new wo2(new ColorDrawable(yle.u0(yle.X5, this.resourceProvider)), yle.Y0(getParentActivity(), 2131231239, yle.V6), 0, 0);
        wo2Var.x = true;
        this.S.setBackground(wo2Var);
        this.Q.setBackgroundColor(getThemedColor(yle.U6));
        dj1 dj1Var = this.D0;
        if (dj1Var != null && !z) {
            dj1Var.a.b(this.currentAccount, this.s, false);
            this.D0.b.b(this.s, false);
            this.D0.updateColors();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        dj1 dj1Var = this.D0;
        if (dj1Var != null) {
            dj1Var.a();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.V);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.V);
    }

    @Override
    public final void r1() {
        xi1 xi1Var;
        xi1 xi1Var2;
        this.d0 = 0;
        boolean z = true;
        this.e0 = true;
        this.f0 = 2;
        this.V = 4;
        this.g0 = 3;
        if (this.x == 0 && this.s < 0) {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (xi1Var2 = this.R) != null) {
                xi1Var2.s(i);
                this.R.g(this.g0);
            }
        } else {
            if (this.i0 < 0) {
                z = false;
            }
            this.V = 5;
            this.i0 = 4;
            if (!z && (xi1Var = this.R) != null) {
                xi1Var.i(4);
                this.R.g(this.g0);
                this.Q.B0(0);
            }
        }
        int i2 = this.V;
        this.h0 = i2;
        this.l0 = i2 + 1;
        this.m0 = i2 + 2;
        this.j0 = i2 + 3;
        this.V = i2 + 5;
        this.k0 = i2 + 4;
        dxb P0 = getMessagesController().P0(-this.a);
        if (P0 != null && P0.can_set_stickers) {
            int i3 = this.V;
            this.n0 = i3;
            this.V = i3 + 2;
            this.o0 = i3 + 1;
        } else {
            this.n0 = -1;
            this.o0 = -1;
        }
        int i4 = this.V;
        this.W = i4;
        this.a0 = i4 + 1;
        this.b0 = i4 + 2;
        this.V = i4 + 4;
        this.c0 = i4 + 3;
    }

    public final void w1(int i, ki1 ki1Var) {
        if (ki1Var != null && getParentActivity() != null) {
            xi5 xi5Var = new xi5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
            xi5Var.n1(ki1Var);
            xi5Var.m1(this.c, true);
            xi5Var.o1(this.a);
            xi5Var.show();
            return;
        }
        this.F0 = false;
    }
}
