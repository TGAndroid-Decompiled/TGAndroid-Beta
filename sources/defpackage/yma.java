package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yma implements qka {
    public final uoa a;

    public yma(uoa uoaVar) {
        this.a = uoaVar;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, u87 u87Var) {
        uoa uoaVar = this.a;
        mx3.D0(uoaVar.y1, u87Var, uoaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.F1;
    }

    @Override
    public final void c(String str, boolean z) {
        uoa uoaVar = this.a;
        e eVar = uoaVar.y1;
        if (z) {
            ly0 i = op8.i(eVar.getParentActivity(), false, 1, null);
            i.O = str;
            i.P = false;
            CharSequence[] charSequenceArr = {qf6.M0(2131747531, "Open"), qf6.M0(2131751724, "Copy")};
            wh whVar = new wh(this, str, (byte) 13);
            i.L = charSequenceArr;
            i.K = whVar;
            eVar.showDialog(i);
            return;
        }
        uoaVar.c1(str);
    }
}
