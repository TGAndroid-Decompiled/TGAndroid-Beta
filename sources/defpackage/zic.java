package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class zic extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        float f;
        ajc ajcVar = (ajc) view;
        int i = yfcVar.k;
        CharSequence charSequence = yfcVar.m;
        CharSequence charSequence2 = yfcVar.n;
        boolean z2 = yfcVar.r;
        boolean z3 = yfcVar.s;
        int i2 = yfcVar.A;
        TextView textView = ajcVar.e;
        ajcVar.h = z2;
        ajcVar.n = z3;
        ajcVar.b.setImageResource(i);
        ImageView imageView = ajcVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        ajcVar.d.setText(charSequence);
        textView.setText(charSequence2);
        if (!TextUtils.isEmpty(charSequence2)) {
            i3 = 0;
        }
        textView.setVisibility(i3);
        if (TextUtils.isEmpty(charSequence2)) {
            f = 15.0f;
        } else {
            f = 10.0f;
        }
        int M = ul.M(f);
        ajcVar.c.setPadding(0, M, 0, M);
        ajcVar.updateColors();
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new ajc(context, nvbVar);
    }
}
