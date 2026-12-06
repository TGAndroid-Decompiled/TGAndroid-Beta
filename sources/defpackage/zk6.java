package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class zk6 implements RequestDelegate {
    public final byte a;
    public final ll6 b;
    public final TLRPC.TL_auth_signIn c;

    public zk6(ll6 ll6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = ll6Var;
        this.c = tL_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final ll6 ll6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b = r5;
                        TLRPC.TL_auth_signIn tL_auth_signIn2 = tL_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final ll6 ll6Var2 = ll6Var;
                        switch (b) {
                            case 0:
                                byte b2 = ll6Var2.i0;
                                im6 im6Var = ll6Var2.v0;
                                ll6Var2.x(false);
                                if (tL_error2 == null) {
                                    ll6Var2.g0 = false;
                                    im6Var.K1(false, true);
                                    ll6Var2.t();
                                    ll6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            im6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ll6Var2.d);
                                        bundle.putString("phoneHash", ll6Var2.c);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        ll6Var2.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle2 = bundle;
                                                ll6 ll6Var3 = ll6Var2;
                                                switch (b3) {
                                                    case 0:
                                                        ll6Var3.v0.J1(5, true, bundle2, false);
                                                        return;
                                                    default:
                                                        ll6Var3.v0.J1(6, true, bundle2, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        ll6Var2.o(new j86(ll6Var2, tLObject2, (byte) 22));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    ll6Var2.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) im6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new zk6(ll6Var2, tL_auth_signIn2, (byte) 1), 10);
                                        ll6Var2.t();
                                        ll6Var2.s();
                                    } else {
                                        ll6Var2.g0 = false;
                                        im6Var.K1(false, true);
                                        if ((b2 == 3 && ((i3 = ll6Var2.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = ll6Var2.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = ll6Var2.j0) == 2 || i == 17 || i == 16)))) {
                                            ll6Var2.r();
                                        }
                                        if (b2 == 15) {
                                            yt7.e().a(ll6Var2, 263);
                                        } else if (b2 == 2) {
                                            ul.A3(true);
                                            yt7.e().a(ll6Var2, 263);
                                        } else if (b2 == 3) {
                                            ul.z3(true);
                                            yt7.e().a(ll6Var2, 264);
                                            ul.e3(new no3((byte) 29));
                                        }
                                        ll6Var2.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131748926, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    ll6Var2.c(true);
                                                    im6Var.J1(0, true, null, true);
                                                    im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131750640, "FloodWait"));
                                                } else {
                                                    im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751063, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                ll6Var2.w();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                vl2 vl2Var = ll6Var2.f;
                                                jm2[] jm2VarArr = vl2Var.f;
                                                if (i5 < jm2VarArr.length) {
                                                    jm2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    vl2Var.e = false;
                                                    jm2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    ul.U();
                                    ul.z3(false);
                                    return;
                                }
                                return;
                            default:
                                ll6Var2.g0 = false;
                                im6 im6Var2 = ll6Var2.v0;
                                im6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        xj.u0(im6Var2.getParentActivity(), fg6.M0(2131743417, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", ll6Var2.d);
                                    bundle2.putString("phoneHash", ll6Var2.c);
                                    bundle2.putString("code", tL_auth_signIn2.phone_code);
                                    ll6Var2.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            ll6 ll6Var3 = ll6Var2;
                                            switch (b3) {
                                                case 0:
                                                    ll6Var3.v0.J1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    ll6Var3.v0.J1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                im6Var2.z1(fg6.M0(2131745743, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final ll6 ll6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b = r5;
                        TLRPC.TL_auth_signIn tL_auth_signIn22 = tL_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final ll6 ll6Var22 = ll6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = ll6Var22.i0;
                                im6 im6Var = ll6Var22.v0;
                                ll6Var22.x(false);
                                if (tL_error2 == null) {
                                    ll6Var22.g0 = false;
                                    im6Var.K1(false, true);
                                    ll6Var22.t();
                                    ll6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            im6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ll6Var22.d);
                                        bundle.putString("phoneHash", ll6Var22.c);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        ll6Var22.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle22 = bundle;
                                                ll6 ll6Var3 = ll6Var22;
                                                switch (b3) {
                                                    case 0:
                                                        ll6Var3.v0.J1(5, true, bundle22, false);
                                                        return;
                                                    default:
                                                        ll6Var3.v0.J1(6, true, bundle22, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        ll6Var22.o(new j86(ll6Var22, tLObject2, (byte) 22));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    ll6Var22.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) im6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new zk6(ll6Var22, tL_auth_signIn22, (byte) 1), 10);
                                        ll6Var22.t();
                                        ll6Var22.s();
                                    } else {
                                        ll6Var22.g0 = false;
                                        im6Var.K1(false, true);
                                        if ((b2 == 3 && ((i3 = ll6Var22.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = ll6Var22.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = ll6Var22.j0) == 2 || i == 17 || i == 16)))) {
                                            ll6Var22.r();
                                        }
                                        if (b2 == 15) {
                                            yt7.e().a(ll6Var22, 263);
                                        } else if (b2 == 2) {
                                            ul.A3(true);
                                            yt7.e().a(ll6Var22, 263);
                                        } else if (b2 == 3) {
                                            ul.z3(true);
                                            yt7.e().a(ll6Var22, 264);
                                            ul.e3(new no3((byte) 29));
                                        }
                                        ll6Var22.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131748926, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    ll6Var22.c(true);
                                                    im6Var.J1(0, true, null, true);
                                                    im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131750640, "FloodWait"));
                                                } else {
                                                    im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751063, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                ll6Var22.w();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                vl2 vl2Var = ll6Var22.f;
                                                jm2[] jm2VarArr = vl2Var.f;
                                                if (i5 < jm2VarArr.length) {
                                                    jm2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    vl2Var.e = false;
                                                    jm2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    ul.U();
                                    ul.z3(false);
                                    return;
                                }
                                return;
                            default:
                                ll6Var22.g0 = false;
                                im6 im6Var2 = ll6Var22.v0;
                                im6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        xj.u0(im6Var2.getParentActivity(), fg6.M0(2131743417, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", ll6Var22.d);
                                    bundle2.putString("phoneHash", ll6Var22.c);
                                    bundle2.putString("code", tL_auth_signIn22.phone_code);
                                    ll6Var22.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            ll6 ll6Var3 = ll6Var22;
                                            switch (b3) {
                                                case 0:
                                                    ll6Var3.v0.J1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    ll6Var3.v0.J1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                im6Var2.z1(fg6.M0(2131745743, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
