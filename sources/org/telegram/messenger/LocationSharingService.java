package org.telegram.messenger;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public class LocationSharingService extends Service implements ap7 {
    public static final int d = 0;
    public rp7 a;
    public Handler b;
    public ve6 c;

    public LocationSharingService() {
        ep7.e().a(this, ep7.G4);
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList2 = me6.f(i).J;
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(arrayList2);
            }
        }
        return arrayList;
    }

    public static void b() {
        le6 le6Var;
        boolean z = false;
        boolean z2 = false;
        long j = 0;
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList = me6.f(i).J;
            int i2 = 0;
            while (i2 < arrayList.size()) {
                int i3 = ((le6) arrayList.get(i2)).c;
                if (i3 == Integer.MAX_VALUE) {
                    z2 = true;
                } else {
                    j = Math.max(j, (i3 - ConnectionsManager.getInstance(le6Var.e).getCurrentTime()) * 1000);
                }
                i2++;
                z = true;
            }
        }
        if (z) {
            if (z2 || j > 0) {
                try {
                    Context context = a.b;
                    Intent intent = new Intent(context, LaunchActivity.class);
                    intent.setAction("org.tmessages.openlocations");
                    intent.addCategory("android.intent.category.LAUNCHER");
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, 167772160);
                    Intent intent2 = new Intent(context, StopLiveLocationReceiver.class);
                    String M0 = sc6.M0(2131748585, null);
                    dr7.c();
                    rp7 rp7Var = new rp7(context, dr7.k0);
                    rp7Var.F.icon = 2131231639;
                    rp7Var.e(sc6.M0(2131748584, null));
                    rp7Var.d(M0);
                    mp7 mp7Var = new mp7((byte) 0);
                    mp7Var.f = rp7.c(M0);
                    rp7Var.i(mp7Var);
                    rp7Var.g = activity;
                    rp7Var.f(16, true);
                    rp7Var.a(0, PendingIntent.getBroadcast(context, 2, intent2, 167772160), sc6.M0(2131744487, null));
                    if (!z2) {
                        rp7Var.B = j;
                    }
                    new jq7(context).e("live_location_paused", 6, rp7Var.b());
                } catch (Throwable th) {
                    yc4.g(th, true);
                }
            }
        }
    }

    public final void c(boolean z) {
        String G;
        String M0;
        if (this.a != null) {
            ArrayList a = a();
            if (a.size() == 1) {
                le6 le6Var = (le6) a.get(0);
                long B0 = y57.B0(le6Var.h.k);
                int i = le6Var.h.K1;
                if (fg3.D(B0)) {
                    G = cec.k(ce7.s1(i).X1(Long.valueOf(B0)), true);
                    M0 = sc6.M0(2131753950, null);
                } else {
                    TLRPC.Chat M02 = ce7.s1(i).M0(Long.valueOf(-B0));
                    if (M02 != null) {
                        G = M02.title;
                    } else {
                        G = "";
                    }
                    M0 = sc6.M0(2131753949, null);
                }
            } else {
                G = sc6.G(a.size(), "Chats", new Object[0]);
                M0 = sc6.M0(2131753948, null);
            }
            String format = String.format(M0, sc6.M0(2131753951, null), G);
            this.a.k(format);
            this.a.d(format);
            if (z) {
                new jq7(a.b).e(null, 6, this.a.b());
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Handler handler;
        if (i == ep7.G4 && (handler = this.b) != null) {
            handler.post(new ve6(this, (byte) 1));
        }
    }

    @Override
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public final void onCreate() {
        super.onCreate();
        Handler handler = new Handler();
        this.b = handler;
        ve6 ve6Var = new ve6(this, (byte) 0);
        this.c = ve6Var;
        handler.postDelayed(ve6Var, 1000L);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(this.c);
        }
        stopForeground(true);
        new jq7(a.b).b(6, null);
        ep7.e().n(this, ep7.G4);
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        if (a().isEmpty()) {
            stopSelf();
            return 2;
        }
        try {
            if (this.a == null) {
                Intent intent2 = new Intent(a.b, LaunchActivity.class);
                intent2.setAction("org.tmessages.openlocations");
                intent2.addCategory("android.intent.category.LAUNCHER");
                PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent2, 167772160);
                rp7 rp7Var = new rp7(a.b, null);
                this.a = rp7Var;
                rp7Var.F.when = System.currentTimeMillis();
                rp7 rp7Var2 = this.a;
                rp7Var2.F.icon = 2131231639;
                rp7Var2.g = activity;
                dr7.c();
                rp7 rp7Var3 = this.a;
                rp7Var3.y = dr7.k0;
                rp7Var3.e(sc6.M0(2131689472, null));
                Intent intent3 = new Intent(a.b, StopLiveLocationReceiver.class);
                this.a.a(0, PendingIntent.getBroadcast(a.b, 2, intent3, 167772160), sc6.M0(2131744487, null));
            }
            c(false);
            Notification b = this.a.b();
            if (Build.VERSION.SDK_INT < 29) {
                startForeground(6, b);
            } else {
                startForeground(6, b, 8);
            }
            new jq7(a.b).b(6, "live_location_paused");
            return 2;
        } catch (Throwable th) {
            yc4.g(th, true);
            return 2;
        }
    }
}
