package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class wa extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        int i;
        xa xaVar = (xa) view;
        if (hdcVar.H == null) {
            xaVar.setAsShowMore((eb) hdcVar.I);
            return;
        }
        int i2 = hdcVar.A;
        String charSequence = hdcVar.m.toString();
        View.OnClickListener onClickListener = hdcVar.E;
        eb ebVar = (eb) hdcVar.I;
        ImageView imageView = xaVar.a;
        imageView.setVisibility(0);
        int i3 = ebVar.G;
        int i4 = ebVar.I;
        TextView textView = xaVar.b;
        textView.setTextColor(i4);
        int p1 = etb.p1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = xaVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(etb.p1(0.6f, i4), mode));
        imageView2.setBackground(etb.Z(0, etb.p1(0.15f, i4), gl.M(4.0f), gl.M(4.0f)));
        if (i2 == 0) {
            i = 2131232102;
        } else {
            i = 2131232362;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        xaVar.d.setColor(etb.p1(0.1f, ebVar.I));
        xaVar.e = z;
        xaVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new xa(context);
    }
}
