package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class zac extends Drawable {
    public final z99 a;
    public int b;
    public final TextPaint c;

    public zac(TextPaint textPaint) {
        jo joVar = new jo(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        z99 z99Var = new z99(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = z99Var;
        z99Var.setCallback(joVar);
        z99Var.G(1);
        z99Var.I((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        z99Var.F(true);
        z99Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        z99 z99Var = this.a;
        if (color != i) {
            z99Var.a0 = true;
            z99Var.M(color, "Comp 1");
            z99Var.j();
            z99Var.F(true);
            z99Var.R(0L);
            this.b = color;
        }
        z99Var.draw(canvas);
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
