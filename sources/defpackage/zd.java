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
public final class zd extends de {
    public xd k;
    public FrameLayout l;
    public FrameLayout m;
    public ValueAnimator n;
    public final ee o;

    public zd(ee eeVar) {
        super(eeVar);
        this.o = eeVar;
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
        x0 x0Var = new x0(this, r1, (byte) 1);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        ofFloat.addUpdateListener(new f0(x0Var, (byte) 5));
        ofFloat.setDuration(220L).setInterpolator(i83.g);
        this.n = ofFloat;
        ValueAnimator[] valueAnimatorArr = {ofFloat};
        return ofFloat;
    }

    @Override
    public final View f() {
        ee eeVar = this.o;
        this.k = new FrameLayout(eeVar.getContext());
        FrameLayout frameLayout = new FrameLayout(eeVar.getContext());
        this.l = frameLayout;
        this.k.addView(frameLayout, zdf.c(-1.0f, -1));
        this.k.setOnClickListener(new View.OnClickListener(this) {
            public final zd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zd zdVar = this.b;
                switch (b) {
                    case 0:
                        ee eeVar2 = zdVar.o;
                        if (eeVar2.k1 && eeVar2.l1 && eeVar2.isShowing()) {
                            eeVar2.cancel();
                            return;
                        }
                        return;
                    default:
                        ee eeVar3 = zdVar.o;
                        new vgb(eeVar3.getContext(), eeVar3.S0).show();
                        return;
                }
            }
        });
        if (eeVar.a1 == null) {
            cg0 cg0Var = new cg0(ztc.w0, eeVar.S0, eeVar.getContext());
            eeVar.a1 = cg0Var;
            nkf.a(cg0Var);
            eeVar.a1.setOnClickListener(new View.OnClickListener(this) {
                public final zd b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    zd zdVar = this.b;
                    switch (b) {
                        case 0:
                            ee eeVar2 = zdVar.o;
                            if (eeVar2.k1 && eeVar2.l1 && eeVar2.isShowing()) {
                                eeVar2.cancel();
                                return;
                            }
                            return;
                        default:
                            ee eeVar3 = zdVar.o;
                            new vgb(eeVar3.getContext(), eeVar3.S0).show();
                            return;
                    }
                }
            });
        }
        cm.E2(eeVar.b1);
        cm.E2(eeVar.a1);
        FrameLayout frameLayout2 = new FrameLayout(eeVar.getContext());
        this.m = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.m.addView(eeVar.a1, zdf.c(-2.0f, -2));
        this.l.addView(eeVar.b1, zdf.e(-2, -2, 17));
        this.l.addView(this.m, zdf.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        xd xdVar = this.k;
        l0 l0Var = new l0(this, (byte) 8);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(xdVar, l0Var);
        eeVar.Z0 = this.l;
        return this.k;
    }

    @Override
    public final float h() {
        xd xdVar = this.k;
        if (xdVar == null) {
            return 0.0f;
        }
        return (Color.alpha(xdVar.a) / 255.0f) * this.k.b;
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
        opf dodVar;
        boolean z2;
        if (z) {
            cm.T(window);
            ee eeVar = this.o;
            Activity X = cm.X(eeVar.getContext());
            if (X != null && X.getWindow() != null) {
                Window window2 = X.getWindow();
                kf8 kf8Var = new kf8(window2.getDecorView());
                int i = Build.VERSION.SDK_INT;
                if (i >= 35) {
                    dodVar = new fod(window2, kf8Var);
                } else if (i >= 30) {
                    dodVar = new fod(window2, kf8Var);
                } else if (i >= 26) {
                    dodVar = new dod(window2, kf8Var);
                } else {
                    dodVar = new dod(window2, kf8Var);
                }
                int systemUiVisibility = window2.getDecorView().getSystemUiVisibility();
                boolean z3 = true;
                if (!dodVar.c() && (systemUiVisibility & 8192) == 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                cm.q3(window, z2);
                if (!dodVar.b() && !cm.P0(window2)) {
                    z3 = false;
                }
                cm.l3(eeVar, z3);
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
        ee eeVar = this.o;
        ViewGroup.LayoutParams layoutParams = eeVar.b1.getLayoutParams();
        if (layoutParams != null && layoutParams.width != i) {
            layoutParams.width = i;
            eeVar.b1.requestLayout();
        }
    }

    @Override
    public final void o(View view) {
        this.o.setContentView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        float f;
        ee eeVar = this.o;
        float f2 = 0.0f;
        if (eeVar.Q0) {
            f = eeVar.R0;
        } else {
            f = 0.0f;
        }
        xd xdVar = this.k;
        xdVar.a = lq2.o(-16777216, (int) (255.0f * f));
        xdVar.invalidate();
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
        cm.m(layoutParams);
        if (i2 >= 30) {
            s1b.e(layoutParams);
        }
        eeVar.b1.getLayoutParams().width = eeVar.e();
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
        x0 x0Var = new x0(this, r1, (byte) 1);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 1.0f);
        ofFloat.addUpdateListener(new f0(x0Var, (byte) 5));
        ofFloat.setDuration(220L).setInterpolator(i83.g);
        this.n = ofFloat;
        ValueAnimator[] valueAnimatorArr = {ofFloat};
        ofFloat.start();
    }
}
