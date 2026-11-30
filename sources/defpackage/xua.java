package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class xua extends zbc {
    static {
        zbc.h(new zbc());
    }

    public static acc i(int i, wua wuaVar) {
        acc K = acc.K(xua.class);
        K.v = 1;
        K.A = i;
        K.H = wuaVar;
        return K;
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        boolean z2;
        String str;
        yua yuaVar = (yua) view;
        wua wuaVar = (wua) accVar.H;
        int i = accVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        yuaVar.s = z2;
        de0 de0Var = yuaVar.d;
        TextView textView = yuaVar.e;
        hz4 hz4Var = yuaVar.c;
        yuaVar.w = wuaVar;
        if (i == 0) {
            hz4Var.d(null);
            hz4Var.e(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = wuaVar.c;
            textView.setText(stargiftattributemodel.name);
            yuaVar.b(80, accVar.H, stargiftattributemodel.document, true);
            de0Var.setColorFilter(null);
            hz4Var.z = xrb.Fi;
            str = sya.A1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = wuaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = wuaVar.b;
            hz4Var.d(stargiftattributebackdrop);
            hz4Var.e(stargiftattributepattern);
            hz4Var.z = xrb.d6;
            textView.setText(stargiftattributebackdrop.name);
            yuaVar.b(48, accVar.H, stargiftattributepattern.document, false);
            de0Var.setColorFilter(new PorterDuffColorFilter(fn2.o(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = sya.A1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = wuaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = wuaVar.b;
            hz4Var.d(stargiftattributebackdrop2);
            hz4Var.e(stargiftattributepattern2);
            hz4Var.z = xrb.d6;
            textView.setText(stargiftattributepattern2.name);
            yuaVar.b(64, accVar.H, stargiftattributepattern2.document, false);
            de0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = sya.A1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            vsb.X(textView, xrb.j5, yuaVar.a);
        } else {
            vsb.q(textView);
            textView.setTextColor(-1);
        }
        yuaVar.f.setText(str);
        yuaVar.h = numArr[0];
        yuaVar.a();
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new yua(context, trbVar);
    }
}
