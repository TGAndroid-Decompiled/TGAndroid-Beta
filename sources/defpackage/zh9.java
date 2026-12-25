package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class zh9 implements ValueAnimator.AnimatorUpdateListener {
    public final ci9 a;
    public final dg2 b;
    public final ImageReceiver c;
    public final long d;
    public yn0 e;
    public yn0 f;
    public Paint g;
    public final StaticLayout h;
    public float i;
    public float j;
    public ValueAnimator k;
    public float l;
    public boolean m;
    public ValueAnimator n;
    public float o;
    public boolean p;

    public zh9(ci9 ci9Var, long j) {
        ImageReceiver imageReceiver;
        String str;
        String str2;
        le0 le0Var = new le0((z6c) null);
        int i = yuc.w0;
        this.l = 1.0f;
        this.m = true;
        this.o = 0.0f;
        this.p = false;
        ImageReceiver imageReceiver2 = new ImageReceiver(ci9Var.a);
        this.c = imageReceiver2;
        this.a = ci9Var;
        dg2 dg2Var = ci9Var.H;
        this.b = dg2Var;
        this.d = j;
        le0Var.p = 1.0f;
        if (im3.D(j)) {
            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(j));
            le0Var.q(b2);
            if (lvc.D(b2)) {
                str2 = uo6.M0(2131745463, null);
                le0Var.f(1);
                le0Var.p = 0.75f;
                imageReceiver = imageReceiver2;
                imageReceiver.Y(null, null, null, null, le0Var, 0L, null, b2, 0);
                imageReceiver.p0(cn.M(21.0f));
                imageReceiver.h0(0.0f, 0.0f, cn.M(42.0f), cn.M(42.0f));
                Paint g2 = dg2Var.g2("paintChatActionText");
                if (str2 == null && g2 != null) {
                    int M = cn.M(48.0f);
                    TextPaint textPaint = new TextPaint(g2);
                    CharSequence ellipsize = TextUtils.ellipsize(str2, textPaint, cn.q.x - M, TextUtils.TruncateAt.END);
                    this.h = new StaticLayout(ellipsize, textPaint, (int) Math.ceil(textPaint.measureText(ellipsize, 0, ellipsize.length())), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return;
                }
            }
            imageReceiver = imageReceiver2;
            str = b2 != null ? h03.m(0, b2.first_name, b2.last_name) : "";
            imageReceiver.T(b2, le0Var, null);
        } else {
            imageReceiver = imageReceiver2;
            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
            str = O0 != null ? O0.title : "";
            le0Var.p(O0);
            imageReceiver.T(O0, le0Var, null);
        }
        str2 = str;
        imageReceiver.p0(cn.M(21.0f));
        imageReceiver.h0(0.0f, 0.0f, cn.M(42.0f), cn.M(42.0f));
        Paint g22 = dg2Var.g2("paintChatActionText");
        if (str2 == null) {
        }
    }

    public static float b(float f, float f2, float f3, float f4) {
        float f5 = f2 / 2.0f;
        float f6 = f - f5;
        float f7 = f + f5;
        float f8 = f4 - f3;
        if (f2 > f8) {
            float f9 = (f3 + f4) / 2.0f;
            float f10 = f2 - f8;
            float max = Math.max(0.0f, f3 - f6);
            float max2 = Math.max(0.0f, f7 - f4);
            float f11 = max + max2;
            if (f11 < 0.1f) {
                return f9;
            }
            return y50.B(f10, 2.0f, (max - max2) / f11, f9);
        } else if (f6 < f3) {
            return f3 + f5;
        } else {
            if (f7 > f4) {
                return f4 - f5;
            }
            return f;
        }
    }

    public final void a(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.translate(f - f3, f2 - f3);
        canvas.scale(f3 / cn.M(21.0f), f3 / cn.M(21.0f));
        ImageReceiver imageReceiver = this.c;
        imageReceiver.setAlpha(((this.l * 0.25f) + 0.75f) * f4);
        imageReceiver.g(canvas);
        canvas.restore();
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (valueAnimator == this.n) {
            this.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        } else if (valueAnimator == this.k) {
            this.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        }
        this.a.invalidateSelf();
    }
}
