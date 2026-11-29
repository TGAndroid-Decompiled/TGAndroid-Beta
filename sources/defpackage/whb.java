package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class whb implements vx2 {
    public final aib a;

    public whb(aib aibVar) {
        this.a = aibVar;
    }

    @Override
    public final void A(TLRPC.Document document) {
        aib aibVar = this.a;
        yhb yhbVar = aibVar.c;
        if (yhbVar != null) {
            e parentFragment = yhbVar.getParentFragment();
            if (parentFragment instanceof zv1) {
                ((zv1) parentFragment).yb(document);
                aibVar.c.setFieldText("");
            }
        }
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean D(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return aec.h(aec.t0).p();
    }

    @Override
    public final String F(boolean z) {
        return null;
    }

    @Override
    public final void H(TLRPC.Document document) {
        yhb yhbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(s67.U(document));
        valueOf.setSpan(new hn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (hm.g(valueOf) && (yhbVar = this.a.c) != null) {
            d41.b0(yhbVar.getParentFragment()).i(nd6.M0(2131751117, null)).j();
        }
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final bw5 J(ViewGroup viewGroup) {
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
        if (this.a.F || !aec.h(aec.t0).p() || (f = aec.h(aec.t0).f()) == null) {
            return null;
        }
        Long i = nec.i(f);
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
        yhb yhbVar = this.a.c;
        if (yhbVar != null) {
            e parentFragment = yhbVar.getParentFragment();
            if (parentFragment instanceof zv1) {
                return ((zv1) parentFragment).X7();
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
        yhb yhbVar = this.a.c;
        if (yhbVar != null) {
            e parentFragment = yhbVar.getParentFragment();
            if (parentFragment instanceof zv1) {
                zv1 zv1Var = (zv1) parentFragment;
                if (zv1Var.N4()) {
                    if (!aec.h(aec.t0).p()) {
                        if (zv1Var.i() != null && nec.D(zv1Var.i())) {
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
    public final void t(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        e parentFragment;
        aib aibVar = this.a;
        wqb wqbVar = aibVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = aec.h(aec.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        ye7.t1(aibVar.a).w5(emojiStatus, null);
        wbb wbbVar = new wbb(this, obj, (byte) 4);
        yhb yhbVar = aibVar.c;
        if (yhbVar == null) {
            parentFragment = null;
        } else {
            parentFragment = yhbVar.getParentFragment();
        }
        if (parentFragment != null) {
            if (document == null) {
                n31 n31Var = new n31(aibVar.getContext(), wqbVar);
                n31Var.b.setText(nd6.M0(2131745982, null));
                n31Var.a.setImageResource(2131232368);
                t31 t31Var = new t31(wqbVar, aibVar.getContext(), true);
                t31Var.b = wbbVar;
                n31Var.setButton(t31Var);
                v31.g(parentFragment, n31Var, 1500).j();
                return;
            }
            d41.b0(parentFragment).r(document, nd6.M0(2131745241, null), nd6.M0(2131743508, null), wbbVar).j();
        }
    }

    @Override
    public final boolean v() {
        return true;
    }

    @Override
    public final s67 y() {
        return null;
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void N() {
    }

    @Override
    public final void P() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void E(TLRPC.Document document) {
    }

    @Override
    public final void K(caa caaVar) {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void l(String str) {
    }

    @Override
    public final void n(TLRPC.Document document) {
    }

    @Override
    public final void p(TLRPC.Document document) {
    }

    @Override
    public final void x(String str) {
    }

    @Override
    public final void L(Object obj, Object obj2) {
    }

    @Override
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void u(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void m(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    @Override
    public final void w(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
