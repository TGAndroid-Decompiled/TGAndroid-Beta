package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ze9 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final rf9 c;

    public ze9(rf9 rf9Var, Context context) {
        super(context);
        this.c = rf9Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(rf9Var.y);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cm.o());
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(16);
        addView(textView, zdf.d(-1, -1.0f, 51, 15.0f, 8.0f, 15.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 13.0f);
        textView2.setTypeface(cm.o());
        textView2.setGravity(17);
        textView2.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
        textView2.setText(on6.M0(2131743398, null));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(620756991);
        gradientDrawable.setCornerRadius(cm.M(13.0f));
        textView2.setBackground(gradientDrawable);
        textView2.setOnClickListener(new b19(this, (byte) 10));
        addView(textView2, zdf.d(-2, 26.0f, 21, 0.0f, 4.0f, 12.0f, 0.0f));
    }
}
