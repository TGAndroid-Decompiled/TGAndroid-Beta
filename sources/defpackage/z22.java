package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class z22 extends FrameLayout implements fg4 {
    public static final int[] s = {2131232201, 2131232539, 2131231773, 2131232703, 2131231861, 2131232539, 2131232539};
    public final String[] a;
    public final z6c b;
    public final ao0 c;
    public final jo0 d;
    public final ma7[] e;
    public final y22[] f;
    public x71 h;
    public y71 n;
    public int r;

    public z22(Context context, z6c z6cVar, ao0 ao0Var, jo0 jo0Var) {
        super(context);
        this.a = new String[]{uo6.M0(2131753906, null), uo6.M0(2131754810, null), uo6.M0(2131754837, null), uo6.M0(2131754785, null), uo6.M0(2131754799, null), uo6.M0(2131754773, null), uo6.M0(2131754774, null)};
        this.e = new ma7[7];
        this.f = new y22[7];
        this.r = 83;
        this.d = jo0Var;
        this.c = ao0Var;
        this.b = z6cVar;
    }

    public final void a() {
        int i;
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            ma7[] ma7VarArr = this.e;
            if (i2 < ma7VarArr.length) {
                ma7 ma7Var = ma7VarArr[i2];
                if (ma7Var != null) {
                    ay1 ay1Var = (ay1) ma7Var.b;
                    float f2 = ((ep0) ma7Var.c).e;
                    float f3 = ((ep0) ma7Var.d).e;
                    if (f2 > 0.0f) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    ay1Var.setVisibility(i);
                    ay1Var.setAlpha(f2);
                    ay1Var.setScaleX(cn.V1(0.7f, 1.0f, f2));
                    ay1Var.setScaleY(cn.V1(0.7f, 1.0f, f2));
                    if (i2 != 0) {
                        ay1Var.setTranslationY(((1.0f - f2) * cn.M(80.0f)) - f);
                    }
                    f += (cn.M((f3 * 10.0f) + 10.0f) + cn.M(44.0f)) * f2;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final y22 b(int i) {
        y22[] y22VarArr = this.f;
        if (y22VarArr[i] == 0) {
            ?? obj = new Object();
            obj.a = 0;
            obj.b = false;
            obj.c = true;
            y22VarArr[i] = obj;
        }
        return y22VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        boolean z2;
        b(i).a = i2;
        ma7 ma7Var = this.e[i];
        if (ma7Var != null) {
            ((ay1) ma7Var.b).a(i2, z);
            ep0 ep0Var = (ep0) ma7Var.d;
            if (i2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ep0Var.a(z2, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        ma7 ma7Var = this.e[1];
        if (ma7Var != null) {
            ((ay1) ma7Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        ma7[] ma7VarArr = this.e;
        ma7 ma7Var = ma7VarArr[i];
        if (ma7Var == null && !z) {
            return;
        }
        if (ma7Var == null) {
            int i4 = i << 16;
            int i5 = i4 | 1;
            if (i == 0) {
                interpolator = k93.h;
                j = 300;
            } else {
                interpolator = wp.a;
                j = 280;
            }
            ep0 ep0Var = new ep0(i5, this, interpolator, j, false);
            int i6 = i4 | 2;
            if (i == 0) {
                interpolator2 = k93.h;
                j2 = 300;
            } else {
                interpolator2 = wp.a;
                j2 = 280;
            }
            ep0 ep0Var2 = new ep0(i6, this, interpolator2, j2, false);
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
            z6c z6cVar = this.b;
            ay1 ay1Var = new ay1(context, z6cVar);
            zx1 d = zx1.d(context, this.d, this.c, z6cVar, i8, i7);
            ay1Var.b = d;
            ay1Var.addView(d, eff.e(i2, i2, 80));
            d.setIconPadding(cn.M(2.0f));
            slf.b(ay1Var, 0.13f, 2.0f);
            float f = i2 / 2.0f;
            ay1Var.setPivotX(cn.M(f));
            ay1Var.setPivotY(cn.M(f + 8.0f));
            ay1Var.setVisibility(8);
            ay1Var.setContentDescription(this.a[i]);
            ay1Var.setOnClickListener(new lb(this, i, (byte) 2));
            ay1Var.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view) {
                    vo1 vo1Var;
                    boolean z3;
                    String M0;
                    y71 y71Var = z22.this.n;
                    if (y71Var != null) {
                        wx1 wx1Var = ((fo1) y71Var).b;
                        byte b = i;
                        if (b == 2) {
                            vo1Var = new vo1(wx1Var, (byte) 2);
                            z3 = true;
                        } else if (b == 3) {
                            vo1Var = new vo1(wx1Var, (byte) 3);
                            z3 = false;
                        } else if (b == 4) {
                            vo1Var = new vo1(wx1Var, (byte) 4);
                            z3 = true;
                        } else {
                            return false;
                        }
                        Activity parentActivity = wx1Var.getParentActivity();
                        dx5 parentLayout = wx1Var.getParentLayout();
                        jw1 jw1Var = wx1Var.q1;
                        z6c resourceProvider = wx1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(cn.M(200.0f));
                        c8 c8Var = new c8(0, resourceProvider, parentActivity, true, true);
                        c8Var.setMinimumWidth(cn.M(200.0f));
                        if (!z3) {
                            M0 = uo6.M0(2131745936, null);
                        } else if (z3) {
                            M0 = uo6.M0(2131745938, null);
                        } else {
                            M0 = uo6.M0(2131745937, null);
                        }
                        c8Var.k(M0, 2131232371, null);
                        c8Var.setOnClickListener(new or3(vo1Var, (byte) 8));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE));
                        o8Var.setInputMethodMode(2);
                        o8Var.setSoftInputMode(0);
                        o8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        r4d.b(view, jw1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + cn.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (cn.S1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        o8Var.showAtLocation(jw1Var, 51, (int) width, (int) measuredHeight);
                        wx1Var.o9 = o8Var;
                        wx1Var.D6(wx1Var.C1, false);
                        wx1Var.o9.setOnDismissListener(new z6(wx1Var, (byte) 2));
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
                zx1 zx1Var = ay1Var.b;
                zx1Var.h = -1.0f;
                zx1Var.a();
            }
            boolean z3 = true;
            if (i == 1) {
                ay1Var.d = true;
                a33 a33Var = ay1Var.c;
                if (a33Var != null) {
                    a33Var.setReverse(true);
                }
            }
            addView(ay1Var, eff.e(i2, i2 + 8, this.r));
            ma7VarArr[i] = new ma7(ay1Var, ep0Var, ep0Var2, false, (byte) 21);
            y22 y22Var = this.f[i];
            if (y22Var != null) {
                ay1Var.a(y22Var.a, false);
                ep0Var.a(false, false);
                if (y22Var.a <= 0) {
                    z3 = false;
                }
                ep0Var2.a(z3, false);
                ay1Var.c(y22Var.b, false);
                ay1Var.b(y22Var.c, false);
            }
            a();
        }
        ((ep0) ma7VarArr[i].c).a(z, z2);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(x71 x71Var) {
        this.h = x71Var;
    }

    public void setOnLongClickListener(y71 y71Var) {
        this.n = y71Var;
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            ma7[] ma7VarArr = this.e;
            if (i2 < ma7VarArr.length && ma7VarArr[i2] != null) {
                if (i3 == 1 || i3 == 2) {
                    a();
                }
            }
        }
    }

    @Override
    public final void u0(float f, int i) {
    }
}
