package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zjb implements tx2 {
    public final dkb a;

    public zjb(dkb dkbVar) {
        this.a = dkbVar;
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
        return dgc.h(dgc.t0).p();
    }

    @Override
    public final String D(boolean z) {
        return null;
    }

    @Override
    public final void F(TLRPC.Document document) {
        bkb bkbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(z77.U(document));
        valueOf.setSpan(new gm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (gl.g(valueOf) && (bkbVar = this.a.c) != null) {
            p31.b0(bkbVar.getParentFragment()).i(ue6.M0(2131751141, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final hx5 J(ViewGroup viewGroup) {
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
        if (this.a.F || !dgc.h(dgc.t0).p() || (f = dgc.h(dgc.t0).f()) == null) {
            return null;
        }
        Long i = rgc.i(f);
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
        bkb bkbVar = this.a.c;
        if (bkbVar != null) {
            e parentFragment = bkbVar.getParentFragment();
            if (parentFragment instanceof ov1) {
                return ((ov1) parentFragment).W7();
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
        bkb bkbVar = this.a.c;
        if (bkbVar != null) {
            e parentFragment = bkbVar.getParentFragment();
            if (parentFragment instanceof ov1) {
                ov1 ov1Var = (ov1) parentFragment;
                if (ov1Var.N4()) {
                    if (!dgc.h(dgc.t0).p()) {
                        if (ov1Var.i() != null && rgc.D(ov1Var.i())) {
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
        dkb dkbVar = this.a;
        atb atbVar = dkbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = dgc.h(dgc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        fg7.s1(dkbVar.a).v5(emojiStatus, null);
        pdb pdbVar = new pdb(this, obj, (byte) 8);
        bkb bkbVar = dkbVar.c;
        if (bkbVar == null) {
            parentFragment = null;
        } else {
            parentFragment = bkbVar.getParentFragment();
        }
        if (parentFragment != null) {
            if (document == null) {
                z21 z21Var = new z21(dkbVar.getContext(), atbVar);
                z21Var.b.setText(ue6.M0(2131746001, null));
                z21Var.a.setImageResource(2131232370);
                f31 f31Var = new f31(atbVar, dkbVar.getContext(), true);
                f31Var.b = pdbVar;
                z21Var.setButton(f31Var);
                h31.g(parentFragment, z21Var, 1500).j();
                return;
            }
            p31.b0(parentFragment).r(document, ue6.M0(2131745260, null), ue6.M0(2131743527, null), pdbVar).j();
        }
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final z77 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        dkb dkbVar = this.a;
        bkb bkbVar = dkbVar.c;
        if (bkbVar != null) {
            e parentFragment = bkbVar.getParentFragment();
            if (parentFragment instanceof ov1) {
                ((ov1) parentFragment).yb(document);
                dkbVar.c.setFieldText("");
            }
        }
    }

    @Override
    public final void N() {
    }

    @Override
    public final void P() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void C(TLRPC.Document document) {
    }

    @Override
    public final void K(hca hcaVar) {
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
