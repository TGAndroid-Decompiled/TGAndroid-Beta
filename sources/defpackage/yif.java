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
public final class yif {
    public static final ek6 u = new ek6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final jw7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final ao2 i;
    public final Resources j;
    public j01 k;
    public yxa l;
    public fv7 m;
    public fv7 n;
    public fv7 o;
    public fv7 p;
    public fv7 q;
    public fv7 r;
    public fv7 s;
    public fv7 t;

    public yif(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        ek6 ek6Var = te1.l;
        o5f.e("Must be called from the main thread.");
        te1 te1Var = te1.n;
        o5f.h(te1Var);
        o5f.e("Must be called from the main thread.");
        we1 we1Var = te1Var.e;
        o5f.h(we1Var);
        ue1 ue1Var = we1Var.f;
        o5f.h(ue1Var);
        jw7 jw7Var = ue1Var.d;
        o5f.h(jw7Var);
        this.c = jw7Var;
        ue1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), ue1Var.a);
        String str = jw7Var.d;
        if (!TextUtils.isEmpty(str)) {
            this.e = new ComponentName(context.getApplicationContext(), str);
        } else {
            this.e = null;
        }
        this.h = jw7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(jw7Var.I);
        this.i = new ao2(context.getApplicationContext(), new ur5(1, dimensionPixelSize, dimensionPixelSize));
        if (j5f.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(2131689633), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        ejf.a(gff.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    public final fv7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        jw7 jw7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                    fv7 fv7Var = this.r;
                    if (fv7Var == null) {
                        Intent intent = new Intent("com.google.android.gms.cast.framework.action.REWIND");
                        intent.setComponent(componentName);
                        intent.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                        ek6 ek6Var = suf.a;
                        int i3 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i4 = jw7Var.E;
                        if (i3 == 0) {
                            i4 = jw7Var.F;
                        } else if (j == 30000) {
                            i4 = jw7Var.G;
                        }
                        int i5 = jw7Var.S;
                        if (i3 == 0) {
                            i5 = jw7Var.T;
                        } else if (j == 30000) {
                            i5 = jw7Var.U;
                        }
                        fv7 b = new ev7(i4, broadcast, resources.getString(i5)).b();
                        this.r = b;
                        return b;
                    }
                    return fv7Var;
                }
                break;
            case -945151566:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                    boolean z = this.k.c;
                    fv7 fv7Var2 = this.o;
                    if (fv7Var2 == null) {
                        if (z) {
                            Intent intent2 = new Intent("com.google.android.gms.cast.framework.action.SKIP_NEXT");
                            intent2.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                        }
                        fv7 b2 = new ev7(jw7Var.r, pendingIntent, resources.getString(jw7Var.N)).b();
                        this.o = b2;
                        return b2;
                    }
                    return fv7Var2;
                }
                break;
            case -945080078:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV")) {
                    boolean z2 = this.k.d;
                    fv7 fv7Var3 = this.p;
                    if (fv7Var3 == null) {
                        if (z2) {
                            Intent intent3 = new Intent("com.google.android.gms.cast.framework.action.SKIP_PREV");
                            intent3.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                        }
                        fv7 b3 = new ev7(jw7Var.s, pendingIntent, resources.getString(jw7Var.O)).b();
                        this.p = b3;
                        return b3;
                    }
                    return fv7Var3;
                }
                break;
            case -668151673:
                if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                    fv7 fv7Var4 = this.t;
                    if (fv7Var4 == null) {
                        Intent intent4 = new Intent("com.google.android.gms.cast.framework.action.STOP_CASTING");
                        intent4.setComponent(componentName);
                        fv7 b4 = new ev7(jw7Var.H, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(jw7Var.V)).b();
                        this.t = b4;
                        return b4;
                    }
                    return fv7Var4;
                }
                break;
            case -124479363:
                if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                    fv7 fv7Var5 = this.s;
                    if (fv7Var5 == null) {
                        Intent intent5 = new Intent("com.google.android.gms.cast.framework.action.DISCONNECT");
                        intent5.setComponent(componentName);
                        fv7 b5 = new ev7(jw7Var.H, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(jw7Var.V, "")).b();
                        this.s = b5;
                        return b5;
                    }
                    return fv7Var5;
                }
                break;
            case 235550565:
                if (str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK")) {
                    j01 j01Var = this.k;
                    int i6 = j01Var.b;
                    if (j01Var.a) {
                        fv7 fv7Var6 = this.n;
                        if (fv7Var6 == null) {
                            if (i6 == 2) {
                                i = jw7Var.f;
                                i2 = jw7Var.K;
                            } else {
                                i = jw7Var.h;
                                i2 = jw7Var.L;
                            }
                            Intent intent6 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                            intent6.setComponent(componentName);
                            fv7 b6 = new ev7(i, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(i2)).b();
                            this.n = b6;
                            return b6;
                        }
                        return fv7Var6;
                    }
                    fv7 fv7Var7 = this.m;
                    if (fv7Var7 == null) {
                        Intent intent7 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                        intent7.setComponent(componentName);
                        fv7 b7 = new ev7(jw7Var.n, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(jw7Var.M)).b();
                        this.m = b7;
                        return b7;
                    }
                    return fv7Var7;
                }
                break;
            case 1362116196:
                if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                    fv7 fv7Var8 = this.q;
                    if (fv7Var8 == null) {
                        Intent intent8 = new Intent("com.google.android.gms.cast.framework.action.FORWARD");
                        intent8.setComponent(componentName);
                        intent8.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                        ek6 ek6Var2 = suf.a;
                        int i7 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i8 = jw7Var.w;
                        if (i7 == 0) {
                            i8 = jw7Var.x;
                        } else if (j == 30000) {
                            i8 = jw7Var.y;
                        }
                        int i9 = jw7Var.P;
                        if (i7 == 0) {
                            i9 = jw7Var.Q;
                        } else if (j == 30000) {
                            i9 = jw7Var.R;
                        }
                        fv7 b8 = new ev7(i8, broadcast2, resources.getString(i9)).b();
                        this.q = b8;
                        return b8;
                    }
                    return fv7Var8;
                }
                break;
        }
        ek6 ek6Var3 = u;
        Log.e(ek6Var3.a, ek6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        Bitmap bitmap;
        PendingIntent activities;
        int[] iArr;
        fv7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager != null && this.k != null) {
            yxa yxaVar = this.l;
            if (yxaVar == null) {
                bitmap = null;
            } else {
                bitmap = (Bitmap) yxaVar.b;
            }
            Context context = this.a;
            qv7 qv7Var = new qv7(context, "cast_media_notification");
            qv7Var.g(bitmap);
            jw7 jw7Var = this.c;
            qv7Var.F.icon = jw7Var.e;
            qv7Var.e = qv7.c((String) this.k.f);
            int i = 0;
            qv7Var.f = qv7.c(this.j.getString(jw7Var.J, (String) this.k.g));
            qv7Var.f(2, true);
            qv7Var.k = false;
            qv7Var.x = 1;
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
                        for (Intent a2 = w3f.a(context, component); a2 != null; a2 = w3f.a(context, a2.getComponent())) {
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
                    bqb.d("No intents added to TaskStackBuilder; cannot getPendingIntent");
                    return;
                }
            }
            if (activities != null) {
                qv7Var.g = activities;
            }
            a7e a7eVar = jw7Var.W;
            ek6 ek6Var = u;
            if (a7eVar != null) {
                ek6Var.b("actionsProvider != null", new Object[0]);
                int[] b = suf.b(a7eVar);
                if (b == null) {
                    iArr = null;
                } else {
                    iArr = (int[]) b.clone();
                }
                this.g = iArr;
                ArrayList a3 = suf.a(a7eVar);
                this.f = new ArrayList();
                if (a3 != null) {
                    int size2 = a3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = a3.get(i2);
                        i2++;
                        pu7 pu7Var = (pu7) obj;
                        String str = pu7Var.a;
                        if (!str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV") && !str.equals("com.google.android.gms.cast.framework.action.FORWARD") && !str.equals("com.google.android.gms.cast.framework.action.REWIND") && !str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING") && !str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            Intent intent2 = new Intent(str);
                            intent2.setComponent(this.d);
                            a = new ev7(pu7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), pu7Var.c).b();
                        } else {
                            a = a(str);
                        }
                        if (a != null) {
                            this.f.add(a);
                        }
                    }
                }
            } else {
                ek6Var.b("actionsProvider == null", new Object[0]);
                this.f = new ArrayList();
                ArrayList arrayList2 = jw7Var.a;
                int size3 = arrayList2.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    fv7 a4 = a((String) obj2);
                    if (a4 != null) {
                        this.f.add(a4);
                    }
                }
                int[] iArr2 = jw7Var.b;
                this.g = (int[]) Arrays.copyOf(iArr2, iArr2.length).clone();
            }
            ArrayList arrayList3 = this.f;
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj3 = arrayList3.get(i);
                i++;
                fv7 fv7Var = (fv7) obj3;
                if (fv7Var != null) {
                    qv7Var.b.add(fv7Var);
                }
            }
            ?? zv7Var = new zv7();
            zv7Var.e = null;
            int[] iArr3 = this.g;
            if (iArr3 != null) {
                zv7Var.e = iArr3;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
            if (mediaSessionCompat$Token != null) {
                zv7Var.f = mediaSessionCompat$Token;
            }
            qv7Var.i(zv7Var);
            notificationManager.notify("castMediaNotification", 1, qv7Var.b());
        }
    }
}
