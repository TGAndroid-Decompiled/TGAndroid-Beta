package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class z40 extends tn9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public x40 f;
    public boolean h;
    public final a50 n;

    public z40(a50 a50Var, Activity activity) {
        this.n = a50Var;
        this.c = activity;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (this.n.n2 && vo9Var.b() == 0) {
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
        nv3 nv3Var = Utilities.g;
        x40 x40Var = new x40(this, str, (byte) 0);
        this.f = x40Var;
        nv3Var.c(x40Var, 300L);
    }

    @Override
    public final int b() {
        int size;
        a50 a50Var = this.n;
        boolean z = a50Var.n2;
        if (a50Var.o1) {
            size = this.d.size();
        } else if (a50Var.p2.size() > 1) {
            size = a50Var.p2.size();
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
        a50 a50Var = this.n;
        View view = a50Var.n1;
        i40 i40Var = a50Var.q1;
        int i = 0;
        if (a50Var.p2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.h) {
            if (a50Var.p2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.h = z2;
            if (z2) {
                i40Var.setVisibility(0);
                i40Var.setTranslationY(cn.q.y);
                i40Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final z40 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        z40 z40Var = this.b;
                        switch (b) {
                            case 0:
                                z40Var.n.b.invalidate();
                                return;
                            default:
                                z40Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(k93.h).start();
            } else {
                i40Var.animate().translationY(cn.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final z40 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        z40 z40Var = this.b;
                        switch (b) {
                            case 0:
                                z40Var.n.b.invalidate();
                                return;
                            default:
                                z40Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(k93.h).withEndAction(new h00(this, (byte) 7)).start();
            }
        }
        int size = a50Var.p2.size();
        d40 d40Var = a50Var.w1;
        if (size > 1) {
            f8c.h(d7c.Aj, a50Var.K0, d40Var);
            view.setVisibility(0);
            i40Var.setPadding(0, i40Var.getPaddingTop(), 0, cn.M(231.0f));
        } else {
            f8c.h(d7c.Aj, a50Var.K0, d40Var);
            view.setVisibility(0);
            i40Var.setPadding(0, i40Var.getPaddingTop(), 0, 0);
        }
        a50Var.t1.setVisibility((a50Var.p1 && a50Var.s1.b() == 0) ? 8 : 8);
        a50Var.P0();
    }

    @Override
    public final void t(defpackage.vo9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z40.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        int i2 = 1;
        if (i == 1) {
            la2 la2Var = new la2(activity, (byte) 3);
            la2Var.setTag(-33024);
            return new vo9(la2Var);
        }
        if (MediaController.x().G0 == null) {
            i2 = 0;
        }
        return new vo9(new b50(i2, this.n.K0, activity));
    }
}
