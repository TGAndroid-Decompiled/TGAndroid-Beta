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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
public final class xx0 implements aw0 {
    public boolean a;
    public final Context b;
    public final wue c;
    public final cy0 d;

    public xx0(cy0 cy0Var, Context context, wue wueVar) {
        this.d = cy0Var;
        this.b = context;
        this.c = wueVar;
    }

    @Override
    public final void D(boolean z) {
        this.d.w0 = z;
    }

    @Override
    public final void E(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
        cy0 cy0Var = this.d;
        yx0 yx0Var = cy0Var.q0;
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
        int totalHeight = yx0Var.getTotalHeight();
        yx0Var.e.d = obj;
        nq0.b(yx0Var.f[1].l, obj, true);
        yx0Var.invalidate();
        if (totalHeight != yx0Var.getTotalHeight() && yx0Var.r != null) {
            int totalHeight2 = yx0Var.getTotalHeight();
            Runnable runnable = yx0Var.r;
            if (totalHeight < totalHeight2) {
                pm.i3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (cy0Var.i0) {
            cy0Var.I();
            cy0Var.L();
        }
    }

    @Override
    public final void F(int i) {
        this.d.A(i, true);
    }

    @Override
    public final void K(boolean z) {
        this.d.t(z);
    }

    @Override
    public final void M(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        cy0 cy0Var = this.d;
        yx0 yx0Var = cy0Var.q0;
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
        int totalHeight = yx0Var.getTotalHeight();
        yx0Var.e.c = obj;
        lq0[] lq0VarArr = yx0Var.f;
        lq0VarArr[0].l.a();
        if (obj.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) obj.e);
            spannableStringBuilder.setSpan(new pn(obj.f, 1.4f, lq0VarArr[0].l.a.getFontMetricsInt()), 0, 1, 33);
            lq0VarArr[0].l.t(spannableStringBuilder, true, true);
        } else {
            lq0VarArr[0].l.t(obj.e, true, true);
        }
        yx0Var.invalidate();
        if (totalHeight != yx0Var.getTotalHeight() && yx0Var.r != null) {
            int totalHeight2 = yx0Var.getTotalHeight();
            Runnable runnable = yx0Var.r;
            if (totalHeight < totalHeight2) {
                pm.i3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (cy0Var.i0) {
            cy0Var.I();
            cy0Var.L();
        }
    }

    @Override
    public final void N(int i) {
        this.d.D(i, true);
    }

    @Override
    public final void O() {
        tx0 tx0Var = this.d.x;
        if (tx0Var.c) {
            return;
        }
        tx0Var.d(tx0Var.getTopActionBarOffsetY() + (-tx0Var.getOffsetY()));
    }

    @Override
    public final void P(boolean z) {
        this.d.g0 = z;
    }

    @Override
    public final void Q(int i, int i2, boolean z) {
        cy0 cy0Var = this.d;
        cy0Var.z0 = i;
        cy0Var.y(i2, z, true);
    }

    @Override
    public final void T(boolean z) {
        cy0 cy0Var = this.d;
        wue wueVar = cy0Var.J;
        FrameLayout frameLayout = cy0Var.u0;
        s8d b2 = gg7.w1(cy0Var.L).b2(Long.valueOf(cy0Var.M));
        if (z) {
            e17 e17Var = new e17((byte) 10);
            rf6.M0(2131743298, null);
            e17Var.b = new vx0(this, (byte) 1);
            c41 V = new j41(frameLayout, wueVar).V(Arrays.asList(b2), pm.X2(rf6.a0(null, null, 2131753000, iif.r(b2))), null, e17Var);
            V.j = 5000;
            V.k(true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        zo6.v(null, null, 2131753002, new Object[]{iif.r(b2)}, spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) pm.I2(pm.m2(rf6.M0(2131753001, null), new vx0(this, (byte) 2)), true));
        c41 P = new j41(frameLayout, wueVar).P(2131624012, spannableStringBuilder);
        P.j = 5000;
        P.k(true);
    }

    @Override
    public final void U(int i) {
        N(i);
    }

    @Override
    public final void W(boolean z) {
        tx0 tx0Var = this.d.x;
        if (tx0Var != null) {
            tx0Var.setAllowSwipes(z);
        }
    }

    @Override
    public final void Y() {
        this.d.m(false);
    }

    @Override
    public final ft0 b0() {
        cy0 cy0Var = this.d;
        if (cy0Var.G0 == null) {
            ft0 ft0Var = new ft0(this.b);
            cy0Var.G0 = ft0Var;
            ft0Var.k = cy0Var.H.getWebView();
        }
        return cy0Var.G0;
    }

    @Override
    public final void c() {
        cy0 cy0Var = this.d;
        s8d b2 = gg7.w1(cy0Var.L).b2(Long.valueOf(cy0Var.M));
        e17 e17Var = new e17((byte) 10);
        e17Var.b = new vx0(this, (byte) 0);
        c41 V = new j41(cy0Var.u0, cy0Var.J).V(Arrays.asList(b2), pm.X2(rf6.a0(null, null, 2131753042, iif.r(b2))), null, e17Var);
        V.j = 5000;
        V.k(true);
    }

    @Override
    public final void e() {
        this.d.m(true);
    }

    @Override
    public final void i(g2c g2cVar, String str, TLObject tLObject) {
        cy0 cy0Var = this.d;
        tx0 tx0Var = cy0Var.x;
        by0 by0Var = cy0Var.f;
        e lastFragment = ((LaunchActivity) cy0Var.p0).O().getLastFragment();
        m mVar = null;
        if (tLObject instanceof kqd) {
            pm.x1(by0Var);
            bf bfVar = new bf(3, null, cy0Var.getContext());
            bfVar.r(150L);
            l0b.v(cy0Var.L, false).X(null, g2cVar, (kqd) tLObject, new ee(bfVar, (byte) 4), new x0(this, str, (byte) 9));
            return;
        }
        if (tLObject instanceof hqd) {
            hqd hqdVar = (hqd) tLObject;
            gg7.w1(cy0Var.L).o4(hqdVar.users, false);
            mVar = new m(hqdVar, null, str, lastFragment);
        } else if (tLObject instanceof lqd) {
            mVar = new m((lqd) tLObject);
        }
        if (mVar != null) {
            tx0Var.d(tx0Var.getTopActionBarOffsetY() + (-tx0Var.getOffsetY()));
            pm.x1(by0Var);
            n08 n08Var = new n08(this.b);
            n08Var.show();
            mVar.d1 = new cg(this, n08Var, str, (byte) 7);
            mVar.c1 = this.c;
            n08Var.c(mVar);
        }
    }

    @Override
    public final void k() {
        cy0 cy0Var = this.d;
        if (cy0Var.I0 != null) {
            dz0 P = LaunchActivity.N1.P();
            if (P != null) {
                P.e(cy0Var.I0);
            }
            cy0Var.I0 = null;
        }
    }

    @Override
    public final void l(TLRPC.Document document) {
        cy0 cy0Var = this.d;
        new j41(cy0Var.u0, cy0Var.J).q(document, rf6.M0(2131753030, null)).k(true);
    }

    @Override
    public final void p(String str) {
        cy0 cy0Var = this.d;
        if (!cy0Var.o() && cy0Var.O == 0 && !this.a) {
            this.a = true;
            ?? tLMethod = new TLMethod();
            tLMethod.bot = gg7.w1(cy0Var.L).s1(cy0Var.M);
            tLMethod.random_id = Utilities.b.nextLong();
            tLMethod.button_text = cy0Var.R;
            tLMethod.data = str;
            ConnectionsManager.getInstance(cy0Var.L).sendRequest(tLMethod, new wx0(this, (byte) 0));
        }
    }

    @Override
    public final void q(ArrayList arrayList) {
        String G;
        int size = arrayList.size();
        cy0 cy0Var = this.d;
        if (size == 1) {
            G = rf6.a0(null, null, 2131752916, gg7.w1(cy0Var.L).E1(((Long) arrayList.get(0)).longValue(), false));
        } else {
            G = rf6.G(arrayList.size(), "BotSharedToMany", new Object[0]);
        }
        new j41(cy0Var.u0, cy0Var.J).Q(2131624029, 36, pm.X2(G)).k(true);
    }

    @Override
    public final void r(s8d s8dVar, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        cy0 cy0Var = this.d;
        if (isEmpty) {
            Activity activity = cy0Var.p0;
            if (activity instanceof LaunchActivity) {
                e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                if (lastFragment instanceof wu1) {
                    xr1 xr1Var = ((wu1) lastFragment).e0;
                    xr1Var.setFieldText("@" + iif.p(s8dVar) + " " + str);
                    cy0Var.m(false);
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
        jl3 jl3Var = new jl3(bundle);
        pm.x1(cy0Var.f);
        n08 n08Var = new n08(this.b);
        jl3Var.H2 = new zu((Object) this, (Object) s8dVar, str, (Object) n08Var, (byte) 2);
        n08Var.show();
        n08Var.c(jl3Var);
    }

    @Override
    public final String s(boolean z, boolean z2) {
        cy0 cy0Var = this.d;
        boolean z3 = cy0Var.i0;
        if (z3 == z) {
            if (!z3) {
                return null;
            }
            return "ALREADY_FULLSCREEN";
        }
        cy0Var.C(z, true, z2);
        return null;
    }

    @Override
    public final boolean u() {
        cy0 cy0Var = this.d;
        if (!cy0Var.o()) {
            if (cw6.e0(cy0Var.L).m(cy0Var.M) || gg7.w1(cy0Var.L).Y3.contains(Long.valueOf(cy0Var.M))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void v(boolean z) {
        int i;
        cy0 cy0Var = this.d;
        ImageView backButton = cy0Var.b0.getBackButton();
        cy0Var.B0 = z;
        if (z) {
            i = 2131231249;
        } else {
            i = 2131231278;
        }
        pm.Q3(backButton, i);
        mr0 mr0Var = cy0Var.r0;
        if (mr0Var != null) {
            mr0Var.O = z;
            mr0Var.invalidate();
        }
    }

    @Override
    public final void z() {
        Y();
    }

    @Override
    public final void J(int i, boolean z) {
    }
}
