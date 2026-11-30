package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class wla extends FrameLayout implements qrb {
    public final trb a;
    public final qy8 b;
    public final View c;

    public wla(int i, Context context, boolean z, trb trbVar, q0a q0aVar) {
        super(context);
        int i2;
        int i3;
        this.a = trbVar;
        qy8 qy8Var = new qy8(context, trbVar);
        this.b = qy8Var;
        int i4 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.v0(i4, trbVar), 2, -1);
        rsb M = vsb.M(i4);
        qy8Var.setBackground(f0);
        vsb.j(qy8Var, f0, null, M, trbVar);
        addView(qy8Var, rwe.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = xrb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{xrb.p1(0.4f, xrb.v0(i5, trbVar)), xrb.v0(i5, trbVar)}));
        addView(view, rwe.c(60.0f, -1));
        d51 d51Var = new d51(trbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            i2 = 2131748075;
        } else {
            i2 = 2131748073;
        }
        spannableStringBuilder.append((CharSequence) xd6.M0(i2, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new gn2(2131232250, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        d51Var.i(spannableStringBuilder, false, true);
        addView(d51Var, rwe.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        d51Var.setOnClickListener(new cr8(q0aVar, (byte) 26));
        v86 v86Var = new v86(context, trbVar);
        v86Var.setTextSize(1, 13.0f);
        v86Var.setTextAlignment(4);
        v86Var.setGravity(17);
        vsb.X(v86Var, xrb.G6, trbVar);
        vsb.G(v86Var, xrb.n6, trbVar);
        v86Var.setLineSpacing(hl.M(3.0f), 1.0f);
        if (z) {
            i3 = 2131748074;
        } else {
            i3 = 2131748072;
        }
        SpannableStringBuilder O2 = hl.O2(xd6.M0(i3, null), -1, 2, new q0a(q0aVar, (byte) 25), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(ef7.s1(i).l4.a2.f()));
        spannableString2.setSpan(new xbc(hl.o()), 0, spannableString2.length(), 33);
        v86Var.setText(hl.H2(O2, spannableString2, "%s"));
        addView(v86Var, rwe.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(145.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        trb trbVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    int i = xrb.d6;
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{xrb.p1(0.4f, xrb.v0(i, trbVar)), xrb.v0(i, trbVar)});
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }
}
