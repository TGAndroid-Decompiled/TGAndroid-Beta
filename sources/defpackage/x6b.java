package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class x6b implements yw2 {
    public final i7b a;

    public x6b(i7b i7bVar) {
        this.a = i7bVar;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public final boolean C(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void D(TLRPC.Document document) {
        i7b i7bVar = this.a;
        i7bVar.M1.documents.remove(document);
        boolean isEmpty = i7bVar.M1.documents.isEmpty();
        if (isEmpty) {
            i7bVar.dismiss();
        }
        i7bVar.n1.f();
        hd hdVar = new hd(3, i7bVar.J0, i7bVar.getContext());
        hdVar.q(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = ot6.c0(document, "").document;
        ConnectionsManager.getInstance(i7bVar.a).sendRequest(tL_stickers_removeStickerFromSet, new xi1(this, isEmpty, hdVar, (byte) 14));
    }

    @Override
    public final String E(boolean z) {
        return null;
    }

    @Override
    public final boolean H() {
        return true;
    }

    @Override
    public final gv5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void K(w9a w9aVar) {
        this.a.N0(w9aVar);
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean S(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final long a() {
        e eVar = this.a.F1;
        if (eVar instanceof cv1) {
            return ((cv1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final boolean b() {
        f7b f7bVar = this.a.V1;
        if (f7bVar != null && f7bVar.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        f7b f7bVar = this.a.V1;
        if (f7bVar != null && f7bVar.c()) {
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
        if (this.a.R1 != null) {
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
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.M1;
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
        if (this.a.V1 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        i7b i7bVar = this.a;
        f7b f7bVar = i7bVar.V1;
        if (f7bVar == null) {
            return;
        }
        f7bVar.e(document, str, obj, null, i7bVar.c2, z, i, 0);
        i7bVar.dismiss();
    }

    @Override
    public final void m(TLRPC.Document document) {
        i7b i7bVar = this.a;
        i7b.H0(i7bVar.F1, i7bVar.M1, document);
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final y57 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void N() {
    }

    @Override
    public final void O() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void G(TLRPC.Document document) {
    }

    @Override
    public final void R(String str) {
    }

    @Override
    public final void l(String str) {
    }

    @Override
    public final void o(TLRPC.Document document) {
    }

    @Override
    public final void s(TLRPC.Document document) {
    }

    @Override
    public final void w(String str) {
    }

    @Override
    public final void z(TLRPC.Document document) {
    }

    @Override
    public final void L(Object obj, Object obj2) {
    }

    @Override
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void F(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
