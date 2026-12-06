package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class wg2 extends FrameLayout implements kvb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final nvb d;
    public int e;

    public wg2(Context context, nvb nvbVar) {
        super(context);
        int i;
        this.d = nvbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(2131232452);
        Drawable background = frameLayout.getBackground();
        int i2 = svb.xf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qwb.x(frameLayout, background, i2, nvbVar, mode);
        addView(frameLayout, n0f.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231249);
        imageView.setColorFilter(new PorterDuffColorFilter(a(svb.vf), mode));
        imageView.setPadding(0, ul.M(2.0f), 0, 0);
        frameLayout.addView(imageView, n0f.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, ul.M(1.0f));
        textView.setTextSize(1, 14.0f);
        if (svb.i1(nvbVar)) {
            i = svb.Fa;
        } else {
            i = svb.wf;
        }
        qwb.X(textView, i, nvbVar);
        textView.setTypeface(ul.o());
        addView(textView, n0f.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (svb.i1(nvbVar)) {
            int i3 = svb.Ea;
            qwb.B(frameLayout, svb.b0(0, a(i3)), qwb.M(i3), nvbVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        Integer num;
        nvb nvbVar = this.d;
        if (nvbVar != null) {
            num = Integer.valueOf(nvbVar.j(i));
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return svb.x0(null, i, false);
    }

    public FrameLayout getBackgroundLayout() {
        return this.c;
    }

    public ImageView getImageView() {
        return this.b;
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(40.0f), 1073741824));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override
    public final void updateColors() {
        try {
            int a = a(svb.vf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
