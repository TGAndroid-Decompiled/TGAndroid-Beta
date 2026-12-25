package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.view.PixelCopy;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ThemeActivity;
public final class y7c extends FrameLayout implements w6c {
    public ValueAnimator H;
    public final Paint I;
    public final Paint J;
    public int K;
    public final ThemeActivity L;
    public final dac a;
    public final dga b;
    public final byte c;
    public final byte d;
    public final TextPaint e;
    public int f;
    public ValueAnimator h;
    public Bitmap n;
    public final Rect r;
    public float s;
    public int w;
    public float x;
    public int y;

    public y7c(ThemeActivity themeActivity, Context context) {
        super(context);
        dx5 dx5Var;
        this.L = themeActivity;
        this.c = (byte) 12;
        this.d = (byte) 30;
        this.r = new Rect();
        this.w = -1;
        this.I = new Paint(2);
        this.J = new Paint();
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setTextSize(cn.M(16.0f));
        dga dgaVar = new dga(context);
        this.b = dgaVar;
        dgaVar.setReportChanges(true);
        dgaVar.setSeparatorsCount(19);
        dgaVar.setDelegate(new dv8(this, (byte) 25));
        dgaVar.setImportantForAccessibility(2);
        addView(dgaVar, eff.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        dx5Var = ((e) themeActivity).parentLayout;
        dac dacVar = new dac(context, dx5Var, 0);
        this.a = dacVar;
        dacVar.setImportantForAccessibility(4);
        addView(dacVar, eff.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    public final void a(float f, az0 az0Var) {
        final y7c y7cVar;
        final az0 az0Var2;
        int[] iArr;
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            this.H = null;
            valueAnimator.cancel();
        }
        Bitmap bitmap = this.n;
        if (bitmap != null) {
            bitmap.recycle();
            this.n = null;
        }
        if (this.w >= 0) {
            this.w = -1;
            requestLayout();
        }
        invalidate();
        ValueAnimator valueAnimator2 = this.h;
        dac dacVar = this.a;
        if (valueAnimator2 != null) {
            this.h = null;
            valueAnimator2.cancel();
            if (dacVar.J != null) {
                dacVar.J = null;
                rg0 rg0Var = dacVar.b;
                if (rg0Var != null) {
                    rg0Var.dispose();
                    dacVar.b = null;
                }
                dacVar.d = null;
                dacVar.h = false;
                dacVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        Activity parentActivity = this.L.getParentActivity();
        int width = dacVar.getWidth();
        final int height = dacVar.getHeight();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && isHardwareAccelerated() && width > 0 && height > 0 && xwa.o() != 0 && cq7.g1().getBoolean("view_animations", true)) {
            dacVar.getLocationInWindow(new int[2]);
            float f2 = f - iArr[0];
            if (dacVar.J != null) {
                dacVar.J = null;
                rg0 rg0Var2 = dacVar.b;
                if (rg0Var2 != null) {
                    rg0Var2.dispose();
                    dacVar.b = null;
                }
                dacVar.d = null;
                dacVar.h = false;
                dacVar.invalidate();
            }
            if (i >= 29 && dacVar.isHardwareAccelerated() && dacVar.getWidth() > 0) {
                cac cacVar = new cac(dacVar);
                cacVar.c = f2;
                int i2 = 0;
                boolean z = false;
                while (true) {
                    dg2[] dg2VarArr = cacVar.q.r;
                    if (i2 >= dg2VarArr.length) {
                        break;
                    }
                    dg2 dg2Var = dg2VarArr[i2];
                    if (dg2Var != null && dg2Var.Q6 != null && dg2Var.getMessageObject() != null && dg2Var.getWidth() > 0 && dg2Var.R1(false) != null) {
                        bac bacVar = new bac(cacVar);
                        cacVar.d[i2] = bacVar;
                        bacVar.a(dg2Var);
                        cacVar.e[i2] = new bac(cacVar);
                        z = true;
                    }
                    i2++;
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 33) {
                    cacVar.j = id.f();
                    Paint paint = new Paint();
                    cacVar.k = paint;
                    paint.setShader(cacVar.j);
                    cacVar.k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    Paint paint2 = new Paint();
                    cacVar.l = paint2;
                    paint2.setShader(cacVar.j);
                }
                if (!z) {
                    i = i3;
                } else {
                    dacVar.J = cacVar;
                    this.w = height;
                    this.x = 0.0f;
                    az0Var.run();
                    b();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.h = ofFloat;
                    ofFloat.setDuration(500L);
                    this.h.setInterpolator(dk7.O);
                    this.h.addUpdateListener(new w7c(this, (byte) 0));
                    this.h.addListener(new x7c(this, (byte) 1));
                    this.h.start();
                    return;
                }
            }
        }
        if (i >= 26 && parentActivity != null && parentActivity.getWindow() != null && isAttachedToWindow() && width > 0 && height > 0 && cq7.g1().getBoolean("view_animations", true)) {
            int[] iArr2 = new int[2];
            dacVar.getLocationInWindow(iArr2);
            View decorView = parentActivity.getWindow().getDecorView();
            int i4 = iArr2[0];
            int i5 = iArr2[1];
            Rect rect = new Rect(i4, i5, width + i4, i5 + height);
            if (!rect.intersect(0, 0, decorView.getWidth(), decorView.getHeight())) {
                az0Var.run();
                b();
                return;
            }
            int i6 = rect.left;
            int i7 = iArr2[0];
            int i8 = rect.top;
            int i9 = iArr2[1];
            final Rect rect2 = new Rect(i6 - i7, i8 - i9, rect.right - i7, rect.bottom - i9);
            final Bitmap createBitmap = Bitmap.createBitmap(rect.width(), rect.height(), Bitmap.Config.ARGB_8888);
            try {
                y7cVar = this;
                az0Var2 = az0Var;
            } catch (Exception e) {
                e = e;
                y7cVar = this;
                az0Var2 = az0Var;
            }
            try {
                PixelCopy.request(parentActivity.getWindow(), rect, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() {
                    @Override
                    public final void onPixelCopyFinished(int i10) {
                        y7c y7cVar2 = y7c.this;
                        Bitmap bitmap2 = createBitmap;
                        Rect rect3 = rect2;
                        int i11 = height;
                        az0 az0Var3 = az0Var2;
                        if (i10 == 0 && y7cVar2.isAttachedToWindow()) {
                            y7cVar2.n = bitmap2;
                            y7cVar2.r.set(rect3);
                            y7cVar2.y = d7c.v0(null, d7c.oa, false);
                            y7cVar2.w = i11;
                            y7cVar2.x = 0.0f;
                            y7cVar2.a.n = true;
                            y7cVar2.s = 0.0f;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            y7cVar2.H = ofFloat2;
                            ofFloat2.setDuration(420L);
                            y7cVar2.H.setInterpolator(dk7.O);
                            y7cVar2.H.addUpdateListener(new w7c(y7cVar2, (byte) 1));
                            y7cVar2.H.addListener(new x7c(y7cVar2, (byte) 0));
                            y7cVar2.H.start();
                        } else {
                            bitmap2.recycle();
                        }
                        az0Var3.run();
                        y7cVar2.b();
                    }
                }, new Handler(Looper.getMainLooper()));
                return;
            } catch (Exception e2) {
                e = e2;
                rk4.g(e, true);
                createBitmap.recycle();
                az0Var2.run();
                y7cVar.b();
                return;
            }
        }
        az0Var.run();
        b();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.Ej));
    }

    public final void b() {
        dg2[] cells;
        dac dacVar = this.a;
        for (dg2 dg2Var : dacVar.getCells()) {
            dg2Var.getMessageObject().S1 = false;
            dg2Var.M1();
            dg2Var.requestLayout();
        }
        dacVar.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        super.dispatchDraw(canvas);
        if (this.n != null) {
            dac dacVar = this.a;
            float height = dacVar.getHeight();
            int i = (int) ((1.0f - this.s) * 255.0f);
            if (i <= 0) {
                return;
            }
            canvas.save();
            canvas.clipRect(dacVar.getLeft(), dacVar.getTop(), dacVar.getRight(), dacVar.getTop() + height);
            int left = dacVar.getLeft();
            Rect rect = this.r;
            canvas.translate(left + rect.left, dacVar.getTop() + rect.top);
            Paint paint = this.I;
            paint.setAlpha(i);
            canvas.drawBitmap(this.n, 0.0f, 0.0f, paint);
            int height2 = this.n.getHeight();
            if (rect.top + height2 < height) {
                int i2 = this.y;
                Paint paint2 = this.J;
                paint2.setColor(i2);
                paint2.setAlpha((int) ((1.0f - this.s) * Color.alpha(this.y)));
                canvas2 = canvas;
                canvas2.drawRect(0.0f, height2, this.n.getWidth(), height - rect.top, paint2);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
        this.b.invalidate();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            this.h = null;
            valueAnimator.cancel();
            dac dacVar = this.a;
            if (dacVar.J != null) {
                dacVar.J = null;
                rg0 rg0Var = dacVar.b;
                if (rg0Var != null) {
                    rg0Var.dispose();
                    dacVar.b = null;
                }
                dacVar.d = null;
                dacVar.h = false;
                dacVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        ValueAnimator valueAnimator2 = this.H;
        if (valueAnimator2 != null) {
            this.H = null;
            valueAnimator2.cancel();
        }
        Bitmap bitmap = this.n;
        if (bitmap != null) {
            bitmap.recycle();
            this.n = null;
        }
        if (this.w >= 0) {
            this.w = -1;
            requestLayout();
        }
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = d7c.v0(null, d7c.C6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(xwa.S0), getMeasuredWidth() - cn.M(39.0f), cn.M(28.0f), textPaint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.b.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.f != size) {
            int i3 = xwa.S0;
            byte b = this.c;
            this.b.setProgress((i3 - b) / (this.d - b));
            this.f = size;
        }
        if (this.w >= 0) {
            dac dacVar = this.a;
            int measuredHeight = dacVar.getMeasuredHeight();
            int round = Math.round(cn.Y1(this.x, this.w, measuredHeight));
            if (round != measuredHeight) {
                dacVar.measure(View.MeasureSpec.makeMeasureSpec(dacVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
                setMeasuredDimension(getMeasuredWidth(), (getMeasuredHeight() - measuredHeight) + round);
            }
        }
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (!super.performAccessibilityAction(i, bundle) && !this.b.getSeekBarAccessibilityDelegate().g(this, i, bundle)) {
            return false;
        }
        return true;
    }

    @Override
    public final void updateColors() {
        dga dgaVar = this.b;
        if (dgaVar == null) {
            return;
        }
        try {
            int v0 = d7c.v0(null, d7c.Ej, false);
            if (v0 != this.K) {
                this.K = v0;
                dgaVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
