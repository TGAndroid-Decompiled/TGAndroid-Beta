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
public class zqa extends View {
    public final hn E;
    private final Path F;
    private final Path G;
    private final Path H;
    private final Path I;
    private final Path J;
    public final mm K;
    public final mm L;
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
    public final mm f;
    public ngc h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final hn y;

    public zqa(Context context, int i) {
        super(context);
        this.b = 0.0f;
        this.c = 1.0f;
        v43 v43Var = v43.h;
        this.f = new mm(this, 0L, 320L, v43Var);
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
        hn hnVar = new hn(false, true, true);
        this.y = hnVar;
        this.F = new Path();
        this.G = new Path();
        this.H = new Path();
        this.I = new Path();
        this.J = new Path();
        this.K = new mm(this, 0L, 350L, v43Var);
        this.L = new mm(this, 0L, 350L, v43Var);
        this.R = new TextPaint(1);
        this.a = i;
        hnVar.x(hl.o());
        hnVar.n(0.3f, 40L, v43Var);
        hnVar.setCallback(this);
        hnVar.u(-1);
        Point point = hl.q;
        hnVar.N = point.x;
        if (i == 0) {
            hnVar.w(hl.M(15.0f));
            this.E = null;
            paint2.setColor(-1);
            paint3.setColor(-1);
            paint4.setColor(-1);
            paint5.setColor(-1);
            paint5.setStyle(Paint.Style.STROKE);
            paint5.setStrokeCap(Paint.Cap.ROUND);
        } else {
            hnVar.w(hl.M(14.0f));
            hnVar.b = 5;
            hn hnVar2 = new hn(false, true, true);
            this.E = hnVar2;
            hnVar2.N = point.x;
            hnVar2.w(hl.M(14.0f));
            hnVar2.x(hl.o());
            hnVar2.n(0.3f, 40L, v43Var);
            hnVar2.setCallback(this);
            hnVar2.u(-1);
            if (i == 1) {
                hnVar2.t(xd6.M0(2131750643, null), true, true);
            } else if (i == 2) {
                hnVar2.t(xd6.M0(2131750644, null), true, true);
            } else if (i == 3) {
                hnVar2.t(xd6.M0(2131742504, null), true, true);
            }
        }
        hnVar.t("", true, true);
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
        hn hnVar = this.y;
        if (!TextUtils.equals(hnVar.i, str)) {
            hnVar.a();
            if (this.e) {
                j = 320;
            } else {
                j = 40;
            }
            hnVar.n(0.3f, j, v43.h);
            hnVar.t(str, true, true);
        }
        if (this.a == 1) {
            this.n.setColor(sl4.f(f));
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
        RectF rectF = hl.P;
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
        hn hnVar = this.y;
        if (b == 0) {
            hnVar.setBounds(hl.M(42.0f), -hl.M(1.0f), this.P, this.Q - hl.M(1.0f));
            hnVar.draw(canvas);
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
            canvas.translate((1.0f - d2) * (-hl.O(0.33f)), 0.0f);
            Paint paint = this.w;
            paint.setAlpha((int) (d2 * 255.0f));
            canvas.drawPath(this.I, paint);
            canvas.restore();
            if (d > 0.5d) {
                z2 = true;
            }
            float d3 = this.L.d(z2);
            canvas.save();
            canvas.translate((1.0f - d3) * (-hl.O(0.66f)), 0.0f);
            Paint paint2 = this.x;
            paint2.setAlpha((int) (d3 * 255.0f));
            canvas.drawPath(this.J, paint2);
            canvas.restore();
        } else {
            int c = (this.P - ((int) hnVar.c())) - hl.M(6.0f);
            int M = this.Q - hl.M(1.0f);
            hn hnVar2 = this.E;
            hnVar2.setBounds(hl.M(12.33f), -hl.M(1.0f), c, M);
            hnVar2.draw(canvas);
            hnVar.setBounds(this.P - hl.M(111.0f), -hl.M(1.0f), this.P - hl.M(11.0f), this.Q - hl.M(1.0f));
            hnVar.draw(canvas);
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
                f = se4.A(f2, f3, this.d, f3);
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
                f4 = se4.A(f5, f6, i, f6);
            }
            if (z) {
                if ((f4 <= f6 && f > f4) || (f4 >= f5 && f < f4)) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                } else if (Math.floor(f * 5.0f) != Math.floor(5.0f * f4)) {
                    hl.X3(this);
                }
            }
            d(f4);
            ngc ngcVar = this.h;
            if (ngcVar != null) {
                ngcVar.a(Float.valueOf(f4));
            }
        }
        this.M = x;
        return true;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        this.O = hl.M(12.0f);
        TextPaint textPaint = this.R;
        textPaint.setTextSize(hl.M(16.0f));
        this.y.w(hl.M(15.0f));
        int i3 = this.S;
        byte b = this.a;
        if (i3 > 0) {
            this.P = i3;
            M = hl.M(48.0f);
            this.Q = M;
        } else if (b == 0) {
            this.P = (int) Math.min(textPaint.measureText(xd6.M0(2131744369, null)) + hl.M(88.0f), View.MeasureSpec.getSize(i));
            M = hl.M(48.0f);
            this.Q = M;
        } else {
            this.P = hl.M(190.0f);
            M = hl.M(44.0f);
            this.Q = M;
        }
        setMeasuredDimension(this.P, M);
        if (b == 0) {
            float M2 = hl.M(25.0f);
            float f = this.Q / 2.0f;
            this.r.setPathEffect(new CornerPathEffect(hl.O(1.33f)));
            this.G.rewind();
            this.G.moveTo(M2 - hl.O(8.66f), f - hl.O(2.9f));
            this.G.lineTo(M2 - hl.O(3.0f), f - hl.O(2.9f));
            this.G.lineTo(M2 - hl.O(3.0f), hl.O(2.9f) + f);
            this.G.lineTo(M2 - hl.O(8.66f), hl.O(2.9f) + f);
            this.G.close();
            this.s.setPathEffect(new CornerPathEffect(hl.O(2.66f)));
            this.H.rewind();
            this.H.moveTo(M2 - hl.O(7.5f), f);
            this.H.lineTo(M2, f - hl.O(7.33f));
            this.H.lineTo(M2, hl.O(7.33f) + f);
            this.H.close();
            this.I.rewind();
            RectF rectF = hl.P;
            rectF.set((M2 - hl.O(0.33f)) - hl.M(4.33f), f - hl.M(4.33f), (M2 - hl.O(0.33f)) + hl.M(4.33f), hl.M(4.33f) + f);
            this.I.arcTo(rectF, -60.0f, 120.0f);
            this.I.close();
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = this.x;
            paint.setStyle(style);
            paint.setStrokeWidth(hl.M(2.0f));
            this.J.rewind();
            rectF.set((M2 - hl.O(0.33f)) - hl.M(8.0f), f - hl.M(8.0f), (M2 - hl.O(0.33f)) + hl.M(8.0f), f + hl.M(8.0f));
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
