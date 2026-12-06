package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;
public final class wb4 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        Drawable drawable;
        yb4 yb4Var = (yb4) view;
        xb4 xb4Var = (xb4) yfcVar.H;
        int i = yb4.S;
        ArrayList arrayList = yb4Var.d;
        ArrayList arrayList2 = yb4Var.R;
        if (arrayList2 != null) {
            ArrayList arrayList3 = xb4Var.a;
            if (arrayList2.equals(arrayList3)) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    wc4 wc4Var = (wc4) arrayList.get(i2);
                    int i3 = ((TL_feed.InterestCategory) arrayList3.get(i2)).id;
                    wc4Var.a(xb4Var.b.contains(Integer.valueOf(i3)), true);
                    wc4Var.setOnClickListener(new w0(xb4Var, i3, (byte) 7));
                }
                return;
            }
        }
        yb4Var.R = new ArrayList(xb4Var.a);
        yb4Var.b();
        ArrayList arrayList4 = xb4Var.a;
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            i4++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            wc4 wc4Var2 = new wc4(yb4Var, yb4Var.getContext());
            wc4Var2.setTextSize(13.0f);
            wc4Var2.setTypeface(ul.o());
            wc4Var2.setIncludeFontPadding(false);
            wc4Var2.setGravity(17);
            wc4Var2.setText(interestCategory.title);
            wc4Var2.setPadding(ul.M(8.0f), 0, ul.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                hm hmVar = new hm(ul.M(19.0f), wc4Var2);
                wc4Var2.a = hmVar;
                hmVar.y = Integer.valueOf(yb4Var.b);
                wc4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = wc4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = yx3.g(str);
                    if (drawable == null) {
                        drawable = yx3.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        wc4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, ul.M(19.0f), ul.M(19.0f));
                wc4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                wc4Var2.setCompoundDrawablePadding(ul.M(5.0f));
            }
            wc4Var2.a(xb4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            b7f.a(wc4Var2);
            wc4Var2.setContentDescription(interestCategory.title);
            wc4Var2.setOnClickListener(new og3(xb4Var, interestCategory, (byte) 11));
            arrayList.add(wc4Var2);
            yb4Var.addView(wc4Var2);
        }
    }

    @Override
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        xb4 xb4Var = (xb4) yfcVar.H;
        xb4 xb4Var2 = (xb4) yfcVar2.H;
        if (xb4Var.a.equals(xb4Var2.a) && xb4Var.b.equals(xb4Var2.b)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        bd4 bd4Var = new bd4(i, nvbVar, context);
        bd4Var.c.setText(fg6.M0(2131747978, null));
        return bd4Var;
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
