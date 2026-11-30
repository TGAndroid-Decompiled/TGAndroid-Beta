package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class xa extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        int i;
        ya yaVar = (ya) view;
        if (accVar.H == null) {
            yaVar.setAsShowMore((fb) accVar.I);
            return;
        }
        int i2 = accVar.A;
        String charSequence = accVar.m.toString();
        View.OnClickListener onClickListener = accVar.E;
        fb fbVar = (fb) accVar.I;
        ImageView imageView = yaVar.a;
        imageView.setVisibility(0);
        int i3 = fbVar.G;
        int i4 = fbVar.I;
        TextView textView = yaVar.b;
        textView.setTextColor(i4);
        int p1 = xrb.p1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = yaVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(xrb.p1(0.6f, i4), mode));
        imageView2.setBackground(xrb.Z(0, xrb.p1(0.15f, i4), hl.M(4.0f), hl.M(4.0f)));
        if (i2 == 0) {
            i = 2131232102;
        } else {
            i = 2131232362;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        yaVar.d.setColor(xrb.p1(0.1f, fbVar.I));
        yaVar.e = z;
        yaVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new ya(context);
    }
}
