package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class y9f extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        float f;
        z9f z9fVar = (z9f) view;
        int i = v6fVar.k;
        CharSequence charSequence = v6fVar.m;
        CharSequence charSequence2 = v6fVar.n;
        boolean z2 = v6fVar.r;
        boolean z3 = v6fVar.s;
        int i2 = v6fVar.A;
        TextView textView = z9fVar.e;
        z9fVar.h = z2;
        z9fVar.n = z3;
        z9fVar.b.setImageResource(i);
        ImageView imageView = z9fVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        z9fVar.d.setText(charSequence);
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
        int M = nm.M(f);
        z9fVar.c.setPadding(0, M, 0, M);
        z9fVar.updateColors();
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new z9f(context, uleVar);
    }
}
