package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class y7d extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        z7d z7dVar = (z7d) view;
        CharSequence charSequence = zhcVar.o;
        String str = (String) zhcVar.m;
        long j = zhcVar.C;
        ImageView imageView = z7dVar.a;
        z7dVar.b.setText(charSequence);
        ny0 ny0Var = z7dVar.c;
        ny0Var.setText(str);
        if (TextUtils.isEmpty(charSequence)) {
            ny0Var.setTranslationY(-bm.M(14.0f));
            ny0Var.setScaleX(1.3f);
            ny0Var.setScaleY(1.3f);
        } else {
            ny0Var.setTranslationY(0.0f);
            ny0Var.setScaleX(1.0f);
            ny0Var.setScaleY(1.0f);
        }
        z7dVar.e = str;
        if (TextUtils.isEmpty(charSequence)) {
            if (!str.isEmpty() && !TextUtils.isEmpty(str)) {
                charSequence = str;
            } else {
                charSequence = "";
            }
        }
        String charSequence2 = charSequence.toString();
        qm qmVar = z7dVar.d;
        if (qmVar != null) {
            qmVar.o(imageView);
            z7dVar.d = null;
        }
        z7dVar.h = null;
        if (j != 0) {
            qm m = qm.m(wkc.t0, j, null, 1);
            z7dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(z7dVar.d);
        } else {
            ShapeDrawable Y = vxb.Y(bm.M(6.0f), vxb.p1(0.1f, vxb.v0(null, vxb.A6, false)));
            z7dVar.h = Y;
            lp2 lp2Var = new lp2(Y, new rm5(charSequence2));
            int M = bm.M(28.0f);
            int M2 = bm.M(28.0f);
            lp2Var.h = M;
            lp2Var.n = M2;
            imageView.setImageDrawable(lp2Var);
        }
        z7dVar.f = z;
        z7dVar.invalidate();
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new z7d(context);
    }
}
