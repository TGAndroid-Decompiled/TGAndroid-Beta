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
public class UserInfoActivity extends qec implements jr7 {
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
    public egc e;
    public egc f;
    public int firstNameRow;
    public egc h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public nqa x;
    public va y;
    public int n = Integer.MIN_VALUE;
    public ArrayList w = new ArrayList();
    public final ArrayList E = new ArrayList();
    public final fgc O = new fgc(this.currentAccount);
    public boolean Q = false;
    public int R = -4;

    public static String c0(TL_account.TL_birthday tL_birthday) {
        if (tL_birthday == null) {
            return "—";
        }
        if ((tL_birthday.flags & 1) != 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(1, tL_birthday.year);
            calendar.set(2, tL_birthday.month - 1);
            calendar.set(5, tL_birthday.day);
            return ve6.D0().n0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(2, tL_birthday.month - 1);
        calendar2.set(5, tL_birthday.day);
        return ve6.D0().p0().format(calendar2.getTimeInMillis());
    }

    public static boolean d0(TL_account.TL_birthday tL_birthday, TL_account.TL_birthday tL_birthday2) {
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
    public final void Y(ArrayList arrayList, oec oecVar) {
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
            if (bgc.h(i2).o() && this.currentAccount != i2) {
                arrayList3.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList3, new esa((byte) 13));
        arrayList.add(fdc.v(ve6.M0(2131751181, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(fdc.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(fdc.k(this.f));
        arrayList.add(fdc.C(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(fdc.k(this.h));
        arrayList.add(fdc.D(this.r));
        TLRPC.User f = getUserConfig().f();
        pp1.o(2131751290, null, arrayList);
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(mga.i(7, -11154873, -14175180, 2131232719, nsb.l(new StringBuilder("+"), f.phone, ob8.f()), ve6.M0(2131743905, null), null));
        }
        this.usernameRow = arrayList.size();
        if (ogc.p(f) != null) {
            arrayList.add(mga.i(8, -1007845, -1996271, 2131231103, "@" + ogc.p(f), ve6.M0(2131743321, null), null));
        } else {
            arrayList.add(mga.i(8, -1007845, -1996271, 2131231103, ve6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        TL_account.TL_birthday tL_birthday = this.K;
        if (tL_birthday != null) {
            arrayList.add(mga.i(9, -14899731, -15431455, 2131231087, c0(tL_birthday), ve6.M0(2131751760, null), null));
        } else {
            arrayList.add(mga.i(9, -14899731, -15431455, 2131231087, ve6.M0(2131754457, null), null, null));
        }
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = ve6.M0(2131751198, null);
            if (!v.isEmpty()) {
                int i3 = 0;
                while (true) {
                    if (i3 >= v.size()) {
                        break;
                    } else if (v.get(i3) instanceof TLRPC.TL_privacyValueAllowContacts) {
                        M0 = ve6.M0(2131751198, null);
                        break;
                    } else {
                        if ((v.get(i3) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i3) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                            M0 = ve6.M0(2131751199, null);
                        }
                        i3++;
                    }
                }
            }
            this.s = gl.E2(gl.O2(M0, -1, 0, new cgc(this, (byte) 2), null), true);
        }
        arrayList.add(fdc.D(this.s));
        this.channelRow = arrayList.size();
        if (this.L == null) {
            arrayList.add(mga.i(3, -1007845, -1996271, 2131232155, ve6.M0(2131751188, null), null, ve6.M0(2131751193, null)));
        } else {
            arrayList.add(mga.i(3, -1007845, -1996271, 2131232155, ve6.M0(2131751188, null), this.L.title, null));
        }
        if (this.M) {
            arrayList.add(mga.i(4, -881871, -1940716, 2131231153, ve6.M0(2131751184, null), null, null));
        }
        if (this.N) {
            arrayList.add(mga.i(5, -765355, -2148011, 2131231134, ve6.M0(2131751182, null), null, null));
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
                    sb.append(ogc.r(X1));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(mga.i(6, -3903756, -6335009, 2131232587, ve6.M0(2131751187, null), sb, null));
        } else {
            arrayList2 = arrayList3;
            arrayList.add(mga.i(6, -3903756, -6335009, 2131232587, vpb.b(ve6.M0(2131751187, null)), null, null));
        }
        arrayList.add(fdc.C(-3, ve6.M0(2131751186, null)));
        if (bgc.c() < 4) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = ve6.M0(2131754477, null);
            int i5 = ggc.b;
            fdc L = fdc.L(ggc.class);
            L.d = 10;
            L.k = 2131232494;
            L.m = M02;
            L.n = null;
            L.A = 0;
            L.r = true;
            arrayList.add(L);
        }
        if (!arrayList2.isEmpty()) {
            if (!z) {
                pp1.o(2131745212, null, arrayList);
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                int intValue = ((Integer) arrayList2.get(i6)).intValue();
                int i7 = kga.b;
                fdc L2 = fdc.L(kga.class);
                L2.d = i6;
                L2.A = intValue;
                arrayList.add(L2);
            }
            if (!bgc.n()) {
                int i8 = 5;
                if (bgc.n()) {
                    i = 5;
                } else {
                    i = 3;
                }
                int max = Math.max(0, i - bgc.c());
                if (max > 0) {
                    str = ve6.H(',', "AddAccountInfo1", max).concat(" ");
                } else {
                    str = "";
                }
                if (!bgc.n()) {
                    i8 = 3;
                }
                arrayList.add(fdc.D(TextUtils.concat(str, gl.O2(ve6.H(',', "AddAccountInfo2", i8), -1, 0, new cgc(this, (byte) 3), null))));
            } else {
                arrayList.add(fdc.D(null));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = ve6.M0(2131748489, null);
        int i9 = ggc.b;
        fdc L3 = fdc.L(ggc.class);
        L3.d = 11;
        L3.k = 2131232203;
        L3.m = M03;
        L3.n = null;
        L3.A = 0;
        L3.s = true;
        arrayList.add(L3);
        arrayList.add(fdc.C(-4, null));
    }

    @Override
    public final CharSequence Z() {
        return ve6.M0(2131751291, null);
    }

    @Override
    public final void a0(fdc fdcVar, View view) {
        boolean z;
        long j;
        int i = 0;
        Integer num = null;
        if (fdcVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!bgc.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!bgc.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new yk6(num.intValue()));
            } else if (!bgc.n()) {
                showDialog(new p76(7, this.currentAccount, null, getParentActivity(), this));
            }
        } else if (fdcVar.I(kga.class)) {
            int i3 = fdcVar.A;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i3);
            }
        } else {
            int i4 = fdcVar.d;
            if (i4 != 1 && i4 != 9) {
                if (i4 == 2) {
                    this.K = null;
                    va vaVar = this.y;
                    if (vaVar != null) {
                        vaVar.g3.O(true);
                    }
                    e0(true);
                    return;
                } else if (i4 == 3) {
                    TLRPC.Chat chat = this.L;
                    if (chat == null) {
                        j = 0;
                    } else {
                        j = chat.id;
                    }
                    presentFragment(new ei2(this.O, j, new dgc(this, (byte) 1)));
                    return;
                } else if (i4 == 5) {
                    presentFragment(new ag6());
                    return;
                } else if (i4 == 4) {
                    presentFragment(new cy7());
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
            String M0 = ve6.M0(2131751195, null);
            String M02 = ve6.M0(2131751200, null);
            TL_account.TL_birthday tL_birthday = this.K;
            dgc dgcVar = new dgc(this, (byte) 0);
            if (tL_birthday != null) {
                z = true;
            } else {
                z = false;
            }
            showDialog((yx0) ij.l(parentActivity, M0, M02, tL_birthday, dgcVar, null, false, z, getResourceProvider()).a);
        }
    }

    @Override
    public final boolean b0(fdc fdcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        gt2 gt2Var;
        setHasOwnBackground(true);
        egc egcVar = new egc(this, context, ve6.M0(2131751185, null), this.resourceProvider, (byte) 0);
        this.e = egcVar;
        egcVar.setDivider(true);
        egc egcVar2 = this.e;
        egcVar2.getClass();
        k82 k82Var = new k82(egcVar2, (byte) 1);
        hv3 hv3Var = egcVar2.d;
        hv3Var.setImeOptions(6);
        hv3Var.setOnEditorActionListener(new ky1(k82Var, (byte) 2));
        egc egcVar3 = new egc(this, context, ve6.M0(2131751183, null), this.resourceProvider, (byte) 1);
        this.f = egcVar3;
        k82 k82Var2 = new k82(egcVar3, (byte) 1);
        hv3 hv3Var2 = egcVar3.d;
        hv3Var2.setImeOptions(6);
        hv3Var2.setOnEditorActionListener(new ky1(k82Var2, (byte) 2));
        String M0 = ve6.M0(2131751211, null);
        fg7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        fr frVar = messagesController.l4;
        if (p) {
            gt2Var = frVar.u1;
        } else {
            gt2Var = frVar.t1;
        }
        egc egcVar4 = new egc(this, context, M0, gt2Var.f(), this.resourceProvider);
        this.h = egcVar4;
        egcVar4.setShowLimitWhenEmpty(true);
        i0();
        this.r = gl.O2(ve6.M0(2131751210, null), -1, 0, new cgc(this, (byte) 0), null);
        super.createView(context);
        va vaVar = this.a;
        this.y = vaVar;
        vaVar.x1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && ((ActionBarLayout) xn5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 25));
        this.x = this.simpleActionBar.C(1, ve6.M0(2131745666, null), null, null);
        e0(false);
        h0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<TL_account.TL_connectedBot> arrayList;
        if (i == nr7.E0) {
            h0();
        } else if (i == 2) {
            va vaVar = this.y;
            if (vaVar != null) {
                vaVar.g3.O(true);
            }
        } else if (i == nr7.k0) {
            i0();
            va vaVar2 = this.y;
            if (vaVar2 != null) {
                vaVar2.g3.O(true);
            }
        } else if (i == nr7.b4) {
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

    public final void e0(boolean z) {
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
                if (TextUtils.equals(str2, this.h.getText().toString()) && d0(this.I, this.K)) {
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

    public final void f0(TLRPC.TL_error tL_error, TLObject tLObject, TL_account.TL_birthday tL_birthday, TLRPC.UserFull userFull, TLObject tLObject2, int[] iArr, ArrayList arrayList) {
        String str;
        if (tL_error != null) {
            this.x.b(false);
            boolean z = tLObject instanceof TL_account.updateBirthday;
            if (z && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                    String M0 = ve6.M0(2131746573, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = ve6.M0(2131746574, null);
                    alertDialog$Builder.j(ve6.M0(2131747550, null), null);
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
            nsb.y(null, 2131743526, p31.b0(this), null);
        } else {
            this.Q = true;
            int i2 = iArr[0] + 1;
            iArr[0] = i2;
            if (i2 == arrayList.size()) {
                finishFragment();
            }
        }
    }

    public final void g0(boolean z) {
        long j;
        int i;
        if (!this.x.y.f) {
            if (z && TextUtils.isEmpty(this.e.getText())) {
                jx0.APP_ERROR.a();
                egc egcVar = this.e;
                int i2 = -this.R;
                this.R = i2;
                gl.B3(i2, egcVar, null);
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
                if (!d0(this.I, this.K)) {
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
                    nr7.f(this.currentAccount).k(nr7.j5, new Object[0]);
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
                nr7.f(userInfoActivity2.currentAccount).k(nr7.j0, new Object[0]);
                nr7 f2 = nr7.f(userInfoActivity2.currentAccount);
                int i7 = fg7.s5;
                f2.k(2, 1);
            }
        }
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
        return this.y;
    }

    public final void h0() {
        boolean z;
        oec oecVar;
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
            egc egcVar = this.e;
            String str = user.first_name;
            this.F = str;
            egcVar.setText(str);
            egc egcVar2 = this.f;
            String str2 = user.last_name;
            this.G = str2;
            egcVar2.setText(str2);
            egc egcVar3 = this.h;
            String str3 = Y1.about;
            this.H = str3;
            egcVar3.setText(str3);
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
            e0(true);
            va vaVar = this.y;
            if (vaVar != null && (oecVar = vaVar.g3) != null) {
                oecVar.O(true);
            }
            this.P = true;
        }
    }

    public final void i0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UserInfoActivity.i0():void");
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, nr7.E0);
        getNotificationCenter().b(this, nr7.k0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, nr7.b4);
        getContactsController().D(false);
        k41.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, nr7.E0);
        getNotificationCenter().n(this, nr7.k0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, nr7.b4);
        super.onFragmentDestroy();
        if (!this.Q) {
            g0(false);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        fgc fgcVar = this.O;
        fgcVar.b = false;
        fgcVar.e.add(new cgc(this, (byte) 1));
        if (!fgcVar.b && !fgcVar.c) {
            fgcVar.c = true;
            TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
            tL_channels_getAdminedPublicChannels.for_personal = true;
            ConnectionsManager.getInstance(fgcVar.a).sendRequest(tL_channels_getAdminedPublicChannels, new ru9(fgcVar, (byte) 21));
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
