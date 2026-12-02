package defpackage;

import android.graphics.RectF;
public final class ym {
    public final RectF a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final long f;
    public final short g;

    public ym(RectF rectF, float f, float f2, long j, long j2) {
        this.a = rectF;
        this.b = 0.0f + rectF.left;
        float f3 = rectF.top;
        this.c = f3;
        this.d = f3 + f;
        this.e = 1.0f - f2;
        this.f = j;
        this.g = (int) j2;
    }
}
