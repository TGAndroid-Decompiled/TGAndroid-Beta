package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ww4 extends LinearLayout {
    public final l61 a;
    public final l61 b;
    public final l61 c;
    public final long d;

    public ww4(Context context, int i) {
        super(context);
        int i2;
        TLRPC.TL_emojiList a = yc0.a(i);
        setOrientation(1);
        lf0 lf0Var = new lf0(context);
        lf0Var.setImageDrawable(new ia9(2131624320, bm.M(110.0f), bm.M(110.0f)));
        if (!bm.R1()) {
            addView(lf0Var, k1f.r(110, 110, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        lxb.X(textView, nwb.G6, null);
        textView.setGravity(1);
        textView.setText(kh6.M0(2131750437, null));
        textView.setTypeface(bm.o());
        addView(textView, k1f.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        lxb.X(textView2, nwb.c7, null);
        textView2.setGravity(1);
        if (njc.h(i).p()) {
            i2 = 2131750432;
        } else {
            i2 = 2131750433;
        }
        textView2.setText(kh6.M0(i2, null));
        textView2.setMaxWidth(bm.M(260.0f));
        textView2.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView2, k1f.t(-2, -2, 49, 0, 0, 0, 14));
        l61 l61Var = new l61(null, context, true);
        this.a = l61Var;
        l61Var.f();
        l61Var.i(kh6.M0(2131750436, null), false, true);
        addView(l61Var, k1f.r(-2, 44, 49));
        l61 l61Var2 = new l61(null, context, false);
        this.b = l61Var2;
        l61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new wo2(2131232503, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) kh6.M0(2131750434, null));
        l61Var2.i(spannableStringBuilder, false, true);
        addView(l61Var2, k1f.t(-2, 44, 49, 0, 8, 0, 0));
        l61 l61Var3 = new l61(null, context, false);
        this.c = l61Var3;
        l61Var3.f();
        l61Var3.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
        ArrayList<Long> arrayList = a.document_id;
        if (arrayList != null && !arrayList.isEmpty()) {
            long longValue = a.document_id.get(0).longValue();
            this.d = longValue;
            spannableStringBuilder2.setSpan(new bn(longValue, (Paint.FontMetricsInt) null), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) "  ");
        } else {
            this.d = 0L;
        }
        spannableStringBuilder2.append((CharSequence) kh6.M0(2131743385, null));
        l61Var3.i(spannableStringBuilder2, false, true);
        addView(l61Var3, k1f.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(bm.M(44.0f), 1073741824);
        l61 l61Var = this.a;
        l61Var.setUseWrapContent(true);
        l61 l61Var2 = this.b;
        l61Var2.setUseWrapContent(true);
        l61 l61Var3 = this.c;
        l61Var3.setUseWrapContent(true);
        l61Var.measure(makeMeasureSpec, makeMeasureSpec2);
        l61Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        l61Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        l61Var.setUseWrapContent(false);
        l61Var2.setUseWrapContent(false);
        l61Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(l61Var.getMeasuredWidth(), l61Var2.getMeasuredWidth()), l61Var3.getMeasuredWidth());
        l61Var.getLayoutParams().width = bm.M(80.0f) + max;
        l61Var2.getLayoutParams().width = bm.M(80.0f) + max;
        l61Var3.getLayoutParams().width = bm.M(80.0f) + max;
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
