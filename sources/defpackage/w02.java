package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class w02 extends FrameLayout implements sa4 {
    public static final int[] s = {2131232194, 2131232528, 2131231767, 2131232692, 2131231855, 2131232528, 2131232528};
    public final String[] a;
    public final rtb b;
    public final zl0 c;
    public final im0 d;
    public final n17[] e;
    public final v02[] f;
    public u51 h;
    public v51 n;
    public int r;

    public w02(Context context, rtb rtbVar, zl0 zl0Var, im0 im0Var) {
        super(context);
        this.a = new String[]{of6.M0(2131753938, null), of6.M0(2131754810, null), of6.M0(2131754837, null), of6.M0(2131754785, null), of6.M0(2131754799, null), of6.M0(2131754773, null), of6.M0(2131754774, null)};
        this.e = new n17[7];
        this.f = new v02[7];
        this.r = 83;
        this.d = im0Var;
        this.c = zl0Var;
        this.b = rtbVar;
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            n17[] n17VarArr = this.e;
            if (i2 < n17VarArr.length && n17VarArr[i2] != null) {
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
            n17[] n17VarArr = this.e;
            if (i2 < n17VarArr.length) {
                n17 n17Var = n17VarArr[i2];
                if (n17Var != null) {
                    ew1 ew1Var = (ew1) n17Var.b;
                    float f2 = ((cn0) n17Var.c).e;
                    float f3 = ((cn0) n17Var.d).e;
                    if (f2 > 0.0f) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    ew1Var.setVisibility(i);
                    ew1Var.setAlpha(f2);
                    ew1Var.setScaleX(ol.S1(0.7f, 1.0f, f2));
                    ew1Var.setScaleY(ol.S1(0.7f, 1.0f, f2));
                    if (i2 != 0) {
                        ew1Var.setTranslationY(((1.0f - f2) * ol.M(80.0f)) - f);
                    }
                    f += (ol.M((f3 * 10.0f) + 10.0f) + ol.M(44.0f)) * f2;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final v02 b(int i) {
        v02[] v02VarArr = this.f;
        if (v02VarArr[i] == 0) {
            ?? obj = new Object();
            obj.a = 0;
            obj.b = false;
            obj.c = true;
            v02VarArr[i] = obj;
        }
        return v02VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        boolean z2;
        b(i).a = i2;
        n17 n17Var = this.e[i];
        if (n17Var != null) {
            ((ew1) n17Var.b).a(i2, z);
            cn0 cn0Var = (cn0) n17Var.d;
            if (i2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            cn0Var.a(z2, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        n17 n17Var = this.e[1];
        if (n17Var != null) {
            ((ew1) n17Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        n17[] n17VarArr = this.e;
        n17 n17Var = n17VarArr[i];
        if (n17Var == null && !z) {
            return;
        }
        if (n17Var == null) {
            int i4 = i << 16;
            int i5 = i4 | 1;
            if (i == 0) {
                interpolator = j63.h;
                j = 300;
            } else {
                interpolator = ho.a;
                j = 280;
            }
            cn0 cn0Var = new cn0(i5, this, interpolator, j, false);
            int i6 = i4 | 2;
            if (i == 0) {
                interpolator2 = j63.h;
                j2 = 300;
            } else {
                interpolator2 = ho.a;
                j2 = 280;
            }
            cn0 cn0Var2 = new cn0(i6, this, interpolator2, j2, false);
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
            rtb rtbVar = this.b;
            ew1 ew1Var = new ew1(context, rtbVar);
            dw1 d = dw1.d(context, this.d, this.c, rtbVar, i8, i7);
            ew1Var.b = d;
            ew1Var.addView(d, sye.e(i2, i2, 80));
            d.setIconPadding(ol.M(2.0f));
            d5f.b(ew1Var, 0.13f, 2.0f);
            float f = i2 / 2.0f;
            ew1Var.setPivotX(ol.M(f));
            ew1Var.setPivotY(ol.M(f + 8.0f));
            ew1Var.setVisibility(8);
            ew1Var.setContentDescription(this.a[i]);
            ew1Var.setOnClickListener(new ib(this, i, (byte) 2));
            ew1Var.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view) {
                    in1 in1Var;
                    boolean z3;
                    String M0;
                    v51 v51Var = w02.this.n;
                    if (v51Var != null) {
                        bw1 bw1Var = ((fm1) v51Var).b;
                        byte b = i;
                        if (b == 2) {
                            in1Var = new in1(bw1Var, (byte) 0);
                            z3 = true;
                        } else if (b == 3) {
                            in1Var = new in1(bw1Var, (byte) 1);
                            z3 = false;
                        } else if (b == 4) {
                            in1Var = new in1(bw1Var, (byte) 2);
                            z3 = true;
                        }
                        Activity parentActivity = bw1Var.getParentActivity();
                        qo5 parentLayout = bw1Var.getParentLayout();
                        pu1 pu1Var = bw1Var.m1;
                        rtb resourceProvider = bw1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(ol.M(200.0f));
                        a8 a8Var = new a8(0, resourceProvider, parentActivity, true, true);
                        a8Var.setMinimumWidth(ol.M(200.0f));
                        if (!z3) {
                            M0 = of6.M0(2131746086, null);
                        } else if (z3) {
                            M0 = of6.M0(2131746088, null);
                        } else {
                            M0 = of6.M0(2131746087, null);
                        }
                        a8Var.j(M0, 2131232364, null);
                        a8Var.setOnClickListener(new bn3(in1Var, (byte) 6));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(2131755192);
                        m8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), Integer.MIN_VALUE));
                        m8Var.setInputMethodMode(2);
                        m8Var.setSoftInputMode(0);
                        m8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        yoc.b(view, pu1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + ol.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (ol.P1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        m8Var.showAtLocation(pu1Var, 51, (int) width, (int) measuredHeight);
                        bw1Var.i9 = m8Var;
                        bw1Var.x6(bw1Var.y1, false);
                        bw1Var.i9.setOnDismissListener(new x6(bw1Var, (byte) 2));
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
                dw1 dw1Var = ew1Var.b;
                dw1Var.h = -1.0f;
                dw1Var.a();
            }
            boolean z3 = true;
            if (i == 1) {
                ew1Var.d = true;
                b03 b03Var = ew1Var.c;
                if (b03Var != null) {
                    b03Var.setReverse(true);
                }
            }
            addView(ew1Var, sye.e(i2, i2 + 8, this.r));
            n17VarArr[i] = new n17(ew1Var, cn0Var, cn0Var2, false, (byte) 18);
            v02 v02Var = this.f[i];
            if (v02Var != null) {
                ew1Var.a(v02Var.a, false);
                cn0Var.a(false, false);
                if (v02Var.a <= 0) {
                    z3 = false;
                }
                cn0Var2.a(z3, false);
                ew1Var.c(v02Var.b, false);
                ew1Var.b(v02Var.c, false);
            }
            a();
        }
        ((cn0) n17VarArr[i].c).a(z, z2);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(u51 u51Var) {
        this.h = u51Var;
    }

    public void setOnLongClickListener(v51 v51Var) {
        this.n = v51Var;
    }

    @Override
    public final void G(float f, int i) {
    }
}
