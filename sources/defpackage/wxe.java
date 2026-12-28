package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class wxe extends Drawable {
    public final pa9 a;
    public int b;
    public final TextPaint c;

    public wxe(TextPaint textPaint) {
        wo woVar = new wo(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        pa9 pa9Var = new pa9(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = pa9Var;
        pa9Var.setCallback(woVar);
        pa9Var.G(1);
        pa9Var.I((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        pa9Var.F(true);
        pa9Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        pa9 pa9Var = this.a;
        if (color != i) {
            pa9Var.d0 = true;
            pa9Var.M(color, "Comp 1");
            pa9Var.j();
            pa9Var.F(true);
            pa9Var.R(0L);
            this.b = color;
        }
        pa9Var.draw(canvas);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
