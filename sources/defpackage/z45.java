package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class z45 extends LinearLayout {
    public final u45 a;
    public final xf0 b;
    public final b55 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final c55 h;

    public z45(c55 c55Var, Context context) {
        super(context);
        int i;
        this.h = c55Var;
        setOrientation(0);
        setGravity(16);
        setOutlineProvider(null);
        Object obj = c55.Q1;
        f6c f6cVar = c55Var.K0;
        int i2 = c55Var.A1;
        u45 u45Var = new u45(context, f6cVar);
        this.a = u45Var;
        addView(u45Var, zdf.t(18, 18, 16, 20, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        xf0 xf0Var = new xf0(context);
        this.b = xf0Var;
        byte b = c55Var.k1;
        if (b == 3) {
            i = 24;
        } else {
            i = 28;
        }
        frameLayout.addView(xf0Var, zdf.e(i, i, 17));
        b55 b55Var = new b55(context);
        this.c = b55Var;
        frameLayout.addView(b55Var, zdf.e(24, 24, 17));
        if (b == 3) {
            xf0Var.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        addView(frameLayout, zdf.t(28, 28, 16, 14, 0, 0, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(i2);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (b == 0) {
            textView.setTypeface(cm.o());
        }
        addView(textView, zdf.q(-2, -2, 0.0f, 16, 10, 0, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 10.0f);
        textView2.setTextColor(-14509328);
        textView2.setGravity(17);
        textView2.setPadding(cm.M(5.0f), 0, cm.M(5.0f), 0);
        textView2.setBackground(j6c.Y(cm.M(7.0f), j6c.p1(0.1f, -14509328)));
        addView(textView2, zdf.q(-2, 15, 0.0f, 16, 6, 0, 0, 0));
        addView(new View(context), zdf.l(1.0f, 0, 1));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTypeface(cm.o());
        textView3.setTextColor(i2);
        textView3.setSingleLine();
        Drawable mutate = context.getResources().getDrawable(2131231967).mutate();
        mutate.setBounds(0, 0, cm.M(13.0f), cm.M(13.0f));
        textView3.setCompoundDrawables(mutate, null, null, null);
        textView3.setCompoundDrawablePadding(cm.M(3.0f));
        addView(textView3, zdf.q(-2, -2, 0.0f, 16, 8, 0, 20, 0));
    }
}
