package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class zma extends FrameLayout implements ssb {
    public final vsb a;
    public final qz8 b;
    public final View c;

    public zma(int i, Context context, boolean z, vsb vsbVar, j0a j0aVar) {
        super(context);
        int i2;
        int i3;
        this.a = vsbVar;
        qz8 qz8Var = new qz8(context, vsbVar);
        this.b = qz8Var;
        int i4 = zsb.i6;
        rf0 f0 = zsb.f0(zsb.v0(i4, vsbVar), 2, -1);
        ttb M = xtb.M(i4);
        qz8Var.setBackground(f0);
        xtb.j(qz8Var, f0, null, M, vsbVar);
        addView(qz8Var, rxe.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = zsb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{zsb.p1(0.4f, zsb.v0(i5, vsbVar)), zsb.v0(i5, vsbVar)}));
        addView(view, rxe.c(60.0f, -1));
        o51 o51Var = new o51(vsbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131748075;
        } else {
            i2 = 2131748073;
        }
        spannableStringBuilder.append((CharSequence) ue6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new zn2(2131232250, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        o51Var.i(spannableStringBuilder, false, true);
        addView(o51Var, rxe.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        o51Var.setOnClickListener(new ds8(j0aVar, (byte) 26));
        t96 t96Var = new t96(context, vsbVar);
        t96Var.setTextSize(1, 13.0f);
        t96Var.setTextAlignment(4);
        t96Var.setGravity(17);
        xtb.X(t96Var, zsb.G6, vsbVar);
        xtb.G(t96Var, zsb.n6, vsbVar);
        t96Var.setLineSpacing(gl.M(3.0f), 1.0f);
        if (z) {
            i3 = 2131748074;
        } else {
            i3 = 2131748072;
        }
        SpannableStringBuilder O2 = gl.O2(ue6.M0(i3, null), -1, 2, new j0a(j0aVar, (byte) 29), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(fg7.s1(i).l4.a2.f()));
        spannableString2.setSpan(new zcc(gl.o()), 0, spannableString2.length(), 33);
        t96Var.setText(gl.H2(O2, spannableString2, "%s"));
        addView(t96Var, rxe.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.d6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        vsb vsbVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    int i = zsb.d6;
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{zsb.p1(0.4f, zsb.v0(i, vsbVar)), zsb.v0(i, vsbVar)});
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }
}
