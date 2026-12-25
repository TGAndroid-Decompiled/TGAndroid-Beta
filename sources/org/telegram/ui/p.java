package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import j$.util.Objects;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_confirmPasswordEmail;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_account_getTmpPassword;
import org.telegram.tlgen.TLMethod_account_resendPasswordEmail;
import org.telegram.tlgen.TLMethod_account_updatePasswordSettings;
import org.telegram.tlgen.TLMethod_payments_clearSavedInfo;
import org.telegram.tlgen.TLMethod_payments_getPaymentReceipt;
import org.telegram.tlgen.TLMethod_payments_sendPaymentForm;
import org.telegram.tlgen.TLMethod_payments_validateRequestedInfo;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class p extends org.telegram.ui.ActionBar.e implements r28 {
    public static final List k1 = Arrays.asList("http", "https");
    public static final List l1 = Collections.singletonList("tg");
    public String A0;
    public String B0;
    public TLRPC.TL_paymentSavedCredentialsCard C0;
    public boolean D0;
    public c33 E0;
    public String F0;
    public TLRPC.PaymentForm G0;
    public boolean H;
    public final TLRPC.PaymentReceipt H0;
    public ScrollView I;
    public TLRPC.TL_payments_validatedRequestedInfo I0;
    public boolean J;
    public TLRPC.TL_paymentFormMethod J0;
    public boolean K;
    public TLRPC.TL_shippingOption K0;
    public TextView L;
    public Long L0;
    public final tr5[] M;
    public TLMethod_payments_validateRequestedInfo M0;
    public final ArrayList N;
    public TLRPC.TL_inputPaymentCredentialsGooglePay N0;
    public final qua[] O;
    public String O0;
    public a4c P;
    public String P0;
    public final m4c[] Q;
    public JSONObject Q0;
    public final u5c[] R;
    public qh7 R0;
    public FrameLayout S;
    public String S0;
    public FrameLayout T;
    public boolean T0;
    public LinearLayout U;
    public boolean U0;
    public y4c V;
    public String[] V0;
    public g14 W;
    public boolean W0;
    public ui8 X;
    public boolean X0;
    public TextView Y;
    public boolean Y0;
    public tm9 Z;
    public boolean Z0;
    public final ArrayList a;
    public si8 a0;
    public boolean a1;
    public final HashMap b;
    public wi8 b0;
    public boolean b1;
    public final HashMap c;
    public final h4c[] c0;
    public z6c c1;
    public final HashMap d;
    public float d0;
    public vi8 d1;
    public fj4 e;
    public TL_account.Password e0;
    public boolean e1;
    public EditTextBoldCursor[] f;
    public boolean f0;
    public TLRPC.InputInvoice f1;
    public int g0;
    public cxc g1;
    public cj9[] h;
    public th8 h0;
    public cxc h1;
    public boolean i0;
    public a52 i1;
    public p j0;
    public int j1;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public t7 n;
    public String n0;
    public boolean o0;
    public TLRPC.User p0;
    public boolean q0;
    public s13 r;
    public boolean r0;
    public s13 s;
    public boolean s0;
    public String t0;
    public String u0;
    public org.telegram.ui.ActionBar.e v0;
    public AnimatorSet w;
    public bi8 w0;
    public WebView x;
    public ArrayList x0;
    public String y;
    public byte y0;
    public boolean z0;

    public p(TLRPC.PaymentReceipt paymentReceipt) {
        super(null);
        TLMethod_payments_validateRequestedInfo tLMethod_payments_validateRequestedInfo;
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new tr5[3];
        this.N = new ArrayList();
        this.O = new qua[3];
        this.Q = new m4c[3];
        this.R = new u5c[2];
        this.c0 = new h4c[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.y0 = (byte) 5;
        TLRPC.PaymentForm paymentForm = new TLRPC.PaymentForm();
        this.G0 = paymentForm;
        this.H0 = paymentReceipt;
        paymentForm.bot_id = paymentReceipt.bot_id;
        paymentForm.invoice = paymentReceipt.invoice;
        paymentForm.provider_id = paymentReceipt.provider_id;
        paymentForm.users = paymentReceipt.users;
        this.K0 = paymentReceipt.shipping;
        long j = paymentReceipt.tip_amount;
        if (j != 0) {
            this.L0 = Long.valueOf(j);
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(paymentReceipt.bot_id));
        this.p0 = b2;
        if (b2 != null) {
            this.t0 = b2.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = paymentReceipt.title;
        if (paymentReceipt.info != null) {
            this.M0 = new TLMethod_payments_validateRequestedInfo();
            if (this.R0 != null) {
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = getMessagesController().n1(paymentReceipt.bot_id);
                tLMethod_payments_validateRequestedInfo = this.M0;
                tLMethod_payments_validateRequestedInfo.invoice = tL_inputInvoiceMessage;
            } else {
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                tL_inputInvoiceSlug.slug = this.S0;
                tLMethod_payments_validateRequestedInfo = this.M0;
                tLMethod_payments_validateRequestedInfo.invoice = tL_inputInvoiceSlug;
            }
            tLMethod_payments_validateRequestedInfo.info = paymentReceipt.info;
        }
        this.B0 = paymentReceipt.credentials_title;
    }

    public static JSONObject k0() {
        List asList = Arrays.asList("AMEX", "DISCOVER", "JCB", "MASTERCARD", "VISA");
        List asList2 = Arrays.asList("PAN_ONLY", "CRYPTOGRAM_3DS");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "CARD");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("allowedAuthMethods", new JSONArray((Collection) asList2));
        jSONObject2.put("allowedCardNetworks", new JSONArray((Collection) asList));
        jSONObject.put("parameters", jSONObject2);
        return jSONObject;
    }

    public final void A0(TLObject tLObject) {
        org.telegram.ui.ActionBar.e R;
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            eib.v1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.c1);
        } else if ((tLObject instanceof TLRPC.PaymentReceipt) && (R = LaunchActivity.R()) != 0) {
            ?? obj = new Object();
            obj.a = true;
            p pVar = new p((TLRPC.PaymentReceipt) tLObject);
            pVar.g1 = this.g1;
            pVar.h1 = this.h1;
            R.showAsSheet(pVar, obj);
        }
    }

    public final void B0(u51 u51Var, boolean z, TLRPC.Message message) {
        u51Var.b();
        if (z) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                T.presentFragment(wx1.na(message.id, qh7.E0(message)));
                return;
            }
            return;
        }
        TLMethod_payments_getPaymentReceipt tLMethod_payments_getPaymentReceipt = new TLMethod_payments_getPaymentReceipt();
        tLMethod_payments_getPaymentReceipt.msg_id = message.id;
        tLMethod_payments_getPaymentReceipt.peer = cq7.w1(this.currentAccount).q1(message.peer_id);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_payments_getPaymentReceipt, new sh8(this, (byte) 3), 2);
    }

    public final void C0(TLRPC.TL_error tL_error, TLMethod_payments_sendPaymentForm tLMethod_payments_sendPaymentForm) {
        el.c0(this.currentAccount, tL_error, this, tLMethod_payments_sendPaymentForm, new Object[0]);
        R0(false);
        V0(false, false);
        this.e1 = true;
        this.j1 = 4;
        vi8 vi8Var = this.d1;
        if (vi8Var != null) {
            vi8Var.c(4);
        }
    }

    public final void D0(TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo) {
        int i;
        this.I0 = tL_payments_validatedRequestedInfo;
        if (this.G0.saved_info != null && !this.X0) {
            TLMethod_payments_clearSavedInfo tLMethod_payments_clearSavedInfo = new TLMethod_payments_clearSavedInfo();
            tLMethod_payments_clearSavedInfo.info = true;
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
            jj2 jj2Var = new jj2((byte) 0);
            if (this.a1) {
                i = 8;
            } else {
                i = 0;
            }
            connectionsManager.sendRequest(tLMethod_payments_clearSavedInfo, jj2Var, i);
        }
        p0();
        R0(false);
        V0(true, false);
    }

    public final void E0(TLObject tLObject, TLRPC.TL_error tL_error) {
        R0(false);
        V0(true, false);
        if (tL_error != null) {
            String str = tL_error.text;
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case -2092780146:
                    if (str.equals("ADDRESS_CITY_INVALID")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1623547228:
                    if (str.equals("ADDRESS_STREET_LINE1_INVALID")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1224177757:
                    if (str.equals("ADDRESS_COUNTRY_INVALID")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1031752045:
                    if (str.equals("REQ_INFO_NAME_INVALID")) {
                        c = 3;
                        break;
                    }
                    break;
                case -274035920:
                    if (str.equals("ADDRESS_POSTCODE_INVALID")) {
                        c = 4;
                        break;
                    }
                    break;
                case 417441502:
                    if (str.equals("ADDRESS_STATE_INVALID")) {
                        c = 5;
                        break;
                    }
                    break;
                case 708423542:
                    if (str.equals("REQ_INFO_PHONE_INVALID")) {
                        c = 6;
                        break;
                    }
                    break;
                case 863965605:
                    if (str.equals("ADDRESS_STREET_LINE2_INVALID")) {
                        c = 7;
                        break;
                    }
                    break;
                case 889106340:
                    if (str.equals("REQ_INFO_EMAIL_INVALID")) {
                        c = '\b';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    S0(2);
                    return;
                case 1:
                    S0(0);
                    return;
                case 2:
                    S0(4);
                    return;
                case 3:
                    S0(6);
                    return;
                case 4:
                    S0(5);
                    return;
                case 5:
                    S0(3);
                    return;
                case 6:
                    S0(9);
                    return;
                case 7:
                    S0(1);
                    return;
                case '\b':
                    S0(7);
                    return;
                default:
                    el.c0(this.currentAccount, tL_error, this, tLObject, new Object[0]);
                    return;
            }
        }
    }

    public final void F0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, String str) {
        String G;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new tb1((byte) 8, this, z), 8);
            return;
        }
        V0(true, false);
        if (z) {
            TL_account.Password password = this.e0;
            password.has_password = false;
            password.current_algo = null;
            this.X.a(password);
            finishFragment();
        } else if (tL_error == null) {
            if ((tLObject instanceof TLRPC.TL_boolTrue) && getParentActivity() != null) {
                p0();
            }
        } else if (!tL_error.text.equals("EMAIL_UNCONFIRMED") && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if (tL_error.text.equals("EMAIL_INVALID")) {
                T0(uo6.M0(2131689472, null), uo6.M0(2131747010, null));
            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = uo6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = uo6.G(intValue / 60, "Minutes", new Object[0]);
                }
                T0(uo6.M0(2131689472, null), uo6.a0("FloodWaitTime", null, 2131750604, G));
            } else {
                T0(uo6.M0(2131689472, null), tL_error.text);
            }
        } else {
            this.g0 = Utilities.z(tL_error.text).intValue();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(uo6.M0(2131747396, null), new tu6(this, str, (byte) 20));
            String M0 = uo6.M0(2131742167, null);
            ef efVar = alertDialog$Builder.a;
            efVar.X = M0;
            efVar.V = uo6.M0(2131742168, null);
            Dialog showDialog = showDialog(efVar);
            if (showDialog != null) {
                showDialog.setCanceledOnTouchOutside(false);
                showDialog.setCancelable(false);
            }
        }
    }

    public final void G0(boolean z, String str, String str2, TLMethod_account_updatePasswordSettings tLMethod_account_updatePasswordSettings) {
        am1 am1Var = new am1(this, z, str, (byte) 13);
        if (!z) {
            byte[] k12 = cn.k1(str2);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.e0.new_algo;
            if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                tLMethod_account_updatePasswordSettings.new_settings.new_password_hash = e9a.b(k12, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                if (tLMethod_account_updatePasswordSettings.new_settings.new_password_hash == null) {
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    tL_error.text = "ALGO_INVALID";
                    am1Var.run(null, tL_error);
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_updatePasswordSettings, am1Var, 10);
                return;
            }
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "PASSWORD_HASH_INVALID";
            am1Var.run(null, tL_error2);
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_updatePasswordSettings, am1Var, 10);
    }

    public final void H0(TLRPC.TL_error tL_error, TLMethod tLMethod) {
        R0(false);
        V0(true, false);
        if (tL_error != null) {
            el.c0(this.currentAccount, tL_error, this, tLMethod, new Object[0]);
        }
    }

    public final void I0() {
        if (this.i0) {
            return;
        }
        this.i0 = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new sh8(this, (byte) 1), 10);
    }

    public final boolean J0(dx5 dx5Var, Activity activity) {
        int i = 0;
        if (this.f1 != null) {
            if (dx5Var != null) {
                ArrayList arrayList = new ArrayList(dx5Var.getFragmentStack());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) obj;
                    if (eVar instanceof p) {
                        eVar.removeSelfFromStack();
                    }
                }
                return true;
            }
            return false;
        }
        String str = this.p0.username;
        if (((str != null && str.equalsIgnoreCase(getMessagesController().r4.T0.f) && this.S0 == null) || (this.S0 != null && getMessagesController().r4.V0.f != null && Objects.equals(this.S0, getMessagesController().r4.V0.f))) && dx5Var != null) {
            ArrayList arrayList2 = new ArrayList(dx5Var.getFragmentStack());
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj2;
                if ((eVar2 instanceof wx1) || (eVar2 instanceof PremiumPreviewFragment)) {
                    eVar2.removeSelfFromStack();
                }
            }
            PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, null);
            premiumPreviewFragment.t0 = true;
            ((ActionBarLayout) dx5Var).T(premiumPreviewFragment, !isFinishing());
            if (activity instanceof LaunchActivity) {
                try {
                    this.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                ((LaunchActivity) activity).z0.c(false);
            }
            return true;
        }
        return false;
    }

    public final void K0(org.telegram.ui.ActionBar.e eVar) {
        cn.x1(this.fragmentView);
        if (eVar instanceof p) {
            p pVar = (p) eVar;
            pVar.d1 = this.d1;
            pVar.c1 = this.c1;
            pVar.b1 = this.b1;
            pVar.C0 = this.C0;
        }
    }

    public final void L0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.p.L0():void");
    }

    public final void M0() {
        long j;
        String str;
        if (this.U0) {
            return;
        }
        int i = 0;
        V0(false, true);
        TLMethod_payments_sendPaymentForm tLMethod_payments_sendPaymentForm = new TLMethod_payments_sendPaymentForm();
        TLRPC.InputInvoice inputInvoice = this.f1;
        if (inputInvoice != null) {
            tLMethod_payments_sendPaymentForm.invoice = inputInvoice;
        } else if (this.R0 != null) {
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = getMessagesController().q1(this.R0.k.peer_id);
            tL_inputInvoiceMessage.msg_id = this.R0.i1();
            tLMethod_payments_sendPaymentForm.invoice = tL_inputInvoiceMessage;
        } else {
            TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
            tL_inputInvoiceSlug.slug = this.S0;
            tLMethod_payments_sendPaymentForm.invoice = tL_inputInvoiceSlug;
        }
        tLMethod_payments_sendPaymentForm.form_id = this.G0.form_id;
        if (yuc.h(this.currentAccount).y != null && this.C0 != null) {
            TLRPC.TL_inputPaymentCredentialsSaved tL_inputPaymentCredentialsSaved = new TLRPC.TL_inputPaymentCredentialsSaved();
            tLMethod_payments_sendPaymentForm.credentials = tL_inputPaymentCredentialsSaved;
            tL_inputPaymentCredentialsSaved.id = this.C0.id;
            tL_inputPaymentCredentialsSaved.tmp_password = yuc.h(this.currentAccount).y.tmp_password;
        } else {
            TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay = this.N0;
            if (tL_inputPaymentCredentialsGooglePay != null) {
                tLMethod_payments_sendPaymentForm.credentials = tL_inputPaymentCredentialsGooglePay;
            } else {
                TLRPC.TL_inputPaymentCredentials tL_inputPaymentCredentials = new TLRPC.TL_inputPaymentCredentials();
                tLMethod_payments_sendPaymentForm.credentials = tL_inputPaymentCredentials;
                tL_inputPaymentCredentials.save = this.Y0;
                tL_inputPaymentCredentials.data = new TLRPC.TL_dataJSON();
                tLMethod_payments_sendPaymentForm.credentials.data.data = this.A0;
            }
        }
        TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo = this.I0;
        if (tL_payments_validatedRequestedInfo != null && (str = tL_payments_validatedRequestedInfo.id) != null) {
            tLMethod_payments_sendPaymentForm.requested_info_id = str;
            tLMethod_payments_sendPaymentForm.flags |= 1;
        }
        TLRPC.TL_shippingOption tL_shippingOption = this.K0;
        if (tL_shippingOption != null) {
            tLMethod_payments_sendPaymentForm.shipping_option_id = tL_shippingOption.id;
            tLMethod_payments_sendPaymentForm.flags |= 2;
        }
        if ((this.G0.invoice.flags & 256) != 0) {
            Long l = this.L0;
            if (l != null) {
                j = l.longValue();
            } else {
                j = 0;
            }
            tLMethod_payments_sendPaymentForm.tip_amount = j;
            tLMethod_payments_sendPaymentForm.flags |= 4;
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
        ao7 ao7Var = new ao7(this, tLMethod_payments_sendPaymentForm, (byte) 7);
        if (this.a1) {
            i = 8;
        }
        connectionsManager.sendRequest(tLMethod_payments_sendPaymentForm, ao7Var, i | 2);
    }

    public final void N0() {
        TLMethod_payments_validateRequestedInfo tLMethod_payments_validateRequestedInfo;
        if (this.U0) {
            return;
        }
        V0(true, true);
        TLMethod_payments_validateRequestedInfo tLMethod_payments_validateRequestedInfo2 = new TLMethod_payments_validateRequestedInfo();
        this.M0 = tLMethod_payments_validateRequestedInfo2;
        TLRPC.InputInvoice inputInvoice = this.f1;
        if (inputInvoice != null) {
            tLMethod_payments_validateRequestedInfo2.invoice = inputInvoice;
        } else {
            if (this.R0 != null) {
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = getMessagesController().q1(this.R0.k.peer_id);
                tL_inputInvoiceMessage.msg_id = this.R0.i1();
                tLMethod_payments_validateRequestedInfo = this.M0;
                tLMethod_payments_validateRequestedInfo.invoice = tL_inputInvoiceMessage;
            } else {
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                tL_inputInvoiceSlug.slug = this.S0;
                tLMethod_payments_validateRequestedInfo = this.M0;
                tLMethod_payments_validateRequestedInfo.invoice = tL_inputInvoiceSlug;
            }
            tLMethod_payments_validateRequestedInfo2 = tLMethod_payments_validateRequestedInfo;
        }
        tLMethod_payments_validateRequestedInfo2.save = this.X0;
        tLMethod_payments_validateRequestedInfo2.info = new TLRPC.TL_paymentRequestedInfo();
        if (this.G0.invoice.name_requested) {
            this.M0.info.name = this.f[6].getText().toString();
            this.M0.info.flags |= 1;
        }
        int i = 8;
        if (this.G0.invoice.phone_requested) {
            this.M0.info.phone = "+" + this.f[8].getText().toString() + this.f[9].getText().toString();
            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo = this.M0.info;
            tL_paymentRequestedInfo.flags = tL_paymentRequestedInfo.flags | 2;
        }
        if (this.G0.invoice.email_requested) {
            this.M0.info.email = this.f[7].getText().toString().trim();
            this.M0.info.flags |= 4;
        }
        if (this.G0.invoice.shipping_address_requested) {
            this.M0.info.shipping_address = new TLRPC.TL_postAddress();
            this.M0.info.shipping_address.street_line1 = this.f[0].getText().toString();
            this.M0.info.shipping_address.street_line2 = this.f[1].getText().toString();
            this.M0.info.shipping_address.city = this.f[2].getText().toString();
            this.M0.info.shipping_address.state = this.f[3].getText().toString();
            TLRPC.TL_postAddress tL_postAddress = this.M0.info.shipping_address;
            String str = this.F0;
            if (str == null) {
                str = "";
            }
            tL_postAddress.country_iso2 = str;
            tL_postAddress.post_code = this.f[5].getText().toString();
            this.M0.info.flags |= 8;
        }
        TLMethod_payments_validateRequestedInfo tLMethod_payments_validateRequestedInfo3 = this.M0;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
        TLMethod_payments_validateRequestedInfo tLMethod_payments_validateRequestedInfo4 = this.M0;
        ao7 ao7Var = new ao7(this, tLMethod_payments_validateRequestedInfo3, (byte) 6);
        if (!this.a1) {
            i = 0;
        }
        connectionsManager.sendRequest(tLMethod_payments_validateRequestedInfo4, ao7Var, i | 2);
    }

    public final void O0(boolean z) {
        String obj;
        String str;
        if (!z && this.W.getVisibility() == 0) {
            String text = this.W.getText();
            if (text.length() == 0) {
                g14 g14Var = this.W;
                try {
                    g14Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                cn.E3(2.5f, g14Var, null);
                return;
            }
            V0(true, true);
            TLMethod_account_confirmPasswordEmail tLMethod_account_confirmPasswordEmail = new TLMethod_account_confirmPasswordEmail();
            tLMethod_account_confirmPasswordEmail.code = text;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_confirmPasswordEmail, new sh8(this, (byte) 2), 10);
            return;
        }
        TLMethod_account_updatePasswordSettings tLMethod_account_updatePasswordSettings = new TLMethod_account_updatePasswordSettings();
        if (z) {
            this.n.setVisibility(0);
            TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
            tLMethod_account_updatePasswordSettings.new_settings = passwordinputsettings;
            passwordinputsettings.flags = 2;
            passwordinputsettings.email = "";
            tLMethod_account_updatePasswordSettings.password = new TLRPC.TL_inputCheckPasswordEmpty();
            str = null;
            obj = null;
        } else {
            obj = this.f[0].getText().toString();
            if (TextUtils.isEmpty(obj)) {
                S0(0);
                return;
            } else if (!obj.equals(this.f[1].getText().toString())) {
                try {
                    Toast.makeText(getParentActivity(), uo6.M0(2131747011, null), 0).show();
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                S0(1);
                return;
            } else {
                String obj2 = this.f[2].getText().toString();
                if (obj2.length() < 3) {
                    S0(2);
                    return;
                }
                int lastIndexOf = obj2.lastIndexOf(46);
                int lastIndexOf2 = obj2.lastIndexOf(64);
                if (lastIndexOf2 >= 0 && lastIndexOf >= lastIndexOf2) {
                    tLMethod_account_updatePasswordSettings.password = new TLRPC.TL_inputCheckPasswordEmpty();
                    TL_account.passwordInputSettings passwordinputsettings2 = new TL_account.passwordInputSettings();
                    tLMethod_account_updatePasswordSettings.new_settings = passwordinputsettings2;
                    int i = passwordinputsettings2.flags;
                    passwordinputsettings2.flags = i | 1;
                    passwordinputsettings2.hint = "";
                    passwordinputsettings2.new_algo = this.e0.new_algo;
                    passwordinputsettings2.flags = i | 3;
                    passwordinputsettings2.email = obj2.trim();
                    str = obj2;
                } else {
                    S0(2);
                    return;
                }
            }
        }
        V0(true, true);
        Utilities.e.b(new bo7(this, z, str, obj, tLMethod_account_updatePasswordSettings, (byte) 15));
    }

    public final void P0(TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo) {
        int i;
        int i2;
        int i3;
        boolean z;
        TLRPC.TL_postAddress tL_postAddress = tL_paymentRequestedInfo.shipping_address;
        boolean z2 = true;
        h4c[] h4cVarArr = this.c0;
        if (tL_postAddress != null) {
            String str = tL_postAddress.street_line1;
            String str2 = tL_postAddress.street_line2;
            String str3 = tL_postAddress.city;
            String str4 = tL_postAddress.state;
            String str5 = tL_postAddress.country_iso2;
            String str6 = tL_postAddress.post_code;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" ");
            sb.append(str2);
            sb.append(", ");
            sb.append(str3);
            jz6.w(sb, ", ", str4, ", ", str5);
            h4cVarArr[2].b(2131232287, y50.k(sb, ", ", str6), uo6.M0(2131746946, null), true);
        }
        h4c h4cVar = h4cVarArr[2];
        int i4 = 8;
        if (tL_paymentRequestedInfo.shipping_address != null) {
            i = 0;
        } else {
            i = 8;
        }
        h4cVar.setVisibility(i);
        String str7 = tL_paymentRequestedInfo.name;
        if (str7 != null) {
            h4cVarArr[3].b(2131232115, str7, uo6.M0(2131746977, null), true);
        }
        h4c h4cVar2 = h4cVarArr[3];
        if (tL_paymentRequestedInfo.name != null) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        h4cVar2.setVisibility(i2);
        if (tL_paymentRequestedInfo.phone != null) {
            h4c h4cVar3 = h4cVarArr[4];
            String f = an8.g().f(tL_paymentRequestedInfo.phone);
            String M0 = uo6.M0(2131746975, null);
            if (tL_paymentRequestedInfo.email == null && this.K0 == null) {
                z = false;
            } else {
                z = true;
            }
            h4cVar3.b(2131232098, f, M0, z);
        }
        h4c h4cVar4 = h4cVarArr[4];
        if (tL_paymentRequestedInfo.phone != null) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        h4cVar4.setVisibility(i3);
        String str8 = tL_paymentRequestedInfo.email;
        if (str8 != null) {
            h4c h4cVar5 = h4cVarArr[5];
            String M02 = uo6.M0(2131746980, null);
            if (this.K0 == null) {
                z2 = false;
            }
            h4cVar5.b(2131232237, str8, M02, z2);
        }
        h4c h4cVar6 = h4cVarArr[5];
        if (tL_paymentRequestedInfo.email != null) {
            i4 = 0;
        }
        h4cVar6.setVisibility(i4);
    }

    public final void Q0(TL_account.Password password) {
        boolean z;
        if (password != null && password.has_password) {
            if (getParentActivity() == null) {
                return;
            }
            p0();
            return;
        }
        this.e0 = password;
        if (password != null && !TextUtils.isEmpty(password.email_unconfirmed_pattern)) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        X0();
    }

    public final void R0(boolean z) {
        this.T0 = z;
        this.K = !z;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getBackButton() != null) {
            this.actionBar.getBackButton().setEnabled(!this.T0);
        }
        h4c h4cVar = this.c0[0];
        if (h4cVar != null) {
            h4cVar.setEnabled(!this.T0);
        }
    }

    public final void S0(int i) {
        EditTextBoldCursor editTextBoldCursor = this.f[i];
        try {
            editTextBoldCursor.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        cn.E3(2.5f, editTextBoldCursor, null);
    }

    public final void T0(String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        efVar.X = str2;
        showDialog(efVar);
    }

    public final void U0(Runnable runnable) {
        h01 j = k09.j(getParentActivity(), false, 1, null);
        j.R = uo6.M0(2131746979, null);
        j.S = true;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard = this.C0;
        if (tL_paymentSavedCredentialsCard != null) {
            arrayList.add(tL_paymentSavedCredentialsCard.title);
            arrayList2.add(2131232288);
        } else {
            String str = this.B0;
            if (str != null) {
                arrayList.add(str);
                arrayList2.add(2131232288);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList<TLRPC.TL_paymentSavedCredentialsCard> arrayList4 = this.G0.saved_credentials;
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard2 = arrayList4.get(i);
            i++;
            TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard3 = tL_paymentSavedCredentialsCard2;
            TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard4 = this.C0;
            if (tL_paymentSavedCredentialsCard4 == null || !Objects.equals(tL_paymentSavedCredentialsCard3.id, tL_paymentSavedCredentialsCard4.id)) {
                arrayList.add(tL_paymentSavedCredentialsCard3.title);
                arrayList2.add(2131232288);
                arrayList3.add(tL_paymentSavedCredentialsCard3);
            }
        }
        ArrayList<TLRPC.TL_paymentFormMethod> arrayList5 = this.G0.additional_methods;
        int size2 = arrayList5.size();
        int i2 = 0;
        while (i2 < size2) {
            TLRPC.TL_paymentFormMethod tL_paymentFormMethod = arrayList5.get(i2);
            i2++;
            arrayList.add(tL_paymentFormMethod.title);
            arrayList2.add(2131232290);
        }
        arrayList.add(uo6.M0(2131746978, null));
        arrayList2.add(2131232059);
        int[] iArr = new int[arrayList2.size()];
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
        }
        ji jiVar = new ji(this, runnable, arrayList3, arrayList, (byte) 1);
        j.O = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        j.P = iArr;
        j.N = jiVar;
        showDialog(j);
    }

    public final void V0(boolean z, boolean z2) {
        AnimatorSet animatorSet = this.w;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z && this.n != null) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.w = animatorSet2;
            if (z2) {
                this.r.setVisibility(0);
                this.n.setEnabled(false);
                AnimatorSet animatorSet3 = this.w;
                View contentView = this.n.getContentView();
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(contentView, property, 0.1f);
                View contentView2 = this.n.getContentView();
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(contentView2, property2, 0.1f);
                View contentView3 = this.n.getContentView();
                Property property3 = View.ALPHA;
                animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(contentView3, property3, 0.0f), ObjectAnimator.ofFloat(this.r, property, 1.0f), ObjectAnimator.ofFloat(this.r, property2, 1.0f), ObjectAnimator.ofFloat(this.r, property3, 1.0f));
            } else if (this.x != null) {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.r, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(this.r, View.SCALE_Y, 0.1f), ObjectAnimator.ofFloat(this.r, View.ALPHA, 0.0f));
            } else {
                this.n.getContentView().setVisibility(0);
                this.n.setEnabled(true);
                AnimatorSet animatorSet4 = this.w;
                s13 s13Var = this.r;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(s13Var, property4, 0.1f);
                s13 s13Var2 = this.r;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(s13Var2, property5, 0.1f);
                s13 s13Var3 = this.r;
                Property property6 = View.ALPHA;
                animatorSet4.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(s13Var3, property6, 0.0f));
                if (!isFinishing()) {
                    this.w.playTogether(ObjectAnimator.ofFloat(this.n.getContentView(), property4, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), property5, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), property6, 1.0f));
                }
            }
            this.w.addListener(new oi8(this, z2, (byte) 0));
            this.w.setDuration(150L);
            this.w.start();
        } else if (this.Y != null) {
            this.w = new AnimatorSet();
            if (z2) {
                this.s.setVisibility(0);
                this.a0.setEnabled(false);
                AnimatorSet animatorSet5 = this.w;
                TextView textView = this.Y;
                Property property7 = View.SCALE_X;
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(textView, property7, 0.1f);
                TextView textView2 = this.Y;
                Property property8 = View.SCALE_Y;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(textView2, property8, 0.1f);
                TextView textView3 = this.Y;
                Property property9 = View.ALPHA;
                animatorSet5.playTogether(ofFloat5, ofFloat6, ObjectAnimator.ofFloat(textView3, property9, 0.0f), ObjectAnimator.ofFloat(this.s, property7, 1.0f), ObjectAnimator.ofFloat(this.s, property8, 1.0f), ObjectAnimator.ofFloat(this.s, property9, 1.0f));
            } else {
                this.Y.setVisibility(0);
                this.a0.setEnabled(true);
                AnimatorSet animatorSet6 = this.w;
                s13 s13Var4 = this.s;
                Property property10 = View.SCALE_X;
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(s13Var4, property10, 0.1f);
                s13 s13Var5 = this.s;
                Property property11 = View.SCALE_Y;
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(s13Var5, property11, 0.1f);
                s13 s13Var6 = this.s;
                Property property12 = View.ALPHA;
                animatorSet6.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(s13Var6, property12, 0.0f), ObjectAnimator.ofFloat(this.Y, property10, 1.0f), ObjectAnimator.ofFloat(this.Y, property11, 1.0f), ObjectAnimator.ofFloat(this.Y, property12, 1.0f));
            }
            this.w.addListener(new oi8(this, z2, (byte) 1));
            this.w.setDuration(150L);
            this.w.start();
        }
    }

    public final void W0(String str) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = uo6.M0(2131746919, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(uo6.a0("PaymentTransactionMessage2", null, 2131746920, str, this.t0, this.u0));
        alertDialog$Builder.j(uo6.M0(2131751694, null), new xh8(this, (byte) 5));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        showDialog(efVar);
    }

    public final void X0() {
        if (this.y0 == 6) {
            m4c[] m4cVarArr = this.Q;
            if (m4cVarArr[2] != null) {
                int i = 0;
                this.n.setVisibility(0);
                TL_account.Password password = this.e0;
                ArrayList arrayList = this.N;
                tr5[] tr5VarArr = this.M;
                u5c[] u5cVarArr = this.R;
                if (password == null) {
                    V0(true, true);
                    m4cVarArr[2].setVisibility(8);
                    u5cVarArr[0].setVisibility(8);
                    u5cVarArr[1].setVisibility(8);
                    this.W.setVisibility(8);
                    tr5VarArr[0].setVisibility(8);
                    tr5VarArr[1].setVisibility(8);
                    m4cVarArr[0].setVisibility(8);
                    for (int i2 = 0; i2 < 3; i2++) {
                        ((View) this.f[i2].getParent()).setVisibility(8);
                    }
                    while (i < arrayList.size()) {
                        ((View) arrayList.get(i)).setVisibility(8);
                        i++;
                    }
                    return;
                }
                V0(true, false);
                if (this.f0) {
                    m4c m4cVar = m4cVarArr[2];
                    String str = this.e0.email_unconfirmed_pattern;
                    if (str == null) {
                        str = "";
                    }
                    m4cVar.setText(uo6.a0("EmailPasswordConfirmText2", null, 2131751122, str));
                    m4cVarArr[2].setVisibility(0);
                    u5cVarArr[0].setVisibility(0);
                    u5cVarArr[1].setVisibility(0);
                    this.W.setVisibility(0);
                    m4cVarArr[1].setText("");
                    tr5VarArr[0].setVisibility(8);
                    tr5VarArr[1].setVisibility(8);
                    m4cVarArr[0].setVisibility(8);
                    for (int i3 = 0; i3 < 3; i3++) {
                        ((View) this.f[i3].getParent()).setVisibility(8);
                    }
                    while (i < arrayList.size()) {
                        ((View) arrayList.get(i)).setVisibility(8);
                        i++;
                    }
                    return;
                }
                m4cVarArr[2].setVisibility(8);
                u5cVarArr[0].setVisibility(8);
                u5cVarArr[1].setVisibility(8);
                m4cVarArr[1].setText(uo6.M0(2131746956, null));
                this.W.setVisibility(8);
                tr5VarArr[0].setVisibility(0);
                tr5VarArr[1].setVisibility(0);
                m4cVarArr[0].setVisibility(0);
                for (int i4 = 0; i4 < 3; i4++) {
                    ((View) this.f[i4].getParent()).setVisibility(0);
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((View) arrayList.get(i5)).setVisibility(0);
                }
            }
        }
    }

    public final void Y0() {
        m4c[] m4cVarArr = this.Q;
        if (m4cVarArr[0] != null) {
            qua[] quaVarArr = this.O;
            if (quaVarArr[2] != null) {
                TLRPC.PaymentForm paymentForm = this.G0;
                if ((!paymentForm.password_missing && !paymentForm.can_save_credentials) || (this.x != null && this.D0)) {
                    this.P.setVisibility(8);
                    m4cVarArr[0].setVisibility(8);
                    qua quaVar = quaVarArr[2];
                    f8c.Z(quaVar, quaVar.getContext(), 2131231239, d7c.V6);
                    return;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131746986, null));
                if (this.G0.password_missing) {
                    I0();
                    spannableStringBuilder.append((CharSequence) "\n");
                    int length = spannableStringBuilder.length();
                    String M0 = uo6.M0(2131746985, null);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    spannableStringBuilder.append((CharSequence) M0);
                    if (indexOf != -1 && lastIndexOf != -1) {
                        int i = indexOf + length;
                        int i2 = lastIndexOf + length;
                        m4cVarArr[0].getTextView().setMovementMethod(new ym((byte) 0));
                        spannableStringBuilder.replace(i2, i2 + 1, (CharSequence) "");
                        spannableStringBuilder.replace(i, i + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new ti8(this), i, i2 - 1, 33);
                    }
                }
                this.P.setEnabled(true);
                m4cVarArr[0].setText(spannableStringBuilder);
                this.P.setVisibility(0);
                m4cVarArr[0].setVisibility(0);
                qua quaVar2 = quaVarArr[2];
                f8c.Z(quaVar2, quaVar2.getContext(), 2131231238, d7c.V6);
            }
        }
    }

    public final void Z0() {
        this.V0[0] = o0(this.x0);
        this.V.a(uo6.M0(2131746918, null), this.V0[0], true);
        TextView textView = this.Y;
        if (textView != null) {
            textView.setText(uo6.a0("PaymentCheckoutPay", null, 2131746976, this.V0[0]));
        }
        if (this.w0 != null) {
            int themedColor = getThemedColor(d7c.Ni);
            int childCount = this.w0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                TextView textView2 = (TextView) this.w0.getChildAt(i);
                if (textView2.getTag().equals(this.L0)) {
                    d7c.B1(themedColor, textView2.getBackground());
                    f8c.X(textView2, d7c.Oi, this.c1);
                } else {
                    d7c.B1(536870911 & themedColor, textView2.getBackground());
                    f8c.X(textView2, d7c.T8, this.c1);
                }
                textView2.invalidate();
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.D6));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.b7));
        hashSet.add(Integer.valueOf(d7c.a7));
        hashSet.add(Integer.valueOf(d7c.y7));
        hashSet.add(Integer.valueOf(d7c.x7));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override
    public final android.view.View createView(android.content.Context r42) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.p.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.r0) {
            TLRPC.PaymentForm paymentForm = this.G0;
            paymentForm.password_missing = false;
            paymentForm.can_save_credentials = true;
            Y0();
        } else if (i == v28.t0) {
            TLRPC.PaymentForm paymentForm2 = this.G0;
            paymentForm2.password_missing = true;
            paymentForm2.can_save_credentials = false;
            Y0();
        } else if (i == v28.c1) {
            this.e1 = true;
            removeSelfFromStack();
        }
    }

    @Override
    public final z6c getResourceProvider() {
        return this.c1;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.I, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.m8));
        arrayList.add(new h8c(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.w8));
        arrayList.add(new h8c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.x8));
        if (this.f != null) {
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new h8c((View) editTextBoldCursorArr[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
                i++;
            }
        } else {
            arrayList.add(new h8c((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A6));
            arrayList.add(new h8c((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.B6));
        }
        if (this.h != null) {
            for (int i2 = 0; i2 < this.h.length; i2++) {
            }
        }
        int i3 = 0;
        while (true) {
            tr5[] tr5VarArr = this.M;
            if (i3 >= tr5VarArr.length) {
                break;
            }
            arrayList.add(new h8c(tr5VarArr[i3], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
            i3++;
        }
        for (int i4 = 0; i4 < this.O.length; i4++) {
        }
        for (int i5 = 0; i5 < this.Q.length; i5++) {
        }
        int i6 = 0;
        while (true) {
            ArrayList arrayList2 = this.N;
            if (i6 >= arrayList2.size()) {
                break;
            }
            arrayList.add(new h8c((View) arrayList2.get(i6), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
            i6++;
        }
        int i7 = 1;
        arrayList.add(new h8c(this.P, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.G6));
        arrayList.add(new h8c(this.P, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.H6));
        for (int i8 = 0; i8 < this.R.length; i8++) {
        }
        arrayList.add(new h8c(this.Y, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.m6));
        while (true) {
            h4c[] h4cVarArr = this.c0;
            if (i7 < h4cVarArr.length) {
                arrayList.add(new h8c(h4cVarArr[i7], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
                i7++;
            } else {
                arrayList.add(new h8c(this.a0, 268435456, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
                arrayList.add(new h8c(this.a0, 268435456, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.c6));
                return arrayList;
            }
        }
    }

    public final void h0() {
        int i = 0;
        if (yuc.h(this.currentAccount).y != null && yuc.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
            yuc.h(this.currentAccount).y = null;
            yuc.h(this.currentAccount).u(false);
        }
        if (yuc.h(this.currentAccount).y != null) {
            M0();
        } else if (this.f[1].length() == 0) {
            try {
                this.f[1].performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            cn.E3(2.5f, this.f[1], null);
        } else {
            String obj = this.f[1].getText().toString();
            V0(true, true);
            R0(true);
            TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
            vi5 vi5Var = new vi5(this, obj, tLMethod_account_getPassword, (byte) 27);
            if (this.a1) {
                i = 8;
            }
            connectionsManager.sendRequest(tLMethod_account_getPassword, vi5Var, i | 2);
        }
    }

    public final void i0(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        k3a L0 = d7c.L0(true);
        b8c M = f8c.M(d7c.X5);
        b8c M2 = f8c.M(d7c.c6);
        frameLayout.setBackground(L0);
        f8c.j(frameLayout, L0, M, M2, null);
        this.S.setVisibility(8);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T = frameLayout2;
        frameLayout2.setClickable(true);
        this.T.setFocusable(true);
        this.T.setBackgroundResource(2131231231);
        String str = this.O0;
        FrameLayout frameLayout3 = this.T;
        if (str == null) {
            frameLayout3.setPadding(cn.M(10.0f), cn.M(2.0f), cn.M(10.0f), cn.M(2.0f));
        } else {
            frameLayout3.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
        }
        this.S.addView(this.T, eff.c(48.0f, -1));
        this.T.setOnClickListener(new vh8(this, (byte) 14));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setWeightSum(2.0f);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(1);
        linearLayout.setDuplicateParentStateEnabled(true);
        this.T.addView(linearLayout, eff.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setDuplicateParentStateEnabled(true);
        imageView.setImageResource(2131230913);
        linearLayout.addView(imageView, eff.l(1.0f, -1, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setDuplicateParentStateEnabled(true);
        imageView2.setImageResource(2131231233);
        this.T.addView(imageView2, eff.c(-1.0f, -1));
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.K;
    }

    public final void j0(String str) {
        boolean z;
        boolean z2;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) org.telegram.messenger.a.b.getSystemService("phone");
            if (str != null || (telephonyManager.getSimState() != 1 && telephonyManager.getPhoneType() != 0)) {
                if (getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (str == null) {
                    if (z) {
                        str = an8.i(telephonyManager.getLine1Number(), false);
                    } else {
                        return;
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    int i = 4;
                    String str2 = null;
                    if (str.length() > 4) {
                        while (true) {
                            if (i >= 1) {
                                String substring = str.substring(0, i);
                                if (((String) this.c.get(substring)) != null) {
                                    str2 = str.substring(i);
                                    this.f[8].setText(substring);
                                    z2 = true;
                                    break;
                                }
                                i--;
                            } else {
                                z2 = false;
                                break;
                            }
                        }
                        if (!z2) {
                            str2 = str.substring(1);
                            this.f[8].setText(str.substring(0, 1));
                        }
                    }
                    if (str2 != null) {
                        this.f[9].setText(str2);
                        EditTextBoldCursor editTextBoldCursor = this.f[9];
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final long l0() {
        TLRPC.InputInvoice inputInvoice = this.f1;
        if (inputInvoice instanceof TLRPC.TL_inputInvoiceStars) {
            TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose = ((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose;
            if (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) {
                return ((TLRPC.TL_inputStorePaymentStarsGift) inputStorePaymentPurpose).stars;
            }
            if (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) {
                return ((TLRPC.TL_inputStorePaymentStarsTopup) inputStorePaymentPurpose).stars;
            }
            if (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) {
                return ((TLRPC.TL_inputStorePaymentStarsGiveaway) inputStorePaymentPurpose).stars;
            }
            return 0L;
        }
        return 0L;
    }

    public final long m0() {
        TLRPC.InputPeer inputPeer;
        TLRPC.InputInvoice inputInvoice = this.f1;
        if (inputInvoice instanceof TLRPC.TL_inputInvoiceStars) {
            TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose = ((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose;
            if (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) {
                TLRPC.InputUser inputUser = ((TLRPC.TL_inputStorePaymentStarsGift) inputStorePaymentPurpose).user_id;
                if (inputUser != null) {
                    return inputUser.user_id;
                }
                return 0L;
            } else if ((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) && (inputPeer = ((TLRPC.TL_inputStorePaymentStarsGiveaway) inputStorePaymentPurpose).boost_peer) != null) {
                return im3.m(inputPeer);
            } else {
                return 0L;
            }
        }
        return 0L;
    }

    public final String n0(ArrayList arrayList) {
        double d;
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((TLRPC.TL_labeledPrice) arrayList.get(i)).amount;
        }
        uo6.D0();
        String upperCase = this.G0.invoice.currency.toUpperCase();
        long abs = Math.abs(j);
        upperCase.getClass();
        char c = 65535;
        switch (upperCase.hashCode()) {
            case 65726:
                if (upperCase.equals("BHD")) {
                    c = 0;
                    break;
                }
                break;
            case 65759:
                if (upperCase.equals("BIF")) {
                    c = 1;
                    break;
                }
                break;
            case 66267:
                if (upperCase.equals("BYR")) {
                    c = 2;
                    break;
                }
                break;
            case 66813:
                if (upperCase.equals("CLF")) {
                    c = 3;
                    break;
                }
                break;
            case 66823:
                if (upperCase.equals("CLP")) {
                    c = 4;
                    break;
                }
                break;
            case 67122:
                if (upperCase.equals("CVE")) {
                    c = 5;
                    break;
                }
                break;
            case 67712:
                if (upperCase.equals("DJF")) {
                    c = 6;
                    break;
                }
                break;
            case 70719:
                if (upperCase.equals("GNF")) {
                    c = 7;
                    break;
                }
                break;
            case 72732:
                if (upperCase.equals("IQD")) {
                    c = '\b';
                    break;
                }
                break;
            case 72777:
                if (upperCase.equals("IRR")) {
                    c = '\t';
                    break;
                }
                break;
            case 72801:
                if (upperCase.equals("ISK")) {
                    c = '\n';
                    break;
                }
                break;
            case 73631:
                if (upperCase.equals("JOD")) {
                    c = 11;
                    break;
                }
                break;
            case 73683:
                if (upperCase.equals("JPY")) {
                    c = '\f';
                    break;
                }
                break;
            case 74532:
                if (upperCase.equals("KMF")) {
                    c = '\r';
                    break;
                }
                break;
            case 74704:
                if (upperCase.equals("KRW")) {
                    c = 14;
                    break;
                }
                break;
            case 74840:
                if (upperCase.equals("KWD")) {
                    c = 15;
                    break;
                }
                break;
            case 75863:
                if (upperCase.equals("LYD")) {
                    c = 16;
                    break;
                }
                break;
            case 76263:
                if (upperCase.equals("MGA")) {
                    c = 17;
                    break;
                }
                break;
            case 76618:
                if (upperCase.equals("MRO")) {
                    c = 18;
                    break;
                }
                break;
            case 78388:
                if (upperCase.equals("OMR")) {
                    c = 19;
                    break;
                }
                break;
            case 79710:
                if (upperCase.equals("PYG")) {
                    c = 20;
                    break;
                }
                break;
            case 81569:
                if (upperCase.equals("RWF")) {
                    c = 21;
                    break;
                }
                break;
            case 83210:
                if (upperCase.equals("TND")) {
                    c = 22;
                    break;
                }
                break;
            case 83974:
                if (upperCase.equals("UGX")) {
                    c = 23;
                    break;
                }
                break;
            case 84517:
                if (upperCase.equals("UYI")) {
                    c = 24;
                    break;
                }
                break;
            case 85132:
                if (upperCase.equals("VND")) {
                    c = 25;
                    break;
                }
                break;
            case 85367:
                if (upperCase.equals("VUV")) {
                    c = 26;
                    break;
                }
                break;
            case 86653:
                if (upperCase.equals("XAF")) {
                    c = 27;
                    break;
                }
                break;
            case 87087:
                if (upperCase.equals("XOF")) {
                    c = 28;
                    break;
                }
                break;
            case 87118:
                if (upperCase.equals("XPF")) {
                    c = 29;
                    break;
                }
                break;
        }
        String str = " %.0f";
        switch (c) {
            case 0:
            case '\b':
            case 11:
            case 15:
            case 16:
            case 19:
            case 22:
                d = abs / 1000.0d;
                str = " %.3f";
                break;
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 7:
            case '\n':
            case '\f':
            case '\r':
            case 14:
            case 17:
            case 20:
            case 21:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
                d = abs;
                break;
            case 3:
                d = abs / 10000.0d;
                str = " %.4f";
                break;
            case '\t':
                double d2 = ((float) abs) / 100.0f;
                if (abs % 100 != 0) {
                    str = " %.2f";
                }
                d = d2;
                break;
            case 18:
                d = abs / 10.0d;
                str = " %.1f";
                break;
            default:
                d = abs / 100.0d;
                str = " %.2f";
                break;
        }
        return String.format(Locale.US, str, Double.valueOf(d)).trim();
    }

    public final String o0(ArrayList arrayList) {
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((TLRPC.TL_labeledPrice) arrayList.get(i)).amount;
        }
        Long l = this.L0;
        if (l != null) {
            j += l.longValue();
        }
        return uo6.D0().p(j, this.G0.invoice.currency);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i == 991) {
            cn.g3(new tf5(this, i2, intent, (byte) 25));
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        WebView webView = this.x;
        if (webView != null && this.H) {
            if (z) {
                webView.loadUrl(this.y);
                this.H = false;
            }
            return false;
        }
        return !this.T0;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.y0 == 4 && this.b1) {
            this.b1 = false;
            this.a0.callOnClick();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        v28.f(this.currentAccount).b(this, v28.r0);
        v28.f(this.currentAccount).b(this, v28.t0);
        if (this.y0 != 4 || this.Z0) {
            v28.f(this.currentAccount).a(this, v28.c1);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ui8 ui8Var = this.X;
        if (ui8Var != null) {
            ui8Var.b();
        }
        int i = 0;
        cn.u(getParentActivity(), false);
        if (!this.e1) {
            this.j1 = 2;
            if (this.d1 != null) {
                dx5 dx5Var = this.parentLayout;
                if (dx5Var != null && dx5Var.getFragmentStack() != null) {
                    int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
                    if (indexOf == -1) {
                        indexOf = this.parentLayout.getFragmentStack().size();
                    }
                    while (true) {
                        if (i < this.parentLayout.getFragmentStack().size()) {
                            if (((org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(i)) instanceof p) {
                                break;
                            }
                            i++;
                        } else {
                            i = indexOf;
                            break;
                        }
                    }
                    i -= indexOf;
                }
                if (i == 0) {
                    this.d1.c(this.j1);
                }
            }
        }
        v28.f(this.currentAccount).n(this, v28.r0);
        v28.f(this.currentAccount).n(this, v28.t0);
        if (this.y0 != 4 || this.Z0) {
            v28.f(this.currentAccount).n(this, v28.c1);
        }
        WebView webView = this.x;
        if (webView != null) {
            try {
                ViewParent parent = webView.getParent();
                if (parent != null) {
                    ((ViewGroup) parent).removeView(this.x);
                }
                this.x.stopLoading();
                this.x.loadUrl("about:blank");
                this.y = null;
                this.x.destroy();
                this.x = null;
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        try {
            byte b = this.y0;
            if ((b == 2 || b == 6) && (xwa.q.length() == 0 || xwa.y)) {
                getParentActivity().getWindow().clearFlags(8192);
                cn.j2();
            }
        } catch (Throwable th) {
            rk4.g(th, true);
        }
        super.onFragmentDestroy();
        this.U0 = true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        cn.Z2(getParentActivity(), this.classGuid);
        try {
            byte b = this.y0;
            if ((b == 2 || b == 6) && !this.G0.invoice.test) {
                getParentActivity().getWindow().setFlags(8192, 8192);
                cn.j2();
            } else if (xwa.q.length() != 0 && !xwa.y) {
            } else {
                getParentActivity().getWindow().clearFlags(8192);
                cn.j2();
            }
        } catch (Throwable th) {
            rk4.g(th, true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            ScrollView scrollView = this.I;
            if (scrollView != null) {
                cn.y3(scrollView, getThemedColor(d7c.m8));
            }
            if (this.f != null) {
                getThemedColor(d7c.A6);
                int i = 0;
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            f8c.l(editTextBoldCursor, 30, d7c.A6, this.c1);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            WebView webView = this.x;
            byte b = this.y0;
            if (webView != null) {
                if (b != 4) {
                    TLRPC.TL_paymentFormMethod tL_paymentFormMethod = this.J0;
                    if (tL_paymentFormMethod != null) {
                        String str = tL_paymentFormMethod.url;
                        this.y = str;
                        webView.loadUrl(str);
                        return;
                    }
                    String str2 = this.G0.url;
                    this.y = str2;
                    webView.loadUrl(str2);
                }
            } else if (b == 2) {
                cn.h3(new th8(this, (byte) 0), 100L);
            } else if (b == 3) {
                this.f[1].requestFocus();
                cn.I3(this.f[1]);
            } else if (b == 4) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                }
            } else if (b == 6 && !this.f0) {
                this.f[0].requestFocus();
                cn.I3(this.f[0]);
            }
        }
    }

    public final void p0() {
        int i;
        int i2;
        boolean z;
        int i3;
        byte b = this.y0;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        if (b != 4) {
                            if (b == 6) {
                                if (!this.X.c(this.A0, this.B0, this.Y0, this.N0, this.C0)) {
                                    p pVar = new p(this.f1, this.G0, this.R0, this.S0, 4, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, false);
                                    pVar.g1 = this.g1;
                                    pVar.h1 = this.h1;
                                    presentFragment(pVar, true);
                                    return;
                                }
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        boolean z2 = this.Z0;
                        int i4 = v28.c1;
                        if (z2) {
                            v28.f(this.currentAccount).n(this, i4);
                        }
                        v28.f(this.currentAccount).k(i4, new Object[0]);
                        if (getMessagesController().h4 == null) {
                            if (!J0(getParentLayout(), getParentActivity()) && !isFinishing()) {
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        cn.h3(new th8(this, (byte) 3), 500L);
                        return;
                    }
                    if (this.z0) {
                        i3 = 4;
                    } else {
                        i3 = 2;
                    }
                    p pVar2 = new p(this.f1, this.G0, this.R0, this.S0, i3, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
                    pVar2.g1 = this.g1;
                    pVar2.h1 = this.h1;
                    presentFragment(pVar2, true);
                    return;
                }
                TLRPC.PaymentForm paymentForm = this.G0;
                if (paymentForm.password_missing && (z = this.Y0)) {
                    p pVar3 = new p(this.f1, paymentForm, this.R0, this.S0, 6, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, z, this.N0, this.v0, this.a1);
                    this.j0 = pVar3;
                    pVar3.g1 = this.g1;
                    pVar3.h1 = this.h1;
                    pVar3.Q0(this.e0);
                    p pVar4 = this.j0;
                    pVar4.X = new mi8(this);
                    presentFragment(pVar4, this.W0);
                    return;
                }
                ui8 ui8Var = this.X;
                if (ui8Var != null) {
                    ui8Var.c(this.A0, this.B0, this.Y0, this.N0, null);
                    finishFragment();
                    return;
                }
                p pVar5 = new p(this.f1, paymentForm, this.R0, this.S0, 4, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
                pVar5.g1 = this.g1;
                pVar5.h1 = this.h1;
                presentFragment(pVar5, this.W0);
                return;
            }
            if (this.A0 == null && this.B0 == null) {
                if (this.C0 != null) {
                    if (yuc.h(this.currentAccount).y != null && yuc.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                        yuc.h(this.currentAccount).y = null;
                        yuc.h(this.currentAccount).u(false);
                    }
                    if (yuc.h(this.currentAccount).y == null) {
                        i2 = 3;
                    }
                } else {
                    i2 = 2;
                }
                if (i2 != 2 && this.B0 == null && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
                    U0(new th8(this, (byte) 2));
                    return;
                }
                p pVar6 = new p(this.f1, this.G0, this.R0, this.S0, i2, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
                pVar6.g1 = this.g1;
                pVar6.h1 = this.h1;
                presentFragment(pVar6, this.W0);
                return;
            }
            i2 = 4;
            if (i2 != 2) {
            }
            p pVar62 = new p(this.f1, this.G0, this.R0, this.S0, i2, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
            pVar62.g1 = this.g1;
            pVar62.h1 = this.h1;
            presentFragment(pVar62, this.W0);
            return;
        }
        ui8 ui8Var2 = this.X;
        if (ui8Var2 != null) {
            ui8Var2.d(this.M0);
            finishFragment();
            return;
        }
        if (this.G0.invoice.flexible) {
            i = 1;
        } else if (this.C0 == null && this.A0 == null) {
            i = 2;
        } else {
            if (yuc.h(this.currentAccount).y != null && yuc.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                yuc.h(this.currentAccount).y = null;
                yuc.h(this.currentAccount).u(false);
            }
            if (yuc.h(this.currentAccount).y != null) {
                i = 4;
            } else {
                i = 3;
            }
        }
        if (i == 2 && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
            U0(new th8(this, (byte) 2));
            return;
        }
        p pVar7 = new p(this.f1, this.G0, this.R0, this.S0, i, this.I0, null, null, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
        pVar7.g1 = this.g1;
        pVar7.h1 = this.h1;
        presentFragment(pVar7, this.W0);
    }

    @Override
    public final boolean presentFragment(org.telegram.ui.ActionBar.e eVar) {
        K0(eVar);
        return super.presentFragment(eVar);
    }

    public final void q0(TLRPC.InputInvoice inputInvoice, TLRPC.PaymentForm paymentForm, qh7 qh7Var, String str, int i, TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo, TLRPC.TL_shippingOption tL_shippingOption, Long l, String str2, String str3, TLMethod_payments_validateRequestedInfo tLMethod_payments_validateRequestedInfo, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        if (eVar != null) {
            this.currentAccount = eVar.getCurrentAccount();
        }
        this.y0 = i;
        this.v0 = eVar;
        this.A0 = str2;
        this.N0 = tL_inputPaymentCredentialsGooglePay;
        this.I0 = tL_payments_validatedRequestedInfo;
        this.G0 = paymentForm;
        this.K0 = tL_shippingOption;
        this.L0 = l;
        this.R0 = qh7Var;
        this.S0 = str;
        this.f1 = inputInvoice;
        this.Y0 = z;
        this.a1 = z2;
        this.W0 = ("stripe".equals(paymentForm.native_provider) || "smartglocal".equals(this.G0.native_provider)) ? false : true;
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(paymentForm.bot_id));
        this.p0 = b2;
        if (b2 != null) {
            this.t0 = b2.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = paymentForm.title;
        this.M0 = tLMethod_payments_validateRequestedInfo;
        this.X0 = true;
        if (!z && this.y0 != 4) {
            this.Y0 = !this.G0.saved_credentials.isEmpty();
        } else {
            this.Y0 = z;
        }
        if (str3 == null) {
            if (this.G0.saved_credentials.isEmpty()) {
                return;
            }
            TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard = this.G0.saved_credentials.get(0);
            this.C0 = tL_paymentSavedCredentialsCard;
            this.B0 = tL_paymentSavedCredentialsCard.title;
            return;
        }
        this.B0 = str3;
    }

    public final void r0(Context context) {
        byte b;
        Optional empty;
        if (getParentActivity() != null) {
            q20 q20Var = new q20();
            if (this.G0.invoice.test) {
                b = 3;
            } else {
                b = 1;
            }
            if (b != 2 && b != 1 && b != 3) {
                Locale locale = Locale.US;
                to6.k(bxb.i(b, "Invalid environment value "));
                return;
            }
            q20Var.a = b;
            this.e = new yb5(context, vad.a, new uad(q20Var), xb5.c);
            try {
                JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                put.put("allowedPaymentMethods", new JSONArray().put(k0()));
                empty = Optional.of(put);
            } catch (JSONException unused) {
                empty = Optional.empty();
            }
            if (!empty.isPresent()) {
                return;
            }
            String jSONObject = ((JSONObject) empty.get()).toString();
            ?? obj = new Object();
            rjf.i(jSONObject, "isReadyToPayRequestJson cannot be null!");
            obj.f = jSONObject;
            fj4 fj4Var = this.e;
            fj4Var.getClass();
            z2c b2 = a3c.b();
            b2.d = (char) 23705;
            b2.a = new kkd((Object) obj, (byte) 4);
            fj4Var.e(0, b2.a()).addOnCompleteListener(getParentActivity(), new xh8(this, (byte) 0));
        }
    }

    public final void s0(TLObject tLObject, TLRPC.TL_error tL_error, TLMethod_account_getTmpPassword tLMethod_account_getTmpPassword) {
        V0(true, false);
        R0(false);
        if (tLObject != null) {
            this.z0 = true;
            yuc.h(this.currentAccount).y = (TL_account.tmpPassword) tLObject;
            yuc.h(this.currentAccount).u(false);
            p0();
        } else if (tL_error.text.equals("PASSWORD_HASH_INVALID")) {
            try {
                this.f[1].performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            cn.E3(3.25f, this.f[1], null);
            this.f[1].setText("");
        } else {
            el.c0(this.currentAccount, tL_error, this, tLMethod_account_getTmpPassword, new Object[0]);
        }
    }

    public final void t0(TL_account.Password password, byte[] bArr) {
        byte[] bArr2;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            bArr2 = e9a.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        } else {
            bArr2 = null;
        }
        TLMethod_account_getTmpPassword tLMethod_account_getTmpPassword = new TLMethod_account_getTmpPassword();
        tLMethod_account_getTmpPassword.period = 1800;
        ao7 ao7Var = new ao7(this, tLMethod_account_getTmpPassword, (byte) 8);
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            TLRPC.TL_inputCheckPasswordSRP d = e9a.d(bArr2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            tLMethod_account_getTmpPassword.password = d;
            if (d == null) {
                TLRPC.TL_error tL_error = new TLRPC.TL_error();
                tL_error.text = "ALGO_INVALID";
                ao7Var.run(null, tL_error);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_getTmpPassword, ao7Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "PASSWORD_HASH_INVALID";
        ao7Var.run(null, tL_error2);
    }

    public final void v0(TLRPC.TL_error tL_error, TLObject tLObject, String str, TLMethod_account_getPassword tLMethod_account_getPassword) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            if (!TwoStepVerificationActivity.i0(password, false)) {
                el.u0(getParentActivity(), uo6.M0(2131743269, null), true);
                return;
            } else if (!password.has_password) {
                this.z0 = false;
                p0();
                return;
            } else {
                Utilities.e.b(new m98(this, password, cn.k1(str), (byte) 8));
                return;
            }
        }
        el.c0(this.currentAccount, tL_error, this, tLMethod_account_getPassword, new Object[0]);
        V0(true, false);
        R0(false);
    }

    public final void w0(android.view.View r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.p.w0(android.view.View, java.lang.String):void");
    }

    public final void x0() {
        TLMethod_account_resendPasswordEmail tLMethod_account_resendPasswordEmail = new TLMethod_account_resendPasswordEmail();
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
        int i = 0;
        jj2 jj2Var = new jj2((byte) 0);
        if (this.a1) {
            i = 8;
        }
        connectionsManager.sendRequest(tLMethod_account_resendPasswordEmail, jj2Var, i);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = uo6.M0(2131745681, null);
        ef efVar = alertDialog$Builder.a;
        efVar.X = M0;
        efVar.V = uo6.M0(2131689472, null);
        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
        showDialog(efVar);
    }

    public final void y0(TLObject tLObject) {
        org.telegram.ui.ActionBar.e R;
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            eib.v1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.c1);
        } else if ((tLObject instanceof TLRPC.PaymentReceipt) && (R = LaunchActivity.R()) != 0) {
            ?? obj = new Object();
            obj.a = true;
            p pVar = new p((TLRPC.PaymentReceipt) tLObject);
            pVar.g1 = this.g1;
            pVar.h1 = this.h1;
            R.showAsSheet(pVar, obj);
        }
    }

    public final void z0(u51 u51Var, boolean z, TLRPC.Message[] messageArr) {
        u51Var.b();
        if (z) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                T.presentFragment(wx1.na(messageArr[0].id, qh7.E0(messageArr[0])));
                return;
            }
            return;
        }
        TLMethod_payments_getPaymentReceipt tLMethod_payments_getPaymentReceipt = new TLMethod_payments_getPaymentReceipt();
        tLMethod_payments_getPaymentReceipt.msg_id = messageArr[0].id;
        tLMethod_payments_getPaymentReceipt.peer = cq7.w1(this.currentAccount).q1(messageArr[0].peer_id);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_payments_getPaymentReceipt, new sh8(this, (byte) 0), 2);
    }

    @Override
    public final boolean presentFragment(org.telegram.ui.ActionBar.e eVar, boolean z) {
        K0(eVar);
        return super.presentFragment(eVar, z);
    }

    public p(TLRPC.PaymentForm paymentForm, qh7 qh7Var, String str, org.telegram.ui.ActionBar.e eVar) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new tr5[3];
        this.N = new ArrayList();
        this.O = new qua[3];
        this.Q = new m4c[3];
        this.R = new u5c[2];
        this.c0 = new h4c[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.Z0 = true;
        q0(null, paymentForm, qh7Var, str, 4, null, null, null, null, null, null, false, null, eVar, false);
    }

    public p(TLRPC.InputInvoice inputInvoice, TLRPC.PaymentForm paymentForm, qh7 qh7Var, String str, int i, TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo, TLRPC.TL_shippingOption tL_shippingOption, Long l, String str2, String str3, TLMethod_payments_validateRequestedInfo tLMethod_payments_validateRequestedInfo, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new tr5[3];
        this.N = new ArrayList();
        this.O = new qua[3];
        this.Q = new m4c[3];
        this.R = new u5c[2];
        this.c0 = new h4c[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        q0(inputInvoice, paymentForm, qh7Var, str, i, tL_payments_validatedRequestedInfo, tL_shippingOption, l, str2, str3, tLMethod_payments_validateRequestedInfo, z, tL_inputPaymentCredentialsGooglePay, eVar, z2);
    }

    public p(TLRPC.PaymentForm paymentForm, TLRPC.InputInvoice inputInvoice, org.telegram.ui.ActionBar.e eVar) {
        this(inputInvoice, paymentForm, null, null, 4, null, null, null, null, null, null, false, null, eVar, false);
        this.Z0 = true;
    }
}
