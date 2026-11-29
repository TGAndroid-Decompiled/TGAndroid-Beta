package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class yta extends dbc {
    static {
        dbc.h(new dbc());
    }

    public static ebc i(int i, xta xtaVar) {
        ebc K = ebc.K(yta.class);
        K.v = 1;
        K.A = i;
        K.H = xtaVar;
        return K;
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        boolean z2;
        String str;
        zta ztaVar = (zta) view;
        xta xtaVar = (xta) ebcVar.H;
        int i = ebcVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ztaVar.s = z2;
        df0 df0Var = ztaVar.d;
        TextView textView = ztaVar.e;
        iz4 iz4Var = ztaVar.c;
        ztaVar.w = xtaVar;
        if (i == 0) {
            iz4Var.d(null);
            iz4Var.e(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = xtaVar.c;
            textView.setText(stargiftattributemodel.name);
            ztaVar.b(80, ebcVar.H, stargiftattributemodel.document, true);
            df0Var.setColorFilter(null);
            iz4Var.z = brb.Fi;
            str = sxa.A1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = xtaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = xtaVar.b;
            iz4Var.d(stargiftattributebackdrop);
            iz4Var.e(stargiftattributepattern);
            iz4Var.z = brb.d6;
            textView.setText(stargiftattributebackdrop.name);
            ztaVar.b(48, ebcVar.H, stargiftattributepattern.document, false);
            df0Var.setColorFilter(new PorterDuffColorFilter(co2.p(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = sxa.A1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = xtaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = xtaVar.b;
            iz4Var.d(stargiftattributebackdrop2);
            iz4Var.e(stargiftattributepattern2);
            iz4Var.z = brb.d6;
            textView.setText(stargiftattributepattern2.name);
            ztaVar.b(64, ebcVar.H, stargiftattributepattern2.document, false);
            df0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = sxa.A1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            asb.X(textView, brb.j5, ztaVar.a);
        } else {
            asb.q(textView);
            textView.setTextColor(-1);
        }
        ztaVar.f.setText(str);
        ztaVar.h = numArr[0];
        ztaVar.a();
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new zta(context, wqbVar);
    }
}
