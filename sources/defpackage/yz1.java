package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class yz1 extends FrameLayout implements b94 {
    public static final int[] s = {2131232194, 2131232527, 2131231767, 2131232691, 2131231855, 2131232527, 2131232527};
    public final String[] a;
    public final kqb b;
    public final cl0 c;
    public final ll0 d;
    public final vy6[] e;
    public final xz1[] f;
    public x41 h;
    public y41 n;
    public int r;

    public yz1(Context context, kqb kqbVar, cl0 cl0Var, ll0 ll0Var) {
        super(context);
        this.a = new String[]{sc6.M0(2131753938, null), sc6.M0(2131754810, null), sc6.M0(2131754837, null), sc6.M0(2131754785, null), sc6.M0(2131754799, null), sc6.M0(2131754773, null), sc6.M0(2131754774, null)};
        this.e = new vy6[7];
        this.f = new xz1[7];
        this.r = 83;
        this.d = ll0Var;
        this.c = cl0Var;
        this.b = kqbVar;
    }

    public final void a() {
        int i;
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            vy6[] vy6VarArr = this.e;
            if (i2 < vy6VarArr.length) {
                vy6 vy6Var = vy6VarArr[i2];
                if (vy6Var != null) {
                    fv1 fv1Var = (fv1) vy6Var.b;
                    float f2 = ((fm0) vy6Var.c).e;
                    float f3 = ((fm0) vy6Var.d).e;
                    if (f2 > 0.0f) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    fv1Var.setVisibility(i);
                    fv1Var.setAlpha(f2);
                    fv1Var.setScaleX(gl.S1(0.7f, 1.0f, f2));
                    fv1Var.setScaleY(gl.S1(0.7f, 1.0f, f2));
                    if (i2 != 0) {
                        fv1Var.setTranslationY(((1.0f - f2) * gl.M(80.0f)) - f);
                    }
                    f += (gl.M((f3 * 10.0f) + 10.0f) + gl.M(44.0f)) * f2;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final xz1 b(int i) {
        xz1[] xz1VarArr = this.f;
        if (xz1VarArr[i] == 0) {
            ?? obj = new Object();
            obj.a = 0;
            obj.b = false;
            obj.c = true;
            xz1VarArr[i] = obj;
        }
        return xz1VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        boolean z2;
        b(i).a = i2;
        vy6 vy6Var = this.e[i];
        if (vy6Var != null) {
            ((fv1) vy6Var.b).a(i2, z);
            fm0 fm0Var = (fm0) vy6Var.d;
            if (i2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            fm0Var.a(z2, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        vy6 vy6Var = this.e[1];
        if (vy6Var != null) {
            ((fv1) vy6Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        vy6[] vy6VarArr = this.e;
        vy6 vy6Var = vy6VarArr[i];
        if (vy6Var == null && !z) {
            return;
        }
        if (vy6Var == null) {
            int i4 = i << 16;
            int i5 = i4 | 1;
            if (i == 0) {
                interpolator = t43.h;
                j = 300;
            } else {
                interpolator = tn.a;
                j = 280;
            }
            fm0 fm0Var = new fm0(i5, this, interpolator, j, false);
            int i6 = i4 | 2;
            if (i == 0) {
                interpolator2 = t43.h;
                j2 = 300;
            } else {
                interpolator2 = tn.a;
                j2 = 280;
            }
            fm0 fm0Var2 = new fm0(i6, this, interpolator2, j2, false);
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
            kqb kqbVar = this.b;
            fv1 fv1Var = new fv1(context, kqbVar);
            ev1 d = ev1.d(context, this.d, this.c, kqbVar, i8, i7);
            fv1Var.b = d;
            fv1Var.addView(d, que.e(i2, i2, 80));
            d.setIconPadding(gl.M(2.0f));
            g1f.b(fv1Var, 0.13f, 2.0f);
            float f = i2 / 2.0f;
            fv1Var.setPivotX(gl.M(f));
            fv1Var.setPivotY(gl.M(f + 8.0f));
            fv1Var.setVisibility(8);
            fv1Var.setContentDescription(this.a[i]);
            fv1Var.setOnClickListener(new hb(this, i, (byte) 2));
            fv1Var.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view) {
                    jm1 jm1Var;
                    boolean z3;
                    String M0;
                    y41 y41Var = yz1.this.n;
                    if (y41Var != null) {
                        cv1 cv1Var = ((gl1) y41Var).b;
                        byte b = i;
                        if (b == 2) {
                            jm1Var = new jm1(cv1Var, (byte) 0);
                            z3 = true;
                        } else if (b == 3) {
                            jm1Var = new jm1(cv1Var, (byte) 1);
                            z3 = false;
                        } else if (b == 4) {
                            jm1Var = new jm1(cv1Var, (byte) 2);
                            z3 = true;
                        }
                        Activity parentActivity = cv1Var.getParentActivity();
                        vl5 parentLayout = cv1Var.getParentLayout();
                        qt1 qt1Var = cv1Var.m1;
                        kqb resourceProvider = cv1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(gl.M(200.0f));
                        a8 a8Var = new a8(0, resourceProvider, parentActivity, true, true);
                        a8Var.setMinimumWidth(gl.M(200.0f));
                        if (!z3) {
                            M0 = sc6.M0(2131746091, null);
                        } else if (z3) {
                            M0 = sc6.M0(2131746093, null);
                        } else {
                            M0 = sc6.M0(2131746092, null);
                        }
                        a8Var.j(M0, 2131232364, null);
                        a8Var.setOnClickListener(new ol3(jm1Var, (byte) 6));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(2131755192);
                        m8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE));
                        m8Var.setInputMethodMode(2);
                        m8Var.setSoftInputMode(0);
                        m8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        plc.b(view, qt1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + gl.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (gl.P1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        m8Var.showAtLocation(qt1Var, 51, (int) width, (int) measuredHeight);
                        cv1Var.h9 = m8Var;
                        cv1Var.w6(cv1Var.y1, false);
                        cv1Var.h9.setOnDismissListener(new x6(cv1Var, (byte) 2));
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
                ev1 ev1Var = fv1Var.b;
                ev1Var.h = -1.0f;
                ev1Var.a();
            }
            boolean z3 = true;
            if (i == 1) {
                fv1Var.d = true;
                ny2 ny2Var = fv1Var.c;
                if (ny2Var != null) {
                    ny2Var.setReverse(true);
                }
            }
            addView(fv1Var, que.e(i2, i2 + 8, this.r));
            vy6VarArr[i] = new vy6(fv1Var, fm0Var, fm0Var2, false, (byte) 18);
            xz1 xz1Var = this.f[i];
            if (xz1Var != null) {
                fv1Var.a(xz1Var.a, false);
                fm0Var.a(false, false);
                if (xz1Var.a <= 0) {
                    z3 = false;
                }
                fm0Var2.a(z3, false);
                fv1Var.c(xz1Var.b, false);
                fv1Var.b(xz1Var.c, false);
            }
            a();
        }
        ((fm0) vy6VarArr[i].c).a(z, z2);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(x41 x41Var) {
        this.h = x41Var;
    }

    public void setOnLongClickListener(y41 y41Var) {
        this.n = y41Var;
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            vy6[] vy6VarArr = this.e;
            if (i2 < vy6VarArr.length && vy6VarArr[i2] != null) {
                if (i3 == 1 || i3 == 2) {
                    a();
                }
            }
        }
    }

    @Override
    public final void v0(float f, int i) {
    }
}
