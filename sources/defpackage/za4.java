package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;
public final class za4 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        Drawable drawable;
        cb4 cb4Var = (cb4) view;
        ab4 ab4Var = (ab4) fdcVar.H;
        int i = cb4.e;
        ArrayList arrayList = cb4Var.d;
        int i2 = 0;
        if (arrayList != null) {
            ArrayList arrayList2 = ab4Var.a;
            if (arrayList.equals(arrayList2)) {
                while (i2 < arrayList2.size()) {
                    int i3 = i2 + 1;
                    bb4 bb4Var = (bb4) cb4Var.getChildAt(i3);
                    int i4 = ((TL_feed.InterestCategory) arrayList2.get(i2)).id;
                    bb4Var.a(ab4Var.b.contains(Integer.valueOf(i4)), true);
                    bb4Var.setOnClickListener(new w0(ab4Var, i4, (byte) 7));
                    i2 = i3;
                }
                return;
            }
        }
        cb4Var.d = new ArrayList(ab4Var.a);
        while (cb4Var.getChildCount() > 1) {
            cb4Var.removeViewAt(cb4Var.getChildCount() - 1);
        }
        ArrayList arrayList3 = ab4Var.a;
        int size = arrayList3.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList3.get(i5);
            i5++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            bb4 bb4Var2 = new bb4(cb4Var, cb4Var.getContext());
            bb4Var2.setTextSize(13.0f);
            bb4Var2.setTypeface(gl.o());
            bb4Var2.setIncludeFontPadding(false);
            bb4Var2.setGravity(17);
            bb4Var2.setText(interestCategory.title);
            bb4Var2.setPadding(gl.M(8.0f), 0, gl.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                tl tlVar = new tl(gl.M(19.0f), bb4Var2);
                bb4Var2.a = tlVar;
                tlVar.y = Integer.valueOf(cb4Var.c);
                bb4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = bb4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = zw3.g(str);
                    if (drawable == null) {
                        drawable = zw3.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        bb4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, gl.M(19.0f), gl.M(19.0f));
                bb4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                bb4Var2.setCompoundDrawablePadding(gl.M(5.0f));
            }
            bb4Var2.a(ab4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            f4f.a(bb4Var2);
            bb4Var2.setContentDescription(interestCategory.title);
            bb4Var2.setOnClickListener(new pf3(ab4Var, interestCategory, (byte) 11));
            cb4Var.addView(bb4Var2);
        }
    }

    @Override
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        ab4 ab4Var = (ab4) fdcVar.H;
        ab4 ab4Var2 = (ab4) fdcVar2.H;
        if (ab4Var.a.equals(ab4Var2.a) && ab4Var.b.equals(ab4Var2.b)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new cb4(i, ysbVar, context);
    }

    @Override
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
