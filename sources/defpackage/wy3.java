package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public abstract class wy3 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final t51 g;
    public final tm h;

    public wy3(az3 az3Var) {
        this.g = new t51(az3Var);
        this.h = new tm(350L, az3Var, j63.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}
