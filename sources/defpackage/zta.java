package defpackage;

import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class zta {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final aua g;

    public zta(aua auaVar) {
        this.g = auaVar;
    }

    public final void a(long j, boolean z) {
        RectF rectF;
        aua auaVar = this.g;
        RectF rectF2 = auaVar.a;
        i9d i9dVar = Utilities.c;
        this.e = j + 2000 + i9dVar.nextInt(1000);
        if (z) {
            rectF = auaVar.b;
        } else {
            rectF = rectF2;
        }
        float abs = Math.abs(((int) i9dVar.nextLong()) % rectF.width()) + rectF.left;
        float f = rectF.top;
        this.a = abs;
        this.b = Math.abs(((int) i9dVar.nextLong()) % rectF.height()) + f;
        double atan2 = Math.atan2(abs - rectF2.centerX(), this.b - rectF2.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        i9dVar.nextInt(50);
        this.f = 0.0f;
    }
}
