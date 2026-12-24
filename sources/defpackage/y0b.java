package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class y0b extends FrameLayout implements e8c {
    public final h8c a;
    public final tc9 b;
    public final View c;

    public y0b(int i, Context context, boolean z, h8c h8cVar, fka fkaVar) {
        super(context);
        int i2;
        int i3;
        this.a = h8cVar;
        tc9 tc9Var = new tc9(context, h8cVar);
        tc9Var.I0 = true;
        this.b = tc9Var;
        int i4 = l8c.c6;
        l4a d0 = l8c.d0(l8c.u0(i4, h8cVar), 2, -1);
        j9c M = n9c.M(i4);
        tc9Var.setBackground(d0);
        n9c.j(tc9Var, d0, null, M, h8cVar);
        addView(tc9Var, mgf.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = l8c.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{l8c.q1(0.4f, l8c.u0(i5, h8cVar)), l8c.u0(i5, h8cVar)}));
        addView(view, mgf.c(60.0f, -1));
        f81 f81Var = new f81(h8cVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131747960;
        } else {
            i2 = 2131747958;
        }
        spannableStringBuilder.append((CharSequence) xo6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new pr2(2131232257, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        f81Var.i(spannableStringBuilder, false, true);
        addView(f81Var, mgf.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        f81Var.setOnClickListener(new rxa(fkaVar, (byte) 2));
        vj6 vj6Var = new vj6(context, h8cVar);
        vj6Var.setTextSize(1, 13.0f);
        vj6Var.setTextAlignment(4);
        vj6Var.setGravity(17);
        n9c.X(vj6Var, l8c.A6, h8cVar);
        n9c.G(vj6Var, l8c.h6, h8cVar);
        vj6Var.setLineSpacing(cn.M(3.0f), 1.0f);
        if (z) {
            i3 = 2131747959;
        } else {
            i3 = 2131747957;
        }
        SpannableStringBuilder R2 = cn.R2(xo6.M0(i3, null), -1, 2, new fka(fkaVar, (byte) 19), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(pq7.v1(i).r4.g2.f()));
        spannableString2.setSpan(new etc(cn.o()), 0, spannableString2.length(), 33);
        vj6Var.setText(cn.K2(R2, spannableString2, "%s"));
        addView(vj6Var, mgf.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        h8c h8cVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    int i = l8c.X5;
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{l8c.q1(0.4f, l8c.u0(i, h8cVar)), l8c.u0(i, h8cVar)});
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }
}
