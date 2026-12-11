package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class za extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        int i;
        ab abVar = (ab) view;
        if (ggcVar.H == null) {
            abVar.setAsShowMore((hb) ggcVar.I);
            return;
        }
        int i2 = ggcVar.A;
        String charSequence = ggcVar.m.toString();
        View.OnClickListener onClickListener = ggcVar.E;
        hb hbVar = (hb) ggcVar.I;
        ImageView imageView = abVar.a;
        imageView.setVisibility(0);
        int i3 = hbVar.G;
        int i4 = hbVar.I;
        TextView textView = abVar.b;
        textView.setTextColor(i4);
        int r1 = jwb.r1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(r1, mode));
        ImageView imageView2 = abVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(jwb.r1(0.6f, i4), mode));
        imageView2.setBackground(jwb.Z(0, jwb.r1(0.15f, i4), am.M(4.0f), am.M(4.0f)));
        if (i2 == 0) {
            i = 2131232104;
        } else {
            i = 2131232364;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        abVar.d.setColor(jwb.r1(0.1f, hbVar.I));
        abVar.e = z;
        abVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new ab(context);
    }
}
