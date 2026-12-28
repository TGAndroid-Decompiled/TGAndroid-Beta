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
public final class z15 extends LinearLayout {
    public final u15 a;
    public final cg0 b;
    public final zc c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final b25 h;

    public z15(b25 b25Var, Context context) {
        super(context);
        int i;
        this.h = b25Var;
        setOrientation(0);
        setGravity(16);
        setOutlineProvider(null);
        int i2 = b25.U1;
        wie wieVar = b25Var.K0;
        int i3 = b25Var.x1;
        u15 u15Var = new u15(context, wieVar);
        this.a = u15Var;
        addView(u15Var, nqh.t(18, 18, 16, 20, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        byte b = b25Var.k1;
        if (b == 3) {
            i = 24;
        } else {
            i = 28;
        }
        frameLayout.addView(cg0Var, nqh.e(i, i, 17));
        zc zcVar = new zc(context, (byte) 4);
        this.c = zcVar;
        frameLayout.addView(zcVar, nqh.e(24, 24, 17));
        if (b == 3) {
            cg0Var.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
        }
        addView(frameLayout, nqh.t(28, 28, 16, 14, 0, 0, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(i3);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (b == 0) {
            textView.setTypeface(nm.o());
        }
        addView(textView, nqh.q(-2, -2, 0.0f, 16, 10, 0, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 10.0f);
        textView2.setTextColor(-14509328);
        textView2.setGravity(17);
        textView2.setPadding(nm.M(5.0f), 0, nm.M(5.0f), 0);
        textView2.setBackground(aje.Z(nm.M(7.0f), aje.q1(0.1f, -14509328)));
        addView(textView2, nqh.q(-2, 15, 0.0f, 16, 6, 0, 0, 0));
        addView(new View(context), nqh.l(1.0f, 0, 1));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTypeface(nm.o());
        textView3.setTextColor(i3);
        textView3.setSingleLine();
        Drawable mutate = context.getResources().getDrawable(2131231968).mutate();
        mutate.setBounds(0, 0, nm.M(13.0f), nm.M(13.0f));
        textView3.setCompoundDrawables(mutate, null, null, null);
        textView3.setCompoundDrawablePadding(nm.M(3.0f));
        addView(textView3, nqh.q(-2, -2, 0.0f, 16, 8, 0, 20, 0));
    }
}
