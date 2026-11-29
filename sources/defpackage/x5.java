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
        ty1 ty1Var;
        bd2 bd2Var;
        ViewGroup viewGroup;
        i87 i87Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                yoa[] yoaVarArr = aVar.n;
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
                    yoa yoaVar = yoaVarArr[0];
                    if (yoaVar != null) {
                        yoaVar.setVisibility(8);
                    }
                    yoa yoaVar2 = yoaVarArr[1];
                    if (yoaVar2 != null) {
                        yoaVar2.setVisibility(8);
                    }
                }
                df0 df0Var = aVar.f;
                if (df0Var != null && !z2) {
                    df0Var.setVisibility(8);
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                r87 r87Var = (r87) callback;
                n87 n87Var = r87Var.K;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                r87Var.E = f;
                r87Var.x = false;
                r87Var.y = false;
                r87Var.H.setAlpha(f);
                if (z2) {
                    r87Var.w = false;
                    r87Var.s = false;
                }
                ty1 ty1Var2 = r87Var.S;
                if (ty1Var2 != null) {
                    ty1Var2.setAlpha(1.0f);
                }
                bj4 bj4Var = r87Var.m0;
                if (bj4Var != null && !z2) {
                    bj4Var.I(false);
                }
                bd2 bd2Var2 = r87Var.v0;
                if (bd2Var2 != null) {
                    bd2Var2.setVisibility(0);
                }
                if (!r87Var.r) {
                    r87Var.o(false, 1.0f);
                }
                if (!z2 && (i87Var = r87Var.X) != null) {
                    i87Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = r87Var.Z) != null) {
                    viewGroup.setAlpha(r87Var.E);
                }
                n87Var.invalidate();
                n87Var.setAlpha(r87Var.E);
                r87Var.F.invalidate();
                r87Var.G.invalidate();
                if (runnable != null) {
                    if (!z2 && (bd2Var = r87Var.v0) != null && bd2Var.isAttachedToWindow()) {
                        r87Var.v0.post(runnable);
                        return;
                    } else if (!z2 && (ty1Var = r87Var.S) != null && ty1Var.isAttachedToWindow()) {
                        r87Var.S.post(runnable);
                        return;
                    } else {
                        hm.c3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(r87 r87Var, boolean z, boolean z2, Runnable runnable) {
        this.e = r87Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
