package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class xa extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        int i;
        ya yaVar = (ya) view;
        if (ebcVar.H == null) {
            yaVar.setAsShowMore((fb) ebcVar.I);
            return;
        }
        int i2 = ebcVar.A;
        String charSequence = ebcVar.m.toString();
        View.OnClickListener onClickListener = ebcVar.E;
        fb fbVar = (fb) ebcVar.I;
        ImageView imageView = yaVar.a;
        imageView.setVisibility(0);
        int i3 = fbVar.G;
        int i4 = fbVar.I;
        TextView textView = yaVar.b;
        textView.setTextColor(i4);
        int p1 = brb.p1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = yaVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(brb.p1(0.6f, i4), mode));
        imageView2.setBackground(brb.Z(0, brb.p1(0.15f, i4), hm.L(4.0f), hm.L(4.0f)));
        if (i2 == 0) {
            i = 2131232100;
        } else {
            i = 2131232360;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        yaVar.d.setColor(brb.p1(0.1f, fbVar.I));
        yaVar.e = z;
        yaVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ya(context);
    }
}
