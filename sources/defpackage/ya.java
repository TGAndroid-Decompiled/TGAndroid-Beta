package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class ya extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        int i;
        za zaVar = (za) view;
        if (d3fVar.H == null) {
            zaVar.setAsShowMore((gb) d3fVar.I);
            return;
        }
        int i2 = d3fVar.A;
        String charSequence = d3fVar.m.toString();
        View.OnClickListener onClickListener = d3fVar.E;
        gb gbVar = (gb) d3fVar.I;
        ImageView imageView = zaVar.a;
        imageView.setVisibility(0);
        int i3 = gbVar.J;
        int i4 = gbVar.L;
        TextView textView = zaVar.b;
        textView.setTextColor(i4);
        int q1 = aje.q1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(q1, mode));
        ImageView imageView2 = zaVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(aje.q1(0.6f, i4), mode));
        imageView2.setBackground(aje.X(0, aje.q1(0.15f, i4), nm.M(4.0f), nm.M(4.0f)));
        if (i2 == 0) {
            i = 2131232109;
        } else {
            i = 2131232369;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        zaVar.d.setColor(aje.q1(0.1f, gbVar.L));
        zaVar.e = z;
        zaVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new za(context);
    }
}
