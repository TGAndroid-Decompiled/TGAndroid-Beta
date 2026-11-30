package defpackage;

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class y82 extends f5a {
    public boolean f2;
    public final a92 g2;

    public y82(a92 a92Var, a92 a92Var2, Activity activity, trb trbVar, int i) {
        super(a92Var2, activity, false, null, 6, false, trbVar, 16, i);
        this.g2 = a92Var;
        this.f2 = true;
        setDrawBackground(false);
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        a92 a92Var = this.g2;
        int i = a92Var.O;
        ArrayList arrayList = a92Var.J;
        LinkedHashMap linkedHashMap = a92Var.I;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            hm hmVar = (hm) linkedHashMap.remove(l);
            hmVar.setRemoved(new gy1(this, hmVar, (byte) 24));
            a92Var.b0(hmVar);
            a92Var.b.x(l, true);
            a92Var.d0(false);
        } else if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            e31.b0(a92Var).t(xd6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
        } else {
            try {
                int editTextSelectionEnd = a92Var.h.getEditTextSelectionEnd();
                SpannableString spannableString = new SpannableString("b");
                hm e = n89.e(document, l, a92Var.h.getFontMetricsInt());
                e.cacheType = wl.f();
                e.setAdded();
                arrayList.add(xxe.b(editTextSelectionEnd, 0, arrayList.size()), l);
                linkedHashMap.put(l, e);
                spannableString.setSpan(e, 0, spannableString.length(), 33);
                a92Var.h.getText().insert(editTextSelectionEnd, spannableString);
                a92Var.h.setSelection(editTextSelectionEnd + spannableString.length());
                a92Var.b.x(l, true);
                a92Var.d0(true);
                a92Var.b0(e);
            } catch (Exception e2) {
                ed4.g(e2, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.b.r(null);
        }
    }
}
