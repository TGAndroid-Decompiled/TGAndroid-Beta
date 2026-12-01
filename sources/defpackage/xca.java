package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class xca extends LinearLayout {
    public final wqa a;
    public final TextView b;
    public final TextView c;

    public xca(Context context, atb atbVar) {
        super(context);
        setLayoutParams(new lc9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = gl.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        wqa wqaVar = new wqa(context);
        this.a = wqaVar;
        addView(wqaVar, vxe.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, vxe.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = etb.E8;
        cub.X(textView, i2, atbVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        cub.Y(textView2, cub.g(i2, 102), atbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
