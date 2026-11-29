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
public final class ww9 extends View {
    public boolean E;
    public vw9 F;
    public geb G;
    public Object H;
    public p59 I;
    public String J;
    public final int[] K;
    public final int[] L;
    public boolean M;
    public final int a;
    public final bdb b;
    public ddb c;
    public final mn d;
    public final RectF e;
    public final RectF f;
    public final ImageReceiver h;
    public boolean n;
    public qnb r;
    public qnb s;
    private final Path w;
    public final Paint x;
    public final v51 y;

    public ww9(Activity activity, int i, bdb bdbVar) {
        super(activity);
        this.d = new mn(this, 0L, 320L, r53.h);
        this.e = new RectF();
        this.f = new RectF();
        this.h = new ImageReceiver(this);
        this.w = new Path();
        this.x = new Paint(1);
        this.y = new v51(this);
        this.K = new int[2];
        this.L = new int[2];
        this.a = i;
        this.b = bdbVar;
    }

    public final void a() {
        vw9 vw9Var = this.F;
        if (vw9Var == null) {
            return;
        }
        this.r = new qnb(vw9Var.b(), 16.0f, hm.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.F.a());
        if (spannableStringBuilder.toString().contains(">")) {
            spannableStringBuilder.clear();
            spannableStringBuilder.append((CharSequence) hm.D2(this.F.a(), false));
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) ">");
            do2 do2Var = new do2(2131232714, 0);
            do2Var.I = 1.25f;
            do2Var.J = 1.25f;
            spannableStringBuilder.setSpan(do2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        this.s = new qnb(spannableStringBuilder, 14.0f, null);
        this.F.d(this.h);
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
        float d = this.d.d(this.E);
        qnb qnbVar = this.r;
        if (qnbVar != null && this.s != null && d > 0.0f) {
            qnbVar.p = getWidth() * 0.7f;
            this.s.p = getWidth() * 0.7f;
            float L = hm.L(5.0f);
            float L2 = hm.L(10.0f);
            float L3 = hm.L(32.0f);
            float L4 = hm.L(2.0f);
            float L5 = hm.L(11.0f);
            float min = Math.min(hm.L(200.0f), getWidth() * 0.8f);
            if (this.n) {
                f = L5 + L3 + L5;
            } else {
                f = 0.0f;
            }
            float max = Math.max(min, Math.max(this.r.c, this.s.c) + f + L + hm.L(15.0f) + L);
            if (this.n) {
                f2 = L3;
            } else {
                f2 = 0.0f;
            }
            float max2 = Math.max(f2, this.s.h() + this.r.h() + L4) + L2 + L2;
            float R1 = hm.R1(0.6f, 1.0f, d) * this.y.a(0.05f);
            float L6 = (1.0f - d) * hm.L(15.0f);
            RectF rectF = this.e;
            rectF.set((getWidth() - max) / 2.0f, (getHeight() - max2) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + max2) / 2.0f);
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            hm.e3(rectF2, R1, rectF2.centerX(), rectF2.centerY());
            rectF2.offset(0.0f, L6);
            int i = Build.VERSION.SDK_INT;
            Paint paint = this.x;
            if (i >= 29 && (obj = this.H) != null && this.G != null) {
                RenderNode h = rn0.h(obj);
                this.w.rewind();
                f4 = 2.0f;
                f3 = L;
                this.w.addRoundRect(rectF2, hm.L(12.0f), hm.L(12.0f), Path.Direction.CW);
                getLocationOnScreen(this.K);
                this.G.getLocationOnScreen(this.L);
                canvas.saveLayerAlpha(rectF2, (int) (255.0f * d), 31);
                canvas.clipPath(this.w);
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                float max3 = Math.max(this.G.getWidth() / h.getWidth(), this.G.getHeight() / h.getHeight());
                canvas.scale(max3, max3);
                canvas.drawRenderNode(h);
                canvas.restore();
                paint.setColor(brb.p1(d, 1879048192));
                canvas.drawRoundRect(rectF2, hm.L(12.0f), hm.L(12.0f), paint);
            } else {
                f3 = L;
                f4 = 2.0f;
                paint.setColor(brb.p1(d, -587202560));
                canvas.drawRoundRect(rectF2, hm.L(12.0f), hm.L(12.0f), paint);
            }
            canvas.save();
            float f6 = 0.0f;
            canvas.translate(0.0f, L6);
            canvas.scale(R1, R1, rectF.centerX(), rectF.centerY());
            if (this.n) {
                float f7 = L3 / f4;
                ImageReceiver imageReceiver = this.h;
                imageReceiver.q0((int) f7);
                imageReceiver.i0(rectF.left + f3 + L5, rectF.centerY() - f7, L3, L3);
                imageReceiver.setAlpha(d);
                imageReceiver.h(canvas, null);
            }
            float centerY = rectF.centerY() - ((this.s.h() + (this.r.h() + L4)) / f4);
            qnb qnbVar2 = this.r;
            float f8 = rectF.left;
            if (this.n) {
                f5 = L5 + L3 + L5;
            } else {
                f5 = 0.0f;
            }
            qnbVar2.c(f8 + f5 + f3, (qnbVar2.h() / f4) + centerY, d, -1, canvas);
            qnb qnbVar3 = this.s;
            float f9 = rectF.left;
            if (this.n) {
                f6 = L3 + L5 + L5;
            }
            qnbVar3.c(f9 + f6 + f3, (this.s.h() / f4) + this.r.h() + centerY + L4, d, brb.v(-16777216, -1610612737), canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ddb ddbVar;
        boolean z = this.E;
        v51 v51Var = this.y;
        if (z && this.F != null) {
            int action = motionEvent.getAction();
            RectF rectF = this.e;
            if (action == 0) {
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.M = true;
                    v51Var.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                if (v51Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    v51Var.c(false);
                }
            } else if (motionEvent.getAction() == 1) {
                if (v51Var.i && (ddbVar = this.c) != null && this.F != null) {
                    ddbVar.a(new sw9(this, (byte) 1));
                }
                v51Var.c(false);
                this.M = false;
            } else if (motionEvent.getAction() == 3) {
                v51Var.c(false);
                this.M = false;
            }
            if (!this.M && !v51Var.i) {
                return false;
            }
            return true;
        }
        this.M = false;
        v51Var.c(false);
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h.K();
    }

    public void setLink(java.lang.String r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ww9.setLink(java.lang.String):void");
    }
}
