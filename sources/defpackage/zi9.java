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
public final class zi9 implements ValueAnimator.AnimatorUpdateListener {
    public final cj9 a;
    public final eg2 b;
    public final ImageReceiver c;
    public final long d;
    public zn0 e;
    public zn0 f;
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

    public zi9(cj9 cj9Var, long j) {
        ImageReceiver imageReceiver;
        String str;
        String str2;
        le0 le0Var = new le0((h8c) null);
        int i = hwc.w0;
        this.l = 1.0f;
        this.m = true;
        this.o = 0.0f;
        this.p = false;
        ImageReceiver imageReceiver2 = new ImageReceiver(cj9Var.a);
        this.c = imageReceiver2;
        this.a = cj9Var;
        eg2 eg2Var = cj9Var.H;
        this.b = eg2Var;
        this.d = j;
        le0Var.p = 1.0f;
        if (km3.D(j)) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(j));
            le0Var.q(a2);
            if (uwc.D(a2)) {
                str2 = xo6.M0(2131745460, null);
                le0Var.f(1);
                le0Var.p = 0.75f;
                imageReceiver = imageReceiver2;
                imageReceiver.Y(null, null, null, null, le0Var, 0L, null, a2, 0);
                imageReceiver.p0(cn.M(21.0f));
                imageReceiver.h0(0.0f, 0.0f, cn.M(42.0f), cn.M(42.0f));
                Paint g2 = eg2Var.g2("paintChatActionText");
                if (str2 == null && g2 != null) {
                    int M = cn.M(48.0f);
                    TextPaint textPaint = new TextPaint(g2);
                    CharSequence ellipsize = TextUtils.ellipsize(str2, textPaint, cn.q.x - M, TextUtils.TruncateAt.END);
                    this.h = new StaticLayout(ellipsize, textPaint, (int) Math.ceil(textPaint.measureText(ellipsize, 0, ellipsize.length())), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return;
                }
            }
            imageReceiver = imageReceiver2;
            str = a2 != null ? j03.m(0, a2.first_name, a2.last_name) : "";
            imageReceiver.T(a2, le0Var, null);
        } else {
            imageReceiver = imageReceiver2;
            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
            str = N0 != null ? N0.title : "";
            le0Var.p(N0);
            imageReceiver.T(N0, le0Var, null);
        }
        str2 = str;
        imageReceiver.p0(cn.M(21.0f));
        imageReceiver.h0(0.0f, 0.0f, cn.M(42.0f), cn.M(42.0f));
        Paint g22 = eg2Var.g2("paintChatActionText");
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
