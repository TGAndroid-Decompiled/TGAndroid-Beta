package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class wud extends FrameLayout implements a38, hrd {
    public ValueAnimator H;
    public TextPaint I;
    public StaticLayout J;
    public si2 K;
    public final vg0 L;
    public final int M;
    public oub N;
    public final byte O;
    public int P;
    public float Q;
    public xb2 R;
    public boolean S;
    public final ImageReceiver T;
    public je0 U;
    public final vg7 V;
    public final vg7 W;
    public final float a;
    public TLRPC.WallPaper a0;
    public final float b;
    public long b0;
    public final float c;
    public int c0;
    public final float d;
    public boolean d0;
    public final float e;
    public vud f;
    public vud h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final krd y;

    public wud(int i, int i2, krd krdVar, Context context) {
        super(context);
        this.a = an.M(8.0f);
        this.b = an.M(6.0f);
        this.c = an.M(4.0f);
        this.d = an.M(21.0f);
        this.e = an.M(41.0f);
        this.f = new vud(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.V = new vg7(0, true, false, null);
        this.W = new vg7(0, false, false, null);
        this.O = i2;
        this.M = i;
        this.y = krdVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.T = imageReceiver;
        imageReceiver.p0(an.M(8.0f));
        qsd.h(ord.c5, krdVar, this);
        vg0 vg0Var = new vg0(context);
        this.L = vg0Var;
        vg0Var.getImageReceiver().E0 = true;
        vg0Var.getImageReceiver().y0 = false;
        vg0Var.getImageReceiver().L(0);
        if (i2 != 0 && i2 != 3 && i2 != 2) {
            addView(vg0Var, tzg.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(vg0Var, tzg.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(an.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(an.M(120.0f) / bitmap.getWidth(), an.M(140.0f) / bitmap.getHeight());
        if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0 && Math.abs(max - 1.0f) >= 0.0125f) {
            int width = (int) (bitmap.getWidth() * max);
            int height = (int) (bitmap.getHeight() * max);
            if (height > 0 && width > 0) {
                return Bitmap.createScaledBitmap(bitmap, width, height, true);
            }
            return bitmap;
        }
        return bitmap;
    }

    public StaticLayout getNoThemeStaticLayout() {
        StaticLayout staticLayout = this.J;
        if (staticLayout != null) {
            return staticLayout;
        }
        TextPaint textPaint = new TextPaint(129);
        this.I = textPaint;
        textPaint.setColor(ord.u0(ord.If, this.y));
        this.I.setTextSize(an.M(d()));
        this.I.setTypeface(an.o());
        int M = an.M(52.0f);
        byte b = this.O;
        if (b == 3 || b == 4) {
            M = an.M(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.I;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = xjb.d(c, textPaint2, true, M, 3);
        this.J = d;
        return d;
    }

    public String c() {
        return qo6.M0(2131752141, null);
    }

    public int d() {
        return 14;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.r4) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        vud vudVar;
        vud vudVar2;
        if (this.K == null) {
            super.dispatchDraw(canvas);
            return;
        }
        if (this.R != null) {
            canvas.save();
            canvas.clipPath(this.x);
            this.R.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.R.draw(canvas);
            canvas.restore();
        }
        if (this.n != 1.0f && (vudVar2 = this.h) != null) {
            vudVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (vudVar = this.h) != null) {
            vudVar.a(canvas, 1.0f);
        }
        float f2 = this.n;
        if (f2 != 0.0f) {
            this.f.a(canvas, f2);
        }
        float f3 = this.n;
        if (f3 != 1.0f) {
            float f4 = f3 + 0.10666667f;
            this.n = f4;
            if (f4 >= 1.0f) {
                this.n = 1.0f;
            }
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        if (this.L.getImageReceiver().x() != null) {
            an.r(this.N);
            this.L.setVisibility(0);
            if (!this.L.getImageReceiver().x().m0) {
                this.L.getImageReceiver().x().J(0, true, false);
                this.L.getImageReceiver().x().start();
            }
            this.L.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(an.H).start();
            oub oubVar = new oub(this, (byte) 19);
            this.N = oubVar;
            an.i3(oubVar, 2500L);
        }
    }

    public final void g(defpackage.si2 r23, long r24, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wud.g(si2, long, boolean):void");
    }

    public final void h(boolean z, boolean z2) {
        float f = 0.0f;
        if (!z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.d0 = z;
            if (z) {
                f = 1.0f;
            }
            this.Q = f;
            invalidate();
            return;
        }
        if (this.d0 != z) {
            float f2 = this.Q;
            ValueAnimator valueAnimator2 = this.H;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.H = ofFloat;
            ofFloat.addUpdateListener(new yrb(this, (byte) 10));
            this.H.addListener(new sza((byte) 5, this, z));
            this.H.setDuration(250L);
            this.H.start();
        }
        this.d0 = z;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.e().b(this, e38.r4);
        this.S = true;
        xb2 xb2Var = this.R;
        if (xb2Var != null) {
            xb2Var.f(this);
        }
        this.T.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.e().n(this, e38.r4);
        this.S = false;
        xb2 xb2Var = this.R;
        if (xb2Var != null) {
            xb2Var.g(this);
        }
        this.T.J();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setSelected(this.d0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        byte b = this.O;
        if (b != 1 && b != 4) {
            if (b == 0) {
                f = 77.0f;
            } else {
                f = 83.0f;
            }
            int M = an.M(f);
            int size = View.MeasureSpec.getSize(i2);
            if (size == 0) {
                size = (int) (M * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        } else {
            int size2 = View.MeasureSpec.getSize(i);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size2 * 1.2f), 1073741824));
        }
        vg0 vg0Var = this.L;
        vg0Var.setPivotY(vg0Var.getMeasuredHeight());
        vg0Var.setPivotX(vg0Var.getMeasuredWidth() / 2.0f);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        float f = this.c;
        RectF rectF = this.w;
        rectF.set(f, f, i - f, i2 - f);
        this.x.reset();
        Path path = this.x;
        float f2 = this.b;
        path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
    }

    @Override
    public void setBackgroundColor(int i) {
        int i2 = ord.c5;
        krd krdVar = this.y;
        this.s.setColor(ord.u0(i2, krdVar));
        TextPaint textPaint = this.I;
        if (textPaint != null) {
            textPaint.setColor(ord.u0(ord.If, krdVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(TLRPC.WallPaper wallPaper) {
        if (this.a0 != wallPaper) {
            this.a0 = wallPaper;
            si2 si2Var = this.K;
            if (si2Var != null) {
                this.K = null;
                g(si2Var, 0L, false);
            }
        }
    }

    @Override
    public final void updateColors() {
        krd krdVar = this.y;
        try {
            this.s.setColor(ord.u0(ord.c5, krdVar));
            TextPaint textPaint = this.I;
            if (textPaint != null) {
                textPaint.setColor(ord.u0(ord.If, krdVar));
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
