package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class wga extends LinearLayout {
    public final jva a;
    public final TextView b;
    public final TextView c;

    public wga(Context context, rxb rxbVar) {
        super(context);
        setLayoutParams(new ng9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = bm.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        jva jvaVar = new jva(context);
        this.a = jvaVar;
        addView(jvaVar, x2f.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, x2f.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = vxb.y8;
        xyb.X(textView, i2, rxbVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        xyb.Y(textView2, xyb.g(i2, 102), rxbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
