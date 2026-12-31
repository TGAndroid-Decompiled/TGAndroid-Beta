package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class yka extends FrameLayout implements tue {
    public final wue a;
    public final f09 b;
    public final View c;

    public yka(int i, Context context, boolean z, wue wueVar, d5a d5aVar) {
        super(context);
        int i2;
        int i3;
        this.a = wueVar;
        f09 f09Var = new f09(context, wueVar);
        f09Var.I0 = true;
        this.b = f09Var;
        int i4 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i4, wueVar), 2, -1);
        xve M = bwe.M(i4);
        f09Var.setBackground(d0);
        bwe.j(f09Var, d0, null, M, wueVar);
        addView(f09Var, g2i.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = ave.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{ave.q1(0.4f, ave.u0(i5, wueVar)), ave.u0(i5, wueVar)}));
        addView(view, g2i.c(60.0f, -1));
        k61 k61Var = new k61(wueVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131747930;
        } else {
            i2 = 2131747928;
        }
        spannableStringBuilder.append((CharSequence) rf6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new fn2(2131232257, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        k61Var.i(spannableStringBuilder, false, true);
        addView(k61Var, g2i.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        k61Var.setOnClickListener(new nea(d5aVar, (byte) 3));
        aa6 aa6Var = new aa6(context, wueVar);
        aa6Var.setTextSize(1, 13.0f);
        aa6Var.setTextAlignment(4);
        aa6Var.setGravity(17);
        bwe.X(aa6Var, ave.A6, wueVar);
        bwe.G(aa6Var, ave.h6, wueVar);
        aa6Var.setLineSpacing(pm.M(3.0f), 1.0f);
        if (z) {
            i3 = 2131747929;
        } else {
            i3 = 2131747927;
        }
        SpannableStringBuilder S2 = pm.S2(rf6.M0(i3, null), -1, 2, new d5a(d5aVar, (byte) 21), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(gg7.w1(i).r4.j2.f()));
        spannableString2.setSpan(new xef(pm.o()), 0, spannableString2.length(), 33);
        aa6Var.setText(pm.L2(S2, spannableString2, "%s"));
        addView(aa6Var, g2i.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        wue wueVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    int i = ave.X5;
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{ave.q1(0.4f, ave.u0(i, wueVar)), ave.u0(i, wueVar)});
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }
}
