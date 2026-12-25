package org.telegram.ui;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBirthday;
import org.telegram.tlgen.TLMethod_account_updatePersonalChannel;
import org.telegram.tlgen.TLMethod_account_updateProfile;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public class UserInfoActivity extends ltc implements r28 {
    public String I;
    public String J;
    public String K;
    public TL_account.TL_birthday L;
    public long M;
    public TL_account.TL_birthday N;
    public TLRPC.Chat O;
    public boolean P;
    public boolean Q;
    public boolean S;
    public int addAccountRow;
    public int bioRow;
    public int birthdayRow;
    public int channelRow;
    public bvc e;
    public bvc f;
    public int firstNameRow;
    public bvc h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public y3b x;
    public za y;
    public int n = Integer.MIN_VALUE;
    public ArrayList w = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final cvc R = new cvc(this.currentAccount);
    public boolean T = false;
    public int U = -4;

    public static String k0(TL_account.TL_birthday tL_birthday) {
        if (tL_birthday == null) {
            return "—";
        }
        if ((tL_birthday.flags & 1) != 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(1, tL_birthday.year);
            calendar.set(2, tL_birthday.month - 1);
            calendar.set(5, tL_birthday.day);
            return uo6.D0().n0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(2, tL_birthday.month - 1);
        calendar2.set(5, tL_birthday.day);
        return uo6.D0().p0().format(calendar2.getTimeInMillis());
    }

    public static boolean l0(TL_account.TL_birthday tL_birthday, TL_account.TL_birthday tL_birthday2) {
        boolean z;
        boolean z2;
        if (tL_birthday == null) {
            z = true;
        } else {
            z = false;
        }
        if (tL_birthday2 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2 || (tL_birthday != null && (tL_birthday.day != tL_birthday2.day || tL_birthday.month != tL_birthday2.month || tL_birthday.year != tL_birthday2.year))) {
            return false;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        ax2 ax2Var;
        setHasOwnBackground(true);
        bvc bvcVar = new bvc(this, context, uo6.M0(2131751151, null), this.resourceProvider, (byte) 0);
        this.e = bvcVar;
        bvcVar.setDivider(true);
        bvc bvcVar2 = this.e;
        bvcVar2.getClass();
        bvcVar2.d(new cb2(bvcVar2, (byte) 1));
        bvc bvcVar3 = new bvc(this, context, uo6.M0(2131751149, null), this.resourceProvider, (byte) 1);
        this.f = bvcVar3;
        bvcVar3.d(new cb2(bvcVar3, (byte) 1));
        String M0 = uo6.M0(2131751177, null);
        cq7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        ht htVar = messagesController.r4;
        if (p) {
            ax2Var = htVar.A1;
        } else {
            ax2Var = htVar.z1;
        }
        bvc bvcVar4 = new bvc(this, context, M0, ax2Var.f(), this.resourceProvider);
        this.h = bvcVar4;
        bvcVar4.setShowLimitWhenEmpty(true);
        q0();
        this.r = cn.R2(uo6.M0(2131751176, null), -1, 0, new zuc(this, (byte) 0), null);
        super.createView(context);
        za zaVar = this.a;
        this.y = zaVar;
        zaVar.z1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 26));
        this.x = this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
        m0(false);
        p0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<TL_account.TL_connectedBot> arrayList;
        if (i == v28.G0) {
            p0();
        } else if (i == 2) {
            za zaVar = this.y;
            if (zaVar != null) {
                zaVar.j3.O(true);
            }
        } else if (i == v28.m0) {
            q0();
            za zaVar2 = this.y;
            if (zaVar2 != null) {
                zaVar2.j3.O(true);
            }
        } else if (i == v28.h4) {
            TL_account.connectedBots connectedbots = w61.a(this.currentAccount).c;
            if (connectedbots == null || (arrayList = connectedbots.connected_bots) == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            za zaVar3 = this.y;
            if (zaVar3 != null) {
                zaVar3.j3.O(true);
            }
        }
    }

    @Override
    public final void g0(ArrayList arrayList, jtc jtcVar) {
        ArrayList arrayList2;
        boolean z;
        int i;
        String str;
        ArrayList v;
        this.addAccountRow = -1;
        this.numberRow = -1;
        ArrayList arrayList3 = this.H;
        arrayList3.clear();
        for (int i2 = 0; i2 < 4; i2++) {
            if (yuc.h(i2).o() && this.currentAccount != i2) {
                arrayList3.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList3, new zea((byte) 22));
        arrayList.add(yrc.v(uo6.M0(2131751147, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(yrc.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(yrc.k(this.f));
        arrayList.add(yrc.D(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(yrc.k(this.h));
        arrayList.add(yrc.E(this.r));
        TLRPC.User f = getUserConfig().f();
        arrayList.add(yrc.v(uo6.M0(2131751256, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(nta.i(7, -11154873, -14175180, 2131232731, bxb.k(new StringBuilder("+"), f.phone, an8.g()), uo6.M0(2131743709, null), null));
        }
        this.usernameRow = arrayList.size();
        if (lvc.p(f) != null) {
            arrayList.add(nta.i(8, -1007845, -1996271, 2131231104, "@" + lvc.p(f), uo6.M0(2131743123, null), null));
        } else {
            arrayList.add(nta.i(8, -1007845, -1996271, 2131231104, uo6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        TL_account.TL_birthday tL_birthday = this.N;
        if (tL_birthday != null) {
            arrayList.add(nta.i(9, -14899731, -15431455, 2131231088, k0(tL_birthday), uo6.M0(2131751726, null), null));
        } else {
            arrayList.add(nta.i(9, -14899731, -15431455, 2131231088, uo6.M0(2131754457, null), null, null));
        }
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = uo6.M0(2131751164, null);
            if (!v.isEmpty()) {
                int i3 = 0;
                while (true) {
                    if (i3 >= v.size()) {
                        break;
                    } else if (v.get(i3) instanceof TLRPC.TL_privacyValueAllowContacts) {
                        M0 = uo6.M0(2131751164, null);
                        break;
                    } else {
                        if ((v.get(i3) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i3) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                            M0 = uo6.M0(2131751165, null);
                        }
                        i3++;
                    }
                }
            }
            this.s = cn.H2(cn.R2(M0, -1, 0, new zuc(this, (byte) 2), null), true);
        }
        arrayList.add(yrc.E(this.s));
        this.channelRow = arrayList.size();
        if (this.O == null) {
            arrayList.add(nta.i(3, -1007845, -1996271, 2131232162, uo6.M0(2131751154, null), null, uo6.M0(2131751159, null)));
        } else {
            arrayList.add(nta.i(3, -1007845, -1996271, 2131232162, uo6.M0(2131751154, null), this.O.title, null));
        }
        if (this.P) {
            arrayList.add(nta.i(4, -881871, -1940716, 2131231154, uo6.M0(2131751150, null), null, null));
        }
        if (this.Q) {
            arrayList.add(nta.i(5, -765355, -2148011, 2131231135, uo6.M0(2131751148, null), null, null));
        }
        ArrayList arrayList4 = this.w;
        if (arrayList4 != null && !arrayList4.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList5 = this.w;
            int size = arrayList5.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList5.get(i4);
                i4++;
                ArrayList arrayList6 = arrayList3;
                TLRPC.User b2 = cq7.w1(this.currentAccount).b2(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                if (b2 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(lvc.r(b2));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(nta.i(6, -3903756, -6335009, 2131232599, uo6.M0(2131751153, null), sb, null));
        } else {
            arrayList2 = arrayList3;
            arrayList.add(nta.i(6, -3903756, -6335009, 2131232599, w3c.b(uo6.M0(2131751153, null)), null, null));
        }
        arrayList.add(yrc.D(-3, uo6.M0(2131751152, null)));
        if (yuc.c() < 4) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = uo6.M0(2131754477, null);
            int i5 = dvc.b;
            yrc M = yrc.M(dvc.class);
            M.d = 10;
            M.k = 2131232506;
            M.m = M02;
            M.n = null;
            M.A = 0;
            M.r = true;
            arrayList.add(M);
        }
        if (!arrayList2.isEmpty()) {
            if (!z) {
                arrayList.add(yrc.v(uo6.M0(2131745048, null)));
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                int intValue = ((Integer) arrayList2.get(i6)).intValue();
                int i7 = lta.b;
                yrc M2 = yrc.M(lta.class);
                M2.d = i6;
                M2.A = intValue;
                arrayList.add(M2);
            }
            if (!yuc.n()) {
                int i8 = 5;
                if (yuc.n()) {
                    i = 5;
                } else {
                    i = 3;
                }
                int max = Math.max(0, i - yuc.c());
                if (max > 0) {
                    str = uo6.H(',', "AddAccountInfo1", max).concat(" ");
                } else {
                    str = "";
                }
                if (!yuc.n()) {
                    i8 = 3;
                }
                arrayList.add(yrc.E(TextUtils.concat(str, cn.R2(uo6.H(',', "AddAccountInfo2", i8), -1, 0, new zuc(this, (byte) 3), null))));
            } else {
                arrayList.add(yrc.E(null));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = uo6.M0(2131748382, null);
        int i9 = dvc.b;
        yrc M3 = yrc.M(dvc.class);
        M3.d = 11;
        M3.k = 2131232210;
        M3.m = M03;
        M3.n = null;
        M3.A = 0;
        M3.s = true;
        arrayList.add(M3);
        arrayList.add(yrc.D(-4, null));
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final CharSequence h0() {
        return uo6.M0(2131751257, null);
    }

    @Override
    public final void i0(yrc yrcVar, View view) {
        boolean z;
        long j;
        int i = 0;
        Integer num = null;
        if (yrcVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!yuc.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!yuc.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new bv6(num.intValue()));
            } else if (!yuc.n()) {
                showDialog(new ph6(7, this.currentAccount, null, getParentActivity(), this));
            }
        } else if (yrcVar.J(lta.class)) {
            int i3 = yrcVar.A;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i3);
            }
        } else {
            int i4 = yrcVar.d;
            if (i4 != 1 && i4 != 9) {
                if (i4 == 2) {
                    this.N = null;
                    za zaVar = this.y;
                    if (zaVar != null) {
                        zaVar.j3.O(true);
                    }
                    m0(true);
                    return;
                } else if (i4 == 3) {
                    TLRPC.Chat chat = this.O;
                    if (chat == null) {
                        j = 0;
                    } else {
                        j = chat.id;
                    }
                    presentFragment(new ql2(this.R, j, new avc(this, (byte) 1)));
                    return;
                } else if (i4 == 5) {
                    presentFragment(new aq6());
                    return;
                } else if (i4 == 4) {
                    presentFragment(new o98());
                    return;
                } else if (i4 == 6) {
                    presentFragment(new bl2());
                    return;
                } else if (i4 == 7) {
                    presentFragment(new x8(3));
                    return;
                } else if (i4 == 8) {
                    presentFragment(new yh1(null));
                    return;
                } else if (i4 == 11) {
                    presentFragment(new org.telegram.ui.ActionBar.e(null));
                    return;
                } else {
                    return;
                }
            }
            Activity parentActivity = getParentActivity();
            String M0 = uo6.M0(2131751161, null);
            String M02 = uo6.M0(2131751166, null);
            TL_account.TL_birthday tL_birthday = this.N;
            avc avcVar = new avc(this, (byte) 0);
            if (tL_birthday != null) {
                z = true;
            } else {
                z = false;
            }
            showDialog((h01) el.l(parentActivity, M0, M02, tL_birthday, avcVar, null, false, z, getResourceProvider()).b);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(yrc yrcVar, View view) {
        return false;
    }

    public final void m0(boolean z) {
        boolean z2;
        long j;
        if (this.x == null) {
            return;
        }
        String str = this.I;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (TextUtils.equals(str, this.e.getText().toString())) {
            String str3 = this.J;
            if (str3 == null) {
                str3 = "";
            }
            if (TextUtils.equals(str3, this.f.getText().toString())) {
                String str4 = this.K;
                if (str4 != null) {
                    str2 = str4;
                }
                if (TextUtils.equals(str2, this.h.getText().toString()) && l0(this.L, this.N)) {
                    long j2 = this.M;
                    TLRPC.Chat chat = this.O;
                    if (chat != null) {
                        j = chat.id;
                    } else {
                        j = 0;
                    }
                    if (j2 == j) {
                        z2 = false;
                        this.x.a(z2, z);
                    }
                }
            }
        }
        z2 = true;
        this.x.a(z2, z);
    }

    public final void n0(TLRPC.TL_error tL_error, TLMethod tLMethod, TL_account.TL_birthday tL_birthday, TLRPC.UserFull userFull, TLObject tLObject, int[] iArr, ArrayList arrayList) {
        String str;
        if (tL_error != null) {
            this.x.b(false);
            boolean z = tLMethod instanceof TLMethod_account_updateBirthday;
            if (z && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                    String M0 = uo6.M0(2131746418, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = uo6.M0(2131746419, null);
                    alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                    showDialog(efVar);
                }
            } else {
                b61.e0(tL_error);
            }
            if (z) {
                int i = userFull.flags;
                if (tL_birthday != null) {
                    userFull.flags = i | 32;
                } else {
                    userFull.flags = i & (-33);
                }
                userFull.birthday = tL_birthday;
                getMessagesStorage().p2(userFull, false);
            }
        } else if (tLObject instanceof TLRPC.TL_boolFalse) {
            this.x.b(false);
            bxb.v(null, 2131743328, b61.b0(this), null);
        } else {
            this.T = true;
            int i2 = iArr[0] + 1;
            iArr[0] = i2;
            if (i2 == arrayList.size()) {
                finishFragment();
            }
        }
    }

    public final void o0(boolean z) {
        long j;
        int i;
        if (!this.x.y.f) {
            if (z && TextUtils.isEmpty(this.e.getText())) {
                sz0.APP_ERROR.a();
                bvc bvcVar = this.e;
                int i2 = -this.U;
                this.U = i2;
                cn.E3(i2, bvcVar, null);
                return;
            }
            this.x.b(true);
            TLRPC.User f = getUserConfig().f();
            TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
            if (f != null && c2 != null) {
                ArrayList arrayList = new ArrayList();
                if (!TextUtils.isEmpty(this.e.getText()) && (!TextUtils.equals(this.I, this.e.getText().toString()) || !TextUtils.equals(this.J, this.f.getText().toString()) || !TextUtils.equals(this.K, this.h.getText().toString()))) {
                    TLMethod_account_updateProfile tLMethod_account_updateProfile = new TLMethod_account_updateProfile();
                    String charSequence = this.e.getText().toString();
                    f.first_name = charSequence;
                    tLMethod_account_updateProfile.first_name = charSequence;
                    String charSequence2 = this.f.getText().toString();
                    f.last_name = charSequence2;
                    tLMethod_account_updateProfile.last_name = charSequence2;
                    String charSequence3 = this.h.getText().toString();
                    c2.about = charSequence3;
                    tLMethod_account_updateProfile.about = charSequence3;
                    boolean isEmpty = TextUtils.isEmpty(charSequence3);
                    int i3 = c2.flags;
                    if (isEmpty) {
                        i = i3 & (-3);
                    } else {
                        i = i3 | 2;
                    }
                    c2.flags = i;
                    arrayList.add(tLMethod_account_updateProfile);
                }
                TL_account.TL_birthday tL_birthday = c2.birthday;
                if (!l0(this.L, this.N)) {
                    TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                    TL_account.TL_birthday tL_birthday2 = this.N;
                    int i4 = c2.flags2;
                    if (tL_birthday2 != null) {
                        c2.flags2 = i4 | 32;
                        c2.birthday = tL_birthday2;
                        tLMethod_account_updateBirthday.birthday = tL_birthday2;
                    } else {
                        c2.flags2 = i4 & (-33);
                        c2.birthday = null;
                    }
                    arrayList.add(tLMethod_account_updateBirthday);
                    getMessagesController().n2();
                    v28.f(this.currentAccount).k(v28.p5, new Object[0]);
                }
                long j2 = this.M;
                TLRPC.Chat chat = this.O;
                if (chat != null) {
                    j = chat.id;
                } else {
                    j = 0;
                }
                if (j2 != j) {
                    TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                    tLMethod_account_updatePersonalChannel.channel = cq7.k1(this.O);
                    TLRPC.Chat chat2 = this.O;
                    int i5 = c2.flags;
                    if (chat2 != null) {
                        c2.flags = i5 | 64;
                        long j3 = c2.personal_channel_id;
                        long j4 = chat2.id;
                        if (j3 != j4) {
                            c2.personal_channel_message = 0;
                        }
                        c2.personal_channel_id = j4;
                    } else {
                        c2.flags = i5 & (-65);
                        c2.personal_channel_message = 0;
                        c2.personal_channel_id = 0L;
                    }
                    arrayList.add(tLMethod_account_updatePersonalChannel);
                }
                if (arrayList.isEmpty()) {
                    finishFragment();
                    return;
                }
                int[] iArr = {0};
                int i6 = 0;
                while (i6 < arrayList.size()) {
                    TLMethod<?> tLMethod = (TLMethod) arrayList.get(i6);
                    UserInfoActivity userInfoActivity = this;
                    this.getConnectionsManager().sendRequest(tLMethod, new kq0(userInfoActivity, tLMethod, tL_birthday, c2, iArr, arrayList, (byte) 8), 1024);
                    i6++;
                    this = userInfoActivity;
                }
                UserInfoActivity userInfoActivity2 = this;
                userInfoActivity2.getMessagesStorage().p2(c2, false);
                userInfoActivity2.getUserConfig().u(true);
                v28.f(userInfoActivity2.currentAccount).k(v28.l0, new Object[0]);
                v28 f2 = v28.f(userInfoActivity2.currentAccount);
                int i7 = cq7.A5;
                f2.k(2, 1);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v28.G0);
        getNotificationCenter().b(this, v28.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, v28.h4);
        getContactsController().D(false);
        w61.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.G0);
        getNotificationCenter().n(this, v28.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v28.h4);
        super.onFragmentDestroy();
        if (!this.T) {
            o0(false);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        cvc cvcVar = this.R;
        cvcVar.b = false;
        cvcVar.e.add(new zuc(this, (byte) 1));
        if (!cvcVar.b && !cvcVar.c) {
            cvcVar.c = true;
            TLMethod_channels_getAdminedPublicChannels tLMethod_channels_getAdminedPublicChannels = new TLMethod_channels_getAdminedPublicChannels();
            tLMethod_channels_getAdminedPublicChannels.for_personal = true;
            ConnectionsManager.getInstance(cvcVar.a).sendRequest(tLMethod_channels_getAdminedPublicChannels, new aja(cvcVar, (byte) 21));
        }
        this.s = null;
        za zaVar = this.y;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
    }

    public final void p0() {
        boolean z;
        jtc jtcVar;
        if (!this.S) {
            TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
            if (c2 == null) {
                getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
                return;
            }
            TLRPC.User user = c2.user;
            if (user == null) {
                user = getUserConfig().f();
            }
            if (user == null) {
                return;
            }
            bvc bvcVar = this.e;
            String str = user.first_name;
            this.I = str;
            bvcVar.setText(str);
            bvc bvcVar2 = this.f;
            String str2 = user.last_name;
            this.J = str2;
            bvcVar2.setText(str2);
            bvc bvcVar3 = this.h;
            String str3 = c2.about;
            this.K = str3;
            bvcVar3.setText(str3);
            TL_account.TL_birthday tL_birthday = c2.birthday;
            this.L = tL_birthday;
            this.N = tL_birthday;
            if ((c2.flags2 & 64) != 0) {
                this.M = c2.personal_channel_id;
                this.O = getMessagesController().O0(Long.valueOf(this.M));
            } else {
                this.M = 0L;
                this.O = null;
            }
            boolean z2 = false;
            if (c2.business_work_hours != null) {
                z = true;
            } else {
                z = false;
            }
            this.P = z;
            if (c2.business_location != null) {
                z2 = true;
            }
            this.Q = z2;
            m0(true);
            za zaVar = this.y;
            if (zaVar != null && (jtcVar = zaVar.j3) != null) {
                jtcVar.O(true);
            }
            this.S = true;
        }
    }

    public final void q0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UserInfoActivity.q0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
