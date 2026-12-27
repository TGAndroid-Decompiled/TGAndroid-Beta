package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class zba extends View {
    public boolean H;
    public yba I;
    public avb J;
    public Object K;
    public uud L;
    public String M;
    public final int[] N;
    public final int[] O;
    public boolean P;
    public final int a;
    public final utb b;
    public vtb c;
    public final go d;
    public final RectF e;
    public final RectF f;
    public final ImageReceiver h;
    public boolean n;
    public eod r;
    public eod s;
    private final Path w;
    public final Paint x;
    public final p71 y;

    public zba(Activity activity, int i, utb utbVar) {
        super(activity);
        this.d = new go(this, 0L, 320L, d93.h);
        this.e = new RectF();
        this.f = new RectF();
        this.h = new ImageReceiver(this);
        this.w = new Path();
        this.x = new Paint(1);
        this.y = new p71(this);
        this.N = new int[2];
        this.O = new int[2];
        this.a = i;
        this.b = utbVar;
    }

    public final void a() {
        yba ybaVar = this.I;
        if (ybaVar == null) {
            return;
        }
        this.r = new eod(ybaVar.b(), 16.0f, an.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.I.a());
        if (spannableStringBuilder.toString().contains(">")) {
            spannableStringBuilder.clear();
            spannableStringBuilder.append((CharSequence) an.I2(this.I.a(), false));
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) ">");
            hr2 hr2Var = new hr2(2131232728, 0);
            hr2Var.L = 1.25f;
            hr2Var.M = 1.25f;
            spannableStringBuilder.setSpan(hr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        this.s = new eod(spannableStringBuilder, 14.0f, null);
        this.I.d(this.h);
        this.n = true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        Object obj;
        int[] iArr;
        int[] iArr2;
        float e = this.d.e(this.H);
        eod eodVar = this.r;
        if (eodVar != null && this.s != null && e > 0.0f) {
            eodVar.p = getWidth() * 0.7f;
            this.s.p = getWidth() * 0.7f;
            float M = an.M(5.0f);
            float M2 = an.M(10.0f);
            float M3 = an.M(32.0f);
            float M4 = an.M(2.0f);
            float M5 = an.M(11.0f);
            float min = Math.min(an.M(200.0f), getWidth() * 0.8f);
            if (this.n) {
                f = M5 + M3 + M5;
            } else {
                f = 0.0f;
            }
            float max = Math.max(min, Math.max(this.r.c, this.s.c) + f + M + an.M(15.0f) + M);
            if (this.n) {
                f2 = M3;
            } else {
                f2 = 0.0f;
            }
            float max2 = Math.max(f2, this.s.h() + this.r.h() + M4) + M2 + M2;
            float V1 = an.V1(0.6f, 1.0f, e) * this.y.a(0.05f);
            float M6 = (1.0f - e) * an.M(15.0f);
            RectF rectF = this.e;
            rectF.set((getWidth() - max) / 2.0f, (getHeight() - max2) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + max2) / 2.0f);
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            an.j3(rectF2, V1, rectF2.centerX(), rectF2.centerY());
            rectF2.offset(0.0f, M6);
            int i = Build.VERSION.SDK_INT;
            Paint paint = this.x;
            if (i >= 29 && (obj = this.K) != null && this.J != null) {
                RenderNode h = lo0.h(obj);
                this.w.rewind();
                f4 = 2.0f;
                f3 = M;
                this.w.addRoundRect(rectF2, an.M(12.0f), an.M(12.0f), Path.Direction.CW);
                getLocationOnScreen(this.N);
                this.J.getLocationOnScreen(this.O);
                canvas.saveLayerAlpha(rectF2, (int) (255.0f * e), 31);
                canvas.clipPath(this.w);
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                float max3 = Math.max(this.J.getWidth() / h.getWidth(), this.J.getHeight() / h.getHeight());
                canvas.scale(max3, max3);
                canvas.drawRenderNode(h);
                canvas.restore();
                paint.setColor(ord.q1(e, 1879048192));
                canvas.drawRoundRect(rectF2, an.M(12.0f), an.M(12.0f), paint);
            } else {
                f3 = M;
                f4 = 2.0f;
                paint.setColor(ord.q1(e, -587202560));
                canvas.drawRoundRect(rectF2, an.M(12.0f), an.M(12.0f), paint);
            }
            canvas.save();
            float f6 = 0.0f;
            canvas.translate(0.0f, M6);
            canvas.scale(V1, V1, rectF.centerX(), rectF.centerY());
            if (this.n) {
                float f7 = M3 / f4;
                ImageReceiver imageReceiver = this.h;
                imageReceiver.p0((int) f7);
                imageReceiver.h0(rectF.left + f3 + M5, rectF.centerY() - f7, M3, M3);
                imageReceiver.setAlpha(e);
                imageReceiver.g(canvas);
            }
            float centerY = rectF.centerY() - ((this.s.h() + (this.r.h() + M4)) / f4);
            eod eodVar2 = this.r;
            float f8 = rectF.left;
            if (this.n) {
                f5 = M5 + M3 + M5;
            } else {
                f5 = 0.0f;
            }
            eodVar2.c(f8 + f5 + f3, (eodVar2.h() / f4) + centerY, e, -1, canvas);
            eod eodVar3 = this.s;
            float f9 = rectF.left;
            if (this.n) {
                f6 = M3 + M5 + M5;
            }
            eodVar3.c(f9 + f6 + f3, (this.s.h() / f4) + this.r.h() + centerY + M4, e, ord.s(-16777216, -1610612737), canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        vtb vtbVar;
        boolean z = this.H;
        p71 p71Var = this.y;
        if (z && this.I != null) {
            int action = motionEvent.getAction();
            RectF rectF = this.e;
            if (action == 0) {
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.P = true;
                    p71Var.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                if (p71Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    p71Var.c(false);
                }
            } else if (motionEvent.getAction() == 1) {
                if (p71Var.i && (vtbVar = this.c) != null && this.I != null) {
                    vtbVar.a(new vba(this, (byte) 1));
                }
                p71Var.c(false);
                this.P = false;
            } else if (motionEvent.getAction() == 3) {
                p71Var.c(false);
                this.P = false;
            }
            if (!this.P && !p71Var.i) {
                return false;
            }
            return true;
        }
        this.P = false;
        p71Var.c(false);
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h.J();
    }

    public void setLink(java.lang.String r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zba.setLink(java.lang.String):void");
    }
}
