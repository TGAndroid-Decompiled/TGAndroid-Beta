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
public final class ye extends cf {
    public we k;
    public FrameLayout l;
    public FrameLayout m;
    public ValueAnimator n;
    public final df o;

    public ye(df dfVar) {
        super(dfVar);
        this.o = dfVar;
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
        ofFloat.setDuration(220L).setInterpolator(d93.g);
        this.n = ofFloat;
        ValueAnimator[] valueAnimatorArr = {ofFloat};
        return ofFloat;
    }

    @Override
    public final View f() {
        df dfVar = this.o;
        this.k = new FrameLayout(dfVar.getContext());
        FrameLayout frameLayout = new FrameLayout(dfVar.getContext());
        this.l = frameLayout;
        this.k.addView(frameLayout, tzg.c(-1.0f, -1));
        this.k.setOnClickListener(new View.OnClickListener(this) {
            public final ye b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ye yeVar = this.b;
                switch (b) {
                    case 0:
                        df dfVar2 = yeVar.o;
                        if (dfVar2.k1 && dfVar2.l1 && dfVar2.isShowing()) {
                            dfVar2.cancel();
                            return;
                        }
                        return;
                    default:
                        df dfVar3 = yeVar.o;
                        new mib(dfVar3.getContext(), dfVar3.S0).show();
                        return;
                }
            }
        });
        if (dfVar.a1 == null) {
            ah0 ah0Var = new ah0(mfe.w0, dfVar.S0, dfVar.getContext());
            dfVar.a1 = ah0Var;
            m6h.a(ah0Var);
            dfVar.a1.setOnClickListener(new View.OnClickListener(this) {
                public final ye b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ye yeVar = this.b;
                    switch (b) {
                        case 0:
                            df dfVar2 = yeVar.o;
                            if (dfVar2.k1 && dfVar2.l1 && dfVar2.isShowing()) {
                                dfVar2.cancel();
                                return;
                            }
                            return;
                        default:
                            df dfVar3 = yeVar.o;
                            new mib(dfVar3.getContext(), dfVar3.S0).show();
                            return;
                    }
                }
            });
        }
        an.F2(dfVar.b1);
        an.F2(dfVar.a1);
        FrameLayout frameLayout2 = new FrameLayout(dfVar.getContext());
        this.m = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.m.addView(dfVar.a1, tzg.c(-2.0f, -2));
        this.l.addView(dfVar.b1, tzg.e(-2, -2, 17));
        this.l.addView(this.m, tzg.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        we weVar = this.k;
        l0 l0Var = new l0(this, (byte) 10);
        WeakHashMap weakHashMap = sne.a;
        kne.i(weVar, l0Var);
        dfVar.Z0 = this.l;
        return this.k;
    }

    @Override
    public final float h() {
        we weVar = this.k;
        if (weVar == null) {
            return 0.0f;
        }
        return (Color.alpha(weVar.a) / 255.0f) * this.k.b;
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
        mbh x9fVar;
        boolean z2;
        if (z) {
            an.T(window);
            df dfVar = this.o;
            Activity X = an.X(dfVar.getContext());
            if (X != null && X.getWindow() != null) {
                Window window2 = X.getWindow();
                g9a g9aVar = new g9a(window2.getDecorView());
                int i = Build.VERSION.SDK_INT;
                if (i >= 35) {
                    x9fVar = new z9f(window2, g9aVar);
                } else if (i >= 30) {
                    x9fVar = new z9f(window2, g9aVar);
                } else if (i >= 26) {
                    x9fVar = new x9f(window2, g9aVar);
                } else {
                    x9fVar = new x9f(window2, g9aVar);
                }
                int systemUiVisibility = window2.getDecorView().getSystemUiVisibility();
                boolean z3 = true;
                if (!x9fVar.c() && (systemUiVisibility & 8192) == 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                an.s3(window, z2);
                if (!x9fVar.b() && !an.Q0(window2)) {
                    z3 = false;
                }
                an.n3(dfVar, z3);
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
        df dfVar = this.o;
        ViewGroup.LayoutParams layoutParams = dfVar.b1.getLayoutParams();
        if (layoutParams != null && layoutParams.width != i) {
            layoutParams.width = i;
            dfVar.b1.requestLayout();
        }
    }

    @Override
    public final void o(View view) {
        this.o.setContentView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        float f;
        df dfVar = this.o;
        float f2 = 0.0f;
        if (dfVar.Q0) {
            f = dfVar.R0;
        } else {
            f = 0.0f;
        }
        we weVar = this.k;
        weVar.a = gr2.p(-16777216, (int) (255.0f * f));
        weVar.invalidate();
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
        an.m(layoutParams);
        if (i2 >= 30) {
            y2b.e(layoutParams);
        }
        dfVar.b1.getLayoutParams().width = dfVar.e();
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
        ofFloat.setDuration(220L).setInterpolator(d93.g);
        this.n = ofFloat;
        ValueAnimator[] valueAnimatorArr = {ofFloat};
        ofFloat.start();
    }
}
