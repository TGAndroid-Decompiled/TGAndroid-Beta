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
public final class wk6 extends vsa implements as7 {
    public final FrameLayout E;
    public final TextView F;
    public final LinearLayout G;
    public final o79 H;
    public Bundle I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final ImageView M;
    public final ImageView N;
    public int O;
    public int P;
    public final l79 Q;
    public final l79 R;
    public final l79 S;
    public boolean T;
    public Timer U;
    public Timer V;
    public int W;
    public final l79 a;
    public final Object a0;
    public String b;
    public int b0;
    public String c;
    public int c0;
    public String d;
    public double d0;
    public String e;
    public double e0;
    public final rl2 f;
    public boolean f0;
    public boolean g0;
    public final wi6 h;
    public String h0;
    public final byte i0;
    public int j0;
    public int k0;
    public boolean l0;
    public String m0;
    public final TextView n;
    public String n0;
    public String o0;
    public int p0;
    public String q0;
    public final TextView r;
    public Bundle r0;
    public final o79 s;
    public TLRPC.TL_auth_sentCode s0;
    public boolean t0;
    public final jk6 u0;
    public final tl6 v0;
    public final uk6 w;
    public final fj6 x;
    public final uk6 y;

    public wk6(defpackage.tl6 r32, android.content.Context r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk6.<init>(tl6, android.content.Context, int):void");
    }

    public static void p(l79 l79Var) {
        if (l79Var != null) {
            l79Var.M(wtb.w0(null, wtb.P9, false), "Bubble");
            int i = wtb.G6;
            l79Var.M(wtb.w0(null, i, false), "Phone");
            l79Var.M(wtb.w0(null, i, false), "Note");
        }
    }

    public void setProblemTextVisible(boolean z) {
        float f;
        uk6 uk6Var = this.y;
        if (uk6Var != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (uk6Var.getAlpha() != f) {
                uk6Var.animate().cancel();
                uk6Var.animate().alpha(f).setDuration(150L).start();
            }
        }
    }

    @Override
    public final boolean a() {
        if (this.i0 != 3) {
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
        tl6 tl6Var = this.v0;
        if (tl6Var.G != 0) {
            tl6Var.finishFragment();
            return false;
        }
        int i2 = this.k0;
        if (i2 != 0) {
            tl6Var.J1(i2, true, null, true);
            return false;
        } else if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
            String M0 = qf6.M0(2131751220, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = pl.U2(qf6.a0("EditNumberInfo", null, 2131751219, this.b));
            alertDialog$Builder.j(qf6.M0(2131751998, null), null);
            alertDialog$Builder.g(qf6.M0(2131751292, null), new lk6(this, (byte) 0));
            tl6Var.showDialog(qdVar);
            return false;
        } else {
            this.g0 = false;
            y(true);
            TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
            tL_auth_cancelCode.phone_number = this.d;
            tL_auth_cancelCode.phone_code_hash = this.c;
            i = ((e) tl6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new og2((byte) 0), 10);
            t();
            s();
            this.I = null;
            int i3 = es7.j4;
            byte b = this.i0;
            if (b == 15) {
                es7.e().n(this, i3);
            } else if (b == 2) {
                pl.A3(false);
                es7.e().n(this, i3);
            } else if (b == 3) {
                pl.z3(false);
                es7.e().n(this, es7.k4);
            }
            this.f0 = false;
            return true;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.f0) {
            rl2 rl2Var = this.f;
            if (rl2Var.f != null) {
                if (i == es7.j4) {
                    rl2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                } else if (i == es7.k4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (pl.x(this.m0, valueOf)) {
                        if (!this.m0.equals("*")) {
                            this.o0 = valueOf;
                            pl.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        mka.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override
    public final void e() {
        this.g0 = false;
    }

    @Override
    public final void f() {
        int i = es7.j4;
        byte b = this.i0;
        if (b == 15) {
            es7.e().n(this, i);
        } else if (b == 2) {
            pl.A3(false);
            es7.e().n(this, i);
        } else if (b == 3) {
            pl.z3(false);
            es7.e().n(this, es7.k4);
        }
        this.f0 = false;
        t();
        s();
    }

    @Override
    public final void g() {
        Bundle bundle;
        this.l0 = false;
        this.g0 = false;
        if (this.k0 != 0 && (bundle = this.I) != null) {
            bundle.putInt("timeout", this.b0);
        }
    }

    @Override
    public String getHeaderName() {
        byte b = this.i0;
        if (b != 3 && b != 11) {
            return qf6.M0(2131742369, "YourCode");
        }
        return this.b;
    }

    @Override
    public final void h(String str) {
        int i;
        int i2;
        int i3;
        tl6 tl6Var = this.v0;
        int i4 = tl6Var.a;
        boolean z = this.g0;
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
        rl2 rl2Var = this.f;
        if (str == null) {
            str = rl2Var.getCode();
        }
        int i5 = 0;
        if (TextUtils.isEmpty(str)) {
            tl6.E1(rl2Var, false);
            return;
        }
        int i6 = tl6Var.a;
        if (i6 < 1 || i6 > 4 || !rl2Var.e) {
            this.g0 = true;
            int i7 = es7.j4;
            byte b = this.i0;
            if (b == 15) {
                es7.e().n(this, i7);
            } else if (b == 2) {
                pl.A3(false);
                es7.e().n(this, i7);
            } else if (b == 3) {
                es7.e().n(this, es7.k4);
            }
            this.f0 = false;
            byte b2 = tl6Var.G;
            if (b2 != 1) {
                if (b2 != 2) {
                    TLRPC.TL_auth_signIn tL_auth_signIn = new TLRPC.TL_auth_signIn();
                    tL_auth_signIn.phone_number = this.d;
                    tL_auth_signIn.phone_code = str;
                    tL_auth_signIn.phone_code_hash = this.c;
                    tL_auth_signIn.flags |= 1;
                    t();
                    rl2Var.e = true;
                    for (fm2 fm2Var : rl2Var.f) {
                        fm2Var.C(0.0f);
                    }
                    i3 = ((e) tl6Var).currentAccount;
                    z(ConnectionsManager.getInstance(i3).sendRequest(tL_auth_signIn, new kk6(this, tL_auth_signIn, (byte) 0), 10));
                    tl6Var.K1(true, true);
                    return;
                }
                TL_account.changePhone changephone = new TL_account.changePhone();
                changephone.phone_number = this.d;
                changephone.phone_code = str;
                changephone.phone_code_hash = this.c;
                t();
                rl2Var.e = true;
                fm2[] fm2VarArr = rl2Var.f;
                int length = fm2VarArr.length;
                while (i5 < length) {
                    fm2VarArr[i5].C(0.0f);
                    i5++;
                }
                i2 = ((e) tl6Var).currentAccount;
                z(ConnectionsManager.getInstance(i2).sendRequest(changephone, new h55(this, (byte) 8), 2));
                tl6Var.K1(true, true);
                return;
            }
            this.d = tl6Var.H;
            TL_account.confirmPhone confirmphone = new TL_account.confirmPhone();
            confirmphone.phone_code = str;
            confirmphone.phone_code_hash = this.c;
            t();
            rl2Var.e = true;
            fm2[] fm2VarArr2 = rl2Var.f;
            int length2 = fm2VarArr2.length;
            while (i5 < length2) {
                fm2VarArr2[i5].C(0.0f);
                i5++;
            }
            i = ((e) tl6Var).currentAccount;
            z(ConnectionsManager.getInstance(i).sendRequest(confirmphone, new qy3(this, confirmphone, (byte) 21), 2));
        }
    }

    @Override
    public final void j() {
        l79 l79Var = this.a;
        if (l79Var != null) {
            l79Var.I(0);
        }
        pl.f3(new jk6(this, (byte) 0), tl6.A0);
    }

    @Override
    public final void k(Bundle bundle) {
        StringBuilder sb = new StringBuilder("smsview_params_");
        byte b = this.i0;
        sb.append((int) b);
        Bundle bundle2 = bundle.getBundle(sb.toString());
        this.I = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("catchedPhone");
        if (string != null) {
            this.o0 = string;
        }
        String string2 = bundle.getString("smsview_code_" + ((int) b));
        if (string2 != null) {
            rl2 rl2Var = this.f;
            if (rl2Var.f != null) {
                rl2Var.setText(string2);
            }
        }
        int i = bundle.getInt("time");
        if (i != 0) {
            this.b0 = i;
        }
        int i2 = bundle.getInt("open");
        if (i2 != 0) {
            this.W = i2;
        }
    }

    @Override
    public final void l(Bundle bundle) {
        String code = this.f.getCode();
        int length = code.length();
        byte b = this.i0;
        if (length != 0) {
            bundle.putString("smsview_code_" + ((int) b), code);
        }
        String str = this.o0;
        if (str != null) {
            bundle.putString("catchedPhone", str);
        }
        if (this.I != null) {
            bundle.putBundle(ep9.j(b, "smsview_params_"), this.I);
        }
        int i = this.b0;
        if (i != 0) {
            bundle.putInt("time", i);
        }
        int i2 = this.W;
        if (i2 != 0) {
            bundle.putInt("open", i2);
        }
    }

    @Override
    public final void m(android.os.Bundle r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk6.m(android.os.Bundle, boolean):void");
    }

    public final void o(Runnable runnable) {
        if (this.i0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            rl2 rl2Var = this.f;
            fm2[] fm2VarArr = rl2Var.f;
            if (i < fm2VarArr.length) {
                rl2Var.postDelayed(new ok6(this, i, (byte) 2), i * 75);
                i++;
            } else {
                rl2Var.postDelayed(new y96(this, runnable, (byte) 21), (fm2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        fm2[] fm2VarArr;
        boolean z;
        super.onConfigurationChanged(configuration);
        rl2 rl2Var = this.f;
        if (rl2Var != null && (fm2VarArr = rl2Var.f) != null) {
            for (fm2 fm2Var : fm2VarArr) {
                if (a() && !pl.C1()) {
                    z = false;
                } else {
                    z = true;
                }
                fm2Var.setShowSoftInputOnFocusCompat(z);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.u0);
    }

    public final void q() {
        if (this.V != null) {
            return;
        }
        this.c0 = 15000;
        int i = this.b0;
        if (i > 15000) {
            this.c0 = i;
        }
        this.V = new Timer();
        this.e0 = System.currentTimeMillis();
        this.V.schedule(new vk6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.U != null) {
            return;
        }
        int i = wtb.D6;
        uk6 uk6Var = this.w;
        uub.X(uk6Var, i, null);
        uk6Var.setTag(2131296388, Integer.valueOf(i));
        Timer timer = new Timer();
        this.U = timer;
        timer.schedule(new vk6(this, (byte) 1), 0L, 1000L);
    }

    public final void s() {
        try {
            synchronized (this.a0) {
                Timer timer = this.V;
                if (timer != null) {
                    timer.cancel();
                    this.V = null;
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void t() {
        uk6 uk6Var = this.w;
        int i = wtb.D6;
        uub.X(uk6Var, i, null);
        this.w.setTag(2131296388, Integer.valueOf(i));
        try {
            synchronized (this.a0) {
                Timer timer = this.U;
                if (timer != null) {
                    timer.cancel();
                    this.U = null;
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void u(android.content.Context r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk6.u(android.content.Context):void");
    }

    @Override
    public final void updateColors() {
        int i;
        if (this.v0.G == 1) {
            i = wtb.G6;
        } else {
            i = wtb.D6;
        }
        int w0 = wtb.w0(null, i, false);
        TextView textView = this.n;
        textView.setTextColor(w0);
        textView.setLinkTextColor(wtb.w0(null, wtb.P9, false));
        int i2 = wtb.G6;
        this.r.setTextColor(wtb.w0(null, i2, false));
        byte b = this.i0;
        if (b == 11) {
            int i3 = wtb.y6;
            this.K.setTextColor(wtb.w0(null, i3, false));
            this.L.setTextColor(wtb.w0(null, i3, false));
            int w02 = wtb.w0(null, wtb.l6, false);
            int i4 = this.O;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            tl6.m1(this.M, w02, i4, mode);
            this.O = w02;
            int w03 = wtb.w0(null, i2, false);
            tl6.m1(this.N, w03, this.P, mode);
            this.P = w03;
            this.J.setTextColor(wtb.w0(null, i2, false));
        }
        p(this.a);
        p(this.Q);
        p(this.R);
        p(this.S);
        rl2 rl2Var = this.f;
        if (rl2Var != null) {
            rl2Var.invalidate();
        }
        uk6 uk6Var = this.w;
        Integer num = (Integer) uk6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(wtb.D6);
        }
        uk6Var.setTextColor(wtb.w0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(wtb.w0(null, wtb.q6, false));
        }
        this.F.setTextColor(wtb.w0(null, wtb.q7, false));
    }

    public final void v() {
        int i;
        if (!this.g0 && !this.l0) {
            tl6 tl6Var = this.v0;
            if (!tl6Var.r0) {
                this.l0 = true;
                this.w.invalidate();
                this.y.invalidate();
                Bundle bundle = new Bundle();
                bundle.putString("phone", this.b);
                bundle.putString("ephone", this.e);
                bundle.putString("phoneFormated", this.d);
                bundle.putInt("prevType", this.i0);
                this.g0 = true;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                tL_auth_resendCode.phone_number = this.d;
                tL_auth_resendCode.phone_code_hash = this.c;
                i = ((e) tl6Var).currentAccount;
                z(ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new nk6(this, bundle, (byte) 1), 10));
            }
        }
    }

    public final void w() {
        float f;
        rl2 rl2Var = this.f;
        try {
            rl2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            fm2[] fm2VarArr = rl2Var.f;
            if (i >= fm2VarArr.length) {
                break;
            }
            fm2VarArr[i].setText("");
            rl2Var.f[i].B(1.0f);
            i++;
        }
        fj6 fj6Var = this.x;
        if (fj6Var.getCurrentView() != this.F) {
            fj6Var.showNext();
        }
        rl2Var.f[0].requestFocus();
        if (this.i0 == 11) {
            f = 3.5f;
        } else {
            f = 10.0f;
        }
        pl.C3(f, rl2Var, new jk6(this, (byte) 7));
        jk6 jk6Var = this.u0;
        removeCallbacks(jk6Var);
        postDelayed(jk6Var, 5000L);
        this.t0 = true;
    }

    public final void y(boolean z) {
        if (this.Q != null) {
            if (!this.T) {
                return;
            }
            this.T = false;
            this.s.setAutoRepeat(false);
            l79 l79Var = this.R;
            l79Var.G(0);
            l79Var.O(l79Var.e[0] - 1, new jk6(this, (byte) 1));
            return;
        }
        this.v0.y1(z, true);
    }

    public final void z(int i) {
        l79 l79Var = this.Q;
        if (l79Var != null) {
            if (this.T) {
                return;
            }
            this.T = true;
            l79 l79Var2 = this.a;
            if (l79Var2.b0 != l79Var2.e[0] - 1) {
                l79Var2.u0 = new ok6(this, i, (byte) 0);
                return;
            }
            l79Var.u0 = new jk6(this, (byte) 3);
            o79 o79Var = this.s;
            o79Var.setAutoRepeat(false);
            l79Var.J(0, false, false);
            o79Var.setAnimation(l79Var);
            o79Var.d();
            return;
        }
        this.v0.B1(i, true);
    }
}
