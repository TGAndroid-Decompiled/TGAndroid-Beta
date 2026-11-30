package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class y2b extends oy0 implements hq7 {
    public final FrameLayout S1;
    public jdc T1;
    public boolean U1;

    public y2b(Context context, trb trbVar) {
        super(context, null, false, false, trbVar);
        ra9 ra9Var = this.n1;
        int i = this.u0;
        ra9Var.setPadding(i, 0, i, 0);
        this.n1.setOnItemClickListener(new h79(this, (byte) 14));
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43.h);
        lc3Var.n(350L);
        this.n1.setItemAnimator(lc3Var);
        int i2 = xrb.d6;
        u0(i2);
        L(i2);
        this.o1.setTitle(xd6.M0(2131744800, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        v86 v86Var = new v86(context, trbVar);
        frameLayout.setPadding(0, hl.M(11.0f), 0, hl.M(11.0f));
        v86Var.setTextSize(1, 12.0f);
        vsb.X(v86Var, xrb.B6, trbVar);
        vsb.G(v86Var, xrb.Xc, trbVar);
        v86Var.setText(hl.O2(xd6.M0(2131744616, null), -1, 0, new lqa(this, (byte) 16), null));
        v86Var.setGravity(17);
        v86Var.setMaxWidth(ni5.a(v86Var.getText(), v86Var.getPaint()));
        frameLayout.addView(v86Var, rwe.e(-2, -1, 17));
        vsb.h(xrb.h5, trbVar, frameLayout);
        this.b.addView(new uk4(getContext()), rwe.c(-1.0f, -1));
        jdc jdcVar = this.T1;
        if (jdcVar != null) {
            jdcVar.O(false);
        }
    }

    @Override
    public final void H() {
        super.H();
        lq7.f(this.a).n(this, lq7.w3);
        lq7.f(this.a).n(this, lq7.z3);
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(this.n1, getContext(), this.a, 0, true, new wl8(this, (byte) 28), this.J0);
        this.T1 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        return xd6.M0(2131744800, null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jdc jdcVar;
        if ((i == lq7.w3 || i == lq7.z3) && (jdcVar = this.T1) != null) {
            jdcVar.O(true);
        }
    }

    @Override
    public final void show() {
        pr1 pr1Var;
        long j = e1b.v(this.a, false).m().amount;
        e Q = LaunchActivity.Q();
        if (Q instanceof cv1) {
            cv1 cv1Var = (cv1) Q;
            if (cv1Var.W7() && (pr1Var = cv1Var.a0) != null) {
                pr1Var.U();
            }
        }
        super.show();
        lq7.f(this.a).b(this, lq7.w3);
        lq7.f(this.a).b(this, lq7.z3);
    }
}
