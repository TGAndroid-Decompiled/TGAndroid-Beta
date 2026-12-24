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
public class UserInfoActivity extends lmc implements tw7 {
    public String F;
    public String G;
    public String H;
    public TL_account.TL_birthday I;
    public long J;
    public TL_account.TL_birthday K;
    public TLRPC.Chat L;
    public boolean M;
    public boolean N;
    public boolean P;
    public int addAccountRow;
    public int bioRow;
    public int birthdayRow;
    public int channelRow;
    public coc e;
    public coc f;
    public int firstNameRow;
    public coc h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public gxa x;
    public za y;
    public int n = Integer.MIN_VALUE;
    public ArrayList w = new ArrayList();
    public final ArrayList E = new ArrayList();
    public final doc O = new doc(this.currentAccount);
    public boolean Q = false;
    public int R = -4;

    public static String d0(TL_account.TL_birthday tL_birthday) {
        if (tL_birthday == null) {
            return "—";
        }
        if ((tL_birthday.flags & 1) != 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(1, tL_birthday.year);
            calendar.set(2, tL_birthday.month - 1);
            calendar.set(5, tL_birthday.day);
            return wi6.D0().n0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(2, tL_birthday.month - 1);
        calendar2.set(5, tL_birthday.day);
        return wi6.D0().p0().format(calendar2.getTimeInMillis());
    }

    public static boolean e0(TL_account.TL_birthday tL_birthday, TL_account.TL_birthday tL_birthday2) {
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
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        ArrayList arrayList2;
        boolean z;
        int i;
        String str;
        ArrayList v;
        this.addAccountRow = -1;
        this.numberRow = -1;
        ArrayList arrayList3 = this.E;
        arrayList3.clear();
        for (int i2 = 0; i2 < 4; i2++) {
            if (znc.h(i2).o() && this.currentAccount != i2) {
                arrayList3.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList3, new jla((byte) 20));
        arrayList.add(ykc.v(wi6.M0(2131751180, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(ykc.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(ykc.k(this.f));
        arrayList.add(ykc.D(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(ykc.k(this.h));
        arrayList.add(ykc.E(this.r));
        TLRPC.User f = getUserConfig().f();
        arrayList.add(ykc.v(wi6.M0(2131751289, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(xma.i(7, -11154873, -14175180, 2131232730, m0c.k(new StringBuilder("+"), f.phone, mh8.g()), wi6.M0(2131743737, null), null));
        }
        this.usernameRow = arrayList.size();
        if (moc.p(f) != null) {
            arrayList.add(xma.i(8, -1007845, -1996271, 2131231103, "@" + moc.p(f), wi6.M0(2131743151, null), null));
        } else {
            arrayList.add(xma.i(8, -1007845, -1996271, 2131231103, wi6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        TL_account.TL_birthday tL_birthday = this.K;
        if (tL_birthday != null) {
            arrayList.add(xma.i(9, -14899731, -15431455, 2131231087, d0(tL_birthday), wi6.M0(2131751759, null), null));
        } else {
            arrayList.add(xma.i(9, -14899731, -15431455, 2131231087, wi6.M0(2131754457, null), null, null));
        }
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = wi6.M0(2131751197, null);
            if (!v.isEmpty()) {
                int i3 = 0;
                while (true) {
                    if (i3 >= v.size()) {
                        break;
                    } else if (v.get(i3) instanceof TLRPC.TL_privacyValueAllowContacts) {
                        M0 = wi6.M0(2131751197, null);
                        break;
                    } else {
                        if ((v.get(i3) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i3) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                            M0 = wi6.M0(2131751198, null);
                        }
                        i3++;
                    }
                }
            }
            this.s = bm.H2(bm.R2(M0, -1, 0, new aoc(this, (byte) 2), null), true);
        }
        arrayList.add(ykc.E(this.s));
        this.channelRow = arrayList.size();
        if (this.L == null) {
            arrayList.add(xma.i(3, -1007845, -1996271, 2131232161, wi6.M0(2131751187, null), null, wi6.M0(2131751192, null)));
        } else {
            arrayList.add(xma.i(3, -1007845, -1996271, 2131232161, wi6.M0(2131751187, null), this.L.title, null));
        }
        if (this.M) {
            arrayList.add(xma.i(4, -881871, -1940716, 2131231153, wi6.M0(2131751183, null), null, null));
        }
        if (this.N) {
            arrayList.add(xma.i(5, -765355, -2148011, 2131231134, wi6.M0(2131751181, null), null, null));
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
                TLRPC.User Z1 = pk7.u1(this.currentAccount).Z1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                if (Z1 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(moc.r(Z1));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(xma.i(6, -3903756, -6335009, 2131232598, wi6.M0(2131751186, null), sb, null));
        } else {
            arrayList2 = arrayList3;
            arrayList.add(xma.i(6, -3903756, -6335009, 2131232598, gxb.b(wi6.M0(2131751186, null)), null, null));
        }
        arrayList.add(ykc.D(-3, wi6.M0(2131751185, null)));
        if (znc.c() < 4) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = wi6.M0(2131754477, null);
            int i5 = eoc.b;
            ykc M = ykc.M(eoc.class);
            M.d = 10;
            M.k = 2131232505;
            M.m = M02;
            M.n = null;
            M.A = 0;
            M.r = true;
            arrayList.add(M);
        }
        if (!arrayList2.isEmpty()) {
            if (!z) {
                arrayList.add(ykc.v(wi6.M0(2131745076, null)));
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                int intValue = ((Integer) arrayList2.get(i6)).intValue();
                int i7 = vma.b;
                ykc M2 = ykc.M(vma.class);
                M2.d = i6;
                M2.A = intValue;
                arrayList.add(M2);
            }
            if (!znc.n()) {
                int i8 = 5;
                if (znc.n()) {
                    i = 5;
                } else {
                    i = 3;
                }
                int max = Math.max(0, i - znc.c());
                if (max > 0) {
                    str = wi6.H(',', "AddAccountInfo1", max).concat(" ");
                } else {
                    str = "";
                }
                if (!znc.n()) {
                    i8 = 3;
                }
                arrayList.add(ykc.E(TextUtils.concat(str, bm.R2(wi6.H(',', "AddAccountInfo2", i8), -1, 0, new aoc(this, (byte) 3), null))));
            } else {
                arrayList.add(ykc.E(null));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = wi6.M0(2131748412, null);
        int i9 = eoc.b;
        ykc M3 = ykc.M(eoc.class);
        M3.d = 11;
        M3.k = 2131232209;
        M3.m = M03;
        M3.n = null;
        M3.A = 0;
        M3.s = true;
        arrayList.add(M3);
        arrayList.add(ykc.D(-4, null));
    }

    @Override
    public final CharSequence a0() {
        return wi6.M0(2131751290, null);
    }

    @Override
    public final void b0(ykc ykcVar, View view) {
        boolean z;
        long j;
        int i = 0;
        Integer num = null;
        if (ykcVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!znc.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!znc.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new cp6(num.intValue()));
            } else if (!znc.n()) {
                showDialog(new qb6(7, this.currentAccount, null, getParentActivity(), this));
            }
        } else if (ykcVar.J(vma.class)) {
            int i3 = ykcVar.A;
            LaunchActivity launchActivity = LaunchActivity.L1;
            if (launchActivity != null) {
                launchActivity.P0(i3);
            }
        } else {
            int i4 = ykcVar.d;
            if (i4 != 1 && i4 != 9) {
                if (i4 == 2) {
                    this.K = null;
                    za zaVar = this.y;
                    if (zaVar != null) {
                        zaVar.g3.O(true);
                    }
                    f0(true);
                    return;
                } else if (i4 == 3) {
                    TLRPC.Chat chat = this.L;
                    if (chat == null) {
                        j = 0;
                    } else {
                        j = chat.id;
                    }
                    presentFragment(new mj2(this.O, j, new boc(this, (byte) 1)));
                    return;
                } else if (i4 == 5) {
                    presentFragment(new bk6());
                    return;
                } else if (i4 == 4) {
                    presentFragment(new y38());
                    return;
                } else if (i4 == 6) {
                    presentFragment(new wi2());
                    return;
                } else if (i4 == 7) {
                    presentFragment(new x8(3));
                    return;
                } else if (i4 == 8) {
                    presentFragment(new fg1(null));
                    return;
                } else if (i4 == 11) {
                    presentFragment(new org.telegram.ui.ActionBar.e(null));
                    return;
                } else {
                    return;
                }
            }
            Activity parentActivity = getParentActivity();
            String M0 = wi6.M0(2131751194, null);
            String M02 = wi6.M0(2131751199, null);
            TL_account.TL_birthday tL_birthday = this.K;
            boc bocVar = new boc(this, (byte) 0);
            if (tL_birthday != null) {
                z = true;
            } else {
                z = false;
            }
            showDialog((ry0) dk.l(parentActivity, M0, M02, tL_birthday, bocVar, null, false, z, getResourceProvider()).b);
        }
    }

    @Override
    public final boolean c0(ykc ykcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        qu2 qu2Var;
        setHasOwnBackground(true);
        coc cocVar = new coc(this, context, wi6.M0(2131751184, null), this.resourceProvider, (byte) 0);
        this.e = cocVar;
        cocVar.setDivider(true);
        coc cocVar2 = this.e;
        cocVar2.getClass();
        cocVar2.d(new z82(cocVar2, (byte) 1));
        coc cocVar3 = new coc(this, context, wi6.M0(2131751182, null), this.resourceProvider, (byte) 1);
        this.f = cocVar3;
        cocVar3.d(new z82(cocVar3, (byte) 1));
        String M0 = wi6.M0(2131751210, null);
        pk7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        gs gsVar = messagesController.n4;
        if (p) {
            qu2Var = gsVar.A1;
        } else {
            qu2Var = gsVar.z1;
        }
        coc cocVar4 = new coc(this, context, M0, qu2Var.f(), this.resourceProvider);
        this.h = cocVar4;
        cocVar4.setShowLimitWhenEmpty(true);
        j0();
        this.r = bm.R2(wi6.M0(2131751209, null), -1, 0, new aoc(this, (byte) 0), null);
        super.createView(context);
        za zaVar = this.a;
        this.y = zaVar;
        zaVar.z1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231249);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 27));
        this.x = this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
        f0(false);
        i0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<TL_account.TL_connectedBot> arrayList;
        if (i == xw7.G0) {
            i0();
        } else if (i == 2) {
            za zaVar = this.y;
            if (zaVar != null) {
                zaVar.g3.O(true);
            }
        } else if (i == xw7.m0) {
            j0();
            za zaVar2 = this.y;
            if (zaVar2 != null) {
                zaVar2.g3.O(true);
            }
        } else if (i == xw7.g4) {
            TL_account.connectedBots connectedbots = e51.a(this.currentAccount).c;
            if (connectedbots == null || (arrayList = connectedbots.connected_bots) == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            za zaVar3 = this.y;
            if (zaVar3 != null) {
                zaVar3.g3.O(true);
            }
        }
    }

    public final void f0(boolean z) {
        boolean z2;
        long j;
        if (this.x == null) {
            return;
        }
        String str = this.F;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (TextUtils.equals(str, this.e.getText().toString())) {
            String str3 = this.G;
            if (str3 == null) {
                str3 = "";
            }
            if (TextUtils.equals(str3, this.f.getText().toString())) {
                String str4 = this.H;
                if (str4 != null) {
                    str2 = str4;
                }
                if (TextUtils.equals(str2, this.h.getText().toString()) && e0(this.I, this.K)) {
                    long j2 = this.J;
                    TLRPC.Chat chat = this.L;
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

    public final void g0(TLRPC.TL_error tL_error, TLMethod tLMethod, TL_account.TL_birthday tL_birthday, TLRPC.UserFull userFull, TLObject tLObject, int[] iArr, ArrayList arrayList) {
        String str;
        if (tL_error != null) {
            this.x.b(false);
            boolean z = tLMethod instanceof TLMethod_account_updateBirthday;
            if (z && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                    String M0 = wi6.M0(2131746446, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = wi6.M0(2131746447, null);
                    alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                    showDialog(deVar);
                }
            } else {
                j41.e0(tL_error);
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
            m0c.x(null, 2131743356, j41.b0(this), null);
        } else {
            this.Q = true;
            int i2 = iArr[0] + 1;
            iArr[0] = i2;
            if (i2 == arrayList.size()) {
                finishFragment();
            }
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.y;
    }

    public final void h0(boolean z) {
        long j;
        int i;
        if (!this.x.y.f) {
            if (z && TextUtils.isEmpty(this.e.getText())) {
                cy0.APP_ERROR.a();
                coc cocVar = this.e;
                int i2 = -this.R;
                this.R = i2;
                bm.E3(i2, cocVar, null);
                return;
            }
            this.x.b(true);
            TLRPC.User f = getUserConfig().f();
            TLRPC.UserFull a2 = getMessagesController().a2(getUserConfig().e());
            if (f != null && a2 != null) {
                ArrayList arrayList = new ArrayList();
                if (!TextUtils.isEmpty(this.e.getText()) && (!TextUtils.equals(this.F, this.e.getText().toString()) || !TextUtils.equals(this.G, this.f.getText().toString()) || !TextUtils.equals(this.H, this.h.getText().toString()))) {
                    TLMethod_account_updateProfile tLMethod_account_updateProfile = new TLMethod_account_updateProfile();
                    String charSequence = this.e.getText().toString();
                    f.first_name = charSequence;
                    tLMethod_account_updateProfile.first_name = charSequence;
                    String charSequence2 = this.f.getText().toString();
                    f.last_name = charSequence2;
                    tLMethod_account_updateProfile.last_name = charSequence2;
                    String charSequence3 = this.h.getText().toString();
                    a2.about = charSequence3;
                    tLMethod_account_updateProfile.about = charSequence3;
                    boolean isEmpty = TextUtils.isEmpty(charSequence3);
                    int i3 = a2.flags;
                    if (isEmpty) {
                        i = i3 & (-3);
                    } else {
                        i = i3 | 2;
                    }
                    a2.flags = i;
                    arrayList.add(tLMethod_account_updateProfile);
                }
                TL_account.TL_birthday tL_birthday = a2.birthday;
                if (!e0(this.I, this.K)) {
                    TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                    TL_account.TL_birthday tL_birthday2 = this.K;
                    int i4 = a2.flags2;
                    if (tL_birthday2 != null) {
                        a2.flags2 = i4 | 32;
                        a2.birthday = tL_birthday2;
                        tLMethod_account_updateBirthday.birthday = tL_birthday2;
                    } else {
                        a2.flags2 = i4 & (-33);
                        a2.birthday = null;
                    }
                    arrayList.add(tLMethod_account_updateBirthday);
                    getMessagesController().l2();
                    xw7.f(this.currentAccount).k(xw7.o5, new Object[0]);
                }
                long j2 = this.J;
                TLRPC.Chat chat = this.L;
                if (chat != null) {
                    j = chat.id;
                } else {
                    j = 0;
                }
                if (j2 != j) {
                    TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                    tLMethod_account_updatePersonalChannel.channel = pk7.i1(this.L);
                    TLRPC.Chat chat2 = this.L;
                    int i5 = a2.flags;
                    if (chat2 != null) {
                        a2.flags = i5 | 64;
                        long j3 = a2.personal_channel_id;
                        long j4 = chat2.id;
                        if (j3 != j4) {
                            a2.personal_channel_message = 0;
                        }
                        a2.personal_channel_id = j4;
                    } else {
                        a2.flags = i5 & (-65);
                        a2.personal_channel_message = 0;
                        a2.personal_channel_id = 0L;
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
                    this.getConnectionsManager().sendRequest(tLMethod, new to0(userInfoActivity, tLMethod, tL_birthday, a2, iArr, arrayList, (byte) 8), 1024);
                    i6++;
                    this = userInfoActivity;
                }
                UserInfoActivity userInfoActivity2 = this;
                userInfoActivity2.getMessagesStorage().p2(a2, false);
                userInfoActivity2.getUserConfig().u(true);
                xw7.f(userInfoActivity2.currentAccount).k(xw7.l0, new Object[0]);
                xw7 f2 = xw7.f(userInfoActivity2.currentAccount);
                int i7 = pk7.w5;
                f2.k(2, 1);
            }
        }
    }

    public final void i0() {
        boolean z;
        jmc jmcVar;
        if (!this.P) {
            TLRPC.UserFull a2 = getMessagesController().a2(getUserConfig().e());
            if (a2 == null) {
                getMessagesController().q3(getClassGuid(), getUserConfig().f(), true);
                return;
            }
            TLRPC.User user = a2.user;
            if (user == null) {
                user = getUserConfig().f();
            }
            if (user == null) {
                return;
            }
            coc cocVar = this.e;
            String str = user.first_name;
            this.F = str;
            cocVar.setText(str);
            coc cocVar2 = this.f;
            String str2 = user.last_name;
            this.G = str2;
            cocVar2.setText(str2);
            coc cocVar3 = this.h;
            String str3 = a2.about;
            this.H = str3;
            cocVar3.setText(str3);
            TL_account.TL_birthday tL_birthday = a2.birthday;
            this.I = tL_birthday;
            this.K = tL_birthday;
            if ((a2.flags2 & 64) != 0) {
                this.J = a2.personal_channel_id;
                this.L = getMessagesController().M0(Long.valueOf(this.J));
            } else {
                this.J = 0L;
                this.L = null;
            }
            boolean z2 = false;
            if (a2.business_work_hours != null) {
                z = true;
            } else {
                z = false;
            }
            this.M = z;
            if (a2.business_location != null) {
                z2 = true;
            }
            this.N = z2;
            f0(true);
            za zaVar = this.y;
            if (zaVar != null && (jmcVar = zaVar.g3) != null) {
                jmcVar.O(true);
            }
            this.P = true;
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UserInfoActivity.j0():void");
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, xw7.G0);
        getNotificationCenter().b(this, xw7.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, xw7.g4);
        getContactsController().D(false);
        e51.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, xw7.G0);
        getNotificationCenter().n(this, xw7.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, xw7.g4);
        super.onFragmentDestroy();
        if (!this.Q) {
            h0(false);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        doc docVar = this.O;
        docVar.b = false;
        docVar.e.add(new aoc(this, (byte) 1));
        if (!docVar.b && !docVar.c) {
            docVar.c = true;
            TLMethod_channels_getAdminedPublicChannels tLMethod_channels_getAdminedPublicChannels = new TLMethod_channels_getAdminedPublicChannels();
            tLMethod_channels_getAdminedPublicChannels.for_personal = true;
            ConnectionsManager.getInstance(docVar.a).sendRequest(tLMethod_channels_getAdminedPublicChannels, new mca(docVar, (byte) 21));
        }
        this.s = null;
        za zaVar = this.y;
        if (zaVar != null) {
            zaVar.g3.O(true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
