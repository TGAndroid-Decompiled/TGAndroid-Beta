package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class z3b extends zy0 implements gr7 {
    public final FrameLayout O1;
    public lec P1;
    public boolean Q1;

    public z3b(Context context, vsb vsbVar) {
        super(context, null, false, false, vsbVar);
        qb9 qb9Var = this.j1;
        int i = this.s0;
        qb9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new h89(this, (byte) 14));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        int i2 = zsb.d6;
        p0(i2);
        I(i2);
        this.k1.setTitle(ue6.M0(2131744800, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        t96 t96Var = new t96(context, vsbVar);
        frameLayout.setPadding(0, gl.M(11.0f), 0, gl.M(11.0f));
        t96Var.setTextSize(1, 12.0f);
        xtb.X(t96Var, zsb.B6, vsbVar);
        xtb.G(t96Var, zsb.Xc, vsbVar);
        t96Var.setText(gl.O2(ue6.M0(2131744616, null), -1, 0, new lna(this, (byte) 20), null));
        t96Var.setGravity(17);
        t96Var.setMaxWidth(kj5.a(t96Var.getText(), t96Var.getPaint()));
        frameLayout.addView(t96Var, rxe.e(-2, -1, 17));
        xtb.h(zsb.h5, vsbVar, frameLayout);
        this.b.addView(new rl4(getContext()), rxe.c(-1.0f, -1));
        lec lecVar = this.P1;
        if (lecVar != null) {
            lecVar.O(false);
        }
    }

    @Override
    public final pb9 B0(qb9 qb9Var) {
        lec lecVar = new lec(this.j1, getContext(), this.a, 0, true, new ym8(this, (byte) 28), this.H0);
        this.P1 = lecVar;
        lecVar.r = false;
        return lecVar;
    }

    @Override
    public final CharSequence E0() {
        return ue6.M0(2131744800, null);
    }

    @Override
    public final void F() {
        super.F();
        kr7.f(this.a).n(this, kr7.w3);
        kr7.f(this.a).n(this, kr7.z3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lec lecVar;
        if ((i == kr7.w3 || i == kr7.z3) && (lecVar = this.P1) != null) {
            lecVar.O(true);
        }
    }

    @Override
    public final void show() {
        as1 as1Var;
        long j = f2b.v(this.a, false).m().amount;
        e Q = LaunchActivity.Q();
        if (Q instanceof ov1) {
            ov1 ov1Var = (ov1) Q;
            if (ov1Var.W7() && (as1Var = ov1Var.a0) != null) {
                as1Var.V();
            }
        }
        super.show();
        kr7.f(this.a).b(this, kr7.w3);
        kr7.f(this.a).b(this, kr7.z3);
    }
}
