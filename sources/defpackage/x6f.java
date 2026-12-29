package defpackage;

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class x6f extends URLSpan {
    public final oke a;

    public x6f(String str, oke okeVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = okeVar;
    }

    @Override
    public final void onClick(View view) {
        f21.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        oke okeVar = this.a;
        if (okeVar != null) {
            okeVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
