package defpackage;

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;
public final class ym implements Comparator {
    public final byte a;
    public final Spanned b;

    public ym(Spanned spanned, byte b) {
        this.a = b;
        this.b = spanned;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int spanStart;
        int spanStart2;
        byte b = this.a;
        Spanned spanned = this.b;
        switch (b) {
            case 0:
                return Integer.compare(spanned.getSpanStart((ReplacementSpan) obj), spanned.getSpanStart((ReplacementSpan) obj2));
            case 1:
                spanStart = spanned.getSpanStart((am2) obj2);
                spanStart2 = spanned.getSpanStart((am2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((esb) obj2);
                spanStart2 = spanned.getSpanStart((esb) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((qp9) obj2);
                spanStart2 = spanned.getSpanStart((qp9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
