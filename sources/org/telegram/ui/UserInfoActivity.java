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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public class UserInfoActivity extends msc implements r18 {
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
    public cuc e;
    public cuc f;
    public int firstNameRow;
    public cuc h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public c3b x;
    public za y;
    public int n = Integer.MIN_VALUE;
    public ArrayList w = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final duc R = new duc(this.currentAccount);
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
            return on6.D0().n0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(2, tL_birthday.month - 1);
        calendar2.set(5, tL_birthday.day);
        return on6.D0().p0().format(calendar2.getTimeInMillis());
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
        zv2 zv2Var;
        setHasOwnBackground(true);
        cuc cucVar = new cuc(this, context, on6.M0(2131751187, null), this.resourceProvider, (byte) 0);
        this.e = cucVar;
        cucVar.setDivider(true);
        cuc cucVar2 = this.e;
        cucVar2.getClass();
        cucVar2.d(new ha2(cucVar2, (byte) 1));
        cuc cucVar3 = new cuc(this, context, on6.M0(2131751185, null), this.resourceProvider, (byte) 1);
        this.f = cucVar3;
        cucVar3.d(new ha2(cucVar3, (byte) 1));
        String M0 = on6.M0(2131751213, null);
        ep7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        hs hsVar = messagesController.q4;
        if (p) {
            zv2Var = hsVar.v1;
        } else {
            zv2Var = hsVar.u1;
        }
        cuc cucVar4 = new cuc(this, context, M0, zv2Var.f(), this.resourceProvider);
        this.h = cucVar4;
        cucVar4.setShowLimitWhenEmpty(true);
        q0();
        this.r = cm.Q2(on6.M0(2131751212, null), -1, 0, new auc(this, (byte) 0), null);
        super.createView(context);
        za zaVar = this.a;
        this.y = zaVar;
        zaVar.y1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231249);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 27));
        this.x = this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null);
        m0(false);
        p0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<TL_account.TL_connectedBot> arrayList;
        if (i == v18.G0) {
            p0();
        } else if (i == 2) {
            za zaVar = this.y;
            if (zaVar != null) {
                zaVar.k3.O(true);
            }
        } else if (i == v18.m0) {
            q0();
            za zaVar2 = this.y;
            if (zaVar2 != null) {
                zaVar2.k3.O(true);
            }
        } else if (i == v18.d4) {
            TL_account.connectedBots connectedbots = y51.a(this.currentAccount).c;
            if (connectedbots == null || (arrayList = connectedbots.connected_bots) == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            za zaVar3 = this.y;
            if (zaVar3 != null) {
                zaVar3.k3.O(true);
            }
        }
    }

    @Override
    public final void g0(ArrayList arrayList, ksc kscVar) {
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
            if (ztc.h(i2).o() && this.currentAccount != i2) {
                arrayList3.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList3, new lfa((byte) 22));
        arrayList.add(zqc.v(on6.M0(2131751183, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(zqc.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(zqc.k(this.f));
        arrayList.add(zqc.D(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(zqc.k(this.h));
        arrayList.add(zqc.E(this.r));
        TLRPC.User f = getUserConfig().f();
        arrayList.add(zqc.v(on6.M0(2131751292, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(wsa.i(7, -11154873, -14175180, 2131232730, cyb.i(new StringBuilder("+"), f.phone, om8.g()), on6.M0(2131743780, null), null));
        }
        this.usernameRow = arrayList.size();
        if (muc.p(f) != null) {
            arrayList.add(wsa.i(8, -1007845, -1996271, 2131231103, "@" + muc.p(f), on6.M0(2131743196, null), null));
        } else {
            arrayList.add(wsa.i(8, -1007845, -1996271, 2131231103, on6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        TL_account.TL_birthday tL_birthday = this.N;
        if (tL_birthday != null) {
            arrayList.add(wsa.i(9, -14899731, -15431455, 2131231087, k0(tL_birthday), on6.M0(2131751762, null), null));
        } else {
            arrayList.add(wsa.i(9, -14899731, -15431455, 2131231087, on6.M0(2131754457, null), null, null));
        }
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = on6.M0(2131751200, null);
            if (!v.isEmpty()) {
                int i3 = 0;
                while (true) {
                    if (i3 >= v.size()) {
                        break;
                    } else if (v.get(i3) instanceof TLRPC.TL_privacyValueAllowContacts) {
                        M0 = on6.M0(2131751200, null);
                        break;
                    } else {
                        if ((v.get(i3) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i3) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                            M0 = on6.M0(2131751201, null);
                        }
                        i3++;
                    }
                }
            }
            this.s = cm.G2(cm.Q2(M0, -1, 0, new auc(this, (byte) 2), null), true);
        }
        arrayList.add(zqc.E(this.s));
        this.channelRow = arrayList.size();
        if (this.O == null) {
            arrayList.add(wsa.i(3, -1007845, -1996271, 2131232161, on6.M0(2131751190, null), null, on6.M0(2131751195, null)));
        } else {
            arrayList.add(wsa.i(3, -1007845, -1996271, 2131232161, on6.M0(2131751190, null), this.O.title, null));
        }
        if (this.P) {
            arrayList.add(wsa.i(4, -881871, -1940716, 2131231153, on6.M0(2131751186, null), null, null));
        }
        if (this.Q) {
            arrayList.add(wsa.i(5, -765355, -2148011, 2131231134, on6.M0(2131751184, null), null, null));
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
                TLRPC.User X1 = ep7.s1(this.currentAccount).X1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                if (X1 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(muc.r(X1));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(wsa.i(6, -3903756, -6335009, 2131232598, on6.M0(2131751189, null), sb, null));
        } else {
            arrayList2 = arrayList3;
            arrayList.add(wsa.i(6, -3903756, -6335009, 2131232598, b3c.b(on6.M0(2131751189, null)), null, null));
        }
        arrayList.add(zqc.D(-3, on6.M0(2131751188, null)));
        if (ztc.c() < 4) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = on6.M0(2131754477, null);
            int i5 = euc.b;
            zqc M = zqc.M(euc.class);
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
                arrayList.add(zqc.v(on6.M0(2131745090, null)));
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                int intValue = ((Integer) arrayList2.get(i6)).intValue();
                int i7 = usa.b;
                zqc M2 = zqc.M(usa.class);
                M2.d = i6;
                M2.A = intValue;
                arrayList.add(M2);
            }
            if (!ztc.n()) {
                int i8 = 5;
                if (ztc.n()) {
                    i = 5;
                } else {
                    i = 3;
                }
                int max = Math.max(0, i - ztc.c());
                if (max > 0) {
                    str = on6.H(',', "AddAccountInfo1", max).concat(" ");
                } else {
                    str = "";
                }
                if (!ztc.n()) {
                    i8 = 3;
                }
                arrayList.add(zqc.E(TextUtils.concat(str, cm.Q2(on6.H(',', "AddAccountInfo2", i8), -1, 0, new auc(this, (byte) 3), null))));
            } else {
                arrayList.add(zqc.E(null));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = on6.M0(2131748425, null);
        int i9 = euc.b;
        zqc M3 = zqc.M(euc.class);
        M3.d = 11;
        M3.k = 2131232209;
        M3.m = M03;
        M3.n = null;
        M3.A = 0;
        M3.s = true;
        arrayList.add(M3);
        arrayList.add(zqc.D(-4, null));
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final CharSequence h0() {
        return on6.M0(2131751293, null);
    }

    @Override
    public final void i0(zqc zqcVar, View view) {
        boolean z;
        long j;
        int i = 0;
        Integer num = null;
        if (zqcVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!ztc.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!ztc.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new ut6(num.intValue()));
            } else if (!ztc.n()) {
                showDialog(new ig6(7, this.currentAccount, null, getParentActivity(), this));
            }
        } else if (zqcVar.J(usa.class)) {
            int i3 = zqcVar.A;
            LaunchActivity launchActivity = LaunchActivity.L1;
            if (launchActivity != null) {
                launchActivity.N0(i3);
            }
        } else {
            int i4 = zqcVar.d;
            if (i4 != 1 && i4 != 9) {
                if (i4 == 2) {
                    this.N = null;
                    za zaVar = this.y;
                    if (zaVar != null) {
                        zaVar.k3.O(true);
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
                    presentFragment(new pk2(this.R, j, new buc(this, (byte) 1)));
                    return;
                } else if (i4 == 5) {
                    presentFragment(new uo6());
                    return;
                } else if (i4 == 4) {
                    presentFragment(new w88());
                    return;
                } else if (i4 == 6) {
                    presentFragment(new zj2());
                    return;
                } else if (i4 == 7) {
                    presentFragment(new x8(3));
                    return;
                } else if (i4 == 8) {
                    presentFragment(new ch1(null));
                    return;
                } else if (i4 == 11) {
                    presentFragment(new org.telegram.ui.ActionBar.e(null));
                    return;
                } else {
                    return;
                }
            }
            Activity parentActivity = getParentActivity();
            String M0 = on6.M0(2131751197, null);
            String M02 = on6.M0(2131751202, null);
            TL_account.TL_birthday tL_birthday = this.N;
            buc bucVar = new buc(this, (byte) 0);
            if (tL_birthday != null) {
                z = true;
            } else {
                z = false;
            }
            showDialog((jz0) ek.l(parentActivity, M0, M02, tL_birthday, bucVar, null, false, z, getResourceProvider()).b);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(zqc zqcVar, View view) {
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

    public final void n0(TLRPC.TL_error tL_error, TLObject tLObject, TL_account.TL_birthday tL_birthday, TLRPC.UserFull userFull, TLObject tLObject2, int[] iArr, ArrayList arrayList) {
        String str;
        if (tL_error != null) {
            this.x.b(false);
            boolean z = tLObject instanceof TL_account.updateBirthday;
            if (z && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                    String M0 = on6.M0(2131746460, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = on6.M0(2131746461, null);
                    alertDialog$Builder.j(on6.M0(2131747437, null), null);
                    showDialog(eeVar);
                }
            } else {
                d51.e0(tL_error);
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
        } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
            this.x.b(false);
            cyb.v(null, 2131743401, d51.b0(this), null);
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
                uy0.APP_ERROR.a();
                cuc cucVar = this.e;
                int i2 = -this.U;
                this.U = i2;
                cm.D3(i2, cucVar, null);
                return;
            }
            this.x.b(true);
            TLRPC.User f = getUserConfig().f();
            TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
            if (f != null && Y1 != null) {
                ArrayList arrayList = new ArrayList();
                if (!TextUtils.isEmpty(this.e.getText()) && (!TextUtils.equals(this.I, this.e.getText().toString()) || !TextUtils.equals(this.J, this.f.getText().toString()) || !TextUtils.equals(this.K, this.h.getText().toString()))) {
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.flags |= 1;
                    String charSequence = this.e.getText().toString();
                    f.first_name = charSequence;
                    updateprofile.first_name = charSequence;
                    updateprofile.flags |= 2;
                    String charSequence2 = this.f.getText().toString();
                    f.last_name = charSequence2;
                    updateprofile.last_name = charSequence2;
                    updateprofile.flags |= 4;
                    String charSequence3 = this.h.getText().toString();
                    Y1.about = charSequence3;
                    updateprofile.about = charSequence3;
                    boolean isEmpty = TextUtils.isEmpty(charSequence3);
                    int i3 = Y1.flags;
                    if (isEmpty) {
                        i = i3 & (-3);
                    } else {
                        i = i3 | 2;
                    }
                    Y1.flags = i;
                    arrayList.add(updateprofile);
                }
                TL_account.TL_birthday tL_birthday = Y1.birthday;
                if (!l0(this.L, this.N)) {
                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                    TL_account.TL_birthday tL_birthday2 = this.N;
                    int i4 = Y1.flags2;
                    if (tL_birthday2 != null) {
                        Y1.flags2 = i4 | 32;
                        Y1.birthday = tL_birthday2;
                        updatebirthday.flags |= 1;
                        updatebirthday.birthday = tL_birthday2;
                    } else {
                        Y1.flags2 = i4 & (-33);
                        Y1.birthday = null;
                    }
                    arrayList.add(updatebirthday);
                    getMessagesController().j2();
                    v18.f(this.currentAccount).k(v18.l5, new Object[0]);
                }
                long j2 = this.M;
                TLRPC.Chat chat = this.O;
                if (chat != null) {
                    j = chat.id;
                } else {
                    j = 0;
                }
                if (j2 != j) {
                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                    updatepersonalchannel.channel = ep7.i1(this.O);
                    TLRPC.Chat chat2 = this.O;
                    int i5 = Y1.flags;
                    if (chat2 != null) {
                        Y1.flags = i5 | 64;
                        long j3 = Y1.personal_channel_id;
                        long j4 = chat2.id;
                        if (j3 != j4) {
                            Y1.personal_channel_message = 0;
                        }
                        Y1.personal_channel_id = j4;
                    } else {
                        Y1.flags = i5 & (-65);
                        Y1.personal_channel_message = 0;
                        Y1.personal_channel_id = 0L;
                    }
                    arrayList.add(updatepersonalchannel);
                }
                if (arrayList.isEmpty()) {
                    finishFragment();
                    return;
                }
                int[] iArr = {0};
                int i6 = 0;
                while (i6 < arrayList.size()) {
                    TLObject tLObject = (TLObject) arrayList.get(i6);
                    UserInfoActivity userInfoActivity = this;
                    this.getConnectionsManager().sendRequest(tLObject, new lp0(userInfoActivity, tLObject, tL_birthday, Y1, iArr, arrayList, (byte) 7), 1024);
                    i6++;
                    this = userInfoActivity;
                }
                UserInfoActivity userInfoActivity2 = this;
                userInfoActivity2.getMessagesStorage().p2(Y1, false);
                userInfoActivity2.getUserConfig().u(true);
                v18.f(userInfoActivity2.currentAccount).k(v18.l0, new Object[0]);
                v18 f2 = v18.f(userInfoActivity2.currentAccount);
                int i7 = ep7.z5;
                f2.k(2, 1);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v18.G0);
        getNotificationCenter().b(this, v18.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, v18.d4);
        getContactsController().D(false);
        y51.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.G0);
        getNotificationCenter().n(this, v18.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v18.d4);
        super.onFragmentDestroy();
        if (!this.T) {
            o0(false);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        duc ducVar = this.R;
        ducVar.b = false;
        ducVar.e.add(new auc(this, (byte) 1));
        if (!ducVar.b && !ducVar.c) {
            ducVar.c = true;
            TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
            tL_channels_getAdminedPublicChannels.for_personal = true;
            ConnectionsManager.getInstance(ducVar.a).sendRequest(tL_channels_getAdminedPublicChannels, new u2a(ducVar, (byte) 23));
        }
        this.s = null;
        za zaVar = this.y;
        if (zaVar != null) {
            zaVar.k3.O(true);
        }
    }

    public final void p0() {
        boolean z;
        ksc kscVar;
        if (!this.S) {
            TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
            if (Y1 == null) {
                getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
                return;
            }
            TLRPC.User user = Y1.user;
            if (user == null) {
                user = getUserConfig().f();
            }
            if (user == null) {
                return;
            }
            cuc cucVar = this.e;
            String str = user.first_name;
            this.I = str;
            cucVar.setText(str);
            cuc cucVar2 = this.f;
            String str2 = user.last_name;
            this.J = str2;
            cucVar2.setText(str2);
            cuc cucVar3 = this.h;
            String str3 = Y1.about;
            this.K = str3;
            cucVar3.setText(str3);
            TL_account.TL_birthday tL_birthday = Y1.birthday;
            this.L = tL_birthday;
            this.N = tL_birthday;
            if ((Y1.flags2 & 64) != 0) {
                this.M = Y1.personal_channel_id;
                this.O = getMessagesController().M0(Long.valueOf(this.M));
            } else {
                this.M = 0L;
                this.O = null;
            }
            boolean z2 = false;
            if (Y1.business_work_hours != null) {
                z = true;
            } else {
                z = false;
            }
            this.P = z;
            if (Y1.business_location != null) {
                z2 = true;
            }
            this.Q = z2;
            m0(true);
            za zaVar = this.y;
            if (zaVar != null && (kscVar = zaVar.k3) != null) {
                kscVar.O(true);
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
