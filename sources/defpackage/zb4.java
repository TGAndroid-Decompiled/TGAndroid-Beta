package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;
public final class zb4 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        Drawable drawable;
        bc4 bc4Var = (bc4) view;
        ac4 ac4Var = (ac4) ggcVar.H;
        int i = bc4.S;
        ArrayList arrayList = bc4Var.d;
        ArrayList arrayList2 = bc4Var.R;
        if (arrayList2 != null) {
            ArrayList arrayList3 = ac4Var.a;
            if (arrayList2.equals(arrayList3)) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    zc4 zc4Var = (zc4) arrayList.get(i2);
                    int i3 = ((TL_feed.InterestCategory) arrayList3.get(i2)).id;
                    zc4Var.a(ac4Var.b.contains(Integer.valueOf(i3)), true);
                    zc4Var.setOnClickListener(new w0(ac4Var, i3, (byte) 7));
                }
                return;
            }
        }
        bc4Var.R = new ArrayList(ac4Var.a);
        bc4Var.b();
        ArrayList arrayList4 = ac4Var.a;
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            i4++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            zc4 zc4Var2 = new zc4(bc4Var, bc4Var.getContext());
            zc4Var2.setTextSize(13.0f);
            zc4Var2.setTypeface(am.o());
            zc4Var2.setIncludeFontPadding(false);
            zc4Var2.setGravity(17);
            zc4Var2.setText(interestCategory.title);
            zc4Var2.setPadding(am.M(8.0f), 0, am.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                nm nmVar = new nm(am.M(19.0f), zc4Var2);
                zc4Var2.a = nmVar;
                nmVar.y = Integer.valueOf(bc4Var.b);
                zc4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = zc4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = ay3.g(str);
                    if (drawable == null) {
                        drawable = ay3.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        zc4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, am.M(19.0f), am.M(19.0f));
                zc4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                zc4Var2.setCompoundDrawablePadding(am.M(5.0f));
            }
            zc4Var2.a(ac4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            n7f.a(zc4Var2);
            zc4Var2.setContentDescription(interestCategory.title);
            zc4Var2.setOnClickListener(new sg3(ac4Var, interestCategory, (byte) 11));
            arrayList.add(zc4Var2);
            bc4Var.addView(zc4Var2);
        }
    }

    @Override
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        ac4 ac4Var = (ac4) ggcVar.H;
        ac4 ac4Var2 = (ac4) ggcVar2.H;
        if (ac4Var.a.equals(ac4Var2.a) && ac4Var.b.equals(ac4Var2.b)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        ed4 ed4Var = new ed4(i, ewbVar, context);
        ed4Var.c.setText(jh6.M0(2131747961, null));
        return ed4Var;
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
