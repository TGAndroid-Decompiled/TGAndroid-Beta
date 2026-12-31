package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class yv4 extends LinearLayout {
    public final k61 a;
    public final k61 b;
    public final k61 c;
    public final long d;

    public yv4(Context context, int i) {
        super(context);
        int i2;
        pwb a = md0.a(i);
        setOrientation(1);
        wf0 wf0Var = new wf0(context);
        wf0Var.setImageDrawable(new a79(2131624334, pm.M(110.0f), pm.M(110.0f)));
        if (!pm.S1()) {
            addView(wf0Var, g2i.r(110, 110, 49));
        }
        TextView k = dd8.k(context, 1, 20.0f);
        bwe.X(k, ave.A6, null);
        k.setGravity(1);
        k.setText(rf6.M0(2131750363, null));
        k.setTypeface(pm.o());
        addView(k, g2i.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        bwe.X(textView, ave.W6, null);
        textView.setGravity(1);
        if (zhf.h(i).p()) {
            i2 = 2131750358;
        } else {
            i2 = 2131750359;
        }
        textView.setText(rf6.M0(i2, null));
        textView.setMaxWidth(pm.M(260.0f));
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView, g2i.t(-2, -2, 49, 0, 0, 0, 14));
        k61 k61Var = new k61(null, context, true);
        this.a = k61Var;
        k61Var.f();
        k61Var.i(rf6.M0(2131750362, null), false, true);
        addView(k61Var, g2i.r(-2, 44, 49));
        k61 k61Var2 = new k61(null, context, false);
        this.b = k61Var2;
        k61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new fn2(2131232508, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) rf6.M0(2131750360, null));
        k61Var2.i(spannableStringBuilder, false, true);
        addView(k61Var2, g2i.t(-2, 44, 49, 0, 8, 0, 0));
        k61 k61Var3 = new k61(null, context, false);
        this.c = k61Var3;
        k61Var3.f();
        k61Var3.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
        ArrayList<Long> arrayList = a.document_id;
        if (arrayList != null && !arrayList.isEmpty()) {
            long longValue = a.document_id.get(0).longValue();
            this.d = longValue;
            spannableStringBuilder2.setSpan(new pn(longValue, (Paint.FontMetricsInt) null), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) "  ");
        } else {
            this.d = 0L;
        }
        spannableStringBuilder2.append((CharSequence) rf6.M0(2131743210, null));
        k61Var3.i(spannableStringBuilder2, false, true);
        addView(k61Var3, g2i.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(pm.M(44.0f), 1073741824);
        k61 k61Var = this.a;
        k61Var.setUseWrapContent(true);
        k61 k61Var2 = this.b;
        k61Var2.setUseWrapContent(true);
        k61 k61Var3 = this.c;
        k61Var3.setUseWrapContent(true);
        k61Var.measure(makeMeasureSpec, makeMeasureSpec2);
        k61Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        k61Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        k61Var.setUseWrapContent(false);
        k61Var2.setUseWrapContent(false);
        k61Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(k61Var.getMeasuredWidth(), k61Var2.getMeasuredWidth()), k61Var3.getMeasuredWidth());
        k61Var.getLayoutParams().width = pm.M(80.0f) + max;
        k61Var2.getLayoutParams().width = pm.M(80.0f) + max;
        k61Var3.getLayoutParams().width = pm.M(80.0f) + max;
        super.onMeasure(i, i2);
    }

    public void setUseAnEmojiVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.c.setVisibility(i);
    }
}
