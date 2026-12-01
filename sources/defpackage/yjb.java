package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yjb implements tx2 {
    public final ckb a;

    public yjb(ckb ckbVar) {
        this.a = ckbVar;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean B(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return bgc.h(bgc.t0).p();
    }

    @Override
    public final String D(boolean z) {
        return null;
    }

    @Override
    public final void F(TLRPC.Document document) {
        akb akbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a87.U(document));
        valueOf.setSpan(new gm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (gl.g(valueOf) && (akbVar = this.a.c) != null) {
            p31.b0(akbVar.getParentFragment()).i(ve6.M0(2131751141, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final ix5 J(ViewGroup viewGroup) {
        return null;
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
        TLRPC.User f;
        boolean z;
        if (this.a.F || !bgc.h(bgc.t0).p() || (f = bgc.h(bgc.t0).f()) == null) {
            return null;
        }
        Long i = ogc.i(f);
        if (document != null && (i == null || i.longValue() != document.id)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final boolean U() {
        return true;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean c() {
        akb akbVar = this.a.c;
        if (akbVar != null) {
            e parentFragment = akbVar.getParentFragment();
            if (parentFragment instanceof ov1) {
                return ((ov1) parentFragment).V7();
            }
            return false;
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
        return false;
    }

    @Override
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j(int i) {
        akb akbVar = this.a.c;
        if (akbVar != null) {
            e parentFragment = akbVar.getParentFragment();
            if (parentFragment instanceof ov1) {
                ov1 ov1Var = (ov1) parentFragment;
                if (ov1Var.M4()) {
                    if (!bgc.h(bgc.t0).p()) {
                        if (ov1Var.i() != null && ogc.D(ov1Var.i())) {
                            return true;
                        }
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        e parentFragment;
        ckb ckbVar = this.a;
        ysb ysbVar = ckbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = bgc.h(bgc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        fg7.s1(ckbVar.a).v5(emojiStatus, null);
        sdb sdbVar = new sdb(this, obj, (byte) 7);
        akb akbVar = ckbVar.c;
        if (akbVar == null) {
            parentFragment = null;
        } else {
            parentFragment = akbVar.getParentFragment();
        }
        if (parentFragment != null) {
            if (document == null) {
                z21 z21Var = new z21(ckbVar.getContext(), ysbVar);
                z21Var.b.setText(ve6.M0(2131746006, null));
                z21Var.a.setImageResource(2131232370);
                f31 f31Var = new f31(ysbVar, ckbVar.getContext(), true);
                f31Var.b = sdbVar;
                z21Var.setButton(f31Var);
                h31.g(parentFragment, z21Var, 1500).j();
                return;
            }
            p31.b0(parentFragment).r(document, ve6.M0(2131745265, null), ve6.M0(2131743532, null), sdbVar).j();
        }
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final a87 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        ckb ckbVar = this.a;
        akb akbVar = ckbVar.c;
        if (akbVar != null) {
            e parentFragment = akbVar.getParentFragment();
            if (parentFragment instanceof ov1) {
                ((ov1) parentFragment).xb(document);
                ckbVar.c.setFieldText("");
            }
        }
    }

    @Override
    public final void C(TLRPC.Document document) {
    }

    @Override
    public final void K(gca gcaVar) {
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
    public final void m(TLRPC.Document document) {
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
    public final void w(String str) {
    }

    @Override
    public final void L(Object obj, Object obj2) {
    }

    @Override
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void E(CharSequence charSequence, String str, gy1 gy1Var) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
