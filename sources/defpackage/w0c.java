package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class w0c extends j11 implements r28 {
    public final jl R1;
    public final gl2 S1;
    public final FrameLayout T1;
    public Runnable U1;
    public int V1;
    public jtc W1;

    public w0c(Context context, z6c z6cVar, jl jlVar, Runnable runnable) {
        super(context, (e) null, false, false, z6cVar);
        this.t1 = 0.2f;
        this.U1 = runnable;
        E();
        un9 un9Var = this.m1;
        int i = this.v0;
        un9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new nf9(this, (byte) 22));
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        rh3Var.o(k93.h);
        rh3Var.n(350L);
        this.m1.setItemAnimator(rh3Var);
        o0(d7c.u0(d7c.b5, z6cVar));
        this.R1 = jlVar;
        gl2 gl2Var = new gl2(context, z6cVar, (byte) 7);
        this.S1 = gl2Var;
        ((TextView) gl2Var.c).setText(uo6.a0(null, null, 2131743492, jl.j(jlVar.b - zfb.v(this.a, true).p().b, kl.b).d()));
        ((TextView) gl2Var.d).setVisibility(8);
        this.n1.setTitle(F0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        d81 d81Var = new d81(this.K0, getContext(), true);
        d81Var.setRoundRadius(24);
        frameLayout.addView(d81Var, eff.t(-1, 48, 17, 20, 24, 20, 20));
        d81Var.i(uo6.M0(2131751964, null), false, true);
        d81Var.setOnClickListener(new usa(this, (byte) 24));
        jtc jtcVar = this.W1;
        if (jtcVar != null) {
            jtcVar.O(false);
        }
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(this.m1, getContext(), this.a, 0, true, new aib(this, (byte) 6), this.K0);
        this.W1 = jtcVar;
        return jtcVar;
    }

    @Override
    public final void D() {
        super.D();
        v28.f(this.a).n(this, v28.B3);
        v28.f(this.a).n(this, v28.E3);
    }

    @Override
    public final CharSequence F0() {
        gl2 gl2Var = this.S1;
        if (gl2Var == null) {
            return null;
        }
        return ((TextView) gl2Var.c).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == v28.B3 || i == v28.E3) {
            jtc jtcVar = this.W1;
            if (jtcVar != null) {
                jtcVar.O(true);
            }
            jl p = zfb.v(this.a, true).p();
            jl jlVar = this.R1;
            ((TextView) this.S1.c).setText(uo6.a0(null, null, 2131743492, jl.j(jlVar.b - p.b, kl.b).d()));
            f11 f11Var = this.n1;
            if (f11Var != null) {
                f11Var.setTitle(F0());
            }
            if (p.b >= jlVar.b && (runnable = this.U1) != null) {
                runnable.run();
                this.U1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        gl2 gl2Var = this.S1;
        if (gl2Var != null) {
            ((ded) gl2Var.b).setPaused(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int u0 = d7c.u0(d7c.b5, this.K0);
            if (u0 != this.V1) {
                this.V1 = u0;
                o0(u0);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void show() {
        ju1 ju1Var;
        if (zfb.v(this.a, true).p().b >= this.R1.b) {
            Runnable runnable = this.U1;
            if (runnable != null) {
                runnable.run();
                this.U1 = null;
                return;
            }
            return;
        }
        e R = LaunchActivity.R();
        if (R instanceof wx1) {
            wx1 wx1Var = (wx1) R;
            if (wx1Var.d8() && (ju1Var = wx1Var.e0) != null) {
                ju1Var.W();
            }
        }
        super.show();
        v28.f(this.a).b(this, v28.B3);
        v28.f(this.a).b(this, v28.E3);
    }
}
