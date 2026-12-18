package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class y30 extends an9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public w30 f;
    public boolean h;
    public final z30 n;

    public y30(z30 z30Var, Activity activity) {
        this.n = z30Var;
        this.c = activity;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (this.n.n2 && co9Var.b() == 0) {
            return false;
        }
        return true;
    }

    public final void E(String str) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        if (str == null) {
            this.e = null;
            this.d.clear();
            f();
            return;
        }
        iu3 iu3Var = Utilities.g;
        w30 w30Var = new w30(this, str, (byte) 0);
        this.f = w30Var;
        iu3Var.c(w30Var, 300L);
    }

    @Override
    public final int b() {
        int size;
        z30 z30Var = this.n;
        boolean z = z30Var.n2;
        if (z30Var.o1) {
            size = this.d.size();
        } else if (z30Var.p2.size() > 1) {
            size = z30Var.p2.size();
        } else {
            return 0;
        }
        return size + (z ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (this.n.n2 && i == 0) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void f() {
        boolean z;
        boolean z2;
        super.f();
        z30 z30Var = this.n;
        View view = z30Var.n1;
        h30 h30Var = z30Var.q1;
        int i = 0;
        if (z30Var.p2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.h) {
            if (z30Var.p2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.h = z2;
            if (z2) {
                h30Var.setVisibility(0);
                h30Var.setTranslationY(cm.q.y);
                h30Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final y30 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        y30 y30Var = this.b;
                        switch (b) {
                            case 0:
                                y30Var.n.b.invalidate();
                                return;
                            default:
                                y30Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(i83.h).start();
            } else {
                h30Var.animate().translationY(cm.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final y30 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        y30 y30Var = this.b;
                        switch (b) {
                            case 0:
                                y30Var.n.b.invalidate();
                                return;
                            default:
                                y30Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(i83.h).withEndAction(new a00(this, (byte) 5)).start();
            }
        }
        int size = z30Var.p2.size();
        c30 c30Var = z30Var.w1;
        if (size > 1) {
            m7c.h(j6c.Aj, z30Var.K0, c30Var);
            view.setVisibility(0);
            h30Var.setPadding(0, h30Var.getPaddingTop(), 0, cm.M(231.0f));
        } else {
            m7c.h(j6c.Aj, z30Var.K0, c30Var);
            view.setVisibility(0);
            h30Var.setPadding(0, h30Var.getPaddingTop(), 0, 0);
        }
        z30Var.t1.setVisibility((z30Var.p1 && z30Var.s1.b() == 0) ? 8 : 8);
        z30Var.O0();
    }

    @Override
    public final void t(defpackage.co9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y30.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        int i2 = 1;
        if (i == 1) {
            q92 q92Var = new q92(activity, (byte) 3);
            q92Var.setTag(-33024);
            return new co9(q92Var);
        }
        if (MediaController.x().G0 == null) {
            i2 = 0;
        }
        return new co9(new a40(i2, this.n.K0, activity));
    }
}
