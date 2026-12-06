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
public class LocationSharingService extends Service implements ut7 {
    public static final int d = 0;
    public lu7 a;
    public Handler b;
    public ii6 c;

    public LocationSharingService() {
        yt7.e().a(this, yt7.I4);
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList2 = zh6.f(i).J;
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(arrayList2);
            }
        }
        return arrayList;
    }

    public static void b() {
        yh6 yh6Var;
        boolean z = false;
        boolean z2 = false;
        long j = 0;
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList = zh6.f(i).J;
            int i2 = 0;
            while (i2 < arrayList.size()) {
                int i3 = ((yh6) arrayList.get(i2)).c;
                if (i3 == Integer.MAX_VALUE) {
                    z2 = true;
                } else {
                    j = Math.max(j, (i3 - ConnectionsManager.getInstance(yh6Var.e).getCurrentTime()) * 1000);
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
                    String M0 = fg6.M0(2131748583, null);
                    xv7.c();
                    lu7 lu7Var = new lu7(context, xv7.k0);
                    lu7Var.F.icon = 2131231639;
                    lu7Var.e(fg6.M0(2131748582, null));
                    lu7Var.d(M0);
                    gu7 gu7Var = new gu7((byte) 0);
                    gu7Var.f = lu7.c(M0);
                    lu7Var.i(gu7Var);
                    lu7Var.g = activity;
                    lu7Var.f(16, true);
                    lu7Var.a(0, PendingIntent.getBroadcast(context, 2, intent2, 167772160), fg6.M0(2131744437, null));
                    if (!z2) {
                        lu7Var.B = j;
                    }
                    new dv7(context).e("live_location_paused", 6, lu7Var.b());
                } catch (Throwable th) {
                    if4.g(th, true);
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
                yh6 yh6Var = (yh6) a.get(0);
                long B0 = k97.B0(yh6Var.h.k);
                int i = yh6Var.h.K1;
                if (ai3.D(B0)) {
                    G = ijc.k(qh7.s1(i).X1(Long.valueOf(B0)), true);
                    M0 = fg6.M0(2131753950, null);
                } else {
                    TLRPC.Chat M02 = qh7.s1(i).M0(Long.valueOf(-B0));
                    if (M02 != null) {
                        G = M02.title;
                    } else {
                        G = "";
                    }
                    M0 = fg6.M0(2131753949, null);
                }
            } else {
                G = fg6.G(a.size(), "Chats", new Object[0]);
                M0 = fg6.M0(2131753948, null);
            }
            String format = String.format(M0, fg6.M0(2131753951, null), G);
            this.a.k(format);
            this.a.d(format);
            if (z) {
                new dv7(a.b).e(null, 6, this.a.b());
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Handler handler;
        if (i == yt7.I4 && (handler = this.b) != null) {
            handler.post(new ii6(this, (byte) 1));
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
        ii6 ii6Var = new ii6(this, (byte) 0);
        this.c = ii6Var;
        handler.postDelayed(ii6Var, 1000L);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(this.c);
        }
        stopForeground(true);
        new dv7(a.b).b(6, null);
        yt7.e().n(this, yt7.I4);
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
                lu7 lu7Var = new lu7(a.b, null);
                this.a = lu7Var;
                lu7Var.F.when = System.currentTimeMillis();
                lu7 lu7Var2 = this.a;
                lu7Var2.F.icon = 2131231639;
                lu7Var2.g = activity;
                xv7.c();
                lu7 lu7Var3 = this.a;
                lu7Var3.y = xv7.k0;
                lu7Var3.e(fg6.M0(2131689472, null));
                Intent intent3 = new Intent(a.b, StopLiveLocationReceiver.class);
                this.a.a(0, PendingIntent.getBroadcast(a.b, 2, intent3, 167772160), fg6.M0(2131744437, null));
            }
            c(false);
            Notification b = this.a.b();
            if (Build.VERSION.SDK_INT < 29) {
                startForeground(6, b);
            } else {
                startForeground(6, b, 8);
            }
            new dv7(a.b).b(6, "live_location_paused");
            return 2;
        } catch (Throwable th) {
            if4.g(th, true);
            return 2;
        }
    }
}
