package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zce extends d01 implements uv7 {
    public final uk R1;
    public final mi2 S1;
    public final FrameLayout T1;
    public Runnable U1;
    public int V1;
    public o4f W1;

    public zce(Context context, wie wieVar, uk ukVar, Runnable runnable) {
        super(context, (e) null, false, false, wieVar);
        this.t1 = 0.2f;
        this.U1 = runnable;
        D();
        kf9 kf9Var = this.m1;
        int i = this.v0;
        kf9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new i79(this, (byte) 22));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.m1.setItemAnimator(qe3Var);
        p0(aje.u0(aje.b5, wieVar));
        this.R1 = ukVar;
        mi2 mi2Var = new mi2(context, wieVar, (byte) 7);
        this.S1 = mi2Var;
        ((TextView) mi2Var.c).setText(ki6.a0(null, null, 2131743492, uk.j(ukVar.b - o5b.v(this.a, true).p().b, vk.b).d()));
        ((TextView) mi2Var.d).setVisibility(8);
        this.n1.setTitle(F0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        v61 v61Var = new v61(this.K0, getContext(), true);
        v61Var.setRoundRadius(24);
        frameLayout.addView(v61Var, nqh.t(-1, 48, 17, 20, 24, 20, 20));
        v61Var.i(ki6.M0(2131751964, null), false, true);
        v61Var.setOnClickListener(new dja(this, (byte) 24));
        o4f o4fVar = this.W1;
        if (o4fVar != null) {
            o4fVar.O(false);
        }
    }

    @Override
    public final void C() {
        super.C();
        yv7.f(this.a).n(this, yv7.B3);
        yv7.f(this.a).n(this, yv7.E3);
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(this.m1, getContext(), this.a, 0, true, new o7b(this, (byte) 6), this.K0);
        this.W1 = o4fVar;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        mi2 mi2Var = this.S1;
        if (mi2Var == null) {
            return null;
        }
        return ((TextView) mi2Var.c).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == yv7.B3 || i == yv7.E3) {
            o4f o4fVar = this.W1;
            if (o4fVar != null) {
                o4fVar.O(true);
            }
            uk p = o5b.v(this.a, true).p();
            uk ukVar = this.R1;
            ((TextView) this.S1.c).setText(ki6.a0(null, null, 2131743492, uk.j(ukVar.b - p.b, vk.b).d()));
            a01 a01Var = this.n1;
            if (a01Var != null) {
                a01Var.setTitle(F0());
            }
            if (p.b >= ukVar.b && (runnable = this.U1) != null) {
                runnable.run();
                this.U1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        mi2 mi2Var = this.S1;
        if (mi2Var != null) {
            ((hpf) mi2Var.b).setPaused(true);
        }
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            int u0 = aje.u0(aje.b5, this.K0);
            if (u0 != this.V1) {
                this.V1 = u0;
                p0(u0);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void show() {
        rs1 rs1Var;
        if (o5b.v(this.a, true).p().b >= this.R1.b) {
            Runnable runnable = this.U1;
            if (runnable != null) {
                runnable.run();
                this.U1 = null;
                return;
            }
            return;
        }
        e R = LaunchActivity.R();
        if (R instanceof yv1) {
            yv1 yv1Var = (yv1) R;
            if (yv1Var.g8() && (rs1Var = yv1Var.e0) != null) {
                rs1Var.W();
            }
        }
        super.show();
        yv7.f(this.a).b(this, yv7.B3);
        yv7.f(this.a).b(this, yv7.E3);
    }
}
