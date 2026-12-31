package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class wi6 implements Runnable {
    public final byte a = 0;
    public final ej6 b;
    public final jxb c;
    public final TLObject d;
    public final String e;

    public wi6(ej6 ej6Var, jxb jxbVar, String str, TLObject tLObject) {
        this.b = ej6Var;
        this.c = jxbVar;
        this.e = str;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        String str = this.e;
        TLObject tLObject = this.d;
        jxb jxbVar = this.c;
        final ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                cj6 cj6Var = ej6Var.a;
                tl6 tl6Var = ej6Var.d0;
                tl6Var.O1(false, true);
                if (jxbVar == null) {
                    ej6Var.I = false;
                    tl6Var.b2(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", ej6Var.M);
                    bundle.putString("ephone", ej6Var.N);
                    bundle.putString("phoneFormated", ej6Var.P);
                    bundle.putString("phoneHash", ej6Var.Q);
                    bundle.putString("code", str);
                    if (tLObject instanceof ggd) {
                        ggd ggdVar = (ggd) tLObject;
                        tl6Var.v0 = ggdVar.sim_check_required;
                        okd okdVar = ggdVar.terms_of_service;
                        if (okdVar != null) {
                            tl6Var.y0 = okdVar;
                        }
                        ej6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                ej6 ej6Var2 = ej6Var;
                                switch (b2) {
                                    case 0:
                                        ej6Var2.d0.a2(5, true, bundle2, false);
                                        return;
                                    default:
                                        ej6Var2.d0.a2(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        ej6Var.n(new vv5(ej6Var, tLObject, bundle, (byte) 29));
                    }
                } else if (jxbVar.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TLMethod<?> tLMethod = new TLMethod<>();
                    i = ((e) tl6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new vi6(ej6Var, str, (byte) 1), 10);
                } else {
                    ej6Var.I = false;
                    tl6Var.b2(false, true);
                    if (jxbVar.text.contains("EMAIL_ADDRESS_INVALID")) {
                        tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751127, null));
                    } else if (jxbVar.text.contains("PHONE_NUMBER_INVALID")) {
                        tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131748821, "InvalidPhoneNumber"));
                    } else if (!jxbVar.text.contains("CODE_EMPTY") && !jxbVar.text.contains("CODE_INVALID") && !jxbVar.text.contains("EMAIL_CODE_INVALID") && !jxbVar.text.contains("PHONE_CODE_INVALID")) {
                        if (jxbVar.text.contains("EMAIL_NOT_ALLOWED")) {
                            tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751123, null));
                        } else if (jxbVar.text.contains("EMAIL_TOKEN_INVALID")) {
                            tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751120, null));
                        } else if (jxbVar.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            tl6Var.a2(0, true, null, true);
                            tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, "CodeExpired"));
                        } else if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                            tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131750605, "FloodWait"));
                        } else {
                            tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751028, "ErrorOccurred") + "\n" + jxbVar.text);
                        }
                    } else {
                        yi6 yi6Var = ej6Var.W;
                        dj6 dj6Var = ej6Var.U;
                        try {
                            cj6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            vk2[] vk2VarArr = cj6Var.f;
                            if (i2 < vk2VarArr.length) {
                                vk2VarArr[i2].setText("");
                                cj6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (dj6Var.getCurrentView() == ej6Var.e) {
                                    dj6Var.showNext();
                                    pm.Y3(ej6Var.h, false, 1.0f, true, true);
                                }
                                cj6Var.f[0].requestFocus();
                                pm.F3(10.0f, cj6Var, new yi6(ej6Var, (byte) 3));
                                ej6Var.removeCallbacks(yi6Var);
                                ej6Var.postDelayed(yi6Var, 5000L);
                                ej6Var.V = true;
                            }
                        }
                    }
                    if (cj6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            vk2[] vk2VarArr2 = cj6Var.f;
                            if (i3 < vk2VarArr2.length) {
                                vk2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                vk2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    cj6Var.e = false;
                }
                ej6Var.J = null;
                return;
            default:
                ej6Var.I = false;
                tl6 tl6Var2 = ej6Var.d0;
                tl6Var2.b2(false, true);
                if (jxbVar == null) {
                    led ledVar = (led) tLObject;
                    if (!TwoStepVerificationActivity.i0(ledVar, true)) {
                        sk.u0(tl6Var2.getParentActivity(), rf6.M0(2131743233, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(ledVar.getObjectSize());
                    ledVar.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", ej6Var.P);
                    bundle2.putString("phoneHash", ej6Var.Q);
                    bundle2.putString("code", str);
                    ej6Var.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            ej6 ej6Var2 = ej6Var;
                            switch (b2) {
                                case 0:
                                    ej6Var2.d0.a2(5, true, bundle22, false);
                                    return;
                                default:
                                    ej6Var2.d0.a2(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                tl6Var2.P1(rf6.M0(2131745599, null), jxbVar.text);
                return;
        }
    }

    public wi6(ej6 ej6Var, jxb jxbVar, TLObject tLObject, String str) {
        this.b = ej6Var;
        this.c = jxbVar;
        this.d = tLObject;
        this.e = str;
    }
}
