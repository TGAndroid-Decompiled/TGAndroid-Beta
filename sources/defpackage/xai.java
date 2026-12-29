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
public final class xai {
    public static final zl6 u = new zl6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final ky7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final vn2 i;
    public final Resources j;
    public s01 k;
    public i2i l;
    public gx7 m;
    public gx7 n;
    public gx7 o;
    public gx7 p;
    public gx7 q;
    public gx7 r;
    public gx7 s;
    public gx7 t;

    public xai(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        zl6 zl6Var = ze1.l;
        ryh.e("Must be called from the main thread.");
        ze1 ze1Var = ze1.n;
        ryh.h(ze1Var);
        ryh.e("Must be called from the main thread.");
        cf1 cf1Var = ze1Var.e;
        ryh.h(cf1Var);
        af1 af1Var = cf1Var.f;
        ryh.h(af1Var);
        ky7 ky7Var = af1Var.d;
        ryh.h(ky7Var);
        this.c = ky7Var;
        af1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), af1Var.a);
        String str = ky7Var.d;
        if (!TextUtils.isEmpty(str)) {
            this.e = new ComponentName(context.getApplicationContext(), str);
        } else {
            this.e = null;
        }
        this.h = ky7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(ky7Var.L);
        this.i = new vn2(context.getApplicationContext(), new zs5(1, dimensionPixelSize, dimensionPixelSize));
        if (kyh.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(2131689633), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        dbi.a(f7i.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    public final gx7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        ky7 ky7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                    gx7 gx7Var = this.r;
                    if (gx7Var == null) {
                        Intent intent = new Intent("com.google.android.gms.cast.framework.action.REWIND");
                        intent.setComponent(componentName);
                        intent.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                        zl6 zl6Var = rmi.a;
                        int i3 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i4 = ky7Var.H;
                        if (i3 == 0) {
                            i4 = ky7Var.I;
                        } else if (j == 30000) {
                            i4 = ky7Var.J;
                        }
                        int i5 = ky7Var.V;
                        if (i3 == 0) {
                            i5 = ky7Var.W;
                        } else if (j == 30000) {
                            i5 = ky7Var.X;
                        }
                        gx7 b = new fx7(i4, broadcast, resources.getString(i5)).b();
                        this.r = b;
                        return b;
                    }
                    return gx7Var;
                }
                break;
            case -945151566:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                    boolean z = this.k.c;
                    gx7 gx7Var2 = this.o;
                    if (gx7Var2 == null) {
                        if (z) {
                            Intent intent2 = new Intent("com.google.android.gms.cast.framework.action.SKIP_NEXT");
                            intent2.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                        }
                        gx7 b2 = new fx7(ky7Var.r, pendingIntent, resources.getString(ky7Var.Q)).b();
                        this.o = b2;
                        return b2;
                    }
                    return gx7Var2;
                }
                break;
            case -945080078:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV")) {
                    boolean z2 = this.k.d;
                    gx7 gx7Var3 = this.p;
                    if (gx7Var3 == null) {
                        if (z2) {
                            Intent intent3 = new Intent("com.google.android.gms.cast.framework.action.SKIP_PREV");
                            intent3.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                        }
                        gx7 b3 = new fx7(ky7Var.s, pendingIntent, resources.getString(ky7Var.R)).b();
                        this.p = b3;
                        return b3;
                    }
                    return gx7Var3;
                }
                break;
            case -668151673:
                if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                    gx7 gx7Var4 = this.t;
                    if (gx7Var4 == null) {
                        Intent intent4 = new Intent("com.google.android.gms.cast.framework.action.STOP_CASTING");
                        intent4.setComponent(componentName);
                        gx7 b4 = new fx7(ky7Var.K, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(ky7Var.Y)).b();
                        this.t = b4;
                        return b4;
                    }
                    return gx7Var4;
                }
                break;
            case -124479363:
                if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                    gx7 gx7Var5 = this.s;
                    if (gx7Var5 == null) {
                        Intent intent5 = new Intent("com.google.android.gms.cast.framework.action.DISCONNECT");
                        intent5.setComponent(componentName);
                        gx7 b5 = new fx7(ky7Var.K, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(ky7Var.Y, "")).b();
                        this.s = b5;
                        return b5;
                    }
                    return gx7Var5;
                }
                break;
            case 235550565:
                if (str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK")) {
                    s01 s01Var = this.k;
                    int i6 = s01Var.b;
                    if (s01Var.a) {
                        gx7 gx7Var6 = this.n;
                        if (gx7Var6 == null) {
                            if (i6 == 2) {
                                i = ky7Var.f;
                                i2 = ky7Var.N;
                            } else {
                                i = ky7Var.h;
                                i2 = ky7Var.O;
                            }
                            Intent intent6 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                            intent6.setComponent(componentName);
                            gx7 b6 = new fx7(i, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(i2)).b();
                            this.n = b6;
                            return b6;
                        }
                        return gx7Var6;
                    }
                    gx7 gx7Var7 = this.m;
                    if (gx7Var7 == null) {
                        Intent intent7 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                        intent7.setComponent(componentName);
                        gx7 b7 = new fx7(ky7Var.n, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(ky7Var.P)).b();
                        this.m = b7;
                        return b7;
                    }
                    return gx7Var7;
                }
                break;
            case 1362116196:
                if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                    gx7 gx7Var8 = this.q;
                    if (gx7Var8 == null) {
                        Intent intent8 = new Intent("com.google.android.gms.cast.framework.action.FORWARD");
                        intent8.setComponent(componentName);
                        intent8.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                        zl6 zl6Var2 = rmi.a;
                        int i7 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i8 = ky7Var.w;
                        if (i7 == 0) {
                            i8 = ky7Var.x;
                        } else if (j == 30000) {
                            i8 = ky7Var.y;
                        }
                        int i9 = ky7Var.S;
                        if (i7 == 0) {
                            i9 = ky7Var.T;
                        } else if (j == 30000) {
                            i9 = ky7Var.U;
                        }
                        gx7 b8 = new fx7(i8, broadcast2, resources.getString(i9)).b();
                        this.q = b8;
                        return b8;
                    }
                    return gx7Var8;
                }
                break;
        }
        zl6 zl6Var3 = u;
        Log.e(zl6Var3.a, zl6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        Bitmap bitmap;
        PendingIntent activities;
        int[] iArr;
        gx7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager != null && this.k != null) {
            i2i i2iVar = this.l;
            if (i2iVar == null) {
                bitmap = null;
            } else {
                bitmap = (Bitmap) i2iVar.b;
            }
            Context context = this.a;
            rx7 rx7Var = new rx7(context, "cast_media_notification");
            rx7Var.g(bitmap);
            ky7 ky7Var = this.c;
            rx7Var.F.icon = ky7Var.e;
            rx7Var.e = rx7.c((String) this.k.f);
            int i = 0;
            rx7Var.f = rx7.c(this.j.getString(ky7Var.M, (String) this.k.g));
            rx7Var.f(2, true);
            rx7Var.k = false;
            rx7Var.x = 1;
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
                        for (Intent a2 = swh.a(context, component); a2 != null; a2 = swh.a(context, a2.getComponent())) {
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
                    rfe.b("No intents added to TaskStackBuilder; cannot getPendingIntent");
                    return;
                }
            }
            if (activities != null) {
                rx7Var.g = activities;
            }
            dzg dzgVar = ky7Var.Z;
            zl6 zl6Var = u;
            if (dzgVar != null) {
                zl6Var.b("actionsProvider != null", new Object[0]);
                int[] b = rmi.b(dzgVar);
                if (b == null) {
                    iArr = null;
                } else {
                    iArr = (int[]) b.clone();
                }
                this.g = iArr;
                ArrayList a3 = rmi.a(dzgVar);
                this.f = new ArrayList();
                if (a3 != null) {
                    int size2 = a3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = a3.get(i2);
                        i2++;
                        qw7 qw7Var = (qw7) obj;
                        String str = qw7Var.a;
                        if (!str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV") && !str.equals("com.google.android.gms.cast.framework.action.FORWARD") && !str.equals("com.google.android.gms.cast.framework.action.REWIND") && !str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING") && !str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            Intent intent2 = new Intent(str);
                            intent2.setComponent(this.d);
                            a = new fx7(qw7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), qw7Var.c).b();
                        } else {
                            a = a(str);
                        }
                        if (a != null) {
                            this.f.add(a);
                        }
                    }
                }
            } else {
                zl6Var.b("actionsProvider == null", new Object[0]);
                this.f = new ArrayList();
                ArrayList arrayList2 = ky7Var.a;
                int size3 = arrayList2.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    gx7 a4 = a((String) obj2);
                    if (a4 != null) {
                        this.f.add(a4);
                    }
                }
                int[] iArr2 = ky7Var.b;
                this.g = (int[]) Arrays.copyOf(iArr2, iArr2.length).clone();
            }
            ArrayList arrayList3 = this.f;
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj3 = arrayList3.get(i);
                i++;
                gx7 gx7Var = (gx7) obj3;
                if (gx7Var != null) {
                    rx7Var.b.add(gx7Var);
                }
            }
            ?? ay7Var = new ay7();
            ay7Var.e = null;
            int[] iArr3 = this.g;
            if (iArr3 != null) {
                ay7Var.e = iArr3;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
            if (mediaSessionCompat$Token != null) {
                ay7Var.f = mediaSessionCompat$Token;
            }
            rx7Var.i(ay7Var);
            notificationManager.notify("castMediaNotification", 1, rx7Var.b());
        }
    }
}
