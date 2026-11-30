package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wja implements oha {
    public final sla a;

    public wja(sla slaVar) {
        this.a = slaVar;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, y57 y57Var) {
        sla slaVar = this.a;
        rv3.J0(slaVar.y1, y57Var, slaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.F1;
    }

    @Override
    public final void c(String str, boolean z) {
        sla slaVar = this.a;
        e eVar = slaVar.y1;
        if (z) {
            nx0 i = km8.i(eVar.getParentActivity(), false, 1, null);
            i.P = str;
            i.Q = false;
            CharSequence[] charSequenceArr = {sc6.M0(2131747536, "Open"), sc6.M0(2131751724, "Copy")};
            nh nhVar = new nh(this, str, (byte) 13);
            i.M = charSequenceArr;
            i.L = nhVar;
            eVar.showDialog(i);
            return;
        }
        slaVar.Y0(str);
    }
}
