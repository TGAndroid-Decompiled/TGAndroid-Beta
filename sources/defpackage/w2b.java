package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class w2b extends AnimatorListenerAdapter {
    public final n99 a;
    public final View b;
    public final tc6[] c;
    public final boolean[] d;
    public final RectF e;
    public final h0b f;
    public final e3b h;

    public w2b(e3b e3bVar, n99 n99Var, View view, tc6[] tc6VarArr, boolean[] zArr, RectF rectF, h0b h0bVar) {
        this.h = e3bVar;
        this.a = n99Var;
        this.b = view;
        this.c = tc6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = h0bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        m56 m56Var;
        e3b e3bVar = this.h;
        ya4 ya4Var = e3bVar.D1;
        ya4Var.setVisibility(4);
        ya4Var.setPaused(true);
        n99 n99Var = this.a;
        if (n99Var != null) {
            n99Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        tc6 tc6Var = this.c[0];
        if (tc6Var != null) {
            tc6Var.setDrawStar(true);
        }
        super/*sy0*/.C();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.b0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                e3bVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            h0b h0bVar = this.f;
            if (h0bVar != null) {
                h0bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null && (m56Var = launchActivity.z0) != null) {
            m56Var.c(true);
        }
    }
}
