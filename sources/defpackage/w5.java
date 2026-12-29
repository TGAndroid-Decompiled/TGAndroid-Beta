package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class w5 extends AnimatorListenerAdapter {
    public final byte a = 1;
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
        vy1 vy1Var;
        pd2 pd2Var;
        ViewGroup viewGroup;
        rd7 rd7Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                bwa[] bwaVarArr = aVar.n;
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
                    bwa bwaVar = bwaVarArr[0];
                    if (bwaVar != null) {
                        bwaVar.setVisibility(8);
                    }
                    bwa bwaVar2 = bwaVarArr[1];
                    if (bwaVar2 != null) {
                        bwaVar2.setVisibility(8);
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
                be7 be7Var = (be7) callback;
                wd7 wd7Var = be7Var.N;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                be7Var.H = f;
                be7Var.x = false;
                be7Var.y = false;
                be7Var.K.setAlpha(f);
                if (z2) {
                    be7Var.w = false;
                    be7Var.s = false;
                }
                vy1 vy1Var2 = be7Var.V;
                if (vy1Var2 != null) {
                    vy1Var2.setAlpha(1.0f);
                }
                tm4 tm4Var = be7Var.p0;
                if (tm4Var != null && !z2) {
                    tm4Var.O(false);
                }
                pd2 pd2Var2 = be7Var.y0;
                if (pd2Var2 != null) {
                    pd2Var2.setVisibility(0);
                }
                if (!be7Var.r) {
                    be7Var.o(false, 1.0f);
                }
                if (!z2 && (rd7Var = be7Var.a0) != null) {
                    rd7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = be7Var.c0) != null) {
                    viewGroup.setAlpha(be7Var.H);
                }
                wd7Var.invalidate();
                wd7Var.setAlpha(be7Var.H);
                be7Var.I.invalidate();
                be7Var.J.invalidate();
                if (runnable != null) {
                    if (!z2 && (pd2Var = be7Var.y0) != null && pd2Var.isAttachedToWindow()) {
                        be7Var.y0.post(runnable);
                        return;
                    } else if (!z2 && (vy1Var = be7Var.V) != null && vy1Var.isAttachedToWindow()) {
                        be7Var.V.post(runnable);
                        return;
                    } else {
                        nm.h3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public w5(be7 be7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = be7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
