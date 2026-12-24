package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class yz5 extends wnc {
    public final TextView c0;
    public final TextView d0;

    public yz5(Context context) {
        super(context, 6, 0, true);
        LinearLayout i = nu9.i(context, 1);
        TextView textView = new TextView(context);
        this.c0 = textView;
        xu2.s(textView, p0c.A6, null, 1, 16.0f);
        i.addView(textView, n6f.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        r1c.X(textView2, p0c.t6, null);
        textView2.setTextSize(1, 13.0f);
        i.addView(textView2, n6f.t(-2, -2, 5, 0, 1, 0, 0));
        addView(i, n6f.d(-2, -2.0f, (wi6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
