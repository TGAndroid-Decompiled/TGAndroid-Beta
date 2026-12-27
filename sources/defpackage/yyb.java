package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yyb implements f13 {
    public final czb a;

    public yyb(czb czbVar) {
        this.a = czbVar;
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
    public final void F(TLRPC.Document document) {
        czb czbVar = this.a;
        azb azbVar = czbVar.c;
        if (azbVar != null) {
            e parentFragment = azbVar.getParentFragment();
            if (parentFragment instanceof rx1) {
                ((rx1) parentFragment).Jb(document);
                czbVar.c.setFieldText("");
            }
        }
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final boolean H(TLRPC.Document document) {
        if (this.a.H) {
            return false;
        }
        return mfe.h(mfe.w0).p();
    }

    @Override
    public final String J(boolean z) {
        return null;
    }

    @Override
    public final void K(TLRPC.Document document) {
        azb azbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(vh7.V(document));
        valueOf.setSpan(new ao(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (an.g(valueOf) && (azbVar = this.a.c) != null) {
            x51.b0(azbVar.getParentFragment()).i(qo6.M0(2131751107, null)).j();
        }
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
    public final boolean V(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean X(TLRPC.Document document) {
        TLRPC.User f;
        boolean z;
        if (this.a.I || !mfe.h(mfe.w0).p() || (f = mfe.h(mfe.w0).f()) == null) {
            return null;
        }
        Long i = zfe.i(f);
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
        azb azbVar = this.a.c;
        if (azbVar != null) {
            e parentFragment = azbVar.getParentFragment();
            if (parentFragment instanceof rx1) {
                return ((rx1) parentFragment).f8();
            }
            return false;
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
        azb azbVar = this.a.c;
        if (azbVar != null) {
            e parentFragment = azbVar.getParentFragment();
            if (parentFragment instanceof rx1) {
                rx1 rx1Var = (rx1) parentFragment;
                if (rx1Var.U4()) {
                    if (!mfe.h(mfe.w0).p()) {
                        if (rx1Var.j() != null && zfe.D(rx1Var.j())) {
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
    public final boolean s() {
        return false;
    }

    @Override
    public final void x(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        e parentFragment;
        czb czbVar = this.a;
        krd krdVar = czbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = mfe.h(mfe.w0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        kq7.w1(czbVar.a).C5(emojiStatus, null);
        lpb lpbVar = new lpb(this, obj, (byte) 23);
        azb azbVar = czbVar.c;
        if (azbVar == null) {
            parentFragment = null;
        } else {
            parentFragment = azbVar.getParentFragment();
        }
        if (parentFragment != null) {
            if (document == null) {
                i51 i51Var = new i51(czbVar.getContext(), krdVar);
                i51Var.b.setText(qo6.M0(2131745851, null));
                i51Var.a.setImageResource(2131232377);
                o51 o51Var = new o51(krdVar, czbVar.getContext(), true);
                o51Var.b = lpbVar;
                i51Var.setButton(o51Var);
                q51.g(parentFragment, i51Var, 1500).j();
                return;
            }
            x51.b0(parentFragment).r(document, qo6.M0(2131745101, null), qo6.M0(2131743334, null), lpbVar).j();
        }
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
    public final void I(TLRPC.Document document) {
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
    public final void P(Object obj, Object obj2) {
    }

    @Override
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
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

    @Override
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
