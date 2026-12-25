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
import org.telegram.tlgen.TLMethod_account_getPasskeys;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public class PrivacySettingsActivity extends org.telegram.ui.ActionBar.e implements r28 {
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
    public v39 a;
    public boolean a0;
    private int autoDeleteMesages;
    public un9 b;
    public boolean b0;
    private int bioRow;
    private int birthdayRow;
    private int blockedRow;
    public ef c;
    public boolean c0;
    private int callsRow;
    private int contactsDeleteRow;
    private int contactsSuggestRow;
    private int contactsSyncRow;
    public TL_account.Password d;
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

    public static String I0(k5 k5Var, int i) {
        String str;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        ArrayList v = h03.r(k5Var.a).v(i);
        int i7 = k5Var.a;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = h03.r(i7).b0;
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
                        TLRPC.Chat O0 = cq7.w1(i7).O0(tL_privacyValueAllowChatParticipants.chats.get(i11));
                        if (O0 != null) {
                            i8 += O0.participants_count;
                        }
                    }
                } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowChatParticipants) {
                    TLRPC.TL_privacyValueDisallowChatParticipants tL_privacyValueDisallowChatParticipants = (TLRPC.TL_privacyValueDisallowChatParticipants) privacyRule;
                    int size2 = tL_privacyValueDisallowChatParticipants.chats.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        TLRPC.Chat O02 = cq7.w1(i7).O0(tL_privacyValueDisallowChatParticipants.chats.get(i12));
                        if (O02 != null) {
                            i9 += O02.participants_count;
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
                return uo6.M0(2131746326, null);
            }
            if (i == 12 && globalPrivacySettings != null && (disallowedGiftsSettings = globalPrivacySettings.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_premium_gifts) {
                return uo6.M0(2131746327, null);
            }
            if (z) {
                if (z && i9 > 0) {
                    i2 = 3;
                    str = null;
                } else if (!z && (!z || i9 <= 0 || i8 <= 0)) {
                    if (!z && i8 <= 0) {
                        if (bool != null && bool.booleanValue()) {
                            return uo6.M0(2131746325, null);
                        }
                        return "unknown";
                    } else if (i == 3) {
                        if (i8 == 0) {
                            return uo6.M0(2131747316, null);
                        }
                        return uo6.a0(null, null, 2131747315, Integer.valueOf(i8));
                    } else if (i8 == 0) {
                        if (z2) {
                            return uo6.M0(2131748653, null);
                        }
                        if (bool != null && bool.booleanValue()) {
                            return uo6.M0(2131746325, null);
                        }
                        return uo6.M0(2131748655, null);
                    } else {
                        if (z2) {
                            i6 = 2131748652;
                        } else {
                            i6 = 2131748654;
                        }
                        return uo6.a0(null, null, i6, Integer.valueOf(i8));
                    }
                } else if (i == 3) {
                    if (i8 == 0) {
                        if (i9 == 0) {
                            return uo6.M0(2131747323, "P2PContacts");
                        }
                        return uo6.a0(null, null, 2131747322, Integer.valueOf(i9));
                    } else if (i9 != 0) {
                        return uo6.a0(null, null, 2131747321, Integer.valueOf(i9), Integer.valueOf(i8));
                    } else {
                        return uo6.a0(null, null, 2131747320, Integer.valueOf(i8));
                    }
                } else if (i8 == 0) {
                    if (i9 == 0) {
                        if (z2) {
                            return uo6.M0(2131748664, null);
                        }
                        if (bool != null && bool.booleanValue()) {
                            return uo6.M0(2131746411, null);
                        }
                        return uo6.M0(2131748668, null);
                    }
                    if (bool != null && bool.booleanValue()) {
                        i5 = 2131746410;
                    } else if (z2) {
                        i5 = 2131748663;
                    } else {
                        i5 = 2131748667;
                    }
                    return uo6.a0(null, null, i5, Integer.valueOf(i9));
                } else if (i9 != 0) {
                    if (bool != null && bool.booleanValue()) {
                        i4 = 2131746409;
                    } else if (z2) {
                        i4 = 2131748662;
                    } else {
                        i4 = 2131748666;
                    }
                    return uo6.a0(null, null, i4, Integer.valueOf(i9), Integer.valueOf(i8));
                } else {
                    if (bool != null && bool.booleanValue()) {
                        i3 = 2131746408;
                    } else if (z2) {
                        i3 = 2131748661;
                    } else {
                        i3 = 2131748665;
                    }
                    return uo6.a0(null, null, i3, Integer.valueOf(i8));
                }
            } else {
                str = null;
                i2 = 3;
            }
            if (i == i2) {
                if (i9 == 0) {
                    return uo6.M0(2131747318, str);
                }
                return uo6.a0(str, str, 2131747317, Integer.valueOf(i9));
            }
            int i13 = 2131748657;
            int i14 = 2131748658;
            if (i == 12) {
                if (i9 == 0) {
                    if (bool != null && !bool.booleanValue()) {
                        i14 = 2131746329;
                    }
                    return uo6.M0(i14, null);
                }
                if (bool != null && !bool.booleanValue()) {
                    i13 = 2131746328;
                }
                return uo6.a0(null, null, i13, Integer.valueOf(i9));
            } else if (i9 == 0) {
                return uo6.M0(2131748658, null);
            } else {
                return uo6.a0(null, null, 2131748657, Integer.valueOf(i9));
            }
        } else if (i == 3) {
            return uo6.M0(2131747316, null);
        } else {
            return uo6.M0(2131748655, null);
        }
    }

    public final SpannableStringBuilder H0(String str) {
        if (this.g0 == null) {
            this.g0 = new SpannableString("★");
            qn qnVar = new qn(cn.M(18.0f), cn.M(18.0f), e19.d().f);
            qnVar.setBounds(0, 0, cn.M(18.0f), cn.M(18.0f));
            this.g0.setSpan(new ImageSpan(qnVar, 2), 0, this.g0.length(), 17);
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
                N0(false);
                v39 v39Var = this.a;
                if (v39Var != null) {
                    if (z) {
                        v39Var.i(this.emailLoginRow);
                    } else {
                        v39Var.s(i);
                    }
                }
            }
        }
        v39 v39Var2 = this.a;
        if (v39Var2 != null) {
            v39Var2.g(this.passwordRow);
        }
    }

    public final void K0(Context context, View view, int i) {
        String M0;
        String str;
        boolean z;
        if (view.isEnabled()) {
            if (i == this.autoDeleteMesages) {
                if (getUserConfig().t0 >= 0) {
                    presentFragment(new q90());
                }
            } else if (i == this.blockedRow) {
                presentFragment(new a49());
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
                        String M02 = uo6.M0(2131751517, "DeleteAccountTitle");
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M02;
                        String[] strArr = {uo6.G(1, "Months", new Object[0]), uo6.G(3, "Months", new Object[0]), uo6.G(6, "Months", new Object[0]), uo6.G(12, "Months", new Object[0]), uo6.G(18, "Months", new Object[0]), uo6.G(24, "Months", new Object[0])};
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        alertDialog$Builder.n(linearLayout);
                        int i5 = 0;
                        while (i5 < 6) {
                            dj9 dj9Var = new dj9(getParentActivity(), null);
                            float f2 = f;
                            dj9Var.setPadding(cn.M(f), 0, cn.M(f2), 0);
                            dj9Var.setTag(Integer.valueOf(i5));
                            dj9Var.a(d7c.v0(null, d7c.a7, false), d7c.v0(null, d7c.y5, false));
                            String str2 = strArr[i5];
                            if (i2 == i5) {
                                z = true;
                            } else {
                                z = false;
                            }
                            dj9Var.b(str2, z);
                            linearLayout.addView(dj9Var);
                            dj9Var.setOnClickListener(new o46(this, alertDialog$Builder, (byte) 28));
                            i5++;
                            f = f2;
                        }
                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                        showDialog(efVar);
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
                            valueOf.setSpan(new w5c(obj, 0), indexOf, i6, 0);
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                        ef efVar2 = alertDialog$Builder2.a;
                        efVar2.V = valueOf;
                        efVar2.X = uo6.M0(2131751124, null);
                        alertDialog$Builder2.j(uo6.M0(2131752491, null), new u39(this, (byte) 4));
                        alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                        alertDialog$Builder2.o();
                    }
                } else if (i == this.passwordRow) {
                    TL_account.Password password2 = this.d;
                    if (password2 != null) {
                        if (!TwoStepVerificationActivity.i0(password2, false)) {
                            el.u0(getParentActivity(), uo6.M0(2131743269, "UpdateAppAlert"), true);
                        }
                        TL_account.Password password3 = this.d;
                        if (password3.has_password) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.H = this.d;
                            twoStepVerificationActivity.I = false;
                            presentFragment(twoStepVerificationActivity);
                            return;
                        }
                        if (TextUtils.isEmpty(password3.email_unconfirmed_pattern)) {
                            i3 = 6;
                        }
                        presentFragment(new lrc(i3, this.d));
                    }
                } else if (i == this.passkeysRow) {
                    if (Build.VERSION.SDK_INT >= 28 && e41.i) {
                        ArrayList arrayList = this.e;
                        if (arrayList != null && arrayList.size() > 0) {
                            presentFragment(new PasskeysActivity(this.e));
                        } else {
                            PasskeysActivity.m0(this.currentAccount, this.resourceProvider, context, true);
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
                    cq7.g1().edit().putInt("secretWebpage2", getMessagesController().E2).commit();
                    if (view instanceof a4c) {
                        a4c a4cVar = (a4c) view;
                        if (getMessagesController().E2 != 1) {
                            z2 = false;
                        }
                        a4cVar.setChecked(z2);
                    }
                } else if (i == this.contactsDeleteRow) {
                    if (getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                        String M03 = uo6.M0(2131743743, "SyncContactsDeleteTitle");
                        ef efVar3 = alertDialog$Builder3.a;
                        efVar3.V = M03;
                        efVar3.X = cn.W2(uo6.M0(2131743744, "SyncContactsDeleteText"));
                        alertDialog$Builder3.g(uo6.M0(2131752532, "Cancel"), null);
                        alertDialog$Builder3.j(uo6.M0(2131751521, "Delete"), new u39(this, (byte) 5));
                        showDialog(efVar3);
                        TextView textView = (TextView) efVar3.d(-1);
                        if (textView != null) {
                            f8c.X(textView, d7c.k7, null);
                        }
                    }
                } else if (i == this.contactsSuggestRow) {
                    a4c a4cVar2 = (a4c) view;
                    if (this.Z) {
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
                        String M04 = uo6.M0(2131743858, "SuggestContactsTitle");
                        ef efVar4 = alertDialog$Builder4.a;
                        efVar4.V = M04;
                        efVar4.X = uo6.M0(2131743860, "SuggestContactsAlert");
                        alertDialog$Builder4.j(uo6.M0(2131747947, "MuteDisable"), new nk8(this, a4cVar2, (byte) 15));
                        alertDialog$Builder4.g(uo6.M0(2131752532, "Cancel"), null);
                        showDialog(efVar4);
                        TextView textView2 = (TextView) efVar4.d(-1);
                        if (textView2 != null) {
                            f8c.X(textView2, d7c.k7, null);
                            return;
                        }
                        return;
                    }
                    this.Z = true;
                    a4cVar2.setChecked(true);
                } else if (i == this.newChatsRow) {
                    boolean z3 = !this.a0;
                    this.a0 = z3;
                    ((a4c) view).setChecked(z3);
                } else if (i == this.contactsSyncRow) {
                    boolean z4 = !this.X;
                    this.X = z4;
                    if (view instanceof a4c) {
                        ((a4c) view).setChecked(z4);
                    }
                } else if (i == this.secretMapRow) {
                    el.p0(getParentActivity(), this.currentAccount, new t39(this, (byte) 0), false, null);
                } else if (i == this.paymentsClearRow) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    String M05 = uo6.M0(2131746360, "PrivacyPaymentsClearAlertTitle");
                    ef efVar5 = alertDialog$Builder5.a;
                    efVar5.V = M05;
                    efVar5.X = uo6.M0(2131746361, "PrivacyPaymentsClearAlertText");
                    LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
                    linearLayout2.setOrientation(1);
                    alertDialog$Builder5.n(linearLayout2);
                    for (int i7 = 0; i7 < 2; i7++) {
                        if (i7 == 0) {
                            M0 = uo6.M0(2131746412, "PrivacyClearShipping");
                        } else {
                            M0 = uo6.M0(2131746413, "PrivacyClearPayment");
                        }
                        String str3 = M0;
                        this.d0[i7] = true;
                        hl2 hl2Var = new hl2(1, 21, null, getParentActivity(), false);
                        hl2Var.setTag(Integer.valueOf(i7));
                        hl2Var.setBackgroundDrawable(d7c.L0(false));
                        hl2Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                        linearLayout2.addView(hl2Var, eff.o(-1, 50));
                        hl2Var.e(str3, null, true, false, false);
                        hl2Var.setTextColor(d7c.v0(null, d7c.d5, false));
                        hl2Var.setOnClickListener(new uy8(this, (byte) 7));
                    }
                    alertDialog$Builder5.j(uo6.M0(2131752022, "ClearButton"), new u39(this, (byte) 0));
                    alertDialog$Builder5.g(uo6.M0(2131752532, "Cancel"), null);
                    showDialog(efVar5);
                    showDialog(efVar5);
                    TextView textView3 = (TextView) efVar5.d(-1);
                    if (textView3 != null) {
                        f8c.X(textView3, d7c.k7, null);
                    }
                } else if (i == this.K) {
                    presentFragment(new wg8(5, 0L, "", "", (String) null, (String) null, (String) null, (TL_account.authorizationForm) null, (TL_account.Password) null));
                } else if (i == this.L) {
                    presentFragment(new tr0());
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
        getConnectionsManager().sendRequest(new TLMethod_account_getPassword(), new qk5(this, (byte) 20), 10);
    }

    public final void N0(boolean z) {
        int i;
        this.passkeysRow = -1;
        boolean z2 = true;
        this.passwordRow = 1;
        this.autoDeleteMesages = 2;
        this.S = 4;
        this.passcodeRow = 3;
        if (getMessagesController().r4.N.f && Build.VERSION.SDK_INT >= 28 && e41.i) {
            int i2 = this.S;
            this.S = i2 + 1;
            this.passkeysRow = i2;
        }
        TL_account.Password password = this.d;
        if (password == null ? xwa.i1 : password.login_email_pattern != null) {
            int i3 = this.S;
            this.S = i3 + 1;
            this.emailLoginRow = i3;
        } else {
            this.emailLoginRow = -1;
        }
        int i4 = this.S;
        this.S = i4 + 1;
        this.blockedRow = i4;
        if (password != null) {
            if (password.login_email_pattern == null) {
                z2 = false;
            }
            if (xwa.i1 != z2) {
                xwa.i1 = z2;
                xwa.z();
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
        if (getMessagesController().S3() && !getUserConfig().p()) {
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
        if (!getMessagesController().r4.a1.f && !getUserConfig().p()) {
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
        v39 v39Var = this.a;
        if (v39Var != null && z) {
            v39Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(uo6.M0(2131746337, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 29));
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.a = new v39(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new au((byte) 13, 1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutAnimation(null);
        this.b.setItemAnimator(null);
        frameLayout.addView(this.b, eff.c(-1.0f, -1));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 19));
        sr0.c(getParentActivity(), this.currentAccount, new bi7(this, (byte) 20));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        v39 v39Var;
        boolean z = false;
        if (i == v28.m0) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().b0;
            if (globalPrivacySettings != null) {
                this.a0 = globalPrivacySettings.archive_and_mute_new_noncontact_peers;
                this.b0 = globalPrivacySettings.new_noncontact_peers_require_premium;
                if ((globalPrivacySettings.flags & 32) != 0) {
                    z = true;
                }
                this.c0 = z;
            }
            v39 v39Var2 = this.a;
            if (v39Var2 != null) {
                v39Var2.f();
            }
        } else if (i == v28.i0) {
            this.a.g(this.blockedRow);
        } else if (i == v28.s0) {
            if (objArr.length > 0) {
                this.d = (TL_account.Password) objArr[0];
                v39 v39Var3 = this.a;
                if (v39Var3 != null) {
                    v39Var3.g(this.passwordRow);
                }
            } else {
                this.d = null;
                M0();
                N0(true);
            }
        }
        if (i == v28.B5 && (v39Var = this.a) != null) {
            v39Var.g(this.autoDeleteMesages);
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.b, 16, new Class[]{u5c.class, tr5.class, a4c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.G6));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.H6));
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
        TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().b0;
        if (globalPrivacySettings != null) {
            this.a0 = globalPrivacySettings.archive_and_mute_new_noncontact_peers;
            this.b0 = globalPrivacySettings.new_noncontact_peers_require_premium;
            if ((globalPrivacySettings.flags & 32) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.c0 = z;
        }
        N0(true);
        M0();
        getConnectionsManager().sendRequestTyped(new TLMethod_account_getPasskeys(), new oc((byte) 0), new my8(this, (byte) 4));
        getNotificationCenter().b(this, v28.m0);
        getNotificationCenter().b(this, v28.i0);
        getNotificationCenter().b(this, v28.s0);
        getNotificationCenter().b(this, v28.B5);
        getUserConfig().s();
        SessionsActivity sessionsActivity = new SessionsActivity(0);
        this.e0 = sessionsActivity;
        sessionsActivity.b0 = new u39(this, (byte) 2);
        sessionsActivity.x0(false);
        SessionsActivity sessionsActivity2 = new SessionsActivity(1);
        this.f0 = sessionsActivity2;
        sessionsActivity2.b0 = new u39(this, (byte) 3);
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
        v39 v39Var = this.a;
        if (v39Var != null) {
            v39Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
