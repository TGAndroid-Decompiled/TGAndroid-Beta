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
        yd2 yd2Var;
        ViewGroup viewGroup;
        sc7 sc7Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                vva[] vvaVarArr = aVar.n;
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
                    vva vvaVar = vvaVarArr[0];
                    if (vvaVar != null) {
                        vvaVar.setVisibility(8);
                    }
                    vva vvaVar2 = vvaVarArr[1];
                    if (vvaVar2 != null) {
                        vvaVar2.setVisibility(8);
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
                bd7 bd7Var = (bd7) callback;
                xc7 xc7Var = bd7Var.K;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                bd7Var.E = f;
                bd7Var.x = false;
                bd7Var.y = false;
                bd7Var.H.setAlpha(f);
                if (z2) {
                    bd7Var.w = false;
                    bd7Var.s = false;
                }
                az1 az1Var2 = bd7Var.S;
                if (az1Var2 != null) {
                    az1Var2.setAlpha(1.0f);
                }
                vl4 vl4Var = bd7Var.m0;
                if (vl4Var != null && !z2) {
                    vl4Var.I(false);
                }
                yd2 yd2Var2 = bd7Var.v0;
                if (yd2Var2 != null) {
                    yd2Var2.setVisibility(0);
                }
                if (!bd7Var.r) {
                    bd7Var.o(false, 1.0f);
                }
                if (!z2 && (sc7Var = bd7Var.X) != null) {
                    sc7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = bd7Var.Z) != null) {
                    viewGroup.setAlpha(bd7Var.E);
                }
                xc7Var.invalidate();
                xc7Var.setAlpha(bd7Var.E);
                bd7Var.F.invalidate();
                bd7Var.G.invalidate();
                if (runnable != null) {
                    if (!z2 && (yd2Var = bd7Var.v0) != null && yd2Var.isAttachedToWindow()) {
                        bd7Var.v0.post(runnable);
                        return;
                    } else if (!z2 && (az1Var = bd7Var.S) != null && az1Var.isAttachedToWindow()) {
                        bd7Var.S.post(runnable);
                        return;
                    } else {
                        bm.f3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(bd7 bd7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = bd7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
