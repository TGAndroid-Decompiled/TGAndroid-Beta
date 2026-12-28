package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class wuf extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        xuf xufVar = (xuf) view;
        CharSequence charSequence = d3fVar.o;
        String str = (String) d3fVar.m;
        long j = d3fVar.C;
        ImageView imageView = xufVar.a;
        xufVar.b.setText(charSequence);
        vy0 vy0Var = xufVar.c;
        vy0Var.setText(str);
        if (TextUtils.isEmpty(charSequence)) {
            vy0Var.setTranslationY(-nm.M(14.0f));
            vy0Var.setScaleX(1.3f);
            vy0Var.setScaleY(1.3f);
        } else {
            vy0Var.setTranslationY(0.0f);
            vy0Var.setScaleX(1.0f);
            vy0Var.setScaleY(1.0f);
        }
        xufVar.e = str;
        if (TextUtils.isEmpty(charSequence)) {
            if (!str.isEmpty() && !TextUtils.isEmpty(str)) {
                charSequence = str;
            } else {
                charSequence = "";
            }
        }
        String charSequence2 = charSequence.toString();
        cn cnVar = xufVar.d;
        if (cnVar != null) {
            cnVar.o(imageView);
            xufVar.d = null;
        }
        xufVar.h = null;
        if (j != 0) {
            cn m = cn.m(b6f.w0, j, null, 1);
            xufVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(xufVar.d);
        } else {
            ShapeDrawable Z = aje.Z(nm.M(6.0f), aje.q1(0.1f, aje.v0(null, aje.A6, false)));
            xufVar.h = Z;
            vo2 vo2Var = new vo2(Z, new xm5(charSequence2));
            int M = nm.M(28.0f);
            int M2 = nm.M(28.0f);
            vo2Var.h = M;
            vo2Var.n = M2;
            imageView.setImageDrawable(vo2Var);
        }
        xufVar.f = z;
        xufVar.invalidate();
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new xuf(context);
    }
}
