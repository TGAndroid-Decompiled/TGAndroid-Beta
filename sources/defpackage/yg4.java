package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class yg4 extends FrameLayout {
    public final yg0 a;
    public final jd5 b;
    public final int c;
    public final bh4 d;

    public yg4(bh4 bh4Var, Context context) {
        super(context);
        this.d = bh4Var;
        jd5 jd5Var = new jd5();
        this.b = jd5Var;
        boolean z = bh4Var.f;
        h8c h8cVar = bh4Var.a;
        if (!z) {
            this.c = cn.M(150.0f);
            yg0 yg0Var = new yg0(context);
            this.a = yg0Var;
            yg0Var.setRoundRadius((int) (cn.M(65.0f) / 2.0f));
            addView(yg0Var, mgf.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = hwc.h(hwc.w0).f();
            le0 le0Var = new le0((h8c) null);
            le0Var.q(f);
            yg0Var.getImageReceiver().T(f, le0Var, null);
            TextView textView = new TextView(context);
            ax2.t(textView, 1, 20.0f);
            j19.y(textView, l8c.A6, h8cVar, null, 2131743251);
            addView(textView, mgf.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            jd5Var.m = true;
            jd5Var.a = true;
            jd5Var.d(l8c.v0(null, l8c.vk, false), l8c.v0(null, l8c.uk, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = jd5Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(cn.O(3.3f));
        } else if (z) {
            yb ybVar = new yb(context, (byte) 2);
            addView(ybVar, mgf.e(-1, 190, 55));
            xg4 xg4Var = new xg4(context, 1, 1, (byte) 0);
            xg4Var.setStarParticlesView(ybVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = l8c.vk;
            canvas.drawColor(or2.f(0.5f, l8c.u0(i, h8cVar), l8c.u0(l8c.b5, h8cVar)));
            xg4Var.setBackgroundBitmap(createBitmap);
            g25 g25Var = xg4Var.b;
            g25Var.z = i;
            g25Var.A = l8c.uk;
            g25Var.b();
            addView(xg4Var, mgf.e(160, 160, 1));
            xg4Var.m(100L);
            TextView k = dg9.k(context, 1, 20.0f);
            k.setTypeface(cn.o());
            j19.y(k, l8c.A6, h8cVar, null, 2131743698);
            k.setGravity(17);
            addView(k, mgf.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            j19.y(textView2, l8c.t6, h8cVar, null, 2131743694);
            textView2.setGravity(17);
            addView(textView2, mgf.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (!this.d.f) {
            Rect rect = cn.Q;
            this.a.getHitRect(rect);
            RectF rectF = cn.P;
            rectF.set(rect);
            rectF.inset(-cn.M(5.0f), -cn.M(5.0f));
            jd5 jd5Var = this.b;
            jd5Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(cn.P, f2, ((51.42857f + f) - 5.0f) - f2, false, jd5Var.c);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = this.c;
        if (i3 > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
