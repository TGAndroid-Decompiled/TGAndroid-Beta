package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class zw extends FrameLayout {
    public final LinearLayout a;
    public boolean b;
    public final mf0 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final l61 h;
    public ValueAnimator n;
    public boolean r;

    public zw(Context context) {
        super(context);
        this.r = true;
        setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.a = linearLayout;
        linearLayout.setPadding(bm.M(32.0f), bm.M(24.0f), bm.M(32.0f), bm.M(24.0f));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(3);
        addView(linearLayout, o6f.e(-2, -2, 17));
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        linearLayout.addView(mf0Var, o6f.o(100, 100));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 19.0f);
        textView.setTypeface(bm.o());
        textView.setTextColor(-1);
        TextView j = nu9.j(linearLayout, textView, o6f.t(-2, -2, 3, 0, 4, 0, 2), context);
        this.e = j;
        j.setTextSize(1, 15.0f);
        j.setTextColor(-1);
        j.setSingleLine(false);
        j.setMaxLines(3);
        TextView j2 = nu9.j(linearLayout, j, o6f.t(-2, -2, 3, 0, 0, 0, 1), context);
        this.f = j2;
        j2.setTextSize(1, 12.0f);
        j2.setTextColor(-1);
        j2.setAlpha(0.4f);
        linearLayout.addView(j2, o6f.r(-2, -2, 3));
        l61 l61Var = new l61(null, context, true);
        this.h = l61Var;
        l61Var.setMinWidth(bm.M(140.0f));
        l61Var.i(wi6.M0(2131745932, null), false, true);
        linearLayout.addView(l61Var, o6f.t(-2, 40, 3, 0, 12, 0, 0));
    }

    public final void a(String str, String str2) {
        this.d.setText(wi6.M0(2131742296, null));
        nu9.r(null, null, 2131742298, new Object[]{str}, this.e);
        this.f.setText(str2);
    }

    public final void b(boolean z, boolean z2) {
        int i;
        int i2;
        if (this.r == z) {
            return;
        }
        this.r = z;
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z2) {
            float f = 1.0f;
            float f2 = 0.0f;
            if (!z) {
                f2 = 1.0f;
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.n = ofFloat;
            ofFloat.addUpdateListener(new g0(this, (byte) 8));
            this.n.start();
            return;
        }
        int i3 = -1;
        if (!z) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.d.setTextColor(i);
        if (!z) {
            i2 = -16777216;
        } else {
            i2 = -1;
        }
        this.e.setTextColor(i2);
        if (!z) {
            i3 = -16777216;
        }
        this.f.setTextColor(i3);
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0 && !this.b) {
            this.b = true;
            uz6.e0(znc.t0).g2(this.c, "tg_placeholders_android", "🧐", "100_100");
        }
    }
}
