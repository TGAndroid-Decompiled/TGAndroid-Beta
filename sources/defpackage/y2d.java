package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class y2d extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        z2d z2dVar = (z2d) view;
        CharSequence charSequence = fdcVar.o;
        String str = (String) fdcVar.m;
        long j = fdcVar.C;
        ImageView imageView = z2dVar.a;
        z2dVar.b.setText(charSequence);
        qx0 qx0Var = z2dVar.c;
        qx0Var.setText(str);
        if (TextUtils.isEmpty(charSequence)) {
            qx0Var.setTranslationY(-gl.M(14.0f));
            qx0Var.setScaleX(1.3f);
            qx0Var.setScaleY(1.3f);
        } else {
            qx0Var.setTranslationY(0.0f);
            qx0Var.setScaleX(1.0f);
            qx0Var.setScaleY(1.0f);
        }
        z2dVar.e = str;
        if (TextUtils.isEmpty(charSequence)) {
            if (!str.isEmpty() && !TextUtils.isEmpty(str)) {
                charSequence = str;
            } else {
                charSequence = "";
            }
        }
        String charSequence2 = charSequence.toString();
        vl vlVar = z2dVar.d;
        if (vlVar != null) {
            vlVar.o(imageView);
            z2dVar.d = null;
        }
        z2dVar.h = null;
        if (j != 0) {
            vl m = vl.m(bgc.t0, j, null, 1);
            z2dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(z2dVar.d);
        } else {
            ShapeDrawable b0 = ctb.b0(gl.M(6.0f), ctb.p1(0.1f, ctb.w0(null, ctb.G6, false)));
            z2dVar.h = b0;
            co2 co2Var = new co2(b0, new kj5(charSequence2));
            int M = gl.M(28.0f);
            int M2 = gl.M(28.0f);
            co2Var.h = M;
            co2Var.n = M2;
            imageView.setImageDrawable(co2Var);
        }
        z2dVar.f = z;
        z2dVar.invalidate();
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new z2d(context);
    }
}
