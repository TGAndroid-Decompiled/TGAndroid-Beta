package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class w8c extends FrameLayout implements ssb {
    public final vsb a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final qh2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public w8c(Context context, vsb vsbVar) {
        super(context);
        this.a = vsbVar;
        setClipToPadding(false);
        setPadding(gl.M(20.0f), gl.M(12.0f), gl.M(20.0f), gl.M(6.0f));
        LinearLayout i = jm9.i(context, 0);
        addView(i, rxe.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o1("fonts/rextrabold.ttf"));
        i.addView(textView, rxe.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(gl.M(6.0f), gl.M(1.0f), gl.M(2.0f), gl.M(1.0f));
        c4f.a(linearLayout);
        i.addView(linearLayout, rxe.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, rxe.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230876);
        linearLayout.addView(imageView, rxe.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(gl.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(gl.o1("fonts/rextrabold.ttf"));
        i.addView(textView3, rxe.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(gl.M(4.0f), gl.M(3.0f), gl.M(4.0f), gl.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        qh2 qh2Var = new qh2(20, vsbVar, context);
        this.n = qh2Var;
        qh2Var.b(zsb.h7, zsb.j7, zsb.k7);
        qh2Var.setDrawUnchecked(true);
        qh2Var.a(false, false);
        qh2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(qh2Var, rxe.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        nf4.x(textView4, zsb.j5, vsbVar, 1, 14.0f);
        textView4.setText(ue6.M0(2131754992, null));
        linearLayout2.addView(textView4, rxe.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, rxe.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        c4f.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(gl.M(6.0f), gl.M(3.0f), gl.M(6.0f), gl.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, rxe.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        c4f.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231974);
        linearLayout3.addView(imageView2, rxe.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(gl.o());
        textView5.setText(ue6.M0(2131755000, null));
        linearLayout3.addView(textView5, rxe.r(-2, -2, 16));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.L6));
        hashSet.add(Integer.valueOf(zsb.i6));
        hashSet.add(Integer.valueOf(zsb.Fi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        rf0 rf0Var;
        int i = zsb.G6;
        vsb vsbVar = this.a;
        this.c.setTextColor(zsb.v0(i, vsbVar));
        int i2 = zsb.L6;
        this.d.setTextColor(zsb.v0(i2, vsbVar));
        this.e.setTextColor(zsb.v0(i, vsbVar));
        this.f.setColorFilter(new PorterDuffColorFilter(zsb.v0(i2, vsbVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            rf0Var = zsb.Y(zsb.p1(0.1f, zsb.w0(null, i2, false)), gl.M(10.0f), gl.M(10.0f));
        } else {
            rf0Var = null;
        }
        linearLayout.setBackground(rf0Var);
        if (linearLayout.isClickable()) {
            c4f.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(zsb.Y(zsb.v0(zsb.i6, vsbVar), 24, 24));
        int i3 = zsb.Fi;
        this.s.setColorFilter(new PorterDuffColorFilter(zsb.v0(i3, vsbVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(zsb.v0(i3, vsbVar));
        this.r.setBackground(zsb.Y(zsb.p1(0.1f, zsb.v0(i3, vsbVar)), gl.M(8.0f), gl.M(8.0f)));
    }
}
