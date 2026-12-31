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
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class yk6 extends iqa implements ss7 {
    public final FrameLayout H;
    public final TextView I;
    public final LinearLayout J;
    public final d79 K;
    public Bundle L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final ImageView P;
    public final ImageView Q;
    public int R;
    public int S;
    public final a79 T;
    public final a79 U;
    public final a79 V;
    public boolean W;
    public final a79 a;
    public Timer a0;
    public String b;
    public Timer b0;
    public String c;
    public int c0;
    public String d;
    public final Object d0;
    public String e;
    public int e0;
    public final ik2 f;
    public int f0;
    public double g0;
    public final ui6 h;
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
    public final d79 s;
    public int s0;
    public String t0;
    public Bundle u0;
    public ahd v0;
    public final wk6 w;
    public boolean w0;
    public final dj6 x;
    public final lk6 x0;
    public final wk6 y;
    public final tl6 y0;

    public yk6(defpackage.tl6 r33, android.content.Context r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk6.<init>(tl6, android.content.Context, int):void");
    }

    public static void p(a79 a79Var) {
        if (a79Var != null) {
            a79Var.M(ave.v0(null, ave.J9, false), "Bubble");
            int i = ave.A6;
            a79Var.M(ave.v0(null, i, false), "Phone");
            a79Var.M(ave.v0(null, i, false), "Note");
        }
    }

    public void setProblemTextVisible(boolean z) {
        float f;
        wk6 wk6Var = this.y;
        if (wk6Var != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (wk6Var.getAlpha() != f) {
                wk6Var.animate().cancel();
                wk6Var.animate().alpha(f).setDuration(150L).start();
            }
        }
    }

    @Override
    public final boolean a() {
        if (this.l0 != 3 && !this.y0.I1()) {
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
        tl6 tl6Var = this.y0;
        if (tl6Var.J != 0) {
            tl6Var.finishFragment();
            return false;
        }
        int i2 = this.n0;
        if (i2 != 0) {
            tl6Var.a2(i2, true, null, true);
            return false;
        } else if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
            String M0 = rf6.M0(2131751186, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = pm.X2(rf6.a0("EditNumberInfo", null, 2131751185, this.b));
            alertDialog$Builder.j(rf6.M0(2131751964, null), null);
            alertDialog$Builder.g(rf6.M0(2131751258, null), new nk6(this, (byte) 0));
            tl6Var.showDialog(bfVar);
            return false;
        } else {
            this.j0 = false;
            y(true);
            ?? tLMethod = new TLMethod();
            tLMethod.phone_number = this.d;
            tLMethod.phone_code_hash = this.c;
            i = ((e) tl6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new mf1((byte) 2), 10);
            t();
            s();
            this.L = null;
            int i3 = ws7.p4;
            byte b = this.l0;
            if (b == 15) {
                ws7.e().n(this, i3);
            } else if (b == 2) {
                pm.D3(false);
                ws7.e().n(this, i3);
            } else if (b == 3) {
                pm.C3(false);
                ws7.e().n(this, ws7.q4);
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
            ik2 ik2Var = this.f;
            if (ik2Var.f != null) {
                if (i == ws7.p4) {
                    ik2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                } else if (i == ws7.q4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (pm.x(this.p0, valueOf)) {
                        if (!this.p0.equals("*")) {
                            this.r0 = valueOf;
                            pm.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        oia.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override
    public final void f() {
        int i = ws7.p4;
        byte b = this.l0;
        if (b == 15) {
            ws7.e().n(this, i);
        } else if (b == 2) {
            pm.D3(false);
            ws7.e().n(this, i);
        } else if (b == 3) {
            pm.C3(false);
            ws7.e().n(this, ws7.q4);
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
            return rf6.M0(2131742136, "YourCode");
        }
        return this.b;
    }

    @Override
    public final void h(String str) {
        int i;
        int i2;
        String str2;
        int i3;
        boolean z;
        int i4;
        int i5 = ws7.p4;
        int i6 = this.y0.a;
        boolean z2 = this.j0;
        if (i6 == 11) {
            if (z2) {
                return;
            }
        } else if (!z2) {
            if ((i6 < 1 || i6 > 4) && i6 != 15) {
                return;
            }
        } else {
            return;
        }
        if (str == null) {
            str = this.f.getCode();
        }
        String str3 = str;
        boolean isEmpty = TextUtils.isEmpty(str3);
        tl6 tl6Var = this.y0;
        int i7 = 0;
        if (isEmpty) {
            tl6.U1(this.f, false);
            return;
        }
        int i8 = tl6Var.a;
        if (i8 < 1 || i8 > 4 || !this.f.e) {
            if (!tl6Var.I1() || str3.equals(SmsReceiver.e)) {
                this.j0 = true;
                byte b = this.l0;
                if (b == 15) {
                    ws7.e().n(this, i5);
                } else if (b == 2) {
                    pm.D3(false);
                    ws7.e().n(this, i5);
                } else if (b == 3) {
                    ws7.e().n(this, ws7.q4);
                }
                this.i0 = false;
                tl6 tl6Var2 = this.y0;
                byte b2 = tl6Var2.J;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            ?? tLMethod = new TLMethod();
                            tLMethod.phone_number = this.d;
                            tLMethod.phone_code = str3;
                            tLMethod.phone_code_hash = this.c;
                            if (this.l0 == 2 && str3.equals(SmsReceiver.e)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            tLMethod.auto_code_entry = z;
                            t();
                            ik2 ik2Var = this.f;
                            ik2Var.e = true;
                            for (vk2 vk2Var : ik2Var.f) {
                                vk2Var.C(0.0f);
                            }
                            i4 = ((e) this.y0).currentAccount;
                            z(ConnectionsManager.getInstance(i4).sendRequest(tLMethod, new mk6(this, tLMethod, (byte) 0), 10));
                            this.y0.b2(true, true);
                            return;
                        }
                        this.d = tl6Var2.K;
                        t();
                        ik2 ik2Var2 = this.f;
                        ik2Var2.e = true;
                        vk2[] vk2VarArr = ik2Var2.f;
                        int length = vk2VarArr.length;
                        while (i7 < length) {
                            vk2VarArr[i7].C(0.0f);
                            i7++;
                        }
                        if (str3.equals(SmsReceiver.e)) {
                            str2 = "auto";
                        } else {
                            str2 = "manual";
                        }
                        int i9 = SmsReceiver.a;
                        i3 = ((e) this.y0).currentAccount;
                        Utilities.d.b(new ua7(hoa.n(i3), this.c, str3, i9, new p(this, str3, str2, (byte) 22), (byte) 27));
                        return;
                    }
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.phone_number = this.d;
                    tLMethod2.phone_code = str3;
                    tLMethod2.phone_code_hash = this.c;
                    t();
                    ik2 ik2Var3 = this.f;
                    ik2Var3.e = true;
                    vk2[] vk2VarArr2 = ik2Var3.f;
                    int length2 = vk2VarArr2.length;
                    while (i7 < length2) {
                        vk2VarArr2[i7].C(0.0f);
                        i7++;
                    }
                    i2 = ((e) this.y0).currentAccount;
                    z(ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new zg5(this, (byte) 5), 2));
                    this.y0.b2(true, true);
                    return;
                }
                this.d = tl6Var2.K;
                ?? tLMethod3 = new TLMethod();
                tLMethod3.phone_code = str3;
                tLMethod3.phone_code_hash = this.c;
                t();
                ik2 ik2Var4 = this.f;
                ik2Var4.e = true;
                vk2[] vk2VarArr3 = ik2Var4.f;
                int length3 = vk2VarArr3.length;
                while (i7 < length3) {
                    vk2VarArr3[i7].C(0.0f);
                    i7++;
                }
                i = ((e) this.y0).currentAccount;
                z(ConnectionsManager.getInstance(i).sendRequest(tLMethod3, new sy3(this, tLMethod3, (byte) 22), 2));
            }
        }
    }

    @Override
    public final void j() {
        a79 a79Var = this.a;
        if (a79Var != null) {
            a79Var.I(0);
        }
        pm.i3(new lk6(this, (byte) 0), tl6.G0);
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
            ik2 ik2Var = this.f;
            if (ik2Var.f != null) {
                ik2Var.setText(string2);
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
            bundle.putBundle(loa.k(b, "smsview_params_"), this.L);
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
    public final void m(android.os.Bundle r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk6.m(android.os.Bundle, boolean):void");
    }

    public final void o(Runnable runnable) {
        if (this.l0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            ik2 ik2Var = this.f;
            vk2[] vk2VarArr = ik2Var.f;
            if (i < vk2VarArr.length) {
                ik2Var.postDelayed(new rk6(this, i, (byte) 2), i * 75);
                i++;
            } else {
                ik2Var.postDelayed(new mj6(this, runnable, (byte) 7), (vk2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        vk2[] vk2VarArr;
        boolean z;
        super.onConfigurationChanged(configuration);
        ik2 ik2Var = this.f;
        if (ik2Var != null && (vk2VarArr = ik2Var.f) != null) {
            for (vk2 vk2Var : vk2VarArr) {
                if (a() && !pm.E1()) {
                    z = false;
                } else {
                    z = true;
                }
                vk2Var.setShowSoftInputOnFocusCompat(z);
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
        this.b0.schedule(new xk6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.a0 != null) {
            return;
        }
        int i = ave.x6;
        wk6 wk6Var = this.w;
        bwe.X(wk6Var, i, null);
        wk6Var.setTag(2131296388, Integer.valueOf(i));
        Timer timer = new Timer();
        this.a0 = timer;
        timer.schedule(new xk6(this, (byte) 1), 0L, 1000L);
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
            qe4.g(e, true);
        }
    }

    public final void t() {
        wk6 wk6Var = this.w;
        int i = ave.x6;
        bwe.X(wk6Var, i, null);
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
            qe4.g(e, true);
        }
    }

    public final void u(android.content.Context r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk6.u(android.content.Context):void");
    }

    @Override
    public final void updateColors() {
        int i;
        if (this.y0.J == 1) {
            i = ave.A6;
        } else {
            i = ave.x6;
        }
        int v0 = ave.v0(null, i, false);
        TextView textView = this.n;
        textView.setTextColor(v0);
        textView.setLinkTextColor(ave.v0(null, ave.J9, false));
        int i2 = ave.A6;
        this.r.setTextColor(ave.v0(null, i2, false));
        byte b = this.l0;
        if (b == 11) {
            int i3 = ave.s6;
            this.N.setTextColor(ave.v0(null, i3, false));
            this.O.setTextColor(ave.v0(null, i3, false));
            int v02 = ave.v0(null, ave.f6, false);
            int i4 = this.R;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            tl6.B1(this.P, v02, i4, mode);
            this.R = v02;
            int v03 = ave.v0(null, i2, false);
            tl6.B1(this.Q, v03, this.S, mode);
            this.S = v03;
            this.M.setTextColor(ave.v0(null, i2, false));
        }
        p(this.a);
        p(this.T);
        p(this.U);
        p(this.V);
        ik2 ik2Var = this.f;
        if (ik2Var != null) {
            ik2Var.invalidate();
        }
        wk6 wk6Var = this.w;
        Integer num = (Integer) wk6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(ave.x6);
        }
        wk6Var.setTextColor(ave.v0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(ave.v0(null, ave.k6, false));
        }
        this.I.setTextColor(ave.v0(null, ave.k7, false));
    }

    public final void v() {
        int i;
        if (!this.j0 && !this.o0) {
            tl6 tl6Var = this.y0;
            if (!tl6Var.x0) {
                this.o0 = true;
                this.w.invalidate();
                this.y.invalidate();
                Bundle bundle = new Bundle();
                bundle.putString("phone", this.b);
                bundle.putString("ephone", this.e);
                bundle.putString("phoneFormated", this.d);
                bundle.putInt("prevType", this.l0);
                this.j0 = true;
                ?? tLMethod = new TLMethod();
                tLMethod.phone_number = this.d;
                tLMethod.phone_code_hash = this.c;
                i = ((e) tl6Var).currentAccount;
                z(ConnectionsManager.getInstance(i).sendRequest(tLMethod, new qk6(this, bundle, (byte) 1), 10));
            }
        }
    }

    public final void w(String str, j6c j6cVar, l6c l6cVar, String str2, boolean z) {
        int i;
        ?? tLMethod = new TLMethod();
        tLMethod.phone_code = str;
        tLMethod.phone_code_hash = this.c;
        tLMethod.sim = j6cVar;
        tLMethod.status = l6cVar;
        i = ((e) this.y0).currentAccount;
        z(ConnectionsManager.getInstance(i).sendRequest(tLMethod, new pk6(this, l6cVar, j6cVar, str2, z, str, (vvd) tLMethod), 2));
    }

    public final void x() {
        float f;
        ik2 ik2Var = this.f;
        try {
            ik2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            vk2[] vk2VarArr = ik2Var.f;
            if (i >= vk2VarArr.length) {
                break;
            }
            vk2VarArr[i].setText("");
            ik2Var.f[i].B(1.0f);
            i++;
        }
        dj6 dj6Var = this.x;
        if (dj6Var.getCurrentView() != this.I) {
            dj6Var.showNext();
        }
        ik2Var.f[0].requestFocus();
        if (this.l0 == 11) {
            f = 3.5f;
        } else {
            f = 10.0f;
        }
        pm.F3(f, ik2Var, new lk6(this, (byte) 7));
        lk6 lk6Var = this.x0;
        removeCallbacks(lk6Var);
        postDelayed(lk6Var, 5000L);
        this.w0 = true;
    }

    public final void y(boolean z) {
        if (this.T != null) {
            if (!this.W) {
                return;
            }
            this.W = false;
            this.s.setAutoRepeat(false);
            a79 a79Var = this.U;
            a79Var.G(0);
            a79Var.O(a79Var.e[0] - 1, new lk6(this, (byte) 1));
            return;
        }
        this.y0.O1(z, true);
    }

    public final void z(int i) {
        a79 a79Var = this.T;
        if (a79Var != null) {
            if (this.W) {
                return;
            }
            this.W = true;
            a79 a79Var2 = this.a;
            if (a79Var2.e0 != a79Var2.e[0] - 1) {
                a79Var2.v0 = new rk6(this, i, (byte) 0);
                return;
            }
            a79Var.v0 = new lk6(this, (byte) 3);
            d79 d79Var = this.s;
            d79Var.setAutoRepeat(false);
            a79Var.J(0, false, false);
            d79Var.setAnimation(a79Var);
            d79Var.d();
            return;
        }
        this.y0.R1(i, true);
    }
}
