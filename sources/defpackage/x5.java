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
        yd2 yd2Var;
        ViewGroup viewGroup;
        vc7 vc7Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                yva[] yvaVarArr = aVar.n;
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
                    yva yvaVar = yvaVarArr[0];
                    if (yvaVar != null) {
                        yvaVar.setVisibility(8);
                    }
                    yva yvaVar2 = yvaVarArr[1];
                    if (yvaVar2 != null) {
                        yvaVar2.setVisibility(8);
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
                ed7 ed7Var = (ed7) callback;
                ad7 ad7Var = ed7Var.K;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ed7Var.E = f;
                ed7Var.x = false;
                ed7Var.y = false;
                ed7Var.H.setAlpha(f);
                if (z2) {
                    ed7Var.w = false;
                    ed7Var.s = false;
                }
                az1 az1Var2 = ed7Var.S;
                if (az1Var2 != null) {
                    az1Var2.setAlpha(1.0f);
                }
                wl4 wl4Var = ed7Var.m0;
                if (wl4Var != null && !z2) {
                    wl4Var.I(false);
                }
                yd2 yd2Var2 = ed7Var.v0;
                if (yd2Var2 != null) {
                    yd2Var2.setVisibility(0);
                }
                if (!ed7Var.r) {
                    ed7Var.o(false, 1.0f);
                }
                if (!z2 && (vc7Var = ed7Var.X) != null) {
                    vc7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = ed7Var.Z) != null) {
                    viewGroup.setAlpha(ed7Var.E);
                }
                ad7Var.invalidate();
                ad7Var.setAlpha(ed7Var.E);
                ed7Var.F.invalidate();
                ed7Var.G.invalidate();
                if (runnable != null) {
                    if (!z2 && (yd2Var = ed7Var.v0) != null && yd2Var.isAttachedToWindow()) {
                        ed7Var.v0.post(runnable);
                        return;
                    } else if (!z2 && (az1Var = ed7Var.S) != null && az1Var.isAttachedToWindow()) {
                        ed7Var.S.post(runnable);
                        return;
                    } else {
                        bm.f3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(ed7 ed7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = ed7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
