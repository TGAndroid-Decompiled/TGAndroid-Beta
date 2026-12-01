package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class wa extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        int i;
        xa xaVar = (xa) view;
        if (fdcVar.H == null) {
            xaVar.setAsShowMore((eb) fdcVar.I);
            return;
        }
        int i2 = fdcVar.A;
        String charSequence = fdcVar.m.toString();
        View.OnClickListener onClickListener = fdcVar.E;
        eb ebVar = (eb) fdcVar.I;
        ImageView imageView = xaVar.a;
        imageView.setVisibility(0);
        int i3 = ebVar.G;
        int i4 = ebVar.I;
        TextView textView = xaVar.b;
        textView.setTextColor(i4);
        int p1 = ctb.p1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = xaVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(ctb.p1(0.6f, i4), mode));
        imageView2.setBackground(ctb.Z(0, ctb.p1(0.15f, i4), gl.M(4.0f), gl.M(4.0f)));
        if (i2 == 0) {
            i = 2131232102;
        } else {
            i = 2131232362;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        xaVar.d.setColor(ctb.p1(0.1f, ebVar.I));
        xaVar.e = z;
        xaVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new xa(context);
    }
}
