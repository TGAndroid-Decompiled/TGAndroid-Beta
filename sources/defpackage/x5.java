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
        tc7 tc7Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                wva[] wvaVarArr = aVar.n;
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
                    wva wvaVar = wvaVarArr[0];
                    if (wvaVar != null) {
                        wvaVar.setVisibility(8);
                    }
                    wva wvaVar2 = wvaVarArr[1];
                    if (wvaVar2 != null) {
                        wvaVar2.setVisibility(8);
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
                cd7 cd7Var = (cd7) callback;
                yc7 yc7Var = cd7Var.K;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                cd7Var.E = f;
                cd7Var.x = false;
                cd7Var.y = false;
                cd7Var.H.setAlpha(f);
                if (z2) {
                    cd7Var.w = false;
                    cd7Var.s = false;
                }
                az1 az1Var2 = cd7Var.S;
                if (az1Var2 != null) {
                    az1Var2.setAlpha(1.0f);
                }
                wl4 wl4Var = cd7Var.m0;
                if (wl4Var != null && !z2) {
                    wl4Var.I(false);
                }
                yd2 yd2Var2 = cd7Var.v0;
                if (yd2Var2 != null) {
                    yd2Var2.setVisibility(0);
                }
                if (!cd7Var.r) {
                    cd7Var.o(false, 1.0f);
                }
                if (!z2 && (tc7Var = cd7Var.X) != null) {
                    tc7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = cd7Var.Z) != null) {
                    viewGroup.setAlpha(cd7Var.E);
                }
                yc7Var.invalidate();
                yc7Var.setAlpha(cd7Var.E);
                cd7Var.F.invalidate();
                cd7Var.G.invalidate();
                if (runnable != null) {
                    if (!z2 && (yd2Var = cd7Var.v0) != null && yd2Var.isAttachedToWindow()) {
                        cd7Var.v0.post(runnable);
                        return;
                    } else if (!z2 && (az1Var = cd7Var.S) != null && az1Var.isAttachedToWindow()) {
                        cd7Var.S.post(runnable);
                        return;
                    } else {
                        bm.f3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(cd7 cd7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = cd7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
