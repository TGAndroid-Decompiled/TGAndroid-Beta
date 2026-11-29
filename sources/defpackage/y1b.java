package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class y1b extends nz0 implements kp7 {
    public final FrameLayout S1;
    public ncc T1;
    public boolean U1;

    public y1b(Context context, wqb wqbVar) {
        super(context, null, false, false, wqbVar);
        u99 u99Var = this.n1;
        int i = this.u0;
        u99Var.setPadding(i, 0, i, 0);
        this.n1.setOnItemClickListener(new u59(this, (byte) 15));
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        this.n1.setItemAnimator(hd3Var);
        int i2 = brb.d6;
        u0(i2);
        L(i2);
        this.o1.setTitle(nd6.M0(2131744776, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        n86 n86Var = new n86(context, wqbVar);
        frameLayout.setPadding(0, hm.L(11.0f), 0, hm.L(11.0f));
        n86Var.setTextSize(1, 12.0f);
        asb.X(n86Var, brb.B6, wqbVar);
        asb.G(n86Var, brb.Xc, wqbVar);
        n86Var.setText(hm.N2(nd6.M0(2131744592, null), -1, 0, new mma(this, (byte) 17), null));
        n86Var.setGravity(17);
        n86Var.setMaxWidth(ei5.a(n86Var.getText(), n86Var.getPaint()));
        frameLayout.addView(n86Var, dve.e(-2, -1, 17));
        asb.h(brb.h5, wqbVar, frameLayout);
        this.b.addView(new xk4(getContext()), dve.c(-1.0f, -1));
        ncc nccVar = this.T1;
        if (nccVar != null) {
            nccVar.O(false);
        }
    }

    @Override
    public final void H() {
        super.H();
        op7.f(this.a).n(this, op7.w3);
        op7.f(this.a).n(this, op7.z3);
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(this.n1, getContext(), this.a, 0, true, new tl8(this, (byte) 27), this.J0);
        this.T1 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        return nd6.M0(2131744776, null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ncc nccVar;
        if ((i == op7.w3 || i == op7.z3) && (nccVar = this.T1) != null) {
            nccVar.O(true);
        }
    }

    @Override
    public final void show() {
        ns1 ns1Var;
        long j = e0b.v(this.a, false).m().amount;
        e Q = LaunchActivity.Q();
        if (Q instanceof zv1) {
            zv1 zv1Var = (zv1) Q;
            if (zv1Var.Y7() && (ns1Var = zv1Var.a0) != null) {
                ns1Var.U();
            }
        }
        super.show();
        op7.f(this.a).b(this, op7.w3);
        op7.f(this.a).b(this, op7.z3);
    }
}
