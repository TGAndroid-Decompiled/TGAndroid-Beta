package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class xa extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        int i;
        ya yaVar = (ya) view;
        if (cecVar.H == null) {
            yaVar.setAsShowMore((fb) cecVar.I);
            return;
        }
        int i2 = cecVar.A;
        String charSequence = cecVar.m.toString();
        View.OnClickListener onClickListener = cecVar.E;
        fb fbVar = (fb) cecVar.I;
        ImageView imageView = yaVar.a;
        imageView.setVisibility(0);
        int i3 = fbVar.G;
        int i4 = fbVar.I;
        TextView textView = yaVar.b;
        textView.setTextColor(i4);
        int p1 = xtb.p1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = yaVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(xtb.p1(0.6f, i4), mode));
        imageView2.setBackground(xtb.Z(0, xtb.p1(0.15f, i4), ol.M(4.0f), ol.M(4.0f)));
        if (i2 == 0) {
            i = 2131232102;
        } else {
            i = 2131232362;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        yaVar.d.setColor(xtb.p1(0.1f, fbVar.I));
        yaVar.e = z;
        yaVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new ya(context);
    }
}
