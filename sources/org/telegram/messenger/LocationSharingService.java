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
public class LocationSharingService extends Service implements nt7 {
    public static final int d = 0;
    public eu7 a;
    public Handler b;
    public di6 c;

    public LocationSharingService() {
        rt7.e().a(this, rt7.I4);
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList2 = uh6.f(i).J;
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(arrayList2);
            }
        }
        return arrayList;
    }

    public static void b() {
        th6 th6Var;
        boolean z = false;
        boolean z2 = false;
        long j = 0;
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList = uh6.f(i).J;
            int i2 = 0;
            while (i2 < arrayList.size()) {
                int i3 = ((th6) arrayList.get(i2)).c;
                if (i3 == Integer.MAX_VALUE) {
                    z2 = true;
                } else {
                    j = Math.max(j, (i3 - ConnectionsManager.getInstance(th6Var.e).getCurrentTime()) * 1000);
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
                    String M0 = ag6.M0(2131748582, null);
                    qv7.c();
                    eu7 eu7Var = new eu7(context, qv7.k0);
                    eu7Var.F.icon = 2131231639;
                    eu7Var.e(ag6.M0(2131748581, null));
                    eu7Var.d(M0);
                    zt7 zt7Var = new zt7((byte) 0);
                    zt7Var.f = eu7.c(M0);
                    eu7Var.i(zt7Var);
                    eu7Var.g = activity;
                    eu7Var.f(16, true);
                    eu7Var.a(0, PendingIntent.getBroadcast(context, 2, intent2, 167772160), ag6.M0(2131744436, null));
                    if (!z2) {
                        eu7Var.B = j;
                    }
                    new wu7(context).e("live_location_paused", 6, eu7Var.b());
                } catch (Throwable th) {
                    ef4.g(th, true);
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
                th6 th6Var = (th6) a.get(0);
                long B0 = e97.B0(th6Var.h.k);
                int i = th6Var.h.K1;
                if (uh3.D(B0)) {
                    G = bjc.k(kh7.s1(i).X1(Long.valueOf(B0)), true);
                    M0 = ag6.M0(2131753950, null);
                } else {
                    TLRPC.Chat M02 = kh7.s1(i).M0(Long.valueOf(-B0));
                    if (M02 != null) {
                        G = M02.title;
                    } else {
                        G = "";
                    }
                    M0 = ag6.M0(2131753949, null);
                }
            } else {
                G = ag6.G(a.size(), "Chats", new Object[0]);
                M0 = ag6.M0(2131753948, null);
            }
            String format = String.format(M0, ag6.M0(2131753951, null), G);
            this.a.k(format);
            this.a.d(format);
            if (z) {
                new wu7(a.b).e(null, 6, this.a.b());
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Handler handler;
        if (i == rt7.I4 && (handler = this.b) != null) {
            handler.post(new di6(this, (byte) 1));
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
        di6 di6Var = new di6(this, (byte) 0);
        this.c = di6Var;
        handler.postDelayed(di6Var, 1000L);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(this.c);
        }
        stopForeground(true);
        new wu7(a.b).b(6, null);
        rt7.e().n(this, rt7.I4);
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
                eu7 eu7Var = new eu7(a.b, null);
                this.a = eu7Var;
                eu7Var.F.when = System.currentTimeMillis();
                eu7 eu7Var2 = this.a;
                eu7Var2.F.icon = 2131231639;
                eu7Var2.g = activity;
                qv7.c();
                eu7 eu7Var3 = this.a;
                eu7Var3.y = qv7.k0;
                eu7Var3.e(ag6.M0(2131689472, null));
                Intent intent3 = new Intent(a.b, StopLiveLocationReceiver.class);
                this.a.a(0, PendingIntent.getBroadcast(a.b, 2, intent3, 167772160), ag6.M0(2131744436, null));
            }
            c(false);
            Notification b = this.a.b();
            if (Build.VERSION.SDK_INT < 29) {
                startForeground(6, b);
            } else {
                startForeground(6, b, 8);
            }
            new wu7(a.b).b(6, "live_location_paused");
            return 2;
        } catch (Throwable th) {
            ef4.g(th, true);
            return 2;
        }
    }
}
