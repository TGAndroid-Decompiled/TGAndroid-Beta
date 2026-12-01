package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class y3b extends zy0 implements kr7 {
    public final uh2 O1;
    public final FrameLayout P1;
    public final TLRPC.User Q1;
    public final Runnable R1;
    public qec S1;
    public boolean T1;

    public y3b(Context context, atb atbVar, TLRPC.User user, Runnable runnable) {
        super(context, null, false, false, atbVar);
        this.Q1 = user;
        this.R1 = runnable;
        this.q1 = 0.2f;
        or7.f(this.a).b(this, or7.x3);
        or7.f(this.a).b(this, or7.z3);
        G();
        ub9 ub9Var = this.j1;
        int i = this.s0;
        ub9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new l89(this, (byte) 12));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        p0(etb.i5);
        uh2 uh2Var = new uh2(context, atbVar, (byte) 6);
        this.O1 = uh2Var;
        ((TextView) uh2Var.c).setText(ue6.M0(2131749370, null));
        t96 t96Var = (t96) uh2Var.d;
        t96Var.setText(TextUtils.concat(gl.T2(ue6.a0(null, null, 2131749372, rgc.l(user))), " ", gl.E2(gl.Q2(ue6.M0(2131749371, null).replace(' ', (char) 160), new Runnable(this) {
            public final y3b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                y3b y3bVar = this.b;
                switch (b) {
                    case 0:
                        vva vvaVar = new vva(y3bVar.getContext());
                        if (!gl.P1() && !gl.t1(y3bVar.f1) && (eVar = y3bVar.f1) != null) {
                            vvaVar.U(eVar);
                        }
                        vvaVar.show();
                        return;
                    default:
                        y01.u(y3bVar.getContext(), ue6.M0(2131744613, null));
                        return;
                }
            }
        }), true)));
        t96Var.setMaxWidth(kj5.a(t96Var.getText(), t96Var.getPaint()) + 1);
        this.k1.setTitle(E0());
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.q(user);
        ((ne0) uh2Var.b).g(user, bc0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P1 = frameLayout;
        t96 t96Var2 = new t96(context, atbVar);
        frameLayout.setPadding(0, gl.M(11.0f), 0, gl.M(11.0f));
        t96Var2.setTextSize(1, 12.0f);
        cub.X(t96Var2, etb.B6, atbVar);
        cub.G(t96Var2, etb.Xc, atbVar);
        t96Var2.setText(gl.O2(ue6.M0(2131744614, null), -1, 0, new Runnable(this) {
            public final y3b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                y3b y3bVar = this.b;
                switch (b) {
                    case 0:
                        vva vvaVar = new vva(y3bVar.getContext());
                        if (!gl.P1() && !gl.t1(y3bVar.f1) && (eVar = y3bVar.f1) != null) {
                            vvaVar.U(eVar);
                        }
                        vvaVar.show();
                        return;
                    default:
                        y01.u(y3bVar.getContext(), ue6.M0(2131744613, null));
                        return;
                }
            }
        }, null));
        t96Var2.setGravity(17);
        t96Var2.setMaxWidth(kj5.a(t96Var2.getText(), t96Var2.getPaint()));
        frameLayout.addView(t96Var2, vxe.e(-2, -1, 17));
        cub.h(etb.h5, atbVar, frameLayout);
        this.b.addView(new rl4(getContext()), vxe.c(-1.0f, -1));
        qec qecVar = this.S1;
        if (qecVar != null) {
            qecVar.O(false);
        }
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(this.j1, getContext(), this.a, 0, true, new cn8(this, (byte) 26), this.H0);
        this.S1 = qecVar;
        return qecVar;
    }

    @Override
    public final CharSequence E0() {
        uh2 uh2Var = this.O1;
        if (uh2Var == null) {
            return null;
        }
        return ((TextView) uh2Var.c).getText();
    }

    @Override
    public final void F() {
        super.F();
        or7.f(this.a).n(this, or7.x3);
        or7.f(this.a).n(this, or7.z3);
    }

    public final void T0(hdc hdcVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.R1) != null) {
                runnable.run();
            }
            super.dismiss();
            e S = LaunchActivity.S();
            a56 a56Var = LaunchActivity.H1.w0;
            if (S != null) {
                if (bool.booleanValue()) {
                    h31 L = p31.b0(S).L(2131624222, ue6.M0(2131744747, null), gl.T2(ue6.G((int) hdcVar.C, "StarsGiftSentPopupInfo", rgc.l(this.Q1))), ue6.M0(2131743194, null), new w27((byte) 5, j));
                    L.j = 5000;
                    L.k(true);
                    if (a56Var != null) {
                        a56Var.c(true);
                    }
                    j2b.v(this.a, false).Q(true);
                } else if (str != null) {
                    p31.b0(S).Q(2131624012, 36, ue6.a0(null, null, 2131743523, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qec qecVar;
        if ((i == or7.x3 || i == or7.z3) && (qecVar = this.S1) != null) {
            qecVar.O(true);
        }
    }

    @Override
    public final void show() {
        as1 as1Var;
        e Q = LaunchActivity.Q();
        if (Q instanceof ov1) {
            ov1 ov1Var = (ov1) Q;
            if (ov1Var.X7() && (as1Var = ov1Var.a0) != null) {
                as1Var.V();
            }
        }
        super.show();
    }
}
