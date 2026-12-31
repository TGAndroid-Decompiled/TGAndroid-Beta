package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public abstract class zy3 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final a61 g;
    public final un h;

    public zy3(dz3 dz3Var) {
        this.g = new a61(dz3Var);
        this.h = new un(350L, dz3Var, t43.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}
