package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class zz5 extends y5f {
    public final TextView f0;
    public final TextView g0;

    public zz5(Context context) {
        super(context, 6, 0, true);
        LinearLayout j = g59.j(context, 1);
        TextView textView = new TextView(context);
        this.f0 = textView;
        rh4.w(textView, aje.A6, null, 1, 16.0f);
        j.addView(textView, nqh.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        cke.X(textView2, aje.t6, null);
        textView2.setTextSize(1, 13.0f);
        j.addView(textView2, nqh.t(-2, -2, 5, 0, 1, 0, 0));
        addView(j, nqh.d(-2, -2.0f, (ki6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
