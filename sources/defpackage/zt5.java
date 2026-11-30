package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class zt5 extends mdc {
    public final TextView c0;
    public final TextView d0;

    public zt5(Context context) {
        super(context, 6, 0, true);
        LinearLayout j = ck9.j(context, 1);
        TextView textView = new TextView(context);
        this.c0 = textView;
        me4.w(textView, pqb.G6, null, 1, 16.0f);
        j.addView(textView, que.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        nrb.X(textView2, pqb.z6, null);
        textView2.setTextSize(1, 13.0f);
        j.addView(textView2, que.t(-2, -2, 5, 0, 1, 0, 0));
        addView(j, que.d(-2, -2.0f, (sc6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
