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
public class UserInfoActivity extends dic implements zu7 {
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
    public qjc e;
    public qjc f;
    public int firstNameRow;
    public qjc h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public aua x;
    public za y;
    public int n = Integer.MIN_VALUE;
    public ArrayList w = new ArrayList();
    public final ArrayList E = new ArrayList();
    public final sjc O = new sjc(this.currentAccount);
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
            return kh6.D0().n0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(2, tL_birthday.month - 1);
        calendar2.set(5, tL_birthday.day);
        return kh6.D0().p0().format(calendar2.getTimeInMillis());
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
    public final void Z(ArrayList arrayList, bic bicVar) {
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
            if (njc.h(i2).o() && this.currentAccount != i2) {
                arrayList3.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList3, new hma((byte) 16));
        arrayList.add(sgc.v(kh6.M0(2131751182, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(sgc.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(sgc.k(this.f));
        arrayList.add(sgc.C(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(sgc.k(this.h));
        arrayList.add(sgc.D(this.r));
        TLRPC.User f = getUserConfig().f();
        arrayList.add(sgc.v(kh6.M0(2131751291, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(pja.i(7, -11154873, -14175180, 2131232726, kwb.k(new StringBuilder("+"), f.phone, ze8.g()), kh6.M0(2131743846, null), null));
        }
        this.usernameRow = arrayList.size();
        if (bkc.p(f) != null) {
            arrayList.add(pja.i(8, -1007845, -1996271, 2131231103, "@" + bkc.p(f), kh6.M0(2131743262, null), null));
        } else {
            arrayList.add(pja.i(8, -1007845, -1996271, 2131231103, kh6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        TL_account.TL_birthday tL_birthday = this.K;
        if (tL_birthday != null) {
            arrayList.add(pja.i(9, -14899731, -15431455, 2131231087, d0(tL_birthday), kh6.M0(2131751761, null), null));
        } else {
            arrayList.add(pja.i(9, -14899731, -15431455, 2131231087, kh6.M0(2131754457, null), null, null));
        }
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = kh6.M0(2131751199, null);
            if (!v.isEmpty()) {
                int i3 = 0;
                while (true) {
                    if (i3 >= v.size()) {
                        break;
                    } else if (v.get(i3) instanceof TLRPC.TL_privacyValueAllowContacts) {
                        M0 = kh6.M0(2131751199, null);
                        break;
                    } else {
                        if ((v.get(i3) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i3) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                            M0 = kh6.M0(2131751200, null);
                        }
                        i3++;
                    }
                }
            }
            this.s = bm.G2(bm.Q2(M0, -1, 0, new ojc(this, (byte) 2), null), true);
        }
        arrayList.add(sgc.D(this.s));
        this.channelRow = arrayList.size();
        if (this.L == null) {
            arrayList.add(pja.i(3, -1007845, -1996271, 2131232157, kh6.M0(2131751189, null), null, kh6.M0(2131751194, null)));
        } else {
            arrayList.add(pja.i(3, -1007845, -1996271, 2131232157, kh6.M0(2131751189, null), this.L.title, null));
        }
        if (this.M) {
            arrayList.add(pja.i(4, -881871, -1940716, 2131231153, kh6.M0(2131751185, null), null, null));
        }
        if (this.N) {
            arrayList.add(pja.i(5, -765355, -2148011, 2131231134, kh6.M0(2131751183, null), null, null));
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
                TLRPC.User X1 = xi7.s1(this.currentAccount).X1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                if (X1 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(bkc.r(X1));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(pja.i(6, -3903756, -6335009, 2131232594, kh6.M0(2131751188, null), sb, null));
        } else {
            arrayList2 = arrayList3;
            arrayList.add(pja.i(6, -3903756, -6335009, 2131232594, gtb.b(kh6.M0(2131751188, null)), null, null));
        }
        arrayList.add(sgc.C(-3, kh6.M0(2131751187, null)));
        if (njc.c() < 4) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = kh6.M0(2131754477, null);
            int i5 = tjc.b;
            sgc L = sgc.L(tjc.class);
            L.d = 10;
            L.k = 2131232501;
            L.m = M02;
            L.n = null;
            L.A = 0;
            L.r = true;
            arrayList.add(L);
        }
        if (!arrayList2.isEmpty()) {
            if (!z) {
                arrayList.add(sgc.v(kh6.M0(2131745156, null)));
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                int intValue = ((Integer) arrayList2.get(i6)).intValue();
                int i7 = nja.b;
                sgc L2 = sgc.L(nja.class);
                L2.d = i6;
                L2.A = intValue;
                arrayList.add(L2);
            }
            if (!njc.n()) {
                int i8 = 5;
                if (njc.n()) {
                    i = 5;
                } else {
                    i = 3;
                }
                int max = Math.max(0, i - njc.c());
                if (max > 0) {
                    str = kh6.H(',', "AddAccountInfo1", max).concat(" ");
                } else {
                    str = "";
                }
                if (!njc.n()) {
                    i8 = 3;
                }
                arrayList.add(sgc.D(TextUtils.concat(str, bm.Q2(kh6.H(',', "AddAccountInfo2", i8), -1, 0, new ojc(this, (byte) 3), null))));
            } else {
                arrayList.add(sgc.D(null));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = kh6.M0(2131748478, null);
        int i9 = tjc.b;
        sgc L3 = sgc.L(tjc.class);
        L3.d = 11;
        L3.k = 2131232205;
        L3.m = M03;
        L3.n = null;
        L3.A = 0;
        L3.s = true;
        arrayList.add(L3);
        arrayList.add(sgc.C(-4, null));
    }

    @Override
    public final CharSequence a0() {
        return kh6.M0(2131751292, null);
    }

    @Override
    public final void b0(sgc sgcVar, View view) {
        boolean z;
        long j;
        int i = 0;
        Integer num = null;
        if (sgcVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!njc.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!njc.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new nn6(num.intValue()));
            } else if (!njc.n()) {
                showDialog(new fa6(7, this.currentAccount, null, getParentActivity(), this));
            }
        } else if (sgcVar.I(nja.class)) {
            int i3 = sgcVar.A;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i3);
            }
        } else {
            int i4 = sgcVar.d;
            if (i4 != 1 && i4 != 9) {
                if (i4 == 2) {
                    this.K = null;
                    za zaVar = this.y;
                    if (zaVar != null) {
                        zaVar.h3.O(true);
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
                    presentFragment(new aj2(this.O, j, new pjc(this, (byte) 1)));
                    return;
                } else if (i4 == 5) {
                    presentFragment(new pi6());
                    return;
                } else if (i4 == 4) {
                    presentFragment(new n18());
                    return;
                } else if (i4 == 6) {
                    presentFragment(new ki2());
                    return;
                } else if (i4 == 7) {
                    presentFragment(new w8(3));
                    return;
                } else if (i4 == 8) {
                    presentFragment(new gg1(null));
                    return;
                } else if (i4 == 11) {
                    presentFragment(new org.telegram.ui.ActionBar.e(null));
                    return;
                } else {
                    return;
                }
            }
            Activity parentActivity = getParentActivity();
            String M0 = kh6.M0(2131751196, null);
            String M02 = kh6.M0(2131751201, null);
            TL_account.TL_birthday tL_birthday = this.K;
            pjc pjcVar = new pjc(this, (byte) 0);
            if (tL_birthday != null) {
                z = true;
            } else {
                z = false;
            }
            showDialog((vy0) dk.l(parentActivity, M0, M02, tL_birthday, pjcVar, null, false, z, getResourceProvider()).a);
        }
    }

    @Override
    public final boolean c0(sgc sgcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        hu2 hu2Var;
        setHasOwnBackground(true);
        qjc qjcVar = new qjc(this, context, kh6.M0(2131751186, null), this.resourceProvider, (byte) 0);
        this.e = qjcVar;
        qjcVar.setDivider(true);
        qjc qjcVar2 = this.e;
        qjcVar2.getClass();
        g92 g92Var = new g92(qjcVar2, (byte) 1);
        kw3 kw3Var = qjcVar2.d;
        kw3Var.setImeOptions(6);
        kw3Var.setOnEditorActionListener(new gz1(g92Var, (byte) 2));
        qjc qjcVar3 = new qjc(this, context, kh6.M0(2131751184, null), this.resourceProvider, (byte) 1);
        this.f = qjcVar3;
        g92 g92Var2 = new g92(qjcVar3, (byte) 1);
        kw3 kw3Var2 = qjcVar3.d;
        kw3Var2.setImeOptions(6);
        kw3Var2.setOnEditorActionListener(new gz1(g92Var2, (byte) 2));
        String M0 = kh6.M0(2131751212, null);
        xi7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        fs fsVar = messagesController.n4;
        if (p) {
            hu2Var = fsVar.w1;
        } else {
            hu2Var = fsVar.v1;
        }
        qjc qjcVar4 = new qjc(this, context, M0, hu2Var.f(), this.resourceProvider);
        this.h = qjcVar4;
        qjcVar4.setShowLimitWhenEmpty(true);
        j0();
        this.r = bm.Q2(kh6.M0(2131751211, null), -1, 0, new ojc(this, (byte) 0), null);
        super.createView(context);
        za zaVar = this.a;
        this.y = zaVar;
        zaVar.y1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 25));
        this.x = this.simpleActionBar.C(1, kh6.M0(2131745610, null), null, null);
        f0(false);
        i0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<TL_account.TL_connectedBot> arrayList;
        if (i == dv7.G0) {
            i0();
        } else if (i == 2) {
            za zaVar = this.y;
            if (zaVar != null) {
                zaVar.h3.O(true);
            }
        } else if (i == dv7.m0) {
            j0();
            za zaVar2 = this.y;
            if (zaVar2 != null) {
                zaVar2.h3.O(true);
            }
        } else if (i == dv7.d4) {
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

    public final void g0(TLRPC.TL_error tL_error, TLObject tLObject, TL_account.TL_birthday tL_birthday, TLRPC.UserFull userFull, TLObject tLObject2, int[] iArr, ArrayList arrayList) {
        String str;
        if (tL_error != null) {
            this.x.b(false);
            boolean z = tLObject instanceof TL_account.updateBirthday;
            if (z && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                    String M0 = kh6.M0(2131746520, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = kh6.M0(2131746521, null);
                    alertDialog$Builder.j(kh6.M0(2131747497, null), null);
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
                getMessagesStorage().m2(userFull, false);
            }
        } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
            this.x.b(false);
            kwb.x(null, 2131743467, m41.b0(this), null);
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
    public final hf9 getListViewForSimpleGlass() {
        return this.y;
    }

    public final void h0(boolean z) {
        long j;
        int i;
        if (!this.x.y.f) {
            if (z && TextUtils.isEmpty(this.e.getText())) {
                gy0.APP_ERROR.a();
                qjc qjcVar = this.e;
                int i2 = -this.R;
                this.R = i2;
                bm.D3(i2, qjcVar, null);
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
                if (!e0(this.I, this.K)) {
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
                    dv7.f(this.currentAccount).k(dv7.l5, new Object[0]);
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
                    updatepersonalchannel.channel = xi7.i1(this.L);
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
                    this.getConnectionsManager().sendRequest(tLObject, new uo0(userInfoActivity, tLObject, tL_birthday, Y1, iArr, arrayList, (byte) 7), 1024);
                    i6++;
                    this = userInfoActivity;
                }
                UserInfoActivity userInfoActivity2 = this;
                userInfoActivity2.getMessagesStorage().m2(Y1, false);
                userInfoActivity2.getUserConfig().u(true);
                dv7.f(userInfoActivity2.currentAccount).k(dv7.l0, new Object[0]);
                dv7 f2 = dv7.f(userInfoActivity2.currentAccount);
                int i7 = xi7.w5;
                f2.k(2, 1);
            }
        }
    }

    public final void i0() {
        boolean z;
        bic bicVar;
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
            qjc qjcVar = this.e;
            String str = user.first_name;
            this.F = str;
            qjcVar.setText(str);
            qjc qjcVar2 = this.f;
            String str2 = user.last_name;
            this.G = str2;
            qjcVar2.setText(str2);
            qjc qjcVar3 = this.h;
            String str3 = Y1.about;
            this.H = str3;
            qjcVar3.setText(str3);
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
            f0(true);
            za zaVar = this.y;
            if (zaVar != null && (bicVar = zaVar.h3) != null) {
                bicVar.O(true);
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
        getNotificationCenter().b(this, dv7.G0);
        getNotificationCenter().b(this, dv7.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, dv7.d4);
        getContactsController().D(false);
        h51.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, dv7.G0);
        getNotificationCenter().n(this, dv7.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, dv7.d4);
        super.onFragmentDestroy();
        if (!this.Q) {
            h0(false);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        sjc sjcVar = this.O;
        sjcVar.b = false;
        sjcVar.e.add(new ojc(this, (byte) 1));
        if (!sjcVar.b && !sjcVar.c) {
            sjcVar.c = true;
            TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
            tL_channels_getAdminedPublicChannels.for_personal = true;
            ConnectionsManager.getInstance(sjcVar.a).sendRequest(tL_channels_getAdminedPublicChannels, new uu9(sjcVar, (byte) 22));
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
