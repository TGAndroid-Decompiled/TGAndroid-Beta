package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class yva extends bdc {
    static {
        bdc.h(new bdc());
    }

    public static cdc i(int i, xva xvaVar) {
        cdc K = cdc.K(yva.class);
        K.v = 1;
        K.A = i;
        K.H = xvaVar;
        return K;
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        boolean z2;
        String str;
        zva zvaVar = (zva) view;
        xva xvaVar = (xva) cdcVar.H;
        int i = cdcVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        zvaVar.s = z2;
        ne0 ne0Var = zvaVar.d;
        TextView textView = zvaVar.e;
        d05 d05Var = zvaVar.c;
        zvaVar.w = xvaVar;
        if (i == 0) {
            d05Var.d(null);
            d05Var.e(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = xvaVar.c;
            textView.setText(stargiftattributemodel.name);
            zvaVar.b(80, cdcVar.H, stargiftattributemodel.document, true);
            ne0Var.setColorFilter(null);
            d05Var.z = zsb.Fi;
            str = tza.u1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = xvaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = xvaVar.b;
            d05Var.d(stargiftattributebackdrop);
            d05Var.e(stargiftattributepattern);
            d05Var.z = zsb.d6;
            textView.setText(stargiftattributebackdrop.name);
            zvaVar.b(48, cdcVar.H, stargiftattributepattern.document, false);
            ne0Var.setColorFilter(new PorterDuffColorFilter(yn2.o(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = tza.u1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = xvaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = xvaVar.b;
            d05Var.d(stargiftattributebackdrop2);
            d05Var.e(stargiftattributepattern2);
            d05Var.z = zsb.d6;
            textView.setText(stargiftattributepattern2.name);
            zvaVar.b(64, cdcVar.H, stargiftattributepattern2.document, false);
            ne0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = tza.u1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            xtb.X(textView, zsb.j5, zvaVar.a);
        } else {
            xtb.q(textView);
            textView.setTextColor(-1);
        }
        zvaVar.f.setText(str);
        zvaVar.h = numArr[0];
        zvaVar.a();
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new zva(context, vsbVar);
    }
}
