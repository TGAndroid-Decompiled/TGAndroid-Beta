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
        io ioVar = new io(true, true, true);
        this.d = ioVar;
        io ioVar2 = new io(true, true, true);
        this.e = ioVar2;
        this.f = new gn(tuVar, 0L, 300L, f73.h);
        this.b = false;
        ioVar.L = true;
        ioVar.w(bm.M(18.33f));
        ioVar.B = 0.6f;
        ioVar.x(bm.o());
        ioVar.q(false);
        ioVar.setCallback(tuVar);
        ioVar.N = 9999999;
        ioVar2.L = true;
        ioVar2.w(bm.M(14.0f));
        ioVar2.q(false);
        ioVar2.setCallback(tuVar);
        ioVar2.N = 9999999;
        this.g = tuVar.getContext().getResources().getDrawable(2131232885).mutate();
    }

    public final void a(Canvas canvas, float f, float f2, float f3) {
        Drawable drawable = (Drawable) this.g;
        tu tuVar = (tu) this.h;
        RectF rectF = tuVar.a;
        rectF.set(0.0f, 0.0f, f, f2);
        canvas.saveLayerAlpha(rectF, (int) (f3 * 255.0f), 31);
        io ioVar = (io) this.d;
        float i = ioVar.i();
        io ioVar2 = (io) this.e;
        float i2 = ioVar2.i();
        TextPaint textPaint = ioVar2.a;
        float f4 = i2 * i;
        canvas.save();
        float f5 = 0.82f * f2;
        canvas.translate(0.0f, jo4.z(1.0f, tuVar.H, f5, -bm.M(1.0f)));
        canvas.translate(0.0f, (-bm.M(4.0f)) * f4);
        float U1 = bm.U1(1.0f, 0.86f, f4) * tuVar.H;
        canvas.scale(U1, U1, 0.0f, 0.0f);
        ioVar.o(0.0f, 0.0f, f, f2);
        ioVar.draw(canvas);
        canvas.restore();
        float d = ((gn) this.f).d(this.b);
        canvas.save();
        canvas.translate(0.0f, g37.z(1.0f, f4, bm.M(4.0f), (bm.M(14.0f) * f4) + ((1.0f - tuVar.H) * f5 * f4) + (-bm.M(1.0f))));
        float U12 = bm.U1(1.15f, 0.9f, f4) * tuVar.H;
        canvas.scale(U12, U12, 0.0f, 0.0f);
        ioVar2.u(hp2.f(d, this.a, gyb.v0(null, gyb.k7, false)));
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
        ioVar2.o(bm.M(20.0f) * d, 0.0f, f, f2);
        ioVar2.draw(canvas);
        canvas.restore();
        rectF.set(f - bm.M(12.0f), 0.0f, f, f2);
        tuVar.s0.q(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }

    public final Bitmap b(int i, int i2) {
        Canvas canvas;
        Paint paint = (Paint) this.g;
        RectF rectF = (RectF) this.f;
        int u0 = gyb.u0(gyb.X5, (cyb) this.h);
        int i3 = (i + i2) << 10;
        if (i3 == this.a && !this.b) {
            if (u0 != this.c && (canvas = (Canvas) this.e) != null && ((Bitmap) this.d) != null) {
                this.c = u0;
                canvas.drawColor(u0, PorterDuff.Mode.SRC);
                ((Canvas) this.e).drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
            }
        } else {
            this.b = false;
            this.a = i3;
            this.d = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            this.e = new Canvas((Bitmap) this.d);
            rectF.set(0.0f, 0.0f, i2, i);
            this.c = u0;
            ((Canvas) this.e).drawColor(u0);
            ((Canvas) this.e).drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
        }
        return (Bitmap) this.d;
    }

    public wg0(cyb cybVar) {
        this.f = new RectF();
        Paint paint = new Paint(1);
        this.g = paint;
        this.a = 0;
        this.b = true;
        paint.setColor(0);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.h = cybVar;
    }
}
