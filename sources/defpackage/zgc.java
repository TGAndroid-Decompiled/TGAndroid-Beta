package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
public final class zgc extends ColorDrawable {
    public final int a;
    public final hvb b;

    public zgc(int i, hvb hvbVar) {
        super(lvb.v0(i, hvbVar));
        this.a = i;
        this.b = hvbVar;
    }

    @Override
    public final void draw(Canvas canvas) {
        int v0 = lvb.v0(this.a, this.b);
        if (getColor() != v0) {
            setColor(v0);
        }
        super.draw(canvas);
    }
}
