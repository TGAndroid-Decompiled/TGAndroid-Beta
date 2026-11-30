package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;
public final class x94 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        Drawable drawable;
        aa4 aa4Var = (aa4) view;
        y94 y94Var = (y94) tacVar.H;
        int i = aa4.e;
        ArrayList arrayList = aa4Var.d;
        int i2 = 0;
        if (arrayList != null) {
            ArrayList arrayList2 = y94Var.a;
            if (arrayList.equals(arrayList2)) {
                while (i2 < arrayList2.size()) {
                    int i3 = i2 + 1;
                    z94 z94Var = (z94) aa4Var.getChildAt(i3);
                    int i4 = ((TL_feed.InterestCategory) arrayList2.get(i2)).id;
                    z94Var.a(y94Var.b.contains(Integer.valueOf(i4)), true);
                    z94Var.setOnClickListener(new w0(y94Var, i4, (byte) 7));
                    i2 = i3;
                }
                return;
            }
        }
        aa4Var.d = new ArrayList(y94Var.a);
        while (aa4Var.getChildCount() > 1) {
            aa4Var.removeViewAt(aa4Var.getChildCount() - 1);
        }
        ArrayList arrayList3 = y94Var.a;
        int size = arrayList3.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList3.get(i5);
            i5++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            z94 z94Var2 = new z94(aa4Var, aa4Var.getContext());
            z94Var2.setTextSize(13.0f);
            z94Var2.setTypeface(gl.o());
            z94Var2.setIncludeFontPadding(false);
            z94Var2.setGravity(17);
            z94Var2.setText(interestCategory.title);
            z94Var2.setPadding(gl.M(8.0f), 0, gl.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                tl tlVar = new tl(gl.M(19.0f), z94Var2);
                z94Var2.a = tlVar;
                tlVar.y = Integer.valueOf(aa4Var.c);
                z94Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = z94Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = yv3.g(str);
                    if (drawable == null) {
                        drawable = yv3.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        z94Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, gl.M(19.0f), gl.M(19.0f));
                z94Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                z94Var2.setCompoundDrawablePadding(gl.M(5.0f));
            }
            z94Var2.a(y94Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            g1f.a(z94Var2);
            z94Var2.setContentDescription(interestCategory.title);
            z94Var2.setOnClickListener(new se3(y94Var, interestCategory, (byte) 11));
            aa4Var.addView(z94Var2);
        }
    }

    @Override
    public final boolean c(tac tacVar, tac tacVar2) {
        y94 y94Var = (y94) tacVar.H;
        y94 y94Var2 = (y94) tacVar2.H;
        if (y94Var.a.equals(y94Var2.a) && y94Var.b.equals(y94Var2.b)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new aa4(i, kqbVar, context);
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
