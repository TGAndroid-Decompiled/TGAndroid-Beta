package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xhb implements xw2 {
    public final bib a;

    public xhb(bib bibVar) {
        this.a = bibVar;
    }

    @Override
    public final void C0(TLRPC.Document document) {
        bib bibVar = this.a;
        zhb zhbVar = bibVar.c;
        if (zhbVar != null) {
            e parentFragment = zhbVar.getParentFragment();
            if (parentFragment instanceof wu1) {
                ((wu1) parentFragment).Jb(document);
                bibVar.c.setFieldText("");
            }
        }
    }

    @Override
    public final boolean D0() {
        return false;
    }

    @Override
    public final boolean H0(TLRPC.Document document) {
        if (this.a.H) {
            return false;
        }
        return zhf.h(zhf.w0).p();
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final String V0(boolean z) {
        return null;
    }

    @Override
    public final boolean V1(TLRPC.Document document) {
        return false;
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
    public final void b1(TLRPC.Document document) {
        zhb zhbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(z77.V(document));
        valueOf.setSpan(new pn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (pm.g(valueOf) && (zhbVar = this.a.c) != null) {
            j41.b0(zhbVar.getParentFragment()).i(rf6.M0(2131751107, null)).j();
        }
    }

    @Override
    public final Boolean b2(TLRPC.Document document) {
        s8d f;
        boolean z;
        if (this.a.I || !zhf.h(zhf.w0).p() || (f = zhf.h(zhf.w0).f()) == null) {
            return null;
        }
        Long i = iif.i(f);
        if (document != null && (i == null || i.longValue() != document.id)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final boolean c1() {
        return false;
    }

    @Override
    public final boolean e() {
        zhb zhbVar = this.a.c;
        if (zhbVar != null) {
            e parentFragment = zhbVar.getParentFragment();
            if (parentFragment instanceof wu1) {
                return ((wu1) parentFragment).f8();
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean e2() {
        return true;
    }

    @Override
    public final hgc f() {
        return null;
    }

    @Override
    public final wx5 f1(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void g0(TLRPC.Document document) {
        rwb rwbVar;
        Object obj;
        e parentFragment;
        bib bibVar = this.a;
        wue wueVar = bibVar.b;
        if (document == null) {
            rwbVar = new TLObject();
        } else {
            ?? tLObject = new TLObject();
            tLObject.document_id = document.id;
            rwbVar = tLObject;
        }
        s8d f = zhf.h(zhf.w0).f();
        if (f == null) {
            obj = new TLObject();
        } else {
            obj = f.emoji_status;
        }
        gg7.w1(bibVar.a).A5(rwbVar, null);
        q8b q8bVar = new q8b(this, obj, (byte) 25);
        zhb zhbVar = bibVar.c;
        if (zhbVar == null) {
            parentFragment = null;
        } else {
            parentFragment = zhbVar.getParentFragment();
        }
        if (parentFragment != null) {
            if (document == null) {
                u31 u31Var = new u31(bibVar.getContext(), wueVar);
                u31Var.b.setText(rf6.M0(2131745818, null));
                u31Var.a.setImageResource(2131232377);
                a41 a41Var = new a41(wueVar, bibVar.getContext(), true);
                a41Var.b = q8bVar;
                u31Var.setButton(a41Var);
                c41.g(parentFragment, u31Var, 1500).j();
                return;
            }
            j41.b0(parentFragment).r(document, rf6.M0(2131745068, null), rf6.M0(2131743298, null), q8bVar).j();
        }
    }

    @Override
    public final boolean h0() {
        return true;
    }

    @Override
    public final boolean j(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final toc n() {
        return null;
    }

    @Override
    public final boolean p() {
        return true;
    }

    @Override
    public final boolean p1() {
        return false;
    }

    @Override
    public final boolean r() {
        return false;
    }

    @Override
    public final boolean v(int i) {
        zhb zhbVar = this.a.c;
        if (zhbVar != null) {
            e parentFragment = zhbVar.getParentFragment();
            if (parentFragment instanceof wu1) {
                wu1 wu1Var = (wu1) parentFragment;
                if (wu1Var.U4()) {
                    if (!zhf.h(zhf.w0).p()) {
                        if (wu1Var.h() != null && iif.D(wu1Var.h())) {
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
    public final z77 y0() {
        return null;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void O1() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void E(String str) {
    }

    @Override
    public final void F(TLRPC.Document document) {
    }

    @Override
    public final void L(TLRPC.Document document) {
    }

    @Override
    public final void T0(TLRPC.Document document) {
    }

    @Override
    public final void W1(String str) {
    }

    @Override
    public final void k1(bba bbaVar) {
    }

    @Override
    public final void t0(String str) {
    }

    @Override
    public final void J0(rzc rzcVar, String str) {
    }

    @Override
    public final void o1(Object obj, Object obj2) {
    }

    @Override
    public final void z(q6c q6cVar, boolean z) {
    }

    @Override
    public final void B1(CharSequence charSequence, String str, mw1 mw1Var) {
    }

    @Override
    public final void o0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void y(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
