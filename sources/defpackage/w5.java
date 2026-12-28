package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class w5 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final KeyEvent.Callback e;

    public w5(a aVar, ArrayList arrayList, boolean z, boolean z2) {
        this.e = aVar;
        this.d = arrayList;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        uy1 uy1Var;
        od2 od2Var;
        ViewGroup viewGroup;
        lc7 lc7Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                hua[] huaVarArr = aVar.n;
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
                    hua huaVar = huaVarArr[0];
                    if (huaVar != null) {
                        huaVar.setVisibility(8);
                    }
                    hua huaVar2 = huaVarArr[1];
                    if (huaVar2 != null) {
                        huaVar2.setVisibility(8);
                    }
                }
                cg0 cg0Var = aVar.f;
                if (cg0Var != null && !z2) {
                    cg0Var.setVisibility(8);
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                vc7 vc7Var = (vc7) callback;
                qc7 qc7Var = vc7Var.N;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                vc7Var.H = f;
                vc7Var.x = false;
                vc7Var.y = false;
                vc7Var.K.setAlpha(f);
                if (z2) {
                    vc7Var.w = false;
                    vc7Var.s = false;
                }
                uy1 uy1Var2 = vc7Var.V;
                if (uy1Var2 != null) {
                    uy1Var2.setAlpha(1.0f);
                }
                sm4 sm4Var = vc7Var.p0;
                if (sm4Var != null && !z2) {
                    sm4Var.O(false);
                }
                od2 od2Var2 = vc7Var.y0;
                if (od2Var2 != null) {
                    od2Var2.setVisibility(0);
                }
                if (!vc7Var.r) {
                    vc7Var.o(false, 1.0f);
                }
                if (!z2 && (lc7Var = vc7Var.a0) != null) {
                    lc7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = vc7Var.c0) != null) {
                    viewGroup.setAlpha(vc7Var.H);
                }
                qc7Var.invalidate();
                qc7Var.setAlpha(vc7Var.H);
                vc7Var.I.invalidate();
                vc7Var.J.invalidate();
                if (runnable != null) {
                    if (!z2 && (od2Var = vc7Var.y0) != null && od2Var.isAttachedToWindow()) {
                        vc7Var.y0.post(runnable);
                        return;
                    } else if (!z2 && (uy1Var = vc7Var.V) != null && uy1Var.isAttachedToWindow()) {
                        vc7Var.V.post(runnable);
                        return;
                    } else {
                        nm.h3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public w5(vc7 vc7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = vc7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
