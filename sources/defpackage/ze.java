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
public final class ze extends df {
    public xe k;
    public FrameLayout l;
    public FrameLayout m;
    public ValueAnimator n;
    public final ef o;

    public ze(ef efVar) {
        super(efVar);
        this.o = efVar;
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
        x0 x0Var = new x0(this, r1, (byte) 2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        ofFloat.addUpdateListener(new f0(x0Var, (byte) 6));
        ofFloat.setDuration(220L).setInterpolator(m93.g);
        this.n = ofFloat;
        ValueAnimator[] valueAnimatorArr = {ofFloat};
        return ofFloat;
    }

    @Override
    public final View f() {
        ef efVar = this.o;
        this.k = new FrameLayout(efVar.getContext());
        FrameLayout frameLayout = new FrameLayout(efVar.getContext());
        this.l = frameLayout;
        this.k.addView(frameLayout, mgf.c(-1.0f, -1));
        this.k.setOnClickListener(new View.OnClickListener(this) {
            public final ze b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ze zeVar = this.b;
                switch (b) {
                    case 0:
                        ef efVar2 = zeVar.o;
                        if (efVar2.k1 && efVar2.l1 && efVar2.isShowing()) {
                            efVar2.cancel();
                            return;
                        }
                        return;
                    default:
                        ef efVar3 = zeVar.o;
                        new tib(efVar3.getContext(), efVar3.S0).show();
                        return;
                }
            }
        });
        if (efVar.a1 == null) {
            dh0 dh0Var = new dh0(hwc.w0, efVar.S0, efVar.getContext());
            efVar.a1 = dh0Var;
            anf.a(dh0Var);
            efVar.a1.setOnClickListener(new View.OnClickListener(this) {
                public final ze b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ze zeVar = this.b;
                    switch (b) {
                        case 0:
                            ef efVar2 = zeVar.o;
                            if (efVar2.k1 && efVar2.l1 && efVar2.isShowing()) {
                                efVar2.cancel();
                                return;
                            }
                            return;
                        default:
                            ef efVar3 = zeVar.o;
                            new tib(efVar3.getContext(), efVar3.S0).show();
                            return;
                    }
                }
            });
        }
        cn.F2(efVar.b1);
        cn.F2(efVar.a1);
        FrameLayout frameLayout2 = new FrameLayout(efVar.getContext());
        this.m = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.m.addView(efVar.a1, mgf.c(-2.0f, -2));
        this.l.addView(efVar.b1, mgf.e(-2, -2, 17));
        this.l.addView(this.m, mgf.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        xe xeVar = this.k;
        l0 l0Var = new l0(this, (byte) 10);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(xeVar, l0Var);
        efVar.Z0 = this.l;
        return this.k;
    }

    @Override
    public final float h() {
        xe xeVar = this.k;
        if (xeVar == null) {
            return 0.0f;
        }
        return (Color.alpha(xeVar.a) / 255.0f) * this.k.b;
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
        bsf sqdVar;
        boolean z2;
        if (z) {
            cn.T(window);
            ef efVar = this.o;
            Activity X = cn.X(efVar.getContext());
            if (X != null && X.getWindow() != null) {
                Window window2 = X.getWindow();
                eg9 eg9Var = new eg9(window2.getDecorView());
                int i = Build.VERSION.SDK_INT;
                if (i >= 35) {
                    sqdVar = new uqd(window2, eg9Var);
                } else if (i >= 30) {
                    sqdVar = new uqd(window2, eg9Var);
                } else if (i >= 26) {
                    sqdVar = new sqd(window2, eg9Var);
                } else {
                    sqdVar = new sqd(window2, eg9Var);
                }
                int systemUiVisibility = window2.getDecorView().getSystemUiVisibility();
                boolean z3 = true;
                if (!sqdVar.c() && (systemUiVisibility & 8192) == 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                cn.r3(window, z2);
                if (!sqdVar.b() && !cn.Q0(window2)) {
                    z3 = false;
                }
                cn.m3(efVar, z3);
            }
        }
    }

    @Override
    public final boolean m() {
        if (Build.VERSION.SDK_INT < 30 && this.o.U0) {
            return false;
        }
        return true;
    }

    @Override
    public final void n(int i) {
        ef efVar = this.o;
        ViewGroup.LayoutParams layoutParams = efVar.b1.getLayoutParams();
        if (layoutParams != null && layoutParams.width != i) {
            layoutParams.width = i;
            efVar.b1.requestLayout();
        }
    }

    @Override
    public final void o(View view) {
        this.o.setContentView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        float f;
        ef efVar = this.o;
        float f2 = 0.0f;
        if (efVar.Q0) {
            f = efVar.R0;
        } else {
            f = 0.0f;
        }
        xe xeVar = this.k;
        xeVar.a = or2.p(-16777216, (int) (255.0f * f));
        xeVar.invalidate();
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
        cn.m(layoutParams);
        if (i2 >= 30) {
            g3b.e(layoutParams);
        }
        efVar.b1.getLayoutParams().width = efVar.e();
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
        x0 x0Var = new x0(this, r1, (byte) 2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 1.0f);
        ofFloat.addUpdateListener(new f0(x0Var, (byte) 6));
        ofFloat.setDuration(220L).setInterpolator(m93.g);
        this.n = ofFloat;
        ValueAnimator[] valueAnimatorArr = {ofFloat};
        ofFloat.start();
    }
}
