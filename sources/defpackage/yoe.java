package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yoe extends sz0 implements ss7 {
    public final wk R1;
    public final ah2 S1;
    public final FrameLayout T1;
    public Runnable U1;
    public int V1;
    public kgf W1;

    public yoe(Context context, wue wueVar, wk wkVar, Runnable runnable) {
        super(context, (e) null, false, false, wueVar);
        this.t1 = 0.2f;
        this.U1 = runnable;
        D();
        rb9 rb9Var = this.m1;
        int i = this.v0;
        rb9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new t39(this, (byte) 22));
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.m1.setItemAnimator(ad3Var);
        o0(ave.u0(ave.b5, wueVar));
        this.R1 = wkVar;
        ah2 ah2Var = new ah2(context, wueVar, (byte) 7);
        this.S1 = ah2Var;
        ((TextView) ah2Var.c).setText(rf6.a0(null, null, 2131743456, wk.j(wkVar.b - l0b.v(this.a, true).p().b, xk.b).d()));
        ((TextView) ah2Var.d).setVisibility(8);
        this.n1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        k61 k61Var = new k61(this.K0, getContext(), true);
        k61Var.setRoundRadius(24);
        frameLayout.addView(k61Var, g2i.t(-1, 48, 17, 20, 24, 20, 20));
        k61Var.i(rf6.M0(2131751964, null), false, true);
        k61Var.setOnClickListener(new nea(this, (byte) 24));
        kgf kgfVar = this.W1;
        if (kgfVar != null) {
            kgfVar.O(false);
        }
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(this.m1, getContext(), this.a, 0, true, new j2b(this, (byte) 6), this.K0);
        this.W1 = kgfVar;
        return kgfVar;
    }

    @Override
    public final void C() {
        super.C();
        ws7.f(this.a).n(this, ws7.B3);
        ws7.f(this.a).n(this, ws7.E3);
    }

    @Override
    public final CharSequence E0() {
        ah2 ah2Var = this.S1;
        if (ah2Var == null) {
            return null;
        }
        return ((TextView) ah2Var.c).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == ws7.B3 || i == ws7.E3) {
            kgf kgfVar = this.W1;
            if (kgfVar != null) {
                kgfVar.O(true);
            }
            wk p = l0b.v(this.a, true).p();
            wk wkVar = this.R1;
            ((TextView) this.S1.c).setText(rf6.a0(null, null, 2131743456, wk.j(wkVar.b - p.b, xk.b).d()));
            pz0 pz0Var = this.n1;
            if (pz0Var != null) {
                pz0Var.setTitle(E0());
            }
            if (p.b >= wkVar.b && (runnable = this.U1) != null) {
                runnable.run();
                this.U1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ah2 ah2Var = this.S1;
        if (ah2Var != null) {
            ((b1g) ah2Var.b).setPaused(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int u0 = ave.u0(ave.b5, this.K0);
            if (u0 != this.V1) {
                this.V1 = u0;
                o0(u0);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void show() {
        xr1 xr1Var;
        if (l0b.v(this.a, true).p().b >= this.R1.b) {
            Runnable runnable = this.U1;
            if (runnable != null) {
                runnable.run();
                this.U1 = null;
                return;
            }
            return;
        }
        e R = LaunchActivity.R();
        if (R instanceof wu1) {
            wu1 wu1Var = (wu1) R;
            if (wu1Var.g8() && (xr1Var = wu1Var.e0) != null) {
                xr1Var.W();
            }
        }
        super.show();
        ws7.f(this.a).b(this, ws7.B3);
        ws7.f(this.a).b(this, ws7.E3);
    }
}
