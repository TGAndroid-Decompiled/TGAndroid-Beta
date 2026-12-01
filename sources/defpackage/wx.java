package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class wx extends View {
    public final ImageReceiver a;
    public final Drawable b;
    public final Paint c;
    public final Paint d;

    public wx(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        imageReceiver.setAlpha(0.0f);
        imageReceiver.h1 = new m0(this, (byte) 21);
        this.b = context.getDrawable(2131231501).mutate().getConstantState().newDrawable();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(3.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, getWidth(), gl.M(10.0f) + getHeight());
        canvas.drawRoundRect(rectF, gl.M(10.0f), gl.M(10.0f), this.d);
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0((getWidth() / 2.0f) - gl.M(66.0f), (getHeight() / 2.0f) - (gl.M(42.0f) / 2.0f), gl.M(42.0f), gl.M(42.0f));
        imageReceiver.h(canvas, null);
        Paint paint = this.c;
        canvas.drawLine((getWidth() / 2.0f) - gl.M(8.0f), getHeight() / 2.0f, (getWidth() / 2.0f) + gl.M(8.0f), getHeight() / 2.0f, paint);
        canvas.drawLine(getWidth() / 2.0f, (getHeight() / 2.0f) - gl.M(8.0f), getWidth() / 2.0f, gl.M(8.0f) + (getHeight() / 2.0f), paint);
        int M = gl.M(24.0f);
        int M2 = gl.M(66.0f);
        int M3 = gl.M(42.0f) / 2;
        Drawable drawable = this.b;
        drawable.setBounds(M + (getWidth() / 2), (getHeight() / 2) - (gl.M(42.0f) / 2), M2 + (getWidth() / 2), M3 + (getHeight() / 2));
        drawable.draw(canvas);
    }

    public void setAttachBot(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_attachMenuBotIcon l0 = nv6.l0(tL_attachMenuBot);
        if (l0 != null) {
            this.a.d0(iq5.b(l0.icon), "42_42", rq3.f(l0.icon, etb.q5, 1.0f, null), "svg", tL_attachMenuBot, 0);
        }
    }

    @Override
    public void setBackgroundColor(int i) {
        this.d.setColor(i);
    }

    public void setColor(int i) {
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.b.setColorFilter(i, mode);
        this.c.setColor(i);
        this.a.p1 = new PorterDuffColorFilter(i, mode);
    }
}
