package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ygb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public ygb(nvb nvbVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        xg4.w(textView, svb.j5, nvbVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, n0f.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        qwb.X(textView2, svb.q5, nvbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, n0f.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
