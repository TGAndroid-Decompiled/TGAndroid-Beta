package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public abstract class yn8 extends FrameLayout {
    public final nm a;
    public final TextView b;
    public final gi2 c;
    public final ao8 d;

    public yn8(ao8 ao8Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.d = ao8Var;
        uub.h(wtb.i5, null, this);
        nm nmVar = new nm(getContext());
        this.a = nmVar;
        nmVar.setTextSize(1, 14.0f);
        nmVar.setTypeface(ol.o());
        int i7 = wtb.f7;
        uub.X(nmVar, i7, null);
        nmVar.setSingleLine(true);
        nmVar.setEllipsize(TextUtils.TruncateAt.END);
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        nmVar.setGravity(i | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        uub.X(textView, i7, null);
        if (of6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        gi2 gi2Var = new gi2(this, getContext(), (byte) 3);
        this.c = gi2Var;
        gi2Var.setTextSize(ol.M(14.0f));
        uub.U(gi2Var, i7, null);
        if (of6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        gi2Var.setGravity(i3);
        gi2Var.setOnClickListener(new nv7(this, (byte) 23));
        boolean z = of6.a0;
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
        addView(nmVar, sye.d(-2, -1.0f, i8, i5, 0.0f, z ? 16 : 0, 0.0f));
        if (of6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        addView(textView, sye.d(-2, -1.0f, i6 | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(gi2Var, sye.d(-2, -1.0f, (of6.a0 ? 3 : 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        nm nmVar = this.a;
        if (arrayList != null) {
            ds7.i(nmVar);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
            gw6.h(arrayList, str, spannableStringBuilder2, -1);
            CharSequence m = sx3.m(spannableStringBuilder2, nmVar.getPaint().getFontMetricsInt(), false, null, 0);
            s87.B5(m, arrayList, nmVar.getPaint().getFontMetricsInt(), false);
            nmVar.setText(m);
        } else {
            nmVar.setText(sx3.m(str, nmVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        if (of6.a0) {
            spannableStringBuilder = new SpannableStringBuilder(cq1.n(i, "% – "));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(ig4.n(i, " – ", "%"));
        }
        spannableStringBuilder.setSpan(new ydc(ol.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder);
        gi2 gi2Var = this.c;
        if (i3 == 0) {
            if (this.d.o1.quiz) {
                gi2Var.c(of6.G(i2, "Answer", new Object[0]), z, true);
            } else {
                gi2Var.c(of6.G(i2, "Vote", new Object[0]), z, true);
            }
        } else if (i3 == 1) {
            gi2Var.c(of6.M0(2131746885, null), z, true);
        } else {
            gi2Var.c(of6.M0(2131746889, null), z, true);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = of6.a0;
        TextView textView = this.b;
        nm nmVar = this.a;
        if (z2) {
            int left = nmVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
            return;
        }
        int right = nmVar.getRight();
        textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ol.M(32.0f), 1073741824);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        gi2 gi2Var = this.c;
        measureChildWithMargins(gi2Var, i, 0, makeMeasureSpec, 0);
        int measuredWidth = gi2Var.getMeasuredWidth() + textView.getMeasuredWidth();
        measureChildWithMargins(this.a, i, ol.M(32.0f) + measuredWidth, makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), ol.M(32.0f));
    }
}
