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
public final class xyb extends FrameLayout implements vxb {
    public ValueAnimator E;
    public final Paint F;
    public final Paint G;
    public int H;
    public final ThemeActivity I;
    public final b1c a;
    public final s7a b;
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

    public xyb(ThemeActivity themeActivity, Context context) {
        super(context);
        fr5 fr5Var;
        this.I = themeActivity;
        this.c = (byte) 12;
        this.d = (byte) 30;
        this.r = new Rect();
        this.w = -1;
        this.F = new Paint(2);
        this.G = new Paint();
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setTextSize(bm.M(16.0f));
        s7a s7aVar = new s7a(context);
        this.b = s7aVar;
        s7aVar.setReportChanges(true);
        s7aVar.setSeparatorsCount(19);
        s7aVar.setDelegate(new iv8(this, (byte) 22));
        s7aVar.setImportantForAccessibility(2);
        addView(s7aVar, h3f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        fr5Var = ((e) themeActivity).parentLayout;
        b1c b1cVar = new b1c(context, fr5Var, 0);
        this.a = b1cVar;
        b1cVar.setImportantForAccessibility(4);
        addView(b1cVar, h3f.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    public final void a(float f, ox0 ox0Var) {
        final xyb xybVar;
        final ox0 ox0Var2;
        int[] iArr;
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            this.E = null;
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
        b1c b1cVar = this.a;
        if (valueAnimator2 != null) {
            this.h = null;
            valueAnimator2.cancel();
            if (b1cVar.G != null) {
                b1cVar.G = null;
                gf0 gf0Var = b1cVar.b;
                if (gf0Var != null) {
                    gf0Var.dispose();
                    b1cVar.b = null;
                }
                b1cVar.d = null;
                b1cVar.h = false;
                b1cVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        Activity parentActivity = this.I.getParentActivity();
        int width = b1cVar.getWidth();
        final int height = b1cVar.getHeight();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && isHardwareAccelerated() && width > 0 && height > 0 && goa.o() != 0 && lj7.e1().getBoolean("view_animations", true)) {
            b1cVar.getLocationInWindow(new int[2]);
            float f2 = f - iArr[0];
            if (b1cVar.G != null) {
                b1cVar.G = null;
                gf0 gf0Var2 = b1cVar.b;
                if (gf0Var2 != null) {
                    gf0Var2.dispose();
                    b1cVar.b = null;
                }
                b1cVar.d = null;
                b1cVar.h = false;
                b1cVar.invalidate();
            }
            if (i >= 29 && b1cVar.isHardwareAccelerated() && b1cVar.getWidth() > 0) {
                a1c a1cVar = new a1c(b1cVar);
                a1cVar.c = f2;
                int i2 = 0;
                boolean z = false;
                while (true) {
                    yd2[] yd2VarArr = a1cVar.m.r;
                    if (i2 >= yd2VarArr.length) {
                        break;
                    }
                    yd2 yd2Var = yd2VarArr[i2];
                    if (yd2Var != null && yd2Var.N6 != null && yd2Var.getMessageObject() != null && yd2Var.getWidth() > 0 && yd2Var.N1(false) != null) {
                        z0c z0cVar = new z0c(a1cVar);
                        a1cVar.d[i2] = z0cVar;
                        z0cVar.a(yd2Var);
                        a1cVar.e[i2] = new z0c(a1cVar);
                        z = true;
                    }
                    i2++;
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 33) {
                    a1cVar.j = gc.f();
                    Paint paint = new Paint();
                    a1cVar.k = paint;
                    paint.setShader(a1cVar.j);
                    a1cVar.k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    Paint paint2 = new Paint();
                    a1cVar.l = paint2;
                    paint2.setShader(a1cVar.j);
                }
                if (!z) {
                    i = i3;
                } else {
                    b1cVar.G = a1cVar;
                    this.w = height;
                    this.x = 0.0f;
                    ox0Var.run();
                    b();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.h = ofFloat;
                    ofFloat.setDuration(500L);
                    this.h.setInterpolator(nd7.M);
                    this.h.addUpdateListener(new vyb(this, (byte) 0));
                    this.h.addListener(new wyb(this, (byte) 1));
                    this.h.start();
                    return;
                }
            }
        }
        if (i >= 26 && parentActivity != null && parentActivity.getWindow() != null && isAttachedToWindow() && width > 0 && height > 0 && lj7.e1().getBoolean("view_animations", true)) {
            int[] iArr2 = new int[2];
            b1cVar.getLocationInWindow(iArr2);
            View decorView = parentActivity.getWindow().getDecorView();
            int i4 = iArr2[0];
            int i5 = iArr2[1];
            Rect rect = new Rect(i4, i5, width + i4, i5 + height);
            if (!rect.intersect(0, 0, decorView.getWidth(), decorView.getHeight())) {
                ox0Var.run();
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
                xybVar = this;
                ox0Var2 = ox0Var;
            } catch (Exception e) {
                e = e;
                xybVar = this;
                ox0Var2 = ox0Var;
            }
            try {
                PixelCopy.request(parentActivity.getWindow(), rect, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() {
                    @Override
                    public final void onPixelCopyFinished(int i10) {
                        xyb xybVar2 = xyb.this;
                        Bitmap bitmap2 = createBitmap;
                        Rect rect3 = rect2;
                        int i11 = height;
                        ox0 ox0Var3 = ox0Var2;
                        if (i10 == 0 && xybVar2.isAttachedToWindow()) {
                            xybVar2.n = bitmap2;
                            xybVar2.r.set(rect3);
                            xybVar2.y = cyb.v0(null, cyb.oa, false);
                            xybVar2.w = i11;
                            xybVar2.x = 0.0f;
                            xybVar2.a.n = true;
                            xybVar2.s = 0.0f;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            xybVar2.E = ofFloat2;
                            ofFloat2.setDuration(420L);
                            xybVar2.E.setInterpolator(nd7.M);
                            xybVar2.E.addUpdateListener(new vyb(xybVar2, (byte) 1));
                            xybVar2.E.addListener(new wyb(xybVar2, (byte) 0));
                            xybVar2.E.start();
                        } else {
                            bitmap2.recycle();
                        }
                        ox0Var3.run();
                        xybVar2.b();
                    }
                }, new Handler(Looper.getMainLooper()));
                return;
            } catch (Exception e2) {
                e = e2;
                bg4.g(e, true);
                createBitmap.recycle();
                ox0Var2.run();
                xybVar.b();
                return;
            }
        }
        ox0Var.run();
        b();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.Ej));
    }

    public final void b() {
        yd2[] cells;
        b1c b1cVar = this.a;
        for (yd2 yd2Var : b1cVar.getCells()) {
            yd2Var.getMessageObject().S1 = false;
            yd2Var.I1();
            yd2Var.requestLayout();
        }
        b1cVar.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        super.dispatchDraw(canvas);
        if (this.n != null) {
            b1c b1cVar = this.a;
            float height = b1cVar.getHeight();
            int i = (int) ((1.0f - this.s) * 255.0f);
            if (i <= 0) {
                return;
            }
            canvas.save();
            canvas.clipRect(b1cVar.getLeft(), b1cVar.getTop(), b1cVar.getRight(), b1cVar.getTop() + height);
            int left = b1cVar.getLeft();
            Rect rect = this.r;
            canvas.translate(left + rect.left, b1cVar.getTop() + rect.top);
            Paint paint = this.F;
            paint.setAlpha(i);
            canvas.drawBitmap(this.n, 0.0f, 0.0f, paint);
            int height2 = this.n.getHeight();
            if (rect.top + height2 < height) {
                int i2 = this.y;
                Paint paint2 = this.G;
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
            b1c b1cVar = this.a;
            if (b1cVar.G != null) {
                b1cVar.G = null;
                gf0 gf0Var = b1cVar.b;
                if (gf0Var != null) {
                    gf0Var.dispose();
                    b1cVar.b = null;
                }
                b1cVar.d = null;
                b1cVar.h = false;
                b1cVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        ValueAnimator valueAnimator2 = this.E;
        if (valueAnimator2 != null) {
            this.E = null;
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
        int v0 = cyb.v0(null, cyb.C6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(goa.S0), getMeasuredWidth() - bm.M(39.0f), bm.M(28.0f), textPaint);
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
            int i3 = goa.S0;
            byte b = this.c;
            this.b.setProgress((i3 - b) / (this.d - b));
            this.f = size;
        }
        if (this.w >= 0) {
            b1c b1cVar = this.a;
            int measuredHeight = b1cVar.getMeasuredHeight();
            int round = Math.round(bm.X1(this.x, this.w, measuredHeight));
            if (round != measuredHeight) {
                b1cVar.measure(View.MeasureSpec.makeMeasureSpec(b1cVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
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
        s7a s7aVar = this.b;
        if (s7aVar == null) {
            return;
        }
        try {
            int v0 = cyb.v0(null, cyb.Ej, false);
            if (v0 != this.H) {
                this.H = v0;
                s7aVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
