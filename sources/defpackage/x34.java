package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public abstract class x34 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final v71 g;
    public final io h;

    public x34(b44 b44Var) {
        this.g = new v71(b44Var);
        this.h = new io(350L, b44Var, m93.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}
