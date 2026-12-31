package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class yn8 extends FrameLayout {
    public final on a;
    public final TextView b;
    public final zg2 c;
    public final do8 d;
    public final zn8 e;

    public yn8(zn8 zn8Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.e = zn8Var;
        this.d = zn8Var.s;
        bwe.h(ave.c5, null, this);
        on onVar = new on(getContext());
        this.a = onVar;
        onVar.setTextSize(1, 14.0f);
        onVar.setTypeface(pm.o());
        int i7 = ave.Z6;
        bwe.X(onVar, i7, null);
        onVar.setSingleLine(true);
        onVar.setEllipsize(TextUtils.TruncateAt.END);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        onVar.setGravity(i | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        bwe.X(textView, i7, null);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        zg2 zg2Var = new zg2(this, getContext(), (byte) 3);
        this.c = zg2Var;
        zg2Var.setTextSize(pm.M(14.0f));
        bwe.U(zg2Var, i7, null);
        if (rf6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        zg2Var.setGravity(i3);
        zg2Var.setOnClickListener(new bo8(this, (byte) 0));
        boolean z = rf6.a0;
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
        addView(onVar, g2i.d(-2, -1.0f, i8, i5, 0.0f, z ? 16 : 0, 0.0f));
        if (rf6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        addView(textView, g2i.d(-2, -1.0f, i6 | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(zg2Var, g2i.d(-2, -1.0f, (rf6.a0 ? 3 : 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        on onVar = this.a;
        if (arrayList != null) {
            ws7.i(onVar);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
            cw6.j(arrayList, str, spannableStringBuilder2, -1);
            CharSequence m = wx3.m(spannableStringBuilder2, onVar.getPaint().getFontMetricsInt(), false, null, 0);
            z77.Q5(m, arrayList, onVar.getPaint().getFontMetricsInt(), false);
            onVar.setText(m);
        } else {
            onVar.setText(wx3.m(str, onVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        if (rf6.a0) {
            spannableStringBuilder = new SpannableStringBuilder(vp1.o(i, "% – "));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(of4.q(i, " – ", "%"));
        }
        spannableStringBuilder.setSpan(new xef(pm.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder);
        zg2 zg2Var = this.c;
        if (i3 == 0) {
            if (this.d.r1.quiz) {
                zg2Var.c(rf6.G(i2, "Answer", new Object[0]), z, true);
            } else {
                zg2Var.c(rf6.G(i2, "Vote", new Object[0]), z, true);
            }
        } else if (i3 == 1) {
            zg2Var.c(rf6.M0(2131746702, null), z, true);
        } else {
            zg2Var.c(rf6.M0(2131746706, null), z, true);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = rf6.a0;
        TextView textView = this.b;
        on onVar = this.a;
        if (z2) {
            int left = onVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
            return;
        }
        int right = onVar.getRight();
        textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), 1073741824);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        zg2 zg2Var = this.c;
        measureChildWithMargins(zg2Var, i, 0, makeMeasureSpec, 0);
        int measuredWidth = zg2Var.getMeasuredWidth() + textView.getMeasuredWidth();
        measureChildWithMargins(this.a, i, pm.M(32.0f) + measuredWidth, makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(32.0f));
    }
}
