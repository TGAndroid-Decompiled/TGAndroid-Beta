package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
public final class yd extends ce {
    public wd k;
    public FrameLayout l;
    public FrameLayout m;
    public ValueAnimator n;
    public final de o;

    public yd(de deVar) {
        super(deVar);
        this.o = deVar;
    }

    @Override
    public final void c() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            this.n = null;
            valueAnimator.cancel();
        }
    }

    @Override
    public final ValueAnimator e() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.k.b;
        y0 y0Var = new y0(this, r1, (byte) 1);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        ofFloat.addUpdateListener(new g0(y0Var, (byte) 5));
        ofFloat.setDuration(220L).setInterpolator(a73.g);
        this.n = ofFloat;
        ValueAnimator[] valueAnimatorArr = {ofFloat};
        return ofFloat;
    }

    @Override
    public final View f() {
        de deVar = this.o;
        this.k = new FrameLayout(deVar.getContext());
        FrameLayout frameLayout = new FrameLayout(deVar.getContext());
        this.l = frameLayout;
        this.k.addView(frameLayout, o6f.c(-1.0f, -1));
        this.k.setOnClickListener(new View.OnClickListener(this) {
            public final yd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yd ydVar = this.b;
                switch (b) {
                    case 0:
                        de deVar2 = ydVar.o;
                        if (deVar2.h1 && deVar2.i1 && deVar2.isShowing()) {
                            deVar2.cancel();
                            return;
                        }
                        return;
                    default:
                        de deVar3 = ydVar.o;
                        new vab(deVar3.getContext(), deVar3.P0).show();
                        return;
                }
            }
        });
        if (deVar.X0 == null) {
            rf0 rf0Var = new rf0(znc.t0, deVar.P0, deVar.getContext());
            deVar.X0 = rf0Var;
            cdf.a(rf0Var);
            deVar.X0.setOnClickListener(new View.OnClickListener(this) {
                public final yd b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    yd ydVar = this.b;
                    switch (b) {
                        case 0:
                            de deVar2 = ydVar.o;
                            if (deVar2.h1 && deVar2.i1 && deVar2.isShowing()) {
                                deVar2.cancel();
                                return;
                            }
                            return;
                        default:
                            de deVar3 = ydVar.o;
                            new vab(deVar3.getContext(), deVar3.P0).show();
                            return;
                    }
                }
            });
        }
        bm.F2(deVar.Y0);
        bm.F2(deVar.X0);
        FrameLayout frameLayout2 = new FrameLayout(deVar.getContext());
        this.m = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.m.addView(deVar.X0, o6f.c(-2.0f, -2));
        this.l.addView(deVar.Y0, o6f.e(-2, -2, 17));
        this.l.addView(this.m, o6f.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        wd wdVar = this.k;
        m0 m0Var = new m0(this, (byte) 8);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(wdVar, m0Var);
        deVar.W0 = this.l;
        return this.k;
    }

    @Override
    public final float h() {
        wd wdVar = this.k;
        if (wdVar == null) {
            return 0.0f;
        }
        return (Color.alpha(wdVar.a) / 255.0f) * this.k.b;
    }

    @Override
    public final View i() {
        return this.l;
    }

    @Override
    public final View j() {
        return this.m;
    }

    @Override
    public final void l(Window window, boolean z) {
        xhf chdVar;
        boolean z2;
        if (z) {
            bm.T(window);
            de deVar = this.o;
            Activity X = bm.X(deVar.getContext());
            if (X != null && X.getWindow() != null) {
                Window window2 = X.getWindow();
                wh8 wh8Var = new wh8(window2.getDecorView());
                int i = Build.VERSION.SDK_INT;
                if (i >= 35) {
                    chdVar = new ehd(window2, wh8Var);
                } else if (i >= 30) {
                    chdVar = new ehd(window2, wh8Var);
                } else if (i >= 26) {
                    chdVar = new chd(window2, wh8Var);
                } else {
                    chdVar = new chd(window2, wh8Var);
                }
                int systemUiVisibility = window2.getDecorView().getSystemUiVisibility();
                boolean z3 = true;
                if (!chdVar.c() && (systemUiVisibility & 8192) == 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                bm.r3(window, z2);
                if (!chdVar.b() && !bm.Q0(window2)) {
                    z3 = false;
                }
                bm.m3(deVar, z3);
            }
        }
    }

    @Override
    public final boolean m() {
        if (Build.VERSION.SDK_INT < 30 && this.o.R0) {
            return false;
        }
        return true;
    }

    @Override
    public final void n(int i) {
        de deVar = this.o;
        ViewGroup.LayoutParams layoutParams = deVar.Y0.getLayoutParams();
        if (layoutParams != null && layoutParams.width != i) {
            layoutParams.width = i;
            deVar.Y0.requestLayout();
        }
    }

    @Override
    public final void o(View view) {
        this.o.setContentView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        float f;
        de deVar = this.o;
        float f2 = 0.0f;
        if (deVar.N0) {
            f = deVar.O0;
        } else {
            f = 0.0f;
        }
        wd wdVar = this.k;
        wdVar.a = fp2.p(-16777216, (int) (255.0f * f));
        wdVar.invalidate();
        layoutParams.width = -1;
        layoutParams.height = -1;
        int i = layoutParams.flags & (-3);
        layoutParams.flags = i;
        if (!z) {
            f2 = f;
        }
        layoutParams.dimAmount = f2;
        layoutParams.flags = (-2147483392) | i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 30) {
            layoutParams.flags = i | (-2147417856);
        }
        bm.m(layoutParams);
        if (i2 >= 30) {
            qva.e(layoutParams);
        }
        deVar.Y0.getLayoutParams().width = deVar.e();
        if (z) {
            this.i = true;
            layoutParams.windowAnimations = 2131755178;
        }
    }

    @Override
    public final void q() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.k.b;
        y0 y0Var = new y0(this, r1, (byte) 1);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 1.0f);
        ofFloat.addUpdateListener(new g0(y0Var, (byte) 5));
        ofFloat.setDuration(220L).setInterpolator(a73.g);
        this.n = ofFloat;
        ValueAnimator[] valueAnimatorArr = {ofFloat};
        ofFloat.start();
    }
}
