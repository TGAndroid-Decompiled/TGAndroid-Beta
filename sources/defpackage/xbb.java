package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xbb implements ry2 {
    public final icb a;

    public xbb(icb icbVar) {
        this.a = icbVar;
    }

    @Override
    public final boolean A(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void B(TLRPC.Document document) {
        icb icbVar = this.a;
        icbVar.I1.documents.remove(document);
        boolean isEmpty = icbVar.I1.documents.isEmpty();
        if (isEmpty) {
            icbVar.dismiss();
        }
        icbVar.j1.f();
        wd wdVar = new wd(3, icbVar.H0, icbVar.getContext());
        wdVar.t(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = yw6.c0(document, "").document;
        ConnectionsManager.getInstance(icbVar.a).sendRequest(tL_stickers_removeStickerFromSet, new ck1(this, isEmpty, wdVar, (byte) 15));
    }

    @Override
    public final String D(boolean z) {
        return null;
    }

    @Override
    public final boolean H() {
        return true;
    }

    @Override
    public final sy5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void J(oea oeaVar) {
        this.a.H0(oeaVar);
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final long a() {
        e eVar = this.a.B1;
        if (eVar instanceof gw1) {
            return ((gw1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final boolean b() {
        fcb fcbVar = this.a.R1;
        if (fcbVar != null && fcbVar.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        fcb fcbVar = this.a.R1;
        if (fcbVar != null && fcbVar.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean f() {
        if (this.a.N1 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override
    public final boolean h() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.I1;
        if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.emojis) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j(int i) {
        if (this.a.R1 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        icb icbVar = this.a;
        fcb fcbVar = icbVar.R1;
        if (fcbVar == null) {
            return;
        }
        fcbVar.e(document, str, obj, null, icbVar.Y1, z, i, 0);
        icbVar.dismiss();
    }

    @Override
    public final void m(TLRPC.Document document) {
        icb icbVar = this.a;
        icb.B0(icbVar.B1, icbVar.I1, document);
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final k97 w() {
        return null;
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final boolean z() {
        return true;
    }

    @Override
    public final void G(TLRPC.Document document) {
    }

    @Override
    public final void N() {
    }

    @Override
    public final void P() {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void l(String str) {
    }

    @Override
    public final void o(TLRPC.Document document) {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r(TLRPC.Document document) {
    }

    @Override
    public final void v(String str) {
    }

    @Override
    public final void y(TLRPC.Document document) {
    }

    @Override
    public final void K(Object obj, Object obj2) {
    }

    @Override
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void E(CharSequence charSequence, String str, yy1 yy1Var) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
