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
        az1 az1Var;
        td2 td2Var;
        ViewGroup viewGroup;
        ub7 ub7Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                kua[] kuaVarArr = aVar.n;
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
                    kua kuaVar = kuaVarArr[0];
                    if (kuaVar != null) {
                        kuaVar.setVisibility(8);
                    }
                    kua kuaVar2 = kuaVarArr[1];
                    if (kuaVar2 != null) {
                        kuaVar2.setVisibility(8);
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
                dc7 dc7Var = (dc7) callback;
                zb7 zb7Var = dc7Var.K;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                dc7Var.E = f;
                dc7Var.x = false;
                dc7Var.y = false;
                dc7Var.H.setAlpha(f);
                if (z2) {
                    dc7Var.w = false;
                    dc7Var.s = false;
                }
                az1 az1Var2 = dc7Var.S;
                if (az1Var2 != null) {
                    az1Var2.setAlpha(1.0f);
                }
                hl4 hl4Var = dc7Var.m0;
                if (hl4Var != null && !z2 && !((boolean[]) hl4Var.c)[0]) {
                    uvc uvcVar = (uvc) ((ny) hl4Var.d).d;
                    uvcVar.G3 = false;
                    uvcVar.invalidate();
                }
                td2 td2Var2 = dc7Var.v0;
                if (td2Var2 != null) {
                    td2Var2.setVisibility(0);
                }
                if (!dc7Var.r) {
                    dc7Var.o(false, 1.0f);
                }
                if (!z2 && (ub7Var = dc7Var.X) != null) {
                    ub7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = dc7Var.Z) != null) {
                    viewGroup.setAlpha(dc7Var.E);
                }
                zb7Var.invalidate();
                zb7Var.setAlpha(dc7Var.E);
                dc7Var.F.invalidate();
                dc7Var.G.invalidate();
                if (runnable != null) {
                    if (!z2 && (td2Var = dc7Var.v0) != null && td2Var.isAttachedToWindow()) {
                        dc7Var.v0.post(runnable);
                        return;
                    } else if (!z2 && (az1Var = dc7Var.S) != null && az1Var.isAttachedToWindow()) {
                        dc7Var.S.post(runnable);
                        return;
                    } else {
                        am.f3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(dc7 dc7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = dc7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
