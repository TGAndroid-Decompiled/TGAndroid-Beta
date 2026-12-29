package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class wya {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final xya g;

    public wya(xya xyaVar) {
        this.g = xyaVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        xya xyaVar = this.g;
        RectF rectF2 = xyaVar.a;
        c5g c5gVar = Utilities.c;
        this.e = j + 2000 + c5gVar.nextInt(1000);
        if (z) {
            rectF = xyaVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) c5gVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) c5gVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        c5gVar.nextInt(50);
        this.f = 0.0f;
    }
}
