package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.HashSet;
public class yx1 extends FrameLayout implements ag4, hrd {
    public static final int[] M = {2131232369, 2131231513, 2131231515, 2131232197, 2131232197};
    public static final int[] N = {0};
    public static final int[] O = {1, 2, 3, 4};
    public static final RectF P = new RectF();
    public float H;
    public float I;
    public float J;
    public final Paint K;
    public int L;
    public final rz[] a;
    public final View.OnClickListener[] b;
    public final bo1[] c;
    public xx1 d;
    public final FrameLayout e;
    public final HashSet f;
    public final krd h;
    public final go0 n;
    public final wn0 r;
    public boolean s;
    public eo0 w;
    public final bp0 x;
    public final bp0 y;

    public yx1(Context context, krd krdVar, wn0 wn0Var, go0 go0Var) {
        super(context);
        this.a = new rz[5];
        this.b = new View.OnClickListener[5];
        this.c = new bo1[5];
        this.f = new HashSet();
        d93 d93Var = d93.h;
        this.x = new bp0(99, this, d93Var, 320L, false);
        this.y = new bp0(100, this, d93Var, 320L, false);
        this.K = new Paint(1);
        this.L = 0;
        this.n = go0Var;
        this.r = wn0Var;
        this.h = krdVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipToOutline(true);
        sk skVar = joe.a;
        frameLayout.setOutlineProvider(new hoe(0, an.M(22.0f)));
        addView(frameLayout, tzg.e(-1, 44, 16));
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 99) {
            invalidate();
            return;
        }
        if (i == 100) {
            a();
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            rz[] rzVarArr = this.a;
            if (i2 < rzVarArr.length && rzVarArr[i2] != null && i3 == 1) {
                b(true);
                a();
                invalidate();
            }
        }
    }

    public final void a() {
        int[] iArr;
        View childAt;
        int i;
        float f = 0.0f;
        this.I = 0.0f;
        this.J = 0.0f;
        rz[] rzVarArr = this.a;
        for (rz rzVar : rzVarArr) {
            if (rzVar != null) {
                ux1 ux1Var = (ux1) rzVar.c;
                float f2 = ((bp0) rzVar.d).e * this.H;
                if (f2 > 0.0f) {
                    i = 0;
                } else {
                    i = 8;
                }
                ux1Var.setVisibility(i);
                ux1Var.setAlpha(f2);
                ux1Var.setScaleX(an.V1(0.4f, 1.0f, f2));
                ux1Var.setScaleY(an.V1(0.4f, 1.0f, f2));
            }
        }
        int[] iArr2 = N;
        rz rzVar2 = rzVarArr[iArr2[0]];
        if (rzVar2 != null) {
            float M2 = ((bp0) rzVar2.d).e * an.M(54.0f);
            ((ux1) rzVar2.c).setTranslationX(an.M(1.0f) + this.I);
            this.I += M2;
        }
        int i2 = 0;
        while (true) {
            iArr = O;
            if (i2 >= 4) {
                break;
            }
            rz rzVar3 = rzVarArr[iArr[i2]];
            if (rzVar3 != null) {
                ux1 ux1Var2 = (ux1) rzVar3.c;
                float M3 = ((bp0) rzVar3.d).e * an.M(54.0f);
                ux1Var2.setTranslationX(((getMeasuredWidth() - ux1Var2.getMeasuredWidth()) - an.M(1.0f)) - this.J);
                this.J += M3;
            }
            i2++;
        }
        if (this.H < 1.0f) {
            rz rzVar4 = rzVarArr[iArr2[0]];
            if (rzVar4 != null) {
                ux1 ux1Var3 = (ux1) rzVar4.c;
                ux1Var3.setTranslationX(ux1Var3.getTranslationX() - ((1.0f - this.H) * this.I));
            }
            for (int i3 = 0; i3 < 4; i3++) {
                rz rzVar5 = rzVarArr[iArr[i3]];
                if (rzVar5 != null) {
                    ux1 ux1Var4 = (ux1) rzVar5.c;
                    ux1Var4.setTranslationX(((1.0f - this.H) * this.J) + ux1Var4.getTranslationX());
                }
            }
            float f3 = this.I;
            float f4 = this.H;
            this.I = f3 * f4;
            this.J *= f4;
        }
        float f5 = this.y.e;
        if (f5 > 0.0f && getMeasuredWidth() > 0) {
            float measuredWidth = getMeasuredWidth();
            for (int i4 = 0; i4 < getContainer().getChildCount(); i4++) {
                if (this.f.contains(getContainer().getChildAt(i4))) {
                    measuredWidth = Math.min(measuredWidth, childAt.getLeft());
                    f = Math.max(f, childAt.getRight());
                }
            }
            if (measuredWidth > f) {
                f = (measuredWidth + f) / 2.0f;
                measuredWidth = f;
            }
            this.I = an.V1(this.I, measuredWidth - an.M(3.33f), f5);
            this.J = an.V1(this.J, (getMeasuredWidth() - f) - an.M(17.66f), f5);
        }
        xx1 xx1Var = this.d;
        if (xx1Var != null) {
            float f6 = this.I;
            float f7 = this.J;
            wd2 wd2Var = ((bo1) xx1Var).b.Y;
            wd2Var.J = f6;
            wd2Var.K = f7;
            wd2Var.invalidate();
        }
    }

    public final void b(boolean z) {
        int M2 = an.M(7.0f);
        int M3 = an.M(7.0f);
        int i = N[0];
        rz[] rzVarArr = this.a;
        rz rzVar = rzVarArr[i];
        if (rzVar != null) {
            M2 += Math.round(((bp0) rzVar.d).e * an.M(54.0f));
        }
        for (int i2 = 0; i2 < 4; i2++) {
            rz rzVar2 = rzVarArr[O[i2]];
            if (rzVar2 != null) {
                M3 = Math.round(((bp0) rzVar2.d).e * an.M(54.0f)) + M3;
            }
        }
        FrameLayout frameLayout = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
        if (marginLayoutParams.leftMargin != M2 || marginLayoutParams.rightMargin != M3) {
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M3;
            if (z) {
                frameLayout.requestLayout();
            }
        }
    }

    public final void c(int i, boolean z, boolean z2) {
        if (i >= 0) {
            rz[] rzVarArr = this.a;
            if (i < rzVarArr.length) {
                if (rzVarArr[i] == null) {
                    if (z) {
                        bp0 bp0Var = new bp0((i << 16) | 1, this, d93.h, 300L, false);
                        ux1 d = ux1.d(getContext(), this.n, this.r, this.h, M[i], 48);
                        if (i == 1) {
                            d.setContentDescription(qo6.M0(2131746301, null));
                        } else if (i == 2) {
                            d.setContentDescription(qo6.M0(2131752266, null));
                        } else if (i == 0) {
                            d.setContentDescription(qo6.M0(2131745398, null));
                        } else if (i == 3) {
                            d.setContentDescription(qo6.M0(2131752823, null));
                        }
                        m6h.b(d, 0.13f, 2.0f);
                        d.setVisibility(8);
                        d.setOnClickListener(new lb(this, i, (byte) 1));
                        addView(d, tzg.c(56.0f, 56));
                        rzVarArr[i] = new rz(d, bp0Var);
                        a();
                    } else {
                        return;
                    }
                }
                ((bp0) rzVarArr[i].d).a(z, z2);
            }
        }
    }

    public final void d(boolean z) {
        boolean z2 = false;
        z2 = false;
        if (getVisibility() == 0 && getContainer().getVisibility() == 0) {
            boolean z3 = false;
            for (int i = 0; i < getContainer().getChildCount(); i++) {
                View childAt = getContainer().getChildAt(i);
                if (this.f.contains(childAt) && childAt.getVisibility() == 0) {
                    z3 = true;
                }
            }
            z2 = z3;
        }
        this.y.a(z2, z);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i = (int) (this.H * 255.0f * this.x.e);
        if (i > 0 && !this.s) {
            float measuredWidth = (getMeasuredWidth() - an.M(10.0f)) - this.J;
            float measuredHeight = getMeasuredHeight() - an.M(9.0f);
            RectF rectF = P;
            rectF.set(this.I + an.M(10.0f), an.M(9.0f), measuredWidth, measuredHeight);
            int i2 = this.L;
            Paint paint = this.K;
            paint.setColor(i2);
            paint.setAlpha(i);
            canvas.drawRoundRect(rectF, an.M(19.0f), an.M(19.0f), paint);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.e && this.w != null && !this.s) {
            RectF rectF = P;
            rectF.set(this.I + an.M(1.0f), 0.0f, (getMeasuredWidth() - an.M(1.0f)) - this.J, getMeasuredHeight());
            Rect rect = an.Q;
            rectF.round(rect);
            this.w.setBounds(rect);
            this.w.draw(canvas);
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void e0(float f, int i) {
        rz rzVar;
        ns5 ns5Var;
        if (i == 99 || i == 100) {
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            rz[] rzVarArr = this.a;
            if (i2 < rzVarArr.length && (rzVar = rzVarArr[i2]) != null && i3 == 1 && ((bp0) rzVar.d).f) {
                bo1 bo1Var = this.c[i2];
                if (bo1Var != null) {
                    final ux1 ux1Var = (ux1) rzVar.c;
                    boolean z = rzVar.b;
                    byte b = bo1Var.a;
                    final rx1 rx1Var = bo1Var.b;
                    switch (b) {
                        case 27:
                            if (rx1Var.c1 == null && !z && (((ns5Var = rx1Var.e1) == null || !ns5Var.c0) && ps5.h.c())) {
                                an.i3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        ux1 ux1Var2 = ux1Var;
                                        rx1 rx1Var2 = rx1Var;
                                        switch (b2) {
                                            case 0:
                                                if (rx1Var2.getParentActivity() != null) {
                                                    float f2 = rx1Var2.w.f(2).d / an.p;
                                                    float width = ((ux1Var2.getWidth() / 2.0f) + (rx1Var2.q1.getWidth() - (ux1Var2.getX() + ux1Var2.getWidth()))) / an.p;
                                                    ns5 ns5Var2 = new ns5(rx1Var2.getParentActivity(), 3);
                                                    rx1Var2.c1 = ns5Var2;
                                                    ns5Var2.setPadding(an.M(7.33f), 0, an.M(7.33f), 0);
                                                    rx1Var2.c1.l(rx1Var2.P, null);
                                                    rx1Var2.c1.r(false);
                                                    rx1Var2.c1.v(qo6.M0(2131750129, null));
                                                    rx1Var2.c1.p(1.0f, (-width) + 7.33f);
                                                    rx1Var2.q1.addView(rx1Var2.c1, tzg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    ns5 ns5Var3 = rx1Var2.c1;
                                                    ns5Var3.u0 = new ro1(rx1Var2, (byte) 20);
                                                    ns5Var3.y();
                                                    ps5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (rx1Var2.getParentActivity() != null) {
                                                    float f3 = rx1Var2.w.f(2).d / an.p;
                                                    float width2 = ((ux1Var2.getWidth() / 2.0f) + (rx1Var2.q1.getWidth() - (ux1Var2.getX() + ux1Var2.getWidth()))) / an.p;
                                                    ns5 ns5Var4 = new ns5(rx1Var2.getParentActivity(), 3);
                                                    rx1Var2.e1 = ns5Var4;
                                                    ns5Var4.setPadding(an.M(7.33f), 0, an.M(7.33f), 0);
                                                    rx1Var2.e1.l(rx1Var2.P, null);
                                                    rx1Var2.e1.r(false);
                                                    rx1Var2.e1.w(qo6.M0(2131743873, null), true);
                                                    rx1Var2.e1.p(1.0f, (-width2) + 7.33f);
                                                    rx1Var2.q1.addView(rx1Var2.e1, tzg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    ns5 ns5Var5 = rx1Var2.e1;
                                                    ns5Var5.u0 = new ro1(rx1Var2, (byte) 29);
                                                    ns5Var5.y();
                                                    ps5.f.b();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                }, 400L);
                                break;
                            }
                            break;
                        default:
                            if (rx1Var.e1 == null && !z && ps5.f.c()) {
                                an.i3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        ux1 ux1Var2 = ux1Var;
                                        rx1 rx1Var2 = rx1Var;
                                        switch (b2) {
                                            case 0:
                                                if (rx1Var2.getParentActivity() != null) {
                                                    float f2 = rx1Var2.w.f(2).d / an.p;
                                                    float width = ((ux1Var2.getWidth() / 2.0f) + (rx1Var2.q1.getWidth() - (ux1Var2.getX() + ux1Var2.getWidth()))) / an.p;
                                                    ns5 ns5Var2 = new ns5(rx1Var2.getParentActivity(), 3);
                                                    rx1Var2.c1 = ns5Var2;
                                                    ns5Var2.setPadding(an.M(7.33f), 0, an.M(7.33f), 0);
                                                    rx1Var2.c1.l(rx1Var2.P, null);
                                                    rx1Var2.c1.r(false);
                                                    rx1Var2.c1.v(qo6.M0(2131750129, null));
                                                    rx1Var2.c1.p(1.0f, (-width) + 7.33f);
                                                    rx1Var2.q1.addView(rx1Var2.c1, tzg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    ns5 ns5Var3 = rx1Var2.c1;
                                                    ns5Var3.u0 = new ro1(rx1Var2, (byte) 20);
                                                    ns5Var3.y();
                                                    ps5.h.b();
                                                    return;
                                                }
                                                return;
                                            default:
                                                if (rx1Var2.getParentActivity() != null) {
                                                    float f3 = rx1Var2.w.f(2).d / an.p;
                                                    float width2 = ((ux1Var2.getWidth() / 2.0f) + (rx1Var2.q1.getWidth() - (ux1Var2.getX() + ux1Var2.getWidth()))) / an.p;
                                                    ns5 ns5Var4 = new ns5(rx1Var2.getParentActivity(), 3);
                                                    rx1Var2.e1 = ns5Var4;
                                                    ns5Var4.setPadding(an.M(7.33f), 0, an.M(7.33f), 0);
                                                    rx1Var2.e1.l(rx1Var2.P, null);
                                                    rx1Var2.e1.r(false);
                                                    rx1Var2.e1.w(qo6.M0(2131743873, null), true);
                                                    rx1Var2.e1.p(1.0f, (-width2) + 7.33f);
                                                    rx1Var2.q1.addView(rx1Var2.e1, tzg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    ns5 ns5Var5 = rx1Var2.e1;
                                                    ns5Var5.u0 = new ro1(rx1Var2, (byte) 29);
                                                    ns5Var5.y();
                                                    ps5.f.b();
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                }, 400L);
                                break;
                            }
                            break;
                    }
                }
                rzVar.b = true;
            }
        }
    }

    public FrameLayout getContainer() {
        return this.e;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        b(false);
        super.onMeasure(i, i2);
        a();
    }

    public void setAccentColor(int i) {
        this.L = i;
    }

    public void setCenterMenuVisible(boolean z) {
        float f;
        this.s = z;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.e.setAlpha(f);
        invalidate();
    }

    public void setOnButtonsTotalWidthChanged(xx1 xx1Var) {
        this.d = xx1Var;
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.H != f) {
            this.H = f;
            a();
            invalidate();
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        d(false);
    }

    @Override
    public final void updateColors() {
        rz[] rzVarArr;
        for (rz rzVar : this.a) {
            if (rzVar != null) {
                ((ux1) rzVar.c).updateColors();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
