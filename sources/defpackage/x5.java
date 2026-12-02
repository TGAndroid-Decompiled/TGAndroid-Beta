package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class x5 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final KeyEvent.Callback e;

    public x5(a aVar, ArrayList arrayList, boolean z, boolean z2) {
        this.e = aVar;
        this.d = arrayList;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        vy1 vy1Var;
        ld2 ld2Var;
        ViewGroup viewGroup;
        ka7 ka7Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                ura[] uraVarArr = aVar.n;
                for (int i = 0; i < arrayList.size(); i++) {
                    View view = (View) arrayList.get(i);
                    if (z2) {
                        view.setVisibility(4);
                        view.setAlpha(0.0f);
                    } else {
                        view.setAlpha(1.0f);
                    }
                }
                if (z2 && !z) {
                    ura uraVar = uraVarArr[0];
                    if (uraVar != null) {
                        uraVar.setVisibility(8);
                    }
                    ura uraVar2 = uraVarArr[1];
                    if (uraVar2 != null) {
                        uraVar2.setVisibility(8);
                    }
                }
                af0 af0Var = aVar.f;
                if (af0Var != null && !z2) {
                    af0Var.setVisibility(8);
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                ta7 ta7Var = (ta7) callback;
                pa7 pa7Var = ta7Var.K;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ta7Var.E = f;
                ta7Var.x = false;
                ta7Var.y = false;
                ta7Var.H.setAlpha(f);
                if (z2) {
                    ta7Var.w = false;
                    ta7Var.s = false;
                }
                vy1 vy1Var2 = ta7Var.S;
                if (vy1Var2 != null) {
                    vy1Var2.setAlpha(1.0f);
                }
                qk4 qk4Var = ta7Var.m0;
                if (qk4Var != null && !z2) {
                    qk4Var.I(false);
                }
                ld2 ld2Var2 = ta7Var.v0;
                if (ld2Var2 != null) {
                    ld2Var2.setVisibility(0);
                }
                if (!ta7Var.r) {
                    ta7Var.o(false, 1.0f);
                }
                if (!z2 && (ka7Var = ta7Var.X) != null) {
                    ka7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = ta7Var.Z) != null) {
                    viewGroup.setAlpha(ta7Var.E);
                }
                pa7Var.invalidate();
                pa7Var.setAlpha(ta7Var.E);
                ta7Var.F.invalidate();
                ta7Var.G.invalidate();
                if (runnable != null) {
                    if (!z2 && (ld2Var = ta7Var.v0) != null && ld2Var.isAttachedToWindow()) {
                        ta7Var.v0.post(runnable);
                        return;
                    } else if (!z2 && (vy1Var = ta7Var.S) != null && vy1Var.isAttachedToWindow()) {
                        ta7Var.S.post(runnable);
                        return;
                    } else {
                        ol.d3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(ta7 ta7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = ta7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
