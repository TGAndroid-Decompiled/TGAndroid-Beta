package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
public final class ydb implements View.OnClickListener {
    public final byte a;
    public final ceb b;

    public ydb(ceb cebVar, byte b) {
        this.a = b;
        this.b = cebVar;
    }

    @Override
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        ceb cebVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = cebVar.w.getText();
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
                if (cebVar.T.getVisibility() == 0 && (onClickListener = cebVar.e0) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
