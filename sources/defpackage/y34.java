package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class y34 extends FrameLayout implements ptb {
    public final ImageView a;
    public final TextView b;
    public final RadialProgressView c;
    public boolean d;
    public final r44 e;

    public y34(r44 r44Var, Context context) {
        super(context);
        this.e = r44Var;
        uub uubVar = vub.a;
        ImageView imageView = new ImageView(getContext());
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231221);
        int i = xtb.Df;
        stb stbVar = r44Var.a2;
        vub.s(imageView, i, stbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, tye.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b = textView;
        jg4.u(16.0f, 2131747925, 1, textView, null);
        vub.X(textView, i, stbVar);
        addView(textView, tye.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, stbVar);
        this.c = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(r44Var.x(xtb.h6));
        addView(radialProgressView, tye.e(-2, -2, 17));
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
        r44 r44Var = this.e;
        int measuredHeight = r44Var.i0.getMeasuredHeight();
        if (!this.d) {
            M = (int) (op8.D(8.0f, measuredHeight - r44Var.c1, 3) * 1.7f);
        } else {
            M = measuredHeight - ol.M(80.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M, 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.c.setProgressColor(this.e.x(xtb.h6));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
