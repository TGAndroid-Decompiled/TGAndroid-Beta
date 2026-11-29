package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;
public final class wdb extends mz7 {
    public boolean t2;
    public final seb u2;

    public wdb(seb sebVar, Context context, boolean z, File file, boolean z2, boolean z3, reb rebVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, zab zabVar, int i3, int i4, dq6 dq6Var, tm0 tm0Var, f73 f73Var, n10 n10Var, heb hebVar) {
        super(context, z, file, z2, z3, rebVar, activity, i, bitmap, bitmap2, i2, arrayList, zabVar, i3, i4, dq6Var, tm0Var, f73Var, n10Var, hebVar);
        this.u2 = sebVar;
    }

    @Override
    public final void B(boolean z) {
        seb sebVar = this.u2;
        sebVar.p1.a(true, z, sebVar.j0);
    }

    @Override
    public final void C() {
        seb sebVar = this.u2;
        sebVar.w1.N0(false);
        sebVar.d1.clearAnimation();
        ViewPropertyAnimator duration = sebVar.d1.animate().alpha(0.0f).setDuration(180L);
        r53 r53Var = r53.g;
        duration.setInterpolator(r53Var).start();
        if (sebVar.h0 != 2) {
            sebVar.Z0.clearAnimation();
            sebVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(r53Var).start();
        }
        U0(o(), false);
    }

    public final void U0(boolean z, boolean z2) {
        long j;
        seb sebVar = this.u2;
        k8c k8cVar = sebVar.q1;
        if (z) {
            k8cVar.setVisibility(0);
            sebVar.q1.setAlpha(0.0f);
            sebVar.q1.clearAnimation();
            sebVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(r53.g).start();
            return;
        }
        k8cVar.a(false, z2);
        sebVar.q1.clearAnimation();
        ViewPropertyAnimator interpolator = sebVar.q1.animate().alpha(0.0f).withEndAction(new ky7(this, (byte) 1)).setDuration(180L).setInterpolator(r53.g);
        if (z2) {
            j = 500;
        } else {
            j = 0;
        }
        interpolator.setStartDelay(j).start();
    }

    @Override
    public final void d(boolean z) {
        boolean z2;
        seb sebVar = this.u2;
        sebVar.p1.b(sebVar.d1.getText());
        xo8 xo8Var = sebVar.p1;
        if (z && this.t2) {
            z2 = true;
        } else {
            z2 = false;
        }
        xo8Var.a(false, z2, null);
    }

    @Override
    public final void e(boolean z) {
        float f;
        m54 m54Var;
        if (!o()) {
            z = false;
        }
        seb sebVar = this.u2;
        sebVar.d1.clearAnimation();
        ViewPropertyAnimator animate = sebVar.d1.animate();
        float f2 = 0.0f;
        if (sebVar.h0 == -1) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator duration = animate.alpha(f).setDuration(180L);
        r53 r53Var = r53.g;
        duration.setInterpolator(r53Var).start();
        sebVar.Z0.clearAnimation();
        ViewPropertyAnimator animate2 = sebVar.Z0.animate();
        int i = sebVar.h0;
        if (i == -1 || i == 2) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).setDuration(180L).setInterpolator(r53Var).start();
        U0(false, z);
        if (z && (m54Var = this.z0) != null) {
            B0(m54Var);
        }
        S0();
        this.f2 = true;
        this.t2 = false;
    }

    @Override
    public final void f() {
        this.t2 = false;
        U0(o(), false);
        this.u2.p1.a(false, false, null);
    }

    @Override
    public final void g() {
        this.t2 = true;
        this.u2.w1.N0(false);
        U0(false, false);
    }

    @Override
    public final void j(boolean z) {
        this.u2.q1.a(z, false);
    }

    @Override
    public final void o0() {
        seb sebVar = this.u2;
        sebVar.d1.f.d();
        sebVar.l0(0, false, true);
        m54 m54Var = this.z0;
        if ((m54Var instanceof tob) && !this.A0) {
            tob tobVar = (tob) m54Var;
            if (tobVar instanceof md1) {
                md1 md1Var = (md1) tobVar;
                md1Var.z();
                if (md1Var.E0 == null) {
                    return;
                }
            }
            this.A0 = true;
            tobVar.q();
            View focusedView = tobVar.getFocusedView();
            focusedView.requestFocus();
            hm.E3(focusedView);
        }
    }

    @Override
    public final void x() {
        this.u2.w1.N0(false);
    }

    @Override
    public final void y0(boolean z) {
        seb sebVar = this.u2;
        heb hebVar = sebVar.Y0;
        if (hebVar != null) {
            hebVar.x(6, z);
            b91 b91Var = sebVar.k1;
            if (b91Var != null) {
                ((xh8) b91Var.c).a(sebVar.Y0.j(), true);
            }
        }
        ieb iebVar = sebVar.d1;
        if (iebVar != null) {
            iebVar.e0 = z;
            iebVar.M.b(z);
        }
    }
}
