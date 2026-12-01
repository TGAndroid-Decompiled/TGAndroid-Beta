package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;
public final class zfb extends m18 {
    public boolean t2;
    public final vgb u2;

    public zfb(vgb vgbVar, Context context, boolean z, File file, boolean z2, boolean z3, ugb ugbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, ddb ddbVar, int i3, int i4, jr6 jr6Var, em0 em0Var, d73 d73Var, y00 y00Var, kgb kgbVar) {
        super(context, z, file, z2, z3, ugbVar, activity, i, bitmap, bitmap2, i2, arrayList, ddbVar, i3, i4, jr6Var, em0Var, d73Var, y00Var, kgbVar);
        this.u2 = vgbVar;
    }

    @Override
    public final void B(boolean z) {
        vgb vgbVar = this.u2;
        vgbVar.p1.a(true, z, vgbVar.j0);
    }

    @Override
    public final void C() {
        vgb vgbVar = this.u2;
        vgbVar.w1.N0(false);
        vgbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = vgbVar.d1.animate().alpha(0.0f).setDuration(180L);
        q53 q53Var = q53.g;
        duration.setInterpolator(q53Var).start();
        if (vgbVar.h0 != 2) {
            vgbVar.Z0.clearAnimation();
            vgbVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(q53Var).start();
        }
        U0(o(), false);
    }

    public final void U0(boolean z, boolean z2) {
        long j;
        vgb vgbVar = this.u2;
        pac pacVar = vgbVar.q1;
        if (z) {
            pacVar.setVisibility(0);
            vgbVar.q1.setAlpha(0.0f);
            vgbVar.q1.clearAnimation();
            vgbVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(q53.g).start();
            return;
        }
        pacVar.a(false, z2);
        vgbVar.q1.clearAnimation();
        ViewPropertyAnimator interpolator = vgbVar.q1.animate().alpha(0.0f).withEndAction(new l08(this, (byte) 1)).setDuration(180L).setInterpolator(q53.g);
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
        vgb vgbVar = this.u2;
        vgbVar.p1.b(vgbVar.d1.getText());
        br8 br8Var = vgbVar.p1;
        if (z && this.t2) {
            z2 = true;
        } else {
            z2 = false;
        }
        br8Var.a(false, z2, null);
    }

    @Override
    public final void e(boolean z) {
        float f;
        o54 o54Var;
        if (!o()) {
            z = false;
        }
        vgb vgbVar = this.u2;
        vgbVar.d1.clearAnimation();
        ViewPropertyAnimator animate = vgbVar.d1.animate();
        float f2 = 0.0f;
        if (vgbVar.h0 == -1) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator duration = animate.alpha(f).setDuration(180L);
        q53 q53Var = q53.g;
        duration.setInterpolator(q53Var).start();
        vgbVar.Z0.clearAnimation();
        ViewPropertyAnimator animate2 = vgbVar.Z0.animate();
        int i = vgbVar.h0;
        if (i == -1 || i == 2) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).setDuration(180L).setInterpolator(q53Var).start();
        U0(false, z);
        if (z && (o54Var = this.z0) != null) {
            B0(o54Var);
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
        vgb vgbVar = this.u2;
        vgbVar.d1.f.l();
        vgbVar.l0(0, false, true);
        o54 o54Var = this.z0;
        if ((o54Var instanceof xqb) && !this.A0) {
            xqb xqbVar = (xqb) o54Var;
            if (xqbVar instanceof yc1) {
                yc1 yc1Var = (yc1) xqbVar;
                yc1Var.z();
                if (yc1Var.E0 == null) {
                    return;
                }
            }
            this.A0 = true;
            xqbVar.q();
            View focusedView = xqbVar.getFocusedView();
            focusedView.requestFocus();
            gl.F3(focusedView);
        }
    }

    @Override
    public final void x() {
        this.u2.w1.N0(false);
    }

    @Override
    public final void y0(boolean z) {
        vgb vgbVar = this.u2;
        kgb kgbVar = vgbVar.Y0;
        if (kgbVar != null) {
            kgbVar.x(6, z);
            m81 m81Var = vgbVar.k1;
            if (m81Var != null) {
                ((ck8) m81Var.c).a(vgbVar.Y0.j(), true);
            }
        }
        lgb lgbVar = vgbVar.d1;
        if (lgbVar != null) {
            lgbVar.e0 = z;
            lgbVar.M.b(z);
        }
    }
}
