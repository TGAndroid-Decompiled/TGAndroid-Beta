package defpackage;

import android.graphics.RectF;
public final class zn {
    public final int a;
    public final RectF b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final long g;
    public final short h;
    public Object i;

    public zn(int i, RectF rectF, float f, float f2, long j, long j2) {
        this.a = i;
        this.b = rectF;
        this.c = 0.0f + rectF.left;
        float f3 = rectF.top;
        this.d = f3;
        this.e = f3 + f;
        this.f = 1.0f - f2;
        this.g = j;
        this.h = (int) j2;
    }

    public final float a(long j) {
        long j2 = this.h;
        if (j2 > 0) {
            long j3 = this.g;
            if (j <= j3) {
                return 0.0f;
            }
            if (j >= j3 + j2) {
                return 1.0f;
            }
            return ((float) (j - j3)) / ((float) j2);
        }
        return 1.0f;
    }
}
