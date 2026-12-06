package defpackage;

import android.text.TextPaint;
public final class zfc extends cgc {
    public static boolean h = true;
    public final int e;
    public final jub f;

    public zfc(String str, int i, jub jubVar) {
        super(str, (jub) null);
        this.e = i;
        this.f = jubVar;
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
                    i2 = svb.Yc;
                } else {
                    i2 = svb.Wc;
                }
                textPaint.setColor(svb.x0(null, i2, false));
            } else {
                if (z) {
                    i = svb.Xc;
                } else {
                    i = svb.Vc;
                }
                textPaint.setColor(svb.x0(null, i, false));
            }
        }
        jub jubVar = this.f;
        if (jubVar != null) {
            jubVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
