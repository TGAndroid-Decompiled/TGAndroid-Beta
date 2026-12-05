package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class zoa extends FrameLayout implements evb {
    public final hvb a;
    public final t19 b;
    public final View c;

    public zoa(int i, Context context, boolean z, hvb hvbVar, yma ymaVar) {
        super(context);
        int i2;
        int i3;
        this.a = hvbVar;
        t19 t19Var = new t19(context, hvbVar);
        this.b = t19Var;
        int i4 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.v0(i4, hvbVar), 2, -1);
        fwb M = jwb.M(i4);
        t19Var.setBackground(f0);
        jwb.j(t19Var, f0, null, M, hvbVar);
        addView(t19Var, j0f.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = lvb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{lvb.p1(0.4f, lvb.v0(i5, hvbVar)), lvb.v0(i5, hvbVar)}));
        addView(view, j0f.c(60.0f, -1));
        b61 b61Var = new b61(hvbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131748072;
        } else {
            i2 = 2131748070;
        }
        spannableStringBuilder.append((CharSequence) ag6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new no2(2131232250, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        b61Var.i(spannableStringBuilder, false, true);
        addView(b61Var, j0f.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        b61Var.setOnClickListener(new au8(ymaVar, (byte) 27));
        ya6 ya6Var = new ya6(context, hvbVar);
        ya6Var.setTextSize(1, 13.0f);
        ya6Var.setTextAlignment(4);
        ya6Var.setGravity(17);
        jwb.X(ya6Var, lvb.G6, hvbVar);
        jwb.G(ya6Var, lvb.n6, hvbVar);
        ya6Var.setLineSpacing(pl.M(3.0f), 1.0f);
        if (z) {
            i3 = 2131748071;
        } else {
            i3 = 2131748069;
        }
        SpannableStringBuilder P2 = pl.P2(ag6.M0(i3, null), -1, 2, new yma(ymaVar, (byte) 3), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(kh7.s1(i).n4.c2.f()));
        spannableString2.setSpan(new ofc(pl.o()), 0, spannableString2.length(), 33);
        ya6Var.setText(pl.I2(P2, spannableString2, "%s"));
        addView(ya6Var, j0f.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.d6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        hvb hvbVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    int i = lvb.d6;
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{lvb.p1(0.4f, lvb.v0(i, hvbVar)), lvb.v0(i, hvbVar)});
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }
}
