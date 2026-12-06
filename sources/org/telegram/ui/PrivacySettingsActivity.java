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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public class PrivacySettingsActivity extends org.telegram.ui.ActionBar.e implements ut7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public final ArrayList Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public ou8 a;
    public final boolean[] a0;
    private int autoDeleteMesages;
    public ce9 b;
    public SessionsActivity b0;
    private int bioRow;
    private int birthdayRow;
    private int blockedRow;
    public wd c;
    public SessionsActivity c0;
    private int callsRow;
    private int contactsDeleteRow;
    private int contactsSuggestRow;
    private int contactsSyncRow;
    public TL_account.Password d;
    public SpannableString d0;
    private int deleteAccountRow;
    public ArrayList e;
    private int emailLoginRow;
    public int f;
    private int forwardsRow;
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
        this.Q = new ArrayList();
        this.a0 = new boolean[2];
    }

    public static String A0(k5 k5Var, int i) {
        String str;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        ArrayList v = nx2.r(k5Var.a).v(i);
        int i7 = k5Var.a;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = nx2.r(i7).Y;
        if (v != null && v.size() != 0) {
            boolean z = true;
            int i8 = 0;
            int i9 = 0;
            boolean z2 = false;
            Boolean bool = null;
            for (int i10 = 0; i10 < v.size(); i10++) {
                TLRPC.PrivacyRule privacyRule = (TLRPC.PrivacyRule) v.get(i10);
                if (privacyRule instanceof TLRPC.TL_privacyValueAllowChatParticipants) {
                    TLRPC.TL_privacyValueAllowChatParticipants tL_privacyValueAllowChatParticipants = (TLRPC.TL_privacyValueAllowChatParticipants) privacyRule;
                    int size = tL_privacyValueAllowChatParticipants.chats.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        TLRPC.Chat M0 = qh7.s1(i7).M0(tL_privacyValueAllowChatParticipants.chats.get(i11));
                        if (M0 != null) {
                            i8 += M0.participants_count;
                        }
                    }
                } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowChatParticipants) {
                    TLRPC.TL_privacyValueDisallowChatParticipants tL_privacyValueDisallowChatParticipants = (TLRPC.TL_privacyValueDisallowChatParticipants) privacyRule;
                    int size2 = tL_privacyValueDisallowChatParticipants.chats.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        TLRPC.Chat M02 = qh7.s1(i7).M0(tL_privacyValueDisallowChatParticipants.chats.get(i12));
                        if (M02 != null) {
                            i9 += M02.participants_count;
                        }
                    }
                } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowUsers) {
                    i8 += ((TLRPC.TL_privacyValueAllowUsers) privacyRule).users.size();
                } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowUsers) {
                    i9 += ((TLRPC.TL_privacyValueDisallowUsers) privacyRule).users.size();
                } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowPremium) {
                    z2 = true;
                } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowBots) {
                    bool = Boolean.TRUE;
                } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowBots) {
                    bool = Boolean.FALSE;
                } else if (z) {
                    if (privacyRule instanceof TLRPC.TL_privacyValueAllowAll) {
                        z = false;
                    } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowAll) {
                        z = true;
                    } else {
                        z = true;
                    }
                }
            }
            if (i == 12 && globalPrivacySettings != null && (disallowedGiftsSettings2 = globalPrivacySettings.disallowed_stargifts) != null && disallowedGiftsSettings2.disallow_unique_stargifts && disallowedGiftsSettings2.disallow_unlimited_stargifts && disallowedGiftsSettings2.disallow_limited_stargifts && !disallowedGiftsSettings2.disallow_premium_gifts) {
                return fg6.M0(2131746437, null);
            }
            if (i == 12 && globalPrivacySettings != null && (disallowedGiftsSettings = globalPrivacySettings.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_premium_gifts) {
                return fg6.M0(2131746438, null);
            }
            if (z) {
                if (z && i9 > 0) {
                    i2 = 3;
                    str = null;
                } else if (!z && (!z || i9 <= 0 || i8 <= 0)) {
                    if (!z && i8 <= 0) {
                        if (bool != null && bool.booleanValue()) {
                            return fg6.M0(2131746436, null);
                        }
                        return "unknown";
                    } else if (i == 3) {
                        if (i8 == 0) {
                            return fg6.M0(2131747426, null);
                        }
                        return fg6.a0(null, null, 2131747425, Integer.valueOf(i8));
                    } else if (i8 == 0) {
                        if (z2) {
                            return fg6.M0(2131748758, null);
                        }
                        if (bool != null && bool.booleanValue()) {
                            return fg6.M0(2131746436, null);
                        }
                        return fg6.M0(2131748760, null);
                    } else {
                        if (z2) {
                            i6 = 2131748757;
                        } else {
                            i6 = 2131748759;
                        }
                        return fg6.a0(null, null, i6, Integer.valueOf(i8));
                    }
                } else if (i == 3) {
                    if (i8 == 0) {
                        if (i9 == 0) {
                            return fg6.M0(2131747433, "P2PContacts");
                        }
                        return fg6.a0(null, null, 2131747432, Integer.valueOf(i9));
                    } else if (i9 != 0) {
                        return fg6.a0(null, null, 2131747431, Integer.valueOf(i9), Integer.valueOf(i8));
                    } else {
                        return fg6.a0(null, null, 2131747430, Integer.valueOf(i8));
                    }
                } else if (i8 == 0) {
                    if (i9 == 0) {
                        if (z2) {
                            return fg6.M0(2131748769, null);
                        }
                        if (bool != null && bool.booleanValue()) {
                            return fg6.M0(2131746522, null);
                        }
                        return fg6.M0(2131748773, null);
                    }
                    if (bool != null && bool.booleanValue()) {
                        i5 = 2131746521;
                    } else if (z2) {
                        i5 = 2131748768;
                    } else {
                        i5 = 2131748772;
                    }
                    return fg6.a0(null, null, i5, Integer.valueOf(i9));
                } else if (i9 != 0) {
                    if (bool != null && bool.booleanValue()) {
                        i4 = 2131746520;
                    } else if (z2) {
                        i4 = 2131748767;
                    } else {
                        i4 = 2131748771;
                    }
                    return fg6.a0(null, null, i4, Integer.valueOf(i9), Integer.valueOf(i8));
                } else {
                    if (bool != null && bool.booleanValue()) {
                        i3 = 2131746519;
                    } else if (z2) {
                        i3 = 2131748766;
                    } else {
                        i3 = 2131748770;
                    }
                    return fg6.a0(null, null, i3, Integer.valueOf(i8));
                }
            } else {
                str = null;
                i2 = 3;
            }
            if (i == i2) {
                if (i9 == 0) {
                    return fg6.M0(2131747428, str);
                }
                return fg6.a0(str, str, 2131747427, Integer.valueOf(i9));
            }
            int i13 = 2131748762;
            int i14 = 2131748763;
            if (i == 12) {
                if (i9 == 0) {
                    if (bool != null && !bool.booleanValue()) {
                        i14 = 2131746440;
                    }
                    return fg6.M0(i14, null);
                }
                if (bool != null && !bool.booleanValue()) {
                    i13 = 2131746439;
                }
                return fg6.a0(null, null, i13, Integer.valueOf(i9));
            } else if (i9 == 0) {
                return fg6.M0(2131748763, null);
            } else {
                return fg6.a0(null, null, 2131748762, Integer.valueOf(i9));
            }
        } else if (i == 3) {
            return fg6.M0(2131747426, null);
        } else {
            return fg6.M0(2131748760, null);
        }
    }

    public final void B0() {
        boolean z;
        TwoStepVerificationActivity.f0(this.d);
        boolean z2 = true;
        if (!getUserConfig().Y && this.d.has_secure_values) {
            getUserConfig().Y = true;
            getUserConfig().u(false);
            F0(true);
            return;
        }
        TL_account.Password password = this.d;
        if (password != null) {
            int i = this.emailLoginRow;
            String str = password.login_email_pattern;
            if (str != null && i == -1) {
                z = true;
            } else {
                z = false;
            }
            if (str != null || i == -1) {
                z2 = false;
            }
            if (z || z2) {
                F0(false);
                ou8 ou8Var = this.a;
                if (ou8Var != null) {
                    if (z) {
                        ou8Var.i(this.emailLoginRow);
                    } else {
                        ou8Var.r(i);
                    }
                }
            }
        }
        ou8 ou8Var2 = this.a;
        if (ou8Var2 != null) {
            ou8Var2.g(this.passwordRow);
        }
    }

    public final void C0(Context context, View view, int i) {
        String M0;
        String str;
        boolean z;
        if (view.isEnabled()) {
            if (i == this.autoDeleteMesages) {
                if (getUserConfig().q0 >= 0) {
                    presentFragment(new z70());
                }
            } else if (i == this.blockedRow) {
                presentFragment(new su8());
            } else if (i == this.s) {
                this.b0.resetFragment();
                presentFragment(this.b0);
            } else if (i == this.webSessionsRow) {
                this.c0.resetFragment();
                presentFragment(this.c0);
            } else {
                int i2 = 4;
                int i3 = 5;
                boolean z2 = true;
                if (i == this.deleteAccountRow) {
                    if (getParentActivity() != null) {
                        int i4 = getContactsController().I;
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
                        String M02 = fg6.M0(2131751552, "DeleteAccountTitle");
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M02;
                        String[] strArr = {fg6.G(1, "Months", new Object[0]), fg6.G(3, "Months", new Object[0]), fg6.G(6, "Months", new Object[0]), fg6.G(12, "Months", new Object[0]), fg6.G(18, "Months", new Object[0]), fg6.G(24, "Months", new Object[0])};
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        alertDialog$Builder.n(linearLayout);
                        for (int i5 = 0; i5 < 6; i5++) {
                            l99 l99Var = new l99(getParentActivity(), null);
                            l99Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
                            l99Var.setTag(Integer.valueOf(i5));
                            l99Var.a(svb.x0(null, svb.g7, false), svb.x0(null, svb.E5, false));
                            String str2 = strArr[i5];
                            if (i2 == i5) {
                                z = true;
                            } else {
                                z = false;
                            }
                            l99Var.b(str2, z);
                            linearLayout.addView(l99Var);
                            l99Var.setOnClickListener(new hy5(this, alertDialog$Builder, (byte) 26));
                        }
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        showDialog(wdVar);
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
                    TL_account.Password password = this.d;
                    if (password != null && (str = password.login_email_pattern) != null) {
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                        int indexOf = this.d.login_email_pattern.indexOf(42);
                        int lastIndexOf = this.d.login_email_pattern.lastIndexOf(42);
                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                            ?? obj = new Object();
                            obj.a |= 256;
                            obj.b = indexOf;
                            int i6 = lastIndexOf + 1;
                            obj.c = i6;
                            valueOf.setSpan(new kub(obj, 0), indexOf, i6, 0);
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                        wd wdVar2 = alertDialog$Builder2.a;
                        wdVar2.S = valueOf;
                        wdVar2.U = fg6.M0(2131751159, null);
                        alertDialog$Builder2.j(fg6.M0(2131752522, null), new nu8(this, (byte) 4));
                        alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                        alertDialog$Builder2.o();
                    }
                } else if (i == this.passwordRow) {
                    TL_account.Password password2 = this.d;
                    if (password2 != null) {
                        if (!TwoStepVerificationActivity.b0(password2, false)) {
                            xj.u0(getParentActivity(), fg6.M0(2131743417, "UpdateAppAlert"), true);
                        }
                        TL_account.Password password3 = this.d;
                        if (password3.has_password) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.J = this.d;
                            twoStepVerificationActivity.K = false;
                            presentFragment(twoStepVerificationActivity);
                            return;
                        }
                        if (TextUtils.isEmpty(password3.email_unconfirmed_pattern)) {
                            i3 = 6;
                        }
                        presentFragment(new lfc(i3, this.d));
                    }
                } else if (i == this.passkeysRow) {
                    if (Build.VERSION.SDK_INT >= 28 && j21.i) {
                        ArrayList arrayList = this.e;
                        if (arrayList != null && arrayList.size() > 0) {
                            presentFragment(new PasskeysActivity(this.e));
                        } else {
                            PasskeysActivity.f0(this.currentAccount, this.resourceProvider, context, true);
                        }
                    }
                } else if (i == this.passcodeRow) {
                    presentFragment(PasscodeActivity.n0());
                } else if (i == this.secretWebpageRow) {
                    if (getMessagesController().B2 == 1) {
                        getMessagesController().B2 = 0;
                    } else {
                        getMessagesController().B2 = 1;
                    }
                    qh7.e1().edit().putInt("secretWebpage2", getMessagesController().B2).commit();
                    if (view instanceof osb) {
                        osb osbVar = (osb) view;
                        if (getMessagesController().B2 != 1) {
                            z2 = false;
                        }
                        osbVar.setChecked(z2);
                    }
                } else if (i == this.contactsDeleteRow) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                        String M03 = fg6.M0(2131743889, "SyncContactsDeleteTitle");
                        wd wdVar3 = alertDialog$Builder3.a;
                        wdVar3.S = M03;
                        wdVar3.U = ul.U2(fg6.M0(2131743890, "SyncContactsDeleteText"));
                        alertDialog$Builder3.g(fg6.M0(2131752563, "Cancel"), null);
                        alertDialog$Builder3.j(fg6.M0(2131751556, "Delete"), new nu8(this, (byte) 5));
                        showDialog(wdVar3);
                        TextView textView = (TextView) wdVar3.f(-1);
                        if (textView != null) {
                            qwb.X(textView, svb.q7, null);
                        }
                    }
                } else if (i == this.contactsSuggestRow) {
                    osb osbVar2 = (osb) view;
                    if (this.W) {
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
                        String M04 = fg6.M0(2131744004, "SuggestContactsTitle");
                        wd wdVar4 = alertDialog$Builder4.a;
                        wdVar4.S = M04;
                        wdVar4.U = fg6.M0(2131744006, "SuggestContactsAlert");
                        alertDialog$Builder4.j(fg6.M0(2131748057, "MuteDisable"), new bf8(this, osbVar2, (byte) 11));
                        alertDialog$Builder4.g(fg6.M0(2131752563, "Cancel"), null);
                        showDialog(wdVar4);
                        TextView textView2 = (TextView) wdVar4.f(-1);
                        if (textView2 != null) {
                            qwb.X(textView2, svb.q7, null);
                            return;
                        }
                        return;
                    }
                    this.W = true;
                    osbVar2.setChecked(true);
                } else if (i == this.newChatsRow) {
                    boolean z3 = !this.X;
                    this.X = z3;
                    ((osb) view).setChecked(z3);
                } else if (i == this.contactsSyncRow) {
                    boolean z4 = !this.U;
                    this.U = z4;
                    if (view instanceof osb) {
                        ((osb) view).setChecked(z4);
                    }
                } else if (i == this.secretMapRow) {
                    xj.p0(getParentActivity(), this.currentAccount, new mu8(this, (byte) 0), false, null);
                } else if (i == this.paymentsClearRow) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    String M05 = fg6.M0(2131746471, "PrivacyPaymentsClearAlertTitle");
                    wd wdVar5 = alertDialog$Builder5.a;
                    wdVar5.S = M05;
                    wdVar5.U = fg6.M0(2131746472, "PrivacyPaymentsClearAlertText");
                    LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
                    linearLayout2.setOrientation(1);
                    alertDialog$Builder5.n(linearLayout2);
                    for (int i7 = 0; i7 < 2; i7++) {
                        if (i7 == 0) {
                            M0 = fg6.M0(2131746523, "PrivacyClearShipping");
                        } else {
                            M0 = fg6.M0(2131746524, "PrivacyClearPayment");
                        }
                        String str3 = M0;
                        this.a0[i7] = true;
                        ni2 ni2Var = new ni2(getParentActivity(), 1, 21, false, null);
                        ni2Var.setTag(Integer.valueOf(i7));
                        ni2Var.setBackgroundDrawable(svb.M0(false));
                        ni2Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
                        linearLayout2.addView(ni2Var, n0f.o(-1, 50));
                        ni2Var.e(str3, null, true, false, false);
                        ni2Var.setTextColor(svb.x0(null, svb.j5, false));
                        ni2Var.setOnClickListener(new gu8(this, (byte) 1));
                    }
                    alertDialog$Builder5.j(fg6.M0(2131752057, "ClearButton"), new nu8(this, (byte) 0));
                    alertDialog$Builder5.g(fg6.M0(2131752563, "Cancel"), null);
                    showDialog(wdVar5);
                    showDialog(wdVar5);
                    TextView textView3 = (TextView) wdVar5.f(-1);
                    if (textView3 != null) {
                        qwb.X(textView3, svb.q7, null);
                    }
                } else if (i == this.H) {
                    presentFragment(new r78(5, 0L, "", "", (String) null, (String) null, (String) null, (TL_account.authorizationForm) null, (TL_account.Password) null));
                } else if (i == this.I) {
                    presentFragment(new yp0());
                }
            }
        }
    }

    public final void D0() {
        if (this.a != null) {
            int i0 = this.c0.i0();
            if (this.webSessionsRow < 0 && i0 > 0) {
                F0(true);
            }
        }
    }

    public final void E0() {
        getConnectionsManager().sendRequest(new TL_account.getPassword(), new v55(this, (byte) 22), 10);
    }

    public final void F0(boolean z) {
        int i;
        this.passkeysRow = -1;
        boolean z2 = true;
        this.passwordRow = 1;
        this.autoDeleteMesages = 2;
        this.P = 4;
        this.passcodeRow = 3;
        if (getMessagesController().n4.I.f && Build.VERSION.SDK_INT >= 28 && j21.i) {
            int i2 = this.P;
            this.P = i2 + 1;
            this.passkeysRow = i2;
        }
        TL_account.Password password = this.d;
        if (password == null ? fma.h1 : password.login_email_pattern != null) {
            int i3 = this.P;
            this.P = i3 + 1;
            this.emailLoginRow = i3;
        } else {
            this.emailLoginRow = -1;
        }
        int i4 = this.P;
        this.P = i4 + 1;
        this.blockedRow = i4;
        if (password != null) {
            if (password.login_email_pattern == null) {
                z2 = false;
            }
            if (fma.h1 != z2) {
                fma.h1 = z2;
                fma.x();
            }
        }
        int i5 = this.P;
        this.s = i5;
        this.w = i5 + 1;
        this.f = i5 + 2;
        this.phoneNumberRow = i5 + 3;
        this.lastSeenRow = i5 + 4;
        this.profilePhotoRow = i5 + 5;
        this.forwardsRow = i5 + 6;
        this.P = i5 + 8;
        this.callsRow = i5 + 7;
        this.r = -1;
        if (getMessagesController().N3() && !getUserConfig().p()) {
            this.voicesRow = -1;
            this.noncontactsRow = -1;
        } else {
            int i6 = this.P;
            this.voicesRow = i6;
            this.P = i6 + 2;
            this.noncontactsRow = i6 + 1;
        }
        int i7 = this.P;
        this.birthdayRow = i7;
        this.giftsRow = i7 + 1;
        this.bioRow = i7 + 2;
        this.musicRow = i7 + 3;
        this.n = i7 + 4;
        this.P = i7 + 6;
        this.h = i7 + 5;
        if (!getMessagesController().n4.W0.f && !getUserConfig().p()) {
            this.x = -1;
            this.newChatsRow = -1;
            this.y = -1;
        } else {
            int i8 = this.P;
            this.x = i8;
            this.newChatsRow = i8 + 1;
            this.P = i8 + 3;
            this.y = i8 + 2;
        }
        int i9 = this.P;
        this.E = i9;
        this.deleteAccountRow = i9 + 1;
        this.F = i9 + 2;
        this.P = i9 + 4;
        this.G = i9 + 3;
        if (getUserConfig().Y) {
            int i10 = this.P;
            this.P = i10 + 1;
            this.H = i10;
        } else {
            this.H = -1;
        }
        int i11 = this.P;
        this.P = i11 + 1;
        this.paymentsClearRow = i11;
        if (!this.Q.isEmpty()) {
            int i12 = this.P;
            this.P = i12 + 1;
            this.I = i12;
        } else {
            this.I = -1;
        }
        SessionsActivity sessionsActivity = this.c0;
        if (sessionsActivity != null && sessionsActivity.i0() > 0) {
            int i13 = this.P;
            int i14 = i13 + 1;
            this.webSessionsRow = i13;
            i = i13 + 2;
            this.P = i;
            this.J = i14;
            this.K = -1;
        } else {
            this.webSessionsRow = -1;
            this.J = -1;
            int i15 = this.P;
            i = i15 + 1;
            this.P = i;
            this.K = i15;
        }
        this.L = i;
        this.contactsDeleteRow = i + 1;
        this.contactsSyncRow = i + 2;
        this.contactsSuggestRow = i + 3;
        this.M = i + 4;
        this.N = i + 5;
        this.secretMapRow = i + 6;
        this.secretWebpageRow = i + 7;
        this.P = i + 9;
        this.O = i + 8;
        ou8 ou8Var = this.a;
        if (ou8Var != null && z) {
            ou8Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.I6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(fg6.M0(2131746448, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 29));
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.a = new ou8(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ce9 ce9Var = new ce9(context, null);
        this.b = ce9Var;
        ce9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new rs((byte) 13, 1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutAnimation(null);
        this.b.setItemAnimator(null);
        frameLayout.addView(this.b, n0f.c(-1.0f, -1));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 19));
        xp0.c(getParentActivity(), this.currentAccount, new cn7(this, (byte) 18));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ou8 ou8Var;
        boolean z = false;
        if (i == yt7.m0) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().Y;
            if (globalPrivacySettings != null) {
                this.X = globalPrivacySettings.archive_and_mute_new_noncontact_peers;
                this.Y = globalPrivacySettings.new_noncontact_peers_require_premium;
                if ((globalPrivacySettings.flags & 32) != 0) {
                    z = true;
                }
                this.Z = z;
            }
            ou8 ou8Var2 = this.a;
            if (ou8Var2 != null) {
                ou8Var2.f();
            }
        } else if (i == yt7.i0) {
            this.a.g(this.blockedRow);
        } else if (i == yt7.s0) {
            if (objArr.length > 0) {
                this.d = (TL_account.Password) objArr[0];
                ou8 ou8Var3 = this.a;
                if (ou8Var3 != null) {
                    ou8Var3.g(this.passwordRow);
                }
            } else {
                this.d = null;
                E0();
                F0(true);
            }
        }
        if (i == yt7.x5 && (ou8Var = this.a) != null) {
            ou8Var.g(this.autoDeleteMesages);
        }
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.b, 16, new Class[]{iub.class, vj5.class, osb.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        arrayList.add(new swb(this.b, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.M6));
        arrayList.add(new swb(this.b, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.N6));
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
        getMessagesController().F0(true);
        boolean z2 = getUserConfig().V;
        this.U = z2;
        this.T = z2;
        boolean z3 = getUserConfig().W;
        this.W = z3;
        this.V = z3;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().Y;
        if (globalPrivacySettings != null) {
            this.X = globalPrivacySettings.archive_and_mute_new_noncontact_peers;
            this.Y = globalPrivacySettings.new_noncontact_peers_require_premium;
            if ((globalPrivacySettings.flags & 32) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.Z = z;
        }
        F0(true);
        E0();
        getConnectionsManager().sendRequestTyped(new TL_account.getPasskeys(), new sc((byte) 0), new hp8(this, (byte) 4));
        getNotificationCenter().b(this, yt7.m0);
        getNotificationCenter().b(this, yt7.i0);
        getNotificationCenter().b(this, yt7.s0);
        getNotificationCenter().b(this, yt7.x5);
        getUserConfig().s();
        SessionsActivity sessionsActivity = new SessionsActivity(0);
        this.b0 = sessionsActivity;
        sessionsActivity.Y = new nu8(this, (byte) 2);
        sessionsActivity.p0(false);
        SessionsActivity sessionsActivity2 = new SessionsActivity(1);
        this.c0 = sessionsActivity2;
        sessionsActivity2.Y = new nu8(this, (byte) 3);
        sessionsActivity2.p0(false);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PrivacySettingsActivity.onFragmentDestroy():void");
    }

    @Override
    public final void onResume() {
        super.onResume();
        ou8 ou8Var = this.a;
        if (ou8Var != null) {
            ou8Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final SpannableStringBuilder z0(String str) {
        if (this.d0 == null) {
            this.d0 = new SpannableString("★");
            im imVar = new im(ul.M(18.0f), ul.M(18.0f), xr8.d().f);
            imVar.setBounds(0, 0, ul.M(18.0f), ul.M(18.0f));
            this.d0.setSpan(new ImageSpan(imVar, 2), 0, this.d0.length(), 17);
        }
        return new SpannableStringBuilder(str).append((CharSequence) " \u2009").append((CharSequence) this.d0);
    }
}
