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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class p extends org.telegram.ui.ActionBar.e implements a38 {
    public static final List k1 = Arrays.asList("http", "https");
    public static final List l1 = Collections.singletonList("tg");
    public String A0;
    public String B0;
    public s6c C0;
    public boolean D0;
    public w23 E0;
    public String F0;
    public TLRPC.PaymentForm G0;
    public boolean H;
    public final doc H0;
    public ScrollView I;
    public TLRPC.TL_payments_validatedRequestedInfo I0;
    public boolean J;
    public r6c J0;
    public boolean K;
    public u8c K0;
    public TextView L;
    public Long L0;
    public final or5[] M;
    public jfd M0;
    public final ArrayList N;
    public TLRPC.TL_inputPaymentCredentialsGooglePay N0;
    public final iva[] O;
    public String O0;
    public lod P;
    public String P0;
    public final xod[] Q;
    public JSONObject Q0;
    public final fqd[] R;
    public vh7 R0;
    public FrameLayout S;
    public String S0;
    public FrameLayout T;
    public boolean T0;
    public LinearLayout U;
    public boolean U0;
    public jpd V;
    public String[] V0;
    public d14 W;
    public boolean W0;
    public rj8 X;
    public boolean X0;
    public TextView Y;
    public boolean Y0;
    public nn9 Z;
    public boolean Z0;
    public final ArrayList a;
    public pj8 a0;
    public boolean a1;
    public final HashMap b;
    public tj8 b0;
    public boolean b1;
    public final HashMap c;
    public final sod[] c0;
    public krd c1;
    public final HashMap d;
    public float d0;
    public sj8 d1;
    public aj4 e;
    public TL_account.Password e0;
    public boolean e1;
    public EditTextBoldCursor[] f;
    public boolean f0;
    public TLRPC.InputInvoice f1;
    public int g0;
    public qhe g1;
    public xj9[] h;
    public oi8 h0;
    public qhe h1;
    public boolean i0;
    public v42 i1;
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
    public m13 r;
    public boolean r0;
    public m13 s;
    public boolean s0;
    public String t0;
    public String u0;
    public org.telegram.ui.ActionBar.e v0;
    public AnimatorSet w;
    public yi8 w0;
    public WebView x;
    public ArrayList x0;
    public String y;
    public byte y0;
    public boolean z0;

    public p(doc docVar) {
        super(null);
        jfd jfdVar;
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new or5[3];
        this.N = new ArrayList();
        this.O = new iva[3];
        this.Q = new xod[3];
        this.R = new fqd[2];
        this.c0 = new sod[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.y0 = (byte) 5;
        TLRPC.PaymentForm paymentForm = new TLRPC.PaymentForm();
        this.G0 = paymentForm;
        this.H0 = docVar;
        paymentForm.bot_id = docVar.bot_id;
        paymentForm.invoice = docVar.invoice;
        paymentForm.provider_id = docVar.provider_id;
        paymentForm.users = docVar.users;
        this.K0 = docVar.shipping;
        long j = docVar.tip_amount;
        if (j != 0) {
            this.L0 = Long.valueOf(j);
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(docVar.bot_id));
        this.p0 = b2;
        if (b2 != null) {
            this.t0 = b2.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = docVar.title;
        if (docVar.info != null) {
            this.M0 = new TLMethod();
            if (this.R0 != null) {
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = getMessagesController().n1(docVar.bot_id);
                jfdVar = this.M0;
                jfdVar.invoice = tL_inputInvoiceMessage;
            } else {
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                tL_inputInvoiceSlug.slug = this.S0;
                jfdVar = this.M0;
                jfdVar.invoice = tL_inputInvoiceSlug;
            }
            jfdVar.info = docVar.info;
        }
        this.B0 = docVar.credentials_title;
    }

    public static JSONObject l0() {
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
        if (tLObject instanceof foc) {
            wib.v1(getParentActivity(), this.currentAccount, (foc) tLObject, this.c1);
        } else if ((tLObject instanceof doc) && (R = LaunchActivity.R()) != 0) {
            ?? obj = new Object();
            obj.a = true;
            p pVar = new p((doc) tLObject);
            pVar.g1 = this.g1;
            pVar.h1 = this.h1;
            R.showAsSheet(pVar, obj);
        }
    }

    public final void B0(q51 q51Var, boolean z, TLRPC.Message message) {
        q51Var.b();
        if (z) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                T.presentFragment(rx1.qa(message.id, vh7.E0(message)));
                return;
            }
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.msg_id = message.id;
        tLMethod.peer = kq7.w1(this.currentAccount).q1(message.peer_id);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ni8(this, (byte) 3), 2);
    }

    public final void C0(TLRPC.TL_error tL_error, yed yedVar) {
        dl.c0(this.currentAccount, tL_error, this, yedVar, new Object[0]);
        R0(false);
        V0(false, false);
        this.e1 = true;
        this.j1 = 4;
        sj8 sj8Var = this.d1;
        if (sj8Var != null) {
            sj8Var.c(4);
        }
    }

    public final void D0(TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo) {
        int i;
        this.I0 = tL_payments_validatedRequestedInfo;
        if (this.G0.saved_info != null && !this.X0) {
            ?? tLMethod = new TLMethod();
            tLMethod.info = true;
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
            cj2 cj2Var = new cj2((byte) 0);
            if (this.a1) {
                i = 8;
            } else {
                i = 0;
            }
            connectionsManager.sendRequest(tLMethod, cj2Var, i);
        }
        q0();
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
                    dl.c0(this.currentAccount, tL_error, this, tLObject, new Object[0]);
                    return;
            }
        }
    }

    public final void F0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, String str) {
        String G;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new pb1((byte) 8, this, z), 8);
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
                q0();
            }
        } else if (!tL_error.text.equals("EMAIL_UNCONFIRMED") && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if (tL_error.text.equals("EMAIL_INVALID")) {
                T0(qo6.M0(2131689472, null), qo6.M0(2131747010, null));
            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = qo6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = qo6.G(intValue / 60, "Minutes", new Object[0]);
                }
                T0(qo6.M0(2131689472, null), qo6.a0("FloodWaitTime", null, 2131750604, G));
            } else {
                T0(qo6.M0(2131689472, null), tL_error.text);
            }
        } else {
            this.g0 = Utilities.z(tL_error.text).intValue();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(qo6.M0(2131747396, null), new tt6(this, str, (byte) 21));
            String M0 = qo6.M0(2131742167, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.X = M0;
            dfVar.V = qo6.M0(2131742168, null);
            Dialog showDialog = showDialog(dfVar);
            if (showDialog != null) {
                showDialog.setCanceledOnTouchOutside(false);
                showDialog.setCancelable(false);
            }
        }
    }

    public final void G0(boolean z, String str, String str2, dvc dvcVar) {
        wl1 wl1Var = new wl1(this, z, str, (byte) 13);
        if (!z) {
            byte[] k12 = an.k1(str2);
            n6c n6cVar = this.e0.new_algo;
            if (n6cVar instanceof o6c) {
                dvcVar.new_settings.new_password_hash = c6h.b(k12, (o6c) n6cVar);
                if (dvcVar.new_settings.new_password_hash == null) {
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    tL_error.text = "ALGO_INVALID";
                    wl1Var.run(null, tL_error);
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(dvcVar, wl1Var, 10);
                return;
            }
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "PASSWORD_HASH_INVALID";
            wl1Var.run(null, tL_error2);
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(dvcVar, wl1Var, 10);
    }

    public final void H0(TLRPC.TL_error tL_error, TLMethod tLMethod) {
        R0(false);
        V0(true, false);
        if (tL_error != null) {
            dl.c0(this.currentAccount, tL_error, this, tLMethod, new Object[0]);
        }
    }

    public final void I0() {
        if (this.i0) {
            return;
        }
        this.i0 = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new ni8(this, (byte) 1), 10);
    }

    public final boolean J0(yw5 yw5Var, Activity activity) {
        int i = 0;
        if (this.f1 != null) {
            if (yw5Var != null) {
                ArrayList arrayList = new ArrayList(yw5Var.getFragmentStack());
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
        if (((str != null && str.equalsIgnoreCase(getMessagesController().r4.V0.f) && this.S0 == null) || (this.S0 != null && getMessagesController().r4.X0.f != null && Objects.equals(this.S0, getMessagesController().r4.X0.f))) && yw5Var != null) {
            ArrayList arrayList2 = new ArrayList(yw5Var.getFragmentStack());
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj2;
                if ((eVar2 instanceof rx1) || (eVar2 instanceof PremiumPreviewFragment)) {
                    eVar2.removeSelfFromStack();
                }
            }
            PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, null);
            premiumPreviewFragment.t0 = true;
            ((ActionBarLayout) yw5Var).T(premiumPreviewFragment, !isFinishing());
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
        an.x1(this.fragmentView);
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
        ?? tLMethod = new TLMethod();
        TLRPC.InputInvoice inputInvoice = this.f1;
        if (inputInvoice != null) {
            tLMethod.invoice = inputInvoice;
        } else if (this.R0 != null) {
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = getMessagesController().q1(this.R0.k.peer_id);
            tL_inputInvoiceMessage.msg_id = this.R0.i1();
            tLMethod.invoice = tL_inputInvoiceMessage;
        } else {
            TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
            tL_inputInvoiceSlug.slug = this.S0;
            tLMethod.invoice = tL_inputInvoiceSlug;
        }
        tLMethod.form_id = this.G0.form_id;
        if (mfe.h(this.currentAccount).y != null && this.C0 != null) {
            TLRPC.TL_inputPaymentCredentialsSaved tL_inputPaymentCredentialsSaved = new TLRPC.TL_inputPaymentCredentialsSaved();
            tLMethod.credentials = tL_inputPaymentCredentialsSaved;
            tL_inputPaymentCredentialsSaved.id = this.C0.id;
            tL_inputPaymentCredentialsSaved.tmp_password = mfe.h(this.currentAccount).y.tmp_password;
        } else {
            TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay = this.N0;
            if (tL_inputPaymentCredentialsGooglePay != null) {
                tLMethod.credentials = tL_inputPaymentCredentialsGooglePay;
            } else {
                TLRPC.TL_inputPaymentCredentials tL_inputPaymentCredentials = new TLRPC.TL_inputPaymentCredentials();
                tLMethod.credentials = tL_inputPaymentCredentials;
                tL_inputPaymentCredentials.save = this.Y0;
                tL_inputPaymentCredentials.data = new TLObject();
                tLMethod.credentials.data.data = this.A0;
            }
        }
        TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo = this.I0;
        if (tL_payments_validatedRequestedInfo != null && (str = tL_payments_validatedRequestedInfo.id) != null) {
            tLMethod.requested_info_id = str;
            tLMethod.flags |= 1;
        }
        u8c u8cVar = this.K0;
        if (u8cVar != null) {
            tLMethod.shipping_option_id = u8cVar.id;
            tLMethod.flags |= 2;
        }
        if ((this.G0.invoice.flags & 256) != 0) {
            Long l = this.L0;
            if (l != null) {
                j = l.longValue();
            } else {
                j = 0;
            }
            tLMethod.tip_amount = j;
            tLMethod.flags |= 4;
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
        pk7 pk7Var = new pk7(this, tLMethod, (byte) 8);
        if (this.a1) {
            i = 8;
        }
        connectionsManager.sendRequest(tLMethod, pk7Var, i | 2);
    }

    public final void N0() {
        jfd jfdVar;
        jfd jfdVar2;
        if (this.U0) {
            return;
        }
        V0(true, true);
        ?? tLMethod = new TLMethod();
        this.M0 = tLMethod;
        TLRPC.InputInvoice inputInvoice = this.f1;
        if (inputInvoice != null) {
            tLMethod.invoice = inputInvoice;
            jfdVar2 = tLMethod;
        } else {
            if (this.R0 != null) {
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = getMessagesController().q1(this.R0.k.peer_id);
                tL_inputInvoiceMessage.msg_id = this.R0.i1();
                jfdVar = this.M0;
                jfdVar.invoice = tL_inputInvoiceMessage;
            } else {
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                tL_inputInvoiceSlug.slug = this.S0;
                jfdVar = this.M0;
                jfdVar.invoice = tL_inputInvoiceSlug;
            }
            jfdVar2 = jfdVar;
        }
        jfdVar2.save = this.X0;
        jfdVar2.info = new TLRPC.TL_paymentRequestedInfo();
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
            this.M0.info.shipping_address = new TLObject();
            this.M0.info.shipping_address.street_line1 = this.f[0].getText().toString();
            this.M0.info.shipping_address.street_line2 = this.f[1].getText().toString();
            this.M0.info.shipping_address.city = this.f[2].getText().toString();
            this.M0.info.shipping_address.state = this.f[3].getText().toString();
            z6c z6cVar = this.M0.info.shipping_address;
            String str = this.F0;
            if (str == null) {
                str = "";
            }
            z6cVar.country_iso2 = str;
            z6cVar.post_code = this.f[5].getText().toString();
            this.M0.info.flags |= 8;
        }
        jfd jfdVar3 = this.M0;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
        jfd jfdVar4 = this.M0;
        pk7 pk7Var = new pk7(this, jfdVar3, (byte) 7);
        if (!this.a1) {
            i = 0;
        }
        connectionsManager.sendRequest(jfdVar4, pk7Var, i | 2);
    }

    public final void O0(boolean z) {
        String obj;
        String str;
        if (!z && this.W.getVisibility() == 0) {
            String text = this.W.getText();
            if (text.length() == 0) {
                d14 d14Var = this.W;
                try {
                    d14Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                an.F3(2.5f, d14Var, null);
                return;
            }
            V0(true, true);
            ?? tLMethod = new TLMethod();
            tLMethod.code = text;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ni8(this, (byte) 2), 10);
            return;
        }
        ?? tLMethod2 = new TLMethod();
        if (z) {
            this.n.setVisibility(0);
            TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
            tLMethod2.new_settings = passwordinputsettings;
            passwordinputsettings.flags = 2;
            passwordinputsettings.email = "";
            tLMethod2.password = new TLObject();
            str = null;
            obj = null;
        } else {
            obj = this.f[0].getText().toString();
            if (TextUtils.isEmpty(obj)) {
                S0(0);
                return;
            } else if (!obj.equals(this.f[1].getText().toString())) {
                try {
                    Toast.makeText(getParentActivity(), qo6.M0(2131747011, null), 0).show();
                } catch (Exception e) {
                    mk4.g(e, true);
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
                    tLMethod2.password = new TLObject();
                    TL_account.passwordInputSettings passwordinputsettings2 = new TL_account.passwordInputSettings();
                    tLMethod2.new_settings = passwordinputsettings2;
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
        Utilities.e.b(new io7(this, z, str, obj, (Object) tLMethod2, (byte) 15));
    }

    public final void P0(TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo) {
        int i;
        int i2;
        int i3;
        boolean z;
        z6c z6cVar = tL_paymentRequestedInfo.shipping_address;
        boolean z2 = true;
        sod[] sodVarArr = this.c0;
        if (z6cVar != null) {
            String str = z6cVar.street_line1;
            String str2 = z6cVar.street_line2;
            String str3 = z6cVar.city;
            String str4 = z6cVar.state;
            String str5 = z6cVar.country_iso2;
            String str6 = z6cVar.post_code;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" ");
            sb.append(str2);
            sb.append(", ");
            sb.append(str3);
            qz6.w(sb, ", ", str4, ", ", str5);
            sodVarArr[2].b(2131232287, w50.k(sb, ", ", str6), qo6.M0(2131746946, null), true);
        }
        sod sodVar = sodVarArr[2];
        int i4 = 8;
        if (tL_paymentRequestedInfo.shipping_address != null) {
            i = 0;
        } else {
            i = 8;
        }
        sodVar.setVisibility(i);
        String str7 = tL_paymentRequestedInfo.name;
        if (str7 != null) {
            sodVarArr[3].b(2131232115, str7, qo6.M0(2131746977, null), true);
        }
        sod sodVar2 = sodVarArr[3];
        if (tL_paymentRequestedInfo.name != null) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        sodVar2.setVisibility(i2);
        if (tL_paymentRequestedInfo.phone != null) {
            sod sodVar3 = sodVarArr[4];
            String f = wn8.g().f(tL_paymentRequestedInfo.phone);
            String M0 = qo6.M0(2131746975, null);
            if (tL_paymentRequestedInfo.email == null && this.K0 == null) {
                z = false;
            } else {
                z = true;
            }
            sodVar3.b(2131232098, f, M0, z);
        }
        sod sodVar4 = sodVarArr[4];
        if (tL_paymentRequestedInfo.phone != null) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        sodVar4.setVisibility(i3);
        String str8 = tL_paymentRequestedInfo.email;
        if (str8 != null) {
            sod sodVar5 = sodVarArr[5];
            String M02 = qo6.M0(2131746980, null);
            if (this.K0 == null) {
                z2 = false;
            }
            sodVar5.b(2131232237, str8, M02, z2);
        }
        sod sodVar6 = sodVarArr[5];
        if (tL_paymentRequestedInfo.email != null) {
            i4 = 0;
        }
        sodVar6.setVisibility(i4);
    }

    public final void Q0(TL_account.Password password) {
        boolean z;
        if (password != null && password.has_password) {
            if (getParentActivity() == null) {
                return;
            }
            q0();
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
        sod sodVar = this.c0[0];
        if (sodVar != null) {
            sodVar.setEnabled(!this.T0);
        }
    }

    public final void S0(int i) {
        EditTextBoldCursor editTextBoldCursor = this.f[i];
        try {
            editTextBoldCursor.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        an.F3(2.5f, editTextBoldCursor, null);
    }

    public final void T0(String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = str;
        dfVar.X = str2;
        showDialog(dfVar);
    }

    public final void U0(Runnable runnable) {
        d01 j = g19.j(getParentActivity(), false, 1, null);
        j.R = qo6.M0(2131746979, null);
        j.S = true;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        s6c s6cVar = this.C0;
        if (s6cVar != null) {
            arrayList.add(s6cVar.title);
            arrayList2.add(2131232288);
        } else {
            String str = this.B0;
            if (str != null) {
                arrayList.add(str);
                arrayList2.add(2131232288);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList<s6c> arrayList4 = this.G0.saved_credentials;
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            s6c s6cVar2 = arrayList4.get(i);
            i++;
            s6c s6cVar3 = s6cVar2;
            s6c s6cVar4 = this.C0;
            if (s6cVar4 == null || !Objects.equals(s6cVar3.id, s6cVar4.id)) {
                arrayList.add(s6cVar3.title);
                arrayList2.add(2131232288);
                arrayList3.add(s6cVar3);
            }
        }
        ArrayList<r6c> arrayList5 = this.G0.additional_methods;
        int size2 = arrayList5.size();
        int i2 = 0;
        while (i2 < size2) {
            r6c r6cVar = arrayList5.get(i2);
            i2++;
            arrayList.add(r6cVar.title);
            arrayList2.add(2131232290);
        }
        arrayList.add(qo6.M0(2131746978, null));
        arrayList2.add(2131232059);
        int[] iArr = new int[arrayList2.size()];
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
        }
        ii iiVar = new ii(this, runnable, arrayList3, arrayList, (byte) 1);
        j.O = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        j.P = iArr;
        j.N = iiVar;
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
                m13 m13Var = this.r;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(m13Var, property4, 0.1f);
                m13 m13Var2 = this.r;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(m13Var2, property5, 0.1f);
                m13 m13Var3 = this.r;
                Property property6 = View.ALPHA;
                animatorSet4.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(m13Var3, property6, 0.0f));
                if (!isFinishing()) {
                    this.w.playTogether(ObjectAnimator.ofFloat(this.n.getContentView(), property4, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), property5, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), property6, 1.0f));
                }
            }
            this.w.addListener(new lj8(this, z2, (byte) 0));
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
                m13 m13Var4 = this.s;
                Property property10 = View.SCALE_X;
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(m13Var4, property10, 0.1f);
                m13 m13Var5 = this.s;
                Property property11 = View.SCALE_Y;
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(m13Var5, property11, 0.1f);
                m13 m13Var6 = this.s;
                Property property12 = View.ALPHA;
                animatorSet6.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(m13Var6, property12, 0.0f), ObjectAnimator.ofFloat(this.Y, property10, 1.0f), ObjectAnimator.ofFloat(this.Y, property11, 1.0f), ObjectAnimator.ofFloat(this.Y, property12, 1.0f));
            }
            this.w.addListener(new lj8(this, z2, (byte) 1));
            this.w.setDuration(150L);
            this.w.start();
        }
    }

    public final void W0(String str) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qo6.M0(2131746919, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(qo6.a0("PaymentTransactionMessage2", null, 2131746920, str, this.t0, this.u0));
        alertDialog$Builder.j(qo6.M0(2131751694, null), new si8(this, (byte) 5));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        showDialog(dfVar);
    }

    public final void X0() {
        if (this.y0 == 6) {
            xod[] xodVarArr = this.Q;
            if (xodVarArr[2] != null) {
                int i = 0;
                this.n.setVisibility(0);
                TL_account.Password password = this.e0;
                ArrayList arrayList = this.N;
                or5[] or5VarArr = this.M;
                fqd[] fqdVarArr = this.R;
                if (password == null) {
                    V0(true, true);
                    xodVarArr[2].setVisibility(8);
                    fqdVarArr[0].setVisibility(8);
                    fqdVarArr[1].setVisibility(8);
                    this.W.setVisibility(8);
                    or5VarArr[0].setVisibility(8);
                    or5VarArr[1].setVisibility(8);
                    xodVarArr[0].setVisibility(8);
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
                    xod xodVar = xodVarArr[2];
                    String str = this.e0.email_unconfirmed_pattern;
                    if (str == null) {
                        str = "";
                    }
                    xodVar.setText(qo6.a0("EmailPasswordConfirmText2", null, 2131751122, str));
                    xodVarArr[2].setVisibility(0);
                    fqdVarArr[0].setVisibility(0);
                    fqdVarArr[1].setVisibility(0);
                    this.W.setVisibility(0);
                    xodVarArr[1].setText("");
                    or5VarArr[0].setVisibility(8);
                    or5VarArr[1].setVisibility(8);
                    xodVarArr[0].setVisibility(8);
                    for (int i3 = 0; i3 < 3; i3++) {
                        ((View) this.f[i3].getParent()).setVisibility(8);
                    }
                    while (i < arrayList.size()) {
                        ((View) arrayList.get(i)).setVisibility(8);
                        i++;
                    }
                    return;
                }
                xodVarArr[2].setVisibility(8);
                fqdVarArr[0].setVisibility(8);
                fqdVarArr[1].setVisibility(8);
                xodVarArr[1].setText(qo6.M0(2131746956, null));
                this.W.setVisibility(8);
                or5VarArr[0].setVisibility(0);
                or5VarArr[1].setVisibility(0);
                xodVarArr[0].setVisibility(0);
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
        xod[] xodVarArr = this.Q;
        if (xodVarArr[0] != null) {
            iva[] ivaVarArr = this.O;
            if (ivaVarArr[2] != null) {
                TLRPC.PaymentForm paymentForm = this.G0;
                if ((!paymentForm.password_missing && !paymentForm.can_save_credentials) || (this.x != null && this.D0)) {
                    this.P.setVisibility(8);
                    xodVarArr[0].setVisibility(8);
                    iva ivaVar = ivaVarArr[2];
                    qsd.Z(ivaVar, ivaVar.getContext(), 2131231239, ord.V6);
                    return;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131746986, null));
                if (this.G0.password_missing) {
                    I0();
                    spannableStringBuilder.append((CharSequence) "\n");
                    int length = spannableStringBuilder.length();
                    String M0 = qo6.M0(2131746985, null);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    spannableStringBuilder.append((CharSequence) M0);
                    if (indexOf != -1 && lastIndexOf != -1) {
                        int i = indexOf + length;
                        int i2 = lastIndexOf + length;
                        xodVarArr[0].getTextView().setMovementMethod(new wm((byte) 0));
                        spannableStringBuilder.replace(i2, i2 + 1, (CharSequence) "");
                        spannableStringBuilder.replace(i, i + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new qj8(this), i, i2 - 1, 33);
                    }
                }
                this.P.setEnabled(true);
                xodVarArr[0].setText(spannableStringBuilder);
                this.P.setVisibility(0);
                xodVarArr[0].setVisibility(0);
                iva ivaVar2 = ivaVarArr[2];
                qsd.Z(ivaVar2, ivaVar2.getContext(), 2131231238, ord.V6);
            }
        }
    }

    public final void Z0() {
        this.V0[0] = p0(this.x0);
        this.V.a(qo6.M0(2131746918, null), this.V0[0], true);
        TextView textView = this.Y;
        if (textView != null) {
            textView.setText(qo6.a0("PaymentCheckoutPay", null, 2131746976, this.V0[0]));
        }
        if (this.w0 != null) {
            int themedColor = getThemedColor(ord.Ni);
            int childCount = this.w0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                TextView textView2 = (TextView) this.w0.getChildAt(i);
                if (textView2.getTag().equals(this.L0)) {
                    ord.B1(themedColor, textView2.getBackground());
                    qsd.X(textView2, ord.Oi, this.c1);
                } else {
                    ord.B1(536870911 & themedColor, textView2.getBackground());
                    qsd.X(textView2, ord.T8, this.c1);
                }
                textView2.invalidate();
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.D6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.b7));
        hashSet.add(Integer.valueOf(ord.a7));
        hashSet.add(Integer.valueOf(ord.y7));
        hashSet.add(Integer.valueOf(ord.x7));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override
    public final android.view.View createView(android.content.Context r42) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.p.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.r0) {
            TLRPC.PaymentForm paymentForm = this.G0;
            paymentForm.password_missing = false;
            paymentForm.can_save_credentials = true;
            Y0();
        } else if (i == e38.t0) {
            TLRPC.PaymentForm paymentForm2 = this.G0;
            paymentForm2.password_missing = true;
            paymentForm2.can_save_credentials = false;
            Y0();
        } else if (i == e38.c1) {
            this.e1 = true;
            removeSelfFromStack();
        }
    }

    @Override
    public final krd getResourceProvider() {
        return this.c1;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.I, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.m8));
        arrayList.add(new ssd(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.w8));
        arrayList.add(new ssd(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.x8));
        if (this.f != null) {
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new ssd((View) editTextBoldCursorArr[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
                i++;
            }
        } else {
            arrayList.add(new ssd((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A6));
            arrayList.add(new ssd((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.B6));
        }
        if (this.h != null) {
            for (int i2 = 0; i2 < this.h.length; i2++) {
            }
        }
        int i3 = 0;
        while (true) {
            or5[] or5VarArr = this.M;
            if (i3 >= or5VarArr.length) {
                break;
            }
            arrayList.add(new ssd(or5VarArr[i3], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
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
            arrayList.add(new ssd((View) arrayList2.get(i6), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
            i6++;
        }
        int i7 = 1;
        arrayList.add(new ssd(this.P, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.G6));
        arrayList.add(new ssd(this.P, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.H6));
        for (int i8 = 0; i8 < this.R.length; i8++) {
        }
        arrayList.add(new ssd(this.Y, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.m6));
        while (true) {
            sod[] sodVarArr = this.c0;
            if (i7 < sodVarArr.length) {
                arrayList.add(new ssd(sodVarArr[i7], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
                i7++;
            } else {
                arrayList.add(new ssd(this.a0, 268435456, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
                arrayList.add(new ssd(this.a0, 268435456, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.c6));
                return arrayList;
            }
        }
    }

    public final void i0() {
        int i = 0;
        if (mfe.h(this.currentAccount).y != null && mfe.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
            mfe.h(this.currentAccount).y = null;
            mfe.h(this.currentAccount).u(false);
        }
        if (mfe.h(this.currentAccount).y != null) {
            M0();
        } else if (this.f[1].length() == 0) {
            try {
                this.f[1].performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            an.F3(2.5f, this.f[1], null);
        } else {
            String obj = this.f[1].getText().toString();
            V0(true, true);
            R0(true);
            TLMethod<?> tLMethod = new TLMethod<>();
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
            ui8 ui8Var = new ui8(this, obj, tLMethod, (byte) 0);
            if (this.a1) {
                i = 8;
            }
            connectionsManager.sendRequest(tLMethod, ui8Var, i | 2);
        }
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.K;
    }

    public final void j0(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        e4a L0 = ord.L0(true);
        msd M = qsd.M(ord.X5);
        msd M2 = qsd.M(ord.c6);
        frameLayout.setBackground(L0);
        qsd.j(frameLayout, L0, M, M2, null);
        this.S.setVisibility(8);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T = frameLayout2;
        frameLayout2.setClickable(true);
        this.T.setFocusable(true);
        this.T.setBackgroundResource(2131231231);
        String str = this.O0;
        FrameLayout frameLayout3 = this.T;
        if (str == null) {
            frameLayout3.setPadding(an.M(10.0f), an.M(2.0f), an.M(10.0f), an.M(2.0f));
        } else {
            frameLayout3.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
        }
        this.S.addView(this.T, tzg.c(48.0f, -1));
        this.T.setOnClickListener(new qi8(this, (byte) 14));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setWeightSum(2.0f);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(1);
        linearLayout.setDuplicateParentStateEnabled(true);
        this.T.addView(linearLayout, tzg.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setDuplicateParentStateEnabled(true);
        imageView.setImageResource(2131230913);
        linearLayout.addView(imageView, tzg.l(1.0f, -1, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setDuplicateParentStateEnabled(true);
        imageView2.setImageResource(2131231233);
        this.T.addView(imageView2, tzg.c(-1.0f, -1));
    }

    public final void k0(String str) {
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
                        str = wn8.i(telephonyManager.getLine1Number(), false);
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
            mk4.g(e, true);
        }
    }

    public final long m0() {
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

    public final long n0() {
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
                return dm3.m(inputPeer);
            } else {
                return 0L;
            }
        }
        return 0L;
    }

    public final String o0(ArrayList arrayList) {
        double d;
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((u5c) arrayList.get(i)).amount;
        }
        qo6.D0();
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

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i == 991) {
            an.h3(new pf5(this, i2, intent, (byte) 25));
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
        e38.f(this.currentAccount).b(this, e38.r0);
        e38.f(this.currentAccount).b(this, e38.t0);
        if (this.y0 != 4 || this.Z0) {
            e38.f(this.currentAccount).a(this, e38.c1);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        rj8 rj8Var = this.X;
        if (rj8Var != null) {
            rj8Var.b();
        }
        int i = 0;
        an.u(getParentActivity(), false);
        if (!this.e1) {
            this.j1 = 2;
            if (this.d1 != null) {
                yw5 yw5Var = this.parentLayout;
                if (yw5Var != null && yw5Var.getFragmentStack() != null) {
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
        e38.f(this.currentAccount).n(this, e38.r0);
        e38.f(this.currentAccount).n(this, e38.t0);
        if (this.y0 != 4 || this.Z0) {
            e38.f(this.currentAccount).n(this, e38.c1);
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
                mk4.g(e, true);
            }
        }
        try {
            byte b = this.y0;
            if ((b == 2 || b == 6) && (pxa.q.length() == 0 || pxa.y)) {
                getParentActivity().getWindow().clearFlags(8192);
                an.j2();
            }
        } catch (Throwable th) {
            mk4.g(th, true);
        }
        super.onFragmentDestroy();
        this.U0 = true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        an.a3(getParentActivity(), this.classGuid);
        try {
            byte b = this.y0;
            if ((b == 2 || b == 6) && !this.G0.invoice.test) {
                getParentActivity().getWindow().setFlags(8192, 8192);
                an.j2();
            } else if (pxa.q.length() != 0 && !pxa.y) {
            } else {
                getParentActivity().getWindow().clearFlags(8192);
                an.j2();
            }
        } catch (Throwable th) {
            mk4.g(th, true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            ScrollView scrollView = this.I;
            if (scrollView != null) {
                an.z3(scrollView, getThemedColor(ord.m8));
            }
            if (this.f != null) {
                getThemedColor(ord.A6);
                int i = 0;
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            qsd.l(editTextBoldCursor, 30, ord.A6, this.c1);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            WebView webView = this.x;
            byte b = this.y0;
            if (webView != null) {
                if (b != 4) {
                    r6c r6cVar = this.J0;
                    if (r6cVar != null) {
                        String str = r6cVar.url;
                        this.y = str;
                        webView.loadUrl(str);
                        return;
                    }
                    String str2 = this.G0.url;
                    this.y = str2;
                    webView.loadUrl(str2);
                }
            } else if (b == 2) {
                an.i3(new oi8(this, (byte) 0), 100L);
            } else if (b == 3) {
                this.f[1].requestFocus();
                an.J3(this.f[1]);
            } else if (b == 4) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                }
            } else if (b == 6 && !this.f0) {
                this.f[0].requestFocus();
                an.J3(this.f[0]);
            }
        }
    }

    public final String p0(ArrayList arrayList) {
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((u5c) arrayList.get(i)).amount;
        }
        Long l = this.L0;
        if (l != null) {
            j += l.longValue();
        }
        return qo6.D0().p(j, this.G0.invoice.currency);
    }

    @Override
    public final boolean presentFragment(org.telegram.ui.ActionBar.e eVar) {
        K0(eVar);
        return super.presentFragment(eVar);
    }

    public final void q0() {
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
                                if (!this.X.d(this.A0, this.B0, this.Y0, this.N0, this.C0)) {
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
                        int i4 = e38.c1;
                        if (z2) {
                            e38.f(this.currentAccount).n(this, i4);
                        }
                        e38.f(this.currentAccount).k(i4, new Object[0]);
                        if (getMessagesController().h4 == null) {
                            if (!J0(getParentLayout(), getParentActivity()) && !isFinishing()) {
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        an.i3(new oi8(this, (byte) 3), 500L);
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
                    pVar4.X = new jj8(this);
                    presentFragment(pVar4, this.W0);
                    return;
                }
                rj8 rj8Var = this.X;
                if (rj8Var != null) {
                    rj8Var.d(this.A0, this.B0, this.Y0, this.N0, null);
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
                    if (mfe.h(this.currentAccount).y != null && mfe.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                        mfe.h(this.currentAccount).y = null;
                        mfe.h(this.currentAccount).u(false);
                    }
                    if (mfe.h(this.currentAccount).y == null) {
                        i2 = 3;
                    }
                } else {
                    i2 = 2;
                }
                if (i2 != 2 && this.B0 == null && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
                    U0(new oi8(this, (byte) 2));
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
        rj8 rj8Var2 = this.X;
        if (rj8Var2 != null) {
            rj8Var2.c(this.M0);
            finishFragment();
            return;
        }
        if (this.G0.invoice.flexible) {
            i = 1;
        } else if (this.C0 == null && this.A0 == null) {
            i = 2;
        } else {
            if (mfe.h(this.currentAccount).y != null && mfe.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                mfe.h(this.currentAccount).y = null;
                mfe.h(this.currentAccount).u(false);
            }
            if (mfe.h(this.currentAccount).y != null) {
                i = 4;
            } else {
                i = 3;
            }
        }
        if (i == 2 && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
            U0(new oi8(this, (byte) 2));
            return;
        }
        p pVar7 = new p(this.f1, this.G0, this.R0, this.S0, i, this.I0, null, null, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
        pVar7.g1 = this.g1;
        pVar7.h1 = this.h1;
        presentFragment(pVar7, this.W0);
    }

    public final void r0(TLRPC.InputInvoice inputInvoice, TLRPC.PaymentForm paymentForm, vh7 vh7Var, String str, int i, TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo, u8c u8cVar, Long l, String str2, String str3, jfd jfdVar, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        if (eVar != null) {
            this.currentAccount = eVar.getCurrentAccount();
        }
        this.y0 = i;
        this.v0 = eVar;
        this.A0 = str2;
        this.N0 = tL_inputPaymentCredentialsGooglePay;
        this.I0 = tL_payments_validatedRequestedInfo;
        this.G0 = paymentForm;
        this.K0 = u8cVar;
        this.L0 = l;
        this.R0 = vh7Var;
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
        this.M0 = jfdVar;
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
            s6c s6cVar = this.G0.saved_credentials.get(0);
            this.C0 = s6cVar;
            this.B0 = s6cVar.title;
            return;
        }
        this.B0 = str3;
    }

    public final void s0(Context context) {
        byte b;
        Optional empty;
        if (getParentActivity() != null) {
            o20 o20Var = new o20();
            if (this.G0.invoice.test) {
                b = 3;
            } else {
                b = 1;
            }
            if (b != 2 && b != 1 && b != 3) {
                Locale locale = Locale.US;
                po6.j(ayb.i(b, "Invalid environment value "));
                return;
            }
            o20Var.a = b;
            this.e = new vb5(context, mve.a, new lve(o20Var), ub5.c);
            try {
                JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                put.put("allowedPaymentMethods", new JSONArray().put(l0()));
                empty = Optional.of(put);
            } catch (JSONException unused) {
                empty = Optional.empty();
            }
            if (!empty.isPresent()) {
                return;
            }
            String jSONObject = ((JSONObject) empty.get()).toString();
            ?? obj = new Object();
            g4h.i(jSONObject, "isReadyToPayRequestJson cannot be null!");
            obj.f = jSONObject;
            aj4 aj4Var = this.e;
            aj4Var.getClass();
            knd b2 = lnd.b();
            b2.d = (char) 23705;
            b2.a = new rff((Object) obj, (byte) 1);
            aj4Var.e(0, b2.a()).addOnCompleteListener(getParentActivity(), new si8(this, (byte) 0));
        }
    }

    public final void t0(TLObject tLObject, TLRPC.TL_error tL_error, zsc zscVar) {
        V0(true, false);
        R0(false);
        if (tLObject != null) {
            this.z0 = true;
            mfe.h(this.currentAccount).y = (whc) tLObject;
            mfe.h(this.currentAccount).u(false);
            q0();
        } else if (tL_error.text.equals("PASSWORD_HASH_INVALID")) {
            try {
                this.f[1].performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            an.F3(3.25f, this.f[1], null);
            this.f[1].setText("");
        } else {
            dl.c0(this.currentAccount, tL_error, this, zscVar, new Object[0]);
        }
    }

    public final void u0(TL_account.Password password, byte[] bArr) {
        byte[] bArr2;
        n6c n6cVar = password.current_algo;
        if (n6cVar instanceof o6c) {
            bArr2 = c6h.c(bArr, (o6c) n6cVar);
        } else {
            bArr2 = null;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.period = 1800;
        pk7 pk7Var = new pk7(this, tLMethod, (byte) 9);
        n6c n6cVar2 = password.current_algo;
        if (n6cVar2 instanceof o6c) {
            d4c d = c6h.d(bArr2, password.srp_id, password.srp_B, (o6c) n6cVar2);
            tLMethod.password = d;
            if (d == null) {
                TLRPC.TL_error tL_error = new TLRPC.TL_error();
                tL_error.text = "ALGO_INVALID";
                pk7Var.run(null, tL_error);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, pk7Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "PASSWORD_HASH_INVALID";
        pk7Var.run(null, tL_error2);
    }

    public final void v0(TLRPC.TL_error tL_error, TLObject tLObject, String str, psc pscVar) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            if (!TwoStepVerificationActivity.j0(password, false)) {
                dl.u0(getParentActivity(), qo6.M0(2131743269, null), true);
                return;
            } else if (!password.has_password) {
                this.z0 = false;
                q0();
                return;
            } else {
                Utilities.e.b(new m98(this, password, an.k1(str), (byte) 9));
                return;
            }
        }
        dl.c0(this.currentAccount, tL_error, this, pscVar, new Object[0]);
        V0(true, false);
        R0(false);
    }

    public final void w0(android.view.View r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.p.w0(android.view.View, java.lang.String):void");
    }

    public final void x0() {
        TLMethod<?> tLMethod = new TLMethod<>();
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
        int i = 0;
        cj2 cj2Var = new cj2((byte) 0);
        if (this.a1) {
            i = 8;
        }
        connectionsManager.sendRequest(tLMethod, cj2Var, i);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qo6.M0(2131745681, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.X = M0;
        dfVar.V = qo6.M0(2131689472, null);
        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
        showDialog(dfVar);
    }

    public final void y0(TLObject tLObject) {
        org.telegram.ui.ActionBar.e R;
        if (tLObject instanceof foc) {
            wib.v1(getParentActivity(), this.currentAccount, (foc) tLObject, this.c1);
        } else if ((tLObject instanceof doc) && (R = LaunchActivity.R()) != 0) {
            ?? obj = new Object();
            obj.a = true;
            p pVar = new p((doc) tLObject);
            pVar.g1 = this.g1;
            pVar.h1 = this.h1;
            R.showAsSheet(pVar, obj);
        }
    }

    public final void z0(q51 q51Var, boolean z, TLRPC.Message[] messageArr) {
        q51Var.b();
        if (z) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                T.presentFragment(rx1.qa(messageArr[0].id, vh7.E0(messageArr[0])));
                return;
            }
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.msg_id = messageArr[0].id;
        tLMethod.peer = kq7.w1(this.currentAccount).q1(messageArr[0].peer_id);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ni8(this, (byte) 0), 2);
    }

    @Override
    public final boolean presentFragment(org.telegram.ui.ActionBar.e eVar, boolean z) {
        K0(eVar);
        return super.presentFragment(eVar, z);
    }

    public p(TLRPC.InputInvoice inputInvoice, TLRPC.PaymentForm paymentForm, vh7 vh7Var, String str, int i, TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo, u8c u8cVar, Long l, String str2, String str3, jfd jfdVar, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new or5[3];
        this.N = new ArrayList();
        this.O = new iva[3];
        this.Q = new xod[3];
        this.R = new fqd[2];
        this.c0 = new sod[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        r0(inputInvoice, paymentForm, vh7Var, str, i, tL_payments_validatedRequestedInfo, u8cVar, l, str2, str3, jfdVar, z, tL_inputPaymentCredentialsGooglePay, eVar, z2);
    }

    public p(TLRPC.PaymentForm paymentForm, vh7 vh7Var, String str, org.telegram.ui.ActionBar.e eVar) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new or5[3];
        this.N = new ArrayList();
        this.O = new iva[3];
        this.Q = new xod[3];
        this.R = new fqd[2];
        this.c0 = new sod[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.Z0 = true;
        r0(null, paymentForm, vh7Var, str, 4, null, null, null, null, null, null, false, null, eVar, false);
    }

    public p(TLRPC.PaymentForm paymentForm, TLRPC.InputInvoice inputInvoice, org.telegram.ui.ActionBar.e eVar) {
        this(inputInvoice, paymentForm, null, null, 4, null, null, null, null, null, null, false, null, eVar, false);
        this.Z0 = true;
    }
}
