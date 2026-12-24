package defpackage;

import android.text.TextPaint;
public final class zkc extends clc {
    public static boolean h = true;
    public final int e;
    public final gzb f;

    public zkc(String str, int i, gzb gzbVar) {
        super(str, (gzb) null);
        this.e = i;
        this.f = gzbVar;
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
                    i2 = p0c.Sc;
                } else {
                    i2 = p0c.Qc;
                }
                textPaint.setColor(p0c.v0(null, i2, false));
            } else {
                if (z) {
                    i = p0c.Rc;
                } else {
                    i = p0c.Pc;
                }
                textPaint.setColor(p0c.v0(null, i, false));
            }
        }
        gzb gzbVar = this.f;
        if (gzbVar != null) {
            gzbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
