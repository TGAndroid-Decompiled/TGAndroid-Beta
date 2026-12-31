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
public final class zf5 extends ti1 {
    public ni1 D0;
    public float E0;
    public boolean F0;

    public zf5(long j) {
        super(j);
        this.d = true;
    }

    public static a u1(zf5 zf5Var) {
        return zf5Var.actionBar;
    }

    public static a v1(zf5 zf5Var) {
        return zf5Var.actionBar;
    }

    @Override
    public final void H0() {
        F0();
        rb9 rb9Var = this.Q;
        if (rb9Var != null) {
            rb9Var.setBackgroundColor(getThemedColor(ave.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null && (frameLayout.getBackground() instanceof in2)) {
            Drawable drawable = ((in2) this.S.getBackground()).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(ave.u0(ave.X5, this.resourceProvider));
                this.S.invalidate();
            }
        }
    }

    @Override
    public final void J0() {
        pv pvVar = new pv(this, getParentActivity(), this.resourceProvider, (byte) 25);
        this.Q = pvVar;
        pvVar.setOnScrollListener(new qo2(this, (byte) 20));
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
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new xf5(this, (FrameLayout) createView));
        return createView;
    }

    @Override
    public final boolean d1() {
        return gd2.c0(getMessagesController().O0(Long.valueOf(-this.a)));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == ws7.V && ((lqb) objArr[0]).id == (-this.a)) {
            q1();
        }
    }

    @Override
    public final void i1(final int i) {
        if (this.c != null && !this.F0) {
            this.F0 = true;
            gg7.w1(this.currentAccount).I0().G(this.a, this.c, new yjf() {
                @Override
                public final void a(Object obj) {
                    zf5.this.w1(i, (vh1) obj);
                }
            });
        }
    }

    @Override
    public final void m1(boolean z) {
        int i;
        super.m1(z);
        ni1 ni1Var = this.D0;
        if (ni1Var != null) {
            TextView textView = ni1Var.d;
            osd osdVar = this.c;
            if (osdVar != null) {
                i = osdVar.boosts;
            } else {
                i = 0;
            }
            textView.setText(pm.X2(rf6.G(i, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override
    public final void o1(boolean z) {
        super.o1(z);
        this.actionBar.setBackgroundColor(0);
        in2 in2Var = new in2(new ColorDrawable(ave.u0(ave.X5, this.resourceProvider)), ave.Y0(getParentActivity(), 2131231239, ave.V6), 0, 0);
        in2Var.x = true;
        this.S.setBackground(in2Var);
        this.Q.setBackgroundColor(getThemedColor(ave.U6));
        ni1 ni1Var = this.D0;
        if (ni1Var != null && !z) {
            ni1Var.a.b(this.currentAccount, this.s, false);
            this.D0.b.b(this.s, false);
            this.D0.updateColors();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ni1 ni1Var = this.D0;
        if (ni1Var != null) {
            ni1Var.a();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.V);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.V);
    }

    @Override
    public final void r1() {
        hi1 hi1Var;
        hi1 hi1Var2;
        this.d0 = 0;
        boolean z = true;
        this.e0 = true;
        this.f0 = 2;
        this.V = 4;
        this.g0 = 3;
        if (this.x == 0 && this.s < 0) {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (hi1Var2 = this.R) != null) {
                hi1Var2.s(i);
                this.R.g(this.g0);
            }
        } else {
            if (this.i0 < 0) {
                z = false;
            }
            this.V = 5;
            this.i0 = 4;
            if (!z && (hi1Var = this.R) != null) {
                hi1Var.i(4);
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
        lqb P0 = getMessagesController().P0(-this.a);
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

    public final void w1(int i, vh1 vh1Var) {
        if (vh1Var != null && getParentActivity() != null) {
            yf5 yf5Var = new yf5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
            yf5Var.n1(vh1Var);
            yf5Var.m1(this.c, true);
            yf5Var.o1(this.a);
            yf5Var.show();
            return;
        }
        this.F0 = false;
    }
}
