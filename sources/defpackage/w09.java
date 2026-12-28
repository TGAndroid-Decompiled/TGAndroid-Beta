package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import org.telegram.ui.Wallet.c;
public final class w09 extends m39 {
    public final Drawable U;
    public final Drawable V;
    public final qfe W;
    public qfe a0;
    public final Paint b0;
    private final Path c0;
    public float d0;
    public final DecimalFormat e0;

    public w09(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.b0 = paint;
        Path path = new Path();
        this.c0 = path;
        this.e0 = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
        this.U = h50.e(context, 2131232611);
        this.V = h50.e(context, 2131232612);
        this.W = new qfe(ki6.M0(2131744608, null).concat(":"), 11.0f, null);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(nm.O(1.16f));
        path.moveTo(0.0f, -nm.O(3.33f));
        path.lineTo(nm.O(3.16f), 0.0f);
        path.lineTo(0.0f, nm.O(3.33f));
        setBalance(0L);
    }

    @Override
    public final void b(Canvas canvas, float f) {
        Drawable drawable;
        float height = getHeight() / 2.0f;
        canvas.translate(0.0f, (-nm.M(20.0f)) * this.d0);
        float f2 = f * 0.85f;
        this.W.c(0.0f, height, f2, this.I, canvas);
        canvas.translate(this.W.j() + nm.M(4.0f), 0.0f);
        if (!this.J && this.K < 0.8f) {
            drawable = this.U;
        } else {
            drawable = this.V;
        }
        int M = nm.M(13.0f);
        int i = ((int) height) - (M / 2);
        drawable.setBounds(0, i, M, i + M);
        drawable.setAlpha((int) (255.0f * f));
        drawable.draw(canvas);
        canvas.translate(nm.M(2.0f) + M, 0.0f);
        this.a0.c(0.0f, height, f, this.I, canvas);
        canvas.translate(nm.O(4.8f) + this.a0.j(), height);
        int q1 = aje.q1(f2, this.I);
        Paint paint = this.b0;
        paint.setColor(q1);
        canvas.drawPath(this.c0, paint);
    }

    @Override
    public final float c(float f) {
        qfe qfeVar = this.W;
        qfeVar.p = -1.0f;
        this.a0.p = -1.0f;
        float max = Math.max(0.0f, f - nm.M(43.0f));
        qfeVar.p = Math.max(0.0f, max - this.a0.j());
        this.a0.p = Math.max(0.0f, max - qfeVar.j());
        return this.a0.j() + qfeVar.j() + nm.M(27.0f);
    }

    public void setBalance(long j) {
        String format = this.e0.format(new BigDecimal(c.v(j, false)));
        this.a0 = new qfe(format, 11.0f, nm.o());
        setContentDescription(ki6.M0(2131744608, null) + ": " + format);
        invalidate();
    }

    public void setEjectProgress(float f) {
        if (this.d0 == f) {
            return;
        }
        this.d0 = f;
        invalidate();
    }
}
