package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
public final class xd5 extends wi1 {
    public pi1 A0;
    public float B0;
    public boolean C0;

    public xd5(long j) {
        super(j);
        this.d = true;
    }

    public static a m1(xd5 xd5Var) {
        return xd5Var.actionBar;
    }

    public static a n1(xd5 xd5Var) {
        return xd5Var.actionBar;
    }

    @Override
    public final void B0() {
        fv fvVar = new fv(this, getParentActivity(), this.resourceProvider, (byte) 23);
        this.N = fvVar;
        fvVar.setOnScrollListener(new wp2(this, (byte) 17));
        this.N.setSections(true);
    }

    @Override
    public final int D0() {
        return getMessagesController().m4.g2.f();
    }

    @Override
    public final int E0() {
        return 2131749163;
    }

    @Override
    public final int F0() {
        return 2131749165;
    }

    @Override
    public final int I0() {
        return 2131749161;
    }

    @Override
    public final int J0() {
        return getMessagesController().m4.k2.f();
    }

    @Override
    public final int K0() {
        return 2131749162;
    }

    @Override
    public final int L0() {
        return getMessagesController().m4.l2.f();
    }

    @Override
    public final int M0() {
        return 4;
    }

    @Override
    public final int N0() {
        return getMessagesController().m4.m2.f();
    }

    @Override
    public final int O0() {
        return 2131749126;
    }

    @Override
    public final int P0() {
        return 2131749120;
    }

    @Override
    public final int Q0() {
        return 2131749121;
    }

    @Override
    public final int R0() {
        return 2131749106;
    }

    @Override
    public final int S0() {
        return getMessagesController().m4.j2.f();
    }

    @Override
    public final int T0() {
        return 2131749107;
    }

    @Override
    public final boolean V0() {
        return de2.c0(getMessagesController().N0(Long.valueOf(-this.a)));
    }

    @Override
    public final void a1(final int i) {
        if (this.c != null && !this.C0) {
            this.C0 = true;
            ye7.t1(this.currentAccount).H0().b(this.a, this.c, new rfc() {
                @Override
                public final void a(Object obj) {
                    xd5.this.o1(i, (wh1) obj);
                }
            });
        }
    }

    @Override
    public final View createView(Context context) {
        View createView = super.createView(context);
        g1(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle("");
        ((ViewGroup) createView).addView(this.actionBar);
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new vd5(this, (FrameLayout) createView));
        return createView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == op7.T && ((TLRPC.ChatFull) objArr[0]).id == (-this.a)) {
            i1();
        }
    }

    @Override
    public final void e1(boolean z) {
        int i;
        super.e1(z);
        pi1 pi1Var = this.A0;
        if (pi1Var != null) {
            TextView textView = pi1Var.d;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
            if (tL_premium_boostsStatus != null) {
                i = tL_premium_boostsStatus.boosts;
            } else {
                i = 0;
            }
            textView.setText(hm.S2(nd6.G(i, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override
    public final void g1(boolean z) {
        super.g1(z);
        this.actionBar.setBackgroundColor(0);
        go2 go2Var = new go2(new ColorDrawable(brb.v0(brb.d6, this.resourceProvider)), brb.W0(getParentActivity(), 2131231234, brb.b7), 0, 0);
        go2Var.x = true;
        this.P.setBackground(go2Var);
        this.N.setBackgroundColor(getThemedColor(brb.a7));
        pi1 pi1Var = this.A0;
        if (pi1Var != null && !z) {
            pi1Var.a.b(this.currentAccount, this.s, false);
            this.A0.b.b(this.s, false);
            this.A0.updateColors();
        }
    }

    @Override
    public final void j1() {
        ji1 ji1Var;
        ji1 ji1Var2;
        this.a0 = 0;
        boolean z = true;
        this.b0 = true;
        this.c0 = 2;
        this.S = 4;
        this.d0 = 3;
        if (this.x == 0 && this.s < 0) {
            int i = this.f0;
            this.f0 = -1;
            if (i >= 0 && (ji1Var2 = this.O) != null) {
                ji1Var2.s(i);
                this.O.g(this.d0);
            }
        } else {
            if (this.f0 < 0) {
                z = false;
            }
            this.S = 5;
            this.f0 = 4;
            if (!z && (ji1Var = this.O) != null) {
                ji1Var.i(4);
                this.O.g(this.d0);
                this.N.x0(0);
            }
        }
        int i2 = this.S;
        this.e0 = i2;
        this.i0 = i2 + 1;
        this.j0 = i2 + 2;
        this.g0 = i2 + 3;
        this.S = i2 + 5;
        this.h0 = i2 + 4;
        TLRPC.ChatFull O0 = getMessagesController().O0(-this.a);
        if (O0 != null && O0.can_set_stickers) {
            int i3 = this.S;
            this.k0 = i3;
            this.S = i3 + 2;
            this.l0 = i3 + 1;
        } else {
            this.k0 = -1;
            this.l0 = -1;
        }
        int i4 = this.S;
        this.T = i4;
        this.X = i4 + 1;
        this.Y = i4 + 2;
        this.S = i4 + 4;
        this.Z = i4 + 3;
    }

    public final void o1(int i, wh1 wh1Var) {
        if (wh1Var != null && getParentActivity() != null) {
            wd5 wd5Var = new wd5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
            wd5Var.s1(wh1Var);
            wd5Var.r1(this.c, true);
            wd5Var.t1(this.a);
            wd5Var.show();
            return;
        }
        this.C0 = false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        pi1 pi1Var = this.A0;
        if (pi1Var != null) {
            pi1Var.a();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        op7.f(this.currentAccount).b(this, op7.T);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.f(this.currentAccount).n(this, op7.T);
    }

    @Override
    public final void z0() {
        y0();
        u99 u99Var = this.N;
        if (u99Var != null) {
            u99Var.setBackgroundColor(getThemedColor(brb.a7));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null && (frameLayout.getBackground() instanceof go2)) {
            Drawable drawable = ((go2) this.P.getBackground()).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(brb.v0(brb.d6, this.resourceProvider));
                this.P.invalidate();
            }
        }
    }
}
