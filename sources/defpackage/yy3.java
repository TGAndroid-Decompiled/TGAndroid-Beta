package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public abstract class yy3 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final u51 g;
    public final um h;

    public yy3(cz3 cz3Var) {
        this.g = new u51(cz3Var);
        this.h = new um(350L, cz3Var, j63.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}
