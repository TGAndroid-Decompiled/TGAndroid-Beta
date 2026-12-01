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
public final class z8c extends FrameLayout implements vsb {
    public final ysb a;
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

    public z8c(Context context, ysb ysbVar) {
        super(context);
        this.a = ysbVar;
        setClipToPadding(false);
        setPadding(gl.M(20.0f), gl.M(12.0f), gl.M(20.0f), gl.M(6.0f));
        LinearLayout i = mm9.i(context, 0);
        addView(i, uxe.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o1("fonts/rextrabold.ttf"));
        i.addView(textView, uxe.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(gl.M(6.0f), gl.M(1.0f), gl.M(2.0f), gl.M(1.0f));
        f4f.a(linearLayout);
        i.addView(linearLayout, uxe.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, uxe.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230876);
        linearLayout.addView(imageView, uxe.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(gl.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(gl.o1("fonts/rextrabold.ttf"));
        i.addView(textView3, uxe.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(gl.M(4.0f), gl.M(3.0f), gl.M(4.0f), gl.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        qh2 qh2Var = new qh2(20, ysbVar, context);
        this.n = qh2Var;
        qh2Var.b(ctb.h7, ctb.j7, ctb.k7);
        qh2Var.setDrawUnchecked(true);
        qh2Var.a(false, false);
        qh2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(qh2Var, uxe.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        of4.x(textView4, ctb.j5, ysbVar, 1, 14.0f);
        textView4.setText(ve6.M0(2131754992, null));
        linearLayout2.addView(textView4, uxe.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, uxe.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        f4f.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(gl.M(6.0f), gl.M(3.0f), gl.M(6.0f), gl.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, uxe.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        f4f.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231974);
        linearLayout3.addView(imageView2, uxe.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(gl.o());
        textView5.setText(ve6.M0(2131755000, null));
        linearLayout3.addView(textView5, uxe.r(-2, -2, 16));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.Fi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        rf0 rf0Var;
        int i = ctb.G6;
        ysb ysbVar = this.a;
        this.c.setTextColor(ctb.v0(i, ysbVar));
        int i2 = ctb.L6;
        this.d.setTextColor(ctb.v0(i2, ysbVar));
        this.e.setTextColor(ctb.v0(i, ysbVar));
        this.f.setColorFilter(new PorterDuffColorFilter(ctb.v0(i2, ysbVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            rf0Var = ctb.Y(ctb.p1(0.1f, ctb.w0(null, i2, false)), gl.M(10.0f), gl.M(10.0f));
        } else {
            rf0Var = null;
        }
        linearLayout.setBackground(rf0Var);
        if (linearLayout.isClickable()) {
            f4f.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(ctb.Y(ctb.v0(ctb.i6, ysbVar), 24, 24));
        int i3 = ctb.Fi;
        this.s.setColorFilter(new PorterDuffColorFilter(ctb.v0(i3, ysbVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(ctb.v0(i3, ysbVar));
        this.r.setBackground(ctb.Y(ctb.p1(0.1f, ctb.v0(i3, ysbVar)), gl.M(8.0f), gl.M(8.0f)));
    }
}
