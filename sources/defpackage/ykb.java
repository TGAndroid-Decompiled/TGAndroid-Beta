package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;
public final class ykb extends r58 {
    public boolean e2;
    public final ulb f2;

    public ykb(ulb ulbVar, Context context, boolean z, File file, boolean z2, boolean z3, tlb tlbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, dib dibVar, int i3, int i4, ku6 ku6Var, cn0 cn0Var, s83 s83Var, v10 v10Var, jlb jlbVar) {
        super(context, z, file, z2, z3, tlbVar, activity, i, bitmap, bitmap2, i2, arrayList, dibVar, i3, i4, ku6Var, cn0Var, s83Var, v10Var, jlbVar);
        this.f2 = ulbVar;
    }

    @Override
    public final void B(boolean z) {
        ulb ulbVar = this.f2;
        ulbVar.p1.a(true, z, ulbVar.j0);
    }

    @Override
    public final void C() {
        ulb ulbVar = this.f2;
        ulbVar.w1.I0(false);
        ulbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = ulbVar.d1.animate().alpha(0.0f).setDuration(180L);
        f73 f73Var = f73.g;
        duration.setInterpolator(f73Var).start();
        if (ulbVar.h0 != 2) {
            ulbVar.Z0.clearAnimation();
            ulbVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(f73Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        long j;
        ulb ulbVar = this.f2;
        rfc rfcVar = ulbVar.q1;
        if (z) {
            rfcVar.setVisibility(0);
            ulbVar.q1.setAlpha(0.0f);
            ulbVar.q1.clearAnimation();
            ulbVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(f73.g).start();
            return;
        }
        rfcVar.a(false, z2);
        ulbVar.q1.clearAnimation();
        ViewPropertyAnimator interpolator = ulbVar.q1.animate().alpha(0.0f).withEndAction(new q48(this, (byte) 1)).setDuration(180L).setInterpolator(f73.g);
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
        ulb ulbVar = this.f2;
        ulbVar.p1.b(ulbVar.d1.getText());
        fv8 fv8Var = ulbVar.p1;
        if (z && this.e2) {
            z2 = true;
        } else {
            z2 = false;
        }
        fv8Var.a(false, z2, null);
    }

    @Override
    public final void e(boolean z) {
        float f;
        g74 g74Var;
        if (!o()) {
            z = false;
        }
        ulb ulbVar = this.f2;
        ulbVar.d1.clearAnimation();
        ViewPropertyAnimator animate = ulbVar.d1.animate();
        float f2 = 0.0f;
        if (ulbVar.h0 == -1) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator duration = animate.alpha(f).setDuration(180L);
        f73 f73Var = f73.g;
        duration.setInterpolator(f73Var).start();
        ulbVar.Z0.clearAnimation();
        ViewPropertyAnimator animate2 = ulbVar.Z0.animate();
        int i = ulbVar.h0;
        if (i == -1 || i == 2) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).setDuration(180L).setInterpolator(f73Var).start();
        P0(false, z);
        if (z && (g74Var = this.k0) != null) {
            v0(g74Var);
        }
        N0();
        this.Q1 = true;
        this.e2 = false;
    }

    @Override
    public final void f() {
        this.e2 = false;
        P0(o(), false);
        this.f2.p1.a(false, false, null);
    }

    @Override
    public final void g() {
        this.e2 = true;
        this.f2.w1.I0(false);
        P0(false, false);
    }

    @Override
    public final void i0() {
        ulb ulbVar = this.f2;
        ulbVar.d1.f.l();
        ulbVar.l0(0, false, true);
        g74 g74Var = this.k0;
        if ((g74Var instanceof wvb) && !this.l0) {
            wvb wvbVar = (wvb) g74Var;
            if (wvbVar instanceof yd1) {
                yd1 yd1Var = (yd1) wvbVar;
                yd1Var.z();
                if (yd1Var.E0 == null) {
                    return;
                }
            }
            this.l0 = true;
            wvbVar.q();
            View focusedView = wvbVar.getFocusedView();
            focusedView.requestFocus();
            bm.H3(focusedView);
        }
    }

    @Override
    public final void j(boolean z) {
        this.f2.q1.a(z, false);
    }

    @Override
    public final void s0(boolean z) {
        ulb ulbVar = this.f2;
        jlb jlbVar = ulbVar.Y0;
        if (jlbVar != null) {
            jlbVar.x(6, z);
            n91 n91Var = ulbVar.k1;
            if (n91Var != null) {
                ((go8) n91Var.c).a(ulbVar.Y0.j(), true);
            }
        }
        klb klbVar = ulbVar.d1;
        if (klbVar != null) {
            klbVar.e0 = z;
            klbVar.M.b(z);
        }
    }

    @Override
    public final void x() {
        this.f2.w1.I0(false);
    }
}
