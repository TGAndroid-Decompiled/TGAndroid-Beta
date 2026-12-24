package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class w84 extends FrameLayout implements e8c {
    public final ImageView a;
    public final TextView b;
    public final RadialProgressView c;
    public boolean d;
    public final p94 e;

    public w84(p94 p94Var, Context context) {
        super(context);
        this.e = p94Var;
        m9c m9cVar = n9c.a;
        ImageView imageView = new ImageView(getContext());
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231224);
        int i = l8c.xf;
        h8c h8cVar = p94Var.d2;
        n9c.s(imageView, i, h8cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, mgf.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b = textView;
        rl4.u(16.0f, 2131747773, 1, textView, null);
        n9c.X(textView, i, h8cVar);
        addView(textView, mgf.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, h8cVar);
        this.c = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(p94Var.y(l8c.b6));
        addView(radialProgressView, mgf.e(-2, -2, 17));
    }

    public final void a(boolean z) {
        int i;
        int i2;
        if (this.d != z) {
            this.d = z;
            int i3 = 0;
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            this.a.setVisibility(i);
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            this.b.setVisibility(i2);
            if (!z) {
                i3 = 8;
            }
            this.c.setVisibility(i3);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        p94 p94Var = this.e;
        int measuredHeight = p94Var.l0.getMeasuredHeight();
        if (!this.d) {
            M = (int) (j19.E(8.0f, measuredHeight - p94Var.f1, 3) * 1.7f);
        } else {
            M = measuredHeight - cn.M(80.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M, 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.c.setProgressColor(this.e.y(l8c.b6));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
