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
public final class wg4 extends FrameLayout {
    public final yg0 a;
    public final gd5 b;
    public final int c;
    public final zg4 d;

    public wg4(zg4 zg4Var, Context context) {
        super(context);
        this.d = zg4Var;
        gd5 gd5Var = new gd5();
        this.b = gd5Var;
        boolean z = zg4Var.f;
        z6c z6cVar = zg4Var.a;
        if (!z) {
            this.c = cn.M(150.0f);
            yg0 yg0Var = new yg0(context);
            this.a = yg0Var;
            yg0Var.setRoundRadius((int) (cn.M(65.0f) / 2.0f));
            addView(yg0Var, eff.d(65, 65.0f, 1, 0.0f, 32.0f, 0.0f, 0.0f));
            TLRPC.User f = yuc.h(yuc.w0).f();
            le0 le0Var = new le0((z6c) null);
            le0Var.q(f);
            yg0Var.getImageReceiver().T(f, le0Var, null);
            TextView textView = new TextView(context);
            yw2.t(textView, 1, 20.0f);
            k09.y(textView, d7c.A6, z6cVar, null, 2131743254);
            addView(textView, eff.d(-2, -2.0f, 1, 0.0f, 111.0f, 0.0f, 0.0f));
            gd5Var.m = true;
            gd5Var.a = true;
            gd5Var.d(d7c.v0(null, d7c.vk, false), d7c.v0(null, d7c.uk, false), 0, 0);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = gd5Var.c;
            paint.setStyle(style);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(cn.O(3.3f));
        } else if (z) {
            yb ybVar = new yb(context, (byte) 2);
            addView(ybVar, eff.e(-1, 190, 55));
            vg4 vg4Var = new vg4(context, 1, 1, (byte) 0);
            vg4Var.setStarParticlesView(ybVar);
            Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int i = d7c.vk;
            canvas.drawColor(mr2.f(0.5f, d7c.u0(i, z6cVar), d7c.u0(d7c.b5, z6cVar)));
            vg4Var.setBackgroundBitmap(createBitmap);
            e25 e25Var = vg4Var.b;
            e25Var.z = i;
            e25Var.A = d7c.uk;
            e25Var.b();
            addView(vg4Var, eff.e(160, 160, 1));
            vg4Var.m(100L);
            TextView k = hd9.k(context, 1, 20.0f);
            k.setTypeface(cn.o());
            k09.y(k, d7c.A6, z6cVar, null, 2131743701);
            k.setGravity(17);
            addView(k, eff.d(-2, -2.0f, 1, 33.0f, 150.0f, 33.0f, 0.0f));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            k09.y(textView2, d7c.t6, z6cVar, null, 2131743697);
            textView2.setGravity(17);
            addView(textView2, eff.d(-2, -2.0f, 1, 33.0f, 183.0f, 33.0f, 20.0f));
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
            gd5 gd5Var = this.b;
            gd5Var.c(rectF);
            for (int i = 0; i < 7; i++) {
                float f = (i * 51.42857f) - 90.0f;
                float f2 = f + 5.0f;
                canvas.drawArc(cn.P, f2, ((51.42857f + f) - 5.0f) - f2, false, gd5Var.c);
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
