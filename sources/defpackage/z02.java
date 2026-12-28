package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class z02 extends FrameLayout implements kc4 {
    public static final int[] s = {2131232201, 2131232539, 2131231773, 2131232703, 2131231861, 2131232539, 2131232539};
    public final String[] a;
    public final wie b;
    public final bn0 c;
    public final kn0 d;
    public final w37[] e;
    public final y02[] f;
    public p61 h;
    public q61 n;
    public int r;

    public z02(Context context, wie wieVar, bn0 bn0Var, kn0 kn0Var) {
        super(context);
        this.a = new String[]{ki6.M0(2131753906, null), ki6.M0(2131754810, null), ki6.M0(2131754837, null), ki6.M0(2131754785, null), ki6.M0(2131754799, null), ki6.M0(2131754773, null), ki6.M0(2131754774, null)};
        this.e = new w37[7];
        this.f = new y02[7];
        this.r = 83;
        this.d = kn0Var;
        this.c = bn0Var;
        this.b = wieVar;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            w37[] w37VarArr = this.e;
            if (i2 < w37VarArr.length && w37VarArr[i2] != null) {
                if (i3 == 1 || i3 == 2) {
                    a();
                }
            }
        }
    }

    public final void a() {
        int i;
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            w37[] w37VarArr = this.e;
            if (i2 < w37VarArr.length) {
                w37 w37Var = w37VarArr[i2];
                if (w37Var != null) {
                    cw1 cw1Var = (cw1) w37Var.b;
                    float f2 = ((fo0) w37Var.c).e;
                    float f3 = ((fo0) w37Var.d).e;
                    if (f2 > 0.0f) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    cw1Var.setVisibility(i);
                    cw1Var.setAlpha(f2);
                    cw1Var.setScaleX(nm.V1(0.7f, 1.0f, f2));
                    cw1Var.setScaleY(nm.V1(0.7f, 1.0f, f2));
                    if (i2 != 0) {
                        cw1Var.setTranslationY(((1.0f - f2) * nm.M(80.0f)) - f);
                    }
                    f += (nm.M((f3 * 10.0f) + 10.0f) + nm.M(44.0f)) * f2;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final y02 b(int i) {
        y02[] y02VarArr = this.f;
        if (y02VarArr[i] == 0) {
            ?? obj = new Object();
            obj.a = 0;
            obj.b = false;
            obj.c = true;
            y02VarArr[i] = obj;
        }
        return y02VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        boolean z2;
        b(i).a = i2;
        w37 w37Var = this.e[i];
        if (w37Var != null) {
            ((cw1) w37Var.b).a(i2, z);
            fo0 fo0Var = (fo0) w37Var.d;
            if (i2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            fo0Var.a(z2, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        w37 w37Var = this.e[1];
        if (w37Var != null) {
            ((cw1) w37Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        w37[] w37VarArr = this.e;
        w37 w37Var = w37VarArr[i];
        if (w37Var == null && !z) {
            return;
        }
        if (w37Var == null) {
            int i4 = i << 16;
            int i5 = i4 | 1;
            if (i == 0) {
                interpolator = h63.h;
                j = 300;
            } else {
                interpolator = hp.a;
                j = 280;
            }
            fo0 fo0Var = new fo0(i5, this, interpolator, j, false);
            int i6 = i4 | 2;
            if (i == 0) {
                interpolator2 = h63.h;
                j2 = 300;
            } else {
                interpolator2 = hp.a;
                j2 = 280;
            }
            fo0 fo0Var2 = new fo0(i6, this, interpolator2, j2, false);
            if (i == 0) {
                i2 = 50;
                i3 = 32;
            } else {
                i2 = 56;
                i3 = 48;
            }
            int i7 = i3;
            Context context = getContext();
            int i8 = s[i];
            wie wieVar = this.b;
            cw1 cw1Var = new cw1(context, wieVar);
            bw1 d = bw1.d(context, this.d, this.c, wieVar, i8, i7);
            cw1Var.b = d;
            cw1Var.addView(d, nqh.e(i2, i2, 80));
            d.setIconPadding(nm.M(2.0f));
            cxh.b(cw1Var, 0.13f, 2.0f);
            float f = i2 / 2.0f;
            cw1Var.setPivotX(nm.M(f));
            cw1Var.setPivotY(nm.M(f + 8.0f));
            cw1Var.setVisibility(8);
            cw1Var.setContentDescription(this.a[i]);
            cw1Var.setOnClickListener(new jb(this, i, (byte) 2));
            cw1Var.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view) {
                    gn1 gn1Var;
                    boolean z3;
                    String M0;
                    q61 q61Var = z02.this.n;
                    if (q61Var != null) {
                        yv1 yv1Var = ((qm1) q61Var).b;
                        byte b = i;
                        if (b == 2) {
                            gn1Var = new gn1(yv1Var, (byte) 2);
                            z3 = true;
                        } else if (b == 3) {
                            gn1Var = new gn1(yv1Var, (byte) 3);
                            z3 = false;
                        } else if (b == 4) {
                            gn1Var = new gn1(yv1Var, (byte) 4);
                            z3 = true;
                        } else {
                            return false;
                        }
                        Activity parentActivity = yv1Var.getParentActivity();
                        jr5 parentLayout = yv1Var.getParentLayout();
                        pu1 pu1Var = yv1Var.q1;
                        wie resourceProvider = yv1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(nm.M(200.0f));
                        a8 a8Var = new a8(0, resourceProvider, parentActivity, true, true);
                        a8Var.setMinimumWidth(nm.M(200.0f));
                        if (!z3) {
                            M0 = ki6.M0(2131745936, null);
                        } else if (z3) {
                            M0 = ki6.M0(2131745938, null);
                        } else {
                            M0 = ki6.M0(2131745937, null);
                        }
                        a8Var.k(M0, 2131232371, null);
                        a8Var.setOnClickListener(new jo3(gn1Var, (byte) 8));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(2131755192);
                        m8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE));
                        m8Var.setInputMethodMode(2);
                        m8Var.setSoftInputMode(0);
                        m8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        wff.b(view, pu1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + nm.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (nm.S1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        m8Var.showAtLocation(pu1Var, 51, (int) width, (int) measuredHeight);
                        yv1Var.p9 = m8Var;
                        yv1Var.E6(yv1Var.C1, false);
                        yv1Var.p9.setOnDismissListener(new y6(yv1Var, (byte) 2));
                        try {
                            view.performHapticFeedback(0, 2);
                        } catch (Exception unused) {
                        }
                        return true;
                    }
                    return false;
                }
            });
            if (i == 6) {
                bw1 bw1Var = cw1Var.b;
                bw1Var.h = -1.0f;
                bw1Var.a();
            }
            boolean z3 = true;
            if (i == 1) {
                cw1Var.d = true;
                zz2 zz2Var = cw1Var.c;
                if (zz2Var != null) {
                    zz2Var.setReverse(true);
                }
            }
            addView(cw1Var, nqh.e(i2, i2 + 8, this.r));
            w37VarArr[i] = new w37(cw1Var, fo0Var, fo0Var2, false, (byte) 23);
            y02 y02Var = this.f[i];
            if (y02Var != null) {
                cw1Var.a(y02Var.a, false);
                fo0Var.a(false, false);
                if (y02Var.a <= 0) {
                    z3 = false;
                }
                fo0Var2.a(z3, false);
                cw1Var.c(y02Var.b, false);
                cw1Var.b(y02Var.c, false);
            }
            a();
        }
        ((fo0) w37VarArr[i].c).a(z, z2);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(p61 p61Var) {
        this.h = p61Var;
    }

    public void setOnLongClickListener(q61 q61Var) {
        this.n = q61Var;
    }

    @Override
    public final void a0(float f, int i) {
    }
}
