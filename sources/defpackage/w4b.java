package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class w4b extends mz0 implements as7 {
    public final FrameLayout O1;
    public lfc P1;
    public boolean Q1;

    public w4b(Context context, stb stbVar) {
        super(context, null, false, false, stbVar);
        mc9 mc9Var = this.j1;
        int i = this.s0;
        mc9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new d99(this, (byte) 14));
        zd3 zd3Var = new zd3();
        zd3Var.m = false;
        zd3Var.C = false;
        zd3Var.o(k63.h);
        zd3Var.n(350L);
        this.j1.setItemAnimator(zd3Var);
        int i2 = wtb.d6;
        p0(i2);
        I(i2);
        this.k1.setTitle(qf6.M0(2131744791, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        oa6 oa6Var = new oa6(context, stbVar);
        frameLayout.setPadding(0, pl.M(11.0f), 0, pl.M(11.0f));
        oa6Var.setTextSize(1, 12.0f);
        uub.X(oa6Var, wtb.B6, stbVar);
        uub.G(oa6Var, wtb.Xc, stbVar);
        oa6Var.setText(pl.P2(qf6.M0(2131744607, null), -1, 0, new doa(this, (byte) 19), null));
        oa6Var.setGravity(17);
        oa6Var.setMaxWidth(gk5.a(oa6Var.getText(), oa6Var.getPaint()));
        frameLayout.addView(oa6Var, sye.e(-2, -1, 17));
        uub.h(wtb.h5, stbVar, frameLayout);
        this.b.addView(new mm4(getContext()), sye.c(-1.0f, -1));
        lfc lfcVar = this.P1;
        if (lfcVar != null) {
            lfcVar.O(false);
        }
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(this.j1, getContext(), this.a, 0, true, new rn8(this, (byte) 28), this.H0);
        this.P1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override
    public final void E() {
        super.E();
        es7.f(this.a).n(this, es7.w3);
        es7.f(this.a).n(this, es7.z3);
    }

    @Override
    public final CharSequence E0() {
        return qf6.M0(2131744791, null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lfc lfcVar;
        if ((i == es7.w3 || i == es7.z3) && (lfcVar = this.P1) != null) {
            lfcVar.O(true);
        }
    }

    @Override
    public final void show() {
        os1 os1Var;
        long j = c3b.v(this.a, false).m().amount;
        e Q = LaunchActivity.Q();
        if (Q instanceof cw1) {
            cw1 cw1Var = (cw1) Q;
            if (cw1Var.X7() && (os1Var = cw1Var.a0) != null) {
                os1Var.V();
            }
        }
        super.show();
        es7.f(this.a).b(this, es7.w3);
        es7.f(this.a).b(this, es7.z3);
    }
}
