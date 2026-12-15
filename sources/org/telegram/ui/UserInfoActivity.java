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
public class UserInfoActivity extends mjc implements kv7 {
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
    public zkc e;
    public zkc f;
    public int firstNameRow;
    public zkc h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public bva x;
    public za y;
    public int n = Integer.MIN_VALUE;
    public ArrayList w = new ArrayList();
    public final ArrayList E = new ArrayList();
    public final blc O = new blc(this.currentAccount);
    public boolean Q = false;
    public int R = -4;

    public static String e0(TL_account.TL_birthday tL_birthday) {
        if (tL_birthday == null) {
            return "—";
        }
        if ((tL_birthday.flags & 1) != 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(1, tL_birthday.year);
            calendar.set(2, tL_birthday.month - 1);
            calendar.set(5, tL_birthday.day);
            return fi6.D0().n0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(2, tL_birthday.month - 1);
        calendar2.set(5, tL_birthday.day);
        return fi6.D0().p0().format(calendar2.getTimeInMillis());
    }

    public static boolean f0(TL_account.TL_birthday tL_birthday, TL_account.TL_birthday tL_birthday2) {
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
    public final void a0(ArrayList arrayList, kjc kjcVar) {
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
            if (wkc.h(i2).o() && this.currentAccount != i2) {
                arrayList3.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList3, new kna((byte) 16));
        arrayList.add(zhc.v(fi6.M0(2131751183, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(zhc.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(zhc.k(this.f));
        arrayList.add(zhc.D(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(zhc.k(this.h));
        arrayList.add(zhc.E(this.r));
        TLRPC.User f = getUserConfig().f();
        arrayList.add(zhc.v(fi6.M0(2131751292, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(ska.i(7, -11154873, -14175180, 2131232726, c4c.k(new StringBuilder("+"), f.phone, sf8.g()), fi6.M0(2131743816, null), null));
        }
        this.usernameRow = arrayList.size();
        if (klc.p(f) != null) {
            arrayList.add(ska.i(8, -1007845, -1996271, 2131231103, "@" + klc.p(f), fi6.M0(2131743232, null), null));
        } else {
            arrayList.add(ska.i(8, -1007845, -1996271, 2131231103, fi6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        TL_account.TL_birthday tL_birthday = this.K;
        if (tL_birthday != null) {
            arrayList.add(ska.i(9, -14899731, -15431455, 2131231087, e0(tL_birthday), fi6.M0(2131751762, null), null));
        } else {
            arrayList.add(ska.i(9, -14899731, -15431455, 2131231087, fi6.M0(2131754457, null), null, null));
        }
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = fi6.M0(2131751200, null);
            if (!v.isEmpty()) {
                int i3 = 0;
                while (true) {
                    if (i3 >= v.size()) {
                        break;
                    } else if (v.get(i3) instanceof TLRPC.TL_privacyValueAllowContacts) {
                        M0 = fi6.M0(2131751200, null);
                        break;
                    } else {
                        if ((v.get(i3) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i3) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                            M0 = fi6.M0(2131751201, null);
                        }
                        i3++;
                    }
                }
            }
            this.s = bm.G2(bm.Q2(M0, -1, 0, new xkc(this, (byte) 2), null), true);
        }
        arrayList.add(zhc.E(this.s));
        this.channelRow = arrayList.size();
        if (this.L == null) {
            arrayList.add(ska.i(3, -1007845, -1996271, 2131232157, fi6.M0(2131751190, null), null, fi6.M0(2131751195, null)));
        } else {
            arrayList.add(ska.i(3, -1007845, -1996271, 2131232157, fi6.M0(2131751190, null), this.L.title, null));
        }
        if (this.M) {
            arrayList.add(ska.i(4, -881871, -1940716, 2131231153, fi6.M0(2131751186, null), null, null));
        }
        if (this.N) {
            arrayList.add(ska.i(5, -765355, -2148011, 2131231134, fi6.M0(2131751184, null), null, null));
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
                TLRPC.User X1 = ij7.s1(this.currentAccount).X1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                if (X1 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(klc.r(X1));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(ska.i(6, -3903756, -6335009, 2131232594, fi6.M0(2131751189, null), sb, null));
        } else {
            arrayList2 = arrayList3;
            arrayList.add(ska.i(6, -3903756, -6335009, 2131232594, pub.b(fi6.M0(2131751189, null)), null, null));
        }
        arrayList.add(zhc.D(-3, fi6.M0(2131751188, null)));
        if (wkc.c() < 4) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = fi6.M0(2131754477, null);
            int i5 = clc.b;
            zhc M = zhc.M(clc.class);
            M.d = 10;
            M.k = 2131232501;
            M.m = M02;
            M.n = null;
            M.A = 0;
            M.r = true;
            arrayList.add(M);
        }
        if (!arrayList2.isEmpty()) {
            if (!z) {
                arrayList.add(zhc.v(fi6.M0(2131745126, null)));
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                int intValue = ((Integer) arrayList2.get(i6)).intValue();
                int i7 = qka.b;
                zhc M2 = zhc.M(qka.class);
                M2.d = i6;
                M2.A = intValue;
                arrayList.add(M2);
            }
            if (!wkc.n()) {
                int i8 = 5;
                if (wkc.n()) {
                    i = 5;
                } else {
                    i = 3;
                }
                int max = Math.max(0, i - wkc.c());
                if (max > 0) {
                    str = fi6.H(',', "AddAccountInfo1", max).concat(" ");
                } else {
                    str = "";
                }
                if (!wkc.n()) {
                    i8 = 3;
                }
                arrayList.add(zhc.E(TextUtils.concat(str, bm.Q2(fi6.H(',', "AddAccountInfo2", i8), -1, 0, new xkc(this, (byte) 3), null))));
            } else {
                arrayList.add(zhc.E(null));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = fi6.M0(2131748461, null);
        int i9 = clc.b;
        zhc M3 = zhc.M(clc.class);
        M3.d = 11;
        M3.k = 2131232205;
        M3.m = M03;
        M3.n = null;
        M3.A = 0;
        M3.s = true;
        arrayList.add(M3);
        arrayList.add(zhc.D(-4, null));
    }

    @Override
    public final CharSequence b0() {
        return fi6.M0(2131751293, null);
    }

    @Override
    public final void c0(zhc zhcVar, View view) {
        boolean z;
        long j;
        int i = 0;
        Integer num = null;
        if (zhcVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!wkc.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!wkc.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new io6(num.intValue()));
            } else if (!wkc.n()) {
                showDialog(new za6(7, this.currentAccount, null, getParentActivity(), this));
            }
        } else if (zhcVar.J(qka.class)) {
            int i3 = zhcVar.A;
            LaunchActivity launchActivity = LaunchActivity.I1;
            if (launchActivity != null) {
                launchActivity.N0(i3);
            }
        } else {
            int i4 = zhcVar.d;
            if (i4 != 1 && i4 != 9) {
                if (i4 == 2) {
                    this.K = null;
                    za zaVar = this.y;
                    if (zaVar != null) {
                        zaVar.h3.O(true);
                    }
                    g0(true);
                    return;
                } else if (i4 == 3) {
                    TLRPC.Chat chat = this.L;
                    if (chat == null) {
                        j = 0;
                    } else {
                        j = chat.id;
                    }
                    presentFragment(new mj2(this.O, j, new ykc(this, (byte) 1)));
                    return;
                } else if (i4 == 5) {
                    presentFragment(new kj6());
                    return;
                } else if (i4 == 4) {
                    presentFragment(new e28());
                    return;
                } else if (i4 == 6) {
                    presentFragment(new wi2());
                    return;
                } else if (i4 == 7) {
                    presentFragment(new x8(3));
                    return;
                } else if (i4 == 8) {
                    presentFragment(new ig1(null));
                    return;
                } else if (i4 == 11) {
                    presentFragment(new org.telegram.ui.ActionBar.e(null));
                    return;
                } else {
                    return;
                }
            }
            Activity parentActivity = getParentActivity();
            String M0 = fi6.M0(2131751197, null);
            String M02 = fi6.M0(2131751202, null);
            TL_account.TL_birthday tL_birthday = this.K;
            ykc ykcVar = new ykc(this, (byte) 0);
            if (tL_birthday != null) {
                z = true;
            } else {
                z = false;
            }
            showDialog((vy0) dk.l(parentActivity, M0, M02, tL_birthday, ykcVar, null, false, z, getResourceProvider()).a);
        }
    }

    @Override
    public final View createView(Context context) {
        su2 su2Var;
        setHasOwnBackground(true);
        zkc zkcVar = new zkc(this, context, fi6.M0(2131751187, null), this.resourceProvider, (byte) 0);
        this.e = zkcVar;
        zkcVar.setDivider(true);
        zkc zkcVar2 = this.e;
        zkcVar2.getClass();
        zkcVar2.d(new e92(zkcVar2, (byte) 1));
        zkc zkcVar3 = new zkc(this, context, fi6.M0(2131751185, null), this.resourceProvider, (byte) 1);
        this.f = zkcVar3;
        zkcVar3.d(new e92(zkcVar3, (byte) 1));
        String M0 = fi6.M0(2131751213, null);
        ij7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        gs gsVar = messagesController.n4;
        if (p) {
            su2Var = gsVar.u1;
        } else {
            su2Var = gsVar.t1;
        }
        zkc zkcVar4 = new zkc(this, context, M0, su2Var.f(), this.resourceProvider);
        this.h = zkcVar4;
        zkcVar4.setShowLimitWhenEmpty(true);
        k0();
        this.r = bm.Q2(fi6.M0(2131751212, null), -1, 0, new xkc(this, (byte) 0), null);
        super.createView(context);
        za zaVar = this.a;
        this.y = zaVar;
        zaVar.y1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        dr5 dr5Var = this.parentLayout;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new lw8(this, (byte) 25));
        this.x = this.simpleActionBar.C(1, fi6.M0(2131745586, null), null, null);
        g0(false);
        j0();
        return this.fragmentView;
    }

    @Override
    public final boolean d0(zhc zhcVar, View view) {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<TL_account.TL_connectedBot> arrayList;
        if (i == ov7.G0) {
            j0();
        } else if (i == 2) {
            za zaVar = this.y;
            if (zaVar != null) {
                zaVar.h3.O(true);
            }
        } else if (i == ov7.m0) {
            k0();
            za zaVar2 = this.y;
            if (zaVar2 != null) {
                zaVar2.h3.O(true);
            }
        } else if (i == ov7.d4) {
            TL_account.connectedBots connectedbots = h51.a(this.currentAccount).c;
            if (connectedbots == null || (arrayList = connectedbots.connected_bots) == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            za zaVar3 = this.y;
            if (zaVar3 != null) {
                zaVar3.h3.O(true);
            }
        }
    }

    public final void g0(boolean z) {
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
                if (TextUtils.equals(str2, this.h.getText().toString()) && f0(this.I, this.K)) {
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

    @Override
    public final ag9 getListViewForSimpleGlass() {
        return this.y;
    }

    public final void h0(TLRPC.TL_error tL_error, TLObject tLObject, TL_account.TL_birthday tL_birthday, TLRPC.UserFull userFull, TLObject tLObject2, int[] iArr, ArrayList arrayList) {
        String str;
        if (tL_error != null) {
            this.x.b(false);
            boolean z = tLObject instanceof TL_account.updateBirthday;
            if (z && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                    String M0 = fi6.M0(2131746496, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = fi6.M0(2131746497, null);
                    alertDialog$Builder.j(fi6.M0(2131747473, null), null);
                    showDialog(deVar);
                }
            } else {
                m41.e0(tL_error);
            }
            if (z) {
                int i = userFull.flags;
                if (tL_birthday != null) {
                    userFull.flags = i | 32;
                } else {
                    userFull.flags = i & (-33);
                }
                userFull.birthday = tL_birthday;
                getMessagesStorage().o2(userFull, false);
            }
        } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
            this.x.b(false);
            c4c.x(null, 2131743437, m41.b0(this), null);
        } else {
            this.Q = true;
            int i2 = iArr[0] + 1;
            iArr[0] = i2;
            if (i2 == arrayList.size()) {
                finishFragment();
            }
        }
    }

    public final void i0(boolean z) {
        long j;
        int i;
        if (!this.x.y.f) {
            if (z && TextUtils.isEmpty(this.e.getText())) {
                gy0.APP_ERROR.a();
                zkc zkcVar = this.e;
                int i2 = -this.R;
                this.R = i2;
                bm.D3(i2, zkcVar, null);
                return;
            }
            this.x.b(true);
            TLRPC.User f = getUserConfig().f();
            TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
            if (f != null && Y1 != null) {
                ArrayList arrayList = new ArrayList();
                if (!TextUtils.isEmpty(this.e.getText()) && (!TextUtils.equals(this.F, this.e.getText().toString()) || !TextUtils.equals(this.G, this.f.getText().toString()) || !TextUtils.equals(this.H, this.h.getText().toString()))) {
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
                if (!f0(this.I, this.K)) {
                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                    TL_account.TL_birthday tL_birthday2 = this.K;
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
                    ov7.f(this.currentAccount).k(ov7.l5, new Object[0]);
                }
                long j2 = this.J;
                TLRPC.Chat chat = this.L;
                if (chat != null) {
                    j = chat.id;
                } else {
                    j = 0;
                }
                if (j2 != j) {
                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                    updatepersonalchannel.channel = ij7.i1(this.L);
                    TLRPC.Chat chat2 = this.L;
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
                    this.getConnectionsManager().sendRequest(tLObject, new vo0(userInfoActivity, tLObject, tL_birthday, Y1, iArr, arrayList, (byte) 7), 1024);
                    i6++;
                    this = userInfoActivity;
                }
                UserInfoActivity userInfoActivity2 = this;
                userInfoActivity2.getMessagesStorage().o2(Y1, false);
                userInfoActivity2.getUserConfig().u(true);
                ov7.f(userInfoActivity2.currentAccount).k(ov7.l0, new Object[0]);
                ov7 f2 = ov7.f(userInfoActivity2.currentAccount);
                int i7 = ij7.w5;
                f2.k(2, 1);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        boolean z;
        kjc kjcVar;
        if (!this.P) {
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
            zkc zkcVar = this.e;
            String str = user.first_name;
            this.F = str;
            zkcVar.setText(str);
            zkc zkcVar2 = this.f;
            String str2 = user.last_name;
            this.G = str2;
            zkcVar2.setText(str2);
            zkc zkcVar3 = this.h;
            String str3 = Y1.about;
            this.H = str3;
            zkcVar3.setText(str3);
            TL_account.TL_birthday tL_birthday = Y1.birthday;
            this.I = tL_birthday;
            this.K = tL_birthday;
            if ((Y1.flags2 & 64) != 0) {
                this.J = Y1.personal_channel_id;
                this.L = getMessagesController().M0(Long.valueOf(this.J));
            } else {
                this.J = 0L;
                this.L = null;
            }
            boolean z2 = false;
            if (Y1.business_work_hours != null) {
                z = true;
            } else {
                z = false;
            }
            this.M = z;
            if (Y1.business_location != null) {
                z2 = true;
            }
            this.N = z2;
            g0(true);
            za zaVar = this.y;
            if (zaVar != null && (kjcVar = zaVar.h3) != null) {
                kjcVar.O(true);
            }
            this.P = true;
        }
    }

    public final void k0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UserInfoActivity.k0():void");
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ov7.G0);
        getNotificationCenter().b(this, ov7.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ov7.d4);
        getContactsController().D(false);
        h51.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ov7.G0);
        getNotificationCenter().n(this, ov7.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ov7.d4);
        super.onFragmentDestroy();
        if (!this.Q) {
            i0(false);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        blc blcVar = this.O;
        blcVar.b = false;
        blcVar.e.add(new xkc(this, (byte) 1));
        if (!blcVar.b && !blcVar.c) {
            blcVar.c = true;
            TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
            tL_channels_getAdminedPublicChannels.for_personal = true;
            ConnectionsManager.getInstance(blcVar.a).sendRequest(tL_channels_getAdminedPublicChannels, new rv9(blcVar, (byte) 22));
        }
        this.s = null;
        za zaVar = this.y;
        if (zaVar != null) {
            zaVar.h3.O(true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
