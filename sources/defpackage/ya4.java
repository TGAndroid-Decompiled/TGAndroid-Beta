package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class ya4 extends LinearLayout {
    public final ImageView a;
    public final od6 b;
    public final od6 c;

    public ya4(int i, ule uleVar, Context context) {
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
        int i2 = yle.A6;
        ane.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, euh.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        od6 od6Var = new od6(context, null);
        this.b = od6Var;
        od6Var.setTypeface(nm.o());
        od6Var.setTextSize(1, 14.0f);
        ane.X(od6Var, i2, uleVar);
        int i3 = yle.Rc;
        ane.G(od6Var, i3, uleVar);
        linearLayout.addView(od6Var, euh.t(-1, -2, 7, 0, 0, 0, 3));
        od6 od6Var2 = new od6(context, null);
        this.c = od6Var2;
        od6Var2.setTextSize(1, 14.0f);
        ane.X(od6Var2, yle.t6, uleVar);
        ane.G(od6Var2, i3, uleVar);
        linearLayout.addView(od6Var2, euh.r(-1, -2, 7));
        addView(linearLayout, euh.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
