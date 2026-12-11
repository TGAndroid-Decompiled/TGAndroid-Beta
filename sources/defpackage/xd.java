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
public final class xd extends be {
    public vd k;
    public FrameLayout l;
    public FrameLayout m;
    public ValueAnimator n;
    public final ce o;

    public xd(ce ceVar) {
        super(ceVar);
        this.o = ceVar;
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
        ofFloat.setDuration(220L).setInterpolator(r63.g);
        this.n = ofFloat;
        ValueAnimator[] valueAnimatorArr = {ofFloat};
        return ofFloat;
    }

    @Override
    public final View f() {
        ce ceVar = this.o;
        this.k = new FrameLayout(ceVar.getContext());
        FrameLayout frameLayout = new FrameLayout(ceVar.getContext());
        this.l = frameLayout;
        this.k.addView(frameLayout, b1f.c(-1.0f, -1));
        this.k.setOnClickListener(new View.OnClickListener(this) {
            public final xd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xd xdVar = this.b;
                switch (b) {
                    case 0:
                        ce ceVar2 = xdVar.o;
                        if (ceVar2.h1 && ceVar2.i1 && ceVar2.isShowing()) {
                            ceVar2.cancel();
                            return;
                        }
                        return;
                    default:
                        ce ceVar3 = xdVar.o;
                        new j7b(ceVar3.getContext(), ceVar3.P0).show();
                        return;
                }
            }
        });
        if (ceVar.X0 == null) {
            qf0 qf0Var = new qf0(djc.t0, ceVar.P0, ceVar.getContext());
            ceVar.X0 = qf0Var;
            n7f.a(qf0Var);
            ceVar.X0.setOnClickListener(new View.OnClickListener(this) {
                public final xd b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    xd xdVar = this.b;
                    switch (b) {
                        case 0:
                            ce ceVar2 = xdVar.o;
                            if (ceVar2.h1 && ceVar2.i1 && ceVar2.isShowing()) {
                                ceVar2.cancel();
                                return;
                            }
                            return;
                        default:
                            ce ceVar3 = xdVar.o;
                            new j7b(ceVar3.getContext(), ceVar3.P0).show();
                            return;
                    }
                }
            });
        }
        am.E2(ceVar.Y0);
        am.E2(ceVar.X0);
        FrameLayout frameLayout2 = new FrameLayout(ceVar.getContext());
        this.m = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.m.addView(ceVar.X0, b1f.c(-2.0f, -2));
        this.l.addView(ceVar.Y0, b1f.e(-2, -2, 17));
        this.l.addView(this.m, b1f.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        vd vdVar = this.k;
        m0 m0Var = new m0(this, (byte) 8);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(vdVar, m0Var);
        ceVar.W0 = this.l;
        return this.k;
    }

    @Override
    public final float h() {
        vd vdVar = this.k;
        if (vdVar == null) {
            return 0.0f;
        }
        return (Color.alpha(vdVar.a) / 255.0f) * this.k.b;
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
        kcf lbdVar;
        boolean z2;
        if (z) {
            am.T(window);
            ce ceVar = this.o;
            Activity X = am.X(ceVar.getContext());
            if (X != null && X.getWindow() != null) {
                Window window2 = X.getWindow();
                q79 q79Var = new q79(window2.getDecorView());
                int i = Build.VERSION.SDK_INT;
                if (i >= 35) {
                    lbdVar = new nbd(window2, q79Var);
                } else if (i >= 30) {
                    lbdVar = new nbd(window2, q79Var);
                } else if (i >= 26) {
                    lbdVar = new lbd(window2, q79Var);
                } else {
                    lbdVar = new lbd(window2, q79Var);
                }
                int systemUiVisibility = window2.getDecorView().getSystemUiVisibility();
                boolean z3 = true;
                if (!lbdVar.c() && (systemUiVisibility & 8192) == 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                am.q3(window, z2);
                if (!lbdVar.b() && !am.P0(window2)) {
                    z3 = false;
                }
                am.l3(ceVar, z3);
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
        ce ceVar = this.o;
        ViewGroup.LayoutParams layoutParams = ceVar.Y0.getLayoutParams();
        if (layoutParams != null && layoutParams.width != i) {
            layoutParams.width = i;
            ceVar.Y0.requestLayout();
        }
    }

    @Override
    public final void o(View view) {
        this.o.setContentView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        float f;
        ce ceVar = this.o;
        float f2 = 0.0f;
        if (ceVar.N0) {
            f = ceVar.O0;
        } else {
            f = 0.0f;
        }
        vd vdVar = this.k;
        vdVar.a = vo2.o(-16777216, (int) (255.0f * f));
        vdVar.invalidate();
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
        am.m(layoutParams);
        if (i2 >= 30) {
            ksa.e(layoutParams);
        }
        ceVar.Y0.getLayoutParams().width = ceVar.e();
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
        ofFloat.setDuration(220L).setInterpolator(r63.g);
        this.n = ofFloat;
        ValueAnimator[] valueAnimatorArr = {ofFloat};
        ofFloat.start();
    }
}
