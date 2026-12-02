package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class y3d extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        z3d z3dVar = (z3d) view;
        CharSequence charSequence = cecVar.o;
        String str = (String) cecVar.m;
        long j = cecVar.C;
        ImageView imageView = z3dVar.a;
        z3dVar.b.setText(charSequence);
        cy0 cy0Var = z3dVar.c;
        cy0Var.setText(str);
        if (TextUtils.isEmpty(charSequence)) {
            cy0Var.setTranslationY(-ol.M(14.0f));
            cy0Var.setScaleX(1.3f);
            cy0Var.setScaleY(1.3f);
        } else {
            cy0Var.setTranslationY(0.0f);
            cy0Var.setScaleX(1.0f);
            cy0Var.setScaleY(1.0f);
        }
        z3dVar.e = str;
        if (TextUtils.isEmpty(charSequence)) {
            if (!str.isEmpty() && !TextUtils.isEmpty(str)) {
                charSequence = str;
            } else {
                charSequence = "";
            }
        }
        String charSequence2 = charSequence.toString();
        dm dmVar = z3dVar.d;
        if (dmVar != null) {
            dmVar.o(imageView);
            z3dVar.d = null;
        }
        z3dVar.h = null;
        if (j != 0) {
            dm m = dm.m(ygc.t0, j, null, 1);
            z3dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(z3dVar.d);
        } else {
            ShapeDrawable b0 = xtb.b0(ol.M(6.0f), xtb.p1(0.1f, xtb.w0(null, xtb.G6, false)));
            z3dVar.h = b0;
            po2 po2Var = new po2(b0, new ek5(charSequence2));
            int M = ol.M(28.0f);
            int M2 = ol.M(28.0f);
            po2Var.h = M;
            po2Var.n = M2;
            imageView.setImageDrawable(po2Var);
        }
        z3dVar.f = z;
        z3dVar.invalidate();
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new z3d(context);
    }
}
