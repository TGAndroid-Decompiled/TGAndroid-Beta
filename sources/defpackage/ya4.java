package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;
public final class ya4 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        Drawable drawable;
        bb4 bb4Var = (bb4) view;
        za4 za4Var = (za4) cdcVar.H;
        int i = bb4.e;
        ArrayList arrayList = bb4Var.d;
        int i2 = 0;
        if (arrayList != null) {
            ArrayList arrayList2 = za4Var.a;
            if (arrayList.equals(arrayList2)) {
                while (i2 < arrayList2.size()) {
                    int i3 = i2 + 1;
                    ab4 ab4Var = (ab4) bb4Var.getChildAt(i3);
                    int i4 = ((TL_feed.InterestCategory) arrayList2.get(i2)).id;
                    ab4Var.a(za4Var.b.contains(Integer.valueOf(i4)), true);
                    ab4Var.setOnClickListener(new w0(za4Var, i4, (byte) 7));
                    i2 = i3;
                }
                return;
            }
        }
        bb4Var.d = new ArrayList(za4Var.a);
        while (bb4Var.getChildCount() > 1) {
            bb4Var.removeViewAt(bb4Var.getChildCount() - 1);
        }
        ArrayList arrayList3 = za4Var.a;
        int size = arrayList3.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList3.get(i5);
            i5++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            ab4 ab4Var2 = new ab4(bb4Var, bb4Var.getContext());
            ab4Var2.setTextSize(13.0f);
            ab4Var2.setTypeface(gl.o());
            ab4Var2.setIncludeFontPadding(false);
            ab4Var2.setGravity(17);
            ab4Var2.setText(interestCategory.title);
            ab4Var2.setPadding(gl.M(8.0f), 0, gl.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                tl tlVar = new tl(gl.M(19.0f), ab4Var2);
                ab4Var2.a = tlVar;
                tlVar.y = Integer.valueOf(bb4Var.c);
                ab4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = ab4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = yw3.g(str);
                    if (drawable == null) {
                        drawable = yw3.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        ab4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, gl.M(19.0f), gl.M(19.0f));
                ab4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                ab4Var2.setCompoundDrawablePadding(gl.M(5.0f));
            }
            ab4Var2.a(za4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            c4f.a(ab4Var2);
            ab4Var2.setContentDescription(interestCategory.title);
            ab4Var2.setOnClickListener(new pf3(za4Var, interestCategory, (byte) 11));
            bb4Var.addView(ab4Var2);
        }
    }

    @Override
    public final boolean c(cdc cdcVar, cdc cdcVar2) {
        za4 za4Var = (za4) cdcVar.H;
        za4 za4Var2 = (za4) cdcVar2.H;
        if (za4Var.a.equals(za4Var2.a) && za4Var.b.equals(za4Var2.b)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new bb4(i, vsbVar, context);
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
