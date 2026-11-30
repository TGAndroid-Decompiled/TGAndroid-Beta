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
        wx1 wx1Var;
        fc2 fc2Var;
        ViewGroup viewGroup;
        q87 q87Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                xpa[] xpaVarArr = aVar.n;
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
                    xpa xpaVar = xpaVarArr[0];
                    if (xpaVar != null) {
                        xpaVar.setVisibility(8);
                    }
                    xpa xpaVar2 = xpaVarArr[1];
                    if (xpaVar2 != null) {
                        xpaVar2.setVisibility(8);
                    }
                }
                de0 de0Var = aVar.f;
                if (de0Var != null && !z2) {
                    de0Var.setVisibility(8);
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                z87 z87Var = (z87) callback;
                v87 v87Var = z87Var.K;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                z87Var.E = f;
                z87Var.x = false;
                z87Var.y = false;
                z87Var.H.setAlpha(f);
                if (z2) {
                    z87Var.w = false;
                    z87Var.s = false;
                }
                wx1 wx1Var2 = z87Var.S;
                if (wx1Var2 != null) {
                    wx1Var2.setAlpha(1.0f);
                }
                zi4 zi4Var = z87Var.m0;
                if (zi4Var != null && !z2) {
                    zi4Var.I(false);
                }
                fc2 fc2Var2 = z87Var.v0;
                if (fc2Var2 != null) {
                    fc2Var2.setVisibility(0);
                }
                if (!z87Var.r) {
                    z87Var.o(false, 1.0f);
                }
                if (!z2 && (q87Var = z87Var.X) != null) {
                    q87Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = z87Var.Z) != null) {
                    viewGroup.setAlpha(z87Var.E);
                }
                v87Var.invalidate();
                v87Var.setAlpha(z87Var.E);
                z87Var.F.invalidate();
                z87Var.G.invalidate();
                if (runnable != null) {
                    if (!z2 && (fc2Var = z87Var.v0) != null && fc2Var.isAttachedToWindow()) {
                        z87Var.v0.post(runnable);
                        return;
                    } else if (!z2 && (wx1Var = z87Var.S) != null && wx1Var.isAttachedToWindow()) {
                        z87Var.S.post(runnable);
                        return;
                    } else {
                        hl.d3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(z87 z87Var, boolean z, boolean z2, Runnable runnable) {
        this.e = z87Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
