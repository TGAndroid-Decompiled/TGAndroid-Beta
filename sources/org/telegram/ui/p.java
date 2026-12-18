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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class p extends org.telegram.ui.ActionBar.e implements r18 {
    public static final List k1 = Arrays.asList("http", "https");
    public static final List l1 = Collections.singletonList("tg");
    public String A0;
    public String B0;
    public TLRPC.TL_paymentSavedCredentialsCard C0;
    public boolean D0;
    public c23 E0;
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
    public final qq5[] M;
    public TLRPC.TL_payments_validateRequestedInfo M0;
    public final ArrayList N;
    public TLRPC.TL_inputPaymentCredentialsGooglePay N0;
    public final aua[] O;
    public String O0;
    public f3c P;
    public String P0;
    public final r3c[] Q;
    public JSONObject Q0;
    public final z4c[] R;
    public ug7 R0;
    public FrameLayout S;
    public String S0;
    public FrameLayout T;
    public boolean T0;
    public LinearLayout U;
    public boolean U0;
    public d4c V;
    public String[] V0;
    public a04 W;
    public boolean W0;
    public ji8 X;
    public boolean X0;
    public TextView Y;
    public boolean Y0;
    public zl9 Z;
    public boolean Z0;
    public final ArrayList a;
    public hi8 a0;
    public boolean a1;
    public final HashMap b;
    public li8 b0;
    public boolean b1;
    public final HashMap c;
    public final m3c[] c0;
    public f6c c1;
    public final HashMap d;
    public float d0;
    public ki8 d1;
    public di4 e;
    public TL_account.Password e0;
    public boolean e1;
    public EditTextBoldCursor[] f;
    public boolean f0;
    public TLRPC.InputInvoice f1;
    public int g0;
    public yvc g1;
    public ii9[] h;
    public hh8 h0;
    public yvc h1;
    public boolean i0;
    public f42 i1;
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
    public s03 r;
    public boolean r0;
    public s03 s;
    public boolean s0;
    public String t0;
    public String u0;
    public org.telegram.ui.ActionBar.e v0;
    public AnimatorSet w;
    public qh8 w0;
    public WebView x;
    public ArrayList x0;
    public String y;
    public byte y0;
    public boolean z0;

    public p(TLRPC.PaymentReceipt paymentReceipt) {
        super(null);
        TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo;
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new qq5[3];
        this.N = new ArrayList();
        this.O = new aua[3];
        this.Q = new r3c[3];
        this.R = new z4c[2];
        this.c0 = new m3c[7];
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
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(paymentReceipt.bot_id));
        this.p0 = X1;
        if (X1 != null) {
            this.t0 = X1.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = paymentReceipt.title;
        if (paymentReceipt.info != null) {
            this.M0 = new TLRPC.TL_payments_validateRequestedInfo();
            if (this.R0 != null) {
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = getMessagesController().j1(paymentReceipt.bot_id);
                tL_payments_validateRequestedInfo = this.M0;
                tL_payments_validateRequestedInfo.invoice = tL_inputInvoiceMessage;
            } else {
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                tL_inputInvoiceSlug.slug = this.S0;
                tL_payments_validateRequestedInfo = this.M0;
                tL_payments_validateRequestedInfo.invoice = tL_inputInvoiceSlug;
            }
            tL_payments_validateRequestedInfo.info = paymentReceipt.info;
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
        org.telegram.ui.ActionBar.e Q;
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            fhb.v1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.c1);
        } else if ((tLObject instanceof TLRPC.PaymentReceipt) && (Q = LaunchActivity.Q()) != 0) {
            ?? obj = new Object();
            obj.a = true;
            p pVar = new p((TLRPC.PaymentReceipt) tLObject);
            pVar.g1 = this.g1;
            pVar.h1 = this.h1;
            Q.showAsSheet(pVar, obj);
        }
    }

    public final void B0(w41 w41Var, boolean z, TLRPC.Message message) {
        w41Var.b();
        if (z) {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(zw1.ja(message.id, ug7.B0(message)));
                return;
            }
            return;
        }
        TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
        tL_payments_getPaymentReceipt.msg_id = message.id;
        tL_payments_getPaymentReceipt.peer = ep7.s1(this.currentAccount).m1(message.peer_id);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getPaymentReceipt, new gh8(this, (byte) 3), 2);
    }

    public final void C0(TLRPC.TL_error tL_error, TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm) {
        ek.c0(this.currentAccount, tL_error, this, tL_payments_sendPaymentForm, new Object[0]);
        R0(false);
        V0(false, false);
        this.e1 = true;
        this.j1 = 4;
        ki8 ki8Var = this.d1;
        if (ki8Var != null) {
            ki8Var.c(4);
        }
    }

    public final void D0(TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo) {
        int i;
        this.I0 = tL_payments_validatedRequestedInfo;
        if (this.G0.saved_info != null && !this.X0) {
            TLRPC.TL_payments_clearSavedInfo tL_payments_clearSavedInfo = new TLRPC.TL_payments_clearSavedInfo();
            tL_payments_clearSavedInfo.info = true;
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
            hi2 hi2Var = new hi2((byte) 0);
            if (this.a1) {
                i = 8;
            } else {
                i = 0;
            }
            connectionsManager.sendRequest(tL_payments_clearSavedInfo, hi2Var, i);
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
                    ek.c0(this.currentAccount, tL_error, this, tLObject, new Object[0]);
                    return;
            }
        }
    }

    public final void F0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, String str) {
        String G;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new wa1((byte) 8, this, z), 8);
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
                T0(on6.M0(2131689472, null), on6.M0(2131747051, null));
            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = on6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = on6.G(intValue / 60, "Minutes", new Object[0]);
                }
                T0(on6.M0(2131689472, null), on6.a0("FloodWaitTime", null, 2131750640, G));
            } else {
                T0(on6.M0(2131689472, null), tL_error.text);
            }
        } else {
            this.g0 = Utilities.z(tL_error.text).intValue();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(on6.M0(2131747437, null), new mt6(this, str, (byte) 19));
            String M0 = on6.M0(2131742240, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.X = M0;
            eeVar.V = on6.M0(2131742241, null);
            Dialog showDialog = showDialog(eeVar);
            if (showDialog != null) {
                showDialog.setCanceledOnTouchOutside(false);
                showDialog.setCancelable(false);
            }
        }
    }

    public final void G0(boolean z, String str, String str2, TL_account.updatePasswordSettings updatepasswordsettings) {
        el1 el1Var = new el1(this, z, str, (byte) 13);
        if (!z) {
            byte[] j1 = cm.j1(str2);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.e0.new_algo;
            if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                updatepasswordsettings.new_settings.new_password_hash = q8a.b(j1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                if (updatepasswordsettings.new_settings.new_password_hash == null) {
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    tL_error.text = "ALGO_INVALID";
                    el1Var.run(null, tL_error);
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, el1Var, 10);
                return;
            }
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "PASSWORD_HASH_INVALID";
            el1Var.run(null, tL_error2);
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, el1Var, 10);
    }

    public final void H0(TLObject tLObject, TLRPC.TL_error tL_error) {
        R0(false);
        V0(true, false);
        if (tL_error != null) {
            ek.c0(this.currentAccount, tL_error, this, tLObject, new Object[0]);
        }
    }

    public final void I0() {
        if (this.i0) {
            return;
        }
        this.i0 = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new gh8(this, (byte) 1), 10);
    }

    public final boolean J0(aw5 aw5Var, Activity activity) {
        int i = 0;
        if (this.f1 != null) {
            if (aw5Var != null) {
                ArrayList arrayList = new ArrayList(aw5Var.getFragmentStack());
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
        if (((str != null && str.equalsIgnoreCase(getMessagesController().q4.O0.f) && this.S0 == null) || (this.S0 != null && getMessagesController().q4.Q0.f != null && Objects.equals(this.S0, getMessagesController().q4.Q0.f))) && aw5Var != null) {
            ArrayList arrayList2 = new ArrayList(aw5Var.getFragmentStack());
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj2;
                if ((eVar2 instanceof zw1) || (eVar2 instanceof PremiumPreviewFragment)) {
                    eVar2.removeSelfFromStack();
                }
            }
            PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, null);
            premiumPreviewFragment.t0 = true;
            ((ActionBarLayout) aw5Var).S(premiumPreviewFragment, !isFinishing());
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
        cm.w1(this.fragmentView);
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
        TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = new TLRPC.TL_payments_sendPaymentForm();
        TLRPC.InputInvoice inputInvoice = this.f1;
        if (inputInvoice != null) {
            tL_payments_sendPaymentForm.invoice = inputInvoice;
        } else if (this.R0 != null) {
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = getMessagesController().m1(this.R0.k.peer_id);
            tL_inputInvoiceMessage.msg_id = this.R0.f1();
            tL_payments_sendPaymentForm.invoice = tL_inputInvoiceMessage;
        } else {
            TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
            tL_inputInvoiceSlug.slug = this.S0;
            tL_payments_sendPaymentForm.invoice = tL_inputInvoiceSlug;
        }
        tL_payments_sendPaymentForm.form_id = this.G0.form_id;
        if (ztc.h(this.currentAccount).y != null && this.C0 != null) {
            TLRPC.TL_inputPaymentCredentialsSaved tL_inputPaymentCredentialsSaved = new TLRPC.TL_inputPaymentCredentialsSaved();
            tL_payments_sendPaymentForm.credentials = tL_inputPaymentCredentialsSaved;
            tL_inputPaymentCredentialsSaved.id = this.C0.id;
            tL_inputPaymentCredentialsSaved.tmp_password = ztc.h(this.currentAccount).y.tmp_password;
        } else {
            TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay = this.N0;
            if (tL_inputPaymentCredentialsGooglePay != null) {
                tL_payments_sendPaymentForm.credentials = tL_inputPaymentCredentialsGooglePay;
            } else {
                TLRPC.TL_inputPaymentCredentials tL_inputPaymentCredentials = new TLRPC.TL_inputPaymentCredentials();
                tL_payments_sendPaymentForm.credentials = tL_inputPaymentCredentials;
                tL_inputPaymentCredentials.save = this.Y0;
                tL_inputPaymentCredentials.data = new TLRPC.TL_dataJSON();
                tL_payments_sendPaymentForm.credentials.data.data = this.A0;
            }
        }
        TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo = this.I0;
        if (tL_payments_validatedRequestedInfo != null && (str = tL_payments_validatedRequestedInfo.id) != null) {
            tL_payments_sendPaymentForm.requested_info_id = str;
            tL_payments_sendPaymentForm.flags |= 1;
        }
        TLRPC.TL_shippingOption tL_shippingOption = this.K0;
        if (tL_shippingOption != null) {
            tL_payments_sendPaymentForm.shipping_option_id = tL_shippingOption.id;
            tL_payments_sendPaymentForm.flags |= 2;
        }
        if ((this.G0.invoice.flags & 256) != 0) {
            Long l = this.L0;
            if (l != null) {
                j = l.longValue();
            } else {
                j = 0;
            }
            tL_payments_sendPaymentForm.tip_amount = j;
            tL_payments_sendPaymentForm.flags |= 4;
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
        ym7 ym7Var = new ym7(this, tL_payments_sendPaymentForm, (byte) 6);
        if (this.a1) {
            i = 8;
        }
        connectionsManager.sendRequest(tL_payments_sendPaymentForm, ym7Var, i | 2);
    }

    public final void N0() {
        TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo;
        if (this.U0) {
            return;
        }
        V0(true, true);
        TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo2 = new TLRPC.TL_payments_validateRequestedInfo();
        this.M0 = tL_payments_validateRequestedInfo2;
        TLRPC.InputInvoice inputInvoice = this.f1;
        if (inputInvoice != null) {
            tL_payments_validateRequestedInfo2.invoice = inputInvoice;
        } else {
            if (this.R0 != null) {
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = getMessagesController().m1(this.R0.k.peer_id);
                tL_inputInvoiceMessage.msg_id = this.R0.f1();
                tL_payments_validateRequestedInfo = this.M0;
                tL_payments_validateRequestedInfo.invoice = tL_inputInvoiceMessage;
            } else {
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                tL_inputInvoiceSlug.slug = this.S0;
                tL_payments_validateRequestedInfo = this.M0;
                tL_payments_validateRequestedInfo.invoice = tL_inputInvoiceSlug;
            }
            tL_payments_validateRequestedInfo2 = tL_payments_validateRequestedInfo;
        }
        tL_payments_validateRequestedInfo2.save = this.X0;
        tL_payments_validateRequestedInfo2.info = new TLRPC.TL_paymentRequestedInfo();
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
        TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo3 = this.M0;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
        TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo4 = this.M0;
        ym7 ym7Var = new ym7(this, tL_payments_validateRequestedInfo3, (byte) 5);
        if (!this.a1) {
            i = 0;
        }
        connectionsManager.sendRequest(tL_payments_validateRequestedInfo4, ym7Var, i | 2);
    }

    public final void O0(boolean z) {
        String obj;
        String str;
        if (!z && this.W.getVisibility() == 0) {
            String text = this.W.getText();
            if (text.length() == 0) {
                a04 a04Var = this.W;
                try {
                    a04Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                cm.D3(2.5f, a04Var, null);
                return;
            }
            V0(true, true);
            TL_account.confirmPasswordEmail confirmpasswordemail = new TL_account.confirmPasswordEmail();
            confirmpasswordemail.code = text;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(confirmpasswordemail, new gh8(this, (byte) 2), 10);
            return;
        }
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        if (z) {
            this.n.setVisibility(0);
            TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
            updatepasswordsettings.new_settings = passwordinputsettings;
            passwordinputsettings.flags = 2;
            passwordinputsettings.email = "";
            updatepasswordsettings.password = new TLRPC.TL_inputCheckPasswordEmpty();
            str = null;
            obj = null;
        } else {
            obj = this.f[0].getText().toString();
            if (TextUtils.isEmpty(obj)) {
                S0(0);
                return;
            } else if (!obj.equals(this.f[1].getText().toString())) {
                try {
                    Toast.makeText(getParentActivity(), on6.M0(2131747052, null), 0).show();
                } catch (Exception e) {
                    pj4.g(e, true);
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
                    updatepasswordsettings.password = new TLRPC.TL_inputCheckPasswordEmpty();
                    TL_account.passwordInputSettings passwordinputsettings2 = new TL_account.passwordInputSettings();
                    updatepasswordsettings.new_settings = passwordinputsettings2;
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
        Utilities.e.b(new bn7(this, z, str, obj, updatepasswordsettings, (byte) 15));
    }

    public final void P0(TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo) {
        int i;
        int i2;
        int i3;
        boolean z;
        TLRPC.TL_postAddress tL_postAddress = tL_paymentRequestedInfo.shipping_address;
        boolean z2 = true;
        m3c[] m3cVarArr = this.c0;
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
            ny6.v(sb, ", ", str4, ", ", str5);
            m3cVarArr[2].b(2131232286, y40.k(sb, ", ", str6), on6.M0(2131746987, null), true);
        }
        m3c m3cVar = m3cVarArr[2];
        int i4 = 8;
        if (tL_paymentRequestedInfo.shipping_address != null) {
            i = 0;
        } else {
            i = 8;
        }
        m3cVar.setVisibility(i);
        String str7 = tL_paymentRequestedInfo.name;
        if (str7 != null) {
            m3cVarArr[3].b(2131232114, str7, on6.M0(2131747018, null), true);
        }
        m3c m3cVar2 = m3cVarArr[3];
        if (tL_paymentRequestedInfo.name != null) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        m3cVar2.setVisibility(i2);
        if (tL_paymentRequestedInfo.phone != null) {
            m3c m3cVar3 = m3cVarArr[4];
            String f = om8.g().f(tL_paymentRequestedInfo.phone);
            String M0 = on6.M0(2131747016, null);
            if (tL_paymentRequestedInfo.email == null && this.K0 == null) {
                z = false;
            } else {
                z = true;
            }
            m3cVar3.b(2131232097, f, M0, z);
        }
        m3c m3cVar4 = m3cVarArr[4];
        if (tL_paymentRequestedInfo.phone != null) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        m3cVar4.setVisibility(i3);
        String str8 = tL_paymentRequestedInfo.email;
        if (str8 != null) {
            m3c m3cVar5 = m3cVarArr[5];
            String M02 = on6.M0(2131747021, null);
            if (this.K0 == null) {
                z2 = false;
            }
            m3cVar5.b(2131232236, str8, M02, z2);
        }
        m3c m3cVar6 = m3cVarArr[5];
        if (tL_paymentRequestedInfo.email != null) {
            i4 = 0;
        }
        m3cVar6.setVisibility(i4);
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
        m3c m3cVar = this.c0[0];
        if (m3cVar != null) {
            m3cVar.setEnabled(!this.T0);
        }
    }

    public final void S0(int i) {
        EditTextBoldCursor editTextBoldCursor = this.f[i];
        try {
            editTextBoldCursor.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        cm.D3(2.5f, editTextBoldCursor, null);
    }

    public final void T0(String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(on6.M0(2131747437, null), null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = str;
        eeVar.X = str2;
        showDialog(eeVar);
    }

    public final void U0(Runnable runnable) {
        jz0 i = wz8.i(getParentActivity(), false, 1, null);
        i.R = on6.M0(2131747020, null);
        i.S = true;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard = this.C0;
        if (tL_paymentSavedCredentialsCard != null) {
            arrayList.add(tL_paymentSavedCredentialsCard.title);
            arrayList2.add(2131232287);
        } else {
            String str = this.B0;
            if (str != null) {
                arrayList.add(str);
                arrayList2.add(2131232287);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList<TLRPC.TL_paymentSavedCredentialsCard> arrayList4 = this.G0.saved_credentials;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard2 = arrayList4.get(i2);
            i2++;
            TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard3 = tL_paymentSavedCredentialsCard2;
            TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard4 = this.C0;
            if (tL_paymentSavedCredentialsCard4 == null || !Objects.equals(tL_paymentSavedCredentialsCard3.id, tL_paymentSavedCredentialsCard4.id)) {
                arrayList.add(tL_paymentSavedCredentialsCard3.title);
                arrayList2.add(2131232287);
                arrayList3.add(tL_paymentSavedCredentialsCard3);
            }
        }
        ArrayList<TLRPC.TL_paymentFormMethod> arrayList5 = this.G0.additional_methods;
        int size2 = arrayList5.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.TL_paymentFormMethod tL_paymentFormMethod = arrayList5.get(i3);
            i3++;
            arrayList.add(tL_paymentFormMethod.title);
            arrayList2.add(2131232289);
        }
        arrayList.add(on6.M0(2131747019, null));
        arrayList2.add(2131232058);
        int[] iArr = new int[arrayList2.size()];
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            iArr[i4] = ((Integer) arrayList2.get(i4)).intValue();
        }
        jh jhVar = new jh(this, runnable, arrayList3, arrayList, (byte) 1);
        i.O = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        i.P = iArr;
        i.N = jhVar;
        showDialog(i);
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
                s03 s03Var = this.r;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(s03Var, property4, 0.1f);
                s03 s03Var2 = this.r;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(s03Var2, property5, 0.1f);
                s03 s03Var3 = this.r;
                Property property6 = View.ALPHA;
                animatorSet4.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(s03Var3, property6, 0.0f));
                if (!isFinishing()) {
                    this.w.playTogether(ObjectAnimator.ofFloat(this.n.getContentView(), property4, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), property5, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), property6, 1.0f));
                }
            }
            this.w.addListener(new di8(this, z2, (byte) 0));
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
                s03 s03Var4 = this.s;
                Property property10 = View.SCALE_X;
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(s03Var4, property10, 0.1f);
                s03 s03Var5 = this.s;
                Property property11 = View.SCALE_Y;
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(s03Var5, property11, 0.1f);
                s03 s03Var6 = this.s;
                Property property12 = View.ALPHA;
                animatorSet6.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(s03Var6, property12, 0.0f), ObjectAnimator.ofFloat(this.Y, property10, 1.0f), ObjectAnimator.ofFloat(this.Y, property11, 1.0f), ObjectAnimator.ofFloat(this.Y, property12, 1.0f));
            }
            this.w.addListener(new di8(this, z2, (byte) 1));
            this.w.setDuration(150L);
            this.w.start();
        }
    }

    public final void W0(String str) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(2131746960, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = cm.V2(on6.a0("PaymentTransactionMessage2", null, 2131746961, str, this.t0, this.u0));
        alertDialog$Builder.j(on6.M0(2131751730, null), new lh8(this, (byte) 5));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        showDialog(eeVar);
    }

    public final void X0() {
        if (this.y0 == 6) {
            r3c[] r3cVarArr = this.Q;
            if (r3cVarArr[2] != null) {
                int i = 0;
                this.n.setVisibility(0);
                TL_account.Password password = this.e0;
                ArrayList arrayList = this.N;
                qq5[] qq5VarArr = this.M;
                z4c[] z4cVarArr = this.R;
                if (password == null) {
                    V0(true, true);
                    r3cVarArr[2].setVisibility(8);
                    z4cVarArr[0].setVisibility(8);
                    z4cVarArr[1].setVisibility(8);
                    this.W.setVisibility(8);
                    qq5VarArr[0].setVisibility(8);
                    qq5VarArr[1].setVisibility(8);
                    r3cVarArr[0].setVisibility(8);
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
                    r3c r3cVar = r3cVarArr[2];
                    String str = this.e0.email_unconfirmed_pattern;
                    if (str == null) {
                        str = "";
                    }
                    r3cVar.setText(on6.a0("EmailPasswordConfirmText2", null, 2131751158, str));
                    r3cVarArr[2].setVisibility(0);
                    z4cVarArr[0].setVisibility(0);
                    z4cVarArr[1].setVisibility(0);
                    this.W.setVisibility(0);
                    r3cVarArr[1].setText("");
                    qq5VarArr[0].setVisibility(8);
                    qq5VarArr[1].setVisibility(8);
                    r3cVarArr[0].setVisibility(8);
                    for (int i3 = 0; i3 < 3; i3++) {
                        ((View) this.f[i3].getParent()).setVisibility(8);
                    }
                    while (i < arrayList.size()) {
                        ((View) arrayList.get(i)).setVisibility(8);
                        i++;
                    }
                    return;
                }
                r3cVarArr[2].setVisibility(8);
                z4cVarArr[0].setVisibility(8);
                z4cVarArr[1].setVisibility(8);
                r3cVarArr[1].setText(on6.M0(2131746997, null));
                this.W.setVisibility(8);
                qq5VarArr[0].setVisibility(0);
                qq5VarArr[1].setVisibility(0);
                r3cVarArr[0].setVisibility(0);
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
        r3c[] r3cVarArr = this.Q;
        if (r3cVarArr[0] != null) {
            aua[] auaVarArr = this.O;
            if (auaVarArr[2] != null) {
                TLRPC.PaymentForm paymentForm = this.G0;
                if ((!paymentForm.password_missing && !paymentForm.can_save_credentials) || (this.x != null && this.D0)) {
                    this.P.setVisibility(8);
                    r3cVarArr[0].setVisibility(8);
                    aua auaVar = auaVarArr[2];
                    m7c.Z(auaVar, auaVar.getContext(), 2131231238, j6c.V6);
                    return;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131747027, null));
                if (this.G0.password_missing) {
                    I0();
                    spannableStringBuilder.append((CharSequence) "\n");
                    int length = spannableStringBuilder.length();
                    String M0 = on6.M0(2131747026, null);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    spannableStringBuilder.append((CharSequence) M0);
                    if (indexOf != -1 && lastIndexOf != -1) {
                        int i = indexOf + length;
                        int i2 = lastIndexOf + length;
                        r3cVarArr[0].getTextView().setMovementMethod(new yl((byte) 0));
                        spannableStringBuilder.replace(i2, i2 + 1, (CharSequence) "");
                        spannableStringBuilder.replace(i, i + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new ii8(this), i, i2 - 1, 33);
                    }
                }
                this.P.setEnabled(true);
                r3cVarArr[0].setText(spannableStringBuilder);
                this.P.setVisibility(0);
                r3cVarArr[0].setVisibility(0);
                aua auaVar2 = auaVarArr[2];
                m7c.Z(auaVar2, auaVar2.getContext(), 2131231237, j6c.V6);
            }
        }
    }

    public final void Z0() {
        this.V0[0] = o0(this.x0);
        this.V.a(on6.M0(2131746959, null), this.V0[0], true);
        TextView textView = this.Y;
        if (textView != null) {
            textView.setText(on6.a0("PaymentCheckoutPay", null, 2131747017, this.V0[0]));
        }
        if (this.w0 != null) {
            int themedColor = getThemedColor(j6c.Ni);
            int childCount = this.w0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                TextView textView2 = (TextView) this.w0.getChildAt(i);
                if (textView2.getTag().equals(this.L0)) {
                    j6c.A1(themedColor, textView2.getBackground());
                    m7c.X(textView2, j6c.Oi, this.c1);
                } else {
                    j6c.A1(536870911 & themedColor, textView2.getBackground());
                    m7c.X(textView2, j6c.T8, this.c1);
                }
                textView2.invalidate();
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.D6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.b7));
        hashSet.add(Integer.valueOf(j6c.a7));
        hashSet.add(Integer.valueOf(j6c.y7));
        hashSet.add(Integer.valueOf(j6c.x7));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override
    public final android.view.View createView(android.content.Context r42) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.p.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.r0) {
            TLRPC.PaymentForm paymentForm = this.G0;
            paymentForm.password_missing = false;
            paymentForm.can_save_credentials = true;
            Y0();
        } else if (i == v18.t0) {
            TLRPC.PaymentForm paymentForm2 = this.G0;
            paymentForm2.password_missing = true;
            paymentForm2.can_save_credentials = false;
            Y0();
        } else if (i == v18.c1) {
            this.e1 = true;
            removeSelfFromStack();
        }
    }

    @Override
    public final f6c getResourceProvider() {
        return this.c1;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.I, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.m8));
        arrayList.add(new o7c(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.w8));
        arrayList.add(new o7c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.x8));
        if (this.f != null) {
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new o7c((View) editTextBoldCursorArr[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
                i++;
            }
        } else {
            arrayList.add(new o7c((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.A6));
            arrayList.add(new o7c((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.B6));
        }
        if (this.h != null) {
            for (int i2 = 0; i2 < this.h.length; i2++) {
            }
        }
        int i3 = 0;
        while (true) {
            qq5[] qq5VarArr = this.M;
            if (i3 >= qq5VarArr.length) {
                break;
            }
            arrayList.add(new o7c(qq5VarArr[i3], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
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
            arrayList.add(new o7c((View) arrayList2.get(i6), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
            i6++;
        }
        int i7 = 1;
        arrayList.add(new o7c(this.P, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.G6));
        arrayList.add(new o7c(this.P, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.H6));
        for (int i8 = 0; i8 < this.R.length; i8++) {
        }
        arrayList.add(new o7c(this.Y, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.m6));
        while (true) {
            m3c[] m3cVarArr = this.c0;
            if (i7 < m3cVarArr.length) {
                arrayList.add(new o7c(m3cVarArr[i7], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
                i7++;
            } else {
                arrayList.add(new o7c(this.a0, 268435456, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
                arrayList.add(new o7c(this.a0, 268435456, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.c6));
                return arrayList;
            }
        }
    }

    public final void h0() {
        int i = 0;
        if (ztc.h(this.currentAccount).y != null && ztc.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
            ztc.h(this.currentAccount).y = null;
            ztc.h(this.currentAccount).u(false);
        }
        if (ztc.h(this.currentAccount).y != null) {
            M0();
        } else if (this.f[1].length() == 0) {
            try {
                this.f[1].performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            cm.D3(2.5f, this.f[1], null);
        } else {
            String obj = this.f[1].getText().toString();
            V0(true, true);
            R0(true);
            TL_account.getPassword getpassword = new TL_account.getPassword();
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
            nh8 nh8Var = new nh8(this, obj, getpassword, (byte) 0);
            if (this.a1) {
                i = 8;
            }
            connectionsManager.sendRequest(getpassword, nh8Var, i | 2);
        }
    }

    public final void i0(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        w2a K0 = j6c.K0(true);
        i7c M = m7c.M(j6c.X5);
        i7c M2 = m7c.M(j6c.c6);
        frameLayout.setBackground(K0);
        m7c.j(frameLayout, K0, M, M2, null);
        this.S.setVisibility(8);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T = frameLayout2;
        frameLayout2.setClickable(true);
        this.T.setFocusable(true);
        this.T.setBackgroundResource(2131231230);
        String str = this.O0;
        FrameLayout frameLayout3 = this.T;
        if (str == null) {
            frameLayout3.setPadding(cm.M(10.0f), cm.M(2.0f), cm.M(10.0f), cm.M(2.0f));
        } else {
            frameLayout3.setPadding(cm.M(2.0f), cm.M(2.0f), cm.M(2.0f), cm.M(2.0f));
        }
        this.S.addView(this.T, zdf.c(48.0f, -1));
        this.T.setOnClickListener(new jh8(this, (byte) 14));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setWeightSum(2.0f);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(1);
        linearLayout.setDuplicateParentStateEnabled(true);
        this.T.addView(linearLayout, zdf.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setDuplicateParentStateEnabled(true);
        imageView.setImageResource(2131230912);
        linearLayout.addView(imageView, zdf.l(1.0f, -1, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setDuplicateParentStateEnabled(true);
        imageView2.setImageResource(2131231232);
        this.T.addView(imageView2, zdf.c(-1.0f, -1));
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
                        str = om8.i(telephonyManager.getLine1Number(), false);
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
            pj4.g(e, true);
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
                return gl3.m(inputPeer);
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
        on6.D0();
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
        return on6.D0().p(j, this.G0.invoice.currency);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i == 991) {
            cm.f3(new rh5(this, i2, intent, (byte) 26));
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
        v18.f(this.currentAccount).b(this, v18.r0);
        v18.f(this.currentAccount).b(this, v18.t0);
        if (this.y0 != 4 || this.Z0) {
            v18.f(this.currentAccount).a(this, v18.c1);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ji8 ji8Var = this.X;
        if (ji8Var != null) {
            ji8Var.b();
        }
        int i = 0;
        cm.u(getParentActivity(), false);
        if (!this.e1) {
            this.j1 = 2;
            if (this.d1 != null) {
                aw5 aw5Var = this.parentLayout;
                if (aw5Var != null && aw5Var.getFragmentStack() != null) {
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
        v18.f(this.currentAccount).n(this, v18.r0);
        v18.f(this.currentAccount).n(this, v18.t0);
        if (this.y0 != 4 || this.Z0) {
            v18.f(this.currentAccount).n(this, v18.c1);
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
                pj4.g(e, true);
            }
        }
        try {
            byte b = this.y0;
            if ((b == 2 || b == 6) && (hwa.r.length() == 0 || hwa.z)) {
                getParentActivity().getWindow().clearFlags(8192);
                cm.i2();
            }
        } catch (Throwable th) {
            pj4.g(th, true);
        }
        super.onFragmentDestroy();
        this.U0 = true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        cm.Y2(getParentActivity(), this.classGuid);
        try {
            byte b = this.y0;
            if ((b == 2 || b == 6) && !this.G0.invoice.test) {
                getParentActivity().getWindow().setFlags(8192, 8192);
                cm.i2();
            } else if (hwa.r.length() != 0 && !hwa.z) {
            } else {
                getParentActivity().getWindow().clearFlags(8192);
                cm.i2();
            }
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            ScrollView scrollView = this.I;
            if (scrollView != null) {
                cm.x3(scrollView, getThemedColor(j6c.m8));
            }
            if (this.f != null) {
                getThemedColor(j6c.A6);
                int i = 0;
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            m7c.l(editTextBoldCursor, 30, j6c.A6, this.c1);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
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
                cm.g3(new hh8(this, (byte) 0), 100L);
            } else if (b == 3) {
                this.f[1].requestFocus();
                cm.H3(this.f[1]);
            } else if (b == 4) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                }
            } else if (b == 6 && !this.f0) {
                this.f[0].requestFocus();
                cm.H3(this.f[0]);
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
                        int i4 = v18.c1;
                        if (z2) {
                            v18.f(this.currentAccount).n(this, i4);
                        }
                        v18.f(this.currentAccount).k(i4, new Object[0]);
                        if (getMessagesController().h4 == null) {
                            if (!J0(getParentLayout(), getParentActivity()) && !isFinishing()) {
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        cm.g3(new hh8(this, (byte) 3), 500L);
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
                    pVar4.X = new bi8(this);
                    presentFragment(pVar4, this.W0);
                    return;
                }
                ji8 ji8Var = this.X;
                if (ji8Var != null) {
                    ji8Var.c(this.A0, this.B0, this.Y0, this.N0, null);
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
                    if (ztc.h(this.currentAccount).y != null && ztc.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                        ztc.h(this.currentAccount).y = null;
                        ztc.h(this.currentAccount).u(false);
                    }
                    if (ztc.h(this.currentAccount).y == null) {
                        i2 = 3;
                    }
                } else {
                    i2 = 2;
                }
                if (i2 != 2 && this.B0 == null && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
                    U0(new hh8(this, (byte) 2));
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
        ji8 ji8Var2 = this.X;
        if (ji8Var2 != null) {
            ji8Var2.d(this.M0);
            finishFragment();
            return;
        }
        if (this.G0.invoice.flexible) {
            i = 1;
        } else if (this.C0 == null && this.A0 == null) {
            i = 2;
        } else {
            if (ztc.h(this.currentAccount).y != null && ztc.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                ztc.h(this.currentAccount).y = null;
                ztc.h(this.currentAccount).u(false);
            }
            if (ztc.h(this.currentAccount).y != null) {
                i = 4;
            } else {
                i = 3;
            }
        }
        if (i == 2 && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
            U0(new hh8(this, (byte) 2));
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

    public final void q0(TLRPC.InputInvoice inputInvoice, TLRPC.PaymentForm paymentForm, ug7 ug7Var, String str, int i, TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo, TLRPC.TL_shippingOption tL_shippingOption, Long l, String str2, String str3, TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, org.telegram.ui.ActionBar.e eVar, boolean z2) {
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
        this.R0 = ug7Var;
        this.S0 = str;
        this.f1 = inputInvoice;
        this.Y0 = z;
        this.a1 = z2;
        this.W0 = ("stripe".equals(paymentForm.native_provider) || "smartglocal".equals(this.G0.native_provider)) ? false : true;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(paymentForm.bot_id));
        this.p0 = X1;
        if (X1 != null) {
            this.t0 = X1.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = paymentForm.title;
        this.M0 = tL_payments_validateRequestedInfo;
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
            q10 q10Var = new q10();
            if (this.G0.invoice.test) {
                b = 3;
            } else {
                b = 1;
            }
            if (b != 2 && b != 1 && b != 3) {
                Locale locale = Locale.US;
                nn6.k(le9.l(b, "Invalid environment value "));
                return;
            }
            q10Var.a = b;
            this.e = new ta5(context, t9d.a, new s9d(q10Var), sa5.c);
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
            mif.i(jSONObject, "isReadyToPayRequestJson cannot be null!");
            obj.f = jSONObject;
            di4 di4Var = this.e;
            di4Var.getClass();
            e2c b2 = f2c.b();
            b2.d = (char) 23705;
            b2.a = new pf9((Object) obj, (byte) 25);
            di4Var.e(0, b2.a()).addOnCompleteListener(getParentActivity(), new lh8(this, (byte) 0));
        }
    }

    public final void s0(TLObject tLObject, TLRPC.TL_error tL_error, TL_account.getTmpPassword gettmppassword) {
        V0(true, false);
        R0(false);
        if (tLObject != null) {
            this.z0 = true;
            ztc.h(this.currentAccount).y = (TL_account.tmpPassword) tLObject;
            ztc.h(this.currentAccount).u(false);
            p0();
        } else if (tL_error.text.equals("PASSWORD_HASH_INVALID")) {
            try {
                this.f[1].performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            cm.D3(3.25f, this.f[1], null);
            this.f[1].setText("");
        } else {
            ek.c0(this.currentAccount, tL_error, this, gettmppassword, new Object[0]);
        }
    }

    public final void t0(TL_account.Password password, byte[] bArr) {
        byte[] bArr2;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            bArr2 = q8a.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        } else {
            bArr2 = null;
        }
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.period = 1800;
        ym7 ym7Var = new ym7(this, gettmppassword, (byte) 7);
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            TLRPC.TL_inputCheckPasswordSRP d = q8a.d(bArr2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            gettmppassword.password = d;
            if (d == null) {
                TLRPC.TL_error tL_error = new TLRPC.TL_error();
                tL_error.text = "ALGO_INVALID";
                ym7Var.run(null, tL_error);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(gettmppassword, ym7Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "PASSWORD_HASH_INVALID";
        ym7Var.run(null, tL_error2);
    }

    public final void u0(TLRPC.TL_error tL_error, TLObject tLObject, String str, TL_account.getPassword getpassword) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            if (!TwoStepVerificationActivity.i0(password, false)) {
                ek.u0(getParentActivity(), on6.M0(2131743342, null), true);
                return;
            } else if (!password.has_password) {
                this.z0 = false;
                p0();
                return;
            } else {
                Utilities.e.b(new yf8(this, password, cm.j1(str), false, (byte) 3));
                return;
            }
        }
        ek.c0(this.currentAccount, tL_error, this, getpassword, new Object[0]);
        V0(true, false);
        R0(false);
    }

    public final void v0(android.view.View r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.p.v0(android.view.View, java.lang.String):void");
    }

    public final void w0() {
        TL_account.resendPasswordEmail resendpasswordemail = new TL_account.resendPasswordEmail();
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
        int i = 0;
        hi2 hi2Var = new hi2((byte) 0);
        if (this.a1) {
            i = 8;
        }
        connectionsManager.sendRequest(resendpasswordemail, hi2Var, i);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(2131745723, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.X = M0;
        eeVar.V = on6.M0(2131689472, null);
        alertDialog$Builder.j(on6.M0(2131747437, null), null);
        showDialog(eeVar);
    }

    public final void x0(TLObject tLObject) {
        org.telegram.ui.ActionBar.e Q;
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            fhb.v1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.c1);
        } else if ((tLObject instanceof TLRPC.PaymentReceipt) && (Q = LaunchActivity.Q()) != 0) {
            ?? obj = new Object();
            obj.a = true;
            p pVar = new p((TLRPC.PaymentReceipt) tLObject);
            pVar.g1 = this.g1;
            pVar.h1 = this.h1;
            Q.showAsSheet(pVar, obj);
        }
    }

    public final void y0(w41 w41Var, boolean z, TLRPC.Message[] messageArr) {
        w41Var.b();
        if (z) {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(zw1.ja(messageArr[0].id, ug7.B0(messageArr[0])));
                return;
            }
            return;
        }
        TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
        tL_payments_getPaymentReceipt.msg_id = messageArr[0].id;
        tL_payments_getPaymentReceipt.peer = ep7.s1(this.currentAccount).m1(messageArr[0].peer_id);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getPaymentReceipt, new gh8(this, (byte) 0), 2);
    }

    @Override
    public final boolean presentFragment(org.telegram.ui.ActionBar.e eVar, boolean z) {
        K0(eVar);
        return super.presentFragment(eVar, z);
    }

    public p(TLRPC.PaymentForm paymentForm, ug7 ug7Var, String str, org.telegram.ui.ActionBar.e eVar) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new qq5[3];
        this.N = new ArrayList();
        this.O = new aua[3];
        this.Q = new r3c[3];
        this.R = new z4c[2];
        this.c0 = new m3c[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.Z0 = true;
        q0(null, paymentForm, ug7Var, str, 4, null, null, null, null, null, null, false, null, eVar, false);
    }

    public p(TLRPC.InputInvoice inputInvoice, TLRPC.PaymentForm paymentForm, ug7 ug7Var, String str, int i, TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo, TLRPC.TL_shippingOption tL_shippingOption, Long l, String str2, String str3, TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new qq5[3];
        this.N = new ArrayList();
        this.O = new aua[3];
        this.Q = new r3c[3];
        this.R = new z4c[2];
        this.c0 = new m3c[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        q0(inputInvoice, paymentForm, ug7Var, str, i, tL_payments_validatedRequestedInfo, tL_shippingOption, l, str2, str3, tL_payments_validateRequestedInfo, z, tL_inputPaymentCredentialsGooglePay, eVar, z2);
    }

    public p(TLRPC.PaymentForm paymentForm, TLRPC.InputInvoice inputInvoice, org.telegram.ui.ActionBar.e eVar) {
        this(inputInvoice, paymentForm, null, null, 4, null, null, null, null, null, null, false, null, eVar, false);
        this.Z0 = true;
    }
}
