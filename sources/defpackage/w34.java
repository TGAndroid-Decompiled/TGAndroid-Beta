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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class w34 implements my2 {
    public final u54 a;

    public w34(u54 u54Var) {
        this.a = u54Var;
    }

    @Override
    public final boolean A0() {
        return false;
    }

    @Override
    public final void C(TLRPC.Document document) {
        oac oacVar;
        int i = 0;
        while (true) {
            if (i < document.attributes.size()) {
                u0c u0cVar = document.attributes.get(i);
                if ((u0cVar instanceof a1c) && (oacVar = u0cVar.stickerset) != null) {
                    break;
                }
                i++;
            } else {
                oacVar = null;
                break;
            }
        }
        u54 u54Var = this.a;
        meb.C0(u54Var.c2, zz6.e0(u54Var.g1).o0(oacVar, true), document);
    }

    @Override
    public final boolean C1() {
        return false;
    }

    @Override
    public final void E0(TLRPC.Document document) {
        e eVar = this.a.c2;
        if (eVar instanceof yv1) {
            ((yv1) eVar).Jb(document);
        }
    }

    @Override
    public final boolean F0() {
        return true;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void I(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = oz3.h;
            hashMap.remove(str);
            ArrayList arrayList = oz3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                oz3.a(oz3.o[0]);
            }
            g44 g44Var = this.a.V;
            if (g44Var != null) {
                g44Var.F(false);
            }
        }
    }

    @Override
    public final boolean J0(TLRPC.Document document) {
        return true;
    }

    @Override
    public final void U() {
        i44 i44Var = this.a.T;
        if (i44Var != null && i44Var.j3 != null) {
            while (i44Var.j3.size() > 0) {
                h44 h44Var = (h44) i44Var.j3.valueAt(0);
                i44Var.j3.removeAt(0);
                if (h44Var != null) {
                    if (h44Var.d.getBackground() instanceof RippleDrawable) {
                        h44Var.d.getBackground().setState(new int[0]);
                    }
                    h44Var.d.setPressed(false);
                }
            }
        }
    }

    @Override
    public final void U1() {
        this.a.X();
    }

    @Override
    public final void X0(TLRPC.Document document) {
        ?? tLMethod = new TLMethod();
        tLMethod.sticker = zz6.d0(document, "").document;
        ConnectionsManager.getInstance(this.a.g1).sendRequest(tLMethod, new fg(this, (byte) 23));
    }

    @Override
    public final String Z0(boolean z) {
        u54 u54Var = this.a;
        if (z) {
            gh9 adapter = u54Var.l0.getAdapter();
            a54 a54Var = u54Var.n0;
            if (adapter == a54Var) {
                return a54Var.x;
            }
            return null;
        }
        gh9 adapter2 = u54Var.T.getAdapter();
        v44 v44Var = u54Var.W;
        if (adapter2 == v44Var) {
            return v44Var.w;
        }
        return null;
    }

    @Override
    public final long a() {
        return this.a.x1.a();
    }

    @Override
    public final boolean a2(TLRPC.Document document) {
        if (document != null) {
            ArrayList arrayList = oz3.i;
            if (arrayList.contains("animated_" + document.id)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean b() {
        return this.a.x1.b();
    }

    @Override
    public final boolean e() {
        return this.a.x1.e();
    }

    @Override
    public final void f0(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        v41 v41Var;
        u54 u54Var = this.a;
        FrameLayout frameLayout = u54Var.r;
        e eVar = u54Var.c2;
        ule uleVar = u54Var.d2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        k2d f = t9f.h(t9f.w0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        mk7.w1(u54Var.g1).A5(emojiStatus, null);
        c04 c04Var = new c04(this, obj, (byte) 2);
        if (document == null) {
            g41 g41Var = new g41(u54Var.getContext(), uleVar);
            g41Var.b.setText(fj6.M0(2131745818, null));
            ImageView imageView = g41Var.a;
            imageView.setImageResource(2131232377);
            imageView.setScaleX(0.8f);
            imageView.setScaleY(0.8f);
            ane.s(imageView, yle.t9, uleVar, PorterDuff.Mode.MULTIPLY);
            m41 m41Var = new m41(uleVar, u54Var.getContext(), true);
            m41Var.b = c04Var;
            g41Var.setButton(m41Var);
            if (eVar != null) {
                o41.g(eVar, g41Var, 1500).j();
                return;
            } else {
                o41.f(frameLayout, g41Var, 1500).j();
                return;
            }
        }
        if (eVar != null) {
            v41Var = v41.b0(eVar);
        } else {
            v41Var = new v41(frameLayout, uleVar);
        }
        v41Var.r(document, fj6.M0(2131745068, null), fj6.M0(2131743300, null), c04Var).j();
    }

    @Override
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override
    public final void h1(TLRPC.Document document) {
        v41 v41Var;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(dc7.V(document));
        valueOf.setSpan(new nn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (nm.g(valueOf)) {
            u54 u54Var = this.a;
            e eVar = u54Var.c2;
            if (eVar != null) {
                v41Var = v41.b0(eVar);
            } else {
                v41Var = new v41(u54Var.r, u54Var.d2);
            }
            v41Var.i(fj6.M0(2131751107, null)).j();
        }
    }

    @Override
    public final boolean i(TLRPC.Document document) {
        return this.a.x1.i();
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final Boolean j2(TLRPC.Document document) {
        k2d f;
        boolean z;
        if (!t9f.h(t9f.w0).p() || (f = t9f.h(t9f.w0).f()) == null) {
            return null;
        }
        Long h = faf.h(f);
        if (document != null && (h == null || h.longValue() != document.id)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final h16 l1(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean m0() {
        return true;
    }

    @Override
    public final boolean m2() {
        return true;
    }

    @Override
    public final TLRPC.PollAnswer o() {
        return null;
    }

    @Override
    public final void p0(Object obj, Object obj2, boolean z, int i, int i2) {
        u54 u54Var = this.a;
        k34 k34Var = u54Var.l0;
        if (k34Var.getAdapter() == u54Var.r0) {
            u54Var.x1.t(null, obj, null, obj2, z, i, i2);
        } else if (k34Var.getAdapter() == u54Var.n0) {
            u54Var.x1.t(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override
    public final boolean q() {
        u54 u54Var = this.a;
        if (u54Var.c2 == null && u54Var.y0) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean v(int i) {
        e eVar = this.a.c2;
        if (i == 2) {
            if ((eVar instanceof yv1) && ((yv1) eVar).U4()) {
                if (!t9f.h(t9f.w0).p()) {
                    if (((yv1) eVar).i() == null || !faf.D(((yv1) eVar).i())) {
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
    public final void w1(Object obj, Object obj2) {
        u54 u54Var = this.a;
        k34 k34Var = u54Var.l0;
        if (k34Var.getAdapter() != u54Var.r0 && k34Var.getAdapter() != u54Var.n0) {
            return;
        }
        u54Var.x1.c(obj, obj2);
    }

    @Override
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.x1.w(null, document, str, obj, null, z, i);
    }

    @Override
    public final void y(oac oacVar, boolean z) {
        if (oacVar == null) {
            return;
        }
        this.a.x1.l(null, oacVar, false);
    }

    @Override
    public final dc7 z0() {
        return null;
    }

    @Override
    public final void I1() {
    }

    @Override
    public final void M() {
    }

    @Override
    public final void B(String str) {
    }

    @Override
    public final void c2(String str) {
    }

    @Override
    public final void q1(hha hhaVar) {
    }

    @Override
    public final void t0(String str) {
    }

    @Override
    public final void i0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void H1(CharSequence charSequence, String str, ox1 ox1Var) {
    }
}
