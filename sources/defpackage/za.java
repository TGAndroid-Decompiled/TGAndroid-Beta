package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class za extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        int i;
        ab abVar = (ab) view;
        if (yfcVar.H == null) {
            abVar.setAsShowMore((hb) yfcVar.I);
            return;
        }
        int i2 = yfcVar.A;
        String charSequence = yfcVar.m.toString();
        View.OnClickListener onClickListener = yfcVar.E;
        hb hbVar = (hb) yfcVar.I;
        ImageView imageView = abVar.a;
        imageView.setVisibility(0);
        int i3 = hbVar.G;
        int i4 = hbVar.I;
        TextView textView = abVar.b;
        textView.setTextColor(i4);
        int r1 = svb.r1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(r1, mode));
        ImageView imageView2 = abVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(svb.r1(0.6f, i4), mode));
        imageView2.setBackground(svb.Z(0, svb.r1(0.15f, i4), ul.M(4.0f), ul.M(4.0f)));
        if (i2 == 0) {
            i = 2131232102;
        } else {
            i = 2131232362;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        abVar.d.setColor(svb.r1(0.1f, hbVar.I));
        abVar.e = z;
        abVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new ab(context);
    }
}
