package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class w8b extends d01 implements ax7 {
    public final ni2 R1;
    public final FrameLayout S1;
    public final k2d T1;
    public final Runnable U1;
    public f8f V1;
    public boolean W1;

    public w8b(Context context, ule uleVar, k2d k2dVar, Runnable runnable) {
        super(context, (e) null, false, false, uleVar);
        this.T1 = k2dVar;
        this.U1 = runnable;
        this.t1 = 0.2f;
        ex7.f(this.a).b(this, ex7.C3);
        ex7.f(this.a).b(this, ex7.E3);
        D();
        ch9 ch9Var = this.m1;
        int i = this.v0;
        ch9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new c99(this, (byte) 14));
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.m1.setItemAnimator(re3Var);
        q0(yle.c5);
        ni2 ni2Var = new ni2(context, uleVar, (byte) 6);
        this.R1 = ni2Var;
        ((TextView) ni2Var.c).setText(fj6.M0(2131749278, null));
        od6 od6Var = (od6) ni2Var.d;
        od6Var.setText(TextUtils.concat(nm.X2(fj6.a0(null, null, 2131749280, faf.l(k2dVar))), " ", nm.I2(nm.U2(fj6.M0(2131749279, null).replace(' ', (char) 160), new Runnable(this) {
            public final w8b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                w8b w8bVar = this.b;
                switch (b) {
                    case 0:
                        r0b r0bVar = new r0b(w8bVar.getContext());
                        if (!nm.S1() && !nm.w1(w8bVar.i1) && (eVar = w8bVar.i1) != null) {
                            r0bVar.U(eVar);
                        }
                        r0bVar.show();
                        return;
                    default:
                        f21.u(w8bVar.getContext(), fj6.M0(2131744386, null));
                        return;
                }
            }
        }), true)));
        od6Var.setMaxWidth(an5.a(od6Var.getText(), od6Var.getPaint()) + 1);
        this.n1.setTitle(F0());
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.p(k2dVar);
        ((cg0) ni2Var.b).g(k2dVar, sd0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        od6 od6Var2 = new od6(context, uleVar);
        frameLayout.setPadding(0, nm.M(11.0f), 0, nm.M(11.0f));
        od6Var2.setTextSize(1, 12.0f);
        ane.X(od6Var2, yle.v6, uleVar);
        ane.G(od6Var2, yle.Rc, uleVar);
        od6Var2.setText(nm.S2(fj6.M0(2131744387, null), -1, 0, new Runnable(this) {
            public final w8b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e eVar;
                byte b = r2;
                w8b w8bVar = this.b;
                switch (b) {
                    case 0:
                        r0b r0bVar = new r0b(w8bVar.getContext());
                        if (!nm.S1() && !nm.w1(w8bVar.i1) && (eVar = w8bVar.i1) != null) {
                            r0bVar.U(eVar);
                        }
                        r0bVar.show();
                        return;
                    default:
                        f21.u(w8bVar.getContext(), fj6.M0(2131744386, null));
                        return;
                }
            }
        }, null));
        od6Var2.setGravity(17);
        od6Var2.setMaxWidth(an5.a(od6Var2.getText(), od6Var2.getPaint()));
        frameLayout.addView(od6Var2, euh.e(-2, -1, 17));
        ane.h(yle.b5, uleVar, frameLayout);
        this.b.addView(new mo4(getContext()), euh.c(-1.0f, -1));
        f8f f8fVar = this.V1;
        if (f8fVar != null) {
            f8fVar.O(false);
        }
    }

    @Override
    public final void C() {
        super.C();
        ex7.f(this.a).n(this, ex7.C3);
        ex7.f(this.a).n(this, ex7.E3);
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(this.m1, getContext(), this.a, 0, true, new ps8(this, (byte) 27), this.K0);
        this.V1 = f8fVar;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        ni2 ni2Var = this.R1;
        if (ni2Var == null) {
            return null;
        }
        return ((TextView) ni2Var.c).getText();
    }

    public final void U0(v6f v6fVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.U1) != null) {
                runnable.run();
            }
            super.dismiss();
            e T = LaunchActivity.T();
            x86 x86Var = LaunchActivity.N1.z0;
            if (T != null) {
                if (bool.booleanValue()) {
                    o41 L = v41.b0(T).L(2131624237, fj6.M0(2131744520, null), nm.X2(fj6.G((int) v6fVar.C, "StarsGiftSentPopupInfo", faf.l(this.T1))), fj6.M0(2131742963, null), new ni6((byte) 5, j));
                    L.j = 5000;
                    L.k(true);
                    if (x86Var != null) {
                        x86Var.c(true);
                    }
                    h7b.v(this.a, false).Q(true);
                } else if (str != null) {
                    v41.b0(T).Q(2131624012, 36, fj6.a0(null, null, 2131743293, str)).j();
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f8f f8fVar;
        if ((i == ex7.C3 || i == ex7.E3) && (f8fVar = this.V1) != null) {
            f8fVar.O(true);
        }
    }

    @Override
    public final void show() {
        ts1 ts1Var;
        e R = LaunchActivity.R();
        if (R instanceof yv1) {
            yv1 yv1Var = (yv1) R;
            if (yv1Var.g8() && (ts1Var = yv1Var.e0) != null) {
                ts1Var.X();
            }
        }
        super.show();
    }
}
