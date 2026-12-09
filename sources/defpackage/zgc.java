package defpackage;

import android.text.TextPaint;
public final class zgc extends wgc {
    public final int e;
    public final fvb f;

    public zgc(String str, int i, fvb fvbVar) {
        super(str, (fvb) null);
        this.e = i;
        this.f = fvbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(nwb.x0(null, nwb.J6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(nwb.x0(null, nwb.Yc, false));
        } else {
            textPaint.setColor(nwb.x0(null, nwb.Xc, false));
        }
        fvb fvbVar = this.f;
        if (fvbVar != null) {
            fvbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
