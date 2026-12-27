package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class x40 extends no9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public v40 f;
    public boolean h;
    public final y40 n;

    public x40(y40 y40Var, Activity activity) {
        this.n = y40Var;
        this.c = activity;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (this.n.n2 && pp9Var.b() == 0) {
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
        jv3 jv3Var = Utilities.g;
        v40 v40Var = new v40(this, str, (byte) 0);
        this.f = v40Var;
        jv3Var.c(v40Var, 300L);
    }

    @Override
    public final int b() {
        int size;
        y40 y40Var = this.n;
        boolean z = y40Var.n2;
        if (y40Var.o1) {
            size = this.d.size();
        } else if (y40Var.p2.size() > 1) {
            size = y40Var.p2.size();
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
        y40 y40Var = this.n;
        View view = y40Var.n1;
        g40 g40Var = y40Var.q1;
        int i = 0;
        if (y40Var.p2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.h) {
            if (y40Var.p2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.h = z2;
            if (z2) {
                g40Var.setVisibility(0);
                g40Var.setTranslationY(an.q.y);
                g40Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final x40 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        x40 x40Var = this.b;
                        switch (b) {
                            case 0:
                                x40Var.n.b.invalidate();
                                return;
                            default:
                                x40Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(d93.h).start();
            } else {
                g40Var.animate().translationY(an.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final x40 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        x40 x40Var = this.b;
                        switch (b) {
                            case 0:
                                x40Var.n.b.invalidate();
                                return;
                            default:
                                x40Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(d93.h).withEndAction(new f00(this, (byte) 7)).start();
            }
        }
        int size = y40Var.p2.size();
        b40 b40Var = y40Var.w1;
        if (size > 1) {
            qsd.h(ord.Aj, y40Var.K0, b40Var);
            view.setVisibility(0);
            g40Var.setPadding(0, g40Var.getPaddingTop(), 0, an.M(231.0f));
        } else {
            qsd.h(ord.Aj, y40Var.K0, b40Var);
            view.setVisibility(0);
            g40Var.setPadding(0, g40Var.getPaddingTop(), 0, 0);
        }
        y40Var.t1.setVisibility((y40Var.p1 && y40Var.s1.b() == 0) ? 8 : 8);
        y40Var.P0();
    }

    @Override
    public final void t(defpackage.pp9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x40.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        int i2 = 1;
        if (i == 1) {
            ga2 ga2Var = new ga2(activity, (byte) 3);
            ga2Var.setTag(-33024);
            return new pp9(ga2Var);
        }
        if (MediaController.x().G0 == null) {
            i2 = 0;
        }
        return new pp9(new z40(i2, this.n.K0, activity));
    }
}
