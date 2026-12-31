package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class y5 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final KeyEvent.Callback e;

    public y5(a aVar, ArrayList arrayList, boolean z, boolean z2) {
        this.e = aVar;
        this.d = arrayList;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        ux1 ux1Var;
        hc2 hc2Var;
        ViewGroup viewGroup;
        n97 n97Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                kpa[] kpaVarArr = aVar.n;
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
                    kpa kpaVar = kpaVarArr[0];
                    if (kpaVar != null) {
                        kpaVar.setVisibility(8);
                    }
                    kpa kpaVar2 = kpaVarArr[1];
                    if (kpaVar2 != null) {
                        kpaVar2.setVisibility(8);
                    }
                }
                wf0 wf0Var = aVar.f;
                if (wf0Var != null && !z2) {
                    wf0Var.setVisibility(8);
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                w97 w97Var = (w97) callback;
                s97 s97Var = w97Var.N;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                w97Var.H = f;
                w97Var.x = false;
                w97Var.y = false;
                w97Var.K.setAlpha(f);
                if (z2) {
                    w97Var.w = false;
                    w97Var.s = false;
                }
                ux1 ux1Var2 = w97Var.V;
                if (ux1Var2 != null) {
                    ux1Var2.setAlpha(1.0f);
                }
                gk4 gk4Var = w97Var.p0;
                if (gk4Var != null && !z2) {
                    gk4Var.W(false);
                }
                hc2 hc2Var2 = w97Var.y0;
                if (hc2Var2 != null) {
                    hc2Var2.setVisibility(0);
                }
                if (!w97Var.r) {
                    w97Var.o(false, 1.0f);
                }
                if (!z2 && (n97Var = w97Var.a0) != null) {
                    n97Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = w97Var.c0) != null) {
                    viewGroup.setAlpha(w97Var.H);
                }
                s97Var.invalidate();
                s97Var.setAlpha(w97Var.H);
                w97Var.I.invalidate();
                w97Var.J.invalidate();
                if (runnable != null) {
                    if (!z2 && (hc2Var = w97Var.y0) != null && hc2Var.isAttachedToWindow()) {
                        w97Var.y0.post(runnable);
                        return;
                    } else if (!z2 && (ux1Var = w97Var.V) != null && ux1Var.isAttachedToWindow()) {
                        w97Var.V.post(runnable);
                        return;
                    } else {
                        pm.h3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public y5(w97 w97Var, boolean z, boolean z2, Runnable runnable) {
        this.e = w97Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
