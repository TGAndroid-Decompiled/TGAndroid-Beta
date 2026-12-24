package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class zx2 extends LinearLayout {
    public final mf0 a;

    public zx2(Context context) {
        super(context);
        setOrientation(1);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setImageDrawable(new gi6(mf0Var, "m418 282.6c13.4-21.1 20.2-44.9 20.2-70.8 0-88.3-79.8-175.3-178.9-175.3-100.1 0-178.9 88-178.9 175.3 0 46.6 16.9 73.1 29.1 86.1-19.3 23.4-30.9 52.3-34.6 86.1-2.5 22.7 3.2 41.4 17.4 57.3 14.3 16 51.7 35 148.1 35 41.2 0 119.9-5.3 156.7-18.3 49.5-17.4 59.2-41.1 59.2-76.2 0-41.5-12.9-74.8-38.3-99.2z", bm.M(110.0f), bm.M(110.0f)));
        if (!bm.S1()) {
            addView(mf0Var, o6f.r(110, 110, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        r1c.X(textView, p0c.A6, null);
        textView.setGravity(1);
        textView.setText(wi6.M0(2131747816, null));
        textView.setTypeface(bm.o());
        addView(textView, o6f.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        r1c.X(textView2, p0c.W6, null);
        textView2.setGravity(1);
        textView2.setText(wi6.M0(2131747815, null));
        textView2.setMaxWidth(bm.M(260.0f));
        textView2.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView2, o6f.t(-2, -2, 49, 0, 0, 0, 19));
        l61 l61Var = new l61(null, context, true);
        l61Var.setUseWrapContent(true);
        l61Var.f();
        l61Var.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new gp2(2131231137, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) wi6.M0(2131747945, null));
        l61Var.i(spannableStringBuilder, false, true);
        addView(l61Var, o6f.r(-2, 44, 49));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.setImageDrawable(new cd9(2131624319, bm.M(110.0f), bm.M(110.0f)));
    }
}
