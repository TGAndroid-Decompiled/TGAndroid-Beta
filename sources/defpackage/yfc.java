package defpackage;

import android.text.TextPaint;
public final class yfc extends vfc {
    public final int e;
    public final cub f;

    public yfc(String str, int i, cub cubVar) {
        super(str, (cub) null);
        this.e = i;
        this.f = cubVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(lvb.w0(null, lvb.J6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(lvb.w0(null, lvb.Yc, false));
        } else {
            textPaint.setColor(lvb.w0(null, lvb.Xc, false));
        }
        cub cubVar = this.f;
        if (cubVar != null) {
            cubVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
