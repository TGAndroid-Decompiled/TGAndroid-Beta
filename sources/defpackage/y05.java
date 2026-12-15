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
public final class y05 extends LinearLayout {
    public final t05 a;
    public final mf0 b;
    public final a15 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final b15 h;

    public y05(b15 b15Var, Context context) {
        super(context);
        int i;
        this.h = b15Var;
        setOrientation(0);
        setGravity(16);
        setOutlineProvider(null);
        Object obj = b15.N1;
        cyb cybVar = b15Var.H0;
        int i2 = b15Var.x1;
        t05 t05Var = new t05(context, cybVar);
        this.a = t05Var;
        addView(t05Var, l3f.t(18, 18, 16, 20, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        byte b = b15Var.h1;
        if (b == 3) {
            i = 24;
        } else {
            i = 28;
        }
        frameLayout.addView(mf0Var, l3f.e(i, i, 17));
        a15 a15Var = new a15(context);
        this.c = a15Var;
        frameLayout.addView(a15Var, l3f.e(24, 24, 17));
        if (b == 3) {
            mf0Var.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        addView(frameLayout, l3f.t(28, 28, 16, 14, 0, 0, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(i2);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (b == 0) {
            textView.setTypeface(bm.o());
        }
        addView(textView, l3f.q(-2, -2, 0.0f, 16, 10, 0, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 10.0f);
        textView2.setTextColor(-14509328);
        textView2.setGravity(17);
        textView2.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        textView2.setBackground(gyb.Y(bm.M(7.0f), gyb.p1(0.1f, -14509328)));
        addView(textView2, l3f.q(-2, 15, 0.0f, 16, 6, 0, 0, 0));
        addView(new View(context), l3f.l(1.0f, 0, 1));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTypeface(bm.o());
        textView3.setTextColor(i2);
        textView3.setSingleLine();
        Drawable mutate = context.getResources().getDrawable(2131231963).mutate();
        mutate.setBounds(0, 0, bm.M(13.0f), bm.M(13.0f));
        textView3.setCompoundDrawables(mutate, null, null, null);
        textView3.setCompoundDrawablePadding(bm.M(3.0f));
        addView(textView3, l3f.q(-2, -2, 0.0f, 16, 8, 0, 20, 0));
    }
}
