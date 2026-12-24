package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import java.util.HashMap;
public abstract class x14 extends w5a {
    public static final int[] e0 = {2131232140, 2131232132, 2131232134, 2131232131, 2131232142, 2131232136, 2131232137, 2131232133};
    public static final int[] f0 = {2131624101, 2131624096, 2131624098, 2131624095, 2131624102, 2131624099, 2131624100, 2131624097};
    public final u14 E;
    public final u14 F;
    public final w14 G;
    public final HashMap H;
    public final int I;
    public ValueAnimator J;
    public float K;
    public float L;
    public int M;
    public int N;
    public boolean O;
    public final boolean P;
    public final int Q;
    public final Runnable R;
    public int S;
    public final int T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public float d0;
    public final boolean h;
    public boolean n;
    public gn r;
    public final k0c s;
    public final boolean w;
    public final u14 x;
    public final u14 y;

    public x14(Context context, k0c k0cVar, boolean z, boolean z2, boolean z3, boolean z4, int i, Runnable runnable, int i2, boolean z5) {
        super(context);
        int i3;
        boolean z6;
        this.h = !znc.h(znc.t0).p();
        this.n = true;
        this.H = new HashMap();
        this.K = 0.0f;
        this.L = 0.0f;
        this.M = 0;
        this.N = 0;
        this.O = true;
        this.S = 6;
        this.U = true;
        this.V = true;
        this.W = true;
        this.a0 = true;
        this.b0 = false;
        this.c0 = true;
        this.d0 = 11.0f;
        this.w = z4;
        this.s = k0cVar;
        this.R = runnable;
        this.T = i;
        this.Q = i2;
        this.P = z5;
        q14 q14Var = new q14(this, context, z4, z5);
        this.b = q14Var;
        q14Var.setClipToPadding(false);
        this.b.setOrientation(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(this.b);
        if (i == 4) {
            LinearLayout linearLayout = this.b;
            u14 u14Var = new u14(this, context, 2131232141, false);
            this.x = u14Var;
            linearLayout.addView(u14Var);
            u14Var.setContentDescription(wi6.M0(2131754751, null));
        }
        if (i == 3) {
            i3 = 2131232140;
        } else {
            i3 = 2131232139;
        }
        i3 = i == 6 ? 2131231068 : i3;
        if (z) {
            LinearLayout linearLayout2 = this.b;
            u14 u14Var2 = new u14(this, context, i3, false);
            this.y = u14Var2;
            linearLayout2.addView(u14Var2);
            u14Var2.setContentDescription(wi6.M0(2131745953, null));
            u14Var2.a = -934918565L;
        }
        if (z2) {
            LinearLayout linearLayout3 = this.b;
            u14 u14Var3 = new u14(this, context, 2131232135, false);
            this.E = u14Var3;
            linearLayout3.addView(u14Var3);
            u14Var3.setContentDescription(wi6.M0(2131751131, null));
            u14Var3.setAlpha(0.0f);
            u14Var3.a = 98352451L;
        }
        if (!z4) {
            for (int i4 = 0; i4 < 8; i4++) {
                int i5 = e0[i4];
                if (i4 == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                u14 u14Var4 = new u14(this, context, i5, z6);
                u14Var4.setContentDescription(f(i4));
                this.b.addView(u14Var4);
            }
            o();
            return;
        }
        if (z3) {
            LinearLayout linearLayout4 = this.b;
            w14 w14Var = new w14(this, context);
            this.G = w14Var;
            linearLayout4.addView(w14Var);
            w14Var.h = 3552126;
        }
        this.I = this.b.getChildCount();
        if (runnable != null) {
            LinearLayout linearLayout5 = this.b;
            u14 u14Var5 = new u14(this, context, 2131232773, true);
            this.F = u14Var5;
            linearLayout5.addView(u14Var5);
            u14Var5.setContentDescription(wi6.M0(2131745079, null));
            u14Var5.a = 1434631203L;
            u14Var5.setAlpha(0.0f);
        }
        o();
    }

    public static String f(int i) {
        switch (i) {
            case 0:
                return wi6.M0(2131751151, null);
            case 1:
                return wi6.M0(2131751150, null);
            case 2:
                return wi6.M0(2131751149, null);
            case 3:
                return wi6.M0(2131751148, null);
            case 4:
                return wi6.M0(2131751147, null);
            case 5:
                return wi6.M0(2131751146, null);
            case 6:
                return wi6.M0(2131751145, null);
            case 7:
                return wi6.M0(2131751144, null);
            default:
                return null;
        }
    }

    public boolean d() {
        return false;
    }

    public boolean g(b44 b44Var) {
        return b44Var.f;
    }

    public ColorFilter getEmojiColorFilter() {
        return p0c.m0(this.s);
    }

    public abstract boolean h(int i);

    public final void j(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        boolean z5;
        if (z && !this.c0) {
            z2 = true;
        } else {
            z2 = false;
        }
        u14 u14Var = this.x;
        if (u14Var != null) {
            i++;
        }
        if (!this.W || u14Var != null) {
            i = Math.max(1, i);
        }
        int i3 = this.M;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i4);
            if (childAt instanceof w14) {
                w14 w14Var = (w14) childAt;
                int i6 = 0;
                int i7 = i5;
                while (i6 < w14Var.b.getChildCount()) {
                    View childAt2 = w14Var.b.getChildAt(i6);
                    if (childAt2 instanceof u14) {
                        u14 u14Var2 = (u14) childAt2;
                        if (i == i7) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        u14Var2.g(z5, z2);
                    }
                    i6++;
                    i7++;
                }
                i2 = i7 - 1;
            } else {
                if (childAt instanceof u14) {
                    u14 u14Var3 = (u14) childAt;
                    if (i == i5) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    u14Var3.g(z4, z2);
                }
                i2 = i5;
            }
            if (i >= i5 && i <= i2) {
                this.M = i4;
            }
            i4++;
            i5 = i2 + 1;
        }
        int i8 = this.M;
        w14 w14Var2 = this.G;
        if (i3 != i8) {
            ValueAnimator valueAnimator = this.J;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = this.K;
            float f2 = this.M;
            float f3 = 1.0f;
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.J = ofFloat;
                ofFloat.addUpdateListener(new gz1(this, f, f2, (byte) 2));
                this.J.setDuration(350L);
                this.J.setInterpolator(a73.h);
                this.J.start();
            } else {
                this.L = 1.0f;
                this.K = bm.V1(f, f2, 1.0f);
                this.b.invalidate();
            }
            if (w14Var2 != null) {
                if (this.M != 1 && !this.h) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3 != w14Var2.n) {
                    w14Var2.n = z3;
                    if (!z3) {
                        w14Var2.a(0);
                    }
                    ValueAnimator valueAnimator2 = w14Var2.c;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    if (z2) {
                        float f4 = w14Var2.r;
                        if (!z3) {
                            f3 = 0.0f;
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
                        w14Var2.c = ofFloat2;
                        ofFloat2.addUpdateListener(new a02(w14Var2, (byte) 25));
                        w14Var2.c.setDuration(475L);
                        w14Var2.c.setInterpolator(a73.h);
                        w14Var2.c.start();
                    } else {
                        if (!z3) {
                            f3 = 0.0f;
                        }
                        w14Var2.r = f3;
                        w14Var2.invalidate();
                        w14Var2.requestLayout();
                        w14Var2.c();
                        w14Var2.s.b.invalidate();
                    }
                }
            }
            View childAt3 = this.b.getChildAt(this.M);
            if (this.M >= 2) {
                b(childAt3.getLeft(), childAt3.getRight());
            } else {
                a(0);
            }
        }
        if (this.N != i) {
            if (w14Var2 != null && this.M == 1 && i >= 1 && i <= w14Var2.b.getChildCount() + 1) {
                int i9 = (i - 1) * 36;
                w14Var2.b(bm.M(i9 - 6), bm.M(i9 + 24));
            }
            this.N = i;
        }
    }

    public final int k() {
        boolean z = this.P;
        k0c k0cVar = this.s;
        if (z) {
            return fp2.p(p0c.u0(p0c.Fl, k0cVar), 12);
        }
        int i = this.T;
        if (i != 5 && i != 7) {
            return p0c.p1(0.18f, p0c.u0(p0c.yf, k0cVar));
        }
        return p0c.p1(0.09f, this.Q);
    }

    public final void l(boolean z) {
        int i;
        u14 u14Var = this.E;
        if (u14Var != null) {
            boolean z2 = this.a0;
            if (z2 || this.b0 != z) {
                this.b0 = z;
                float f = 0.0f;
                if (z2) {
                    if (z) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    u14Var.setVisibility(i);
                    if (z) {
                        f = 1.0f;
                    }
                    u14Var.setAlpha(f);
                } else {
                    u14Var.setVisibility(0);
                    ViewPropertyAnimator animate = u14Var.animate();
                    if (z) {
                        f = 1.0f;
                    }
                    animate.alpha(f).setDuration(200L).setInterpolator(a73.h).withEndAction(new ync((byte) 16, this, z)).start();
                }
                this.b.requestLayout();
                this.a0 = false;
            }
        }
    }

    public final void m(boolean z) {
        u14 u14Var = this.y;
        if (u14Var == null) {
            return;
        }
        if (z) {
            u14Var.setBackground(new dm3(k()));
        } else {
            u14Var.setBackground(null);
        }
    }

    public final void n(boolean z) {
        this.n = z;
        this.b.invalidate();
    }

    public final void o() {
        int i = 0;
        final int i2 = 0;
        while (i < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i);
            if (childAt instanceof w14) {
                w14 w14Var = (w14) childAt;
                int i3 = 0;
                while (i3 < w14Var.b.getChildCount()) {
                    w14Var.b.getChildAt(i3).setOnClickListener(new View.OnClickListener(this) {
                        public final x14 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r3;
                            int i4 = i2;
                            x14 x14Var = this.b;
                            switch (b) {
                                case 0:
                                    x14Var.h(i4);
                                    return;
                                default:
                                    x14Var.h(i4);
                                    return;
                            }
                        }
                    });
                    i3++;
                    i2++;
                }
                i2--;
            } else if (childAt != null) {
                childAt.setOnClickListener(new View.OnClickListener(this) {
                    public final x14 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r3;
                        int i4 = i2;
                        x14 x14Var = this.b;
                        switch (b) {
                            case 0:
                                x14Var.h(i4);
                                return;
                            default:
                                x14Var.h(i4);
                                return;
                        }
                    }
                });
            }
            i++;
            i2++;
        }
        u14 u14Var = this.F;
        if (u14Var != null) {
            u14Var.setOnClickListener(new th3(this, (byte) 7));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.b.setPadding(bm.M(this.d0), 0, bm.M(11.0f), 0);
        super.onMeasure(i, i2);
    }

    public final void p(java.util.ArrayList r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x14.p(java.util.ArrayList):void");
    }

    public void setAnimatedEmojiCacheType(int i) {
        this.S = i;
    }

    public void setPaddingLeft(float f) {
        this.d0 = f;
    }

    public void e() {
    }

    public void i(u14 u14Var) {
    }
}
