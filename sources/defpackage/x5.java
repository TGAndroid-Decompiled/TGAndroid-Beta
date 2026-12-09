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
        ez1 ez1Var;
        vd2 vd2Var;
        ViewGroup viewGroup;
        gc7 gc7Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                qua[] quaVarArr = aVar.n;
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
                    qua quaVar = quaVarArr[0];
                    if (quaVar != null) {
                        quaVar.setVisibility(8);
                    }
                    qua quaVar2 = quaVarArr[1];
                    if (quaVar2 != null) {
                        quaVar2.setVisibility(8);
                    }
                }
                lf0 lf0Var = aVar.f;
                if (lf0Var != null && !z2) {
                    lf0Var.setVisibility(8);
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                pc7 pc7Var = (pc7) callback;
                lc7 lc7Var = pc7Var.K;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                pc7Var.E = f;
                pc7Var.x = false;
                pc7Var.y = false;
                pc7Var.H.setAlpha(f);
                if (z2) {
                    pc7Var.w = false;
                    pc7Var.s = false;
                }
                ez1 ez1Var2 = pc7Var.S;
                if (ez1Var2 != null) {
                    ez1Var2.setAlpha(1.0f);
                }
                hl4 hl4Var = pc7Var.m0;
                if (hl4Var != null && !z2) {
                    hl4Var.I(false);
                }
                vd2 vd2Var2 = pc7Var.v0;
                if (vd2Var2 != null) {
                    vd2Var2.setVisibility(0);
                }
                if (!pc7Var.r) {
                    pc7Var.o(false, 1.0f);
                }
                if (!z2 && (gc7Var = pc7Var.X) != null) {
                    gc7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = pc7Var.Z) != null) {
                    viewGroup.setAlpha(pc7Var.E);
                }
                lc7Var.invalidate();
                lc7Var.setAlpha(pc7Var.E);
                pc7Var.F.invalidate();
                pc7Var.G.invalidate();
                if (runnable != null) {
                    if (!z2 && (vd2Var = pc7Var.v0) != null && vd2Var.isAttachedToWindow()) {
                        pc7Var.v0.post(runnable);
                        return;
                    } else if (!z2 && (ez1Var = pc7Var.S) != null && ez1Var.isAttachedToWindow()) {
                        pc7Var.S.post(runnable);
                        return;
                    } else {
                        bm.f3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(pc7 pc7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = pc7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
