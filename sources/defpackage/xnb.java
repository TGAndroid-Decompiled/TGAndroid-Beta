package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_stickers_removeStickerFromSet;
import org.telegram.ui.ActionBar.e;
public final class xnb implements n13 {
    public final iob a;

    public xnb(iob iobVar) {
        this.a = iobVar;
    }

    @Override
    public final fi7 B() {
        return null;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final boolean F() {
        return true;
    }

    @Override
    public final boolean G(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void H(TLRPC.Document document) {
        iob iobVar = this.a;
        iobVar.L1.documents.remove(document);
        boolean isEmpty = iobVar.L1.documents.isEmpty();
        if (isEmpty) {
            iobVar.dismiss();
        }
        iobVar.m1.f();
        ef efVar = new ef(3, iobVar.K0, iobVar.getContext());
        efVar.r(350L);
        TLMethod_stickers_removeStickerFromSet tLMethod_stickers_removeStickerFromSet = new TLMethod_stickers_removeStickerFromSet();
        tLMethod_stickers_removeStickerFromSet.sticker = x57.d0(document, "").document;
        ConnectionsManager.getInstance(iobVar.a).sendRequest(tLMethod_stickers_removeStickerFromSet, new cm1(this, isEmpty, efVar, (byte) 16));
    }

    @Override
    public final String I(boolean z) {
        return null;
    }

    @Override
    public final boolean M() {
        return true;
    }

    @Override
    public final g76 N(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void O(xpa xpaVar) {
        this.a.I0(xpaVar);
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean X(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final long a() {
        e eVar = this.a.E1;
        if (eVar instanceof yx1) {
            return ((yx1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final boolean b() {
        fob fobVar = this.a.U1;
        if (fobVar != null && fobVar.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean d() {
        fob fobVar = this.a.U1;
        if (fobVar != null && fobVar.d()) {
            return true;
        }
        return false;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean h() {
        if (this.a.Q1 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final TLRPC.PollAnswer j() {
        return null;
    }

    @Override
    public final boolean l() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.L1;
        if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.emojis) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final boolean o(int i) {
        if (this.a.U1 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        iob iobVar = this.a;
        fob fobVar = iobVar.U1;
        if (fobVar == null) {
            return;
        }
        fobVar.e(document, str, obj, null, iobVar.b2, z, i, 0);
        iobVar.dismiss();
    }

    @Override
    public final void r(TLRPC.Document document) {
        iob iobVar = this.a;
        iob.C0(iobVar.E1, iobVar.L1, document);
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean y() {
        return true;
    }

    @Override
    public final void R() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void A(String str) {
    }

    @Override
    public final void E(TLRPC.Document document) {
    }

    @Override
    public final void K(TLRPC.Document document) {
    }

    @Override
    public final void V(String str) {
    }

    @Override
    public final void q(String str) {
    }

    @Override
    public final void t(TLRPC.Document document) {
    }

    @Override
    public final void w(TLRPC.Document document) {
    }

    @Override
    public final void P(Object obj, Object obj2) {
    }

    @Override
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void m(CharSequence charSequence, String str, ww1 ww1Var) {
    }

    @Override
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
