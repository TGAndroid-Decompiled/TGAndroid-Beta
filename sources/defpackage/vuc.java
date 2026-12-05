package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.view.MotionEvent;
import android.view.View;
public final class vuc extends View {
    public ValueAnimator E;
    public final brc F;
    public ValueAnimator G;
    public float H;
    public float I;
    public float J;
    public u89 a;
    public u89 b;
    public u89 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path h;
    public final int n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public uuc y;

    public vuc(Context context, brc brcVar) {
        super(context);
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        this.h = new Path();
        int M = pl.M(26.0f);
        this.n = M;
        this.r = M;
        this.s = 0;
        this.w = false;
        this.x = 0;
        this.H = 1.0f;
        this.F = brcVar;
        brcVar.a(this);
        setLayerType(1, null);
        paint2.setColor(-1);
        paint.setColor(-16777216);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint3.setColor(-16777216);
        paint3.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP));
        paint3.setAlpha(35);
    }

    private void setPressedBtn(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.H;
        if (z) {
            f = 0.8f;
        } else {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.G = ofFloat;
        ofFloat.addUpdateListener(new suc(this, (byte) 0));
        this.G.setDuration(150L);
        this.G.start();
    }

    public final void a(int i, boolean z, boolean z2) {
        ValueAnimator ofInt;
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.E.removeAllUpdateListeners();
            this.E.cancel();
            z2 = false;
        }
        int i2 = this.n;
        if (z2) {
            u89 u89Var = this.c;
            ValueAnimator valueAnimator2 = this.E;
            if (u89Var != null) {
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllUpdateListeners();
                    this.E.cancel();
                }
                if (z) {
                    ofInt = ValueAnimator.ofInt(20, 100);
                } else {
                    ofInt = ValueAnimator.ofInt(100, 20);
                }
                this.E = ofInt;
                ofInt.addUpdateListener(new suc(this, (byte) 1));
                this.E.setDuration(200L);
                this.E.start();
                if (i == 2) {
                    this.c.J(0, false, false);
                    this.c.start();
                }
            } else {
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllUpdateListeners();
                    this.E.cancel();
                }
                ValueAnimator ofInt2 = ValueAnimator.ofInt(0, i2);
                this.E = ofInt2;
                if (z) {
                    this.r = i2;
                    ofInt2.addUpdateListener(new suc(this, (byte) 2));
                    this.E.addListener(new tuc(this, (byte) 0));
                    this.E.setDuration(200L);
                    this.E.start();
                    this.b.J(0, false, false);
                    this.b.start();
                } else {
                    this.s = i2;
                    ofInt2.addUpdateListener(new suc(this, (byte) 3));
                    this.E.setDuration(200L);
                    this.E.addListener(new tuc(this, (byte) 1));
                    this.E.start();
                }
            }
        } else if (z) {
            this.s = i2;
            this.r = 0;
            this.x = 100;
            if (i == 3 || i == 1) {
                u89 u89Var2 = this.b;
                u89Var2.J(u89Var2.e[0] - 1, false, false);
            }
        } else {
            this.s = 0;
            this.r = i2;
            this.x = 20;
        }
        this.w = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        canvas.save();
        float f = this.H;
        canvas.scale(f, f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) ((View) getParent()).getParent()).getY() + getY();
        brc brcVar = this.F;
        int i3 = brcVar.g;
        Paint paint = brcVar.j;
        rp rpVar = brcVar.a;
        float f2 = brcVar.g;
        float f3 = 1.12f * f2;
        float f4 = -x;
        float f5 = -y;
        rpVar.l(f4 - ((f3 - brcVar.f) / 2.0f), f5 - ((f3 - f2) / 2.0f), (i3 * 1.12f) / ((Bitmap) rpVar.c).getHeight(), brcVar.h);
        brcVar.c.j(f4, f5, brcVar.f - x, brcVar.g - y);
        u89 u89Var = this.c;
        Paint paint2 = this.e;
        Paint paint3 = this.d;
        int i4 = this.n;
        if (u89Var != null) {
            if (this.x > 20) {
                Paint paint4 = this.f;
                paint4.setAlpha((int) ((i2 * 35) / 100.0f));
                paint2.setAlpha((int) ((this.x * 255) / 100.0f));
                canvas.drawCircle(width, height, i4, paint2);
                this.c.m(canvas, paint3, false, 0L, 0);
                this.c.m(canvas, paint4, false, 0L, 0);
                return;
            }
            float f6 = i4;
            if (!brcVar.i) {
                paint = (Paint) rpVar.a;
            }
            canvas.drawCircle(width, height, f6, paint);
            if (brcVar.e) {
                canvas.drawCircle(width, height, f6, (Paint) brcVar.c.a);
            }
            this.c.draw(canvas);
        } else if (this.b != null && this.a != null) {
            int i5 = this.r;
            if (i5 == i4 && this.s == 0) {
                z = true;
            } else {
                z = false;
            }
            int i6 = this.s;
            if (i6 == i4 && i5 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i6 == i4 && i5 > 0 && i5 != i4) {
                canvas.drawCircle(width, height, i6, paint2);
                canvas.drawCircle(width, height, this.r, paint3);
                this.b.setAlpha(255);
                i = i4;
                this.b.m(canvas, paint3, false, 0L, 0);
                this.b.setAlpha(35);
                this.b.draw(canvas);
                this.h.reset();
                this.h.addCircle(width, height, this.r, Path.Direction.CW);
                canvas.clipPath(this.h);
                canvas.drawCircle(width, height, this.r, paint3);
            } else {
                i = i4;
            }
            if (z || this.r > 0) {
                float f7 = this.r;
                if (!brcVar.i) {
                    paint = (Paint) rpVar.a;
                }
                canvas.drawCircle(width, height, f7, paint);
                if (brcVar.e) {
                    canvas.drawCircle(width, height, this.r, (Paint) brcVar.c.a);
                }
                this.a.draw(canvas);
            }
            if (z2 || (this.s > 0 && this.r == i)) {
                this.h.reset();
                this.h.addCircle(width, height, this.s, Path.Direction.CW);
                canvas.clipPath(this.h);
                canvas.drawCircle(width, height, this.s, paint2);
                this.b.setAlpha(255);
                this.b.m(canvas, paint3, false, 0L, 0);
                this.b.setAlpha(35);
                this.b.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        uuc uucVar;
        int action = motionEvent.getAction();
        if (action != 0) {
            boolean z2 = false;
            if (action != 1) {
                if (action == 3) {
                    setPressedBtn(false);
                    return true;
                }
            } else {
                setPressedBtn(false);
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float f = this.I;
                float f2 = this.J;
                float abs = Math.abs(f - x);
                float abs2 = Math.abs(f2 - y);
                if (abs <= pl.M(48.0f) && abs2 <= pl.M(48.0f)) {
                    int i = this.r;
                    int i2 = this.n;
                    if (i == i2 && this.s == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.s == i2 && i == 0) {
                        z2 = true;
                    }
                    if ((z || z2) && (uucVar = this.y) != null) {
                        uucVar.c(this);
                    }
                }
            }
            return true;
        }
        setPressedBtn(true);
        this.I = motionEvent.getX();
        this.J = motionEvent.getY();
        return true;
    }

    public void setOnBtnClickedListener(uuc uucVar) {
        this.y = uucVar;
    }
}
