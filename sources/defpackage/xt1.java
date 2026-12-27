package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class xt1 implements f13 {
    public final rx1 a;

    public xt1(rx1 rx1Var) {
        this.a = rx1Var;
    }

    @Override
    public final vh7 D() {
        return null;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final boolean H(TLRPC.Document document) {
        return false;
    }

    @Override
    public final String J(boolean z) {
        return null;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final y66 N(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet != null) {
            rx1 rx1Var = this.a;
            if (rx1Var.getParentActivity() != null) {
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
                tL_inputStickerSetID.id = inputStickerSet.id;
                bob bobVar = new bob(rx1Var.getParentActivity(), rx1Var, tL_inputStickerSetID, null, rx1Var.e0, rx1Var.Na);
                boolean g8 = rx1Var.g8();
                bobVar.j0 = g8;
                bobVar.h = g8;
                bobVar.b2 = z;
                rx1Var.showDialog(bobVar);
            }
        }
    }

    @Override
    public final boolean V(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean X(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean Z() {
        return true;
    }

    @Override
    public final long a() {
        return this.a.q6;
    }

    @Override
    public final boolean b() {
        return this.a.T4();
    }

    @Override
    public final boolean d() {
        if (this.a.k4 == 1) {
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
    public final boolean g() {
        return false;
    }

    @Override
    public final TLRPC.PollAnswer h() {
        return null;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean n(int i) {
        return true;
    }

    @Override
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.e0.e(document, str, obj, null, true, z, i, i2);
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean z() {
        return true;
    }

    @Override
    public final void R() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void B(String str) {
    }

    @Override
    public final void F(TLRPC.Document document) {
    }

    @Override
    public final void I(TLRPC.Document document) {
    }

    @Override
    public final void K(TLRPC.Document document) {
    }

    @Override
    public final void O(ppa ppaVar) {
    }

    @Override
    public final void W(String str) {
    }

    @Override
    public final void p(String str) {
    }

    @Override
    public final void r(TLRPC.Document document) {
    }

    @Override
    public final void u(TLRPC.Document document) {
    }

    @Override
    public final void x(TLRPC.Document document) {
    }

    @Override
    public final void P(Object obj, Object obj2) {
    }

    @Override
    public final void y(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void q(CharSequence charSequence, String str, pw1 pw1Var) {
    }

    @Override
    public final void A(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
