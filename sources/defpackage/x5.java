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
        w02 w02Var;
        eg2 eg2Var;
        ViewGroup viewGroup;
        wj7 wj7Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                p5b[] p5bVarArr = aVar.n;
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
                    p5b p5bVar = p5bVarArr[0];
                    if (p5bVar != null) {
                        p5bVar.setVisibility(8);
                    }
                    p5b p5bVar2 = p5bVarArr[1];
                    if (p5bVar2 != null) {
                        p5bVar2.setVisibility(8);
                    }
                }
                yg0 yg0Var = aVar.f;
                if (yg0Var != null && !z2) {
                    yg0Var.setVisibility(8);
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                fk7 fk7Var = (fk7) callback;
                bk7 bk7Var = fk7Var.N;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                fk7Var.H = f;
                fk7Var.x = false;
                fk7Var.y = false;
                fk7Var.K.setAlpha(f);
                if (z2) {
                    fk7Var.w = false;
                    fk7Var.s = false;
                }
                w02 w02Var2 = fk7Var.V;
                if (w02Var2 != null) {
                    w02Var2.setAlpha(1.0f);
                }
                vq4 vq4Var = fk7Var.p0;
                if (vq4Var != null && !z2) {
                    vq4Var.F(false);
                }
                eg2 eg2Var2 = fk7Var.y0;
                if (eg2Var2 != null) {
                    eg2Var2.setVisibility(0);
                }
                if (!fk7Var.r) {
                    fk7Var.o(false, 1.0f);
                }
                if (!z2 && (wj7Var = fk7Var.a0) != null) {
                    wj7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = fk7Var.c0) != null) {
                    viewGroup.setAlpha(fk7Var.H);
                }
                bk7Var.invalidate();
                bk7Var.setAlpha(fk7Var.H);
                fk7Var.I.invalidate();
                fk7Var.J.invalidate();
                if (runnable != null) {
                    if (!z2 && (eg2Var = fk7Var.y0) != null && eg2Var.isAttachedToWindow()) {
                        fk7Var.y0.post(runnable);
                        return;
                    } else if (!z2 && (w02Var = fk7Var.V) != null && w02Var.isAttachedToWindow()) {
                        fk7Var.V.post(runnable);
                        return;
                    } else {
                        cn.g3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(fk7 fk7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = fk7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
