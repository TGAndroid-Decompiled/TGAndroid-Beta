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
public class UserInfoActivity extends sec implements kr7 {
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
    public ggc e;
    public ggc f;
    public int firstNameRow;
    public ggc h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public oqa x;
    public va y;
    public int n = Integer.MIN_VALUE;
    public ArrayList w = new ArrayList();
    public final ArrayList E = new ArrayList();
    public final hgc O = new hgc(this.currentAccount);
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
            return ue6.D0().n0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(2, tL_birthday.month - 1);
        calendar2.set(5, tL_birthday.day);
        return ue6.D0().p0().format(calendar2.getTimeInMillis());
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
    public final void Z(ArrayList arrayList, qec qecVar) {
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
            if (dgc.h(i2).o() && this.currentAccount != i2) {
                arrayList3.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList3, new fsa((byte) 13));
        arrayList.add(hdc.v(ue6.M0(2131751181, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(hdc.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(hdc.k(this.f));
        arrayList.add(hdc.C(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(hdc.k(this.h));
        arrayList.add(hdc.D(this.r));
        TLRPC.User f = getUserConfig().f();
        pp1.o(2131751290, null, arrayList);
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(nga.i(7, -11154873, -14175180, 2131232720, psb.l(new StringBuilder("+"), f.phone, pb8.f()), ue6.M0(2131743903, null), null));
        }
        this.usernameRow = arrayList.size();
        if (rgc.p(f) != null) {
            arrayList.add(nga.i(8, -1007845, -1996271, 2131231103, "@" + rgc.p(f), ue6.M0(2131743319, null), null));
        } else {
            arrayList.add(nga.i(8, -1007845, -1996271, 2131231103, ue6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        TL_account.TL_birthday tL_birthday = this.K;
        if (tL_birthday != null) {
            arrayList.add(nga.i(9, -14899731, -15431455, 2131231087, d0(tL_birthday), ue6.M0(2131751760, null), null));
        } else {
            arrayList.add(nga.i(9, -14899731, -15431455, 2131231087, ue6.M0(2131754457, null), null, null));
        }
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = ue6.M0(2131751198, null);
            if (!v.isEmpty()) {
                int i3 = 0;
                while (true) {
                    if (i3 >= v.size()) {
                        break;
                    } else if (v.get(i3) instanceof TLRPC.TL_privacyValueAllowContacts) {
                        M0 = ue6.M0(2131751198, null);
                        break;
                    } else {
                        if ((v.get(i3) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i3) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                            M0 = ue6.M0(2131751199, null);
                        }
                        i3++;
                    }
                }
            }
            this.s = gl.E2(gl.O2(M0, -1, 0, new egc(this, (byte) 2), null), true);
        }
        arrayList.add(hdc.D(this.s));
        this.channelRow = arrayList.size();
        if (this.L == null) {
            arrayList.add(nga.i(3, -1007845, -1996271, 2131232155, ue6.M0(2131751188, null), null, ue6.M0(2131751193, null)));
        } else {
            arrayList.add(nga.i(3, -1007845, -1996271, 2131232155, ue6.M0(2131751188, null), this.L.title, null));
        }
        if (this.M) {
            arrayList.add(nga.i(4, -881871, -1940716, 2131231153, ue6.M0(2131751184, null), null, null));
        }
        if (this.N) {
            arrayList.add(nga.i(5, -765355, -2148011, 2131231134, ue6.M0(2131751182, null), null, null));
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
                TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                if (X1 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(rgc.r(X1));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(nga.i(6, -3903756, -6335009, 2131232588, ue6.M0(2131751187, null), sb, null));
        } else {
            arrayList2 = arrayList3;
            arrayList.add(nga.i(6, -3903756, -6335009, 2131232588, xpb.b(ue6.M0(2131751187, null)), null, null));
        }
        arrayList.add(hdc.C(-3, ue6.M0(2131751186, null)));
        if (dgc.c() < 4) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = ue6.M0(2131754477, null);
            int i5 = igc.b;
            hdc L = hdc.L(igc.class);
            L.d = 10;
            L.k = 2131232495;
            L.m = M02;
            L.n = null;
            L.A = 0;
            L.r = true;
            arrayList.add(L);
        }
        if (!arrayList2.isEmpty()) {
            if (!z) {
                pp1.o(2131745210, null, arrayList);
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                int intValue = ((Integer) arrayList2.get(i6)).intValue();
                int i7 = lga.b;
                hdc L2 = hdc.L(lga.class);
                L2.d = i6;
                L2.A = intValue;
                arrayList.add(L2);
            }
            if (!dgc.n()) {
                int i8 = 5;
                if (dgc.n()) {
                    i = 5;
                } else {
                    i = 3;
                }
                int max = Math.max(0, i - dgc.c());
                if (max > 0) {
                    str = ue6.H(',', "AddAccountInfo1", max).concat(" ");
                } else {
                    str = "";
                }
                if (!dgc.n()) {
                    i8 = 3;
                }
                arrayList.add(hdc.D(TextUtils.concat(str, gl.O2(ue6.H(',', "AddAccountInfo2", i8), -1, 0, new egc(this, (byte) 3), null))));
            } else {
                arrayList.add(hdc.D(null));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = ue6.M0(2131748489, null);
        int i9 = igc.b;
        hdc L3 = hdc.L(igc.class);
        L3.d = 11;
        L3.k = 2131232203;
        L3.m = M03;
        L3.n = null;
        L3.A = 0;
        L3.s = true;
        arrayList.add(L3);
        arrayList.add(hdc.C(-4, null));
    }

    @Override
    public final CharSequence a0() {
        return ue6.M0(2131751291, null);
    }

    @Override
    public final void b0(hdc hdcVar, View view) {
        boolean z;
        long j;
        int i = 0;
        Integer num = null;
        if (hdcVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!dgc.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!dgc.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new xk6(num.intValue()));
            } else if (!dgc.n()) {
                showDialog(new o76(7, this.currentAccount, null, getParentActivity(), this));
            }
        } else if (hdcVar.I(lga.class)) {
            int i3 = hdcVar.A;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i3);
            }
        } else {
            int i4 = hdcVar.d;
            if (i4 != 1 && i4 != 9) {
                if (i4 == 2) {
                    this.K = null;
                    va vaVar = this.y;
                    if (vaVar != null) {
                        vaVar.g3.O(true);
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
                    presentFragment(new ei2(this.O, j, new fgc(this, (byte) 1)));
                    return;
                } else if (i4 == 5) {
                    presentFragment(new zf6());
                    return;
                } else if (i4 == 4) {
                    presentFragment(new dy7());
                    return;
                } else if (i4 == 6) {
                    presentFragment(new oh2());
                    return;
                } else if (i4 == 7) {
                    presentFragment(new u8(3));
                    return;
                } else if (i4 == 8) {
                    presentFragment(new jf1(null));
                    return;
                } else if (i4 == 11) {
                    presentFragment(new org.telegram.ui.ActionBar.e(null));
                    return;
                } else {
                    return;
                }
            }
            Activity parentActivity = getParentActivity();
            String M0 = ue6.M0(2131751195, null);
            String M02 = ue6.M0(2131751200, null);
            TL_account.TL_birthday tL_birthday = this.K;
            fgc fgcVar = new fgc(this, (byte) 0);
            if (tL_birthday != null) {
                z = true;
            } else {
                z = false;
            }
            showDialog((yx0) ij.l(parentActivity, M0, M02, tL_birthday, fgcVar, null, false, z, getResourceProvider()).a);
        }
    }

    @Override
    public final boolean c0(hdc hdcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        gt2 gt2Var;
        setHasOwnBackground(true);
        ggc ggcVar = new ggc(this, context, ue6.M0(2131751185, null), this.resourceProvider, (byte) 0);
        this.e = ggcVar;
        ggcVar.setDivider(true);
        ggc ggcVar2 = this.e;
        ggcVar2.getClass();
        k82 k82Var = new k82(ggcVar2, (byte) 1);
        gv3 gv3Var = ggcVar2.d;
        gv3Var.setImeOptions(6);
        gv3Var.setOnEditorActionListener(new ky1(k82Var, (byte) 2));
        ggc ggcVar3 = new ggc(this, context, ue6.M0(2131751183, null), this.resourceProvider, (byte) 1);
        this.f = ggcVar3;
        k82 k82Var2 = new k82(ggcVar3, (byte) 1);
        gv3 gv3Var2 = ggcVar3.d;
        gv3Var2.setImeOptions(6);
        gv3Var2.setOnEditorActionListener(new ky1(k82Var2, (byte) 2));
        String M0 = ue6.M0(2131751211, null);
        fg7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        fr frVar = messagesController.l4;
        if (p) {
            gt2Var = frVar.u1;
        } else {
            gt2Var = frVar.t1;
        }
        ggc ggcVar4 = new ggc(this, context, M0, gt2Var.f(), this.resourceProvider);
        this.h = ggcVar4;
        ggcVar4.setShowLimitWhenEmpty(true);
        j0();
        this.r = gl.O2(ue6.M0(2131751210, null), -1, 0, new egc(this, (byte) 0), null);
        super.createView(context);
        va vaVar = this.a;
        this.y = vaVar;
        vaVar.x1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 25));
        this.x = this.simpleActionBar.C(1, ue6.M0(2131745664, null), null, null);
        f0(false);
        i0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<TL_account.TL_connectedBot> arrayList;
        if (i == or7.E0) {
            i0();
        } else if (i == 2) {
            va vaVar = this.y;
            if (vaVar != null) {
                vaVar.g3.O(true);
            }
        } else if (i == or7.k0) {
            j0();
            va vaVar2 = this.y;
            if (vaVar2 != null) {
                vaVar2.g3.O(true);
            }
        } else if (i == or7.b4) {
            TL_account.connectedBots connectedbots = k41.a(this.currentAccount).c;
            if (connectedbots == null || (arrayList = connectedbots.connected_bots) == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            va vaVar3 = this.y;
            if (vaVar3 != null) {
                vaVar3.g3.O(true);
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
                    String M0 = ue6.M0(2131746571, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = ue6.M0(2131746572, null);
                    alertDialog$Builder.j(ue6.M0(2131747548, null), null);
                    showDialog(hdVar);
                }
            } else {
                p31.e0(tL_error);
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
            psb.y(null, 2131743524, p31.b0(this), null);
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
    public final ub9 getListViewForSimpleGlass() {
        return this.y;
    }

    public final void h0(boolean z) {
        long j;
        int i;
        if (!this.x.y.f) {
            if (z && TextUtils.isEmpty(this.e.getText())) {
                jx0.APP_ERROR.a();
                ggc ggcVar = this.e;
                int i2 = -this.R;
                this.R = i2;
                gl.B3(i2, ggcVar, null);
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
                    or7.f(this.currentAccount).k(or7.j5, new Object[0]);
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
                    updatepersonalchannel.channel = fg7.i1(this.L);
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
                    this.getConnectionsManager().sendRequest(tLObject, new xn0(userInfoActivity, tLObject, tL_birthday, Y1, iArr, arrayList, (byte) 7), 1024);
                    i6++;
                    this = userInfoActivity;
                }
                UserInfoActivity userInfoActivity2 = this;
                userInfoActivity2.getMessagesStorage().l2(Y1, false);
                userInfoActivity2.getUserConfig().u(true);
                or7.f(userInfoActivity2.currentAccount).k(or7.j0, new Object[0]);
                or7 f2 = or7.f(userInfoActivity2.currentAccount);
                int i7 = fg7.s5;
                f2.k(2, 1);
            }
        }
    }

    public final void i0() {
        boolean z;
        qec qecVar;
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
            ggc ggcVar = this.e;
            String str = user.first_name;
            this.F = str;
            ggcVar.setText(str);
            ggc ggcVar2 = this.f;
            String str2 = user.last_name;
            this.G = str2;
            ggcVar2.setText(str2);
            ggc ggcVar3 = this.h;
            String str3 = Y1.about;
            this.H = str3;
            ggcVar3.setText(str3);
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
            va vaVar = this.y;
            if (vaVar != null && (qecVar = vaVar.g3) != null) {
                qecVar.O(true);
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
        getNotificationCenter().b(this, or7.E0);
        getNotificationCenter().b(this, or7.k0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, or7.b4);
        getContactsController().D(false);
        k41.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, or7.E0);
        getNotificationCenter().n(this, or7.k0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, or7.b4);
        super.onFragmentDestroy();
        if (!this.Q) {
            h0(false);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        hgc hgcVar = this.O;
        hgcVar.b = false;
        hgcVar.e.add(new egc(this, (byte) 1));
        if (!hgcVar.b && !hgcVar.c) {
            hgcVar.c = true;
            TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
            tL_channels_getAdminedPublicChannels.for_personal = true;
            ConnectionsManager.getInstance(hgcVar.a).sendRequest(tL_channels_getAdminedPublicChannels, new su9(hgcVar, (byte) 21));
        }
        this.s = null;
        va vaVar = this.y;
        if (vaVar != null) {
            vaVar.g3.O(true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
