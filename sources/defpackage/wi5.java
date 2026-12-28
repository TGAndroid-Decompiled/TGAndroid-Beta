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
public final class wi5 extends jj1 {
    public cj1 D0;
    public float E0;
    public boolean F0;

    public wi5(long j) {
        super(j);
        this.d = true;
    }

    public static a u1(wi5 wi5Var) {
        return wi5Var.actionBar;
    }

    public static a v1(wi5 wi5Var) {
        return wi5Var.actionBar;
    }

    @Override
    public final void H0() {
        G0();
        kf9 kf9Var = this.Q;
        if (kf9Var != null) {
            kf9Var.setBackgroundColor(getThemedColor(aje.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null && (frameLayout.getBackground() instanceof vo2)) {
            Drawable drawable = ((vo2) this.S.getBackground()).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(aje.u0(aje.X5, this.resourceProvider));
                this.S.invalidate();
            }
        }
    }

    @Override
    public final void J0() {
        ov ovVar = new ov(this, getParentActivity(), this.resourceProvider, (byte) 25);
        this.Q = ovVar;
        ovVar.setOnScrollListener(new eq2(this, (byte) 19));
        this.Q.setSections(true);
    }

    @Override
    public final int L0() {
        return getMessagesController().r4.o2.f();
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
        return getMessagesController().r4.s2.f();
    }

    @Override
    public final int S0() {
        return 2131749082;
    }

    @Override
    public final int T0() {
        return getMessagesController().r4.t2.f();
    }

    @Override
    public final int U0() {
        return 4;
    }

    @Override
    public final int V0() {
        return getMessagesController().r4.u2.f();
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
        return getMessagesController().r4.r2.f();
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
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new ui5(this, (FrameLayout) createView));
        return createView;
    }

    @Override
    public final boolean d1() {
        return pe2.c0(getMessagesController().O0(Long.valueOf(-this.a)));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == yv7.V && ((vub) objArr[0]).id == (-this.a)) {
            q1();
        }
    }

    @Override
    public final void i1(final int i) {
        if (this.c != null && !this.F0) {
            this.F0 = true;
            gj7.w1(this.currentAccount).I0().b(this.a, this.c, new d8f() {
                @Override
                public final void a(Object obj) {
                    wi5.this.w1(i, (ji1) obj);
                }
            });
        }
    }

    @Override
    public final void m1(boolean z) {
        int i;
        super.m1(z);
        cj1 cj1Var = this.D0;
        if (cj1Var != null) {
            TextView textView = cj1Var.d;
            ahd ahdVar = this.c;
            if (ahdVar != null) {
                i = ahdVar.boosts;
            } else {
                i = 0;
            }
            textView.setText(nm.X2(ki6.G(i, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override
    public final void o1(boolean z) {
        super.o1(z);
        this.actionBar.setBackgroundColor(0);
        vo2 vo2Var = new vo2(new ColorDrawable(aje.u0(aje.X5, this.resourceProvider)), aje.Y0(getParentActivity(), 2131231239, aje.V6), 0, 0);
        vo2Var.x = true;
        this.S.setBackground(vo2Var);
        this.Q.setBackgroundColor(getThemedColor(aje.U6));
        cj1 cj1Var = this.D0;
        if (cj1Var != null && !z) {
            cj1Var.a.b(this.currentAccount, this.s, false);
            this.D0.b.b(this.s, false);
            this.D0.updateColors();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        cj1 cj1Var = this.D0;
        if (cj1Var != null) {
            cj1Var.a();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        yv7.f(this.currentAccount).b(this, yv7.V);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.V);
    }

    @Override
    public final void r1() {
        wi1 wi1Var;
        wi1 wi1Var2;
        this.d0 = 0;
        boolean z = true;
        this.e0 = true;
        this.f0 = 2;
        this.V = 4;
        this.g0 = 3;
        if (this.x == 0 && this.s < 0) {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (wi1Var2 = this.R) != null) {
                wi1Var2.s(i);
                this.R.g(this.g0);
            }
        } else {
            if (this.i0 < 0) {
                z = false;
            }
            this.V = 5;
            this.i0 = 4;
            if (!z && (wi1Var = this.R) != null) {
                wi1Var.i(4);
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
        vub P0 = getMessagesController().P0(-this.a);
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

    public final void w1(int i, ji1 ji1Var) {
        if (ji1Var != null && getParentActivity() != null) {
            vi5 vi5Var = new vi5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
            vi5Var.n1(ji1Var);
            vi5Var.m1(this.c, true);
            vi5Var.o1(this.a);
            vi5Var.show();
            return;
        }
        this.F0 = false;
    }
}
