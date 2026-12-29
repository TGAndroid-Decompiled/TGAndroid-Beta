package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class z9f extends LinearLayout implements rle {
    public final ule a;
    public final ImageView b;
    public final LinearLayout c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public int r;

    public z9f(Context context, ule uleVar) {
        super(context);
        setOrientation(0);
        this.a = uleVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, euh.t(40, 40, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, nm.M(10.0f), 0, nm.M(10.0f));
        addView(linearLayout, euh.q(0, -2, 1.0f, 23, 0, 0, 32, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        TextView l = y69.l(linearLayout, textView, euh.t(-1, -2, 7, 0, 0, 0, 0), context);
        this.e = l;
        l.setTextSize(1, 13.0f);
        linearLayout.addView(l, euh.s(-1, -2, 7, 0.0f, 4.33f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2, euh.t(40, 40, 21, 12, 0, 12, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i;
        int i2;
        int i3;
        if (this.n) {
            i = yle.k7;
        } else if (this.h) {
            i = yle.h6;
        } else {
            i = yle.A6;
        }
        ule uleVar = this.a;
        int u0 = yle.u0(i, uleVar);
        int i4 = this.r;
        ImageView imageView = this.f;
        ImageView imageView2 = this.b;
        if (u0 != i4 || imageView2.getColorFilter() == null || imageView.getColorFilter() == null) {
            this.r = u0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            imageView2.setColorFilter(new PorterDuffColorFilter(u0, mode));
            imageView.setColorFilter(new PorterDuffColorFilter(u0, mode));
        }
        if (this.n) {
            i2 = yle.j7;
        } else if (this.h) {
            i2 = yle.h6;
        } else {
            i2 = yle.A6;
        }
        this.d.setTextColor(yle.u0(i2, uleVar));
        if (this.n) {
            i3 = yle.j7;
        } else if (this.h) {
            i3 = yle.h6;
        } else {
            i3 = yle.s6;
        }
        this.e.setTextColor(yle.u0(i3, uleVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
