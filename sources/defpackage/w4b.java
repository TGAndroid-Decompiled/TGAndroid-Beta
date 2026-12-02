package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class w4b extends lz0 implements as7 {
    public final FrameLayout O1;
    public lfc P1;
    public boolean Q1;

    public w4b(Context context, stb stbVar) {
        super(context, null, false, false, stbVar);
        mc9 mc9Var = this.j1;
        int i = this.s0;
        mc9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new d99(this, (byte) 14));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        int i2 = xtb.d6;
        p0(i2);
        I(i2);
        this.k1.setTitle(pf6.M0(2131744794, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        na6 na6Var = new na6(context, stbVar);
        frameLayout.setPadding(0, ol.M(11.0f), 0, ol.M(11.0f));
        na6Var.setTextSize(1, 12.0f);
        vub.X(na6Var, xtb.B6, stbVar);
        vub.G(na6Var, xtb.Xc, stbVar);
        na6Var.setText(ol.O2(pf6.M0(2131744610, null), -1, 0, new foa(this, (byte) 18), null));
        na6Var.setGravity(17);
        na6Var.setMaxWidth(fk5.a(na6Var.getText(), na6Var.getPaint()));
        frameLayout.addView(na6Var, tye.e(-2, -1, 17));
        vub.h(xtb.h5, stbVar, frameLayout);
        this.b.addView(new mm4(getContext()), tye.c(-1.0f, -1));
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
        return pf6.M0(2131744794, null);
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
        ns1 ns1Var;
        long j = c3b.v(this.a, false).m().amount;
        e Q = LaunchActivity.Q();
        if (Q instanceof bw1) {
            bw1 bw1Var = (bw1) Q;
            if (bw1Var.X7() && (ns1Var = bw1Var.a0) != null) {
                ns1Var.V();
            }
        }
        super.show();
        es7.f(this.a).b(this, es7.w3);
        es7.f(this.a).b(this, es7.z3);
    }
}
