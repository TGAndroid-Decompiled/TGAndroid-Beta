package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class x8b extends wz0 implements qv7 {
    public final cj2 O1;
    public final FrameLayout P1;
    public final TLRPC.User Q1;
    public final Runnable R1;
    public vjc S1;
    public boolean T1;

    public x8b(Context context, cyb cybVar, TLRPC.User user, Runnable runnable) {
        super(context, null, false, false, cybVar);
        this.Q1 = user;
        this.R1 = runnable;
        this.q1 = 0.2f;
        uv7.f(this.a).b(this, uv7.z3);
        uv7.f(this.a).b(this, uv7.B3);
        G();
        gg9 gg9Var = this.j1;
        int i = this.s0;
        gg9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new jc9(this, (byte) 13));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        p0(gyb.c5);
        cj2 cj2Var = new cj2(context, cybVar, (byte) 6);
        this.O1 = cj2Var;
        ((TextView) cj2Var.c).setText(ki6.M0(2131749345, null));
        id6 id6Var = (id6) cj2Var.d;
        id6Var.setText(TextUtils.concat(bm.V2(ki6.a0(null, null, 2131749347, wlc.l(user))), " ", bm.G2(bm.S2(ki6.M0(2131749346, null).replace(' ', (char) 160), new Runnable(this) {
            public final x8b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                x8b x8bVar = this.b;
                switch (b) {
                    case 0:
                        q0b q0bVar = new q0b(x8bVar.getContext());
                        if (!bm.R1() && !bm.v1(x8bVar.f1) && (eVar = x8bVar.f1) != null) {
                            q0bVar.U(eVar);
                        }
                        q0bVar.show();
                        return;
                    default:
                        v11.u(x8bVar.getContext(), ki6.M0(2131744526, null));
                        return;
                }
            }
        }), true)));
        id6Var.setMaxWidth(xm5.a(id6Var.getText(), id6Var.getPaint()) + 1);
        this.k1.setTitle(E0());
        ad0 ad0Var = new ad0((cyb) null);
        ad0Var.q(user);
        ((mf0) cj2Var.b).g(user, ad0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P1 = frameLayout;
        id6 id6Var2 = new id6(context, cybVar);
        frameLayout.setPadding(0, bm.M(11.0f), 0, bm.M(11.0f));
        id6Var2.setTextSize(1, 12.0f);
        izb.X(id6Var2, gyb.v6, cybVar);
        izb.G(id6Var2, gyb.Rc, cybVar);
        id6Var2.setText(bm.Q2(ki6.M0(2131744527, null), -1, 0, new Runnable(this) {
            public final x8b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                x8b x8bVar = this.b;
                switch (b) {
                    case 0:
                        q0b q0bVar = new q0b(x8bVar.getContext());
                        if (!bm.R1() && !bm.v1(x8bVar.f1) && (eVar = x8bVar.f1) != null) {
                            q0bVar.U(eVar);
                        }
                        q0bVar.show();
                        return;
                    default:
                        v11.u(x8bVar.getContext(), ki6.M0(2131744526, null));
                        return;
                }
            }
        }, null));
        id6Var2.setGravity(17);
        id6Var2.setMaxWidth(xm5.a(id6Var2.getText(), id6Var2.getPaint()));
        frameLayout.addView(id6Var2, l3f.e(-2, -1, 17));
        izb.h(gyb.b5, cybVar, frameLayout);
        this.b.addView(new rn4(getContext()), l3f.c(-1.0f, -1));
        vjc vjcVar = this.S1;
        if (vjcVar != null) {
            vjcVar.O(false);
        }
    }

    @Override
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(this.j1, getContext(), this.a, 0, true, new ir8(this, (byte) 27), this.H0);
        this.S1 = vjcVar;
        return vjcVar;
    }

    @Override
    public final CharSequence E0() {
        cj2 cj2Var = this.O1;
        if (cj2Var == null) {
            return null;
        }
        return ((TextView) cj2Var.c).getText();
    }

    @Override
    public final void F() {
        super.F();
        uv7.f(this.a).n(this, uv7.z3);
        uv7.f(this.a).n(this, uv7.B3);
    }

    public final void T0(kic kicVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.R1) != null) {
                runnable.run();
            }
            super.dismiss();
            e S = LaunchActivity.S();
            q86 q86Var = LaunchActivity.I1.w0;
            if (S != null) {
                if (bool.booleanValue()) {
                    e41 L = m41.b0(S).L(2131624223, ki6.M0(2131744660, null), bm.V2(ki6.G((int) kicVar.C, "StarsGiftSentPopupInfo", wlc.l(this.Q1))), ki6.M0(2131743107, null), new a67((byte) 4, j));
                    L.j = 5000;
                    L.k(true);
                    if (q86Var != null) {
                        q86Var.c(true);
                    }
                    g7b.v(this.a, false).Q(true);
                } else if (str != null) {
                    m41.b0(S).Q(2131624012, 36, ki6.a0(null, null, 2131743436, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vjc vjcVar;
        if ((i == uv7.z3 || i == uv7.B3) && (vjcVar = this.S1) != null) {
            vjcVar.O(true);
        }
    }

    @Override
    public final void show() {
        ws1 ws1Var;
        e Q = LaunchActivity.Q();
        if (Q instanceof gw1) {
            gw1 gw1Var = (gw1) Q;
            if (gw1Var.U7() && (ws1Var = gw1Var.a0) != null) {
                ws1Var.V();
            }
        }
        super.show();
    }
}
