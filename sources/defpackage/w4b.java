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
public final class w4b extends FrameLayout {
    public int H;
    public final Paint I;
    public final Paint J;
    public final Paint K;
    public boolean L;
    public boolean M;
    public boolean N;
    public float O;
    public boolean P;
    public long Q;
    public Runnable R;
    public qhe S;
    public boolean T;
    public long U;
    public float V;
    public float W;
    public float a;
    public float a0;
    public d09 b;
    public float b0;
    public final qs8 c;
    public boolean c0;
    public qf7 d;
    public final pp d0;
    public t7 e;
    public final RectF e0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final RectF f0;
    public final RectF g0;
    public eo0 h;
    public final RectF h0;
    public final RectF i0;
    public final float[] j0;
    private final Path k0;
    private final Path l0;
    public final ArrayList m0;
    public qf7 n;
    public float n0;
    public float o0;
    public float p0;
    public int q0;
    public final WeakHashMap r;
    public int r0;
    public boolean s;
    public final int[] s0;
    public final float[] t0;
    public final RectF u0;
    public boolean w;
    public boolean x;
    public int y;

    public w4b(Context context) {
        super(context);
        this.a = 1.0f;
        this.c = new qs8(this, (byte) 15);
        this.r = new WeakHashMap();
        this.I = new Paint(1);
        this.J = new Paint(1);
        Paint paint = new Paint();
        this.K = paint;
        this.d0 = new pp((int[]) null);
        this.e0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new float[8];
        this.k0 = new Path();
        this.l0 = new Path();
        this.m0 = new ArrayList();
        this.s0 = new int[2];
        this.t0 = new float[2];
        this.u0 = new RectF();
        setWillNotDraw(false);
        setClipChildren(false);
        setVisibility(8);
        paint.setColor(-16777216);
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
        int i;
        int i2 = (int) this.e0.bottom;
        if (this.d.d()) {
            i = an.M(6.0f);
        } else {
            i = 0;
        }
        return this.d.getMenuExtraBelow() + i2 + i;
    }

    private int getRawContentTop() {
        int menuShiftY = this.d.getMenuShiftY() + ((int) this.e0.top);
        return Math.max(Math.min(menuShiftY, 0), menuShiftY - this.d.getMenuRise());
    }

    public static void i(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f5 >= 1.0f) {
            canvas.save();
        } else {
            canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
        }
    }

    public static float j(float f, float f2, float f3) {
        float l = Utilities.l((f3 - f) / (f2 - f));
        return ayb.B(l, 2.0f, 3.0f, l * l);
    }

    public static double k(double d, double d2, double d3) {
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
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        pp ppVar = this.d0;
        if (z) {
            ppVar.d();
        } else {
            ppVar.e();
        }
    }

    public final void a(boolean z) {
        if (!this.L) {
            if (!this.c0) {
                return;
            }
        } else {
            this.L = false;
            if (z && isAttachedToWindow() && isLaidOut()) {
                l();
                return;
            }
        }
        e();
    }

    public final void b(View view) {
        RectF rectF = this.u0;
        boolean c = ipe.c(view, this, rectF);
        float[] fArr = this.t0;
        if (c) {
            fArr[0] = rectF.left;
            fArr[1] = rectF.top;
            return;
        }
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
    }

    public final void c(int i) {
        View rootView = getRootView();
        WeakHashMap weakHashMap = sne.a;
        w9f a = lne.a(this);
        if (rootView != null && a != null) {
            t9f t9fVar = a.a;
            int[] iArr = this.s0;
            getLocationInWindow(iArr);
            int i2 = t9fVar.f(1).b;
            int i3 = t9fVar.f(10).d;
            this.q0 = an.M(8.0f) + Math.max(0, i2 - iArr[1]);
            this.r0 = Math.min(i, (rootView.getHeight() - i3) - iArr[1]) - an.M(16.0f);
            return;
        }
        this.q0 = an.M(8.0f);
        this.r0 = (i - an.M(16.0f)) - an.n;
    }

    public final void d() {
        boolean z;
        qf7 qf7Var = this.d;
        if (qf7Var == null) {
            return;
        }
        t7 t7Var = this.e;
        RectF rectF = this.e0;
        boolean c = qf7Var.c(t7Var, rectF);
        this.M = c;
        if (c && this.d.l(this.e)) {
            z = true;
        } else {
            z = false;
        }
        this.N = z;
        b(this.d.getMenuHostView());
        float[] fArr = this.t0;
        rectF.offset(fArr[0], fArr[1]);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w4b.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.L && keyEvent.getAction() == 1 && keyEvent.getRepeatCount() == 0 && (keyEvent.getKeyCode() == 82 || keyEvent.getKeyCode() == 4)) {
            a(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w4b.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void e() {
        ArrayList arrayList;
        eo0 eo0Var = this.h;
        if (eo0Var != null) {
            eo0Var.a.setEmpty();
        }
        setAnimating(false);
        this.L = false;
        this.x = false;
        this.b0 = 0.0f;
        this.a0 = 0.0f;
        this.W = 0.0f;
        clearFocus();
        setVisibility(8);
        int i = 0;
        while (true) {
            arrayList = this.m0;
            if (i >= arrayList.size()) {
                break;
            }
            v4b v4bVar = (v4b) arrayList.get(i);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = v4bVar.a;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(v4bVar.b);
            Drawable drawable = v4bVar.c;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundDrawable(drawable);
            if (drawable != null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(v4bVar.d);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setPadding(v4bVar.e, v4bVar.f, v4bVar.g, v4bVar.h);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setEdgeRowsInset(0);
            i++;
        }
        arrayList.clear();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null && actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack() != null) {
            this.f.getSwipeBack().setForegroundOnGlass(false);
        }
        t7 t7Var = this.e;
        qf7 qf7Var = this.d;
        this.e = null;
        this.d = null;
        if (qf7Var != null) {
            qf7Var.b(null, null);
        }
        if (t7Var != null) {
            t7Var.getIconView().setAlpha(1.0f);
            q7 q7Var = t7Var.U;
            if (q7Var != null) {
                q7Var.d();
            }
        }
        if (this.T) {
            this.T = false;
            qhe qheVar = this.S;
            if (qheVar != null) {
                qheVar.a(Boolean.FALSE);
            }
        }
        Runnable runnable = this.R;
        if (runnable != null) {
            this.R = null;
            runnable.run();
        }
    }

    public final boolean f(t7 t7Var) {
        if (this.e == t7Var) {
            if (this.L || this.c0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean g(qf7 qf7Var) {
        if (this.d == qf7Var && this.e == null) {
            if (this.L || this.c0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public float getGlassAlpha() {
        if (this.h == null) {
            return 1.0f;
        }
        return this.O;
    }

    public t7 getItem() {
        return this.e;
    }

    public final void h(defpackage.qf7 r11, defpackage.t7 r12, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w4b.h(qf7, t7, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    public final void l() {
        this.V = Math.max(this.W, this.a0);
        this.n0 = this.a0;
        this.p0 = 0.0f;
        this.U = 0L;
        setAnimating(true);
        invalidate();
    }

    public final float m(wn0 wn0Var, boolean z) {
        float f;
        wn0 wn0Var2;
        if (wn0Var == this.c) {
            qf7 qf7Var = this.d;
            if (qf7Var != null) {
                wn0Var2 = qf7Var.getMenuGlassColorProvider();
            } else {
                wn0Var2 = null;
            }
            wn0Var = wn0Var2;
        }
        if (wn0Var instanceof jo0) {
            jo0 jo0Var = (jo0) wn0Var;
            if (z) {
                return jo0Var.f;
            }
            return jo0Var.h;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.6666667f;
        }
        return an.O(f);
    }

    public final void n(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.m0;
            if (i2 < arrayList.size()) {
                if (((v4b) arrayList.get(i2)).a == actionBarPopupWindow$ActionBarPopupWindowLayout) {
                    break;
                }
                i2++;
            } else {
                arrayList.add(new v4b(actionBarPopupWindow$ActionBarPopupWindowLayout));
                break;
            }
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(null);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundDrawable(null);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setPadding(0, 0, 0, 0);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setEdgeRowsInset(i);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.L && !this.c0) {
            return;
        }
        e();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        float f;
        float M;
        float f2;
        if (this.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = this.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == this) {
            d();
            int measuredWidth = this.f.getMeasuredWidth();
            int measuredHeight = this.f.getMeasuredHeight();
            boolean z2 = this.s;
            RectF rectF = this.e0;
            if (z2) {
                if (!this.d.d()) {
                    f2 = rectF.centerX() - (measuredWidth / 2.0f);
                } else {
                    if (qo6.a0) {
                        f = rectF.right + an.M(6.0f);
                        M = measuredWidth;
                    } else {
                        f = rectF.left;
                        M = an.M(6.0f);
                    }
                    f2 = f - M;
                }
                int max = (int) Math.max(an.M(8.0f), Math.min(qz6.z(8.0f, getWidth(), measuredWidth), f2));
                int rawContentBottom = getRawContentBottom();
                if (rawContentBottom - measuredHeight < this.q0) {
                    rawContentBottom = Math.min(Math.max(rawContentBottom, this.r0), this.q0 + measuredHeight);
                }
                this.f.layout(max, rawContentBottom - measuredHeight, measuredWidth + max, rawContentBottom);
            } else if (this.w) {
                if (!this.x) {
                    this.x = true;
                    int rawContentTop = getRawContentTop();
                    if (rawContentTop + measuredHeight > this.r0) {
                        rawContentTop = Math.max(Math.min(rawContentTop, this.q0), this.r0 - measuredHeight);
                    }
                    this.H = rawContentTop;
                    this.y = (int) Math.max(an.M(8.0f), Math.min(qz6.z(8.0f, getWidth(), measuredWidth), rectF.centerX() - (measuredWidth / 2.0f)));
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
                int i5 = this.y;
                int i6 = this.H;
                actionBarPopupWindow$ActionBarPopupWindowLayout2.layout(i5, i6, measuredWidth + i5, measuredHeight + i6);
            } else {
                int menuShiftX = this.d.getMenuShiftX() + ((int) rectF.right);
                int rawContentTop2 = getRawContentTop();
                if (rawContentTop2 + measuredHeight > this.r0) {
                    rawContentTop2 = Math.max(Math.min(rawContentTop2, this.q0), this.r0 - measuredHeight);
                }
                int max2 = Math.max(an.M(8.0f), menuShiftX - measuredWidth);
                this.f.layout(max2, rawContentTop2, measuredWidth + max2, measuredHeight + rawContentTop2);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int min;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        if (this.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = this.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == this) {
            d();
            c(size2);
            boolean z = this.s;
            int i3 = this.r0;
            if (z) {
                min = Math.max(i3, getRawContentBottom()) - this.q0;
            } else {
                min = i3 - Math.min(getRawContentTop(), this.q0);
            }
            int menuMaxHeight = this.d.getMenuMaxHeight();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
            int g = g19.g(16.0f, size, Integer.MIN_VALUE);
            int M = an.M(48.0f);
            if (menuMaxHeight > 0) {
                min = Math.min(menuMaxHeight, min);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(g, View.MeasureSpec.makeMeasureSpec(Math.max(M, min), Integer.MIN_VALUE));
        }
    }

    public void setOnClosed(Runnable runnable) {
        this.R = runnable;
    }

    public void setOnShownChanged(qhe qheVar) {
        this.S = qheVar;
    }
}
