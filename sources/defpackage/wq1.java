package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class wq1 extends AnimatorListenerAdapter {
    public int a;
    public final boolean b;
    public final Runnable c;
    public final wu1 d;

    public wq1(wu1 wu1Var, boolean z, Runnable runnable) {
        this.d = wu1Var;
        this.b = z;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        wu1 wu1Var = this.d;
        wu1Var.l6 = true;
        ((e) wu1Var).fragmentBeginToShow = true;
        wu1Var.Ea = null;
        if (this.b) {
            wu1Var.Ta = false;
        }
        aVar = ((e) wu1Var).actionBar;
        aVar.invalidate();
        wu1Var.q1.invalidate();
        pm.i3(new ro1(this, (byte) 6), 32L);
        this.c.run();
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        int i;
        super.onAnimationStart(animator);
        i = ((e) this.d).currentAccount;
        this.a = ws7.f(i).p(null, this.a, true);
    }
}
