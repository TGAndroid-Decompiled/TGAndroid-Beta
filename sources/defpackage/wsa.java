package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class wsa extends FrameLayout {
    public int E;
    public final Paint F;
    public final Paint G;
    public final Paint H;
    public boolean I;
    public boolean J;
    public boolean K;
    public float L;
    public boolean M;
    public long N;
    public Runnable O;
    public fkc P;
    public boolean Q;
    public long R;
    public float S;
    public float T;
    public float U;
    public float V;
    public boolean W;
    public float a;
    public final co a0;
    public up8 b;
    public final RectF b0;
    public final mc9 c;
    public final RectF c0;
    public x67 d;
    public final RectF d0;
    public s7 e;
    public final RectF e0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final RectF f0;
    public final float[] g0;
    public hm0 h;
    private final Path h0;
    public final ArrayList i0;
    public float j0;
    public float k0;
    public float l0;
    public int m0;
    public x67 n;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    public final RectF q0;
    public final WeakHashMap r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public wsa(Context context) {
        super(context);
        this.a = 1.0f;
        this.c = new mc9(this, (byte) 10);
        this.r = new WeakHashMap();
        this.F = new Paint(1);
        this.G = new Paint(1);
        Paint paint = new Paint();
        this.H = paint;
        this.a0 = new co((int[]) null);
        this.b0 = new RectF();
        this.c0 = new RectF();
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new float[8];
        this.h0 = new Path();
        this.i0 = new ArrayList();
        this.o0 = new int[2];
        this.p0 = new float[2];
        this.q0 = new RectF();
        setWillNotDraw(false);
        setClipChildren(false);
        setVisibility(8);
        paint.setColor(-16777216);
    }

    public static void g(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f5 >= 1.0f) {
            canvas.save();
        } else {
            canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
        }
    }

    private float getAnimatorDurationScale() {
        if (Build.VERSION.SDK_INT >= 33) {
            return ValueAnimator.getDurationScale();
        }
        try {
            return Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
            return 1.0f;
        }
    }

    private int getRawContentBottom() {
        this.d.getClass();
        return this.d.getMenuExtraBelow() + ((int) this.b0.bottom);
    }

    private int getRawContentTop() {
        int i = (int) this.b0.top;
        return Math.max(Math.min(i, 0), i - this.d.getMenuRise());
    }

    public static float h(float f, float f2, float f3) {
        float l = Utilities.l((f3 - f) / (f2 - f));
        return wub.B(l, 2.0f, 3.0f, l * l);
    }

    public static double i(double d, double d2, double d3) {
        if (d <= 0.0d) {
            return 0.0d;
        }
        double d4 = 6.283185307179586d / d3;
        double d5 = 1.0d - (d2 * d2);
        double sqrt = Math.sqrt(d5) * d4;
        double d6 = sqrt * d;
        return 1.0d - (((Math.sin(d6) * (d2 / Math.sqrt(d5))) + Math.cos(d6)) * Math.exp(((-d2) * d4) * d));
    }

    private void setAnimating(boolean z) {
        if (this.W == z) {
            return;
        }
        this.W = z;
        co coVar = this.a0;
        if (z) {
            coVar.d();
        } else {
            coVar.e();
        }
    }

    public final void a(boolean z) {
        if (!this.I) {
            if (!this.W) {
                return;
            }
        } else {
            this.I = false;
            if (z && isAttachedToWindow() && isLaidOut()) {
                j();
                return;
            }
        }
        c();
    }

    public final void b() {
        boolean z;
        x67 x67Var = this.d;
        if (x67Var == null) {
            return;
        }
        s7 s7Var = this.e;
        RectF rectF = this.b0;
        boolean c = x67Var.c(s7Var, rectF);
        this.J = c;
        if (c && this.d.j(this.e)) {
            z = true;
        } else {
            z = false;
        }
        this.K = z;
        View menuHostView = this.d.getMenuHostView();
        RectF rectF2 = this.q0;
        boolean c2 = pqc.c(menuHostView, this, rectF2);
        float[] fArr = this.p0;
        if (c2) {
            fArr[0] = rectF2.left;
            fArr[1] = rectF2.top;
        } else {
            fArr[1] = 0.0f;
            fArr[0] = 0.0f;
        }
        rectF.offset(fArr[0], fArr[1]);
    }

    public final void c() {
        ArrayList arrayList;
        hm0 hm0Var = this.h;
        if (hm0Var != null) {
            hm0Var.a.setEmpty();
        }
        setAnimating(false);
        this.I = false;
        this.x = false;
        this.V = 0.0f;
        this.U = 0.0f;
        this.T = 0.0f;
        clearFocus();
        setVisibility(8);
        int i = 0;
        while (true) {
            arrayList = this.i0;
            if (i >= arrayList.size()) {
                break;
            }
            vsa vsaVar = (vsa) arrayList.get(i);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = vsaVar.a;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(vsaVar.b);
            Drawable drawable = vsaVar.c;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundDrawable(drawable);
            if (drawable != null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(vsaVar.d);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setPadding(vsaVar.e, vsaVar.f, vsaVar.g, vsaVar.h);
            i++;
        }
        arrayList.clear();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null && actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack() != null) {
            this.f.getSwipeBack().setForegroundOnGlass(false);
        }
        s7 s7Var = this.e;
        x67 x67Var = this.d;
        this.e = null;
        this.d = null;
        if (x67Var != null) {
            x67Var.b(null, null);
        }
        if (s7Var != null) {
            s7Var.getIconView().setAlpha(1.0f);
            p7 p7Var = s7Var.R;
            if (p7Var != null) {
                p7Var.x0();
            }
        }
        if (this.Q) {
            this.Q = false;
            fkc fkcVar = this.P;
            if (fkcVar != null) {
                fkcVar.a(Boolean.FALSE);
            }
        }
        Runnable runnable = this.O;
        if (runnable != null) {
            this.O = null;
            runnable.run();
        }
    }

    public final boolean d(s7 s7Var) {
        if (this.e == s7Var) {
            if (this.I || this.W) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wsa.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.I && keyEvent.getAction() == 1 && keyEvent.getRepeatCount() == 0 && (keyEvent.getKeyCode() == 82 || keyEvent.getKeyCode() == 4)) {
            a(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wsa.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean e(x67 x67Var) {
        if (this.d == x67Var && this.e == null) {
            if (this.I || this.W) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(defpackage.x67 r10, defpackage.s7 r11, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wsa.f(x67, s7, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    public float getGlassAlpha() {
        if (this.h == null) {
            return 1.0f;
        }
        return this.L;
    }

    public s7 getItem() {
        return this.e;
    }

    public final void j() {
        this.S = Math.max(this.T, this.U);
        this.j0 = this.U;
        this.l0 = 0.0f;
        this.R = 0L;
        setAnimating(true);
        invalidate();
    }

    public final float k(zl0 zl0Var, boolean z) {
        float f;
        zl0 zl0Var2;
        if (zl0Var == this.c) {
            x67 x67Var = this.d;
            if (x67Var != null) {
                zl0Var2 = x67Var.getMenuGlassColorProvider();
            } else {
                zl0Var2 = null;
            }
            zl0Var = zl0Var2;
        }
        if (zl0Var instanceof mm0) {
            mm0 mm0Var = (mm0) zl0Var;
            if (z) {
                return mm0Var.f;
            }
            return mm0Var.h;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.6666667f;
        }
        return pl.O(f);
    }

    public final void l(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i0;
            if (i2 < arrayList.size()) {
                if (((vsa) arrayList.get(i2)).a == actionBarPopupWindow$ActionBarPopupWindowLayout) {
                    break;
                }
                i2++;
            } else {
                arrayList.add(new vsa(actionBarPopupWindow$ActionBarPopupWindowLayout));
                break;
            }
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(null);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundDrawable(null);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setPadding(0, i, 0, i);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.I && !this.W) {
            return;
        }
        c();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        if (this.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = this.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == this) {
            b();
            int measuredWidth = this.f.getMeasuredWidth();
            int measuredHeight = this.f.getMeasuredHeight();
            boolean z2 = this.s;
            RectF rectF = this.b0;
            if (z2) {
                this.d.getClass();
                int max = (int) Math.max(pl.M(8.0f), Math.min(wx6.y(8.0f, getWidth(), measuredWidth), rectF.centerX() - (measuredWidth / 2.0f)));
                int rawContentBottom = getRawContentBottom();
                if (rawContentBottom - measuredHeight < this.m0) {
                    rawContentBottom = Math.min(Math.max(rawContentBottom, this.n0), this.m0 + measuredHeight);
                }
                this.f.layout(max, rawContentBottom - measuredHeight, measuredWidth + max, rawContentBottom);
            } else if (this.w) {
                if (!this.x) {
                    this.x = true;
                    int rawContentTop = getRawContentTop();
                    if (rawContentTop + measuredHeight > this.n0) {
                        rawContentTop = Math.max(Math.min(rawContentTop, this.m0), this.n0 - measuredHeight);
                    }
                    this.E = rawContentTop;
                    this.y = (int) Math.max(pl.M(8.0f), Math.min(wx6.y(8.0f, getWidth(), measuredWidth), rectF.centerX() - (measuredWidth / 2.0f)));
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
                int i5 = this.y;
                int i6 = this.E;
                actionBarPopupWindow$ActionBarPopupWindowLayout2.layout(i5, i6, measuredWidth + i5, measuredHeight + i6);
            } else {
                int i7 = (int) rectF.right;
                int rawContentTop2 = getRawContentTop();
                if (rawContentTop2 + measuredHeight > this.n0) {
                    rawContentTop2 = Math.max(Math.min(rawContentTop2, this.m0), this.n0 - measuredHeight);
                }
                int max2 = Math.max(pl.M(8.0f), i7 - measuredWidth);
                this.f.layout(max2, rawContentTop2, measuredWidth + max2, measuredHeight + rawContentTop2);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int M;
        int min;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        if (this.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = this.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == this) {
            b();
            View rootView = getRootView();
            WeakHashMap weakHashMap = zoc.a;
            tad a = soc.a(this);
            if (rootView != null && a != null) {
                qad qadVar = a.a;
                int[] iArr = this.o0;
                getLocationInWindow(iArr);
                int i3 = qadVar.f(1).b;
                int i4 = qadVar.f(10).d;
                this.m0 = pl.M(8.0f) + Math.max(0, i3 - iArr[1]);
                M = Math.min(size2, (rootView.getHeight() - i4) - iArr[1]) - pl.M(16.0f);
                this.n0 = M;
            } else {
                this.m0 = pl.M(8.0f);
                M = (size2 - pl.M(16.0f)) - pl.n;
                this.n0 = M;
            }
            if (this.s) {
                M = Math.max(M, getRawContentBottom());
                min = this.m0;
            } else {
                min = Math.min(getRawContentTop(), this.m0);
            }
            int i5 = M - min;
            int menuMaxHeight = this.d.getMenuMaxHeight();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
            int f = xq8.f(16.0f, size, Integer.MIN_VALUE);
            int M2 = pl.M(48.0f);
            if (menuMaxHeight > 0) {
                i5 = Math.min(menuMaxHeight, i5);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(f, View.MeasureSpec.makeMeasureSpec(Math.max(M2, i5), Integer.MIN_VALUE));
        }
    }

    public void setOnClosed(Runnable runnable) {
        this.O = runnable;
    }

    public void setOnShownChanged(fkc fkcVar) {
        this.P = fkcVar;
    }
}
