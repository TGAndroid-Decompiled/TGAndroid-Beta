package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class yma extends LinearLayout implements h0c {
    public final k0c a;
    public final cd7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public yma(Context context, k0c k0cVar) {
        super(context);
        this.n = true;
        this.a = k0cVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        cd7 cd7Var = new cd7((byte) 1);
        this.b = cd7Var;
        frameLayout.setBackground(cd7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, o6f.e(24, 24, 17));
        LinearLayout i = nu9.i(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView j = nu9.j(i, textView, o6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = j;
        j.setTextSize(1, 13.0f);
        TextView j2 = nu9.j(i, j, o6f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = j2;
        j2.setTextSize(1, 16.0f);
        if (wi6.a0) {
            addView(j2, o6f.t(-2, -2, 16, 20, 0, 0, 0));
            addView(i, o6f.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, o6f.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, o6f.t(28, 28, 19, 18, 0, 0, 0));
            addView(i, o6f.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(j2, o6f.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.h6));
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
        int i = p0c.A6;
        k0c k0cVar = this.a;
        this.e.setTextColor(p0c.u0(i, k0cVar));
        this.f.setTextColor(p0c.u0(p0c.s6, k0cVar));
        this.h.setTextColor(p0c.u0(p0c.h6, k0cVar));
        if (this.n && (k0cVar == null ? p0c.I.o() : k0cVar.a())) {
            z = true;
        } else {
            z = false;
        }
        this.b.b = z;
    }
}
