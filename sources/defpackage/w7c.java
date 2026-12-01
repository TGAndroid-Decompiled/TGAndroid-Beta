package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class w7c extends Drawable {
    public final r69 a;
    public int b;
    public final TextPaint c;

    public w7c(TextPaint textPaint) {
        in inVar = new in(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        r69 r69Var = new r69(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = r69Var;
        r69Var.setCallback(inVar);
        r69Var.F(1);
        r69Var.H((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        r69Var.E(true);
        r69Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        r69 r69Var = this.a;
        if (color != i) {
            r69Var.a0 = true;
            r69Var.L(color, "Comp 1");
            r69Var.j();
            r69Var.E(true);
            r69Var.Q(0L);
            this.b = color;
        }
        r69Var.draw(canvas);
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
