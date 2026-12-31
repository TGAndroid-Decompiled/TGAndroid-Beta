package org.telegram.ui;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public class PrivacySettingsActivity extends org.telegram.ui.ActionBar.e implements ss7 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public final ArrayList T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public st a;
    public boolean a0;
    private int autoDeleteMesages;
    public rb9 b;
    public boolean b0;
    private int bioRow;
    private int birthdayRow;
    private int blockedRow;
    public bf c;
    public boolean c0;
    private int callsRow;
    private int contactsDeleteRow;
    private int contactsSuggestRow;
    private int contactsSyncRow;
    public led d;
    public final boolean[] d0;
    private int deleteAccountRow;
    public ArrayList e;
    public SessionsActivity e0;
    private int emailLoginRow;
    public int f;
    public SessionsActivity f0;
    private int forwardsRow;
    public SpannableString g0;
    private int giftsRow;
    public int h;
    private int lastSeenRow;
    private int musicRow;
    public int n;
    private int newChatsRow;
    private int noncontactsRow;
    private int passcodeRow;
    private int passkeysRow;
    private int passwordRow;
    private int paymentsClearRow;
    private int phoneNumberRow;
    private int profilePhotoRow;
    public int r;
    public int s;
    private int secretMapRow;
    private int secretWebpageRow;
    private int voicesRow;
    public int w;
    private int webSessionsRow;
    public int x;
    public int y;

    public PrivacySettingsActivity() {
        super(null);
        this.T = new ArrayList();
        this.d0 = new boolean[2];
    }

    public static String I0(l5 l5Var, int i) {
        String str;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ivb ivbVar;
        ivb ivbVar2;
        ArrayList v = uv2.r(l5Var.a).v(i);
        int i7 = l5Var.a;
        qyb qybVar = uv2.r(i7).b0;
        if (v != null && v.size() != 0) {
            boolean z = true;
            int i8 = 0;
            int i9 = 0;
            boolean z2 = false;
            Boolean bool = null;
            for (int i10 = 0; i10 < v.size(); i10++) {
                ypc ypcVar = (ypc) v.get(i10);
                if (ypcVar instanceof bqc) {
                    bqc bqcVar = (bqc) ypcVar;
                    int size = bqcVar.chats.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        iqb O0 = gg7.w1(i7).O0(bqcVar.chats.get(i11));
                        if (O0 != null) {
                            i8 += O0.participants_count;
                        }
                    }
                } else if (ypcVar instanceof iqc) {
                    iqc iqcVar = (iqc) ypcVar;
                    int size2 = iqcVar.chats.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        iqb O02 = gg7.w1(i7).O0(iqcVar.chats.get(i12));
                        if (O02 != null) {
                            i9 += O02.participants_count;
                        }
                    }
                } else if (ypcVar instanceof fqc) {
                    i8 += ((fqc) ypcVar).users.size();
                } else if (ypcVar instanceof kqc) {
                    i9 += ((kqc) ypcVar).users.size();
                } else if (ypcVar instanceof eqc) {
                    z2 = true;
                } else if (ypcVar instanceof aqc) {
                    bool = Boolean.TRUE;
                } else if (ypcVar instanceof hqc) {
                    bool = Boolean.FALSE;
                } else if (z) {
                    if (ypcVar instanceof zpc) {
                        z = false;
                    } else if (ypcVar instanceof gqc) {
                        z = true;
                    } else {
                        z = true;
                    }
                }
            }
            if (i == 12 && qybVar != null && (ivbVar2 = qybVar.disallowed_stargifts) != null && ivbVar2.disallow_unique_stargifts && ivbVar2.disallow_unlimited_stargifts && ivbVar2.disallow_limited_stargifts && !ivbVar2.disallow_premium_gifts) {
                return rf6.M0(2131746293, null);
            }
            if (i == 12 && qybVar != null && (ivbVar = qybVar.disallowed_stargifts) != null && ivbVar.disallow_unique_stargifts && ivbVar.disallow_unlimited_stargifts && ivbVar.disallow_limited_stargifts && ivbVar.disallow_premium_gifts) {
                return rf6.M0(2131746294, null);
            }
            if (z) {
                if (z && i9 > 0) {
                    i2 = 3;
                    str = null;
                } else if (!z && (!z || i9 <= 0 || i8 <= 0)) {
                    if (!z && i8 <= 0) {
                        if (bool != null && bool.booleanValue()) {
                            return rf6.M0(2131746292, null);
                        }
                        return "unknown";
                    } else if (i == 3) {
                        if (i8 == 0) {
                            return rf6.M0(2131747283, null);
                        }
                        return rf6.a0(null, null, 2131747282, Integer.valueOf(i8));
                    } else if (i8 == 0) {
                        if (z2) {
                            return rf6.M0(2131748650, null);
                        }
                        if (bool != null && bool.booleanValue()) {
                            return rf6.M0(2131746292, null);
                        }
                        return rf6.M0(2131748652, null);
                    } else {
                        if (z2) {
                            i6 = 2131748649;
                        } else {
                            i6 = 2131748651;
                        }
                        return rf6.a0(null, null, i6, Integer.valueOf(i8));
                    }
                } else if (i == 3) {
                    if (i8 == 0) {
                        if (i9 == 0) {
                            return rf6.M0(2131747290, "P2PContacts");
                        }
                        return rf6.a0(null, null, 2131747289, Integer.valueOf(i9));
                    } else if (i9 != 0) {
                        return rf6.a0(null, null, 2131747288, Integer.valueOf(i9), Integer.valueOf(i8));
                    } else {
                        return rf6.a0(null, null, 2131747287, Integer.valueOf(i8));
                    }
                } else if (i8 == 0) {
                    if (i9 == 0) {
                        if (z2) {
                            return rf6.M0(2131748661, null);
                        }
                        if (bool != null && bool.booleanValue()) {
                            return rf6.M0(2131746378, null);
                        }
                        return rf6.M0(2131748665, null);
                    }
                    if (bool != null && bool.booleanValue()) {
                        i5 = 2131746377;
                    } else if (z2) {
                        i5 = 2131748660;
                    } else {
                        i5 = 2131748664;
                    }
                    return rf6.a0(null, null, i5, Integer.valueOf(i9));
                } else if (i9 != 0) {
                    if (bool != null && bool.booleanValue()) {
                        i4 = 2131746376;
                    } else if (z2) {
                        i4 = 2131748659;
                    } else {
                        i4 = 2131748663;
                    }
                    return rf6.a0(null, null, i4, Integer.valueOf(i9), Integer.valueOf(i8));
                } else {
                    if (bool != null && bool.booleanValue()) {
                        i3 = 2131746375;
                    } else if (z2) {
                        i3 = 2131748658;
                    } else {
                        i3 = 2131748662;
                    }
                    return rf6.a0(null, null, i3, Integer.valueOf(i8));
                }
            } else {
                str = null;
                i2 = 3;
            }
            if (i == i2) {
                if (i9 == 0) {
                    return rf6.M0(2131747285, str);
                }
                return rf6.a0(str, str, 2131747284, Integer.valueOf(i9));
            }
            int i13 = 2131748654;
            int i14 = 2131748655;
            if (i == 12) {
                if (i9 == 0) {
                    if (bool != null && !bool.booleanValue()) {
                        i14 = 2131746296;
                    }
                    return rf6.M0(i14, null);
                }
                if (bool != null && !bool.booleanValue()) {
                    i13 = 2131746295;
                }
                return rf6.a0(null, null, i13, Integer.valueOf(i9));
            } else if (i9 == 0) {
                return rf6.M0(2131748655, null);
            } else {
                return rf6.a0(null, null, 2131748654, Integer.valueOf(i9));
            }
        } else if (i == 3) {
            return rf6.M0(2131747283, null);
        } else {
            return rf6.M0(2131748652, null);
        }
    }

    public final SpannableStringBuilder H0(String str) {
        if (this.g0 == null) {
            this.g0 = new SpannableString("★");
            dn dnVar = new dn(pm.M(18.0f), pm.M(18.0f), kq8.d().f);
            dnVar.setBounds(0, 0, pm.M(18.0f), pm.M(18.0f));
            this.g0.setSpan(new ImageSpan(dnVar, 2), 0, this.g0.length(), 17);
        }
        return new SpannableStringBuilder(str).append((CharSequence) " \u2009").append((CharSequence) this.g0);
    }

    public final void J0() {
        boolean z;
        TwoStepVerificationActivity.m0(this.d);
        boolean z2 = true;
        if (!getUserConfig().b0 && this.d.has_secure_values) {
            getUserConfig().b0 = true;
            getUserConfig().u(false);
            N0(true);
            return;
        }
        led ledVar = this.d;
        if (ledVar != null) {
            int i = this.emailLoginRow;
            String str = ledVar.login_email_pattern;
            if (str != null && i == -1) {
                z = true;
            } else {
                z = false;
            }
            if (str != null || i == -1) {
                z2 = false;
            }
            if (z || z2) {
                N0(false);
                st stVar = this.a;
                if (stVar != null) {
                    if (z) {
                        stVar.i(this.emailLoginRow);
                    } else {
                        stVar.s(i);
                    }
                }
            }
        }
        st stVar2 = this.a;
        if (stVar2 != null) {
            stVar2.g(this.passwordRow);
        }
    }

    public final void K0(Context context, View view, int i) {
        String M0;
        String str;
        boolean z;
        if (view.isEnabled()) {
            if (i == this.autoDeleteMesages) {
                if (getUserConfig().t0 >= 0) {
                    presentFragment(new t80());
                }
            } else if (i == this.blockedRow) {
                presentFragment(new xs8());
            } else if (i == this.s) {
                this.e0.resetFragment();
                presentFragment(this.e0);
            } else if (i == this.webSessionsRow) {
                this.f0.resetFragment();
                presentFragment(this.f0);
            } else {
                int i2 = 4;
                int i3 = 5;
                boolean z2 = true;
                if (i == this.deleteAccountRow) {
                    if (getParentActivity() != null) {
                        int i4 = getContactsController().L;
                        if (i4 <= 31) {
                            i2 = 0;
                        } else if (i4 <= 93) {
                            i2 = 1;
                        } else if (i4 <= 182) {
                            i2 = 2;
                        } else if (i4 != 548) {
                            if (i4 == 730) {
                                i2 = 5;
                            } else {
                                i2 = 3;
                            }
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M02 = rf6.M0(2131751517, "DeleteAccountTitle");
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M02;
                        String[] strArr = {rf6.G(1, "Months", new Object[0]), rf6.G(3, "Months", new Object[0]), rf6.G(6, "Months", new Object[0]), rf6.G(12, "Months", new Object[0]), rf6.G(18, "Months", new Object[0]), rf6.G(24, "Months", new Object[0])};
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        alertDialog$Builder.n(linearLayout);
                        for (int i5 = 0; i5 < 6; i5++) {
                            i79 i79Var = new i79(getParentActivity(), null);
                            i79Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                            i79Var.setTag(Integer.valueOf(i5));
                            i79Var.a(ave.v0(null, ave.a7, false), ave.v0(null, ave.y5, false));
                            String str2 = strArr[i5];
                            if (i2 == i5) {
                                z = true;
                            } else {
                                z = false;
                            }
                            i79Var.b(str2, z);
                            linearLayout.addView(i79Var);
                            i79Var.setOnClickListener(new kx5(this, alertDialog$Builder, (byte) 27));
                        }
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        showDialog(bfVar);
                    }
                } else if (i == this.lastSeenRow) {
                    presentFragment(new PrivacyControlActivity(0, false));
                } else if (i == this.phoneNumberRow) {
                    presentFragment(new PrivacyControlActivity(6, false));
                } else if (i == this.n) {
                    presentFragment(new PrivacyControlActivity(1, false));
                } else if (i == this.callsRow) {
                    presentFragment(new PrivacyControlActivity(2, false));
                } else if (i == this.profilePhotoRow) {
                    presentFragment(new PrivacyControlActivity(4, false));
                } else if (i == this.bioRow) {
                    presentFragment(new PrivacyControlActivity(9, false));
                } else if (i == this.musicRow) {
                    presentFragment(new PrivacyControlActivity(14, false));
                } else if (i == this.birthdayRow) {
                    presentFragment(new PrivacyControlActivity(11, false));
                } else if (i == this.giftsRow) {
                    presentFragment(new PrivacyControlActivity(12, false));
                } else if (i == this.forwardsRow) {
                    presentFragment(new PrivacyControlActivity(5, false));
                } else if (i == this.voicesRow) {
                    presentFragment(new PrivacyControlActivity(8, false));
                } else if (i == this.noncontactsRow) {
                    presentFragment(new PrivacyControlActivity(10, false));
                } else if (i == this.emailLoginRow) {
                    led ledVar = this.d;
                    if (ledVar != null && (str = ledVar.login_email_pattern) != null) {
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                        int indexOf = this.d.login_email_pattern.indexOf(42);
                        int lastIndexOf = this.d.login_email_pattern.lastIndexOf(42);
                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                            ?? obj = new Object();
                            obj.a |= 256;
                            obj.b = indexOf;
                            int i6 = lastIndexOf + 1;
                            obj.c = i6;
                            valueOf.setSpan(new rte(obj, 0), indexOf, i6, 0);
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.V = valueOf;
                        bfVar2.X = rf6.M0(2131751124, null);
                        alertDialog$Builder2.j(rf6.M0(2131752491, null), new vs8(this, (byte) 4));
                        alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                        alertDialog$Builder2.o();
                    }
                } else if (i == this.passwordRow) {
                    led ledVar2 = this.d;
                    if (ledVar2 != null) {
                        if (!TwoStepVerificationActivity.i0(ledVar2, false)) {
                            sk.u0(getParentActivity(), rf6.M0(2131743233, "UpdateAppAlert"), true);
                        }
                        led ledVar3 = this.d;
                        if (ledVar3.has_password) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.H = this.d;
                            twoStepVerificationActivity.I = false;
                            presentFragment(twoStepVerificationActivity);
                            return;
                        }
                        if (TextUtils.isEmpty(ledVar3.email_unconfirmed_pattern)) {
                            i3 = 6;
                        }
                        presentFragment(new nef(i3, this.d));
                    }
                } else if (i == this.passkeysRow) {
                    if (Build.VERSION.SDK_INT >= 28 && n21.i) {
                        ArrayList arrayList = this.e;
                        if (arrayList != null && arrayList.size() > 0) {
                            presentFragment(new PasskeysActivity(this.e));
                        } else {
                            PasskeysActivity.m0(this.currentAccount, this.resourceProvider, context, true);
                        }
                    }
                } else if (i == this.passcodeRow) {
                    presentFragment(PasscodeActivity.u0());
                } else if (i == this.secretWebpageRow) {
                    if (getMessagesController().E2 == 1) {
                        getMessagesController().E2 = 0;
                    } else {
                        getMessagesController().E2 = 1;
                    }
                    gg7.g1().edit().putInt("secretWebpage2", getMessagesController().E2).commit();
                    if (view instanceof vre) {
                        vre vreVar = (vre) view;
                        if (getMessagesController().E2 != 1) {
                            z2 = false;
                        }
                        vreVar.setChecked(z2);
                    }
                } else if (i == this.contactsDeleteRow) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                        String M03 = rf6.M0(2131743707, "SyncContactsDeleteTitle");
                        bf bfVar3 = alertDialog$Builder3.a;
                        bfVar3.V = M03;
                        bfVar3.X = pm.X2(rf6.M0(2131743708, "SyncContactsDeleteText"));
                        alertDialog$Builder3.g(rf6.M0(2131752532, "Cancel"), null);
                        alertDialog$Builder3.j(rf6.M0(2131751521, "Delete"), new vs8(this, (byte) 5));
                        showDialog(bfVar3);
                        TextView textView = (TextView) bfVar3.d(-1);
                        if (textView != null) {
                            bwe.X(textView, ave.k7, null);
                        }
                    }
                } else if (i == this.contactsSuggestRow) {
                    vre vreVar2 = (vre) view;
                    if (this.Z) {
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
                        String M04 = rf6.M0(2131743822, "SuggestContactsTitle");
                        bf bfVar4 = alertDialog$Builder4.a;
                        bfVar4.V = M04;
                        bfVar4.X = rf6.M0(2131743824, "SuggestContactsAlert");
                        alertDialog$Builder4.j(rf6.M0(2131747914, "MuteDisable"), new ga8(this, vreVar2, (byte) 16));
                        alertDialog$Builder4.g(rf6.M0(2131752532, "Cancel"), null);
                        showDialog(bfVar4);
                        TextView textView2 = (TextView) bfVar4.d(-1);
                        if (textView2 != null) {
                            bwe.X(textView2, ave.k7, null);
                            return;
                        }
                        return;
                    }
                    this.Z = true;
                    vreVar2.setChecked(true);
                } else if (i == this.newChatsRow) {
                    boolean z3 = !this.a0;
                    this.a0 = z3;
                    ((vre) view).setChecked(z3);
                } else if (i == this.contactsSyncRow) {
                    boolean z4 = !this.X;
                    this.X = z4;
                    if (view instanceof vre) {
                        ((vre) view).setChecked(z4);
                    }
                } else if (i == this.secretMapRow) {
                    sk.p0(getParentActivity(), this.currentAccount, new us8(this, (byte) 0), false, null);
                } else if (i == this.paymentsClearRow) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    String M05 = rf6.M0(2131746327, "PrivacyPaymentsClearAlertTitle");
                    bf bfVar5 = alertDialog$Builder5.a;
                    bfVar5.V = M05;
                    bfVar5.X = rf6.M0(2131746328, "PrivacyPaymentsClearAlertText");
                    LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
                    linearLayout2.setOrientation(1);
                    alertDialog$Builder5.n(linearLayout2);
                    for (int i7 = 0; i7 < 2; i7++) {
                        if (i7 == 0) {
                            M0 = rf6.M0(2131746379, "PrivacyClearShipping");
                        } else {
                            M0 = rf6.M0(2131746380, "PrivacyClearPayment");
                        }
                        String str3 = M0;
                        this.d0[i7] = true;
                        bh2 bh2Var = new bh2(1, 21, null, getParentActivity(), false);
                        bh2Var.setTag(Integer.valueOf(i7));
                        bh2Var.setBackgroundDrawable(ave.L0(false));
                        bh2Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                        linearLayout2.addView(bh2Var, g2i.o(-1, 50));
                        bh2Var.e(str3, null, true, false, false);
                        bh2Var.setTextColor(ave.v0(null, ave.d5, false));
                        bh2Var.setOnClickListener(new bo8(this, (byte) 7));
                    }
                    alertDialog$Builder5.j(rf6.M0(2131752022, "ClearButton"), new vs8(this, (byte) 0));
                    alertDialog$Builder5.g(rf6.M0(2131752532, "Cancel"), null);
                    showDialog(bfVar5);
                    showDialog(bfVar5);
                    TextView textView3 = (TextView) bfVar5.d(-1);
                    if (textView3 != null) {
                        bwe.X(textView3, ave.k7, null);
                    }
                } else if (i == this.K) {
                    presentFragment(new x68(5, 0L, "", "", (String) null, (String) null, (String) null, (tdd) null, (led) null));
                } else if (i == this.L) {
                    presentFragment(new jq0());
                }
            }
        }
    }

    public final void L0() {
        if (this.a != null) {
            int p0 = this.f0.p0();
            if (this.webSessionsRow < 0 && p0 > 0) {
                N0(true);
            }
        }
    }

    public final void M0() {
        getConnectionsManager().sendRequest(new TLMethod<>(), new zg5(this, (byte) 19), 10);
    }

    public final void N0(boolean z) {
        int i;
        this.passkeysRow = -1;
        boolean z2 = true;
        this.passwordRow = 1;
        this.autoDeleteMesages = 2;
        this.S = 4;
        this.passcodeRow = 3;
        if (getMessagesController().r4.N.f && Build.VERSION.SDK_INT >= 28 && n21.i) {
            int i2 = this.S;
            this.S = i2 + 1;
            this.passkeysRow = i2;
        }
        led ledVar = this.d;
        if (ledVar == null ? oia.i1 : ledVar.login_email_pattern != null) {
            int i3 = this.S;
            this.S = i3 + 1;
            this.emailLoginRow = i3;
        } else {
            this.emailLoginRow = -1;
        }
        int i4 = this.S;
        this.S = i4 + 1;
        this.blockedRow = i4;
        if (ledVar != null) {
            if (ledVar.login_email_pattern == null) {
                z2 = false;
            }
            if (oia.i1 != z2) {
                oia.i1 = z2;
                oia.z();
            }
        }
        int i5 = this.S;
        this.s = i5;
        this.w = i5 + 1;
        this.f = i5 + 2;
        this.phoneNumberRow = i5 + 3;
        this.lastSeenRow = i5 + 4;
        this.profilePhotoRow = i5 + 5;
        this.forwardsRow = i5 + 6;
        this.S = i5 + 8;
        this.callsRow = i5 + 7;
        this.r = -1;
        if (getMessagesController().R3() && !getUserConfig().p()) {
            this.voicesRow = -1;
            this.noncontactsRow = -1;
        } else {
            int i6 = this.S;
            this.voicesRow = i6;
            this.S = i6 + 2;
            this.noncontactsRow = i6 + 1;
        }
        int i7 = this.S;
        this.birthdayRow = i7;
        this.giftsRow = i7 + 1;
        this.bioRow = i7 + 2;
        this.musicRow = i7 + 3;
        this.n = i7 + 4;
        this.S = i7 + 6;
        this.h = i7 + 5;
        if (!getMessagesController().r4.d1.f && !getUserConfig().p()) {
            this.x = -1;
            this.newChatsRow = -1;
            this.y = -1;
        } else {
            int i8 = this.S;
            this.x = i8;
            this.newChatsRow = i8 + 1;
            this.S = i8 + 3;
            this.y = i8 + 2;
        }
        int i9 = this.S;
        this.H = i9;
        this.deleteAccountRow = i9 + 1;
        this.I = i9 + 2;
        this.S = i9 + 4;
        this.J = i9 + 3;
        if (getUserConfig().b0) {
            int i10 = this.S;
            this.S = i10 + 1;
            this.K = i10;
        } else {
            this.K = -1;
        }
        int i11 = this.S;
        this.S = i11 + 1;
        this.paymentsClearRow = i11;
        if (!this.T.isEmpty()) {
            int i12 = this.S;
            this.S = i12 + 1;
            this.L = i12;
        } else {
            this.L = -1;
        }
        SessionsActivity sessionsActivity = this.f0;
        if (sessionsActivity != null && sessionsActivity.p0() > 0) {
            int i13 = this.S;
            int i14 = i13 + 1;
            this.webSessionsRow = i13;
            i = i13 + 2;
            this.S = i;
            this.M = i14;
            this.N = -1;
        } else {
            this.webSessionsRow = -1;
            this.M = -1;
            int i15 = this.S;
            i = i15 + 1;
            this.S = i;
            this.N = i15;
        }
        this.O = i;
        this.contactsDeleteRow = i + 1;
        this.contactsSyncRow = i + 2;
        this.contactsSuggestRow = i + 3;
        this.P = i + 4;
        this.Q = i + 5;
        this.secretMapRow = i + 6;
        this.secretWebpageRow = i + 7;
        this.S = i + 9;
        this.R = i + 8;
        st stVar = this.a;
        if (stVar != null && z) {
            stVar.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(rf6.M0(2131746304, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 4));
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.a = new st((byte) 24, context, this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new nt((byte) 13, 1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutAnimation(null);
        this.b.setItemAnimator(null);
        frameLayout.addView(this.b, g2i.c(-1.0f, -1));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 19));
        iq0.c(getParentActivity(), this.currentAccount, new i87(this, (byte) 20));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        st stVar;
        boolean z = false;
        if (i == ws7.m0) {
            qyb qybVar = getContactsController().b0;
            if (qybVar != null) {
                this.a0 = qybVar.archive_and_mute_new_noncontact_peers;
                this.b0 = qybVar.new_noncontact_peers_require_premium;
                if ((qybVar.flags & 32) != 0) {
                    z = true;
                }
                this.c0 = z;
            }
            st stVar2 = this.a;
            if (stVar2 != null) {
                stVar2.f();
            }
        } else if (i == ws7.i0) {
            this.a.g(this.blockedRow);
        } else if (i == ws7.s0) {
            if (objArr.length > 0) {
                this.d = (led) objArr[0];
                st stVar3 = this.a;
                if (stVar3 != null) {
                    stVar3.g(this.passwordRow);
                }
            } else {
                this.d = null;
                M0();
                N0(true);
            }
        }
        if (i == ws7.B5 && (stVar = this.a) != null) {
            stVar.g(this.autoDeleteMesages);
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.b, 16, new Class[]{pte.class, xi5.class, vre.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.G6));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.H6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        boolean z;
        super.onFragmentCreate();
        getContactsController().D(false);
        getMessagesController().H0(true);
        boolean z2 = getUserConfig().Y;
        this.X = z2;
        this.W = z2;
        boolean z3 = getUserConfig().Z;
        this.Z = z3;
        this.Y = z3;
        qyb qybVar = getContactsController().b0;
        if (qybVar != null) {
            this.a0 = qybVar.archive_and_mute_new_noncontact_peers;
            this.b0 = qybVar.new_noncontact_peers_require_premium;
            if ((qybVar.flags & 32) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.c0 = z;
        }
        N0(true);
        M0();
        getConnectionsManager().sendRequestTyped(new ewd((byte) 8), new mc((byte) 0), new un8(this, (byte) 4));
        getNotificationCenter().b(this, ws7.m0);
        getNotificationCenter().b(this, ws7.i0);
        getNotificationCenter().b(this, ws7.s0);
        getNotificationCenter().b(this, ws7.B5);
        getUserConfig().s();
        SessionsActivity sessionsActivity = new SessionsActivity(0);
        this.e0 = sessionsActivity;
        sessionsActivity.b0 = new vs8(this, (byte) 2);
        sessionsActivity.w0(false);
        SessionsActivity sessionsActivity2 = new SessionsActivity(1);
        this.f0 = sessionsActivity2;
        sessionsActivity2.b0 = new vs8(this, (byte) 3);
        sessionsActivity2.w0(false);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PrivacySettingsActivity.onFragmentDestroy():void");
    }

    @Override
    public final void onResume() {
        super.onResume();
        st stVar = this.a;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
