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
        yz1 yz1Var;
        bf2 bf2Var;
        ViewGroup viewGroup;
        li7 li7Var;
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        KeyEvent.Callback callback = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                a aVar = (a) callback;
                t3b[] t3bVarArr = aVar.n;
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
                    t3b t3bVar = t3bVarArr[0];
                    if (t3bVar != null) {
                        t3bVar.setVisibility(8);
                    }
                    t3b t3bVar2 = t3bVarArr[1];
                    if (t3bVar2 != null) {
                        t3bVar2.setVisibility(8);
                    }
                }
                xf0 xf0Var = aVar.f;
                if (xf0Var != null && !z2) {
                    xf0Var.setVisibility(8);
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                ui7 ui7Var = (ui7) callback;
                qi7 qi7Var = ui7Var.N;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ui7Var.H = f;
                ui7Var.x = false;
                ui7Var.y = false;
                ui7Var.K.setAlpha(f);
                if (z2) {
                    ui7Var.w = false;
                    ui7Var.s = false;
                }
                yz1 yz1Var2 = ui7Var.V;
                if (yz1Var2 != null) {
                    yz1Var2.setAlpha(1.0f);
                }
                pp4 pp4Var = ui7Var.p0;
                if (pp4Var != null && !z2) {
                    pp4Var.F(false);
                }
                bf2 bf2Var2 = ui7Var.y0;
                if (bf2Var2 != null) {
                    bf2Var2.setVisibility(0);
                }
                if (!ui7Var.r) {
                    ui7Var.o(false, 1.0f);
                }
                if (!z2 && (li7Var = ui7Var.a0) != null) {
                    li7Var.setAlpha(0.0f);
                }
                if (!z && (viewGroup = ui7Var.c0) != null) {
                    viewGroup.setAlpha(ui7Var.H);
                }
                qi7Var.invalidate();
                qi7Var.setAlpha(ui7Var.H);
                ui7Var.I.invalidate();
                ui7Var.J.invalidate();
                if (runnable != null) {
                    if (!z2 && (bf2Var = ui7Var.y0) != null && bf2Var.isAttachedToWindow()) {
                        ui7Var.y0.post(runnable);
                        return;
                    } else if (!z2 && (yz1Var = ui7Var.V) != null && yz1Var.isAttachedToWindow()) {
                        ui7Var.V.post(runnable);
                        return;
                    } else {
                        cm.f3(runnable);
                        return;
                    }
                }
                return;
        }
    }

    public x5(ui7 ui7Var, boolean z, boolean z2, Runnable runnable) {
        this.e = ui7Var;
        this.b = z;
        this.c = z2;
        this.d = runnable;
    }
}
