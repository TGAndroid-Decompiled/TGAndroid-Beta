package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ybb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public ybb(kqb kqbVar, Context context, boolean z) {
        super(context);
        int i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        me4.w(textView, pqb.j5, kqbVar, 1, 20.0f);
        if (z) {
            i = 4;
        } else {
            i = 13;
        }
        addView(textView, que.t(-1, -2, 55, 27, 16, 27, i));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        nrb.X(textView2, pqb.q5, kqbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, que.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
