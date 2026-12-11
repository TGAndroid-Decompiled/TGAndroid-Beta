package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.Locale;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class zk6 extends hva {
    public Bundle E;
    public boolean F;
    public GoogleSignInAccount G;
    public int H;
    public int I;
    public String J;
    public String K;
    public String L;
    public String M;
    public String N;
    public boolean O;
    public int P;
    public final boolean Q;
    public final yk6 R;
    public boolean S;
    public final tk6 T;
    public final tk6 U;
    public final tk6 V;
    public boolean W;
    public final xk6 a;
    public final nn6 a0;
    public final TextView b;
    public final xxa c;
    public final TextView d;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final zb n;
    public final zb r;
    public final TextView s;
    public final on6 w;
    public final ca9 x;
    public boolean y;

    public zk6(defpackage.nn6 r30, android.content.Context r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk6.<init>(nn6, android.content.Context, boolean):void");
    }

    @Override
    public final void g() {
        if (this.I != 0) {
            am.r(this.V);
        }
    }

    @Override
    public String getHeaderName() {
        return jh6.M0(2131743193, null);
    }

    @Override
    public final void h(String str) {
        TLRPC.TL_auth_signIn tL_auth_signIn;
        int i;
        if (!this.F) {
            am.r(this.U);
            xk6 xk6Var = this.a;
            xk6Var.e = true;
            nm2[] nm2VarArr = xk6Var.f;
            if (nm2VarArr != null) {
                for (nm2 nm2Var : nm2VarArr) {
                    nm2Var.C(0.0f);
                }
            }
            String code = xk6Var.getCode();
            int length = code.length();
            nn6 nn6Var = this.a0;
            if (length == 0 && this.G == null) {
                if (nn6Var.getParentActivity() == null) {
                    return;
                }
                try {
                    xk6Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                for (nm2 nm2Var2 : xk6Var.f) {
                    nm2Var2.B(1.0f);
                }
                xk6Var.f[0].requestFocus();
                am.D3(10.0f, xk6Var, new tk6(this, (byte) 1));
                return;
            }
            this.F = true;
            nn6Var.C1(0, true);
            if (nn6Var.G == 3) {
                TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = code;
                verifyemail.verification = tL_emailVerificationCode;
                tL_auth_signIn = verifyemail;
            } else if (this.O) {
                TL_account.verifyEmail verifyemail2 = new TL_account.verifyEmail();
                TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup = new TLRPC.TL_emailVerifyPurposeLoginSetup();
                tL_emailVerifyPurposeLoginSetup.phone_number = this.M;
                tL_emailVerifyPurposeLoginSetup.phone_code_hash = this.N;
                verifyemail2.purpose = tL_emailVerifyPurposeLoginSetup;
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode2 = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode2.code = code;
                verifyemail2.verification = tL_emailVerificationCode2;
                tL_auth_signIn = verifyemail2;
            } else {
                TLRPC.TL_auth_signIn tL_auth_signIn2 = new TLRPC.TL_auth_signIn();
                tL_auth_signIn2.phone_number = this.M;
                tL_auth_signIn2.phone_code_hash = this.N;
                if (this.G != null) {
                    TLRPC.TL_emailVerificationGoogle tL_emailVerificationGoogle = new TLRPC.TL_emailVerificationGoogle();
                    tL_emailVerificationGoogle.token = this.G.b;
                    tL_auth_signIn2.email_verification = tL_emailVerificationGoogle;
                } else {
                    TLRPC.TL_emailVerificationCode tL_emailVerificationCode3 = new TLRPC.TL_emailVerificationCode();
                    tL_emailVerificationCode3.code = code;
                    tL_auth_signIn2.email_verification = tL_emailVerificationCode3;
                }
                tL_auth_signIn2.flags |= 2;
                tL_auth_signIn = tL_auth_signIn2;
            }
            xk6Var.e = true;
            nm2[] nm2VarArr2 = xk6Var.f;
            if (nm2VarArr2 != null) {
                for (nm2 nm2Var3 : nm2VarArr2) {
                    nm2Var3.C(0.0f);
                }
            }
            i = ((e) nn6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tL_auth_signIn, new qk6(this, code, (byte) 0), 10);
        }
    }

    @Override
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            am.g3(new tk6(this, (byte) 8), nn6.C0);
        }
    }

    @Override
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("emailcode_params");
        this.E = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("emailcode_code");
        if (string != null) {
            this.a.setText(string);
        }
    }

    @Override
    public final void l(Bundle bundle) {
        String code = this.a.getCode();
        if (code != null && code.length() != 0) {
            bundle.putString("emailcode_code", code);
        }
        Bundle bundle2 = this.E;
        if (bundle2 != null) {
            bundle.putBundle("emailcode_params", bundle2);
        }
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        int i;
        int i2;
        nm2[] nm2VarArr;
        if (bundle != null) {
            this.E = bundle;
            this.M = bundle.getString("phoneFormated");
            this.N = this.E.getString("phoneHash");
            this.J = this.E.getString("phone");
            this.K = this.E.getString("ephone");
            this.O = this.E.getBoolean("setup");
            this.P = this.E.getInt("length");
            this.L = this.E.getString("email");
            this.H = this.E.getInt("resetAvailablePeriod");
            this.I = this.E.getInt("resetPendingDate");
            nn6 nn6Var = this.a0;
            byte b = nn6Var.G;
            int i3 = 8;
            FrameLayout frameLayout = this.h;
            xxa xxaVar = this.c;
            if (b == 3) {
                xxaVar.setText(jh6.a0(null, null, 2131752101, this.L));
                am.W3(frameLayout, false, 1.0f, true, false);
            } else if (this.Q) {
                xxaVar.setText(jh6.a0(null, null, 2131743192, this.L));
                am.W3(frameLayout, false, 1.0f, true, false);
            } else {
                am.W3(frameLayout, true, 1.0f, true, false);
                if (this.I == 0) {
                    i = 0;
                } else {
                    i = 8;
                }
                this.n.setVisibility(i);
                if (this.I != 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                this.r.setVisibility(i2);
                if (this.I != 0) {
                    q();
                }
            }
            int i4 = this.P;
            xk6 xk6Var = this.a;
            xk6Var.b(i4, 1);
            for (nm2 nm2Var : xk6Var.f) {
                nm2Var.setShowSoftInputOnFocusCompat(am.D1());
                nm2Var.addTextChangedListener(new d7(this, (byte) 29));
                nm2Var.setOnFocusChangeListener(new cu0(this, (byte) 6));
            }
            xk6Var.setText("");
            if (!this.O && nn6Var.G != 3) {
                String string = this.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i5 = lastIndexOf + 1;
                    obj.c = i5;
                    spannableStringBuilder.setSpan(new cvb(obj, 0), indexOf, i5, 0);
                }
                xxaVar.setText(am.n0(jh6.M0(2131752103, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i3 = 0;
            }
            this.w.setVisibility(i3);
            this.d.setVisibility(i3);
            nn6Var.O1(xk6Var.f[0]);
            xk6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                am.g3(this.U, bundle.getInt("timeout"));
            }
            if (this.I != 0) {
                am.g3(this.V, 1000L);
            }
        }
    }

    public final void n(Runnable runnable) {
        if (this.G != null) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            xk6 xk6Var = this.a;
            nm2[] nm2VarArr = xk6Var.f;
            if (i < nm2VarArr.length) {
                xk6Var.postDelayed(new t23(this, i, (byte) 21), i * 75);
                i++;
            } else {
                xk6Var.postDelayed(new b76(this, runnable, (byte) 18), (nm2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    public final void o() {
        if (this.W) {
            return;
        }
        this.W = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.J);
        bundle.putString("ephone", this.K);
        bundle.putString("phoneFormated", this.M);
        TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
        tL_auth_resetLoginEmail.phone_number = this.M;
        tL_auth_resetLoginEmail.phone_code_hash = this.N;
        this.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new rk6(this, bundle, tL_auth_resetLoginEmail, (byte) 0), 10);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        removeCallbacks(this.U);
    }

    public final void p(boolean z) {
        boolean z2;
        float f;
        am.U3(this.f, z);
        if (!z && this.a0.G != 3 && !this.Q) {
            z2 = true;
        } else {
            z2 = false;
        }
        am.U3(this.h, z2);
        on6 on6Var = this.w;
        if (on6Var.getVisibility() != 8) {
            if (z) {
                f = 8.0f;
            } else {
                f = 16.0f;
            }
            on6Var.setLayoutParams(b1f.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, f));
            on6Var.requestLayout();
        }
    }

    public final void q() {
        String str;
        String a0;
        int currentTimeMillis = (int) (this.I - (System.currentTimeMillis() / 1000));
        int i = this.I;
        zb zbVar = this.r;
        if (i > 0 && currentTimeMillis > 0) {
            int i2 = currentTimeMillis / 86400;
            int i3 = currentTimeMillis % 86400;
            int i4 = i3 / 3600;
            int i5 = i3 % 3600;
            int i6 = i5 / 60;
            int i7 = i5 % 60;
            if (i4 >= 16) {
                i2++;
            }
            if (i2 != 0) {
                a0 = jh6.a0(null, null, 2131748461, jh6.G(i2, "Days", new Object[0]));
            } else {
                if (i4 == 0) {
                    str = "";
                } else {
                    str = String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4));
                }
                StringBuilder sb = new StringBuilder(str);
                Locale locale = Locale.ROOT;
                sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
                sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
                a0 = jh6.a0(null, null, 2131748461, sb.toString());
            }
            String a02 = jh6.a0(null, null, 2131748460, a0);
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
            int indexOf = a02.indexOf(42);
            int lastIndexOf = a02.lastIndexOf(42);
            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
                valueOf.setSpan(new pr4(jwb.q6, this.a0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
            }
            zbVar.setText(valueOf);
            am.g3(this.V, 1000L);
            return;
        }
        zbVar.setVisibility(0);
        zbVar.setText(jh6.M0(2131748458, null));
        am.g3(new tk6(this, (byte) 0), 1000L);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(jwb.x0(null, jwb.G6, false));
        int i = jwb.D6;
        this.c.setTextColor(jwb.x0(null, i, false));
        int i2 = jwb.q6;
        this.d.setTextColor(jwb.x0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(jwb.x0(null, i2, false));
        this.n.setTextColor(jwb.x0(null, i2, false));
        this.r.setTextColor(jwb.x0(null, i, false));
        this.s.setTextColor(jwb.x0(null, jwb.q7, false));
        this.a.invalidate();
    }
}
