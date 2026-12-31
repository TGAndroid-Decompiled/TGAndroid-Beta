package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class ytf extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final ksf e;
    public final RectF f;

    public ytf(Context context, ksf ksfVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = ksfVar;
        ksfVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, g2i.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, g2i.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint b;
        Paint b2;
        Paint b3;
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        ksf ksfVar = this.e;
        ksfVar.d(x, y);
        Paint paint = ksfVar.l;
        if (this.d) {
            b = paint;
        } else {
            b = ksfVar.b();
        }
        int alpha = b.getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        if (this.d) {
            b2 = paint;
        } else {
            b2 = ksfVar.b();
        }
        b2.setAlpha(255);
        float M = pm.M(16.0f);
        float M2 = pm.M(16.0f);
        if (this.d) {
            b3 = paint;
        } else {
            b3 = ksfVar.b();
        }
        canvas.drawRoundRect(rectF, M, M2, b3);
        if (!this.d) {
            paint = ksfVar.b();
        }
        paint.setAlpha(alpha);
        if (ksfVar.e) {
            int alpha2 = ((Paint) ksfVar.d.a).getAlpha();
            ((Paint) ksfVar.d.a).setAlpha(255);
            canvas.drawRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), (Paint) ksfVar.d.a);
            ((Paint) ksfVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
