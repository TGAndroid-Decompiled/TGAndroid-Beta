package defpackage;

import android.content.Intent;
import android.location.Location;
import android.location.LocationManager;
import android.os.SystemClock;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.LocationSharingService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.TLRPC;
public final class zk6 extends ph0 implements ax7, cq5, dq5 {
    public static volatile zk6[] S = new zk6[4];
    public static final String[] T = {"Unnamed Road", "Вulicya bez nazvi", "Нeizvestnaya doroga", "İsimsiz Yol", "Ceļš bez nosaukuma", "Kelias be pavadinimo", "Droga bez nazwy", "Cesta bez názvu", "Silnice bez názvu", "Drum fără nume", "Route sans nom", "Vía sin nombre", "Estrada sem nome", "Οdos xoris onomasia", "Rrugë pa emër", "Пat bez ime", "Нeimenovani put", "Strada senza nome", "Straße ohne Straßennamen"};
    public static final HashMap U = new HashMap();
    public boolean H;
    public boolean I;
    public final SparseIntArray J;
    public final sp6 K;
    public long L;
    public final ArrayList M;
    public final sp6 N;
    public Boolean O;
    public boolean P;
    public final gq5 Q;
    public final fq5 R;
    public final sp6 a;
    public final ArrayList b;
    public final sp6 c;
    public final sp6 d;
    public final LocationManager e;
    public final xk6 f;
    public final xk6 h;
    public final xk6 n;
    public final zd3 r;
    public Location s;
    public long w;
    public boolean x;
    public long y;

    public zk6(int i) {
        super(i);
        this.a = new sp6();
        this.b = new ArrayList();
        this.c = new sp6();
        this.d = new sp6();
        this.f = new xk6(this, (byte) 0);
        this.h = new xk6(this, (byte) 0);
        this.n = new xk6(this, (byte) 0);
        this.r = new zd3(this, (byte) 24);
        this.x = true;
        this.J = new SparseIntArray();
        this.K = new sp6();
        this.M = new ArrayList();
        this.N = new sp6();
        this.e = (LocationManager) a.b.getSystemService("location");
        this.Q = ((cl2) a.i()).onCreateLocationServicesAPI(a.b, this, this);
        fq5 onCreateLocationRequest = ((cl2) a.i()).onCreateLocationRequest();
        this.R = onCreateLocationRequest;
        g85 g85Var = (g85) onCreateLocationRequest;
        g85Var.c();
        g85Var.b();
        g85Var.a();
        nm.h3(new qk6(this, (byte) 4));
        getMessagesStorage().a.b(new qk6(this, (byte) 0));
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        String upperCase = str.toUpperCase();
        int codePointCount = upperCase.codePointCount(0, upperCase.length());
        if (codePointCount > 2) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < codePointCount; i++) {
            sb.append(Character.toChars(Character.codePointAt(upperCase, i) - (-127397)));
        }
        return sb.toString();
    }

    public static String c(double d, double d2) {
        if (d2 > 65.0d) {
            return "Arctic Ocean";
        }
        if (d <= -88.0d || d >= 40.0d || d2 <= 0.0d) {
            if (d > -60.0d && d < 20.0d && d2 <= 0.0d) {
                return "Atlantic Ocean";
            }
            if (d2 <= 30.0d && d >= 20.0d && d < 150.0d) {
                return "Indian Ocean";
            }
            if ((d <= 106.0d && d >= -60.0d) || d2 <= 0.0d) {
                if ((d <= 150.0d && d >= -60.0d) || d2 > 0.0d) {
                    return null;
                }
                return "Pacific Ocean";
            }
            return "Pacific Ocean";
        }
        return "Atlantic Ocean";
    }

    public static void d(Location location, int i, mk6 mk6Var) {
        Locale locale;
        Locale locale2;
        HashMap hashMap = U;
        Runnable runnable = (Runnable) hashMap.get(mk6Var);
        if (runnable != null) {
            Utilities.e.a(runnable);
            hashMap.remove(mk6Var);
        }
        if (location == null) {
            mk6Var.K(null, null, null, null, null);
            return;
        }
        try {
            locale = fj6.D0().y;
        } catch (Exception unused) {
            locale = fj6.D0().z;
        }
        Locale locale3 = locale;
        if (locale3.getLanguage().contains("en")) {
            locale2 = locale3;
        } else {
            locale2 = Locale.US;
        }
        js3 js3Var = Utilities.e;
        wk6 wk6Var = new wk6(locale3, location, i, locale2, mk6Var);
        js3Var.c(wk6Var, 300L);
        U.put(mk6Var, wk6Var);
    }

    public static int e(Location location) {
        float bearing = location.getBearing();
        if (bearing > 0.0f && bearing < 1.0f) {
            if (bearing < 0.5f) {
                return 360;
            }
            return 1;
        }
        return (int) bearing;
    }

    public static zk6 f(int i) {
        zk6 zk6Var;
        zk6 zk6Var2 = S[i];
        if (zk6Var2 == null) {
            synchronized (zk6.class) {
                zk6Var = S[i];
                if (zk6Var == null) {
                    zk6[] zk6VarArr = S;
                    zk6 zk6Var3 = new zk6(i);
                    zk6VarArr[i] = zk6Var3;
                    zk6Var = zk6Var3;
                }
            }
            return zk6Var;
        }
        return zk6Var2;
    }

    public static int g() {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i += f(i2).M.size();
        }
        return i;
    }

    public static void q() {
        try {
            if (!gyh.d("android.permission.ACCESS_COARSE_LOCATION") && !gyh.d("android.permission.ACCESS_FINE_LOCATION")) {
                LocationSharingService.b();
            } else {
                a.b.startService(new Intent(a.b, LocationSharingService.class));
            }
        } catch (Throwable th) {
            ug4.g(th, true);
            LocationSharingService.b();
        }
    }

    public static void s() {
        if (g() > 0) {
            return;
        }
        int i = LocationSharingService.d;
        new jy7(a.b).b(6, "live_location_paused");
        a.b.stopService(new Intent(a.b, LocationSharingService.class));
    }

    public final void a(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk6.a(boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        long j;
        ArrayList arrayList2;
        int i3 = ex7.O4;
        sp6 sp6Var = this.c;
        if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue()) {
                Long l = (Long) objArr[0];
                long longValue = l.longValue();
                if (i(longValue) && (arrayList2 = (ArrayList) sp6Var.f(longValue)) != null) {
                    ArrayList arrayList3 = (ArrayList) objArr[1];
                    boolean z = false;
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        dc7 dc7Var = (dc7) arrayList3.get(i4);
                        if (dc7Var.Q3()) {
                            int i5 = 0;
                            while (true) {
                                if (i5 < arrayList2.size()) {
                                    if (dc7.G1(((TLRPC.Message) arrayList2.get(i5)).from_id) == dc7Var.d1()) {
                                        arrayList2.set(i5, dc7Var.k);
                                        break;
                                    }
                                    i5++;
                                } else {
                                    arrayList2.add(dc7Var.k);
                                    break;
                                }
                            }
                            z = true;
                        } else {
                            TLRPC.Message message = dc7Var.k;
                            if (message.action instanceof dfc) {
                                long E0 = dc7.E0(message);
                                if (gj3.D(E0)) {
                                    o(0, E0, false);
                                }
                            }
                        }
                    }
                    if (z) {
                        ex7.e().k(i3, l, Integer.valueOf(this.currentAccount));
                    }
                }
            }
        } else if (i == ex7.v) {
            if (!((Boolean) objArr[2]).booleanValue()) {
                ArrayList arrayList4 = this.M;
                if (!arrayList4.isEmpty()) {
                    ArrayList arrayList5 = (ArrayList) objArr[0];
                    long longValue2 = ((Long) objArr[1]).longValue();
                    ArrayList arrayList6 = null;
                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                        yk6 yk6Var = (yk6) arrayList4.get(i6);
                        dc7 dc7Var2 = yk6Var.h;
                        if (dc7Var2 != null) {
                            j = dc7.w0(dc7Var2.k);
                        } else {
                            j = 0;
                        }
                        if (longValue2 == j && arrayList5.contains(Integer.valueOf(yk6Var.b))) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(Long.valueOf(yk6Var.a));
                        }
                    }
                    if (arrayList6 != null) {
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            k(((Long) arrayList6.get(i7)).longValue());
                        }
                    }
                }
            }
        } else if (i == ex7.o0) {
            Long l2 = (Long) objArr[0];
            long longValue3 = l2.longValue();
            if (i(longValue3) && (arrayList = (ArrayList) sp6Var.f(longValue3)) != null) {
                ArrayList arrayList7 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                    dc7 dc7Var3 = (dc7) arrayList7.get(i8);
                    int i9 = 0;
                    while (true) {
                        if (i9 >= arrayList.size()) {
                            break;
                        } else if (dc7.G1(((TLRPC.Message) arrayList.get(i9)).from_id) == dc7Var3.d1()) {
                            if (!dc7Var3.Q3()) {
                                arrayList.remove(i9);
                            } else {
                                arrayList.set(i9, dc7Var3.k);
                            }
                            z2 = true;
                        } else {
                            i9++;
                        }
                    }
                }
                if (z2) {
                    ex7.e().k(i3, l2, Integer.valueOf(this.currentAccount));
                }
            }
        }
    }

    public final yk6 h(long j) {
        return (yk6) this.N.f(j);
    }

    public final boolean i(long j) {
        if (this.N.h(j) >= 0) {
            return true;
        }
        return false;
    }

    public final void j(long j) {
        ArrayList arrayList;
        ?? f4eVar;
        if (!gj3.B(j) && (arrayList = (ArrayList) this.c.f(j)) != null && !arrayList.isEmpty()) {
            sp6 sp6Var = this.d;
            Integer num = (Integer) sp6Var.f(j);
            int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
            if (num == null || num.intValue() + 60 <= elapsedRealtime) {
                sp6Var.k(j, Integer.valueOf(elapsedRealtime));
                int i = 0;
                if (gj3.y(j)) {
                    long j2 = -j;
                    if (qe2.S(this.currentAccount, j2)) {
                        f4eVar = new aud();
                        int size = arrayList.size();
                        while (i < size) {
                            i = zt6.g(((TLRPC.Message) arrayList.get(i)).id, i, 1, f4eVar.id);
                        }
                        f4eVar.channel = getMessagesController().j1(j2);
                        getConnectionsManager().sendRequest(f4eVar, new rk6(this, (byte) 2));
                    }
                }
                f4eVar = new f4e();
                int size2 = arrayList.size();
                while (i < size2) {
                    i = zt6.g(((TLRPC.Message) arrayList.get(i)).id, i, 1, f4eVar.id);
                }
                getConnectionsManager().sendRequest(f4eVar, new rk6(this, (byte) 2));
            }
        }
    }

    public final void k(long j) {
        Utilities.d.b(new tu(this, j, (byte) 19));
    }

    public final void l(yk6 yk6Var, int i) {
        getMessagesStorage().a.b(new lg4(this, i, yk6Var, (byte) 5));
    }

    public final void m(Location location) {
        if (location == null || (SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos()) / 1000000000 <= 300) {
            this.s = location;
            if (location != null) {
                nm.h3(new xq3((byte) 28));
            }
        }
    }

    public final void n(Location location, boolean z) {
        Location location2;
        if (location == null) {
            return;
        }
        this.I = true;
        if (!z && ((location2 = this.s) == null || location2.distanceTo(location) < 20.0f)) {
            if (this.x) {
                this.w = SystemClock.elapsedRealtime() - 10000;
                this.x = false;
            }
        } else {
            this.w = SystemClock.elapsedRealtime() - 30000;
            this.x = false;
        }
        m(location);
    }

    public final void o(int i, long j, boolean z) {
        yk6 yk6Var = (yk6) this.N.f(j);
        if (yk6Var != null) {
            yk6Var.f = i;
        }
        getMessagesStorage().a.b(new hz1(this, i, j, (byte) 2));
        if (z) {
            Utilities.d.b(new qk6(this, (byte) 6));
        }
    }

    public final void p() {
        LocationManager locationManager = this.e;
        if (!this.H) {
            this.y = SystemClock.elapsedRealtime();
            this.H = true;
            Boolean bool = this.O;
            if (bool == null) {
                ((cl2) a.i()).getClass();
                bool = Boolean.valueOf(b.b.hasServices());
                this.O = bool;
            }
            if (bool.booleanValue()) {
                try {
                    ((q7g) ((cf3) this.Q).b).c();
                    return;
                } catch (Throwable th) {
                    ug4.g(th, true);
                }
            }
            try {
                this.e.requestLocationUpdates("gps", 1L, 0.0f, this.f);
            } catch (Exception e) {
                ug4.g(e, true);
            }
            try {
                this.e.requestLocationUpdates("network", 1L, 0.0f, this.h);
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
            try {
                this.e.requestLocationUpdates("passive", 1L, 0.0f, this.n);
            } catch (Exception e3) {
                ug4.g(e3, true);
            }
            if (this.s == null) {
                try {
                    m(locationManager.getLastKnownLocation("gps"));
                    if (this.s == null) {
                        m(locationManager.getLastKnownLocation("network"));
                    }
                } catch (Exception e4) {
                    ug4.g(e4, true);
                }
            }
        }
    }

    public final void r(boolean z) {
        this.H = false;
        Boolean bool = this.O;
        if (bool == null) {
            ((cl2) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((cl2) a.i()).removeLocationUpdates(this.r);
                ((q7g) ((cf3) this.Q).b).d();
            } catch (Throwable th) {
                ug4.g(th, false);
            }
        }
        xk6 xk6Var = this.f;
        LocationManager locationManager = this.e;
        locationManager.removeUpdates(xk6Var);
        if (z) {
            locationManager.removeUpdates(this.h);
            locationManager.removeUpdates(this.n);
        }
    }

    public final void t() {
        Location location;
        getUserConfig();
        ArrayList arrayList = this.b;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            int i = 0;
            boolean z2 = false;
            while (i < arrayList.size()) {
                yk6 yk6Var = (yk6) arrayList.get(i);
                if (yk6Var.c <= getConnectionsManager().getCurrentTime()) {
                    arrayList.remove(i);
                    this.a.l(yk6Var.a);
                    l(yk6Var, 1);
                    nm.h3(new uk6(this, yk6Var, (byte) 2));
                    i--;
                    z2 = true;
                }
                i++;
            }
            if (z2 && arrayList.isEmpty()) {
                r(true);
            }
        }
        if (this.H) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.I || Math.abs(this.y - elapsedRealtime) > 10000 || (SystemClock.elapsedRealtime() > this.L && Math.abs(this.w - SystemClock.elapsedRealtime()) >= 2000 && (location = this.s) != null && location.getElapsedRealtimeNanos() / 1000000 >= this.y)) {
                this.I = false;
                this.x = true;
                if (SystemClock.elapsedRealtime() - this.w > 2000) {
                    z = true;
                }
                this.y = elapsedRealtime;
                this.w = SystemClock.elapsedRealtime();
                a(z);
            }
        } else if (!arrayList.isEmpty() && Math.abs(this.w - SystemClock.elapsedRealtime()) > 30000) {
            this.y = SystemClock.elapsedRealtime();
            p();
        }
    }
}
