package defpackage;

import android.text.TextPaint;
public final class w6f extends z6f {
    public static boolean h = true;
    public final int e;
    public final oke f;

    public w6f(String str, int i, oke okeVar) {
        super(str, (oke) null);
        this.e = i;
        this.f = okeVar;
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
                    i2 = yle.Sc;
                } else {
                    i2 = yle.Qc;
                }
                textPaint.setColor(yle.v0(null, i2, false));
            } else {
                if (z) {
                    i = yle.Rc;
                } else {
                    i = yle.Pc;
                }
                textPaint.setColor(yle.v0(null, i, false));
            }
        }
        oke okeVar = this.f;
        if (okeVar != null) {
            okeVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
