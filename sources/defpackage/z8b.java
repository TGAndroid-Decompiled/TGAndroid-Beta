package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class z8b extends wz0 implements nv7 {
    public final FrameLayout O1;
    public rjc P1;
    public boolean Q1;

    public z8b(Context context, yxb yxbVar) {
        super(context, null, false, false, yxbVar);
        dg9 dg9Var = this.j1;
        int i = this.s0;
        dg9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new gc9(this, (byte) 15));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        int i2 = cyb.X5;
        p0(i2);
        I(i2);
        this.k1.setTitle(hi6.M0(2131744711, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        fd6 fd6Var = new fd6(context, yxbVar);
        frameLayout.setPadding(0, bm.M(11.0f), 0, bm.M(11.0f));
        fd6Var.setTextSize(1, 12.0f);
        ezb.X(fd6Var, cyb.v6, yxbVar);
        ezb.G(fd6Var, cyb.Rc, yxbVar);
        fd6Var.setText(bm.Q2(hi6.M0(2131744527, null), -1, 0, new x8b(this, (byte) 1), null));
        fd6Var.setGravity(17);
        fd6Var.setMaxWidth(um5.a(fd6Var.getText(), fd6Var.getPaint()));
        frameLayout.addView(fd6Var, h3f.e(-2, -1, 17));
        ezb.h(cyb.b5, yxbVar, frameLayout);
        this.b.addView(new qn4(getContext()), h3f.c(-1.0f, -1));
        rjc rjcVar = this.P1;
        if (rjcVar != null) {
            rjcVar.O(false);
        }
    }

    @Override
    public final cg9 B0(dg9 dg9Var) {
        rjc rjcVar = new rjc(this.j1, getContext(), this.a, 0, true, new fr8(this, (byte) 29), this.H0);
        this.P1 = rjcVar;
        rjcVar.r = false;
        return rjcVar;
    }

    @Override
    public final CharSequence E0() {
        return hi6.M0(2131744711, null);
    }

    @Override
    public final void F() {
        super.F();
        rv7.f(this.a).n(this, rv7.y3);
        rv7.f(this.a).n(this, rv7.B3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rjc rjcVar;
        if ((i == rv7.y3 || i == rv7.B3) && (rjcVar = this.P1) != null) {
            rjcVar.O(true);
        }
    }

    @Override
    public final void show() {
        ws1 ws1Var;
        long j = d7b.v(this.a, false).m().amount;
        e Q = LaunchActivity.Q();
        if (Q instanceof gw1) {
            gw1 gw1Var = (gw1) Q;
            if (gw1Var.U7() && (ws1Var = gw1Var.a0) != null) {
                ws1Var.V();
            }
        }
        super.show();
        rv7.f(this.a).b(this, rv7.y3);
        rv7.f(this.a).b(this, rv7.B3);
    }
}
