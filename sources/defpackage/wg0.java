package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class wg0 {
    public int a;
    public boolean b;
    public int c;
    public Object d;
    public Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public wg0(tu tuVar) {
        this.h = tuVar;
        ho hoVar = new ho(true, true, true);
        this.d = hoVar;
        ho hoVar2 = new ho(true, true, true);
        this.e = hoVar2;
        this.f = new gn(tuVar, 0L, 300L, t63.h);
        this.b = false;
        hoVar.L = true;
        hoVar.w(bm.M(18.33f));
        hoVar.B = 0.6f;
        hoVar.x(bm.o());
        hoVar.q(false);
        hoVar.setCallback(tuVar);
        hoVar.N = 9999999;
        hoVar2.L = true;
        hoVar2.w(bm.M(14.0f));
        hoVar2.q(false);
        hoVar2.setCallback(tuVar);
        hoVar2.N = 9999999;
        this.g = tuVar.getContext().getResources().getDrawable(2131232885).mutate();
    }

    public final void a(Canvas canvas, float f, float f2, float f3) {
        Drawable drawable = (Drawable) this.g;
        tu tuVar = (tu) this.h;
        RectF rectF = tuVar.a;
        rectF.set(0.0f, 0.0f, f, f2);
        canvas.saveLayerAlpha(rectF, (int) (f3 * 255.0f), 31);
        ho hoVar = (ho) this.d;
        float i = hoVar.i();
        ho hoVar2 = (ho) this.e;
        float i2 = hoVar2.i();
        TextPaint textPaint = hoVar2.a;
        float f4 = i2 * i;
        canvas.save();
        float f5 = 0.82f * f2;
        canvas.translate(0.0f, bh4.A(1.0f, tuVar.H, f5, -bm.M(1.0f)));
        canvas.translate(0.0f, (-bm.M(4.0f)) * f4);
        float U1 = bm.U1(1.0f, 0.86f, f4) * tuVar.H;
        canvas.scale(U1, U1, 0.0f, 0.0f);
        hoVar.o(0.0f, 0.0f, f, f2);
        hoVar.draw(canvas);
        canvas.restore();
        float d = ((gn) this.f).d(this.b);
        canvas.save();
        canvas.translate(0.0f, j07.B(1.0f, f4, bm.M(4.0f), (bm.M(14.0f) * f4) + ((1.0f - tuVar.H) * f5 * f4) + (-bm.M(1.0f))));
        float U12 = bm.U1(1.15f, 0.9f, f4) * tuVar.H;
        canvas.scale(U12, U12, 0.0f, 0.0f);
        hoVar2.u(vo2.f(d, this.a, nwb.x0(null, nwb.q7, false)));
        if (d > 0.0f) {
            if (this.c != textPaint.getColor()) {
                int color = textPaint.getColor();
                this.c = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            drawable.setAlpha((int) (d * 255.0f));
            drawable.setBounds(0, ((int) (f2 - bm.M(16.0f))) / 2, bm.M(16.0f), ((int) (bm.M(16.0f) + f2)) / 2);
            drawable.draw(canvas);
        }
        hoVar2.o(bm.M(20.0f) * d, 0.0f, f, f2);
        hoVar2.draw(canvas);
        canvas.restore();
        rectF.set(f - bm.M(12.0f), 0.0f, f, f2);
        tuVar.s0.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }

    public final Bitmap b(int i, int i2) {
        Canvas canvas;
        Paint paint = (Paint) this.g;
        RectF rectF = (RectF) this.f;
        int w0 = nwb.w0(nwb.d6, (iwb) this.h);
        int i3 = (i + i2) << 10;
        if (i3 == this.a && !this.b) {
            if (w0 != this.c && (canvas = (Canvas) this.e) != null && ((Bitmap) this.d) != null) {
                this.c = w0;
                canvas.drawColor(w0, PorterDuff.Mode.SRC);
                ((Canvas) this.e).drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
            }
        } else {
            this.b = false;
            this.a = i3;
            this.d = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            this.e = new Canvas((Bitmap) this.d);
            rectF.set(0.0f, 0.0f, i2, i);
            this.c = w0;
            ((Canvas) this.e).drawColor(w0);
            ((Canvas) this.e).drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
        }
        return (Bitmap) this.d;
    }

    public wg0(iwb iwbVar) {
        this.f = new RectF();
        Paint paint = new Paint(1);
        this.g = paint;
        this.a = 0;
        this.b = true;
        paint.setColor(0);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.h = iwbVar;
    }
}
