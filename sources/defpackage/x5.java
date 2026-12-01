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
        iy1 iy1Var;
        yc2 yc2Var;
        ViewGroup viewGroup;
        r97 r97Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                dra[] draVarArr = aVar.n;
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
                    dra draVar = draVarArr[0];
                    if (draVar != null) {
                        draVar.setVisibility(8);
                    }
                    dra draVar2 = draVarArr[1];
                    if (draVar2 != null) {
                        draVar2.setVisibility(8);
                    }
                }
                ne0 ne0Var = aVar.f;
                if (ne0Var != null && !z2) {
                    ne0Var.setVisibility(8);
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                aa7 aa7Var = (aa7) callback;
                w97 w97Var = aa7Var.K;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                aa7Var.E = f;
                aa7Var.x = false;
                aa7Var.y = false;
                aa7Var.H.setAlpha(f);
                if (z2) {
                    aa7Var.w = false;
                    aa7Var.s = false;
                }
                iy1 iy1Var2 = aa7Var.S;
                if (iy1Var2 != null) {
                    iy1Var2.setAlpha(1.0f);
                }
                wj4 wj4Var = aa7Var.m0;
                if (wj4Var != null && !z2) {
                    wj4Var.I(false);
                }
                yc2 yc2Var2 = aa7Var.v0;
                if (yc2Var2 != null) {
                    yc2Var2.setVisibility(0);
                }
                if (!aa7Var.r) {
                    aa7Var.o(false, 1.0f);
                }
                if (!z2 && (r97Var = aa7Var.X) != null) {
                    r97Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = aa7Var.Z) != null) {
                    viewGroup.setAlpha(aa7Var.E);
                }
                w97Var.invalidate();
                w97Var.setAlpha(aa7Var.E);
                aa7Var.F.invalidate();
                aa7Var.G.invalidate();
                if (runnable != null) {
                    if (!z2 && (yc2Var = aa7Var.v0) != null && yc2Var.isAttachedToWindow()) {
                        aa7Var.v0.post(runnable);
                        return;
                    } else if (!z2 && (iy1Var = aa7Var.S) != null && iy1Var.isAttachedToWindow()) {
                        aa7Var.S.post(runnable);
                        return;
                    } else {
                        gl.d3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(aa7 aa7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = aa7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
