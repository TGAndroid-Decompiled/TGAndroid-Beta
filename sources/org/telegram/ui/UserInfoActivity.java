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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public class UserInfoActivity extends q4f implements uv7 {
    public String I;
    public String J;
    public String K;
    public gqb L;
    public long M;
    public gqb N;
    public tub O;
    public boolean P;
    public boolean Q;
    public boolean S;
    public int addAccountRow;
    public int bioRow;
    public int birthdayRow;
    public int channelRow;
    public e6f e;
    public e6f f;
    public int firstNameRow;
    public e6f h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public pta x;
    public xa y;
    public int n = Integer.MIN_VALUE;
    public ArrayList w = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final f6f R = new f6f(this.currentAccount);
    public boolean T = false;
    public int U = -4;

    public static String l0(gqb gqbVar) {
        if (gqbVar == null) {
            return "—";
        }
        if ((gqbVar.flags & 1) != 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(1, gqbVar.year);
            calendar.set(2, gqbVar.month - 1);
            calendar.set(5, gqbVar.day);
            return ki6.D0().n0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(2, gqbVar.month - 1);
        calendar2.set(5, gqbVar.day);
        return ki6.D0().p0().format(calendar2.getTimeInMillis());
    }

    public static boolean m0(gqb gqbVar, gqb gqbVar2) {
        boolean z;
        boolean z2;
        if (gqbVar == null) {
            z = true;
        } else {
            z = false;
        }
        if (gqbVar2 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2 || (gqbVar != null && (gqbVar.day != gqbVar2.day || gqbVar.month != gqbVar2.month || gqbVar.year != gqbVar2.year))) {
            return false;
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        fu2 fu2Var;
        setHasOwnBackground(true);
        e6f e6fVar = new e6f(this, context, ki6.M0(2131751151, null), this.resourceProvider, (byte) 0);
        this.e = e6fVar;
        e6fVar.setDivider(true);
        e6f e6fVar2 = this.e;
        e6fVar2.getClass();
        e6fVar2.d(new x82(e6fVar2, (byte) 1));
        e6f e6fVar3 = new e6f(this, context, ki6.M0(2131751149, null), this.resourceProvider, (byte) 1);
        this.f = e6fVar3;
        e6fVar3.d(new x82(e6fVar3, (byte) 1));
        String M0 = ki6.M0(2131751177, null);
        gj7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        ss ssVar = messagesController.r4;
        if (p) {
            fu2Var = ssVar.B1;
        } else {
            fu2Var = ssVar.A1;
        }
        e6f e6fVar4 = new e6f(this, context, M0, fu2Var.f(), this.resourceProvider);
        this.h = e6fVar4;
        e6fVar4.setShowLimitWhenEmpty(true);
        r0();
        this.r = nm.S2(ki6.M0(2131751176, null), -1, 0, new c6f(this, (byte) 0), null);
        super.createView(context);
        xa xaVar = this.a;
        this.y = xaVar;
        xaVar.z1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new y4f(this, (byte) 1));
        this.x = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        n0(false);
        q0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<pxb> arrayList;
        if (i == yv7.G0) {
            q0();
        } else if (i == 2) {
            xa xaVar = this.y;
            if (xaVar != null) {
                xaVar.j3.O(true);
            }
        } else if (i == yv7.m0) {
            r0();
            xa xaVar2 = this.y;
            if (xaVar2 != null) {
                xaVar2.j3.O(true);
            }
        } else if (i == yv7.h4) {
            e3d e3dVar = p51.a(this.currentAccount).c;
            if (e3dVar == null || (arrayList = e3dVar.connected_bots) == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            xa xaVar3 = this.y;
            if (xaVar3 != null) {
                xaVar3.j3.O(true);
            }
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final void h0(ArrayList arrayList, o4f o4fVar) {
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
            if (b6f.h(i2).o() && this.currentAccount != i2) {
                arrayList3.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList3, new v5a((byte) 23));
        arrayList.add(d3f.v(ki6.M0(2131751147, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(d3f.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(d3f.k(this.f));
        arrayList.add(d3f.D(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(d3f.k(this.h));
        arrayList.add(d3f.E(this.r));
        qzc f = getUserConfig().f();
        arrayList.add(d3f.v(ki6.M0(2131751256, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(vja.i(7, -11154873, -14175180, 2131232731, emb.l(new StringBuilder("+"), f.phone, sf8.g()), ki6.M0(2131743709, null), null));
        }
        this.usernameRow = arrayList.size();
        if (n6f.p(f) != null) {
            arrayList.add(vja.i(8, -1007845, -1996271, 2131231104, "@" + n6f.p(f), ki6.M0(2131743123, null), null));
        } else {
            arrayList.add(vja.i(8, -1007845, -1996271, 2131231104, ki6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        gqb gqbVar = this.N;
        if (gqbVar != null) {
            arrayList.add(vja.i(9, -14899731, -15431455, 2131231088, l0(gqbVar), ki6.M0(2131751726, null), null));
        } else {
            arrayList.add(vja.i(9, -14899731, -15431455, 2131231088, ki6.M0(2131754457, null), null, null));
        }
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = ki6.M0(2131751164, null);
            if (!v.isEmpty()) {
                int i3 = 0;
                while (true) {
                    if (i3 >= v.size()) {
                        break;
                    } else if (v.get(i3) instanceof pkc) {
                        M0 = ki6.M0(2131751164, null);
                        break;
                    } else {
                        if ((v.get(i3) instanceof lkc) || (v.get(i3) instanceof skc)) {
                            M0 = ki6.M0(2131751165, null);
                        }
                        i3++;
                    }
                }
            }
            this.s = nm.I2(nm.S2(M0, -1, 0, new c6f(this, (byte) 2), null), true);
        }
        arrayList.add(d3f.E(this.s));
        this.channelRow = arrayList.size();
        if (this.O == null) {
            arrayList.add(vja.i(3, -1007845, -1996271, 2131232162, ki6.M0(2131751154, null), null, ki6.M0(2131751159, null)));
        } else {
            arrayList.add(vja.i(3, -1007845, -1996271, 2131232162, ki6.M0(2131751154, null), this.O.title, null));
        }
        if (this.P) {
            arrayList.add(vja.i(4, -881871, -1940716, 2131231154, ki6.M0(2131751150, null), null, null));
        }
        if (this.Q) {
            arrayList.add(vja.i(5, -765355, -2148011, 2131231135, ki6.M0(2131751148, null), null, null));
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
                qzc b2 = gj7.w1(this.currentAccount).b2(Long.valueOf(((pxb) obj).bot_id));
                if (b2 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(n6f.r(b2));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(vja.i(6, -3903756, -6335009, 2131232599, ki6.M0(2131751153, null), sb, null));
        } else {
            arrayList2 = arrayList3;
            arrayList.add(vja.i(6, -3903756, -6335009, 2131232599, tfe.b(ki6.M0(2131751153, null)), null, null));
        }
        arrayList.add(d3f.D(-3, ki6.M0(2131751152, null)));
        if (b6f.c() < 4) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = ki6.M0(2131754477, null);
            int i5 = g6f.b;
            d3f M = d3f.M(g6f.class);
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
                arrayList.add(d3f.v(ki6.M0(2131745048, null)));
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                int intValue = ((Integer) arrayList2.get(i6)).intValue();
                int i7 = tja.b;
                d3f M2 = d3f.M(tja.class);
                M2.d = i6;
                M2.A = intValue;
                arrayList.add(M2);
            }
            if (!b6f.n()) {
                int i8 = 5;
                if (b6f.n()) {
                    i = 5;
                } else {
                    i = 3;
                }
                int max = Math.max(0, i - b6f.c());
                if (max > 0) {
                    str = ki6.H(',', "AddAccountInfo1", max).concat(" ");
                } else {
                    str = "";
                }
                if (!b6f.n()) {
                    i8 = 3;
                }
                arrayList.add(d3f.E(TextUtils.concat(str, nm.S2(ki6.H(',', "AddAccountInfo2", i8), -1, 0, new c6f(this, (byte) 3), null))));
            } else {
                arrayList.add(d3f.E(null));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = ki6.M0(2131748382, null);
        int i9 = g6f.b;
        d3f M3 = d3f.M(g6f.class);
        M3.d = 11;
        M3.k = 2131232210;
        M3.m = M03;
        M3.n = null;
        M3.A = 0;
        M3.s = true;
        arrayList.add(M3);
        arrayList.add(d3f.D(-4, null));
    }

    @Override
    public final CharSequence i0() {
        return ki6.M0(2131751257, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(d3f d3fVar, View view) {
        boolean z;
        long j;
        int i = 0;
        Integer num = null;
        if (d3fVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!b6f.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!b6f.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new po6(num.intValue()));
            } else if (!b6f.n()) {
                showDialog(new gb6(7, this.currentAccount, null, getParentActivity(), this));
            }
        } else if (d3fVar.J(tja.class)) {
            int i3 = d3fVar.A;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i3);
            }
        } else {
            int i4 = d3fVar.d;
            if (i4 != 1 && i4 != 9) {
                if (i4 == 2) {
                    this.N = null;
                    xa xaVar = this.y;
                    if (xaVar != null) {
                        xaVar.j3.O(true);
                    }
                    n0(true);
                    return;
                } else if (i4 == 3) {
                    tub tubVar = this.O;
                    if (tubVar == null) {
                        j = 0;
                    } else {
                        j = tubVar.id;
                    }
                    presentFragment(new wi2(this.R, j, new d6f(this, (byte) 1)));
                    return;
                } else if (i4 == 5) {
                    presentFragment(new pj6());
                    return;
                } else if (i4 == 4) {
                    presentFragment(new q28());
                    return;
                } else if (i4 == 6) {
                    presentFragment(new hi2());
                    return;
                } else if (i4 == 7) {
                    presentFragment(new v8(3));
                    return;
                } else if (i4 == 8) {
                    presentFragment(new mg1(null));
                    return;
                } else if (i4 == 11) {
                    presentFragment(new org.telegram.ui.ActionBar.e(null));
                    return;
                } else {
                    return;
                }
            }
            Activity parentActivity = getParentActivity();
            String M0 = ki6.M0(2131751161, null);
            String M02 = ki6.M0(2131751166, null);
            gqb gqbVar = this.N;
            d6f d6fVar = new d6f(this, (byte) 0);
            if (gqbVar != null) {
                z = true;
            } else {
                z = false;
            }
            showDialog((dz0) qk.l(parentActivity, M0, M02, gqbVar, d6fVar, null, false, z, getResourceProvider()).b);
        }
    }

    @Override
    public final boolean k0(d3f d3fVar, View view) {
        return false;
    }

    public final void n0(boolean z) {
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
                if (TextUtils.equals(str2, this.h.getText().toString()) && m0(this.L, this.N)) {
                    long j2 = this.M;
                    tub tubVar = this.O;
                    if (tubVar != null) {
                        j = tubVar.id;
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

    public final void o0(TLRPC.TL_error tL_error, TLMethod tLMethod, gqb gqbVar, rzc rzcVar, TLObject tLObject, int[] iArr, ArrayList arrayList) {
        String str;
        if (tL_error != null) {
            this.x.b(false);
            boolean z = tLMethod instanceof ymd;
            if (z && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                    String M0 = ki6.M0(2131746418, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = ki6.M0(2131746419, null);
                    alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                    showDialog(zeVar);
                }
            } else {
                u41.e0(tL_error);
            }
            if (z) {
                int i = rzcVar.flags;
                if (gqbVar != null) {
                    rzcVar.flags = i | 32;
                } else {
                    rzcVar.flags = i & (-33);
                }
                rzcVar.birthday = gqbVar;
                getMessagesStorage().q2(rzcVar, false);
            }
        } else if (emb.d(hqb.boolFalse, tLObject)) {
            this.x.b(false);
            emb.w(null, 2131743328, u41.b0(this), null);
        } else {
            this.T = true;
            int i2 = iArr[0] + 1;
            iArr[0] = i2;
            if (i2 == arrayList.size()) {
                finishFragment();
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yv7.G0);
        getNotificationCenter().b(this, yv7.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, yv7.h4);
        getContactsController().D(false);
        p51.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.G0);
        getNotificationCenter().n(this, yv7.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yv7.h4);
        super.onFragmentDestroy();
        if (!this.T) {
            p0(false);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        f6f f6fVar = this.R;
        f6fVar.b = false;
        f6fVar.e.add(new c6f(this, (byte) 1));
        if (!f6fVar.b && !f6fVar.c) {
            f6fVar.c = true;
            ?? tLMethod = new TLMethod();
            tLMethod.for_personal = true;
            ConnectionsManager.getInstance(f6fVar.a).sendRequest(tLMethod, new kpa(f6fVar, (byte) 20));
        }
        this.s = null;
        xa xaVar = this.y;
        if (xaVar != null) {
            xaVar.j3.O(true);
        }
    }

    public final void p0(boolean z) {
        long j;
        int i;
        if (!this.x.y.f) {
            if (z && TextUtils.isEmpty(this.e.getText())) {
                oy0.APP_ERROR.a();
                e6f e6fVar = this.e;
                int i2 = -this.U;
                this.U = i2;
                nm.F3(i2, e6fVar, null);
                return;
            }
            this.x.b(true);
            qzc f = getUserConfig().f();
            rzc c2 = getMessagesController().c2(getUserConfig().e());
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
                gqb gqbVar = c2.birthday;
                if (!m0(this.L, this.N)) {
                    ?? tLMethod2 = new TLMethod();
                    gqb gqbVar2 = this.N;
                    int i4 = c2.flags2;
                    if (gqbVar2 != null) {
                        c2.flags2 = i4 | 32;
                        c2.birthday = gqbVar2;
                        tLMethod2.birthday = gqbVar2;
                    } else {
                        c2.flags2 = i4 & (-33);
                        c2.birthday = null;
                    }
                    arrayList.add(tLMethod2);
                    getMessagesController().n2();
                    yv7.f(this.currentAccount).k(yv7.p5, new Object[0]);
                }
                long j2 = this.M;
                tub tubVar = this.O;
                if (tubVar != null) {
                    j = tubVar.id;
                } else {
                    j = 0;
                }
                if (j2 != j) {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.channel = gj7.k1(this.O);
                    tub tubVar2 = this.O;
                    int i5 = c2.flags;
                    if (tubVar2 != null) {
                        c2.flags = i5 | 64;
                        long j3 = c2.personal_channel_id;
                        long j4 = tubVar2.id;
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
                    this.getConnectionsManager().sendRequest(tLMethod4, new ip0(userInfoActivity, tLMethod4, gqbVar, c2, iArr, arrayList, (byte) 8), 1024);
                    i6++;
                    this = userInfoActivity;
                }
                UserInfoActivity userInfoActivity2 = this;
                userInfoActivity2.getMessagesStorage().q2(c2, false);
                userInfoActivity2.getUserConfig().u(true);
                yv7.f(userInfoActivity2.currentAccount).k(yv7.l0, new Object[0]);
                yv7 f2 = yv7.f(userInfoActivity2.currentAccount);
                int i7 = gj7.A5;
                f2.k(2, 1);
            }
        }
    }

    public final void q0() {
        boolean z;
        o4f o4fVar;
        if (!this.S) {
            rzc c2 = getMessagesController().c2(getUserConfig().e());
            if (c2 == null) {
                getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
                return;
            }
            qzc qzcVar = c2.user;
            if (qzcVar == null) {
                qzcVar = getUserConfig().f();
            }
            if (qzcVar == null) {
                return;
            }
            e6f e6fVar = this.e;
            String str = qzcVar.first_name;
            this.I = str;
            e6fVar.setText(str);
            e6f e6fVar2 = this.f;
            String str2 = qzcVar.last_name;
            this.J = str2;
            e6fVar2.setText(str2);
            e6f e6fVar3 = this.h;
            String str3 = c2.about;
            this.K = str3;
            e6fVar3.setText(str3);
            gqb gqbVar = c2.birthday;
            this.L = gqbVar;
            this.N = gqbVar;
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
            n0(true);
            xa xaVar = this.y;
            if (xaVar != null && (o4fVar = xaVar.j3) != null) {
                o4fVar.O(true);
            }
            this.S = true;
        }
    }

    public final void r0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UserInfoActivity.r0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
