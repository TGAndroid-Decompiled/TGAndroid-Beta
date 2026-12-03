package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.messenger.Utilities;
public class wsa extends View {
    public final tn E;
    private final Path F;
    private final Path G;
    private final Path H;
    private final Path I;
    private final Path J;
    public final tm K;
    public final tm L;
    public float M;
    public long N;
    public float O;
    public int P;
    public int Q;
    public final TextPaint R;
    public int S;
    public final byte a;
    public float b;
    public float c;
    public float d;
    public boolean e;
    public final tm f;
    public pic h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final tn y;

    public wsa(Context context, int i) {
        super(context);
        this.b = 0.0f;
        this.c = 1.0f;
        j63 j63Var = j63.h;
        this.f = new tm(this, 0L, 320L, j63Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        Paint paint3 = new Paint(1);
        this.s = paint3;
        Paint paint4 = new Paint(1);
        this.w = paint4;
        Paint paint5 = new Paint(1);
        this.x = paint5;
        tn tnVar = new tn(false, true, true);
        this.y = tnVar;
        this.F = new Path();
        this.G = new Path();
        this.H = new Path();
        this.I = new Path();
        this.J = new Path();
        this.K = new tm(this, 0L, 350L, j63Var);
        this.L = new tm(this, 0L, 350L, j63Var);
        this.R = new TextPaint(1);
        this.a = i;
        tnVar.x(ol.o());
        tnVar.n(0.3f, 40L, j63Var);
        tnVar.setCallback(this);
        tnVar.u(-1);
        Point point = ol.q;
        tnVar.N = point.x;
        if (i == 0) {
            tnVar.w(ol.M(15.0f));
            this.E = null;
            paint2.setColor(-1);
            paint3.setColor(-1);
            paint4.setColor(-1);
            paint5.setColor(-1);
            paint5.setStyle(Paint.Style.STROKE);
            paint5.setStrokeCap(Paint.Cap.ROUND);
        } else {
            tnVar.w(ol.M(14.0f));
            tnVar.b = 5;
            tn tnVar2 = new tn(false, true, true);
            this.E = tnVar2;
            tnVar2.N = point.x;
            tnVar2.w(ol.M(14.0f));
            tnVar2.x(ol.o());
            tnVar2.n(0.3f, 40L, j63Var);
            tnVar2.setCallback(this);
            tnVar2.u(-1);
            if (i == 1) {
                tnVar2.t(of6.M0(2131750643, null), true, true);
            } else if (i == 2) {
                tnVar2.t(of6.M0(2131750644, null), true, true);
            } else if (i == 3) {
                tnVar2.t(of6.M0(2131742498, null), true, true);
            }
        }
        tnVar.t("", true, true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.XOR));
    }

    public final void a(float f) {
        this.e = true;
        float f2 = this.b;
        this.d = (f - f2) / (this.c - f2);
        d(f);
    }

    public final void b() {
        this.b = 0.0f;
        this.c = 0.9f;
    }

    public final void c(float f) {
        float f2 = this.b;
        float f3 = (f - f2) / (this.c - f2);
        this.d = f3;
        this.f.e(true, f3);
        d(f);
    }

    public final void d(float f) {
        long j;
        String str = Math.round(100.0f * f) + "%";
        tn tnVar = this.y;
        if (!TextUtils.equals(tnVar.i, str)) {
            tnVar.a();
            if (this.e) {
                j = 320;
            } else {
                j = 40;
            }
            tnVar.n(0.3f, j, j63.h);
            tnVar.t(str, true, true);
        }
        if (this.a == 1) {
            this.n.setColor(in4.f(f));
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = ol.P;
        rectF.set(0.0f, 0.0f, this.P, this.Q);
        this.F.rewind();
        Path path = this.F;
        float f3 = this.O;
        path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        canvas.clipPath(this.F);
        boolean z2 = false;
        if (this.e) {
            f = this.f.e(false, this.d);
        } else {
            f = this.d;
        }
        float f4 = f;
        canvas.saveLayerAlpha(0.0f, 0.0f, this.P, this.Q, 255, 31);
        byte b = this.a;
        tn tnVar = this.y;
        if (b == 0) {
            tnVar.setBounds(ol.M(42.0f), -ol.M(1.0f), this.P, this.Q - ol.M(1.0f));
            tnVar.draw(canvas);
            canvas.drawPath(this.G, this.r);
            canvas.drawPath(this.H, this.s);
            float f5 = this.c;
            float f6 = this.b;
            float f7 = f5 - f6;
            if (f7 != 0.0f) {
                f2 = (f7 * this.d) + f6;
            } else {
                f2 = 0.0f;
            }
            double d = f2;
            if (d > 0.25d) {
                z = true;
            } else {
                z = false;
            }
            float d2 = this.K.d(z);
            canvas.save();
            canvas.translate((1.0f - d2) * (-ol.O(0.33f)), 0.0f);
            Paint paint = this.w;
            paint.setAlpha((int) (d2 * 255.0f));
            canvas.drawPath(this.I, paint);
            canvas.restore();
            if (d > 0.5d) {
                z2 = true;
            }
            float d3 = this.L.d(z2);
            canvas.save();
            canvas.translate((1.0f - d3) * (-ol.O(0.66f)), 0.0f);
            Paint paint2 = this.x;
            paint2.setAlpha((int) (d3 * 255.0f));
            canvas.drawPath(this.J, paint2);
            canvas.restore();
        } else {
            int c = (this.P - ((int) tnVar.c())) - ol.M(6.0f);
            int M = this.Q - ol.M(1.0f);
            tn tnVar2 = this.E;
            tnVar2.setBounds(ol.M(12.33f), -ol.M(1.0f), c, M);
            tnVar2.draw(canvas);
            tnVar.setBounds(this.P - ol.M(111.0f), -ol.M(1.0f), this.P - ol.M(11.0f), this.Q - ol.M(1.0f));
            tnVar.draw(canvas);
        }
        canvas.save();
        canvas.drawRect(0.0f, 0.0f, this.P * f4, this.Q, this.n);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        float i;
        boolean z = false;
        if (this.P <= 0) {
            return false;
        }
        float x = motionEvent.getX();
        if (motionEvent.getAction() == 0) {
            this.N = System.currentTimeMillis();
            this.e = false;
        } else if (motionEvent.getAction() == 2 || motionEvent.getAction() == 1) {
            float f2 = this.c;
            float f3 = this.b;
            float f4 = 0.0f;
            if (f2 - f3 != 0.0f) {
                f = ig4.A(f2, f3, this.d, f3);
            } else {
                f = 0.0f;
            }
            if (motionEvent.getAction() == 1 && System.currentTimeMillis() - this.N < ViewConfiguration.getTapTimeout()) {
                this.f.e(true, this.d);
                i = x / this.P;
                this.d = i;
                this.e = true;
            } else {
                i = Utilities.i(((x - this.M) / this.P) + this.d, 1.0f, 0.0f);
                this.d = i;
                this.e = false;
                z = true;
            }
            float f5 = this.c;
            float f6 = this.b;
            if (f5 - f6 != 0.0f) {
                f4 = ig4.A(f5, f6, i, f6);
            }
            if (z) {
                if ((f4 <= f6 && f > f4) || (f4 >= f5 && f < f4)) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                } else if (Math.floor(f * 5.0f) != Math.floor(5.0f * f4)) {
                    ol.X3(this);
                }
            }
            d(f4);
            pic picVar = this.h;
            if (picVar != null) {
                picVar.a(Float.valueOf(f4));
            }
        }
        this.M = x;
        return true;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        this.O = ol.M(12.0f);
        TextPaint textPaint = this.R;
        textPaint.setTextSize(ol.M(16.0f));
        this.y.w(ol.M(15.0f));
        int i3 = this.S;
        byte b = this.a;
        if (i3 > 0) {
            this.P = i3;
            M = ol.M(48.0f);
            this.Q = M;
        } else if (b == 0) {
            this.P = (int) Math.min(textPaint.measureText(of6.M0(2131744363, null)) + ol.M(88.0f), View.MeasureSpec.getSize(i));
            M = ol.M(48.0f);
            this.Q = M;
        } else {
            this.P = ol.M(190.0f);
            M = ol.M(44.0f);
            this.Q = M;
        }
        setMeasuredDimension(this.P, M);
        if (b == 0) {
            float M2 = ol.M(25.0f);
            float f = this.Q / 2.0f;
            this.r.setPathEffect(new CornerPathEffect(ol.O(1.33f)));
            this.G.rewind();
            this.G.moveTo(M2 - ol.O(8.66f), f - ol.O(2.9f));
            this.G.lineTo(M2 - ol.O(3.0f), f - ol.O(2.9f));
            this.G.lineTo(M2 - ol.O(3.0f), ol.O(2.9f) + f);
            this.G.lineTo(M2 - ol.O(8.66f), ol.O(2.9f) + f);
            this.G.close();
            this.s.setPathEffect(new CornerPathEffect(ol.O(2.66f)));
            this.H.rewind();
            this.H.moveTo(M2 - ol.O(7.5f), f);
            this.H.lineTo(M2, f - ol.O(7.33f));
            this.H.lineTo(M2, ol.O(7.33f) + f);
            this.H.close();
            this.I.rewind();
            RectF rectF = ol.P;
            rectF.set((M2 - ol.O(0.33f)) - ol.M(4.33f), f - ol.M(4.33f), (M2 - ol.O(0.33f)) + ol.M(4.33f), ol.M(4.33f) + f);
            this.I.arcTo(rectF, -60.0f, 120.0f);
            this.I.close();
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = this.x;
            paint.setStyle(style);
            paint.setStrokeWidth(ol.M(2.0f));
            this.J.rewind();
            rectF.set((M2 - ol.O(0.33f)) - ol.M(8.0f), f - ol.M(8.0f), (M2 - ol.O(0.33f)) + ol.M(8.0f), f + ol.M(8.0f));
            this.J.arcTo(rectF, -70.0f, 140.0f);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.y && drawable != this.E && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
