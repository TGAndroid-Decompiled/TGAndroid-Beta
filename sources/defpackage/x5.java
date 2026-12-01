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
        iy1 iy1Var;
        yc2 yc2Var;
        ViewGroup viewGroup;
        q97 q97Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                era[] eraVarArr = aVar.n;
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
                    era eraVar = eraVarArr[0];
                    if (eraVar != null) {
                        eraVar.setVisibility(8);
                    }
                    era eraVar2 = eraVarArr[1];
                    if (eraVar2 != null) {
                        eraVar2.setVisibility(8);
                    }
                }
                ne0 ne0Var = aVar.f;
                if (ne0Var != null && !z2) {
                    ne0Var.setVisibility(8);
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                z97 z97Var = (z97) callback;
                v97 v97Var = z97Var.K;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                z97Var.E = f;
                z97Var.x = false;
                z97Var.y = false;
                z97Var.H.setAlpha(f);
                if (z2) {
                    z97Var.w = false;
                    z97Var.s = false;
                }
                iy1 iy1Var2 = z97Var.S;
                if (iy1Var2 != null) {
                    iy1Var2.setAlpha(1.0f);
                }
                wj4 wj4Var = z97Var.m0;
                if (wj4Var != null && !z2) {
                    wj4Var.I(false);
                }
                yc2 yc2Var2 = z97Var.v0;
                if (yc2Var2 != null) {
                    yc2Var2.setVisibility(0);
                }
                if (!z97Var.r) {
                    z97Var.o(false, 1.0f);
                }
                if (!z2 && (q97Var = z97Var.X) != null) {
                    q97Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = z97Var.Z) != null) {
                    viewGroup.setAlpha(z97Var.E);
                }
                v97Var.invalidate();
                v97Var.setAlpha(z97Var.E);
                z97Var.F.invalidate();
                z97Var.G.invalidate();
                if (runnable != null) {
                    if (!z2 && (yc2Var = z97Var.v0) != null && yc2Var.isAttachedToWindow()) {
                        z97Var.v0.post(runnable);
                        return;
                    } else if (!z2 && (iy1Var = z97Var.S) != null && iy1Var.isAttachedToWindow()) {
                        z97Var.S.post(runnable);
                        return;
                    } else {
                        gl.d3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(z97 z97Var, boolean z, boolean z2, Runnable runnable) {
        this.e = z97Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
