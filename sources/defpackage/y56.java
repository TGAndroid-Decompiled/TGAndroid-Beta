package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class y56 extends ewc {
    public final TextView f0;
    public final TextView g0;

    public y56(Context context) {
        super(context, 6, 0, true);
        LinearLayout j = dg9.j(context, 1);
        TextView textView = new TextView(context);
        this.f0 = textView;
        rl4.w(textView, l8c.A6, null, 1, 16.0f);
        j.addView(textView, mgf.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        n9c.X(textView2, l8c.t6, null);
        textView2.setTextSize(1, 13.0f);
        j.addView(textView2, mgf.t(-2, -2, 5, 0, 1, 0, 0));
        addView(j, mgf.d(-2, -2.0f, (xo6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
