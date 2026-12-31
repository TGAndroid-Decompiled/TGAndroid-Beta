package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import java.util.HashMap;
public abstract class x04 extends dz9 {
    public static final int[] h0 = {2131232141, 2131232133, 2131232135, 2131232132, 2131232143, 2131232137, 2131232138, 2131232134};
    public static final int[] i0 = {2131624117, 2131624112, 2131624114, 2131624111, 2131624118, 2131624115, 2131624116, 2131624113};
    public final u04 H;
    public final u04 I;
    public final w04 J;
    public final HashMap K;
    public final int L;
    public ValueAnimator M;
    public float N;
    public float O;
    public int P;
    public int Q;
    public boolean R;
    public final boolean S;
    public final int T;
    public final Runnable U;
    public int V;
    public final int W;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public float g0;
    public final boolean h;
    public boolean n;
    public un r;
    public final wue s;
    public final boolean w;
    public final u04 x;
    public final u04 y;

    public x04(Context context, wue wueVar, boolean z, boolean z2, boolean z3, boolean z4, int i, Runnable runnable, int i2, boolean z5) {
        super(context);
        int i3;
        boolean z6;
        this.h = !zhf.h(zhf.w0).p();
        this.n = true;
        this.K = new HashMap();
        this.N = 0.0f;
        this.O = 0.0f;
        this.P = 0;
        this.Q = 0;
        this.R = true;
        this.V = 6;
        this.a0 = true;
        this.b0 = true;
        this.c0 = true;
        this.d0 = true;
        this.e0 = false;
        this.f0 = true;
        this.g0 = 11.0f;
        this.w = z4;
        this.s = wueVar;
        this.U = runnable;
        this.W = i;
        this.T = i2;
        this.S = z5;
        q04 q04Var = new q04(this, context, z4, z5);
        this.b = q04Var;
        q04Var.setClipToPadding(false);
        this.b.setOrientation(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(this.b);
        if (i == 4) {
            LinearLayout linearLayout = this.b;
            u04 u04Var = new u04(this, context, 2131232142, false);
            this.x = u04Var;
            linearLayout.addView(u04Var);
            u04Var.setContentDescription(rf6.M0(2131754751, null));
        }
        if (i == 3) {
            i3 = 2131232141;
        } else {
            i3 = 2131232140;
        }
        i3 = i == 6 ? 2131231069 : i3;
        if (z) {
            LinearLayout linearLayout2 = this.b;
            u04 u04Var2 = new u04(this, context, i3, false);
            this.y = u04Var2;
            linearLayout2.addView(u04Var2);
            u04Var2.setContentDescription(rf6.M0(2131745892, null));
            u04Var2.a = -934918565L;
        }
        if (z2) {
            LinearLayout linearLayout3 = this.b;
            u04 u04Var3 = new u04(this, context, 2131232136, false);
            this.H = u04Var3;
            linearLayout3.addView(u04Var3);
            u04Var3.setContentDescription(rf6.M0(2131751098, null));
            u04Var3.setAlpha(0.0f);
            u04Var3.a = 98352451L;
        }
        if (!z4) {
            for (int i4 = 0; i4 < 8; i4++) {
                int i5 = h0[i4];
                if (i4 == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                u04 u04Var4 = new u04(this, context, i5, z6);
                u04Var4.setContentDescription(f(i4));
                this.b.addView(u04Var4);
            }
            o();
            return;
        }
        if (z3) {
            LinearLayout linearLayout4 = this.b;
            w04 w04Var = new w04(this, context);
            this.J = w04Var;
            linearLayout4.addView(w04Var);
            w04Var.h = 3552126;
        }
        this.L = this.b.getChildCount();
        if (runnable != null) {
            LinearLayout linearLayout5 = this.b;
            u04 u04Var5 = new u04(this, context, 2131232774, true);
            this.I = u04Var5;
            linearLayout5.addView(u04Var5);
            u04Var5.setContentDescription(rf6.M0(2131745018, null));
            u04Var5.a = 1434631203L;
            u04Var5.setAlpha(0.0f);
        }
        o();
    }

    public static String f(int i) {
        switch (i) {
            case 0:
                return rf6.M0(2131751118, null);
            case 1:
                return rf6.M0(2131751117, null);
            case 2:
                return rf6.M0(2131751116, null);
            case 3:
                return rf6.M0(2131751115, null);
            case 4:
                return rf6.M0(2131751114, null);
            case 5:
                return rf6.M0(2131751113, null);
            case 6:
                return rf6.M0(2131751112, null);
            case 7:
                return rf6.M0(2131751111, null);
            default:
                return null;
        }
    }

    public boolean d() {
        return false;
    }

    public boolean g(o24 o24Var) {
        return o24Var.f;
    }

    public ColorFilter getEmojiColorFilter() {
        return ave.m0(this.s);
    }

    public abstract boolean h(int i);

    public final void j(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        boolean z5;
        if (z && !this.f0) {
            z2 = true;
        } else {
            z2 = false;
        }
        u04 u04Var = this.x;
        if (u04Var != null) {
            i++;
        }
        if (!this.c0 || u04Var != null) {
            i = Math.max(1, i);
        }
        int i3 = this.P;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i4);
            if (childAt instanceof w04) {
                w04 w04Var = (w04) childAt;
                int i6 = 0;
                int i7 = i5;
                while (i6 < w04Var.b.getChildCount()) {
                    View childAt2 = w04Var.b.getChildAt(i6);
                    if (childAt2 instanceof u04) {
                        u04 u04Var2 = (u04) childAt2;
                        if (i == i7) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        u04Var2.g(z5, z2);
                    }
                    i6++;
                    i7++;
                }
                i2 = i7 - 1;
            } else {
                if (childAt instanceof u04) {
                    u04 u04Var3 = (u04) childAt;
                    if (i == i5) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    u04Var3.g(z4, z2);
                }
                i2 = i5;
            }
            if (i >= i5 && i <= i2) {
                this.P = i4;
            }
            i4++;
            i5 = i2 + 1;
        }
        int i8 = this.P;
        w04 w04Var2 = this.J;
        if (i3 != i8) {
            ValueAnimator valueAnimator = this.M;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = this.N;
            float f2 = this.P;
            float f3 = 1.0f;
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat;
                ofFloat.addUpdateListener(new hy1(this, f, f2, (byte) 2));
                this.M.setDuration(350L);
                this.M.setInterpolator(t43.h);
                this.M.start();
            } else {
                this.O = 1.0f;
                this.N = pm.V1(f, f2, 1.0f);
                this.b.invalidate();
            }
            if (w04Var2 != null) {
                if (this.P != 1 && !this.h) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3 != w04Var2.n) {
                    w04Var2.n = z3;
                    if (!z3) {
                        w04Var2.a(0);
                    }
                    ValueAnimator valueAnimator2 = w04Var2.c;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    if (z2) {
                        float f4 = w04Var2.r;
                        if (!z3) {
                            f3 = 0.0f;
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
                        w04Var2.c = ofFloat2;
                        ofFloat2.addUpdateListener(new ls1(w04Var2, (byte) 27));
                        w04Var2.c.setDuration(475L);
                        w04Var2.c.setInterpolator(t43.h);
                        w04Var2.c.start();
                    } else {
                        if (!z3) {
                            f3 = 0.0f;
                        }
                        w04Var2.r = f3;
                        w04Var2.invalidate();
                        w04Var2.requestLayout();
                        w04Var2.c();
                        w04Var2.s.b.invalidate();
                    }
                }
            }
            View childAt3 = this.b.getChildAt(this.P);
            if (this.P >= 2) {
                b(childAt3.getLeft(), childAt3.getRight());
            } else {
                a(0);
            }
        }
        if (this.Q != i) {
            if (w04Var2 != null && this.P == 1 && i >= 1 && i <= w04Var2.b.getChildCount() + 1) {
                int i9 = (i - 1) * 36;
                w04Var2.b(pm.M(i9 - 6), pm.M(i9 + 24));
            }
            this.Q = i;
        }
    }

    public final int k() {
        boolean z = this.S;
        wue wueVar = this.s;
        if (z) {
            return en2.p(ave.u0(ave.Fl, wueVar), 12);
        }
        int i = this.W;
        if (i != 5 && i != 7) {
            return ave.q1(0.18f, ave.u0(ave.yf, wueVar));
        }
        return ave.q1(0.09f, this.T);
    }

    public final void l(boolean z) {
        int i;
        u04 u04Var = this.H;
        if (u04Var != null) {
            boolean z2 = this.d0;
            if (z2 || this.e0 != z) {
                this.e0 = z;
                float f = 0.0f;
                if (z2) {
                    if (z) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    u04Var.setVisibility(i);
                    if (z) {
                        f = 1.0f;
                    }
                    u04Var.setAlpha(f);
                } else {
                    u04Var.setVisibility(0);
                    ViewPropertyAnimator animate = u04Var.animate();
                    if (z) {
                        f = 1.0f;
                    }
                    animate.alpha(f).setDuration(200L).setInterpolator(t43.h).withEndAction(new yhf(this, z, (byte) 16)).start();
                }
                this.b.requestLayout();
                this.d0 = false;
            }
        }
    }

    public final void m(boolean z) {
        u04 u04Var = this.y;
        if (u04Var == null) {
            return;
        }
        if (z) {
            u04Var.setBackground(new al3(k()));
        } else {
            u04Var.setBackground(null);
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
            if (childAt instanceof w04) {
                w04 w04Var = (w04) childAt;
                int i3 = 0;
                while (i3 < w04Var.b.getChildCount()) {
                    w04Var.b.getChildAt(i3).setOnClickListener(new View.OnClickListener(this) {
                        public final x04 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r3;
                            int i4 = i2;
                            x04 x04Var = this.b;
                            switch (b) {
                                case 0:
                                    x04Var.h(i4);
                                    return;
                                default:
                                    x04Var.h(i4);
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
                    public final x04 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r3;
                        int i4 = i2;
                        x04 x04Var = this.b;
                        switch (b) {
                            case 0:
                                x04Var.h(i4);
                                return;
                            default:
                                x04Var.h(i4);
                                return;
                        }
                    }
                });
            }
            i++;
            i2++;
        }
        u04 u04Var = this.I;
        if (u04Var != null) {
            u04Var.setOnClickListener(new dg3(this, (byte) 8));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.b.setPadding(pm.M(this.g0), 0, pm.M(11.0f), 0);
        super.onMeasure(i, i2);
    }

    public final void p(java.util.ArrayList r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x04.p(java.util.ArrayList):void");
    }

    public void setAnimatedEmojiCacheType(int i) {
        this.V = i;
    }

    public void setPaddingLeft(float f) {
        this.g0 = f;
    }

    public void e() {
    }

    public void i(u04 u04Var) {
    }
}
