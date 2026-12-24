package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class x5 extends AnimatorListenerAdapter {
    public final byte a = 1;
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
        ty1 ty1Var;
        yd2 yd2Var;
        ViewGroup viewGroup;
        wd7 wd7Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                xxa[] xxaVarArr = aVar.n;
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
                    xxa xxaVar = xxaVarArr[0];
                    if (xxaVar != null) {
                        xxaVar.setVisibility(8);
                    }
                    xxa xxaVar2 = xxaVarArr[1];
                    if (xxaVar2 != null) {
                        xxaVar2.setVisibility(8);
                    }
                }
                mf0 mf0Var = aVar.f;
                if (mf0Var != null && !z2) {
                    mf0Var.setVisibility(8);
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                fe7 fe7Var = (fe7) callback;
                be7 be7Var = fe7Var.K;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                fe7Var.E = f;
                fe7Var.x = false;
                fe7Var.y = false;
                fe7Var.H.setAlpha(f);
                if (z2) {
                    fe7Var.w = false;
                    fe7Var.s = false;
                }
                ty1 ty1Var2 = fe7Var.S;
                if (ty1Var2 != null) {
                    ty1Var2.setAlpha(1.0f);
                }
                sl4 sl4Var = fe7Var.m0;
                if (sl4Var != null && !z2) {
                    sl4Var.H(false);
                }
                yd2 yd2Var2 = fe7Var.v0;
                if (yd2Var2 != null) {
                    yd2Var2.setVisibility(0);
                }
                if (!fe7Var.r) {
                    fe7Var.o(false, 1.0f);
                }
                if (!z2 && (wd7Var = fe7Var.X) != null) {
                    wd7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = fe7Var.Z) != null) {
                    viewGroup.setAlpha(fe7Var.E);
                }
                be7Var.invalidate();
                be7Var.setAlpha(fe7Var.E);
                fe7Var.F.invalidate();
                fe7Var.G.invalidate();
                if (runnable != null) {
                    if (!z2 && (yd2Var = fe7Var.v0) != null && yd2Var.isAttachedToWindow()) {
                        fe7Var.v0.post(runnable);
                        return;
                    } else if (!z2 && (ty1Var = fe7Var.S) != null && ty1Var.isAttachedToWindow()) {
                        fe7Var.S.post(runnable);
                        return;
                    } else {
                        bm.g3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(fe7 fe7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = fe7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
