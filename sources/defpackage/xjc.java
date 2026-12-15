package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public class xjc extends View {
    public final TextPaint E;
    public tv9 F;
    public ValueAnimator G;
    public float H;
    public boolean I;
    public int J;
    public int K;
    public int L;
    public CharSequence M;
    public int N;
    public short O;
    public f73 P;
    public float Q;
    public int R;
    public boolean S;
    public StaticLayout T;
    public StaticLayout U;
    public StaticLayout V;
    public float W;
    public int a;
    public float a0;
    public String b;
    public float b0;
    public int c;
    public float c0;
    public final TextPaint d;
    public final Paint e;
    public final RectF f;
    public int h;
    public int n;
    public Drawable r;
    public StaticLayout s;
    public Drawable w;
    public StaticLayout x;
    public int y;

    public xjc(Context context) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new Paint(1);
        this.f = new RectF();
        TextPaint textPaint2 = new TextPaint(1);
        this.E = textPaint2;
        this.H = 1.0f;
        this.N = vxb.mf;
        this.O = (short) 150;
        this.Q = 18.0f;
        this.R = -1;
        this.b0 = 1.0f;
        this.c0 = 1.0f;
        textPaint.setTextSize(bm.M(13.0f));
        textPaint.setTypeface(bm.o());
        ms9.o(textPaint2, bm.M(15.0f));
    }

    public final void a(java.lang.CharSequence r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xjc.a(java.lang.CharSequence, boolean):void");
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        tv9 tv9Var = this.F;
        if (tv9Var != null) {
            tv9Var.setState(getDrawableState());
        }
    }

    public rxb getResourceProvider() {
        return null;
    }

    public float getTopOffset() {
        return 0.0f;
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        tv9 tv9Var = this.F;
        if (tv9Var != null) {
            tv9Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        float f3;
        float f4;
        float w;
        int i4;
        float f5;
        float w2;
        float f6;
        int i5;
        StaticLayout staticLayout = this.s;
        if (isEnabled()) {
            i = this.N;
        } else {
            i = vxb.s6;
        }
        int u0 = vxb.u0(i, getResourceProvider());
        int i6 = this.J;
        TextPaint textPaint = this.E;
        if (i6 != u0) {
            this.J = u0;
            textPaint.setColor(u0);
        }
        int u02 = vxb.u0(vxb.De, getResourceProvider());
        int i7 = this.K;
        TextPaint textPaint2 = this.d;
        if (i7 != u02) {
            this.K = u02;
            textPaint2.setColor(u02);
        }
        int u03 = vxb.u0(vxb.eg, getResourceProvider());
        int i8 = this.L;
        Paint paint = this.e;
        if (i8 != u03) {
            this.L = u03;
            paint.setColor(u03);
        }
        if (getParent() != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredWidth2 = (getMeasuredWidth() - measuredWidth) / 2;
            if (this.n != vxb.u0(this.N, getResourceProvider()) || this.F == null) {
                int M = bm.M(60.0f);
                int u04 = vxb.u0(this.N, getResourceProvider());
                this.n = u04;
                tv9 f0 = vxb.f0(M, 0, hp2.o(u04, 26));
                this.F = f0;
                f0.setCallback(this);
            }
            if (getLeft() + measuredWidth2 <= 0) {
                i5 = measuredWidth2 - bm.M(20.0f);
            } else {
                i5 = measuredWidth2;
            }
            int i9 = measuredWidth2 + measuredWidth;
            if (i9 > ((View) getParent()).getMeasuredWidth()) {
                i9 += bm.M(20.0f);
            }
            int i10 = measuredWidth / 2;
            this.F.setBounds(i5, (getMeasuredHeight() / 2) - i10, i9, (getMeasuredHeight() / 2) + i10);
            this.F.draw(canvas);
        }
        if (this.s != null) {
            canvas.save();
            if (this.H != 1.0f) {
                if (this.T != null) {
                    int alpha = textPaint.getAlpha();
                    float U1 = bm.U1(this.a0, this.y, this.H);
                    float measuredWidth3 = ((getMeasuredWidth() - U1) / 2.0f) - (this.h / 2.0f);
                    f = 2.0f;
                    float topOffset = getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2.0f);
                    float M2 = bm.M(this.Q);
                    f2 = 6.0f;
                    if (this.I) {
                        f6 = 1.0f;
                    } else {
                        f6 = -1.0f;
                    }
                    float f7 = M2 * f6;
                    canvas.save();
                    canvas.translate(measuredWidth3, topOffset);
                    this.T.draw(canvas);
                    canvas.clipRect(this.W - bm.M(1.0f), -bm.M(3.0f), U1 + bm.M(4.0f), bm.M(3.0f) + this.s.getHeight());
                    canvas.save();
                    canvas.translate(this.W, (-f7) * this.H);
                    float f8 = alpha;
                    textPaint.setAlpha((int) ((1.0f - this.H) * f8));
                    this.U.draw(canvas);
                    canvas.restore();
                    canvas.translate(this.W, (1.0f - this.H) * f7);
                    textPaint.setAlpha((int) (f8 * this.H));
                    this.V.draw(canvas);
                    textPaint.setAlpha(alpha);
                    canvas.restore();
                } else {
                    f = 2.0f;
                    f2 = 6.0f;
                    if (this.x != null) {
                        int alpha2 = textPaint.getAlpha();
                        canvas.save();
                        canvas.translate(((getMeasuredWidth() - this.x.getWidth()) / 2) - (this.h / 2), getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2));
                        Drawable drawable = this.w;
                        if (drawable != null) {
                            i3 = bm.M(3.0f) + (drawable.getIntrinsicWidth() / 2);
                        } else {
                            i3 = 0;
                        }
                        float f9 = i3;
                        if (this.I) {
                            f3 = -1.0f;
                        } else {
                            f3 = 1.0f;
                        }
                        canvas.translate(f9, f3 * bm.M(this.Q) * this.H);
                        Drawable drawable2 = this.w;
                        if (drawable2 != null) {
                            f4 = 3.0f;
                            drawable2.setBounds((-drawable2.getIntrinsicWidth()) - bm.M(6.0f), bm.M(1.0f) + ((this.s.getHeight() - this.w.getIntrinsicHeight()) / 2), -bm.M(6.0f), bm.M(1.0f) + ((this.w.getIntrinsicHeight() + this.s.getHeight()) / 2));
                            Drawable drawable3 = this.w;
                            float f10 = alpha2;
                            float f11 = this.b0;
                            if (f11 >= 1.0f) {
                                w2 = 1.0f - this.H;
                            } else {
                                w2 = ds1.w(this.c0, f11, 1.0f, 0.0f);
                            }
                            drawable3.setAlpha((int) (w2 * f10));
                            this.w.draw(canvas);
                        } else {
                            f4 = 3.0f;
                        }
                        if (this.R != -1 && isEnabled()) {
                            textPaint.setColor(vxb.u0(this.R, getResourceProvider()));
                        }
                        float f12 = alpha2;
                        float f13 = this.b0;
                        if (f13 >= 1.0f) {
                            w = 1.0f - this.H;
                        } else {
                            w = ds1.w(this.c0, f13, 1.0f, 0.0f);
                        }
                        textPaint.setAlpha((int) (w * f12));
                        this.x.draw(canvas);
                        if (this.R != -1) {
                            textPaint.setColor(this.J);
                        }
                        canvas.restore();
                        canvas.save();
                        canvas.translate(((getMeasuredWidth() - this.y) / 2) - (this.h / 2), getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2));
                        Drawable drawable4 = this.r;
                        if (drawable4 != null) {
                            i4 = bm.M(f4) + (drawable4.getIntrinsicWidth() / 2);
                        } else {
                            i4 = 0;
                        }
                        float f14 = i4;
                        if (this.I) {
                            f5 = 1.0f;
                        } else {
                            f5 = -1.0f;
                        }
                        canvas.translate(f14, (1.0f - this.H) * f5 * bm.M(this.Q));
                        Drawable drawable5 = this.r;
                        if (drawable5 != null) {
                            drawable5.setBounds((-drawable5.getIntrinsicWidth()) - bm.M(6.0f), bm.M(1.0f) + ((this.s.getHeight() - this.r.getIntrinsicHeight()) / 2), -bm.M(6.0f), bm.M(1.0f) + ((this.r.getIntrinsicHeight() + this.s.getHeight()) / 2));
                            this.r.setAlpha((int) (this.H * f12));
                            this.r.draw(canvas);
                        }
                        textPaint.setAlpha((int) (f12 * this.H));
                        this.s.draw(canvas);
                        canvas.restore();
                        textPaint.setAlpha(alpha2);
                    }
                }
                canvas.restore();
            } else {
                f = 2.0f;
                f2 = 6.0f;
            }
            this.R = -1;
            int measuredWidth4 = ((getMeasuredWidth() - this.y) / 2) - (this.h / 2);
            Drawable drawable6 = this.r;
            if (drawable6 != null) {
                i2 = bm.M(3.0f) + (drawable6.getIntrinsicWidth() / 2);
            } else {
                i2 = 0;
            }
            canvas.translate(measuredWidth4 + i2, getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2));
            Drawable drawable7 = this.r;
            if (drawable7 != null) {
                drawable7.setBounds((-drawable7.getIntrinsicWidth()) - bm.M(f2), bm.M(1.0f) + ((this.s.getHeight() - this.r.getIntrinsicHeight()) / 2), -bm.M(f2), bm.M(1.0f) + ((this.r.getIntrinsicHeight() + this.s.getHeight()) / 2));
                this.r.setAlpha(255);
                this.r.draw(canvas);
            }
            this.s.draw(canvas);
            canvas.restore();
        } else {
            f = 2.0f;
            f2 = 6.0f;
        }
        if (this.b != null && staticLayout != null) {
            int ceil = (int) Math.ceil(staticLayout.getLineWidth(0));
            int M3 = bm.M(f2) + ((((getMeasuredWidth() - ceil) / 2) + ceil) - (this.h / 2));
            float M4 = bm.M(10.0f) + (getMeasuredHeight() / 2);
            RectF rectF = this.f;
            rectF.set(M3, (getMeasuredHeight() / 2) - bm.M(10.0f), M3 + this.h, M4);
            canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), paint);
            canvas.drawText(this.b, rectF.centerX() - (this.c / f), rectF.top + bm.M(14.5f), textPaint2);
        }
    }

    public void setCounter(int i) {
        if (this.a != i) {
            this.a = i;
            if (i == 0) {
                this.b = null;
                this.h = 0;
            } else {
                String p0 = bm.p0(i, 0);
                this.b = p0;
                this.c = (int) Math.ceil(this.d.measureText(p0));
                int max = Math.max(bm.M(20.0f), bm.M(12.0f) + this.c);
                if (this.h != max) {
                    this.h = max;
                }
            }
            invalidate();
        }
    }

    public void setReplaceOutEnd(float f) {
        this.b0 = f;
    }

    public void setRollChangedWords(boolean z) {
        this.S = z;
    }

    public void setText(CharSequence charSequence) {
        Typeface o = bm.o();
        TextPaint textPaint = this.E;
        textPaint.setTypeface(o);
        this.y = (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint));
        this.r = null;
        this.s = new StaticLayout(charSequence, textPaint, this.y, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        setContentDescription(charSequence);
        invalidate();
    }

    public void setTextColorKey(int i) {
        ValueAnimator valueAnimator;
        if (this.N != i && (valueAnimator = this.G) != null && valueAnimator.isRunning() && this.x != null) {
            this.R = this.N;
        }
        this.N = i;
        invalidate();
    }

    public void setTextInfo(CharSequence charSequence) {
        TextPaint textPaint = this.E;
        textPaint.setTypeface(null);
        this.y = (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint));
        this.r = null;
        this.s = new StaticLayout(charSequence, textPaint, this.y + 1, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        setContentDescription(charSequence);
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        tv9 tv9Var = this.F;
        if (tv9Var != null) {
            if (tv9Var != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
