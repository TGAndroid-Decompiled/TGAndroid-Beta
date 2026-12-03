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
        dy0 dy0Var = z3dVar.c;
        dy0Var.setText(str);
        if (TextUtils.isEmpty(charSequence)) {
            dy0Var.setTranslationY(-pl.M(14.0f));
            dy0Var.setScaleX(1.3f);
            dy0Var.setScaleY(1.3f);
        } else {
            dy0Var.setTranslationY(0.0f);
            dy0Var.setScaleX(1.0f);
            dy0Var.setScaleY(1.0f);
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
        em emVar = z3dVar.d;
        if (emVar != null) {
            emVar.o(imageView);
            z3dVar.d = null;
        }
        z3dVar.h = null;
        if (j != 0) {
            em m = em.m(ygc.t0, j, null, 1);
            z3dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(z3dVar.d);
        } else {
            ShapeDrawable b0 = wtb.b0(pl.M(6.0f), wtb.p1(0.1f, wtb.w0(null, wtb.G6, false)));
            z3dVar.h = b0;
            qo2 qo2Var = new qo2(b0, new fk5(charSequence2));
            int M = pl.M(28.0f);
            int M2 = pl.M(28.0f);
            qo2Var.h = M;
            qo2Var.n = M2;
            imageView.setImageDrawable(qo2Var);
        }
        z3dVar.f = z;
        z3dVar.invalidate();
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new z3d(context);
    }
}
