package defpackage;

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class x82 extends y3a {
    public boolean f2;
    public final z82 g2;

    public x82(z82 z82Var, z82 z82Var2, Activity activity, kqb kqbVar, int i) {
        super(z82Var2, activity, false, null, 6, false, kqbVar, 16, i);
        this.g2 = z82Var;
        this.f2 = true;
        setDrawBackground(false);
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        z82 z82Var = this.g2;
        int i = z82Var.O;
        ArrayList arrayList = z82Var.J;
        LinkedHashMap linkedHashMap = z82Var.I;
        if (linkedHashMap.containsKey(l)) {
            arrayList.remove(l);
            gm gmVar = (gm) linkedHashMap.remove(l);
            gmVar.setRemoved(new gy1(this, gmVar, (byte) 24));
            z82Var.a0(gmVar);
            z82Var.b.x(l, true);
            z82Var.c0(false);
        } else if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i) {
            e31.b0(z82Var).t(sc6.G(i, "ReactionMaxCountError", new Object[0]), null).j();
        } else {
            try {
                int editTextSelectionEnd = z82Var.h.getEditTextSelectionEnd();
                SpannableString spannableString = new SpannableString("b");
                gm e = h79.e(document, l, z82Var.h.getFontMetricsInt());
                e.cacheType = vl.f();
                e.setAdded();
                arrayList.add(bwe.b(editTextSelectionEnd, 0, arrayList.size()), l);
                linkedHashMap.put(l, e);
                spannableString.setSpan(e, 0, spannableString.length(), 33);
                z82Var.h.getText().insert(editTextSelectionEnd, spannableString);
                z82Var.h.setSelection(editTextSelectionEnd + spannableString.length());
                z82Var.b.x(l, true);
                z82Var.c0(true);
                z82Var.a0(e);
            } catch (Exception e2) {
                yc4.g(e2, true);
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
