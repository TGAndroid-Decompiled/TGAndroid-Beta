package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class zfa extends LinearLayout {
    public final iua a;
    public final TextView b;
    public final TextView c;

    public zfa(Context context, iwb iwbVar) {
        super(context);
        setLayoutParams(new uf9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = bm.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        iua iuaVar = new iua(context);
        this.a = iuaVar;
        addView(iuaVar, k1f.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, k1f.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = nwb.E8;
        lxb.X(textView, i2, iwbVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        lxb.Y(textView2, lxb.g(i2, 102), iwbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
