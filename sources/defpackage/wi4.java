package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
public final class wi4 implements zja {
    public final xi4 a;

    public wi4(xi4 xi4Var) {
        this.a = xi4Var;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, a87 a87Var) {
        aj4 aj4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = aj4.t0;
        sw3.D0(aj4Var.M, a87Var, aj4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.w.p0.j0();
    }

    @Override
    public final void c(String str, boolean z) {
        aj4 aj4Var = this.a.w;
        if (z) {
            yx0 i = yo8.i(aj4Var.L, false, 1, null);
            i.O = str;
            i.P = false;
            nh nhVar = new nh(this, str, (byte) 5);
            i.L = new CharSequence[]{ve6.M0(2131747536, null), ve6.M0(2131751724, null)};
            i.K = nhVar;
            aj4Var.M.showDialog(i);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = aj4.t0;
        aj4Var.g(str);
    }
}
