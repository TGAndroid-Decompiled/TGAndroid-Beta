package defpackage;

import android.text.TextPaint;
public final class zrc extends csc {
    public static boolean h = true;
    public final int e;
    public final v5c f;

    public zrc(String str, int i, v5c v5cVar) {
        super(str, (v5c) null);
        this.e = i;
        this.f = v5cVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        int i;
        int i2;
        super.updateDrawState(textPaint);
        int i3 = this.e;
        if (i3 == 2) {
            textPaint.setColor(-1);
        } else {
            boolean z = h;
            if (i3 == 1) {
                if (z) {
                    i2 = d7c.Sc;
                } else {
                    i2 = d7c.Qc;
                }
                textPaint.setColor(d7c.v0(null, i2, false));
            } else {
                if (z) {
                    i = d7c.Rc;
                } else {
                    i = d7c.Pc;
                }
                textPaint.setColor(d7c.v0(null, i, false));
            }
        }
        v5c v5cVar = this.f;
        if (v5cVar != null) {
            v5cVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
