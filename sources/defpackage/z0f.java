package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class z0f extends Drawable {
    public final ic9 a;
    public int b;
    public final TextPaint c;

    public z0f(TextPaint textPaint) {
        wo woVar = new wo(this, (byte) 13);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        ic9 ic9Var = new ic9(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = ic9Var;
        ic9Var.setCallback(woVar);
        ic9Var.G(1);
        ic9Var.I((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        ic9Var.F(true);
        ic9Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        ic9 ic9Var = this.a;
        if (color != i) {
            ic9Var.d0 = true;
            ic9Var.M(color, "Comp 1");
            ic9Var.j();
            ic9Var.F(true);
            ic9Var.R(0L);
            this.b = color;
        }
        ic9Var.draw(canvas);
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
