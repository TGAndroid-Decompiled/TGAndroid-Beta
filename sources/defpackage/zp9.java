package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class zp9 {
    public final wl0 a;
    public final int b;
    public final cq9 c;

    public zp9(cq9 cq9Var, wl0 wl0Var, int i) {
        this.c = cq9Var;
        this.a = wl0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        boolean z;
        TL_keyboard.PageButton pageButton;
        if (!TextUtils.isEmpty(str) && qq9.c(inlineButtonType) && (d = d()) != null) {
            int i = this.b;
            if (i >= 0 && i < d.buttons.size()) {
                z = true;
            } else {
                z = false;
            }
            if (z || d.buttons.size() < 8) {
                cq9 cq9Var = this.c;
                oo9 oo9Var = cq9Var.S3;
                if (oo9Var != null) {
                    oo9Var.d();
                }
                if (z) {
                    pageButton = d.buttons.get(i);
                } else {
                    pageButton = new TL_keyboard.PageButton();
                }
                pageButton.text = zt9.f(str);
                pageButton.type = inlineButtonType;
                if (pageButton.style == null) {
                    pageButton.style = new TL_keyboard.RichButtonStyle();
                }
                if (!z) {
                    d.buttons.add(pageButton);
                }
                cq9Var.h3.O(false);
                oo9 oo9Var2 = cq9Var.S3;
                if (oo9Var2 != null) {
                    oo9Var2.h();
                }
                cq9Var.q3.onContentChanged();
            }
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d != null && (i = this.b) >= 0 && i < d.buttons.size()) {
            cq9 cq9Var = this.c;
            oo9 oo9Var = cq9Var.S3;
            if (oo9Var != null) {
                oo9Var.d();
            }
            d.buttons.remove(i);
            cq9Var.h3.O(false);
            oo9 oo9Var2 = cq9Var.S3;
            if (oo9Var2 != null) {
                oo9Var2.h();
            }
            cq9Var.q3.onContentChanged();
        }
    }

    public final boolean c() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d != null && (i = this.b) >= 0 && i < d.buttons.size()) {
            return true;
        }
        return false;
    }

    public final TL_iv.pageBlockButtonRow d() {
        wl0 wl0Var = this.a;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                return (TL_iv.pageBlockButtonRow) pageBlock;
            }
            return null;
        }
        return null;
    }
}
