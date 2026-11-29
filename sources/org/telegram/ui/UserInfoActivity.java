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
public class UserInfoActivity extends pcc implements kp7 {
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
    public dec e;
    public dec f;
    public int firstNameRow;
    public dec h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public hoa x;
    public wa y;
    public int n = Integer.MIN_VALUE;
    public ArrayList w = new ArrayList();
    public final ArrayList E = new ArrayList();
    public final eec O = new eec(this.currentAccount);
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
            return nd6.D0().n0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(2, tL_birthday.month - 1);
        calendar2.set(5, tL_birthday.day);
        return nd6.D0().p0().format(calendar2.getTimeInMillis());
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
    public final void Z(ArrayList arrayList, ncc nccVar) {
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
            if (aec.h(i2).o() && this.currentAccount != i2) {
                arrayList3.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList3, new bqa((byte) 13));
        arrayList.add(ebc.u(nd6.M0(2131751157, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(ebc.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(ebc.k(this.f));
        arrayList.add(ebc.B(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(ebc.k(this.h));
        arrayList.add(ebc.C(this.r));
        TLRPC.User f = getUserConfig().f();
        bq1.o(2131751266, null, arrayList);
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(iea.i(7, -11154873, -14175180, 2131232717, yqb.k(new StringBuilder("+"), f.phone, o98.f()), nd6.M0(2131743881, null), null));
        }
        this.usernameRow = arrayList.size();
        if (nec.p(f) != null) {
            arrayList.add(iea.i(8, -1007845, -1996271, 2131231101, "@" + nec.p(f), nd6.M0(2131743297, null), null));
        } else {
            arrayList.add(iea.i(8, -1007845, -1996271, 2131231101, nd6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        TL_account.TL_birthday tL_birthday = this.K;
        if (tL_birthday != null) {
            arrayList.add(iea.i(9, -14899731, -15431455, 2131231085, d0(tL_birthday), nd6.M0(2131751736, null), null));
        } else {
            arrayList.add(iea.i(9, -14899731, -15431455, 2131231085, nd6.M0(2131754457, null), null, null));
        }
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = nd6.M0(2131751174, null);
            if (!v.isEmpty()) {
                int i3 = 0;
                while (true) {
                    if (i3 >= v.size()) {
                        break;
                    } else if (v.get(i3) instanceof TLRPC.TL_privacyValueAllowContacts) {
                        M0 = nd6.M0(2131751174, null);
                        break;
                    } else {
                        if ((v.get(i3) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i3) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                            M0 = nd6.M0(2131751175, null);
                        }
                        i3++;
                    }
                }
            }
            this.s = hm.D2(hm.N2(M0, -1, 0, new bec(this, (byte) 2), null), true);
        }
        arrayList.add(ebc.C(this.s));
        this.channelRow = arrayList.size();
        if (this.L == null) {
            arrayList.add(iea.i(3, -1007845, -1996271, 2131232153, nd6.M0(2131751164, null), null, nd6.M0(2131751169, null)));
        } else {
            arrayList.add(iea.i(3, -1007845, -1996271, 2131232153, nd6.M0(2131751164, null), this.L.title, null));
        }
        if (this.M) {
            arrayList.add(iea.i(4, -881871, -1940716, 2131231151, nd6.M0(2131751160, null), null, null));
        }
        if (this.N) {
            arrayList.add(iea.i(5, -765355, -2148011, 2131231132, nd6.M0(2131751158, null), null, null));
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
                TLRPC.User Y1 = ye7.t1(this.currentAccount).Y1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                if (Y1 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(nec.r(Y1));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(iea.i(6, -3903756, -6335009, 2131232585, nd6.M0(2131751163, null), sb, null));
        } else {
            arrayList2 = arrayList3;
            arrayList.add(iea.i(6, -3903756, -6335009, 2131232585, tnb.b(nd6.M0(2131751163, null)), null, null));
        }
        arrayList.add(ebc.B(-3, nd6.M0(2131751162, null)));
        if (aec.c() < 4) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = nd6.M0(2131754477, null);
            int i5 = fec.b;
            ebc K = ebc.K(fec.class);
            K.d = 10;
            K.k = 2131232492;
            K.m = M02;
            K.n = null;
            K.A = 0;
            K.r = true;
            arrayList.add(K);
        }
        if (!arrayList2.isEmpty()) {
            if (!z) {
                bq1.o(2131745188, null, arrayList);
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                int intValue = ((Integer) arrayList2.get(i6)).intValue();
                int i7 = gea.b;
                ebc K2 = ebc.K(gea.class);
                K2.d = i6;
                K2.A = intValue;
                arrayList.add(K2);
            }
            if (!aec.n()) {
                int i8 = 5;
                if (aec.n()) {
                    i = 5;
                } else {
                    i = 3;
                }
                int max = Math.max(0, i - aec.c());
                if (max > 0) {
                    str = nd6.H(',', "AddAccountInfo1", max).concat(" ");
                } else {
                    str = "";
                }
                if (!aec.n()) {
                    i8 = 3;
                }
                arrayList.add(ebc.C(TextUtils.concat(str, hm.N2(nd6.H(',', "AddAccountInfo2", i8), -1, 0, new bec(this, (byte) 3), null))));
            } else {
                arrayList.add(ebc.C(null));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = nd6.M0(2131748465, null);
        int i9 = fec.b;
        ebc K3 = ebc.K(fec.class);
        K3.d = 11;
        K3.k = 2131232201;
        K3.m = M03;
        K3.n = null;
        K3.A = 0;
        K3.s = true;
        arrayList.add(K3);
        arrayList.add(ebc.B(-4, null));
    }

    @Override
    public final CharSequence a0() {
        return nd6.M0(2131751267, null);
    }

    @Override
    public final void b0(ebc ebcVar, View view) {
        boolean z;
        long j;
        int i = 0;
        Integer num = null;
        if (ebcVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!aec.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!aec.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new rj6(num.intValue()));
            } else if (!aec.n()) {
                showDialog(new j66(7, this.currentAccount, null, getParentActivity(), this));
            }
        } else if (ebcVar.H(gea.class)) {
            int i3 = ebcVar.A;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i3);
            }
        } else {
            int i4 = ebcVar.d;
            if (i4 != 1 && i4 != 9) {
                if (i4 == 2) {
                    this.K = null;
                    wa waVar = this.y;
                    if (waVar != null) {
                        waVar.g3.O(true);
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
                    presentFragment(new ji2(this.O, j, new cec(this, (byte) 1)));
                    return;
                } else if (i4 == 5) {
                    presentFragment(new se6());
                    return;
                } else if (i4 == 4) {
                    presentFragment(new aw7());
                    return;
                } else if (i4 == 6) {
                    presentFragment(new sh2());
                    return;
                } else if (i4 == 7) {
                    presentFragment(new u8(3));
                    return;
                } else if (i4 == 8) {
                    presentFragment(new vf1(null));
                    return;
                } else if (i4 == 11) {
                    presentFragment(new org.telegram.ui.ActionBar.e(null));
                    return;
                } else {
                    return;
                }
            }
            Activity parentActivity = getParentActivity();
            String M0 = nd6.M0(2131751171, null);
            String M02 = nd6.M0(2131751176, null);
            TL_account.TL_birthday tL_birthday = this.K;
            cec cecVar = new cec(this, (byte) 0);
            if (tL_birthday != null) {
                z = true;
            } else {
                z = false;
            }
            showDialog((my0) jk.l(parentActivity, M0, M02, tL_birthday, cecVar, null, false, z, getResourceProvider()).b);
        }
    }

    @Override
    public final boolean c0(ebc ebcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        jt2 jt2Var;
        setHasOwnBackground(true);
        dec decVar = new dec(this, context, nd6.M0(2131751161, null), this.resourceProvider, (byte) 0);
        this.e = decVar;
        decVar.setDivider(true);
        dec decVar2 = this.e;
        decVar2.getClass();
        decVar2.d(new l82(decVar2, (byte) 1));
        dec decVar3 = new dec(this, context, nd6.M0(2131751159, null), this.resourceProvider, (byte) 1);
        this.f = decVar3;
        decVar3.d(new l82(decVar3, (byte) 1));
        String M0 = nd6.M0(2131751187, null);
        ye7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        gs gsVar = messagesController.m4;
        if (p) {
            jt2Var = gsVar.t1;
        } else {
            jt2Var = gsVar.s1;
        }
        dec decVar4 = new dec(this, context, M0, jt2Var.f(), this.resourceProvider);
        this.h = decVar4;
        decVar4.setShowLimitWhenEmpty(true);
        j0();
        this.r = hm.N2(nd6.M0(2131751186, null), -1, 0, new bec(this, (byte) 0), null);
        super.createView(context);
        wa waVar = this.a;
        this.y = waVar;
        waVar.t1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231245);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 26));
        this.x = this.simpleActionBar.u(nd6.M0(2131745642, null));
        f0(false);
        i0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<TL_account.TL_connectedBot> arrayList;
        if (i == op7.E0) {
            i0();
        } else if (i == 2) {
            wa waVar = this.y;
            if (waVar != null) {
                waVar.g3.O(true);
            }
        } else if (i == op7.k0) {
            j0();
            wa waVar2 = this.y;
            if (waVar2 != null) {
                waVar2.g3.O(true);
            }
        } else if (i == op7.c4) {
            TL_account.connectedBots connectedbots = y41.a(this.currentAccount).c;
            if (connectedbots == null || (arrayList = connectedbots.connected_bots) == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            wa waVar3 = this.y;
            if (waVar3 != null) {
                waVar3.g3.O(true);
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
                    String M0 = nd6.M0(2131746549, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = nd6.M0(2131746550, null);
                    alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                    showDialog(ieVar);
                }
            } else {
                d41.e0(tL_error);
            }
            if (z) {
                int i = userFull.flags;
                if (tL_birthday != null) {
                    userFull.flags = i | 32;
                } else {
                    userFull.flags = i & (-33);
                }
                userFull.birthday = tL_birthday;
                getMessagesStorage().l2(userFull, false);
            }
        } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
            this.x.b(false);
            yqb.x(null, 2131743502, d41.b0(this), null);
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
    public final u99 getListViewForSimpleGlass() {
        return this.y;
    }

    public final void h0(boolean z) {
        long j;
        int i;
        if (!this.x.y.f) {
            if (z && TextUtils.isEmpty(this.e.getText())) {
                xx0.APP_ERROR.a();
                dec decVar = this.e;
                int i2 = -this.R;
                this.R = i2;
                hm.A3(i2, decVar, null);
                return;
            }
            this.x.b(true);
            TLRPC.User f = getUserConfig().f();
            TLRPC.UserFull Z1 = getMessagesController().Z1(getUserConfig().e());
            if (f != null && Z1 != null) {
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
                    Z1.about = charSequence3;
                    updateprofile.about = charSequence3;
                    boolean isEmpty = TextUtils.isEmpty(charSequence3);
                    int i3 = Z1.flags;
                    if (isEmpty) {
                        i = i3 & (-3);
                    } else {
                        i = i3 | 2;
                    }
                    Z1.flags = i;
                    arrayList.add(updateprofile);
                }
                TL_account.TL_birthday tL_birthday = Z1.birthday;
                if (!e0(this.I, this.K)) {
                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                    TL_account.TL_birthday tL_birthday2 = this.K;
                    int i4 = Z1.flags2;
                    if (tL_birthday2 != null) {
                        Z1.flags2 = i4 | 32;
                        Z1.birthday = tL_birthday2;
                        updatebirthday.flags |= 1;
                        updatebirthday.birthday = tL_birthday2;
                    } else {
                        Z1.flags2 = i4 & (-33);
                        Z1.birthday = null;
                    }
                    arrayList.add(updatebirthday);
                    getMessagesController().k2();
                    op7.f(this.currentAccount).k(op7.j5, new Object[0]);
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
                    updatepersonalchannel.channel = ye7.j1(this.L);
                    TLRPC.Chat chat2 = this.L;
                    int i5 = Z1.flags;
                    if (chat2 != null) {
                        Z1.flags = i5 | 64;
                        long j3 = Z1.personal_channel_id;
                        long j4 = chat2.id;
                        if (j3 != j4) {
                            Z1.personal_channel_message = 0;
                        }
                        Z1.personal_channel_id = j4;
                    } else {
                        Z1.flags = i5 & (-65);
                        Z1.personal_channel_message = 0;
                        Z1.personal_channel_id = 0L;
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
                    this.getConnectionsManager().sendRequest(tLObject, new mo0(userInfoActivity, tLObject, tL_birthday, Z1, iArr, arrayList, (byte) 6), 1024);
                    i6++;
                    this = userInfoActivity;
                }
                UserInfoActivity userInfoActivity2 = this;
                userInfoActivity2.getMessagesStorage().l2(Z1, false);
                userInfoActivity2.getUserConfig().u(true);
                op7.f(userInfoActivity2.currentAccount).k(op7.j0, new Object[0]);
                op7 f2 = op7.f(userInfoActivity2.currentAccount);
                int i7 = ye7.t5;
                f2.k(2, 1);
            }
        }
    }

    public final void i0() {
        boolean z;
        ncc nccVar;
        if (!this.P) {
            TLRPC.UserFull Z1 = getMessagesController().Z1(getUserConfig().e());
            if (Z1 == null) {
                getMessagesController().p3(getClassGuid(), getUserConfig().f(), true);
                return;
            }
            TLRPC.User user = Z1.user;
            if (user == null) {
                user = getUserConfig().f();
            }
            if (user == null) {
                return;
            }
            dec decVar = this.e;
            String str = user.first_name;
            this.F = str;
            decVar.setText(str);
            dec decVar2 = this.f;
            String str2 = user.last_name;
            this.G = str2;
            decVar2.setText(str2);
            dec decVar3 = this.h;
            String str3 = Z1.about;
            this.H = str3;
            decVar3.setText(str3);
            TL_account.TL_birthday tL_birthday = Z1.birthday;
            this.I = tL_birthday;
            this.K = tL_birthday;
            if ((Z1.flags2 & 64) != 0) {
                this.J = Z1.personal_channel_id;
                this.L = getMessagesController().N0(Long.valueOf(this.J));
            } else {
                this.J = 0L;
                this.L = null;
            }
            boolean z2 = false;
            if (Z1.business_work_hours != null) {
                z = true;
            } else {
                z = false;
            }
            this.M = z;
            if (Z1.business_location != null) {
                z2 = true;
            }
            this.N = z2;
            f0(true);
            wa waVar = this.y;
            if (waVar != null && (nccVar = waVar.g3) != null) {
                nccVar.O(true);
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
        getNotificationCenter().b(this, op7.E0);
        getNotificationCenter().b(this, op7.k0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, op7.c4);
        getContactsController().D(false);
        y41.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, op7.E0);
        getNotificationCenter().n(this, op7.k0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, op7.c4);
        super.onFragmentDestroy();
        if (!this.Q) {
            h0(false);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        eec eecVar = this.O;
        eecVar.b = false;
        eecVar.e.add(new bec(this, (byte) 1));
        if (!eecVar.b && !eecVar.c) {
            eecVar.c = true;
            TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
            tL_channels_getAdminedPublicChannels.for_personal = true;
            ConnectionsManager.getInstance(eecVar.a).sendRequest(tL_channels_getAdminedPublicChannels, new qs9(eecVar, (byte) 21));
        }
        this.s = null;
        wa waVar = this.y;
        if (waVar != null) {
            waVar.g3.O(true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
