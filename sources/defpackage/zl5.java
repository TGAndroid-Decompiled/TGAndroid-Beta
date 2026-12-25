package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class zl5 extends FrameLayout implements w6c, zn5 {
    public int H;
    public final TextPaint I;
    public final fl1 J;
    public float K;
    public boolean L;
    public ao5 M;
    public final ho5 N;
    public boolean O;
    public int P;
    public int Q;
    public ValueAnimator R;
    public boolean S;
    public final am5 T;
    public final le0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final yg0 d;
    public long e;
    public eh2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public um5 w;
    public String x;
    public String y;

    public zl5(am5 am5Var, Context context) {
        super(context);
        this.T = am5Var;
        le0 le0Var = new le0((z6c) null);
        this.a = le0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        this.N = new ho5(cn.M(26.0f), cn.M(29.0f));
        le0Var.s((int) (cn.M(18.0f) / 1.15f));
        yg0 yg0Var = new yg0(context);
        this.d = yg0Var;
        yg0Var.setRoundRadius(cn.M(20.0f));
        addView(yg0Var, eff.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(d7c.v0(null, d7c.ch, false));
        paint2.setColor(d7c.v0(null, d7c.Zg, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(cn.M(2.0f));
        textPaint.setColor(-1);
        fl1 fl1Var = new fl1((byte) 2, context, this);
        this.J = fl1Var;
        fl1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(fl1Var, eff.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.K != f) {
            this.K = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override
    public final void a() {
        this.N.e(this, this.M.e);
        f(true);
    }

    public final void b(boolean z) {
        am5 am5Var = this.T;
        ul5 ul5Var = am5Var.r;
        if (!ul5Var.L) {
            um5 um5Var = this.w;
            if (z) {
                if (um5Var == null) {
                    this.w = um5.c(am5Var.h, am5Var.n, null, this, null, this.f, am5Var.c, ul5Var);
                    return;
                }
                return;
            }
            if (um5Var != null) {
                um5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = k09.E(24.0f, getMeasuredWidth() - this.H, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.I;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, cn.M(22.0f) + E, cn.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, cn.M(53.0f));
            fl1 fl1Var = this.J;
            if (fl1Var.getDrawable() != null) {
                fl1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                fl1Var.draw(canvas);
                fl1Var.getDrawable().setAlpha(255);
            }
            canvas.restore();
        }
    }

    public final void d(android.graphics.Canvas r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zl5.d(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        um5 um5Var = this.w;
        if (um5Var != null && !um5Var.b && !um5Var.r && um5Var.w && um5Var.a.d.c.S && um5Var.getAlpha() == 1.0f && !this.T.r.u4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = cn.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, cn.M(13.0f), cn.M(13.0f), this.n);
            d(canvas);
        }
        yg0 yg0Var = this.d;
        float x = yg0Var.getX() + (yg0Var.getMeasuredWidth() / 2);
        float y = yg0Var.getY() + (yg0Var.getMeasuredHeight() / 2);
        ho5 ho5Var = this.N;
        ho5Var.f();
        ho5Var.a(canvas, x, y, this);
        float M = cn.M(46.0f) / cn.M(40.0f);
        float f = this.s;
        float f2 = (f * 1.0f) + ((1.0f - f) * M);
        yg0Var.setScaleX(ho5Var.b() * f2);
        yg0Var.setScaleY(ho5Var.b() * f2);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.J) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(eh2 eh2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        boolean z;
        float f;
        this.f = eh2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long F1 = qh7.F1(groupCallParticipant.peer);
        this.e = F1;
        int i = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
        am5 am5Var = this.T;
        int i2 = am5Var.d;
        yg0 yg0Var = this.d;
        le0 le0Var = this.a;
        boolean z2 = true;
        if (i > 0) {
            TLRPC.User b2 = cq7.w1(k5.a(i2).a).b2(Long.valueOf(this.e));
            this.b = b2;
            this.c = null;
            le0Var.q(b2);
            this.y = lvc.k(this.b, true);
            yg0Var.getImageReceiver().d = i2;
            yg0Var.m(tz5.l(yuc.w0, 1, this.b), "50_50", le0Var, this.b);
        } else {
            TLRPC.Chat O0 = cq7.w1(k5.a(i2).a).O0(Long.valueOf(-this.e));
            this.c = O0;
            this.b = null;
            le0Var.p(O0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                yg0Var.getImageReceiver().d = i2;
                yg0Var.m(tz5.a(1, this.c), "50_50", le0Var, this.c);
            }
        }
        boolean z3 = false;
        if (j == this.e) {
            z = true;
        } else {
            z = false;
        }
        pj5 pj5Var = am5Var.n;
        if (eh2Var == null) {
            if (pj5Var.d != qh7.F1(groupCallParticipant.peer)) {
                z2 = false;
            }
            this.L = z2;
            z3 = z2;
        } else {
            eh2 eh2Var2 = pj5Var.e;
            if (eh2Var2 != null) {
                z3 = eh2Var2.equals(eh2Var);
                this.L = z3;
            } else {
                this.L = false;
            }
        }
        if (!z) {
            if (z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            setSelectedProgress(f);
        }
        ao5 ao5Var = this.M;
        if (ao5Var != null) {
            ao5Var.h = groupCallParticipant;
            ao5Var.c(z);
            f(z);
        }
    }

    public final void f(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zl5.f(boolean):void");
    }

    public yg0 getAvatarImageView() {
        return this.d;
    }

    public TLRPC.GroupCallParticipant getParticipant() {
        return this.h;
    }

    public long getPeerId() {
        return this.e;
    }

    public float getProgressToFullscreen() {
        return this.s;
    }

    public um5 getRenderer() {
        return this.w;
    }

    public eh2 getVideoParticipant() {
        return this.f;
    }

    @Override
    public final void invalidate() {
        if (this.S) {
            return;
        }
        this.S = true;
        super.invalidate();
        um5 um5Var = this.w;
        if (um5Var != null) {
            um5Var.invalidate();
        } else {
            this.T.n.invalidate();
        }
        this.S = false;
    }

    @Override
    public final void onAttachedToWindow() {
        ao5 ao5Var;
        super.onAttachedToWindow();
        am5 am5Var = this.T;
        ul5 ul5Var = am5Var.r;
        if (am5Var.s && this.f != null) {
            b(true);
        }
        this.O = true;
        if (ul5Var.k4.size() > 0) {
            ao5Var = (ao5) pl4.n(1, ul5Var.k4);
            this.M = ao5Var;
        } else {
            ao5Var = new ao5();
            this.M = ao5Var;
        }
        ao5Var.g = this;
        ao5Var.c = this.J;
        ao5Var.c(false);
        ao5 ao5Var2 = this.M;
        ao5Var2.h = this.h;
        ao5Var2.c(false);
        f(false);
        boolean z = this.M.e;
        ho5 ho5Var = this.N;
        ho5Var.e(this, z);
        if (!this.M.e) {
            ho5Var.c(0.0d);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.O = false;
        ao5 ao5Var = this.M;
        if (ao5Var != null) {
            this.T.r.k4.add(ao5Var);
            ao5 ao5Var2 = this.M;
            ao5Var2.c = null;
            ao5Var2.c(false);
            this.M.b();
        }
        this.M = null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextPaint textPaint = this.I;
        textPaint.setTextSize(cn.M(12.0f));
        if (this.y != null) {
            int min = (int) Math.min(cn.M(46.0f), textPaint.measureText(this.y));
            this.H = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(80.0f), 1073741824));
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        ao5 ao5Var = this.M;
        if (ao5Var != null) {
            ao5Var.a(d);
        }
        this.N.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            Paint paint = this.n;
            yg0 yg0Var = this.d;
            if (i == 0) {
                yg0Var.setTranslationY(0.0f);
                yg0Var.setScaleX(1.0f);
                yg0Var.setScaleY(1.0f);
                paint.setAlpha(255);
                invalidate();
                um5 um5Var = this.w;
                if (um5Var != null) {
                    um5Var.invalidate();
                    return;
                }
                return;
            }
            float measuredHeight = ((yg0Var.getMeasuredHeight() / 2.0f) + yg0Var.getTop()) - (getMeasuredHeight() / 2.0f);
            float f2 = 1.0f - f;
            float f3 = 1.0f * f;
            float M = f3 + ((cn.M(46.0f) / cn.M(40.0f)) * f2);
            yg0Var.setTranslationY((-measuredHeight) * f2);
            yg0Var.setScaleX(M);
            yg0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            um5 um5Var2 = this.w;
            if (um5Var2 != null) {
                um5Var2.invalidate();
            }
        }
    }

    public void setRenderer(um5 um5Var) {
        this.w = um5Var;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(d7c.v0(null, d7c.ch, false));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
