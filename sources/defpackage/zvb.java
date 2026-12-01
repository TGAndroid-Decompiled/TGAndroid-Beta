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
public class zvb extends FrameLayout implements gr7, ssb {
    public ValueAnimator E;
    public TextPaint F;
    public StaticLayout G;
    public qf2 H;
    public final ne0 I;
    public final int J;
    public lbb K;
    public final byte L;
    public int M;
    public float N;
    public h92 O;
    public boolean P;
    public final ImageReceiver Q;
    public bc0 R;
    public final y67 S;
    public final y67 T;
    public TLRPC.WallPaper U;
    public long V;
    public int W;
    public final float a;
    public boolean a0;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public yvb f;
    public yvb h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final vsb y;

    public zvb(int i, int i2, vsb vsbVar, Context context) {
        super(context);
        this.a = gl.M(8.0f);
        this.b = gl.M(6.0f);
        this.c = gl.M(4.0f);
        this.d = gl.M(21.0f);
        this.e = gl.M(41.0f);
        this.f = new yvb(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.S = new y67(0, true, false, null);
        this.T = new y67(0, false, false, null);
        this.L = i2;
        this.J = i;
        this.y = vsbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Q = imageReceiver;
        imageReceiver.q0(gl.M(8.0f));
        xtb.h(zsb.i5, vsbVar, this);
        ne0 ne0Var = new ne0(context);
        this.I = ne0Var;
        ne0Var.getImageReceiver().B0 = true;
        ne0Var.getImageReceiver().v0 = false;
        ne0Var.getImageReceiver().M(0);
        if (i2 != 0 && i2 != 3 && i2 != 2) {
            addView(ne0Var, rxe.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(ne0Var, rxe.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(gl.M(120.0f) / bitmap.getWidth(), gl.M(140.0f) / bitmap.getHeight());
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
        StaticLayout staticLayout = this.G;
        if (staticLayout != null) {
            return staticLayout;
        }
        TextPaint textPaint = new TextPaint(129);
        this.F = textPaint;
        textPaint.setColor(zsb.v0(zsb.Of, this.y));
        this.F.setTextSize(gl.M(d()));
        this.F.setTypeface(gl.o());
        int M = gl.M(52.0f);
        byte b = this.L;
        if (b == 3 || b == 4) {
            M = gl.M(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.F;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = j5b.d(c, textPaint2, true, M, 3);
        this.G = d;
        return d;
    }

    public String c() {
        return ue6.M0(2131752174, null);
    }

    public int d() {
        return 14;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == kr7.l4) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yvb yvbVar;
        yvb yvbVar2;
        if (this.H == null) {
            super.dispatchDraw(canvas);
            return;
        }
        if (this.O != null) {
            canvas.save();
            canvas.clipPath(this.x);
            this.O.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.O.draw(canvas);
            canvas.restore();
        }
        if (this.n != 1.0f && (yvbVar2 = this.h) != null) {
            yvbVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (yvbVar = this.h) != null) {
            yvbVar.a(canvas, 1.0f);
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
        if (this.I.getImageReceiver().y() != null) {
            gl.r(this.K);
            this.I.setVisibility(0);
            if (!this.I.getImageReceiver().y().l0) {
                this.I.getImageReceiver().y().I(0, true, false);
                this.I.getImageReceiver().y().start();
            }
            this.I.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(gl.H).start();
            lbb lbbVar = new lbb(this, (byte) 29);
            this.K = lbbVar;
            gl.e3(lbbVar, 2500L);
        }
    }

    public final void g(defpackage.qf2 r26, long r27, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zvb.g(qf2, long, boolean):void");
    }

    public final void h(boolean z, boolean z2) {
        float f = 0.0f;
        if (!z2) {
            ValueAnimator valueAnimator = this.E;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.a0 = z;
            if (z) {
                f = 1.0f;
            }
            this.N = f;
            invalidate();
            return;
        }
        if (this.a0 != z) {
            float f2 = this.N;
            ValueAnimator valueAnimator2 = this.E;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.E = ofFloat;
            ofFloat.addUpdateListener(new jia(this, (byte) 29));
            this.E.addListener(new z5a((byte) 7, this, z));
            this.E.setDuration(250L);
            this.E.start();
        }
        this.a0 = z;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kr7.e().b(this, kr7.l4);
        this.P = true;
        h92 h92Var = this.O;
        if (h92Var != null) {
            h92Var.f(this);
        }
        this.Q.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kr7.e().n(this, kr7.l4);
        this.P = false;
        h92 h92Var = this.O;
        if (h92Var != null) {
            h92Var.g(this);
        }
        this.Q.K();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setSelected(this.a0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        byte b = this.L;
        if (b != 1 && b != 4) {
            if (b == 0) {
                f = 77.0f;
            } else {
                f = 83.0f;
            }
            int M = gl.M(f);
            int size = View.MeasureSpec.getSize(i2);
            if (size == 0) {
                size = (int) (M * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        } else {
            int size2 = View.MeasureSpec.getSize(i);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size2 * 1.2f), 1073741824));
        }
        ne0 ne0Var = this.I;
        ne0Var.setPivotY(ne0Var.getMeasuredHeight());
        ne0Var.setPivotX(ne0Var.getMeasuredWidth() / 2.0f);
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
        int i2 = zsb.i5;
        vsb vsbVar = this.y;
        this.s.setColor(zsb.v0(i2, vsbVar));
        TextPaint textPaint = this.F;
        if (textPaint != null) {
            textPaint.setColor(zsb.v0(zsb.Of, vsbVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(TLRPC.WallPaper wallPaper) {
        if (this.U != wallPaper) {
            this.U = wallPaper;
            qf2 qf2Var = this.H;
            if (qf2Var != null) {
                this.H = null;
                g(qf2Var, 0L, false);
            }
        }
    }

    @Override
    public final void updateColors() {
        vsb vsbVar = this.y;
        try {
            this.s.setColor(zsb.v0(zsb.i5, vsbVar));
            TextPaint textPaint = this.F;
            if (textPaint != null) {
                textPaint.setColor(zsb.v0(zsb.Of, vsbVar));
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
