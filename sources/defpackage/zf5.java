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
public final class zf5 extends yi1 {
    public ri1 A0;
    public float B0;
    public boolean C0;

    public zf5(long j) {
        super(j);
        this.d = true;
    }

    public static a m1(zf5 zf5Var) {
        return zf5Var.actionBar;
    }

    public static a n1(zf5 zf5Var) {
        return zf5Var.actionBar;
    }

    @Override
    public final void B0() {
        su suVar = new su(this, getParentActivity(), this.resourceProvider, (byte) 23);
        this.N = suVar;
        suVar.setOnScrollListener(new hq2(this, (byte) 17));
        this.N.setSections(true);
    }

    @Override
    public final int D0() {
        return getMessagesController().n4.i2.f();
    }

    @Override
    public final int E0() {
        return 2131749187;
    }

    @Override
    public final int F0() {
        return 2131749189;
    }

    @Override
    public final int I0() {
        return 2131749185;
    }

    @Override
    public final int J0() {
        return getMessagesController().n4.m2.f();
    }

    @Override
    public final int K0() {
        return 2131749186;
    }

    @Override
    public final int L0() {
        return getMessagesController().n4.n2.f();
    }

    @Override
    public final int M0() {
        return 4;
    }

    @Override
    public final int N0() {
        return getMessagesController().n4.o2.f();
    }

    @Override
    public final int O0() {
        return 2131749150;
    }

    @Override
    public final int P0() {
        return 2131749144;
    }

    @Override
    public final int Q0() {
        return 2131749145;
    }

    @Override
    public final int R0() {
        return 2131749130;
    }

    @Override
    public final int S0() {
        return getMessagesController().n4.l2.f();
    }

    @Override
    public final int T0() {
        return 2131749131;
    }

    @Override
    public final boolean V0() {
        return oe2.c0(getMessagesController().M0(Long.valueOf(-this.a)));
    }

    @Override
    public final void a1(final int i) {
        if (this.c != null && !this.C0) {
            this.C0 = true;
            ah7.s1(this.currentAccount).G0().b(this.a, this.c, new qic() {
                @Override
                public final void a(Object obj) {
                    zf5.this.o1(i, (yh1) obj);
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
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new xf5(this, (FrameLayout) createView));
        return createView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == es7.T && ((TLRPC.ChatFull) objArr[0]).id == (-this.a)) {
            i1();
        }
    }

    @Override
    public final void e1(boolean z) {
        int i;
        super.e1(z);
        ri1 ri1Var = this.A0;
        if (ri1Var != null) {
            TextView textView = ri1Var.d;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
            if (tL_premium_boostsStatus != null) {
                i = tL_premium_boostsStatus.boosts;
            } else {
                i = 0;
            }
            textView.setText(pl.U2(qf6.G(i, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override
    public final void g1(boolean z) {
        super.g1(z);
        this.actionBar.setBackgroundColor(0);
        qo2 qo2Var = new qo2(new ColorDrawable(wtb.v0(wtb.d6, this.resourceProvider)), wtb.W0(getParentActivity(), 2131231236, wtb.b7), 0, 0);
        qo2Var.x = true;
        this.P.setBackground(qo2Var);
        this.N.setBackgroundColor(getThemedColor(wtb.a7));
        ri1 ri1Var = this.A0;
        if (ri1Var != null && !z) {
            ri1Var.a.b(this.currentAccount, this.s, false);
            this.A0.b.b(this.s, false);
            this.A0.updateColors();
        }
    }

    @Override
    public final void j1() {
        li1 li1Var;
        li1 li1Var2;
        this.a0 = 0;
        boolean z = true;
        this.b0 = true;
        this.c0 = 2;
        this.S = 4;
        this.d0 = 3;
        if (this.x == 0 && this.s < 0) {
            int i = this.f0;
            this.f0 = -1;
            if (i >= 0 && (li1Var2 = this.O) != null) {
                li1Var2.s(i);
                this.O.g(this.d0);
            }
        } else {
            if (this.f0 < 0) {
                z = false;
            }
            this.S = 5;
            this.f0 = 4;
            if (!z && (li1Var = this.O) != null) {
                li1Var.i(4);
                this.O.g(this.d0);
                this.N.z0(0);
            }
        }
        int i2 = this.S;
        this.e0 = i2;
        this.i0 = i2 + 1;
        this.j0 = i2 + 2;
        this.g0 = i2 + 3;
        this.S = i2 + 5;
        this.h0 = i2 + 4;
        TLRPC.ChatFull N0 = getMessagesController().N0(-this.a);
        if (N0 != null && N0.can_set_stickers) {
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

    public final void o1(int i, yh1 yh1Var) {
        if (yh1Var != null && getParentActivity() != null) {
            yf5 yf5Var = new yf5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
            yf5Var.m1(yh1Var);
            yf5Var.l1(this.c, true);
            yf5Var.n1(this.a);
            yf5Var.show();
            return;
        }
        this.C0 = false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ri1 ri1Var = this.A0;
        if (ri1Var != null) {
            ri1Var.a();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        es7.f(this.currentAccount).b(this, es7.T);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es7.f(this.currentAccount).n(this, es7.T);
    }

    @Override
    public final void z0() {
        y0();
        mc9 mc9Var = this.N;
        if (mc9Var != null) {
            mc9Var.setBackgroundColor(getThemedColor(wtb.a7));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null && (frameLayout.getBackground() instanceof qo2)) {
            Drawable drawable = ((qo2) this.P.getBackground()).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(wtb.v0(wtb.d6, this.resourceProvider));
                this.P.invalidate();
            }
        }
    }
}
