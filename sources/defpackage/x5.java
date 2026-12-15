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
        az1 az1Var;
        yd2 yd2Var;
        ViewGroup viewGroup;
        pc7 pc7Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                sva[] svaVarArr = aVar.n;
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
                    sva svaVar = svaVarArr[0];
                    if (svaVar != null) {
                        svaVar.setVisibility(8);
                    }
                    sva svaVar2 = svaVarArr[1];
                    if (svaVar2 != null) {
                        svaVar2.setVisibility(8);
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
                yc7 yc7Var = (yc7) callback;
                uc7 uc7Var = yc7Var.K;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                yc7Var.E = f;
                yc7Var.x = false;
                yc7Var.y = false;
                yc7Var.H.setAlpha(f);
                if (z2) {
                    yc7Var.w = false;
                    yc7Var.s = false;
                }
                az1 az1Var2 = yc7Var.S;
                if (az1Var2 != null) {
                    az1Var2.setAlpha(1.0f);
                }
                tl4 tl4Var = yc7Var.m0;
                if (tl4Var != null && !z2) {
                    tl4Var.I(false);
                }
                yd2 yd2Var2 = yc7Var.v0;
                if (yd2Var2 != null) {
                    yd2Var2.setVisibility(0);
                }
                if (!yc7Var.r) {
                    yc7Var.o(false, 1.0f);
                }
                if (!z2 && (pc7Var = yc7Var.X) != null) {
                    pc7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = yc7Var.Z) != null) {
                    viewGroup.setAlpha(yc7Var.E);
                }
                uc7Var.invalidate();
                uc7Var.setAlpha(yc7Var.E);
                yc7Var.F.invalidate();
                yc7Var.G.invalidate();
                if (runnable != null) {
                    if (!z2 && (yd2Var = yc7Var.v0) != null && yd2Var.isAttachedToWindow()) {
                        yc7Var.v0.post(runnable);
                        return;
                    } else if (!z2 && (az1Var = yc7Var.S) != null && az1Var.isAttachedToWindow()) {
                        yc7Var.S.post(runnable);
                        return;
                    } else {
                        bm.f3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(yc7 yc7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = yc7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
