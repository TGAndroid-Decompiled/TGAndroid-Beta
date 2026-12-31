package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class vv2 extends LinearLayout {
    public final wf0 a;

    public vv2(Context context) {
        super(context);
        setOrientation(1);
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.setImageDrawable(new ke6(wf0Var, "m418 282.6c13.4-21.1 20.2-44.9 20.2-70.8 0-88.3-79.8-175.3-178.9-175.3-100.1 0-178.9 88-178.9 175.3 0 46.6 16.9 73.1 29.1 86.1-19.3 23.4-30.9 52.3-34.6 86.1-2.5 22.7 3.2 41.4 17.4 57.3 14.3 16 51.7 35 148.1 35 41.2 0 119.9-5.3 156.7-18.3 49.5-17.4 59.2-41.1 59.2-76.2 0-41.5-12.9-74.8-38.3-99.2z", pm.M(110.0f), pm.M(110.0f)));
        if (!pm.S1()) {
            addView(wf0Var, g2i.r(110, 110, 49));
        }
        TextView k = dd8.k(context, 1, 20.0f);
        bwe.X(k, ave.A6, null);
        k.setGravity(1);
        k.setText(rf6.M0(2131747755, null));
        k.setTypeface(pm.o());
        addView(k, g2i.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        bwe.X(textView, ave.W6, null);
        textView.setGravity(1);
        textView.setText(rf6.M0(2131747754, null));
        textView.setMaxWidth(pm.M(260.0f));
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView, g2i.t(-2, -2, 49, 0, 0, 0, 19));
        k61 k61Var = new k61(null, context, true);
        k61Var.setUseWrapContent(true);
        k61Var.f();
        k61Var.setPadding(pm.M(28.0f), 0, pm.M(28.0f), 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new fn2(2131231138, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) rf6.M0(2131747884, null));
        k61Var.i(spannableStringBuilder, false, true);
        addView(k61Var, g2i.r(-2, 44, 49));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.setImageDrawable(new a79(2131624332, pm.M(110.0f), pm.M(110.0f)));
    }
}
