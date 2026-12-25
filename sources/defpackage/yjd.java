package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class yjd extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        zjd zjdVar = (zjd) view;
        CharSequence charSequence = yrcVar.o;
        String str = (String) yrcVar.m;
        long j = yrcVar.C;
        ImageView imageView = zjdVar.a;
        zjdVar.b.setText(charSequence);
        zz0 zz0Var = zjdVar.c;
        zz0Var.setText(str);
        if (TextUtils.isEmpty(charSequence)) {
            zz0Var.setTranslationY(-cn.M(14.0f));
            zz0Var.setScaleX(1.3f);
            zz0Var.setScaleY(1.3f);
        } else {
            zz0Var.setTranslationY(0.0f);
            zz0Var.setScaleX(1.0f);
            zz0Var.setScaleY(1.0f);
        }
        zjdVar.e = str;
        if (TextUtils.isEmpty(charSequence)) {
            if (!str.isEmpty() && !TextUtils.isEmpty(str)) {
                charSequence = str;
            } else {
                charSequence = "";
            }
        }
        String charSequence2 = charSequence.toString();
        rn rnVar = zjdVar.d;
        if (rnVar != null) {
            rnVar.o(imageView);
            zjdVar.d = null;
        }
        zjdVar.h = null;
        if (j != 0) {
            rn m = rn.m(yuc.w0, j, null, 1);
            zjdVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(zjdVar.d);
        } else {
            ShapeDrawable Z = d7c.Z(cn.M(6.0f), d7c.q1(0.1f, d7c.v0(null, d7c.A6, false)));
            zjdVar.h = Z;
            qr2 qr2Var = new qr2(Z, new rs5(charSequence2));
            int M = cn.M(28.0f);
            int M2 = cn.M(28.0f);
            qr2Var.h = M;
            qr2Var.n = M2;
            imageView.setImageDrawable(qr2Var);
        }
        zjdVar.f = z;
        zjdVar.invalidate();
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new zjd(context);
    }
}
