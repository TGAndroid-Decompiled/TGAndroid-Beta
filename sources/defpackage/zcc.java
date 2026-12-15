package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
public final class zcc extends Drawable {
    public final db9 a;
    public int b;
    public final TextPaint c;

    public zcc(TextPaint textPaint) {
        ko koVar = new ko(this, (byte) 12);
        this.c = textPaint;
        float textSize = textPaint.getTextSize() * 0.89f;
        db9 db9Var = new db9(2131624001, (int) textSize, (int) (textSize * 1.25f));
        this.a = db9Var;
        db9Var.setCallback(koVar);
        db9Var.G(1);
        db9Var.I((int) ((((float) SystemClock.elapsedRealtime()) / 16.0f) % 60.0f));
        db9Var.F(true);
        db9Var.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        int color = this.c.getColor();
        int i = this.b;
        db9 db9Var = this.a;
        if (color != i) {
            db9Var.a0 = true;
            db9Var.M(color, "Comp 1");
            db9Var.j();
            db9Var.F(true);
            db9Var.R(0L);
            this.b = color;
        }
        db9Var.draw(canvas);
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
