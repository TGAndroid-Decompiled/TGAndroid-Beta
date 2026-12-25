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
        u02 u02Var;
        dg2 dg2Var;
        ViewGroup viewGroup;
        hj7 hj7Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                q4b[] q4bVarArr = aVar.n;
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
                    q4b q4bVar = q4bVarArr[0];
                    if (q4bVar != null) {
                        q4bVar.setVisibility(8);
                    }
                    q4b q4bVar2 = q4bVarArr[1];
                    if (q4bVar2 != null) {
                        q4bVar2.setVisibility(8);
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
                qj7 qj7Var = (qj7) callback;
                mj7 mj7Var = qj7Var.N;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                qj7Var.H = f;
                qj7Var.x = false;
                qj7Var.y = false;
                qj7Var.K.setAlpha(f);
                if (z2) {
                    qj7Var.w = false;
                    qj7Var.s = false;
                }
                u02 u02Var2 = qj7Var.V;
                if (u02Var2 != null) {
                    u02Var2.setAlpha(1.0f);
                }
                tq4 tq4Var = qj7Var.p0;
                if (tq4Var != null && !z2) {
                    tq4Var.F(false);
                }
                dg2 dg2Var2 = qj7Var.y0;
                if (dg2Var2 != null) {
                    dg2Var2.setVisibility(0);
                }
                if (!qj7Var.r) {
                    qj7Var.o(false, 1.0f);
                }
                if (!z2 && (hj7Var = qj7Var.a0) != null) {
                    hj7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = qj7Var.c0) != null) {
                    viewGroup.setAlpha(qj7Var.H);
                }
                mj7Var.invalidate();
                mj7Var.setAlpha(qj7Var.H);
                qj7Var.I.invalidate();
                qj7Var.J.invalidate();
                if (runnable != null) {
                    if (!z2 && (dg2Var = qj7Var.y0) != null && dg2Var.isAttachedToWindow()) {
                        qj7Var.y0.post(runnable);
                        return;
                    } else if (!z2 && (u02Var = qj7Var.V) != null && u02Var.isAttachedToWindow()) {
                        qj7Var.V.post(runnable);
                        return;
                    } else {
                        cn.g3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(qj7 qj7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = qj7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
