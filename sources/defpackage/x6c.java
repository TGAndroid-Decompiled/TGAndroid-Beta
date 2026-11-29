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
public final class x6c extends FrameLayout implements tqb {
    public final wqb a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final vh2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public x6c(Context context, wqb wqbVar) {
        super(context);
        this.a = wqbVar;
        setClipToPadding(false);
        setPadding(hm.L(20.0f), hm.L(12.0f), hm.L(20.0f), hm.L(6.0f));
        LinearLayout j = mk9.j(context, 0);
        addView(j, dve.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hm.n1("fonts/rextrabold.ttf"));
        j.addView(textView, dve.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(hm.L(6.0f), hm.L(1.0f), hm.L(2.0f), hm.L(1.0f));
        s1f.a(linearLayout);
        j.addView(linearLayout, dve.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hm.n1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, dve.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230874);
        linearLayout.addView(imageView, dve.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(hm.L(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(hm.n1("fonts/rextrabold.ttf"));
        j.addView(textView3, dve.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(hm.L(4.0f), hm.L(3.0f), hm.L(4.0f), hm.L(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        vh2 vh2Var = new vh2(20, wqbVar, context);
        this.n = vh2Var;
        vh2Var.b(brb.h7, brb.j7, brb.k7);
        vh2Var.setDrawUnchecked(true);
        vh2Var.a(false, false);
        vh2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(vh2Var, dve.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        te4.w(textView4, brb.j5, wqbVar, 1, 14.0f);
        textView4.setText(nd6.M0(2131754992, null));
        linearLayout2.addView(textView4, dve.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, dve.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        s1f.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(hm.L(6.0f), hm.L(3.0f), hm.L(6.0f), hm.L(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, dve.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        s1f.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231972);
        linearLayout3.addView(imageView2, dve.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(hm.o());
        textView5.setText(nd6.M0(2131755000, null));
        linearLayout3.addView(textView5, dve.r(-2, -2, 16));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.Fi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        hg0 hg0Var;
        int i = brb.G6;
        wqb wqbVar = this.a;
        this.c.setTextColor(brb.v0(i, wqbVar));
        int i2 = brb.L6;
        this.d.setTextColor(brb.v0(i2, wqbVar));
        this.e.setTextColor(brb.v0(i, wqbVar));
        this.f.setColorFilter(new PorterDuffColorFilter(brb.v0(i2, wqbVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            hg0Var = brb.Y(brb.p1(0.1f, brb.w0(null, i2, false)), hm.L(10.0f), hm.L(10.0f));
        } else {
            hg0Var = null;
        }
        linearLayout.setBackground(hg0Var);
        if (linearLayout.isClickable()) {
            s1f.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(brb.Y(brb.v0(brb.i6, wqbVar), 24, 24));
        int i3 = brb.Fi;
        this.s.setColorFilter(new PorterDuffColorFilter(brb.v0(i3, wqbVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(brb.v0(i3, wqbVar));
        this.r.setBackground(brb.Y(brb.p1(0.1f, brb.v0(i3, wqbVar)), hm.L(8.0f), hm.L(8.0f)));
    }
}
