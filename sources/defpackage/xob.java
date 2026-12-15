package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xob implements gz2 {
    public final bpb a;

    public xob(bpb bpbVar) {
        this.a = bpbVar;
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
        return dlc.h(dlc.t0).p();
    }

    @Override
    public final String D(boolean z) {
        return null;
    }

    @Override
    public final void E(TLRPC.Document document) {
        zob zobVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ab7.U(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (bm.g(valueOf) && (zobVar = this.a.c) != null) {
            m41.b0(zobVar.getParentFragment()).i(hi6.M0(2131751143, null)).j();
        }
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final s06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean S(TLRPC.Document document) {
        TLRPC.User f;
        boolean z;
        if (this.a.F || !dlc.h(dlc.t0).p() || (f = dlc.h(dlc.t0).f()) == null) {
            return null;
        }
        Long i = rlc.i(f);
        if (document != null && (i == null || i.longValue() != document.id)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final boolean T() {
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
        zob zobVar = this.a.c;
        if (zobVar != null) {
            e parentFragment = zobVar.getParentFragment();
            if (parentFragment instanceof gw1) {
                return ((gw1) parentFragment).T7();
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
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(int i) {
        zob zobVar = this.a.c;
        if (zobVar != null) {
            e parentFragment = zobVar.getParentFragment();
            if (parentFragment instanceof gw1) {
                gw1 gw1Var = (gw1) parentFragment;
                if (gw1Var.M4()) {
                    if (!dlc.h(dlc.t0).p()) {
                        if (gw1Var.h() != null && rlc.D(gw1Var.h())) {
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
    public final boolean o() {
        return false;
    }

    @Override
    public final void s(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        e parentFragment;
        bpb bpbVar = this.a;
        yxb yxbVar = bpbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = dlc.h(dlc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        lj7.s1(bpbVar.a).w5(emojiStatus, null);
        seb sebVar = new seb(this, obj, (byte) 29);
        zob zobVar = bpbVar.c;
        if (zobVar == null) {
            parentFragment = null;
        } else {
            parentFragment = zobVar.getParentFragment();
        }
        if (parentFragment != null) {
            if (document == null) {
                w31 w31Var = new w31(bpbVar.getContext(), yxbVar);
                w31Var.b.setText(hi6.M0(2131745929, null));
                w31Var.a.setImageResource(2131232372);
                c41 c41Var = new c41(yxbVar, bpbVar.getContext(), true);
                c41Var.b = sebVar;
                w31Var.setButton(c41Var);
                e41.g(parentFragment, w31Var, 1500).j();
                return;
            }
            m41.b0(parentFragment).r(document, hi6.M0(2131745179, null), hi6.M0(2131743443, null), sebVar).j();
        }
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final ab7 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        bpb bpbVar = this.a;
        zob zobVar = bpbVar.c;
        if (zobVar != null) {
            e parentFragment = zobVar.getParentFragment();
            if (parentFragment instanceof gw1) {
                ((gw1) parentFragment).vb(document);
                bpbVar.c.setFieldText("");
            }
        }
    }

    @Override
    public final void C(TLRPC.Document document) {
    }

    @Override
    public final void J(jga jgaVar) {
    }

    @Override
    public final void M() {
    }

    @Override
    public final void O() {
    }

    @Override
    public final void R(String str) {
    }

    @Override
    public final void m(String str) {
    }

    @Override
    public final void n(TLRPC.Document document) {
    }

    @Override
    public final void p(TLRPC.Document document) {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void w(String str) {
    }

    @Override
    public final void K(Object obj, Object obj2) {
    }

    @Override
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void i(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
