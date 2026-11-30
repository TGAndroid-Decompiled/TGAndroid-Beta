package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class wa extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        int i;
        xa xaVar = (xa) view;
        if (tacVar.H == null) {
            xaVar.setAsShowMore((eb) tacVar.I);
            return;
        }
        int i2 = tacVar.A;
        String charSequence = tacVar.m.toString();
        View.OnClickListener onClickListener = tacVar.E;
        eb ebVar = (eb) tacVar.I;
        ImageView imageView = xaVar.a;
        imageView.setVisibility(0);
        int i3 = ebVar.G;
        int i4 = ebVar.I;
        TextView textView = xaVar.b;
        textView.setTextColor(i4);
        int p1 = pqb.p1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = xaVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(pqb.p1(0.6f, i4), mode));
        imageView2.setBackground(pqb.Z(0, pqb.p1(0.15f, i4), gl.M(4.0f), gl.M(4.0f)));
        if (i2 == 0) {
            i = 2131232102;
        } else {
            i = 2131232362;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        xaVar.d.setColor(pqb.p1(0.1f, ebVar.I));
        xaVar.e = z;
        xaVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new xa(context);
    }
}
