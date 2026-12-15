package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class xka extends LinearLayout implements xxb {
    public final ayb a;
    public final yb7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public xka(Context context, ayb aybVar) {
        super(context);
        this.n = true;
        this.a = aybVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        yb7 yb7Var = new yb7((byte) 1);
        this.b = yb7Var;
        frameLayout.setBackground(yb7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, j3f.e(24, 24, 17));
        LinearLayout i = qs9.i(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = dt8.m(i, textView, j3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setTextSize(1, 13.0f);
        TextView m2 = dt8.m(i, m, j3f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = m2;
        m2.setTextSize(1, 16.0f);
        if (ii6.a0) {
            addView(m2, j3f.t(-2, -2, 16, 20, 0, 0, 0));
            addView(i, j3f.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, j3f.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, j3f.t(28, 28, 19, 18, 0, 0, 0));
            addView(i, j3f.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(m2, j3f.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.s6));
        hashSet.add(Integer.valueOf(eyb.h6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (this.r) {
            f = 60.0f;
        } else {
            f = 50.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M(f), 1073741824));
    }

    public void setValue(CharSequence charSequence) {
        int i;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        } else {
            i = 8;
        }
        TextView textView = this.h;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i = eyb.A6;
        ayb aybVar = this.a;
        this.e.setTextColor(eyb.u0(i, aybVar));
        this.f.setTextColor(eyb.u0(eyb.s6, aybVar));
        this.h.setTextColor(eyb.u0(eyb.h6, aybVar));
        if (this.n && (aybVar == null ? eyb.I.o() : aybVar.a())) {
            z = true;
        } else {
            z = false;
        }
        this.b.b = z;
    }
}
