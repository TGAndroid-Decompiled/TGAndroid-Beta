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
public final class x4a extends View {
    public boolean E;
    public w4a F;
    public mnb G;
    public Object H;
    public h6c I;
    public String J;
    public final int[] K;
    public final int[] L;
    public boolean M;
    public final int a;
    public final gmb b;
    public hmb c;
    public final gn d;
    public final RectF e;
    public final RectF f;
    public final ImageReceiver h;
    public boolean n;
    public dxb r;
    public dxb s;
    private final Path w;
    public final Paint x;
    public final b61 y;

    public x4a(Activity activity, int i, gmb gmbVar) {
        super(activity);
        this.d = new gn(this, 0L, 320L, a73.h);
        this.e = new RectF();
        this.f = new RectF();
        this.h = new ImageReceiver(this);
        this.w = new Path();
        this.x = new Paint(1);
        this.y = new b61(this);
        this.K = new int[2];
        this.L = new int[2];
        this.a = i;
        this.b = gmbVar;
    }

    public final void a() {
        w4a w4aVar = this.F;
        if (w4aVar == null) {
            return;
        }
        this.r = new dxb(w4aVar.b(), 16.0f, bm.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.F.a());
        if (spannableStringBuilder.toString().contains(">")) {
            spannableStringBuilder.clear();
            spannableStringBuilder.append((CharSequence) bm.H2(this.F.a(), false));
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) ">");
            gp2 gp2Var = new gp2(2131232727, 0);
            gp2Var.I = 1.25f;
            gp2Var.J = 1.25f;
            spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        this.s = new dxb(spannableStringBuilder, 14.0f, null);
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
        float e = this.d.e(this.E);
        dxb dxbVar = this.r;
        if (dxbVar != null && this.s != null && e > 0.0f) {
            dxbVar.p = getWidth() * 0.7f;
            this.s.p = getWidth() * 0.7f;
            float M = bm.M(5.0f);
            float M2 = bm.M(10.0f);
            float M3 = bm.M(32.0f);
            float M4 = bm.M(2.0f);
            float M5 = bm.M(11.0f);
            float min = Math.min(bm.M(200.0f), getWidth() * 0.8f);
            if (this.n) {
                f = M5 + M3 + M5;
            } else {
                f = 0.0f;
            }
            float max = Math.max(min, Math.max(this.r.c, this.s.c) + f + M + bm.M(15.0f) + M);
            if (this.n) {
                f2 = M3;
            } else {
                f2 = 0.0f;
            }
            float max2 = Math.max(f2, this.s.h() + this.r.h() + M4) + M2 + M2;
            float V1 = bm.V1(0.6f, 1.0f, e) * this.y.a(0.05f);
            float M6 = (1.0f - e) * bm.M(15.0f);
            RectF rectF = this.e;
            rectF.set((getWidth() - max) / 2.0f, (getHeight() - max2) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + max2) / 2.0f);
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            bm.i3(rectF2, V1, rectF2.centerX(), rectF2.centerY());
            rectF2.offset(0.0f, M6);
            int i = Build.VERSION.SDK_INT;
            Paint paint = this.x;
            if (i >= 29 && (obj = this.H) != null && this.G != null) {
                RenderNode f6 = yn0.f(obj);
                this.w.rewind();
                f4 = 2.0f;
                f3 = M;
                this.w.addRoundRect(rectF2, bm.M(12.0f), bm.M(12.0f), Path.Direction.CW);
                getLocationOnScreen(this.K);
                this.G.getLocationOnScreen(this.L);
                canvas.saveLayerAlpha(rectF2, (int) (255.0f * e), 31);
                canvas.clipPath(this.w);
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                float max3 = Math.max(this.G.getWidth() / f6.getWidth(), this.G.getHeight() / f6.getHeight());
                canvas.scale(max3, max3);
                canvas.drawRenderNode(f6);
                canvas.restore();
                paint.setColor(p0c.p1(e, 1879048192));
                canvas.drawRoundRect(rectF2, bm.M(12.0f), bm.M(12.0f), paint);
            } else {
                f3 = M;
                f4 = 2.0f;
                paint.setColor(p0c.p1(e, -587202560));
                canvas.drawRoundRect(rectF2, bm.M(12.0f), bm.M(12.0f), paint);
            }
            canvas.save();
            float f7 = 0.0f;
            canvas.translate(0.0f, M6);
            canvas.scale(V1, V1, rectF.centerX(), rectF.centerY());
            if (this.n) {
                float f8 = M3 / f4;
                ImageReceiver imageReceiver = this.h;
                imageReceiver.o0((int) f8);
                imageReceiver.g0(rectF.left + f3 + M5, rectF.centerY() - f8, M3, M3);
                imageReceiver.setAlpha(e);
                imageReceiver.g(canvas);
            }
            float centerY = rectF.centerY() - ((this.s.h() + (this.r.h() + M4)) / f4);
            dxb dxbVar2 = this.r;
            float f9 = rectF.left;
            if (this.n) {
                f5 = M5 + M3 + M5;
            } else {
                f5 = 0.0f;
            }
            dxbVar2.c(f9 + f5 + f3, (dxbVar2.h() / f4) + centerY, e, -1, canvas);
            dxb dxbVar3 = this.s;
            float f10 = rectF.left;
            if (this.n) {
                f7 = M3 + M5 + M5;
            }
            dxbVar3.c(f10 + f7 + f3, (this.s.h() / f4) + this.r.h() + centerY + M4, e, p0c.s(-16777216, -1610612737), canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        hmb hmbVar;
        boolean z = this.E;
        b61 b61Var = this.y;
        if (z && this.F != null) {
            int action = motionEvent.getAction();
            RectF rectF = this.e;
            if (action == 0) {
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.M = true;
                    b61Var.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                if (b61Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    b61Var.c(false);
                }
            } else if (motionEvent.getAction() == 1) {
                if (b61Var.i && (hmbVar = this.c) != null && this.F != null) {
                    hmbVar.a(new t4a(this, (byte) 1));
                }
                b61Var.c(false);
                this.M = false;
            } else if (motionEvent.getAction() == 3) {
                b61Var.c(false);
                this.M = false;
            }
            if (!this.M && !b61Var.i) {
                return false;
            }
            return true;
        }
        this.M = false;
        b61Var.c(false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x4a.setLink(java.lang.String):void");
    }
}
