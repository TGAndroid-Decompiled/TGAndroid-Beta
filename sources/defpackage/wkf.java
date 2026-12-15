package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
public final class wkf {
    public static final el6 u = new el6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final ax7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final mo2 i;
    public final Resources j;
    public j01 k;
    public hza l;
    public wv7 m;
    public wv7 n;
    public wv7 o;
    public wv7 p;
    public wv7 q;
    public wv7 r;
    public wv7 s;
    public wv7 t;

    public wkf(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        el6 el6Var = we1.l;
        n7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        n7f.h(we1Var);
        n7f.e("Must be called from the main thread.");
        ze1 ze1Var = we1Var.e;
        n7f.h(ze1Var);
        xe1 xe1Var = ze1Var.f;
        n7f.h(xe1Var);
        ax7 ax7Var = xe1Var.d;
        n7f.h(ax7Var);
        this.c = ax7Var;
        xe1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), xe1Var.a);
        String str = ax7Var.d;
        if (!TextUtils.isEmpty(str)) {
            this.e = new ComponentName(context.getApplicationContext(), str);
        } else {
            this.e = null;
        }
        this.h = ax7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(ax7Var.I);
        this.i = new mo2(context.getApplicationContext(), new ts5(1, dimensionPixelSize, dimensionPixelSize));
        if (i7f.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(2131689633), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        clf.a(ehf.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    public final wv7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        ax7 ax7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                    wv7 wv7Var = this.r;
                    if (wv7Var == null) {
                        Intent intent = new Intent("com.google.android.gms.cast.framework.action.REWIND");
                        intent.setComponent(componentName);
                        intent.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                        el6 el6Var = rwf.a;
                        int i3 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i4 = ax7Var.E;
                        if (i3 == 0) {
                            i4 = ax7Var.F;
                        } else if (j == 30000) {
                            i4 = ax7Var.G;
                        }
                        int i5 = ax7Var.S;
                        if (i3 == 0) {
                            i5 = ax7Var.T;
                        } else if (j == 30000) {
                            i5 = ax7Var.U;
                        }
                        wv7 b = new vv7(i4, broadcast, resources.getString(i5)).b();
                        this.r = b;
                        return b;
                    }
                    return wv7Var;
                }
                break;
            case -945151566:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                    boolean z = this.k.c;
                    wv7 wv7Var2 = this.o;
                    if (wv7Var2 == null) {
                        if (z) {
                            Intent intent2 = new Intent("com.google.android.gms.cast.framework.action.SKIP_NEXT");
                            intent2.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                        }
                        wv7 b2 = new vv7(ax7Var.r, pendingIntent, resources.getString(ax7Var.N)).b();
                        this.o = b2;
                        return b2;
                    }
                    return wv7Var2;
                }
                break;
            case -945080078:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV")) {
                    boolean z2 = this.k.d;
                    wv7 wv7Var3 = this.p;
                    if (wv7Var3 == null) {
                        if (z2) {
                            Intent intent3 = new Intent("com.google.android.gms.cast.framework.action.SKIP_PREV");
                            intent3.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                        }
                        wv7 b3 = new vv7(ax7Var.s, pendingIntent, resources.getString(ax7Var.O)).b();
                        this.p = b3;
                        return b3;
                    }
                    return wv7Var3;
                }
                break;
            case -668151673:
                if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                    wv7 wv7Var4 = this.t;
                    if (wv7Var4 == null) {
                        Intent intent4 = new Intent("com.google.android.gms.cast.framework.action.STOP_CASTING");
                        intent4.setComponent(componentName);
                        wv7 b4 = new vv7(ax7Var.H, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(ax7Var.V)).b();
                        this.t = b4;
                        return b4;
                    }
                    return wv7Var4;
                }
                break;
            case -124479363:
                if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                    wv7 wv7Var5 = this.s;
                    if (wv7Var5 == null) {
                        Intent intent5 = new Intent("com.google.android.gms.cast.framework.action.DISCONNECT");
                        intent5.setComponent(componentName);
                        wv7 b5 = new vv7(ax7Var.H, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(ax7Var.V, "")).b();
                        this.s = b5;
                        return b5;
                    }
                    return wv7Var5;
                }
                break;
            case 235550565:
                if (str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK")) {
                    j01 j01Var = this.k;
                    int i6 = j01Var.b;
                    if (j01Var.a) {
                        wv7 wv7Var6 = this.n;
                        if (wv7Var6 == null) {
                            if (i6 == 2) {
                                i = ax7Var.f;
                                i2 = ax7Var.K;
                            } else {
                                i = ax7Var.h;
                                i2 = ax7Var.L;
                            }
                            Intent intent6 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                            intent6.setComponent(componentName);
                            wv7 b6 = new vv7(i, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(i2)).b();
                            this.n = b6;
                            return b6;
                        }
                        return wv7Var6;
                    }
                    wv7 wv7Var7 = this.m;
                    if (wv7Var7 == null) {
                        Intent intent7 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                        intent7.setComponent(componentName);
                        wv7 b7 = new vv7(ax7Var.n, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(ax7Var.M)).b();
                        this.m = b7;
                        return b7;
                    }
                    return wv7Var7;
                }
                break;
            case 1362116196:
                if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                    wv7 wv7Var8 = this.q;
                    if (wv7Var8 == null) {
                        Intent intent8 = new Intent("com.google.android.gms.cast.framework.action.FORWARD");
                        intent8.setComponent(componentName);
                        intent8.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                        el6 el6Var2 = rwf.a;
                        int i7 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i8 = ax7Var.w;
                        if (i7 == 0) {
                            i8 = ax7Var.x;
                        } else if (j == 30000) {
                            i8 = ax7Var.y;
                        }
                        int i9 = ax7Var.P;
                        if (i7 == 0) {
                            i9 = ax7Var.Q;
                        } else if (j == 30000) {
                            i9 = ax7Var.R;
                        }
                        wv7 b8 = new vv7(i8, broadcast2, resources.getString(i9)).b();
                        this.q = b8;
                        return b8;
                    }
                    return wv7Var8;
                }
                break;
        }
        el6 el6Var3 = u;
        Log.e(el6Var3.a, el6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        Bitmap bitmap;
        PendingIntent activities;
        int[] iArr;
        wv7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager != null && this.k != null) {
            hza hzaVar = this.l;
            if (hzaVar == null) {
                bitmap = null;
            } else {
                bitmap = (Bitmap) hzaVar.b;
            }
            Context context = this.a;
            hw7 hw7Var = new hw7(context, "cast_media_notification");
            hw7Var.g(bitmap);
            ax7 ax7Var = this.c;
            hw7Var.F.icon = ax7Var.e;
            hw7Var.e = hw7.c((String) this.k.f);
            int i = 0;
            hw7Var.f = hw7.c(this.j.getString(ax7Var.J, (String) this.k.g));
            hw7Var.f(2, true);
            hw7Var.k = false;
            hw7Var.x = 1;
            ComponentName componentName = this.e;
            if (componentName == null) {
                activities = null;
            } else {
                Intent intent = new Intent();
                intent.putExtra("targetActivity", componentName);
                intent.setAction(componentName.flattenToString());
                intent.setComponent(componentName);
                ArrayList arrayList = new ArrayList();
                ComponentName component = intent.getComponent();
                if (component == null) {
                    component = intent.resolveActivity(context.getPackageManager());
                }
                if (component != null) {
                    int size = arrayList.size();
                    try {
                        for (Intent a2 = v5f.a(context, component); a2 != null; a2 = v5f.a(context, a2.getComponent())) {
                            arrayList.add(size, a2);
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                        throw new IllegalArgumentException(e);
                    }
                }
                arrayList.add(intent);
                if (!arrayList.isEmpty()) {
                    Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
                    intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                    activities = PendingIntent.getActivities(context, 1, intentArr, 201326592, null);
                } else {
                    vrb.b("No intents added to TaskStackBuilder; cannot getPendingIntent");
                    return;
                }
            }
            if (activities != null) {
                hw7Var.g = activities;
            }
            z8e z8eVar = ax7Var.W;
            el6 el6Var = u;
            if (z8eVar != null) {
                el6Var.b("actionsProvider != null", new Object[0]);
                int[] b = rwf.b(z8eVar);
                if (b == null) {
                    iArr = null;
                } else {
                    iArr = (int[]) b.clone();
                }
                this.g = iArr;
                ArrayList a3 = rwf.a(z8eVar);
                this.f = new ArrayList();
                if (a3 != null) {
                    int size2 = a3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = a3.get(i2);
                        i2++;
                        gv7 gv7Var = (gv7) obj;
                        String str = gv7Var.a;
                        if (!str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV") && !str.equals("com.google.android.gms.cast.framework.action.FORWARD") && !str.equals("com.google.android.gms.cast.framework.action.REWIND") && !str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING") && !str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            Intent intent2 = new Intent(str);
                            intent2.setComponent(this.d);
                            a = new vv7(gv7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), gv7Var.c).b();
                        } else {
                            a = a(str);
                        }
                        if (a != null) {
                            this.f.add(a);
                        }
                    }
                }
            } else {
                el6Var.b("actionsProvider == null", new Object[0]);
                this.f = new ArrayList();
                ArrayList arrayList2 = ax7Var.a;
                int size3 = arrayList2.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    wv7 a4 = a((String) obj2);
                    if (a4 != null) {
                        this.f.add(a4);
                    }
                }
                int[] iArr2 = ax7Var.b;
                this.g = (int[]) Arrays.copyOf(iArr2, iArr2.length).clone();
            }
            ArrayList arrayList3 = this.f;
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj3 = arrayList3.get(i);
                i++;
                wv7 wv7Var = (wv7) obj3;
                if (wv7Var != null) {
                    hw7Var.b.add(wv7Var);
                }
            }
            ?? qw7Var = new qw7();
            qw7Var.e = null;
            int[] iArr3 = this.g;
            if (iArr3 != null) {
                qw7Var.e = iArr3;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
            if (mediaSessionCompat$Token != null) {
                qw7Var.f = mediaSessionCompat$Token;
            }
            hw7Var.i(qw7Var);
            notificationManager.notify("castMediaNotification", 1, hw7Var.b());
        }
    }
}
