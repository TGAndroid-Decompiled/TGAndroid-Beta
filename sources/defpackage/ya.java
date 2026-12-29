package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class ya extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        int i;
        za zaVar = (za) view;
        if (v6fVar.H == null) {
            zaVar.setAsShowMore((gb) v6fVar.I);
            return;
        }
        int i2 = v6fVar.A;
        String charSequence = v6fVar.m.toString();
        View.OnClickListener onClickListener = v6fVar.E;
        gb gbVar = (gb) v6fVar.I;
        ImageView imageView = zaVar.a;
        imageView.setVisibility(0);
        int i3 = gbVar.J;
        int i4 = gbVar.L;
        TextView textView = zaVar.b;
        textView.setTextColor(i4);
        int q1 = yle.q1(0.6f, i4);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(q1, mode));
        ImageView imageView2 = zaVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(yle.q1(0.6f, i4), mode));
        imageView2.setBackground(yle.X(0, yle.q1(0.15f, i4), nm.M(4.0f), nm.M(4.0f)));
        if (i2 == 0) {
            i = 2131232109;
        } else {
            i = 2131232369;
        }
        imageView.setImageResource(i);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        zaVar.d.setColor(yle.q1(0.1f, gbVar.L));
        zaVar.e = z;
        zaVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new za(context);
    }
}
