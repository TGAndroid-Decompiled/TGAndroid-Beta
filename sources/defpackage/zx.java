package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class zx extends FrameLayout {
    public final LinearLayout a;
    public boolean b;
    public final vg0 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final z71 h;
    public ValueAnimator n;
    public boolean r;

    public zx(Context context) {
        super(context);
        this.r = true;
        setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.a = linearLayout;
        linearLayout.setPadding(an.M(32.0f), an.M(24.0f), an.M(32.0f), an.M(24.0f));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(3);
        addView(linearLayout, tzg.e(-2, -2, 17));
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        linearLayout.addView(vg0Var, tzg.o(100, 100));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 19.0f);
        textView.setTypeface(an.o());
        textView.setTextColor(-1);
        TextView l = de9.l(linearLayout, textView, tzg.t(-2, -2, 3, 0, 4, 0, 2), context);
        this.e = l;
        l.setTextSize(1, 15.0f);
        l.setTextColor(-1);
        l.setSingleLine(false);
        l.setMaxLines(3);
        TextView l2 = de9.l(linearLayout, l, tzg.t(-2, -2, 3, 0, 0, 0, 1), context);
        this.f = l2;
        l2.setTextSize(1, 12.0f);
        l2.setTextColor(-1);
        l2.setAlpha(0.4f);
        linearLayout.addView(l2, tzg.r(-2, -2, 3));
        z71 z71Var = new z71(null, context, true);
        this.h = z71Var;
        z71Var.setMinWidth(an.M(140.0f));
        z71Var.i(qo6.M0(2131745904, null), false, true);
        linearLayout.addView(z71Var, tzg.t(-2, 40, 3, 0, 12, 0, 0));
    }

    public final void a(String str, String str2) {
        this.d.setText(qo6.M0(2131742268, null));
        de9.q(null, null, 2131742270, new Object[]{str}, this.e);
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
            ofFloat.addUpdateListener(new f0(this, (byte) 9));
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
            q57.e0(mfe.w0).g2(this.c, "tg_placeholders_android", "🧐", "100_100");
        }
    }
}
