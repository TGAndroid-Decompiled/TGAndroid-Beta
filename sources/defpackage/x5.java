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
        qd2 qd2Var;
        ViewGroup viewGroup;
        bb7 bb7Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                tta[] ttaVarArr = aVar.n;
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
                    tta ttaVar = ttaVarArr[0];
                    if (ttaVar != null) {
                        ttaVar.setVisibility(8);
                    }
                    tta ttaVar2 = ttaVarArr[1];
                    if (ttaVar2 != null) {
                        ttaVar2.setVisibility(8);
                    }
                }
                gf0 gf0Var = aVar.f;
                if (gf0Var != null && !z2) {
                    gf0Var.setVisibility(8);
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                kb7 kb7Var = (kb7) callback;
                gb7 gb7Var = kb7Var.K;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                kb7Var.E = f;
                kb7Var.x = false;
                kb7Var.y = false;
                kb7Var.H.setAlpha(f);
                if (z2) {
                    kb7Var.w = false;
                    kb7Var.s = false;
                }
                az1 az1Var2 = kb7Var.S;
                if (az1Var2 != null) {
                    az1Var2.setAlpha(1.0f);
                }
                dl4 dl4Var = kb7Var.m0;
                if (dl4Var != null && !z2) {
                    dl4Var.I(false);
                }
                qd2 qd2Var2 = kb7Var.v0;
                if (qd2Var2 != null) {
                    qd2Var2.setVisibility(0);
                }
                if (!kb7Var.r) {
                    kb7Var.o(false, 1.0f);
                }
                if (!z2 && (bb7Var = kb7Var.X) != null) {
                    bb7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = kb7Var.Z) != null) {
                    viewGroup.setAlpha(kb7Var.E);
                }
                gb7Var.invalidate();
                gb7Var.setAlpha(kb7Var.E);
                kb7Var.F.invalidate();
                kb7Var.G.invalidate();
                if (runnable != null) {
                    if (!z2 && (qd2Var = kb7Var.v0) != null && qd2Var.isAttachedToWindow()) {
                        kb7Var.v0.post(runnable);
                        return;
                    } else if (!z2 && (az1Var = kb7Var.S) != null && az1Var.isAttachedToWindow()) {
                        kb7Var.S.post(runnable);
                        return;
                    } else {
                        ul.e3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(kb7 kb7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = kb7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
