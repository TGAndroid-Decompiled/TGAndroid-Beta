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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public class UserInfoActivity extends mgf implements ss7 {
    public String I;
    public String J;
    public String K;
    public elb L;
    public long M;
    public elb N;
    public iqb O;
    public boolean P;
    public boolean Q;
    public boolean S;
    public int addAccountRow;
    public int bioRow;
    public int birthdayRow;
    public int channelRow;
    public cif e;
    public cif f;
    public int firstNameRow;
    public cif h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public soa x;
    public za y;
    public int n = Integer.MIN_VALUE;
    public ArrayList w = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final p39 R = new p39(this.currentAccount, (byte) 2);
    public boolean T = false;
    public int U = -4;

    public static String k0(elb elbVar) {
        if (elbVar == null) {
            return "—";
        }
        if ((elbVar.flags & 1) != 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(1, elbVar.year);
            calendar.set(2, elbVar.month - 1);
            calendar.set(5, elbVar.day);
            return rf6.D0().n0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(2, elbVar.month - 1);
        calendar2.set(5, elbVar.day);
        return rf6.D0().p0().format(calendar2.getTimeInMillis());
    }

    public static boolean l0(elb elbVar, elb elbVar2) {
        boolean z;
        boolean z2;
        if (elbVar == null) {
            z = true;
        } else {
            z = false;
        }
        if (elbVar2 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2 || (elbVar != null && (elbVar.day != elbVar2.day || elbVar.month != elbVar2.month || elbVar.year != elbVar2.year))) {
            return false;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        qs2 qs2Var;
        setHasOwnBackground(true);
        cif cifVar = new cif(this, context, rf6.M0(2131751151, null), this.resourceProvider, (byte) 0);
        this.e = cifVar;
        cifVar.setDivider(true);
        cif cifVar2 = this.e;
        cifVar2.getClass();
        cifVar2.d(new r72(cifVar2, (byte) 1));
        cif cifVar3 = new cif(this, context, rf6.M0(2131751149, null), this.resourceProvider, (byte) 1);
        this.f = cifVar3;
        cifVar3.d(new r72(cifVar3, (byte) 1));
        String M0 = rf6.M0(2131751177, null);
        gg7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        us usVar = messagesController.r4;
        if (p) {
            qs2Var = usVar.D1;
        } else {
            qs2Var = usVar.C1;
        }
        cif cifVar4 = new cif(this, context, M0, qs2Var.f(), this.resourceProvider);
        this.h = cifVar4;
        cifVar4.setShowLimitWhenEmpty(true);
        q0();
        this.r = pm.S2(rf6.M0(2131751176, null), -1, 0, new aif(this, (byte) 0), null);
        super.createView(context);
        za zaVar = this.a;
        this.y = zaVar;
        zaVar.z1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u4f(this, (byte) 6));
        this.x = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        m0(false);
        p0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<hub> arrayList;
        if (i == ws7.G0) {
            p0();
        } else if (i == 2) {
            za zaVar = this.y;
            if (zaVar != null) {
                zaVar.j3.O(true);
            }
        } else if (i == ws7.m0) {
            q0();
            za zaVar2 = this.y;
            if (zaVar2 != null) {
                zaVar2.j3.O(true);
            }
        } else if (i == ws7.h4) {
            aed aedVar = e51.a(this.currentAccount).c;
            if (aedVar == null || (arrayList = aedVar.connected_bots) == null) {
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
    public final void e0(ArrayList arrayList, kgf kgfVar) {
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
            if (zhf.h(i2).o() && this.currentAccount != i2) {
                arrayList3.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList3, new mx9((byte) 28));
        arrayList.add(aff.v(rf6.M0(2131751147, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(aff.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(aff.k(this.f));
        arrayList.add(aff.D(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(aff.k(this.h));
        arrayList.add(aff.E(this.r));
        s8d f = getUserConfig().f();
        arrayList.add(aff.v(rf6.M0(2131751256, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(ffa.i(7, -11154873, -14175180, 2131232731, loa.m(new StringBuilder("+"), f.phone, oc8.g()), rf6.M0(2131743673, null), null));
        }
        this.usernameRow = arrayList.size();
        if (iif.p(f) != null) {
            arrayList.add(ffa.i(8, -1007845, -1996271, 2131231104, "@" + iif.p(f), rf6.M0(2131743087, null), null));
        } else {
            arrayList.add(ffa.i(8, -1007845, -1996271, 2131231104, rf6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        elb elbVar = this.N;
        if (elbVar != null) {
            arrayList.add(ffa.i(9, -14899731, -15431455, 2131231088, k0(elbVar), rf6.M0(2131751726, null), null));
        } else {
            arrayList.add(ffa.i(9, -14899731, -15431455, 2131231088, rf6.M0(2131754457, null), null, null));
        }
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = rf6.M0(2131751164, null);
            if (!v.isEmpty()) {
                int i3 = 0;
                while (true) {
                    if (i3 >= v.size()) {
                        break;
                    } else if (v.get(i3) instanceof dqc) {
                        M0 = rf6.M0(2131751164, null);
                        break;
                    } else {
                        if ((v.get(i3) instanceof zpc) || (v.get(i3) instanceof gqc)) {
                            M0 = rf6.M0(2131751165, null);
                        }
                        i3++;
                    }
                }
            }
            this.s = pm.I2(pm.S2(M0, -1, 0, new aif(this, (byte) 2), null), true);
        }
        arrayList.add(aff.E(this.s));
        this.channelRow = arrayList.size();
        if (this.O == null) {
            arrayList.add(ffa.i(3, -1007845, -1996271, 2131232162, rf6.M0(2131751154, null), null, rf6.M0(2131751159, null)));
        } else {
            arrayList.add(ffa.i(3, -1007845, -1996271, 2131232162, rf6.M0(2131751154, null), this.O.title, null));
        }
        if (this.P) {
            arrayList.add(ffa.i(4, -881871, -1940716, 2131231154, rf6.M0(2131751150, null), null, null));
        }
        if (this.Q) {
            arrayList.add(ffa.i(5, -765355, -2148011, 2131231135, rf6.M0(2131751148, null), null, null));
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
                s8d b2 = gg7.w1(this.currentAccount).b2(Long.valueOf(((hub) obj).bot_id));
                if (b2 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(iif.r(b2));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(ffa.i(6, -3903756, -6335009, 2131232599, rf6.M0(2131751153, null), sb, null));
        } else {
            arrayList2 = arrayList3;
            arrayList.add(ffa.i(6, -3903756, -6335009, 2131232599, rre.b(rf6.M0(2131751153, null)), null, null));
        }
        arrayList.add(aff.D(-3, rf6.M0(2131751152, null)));
        if (zhf.c() < 4) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = rf6.M0(2131754477, null);
            int i5 = dif.b;
            aff M = aff.M(dif.class);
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
                arrayList.add(aff.v(rf6.M0(2131745015, null)));
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                int intValue = ((Integer) arrayList2.get(i6)).intValue();
                int i7 = dfa.b;
                aff M2 = aff.M(dfa.class);
                M2.d = i6;
                M2.A = intValue;
                arrayList.add(M2);
            }
            if (!zhf.n()) {
                int i8 = 5;
                if (zhf.n()) {
                    i = 5;
                } else {
                    i = 3;
                }
                int max = Math.max(0, i - zhf.c());
                if (max > 0) {
                    str = rf6.H(',', "AddAccountInfo1", max).concat(" ");
                } else {
                    str = "";
                }
                if (!zhf.n()) {
                    i8 = 3;
                }
                arrayList.add(aff.E(TextUtils.concat(str, pm.S2(rf6.H(',', "AddAccountInfo2", i8), -1, 0, new aif(this, (byte) 3), null))));
            } else {
                arrayList.add(aff.E(null));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = rf6.M0(2131748349, null);
        int i9 = dif.b;
        aff M3 = aff.M(dif.class);
        M3.d = 11;
        M3.k = 2131232210;
        M3.m = M03;
        M3.n = null;
        M3.A = 0;
        M3.s = true;
        arrayList.add(M3);
        arrayList.add(aff.D(-4, null));
    }

    @Override
    public final CharSequence f0() {
        return rf6.M0(2131751257, null);
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final void i0(aff affVar, View view) {
        boolean z;
        long j;
        int i = 0;
        Integer num = null;
        if (affVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!zhf.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!zhf.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new tl6(num.intValue()));
            } else if (!zhf.n()) {
                showDialog(new z76(7, this.currentAccount, null, getParentActivity(), this));
            }
        } else if (affVar.J(dfa.class)) {
            int i3 = affVar.A;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i3);
            }
        } else {
            int i4 = affVar.d;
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
                    iqb iqbVar = this.O;
                    if (iqbVar == null) {
                        j = 0;
                    } else {
                        j = iqbVar.id;
                    }
                    presentFragment(new kh2(this.R, j, new bif(this, (byte) 1)));
                    return;
                } else if (i4 == 5) {
                    presentFragment(new ug6());
                    return;
                } else if (i4 == 4) {
                    presentFragment(new xz7());
                    return;
                } else if (i4 == 6) {
                    presentFragment(new vg2());
                    return;
                } else if (i4 == 7) {
                    presentFragment(new x8(3));
                    return;
                } else if (i4 == 8) {
                    presentFragment(new yf1(null));
                    return;
                } else if (i4 == 11) {
                    presentFragment(new org.telegram.ui.ActionBar.e(null));
                    return;
                } else {
                    return;
                }
            }
            Activity parentActivity = getParentActivity();
            String M0 = rf6.M0(2131751161, null);
            String M02 = rf6.M0(2131751166, null);
            elb elbVar = this.N;
            bif bifVar = new bif(this, (byte) 0);
            if (elbVar != null) {
                z = true;
            } else {
                z = false;
            }
            showDialog((sy0) sk.l(parentActivity, M0, M02, elbVar, bifVar, null, false, z, getResourceProvider()).b);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(aff affVar, View view) {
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
                    iqb iqbVar = this.O;
                    if (iqbVar != null) {
                        j = iqbVar.id;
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

    public final void n0(jxb jxbVar, TLMethod tLMethod, elb elbVar, t8d t8dVar, TLObject tLObject, int[] iArr, ArrayList arrayList) {
        String str;
        if (jxbVar != null) {
            this.x.b(false);
            boolean z = tLMethod instanceof vyd;
            if (z && (str = jxbVar.text) != null && str.startsWith("FLOOD_WAIT_")) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                    String M0 = rf6.M0(2131746385, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = rf6.M0(2131746386, null);
                    alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                    showDialog(bfVar);
                }
            } else {
                j41.c0(jxbVar);
            }
            if (z) {
                int i = t8dVar.flags;
                if (elbVar != null) {
                    t8dVar.flags = i | 32;
                } else {
                    t8dVar.flags = i & (-33);
                }
                t8dVar.birthday = elbVar;
                getMessagesStorage().r2(t8dVar, false);
            }
        } else if (loa.d(flb.boolFalse, tLObject)) {
            this.x.b(false);
            loa.v(null, 2131743292, j41.b0(this), null);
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
                dy0.APP_ERROR.a();
                cif cifVar = this.e;
                int i2 = -this.U;
                this.U = i2;
                pm.F3(i2, cifVar, null);
                return;
            }
            this.x.b(true);
            s8d f = getUserConfig().f();
            t8d c2 = getMessagesController().c2(getUserConfig().e());
            if (f != null && c2 != null) {
                ArrayList arrayList = new ArrayList();
                if (!TextUtils.isEmpty(this.e.getText()) && (!TextUtils.equals(this.I, this.e.getText().toString()) || !TextUtils.equals(this.J, this.f.getText().toString()) || !TextUtils.equals(this.K, this.h.getText().toString()))) {
                    ?? tLMethod = new TLMethod();
                    String charSequence = this.e.getText().toString();
                    f.first_name = charSequence;
                    tLMethod.first_name = charSequence;
                    String charSequence2 = this.f.getText().toString();
                    f.last_name = charSequence2;
                    tLMethod.last_name = charSequence2;
                    String charSequence3 = this.h.getText().toString();
                    c2.about = charSequence3;
                    tLMethod.about = charSequence3;
                    boolean isEmpty = TextUtils.isEmpty(charSequence3);
                    int i3 = c2.flags;
                    if (isEmpty) {
                        i = i3 & (-3);
                    } else {
                        i = i3 | 2;
                    }
                    c2.flags = i;
                    arrayList.add(tLMethod);
                }
                elb elbVar = c2.birthday;
                if (!l0(this.L, this.N)) {
                    ?? tLMethod2 = new TLMethod();
                    elb elbVar2 = this.N;
                    int i4 = c2.flags2;
                    if (elbVar2 != null) {
                        c2.flags2 = i4 | 32;
                        c2.birthday = elbVar2;
                        tLMethod2.birthday = elbVar2;
                    } else {
                        c2.flags2 = i4 & (-33);
                        c2.birthday = null;
                    }
                    arrayList.add(tLMethod2);
                    getMessagesController().n2();
                    ws7.f(this.currentAccount).k(ws7.p5, new Object[0]);
                }
                long j2 = this.M;
                iqb iqbVar = this.O;
                if (iqbVar != null) {
                    j = iqbVar.id;
                } else {
                    j = 0;
                }
                if (j2 != j) {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.channel = gg7.k1(this.O);
                    iqb iqbVar2 = this.O;
                    int i5 = c2.flags;
                    if (iqbVar2 != null) {
                        c2.flags = i5 | 64;
                        long j3 = c2.personal_channel_id;
                        long j4 = iqbVar2.id;
                        if (j3 != j4) {
                            c2.personal_channel_message = 0;
                        }
                        c2.personal_channel_id = j4;
                    } else {
                        c2.flags = i5 & (-65);
                        c2.personal_channel_message = 0;
                        c2.personal_channel_id = 0L;
                    }
                    arrayList.add(tLMethod3);
                }
                if (arrayList.isEmpty()) {
                    finishFragment();
                    return;
                }
                int[] iArr = {0};
                int i6 = 0;
                while (i6 < arrayList.size()) {
                    TLMethod<?> tLMethod4 = (TLMethod) arrayList.get(i6);
                    UserInfoActivity userInfoActivity = this;
                    this.getConnectionsManager().sendRequest(tLMethod4, new bp0(userInfoActivity, tLMethod4, elbVar, c2, iArr, arrayList, (byte) 8), 1024);
                    i6++;
                    this = userInfoActivity;
                }
                UserInfoActivity userInfoActivity2 = this;
                userInfoActivity2.getMessagesStorage().r2(c2, false);
                userInfoActivity2.getUserConfig().u(true);
                ws7.f(userInfoActivity2.currentAccount).k(ws7.l0, new Object[0]);
                ws7 f2 = ws7.f(userInfoActivity2.currentAccount);
                int i7 = gg7.A5;
                f2.k(2, 1);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.G0);
        getNotificationCenter().b(this, ws7.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ws7.h4);
        getContactsController().D(false);
        e51.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.G0);
        getNotificationCenter().n(this, ws7.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ws7.h4);
        super.onFragmentDestroy();
        if (!this.T) {
            o0(false);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        p39 p39Var = this.R;
        p39Var.a = false;
        ((ArrayList) p39Var.d).add(new aif(this, (byte) 1));
        if (!p39Var.a && !p39Var.b) {
            p39Var.b = true;
            ?? tLMethod = new TLMethod();
            tLMethod.for_personal = true;
            ConnectionsManager.getInstance(p39Var.c).sendRequest(tLMethod, new oka(p39Var, (byte) 20));
        }
        this.s = null;
        za zaVar = this.y;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
    }

    public final void p0() {
        boolean z;
        kgf kgfVar;
        if (!this.S) {
            t8d c2 = getMessagesController().c2(getUserConfig().e());
            if (c2 == null) {
                getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
                return;
            }
            s8d s8dVar = c2.user;
            if (s8dVar == null) {
                s8dVar = getUserConfig().f();
            }
            if (s8dVar == null) {
                return;
            }
            cif cifVar = this.e;
            String str = s8dVar.first_name;
            this.I = str;
            cifVar.setText(str);
            cif cifVar2 = this.f;
            String str2 = s8dVar.last_name;
            this.J = str2;
            cifVar2.setText(str2);
            cif cifVar3 = this.h;
            String str3 = c2.about;
            this.K = str3;
            cifVar3.setText(str3);
            elb elbVar = c2.birthday;
            this.L = elbVar;
            this.N = elbVar;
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
            if (zaVar != null && (kgfVar = zaVar.j3) != null) {
                kgfVar.O(true);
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
