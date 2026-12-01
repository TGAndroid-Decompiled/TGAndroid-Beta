package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class y7c extends Drawable {
    public final t69 a;
    public int b;
    public final TextPaint c;

    public y7c(TextPaint textPaint) {
        in inVar = new in(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        t69 t69Var = new t69(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = t69Var;
        t69Var.setCallback(inVar);
        t69Var.F(1);
        t69Var.H((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        t69Var.E(true);
        t69Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        t69 t69Var = this.a;
        if (color != i) {
            t69Var.a0 = true;
            t69Var.L(color, "Comp 1");
            t69Var.j();
            t69Var.E(true);
            t69Var.Q(0L);
            this.b = color;
        }
        t69Var.draw(canvas);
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
