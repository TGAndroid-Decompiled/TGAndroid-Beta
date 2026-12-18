package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class woa extends LinearLayout {
    public final k3b a;
    public final TextView b;
    public final TextView c;

    public woa(Context context, f6c f6cVar) {
        super(context);
        setLayoutParams(new on9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = cm.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        k3b k3bVar = new k3b(context);
        this.a = k3bVar;
        addView(k3bVar, zdf.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, zdf.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = j6c.y8;
        m7c.X(textView, i2, f6cVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        m7c.Y(textView2, m7c.g(i2, 102), f6cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
