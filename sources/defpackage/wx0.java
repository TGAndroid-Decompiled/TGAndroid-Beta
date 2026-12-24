package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_sendWebViewData;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class wx0 implements yv0 {
    public boolean a;
    public final Context b;
    public final k0c c;
    public final by0 d;

    public wx0(by0 by0Var, Context context, k0c k0cVar) {
        this.d = by0Var;
        this.b = context;
        this.c = k0cVar;
    }

    @Override
    public final bt0 A() {
        by0 by0Var = this.d;
        if (by0Var.D0 == null) {
            bt0 bt0Var = new bt0(this.b);
            by0Var.D0 = bt0Var;
            bt0Var.k = by0Var.E.getWebView();
        }
        return by0Var.D0;
    }

    @Override
    public final void a() {
        by0 by0Var = this.d;
        TLRPC.User Z1 = pk7.u1(by0Var.I).Z1(Long.valueOf(by0Var.J));
        vj2 vj2Var = new vj2((byte) 11, false);
        vj2Var.b = new ux0(this, (byte) 0);
        b41 V = new j41(by0Var.r0, by0Var.G).V(Arrays.asList(Z1), bm.W2(wi6.a0(null, null, 2131753074, moc.r(Z1))), null, vj2Var);
        V.j = 5000;
        V.k(true);
    }

    @Override
    public final void b() {
        this.d.m(true);
    }

    @Override
    public final void c() {
        by0 by0Var = this.d;
        if (by0Var.F0 != null) {
            dz0 P = LaunchActivity.L1.P();
            if (P != null) {
                P.e(by0Var.F0);
            }
            by0Var.F0 = null;
        }
    }

    @Override
    public final void d(TLRPC.Document document) {
        by0 by0Var = this.d;
        new j41(by0Var.r0, by0Var.G).q(document, wi6.M0(2131753062, null)).k(true);
    }

    @Override
    public final void e(String str) {
        by0 by0Var = this.d;
        if (!by0Var.o() && by0Var.L == 0 && !this.a) {
            this.a = true;
            TLMethod_messages_sendWebViewData tLMethod_messages_sendWebViewData = new TLMethod_messages_sendWebViewData();
            tLMethod_messages_sendWebViewData.bot = pk7.u1(by0Var.I).q1(by0Var.J);
            tLMethod_messages_sendWebViewData.random_id = Utilities.b.nextLong();
            tLMethod_messages_sendWebViewData.button_text = by0Var.O;
            tLMethod_messages_sendWebViewData.data = str;
            ConnectionsManager.getInstance(by0Var.I).sendRequest(tLMethod_messages_sendWebViewData, new vx0(this, (byte) 0));
        }
    }

    @Override
    public final void f(ArrayList arrayList) {
        String G;
        int size = arrayList.size();
        by0 by0Var = this.d;
        if (size == 1) {
            G = wi6.a0(null, null, 2131752948, pk7.u1(by0Var.I).C1(((Long) arrayList.get(0)).longValue(), false));
        } else {
            G = wi6.G(arrayList.size(), "BotSharedToMany", new Object[0]);
        }
        new j41(by0Var.r0, by0Var.G).Q(2131624029, 36, bm.W2(G)).k(true);
    }

    @Override
    public final String g(boolean z, boolean z2) {
        by0 by0Var = this.d;
        boolean z3 = by0Var.f0;
        if (z3 == z) {
            if (!z3) {
                return null;
            }
            return "ALREADY_FULLSCREEN";
        }
        by0Var.C(z, true, z2);
        return null;
    }

    @Override
    public final boolean h() {
        by0 by0Var = this.d;
        if (!by0Var.o()) {
            if (uz6.e0(by0Var.I).m(by0Var.J) || pk7.u1(by0Var.I).V3.contains(Long.valueOf(by0Var.J))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void i(boolean z) {
        int i;
        by0 by0Var = this.d;
        ImageView backButton = by0Var.Y.getBackButton();
        by0Var.y0 = z;
        if (z) {
            i = 2131231248;
        } else {
            i = 2131231277;
        }
        bm.P3(backButton, i);
        fr0 fr0Var = by0Var.o0;
        if (fr0Var != null) {
            fr0Var.L = z;
            fr0Var.invalidate();
        }
    }

    @Override
    public final void j() {
        z();
    }

    @Override
    public final void k(boolean z) {
        this.d.t0 = z;
    }

    @Override
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
        by0 by0Var = this.d;
        xx0 xx0Var = by0Var.n0;
        ?? obj = new Object();
        obj.a = z;
        obj.b = z2;
        obj.c = z3;
        obj.d = z4;
        obj.e = str;
        obj.f = j;
        obj.g = i;
        obj.h = i2;
        obj.i = str2;
        int totalHeight = xx0Var.getTotalHeight();
        xx0Var.e.d = obj;
        gq0.b(xx0Var.f[1].l, obj, true);
        xx0Var.invalidate();
        if (totalHeight != xx0Var.getTotalHeight() && xx0Var.r != null) {
            int totalHeight2 = xx0Var.getTotalHeight();
            Runnable runnable = xx0Var.r;
            if (totalHeight < totalHeight2) {
                bm.h3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (by0Var.f0) {
            by0Var.I();
            by0Var.L();
        }
    }

    @Override
    public final void m(int i) {
        this.d.A(i, true);
    }

    @Override
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        by0 by0Var = this.d;
        sx0 sx0Var = by0Var.x;
        ay0 ay0Var = by0Var.f;
        e lastFragment = ((LaunchActivity) by0Var.m0).O().getLastFragment();
        p pVar = null;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            bm.x1(ay0Var);
            de deVar = new de(3, null, by0Var.getContext());
            deVar.r(150L);
            a9b.v(by0Var.I, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new fd(deVar, (byte) 4), new y0(this, str, (byte) 8));
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            pk7.u1(by0Var.I).m4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, lastFragment);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            sx0Var.d(sx0Var.getTopActionBarOffsetY() + (-sx0Var.getOffsetY()));
            bm.x1(ay0Var);
            o48 o48Var = new o48(this.b);
            o48Var.show();
            pVar.a1 = new cf(this, o48Var, str, (byte) 7);
            pVar.Z0 = this.c;
            o48Var.c(pVar);
        }
    }

    @Override
    public final void p(boolean z) {
        this.d.t(z);
    }

    @Override
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        by0 by0Var = this.d;
        xx0 xx0Var = by0Var.n0;
        ?? obj = new Object();
        obj.a = z;
        obj.b = z2;
        obj.c = z3;
        obj.d = z4;
        obj.e = str;
        obj.f = j;
        obj.g = i;
        obj.h = i2;
        obj.i = null;
        int totalHeight = xx0Var.getTotalHeight();
        xx0Var.e.c = obj;
        eq0[] eq0VarArr = xx0Var.f;
        eq0VarArr[0].l.a();
        if (obj.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) obj.e);
            spannableStringBuilder.setSpan(new bn(obj.f, 1.4f, eq0VarArr[0].l.a.getFontMetricsInt()), 0, 1, 33);
            eq0VarArr[0].l.t(spannableStringBuilder, true, true);
        } else {
            eq0VarArr[0].l.t(obj.e, true, true);
        }
        xx0Var.invalidate();
        if (totalHeight != xx0Var.getTotalHeight() && xx0Var.r != null) {
            int totalHeight2 = xx0Var.getTotalHeight();
            Runnable runnable = xx0Var.r;
            if (totalHeight < totalHeight2) {
                bm.h3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (by0Var.f0) {
            by0Var.I();
            by0Var.L();
        }
    }

    @Override
    public final void r(int i) {
        this.d.D(i, true);
    }

    @Override
    public final void s() {
        sx0 sx0Var = this.d.x;
        if (sx0Var.c) {
            return;
        }
        sx0Var.d(sx0Var.getTopActionBarOffsetY() + (-sx0Var.getOffsetY()));
    }

    @Override
    public final void t(boolean z) {
        this.d.d0 = z;
    }

    @Override
    public final void u(int i, int i2, boolean z) {
        by0 by0Var = this.d;
        by0Var.w0 = i;
        by0Var.y(i2, z, true);
    }

    @Override
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        by0 by0Var = this.d;
        if (isEmpty) {
            Activity activity = by0Var.m0;
            if (activity instanceof LaunchActivity) {
                e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                if (lastFragment instanceof zv1) {
                    ps1 ps1Var = ((zv1) lastFragment).b0;
                    ps1Var.setFieldText("@" + moc.p(user) + " " + str);
                    by0Var.m(false);
                    return;
                }
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("dialogsType", 14);
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("allowGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowMegagroups", arrayList.contains("groups"));
        bundle.putBoolean("allowLegacyGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowUsers", arrayList.contains("users"));
        bundle.putBoolean("allowChannels", arrayList.contains("channels"));
        bundle.putBoolean("allowBots", arrayList.contains("bots"));
        om3 om3Var = new om3(bundle);
        bm.x1(by0Var.f);
        o48 o48Var = new o48(this.b);
        om3Var.E2 = new mu((Object) this, (Object) user, (Object) o48Var, str, (byte) 2);
        o48Var.show();
        o48Var.c(om3Var);
    }

    @Override
    public final void w(boolean z) {
        by0 by0Var = this.d;
        k0c k0cVar = by0Var.G;
        FrameLayout frameLayout = by0Var.r0;
        TLRPC.User Z1 = pk7.u1(by0Var.I).Z1(Long.valueOf(by0Var.J));
        if (z) {
            vj2 vj2Var = new vj2((byte) 11, false);
            wi6.M0(2131743362, null);
            vj2Var.b = new ux0(this, (byte) 1);
            b41 V = new j41(frameLayout, k0cVar).V(Arrays.asList(Z1), bm.W2(wi6.a0(null, null, 2131753032, moc.r(Z1))), null, vj2Var);
            V.j = 5000;
            V.k(true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        j47.s(null, null, 2131753034, new Object[]{moc.r(Z1)}, spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) bm.H2(bm.m2(wi6.M0(2131753033, null), new ux0(this, (byte) 2)), true));
        b41 P = new j41(frameLayout, k0cVar).P(2131624012, spannableStringBuilder);
        P.j = 5000;
        P.k(true);
    }

    @Override
    public final void x(int i) {
        r(i);
    }

    @Override
    public final void y(boolean z) {
        sx0 sx0Var = this.d.x;
        if (sx0Var != null) {
            sx0Var.setAllowSwipes(z);
        }
    }

    @Override
    public final void z() {
        this.d.m(false);
    }

    @Override
    public final void o(int i, boolean z) {
    }
}
