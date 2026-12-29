package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.SystemClock;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.PlaybackStateCompat;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicBrowserService;
import org.telegram.ui.LaunchActivity;
public final class zhe {
    public static volatile zhe p;
    public final Context a;
    public final d57 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final sp6 h = new sp6();
    public final sp6 i = new sp6();
    public final sp6 j = new sp6();
    public final sp6 k = new sp6();
    public final sp6 l = new sp6();
    public final ArrayList o = new ArrayList();

    public zhe(Context context) {
        this.a = context;
        int i = t9f.w0;
        this.c = i;
        this.d = nm.e1(mk7.w1(i).c4, "auto_lastSelectedDialog", 0L);
        d57 d57Var = new d57(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = d57Var;
        q47 q47Var = (q47) d57Var.b;
        q47Var.a.setFlags(3);
        d57Var.h0(new jr7(this, (byte) 1), null);
        q47Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        q47Var.a.setExtras(bundle);
        d57Var.f0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        dc7 dc7Var = MediaController.x().y0;
        if (dc7Var != null) {
            r3 = MediaController.x().G() ? 2477828L : 2477830L;
            if (dc7Var.W3()) {
                r3 |= 48;
            }
        }
        d57Var.k0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        d57Var.p0(apa.J0 ? 1 : 0);
        ex7.e().a(new lx2(this, (byte) 5), ex7.l4);
    }

    public static zhe a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (zhe.class) {
                if (p == null) {
                    p = new zhe(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (apa.q.length() > 0) {
            if (!apa.v) {
                if ((apa.w != 0 && (i = apa.z) != 0 && i + apa.w <= elapsedRealtime) || elapsedRealtime + 5 < apa.z) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, b96 b96Var) {
        long j;
        if (!this.e) {
            this.o.add(new yhe(str, b96Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            cn7 c0 = cn7.c0(i);
            c0.a.b(new n19(this, c0, i, (byte) 26));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                ug4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new bfb(this, b96Var, str, (byte) 10), j);
                return;
            }
            ((MediaBrowserService.Result) b96Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) b96Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zhe.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        sp6 sp6Var = this.l;
        ArrayList arrayList = (ArrayList) sp6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        sp6Var.k(j, arrayList2);
        int i = this.c;
        cn7 c0 = cn7.c0(i);
        c0.a.b(new ef7(this, c0, j, i, (byte) 19));
    }

    public final void f() {
        int i = apa.O0;
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                i2 = 0;
            } else {
                i2 = 1;
            }
        }
        this.b.m0(i2);
    }
}
