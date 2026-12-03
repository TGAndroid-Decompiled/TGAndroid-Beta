package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public abstract class xy3 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final u51 g;
    public final um h;

    public xy3(bz3 bz3Var) {
        this.g = new u51(bz3Var);
        this.h = new um(350L, bz3Var, k63.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}
