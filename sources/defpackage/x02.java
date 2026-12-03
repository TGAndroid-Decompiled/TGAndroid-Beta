package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class x02 extends FrameLayout implements ta4 {
    public static final int[] s = {2131232194, 2131232528, 2131231767, 2131232692, 2131231855, 2131232528, 2131232528};
    public final String[] a;
    public final stb b;
    public final am0 c;
    public final jm0 d;
    public final p17[] e;
    public final w02[] f;
    public v51 h;
    public w51 n;
    public int r;

    public x02(Context context, stb stbVar, am0 am0Var, jm0 jm0Var) {
        super(context);
        this.a = new String[]{qf6.M0(2131753938, null), qf6.M0(2131754810, null), qf6.M0(2131754837, null), qf6.M0(2131754785, null), qf6.M0(2131754799, null), qf6.M0(2131754773, null), qf6.M0(2131754774, null)};
        this.e = new p17[7];
        this.f = new w02[7];
        this.r = 83;
        this.d = jm0Var;
        this.c = am0Var;
        this.b = stbVar;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            p17[] p17VarArr = this.e;
            if (i2 < p17VarArr.length && p17VarArr[i2] != null) {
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
            p17[] p17VarArr = this.e;
            if (i2 < p17VarArr.length) {
                p17 p17Var = p17VarArr[i2];
                if (p17Var != null) {
                    fw1 fw1Var = (fw1) p17Var.b;
                    float f2 = ((dn0) p17Var.c).e;
                    float f3 = ((dn0) p17Var.d).e;
                    if (f2 > 0.0f) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    fw1Var.setVisibility(i);
                    fw1Var.setAlpha(f2);
                    fw1Var.setScaleX(pl.T1(0.7f, 1.0f, f2));
                    fw1Var.setScaleY(pl.T1(0.7f, 1.0f, f2));
                    if (i2 != 0) {
                        fw1Var.setTranslationY(((1.0f - f2) * pl.M(80.0f)) - f);
                    }
                    f += (pl.M((f3 * 10.0f) + 10.0f) + pl.M(44.0f)) * f2;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final w02 b(int i) {
        w02[] w02VarArr = this.f;
        if (w02VarArr[i] == 0) {
            ?? obj = new Object();
            obj.a = 0;
            obj.b = false;
            obj.c = true;
            w02VarArr[i] = obj;
        }
        return w02VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        boolean z2;
        b(i).a = i2;
        p17 p17Var = this.e[i];
        if (p17Var != null) {
            ((fw1) p17Var.b).a(i2, z);
            dn0 dn0Var = (dn0) p17Var.d;
            if (i2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            dn0Var.a(z2, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        p17 p17Var = this.e[1];
        if (p17Var != null) {
            ((fw1) p17Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        p17[] p17VarArr = this.e;
        p17 p17Var = p17VarArr[i];
        if (p17Var == null && !z) {
            return;
        }
        if (p17Var == null) {
            int i4 = i << 16;
            int i5 = i4 | 1;
            if (i == 0) {
                interpolator = k63.h;
                j = 300;
            } else {
                interpolator = io.a;
                j = 280;
            }
            dn0 dn0Var = new dn0(i5, this, interpolator, j, false);
            int i6 = i4 | 2;
            if (i == 0) {
                interpolator2 = k63.h;
                j2 = 300;
            } else {
                interpolator2 = io.a;
                j2 = 280;
            }
            dn0 dn0Var2 = new dn0(i6, this, interpolator2, j2, false);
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
            stb stbVar = this.b;
            fw1 fw1Var = new fw1(context, stbVar);
            ew1 d = ew1.d(context, this.d, this.c, stbVar, i8, i7);
            fw1Var.b = d;
            fw1Var.addView(d, sye.e(i2, i2, 80));
            d.setIconPadding(pl.M(2.0f));
            d5f.b(fw1Var, 0.13f, 2.0f);
            float f = i2 / 2.0f;
            fw1Var.setPivotX(pl.M(f));
            fw1Var.setPivotY(pl.M(f + 8.0f));
            fw1Var.setVisibility(8);
            fw1Var.setContentDescription(this.a[i]);
            fw1Var.setOnClickListener(new ib(this, i, (byte) 2));
            fw1Var.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view) {
                    jn1 jn1Var;
                    boolean z3;
                    String M0;
                    w51 w51Var = x02.this.n;
                    if (w51Var != null) {
                        cw1 cw1Var = ((gm1) w51Var).b;
                        byte b = i;
                        if (b == 2) {
                            jn1Var = new jn1(cw1Var, (byte) 0);
                            z3 = true;
                        } else if (b == 3) {
                            jn1Var = new jn1(cw1Var, (byte) 1);
                            z3 = false;
                        } else if (b == 4) {
                            jn1Var = new jn1(cw1Var, (byte) 2);
                            z3 = true;
                        }
                        Activity parentActivity = cw1Var.getParentActivity();
                        so5 parentLayout = cw1Var.getParentLayout();
                        qu1 qu1Var = cw1Var.m1;
                        stb resourceProvider = cw1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(pl.M(200.0f));
                        a8 a8Var = new a8(0, resourceProvider, parentActivity, true, true);
                        a8Var.setMinimumWidth(pl.M(200.0f));
                        if (!z3) {
                            M0 = qf6.M0(2131746086, null);
                        } else if (z3) {
                            M0 = qf6.M0(2131746088, null);
                        } else {
                            M0 = qf6.M0(2131746087, null);
                        }
                        a8Var.j(M0, 2131232364, null);
                        a8Var.setOnClickListener(new cn3(jn1Var, (byte) 6));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(2131755192);
                        m8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE));
                        m8Var.setInputMethodMode(2);
                        m8Var.setSoftInputMode(0);
                        m8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        zoc.b(view, qu1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + pl.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (pl.Q1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        m8Var.showAtLocation(qu1Var, 51, (int) width, (int) measuredHeight);
                        cw1Var.i9 = m8Var;
                        cw1Var.x6(cw1Var.y1, false);
                        cw1Var.i9.setOnDismissListener(new x6(cw1Var, (byte) 2));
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
                ew1 ew1Var = fw1Var.b;
                ew1Var.h = -1.0f;
                ew1Var.a();
            }
            boolean z3 = true;
            if (i == 1) {
                fw1Var.d = true;
                c03 c03Var = fw1Var.c;
                if (c03Var != null) {
                    c03Var.setReverse(true);
                }
            }
            addView(fw1Var, sye.e(i2, i2 + 8, this.r));
            p17VarArr[i] = new p17(fw1Var, dn0Var, dn0Var2, false, (byte) 18);
            w02 w02Var = this.f[i];
            if (w02Var != null) {
                fw1Var.a(w02Var.a, false);
                dn0Var.a(false, false);
                if (w02Var.a <= 0) {
                    z3 = false;
                }
                dn0Var2.a(z3, false);
                fw1Var.c(w02Var.b, false);
                fw1Var.b(w02Var.c, false);
            }
            a();
        }
        ((dn0) p17VarArr[i].c).a(z, z2);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(v51 v51Var) {
        this.h = v51Var;
    }

    public void setOnLongClickListener(w51 w51Var) {
        this.n = w51Var;
    }

    @Override
    public final void G(float f, int i) {
    }
}
