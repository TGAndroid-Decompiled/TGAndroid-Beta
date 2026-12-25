package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public abstract class vy8 extends FrameLayout {
    public final bo a;
    public final TextView b;
    public final fl2 c;
    public final xy8 d;

    public vy8(xy8 xy8Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.d = xy8Var;
        f8c.h(d7c.c5, null, this);
        bo boVar = new bo(getContext());
        this.a = boVar;
        boVar.setTextSize(1, 14.0f);
        boVar.setTypeface(cn.o());
        int i7 = d7c.Z6;
        f8c.X(boVar, i7, null);
        boVar.setSingleLine(true);
        boVar.setEllipsize(TextUtils.TruncateAt.END);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        boVar.setGravity(i | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        f8c.X(textView, i7, null);
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        fl2 fl2Var = new fl2(this, getContext(), (byte) 3);
        this.c = fl2Var;
        fl2Var.setTextSize(cn.M(14.0f));
        f8c.U(fl2Var, i7, null);
        if (uo6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        fl2Var.setGravity(i3);
        fl2Var.setOnClickListener(new uy8(this, (byte) 0));
        boolean z = uo6.a0;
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
        addView(boVar, eff.d(-2, -1.0f, i8, i5, 0.0f, z ? 16 : 0, 0.0f));
        if (uo6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        addView(textView, eff.d(-2, -1.0f, i6 | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(fl2Var, eff.d(-2, -1.0f, (uo6.a0 ? 3 : 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        bo boVar = this.a;
        if (arrayList != null) {
            v28.i(boVar);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
            i57.i(arrayList, str, spannableStringBuilder2, -1);
            CharSequence m = s24.m(spannableStringBuilder2, boVar.getPaint().getFontMetricsInt(), false, null, 0);
            qh7.O5(m, arrayList, boVar.getPaint().getFontMetricsInt(), false);
            boVar.setText(m);
        } else {
            boVar.setText(s24.m(str, boVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        if (uo6.a0) {
            spannableStringBuilder = new SpannableStringBuilder(bs1.o(i, "% – "));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(pl4.p(i, " – ", "%"));
        }
        spannableStringBuilder.setSpan(new vrc(cn.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder);
        fl2 fl2Var = this.c;
        if (i3 == 0) {
            if (this.d.r1.quiz) {
                fl2Var.c(uo6.G(i2, "Answer", new Object[0]), z, true);
            } else {
                fl2Var.c(uo6.G(i2, "Vote", new Object[0]), z, true);
            }
        } else if (i3 == 1) {
            fl2Var.c(uo6.M0(2131746735, null), z, true);
        } else {
            fl2Var.c(uo6.M0(2131746739, null), z, true);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = uo6.a0;
        TextView textView = this.b;
        bo boVar = this.a;
        if (z2) {
            int left = boVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
            return;
        }
        int right = boVar.getRight();
        textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), 1073741824);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        fl2 fl2Var = this.c;
        measureChildWithMargins(fl2Var, i, 0, makeMeasureSpec, 0);
        int measuredWidth = fl2Var.getMeasuredWidth() + textView.getMeasuredWidth();
        measureChildWithMargins(this.a, i, cn.M(32.0f) + measuredWidth, makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(32.0f));
    }
}
