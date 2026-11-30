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
        ec2 ec2Var;
        ViewGroup viewGroup;
        o77 o77Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                qoa[] qoaVarArr = aVar.n;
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
                    qoa qoaVar = qoaVarArr[0];
                    if (qoaVar != null) {
                        qoaVar.setVisibility(8);
                    }
                    qoa qoaVar2 = qoaVarArr[1];
                    if (qoaVar2 != null) {
                        qoaVar2.setVisibility(8);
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
                x77 x77Var = (x77) callback;
                t77 t77Var = x77Var.K;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                x77Var.E = f;
                x77Var.x = false;
                x77Var.y = false;
                x77Var.H.setAlpha(f);
                if (z2) {
                    x77Var.w = false;
                    x77Var.s = false;
                }
                wx1 wx1Var2 = x77Var.S;
                if (wx1Var2 != null) {
                    wx1Var2.setAlpha(1.0f);
                }
                si4 si4Var = x77Var.m0;
                if (si4Var != null && !z2) {
                    si4Var.I(false);
                }
                ec2 ec2Var2 = x77Var.v0;
                if (ec2Var2 != null) {
                    ec2Var2.setVisibility(0);
                }
                if (!x77Var.r) {
                    x77Var.o(false, 1.0f);
                }
                if (!z2 && (o77Var = x77Var.X) != null) {
                    o77Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = x77Var.Z) != null) {
                    viewGroup.setAlpha(x77Var.E);
                }
                t77Var.invalidate();
                t77Var.setAlpha(x77Var.E);
                x77Var.F.invalidate();
                x77Var.G.invalidate();
                if (runnable != null) {
                    if (!z2 && (ec2Var = x77Var.v0) != null && ec2Var.isAttachedToWindow()) {
                        x77Var.v0.post(runnable);
                        return;
                    } else if (!z2 && (wx1Var = x77Var.S) != null && wx1Var.isAttachedToWindow()) {
                        x77Var.S.post(runnable);
                        return;
                    } else {
                        gl.d3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(x77 x77Var, boolean z, boolean z2, Runnable runnable) {
        this.e = x77Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
