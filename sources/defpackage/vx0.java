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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class vx0 implements yv0 {
    public boolean a;
    public final Context b;
    public final nvb c;
    public final ay0 d;

    public vx0(ay0 ay0Var, Context context, nvb nvbVar) {
        this.d = ay0Var;
        this.b = context;
        this.c = nvbVar;
    }

    @Override
    public final at0 A() {
        ay0 ay0Var = this.d;
        if (ay0Var.D0 == null) {
            at0 at0Var = new at0(this.b);
            ay0Var.D0 = at0Var;
            at0Var.k = ay0Var.E.getWebView();
        }
        return ay0Var.D0;
    }

    @Override
    public final void a() {
        ay0 ay0Var = this.d;
        TLRPC.User X1 = qh7.s1(ay0Var.I).X1(Long.valueOf(ay0Var.J));
        e27 e27Var = new e27((byte) 9, false);
        e27Var.b = new tx0(this, (byte) 0);
        z31 V = new h41(ay0Var.r0, ay0Var.G).V(Arrays.asList(X1), ul.U2(fg6.a0(null, null, 2131753073, ijc.r(X1))), null, e27Var);
        V.j = 5000;
        V.k(true);
    }

    @Override
    public final void b() {
        this.d.m(true);
    }

    @Override
    public final void c() {
        ay0 ay0Var = this.d;
        if (ay0Var.F0 != null) {
            cz0 O = LaunchActivity.H1.O();
            if (O != null) {
                O.e(ay0Var.F0);
            }
            ay0Var.F0 = null;
        }
    }

    @Override
    public final void d(TLRPC.Document document) {
        ay0 ay0Var = this.d;
        new h41(ay0Var.r0, ay0Var.G).q(document, fg6.M0(2131753061, null)).k(true);
    }

    @Override
    public final void e(String str) {
        ay0 ay0Var = this.d;
        if (!ay0Var.o() && ay0Var.L == 0 && !this.a) {
            this.a = true;
            TLRPC.TL_messages_sendWebViewData tL_messages_sendWebViewData = new TLRPC.TL_messages_sendWebViewData();
            tL_messages_sendWebViewData.bot = qh7.s1(ay0Var.I).o1(ay0Var.J);
            tL_messages_sendWebViewData.random_id = Utilities.b.nextLong();
            tL_messages_sendWebViewData.button_text = ay0Var.O;
            tL_messages_sendWebViewData.data = str;
            ConnectionsManager.getInstance(ay0Var.I).sendRequest(tL_messages_sendWebViewData, new ux0(this, (byte) 0));
        }
    }

    @Override
    public final void f(ArrayList arrayList) {
        String G;
        int size = arrayList.size();
        ay0 ay0Var = this.d;
        if (size == 1) {
            G = fg6.a0(null, null, 2131752947, qh7.s1(ay0Var.I).A1(((Long) arrayList.get(0)).longValue(), false));
        } else {
            G = fg6.G(arrayList.size(), "BotSharedToMany", new Object[0]);
        }
        new h41(ay0Var.r0, ay0Var.G).Q(2131624029, 36, ul.U2(G)).k(true);
    }

    @Override
    public final String g(boolean z, boolean z2) {
        ay0 ay0Var = this.d;
        boolean z3 = ay0Var.f0;
        if (z3 == z) {
            if (!z3) {
                return null;
            }
            return "ALREADY_FULLSCREEN";
        }
        ay0Var.C(z, true, z2);
        return null;
    }

    @Override
    public final boolean h() {
        ay0 ay0Var = this.d;
        if (!ay0Var.o()) {
            if (yw6.d0(ay0Var.I).l(ay0Var.J) || qh7.s1(ay0Var.I).V3.contains(Long.valueOf(ay0Var.J))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void i(boolean z) {
        int i;
        ay0 ay0Var = this.d;
        ImageView backButton = ay0Var.Y.getBackButton();
        ay0Var.y0 = z;
        if (z) {
            i = 2131231246;
        } else {
            i = 2131231275;
        }
        ul.N3(backButton, i);
        br0 br0Var = ay0Var.o0;
        if (br0Var != null) {
            br0Var.L = z;
            br0Var.invalidate();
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
        ay0 ay0Var = this.d;
        wx0 wx0Var = ay0Var.n0;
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
        int totalHeight = wx0Var.getTotalHeight();
        wx0Var.e.d = obj;
        cq0.b(wx0Var.f[1].l, obj, true);
        wx0Var.invalidate();
        if (totalHeight != wx0Var.getTotalHeight() && wx0Var.r != null) {
            int totalHeight2 = wx0Var.getTotalHeight();
            Runnable runnable = wx0Var.r;
            if (totalHeight < totalHeight2) {
                ul.f3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (ay0Var.f0) {
            ay0Var.I();
            ay0Var.L();
        }
    }

    @Override
    public final void m(int i) {
        this.d.A(i, true);
    }

    @Override
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        ay0 ay0Var = this.d;
        rx0 rx0Var = ay0Var.x;
        zx0 zx0Var = ay0Var.f;
        e lastFragment = ((LaunchActivity) ay0Var.m0).N().getLastFragment();
        p pVar = null;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            ul.v1(zx0Var);
            wd wdVar = new wd(3, null, ay0Var.getContext());
            wdVar.t(150L);
            x4b.v(ay0Var.I, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new ed(wdVar, (byte) 6), new y0(this, str, (byte) 7));
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            qh7.s1(ay0Var.I).k4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, lastFragment);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            rx0Var.d(rx0Var.getTopActionBarOffsetY() + (-rx0Var.getOffsetY()));
            ul.v1(zx0Var);
            y08 y08Var = new y08(this.b);
            y08Var.show();
            pVar.a1 = new we(this, y08Var, str, (byte) 7);
            pVar.Z0 = this.c;
            y08Var.c(pVar);
        }
    }

    @Override
    public final void p(boolean z) {
        this.d.t(z);
    }

    @Override
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        ay0 ay0Var = this.d;
        wx0 wx0Var = ay0Var.n0;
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
        int totalHeight = wx0Var.getTotalHeight();
        wx0Var.e.c = obj;
        aq0[] aq0VarArr = wx0Var.f;
        aq0VarArr[0].l.a();
        if (obj.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) obj.e);
            spannableStringBuilder.setSpan(new um(obj.f, 1.4f, aq0VarArr[0].l.a.getFontMetricsInt()), 0, 1, 33);
            aq0VarArr[0].l.t(spannableStringBuilder, true, true);
        } else {
            aq0VarArr[0].l.t(obj.e, true, true);
        }
        wx0Var.invalidate();
        if (totalHeight != wx0Var.getTotalHeight() && wx0Var.r != null) {
            int totalHeight2 = wx0Var.getTotalHeight();
            Runnable runnable = wx0Var.r;
            if (totalHeight < totalHeight2) {
                ul.f3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (ay0Var.f0) {
            ay0Var.I();
            ay0Var.L();
        }
    }

    @Override
    public final void r(int i) {
        this.d.D(i, true);
    }

    @Override
    public final void s() {
        rx0 rx0Var = this.d.x;
        if (rx0Var.c) {
            return;
        }
        rx0Var.d(rx0Var.getTopActionBarOffsetY() + (-rx0Var.getOffsetY()));
    }

    @Override
    public final void t(boolean z) {
        this.d.d0 = z;
    }

    @Override
    public final void u(int i, int i2, boolean z) {
        ay0 ay0Var = this.d;
        ay0Var.w0 = i;
        ay0Var.y(i2, z, true);
    }

    @Override
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        ay0 ay0Var = this.d;
        if (isEmpty) {
            Activity activity = ay0Var.m0;
            if (activity instanceof LaunchActivity) {
                e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                if (lastFragment instanceof gw1) {
                    ts1 ts1Var = ((gw1) lastFragment).a0;
                    ts1Var.setFieldText("@" + ijc.p(user) + " " + str);
                    ay0Var.m(false);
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
        xl3 xl3Var = new xl3(bundle);
        ul.v1(ay0Var.f);
        y08 y08Var = new y08(this.b);
        xl3Var.E2 = new gu((Object) this, (Object) user, (Object) y08Var, str, (byte) 2);
        y08Var.show();
        y08Var.c(xl3Var);
    }

    @Override
    public final void w(boolean z) {
        ay0 ay0Var = this.d;
        nvb nvbVar = ay0Var.G;
        FrameLayout frameLayout = ay0Var.r0;
        TLRPC.User X1 = qh7.s1(ay0Var.I).X1(Long.valueOf(ay0Var.J));
        if (z) {
            e27 e27Var = new e27((byte) 9, false);
            fg6.M0(2131743482, null);
            e27Var.b = new tx0(this, (byte) 1);
            z31 V = new h41(frameLayout, nvbVar).V(Arrays.asList(X1), ul.U2(fg6.a0(null, null, 2131753031, ijc.r(X1))), null, e27Var);
            V.j = 5000;
            V.k(true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ez6.s(null, null, 2131753033, new Object[]{ijc.r(X1)}, spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) ul.F2(ul.k2(fg6.M0(2131753032, null), new tx0(this, (byte) 2)), true));
        z31 P = new h41(frameLayout, nvbVar).P(2131624012, spannableStringBuilder);
        P.j = 5000;
        P.k(true);
    }

    @Override
    public final void x(int i) {
        r(i);
    }

    @Override
    public final void y(boolean z) {
        rx0 rx0Var = this.d.x;
        if (rx0Var != null) {
            rx0Var.setAllowSwipes(z);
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
