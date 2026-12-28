package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class xa4 extends LinearLayout {
    public final ImageView a;
    public final kd6 b;
    public final kd6 c;

    public xa4(int i, wie wieVar, Context context) {
        super(context);
        float f;
        float f2;
        setOrientation(0);
        if (i == 1) {
            f = 11.0f;
        } else {
            f = 32.0f;
        }
        int M = nm.M(f);
        int M2 = nm.M(i == 1 ? 11.0f : 32.0f);
        if (i == 1) {
            f2 = 8.0f;
        } else {
            f2 = 12.0f;
        }
        setPadding(M, 0, M2, nm.M(f2));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = aje.A6;
        cke.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, nqh.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        kd6 kd6Var = new kd6(context, null);
        this.b = kd6Var;
        kd6Var.setTypeface(nm.o());
        kd6Var.setTextSize(1, 14.0f);
        cke.X(kd6Var, i2, wieVar);
        int i3 = aje.Rc;
        cke.G(kd6Var, i3, wieVar);
        linearLayout.addView(kd6Var, nqh.t(-1, -2, 7, 0, 0, 0, 3));
        kd6 kd6Var2 = new kd6(context, null);
        this.c = kd6Var2;
        kd6Var2.setTextSize(1, 14.0f);
        cke.X(kd6Var2, aje.t6, wieVar);
        cke.G(kd6Var2, i3, wieVar);
        linearLayout.addView(kd6Var2, nqh.r(-1, -2, 7));
        addView(linearLayout, nqh.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.a.setImageResource(i);
        this.b.setText(charSequence);
        this.c.setText(charSequence2);
    }

    public void setSubtitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
