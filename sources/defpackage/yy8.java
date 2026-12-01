package defpackage;

import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class yy8 {
    public final long a;
    public final TLRPC.Document b;
    public final long c;
    public final int d;
    public final String e;
    public x4b f;
    public RadialGradient h;
    public Paint i;
    public vl j;
    public lm k;
    public final h51 m;
    public int g = -1;
    public final RectF l = new RectF();

    public yy8(zy8 zy8Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long j;
        this.m = new h51(zy8Var);
        this.a = tL_starGiftUnique.id;
        TLRPC.Document document = tL_starGiftUnique.getDocument();
        this.b = document;
        if (document == null) {
            j = 0;
        } else {
            j = document.id;
        }
        this.c = j;
        this.d = ((TL_stars.starGiftAttributeBackdrop) j2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class)).center_color | (-16777216);
        this.e = tL_starGiftUnique.slug;
        this.f = new x4b(1, 6);
        float M = gl.M(36.0f);
        float f = (-M) / 2.0f;
        float f2 = M / 2.0f;
        this.f.c.set(f, f, f2, f2);
    }
}
