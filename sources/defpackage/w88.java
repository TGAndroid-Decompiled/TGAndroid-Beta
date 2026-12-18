package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import j$.time.DayOfWeek;
import j$.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class w88 extends e implements r18 {
    public qsc a;
    public c3b b;
    public boolean c;
    public boolean d;
    public ArrayList[] e;
    public ArrayList[] f;
    public String h;
    public String n;

    public w88() {
        super(null);
        this.e = null;
        this.f = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
    }

    public static ArrayList[] j0(ArrayList arrayList) {
        int i;
        ArrayList[] arrayListArr = new ArrayList[7];
        for (int i2 = 0; i2 < 7; i2++) {
            arrayListArr[i2] = new ArrayList();
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = (TL_account.TL_businessWeeklyOpen) arrayList.get(i3);
            int i4 = tL_businessWeeklyOpen.start_minute;
            int i5 = i4 % 1440;
            arrayListArr[(i4 / 1440) % 7].add(new v88(i5, (tL_businessWeeklyOpen.end_minute - i4) + i5));
        }
        int i6 = 0;
        while (i6 < 7) {
            int i7 = i6 * 1440;
            int i8 = i6 + 1;
            int i9 = i8 * 1440;
            int i10 = i7;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen2 = (TL_account.TL_businessWeeklyOpen) arrayList.get(i11);
                if (tL_businessWeeklyOpen2.start_minute <= i10 && (i = tL_businessWeeklyOpen2.end_minute) >= i10) {
                    i10 = i + 1;
                }
            }
            if (i10 >= i9) {
                int i12 = (i6 + 6) % 7;
                if (!arrayListArr[i12].isEmpty() && ((v88) y40.g(1, arrayListArr[i12])).b >= 1440) {
                    ((v88) y40.g(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((v88) arrayList2.get(0)).a < min - 1440) {
                    min = ((v88) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new v88(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    v88 v88Var = (v88) y40.g(1, arrayListArr[i6]);
                    v88 v88Var2 = (v88) arrayListArr[i13].get(0);
                    int i14 = v88Var.b;
                    if (i14 > 1440 && i14 - 1439 == v88Var2.a) {
                        v88Var.b = 1439;
                        v88Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String k0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return on6.M0(2131752730, null);
        }
        if (m0(arrayList)) {
            return on6.M0(2131752729, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            v88 v88Var = (v88) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + v88.a(v88Var.a) + " - " + v88.a(v88Var.b);
        }
        return str;
    }

    public static boolean m0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            v88 v88Var = (v88) arrayList.get(i2);
            if (i < v88Var.a) {
                return false;
            }
            i = v88Var.b;
        }
        if (i != 1439 && i != 1440) {
            return false;
        }
        return true;
    }

    public static String r0(int i, TLRPC.User user, TL_account.TL_businessWorkHours tL_businessWorkHours) {
        int i2;
        if (tL_businessWorkHours == null) {
            return null;
        }
        ArrayList[] j0 = j0(tL_businessWorkHours.weekly_open);
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(on6.a0(null, null, 2131752734, muc.r(user)));
            sb.append("\n");
        }
        for (int i3 = 0; i3 < 7; i3++) {
            ArrayList arrayList = j0[i3];
            String displayName = DayOfWeek.values()[i3].getDisplayName(TextStyle.FULL, on6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (m0(arrayList)) {
                sb.append(on6.M0(2131752716, null));
            } else if (arrayList.isEmpty()) {
                sb.append(on6.M0(2131752720, null));
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    v88 v88Var = (v88) arrayList.get(i4);
                    sb.append(v88.a(v88Var.a));
                    sb.append(" - ");
                    sb.append(v88.a(v88Var.b));
                }
            }
            sb.append("\n");
        }
        TLRPC.TL_timezone a = rbc.b(i).a(tL_businessWorkHours.timezone_id);
        int rawOffset = Calendar.getInstance().getTimeZone().getRawOffset() / 1000;
        if (a == null) {
            i2 = 0;
        } else {
            i2 = a.utc_offset;
        }
        if ((rawOffset - i2) / 60 != 0 && a != null) {
            rbc.b(i);
            sb.append(on6.a0(null, null, 2131752735, rbc.e(a, true)));
        }
        return sb.toString();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(on6.M0(2131752739, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 15));
        this.b = this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null);
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        qsc qscVar = new qsc(this, new k25(this, (byte) 25), new vw6(this, (byte) 25), null);
        this.a = qscVar;
        qscVar.y1();
        qsc qscVar2 = this.a;
        qscVar2.k3.r = false;
        qscVar2.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, zdf.c(-1.0f, -1));
        q0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ksc kscVar;
        if (i == v18.G0) {
            q0();
        } else if (i == v18.u3) {
            if (this.e == null) {
                this.n = rbc.b(this.currentAccount).c();
            }
            qsc qscVar = this.a;
            if (qscVar != null && (kscVar = qscVar.k3) != null) {
                kscVar.O(true);
            }
        }
    }

    public final void g0(int i) {
        v88 v88Var;
        v88 v88Var2 = null;
        if (this.f[i].isEmpty()) {
            v88Var = null;
        } else {
            v88Var = (v88) y40.g(1, this.f[i]);
        }
        if (v88Var != null) {
            int i2 = (i + 6) % 7;
            if (!this.f[i2].isEmpty()) {
                v88Var2 = (v88) y40.g(1, this.f[i2]);
            }
            if (v88Var2 != null && v88Var2.b > 1439) {
                v88Var2.b = 1439;
                if (v88Var2.a >= 1439) {
                    this.f[i2].remove(v88Var2);
                }
                View I1 = this.a.I1(i2);
                if (I1 instanceof g38) {
                    ((g38) I1).setValue(k0(this.f[i2]));
                } else {
                    this.a.k3.O(true);
                }
            }
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        if (this.b == null) {
            return;
        }
        this.b.a(l0(), z);
    }

    public final void i0(ArrayList arrayList) {
        String M0 = on6.M0(2131752739, null);
        String M02 = on6.M0(2131752724, null);
        zqc zqcVar = new zqc(2);
        zqcVar.m = M0;
        zqcVar.p = M02;
        zqcVar.k = 2131623939;
        arrayList.add(zqcVar);
        zqc i = zqc.i(-1, on6.M0(2131752704, null));
        i.N(this.d);
        arrayList.add(i);
        arrayList.add(zqc.D(-100, null));
        if (this.d) {
            arrayList.add(zqc.v(on6.M0(2131752739, null)));
            int i2 = 0;
            while (true) {
                ArrayList[] arrayListArr = this.f;
                if (i2 < arrayListArr.length) {
                    if (arrayListArr[i2] == null) {
                        arrayListArr[i2] = new ArrayList();
                    }
                    String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, on6.D0().y);
                    String k0 = k0(this.f[i2]);
                    zqc zqcVar2 = new zqc(5);
                    zqcVar2.d = i2;
                    zqcVar2.m = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
                    zqcVar2.n = k0;
                    zqcVar2.N(!this.f[i2].isEmpty());
                    arrayList.add(zqcVar2);
                    i2++;
                } else {
                    arrayList.add(zqc.D(-101, null));
                    arrayList.add(zqc.f(on6.M0(2131752703, null), rbc.b(this.currentAccount).d(this.n, false), -2));
                    arrayList.add(zqc.D(-102, null));
                    return;
                }
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean l0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w88.l0():boolean");
    }

    public final void n0(View view, String str) {
        rbc b = rbc.b(this.currentAccount);
        this.n = str;
        ((b3c) view).w(b.d(str, false), true);
        h0(true);
    }

    public final void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            this.b.b(false);
            d51.e0(tL_error);
        } else if (tLObject instanceof TLRPC.TL_boolFalse) {
            if (getParentActivity() != null) {
                this.b.b(false);
                cyb.v(null, 2131743401, d51.b0(this), null);
            }
        } else if (!this.isFinished && !this.finishing) {
            finishFragment();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        rbc.b(this.currentAccount).g();
        this.n = rbc.b(this.currentAccount).c();
        getNotificationCenter().b(this, v18.G0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.G0);
        super.onFragmentDestroy();
        p0();
    }

    public final void p0() {
        if (this.b.y.f) {
            return;
        }
        if (!l0()) {
            finishFragment();
            return;
        }
        this.b.b(true);
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
        ArrayList[] arrayListArr = this.f;
        ArrayList arrayList = new ArrayList();
        if (arrayListArr != null) {
            for (int i = 0; i < arrayListArr.length; i++) {
                if (arrayListArr[i] != null) {
                    for (int i2 = 0; i2 < arrayListArr[i].size(); i2++) {
                        v88 v88Var = (v88) arrayListArr[i].get(i2);
                        TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = new TL_account.TL_businessWeeklyOpen();
                        int i3 = i * 1440;
                        tL_businessWeeklyOpen.start_minute = v88Var.a + i3;
                        tL_businessWeeklyOpen.end_minute = i3 + v88Var.b;
                        arrayList.add(tL_businessWeeklyOpen);
                    }
                }
            }
        }
        if (this.d && !arrayList.isEmpty()) {
            TL_account.TL_businessWorkHours tL_businessWorkHours = new TL_account.TL_businessWorkHours();
            tL_businessWorkHours.timezone_id = this.n;
            tL_businessWorkHours.weekly_open.addAll(arrayList);
            updatebusinessworkhours.flags |= 1;
            updatebusinessworkhours.business_work_hours = tL_businessWorkHours;
            if (Y1 != null) {
                Y1.flags2 |= 1;
                Y1.business_work_hours = tL_businessWorkHours;
            }
        } else if (Y1 != null) {
            Y1.flags2 &= -2;
            Y1.business_work_hours = null;
        }
        getConnectionsManager().sendRequest(updatebusinessworkhours, new ic5(this, (byte) 17));
        getMessagesStorage().p2(Y1, false);
    }

    public final void q0() {
        boolean z;
        ksc kscVar;
        if (this.c) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessWorkHours tL_businessWorkHours = Y1.business_work_hours;
        if (tL_businessWorkHours != null) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        if (z) {
            String str = tL_businessWorkHours.timezone_id;
            this.n = str;
            this.h = str;
            this.e = j0(tL_businessWorkHours.weekly_open);
            this.f = j0(Y1.business_work_hours.weekly_open);
        } else {
            String c = rbc.b(this.currentAccount).c();
            this.n = c;
            this.h = c;
            this.e = null;
            this.f = new ArrayList[7];
            int i = 0;
            while (true) {
                ArrayList[] arrayListArr = this.f;
                if (i >= arrayListArr.length) {
                    break;
                }
                arrayListArr[i] = new ArrayList();
                if (i >= 0 && i < 5) {
                    this.f[i].add(new v88(0, 1439));
                }
                i++;
            }
        }
        qsc qscVar = this.a;
        if (qscVar != null && (kscVar = qscVar.k3) != null) {
            kscVar.O(true);
        }
        h0(false);
        this.c = true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
