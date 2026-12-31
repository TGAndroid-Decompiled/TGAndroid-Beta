package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.time.DayOfWeek;
import j$.time.format.TextStyle;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class xz7 extends e implements ss7 {
    public final byte a = 0;
    public pgf b;
    public boolean c;
    public String d;
    public String e;
    public boolean f;
    public View h;
    public Object n;
    public Serializable r;

    public xz7() {
        super(null);
        this.n = null;
        this.r = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
    }

    public static ArrayList[] k0(ArrayList arrayList) {
        int i;
        ArrayList[] arrayListArr = new ArrayList[7];
        for (int i2 = 0; i2 < 7; i2++) {
            arrayListArr[i2] = new ArrayList();
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            qnb qnbVar = (qnb) arrayList.get(i3);
            int i4 = qnbVar.start_minute;
            int i5 = i4 % 1440;
            arrayListArr[(i4 / 1440) % 7].add(new wz7(i5, (qnbVar.end_minute - i4) + i5));
        }
        int i6 = 0;
        while (i6 < 7) {
            int i7 = i6 * 1440;
            int i8 = i6 + 1;
            int i9 = i8 * 1440;
            int i10 = i7;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                qnb qnbVar2 = (qnb) arrayList.get(i11);
                if (qnbVar2.start_minute <= i10 && (i = qnbVar2.end_minute) >= i10) {
                    i10 = i + 1;
                }
            }
            if (i10 >= i9) {
                int i12 = (i6 + 6) % 7;
                if (!arrayListArr[i12].isEmpty() && ((wz7) c50.g(1, arrayListArr[i12])).b >= 1440) {
                    ((wz7) c50.g(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((wz7) arrayList2.get(0)).a < min - 1440) {
                    min = ((wz7) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new wz7(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    wz7 wz7Var = (wz7) c50.g(1, arrayListArr[i6]);
                    wz7 wz7Var2 = (wz7) arrayListArr[i13].get(0);
                    int i14 = wz7Var.b;
                    if (i14 > 1440 && i14 - 1439 == wz7Var2.a) {
                        wz7Var.b = 1439;
                        wz7Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String l0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return rf6.M0(2131752698, null);
        }
        if (n0(arrayList)) {
            return rf6.M0(2131752697, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            wz7 wz7Var = (wz7) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + wz7.a(wz7Var.a) + " - " + wz7.a(wz7Var.b);
        }
        return str;
    }

    public static boolean n0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            wz7 wz7Var = (wz7) arrayList.get(i2);
            if (i < wz7Var.a) {
                return false;
            }
            i = wz7Var.b;
        }
        if (i != 1439 && i != 1440) {
            return false;
        }
        return true;
    }

    public static String t0(int i, s8d s8dVar, rnb rnbVar) {
        int i2;
        if (rnbVar == null) {
            return null;
        }
        ArrayList[] k0 = k0(rnbVar.weekly_open);
        StringBuilder sb = new StringBuilder();
        if (s8dVar != null) {
            sb.append(rf6.a0(null, null, 2131752702, iif.r(s8dVar)));
            sb.append("\n");
        }
        for (int i3 = 0; i3 < 7; i3++) {
            ArrayList arrayList = k0[i3];
            String displayName = DayOfWeek.values()[i3].getDisplayName(TextStyle.FULL, rf6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (n0(arrayList)) {
                sb.append(rf6.M0(2131752684, null));
            } else if (arrayList.isEmpty()) {
                sb.append(rf6.M0(2131752688, null));
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    wz7 wz7Var = (wz7) arrayList.get(i4);
                    sb.append(wz7.a(wz7Var.a));
                    sb.append(" - ");
                    sb.append(wz7.a(wz7Var.b));
                }
            }
            sb.append("\n");
        }
        l1d a = zze.b(i).a(rnbVar.timezone_id);
        int rawOffset = Calendar.getInstance().getTimeZone().getRawOffset() / 1000;
        if (a == null) {
            i2 = 0;
        } else {
            i2 = a.utc_offset;
        }
        if ((rawOffset - i2) / 60 != 0 && a != null) {
            zze.b(i);
            sb.append(rf6.a0(null, null, 2131752703, zze.d(a, true)));
        }
        return sb.toString();
    }

    @Override
    public final View createView(Context context) {
        switch (this.a) {
            case 0:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(2131231249);
                this.simpleActionBar.setTitle(rf6.M0(2131752707, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 16));
                this.h = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
                f0(false);
                FrameLayout frameLayout = new FrameLayout(context);
                pgf pgfVar = new pgf(this, new tw4(this, (byte) 25), new kv7(this, (byte) 3), null);
                this.b = pgfVar;
                pgfVar.z1();
                pgf pgfVar2 = this.b;
                pgfVar2.j3.r = false;
                pgfVar2.setSectionsDrawBackground(true);
                frameLayout.addView(this.b, g2i.c(-1.0f, -1));
                s0();
                this.fragmentView = frameLayout;
                return frameLayout;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(2131231249);
                this.simpleActionBar.setTitle(rf6.M0(2131743527, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 28));
                woa a = this.simpleActionBar.E().a(1, 2131232517);
                a.O();
                a.H0 = new n30(this, (byte) 24);
                a.setSearchFieldHint(rf6.M0(2131745365, null));
                FrameLayout frameLayout2 = new FrameLayout(context);
                pgf pgfVar3 = new pgf(this, new j2b(this, (byte) 8), new i9b(this, (byte) 10), null);
                this.b = pgfVar3;
                pgfVar3.z1();
                this.b.setSectionsDrawBackground(true);
                frameLayout2.addView(this.b, g2i.c(-1.0f, -1));
                this.b.setOnScrollListener(new pma(this, (byte) 12));
                LinearLayout linearLayout = new LinearLayout(context);
                this.h = linearLayout;
                linearLayout.setOrientation(1);
                ((LinearLayout) this.h).setMinimumHeight(pm.M(500.0f));
                wf0 wf0Var = new wf0(context);
                wf0Var.getImageReceiver().C1 = false;
                cw6.e0(this.currentAccount).g2(wf0Var, "RestrictedEmoji", "🌖", "130_130");
                ((LinearLayout) this.h).addView(wf0Var, g2i.t(130, 130, 49, 0, 42, 0, 12));
                TextView textView = new TextView(context);
                textView.setText(rf6.M0(2131743528, null));
                bwe.X(textView, ave.s6, this.resourceProvider);
                textView.setTextSize(1, 15.0f);
                ((LinearLayout) this.h).addView(textView, g2i.t(-2, -2, 49, 0, 0, 0, 0));
                this.fragmentView = frameLayout2;
                return frameLayout2;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kgf kgfVar;
        pgf pgfVar;
        kgf kgfVar2;
        switch (this.a) {
            case 0:
                if (i == 70) {
                    s0();
                    return;
                } else if (i == 221) {
                    if (((ArrayList[]) this.n) == null) {
                        this.e = zze.b(this.currentAccount).c();
                    }
                    pgf pgfVar2 = this.b;
                    if (pgfVar2 != null && (kgfVar = pgfVar2.j3) != null) {
                        kgfVar.O(true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                if (i == 221 && (pgfVar = this.b) != null && (kgfVar2 = pgfVar.j3) != null) {
                    kgfVar2.O(true);
                    return;
                }
                return;
        }
    }

    public final void e0(int i) {
        wz7 wz7Var;
        wz7 wz7Var2 = null;
        if (((ArrayList[]) this.r)[i].isEmpty()) {
            wz7Var = null;
        } else {
            wz7Var = (wz7) c50.g(1, ((ArrayList[]) this.r)[i]);
        }
        if (wz7Var != null) {
            int i2 = (i + 6) % 7;
            if (!((ArrayList[]) this.r)[i2].isEmpty()) {
                wz7Var2 = (wz7) c50.g(1, ((ArrayList[]) this.r)[i2]);
            }
            if (wz7Var2 != null && wz7Var2.b > 1439) {
                wz7Var2.b = 1439;
                if (wz7Var2.a >= 1439) {
                    ((ArrayList[]) this.r)[i2].remove(wz7Var2);
                }
                View K1 = this.b.K1(i2);
                if (K1 instanceof iu7) {
                    ((iu7) K1).setValue(l0(((ArrayList[]) this.r)[i2]));
                } else {
                    this.b.j3.O(true);
                }
            }
        }
    }

    public final void f0(boolean z) {
        if (((soa) this.h) == null) {
            return;
        }
        ((soa) this.h).a(m0(), z);
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        switch (this.a) {
            case 0:
                return this.b;
            default:
                return this.b;
        }
    }

    public final void i0(ArrayList arrayList) {
        String M0 = rf6.M0(2131752707, null);
        String M02 = rf6.M0(2131752692, null);
        aff affVar = new aff(2);
        affVar.m = M0;
        affVar.p = M02;
        affVar.k = 2131623939;
        arrayList.add(affVar);
        aff i = aff.i(-1, rf6.M0(2131752672, null));
        i.N(this.f);
        arrayList.add(i);
        arrayList.add(aff.D(-100, null));
        if (this.f) {
            arrayList.add(aff.v(rf6.M0(2131752707, null)));
            int i2 = 0;
            while (true) {
                ArrayList[] arrayListArr = (ArrayList[]) this.r;
                if (i2 < arrayListArr.length) {
                    if (arrayListArr[i2] == null) {
                        arrayListArr[i2] = new ArrayList();
                    }
                    String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, rf6.D0().y);
                    String l0 = l0(((ArrayList[]) this.r)[i2]);
                    aff affVar2 = new aff(5);
                    affVar2.d = i2;
                    affVar2.m = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
                    affVar2.n = l0;
                    affVar2.N(!((ArrayList[]) this.r)[i2].isEmpty());
                    arrayList.add(affVar2);
                    i2++;
                } else {
                    arrayList.add(aff.D(-101, null));
                    arrayList.add(aff.f(rf6.M0(2131752671, null), zze.b(this.currentAccount).e(this.e, false), -2));
                    arrayList.add(aff.D(-102, null));
                    return;
                }
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        byte b = this.a;
        return true;
    }

    public final void j0(ArrayList arrayList, kgf kgfVar) {
        boolean z;
        boolean z2;
        if (this.c && !TextUtils.isEmpty(this.d)) {
            z = true;
        } else {
            z = false;
        }
        zze b = zze.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            kgfVar.V();
            String M0 = rf6.M0(2131743531, null);
            aff affVar = new aff(9);
            affVar.d = -1;
            affVar.m = M0;
            affVar.N(this.f);
            arrayList.add(affVar);
            kgfVar.U();
            arrayList.add(aff.E(rf6.a0(null, null, 2131743530, b.e((String) this.r, true))));
        }
        kgfVar.V();
        if (!z) {
            arrayList.add(aff.v(rf6.M0(2131743529, null)));
        }
        int i = 0;
        boolean z3 = true;
        while (true) {
            b.g();
            if (i >= arrayList2.size()) {
                break;
            }
            b.g();
            l1d l1dVar = (l1d) arrayList2.get(i);
            CharSequence d = zze.d(l1dVar, false);
            if (z) {
                String replace = pm.N3(l1dVar.name).toLowerCase().replace("/", " ");
                String lowerCase = pm.N3(this.d).toLowerCase();
                if (dd8.t(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    d = pm.y1(d, this.d, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = zze.f(l1dVar);
            aff affVar2 = new aff(10);
            affVar2.d = i;
            affVar2.m = d;
            affVar2.o = f;
            affVar2.N(TextUtils.equals(l1dVar.id, (String) this.r));
            if (this.f && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            affVar2.g = z2;
            arrayList.add(affVar2);
            z3 = false;
            i++;
        }
        kgfVar.U();
        if (z3) {
            arrayList.add(aff.m((LinearLayout) this.h));
        } else {
            arrayList.add(aff.E(null));
        }
    }

    public final boolean m0() {
        boolean z;
        if (((ArrayList[]) this.n) != null) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.f || !TextUtils.equals(this.d, this.e)) {
            return true;
        }
        if (((ArrayList[]) this.n) != null && this.f) {
            if (((ArrayList[]) this.r) == null) {
                return true;
            }
            int i = 0;
            loop0: while (true) {
                ArrayList[] arrayListArr = (ArrayList[]) this.n;
                if (i >= arrayListArr.length) {
                    break;
                } else if (arrayListArr[i].size() != ((ArrayList[]) this.r)[i].size()) {
                    return true;
                } else {
                    for (int i2 = 0; i2 < ((ArrayList[]) this.r)[i].size(); i2++) {
                        wz7 wz7Var = (wz7) ((ArrayList[]) this.n)[i].get(i2);
                        wz7 wz7Var2 = (wz7) ((ArrayList[]) this.r)[i].get(i2);
                        if (wz7Var.a != wz7Var2.a || wz7Var.b != wz7Var2.b) {
                            break loop0;
                        }
                    }
                    i++;
                }
            }
            return true;
        }
        return false;
    }

    public final void o0(View view, String str) {
        zze b = zze.b(this.currentAccount);
        this.e = str;
        ((rre) view).w(b.e(str, false), true);
        f0(true);
    }

    @Override
    public final boolean onFragmentCreate() {
        switch (this.a) {
            case 0:
                zze.b(this.currentAccount).g();
                this.e = zze.b(this.currentAccount).c();
                getNotificationCenter().b(this, 70);
                return super.onFragmentCreate();
            default:
                String c = zze.b(this.currentAccount).c();
                this.e = c;
                this.f = TextUtils.equals(c, (String) this.r);
                getNotificationCenter().b(this, 221);
                return super.onFragmentCreate();
        }
    }

    @Override
    public final void onFragmentDestroy() {
        switch (this.a) {
            case 0:
                getNotificationCenter().n(this, 70);
                super.onFragmentDestroy();
                r0();
                return;
            default:
                getNotificationCenter().n(this, 221);
                super.onFragmentDestroy();
                return;
        }
    }

    public final void p0(jxb jxbVar, TLObject tLObject) {
        if (jxbVar != null) {
            ((soa) this.h).b(false);
            j41.c0(jxbVar);
        } else if (loa.d(flb.boolFalse, tLObject)) {
            if (getParentActivity() != null) {
                ((soa) this.h).b(false);
                loa.v(null, 2131743292, j41.b0(this), null);
            }
        } else if (!this.isFinished && !this.finishing) {
            finishFragment();
        }
    }

    public final void q0(aff affVar, View view) {
        if (affVar.d == -1) {
            boolean z = this.f;
            this.f = !z;
            if (!z) {
                String str = this.e;
                this.r = str;
                i75 i75Var = (i75) this.n;
                if (i75Var != null) {
                    i75Var.a(str);
                }
            }
            ((vre) view).setChecked(this.f);
            this.b.j3.O(true);
        } else if (view.isEnabled()) {
            zze b = zze.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = affVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.f = false;
                    String str2 = ((l1d) arrayList.get(affVar.d)).id;
                    this.r = str2;
                    i75 i75Var2 = (i75) this.n;
                    if (i75Var2 != null) {
                        i75Var2.a(str2);
                    }
                    if (this.c) {
                        this.simpleActionBar.y(true);
                    }
                    this.b.j3.O(true);
                }
            }
        }
    }

    public final void r0() {
        if (((soa) this.h).y.f) {
            return;
        }
        if (!m0()) {
            finishFragment();
            return;
        }
        ((soa) this.h).b(true);
        t8d c2 = getMessagesController().c2(getUserConfig().e());
        ?? tLMethod = new TLMethod();
        ArrayList[] arrayListArr = (ArrayList[]) this.r;
        ArrayList arrayList = new ArrayList();
        if (arrayListArr != null) {
            for (int i = 0; i < arrayListArr.length; i++) {
                if (arrayListArr[i] != null) {
                    for (int i2 = 0; i2 < arrayListArr[i].size(); i2++) {
                        wz7 wz7Var = (wz7) arrayListArr[i].get(i2);
                        ?? tLObject = new TLObject();
                        int i3 = i * 1440;
                        tLObject.start_minute = wz7Var.a + i3;
                        tLObject.end_minute = i3 + wz7Var.b;
                        arrayList.add(tLObject);
                    }
                }
            }
        }
        if (this.f && !arrayList.isEmpty()) {
            rnb rnbVar = new rnb();
            rnbVar.timezone_id = this.e;
            rnbVar.weekly_open.addAll(arrayList);
            tLMethod.business_work_hours = rnbVar;
            if (c2 != null) {
                c2.flags2 |= 1;
                c2.business_work_hours = rnbVar;
            }
        } else if (c2 != null) {
            c2.flags2 &= -2;
            c2.business_work_hours = null;
        }
        getConnectionsManager().sendRequest(tLMethod, new zg5(this, (byte) 14));
        getMessagesStorage().r2(c2, false);
    }

    public final void s0() {
        boolean z;
        kgf kgfVar;
        if (this.c) {
            return;
        }
        t8d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        rnb rnbVar = c2.business_work_hours;
        if (rnbVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        if (z) {
            String str = rnbVar.timezone_id;
            this.e = str;
            this.d = str;
            this.n = k0(rnbVar.weekly_open);
            this.r = k0(c2.business_work_hours.weekly_open);
        } else {
            String c = zze.b(this.currentAccount).c();
            this.e = c;
            this.d = c;
            this.n = null;
            this.r = new ArrayList[7];
            int i = 0;
            while (true) {
                ArrayList[] arrayListArr = (ArrayList[]) this.r;
                if (i >= arrayListArr.length) {
                    break;
                }
                arrayListArr[i] = new ArrayList();
                if (i >= 0 && i < 5) {
                    ((ArrayList[]) this.r)[i].add(new wz7(0, 1439));
                }
                i++;
            }
        }
        pgf pgfVar = this.b;
        if (pgfVar != null && (kgfVar = pgfVar.j3) != null) {
            kgfVar.O(true);
        }
        f0(false);
        this.c = true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        byte b = this.a;
        return true;
    }

    public xz7(Bundle bundle) {
        super(bundle);
    }
}
