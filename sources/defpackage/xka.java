package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class xka extends FrameLayout implements tqb {
    public final wqb a;
    public final rx8 b;
    public final View c;

    public xka(int i, Context context, boolean z, wqb wqbVar, xy9 xy9Var) {
        super(context);
        int i2;
        int i3;
        this.a = wqbVar;
        rx8 rx8Var = new rx8(context, wqbVar);
        this.b = rx8Var;
        int i4 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i4, wqbVar), 2, -1);
        wrb M = asb.M(i4);
        rx8Var.setBackground(f0);
        asb.j(rx8Var, f0, null, M, wqbVar);
        addView(rx8Var, dve.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = brb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{brb.p1(0.4f, brb.v0(i5, wqbVar)), brb.v0(i5, wqbVar)}));
        addView(view, dve.c(60.0f, -1));
        c61 c61Var = new c61(wqbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131748051;
        } else {
            i2 = 2131748049;
        }
        spannableStringBuilder.append((CharSequence) nd6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new do2(2131232248, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        c61Var.i(spannableStringBuilder, false, true);
        addView(c61Var, dve.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        c61Var.setOnClickListener(new uo8(xy9Var, (byte) 29));
        n86 n86Var = new n86(context, wqbVar);
        n86Var.setTextSize(1, 13.0f);
        n86Var.setTextAlignment(4);
        n86Var.setGravity(17);
        asb.X(n86Var, brb.G6, wqbVar);
        asb.G(n86Var, brb.n6, wqbVar);
        n86Var.setLineSpacing(hm.L(3.0f), 1.0f);
        if (z) {
            i3 = 2131748050;
        } else {
            i3 = 2131748048;
        }
        SpannableStringBuilder N2 = hm.N2(nd6.M0(i3, null), -1, 2, new xy9(xy9Var, (byte) 26), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(ye7.t1(i).m4.Z1.f()));
        spannableString2.setSpan(new bbc(hm.o()), 0, spannableString2.length(), 33);
        n86Var.setText(hm.G2(N2, spannableString2, "%s"));
        addView(n86Var, dve.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.d6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        wqb wqbVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    int i = brb.d6;
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{brb.p1(0.4f, brb.v0(i, wqbVar)), brb.v0(i, wqbVar)});
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }
}
