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
public final class zyb extends FrameLayout implements xxb {
    public ValueAnimator E;
    public final Paint F;
    public final Paint G;
    public int H;
    public final ThemeActivity I;
    public final d1c a;
    public final t7a b;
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

    public zyb(ThemeActivity themeActivity, Context context) {
        super(context);
        gr5 gr5Var;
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
        t7a t7aVar = new t7a(context);
        this.b = t7aVar;
        t7aVar.setReportChanges(true);
        t7aVar.setSeparatorsCount(19);
        t7aVar.setDelegate(new jv8(this, (byte) 22));
        t7aVar.setImportantForAccessibility(2);
        addView(t7aVar, j3f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        gr5Var = ((e) themeActivity).parentLayout;
        d1c d1cVar = new d1c(context, gr5Var, 0);
        this.a = d1cVar;
        d1cVar.setImportantForAccessibility(4);
        addView(d1cVar, j3f.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    public final void a(float f, ox0 ox0Var) {
        final zyb zybVar;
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
        d1c d1cVar = this.a;
        if (valueAnimator2 != null) {
            this.h = null;
            valueAnimator2.cancel();
            if (d1cVar.G != null) {
                d1cVar.G = null;
                gf0 gf0Var = d1cVar.b;
                if (gf0Var != null) {
                    gf0Var.dispose();
                    d1cVar.b = null;
                }
                d1cVar.d = null;
                d1cVar.h = false;
                d1cVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        Activity parentActivity = this.I.getParentActivity();
        int width = d1cVar.getWidth();
        final int height = d1cVar.getHeight();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && isHardwareAccelerated() && width > 0 && height > 0 && hoa.o() != 0 && mj7.e1().getBoolean("view_animations", true)) {
            d1cVar.getLocationInWindow(new int[2]);
            float f2 = f - iArr[0];
            if (d1cVar.G != null) {
                d1cVar.G = null;
                gf0 gf0Var2 = d1cVar.b;
                if (gf0Var2 != null) {
                    gf0Var2.dispose();
                    d1cVar.b = null;
                }
                d1cVar.d = null;
                d1cVar.h = false;
                d1cVar.invalidate();
            }
            if (i >= 29 && d1cVar.isHardwareAccelerated() && d1cVar.getWidth() > 0) {
                c1c c1cVar = new c1c(d1cVar);
                c1cVar.c = f2;
                int i2 = 0;
                boolean z = false;
                while (true) {
                    yd2[] yd2VarArr = c1cVar.m.r;
                    if (i2 >= yd2VarArr.length) {
                        break;
                    }
                    yd2 yd2Var = yd2VarArr[i2];
                    if (yd2Var != null && yd2Var.N6 != null && yd2Var.getMessageObject() != null && yd2Var.getWidth() > 0 && yd2Var.N1(false) != null) {
                        b1c b1cVar = new b1c(c1cVar);
                        c1cVar.d[i2] = b1cVar;
                        b1cVar.a(yd2Var);
                        c1cVar.e[i2] = new b1c(c1cVar);
                        z = true;
                    }
                    i2++;
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 33) {
                    c1cVar.j = gc.f();
                    Paint paint = new Paint();
                    c1cVar.k = paint;
                    paint.setShader(c1cVar.j);
                    c1cVar.k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    Paint paint2 = new Paint();
                    c1cVar.l = paint2;
                    paint2.setShader(c1cVar.j);
                }
                if (!z) {
                    i = i3;
                } else {
                    d1cVar.G = c1cVar;
                    this.w = height;
                    this.x = 0.0f;
                    ox0Var.run();
                    b();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.h = ofFloat;
                    ofFloat.setDuration(500L);
                    this.h.setInterpolator(od7.M);
                    this.h.addUpdateListener(new xyb(this, (byte) 0));
                    this.h.addListener(new yyb(this, (byte) 1));
                    this.h.start();
                    return;
                }
            }
        }
        if (i >= 26 && parentActivity != null && parentActivity.getWindow() != null && isAttachedToWindow() && width > 0 && height > 0 && mj7.e1().getBoolean("view_animations", true)) {
            int[] iArr2 = new int[2];
            d1cVar.getLocationInWindow(iArr2);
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
                zybVar = this;
                ox0Var2 = ox0Var;
            } catch (Exception e) {
                e = e;
                zybVar = this;
                ox0Var2 = ox0Var;
            }
            try {
                PixelCopy.request(parentActivity.getWindow(), rect, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() {
                    @Override
                    public final void onPixelCopyFinished(int i10) {
                        zyb zybVar2 = zyb.this;
                        Bitmap bitmap2 = createBitmap;
                        Rect rect3 = rect2;
                        int i11 = height;
                        ox0 ox0Var3 = ox0Var2;
                        if (i10 == 0 && zybVar2.isAttachedToWindow()) {
                            zybVar2.n = bitmap2;
                            zybVar2.r.set(rect3);
                            zybVar2.y = eyb.v0(null, eyb.oa, false);
                            zybVar2.w = i11;
                            zybVar2.x = 0.0f;
                            zybVar2.a.n = true;
                            zybVar2.s = 0.0f;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            zybVar2.E = ofFloat2;
                            ofFloat2.setDuration(420L);
                            zybVar2.E.setInterpolator(od7.M);
                            zybVar2.E.addUpdateListener(new xyb(zybVar2, (byte) 1));
                            zybVar2.E.addListener(new yyb(zybVar2, (byte) 0));
                            zybVar2.E.start();
                        } else {
                            bitmap2.recycle();
                        }
                        ox0Var3.run();
                        zybVar2.b();
                    }
                }, new Handler(Looper.getMainLooper()));
                return;
            } catch (Exception e2) {
                e = e2;
                cg4.g(e, true);
                createBitmap.recycle();
                ox0Var2.run();
                zybVar.b();
                return;
            }
        }
        ox0Var.run();
        b();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.Ej));
    }

    public final void b() {
        yd2[] cells;
        d1c d1cVar = this.a;
        for (yd2 yd2Var : d1cVar.getCells()) {
            yd2Var.getMessageObject().S1 = false;
            yd2Var.I1();
            yd2Var.requestLayout();
        }
        d1cVar.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        super.dispatchDraw(canvas);
        if (this.n != null) {
            d1c d1cVar = this.a;
            float height = d1cVar.getHeight();
            int i = (int) ((1.0f - this.s) * 255.0f);
            if (i <= 0) {
                return;
            }
            canvas.save();
            canvas.clipRect(d1cVar.getLeft(), d1cVar.getTop(), d1cVar.getRight(), d1cVar.getTop() + height);
            int left = d1cVar.getLeft();
            Rect rect = this.r;
            canvas.translate(left + rect.left, d1cVar.getTop() + rect.top);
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
            d1c d1cVar = this.a;
            if (d1cVar.G != null) {
                d1cVar.G = null;
                gf0 gf0Var = d1cVar.b;
                if (gf0Var != null) {
                    gf0Var.dispose();
                    d1cVar.b = null;
                }
                d1cVar.d = null;
                d1cVar.h = false;
                d1cVar.invalidate();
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
        int v0 = eyb.v0(null, eyb.C6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(hoa.S0), getMeasuredWidth() - bm.M(39.0f), bm.M(28.0f), textPaint);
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
            int i3 = hoa.S0;
            byte b = this.c;
            this.b.setProgress((i3 - b) / (this.d - b));
            this.f = size;
        }
        if (this.w >= 0) {
            d1c d1cVar = this.a;
            int measuredHeight = d1cVar.getMeasuredHeight();
            int round = Math.round(bm.X1(this.x, this.w, measuredHeight));
            if (round != measuredHeight) {
                d1cVar.measure(View.MeasureSpec.makeMeasureSpec(d1cVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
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
        t7a t7aVar = this.b;
        if (t7aVar == null) {
            return;
        }
        try {
            int v0 = eyb.v0(null, eyb.Ej, false);
            if (v0 != this.H) {
                this.H = v0;
                t7aVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
