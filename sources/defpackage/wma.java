package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wma implements pka {
    public final toa a;

    public wma(toa toaVar) {
        this.a = toaVar;
    }

    @Override
    public final void a(TLRPC.WebPage webPage, s87 s87Var) {
        toa toaVar = this.a;
        lx3.D0(toaVar.y1, s87Var, toaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override
    public final boolean b() {
        return !this.a.F1;
    }

    @Override
    public final void c(String str, boolean z) {
        toa toaVar = this.a;
        e eVar = toaVar.y1;
        if (z) {
            ky0 i = np8.i(eVar.getParentActivity(), false, 1, null);
            i.O = str;
            i.P = false;
            CharSequence[] charSequenceArr = {of6.M0(2131747531, "Open"), of6.M0(2131751724, "Copy")};
            vh vhVar = new vh(this, str, (byte) 13);
            i.L = charSequenceArr;
            i.K = vhVar;
            eVar.showDialog(i);
            return;
        }
        toaVar.Y0(str);
    }
}
