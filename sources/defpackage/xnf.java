package defpackage;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.a;
import android.support.v4.media.session.f;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.framework.ReconnectionService;
import java.util.ArrayList;
public final class xnf {
    public static final mf6 v = new mf6("MediaSessionManager", null);
    public final Context a;
    public final nd1 b;
    public final ekd c;
    public final oca d;
    public final kq7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final jm2 h;
    public final jm2 i;
    public final qcf j;
    public final jb9 k;
    public final ake l;
    public final pif m;
    public dc9 n;
    public CastDevice o;
    public vy6 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public xnf(Context context, nd1 nd1Var, ekd ekdVar) {
        oca ocaVar;
        kq7 kq7Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        kq7 kq7Var2;
        int size;
        this.a = context;
        this.b = nd1Var;
        this.c = ekdVar;
        mf6 mf6Var = kd1.l;
        vye.e("Must be called from the main thread.");
        kd1 kd1Var = kd1.n;
        qcf qcfVar = null;
        if (kd1Var != null) {
            ocaVar = kd1Var.b();
        } else {
            ocaVar = null;
        }
        this.d = ocaVar;
        ld1 ld1Var = nd1Var.f;
        if (ld1Var == null) {
            kq7Var = null;
        } else {
            kq7Var = ld1Var.d;
        }
        this.e = kq7Var;
        this.m = new pif(this, (byte) 2);
        if (ld1Var == null) {
            str = null;
        } else {
            str = ld1Var.b;
        }
        if (!TextUtils.isEmpty(str)) {
            componentName = new ComponentName(context, str);
        } else {
            componentName = null;
        }
        this.f = componentName;
        if (ld1Var == null) {
            str2 = null;
        } else {
            str2 = ld1Var.a;
        }
        if (!TextUtils.isEmpty(str2)) {
            componentName2 = new ComponentName(context, str2);
        } else {
            componentName2 = null;
        }
        this.g = componentName2;
        jm2 jm2Var = new jm2(context);
        this.h = jm2Var;
        jm2Var.f = new ude(this);
        jm2 jm2Var2 = new jm2(context);
        this.i = jm2Var2;
        jm2Var2.f = new ltd(this);
        this.k = new jb9(Looper.getMainLooper(), (byte) 3);
        mf6 mf6Var2 = qcf.u;
        ld1 ld1Var2 = nd1Var.f;
        if (ld1Var2 != null && (kq7Var2 = ld1Var2.d) != null) {
            r0e r0eVar = kq7Var2.W;
            if (r0eVar != null) {
                ArrayList a = kof.a(r0eVar);
                int[] b = kof.b(r0eVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(mf6Var2.a, mf6Var2.d(ro7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r1 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(mf6Var2.a, mf6Var2.d(ro7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(mf6Var2.a, mf6Var2.d(ro7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(mf6Var2.a, mf6Var2.d(ro7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            qcfVar = new qcf(context);
        }
        this.j = qcfVar;
        this.l = new ake(this, (byte) 3);
    }

    public final void a(dc9 dc9Var, CastDevice castDevice) {
        ld1 ld1Var;
        ComponentName componentName;
        nd1 nd1Var = this.b;
        if (nd1Var == null) {
            ld1Var = null;
        } else {
            ld1Var = nd1Var.f;
        }
        if (!this.q && nd1Var != null && ld1Var != null && this.e != null && dc9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = dc9Var;
            dc9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (ld1Var.f) {
                vy6 vy6Var = new vy6(context, "CastMediaSession", componentName, broadcast);
                this.p = vy6Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    ps psVar = MediaMetadataCompat.d;
                    if (psVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) psVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        kr5.i("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        vy6Var.r0(new MediaMetadataCompat(bundle));
                    }
                }
                vy6Var.p0(new xk7(this, (byte) 1), null);
                vy6Var.n0(true);
                this.c.T(vy6Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xnf.b():void");
    }

    public final long c(String str, int i, Bundle bundle) {
        long j;
        int hashCode = str.hashCode();
        if (hashCode != -945151566) {
            if (hashCode != -945080078) {
                if (hashCode == 235550565 && str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK")) {
                    int i2 = 3;
                    if (i == 3) {
                        j = 514;
                    } else {
                        i2 = i;
                        j = 512;
                    }
                    if (i2 != 2) {
                        return j;
                    }
                    return 516L;
                }
            } else if (str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV")) {
                dc9 dc9Var = this.n;
                if (dc9Var != null && dc9Var.h()) {
                    n17 e = dc9Var.e();
                    vye.h(e);
                    if ((e.n & 128) == 0 && e.G == 0) {
                        Integer num = (Integer) e.O.get(e.c);
                        if (num != null && num.intValue() > 0) {
                            return 16L;
                        }
                    } else {
                        return 16L;
                    }
                }
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
                return 0L;
            }
        } else if (str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
            dc9 dc9Var2 = this.n;
            if (dc9Var2 != null && dc9Var2.h()) {
                n17 e2 = dc9Var2.e();
                vye.h(e2);
                if ((e2.n & 64) == 0 && e2.G == 0) {
                    Integer num2 = (Integer) e2.O.get(e2.c);
                    if (num2 != null && num2.intValue() < e2.H.size() - 1) {
                        return 32L;
                    }
                } else {
                    return 32L;
                }
            }
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        }
        return 0L;
    }

    public final Uri d(qu6 qu6Var) {
        h0d h0dVar;
        ld1 ld1Var = this.b.f;
        if (ld1Var != null) {
            ld1Var.b();
        }
        ArrayList arrayList = qu6Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            h0dVar = (h0d) qu6Var.a.get(0);
        } else {
            h0dVar = null;
        }
        if (h0dVar == null) {
            return null;
        }
        return h0dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        e44 e44Var;
        String str;
        MediaMetadata metadata;
        vy6 vy6Var = this.p;
        if (vy6Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        vy6 vy6Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (vy6Var2 != null && (metadata = ((a) ((rn4) vy6Var2.c).b).a.getMetadata()) != null) {
            ps psVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        if (mediaMetadataCompat == null) {
            e44Var = new e44((byte) 16);
        } else {
            e44Var = new e44(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        e44Var.Q(str, bitmap);
        vy6Var.r0(new MediaMetadataCompat((Bundle) e44Var.b));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.qo7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xnf.f(android.support.v4.media.session.f, java.lang.String, qo7):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            jb9 jb9Var = this.k;
            ake akeVar = this.l;
            if (akeVar != null) {
                jb9Var.removeCallbacks(akeVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    jb9Var.postDelayed(akeVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        qcf qcfVar = this.j;
        if (qcfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            jm2 jm2Var = qcfVar.i;
            jm2Var.J();
            jm2Var.f = null;
            NotificationManager notificationManager = qcfVar.b;
            if (notificationManager != null) {
                notificationManager.cancel("castMediaNotification", 1);
            }
        }
    }

    public final void i() {
        if (!this.b.h) {
            return;
        }
        this.k.removeCallbacks(this.l);
        Context context = this.a;
        Intent intent = new Intent(context, ReconnectionService.class);
        intent.setPackage(context.getPackageName());
        context.stopService(intent);
    }

    public final void j(int i, MediaInfo mediaInfo) {
        PlaybackStateCompat b;
        vy6 vy6Var;
        qu6 qu6Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        e44 e44Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        r0e r0eVar;
        long j3;
        int i2;
        vy6 vy6Var2 = this.p;
        if (vy6Var2 != null) {
            iy6 iy6Var = (iy6) vy6Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            dc9 dc9Var = this.n;
            kq7 kq7Var = this.e;
            if (dc9Var != null && this.j != null) {
                if (dc9Var.s() != 0 && !dc9Var.j()) {
                    j2 = dc9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(i, j2, 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (kq7Var != null) {
                        r0eVar = kq7Var.W;
                    } else {
                        r0eVar = null;
                    }
                    dc9 dc9Var2 = this.n;
                    if (dc9Var2 != null && !dc9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (r0eVar != null) {
                        ArrayList a = kof.a(r0eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                qo7 qo7Var = (qo7) obj;
                                int i4 = size;
                                String str = qo7Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, qo7Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (kq7Var != null) {
                        ArrayList arrayList2 = kq7Var.a;
                        int size2 = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj2 = arrayList2.get(i5);
                            i5++;
                            ArrayList arrayList3 = arrayList2;
                            String str2 = (String) obj2;
                            if (!TextUtils.equals(str2, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str2, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str2, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                i2 = size2;
                                f(fVar, str2, null);
                            } else {
                                i2 = size2;
                                j3 |= c(str2, i, bundle);
                            }
                            size2 = i2;
                            arrayList2 = arrayList3;
                        }
                    }
                    fVar.e = j3;
                    b = fVar.b();
                }
            } else {
                b = fVar.b();
            }
            vy6Var2.s0(b);
            if (kq7Var != null && kq7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (kq7Var != null && kq7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                iy6Var.a.setExtras(bundle);
            }
            if (i != 0) {
                if (this.n != null) {
                    ComponentName componentName = this.f;
                    if (componentName == null) {
                        activity = null;
                    } else {
                        Intent intent = new Intent();
                        intent.setComponent(componentName);
                        activity = PendingIntent.getActivity(this.a, 0, intent, 201326592);
                    }
                    if (activity != null) {
                        iy6Var.a.setSessionActivity(activity);
                    }
                }
                dc9 dc9Var3 = this.n;
                if (dc9Var3 != null && (vy6Var = this.p) != null && mediaInfo != null && (qu6Var = mediaInfo.d) != null) {
                    Bundle bundle2 = qu6Var.b;
                    if (dc9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    qu6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    qu6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    vy6 vy6Var3 = this.p;
                    if (vy6Var3 != null && (metadata = ((a) ((rn4) vy6Var3.c).b).a.getMetadata()) != null) {
                        ps psVar = MediaMetadataCompat.d;
                        Parcel obtain = Parcel.obtain();
                        metadata.writeToParcel(obtain, 0);
                        obtain.setDataPosition(0);
                        mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                        obtain.recycle();
                        mediaMetadataCompat.b = metadata;
                    } else {
                        mediaMetadataCompat = null;
                    }
                    if (mediaMetadataCompat == null) {
                        e44Var = new e44((byte) 16);
                    } else {
                        e44Var = new e44(mediaMetadataCompat);
                    }
                    e44Var.R(j);
                    if (string != null) {
                        e44Var.S("android.media.metadata.TITLE", string);
                        e44Var.S("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        e44Var.S("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    vy6Var.r0(new MediaMetadataCompat((Bundle) e44Var.b));
                    Uri d = d(qu6Var);
                    if (d != null) {
                        this.h.I(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(qu6Var);
                    if (d2 != null) {
                        this.i.I(d2);
                        return;
                    } else {
                        e(3, bitmap);
                        return;
                    }
                }
                return;
            }
            vy6Var2.r0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
