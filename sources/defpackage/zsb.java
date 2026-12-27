package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class zsb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public zsb(krd krdVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        kl4.w(textView, ord.d5, krdVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, tzg.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        qsd.X(textView2, ord.k5, krdVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, tzg.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
