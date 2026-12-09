package defpackage;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.RippleDrawable;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class w24 implements wy2 {
    public final a54 a;

    public w24(a54 a54Var) {
        this.a = a54Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public final boolean B(TLRPC.Document document) {
        return true;
    }

    @Override
    public final void D(TLRPC.Document document) {
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = dy6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new tf(this, (byte) 23));
    }

    @Override
    public final String E(boolean z) {
        a54 a54Var = this.a;
        if (z) {
            mf9 adapter = a54Var.i0.getAdapter();
            f44 f44Var = a54Var.k0;
            if (adapter == f44Var) {
                return f44Var.x;
            }
            return null;
        }
        mf9 adapter2 = a54Var.Q.getAdapter();
        a44 a44Var = a54Var.T;
        if (adapter2 == a44Var) {
            return a44Var.w;
        }
        return null;
    }

    @Override
    public final void G(TLRPC.Document document) {
        m41 m41Var;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(pa7.U(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (bm.g(valueOf)) {
            a54 a54Var = this.a;
            e eVar = a54Var.Z1;
            if (eVar != null) {
                m41Var = m41.b0(eVar);
            } else {
                m41Var = new m41(a54Var.r, a54Var.a2);
            }
            m41Var.i(kh6.M0(2131751142, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final wz5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void K(Object obj, Object obj2) {
        a54 a54Var = this.a;
        e24 e24Var = a54Var.i0;
        if (e24Var.getAdapter() != a54Var.o0 && e24Var.getAdapter() != a54Var.k0) {
            return;
        }
        a54Var.u1.e(obj, obj2);
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final void O() {
        this.a.X();
    }

    @Override
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet == null) {
            return;
        }
        this.a.u1.d(null, inputStickerSet, false);
    }

    @Override
    public final boolean R(TLRPC.Document document) {
        if (document != null) {
            ArrayList arrayList = dy3.i;
            if (arrayList.contains("animated_" + document.id)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        boolean z;
        if (!njc.h(njc.t0).p() || (f = njc.h(njc.t0).f()) == null) {
            return null;
        }
        Long i = bkc.i(f);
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
        return this.a.u1.a();
    }

    @Override
    public final boolean b() {
        return this.a.u1.b();
    }

    @Override
    public final boolean c() {
        return this.a.u1.c();
    }

    @Override
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override
    public final boolean e(TLRPC.Document document) {
        return this.a.u1.k();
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
        a54 a54Var = this.a;
        if (a54Var.Z1 == null && a54Var.v0) {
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
        e eVar = this.a.Z1;
        if (i == 2) {
            if ((eVar instanceof kw1) && ((kw1) eVar).N4()) {
                if (!njc.h(njc.t0).p()) {
                    if (((kw1) eVar).i() == null || !bkc.D(((kw1) eVar).i())) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.u1.x(null, document, str, obj, null, z, i);
    }

    @Override
    public final void m(TLRPC.Document document) {
        TLRPC.InputStickerSet inputStickerSet;
        int i = 0;
        while (true) {
            if (i < document.attributes.size()) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) && (inputStickerSet = documentAttribute.stickerset) != null) {
                    break;
                }
                i++;
            } else {
                inputStickerSet = null;
                break;
            }
        }
        a54 a54Var = this.a;
        fdb.B0(a54Var.Z1, dy6.d0(a54Var.d1).n0(inputStickerSet, true), document);
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void o(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = dy3.h;
            hashMap.remove(str);
            ArrayList arrayList = dy3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                dy3.a(dy3.o[0]);
            }
            k34 k34Var = this.a.S;
            if (k34Var != null) {
                k34Var.F(false);
            }
        }
    }

    @Override
    public final void q() {
        n34 n34Var = this.a.Q;
        if (n34Var != null && n34Var.n3 != null) {
            while (n34Var.n3.size() > 0) {
                m34 m34Var = (m34) n34Var.n3.valueAt(0);
                n34Var.n3.removeAt(0);
                if (m34Var != null) {
                    if (m34Var.d.getBackground() instanceof RippleDrawable) {
                        m34Var.d.getBackground().setState(new int[0]);
                    }
                    m34Var.d.setPressed(false);
                }
            }
        }
    }

    @Override
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        m41 m41Var;
        a54 a54Var = this.a;
        FrameLayout frameLayout = a54Var.r;
        e eVar = a54Var.Z1;
        iwb iwbVar = a54Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = njc.h(njc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        xi7.s1(a54Var.d1).w5(emojiStatus, null);
        i04 i04Var = new i04(this, obj, (byte) 1);
        if (document == null) {
            w31 w31Var = new w31(a54Var.getContext(), iwbVar);
            w31Var.b.setText(kh6.M0(2131745953, null));
            ImageView imageView = w31Var.a;
            imageView.setImageResource(2131232372);
            imageView.setScaleX(0.8f);
            imageView.setScaleY(0.8f);
            lxb.s(imageView, nwb.z9, iwbVar, PorterDuff.Mode.MULTIPLY);
            c41 c41Var = new c41(iwbVar, a54Var.getContext(), true);
            c41Var.b = i04Var;
            w31Var.setButton(c41Var);
            if (eVar != null) {
                e41.g(eVar, w31Var, 1500).j();
                return;
            } else {
                e41.f(frameLayout, w31Var, 1500).j();
                return;
            }
        }
        if (eVar != null) {
            m41Var = m41.b0(eVar);
        } else {
            m41Var = new m41(frameLayout, iwbVar);
        }
        m41Var.r(document, kh6.M0(2131745209, null), kh6.M0(2131743473, null), i04Var).j();
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
        a54 a54Var = this.a;
        e24 e24Var = a54Var.i0;
        if (e24Var.getAdapter() == a54Var.o0) {
            a54Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (e24Var.getAdapter() == a54Var.k0) {
            a54Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override
    public final pa7 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        e eVar = this.a.Z1;
        if (eVar instanceof kw1) {
            ((kw1) eVar).yb(document);
        }
    }

    @Override
    public final void J(jfa jfaVar) {
    }

    @Override
    public final void N() {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void l(String str) {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void v(String str) {
    }

    @Override
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void w(CharSequence charSequence, String str, xx1 xx1Var) {
    }
}
