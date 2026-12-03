package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ww5 extends vgc {
    public final TextView c0;
    public final TextView d0;

    public ww5(Context context) {
        super(context, 6, 0, true);
        LinearLayout i = ep9.i(context, 1);
        TextView textView = new TextView(context);
        this.c0 = textView;
        zt2.t(textView, wtb.G6, null, 1, 16.0f);
        i.addView(textView, sye.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        uub.X(textView2, wtb.z6, null);
        textView2.setTextSize(1, 13.0f);
        i.addView(textView2, sye.t(-2, -2, 5, 0, 1, 0, 0));
        addView(i, sye.d(-2, -2.0f, (qf6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
