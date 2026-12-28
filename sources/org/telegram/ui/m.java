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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class m extends org.telegram.ui.ActionBar.e implements uv7 {
    public static final List k1 = Arrays.asList("http", "https");
    public static final List l1 = Collections.singletonList("tg");
    public String A0;
    public String B0;
    public bic C0;
    public boolean D0;
    public b03 E0;
    public String F0;
    public yed G0;
    public boolean H;
    public final cfd H0;
    public ScrollView I;
    public mgd I0;
    public boolean J;
    public zhc J0;
    public boolean K;
    public yoc K0;
    public TextView L;
    public Long L0;
    public final zl5[] M;
    public h7e M0;
    public final ArrayList N;
    public n5c N0;
    public final yka[] O;
    public String O0;
    public xfe P;
    public String P0;
    public final jge[] Q;
    public JSONObject Q0;
    public final rhe[] R;
    public xa7 R0;
    public FrameLayout S;
    public String S0;
    public FrameLayout T;
    public boolean T0;
    public LinearLayout U;
    public boolean U0;
    public vge V;
    public String[] V0;
    public by3 W;
    public boolean W0;
    public lb8 X;
    public boolean X0;
    public TextView Y;
    public boolean Y0;
    public je9 Z;
    public boolean Z0;
    public final ArrayList a;
    public kb8 a0;
    public boolean a1;
    public final HashMap b;
    public nb8 b0;
    public boolean b1;
    public final HashMap c;
    public final ege[] c0;
    public wie c1;
    public final HashMap d;
    public float d0;
    public mb8 d1;
    public hf4 e;
    public p3d e0;
    public boolean e1;
    public EditTextBoldCursor[] f;
    public boolean f0;
    public l4c f1;
    public int g0;
    public d8f g1;
    public wa9[] h;
    public qa8 h0;
    public d8f h1;
    public boolean i0;
    public x22 i1;
    public m j0;
    public int j1;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public r7 n;
    public String n0;
    public boolean o0;
    public qzc p0;
    public boolean q0;
    public ry2 r;
    public boolean r0;
    public ry2 s;
    public boolean s0;
    public String t0;
    public String u0;
    public org.telegram.ui.ActionBar.e v0;
    public AnimatorSet w;
    public ya8 w0;
    public WebView x;
    public ArrayList x0;
    public String y;
    public byte y0;
    public boolean z0;

    public m(cfd cfdVar) {
        super(null);
        h7e h7eVar;
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new zl5[3];
        this.N = new ArrayList();
        this.O = new yka[3];
        this.Q = new jge[3];
        this.R = new rhe[2];
        this.c0 = new ege[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.y0 = (byte) 5;
        yed yedVar = new yed();
        this.G0 = yedVar;
        this.H0 = cfdVar;
        yedVar.bot_id = cfdVar.bot_id;
        yedVar.invoice = cfdVar.invoice;
        yedVar.provider_id = cfdVar.provider_id;
        yedVar.users = cfdVar.users;
        this.K0 = cfdVar.shipping;
        long j = cfdVar.tip_amount;
        if (j != 0) {
            this.L0 = Long.valueOf(j);
        }
        qzc b2 = getMessagesController().b2(Long.valueOf(cfdVar.bot_id));
        this.p0 = b2;
        if (b2 != null) {
            this.t0 = b2.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = cfdVar.title;
        if (cfdVar.info != null) {
            this.M0 = new TLMethod();
            if (this.R0 != null) {
                ?? tLObject = new TLObject();
                tLObject.peer = getMessagesController().n1(cfdVar.bot_id);
                h7eVar = this.M0;
                h7eVar.invoice = tLObject;
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.slug = this.S0;
                h7eVar = this.M0;
                h7eVar.invoice = tLObject2;
            }
            h7eVar.info = cfdVar.info;
        }
        this.B0 = cfdVar.credentials_title;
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
        if (tLObject instanceof efd) {
            s7b.v1(getParentActivity(), this.currentAccount, (efd) tLObject, this.c1);
        } else if ((tLObject instanceof cfd) && (R = LaunchActivity.R()) != 0) {
            ?? obj = new Object();
            obj.a = true;
            m mVar = new m((cfd) tLObject);
            mVar.g1 = this.g1;
            mVar.h1 = this.h1;
            R.showAsSheet(mVar, obj);
        }
    }

    public final void B0(n41 n41Var, boolean z, TLRPC.Message message) {
        n41Var.b();
        if (z) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                T.presentFragment(yv1.qa(message.id, xa7.E0(message)));
                return;
            }
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.msg_id = message.id;
        tLMethod.peer = gj7.w1(this.currentAccount).p1(message.peer_id);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new pa8(this, (byte) 3), 2);
    }

    public final void C0(TLRPC.TL_error tL_error, w6e w6eVar) {
        qk.c0(this.currentAccount, tL_error, this, w6eVar, new Object[0]);
        R0(false);
        V0(false, false);
        this.e1 = true;
        this.j1 = 4;
        mb8 mb8Var = this.d1;
        if (mb8Var != null) {
            mb8Var.d(4);
        }
    }

    public final void D0(mgd mgdVar) {
        int i;
        this.I0 = mgdVar;
        if (this.G0.saved_info != null && !this.X0) {
            ?? tLMethod = new TLMethod();
            tLMethod.info = true;
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
            ag1 ag1Var = new ag1((byte) 2);
            if (this.a1) {
                i = 8;
            } else {
                i = 0;
            }
            connectionsManager.sendRequest(tLMethod, ag1Var, i);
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
                    qk.c0(this.currentAccount, tL_error, this, tLObject, new Object[0]);
                    return;
            }
        }
    }

    public final void F0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, String str) {
        String G;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new ka1(this, z, (byte) 8), 8);
            return;
        }
        V0(true, false);
        if (z) {
            p3d p3dVar = this.e0;
            p3dVar.has_password = false;
            p3dVar.current_algo = null;
            this.X.w(p3dVar);
            finishFragment();
        } else if (tL_error == null) {
            if (emb.d(hqb.boolTrue, tLObject) && getParentActivity() != null) {
                q0();
            }
        } else if (!tL_error.text.equals("EMAIL_UNCONFIRMED") && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if (tL_error.text.equals("EMAIL_INVALID")) {
                T0(ki6.M0(2131689472, null), ki6.M0(2131747010, null));
            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.A(tL_error.text).intValue();
                if (intValue < 60) {
                    G = ki6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = ki6.G(intValue / 60, "Minutes", new Object[0]);
                }
                T0(ki6.M0(2131689472, null), ki6.a0("FloodWaitTime", null, 2131750604, G));
            } else {
                T0(ki6.M0(2131689472, null), tL_error.text);
            }
        } else {
            this.g0 = Utilities.A(tL_error.text).intValue();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(ki6.M0(2131747396, null), new ln6(this, str, (byte) 21));
            String M0 = ki6.M0(2131742167, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.X = M0;
            zeVar.V = ki6.M0(2131742168, null);
            Dialog showDialog = showDialog(zeVar);
            if (showDialog != null) {
                showDialog.setCanceledOnTouchOutside(false);
                showDialog.setCancelable(false);
            }
        }
    }

    public final void G0(boolean z, String str, String str2, ind indVar) {
        lk1 lk1Var = new lk1(this, z, str, (byte) 13);
        if (!z) {
            byte[] k12 = nm.k1(str2);
            vhc vhcVar = this.e0.new_algo;
            if (vhcVar instanceof whc) {
                indVar.new_settings.new_password_hash = qwh.b(k12, (whc) vhcVar);
                if (indVar.new_settings.new_password_hash == null) {
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    tL_error.text = "ALGO_INVALID";
                    lk1Var.run(null, tL_error);
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(indVar, lk1Var, 10);
                return;
            }
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "PASSWORD_HASH_INVALID";
            lk1Var.run(null, tL_error2);
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(indVar, lk1Var, 10);
    }

    public final void H0(TLRPC.TL_error tL_error, TLMethod tLMethod) {
        R0(false);
        V0(true, false);
        if (tL_error != null) {
            qk.c0(this.currentAccount, tL_error, this, tLMethod, new Object[0]);
        }
    }

    public final void I0() {
        if (this.i0) {
            return;
        }
        this.i0 = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new pa8(this, (byte) 1), 10);
    }

    public final boolean J0(jr5 jr5Var, Activity activity) {
        int i = 0;
        if (this.f1 != null) {
            if (jr5Var != null) {
                ArrayList arrayList = new ArrayList(jr5Var.getFragmentStack());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) obj;
                    if (eVar instanceof m) {
                        eVar.removeSelfFromStack();
                    }
                }
                return true;
            }
            return false;
        }
        String str = this.p0.username;
        if (((str != null && str.equalsIgnoreCase((String) getMessagesController().r4.U0.g) && this.S0 == null) || (this.S0 != null && ((String) getMessagesController().r4.W0.g) != null && Objects.equals(this.S0, (String) getMessagesController().r4.W0.g))) && jr5Var != null) {
            ArrayList arrayList2 = new ArrayList(jr5Var.getFragmentStack());
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj2;
                if ((eVar2 instanceof yv1) || (eVar2 instanceof PremiumPreviewFragment)) {
                    eVar2.removeSelfFromStack();
                }
            }
            PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, null);
            premiumPreviewFragment.t0 = true;
            ((ActionBarLayout) jr5Var).T(premiumPreviewFragment, !isFinishing());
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
        nm.x1(this.fragmentView);
        if (eVar instanceof m) {
            m mVar = (m) eVar;
            mVar.d1 = this.d1;
            mVar.c1 = this.c1;
            mVar.b1 = this.b1;
            mVar.C0 = this.C0;
        }
    }

    public final void L0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.m.L0():void");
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
        l4c l4cVar = this.f1;
        if (l4cVar != null) {
            tLMethod.invoice = l4cVar;
        } else if (this.R0 != null) {
            ?? tLObject = new TLObject();
            tLObject.peer = getMessagesController().p1(this.R0.k.peer_id);
            tLObject.msg_id = this.R0.j1();
            tLMethod.invoice = tLObject;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.slug = this.S0;
            tLMethod.invoice = tLObject2;
        }
        tLMethod.form_id = this.G0.form_id;
        if (b6f.h(this.currentAccount).y != null && this.C0 != null) {
            ?? tLObject3 = new TLObject();
            tLMethod.credentials = tLObject3;
            tLObject3.id = this.C0.id;
            tLObject3.tmp_password = b6f.h(this.currentAccount).y.tmp_password;
        } else {
            n5c n5cVar = this.N0;
            if (n5cVar != null) {
                tLMethod.credentials = n5cVar;
            } else {
                ?? tLObject4 = new TLObject();
                tLMethod.credentials = tLObject4;
                tLObject4.save = this.Y0;
                tLObject4.data = new TLObject();
                tLMethod.credentials.data.data = this.A0;
            }
        }
        mgd mgdVar = this.I0;
        if (mgdVar != null && (str = mgdVar.id) != null) {
            tLMethod.requested_info_id = str;
            tLMethod.flags |= 1;
        }
        yoc yocVar = this.K0;
        if (yocVar != null) {
            tLMethod.shipping_option_id = yocVar.id;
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
        eh7 eh7Var = new eh7(this, tLMethod, (byte) 7);
        if (this.a1) {
            i = 8;
        }
        connectionsManager.sendRequest(tLMethod, eh7Var, i | 2);
    }

    public final void N0() {
        h7e h7eVar;
        h7e h7eVar2;
        if (this.U0) {
            return;
        }
        V0(true, true);
        ?? tLMethod = new TLMethod();
        this.M0 = tLMethod;
        l4c l4cVar = this.f1;
        if (l4cVar != null) {
            tLMethod.invoice = l4cVar;
            h7eVar2 = tLMethod;
        } else {
            if (this.R0 != null) {
                ?? tLObject = new TLObject();
                tLObject.peer = getMessagesController().p1(this.R0.k.peer_id);
                tLObject.msg_id = this.R0.j1();
                h7eVar = this.M0;
                h7eVar.invoice = tLObject;
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.slug = this.S0;
                h7eVar = this.M0;
                h7eVar.invoice = tLObject2;
            }
            h7eVar2 = h7eVar;
        }
        h7eVar2.save = this.X0;
        h7eVar2.info = new TLObject();
        if (this.G0.invoice.name_requested) {
            this.M0.info.name = this.f[6].getText().toString();
            this.M0.info.flags |= 1;
        }
        int i = 8;
        if (this.G0.invoice.phone_requested) {
            this.M0.info.phone = "+" + this.f[8].getText().toString() + this.f[9].getText().toString();
            aic aicVar = this.M0.info;
            aicVar.flags = aicVar.flags | 2;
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
            yjc yjcVar = this.M0.info.shipping_address;
            String str = this.F0;
            if (str == null) {
                str = "";
            }
            yjcVar.country_iso2 = str;
            yjcVar.post_code = this.f[5].getText().toString();
            this.M0.info.flags |= 8;
        }
        h7e h7eVar3 = this.M0;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
        h7e h7eVar4 = this.M0;
        eh7 eh7Var = new eh7(this, h7eVar3, (byte) 6);
        if (!this.a1) {
            i = 0;
        }
        connectionsManager.sendRequest(h7eVar4, eh7Var, i | 2);
    }

    public final void O0(boolean z) {
        String obj;
        String str;
        if (!z && this.W.getVisibility() == 0) {
            String text = this.W.getText();
            if (text.length() == 0) {
                by3 by3Var = this.W;
                try {
                    by3Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                nm.F3(2.5f, by3Var, null);
                return;
            }
            V0(true, true);
            ?? tLMethod = new TLMethod();
            tLMethod.code = text;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new pa8(this, (byte) 2), 10);
            return;
        }
        ?? tLMethod2 = new TLMethod();
        if (z) {
            this.n.setVisibility(0);
            ?? tLObject = new TLObject();
            tLMethod2.new_settings = tLObject;
            tLObject.flags = 2;
            tLObject.email = "";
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
                    Toast.makeText(getParentActivity(), ki6.M0(2131747011, null), 0).show();
                } catch (Exception e) {
                    tg4.g(e, true);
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
                    ?? tLObject2 = new TLObject();
                    tLMethod2.new_settings = tLObject2;
                    int i = tLObject2.flags;
                    tLObject2.flags = i | 1;
                    tLObject2.hint = "";
                    tLObject2.new_algo = this.e0.new_algo;
                    tLObject2.flags = i | 3;
                    tLObject2.email = obj2.trim();
                    str = obj2;
                } else {
                    S0(2);
                    return;
                }
            }
        }
        V0(true, true);
        Utilities.e.b(new gh7(this, z, str, obj, (Object) tLMethod2, (byte) 15));
    }

    public final void P0(aic aicVar) {
        int i;
        int i2;
        int i3;
        boolean z;
        yjc yjcVar = aicVar.shipping_address;
        boolean z2 = true;
        ege[] egeVarArr = this.c0;
        if (yjcVar != null) {
            String str = yjcVar.street_line1;
            String str2 = yjcVar.street_line2;
            String str3 = yjcVar.city;
            String str4 = yjcVar.state;
            String str5 = yjcVar.country_iso2;
            String str6 = yjcVar.post_code;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" ");
            sb.append(str2);
            sb.append(", ");
            sb.append(str3);
            ss6.x(sb, ", ", str4, ", ", str5);
            egeVarArr[2].b(2131232287, h50.k(sb, ", ", str6), ki6.M0(2131746946, null), true);
        }
        ege egeVar = egeVarArr[2];
        int i4 = 8;
        if (aicVar.shipping_address != null) {
            i = 0;
        } else {
            i = 8;
        }
        egeVar.setVisibility(i);
        String str7 = aicVar.name;
        if (str7 != null) {
            egeVarArr[3].b(2131232115, str7, ki6.M0(2131746977, null), true);
        }
        ege egeVar2 = egeVarArr[3];
        if (aicVar.name != null) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        egeVar2.setVisibility(i2);
        if (aicVar.phone != null) {
            ege egeVar3 = egeVarArr[4];
            String f = sf8.g().f(aicVar.phone);
            String M0 = ki6.M0(2131746975, null);
            if (aicVar.email == null && this.K0 == null) {
                z = false;
            } else {
                z = true;
            }
            egeVar3.b(2131232098, f, M0, z);
        }
        ege egeVar4 = egeVarArr[4];
        if (aicVar.phone != null) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        egeVar4.setVisibility(i3);
        String str8 = aicVar.email;
        if (str8 != null) {
            ege egeVar5 = egeVarArr[5];
            String M02 = ki6.M0(2131746980, null);
            if (this.K0 == null) {
                z2 = false;
            }
            egeVar5.b(2131232237, str8, M02, z2);
        }
        ege egeVar6 = egeVarArr[5];
        if (aicVar.email != null) {
            i4 = 0;
        }
        egeVar6.setVisibility(i4);
    }

    public final void Q0(p3d p3dVar) {
        boolean z;
        if (p3dVar != null && p3dVar.has_password) {
            if (getParentActivity() == null) {
                return;
            }
            q0();
            return;
        }
        this.e0 = p3dVar;
        if (p3dVar != null && !TextUtils.isEmpty(p3dVar.email_unconfirmed_pattern)) {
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
        ege egeVar = this.c0[0];
        if (egeVar != null) {
            egeVar.setEnabled(!this.T0);
        }
    }

    public final void S0(int i) {
        EditTextBoldCursor editTextBoldCursor = this.f[i];
        try {
            editTextBoldCursor.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        nm.F3(2.5f, editTextBoldCursor, null);
    }

    public final void T0(String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = str2;
        showDialog(zeVar);
    }

    public final void U0(Runnable runnable) {
        dz0 j = vs8.j(getParentActivity(), false, 1, null);
        j.R = ki6.M0(2131746979, null);
        j.S = true;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        bic bicVar = this.C0;
        if (bicVar != null) {
            arrayList.add(bicVar.title);
            arrayList2.add(2131232288);
        } else {
            String str = this.B0;
            if (str != null) {
                arrayList.add(str);
                arrayList2.add(2131232288);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList<bic> arrayList4 = this.G0.saved_credentials;
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            bic bicVar2 = arrayList4.get(i);
            i++;
            bic bicVar3 = bicVar2;
            bic bicVar4 = this.C0;
            if (bicVar4 == null || !Objects.equals(bicVar3.id, bicVar4.id)) {
                arrayList.add(bicVar3.title);
                arrayList2.add(2131232288);
                arrayList3.add(bicVar3);
            }
        }
        ArrayList<zhc> arrayList5 = this.G0.additional_methods;
        int size2 = arrayList5.size();
        int i2 = 0;
        while (i2 < size2) {
            zhc zhcVar = arrayList5.get(i2);
            i2++;
            arrayList.add(zhcVar.title);
            arrayList2.add(2131232290);
        }
        arrayList.add(ki6.M0(2131746978, null));
        arrayList2.add(2131232059);
        int[] iArr = new int[arrayList2.size()];
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
        }
        gi giVar = new gi(this, runnable, arrayList3, arrayList, (byte) 1);
        j.O = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        j.P = iArr;
        j.N = giVar;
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
                ry2 ry2Var = this.r;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ry2Var, property4, 0.1f);
                ry2 ry2Var2 = this.r;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ry2Var2, property5, 0.1f);
                ry2 ry2Var3 = this.r;
                Property property6 = View.ALPHA;
                animatorSet4.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(ry2Var3, property6, 0.0f));
                if (!isFinishing()) {
                    this.w.playTogether(ObjectAnimator.ofFloat(this.n.getContentView(), property4, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), property5, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), property6, 1.0f));
                }
            }
            this.w.addListener(new gb8(this, z2, (byte) 0));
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
                ry2 ry2Var4 = this.s;
                Property property10 = View.SCALE_X;
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(ry2Var4, property10, 0.1f);
                ry2 ry2Var5 = this.s;
                Property property11 = View.SCALE_Y;
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ry2Var5, property11, 0.1f);
                ry2 ry2Var6 = this.s;
                Property property12 = View.ALPHA;
                animatorSet6.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(ry2Var6, property12, 0.0f), ObjectAnimator.ofFloat(this.Y, property10, 1.0f), ObjectAnimator.ofFloat(this.Y, property11, 1.0f), ObjectAnimator.ofFloat(this.Y, property12, 1.0f));
            }
            this.w.addListener(new gb8(this, z2, (byte) 1));
            this.w.setDuration(150L);
            this.w.start();
        }
    }

    public final void W0(String str) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131746919, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(ki6.a0("PaymentTransactionMessage2", null, 2131746920, str, this.t0, this.u0));
        alertDialog$Builder.j(ki6.M0(2131751694, null), new ua8(this, (byte) 5));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        showDialog(zeVar);
    }

    public final void X0() {
        if (this.y0 == 6) {
            jge[] jgeVarArr = this.Q;
            if (jgeVarArr[2] != null) {
                int i = 0;
                this.n.setVisibility(0);
                p3d p3dVar = this.e0;
                ArrayList arrayList = this.N;
                zl5[] zl5VarArr = this.M;
                rhe[] rheVarArr = this.R;
                if (p3dVar == null) {
                    V0(true, true);
                    jgeVarArr[2].setVisibility(8);
                    rheVarArr[0].setVisibility(8);
                    rheVarArr[1].setVisibility(8);
                    this.W.setVisibility(8);
                    zl5VarArr[0].setVisibility(8);
                    zl5VarArr[1].setVisibility(8);
                    jgeVarArr[0].setVisibility(8);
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
                    jge jgeVar = jgeVarArr[2];
                    String str = this.e0.email_unconfirmed_pattern;
                    if (str == null) {
                        str = "";
                    }
                    jgeVar.setText(ki6.a0("EmailPasswordConfirmText2", null, 2131751122, str));
                    jgeVarArr[2].setVisibility(0);
                    rheVarArr[0].setVisibility(0);
                    rheVarArr[1].setVisibility(0);
                    this.W.setVisibility(0);
                    jgeVarArr[1].setText("");
                    zl5VarArr[0].setVisibility(8);
                    zl5VarArr[1].setVisibility(8);
                    jgeVarArr[0].setVisibility(8);
                    for (int i3 = 0; i3 < 3; i3++) {
                        ((View) this.f[i3].getParent()).setVisibility(8);
                    }
                    while (i < arrayList.size()) {
                        ((View) arrayList.get(i)).setVisibility(8);
                        i++;
                    }
                    return;
                }
                jgeVarArr[2].setVisibility(8);
                rheVarArr[0].setVisibility(8);
                rheVarArr[1].setVisibility(8);
                jgeVarArr[1].setText(ki6.M0(2131746956, null));
                this.W.setVisibility(8);
                zl5VarArr[0].setVisibility(0);
                zl5VarArr[1].setVisibility(0);
                jgeVarArr[0].setVisibility(0);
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
        jge[] jgeVarArr = this.Q;
        if (jgeVarArr[0] != null) {
            yka[] ykaVarArr = this.O;
            if (ykaVarArr[2] != null) {
                yed yedVar = this.G0;
                if ((!yedVar.password_missing && !yedVar.can_save_credentials) || (this.x != null && this.D0)) {
                    this.P.setVisibility(8);
                    jgeVarArr[0].setVisibility(8);
                    yka ykaVar = ykaVarArr[2];
                    cke.Z(ykaVar, ykaVar.getContext(), 2131231239, aje.V6);
                    return;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131746986, null));
                if (this.G0.password_missing) {
                    I0();
                    spannableStringBuilder.append((CharSequence) "\n");
                    int length = spannableStringBuilder.length();
                    String M0 = ki6.M0(2131746985, null);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    spannableStringBuilder.append((CharSequence) M0);
                    if (indexOf != -1 && lastIndexOf != -1) {
                        int i = indexOf + length;
                        int i2 = lastIndexOf + length;
                        jgeVarArr[0].getTextView().setMovementMethod(new jm((byte) 0));
                        spannableStringBuilder.replace(i2, i2 + 1, (CharSequence) "");
                        spannableStringBuilder.replace(i, i + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new r41(this, (byte) 11), i, i2 - 1, 33);
                    }
                }
                this.P.setEnabled(true);
                jgeVarArr[0].setText(spannableStringBuilder);
                this.P.setVisibility(0);
                jgeVarArr[0].setVisibility(0);
                yka ykaVar2 = ykaVarArr[2];
                cke.Z(ykaVar2, ykaVar2.getContext(), 2131231238, aje.V6);
            }
        }
    }

    public final void Z0() {
        this.V0[0] = p0(this.x0);
        this.V.a(ki6.M0(2131746918, null), this.V0[0], true);
        TextView textView = this.Y;
        if (textView != null) {
            textView.setText(ki6.a0("PaymentCheckoutPay", null, 2131746976, this.V0[0]));
        }
        if (this.w0 != null) {
            int themedColor = getThemedColor(aje.Ni);
            int childCount = this.w0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                TextView textView2 = (TextView) this.w0.getChildAt(i);
                if (textView2.getTag().equals(this.L0)) {
                    aje.B1(themedColor, textView2.getBackground());
                    cke.X(textView2, aje.Oi, this.c1);
                } else {
                    aje.B1(536870911 & themedColor, textView2.getBackground());
                    cke.X(textView2, aje.T8, this.c1);
                }
                textView2.invalidate();
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.D6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.b7));
        hashSet.add(Integer.valueOf(aje.a7));
        hashSet.add(Integer.valueOf(aje.y7));
        hashSet.add(Integer.valueOf(aje.x7));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override
    public final android.view.View createView(android.content.Context r44) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.m.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r0) {
            yed yedVar = this.G0;
            yedVar.password_missing = false;
            yedVar.can_save_credentials = true;
            Y0();
        } else if (i == yv7.t0) {
            yed yedVar2 = this.G0;
            yedVar2.password_missing = true;
            yedVar2.can_save_credentials = false;
            Y0();
        } else if (i == yv7.c1) {
            this.e1 = true;
            removeSelfFromStack();
        }
    }

    @Override
    public final wie getResourceProvider() {
        return this.c1;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.I, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.m8));
        arrayList.add(new eke(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.w8));
        arrayList.add(new eke(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.x8));
        if (this.f != null) {
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new eke((View) editTextBoldCursorArr[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
                i++;
            }
        } else {
            arrayList.add(new eke((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A6));
            arrayList.add(new eke((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.B6));
        }
        if (this.h != null) {
            for (int i2 = 0; i2 < this.h.length; i2++) {
            }
        }
        int i3 = 0;
        while (true) {
            zl5[] zl5VarArr = this.M;
            if (i3 >= zl5VarArr.length) {
                break;
            }
            arrayList.add(new eke(zl5VarArr[i3], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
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
            arrayList.add(new eke((View) arrayList2.get(i6), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
            i6++;
        }
        int i7 = 1;
        arrayList.add(new eke(this.P, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.G6));
        arrayList.add(new eke(this.P, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.H6));
        for (int i8 = 0; i8 < this.R.length; i8++) {
        }
        arrayList.add(new eke(this.Y, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.m6));
        while (true) {
            ege[] egeVarArr = this.c0;
            if (i7 < egeVarArr.length) {
                arrayList.add(new eke(egeVarArr[i7], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
                i7++;
            } else {
                arrayList.add(new eke(this.a0, 268435456, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
                arrayList.add(new eke(this.a0, 268435456, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.c6));
                return arrayList;
            }
        }
    }

    public final void i0() {
        int i = 0;
        if (b6f.h(this.currentAccount).y != null && b6f.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
            b6f.h(this.currentAccount).y = null;
            b6f.h(this.currentAccount).u(false);
        }
        if (b6f.h(this.currentAccount).y != null) {
            M0();
        } else if (this.f[1].length() == 0) {
            try {
                this.f[1].performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            nm.F3(2.5f, this.f[1], null);
        } else {
            String obj = this.f[1].getText().toString();
            V0(true, true);
            R0(true);
            TLMethod<?> tLMethod = new TLMethod<>();
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
            me5 me5Var = new me5(this, obj, tLMethod, (byte) 27);
            if (this.a1) {
                i = 8;
            }
            connectionsManager.sendRequest(tLMethod, me5Var, i | 2);
        }
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.K;
    }

    public final void j0(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        wu9 L0 = aje.L0(true);
        yje M = cke.M(aje.X5);
        yje M2 = cke.M(aje.c6);
        frameLayout.setBackground(L0);
        cke.j(frameLayout, L0, M, M2, null);
        this.S.setVisibility(8);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T = frameLayout2;
        frameLayout2.setClickable(true);
        this.T.setFocusable(true);
        this.T.setBackgroundResource(2131231231);
        String str = this.O0;
        FrameLayout frameLayout3 = this.T;
        if (str == null) {
            frameLayout3.setPadding(nm.M(10.0f), nm.M(2.0f), nm.M(10.0f), nm.M(2.0f));
        } else {
            frameLayout3.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        }
        this.S.addView(this.T, nqh.c(48.0f, -1));
        this.T.setOnClickListener(new sa8(this, (byte) 14));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setWeightSum(2.0f);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(1);
        linearLayout.setDuplicateParentStateEnabled(true);
        this.T.addView(linearLayout, nqh.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setDuplicateParentStateEnabled(true);
        imageView.setImageResource(2131230913);
        linearLayout.addView(imageView, nqh.l(1.0f, -1, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setDuplicateParentStateEnabled(true);
        imageView2.setImageResource(2131231233);
        this.T.addView(imageView2, nqh.c(-1.0f, -1));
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
                        str = sf8.i(telephonyManager.getLine1Number(), false);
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
            tg4.g(e, true);
        }
    }

    public final long m0() {
        l4c l4cVar = this.f1;
        if (l4cVar instanceof z4c) {
            m8c m8cVar = ((z4c) l4cVar).purpose;
            if (m8cVar instanceof s8c) {
                return ((s8c) m8cVar).stars;
            }
            if (m8cVar instanceof u8c) {
                return ((u8c) m8cVar).stars;
            }
            if (m8cVar instanceof t8c) {
                return ((t8c) m8cVar).stars;
            }
            return 0L;
        }
        return 0L;
    }

    public final long n0() {
        p5c p5cVar;
        l4c l4cVar = this.f1;
        if (l4cVar instanceof z4c) {
            m8c m8cVar = ((z4c) l4cVar).purpose;
            if (m8cVar instanceof s8c) {
                b9c b9cVar = ((s8c) m8cVar).user_id;
                if (b9cVar != null) {
                    return b9cVar.user_id;
                }
                return 0L;
            } else if ((m8cVar instanceof t8c) && (p5cVar = ((t8c) m8cVar).boost_peer) != null) {
                return fj3.m(p5cVar);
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
            j += ((mac) arrayList.get(i)).amount;
        }
        ki6.D0();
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
            nm.h3(new lb5(this, i2, intent, (byte) 25));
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
        yv7.f(this.currentAccount).b(this, yv7.r0);
        yv7.f(this.currentAccount).b(this, yv7.t0);
        if (this.y0 != 4 || this.Z0) {
            yv7.f(this.currentAccount).a(this, yv7.c1);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        lb8 lb8Var = this.X;
        if (lb8Var != null) {
            lb8Var.t();
        }
        int i = 0;
        nm.u(getParentActivity(), false);
        if (!this.e1) {
            this.j1 = 2;
            if (this.d1 != null) {
                jr5 jr5Var = this.parentLayout;
                if (jr5Var != null && jr5Var.getFragmentStack() != null) {
                    int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
                    if (indexOf == -1) {
                        indexOf = this.parentLayout.getFragmentStack().size();
                    }
                    while (true) {
                        if (i < this.parentLayout.getFragmentStack().size()) {
                            if (((org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(i)) instanceof m) {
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
                    this.d1.d(this.j1);
                }
            }
        }
        yv7.f(this.currentAccount).n(this, yv7.r0);
        yv7.f(this.currentAccount).n(this, yv7.t0);
        if (this.y0 != 4 || this.Z0) {
            yv7.f(this.currentAccount).n(this, yv7.c1);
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
                tg4.g(e, true);
            }
        }
        try {
            byte b = this.y0;
            if ((b == 2 || b == 6) && (fna.q.length() == 0 || fna.y)) {
                getParentActivity().getWindow().clearFlags(8192);
                nm.j2();
            }
        } catch (Throwable th) {
            tg4.g(th, true);
        }
        super.onFragmentDestroy();
        this.U0 = true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        nm.a3(getParentActivity(), this.classGuid);
        try {
            byte b = this.y0;
            if ((b == 2 || b == 6) && !this.G0.invoice.test) {
                getParentActivity().getWindow().setFlags(8192, 8192);
                nm.j2();
            } else if (fna.q.length() != 0 && !fna.y) {
            } else {
                getParentActivity().getWindow().clearFlags(8192);
                nm.j2();
            }
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            ScrollView scrollView = this.I;
            if (scrollView != null) {
                nm.z3(scrollView, getThemedColor(aje.m8));
            }
            if (this.f != null) {
                getThemedColor(aje.A6);
                int i = 0;
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            cke.l(editTextBoldCursor, 30, aje.A6, this.c1);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            WebView webView = this.x;
            byte b = this.y0;
            if (webView != null) {
                if (b != 4) {
                    zhc zhcVar = this.J0;
                    if (zhcVar != null) {
                        String str = zhcVar.url;
                        this.y = str;
                        webView.loadUrl(str);
                        return;
                    }
                    String str2 = this.G0.url;
                    this.y = str2;
                    webView.loadUrl(str2);
                }
            } else if (b == 2) {
                nm.i3(new qa8(this, (byte) 0), 100L);
            } else if (b == 3) {
                this.f[1].requestFocus();
                nm.J3(this.f[1]);
            } else if (b == 4) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                }
            } else if (b == 6 && !this.f0) {
                this.f[0].requestFocus();
                nm.J3(this.f[0]);
            }
        }
    }

    public final String p0(ArrayList arrayList) {
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((mac) arrayList.get(i)).amount;
        }
        Long l = this.L0;
        if (l != null) {
            j += l.longValue();
        }
        return ki6.D0().p(j, this.G0.invoice.currency);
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
                                if (!this.X.v(this.A0, this.B0, this.Y0, this.N0, this.C0)) {
                                    m mVar = new m(this.f1, this.G0, this.R0, this.S0, 4, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, false);
                                    mVar.g1 = this.g1;
                                    mVar.h1 = this.h1;
                                    presentFragment(mVar, true);
                                    return;
                                }
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        boolean z2 = this.Z0;
                        int i4 = yv7.c1;
                        if (z2) {
                            yv7.f(this.currentAccount).n(this, i4);
                        }
                        yv7.f(this.currentAccount).k(i4, new Object[0]);
                        if (getMessagesController().h4 == null) {
                            if (!J0(getParentLayout(), getParentActivity()) && !isFinishing()) {
                                finishFragment();
                                return;
                            }
                            return;
                        }
                        nm.i3(new qa8(this, (byte) 3), 500L);
                        return;
                    }
                    if (this.z0) {
                        i3 = 4;
                    } else {
                        i3 = 2;
                    }
                    m mVar2 = new m(this.f1, this.G0, this.R0, this.S0, i3, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
                    mVar2.g1 = this.g1;
                    mVar2.h1 = this.h1;
                    presentFragment(mVar2, true);
                    return;
                }
                yed yedVar = this.G0;
                if (yedVar.password_missing && (z = this.Y0)) {
                    m mVar3 = new m(this.f1, yedVar, this.R0, this.S0, 6, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, z, this.N0, this.v0, this.a1);
                    this.j0 = mVar3;
                    mVar3.g1 = this.g1;
                    mVar3.h1 = this.h1;
                    mVar3.Q0(this.e0);
                    m mVar4 = this.j0;
                    mVar4.X = new ab8(this, (byte) 1);
                    presentFragment(mVar4, this.W0);
                    return;
                }
                lb8 lb8Var = this.X;
                if (lb8Var != null) {
                    lb8Var.v(this.A0, this.B0, this.Y0, this.N0, null);
                    finishFragment();
                    return;
                }
                m mVar5 = new m(this.f1, yedVar, this.R0, this.S0, 4, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
                mVar5.g1 = this.g1;
                mVar5.h1 = this.h1;
                presentFragment(mVar5, this.W0);
                return;
            }
            if (this.A0 == null && this.B0 == null) {
                if (this.C0 != null) {
                    if (b6f.h(this.currentAccount).y != null && b6f.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                        b6f.h(this.currentAccount).y = null;
                        b6f.h(this.currentAccount).u(false);
                    }
                    if (b6f.h(this.currentAccount).y == null) {
                        i2 = 3;
                    }
                } else {
                    i2 = 2;
                }
                if (i2 != 2 && this.B0 == null && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
                    U0(new qa8(this, (byte) 2));
                    return;
                }
                m mVar6 = new m(this.f1, this.G0, this.R0, this.S0, i2, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
                mVar6.g1 = this.g1;
                mVar6.h1 = this.h1;
                presentFragment(mVar6, this.W0);
                return;
            }
            i2 = 4;
            if (i2 != 2) {
            }
            m mVar62 = new m(this.f1, this.G0, this.R0, this.S0, i2, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
            mVar62.g1 = this.g1;
            mVar62.h1 = this.h1;
            presentFragment(mVar62, this.W0);
            return;
        }
        lb8 lb8Var2 = this.X;
        if (lb8Var2 != null) {
            lb8Var2.N(this.M0);
            finishFragment();
            return;
        }
        if (this.G0.invoice.flexible) {
            i = 1;
        } else if (this.C0 == null && this.A0 == null) {
            i = 2;
        } else {
            if (b6f.h(this.currentAccount).y != null && b6f.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                b6f.h(this.currentAccount).y = null;
                b6f.h(this.currentAccount).u(false);
            }
            if (b6f.h(this.currentAccount).y != null) {
                i = 4;
            } else {
                i = 3;
            }
        }
        if (i == 2 && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
            U0(new qa8(this, (byte) 2));
            return;
        }
        m mVar7 = new m(this.f1, this.G0, this.R0, this.S0, i, this.I0, null, null, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
        mVar7.g1 = this.g1;
        mVar7.h1 = this.h1;
        presentFragment(mVar7, this.W0);
    }

    public final void r0(l4c l4cVar, yed yedVar, xa7 xa7Var, String str, int i, mgd mgdVar, yoc yocVar, Long l, String str2, String str3, h7e h7eVar, boolean z, n5c n5cVar, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        if (eVar != null) {
            this.currentAccount = eVar.getCurrentAccount();
        }
        this.y0 = i;
        this.v0 = eVar;
        this.A0 = str2;
        this.N0 = n5cVar;
        this.I0 = mgdVar;
        this.G0 = yedVar;
        this.K0 = yocVar;
        this.L0 = l;
        this.R0 = xa7Var;
        this.S0 = str;
        this.f1 = l4cVar;
        this.Y0 = z;
        this.a1 = z2;
        this.W0 = ("stripe".equals(yedVar.native_provider) || "smartglocal".equals(this.G0.native_provider)) ? false : true;
        qzc b2 = getMessagesController().b2(Long.valueOf(yedVar.bot_id));
        this.p0 = b2;
        if (b2 != null) {
            this.t0 = b2.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = yedVar.title;
        this.M0 = h7eVar;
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
            bic bicVar = this.G0.saved_credentials.get(0);
            this.C0 = bicVar;
            this.B0 = bicVar.title;
            return;
        }
        this.B0 = str3;
    }

    public final void s0(Context context) {
        byte b;
        Optional empty;
        if (getParentActivity() != null) {
            z10 z10Var = new z10();
            if (this.G0.invoice.test) {
                b = 3;
            } else {
                b = 1;
            }
            if (b != 2 && b != 1 && b != 3) {
                Locale locale = Locale.US;
                ji6.l(emb.j(b, "Invalid environment value "));
                return;
            }
            z10Var.a = b;
            this.e = new t75(context, zlf.a, new ylf(z10Var), s75.c);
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
            dvh.i(jSONObject, "isReadyToPayRequestJson cannot be null!");
            obj.f = jSONObject;
            hf4 hf4Var = this.e;
            hf4Var.getClass();
            xee b2 = yee.b();
            b2.d = (char) 23705;
            b2.a = new q19(obj, (byte) 28);
            hf4Var.e(0, b2.a()).addOnCompleteListener(getParentActivity(), new ua8(this, (byte) 0));
        }
    }

    public final void t0(TLObject tLObject, TLRPC.TL_error tL_error, eld eldVar) {
        V0(true, false);
        R0(false);
        if (tLObject != null) {
            this.z0 = true;
            b6f.h(this.currentAccount).y = (p4d) tLObject;
            b6f.h(this.currentAccount).u(false);
            q0();
        } else if (tL_error.text.equals("PASSWORD_HASH_INVALID")) {
            try {
                this.f[1].performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            nm.F3(3.25f, this.f[1], null);
            this.f[1].setText("");
        } else {
            qk.c0(this.currentAccount, tL_error, this, eldVar, new Object[0]);
        }
    }

    public final void u0(p3d p3dVar, byte[] bArr) {
        byte[] bArr2;
        vhc vhcVar = p3dVar.current_algo;
        if (vhcVar instanceof whc) {
            bArr2 = qwh.c(bArr, (whc) vhcVar);
        } else {
            bArr2 = null;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.period = 1800;
        eh7 eh7Var = new eh7(this, tLMethod, (byte) 8);
        vhc vhcVar2 = p3dVar.current_algo;
        if (vhcVar2 instanceof whc) {
            y2c d = qwh.d(bArr2, p3dVar.srp_id, p3dVar.srp_B, (whc) vhcVar2);
            tLMethod.password = d;
            if (d == null) {
                TLRPC.TL_error tL_error = new TLRPC.TL_error();
                tL_error.text = "ALGO_INVALID";
                eh7Var.run(null, tL_error);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, eh7Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "PASSWORD_HASH_INVALID";
        eh7Var.run(null, tL_error2);
    }

    public final void v0(TLRPC.TL_error tL_error, TLObject tLObject, String str, wkd wkdVar) {
        if (tL_error == null) {
            p3d p3dVar = (p3d) tLObject;
            if (!TwoStepVerificationActivity.j0(p3dVar, false)) {
                qk.u0(getParentActivity(), ki6.M0(2131743269, null), true);
                return;
            } else if (!p3dVar.has_password) {
                this.z0 = false;
                q0();
                return;
            } else {
                Utilities.e.b(new o28(this, p3dVar, nm.k1(str), (byte) 8));
                return;
            }
        }
        qk.c0(this.currentAccount, tL_error, this, wkdVar, new Object[0]);
        V0(true, false);
        R0(false);
    }

    public final void w0(android.view.View r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.m.w0(android.view.View, java.lang.String):void");
    }

    public final void x0() {
        int i;
        TLMethod<?> tLMethod = new TLMethod<>();
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.currentAccount);
        ag1 ag1Var = new ag1((byte) 2);
        if (this.a1) {
            i = 8;
        } else {
            i = 0;
        }
        connectionsManager.sendRequest(tLMethod, ag1Var, i);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131745681, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = M0;
        zeVar.V = ki6.M0(2131689472, null);
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        showDialog(zeVar);
    }

    public final void y0(TLObject tLObject) {
        org.telegram.ui.ActionBar.e R;
        if (tLObject instanceof efd) {
            s7b.v1(getParentActivity(), this.currentAccount, (efd) tLObject, this.c1);
        } else if ((tLObject instanceof cfd) && (R = LaunchActivity.R()) != 0) {
            ?? obj = new Object();
            obj.a = true;
            m mVar = new m((cfd) tLObject);
            mVar.g1 = this.g1;
            mVar.h1 = this.h1;
            R.showAsSheet(mVar, obj);
        }
    }

    public final void z0(n41 n41Var, boolean z, TLRPC.Message[] messageArr) {
        n41Var.b();
        if (z) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                T.presentFragment(yv1.qa(messageArr[0].id, xa7.E0(messageArr[0])));
                return;
            }
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.msg_id = messageArr[0].id;
        tLMethod.peer = gj7.w1(this.currentAccount).p1(messageArr[0].peer_id);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new pa8(this, (byte) 0), 2);
    }

    @Override
    public final boolean presentFragment(org.telegram.ui.ActionBar.e eVar, boolean z) {
        K0(eVar);
        return super.presentFragment(eVar, z);
    }

    public m(yed yedVar, xa7 xa7Var, String str, org.telegram.ui.ActionBar.e eVar) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new zl5[3];
        this.N = new ArrayList();
        this.O = new yka[3];
        this.Q = new jge[3];
        this.R = new rhe[2];
        this.c0 = new ege[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.Z0 = true;
        r0(null, yedVar, xa7Var, str, 4, null, null, null, null, null, null, false, null, eVar, false);
    }

    public m(l4c l4cVar, yed yedVar, xa7 xa7Var, String str, int i, mgd mgdVar, yoc yocVar, Long l, String str2, String str3, h7e h7eVar, boolean z, n5c n5cVar, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new zl5[3];
        this.N = new ArrayList();
        this.O = new yka[3];
        this.Q = new jge[3];
        this.R = new rhe[2];
        this.c0 = new ege[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        r0(l4cVar, yedVar, xa7Var, str, i, mgdVar, yocVar, l, str2, str3, h7eVar, z, n5cVar, eVar, z2);
    }

    public m(yed yedVar, l4c l4cVar, org.telegram.ui.ActionBar.e eVar) {
        this(l4cVar, yedVar, null, null, 4, null, null, null, null, null, null, false, null, eVar, false);
        this.Z0 = true;
    }
}
