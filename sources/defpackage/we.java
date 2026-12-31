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
public final class we extends af {
    public ue k;
    public FrameLayout l;
    public FrameLayout m;
    public ValueAnimator n;
    public final bf o;

    public we(bf bfVar) {
        super(bfVar);
        this.o = bfVar;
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
        ofFloat.setDuration(220L).setInterpolator(t43.g);
        this.n = ofFloat;
        ValueAnimator[] valueAnimatorArr = {ofFloat};
        return ofFloat;
    }

    @Override
    public final View f() {
        bf bfVar = this.o;
        this.k = new FrameLayout(bfVar.getContext());
        FrameLayout frameLayout = new FrameLayout(bfVar.getContext());
        this.l = frameLayout;
        this.k.addView(frameLayout, g2i.c(-1.0f, -1));
        this.k.setOnClickListener(new View.OnClickListener(this) {
            public final we b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                we weVar = this.b;
                switch (b) {
                    case 0:
                        bf bfVar2 = weVar.o;
                        if (bfVar2.k1 && bfVar2.l1 && bfVar2.isShowing()) {
                            bfVar2.cancel();
                            return;
                        }
                        return;
                    default:
                        bf bfVar3 = weVar.o;
                        new d2b(bfVar3.getContext(), bfVar3.S0).show();
                        return;
                }
            }
        });
        if (bfVar.a1 == null) {
            bg0 bg0Var = new bg0(zhf.w0, bfVar.S0, bfVar.getContext());
            bfVar.a1 = bg0Var;
            u8i.a(bg0Var);
            bfVar.a1.setOnClickListener(new View.OnClickListener(this) {
                public final we b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    we weVar = this.b;
                    switch (b) {
                        case 0:
                            bf bfVar2 = weVar.o;
                            if (bfVar2.k1 && bfVar2.l1 && bfVar2.isShowing()) {
                                bfVar2.cancel();
                                return;
                            }
                            return;
                        default:
                            bf bfVar3 = weVar.o;
                            new d2b(bfVar3.getContext(), bfVar3.S0).show();
                            return;
                    }
                }
            });
        }
        pm.F2(bfVar.b1);
        pm.F2(bfVar.a1);
        FrameLayout frameLayout2 = new FrameLayout(bfVar.getContext());
        this.m = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.m.addView(bfVar.a1, g2i.c(-2.0f, -2));
        this.l.addView(bfVar.b1, g2i.e(-2, -2, 17));
        this.l.addView(this.m, g2i.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        ue ueVar = this.k;
        l0 l0Var = new l0(this, (byte) 10);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(ueVar, l0Var);
        bfVar.Z0 = this.l;
        return this.k;
    }

    @Override
    public final float h() {
        ue ueVar = this.k;
        if (ueVar == null) {
            return 0.0f;
        }
        return (Color.alpha(ueVar.a) / 255.0f) * this.k.b;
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
        cfi rbgVar;
        boolean z2;
        if (z) {
            pm.T(window);
            bf bfVar = this.o;
            Activity X = pm.X(bfVar.getContext());
            if (X != null && X.getWindow() != null) {
                Window window2 = X.getWindow();
                ina inaVar = new ina(window2.getDecorView());
                int i = Build.VERSION.SDK_INT;
                if (i >= 35) {
                    rbgVar = new tbg(window2, inaVar);
                } else if (i >= 30) {
                    rbgVar = new tbg(window2, inaVar);
                } else if (i >= 26) {
                    rbgVar = new rbg(window2, inaVar);
                } else {
                    rbgVar = new rbg(window2, inaVar);
                }
                int systemUiVisibility = window2.getDecorView().getSystemUiVisibility();
                boolean z3 = true;
                if (!rbgVar.c() && (systemUiVisibility & 8192) == 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                pm.s3(window, z2);
                if (!rbgVar.b() && !pm.Q0(window2)) {
                    z3 = false;
                }
                pm.n3(bfVar, z3);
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
        bf bfVar = this.o;
        ViewGroup.LayoutParams layoutParams = bfVar.b1.getLayoutParams();
        if (layoutParams != null && layoutParams.width != i) {
            layoutParams.width = i;
            bfVar.b1.requestLayout();
        }
    }

    @Override
    public final void o(View view) {
        this.o.setContentView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        float f;
        bf bfVar = this.o;
        float f2 = 0.0f;
        if (bfVar.Q0) {
            f = bfVar.R0;
        } else {
            f = 0.0f;
        }
        ue ueVar = this.k;
        ueVar.a = en2.p(-16777216, (int) (255.0f * f));
        ueVar.invalidate();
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
        pm.m(layoutParams);
        if (i2 >= 30) {
            bna.e(layoutParams);
        }
        bfVar.b1.getLayoutParams().width = bfVar.e();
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
        ofFloat.setDuration(220L).setInterpolator(t43.g);
        this.n = ofFloat;
        ValueAnimator[] valueAnimatorArr = {ofFloat};
        ofFloat.start();
    }
}
