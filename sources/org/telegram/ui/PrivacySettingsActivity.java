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
public class PrivacySettingsActivity extends org.telegram.ui.ActionBar.e implements ax7 {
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
    public n82 a;
    public boolean a0;
    private int autoDeleteMesages;
    public ch9 b;
    public boolean b0;
    private int bioRow;
    private int birthdayRow;
    private int blockedRow;
    public ze c;
    public boolean c0;
    private int callsRow;
    private int contactsDeleteRow;
    private int contactsSuggestRow;
    private int contactsSyncRow;
    public j6d d;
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

    public static String I0(j5 j5Var, int i) {
        String str;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        t0c t0cVar;
        t0c t0cVar2;
        ArrayList v = jx2.r(j5Var.a).v(i);
        int i7 = j5Var.a;
        o3c o3cVar = jx2.r(i7).b0;
        if (v != null && v.size() != 0) {
            boolean z = true;
            int i8 = 0;
            int i9 = 0;
            boolean z2 = false;
            Boolean bool = null;
            for (int i10 = 0; i10 < v.size(); i10++) {
                cnc cncVar = (cnc) v.get(i10);
                if (cncVar instanceof fnc) {
                    fnc fncVar = (fnc) cncVar;
                    int size = fncVar.chats.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        bxb O0 = mk7.w1(i7).O0(fncVar.chats.get(i11));
                        if (O0 != null) {
                            i8 += O0.participants_count;
                        }
                    }
                } else if (cncVar instanceof mnc) {
                    mnc mncVar = (mnc) cncVar;
                    int size2 = mncVar.chats.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        bxb O02 = mk7.w1(i7).O0(mncVar.chats.get(i12));
                        if (O02 != null) {
                            i9 += O02.participants_count;
                        }
                    }
                } else if (cncVar instanceof jnc) {
                    i8 += ((jnc) cncVar).users.size();
                } else if (cncVar instanceof onc) {
                    i9 += ((onc) cncVar).users.size();
                } else if (cncVar instanceof inc) {
                    z2 = true;
                } else if (cncVar instanceof enc) {
                    bool = Boolean.TRUE;
                } else if (cncVar instanceof lnc) {
                    bool = Boolean.FALSE;
                } else if (z) {
                    if (cncVar instanceof dnc) {
                        z = false;
                    } else if (cncVar instanceof knc) {
                        z = true;
                    } else {
                        z = true;
                    }
                }
            }
            if (i == 12 && o3cVar != null && (t0cVar2 = o3cVar.disallowed_stargifts) != null && t0cVar2.disallow_unique_stargifts && t0cVar2.disallow_unlimited_stargifts && t0cVar2.disallow_limited_stargifts && !t0cVar2.disallow_premium_gifts) {
                return fj6.M0(2131746293, null);
            }
            if (i == 12 && o3cVar != null && (t0cVar = o3cVar.disallowed_stargifts) != null && t0cVar.disallow_unique_stargifts && t0cVar.disallow_unlimited_stargifts && t0cVar.disallow_limited_stargifts && t0cVar.disallow_premium_gifts) {
                return fj6.M0(2131746294, null);
            }
            if (z) {
                if (z && i9 > 0) {
                    i2 = 3;
                    str = null;
                } else if (!z && (!z || i9 <= 0 || i8 <= 0)) {
                    if (!z && i8 <= 0) {
                        if (bool != null && bool.booleanValue()) {
                            return fj6.M0(2131746292, null);
                        }
                        return "unknown";
                    } else if (i == 3) {
                        if (i8 == 0) {
                            return fj6.M0(2131747283, null);
                        }
                        return fj6.a0(null, null, 2131747282, Integer.valueOf(i8));
                    } else if (i8 == 0) {
                        if (z2) {
                            return fj6.M0(2131748650, null);
                        }
                        if (bool != null && bool.booleanValue()) {
                            return fj6.M0(2131746292, null);
                        }
                        return fj6.M0(2131748652, null);
                    } else {
                        if (z2) {
                            i6 = 2131748649;
                        } else {
                            i6 = 2131748651;
                        }
                        return fj6.a0(null, null, i6, Integer.valueOf(i8));
                    }
                } else if (i == 3) {
                    if (i8 == 0) {
                        if (i9 == 0) {
                            return fj6.M0(2131747290, "P2PContacts");
                        }
                        return fj6.a0(null, null, 2131747289, Integer.valueOf(i9));
                    } else if (i9 != 0) {
                        return fj6.a0(null, null, 2131747288, Integer.valueOf(i9), Integer.valueOf(i8));
                    } else {
                        return fj6.a0(null, null, 2131747287, Integer.valueOf(i8));
                    }
                } else if (i8 == 0) {
                    if (i9 == 0) {
                        if (z2) {
                            return fj6.M0(2131748661, null);
                        }
                        if (bool != null && bool.booleanValue()) {
                            return fj6.M0(2131746378, null);
                        }
                        return fj6.M0(2131748665, null);
                    }
                    if (bool != null && bool.booleanValue()) {
                        i5 = 2131746377;
                    } else if (z2) {
                        i5 = 2131748660;
                    } else {
                        i5 = 2131748664;
                    }
                    return fj6.a0(null, null, i5, Integer.valueOf(i9));
                } else if (i9 != 0) {
                    if (bool != null && bool.booleanValue()) {
                        i4 = 2131746376;
                    } else if (z2) {
                        i4 = 2131748659;
                    } else {
                        i4 = 2131748663;
                    }
                    return fj6.a0(null, null, i4, Integer.valueOf(i9), Integer.valueOf(i8));
                } else {
                    if (bool != null && bool.booleanValue()) {
                        i3 = 2131746375;
                    } else if (z2) {
                        i3 = 2131748658;
                    } else {
                        i3 = 2131748662;
                    }
                    return fj6.a0(null, null, i3, Integer.valueOf(i8));
                }
            } else {
                str = null;
                i2 = 3;
            }
            if (i == i2) {
                if (i9 == 0) {
                    return fj6.M0(2131747285, str);
                }
                return fj6.a0(str, str, 2131747284, Integer.valueOf(i9));
            }
            int i13 = 2131748654;
            int i14 = 2131748655;
            if (i == 12) {
                if (i9 == 0) {
                    if (bool != null && !bool.booleanValue()) {
                        i14 = 2131746296;
                    }
                    return fj6.M0(i14, null);
                }
                if (bool != null && !bool.booleanValue()) {
                    i13 = 2131746295;
                }
                return fj6.a0(null, null, i13, Integer.valueOf(i9));
            } else if (i9 == 0) {
                return fj6.M0(2131748655, null);
            } else {
                return fj6.a0(null, null, 2131748654, Integer.valueOf(i9));
            }
        } else if (i == 3) {
            return fj6.M0(2131747283, null);
        } else {
            return fj6.M0(2131748652, null);
        }
    }

    public final SpannableStringBuilder H0(String str) {
        if (this.g0 == null) {
            this.g0 = new SpannableString("★");
            bn bnVar = new bn(nm.M(18.0f), nm.M(18.0f), hv8.d().f);
            bnVar.setBounds(0, 0, nm.M(18.0f), nm.M(18.0f));
            this.g0.setSpan(new ImageSpan(bnVar, 2), 0, this.g0.length(), 17);
        }
        return new SpannableStringBuilder(str).append((CharSequence) " \u2009").append((CharSequence) this.g0);
    }

    public final void J0() {
        boolean z;
        TwoStepVerificationActivity.n0(this.d);
        boolean z2 = true;
        if (!getUserConfig().b0 && this.d.has_secure_values) {
            getUserConfig().b0 = true;
            getUserConfig().u(false);
            N0(true);
            return;
        }
        j6d j6dVar = this.d;
        if (j6dVar != null) {
            int i = this.emailLoginRow;
            String str = j6dVar.login_email_pattern;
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
                n82 n82Var = this.a;
                if (n82Var != null) {
                    if (z) {
                        n82Var.i(this.emailLoginRow);
                    } else {
                        n82Var.s(i);
                    }
                }
            }
        }
        n82 n82Var2 = this.a;
        if (n82Var2 != null) {
            n82Var2.g(this.passwordRow);
        }
    }

    public final void K0(Context context, View view, int i) {
        String M0;
        String str;
        boolean z;
        if (view.isEnabled()) {
            if (i == this.autoDeleteMesages) {
                if (getUserConfig().t0 >= 0) {
                    presentFragment(new y80());
                }
            } else if (i == this.blockedRow) {
                presentFragment(new xx8());
            } else if (i == this.s) {
                this.e0.resetFragment();
                presentFragment(this.e0);
            } else if (i == this.webSessionsRow) {
                this.f0.resetFragment();
                presentFragment(this.f0);
            } else {
                int i2 = 4;
                int i3 = 5;
                float f = 4.0f;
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
                        String M02 = fj6.M0(2131751517, "DeleteAccountTitle");
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M02;
                        String[] strArr = {fj6.G(1, "Months", new Object[0]), fj6.G(3, "Months", new Object[0]), fj6.G(6, "Months", new Object[0]), fj6.G(12, "Months", new Object[0]), fj6.G(18, "Months", new Object[0]), fj6.G(24, "Months", new Object[0])};
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        alertDialog$Builder.n(linearLayout);
                        int i5 = 0;
                        while (i5 < 6) {
                            qc9 qc9Var = new qc9(getParentActivity(), null);
                            float f2 = f;
                            qc9Var.setPadding(nm.M(f), 0, nm.M(f2), 0);
                            qc9Var.setTag(Integer.valueOf(i5));
                            qc9Var.a(yle.v0(null, yle.a7, false), yle.v0(null, yle.y5, false));
                            String str2 = strArr[i5];
                            if (i2 == i5) {
                                z = true;
                            } else {
                                z = false;
                            }
                            qc9Var.b(str2, z);
                            linearLayout.addView(qc9Var);
                            qc9Var.setOnClickListener(new wy5(this, alertDialog$Builder, (byte) 28));
                            i5++;
                            f = f2;
                        }
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        showDialog(zeVar);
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
                    j6d j6dVar = this.d;
                    if (j6dVar != null && (str = j6dVar.login_email_pattern) != null) {
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                        int indexOf = this.d.login_email_pattern.indexOf(42);
                        int lastIndexOf = this.d.login_email_pattern.lastIndexOf(42);
                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                            ?? obj = new Object();
                            obj.a |= 256;
                            obj.b = indexOf;
                            int i6 = lastIndexOf + 1;
                            obj.c = i6;
                            valueOf.setSpan(new pke(obj, 0), indexOf, i6, 0);
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                        ze zeVar2 = alertDialog$Builder2.a;
                        zeVar2.V = valueOf;
                        zeVar2.X = fj6.M0(2131751124, null);
                        alertDialog$Builder2.j(fj6.M0(2131752491, null), new vx8(this, (byte) 4));
                        alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                        alertDialog$Builder2.o();
                    }
                } else if (i == this.passwordRow) {
                    j6d j6dVar2 = this.d;
                    if (j6dVar2 != null) {
                        if (!TwoStepVerificationActivity.j0(j6dVar2, false)) {
                            qk.u0(getParentActivity(), fj6.M0(2131743235, "UpdateAppAlert"), true);
                        }
                        j6d j6dVar3 = this.d;
                        if (j6dVar3.has_password) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.H = this.d;
                            twoStepVerificationActivity.I = false;
                            presentFragment(twoStepVerificationActivity);
                            return;
                        }
                        if (TextUtils.isEmpty(j6dVar3.email_unconfirmed_pattern)) {
                            i3 = 6;
                        }
                        presentFragment(new i6f(i3, this.d));
                    }
                } else if (i == this.passkeysRow) {
                    if (Build.VERSION.SDK_INT >= 28 && z21.i) {
                        ArrayList arrayList = this.e;
                        if (arrayList != null && arrayList.size() > 0) {
                            presentFragment(new PasskeysActivity(this.e));
                        } else {
                            PasskeysActivity.n0(this.currentAccount, this.resourceProvider, context, true);
                        }
                    }
                } else if (i == this.passcodeRow) {
                    presentFragment(PasscodeActivity.v0());
                } else if (i == this.secretWebpageRow) {
                    if (getMessagesController().E2 == 1) {
                        getMessagesController().E2 = 0;
                    } else {
                        getMessagesController().E2 = 1;
                    }
                    mk7.g1().edit().putInt("secretWebpage2", getMessagesController().E2).commit();
                    if (view instanceof tie) {
                        tie tieVar = (tie) view;
                        if (getMessagesController().E2 != 1) {
                            z2 = false;
                        }
                        tieVar.setChecked(z2);
                    }
                } else if (i == this.contactsDeleteRow) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                        String M03 = fj6.M0(2131743709, "SyncContactsDeleteTitle");
                        ze zeVar3 = alertDialog$Builder3.a;
                        zeVar3.V = M03;
                        zeVar3.X = nm.X2(fj6.M0(2131743710, "SyncContactsDeleteText"));
                        alertDialog$Builder3.g(fj6.M0(2131752532, "Cancel"), null);
                        alertDialog$Builder3.j(fj6.M0(2131751521, "Delete"), new vx8(this, (byte) 5));
                        showDialog(zeVar3);
                        TextView textView = (TextView) zeVar3.d(-1);
                        if (textView != null) {
                            ane.X(textView, yle.k7, null);
                        }
                    }
                } else if (i == this.contactsSuggestRow) {
                    tie tieVar2 = (tie) view;
                    if (this.Z) {
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
                        String M04 = fj6.M0(2131743824, "SuggestContactsTitle");
                        ze zeVar4 = alertDialog$Builder4.a;
                        zeVar4.V = M04;
                        zeVar4.X = fj6.M0(2131743826, "SuggestContactsAlert");
                        alertDialog$Builder4.j(fj6.M0(2131747914, "MuteDisable"), new ve8(this, tieVar2, (byte) 17));
                        alertDialog$Builder4.g(fj6.M0(2131752532, "Cancel"), null);
                        showDialog(zeVar4);
                        TextView textView2 = (TextView) zeVar4.d(-1);
                        if (textView2 != null) {
                            ane.X(textView2, yle.k7, null);
                            return;
                        }
                        return;
                    }
                    this.Z = true;
                    tieVar2.setChecked(true);
                } else if (i == this.newChatsRow) {
                    boolean z3 = !this.a0;
                    this.a0 = z3;
                    ((tie) view).setChecked(z3);
                } else if (i == this.contactsSyncRow) {
                    boolean z4 = !this.X;
                    this.X = z4;
                    if (view instanceof tie) {
                        ((tie) view).setChecked(z4);
                    }
                } else if (i == this.secretMapRow) {
                    qk.p0(getParentActivity(), this.currentAccount, new ux8(this, (byte) 0), false, null);
                } else if (i == this.paymentsClearRow) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    String M05 = fj6.M0(2131746327, "PrivacyPaymentsClearAlertTitle");
                    ze zeVar5 = alertDialog$Builder5.a;
                    zeVar5.V = M05;
                    zeVar5.X = fj6.M0(2131746328, "PrivacyPaymentsClearAlertText");
                    LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
                    linearLayout2.setOrientation(1);
                    alertDialog$Builder5.n(linearLayout2);
                    for (int i7 = 0; i7 < 2; i7++) {
                        if (i7 == 0) {
                            M0 = fj6.M0(2131746379, "PrivacyClearShipping");
                        } else {
                            M0 = fj6.M0(2131746380, "PrivacyClearPayment");
                        }
                        String str3 = M0;
                        this.d0[i7] = true;
                        oi2 oi2Var = new oi2(1, 21, null, getParentActivity(), false);
                        oi2Var.setTag(Integer.valueOf(i7));
                        oi2Var.setBackgroundDrawable(yle.L0(false));
                        oi2Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                        linearLayout2.addView(oi2Var, euh.o(-1, 50));
                        oi2Var.e(str3, null, true, false, false);
                        oi2Var.setTextColor(yle.v0(null, yle.d5, false));
                        oi2Var.setOnClickListener(new xs8(this, (byte) 7));
                    }
                    alertDialog$Builder5.j(fj6.M0(2131752022, "ClearButton"), new vx8(this, (byte) 0));
                    alertDialog$Builder5.g(fj6.M0(2131752532, "Cancel"), null);
                    showDialog(zeVar5);
                    showDialog(zeVar5);
                    TextView textView3 = (TextView) zeVar5.d(-1);
                    if (textView3 != null) {
                        ane.X(textView3, yle.k7, null);
                    }
                } else if (i == this.K) {
                    presentFragment(new mb8(5, 0L, "", "", (String) null, (String) null, (String) null, (r5d) null, (j6d) null));
                } else if (i == this.L) {
                    presentFragment(new rq0());
                }
            }
        }
    }

    public final void L0() {
        if (this.a != null) {
            int q0 = this.f0.q0();
            if (this.webSessionsRow < 0 && q0 > 0) {
                N0(true);
            }
        }
    }

    public final void M0() {
        getConnectionsManager().sendRequest(new TLMethod<>(), new yj5(this, (byte) 19), 10);
    }

    public final void N0(boolean z) {
        int i;
        this.passkeysRow = -1;
        boolean z2 = true;
        this.passwordRow = 1;
        this.autoDeleteMesages = 2;
        this.S = 4;
        this.passcodeRow = 3;
        if (getMessagesController().r4.N.f && Build.VERSION.SDK_INT >= 28 && z21.i) {
            int i2 = this.S;
            this.S = i2 + 1;
            this.passkeysRow = i2;
        }
        j6d j6dVar = this.d;
        if (j6dVar == null ? apa.i1 : j6dVar.login_email_pattern != null) {
            int i3 = this.S;
            this.S = i3 + 1;
            this.emailLoginRow = i3;
        } else {
            this.emailLoginRow = -1;
        }
        int i4 = this.S;
        this.S = i4 + 1;
        this.blockedRow = i4;
        if (j6dVar != null) {
            if (j6dVar.login_email_pattern == null) {
                z2 = false;
            }
            if (apa.i1 != z2) {
                apa.i1 = z2;
                apa.z();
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
        if (sessionsActivity != null && sessionsActivity.q0() > 0) {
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
        n82 n82Var = this.a;
        if (n82Var != null && z) {
            n82Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(fj6.M0(2131746304, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 2));
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.a = new n82(this, context, (byte) 19);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new lt((byte) 13, 1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutAnimation(null);
        this.b.setItemAnimator(null);
        frameLayout.addView(this.b, euh.c(-1.0f, -1));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 19));
        qq0.c(getParentActivity(), this.currentAccount, new mc7(this, (byte) 20));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        n82 n82Var;
        boolean z = false;
        if (i == ex7.m0) {
            o3c o3cVar = getContactsController().b0;
            if (o3cVar != null) {
                this.a0 = o3cVar.archive_and_mute_new_noncontact_peers;
                this.b0 = o3cVar.new_noncontact_peers_require_premium;
                if ((o3cVar.flags & 32) != 0) {
                    z = true;
                }
                this.c0 = z;
            }
            n82 n82Var2 = this.a;
            if (n82Var2 != null) {
                n82Var2.f();
            }
        } else if (i == ex7.i0) {
            this.a.g(this.blockedRow);
        } else if (i == ex7.s0) {
            if (objArr.length > 0) {
                this.d = (j6d) objArr[0];
                n82 n82Var3 = this.a;
                if (n82Var3 != null) {
                    n82Var3.g(this.passwordRow);
                }
            } else {
                this.d = null;
                M0();
                N0(true);
            }
        }
        if (i == ex7.B5 && (n82Var = this.a) != null) {
            n82Var.g(this.autoDeleteMesages);
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.b, 16, new Class[]{nke.class, bm5.class, tie.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.G6));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.H6));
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
        o3c o3cVar = getContactsController().b0;
        if (o3cVar != null) {
            this.a0 = o3cVar.archive_and_mute_new_noncontact_peers;
            this.b0 = o3cVar.new_noncontact_peers_require_premium;
            if ((o3cVar.flags & 32) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.c0 = z;
        }
        N0(true);
        M0();
        getConnectionsManager().sendRequestTyped(new cnd((byte) 8), new lc((byte) 0), new ps8(this, (byte) 4));
        getNotificationCenter().b(this, ex7.m0);
        getNotificationCenter().b(this, ex7.i0);
        getNotificationCenter().b(this, ex7.s0);
        getNotificationCenter().b(this, ex7.B5);
        getUserConfig().s();
        SessionsActivity sessionsActivity = new SessionsActivity(0);
        this.e0 = sessionsActivity;
        sessionsActivity.b0 = new vx8(this, (byte) 2);
        sessionsActivity.x0(false);
        SessionsActivity sessionsActivity2 = new SessionsActivity(1);
        this.f0 = sessionsActivity2;
        sessionsActivity2.b0 = new vx8(this, (byte) 3);
        sessionsActivity2.x0(false);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PrivacySettingsActivity.onFragmentDestroy():void");
    }

    @Override
    public final void onResume() {
        super.onResume();
        n82 n82Var = this.a;
        if (n82Var != null) {
            n82Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
