package defpackage;

import android.content.res.Configuration;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Timer;
import org.telegram.messenger.CallReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ys6 extends r4b implements r18 {
    public final FrameLayout H;
    public final TextView I;
    public final LinearLayout J;
    public final ei9 K;
    public Bundle L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final ImageView P;
    public final ImageView Q;
    public int R;
    public int S;
    public final bi9 T;
    public final bi9 U;
    public final bi9 V;
    public boolean W;
    public final bi9 a;
    public Timer a0;
    public String b;
    public Timer b0;
    public String c;
    public int c0;
    public String d;
    public final Object d0;
    public String e;
    public int e0;
    public final on2 f;
    public int f0;
    public double g0;
    public final vq6 h;
    public double h0;
    public boolean i0;
    public boolean j0;
    public String k0;
    public final byte l0;
    public int m0;
    public final TextView n;
    public int n0;
    public boolean o0;
    public String p0;
    public String q0;
    public final TextView r;
    public String r0;
    public final ei9 s;
    public int s0;
    public String t0;
    public Bundle u0;
    public TLRPC.TL_auth_sentCode v0;
    public final ws6 w;
    public boolean w0;
    public final er6 x;
    public final js6 x0;
    public final ws6 y;
    public final ut6 y0;

    public ys6(defpackage.ut6 r32, android.content.Context r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ys6.<init>(ut6, android.content.Context, int):void");
    }

    public static void p(bi9 bi9Var) {
        if (bi9Var != null) {
            bi9Var.M(j6c.v0(null, j6c.J9, false), "Bubble");
            int i = j6c.A6;
            bi9Var.M(j6c.v0(null, i, false), "Phone");
            bi9Var.M(j6c.v0(null, i, false), "Note");
        }
    }

    public void setProblemTextVisible(boolean z) {
        float f;
        ws6 ws6Var = this.y;
        if (ws6Var != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (ws6Var.getAlpha() != f) {
                ws6Var.animate().cancel();
                ws6Var.animate().alpha(f).setDuration(150L).start();
            }
        }
    }

    @Override
    public final boolean a() {
        if (this.l0 != 3) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        int i;
        ut6 ut6Var = this.y0;
        if (ut6Var.J != 0) {
            ut6Var.finishFragment();
            return false;
        }
        int i2 = this.n0;
        if (i2 != 0) {
            ut6Var.S1(i2, true, null, true);
            return false;
        } else if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ut6Var.getParentActivity());
            String M0 = on6.M0(2131751222, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = cm.V2(on6.a0("EditNumberInfo", null, 2131751221, this.b));
            alertDialog$Builder.j(on6.M0(2131752000, null), null);
            alertDialog$Builder.g(on6.M0(2131751294, null), new ls6(this, (byte) 0));
            ut6Var.showDialog(eeVar);
            return false;
        } else {
            this.j0 = false;
            x(true);
            TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
            tL_auth_cancelCode.phone_number = this.d;
            tL_auth_cancelCode.phone_code_hash = this.c;
            i = ((e) ut6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new hi2((byte) 0), 10);
            t();
            s();
            this.L = null;
            int i3 = v18.l4;
            byte b = this.l0;
            if (b == 15) {
                v18.e().n(this, i3);
            } else if (b == 2) {
                cm.B3(false);
                v18.e().n(this, i3);
            } else if (b == 3) {
                cm.A3(false);
                v18.e().n(this, v18.m4);
            }
            this.i0 = false;
            return true;
        }
    }

    @Override
    public final void d() {
        this.j0 = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.i0) {
            on2 on2Var = this.f;
            if (on2Var.f != null) {
                if (i == v18.l4) {
                    on2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                } else if (i == v18.m4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (cm.x(this.p0, valueOf)) {
                        if (!this.p0.equals("*")) {
                            this.r0 = valueOf;
                            cm.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        hwa.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override
    public final void e() {
        int i = v18.l4;
        byte b = this.l0;
        if (b == 15) {
            v18.e().n(this, i);
        } else if (b == 2) {
            cm.B3(false);
            v18.e().n(this, i);
        } else if (b == 3) {
            cm.A3(false);
            v18.e().n(this, v18.m4);
        }
        this.i0 = false;
        t();
        s();
    }

    @Override
    public final void g() {
        Bundle bundle;
        this.o0 = false;
        this.j0 = false;
        if (this.n0 != 0 && (bundle = this.L) != null) {
            bundle.putInt("timeout", this.e0);
        }
    }

    @Override
    public String getHeaderName() {
        byte b = this.l0;
        if (b != 3 && b != 11) {
            return on6.M0(2131742246, "YourCode");
        }
        return this.b;
    }

    @Override
    public final void h(String str) {
        int i;
        int i2;
        int i3;
        ut6 ut6Var = this.y0;
        int i4 = ut6Var.a;
        boolean z = this.j0;
        if (i4 == 11) {
            if (z) {
                return;
            }
        } else if (!z) {
            if ((i4 < 1 || i4 > 4) && i4 != 15) {
                return;
            }
        } else {
            return;
        }
        on2 on2Var = this.f;
        if (str == null) {
            str = on2Var.getCode();
        }
        int i5 = 0;
        if (TextUtils.isEmpty(str)) {
            ut6.M1(on2Var, false);
            return;
        }
        int i6 = ut6Var.a;
        if (i6 < 1 || i6 > 4 || !on2Var.e) {
            this.j0 = true;
            int i7 = v18.l4;
            byte b = this.l0;
            if (b == 15) {
                v18.e().n(this, i7);
            } else if (b == 2) {
                cm.B3(false);
                v18.e().n(this, i7);
            } else if (b == 3) {
                v18.e().n(this, v18.m4);
            }
            this.i0 = false;
            byte b2 = ut6Var.J;
            if (b2 != 1) {
                if (b2 != 2) {
                    TLRPC.TL_auth_signIn tL_auth_signIn = new TLRPC.TL_auth_signIn();
                    tL_auth_signIn.phone_number = this.d;
                    tL_auth_signIn.phone_code = str;
                    tL_auth_signIn.phone_code_hash = this.c;
                    tL_auth_signIn.flags |= 1;
                    t();
                    on2Var.e = true;
                    for (co2 co2Var : on2Var.f) {
                        co2Var.C(0.0f);
                    }
                    i3 = ((e) ut6Var).currentAccount;
                    y(ConnectionsManager.getInstance(i3).sendRequest(tL_auth_signIn, new ks6(this, tL_auth_signIn, (byte) 0), 10));
                    ut6Var.T1(true, true);
                    return;
                }
                TL_account.changePhone changephone = new TL_account.changePhone();
                changephone.phone_number = this.d;
                changephone.phone_code = str;
                changephone.phone_code_hash = this.c;
                t();
                on2Var.e = true;
                co2[] co2VarArr = on2Var.f;
                int length = co2VarArr.length;
                while (i5 < length) {
                    co2VarArr[i5].C(0.0f);
                    i5++;
                }
                i2 = ((e) ut6Var).currentAccount;
                y(ConnectionsManager.getInstance(i2).sendRequest(changephone, new ic5(this, (byte) 8), 2));
                ut6Var.T1(true, true);
                return;
            }
            this.d = ut6Var.K;
            TL_account.confirmPhone confirmphone = new TL_account.confirmPhone();
            confirmphone.phone_code = str;
            confirmphone.phone_code_hash = this.c;
            t();
            on2Var.e = true;
            co2[] co2VarArr2 = on2Var.f;
            int length2 = co2VarArr2.length;
            while (i5 < length2) {
                co2VarArr2[i5].C(0.0f);
                i5++;
            }
            i = ((e) ut6Var).currentAccount;
            y(ConnectionsManager.getInstance(i).sendRequest(confirmphone, new i24(this, confirmphone, (byte) 21), 2));
        }
    }

    @Override
    public final void j() {
        bi9 bi9Var = this.a;
        if (bi9Var != null) {
            bi9Var.I(0);
        }
        cm.g3(new js6(this, (byte) 0), ut6.F0);
    }

    @Override
    public final void k(Bundle bundle) {
        StringBuilder sb = new StringBuilder("smsview_params_");
        byte b = this.l0;
        sb.append((int) b);
        Bundle bundle2 = bundle.getBundle(sb.toString());
        this.L = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("catchedPhone");
        if (string != null) {
            this.r0 = string;
        }
        String string2 = bundle.getString("smsview_code_" + ((int) b));
        if (string2 != null) {
            on2 on2Var = this.f;
            if (on2Var.f != null) {
                on2Var.setText(string2);
            }
        }
        int i = bundle.getInt("time");
        if (i != 0) {
            this.e0 = i;
        }
        int i2 = bundle.getInt("open");
        if (i2 != 0) {
            this.c0 = i2;
        }
    }

    @Override
    public final void l(Bundle bundle) {
        String code = this.f.getCode();
        int length = code.length();
        byte b = this.l0;
        if (length != 0) {
            bundle.putString("smsview_code_" + ((int) b), code);
        }
        String str = this.r0;
        if (str != null) {
            bundle.putString("catchedPhone", str);
        }
        if (this.L != null) {
            bundle.putBundle(le9.l(b, "smsview_params_"), this.L);
        }
        int i = this.e0;
        if (i != 0) {
            bundle.putInt("time", i);
        }
        int i2 = this.c0;
        if (i2 != 0) {
            bundle.putInt("open", i2);
        }
    }

    @Override
    public final void m(android.os.Bundle r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ys6.m(android.os.Bundle, boolean):void");
    }

    public final void o(Runnable runnable) {
        if (this.l0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            on2 on2Var = this.f;
            co2[] co2VarArr = on2Var.f;
            if (i < co2VarArr.length) {
                on2Var.postDelayed(new os6(this, i, (byte) 2), i * 75);
                i++;
            } else {
                on2Var.postDelayed(new ps6(this, runnable, (byte) 3), (co2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        co2[] co2VarArr;
        boolean z;
        super.onConfigurationChanged(configuration);
        on2 on2Var = this.f;
        if (on2Var != null && (co2VarArr = on2Var.f) != null) {
            for (co2 co2Var : co2VarArr) {
                if (a() && !cm.D1()) {
                    z = false;
                } else {
                    z = true;
                }
                co2Var.setShowSoftInputOnFocusCompat(z);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.x0);
    }

    public final void q() {
        if (this.b0 != null) {
            return;
        }
        this.f0 = 15000;
        int i = this.e0;
        if (i > 15000) {
            this.f0 = i;
        }
        this.b0 = new Timer();
        this.h0 = System.currentTimeMillis();
        this.b0.schedule(new xs6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.a0 != null) {
            return;
        }
        int i = j6c.x6;
        ws6 ws6Var = this.w;
        m7c.X(ws6Var, i, null);
        ws6Var.setTag(2131296388, Integer.valueOf(i));
        Timer timer = new Timer();
        this.a0 = timer;
        timer.schedule(new xs6(this, (byte) 1), 0L, 1000L);
    }

    public final void s() {
        try {
            synchronized (this.d0) {
                Timer timer = this.b0;
                if (timer != null) {
                    timer.cancel();
                    this.b0 = null;
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void t() {
        ws6 ws6Var = this.w;
        int i = j6c.x6;
        m7c.X(ws6Var, i, null);
        this.w.setTag(2131296388, Integer.valueOf(i));
        try {
            synchronized (this.d0) {
                Timer timer = this.a0;
                if (timer != null) {
                    timer.cancel();
                    this.a0 = null;
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void u(android.content.Context r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ys6.u(android.content.Context):void");
    }

    @Override
    public final void updateColors() {
        int i;
        if (this.y0.J == 1) {
            i = j6c.A6;
        } else {
            i = j6c.x6;
        }
        int v0 = j6c.v0(null, i, false);
        TextView textView = this.n;
        textView.setTextColor(v0);
        textView.setLinkTextColor(j6c.v0(null, j6c.J9, false));
        int i2 = j6c.A6;
        this.r.setTextColor(j6c.v0(null, i2, false));
        byte b = this.l0;
        if (b == 11) {
            int i3 = j6c.s6;
            this.N.setTextColor(j6c.v0(null, i3, false));
            this.O.setTextColor(j6c.v0(null, i3, false));
            int v02 = j6c.v0(null, j6c.f6, false);
            int i4 = this.R;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            ut6.u1(this.P, v02, i4, mode);
            this.R = v02;
            int v03 = j6c.v0(null, i2, false);
            ut6.u1(this.Q, v03, this.S, mode);
            this.S = v03;
            this.M.setTextColor(j6c.v0(null, i2, false));
        }
        p(this.a);
        p(this.T);
        p(this.U);
        p(this.V);
        on2 on2Var = this.f;
        if (on2Var != null) {
            on2Var.invalidate();
        }
        ws6 ws6Var = this.w;
        Integer num = (Integer) ws6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(j6c.x6);
        }
        ws6Var.setTextColor(j6c.v0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(j6c.v0(null, j6c.k6, false));
        }
        this.I.setTextColor(j6c.v0(null, j6c.k7, false));
    }

    public final void v() {
        int i;
        if (!this.j0 && !this.o0) {
            ut6 ut6Var = this.y0;
            if (!ut6Var.w0) {
                this.o0 = true;
                this.w.invalidate();
                this.y.invalidate();
                Bundle bundle = new Bundle();
                bundle.putString("phone", this.b);
                bundle.putString("ephone", this.e);
                bundle.putString("phoneFormated", this.d);
                bundle.putInt("prevType", this.l0);
                this.j0 = true;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                tL_auth_resendCode.phone_number = this.d;
                tL_auth_resendCode.phone_code_hash = this.c;
                i = ((e) ut6Var).currentAccount;
                y(ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new ns6(this, bundle, (byte) 1), 10));
            }
        }
    }

    public final void w() {
        float f;
        on2 on2Var = this.f;
        try {
            on2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            co2[] co2VarArr = on2Var.f;
            if (i >= co2VarArr.length) {
                break;
            }
            co2VarArr[i].setText("");
            on2Var.f[i].B(1.0f);
            i++;
        }
        er6 er6Var = this.x;
        if (er6Var.getCurrentView() != this.I) {
            er6Var.showNext();
        }
        on2Var.f[0].requestFocus();
        if (this.l0 == 11) {
            f = 3.5f;
        } else {
            f = 10.0f;
        }
        cm.D3(f, on2Var, new js6(this, (byte) 7));
        js6 js6Var = this.x0;
        removeCallbacks(js6Var);
        postDelayed(js6Var, 5000L);
        this.w0 = true;
    }

    public final void x(boolean z) {
        if (this.T != null) {
            if (!this.W) {
                return;
            }
            this.W = false;
            this.s.setAutoRepeat(false);
            bi9 bi9Var = this.U;
            bi9Var.G(0);
            bi9Var.O(bi9Var.e[0] - 1, new js6(this, (byte) 1));
            return;
        }
        this.y0.G1(z, true);
    }

    public final void y(int i) {
        bi9 bi9Var = this.T;
        if (bi9Var != null) {
            if (this.W) {
                return;
            }
            this.W = true;
            bi9 bi9Var2 = this.a;
            if (bi9Var2.e0 != bi9Var2.e[0] - 1) {
                bi9Var2.v0 = new os6(this, i, (byte) 0);
                return;
            }
            bi9Var.v0 = new js6(this, (byte) 3);
            ei9 ei9Var = this.s;
            ei9Var.setAutoRepeat(false);
            bi9Var.J(0, false, false);
            ei9Var.setAnimation(bi9Var);
            ei9Var.d();
            return;
        }
        this.y0.J1(i, true);
    }
}
