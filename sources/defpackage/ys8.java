package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public abstract class ys8 extends FrameLayout {
    public final mn a;
    public final TextView b;
    public final mi2 c;
    public final at8 d;

    public ys8(at8 at8Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.d = at8Var;
        ane.h(yle.c5, null, this);
        mn mnVar = new mn(getContext());
        this.a = mnVar;
        mnVar.setTextSize(1, 14.0f);
        mnVar.setTypeface(nm.o());
        int i7 = yle.Z6;
        ane.X(mnVar, i7, null);
        mnVar.setSingleLine(true);
        mnVar.setEllipsize(TextUtils.TruncateAt.END);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        mnVar.setGravity(i | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        ane.X(textView, i7, null);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        mi2 mi2Var = new mi2(this, getContext(), (byte) 3);
        this.c = mi2Var;
        mi2Var.setTextSize(nm.M(14.0f));
        ane.U(mi2Var, i7, null);
        if (fj6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        mi2Var.setGravity(i3);
        mi2Var.setOnClickListener(new xs8(this, (byte) 0));
        boolean z = fj6.a0;
        if (z) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i8 = i4 | 48;
        if (z) {
            i5 = 0;
        } else {
            i5 = 16;
        }
        addView(mnVar, euh.d(-2, -1.0f, i8, i5, 0.0f, z ? 16 : 0, 0.0f));
        if (fj6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        addView(textView, euh.d(-2, -1.0f, i6 | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(mi2Var, euh.d(-2, -1.0f, (fj6.a0 ? 3 : 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        mn mnVar = this.a;
        if (arrayList != null) {
            ex7.i(mnVar);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
            zz6.j(arrayList, str, spannableStringBuilder2, -1);
            CharSequence m = oz3.m(spannableStringBuilder2, mnVar.getPaint().getFontMetricsInt(), false, null, 0);
            dc7.Q5(m, arrayList, mnVar.getPaint().getFontMetricsInt(), false);
            mnVar.setText(m);
        } else {
            mnVar.setText(oz3.m(str, mnVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        if (fj6.a0) {
            spannableStringBuilder = new SpannableStringBuilder(oq1.o(i, "% – "));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(sh4.p(i, " – ", "%"));
        }
        spannableStringBuilder.setSpan(new s6f(nm.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder);
        mi2 mi2Var = this.c;
        if (i3 == 0) {
            if (this.d.r1.quiz) {
                mi2Var.c(fj6.G(i2, "Answer", new Object[0]), z, true);
            } else {
                mi2Var.c(fj6.G(i2, "Vote", new Object[0]), z, true);
            }
        } else if (i3 == 1) {
            mi2Var.c(fj6.M0(2131746702, null), z, true);
        } else {
            mi2Var.c(fj6.M0(2131746706, null), z, true);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = fj6.a0;
        TextView textView = this.b;
        mn mnVar = this.a;
        if (z2) {
            int left = mnVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
            return;
        }
        int right = mnVar.getRight();
        textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), 1073741824);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        mi2 mi2Var = this.c;
        measureChildWithMargins(mi2Var, i, 0, makeMeasureSpec, 0);
        int measuredWidth = mi2Var.getMeasuredWidth() + textView.getMeasuredWidth();
        measureChildWithMargins(this.a, i, nm.M(32.0f) + measuredWidth, makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(32.0f));
    }
}
