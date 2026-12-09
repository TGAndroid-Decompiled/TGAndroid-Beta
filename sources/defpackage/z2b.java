package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
public final class z2b implements View.OnClickListener {
    public final byte a;
    public final d3b b;

    public z2b(d3b d3bVar, byte b) {
        this.a = b;
        this.b = d3bVar;
    }

    @Override
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = d3bVar.w.getText();
                if (text instanceof Spanned) {
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class);
                    if (clickableSpanArr.length > 0) {
                        clickableSpanArr[0].onClick(view);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (d3bVar.Q.getVisibility() == 0 && (onClickListener = d3bVar.b0) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
