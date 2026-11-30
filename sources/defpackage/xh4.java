package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class xh4 implements uia {
    public final yh4 a;

    public xh4(yh4 yh4Var) {
        this.a = yh4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, a77 a77Var) {
        ci4 ci4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = ci4.t0;
        uv3.J0(ci4Var.M, a77Var, ci4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.p0.u();
    }

    @Override
    public final void c(String str, boolean z) {
        ci4 ci4Var = this.a.w;
        if (z) {
            nx0 i = tn8.i(ci4Var.L, false, 1, null);
            i.P = str;
            i.Q = false;
            oh ohVar = new oh(this, str, (byte) 5);
            i.M = new CharSequence[]{xd6.M0(2131747536, null), xd6.M0(2131751724, null)};
            i.L = ohVar;
            ci4Var.M.showDialog(i);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = ci4.t0;
        ci4Var.g(str);
    }
}
