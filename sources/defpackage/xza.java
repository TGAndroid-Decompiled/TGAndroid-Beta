package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xza implements txa {
    public final s1b a;

    public xza(s1b s1bVar) {
        this.a = s1bVar;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, vh7 vh7Var) {
        s1b s1bVar = this.a;
        i24.E0(s1bVar.k1, vh7Var, s1bVar.g1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.r1;
    }

    @Override
    public final void c(String str, boolean z) {
        s1b s1bVar = this.a;
        e eVar = s1bVar.k1;
        if (z) {
            d01 j = g19.j(eVar.getParentActivity(), false, 1, null);
            j.R = str;
            j.S = false;
            CharSequence[] charSequenceArr = {qo6.M0(2131747382, "Open"), qo6.M0(2131751690, "Copy")};
            ij ijVar = new ij(this, str, (byte) 13);
            j.O = charSequenceArr;
            j.N = ijVar;
            eVar.showDialog(j);
            return;
        }
        s1bVar.e1(str);
    }
}
