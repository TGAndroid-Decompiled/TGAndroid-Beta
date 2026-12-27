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
        p02 p02Var;
        wf2 wf2Var;
        ViewGroup viewGroup;
        mj7 mj7Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                i5b[] i5bVarArr = aVar.n;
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
                    i5b i5bVar = i5bVarArr[0];
                    if (i5bVar != null) {
                        i5bVar.setVisibility(8);
                    }
                    i5b i5bVar2 = i5bVarArr[1];
                    if (i5bVar2 != null) {
                        i5bVar2.setVisibility(8);
                    }
                }
                vg0 vg0Var = aVar.f;
                if (vg0Var != null && !z2) {
                    vg0Var.setVisibility(8);
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                vj7 vj7Var = (vj7) callback;
                rj7 rj7Var = vj7Var.N;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                vj7Var.H = f;
                vj7Var.x = false;
                vj7Var.y = false;
                vj7Var.K.setAlpha(f);
                if (z2) {
                    vj7Var.w = false;
                    vj7Var.s = false;
                }
                p02 p02Var2 = vj7Var.V;
                if (p02Var2 != null) {
                    p02Var2.setAlpha(1.0f);
                }
                mq4 mq4Var = vj7Var.p0;
                if (mq4Var != null && !z2) {
                    mq4Var.G(false);
                }
                wf2 wf2Var2 = vj7Var.y0;
                if (wf2Var2 != null) {
                    wf2Var2.setVisibility(0);
                }
                if (!vj7Var.r) {
                    vj7Var.o(false, 1.0f);
                }
                if (!z2 && (mj7Var = vj7Var.a0) != null) {
                    mj7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = vj7Var.c0) != null) {
                    viewGroup.setAlpha(vj7Var.H);
                }
                rj7Var.invalidate();
                rj7Var.setAlpha(vj7Var.H);
                vj7Var.I.invalidate();
                vj7Var.J.invalidate();
                if (runnable != null) {
                    if (!z2 && (wf2Var = vj7Var.y0) != null && wf2Var.isAttachedToWindow()) {
                        vj7Var.y0.post(runnable);
                        return;
                    } else if (!z2 && (p02Var = vj7Var.V) != null && p02Var.isAttachedToWindow()) {
                        vj7Var.V.post(runnable);
                        return;
                    } else {
                        an.h3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(vj7 vj7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = vj7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
