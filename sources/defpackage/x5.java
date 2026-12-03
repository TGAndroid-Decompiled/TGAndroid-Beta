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
        wy1 wy1Var;
        md2 md2Var;
        ViewGroup viewGroup;
        la7 la7Var;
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
                bf0 bf0Var = aVar.f;
                if (bf0Var != null && !z2) {
                    bf0Var.setVisibility(8);
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                ua7 ua7Var = (ua7) callback;
                qa7 qa7Var = ua7Var.K;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ua7Var.E = f;
                ua7Var.x = false;
                ua7Var.y = false;
                ua7Var.H.setAlpha(f);
                if (z2) {
                    ua7Var.w = false;
                    ua7Var.s = false;
                }
                wy1 wy1Var2 = ua7Var.S;
                if (wy1Var2 != null) {
                    wy1Var2.setAlpha(1.0f);
                }
                qk4 qk4Var = ua7Var.m0;
                if (qk4Var != null && !z2) {
                    qk4Var.I(false);
                }
                md2 md2Var2 = ua7Var.v0;
                if (md2Var2 != null) {
                    md2Var2.setVisibility(0);
                }
                if (!ua7Var.r) {
                    ua7Var.o(false, 1.0f);
                }
                if (!z2 && (la7Var = ua7Var.X) != null) {
                    la7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = ua7Var.Z) != null) {
                    viewGroup.setAlpha(ua7Var.E);
                }
                qa7Var.invalidate();
                qa7Var.setAlpha(ua7Var.E);
                ua7Var.F.invalidate();
                ua7Var.G.invalidate();
                if (runnable != null) {
                    if (!z2 && (md2Var = ua7Var.v0) != null && md2Var.isAttachedToWindow()) {
                        ua7Var.v0.post(runnable);
                        return;
                    } else if (!z2 && (wy1Var = ua7Var.S) != null && wy1Var.isAttachedToWindow()) {
                        ua7Var.S.post(runnable);
                        return;
                    } else {
                        pl.e3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(ua7 ua7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = ua7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
