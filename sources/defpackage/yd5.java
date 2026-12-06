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
public final class yd5 extends FrameLayout implements kvb, zf5 {
    public int E;
    public final TextPaint F;
    public final kj1 G;
    public float H;
    public boolean I;
    public ag5 J;
    public final hg5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final zd5 Q;
    public final uc0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final gf0 d;
    public long e;
    public re2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public te5 w;
    public String x;
    public String y;

    public yd5(zd5 zd5Var, Context context) {
        super(context);
        this.Q = zd5Var;
        uc0 uc0Var = new uc0((nvb) null);
        this.a = uc0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new hg5(ul.M(26.0f), ul.M(29.0f));
        uc0Var.s((int) (ul.M(18.0f) / 1.15f));
        gf0 gf0Var = new gf0(context);
        this.d = gf0Var;
        gf0Var.setRoundRadius(ul.M(20.0f));
        addView(gf0Var, n0f.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(svb.x0(null, svb.ih, false));
        paint2.setColor(svb.x0(null, svb.fh, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(ul.M(2.0f));
        textPaint.setColor(-1);
        kj1 kj1Var = new kj1((byte) 2, context, this);
        this.G = kj1Var;
        kj1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(kj1Var, n0f.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.H != f) {
            this.H = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override
    public final void a() {
        this.K.e(this, this.J.e);
        f(true);
    }

    public final void b(boolean z) {
        zd5 zd5Var = this.Q;
        td5 td5Var = zd5Var.r;
        if (!td5Var.I) {
            te5 te5Var = this.w;
            if (z) {
                if (te5Var == null) {
                    this.w = te5.c(zd5Var.h, zd5Var.n, null, this, null, this.f, zd5Var.c, td5Var);
                    return;
                }
                return;
            }
            if (te5Var != null) {
                te5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = er8.E(24.0f, getMeasuredWidth() - this.E, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.F;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, ul.M(22.0f) + E, ul.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, ul.M(53.0f));
            kj1 kj1Var = this.G;
            if (kj1Var.getDrawable() != null) {
                kj1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                kj1Var.draw(canvas);
                kj1Var.getDrawable().setAlpha(255);
            }
            canvas.restore();
        }
    }

    public final void d(android.graphics.Canvas r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd5.d(android.graphics.Canvas):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        te5 te5Var = this.w;
        if (te5Var != null && !te5Var.b && !te5Var.r && te5Var.w && te5Var.a.d.c.P && te5Var.getAlpha() == 1.0f && !this.Q.r.r4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = ul.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, ul.M(13.0f), ul.M(13.0f), this.n);
            d(canvas);
        }
        gf0 gf0Var = this.d;
        float x = gf0Var.getX() + (gf0Var.getMeasuredWidth() / 2);
        float y = gf0Var.getY() + (gf0Var.getMeasuredHeight() / 2);
        hg5 hg5Var = this.K;
        hg5Var.f();
        hg5Var.a(canvas, x, y, this);
        float M = ul.M(46.0f) / ul.M(40.0f);
        float f = this.s;
        float f2 = (f * 1.0f) + ((1.0f - f) * M);
        gf0Var.setScaleX(hg5Var.b() * f2);
        gf0Var.setScaleY(hg5Var.b() * f2);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.G) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(re2 re2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        boolean z;
        float f;
        this.f = re2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long C1 = k97.C1(groupCallParticipant.peer);
        this.e = C1;
        int i = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        zd5 zd5Var = this.Q;
        int i2 = zd5Var.d;
        gf0 gf0Var = this.d;
        uc0 uc0Var = this.a;
        boolean z2 = true;
        if (i > 0) {
            TLRPC.User X1 = qh7.s1(k5.a(i2).a).X1(Long.valueOf(this.e));
            this.b = X1;
            this.c = null;
            uc0Var.q(X1);
            this.y = ijc.k(this.b, true);
            gf0Var.getImageReceiver().d = i2;
            gf0Var.n(sr5.l(uic.t0, 1, this.b), "50_50", uc0Var, this.b);
        } else {
            TLRPC.Chat M0 = qh7.s1(k5.a(i2).a).M0(Long.valueOf(-this.e));
            this.c = M0;
            this.b = null;
            uc0Var.p(M0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                gf0Var.getImageReceiver().d = i2;
                gf0Var.n(sr5.a(1, this.c), "50_50", uc0Var, this.c);
            }
        }
        boolean z3 = false;
        if (j == this.e) {
            z = true;
        } else {
            z = false;
        }
        ob5 ob5Var = zd5Var.n;
        if (re2Var == null) {
            if (ob5Var.d != k97.C1(groupCallParticipant.peer)) {
                z2 = false;
            }
            this.I = z2;
            z3 = z2;
        } else {
            re2 re2Var2 = ob5Var.e;
            if (re2Var2 != null) {
                z3 = re2Var2.equals(re2Var);
                this.I = z3;
            } else {
                this.I = false;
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
        ag5 ag5Var = this.J;
        if (ag5Var != null) {
            ag5Var.h = groupCallParticipant;
            ag5Var.c(z);
            f(z);
        }
    }

    public final void f(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd5.f(boolean):void");
    }

    public gf0 getAvatarImageView() {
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

    public te5 getRenderer() {
        return this.w;
    }

    public re2 getVideoParticipant() {
        return this.f;
    }

    @Override
    public final void invalidate() {
        if (this.P) {
            return;
        }
        this.P = true;
        super.invalidate();
        te5 te5Var = this.w;
        if (te5Var != null) {
            te5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override
    public final void onAttachedToWindow() {
        ag5 ag5Var;
        super.onAttachedToWindow();
        zd5 zd5Var = this.Q;
        td5 td5Var = zd5Var.r;
        if (zd5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (td5Var.h4.size() > 0) {
            ag5Var = (ag5) xg4.l(1, td5Var.h4);
            this.J = ag5Var;
        } else {
            ag5Var = new ag5();
            this.J = ag5Var;
        }
        ag5Var.g = this;
        ag5Var.c = this.G;
        ag5Var.c(false);
        ag5 ag5Var2 = this.J;
        ag5Var2.h = this.h;
        ag5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        hg5 hg5Var = this.K;
        hg5Var.e(this, z);
        if (!this.J.e) {
            hg5Var.c(0.0d);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        ag5 ag5Var = this.J;
        if (ag5Var != null) {
            this.Q.r.h4.add(ag5Var);
            ag5 ag5Var2 = this.J;
            ag5Var2.c = null;
            ag5Var2.c(false);
            this.J.b();
        }
        this.J = null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextPaint textPaint = this.F;
        textPaint.setTextSize(ul.M(12.0f));
        if (this.y != null) {
            int min = (int) Math.min(ul.M(46.0f), textPaint.measureText(this.y));
            this.E = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(80.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(80.0f), 1073741824));
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        ag5 ag5Var = this.J;
        if (ag5Var != null) {
            ag5Var.a(d);
        }
        this.K.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            Paint paint = this.n;
            gf0 gf0Var = this.d;
            if (i == 0) {
                gf0Var.setTranslationY(0.0f);
                gf0Var.setScaleX(1.0f);
                gf0Var.setScaleY(1.0f);
                paint.setAlpha(255);
                invalidate();
                te5 te5Var = this.w;
                if (te5Var != null) {
                    te5Var.invalidate();
                    return;
                }
                return;
            }
            float measuredHeight = ((gf0Var.getMeasuredHeight() / 2.0f) + gf0Var.getTop()) - (getMeasuredHeight() / 2.0f);
            float f2 = 1.0f - f;
            float f3 = 1.0f * f;
            float M = f3 + ((ul.M(46.0f) / ul.M(40.0f)) * f2);
            gf0Var.setTranslationY((-measuredHeight) * f2);
            gf0Var.setScaleX(M);
            gf0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            te5 te5Var2 = this.w;
            if (te5Var2 != null) {
                te5Var2.invalidate();
            }
        }
    }

    public void setRenderer(te5 te5Var) {
        this.w = te5Var;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(svb.x0(null, svb.ih, false));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
