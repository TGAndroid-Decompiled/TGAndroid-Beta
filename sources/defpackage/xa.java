package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class xa extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        int i;
        ya yaVar = (ya) view;
        if (becVar.H == null) {
            yaVar.setAsShowMore((fb) becVar.I);
            return;
        }
        int i2 = becVar.A;
        String charSequence = becVar.m.toString();
        View.OnClickListener onClickListener = becVar.E;
        fb fbVar = (fb) becVar.I;
        ImageView imageView = yaVar.a;
        imageView.setVisibility(0);
        int i3 = fbVar.G;
        int i4 = fbVar.I;
        TextView textView = yaVar.b;
        textView.setTextColor(i4);
        int p1 = wtb.p1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = yaVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(wtb.p1(0.6f, i4), mode));
        imageView2.setBackground(wtb.Z(0, wtb.p1(0.15f, i4), ol.M(4.0f), ol.M(4.0f)));
        if (i2 == 0) {
            i = 2131232102;
        } else {
            i = 2131232362;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        yaVar.d.setColor(wtb.p1(0.1f, fbVar.I));
        yaVar.e = z;
        yaVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new ya(context);
    }
}
