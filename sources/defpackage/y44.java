package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class y44 implements l13 {
    public final m54 a;

    public y44(m54 m54Var) {
        this.a = m54Var;
    }

    @Override
    public final qh7 B() {
        return null;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void E(TLRPC.Document document) {
        m54 m54Var = this.a;
        e eVar = m54Var.l1;
        if (eVar instanceof wx1) {
            ((wx1) eVar).Gb(document);
        }
        m54Var.C0();
        m54Var.dismiss();
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean G(TLRPC.Document document) {
        if (yuc.h(yuc.w0).p() && qh7.R2(document)) {
            return true;
        }
        return false;
    }

    @Override
    public final String I(boolean z) {
        return null;
    }

    @Override
    public final void K(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(qh7.V(document));
        valueOf.setSpan(new co(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (cn.g(valueOf)) {
            m54 m54Var = this.a;
            new b61((FrameLayout) m54Var.b, m54Var.K0).i(uo6.M0(2131751107, null)).j();
        }
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final d76 N(ViewGroup viewGroup) {
        return null;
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
        TLRPC.User f;
        boolean z;
        if (!yuc.h(yuc.w0).p() || !qh7.R2(document) || (f = yuc.h(yuc.w0).f()) == null) {
            return null;
        }
        Long i = lvc.i(f);
        if (document != null && (i == null || i.longValue() != document.id)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final boolean Z() {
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
    public final boolean d() {
        e eVar = this.a.l1;
        if (eVar instanceof wx1) {
            return ((wx1) eVar).c8();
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
        return false;
    }

    @Override
    public final TLRPC.PollAnswer j() {
        return null;
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final boolean o(int i) {
        e eVar = this.a.l1;
        if ((eVar instanceof wx1) && ((wx1) eVar).T4()) {
            if (!yuc.h(yuc.w0).p()) {
                if (((wx1) eVar).j() != null && lvc.D(((wx1) eVar).j())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void w(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = yuc.h(yuc.w0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        m54 m54Var = this.a;
        cq7.w1(m54Var.a).B5(emojiStatus, null);
        h34 h34Var = new h34(this, obj, (byte) 1);
        if (document == null) {
            m51 m51Var = new m51(m54Var.getContext(), m54Var.K0);
            m51Var.b.setText(uo6.M0(2131745851, null));
            m51Var.a.setImageResource(2131232377);
            s51 s51Var = new s51(m54Var.K0, m54Var.getContext(), true);
            s51Var.b = h34Var;
            m51Var.setButton(s51Var);
            u51.f((FrameLayout) m54Var.b, m51Var, 1500).j();
            return;
        }
        new b61((FrameLayout) m54Var.b, m54Var.K0).r(document, uo6.M0(2131745101, null), uo6.M0(2131743334, null), h34Var).j();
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
    public final void H(TLRPC.Document document) {
    }

    @Override
    public final void O(xoa xoaVar) {
    }

    @Override
    public final void V(String str) {
    }

    @Override
    public final void q(String str) {
    }

    @Override
    public final void r(TLRPC.Document document) {
    }

    @Override
    public final void t(TLRPC.Document document) {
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
    public final void m(CharSequence charSequence, String str, uw1 uw1Var) {
    }

    @Override
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
