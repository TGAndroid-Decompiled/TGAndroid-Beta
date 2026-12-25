package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class xy9 {
    public final mn0 a;
    public final int b;
    public final az9 c;

    public xy9(az9 az9Var, mn0 mn0Var, int i) {
        this.c = az9Var;
        this.a = mn0Var;
        this.b = i;
    }

    public final void a(String str, TL_keyboard.InlineButtonType inlineButtonType) {
        TL_iv.pageBlockButtonRow d;
        boolean z;
        TL_keyboard.PageButton pageButton;
        if (!TextUtils.isEmpty(str) && oz9.c(inlineButtonType) && (d = d()) != null) {
            int i = this.b;
            if (i >= 0 && i < d.buttons.size()) {
                z = true;
            } else {
                z = false;
            }
            if (z || d.buttons.size() < 8) {
                az9 az9Var = this.c;
                ox9 ox9Var = az9Var.U3;
                if (ox9Var != null) {
                    ox9Var.d();
                }
                if (z) {
                    pageButton = d.buttons.get(i);
                } else {
                    pageButton = new TL_keyboard.PageButton();
                }
                pageButton.text = x2a.f(str);
                pageButton.type = inlineButtonType;
                if (pageButton.style == null) {
                    pageButton.style = new TL_keyboard.RichButtonStyle();
                }
                if (!z) {
                    d.buttons.add(pageButton);
                }
                az9Var.j3.O(false);
                ox9 ox9Var2 = az9Var.U3;
                if (ox9Var2 != null) {
                    ox9Var2.h();
                }
                az9Var.s3.onContentChanged();
            }
        }
    }

    public final void b() {
        int i;
        TL_iv.pageBlockButtonRow d = d();
        if (d != null && (i = this.b) >= 0 && i < d.buttons.size()) {
            az9 az9Var = this.c;
            ox9 ox9Var = az9Var.U3;
            if (ox9Var != null) {
                ox9Var.d();
            }
            d.buttons.remove(i);
            az9Var.j3.O(false);
            ox9 ox9Var2 = az9Var.U3;
            if (ox9Var2 != null) {
                ox9Var2.h();
            }
            az9Var.s3.onContentChanged();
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
        mn0 mn0Var = this.a;
        if (mn0Var != null) {
            TL_iv.PageBlock pageBlock = mn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                return (TL_iv.pageBlockButtonRow) pageBlock;
            }
            return null;
        }
        return null;
    }
}
