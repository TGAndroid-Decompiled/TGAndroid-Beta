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
public final class w04 implements ax2 {
    public final a34 a;

    public w04(a34 a34Var) {
        this.a = a34Var;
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
        tL_stickers_removeStickerFromSet.sticker = qu6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new ye(this, (byte) 23));
    }

    @Override
    public final String E(boolean z) {
        a34 a34Var = this.a;
        if (z) {
            xa9 adapter = a34Var.i0.getAdapter();
            f24 f24Var = a34Var.k0;
            if (adapter == f24Var) {
                return f24Var.x;
            }
            return null;
        }
        xa9 adapter2 = a34Var.Q.getAdapter();
        a24 a24Var = a34Var.T;
        if (adapter2 == a24Var) {
            return a24Var.w;
        }
        return null;
    }

    @Override
    public final void G(TLRPC.Document document) {
        e31 e31Var;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a77.U(document));
        valueOf.setSpan(new hm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (hl.g(valueOf)) {
            a34 a34Var = this.a;
            e eVar = a34Var.Z1;
            if (eVar != null) {
                e31Var = e31.b0(eVar);
            } else {
                e31Var = new e31(a34Var.r, a34Var.a2);
            }
            e31Var.i(xd6.M0(2131751141, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final jw5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void L(Object obj, Object obj2) {
        a34 a34Var = this.a;
        d04 d04Var = a34Var.i0;
        if (d04Var.getAdapter() != a34Var.o0 && d04Var.getAdapter() != a34Var.k0) {
            return;
        }
        a34Var.u1.e(obj, obj2);
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final void O() {
        this.a.W();
    }

    @Override
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet == null) {
            return;
        }
        this.a.u1.d(null, inputStickerSet, false);
    }

    @Override
    public final boolean Q(TLRPC.Document document) {
        if (document != null) {
            ArrayList arrayList = bw3.i;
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
        if (!wec.h(wec.t0).p() || (f = wec.h(wec.t0).f()) == null) {
            return null;
        }
        Long i = jfc.i(f);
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
        a34 a34Var = this.a;
        if (a34Var.Z1 == null && a34Var.v0) {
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
            if ((eVar instanceof cv1) && ((cv1) eVar).M4()) {
                if (!wec.h(wec.t0).p()) {
                    if (((cv1) eVar).i() == null || !jfc.D(((cv1) eVar).i())) {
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
        a34 a34Var = this.a;
        p8b.H0(a34Var.Z1, qu6.d0(a34Var.d1).n0(inputStickerSet, true), document);
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void o(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = bw3.h;
            hashMap.remove(str);
            ArrayList arrayList = bw3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                bw3.a(bw3.o[0]);
            }
            k14 k14Var = this.a.S;
            if (k14Var != null) {
                k14Var.F(false);
            }
        }
    }

    @Override
    public final void q() {
        n14 n14Var = this.a.Q;
        if (n14Var != null && n14Var.m3 != null) {
            while (n14Var.m3.size() > 0) {
                m14 m14Var = (m14) n14Var.m3.valueAt(0);
                n14Var.m3.removeAt(0);
                if (m14Var != null) {
                    if (m14Var.d.getBackground() instanceof RippleDrawable) {
                        m14Var.d.getBackground().setState(new int[0]);
                    }
                    m14Var.d.setPressed(false);
                }
            }
        }
    }

    @Override
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        e31 e31Var;
        a34 a34Var = this.a;
        FrameLayout frameLayout = a34Var.r;
        e eVar = a34Var.Z1;
        trb trbVar = a34Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = wec.h(wec.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        ef7.s1(a34Var.d1).v5(emojiStatus, null);
        hy3 hy3Var = new hy3(this, obj, (byte) 1);
        if (document == null) {
            o21 o21Var = new o21(a34Var.getContext(), trbVar);
            o21Var.b.setText(xd6.M0(2131746006, null));
            ImageView imageView = o21Var.a;
            imageView.setImageResource(2131232370);
            imageView.setScaleX(0.8f);
            imageView.setScaleY(0.8f);
            vsb.s(imageView, xrb.z9, trbVar, PorterDuff.Mode.MULTIPLY);
            u21 u21Var = new u21(trbVar, a34Var.getContext(), true);
            u21Var.b = hy3Var;
            o21Var.setButton(u21Var);
            if (eVar != null) {
                w21.g(eVar, o21Var, 1500).j();
                return;
            } else {
                w21.f(frameLayout, o21Var, 1500).j();
                return;
            }
        }
        if (eVar != null) {
            e31Var = e31.b0(eVar);
        } else {
            e31Var = new e31(frameLayout, trbVar);
        }
        e31Var.r(document, xd6.M0(2131745265, null), xd6.M0(2131743532, null), hy3Var).j();
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
        a34 a34Var = this.a;
        d04 d04Var = a34Var.i0;
        if (d04Var.getAdapter() == a34Var.o0) {
            a34Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (d04Var.getAdapter() == a34Var.k0) {
            a34Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override
    public final a77 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        e eVar = this.a.Z1;
        if (eVar instanceof cv1) {
            ((cv1) eVar).xb(document);
        }
    }

    @Override
    public final void K(dba dbaVar) {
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
    public final void w(String str) {
    }

    @Override
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void F(CharSequence charSequence, String str, ux1 ux1Var) {
    }
}
