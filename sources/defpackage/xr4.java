package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class xr4 extends URLSpan {
    public static final int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final fvb c;
    public final boolean d;

    public xr4(xr4 xr4Var, boolean z) {
        super(xr4Var.a);
        this.a = xr4Var.a;
        this.b = xr4Var.b;
        this.c = xr4Var.c;
        this.d = z;
    }

    public static CharSequence a(CharSequence charSequence, boolean z) {
        String str;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            xr4[] xr4VarArr = (xr4[]) spanned.getSpans(0, spanned.length(), xr4.class);
            int length = xr4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                xr4 xr4Var = xr4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = xr4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (xr4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(xr4Var);
                    int spanEnd = r4.getSpanEnd(xr4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        if (z) {
                            str = kh6.A(xr4Var.b, System.currentTimeMillis(), Locale.getDefault(), false);
                        } else {
                            str = xr4Var.a;
                        }
                        r4.removeSpan(xr4Var);
                        r4.replace(spanStart, spanEnd, str);
                        r4.setSpan(new xr4(xr4Var, z), spanStart, str.length() + spanStart, 33);
                    }
                }
                i++;
                r4 = r4;
            }
        }
        return charSequence;
    }

    public static CharSequence b(SpannableStringBuilder spannableStringBuilder) {
        return a(spannableStringBuilder, false);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        boolean z;
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        fvb fvbVar = this.c;
        if (fvbVar != null) {
            fvbVar.a(textPaint);
        }
        if (i == color) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setUnderlineText(z);
    }

    public xr4(String str, fvb fvbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = fvbVar;
        this.d = false;
    }

    @Override
    public final void onClick(View view) {
    }
}
