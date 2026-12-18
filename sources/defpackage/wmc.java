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
public class wmc extends FrameLayout implements c6c {
    public final f6c a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout h;
    public final ck2 n;
    public final LinearLayout r;
    public final ImageView s;
    public final TextView w;

    public wmc(Context context, f6c f6cVar) {
        super(context);
        this.a = f6cVar;
        setClipToPadding(false);
        setPadding(cm.M(20.0f), cm.M(12.0f), cm.M(20.0f), cm.M(6.0f));
        LinearLayout k = le9.k(context, 0);
        addView(k, zdf.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.q1("fonts/rextrabold.ttf"));
        k.addView(textView, zdf.t(-2, -2, 19, 0, 0, 0, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(cm.M(6.0f), cm.M(1.0f), cm.M(2.0f), cm.M(1.0f));
        nkf.a(linearLayout);
        k.addView(linearLayout, zdf.d(-2, -2.0f, 19, -6.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.q1("fonts/rextrabold.ttf"));
        linearLayout.addView(textView2, zdf.t(-2, -2, 19, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131230876);
        linearLayout.addView(imageView, zdf.t(16, 16, 19, 1, 0, 0, 0));
        imageView.setTranslationY(cm.M(1.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(cm.q1("fonts/rextrabold.ttf"));
        k.addView(textView3, zdf.t(-2, -2, 19, -6, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h = linearLayout2;
        linearLayout2.setPadding(cm.M(4.0f), cm.M(3.0f), cm.M(4.0f), cm.M(3.0f));
        linearLayout2.setClipToPadding(false);
        linearLayout2.setOrientation(0);
        ck2 ck2Var = new ck2(20, f6cVar, context);
        this.n = ck2Var;
        ck2Var.b(j6c.b7, j6c.d7, j6c.e7);
        ck2Var.setDrawUnchecked(true);
        ck2Var.a(false, false);
        ck2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(ck2Var, zdf.t(22, 22, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        nk4.w(textView4, j6c.d5, f6cVar, 1, 14.0f);
        textView4.setText(on6.M0(2131754992, null));
        linearLayout2.addView(textView4, zdf.t(-2, -2, 16, 3, -1, 2, 0));
        addView(linearLayout2, zdf.d(-2, -2.0f, 21, 0.0f, -3.0f, -6.0f, -3.0f));
        nkf.b(linearLayout2, 0.025f, 1.5f);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.r = linearLayout3;
        linearLayout3.setPadding(cm.M(6.0f), cm.M(3.0f), cm.M(6.0f), cm.M(3.0f));
        linearLayout3.setOrientation(0);
        linearLayout3.setVisibility(8);
        addView(linearLayout3, zdf.d(-2, -2.0f, 53, 0.0f, 0.0f, -6.0f, 0.0f));
        nkf.b(linearLayout3, 0.025f, 1.5f);
        ImageView imageView2 = new ImageView(context);
        this.s = imageView2;
        imageView2.setImageResource(2131231980);
        linearLayout3.addView(imageView2, zdf.t(-2, -2, 16, 0, 0, 4, 0));
        TextView textView5 = new TextView(context);
        this.w = textView5;
        textView5.setTextSize(1, 14.0f);
        textView5.setTypeface(cm.o());
        textView5.setText(on6.M0(2131755000, null));
        linearLayout3.addView(textView5, zdf.r(-2, -2, 16));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3) {
        int i;
        boolean z2;
        int i2;
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
        this.e.setText(charSequence3);
        int i3 = 8;
        if (onClickListener != null) {
            i = 0;
        } else {
            i = 8;
        }
        this.f.setVisibility(i);
        LinearLayout linearLayout = this.b;
        linearLayout.setOnClickListener(onClickListener);
        if (onClickListener != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        linearLayout.setClickable(z2);
        this.n.a(z, false);
        if (onClickListener2 != null) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        LinearLayout linearLayout2 = this.h;
        linearLayout2.setVisibility(i2);
        linearLayout2.setOnClickListener(onClickListener2);
        if (onClickListener3 != null) {
            i3 = 0;
        }
        LinearLayout linearLayout3 = this.r;
        linearLayout3.setVisibility(i3);
        linearLayout3.setOnClickListener(new n0c(this, onClickListener3, (byte) 7));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.xi));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void updateColors() {
        w2a w2aVar;
        int i = j6c.A6;
        f6c f6cVar = this.a;
        this.c.setTextColor(j6c.u0(i, f6cVar));
        int i2 = j6c.F6;
        this.d.setTextColor(j6c.u0(i2, f6cVar));
        this.e.setTextColor(j6c.u0(i, f6cVar));
        this.f.setColorFilter(new PorterDuffColorFilter(j6c.u0(i2, f6cVar), PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = this.b;
        if (linearLayout.isClickable()) {
            w2aVar = j6c.V(j6c.p1(0.1f, j6c.v0(null, i2, false)), cm.M(10.0f), cm.M(10.0f));
        } else {
            w2aVar = null;
        }
        linearLayout.setBackground(w2aVar);
        if (linearLayout.isClickable()) {
            nkf.a(linearLayout);
        } else {
            linearLayout.setStateListAnimator(null);
        }
        this.h.setBackground(j6c.V(j6c.u0(j6c.c6, f6cVar), 24, 24));
        int i3 = j6c.xi;
        this.s.setColorFilter(new PorterDuffColorFilter(j6c.u0(i3, f6cVar), PorterDuff.Mode.SRC_IN));
        this.w.setTextColor(j6c.u0(i3, f6cVar));
        this.r.setBackground(j6c.V(j6c.p1(0.1f, j6c.u0(i3, f6cVar)), cm.M(8.0f), cm.M(8.0f)));
    }
}
