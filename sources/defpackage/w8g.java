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
public final class w8g {
    public static final sr6 v = new sr6("MediaSessionManager", null);
    public final Context a;
    public final qg1 b;
    public final h5e c;
    public final xsa d;
    public final p48 e;
    public final ComponentName f;
    public final ComponentName g;
    public final rq2 h;
    public final rq2 i;
    public final qxf j;
    public final rq9 k;
    public final f5e l;
    public final o3g m;
    public lr9 n;
    public CastDevice o;
    public bb7 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public w8g(Context context, qg1 qg1Var, h5e h5eVar) {
        xsa xsaVar;
        p48 p48Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        p48 p48Var2;
        int size;
        this.a = context;
        this.b = qg1Var;
        this.c = h5eVar;
        sr6 sr6Var = ng1.l;
        zkf.e("Must be called from the main thread.");
        ng1 ng1Var = ng1.n;
        qxf qxfVar = null;
        if (ng1Var != null) {
            xsaVar = ng1Var.b();
        } else {
            xsaVar = null;
        }
        this.d = xsaVar;
        og1 og1Var = qg1Var.f;
        if (og1Var == null) {
            p48Var = null;
        } else {
            p48Var = og1Var.d;
        }
        this.e = p48Var;
        this.m = new o3g(this, (byte) 2);
        if (og1Var == null) {
            str = null;
        } else {
            str = og1Var.b;
        }
        if (!TextUtils.isEmpty(str)) {
            componentName = new ComponentName(context, str);
        } else {
            componentName = null;
        }
        this.f = componentName;
        if (og1Var == null) {
            str2 = null;
        } else {
            str2 = og1Var.a;
        }
        if (!TextUtils.isEmpty(str2)) {
            componentName2 = new ComponentName(context, str2);
        } else {
            componentName2 = null;
        }
        this.g = componentName2;
        rq2 rq2Var = new rq2(context);
        this.h = rq2Var;
        rq2Var.f = new tld(this, (byte) 12);
        rq2 rq2Var2 = new rq2(context);
        this.i = rq2Var2;
        rq2Var2.f = new vld(this, (byte) 13);
        this.k = new rq9(Looper.getMainLooper(), (byte) 3);
        sr6 sr6Var2 = qxf.u;
        og1 og1Var2 = qg1Var.f;
        if (og1Var2 != null && (p48Var2 = og1Var2.d) != null) {
            vle vleVar = p48Var2.Z;
            if (vleVar != null) {
                ArrayList a = j9g.a(vleVar);
                int[] b = j9g.b(vleVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(sr6Var2.a, sr6Var2.d(v28.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r1 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(sr6Var2.a, sr6Var2.d(v28.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(sr6Var2.a, sr6Var2.d(v28.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(sr6Var2.a, sr6Var2.d(v28.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            qxfVar = new qxf(context);
        }
        this.j = qxfVar;
        this.l = new f5e(this, (byte) 6);
    }

    public final void a(lr9 lr9Var, CastDevice castDevice) {
        og1 og1Var;
        ComponentName componentName;
        qg1 qg1Var = this.b;
        if (qg1Var == null) {
            og1Var = null;
        } else {
            og1Var = qg1Var.f;
        }
        if (!this.q && qg1Var != null && og1Var != null && this.e != null && lr9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = lr9Var;
            lr9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (og1Var.f) {
                bb7 bb7Var = new bb7(context, "CastMediaSession", componentName, broadcast);
                this.p = bb7Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    ru ruVar = MediaMetadataCompat.d;
                    if (ruVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) ruVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        wo6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        bb7Var.u0(new MediaMetadataCompat(bundle));
                    }
                }
                bb7Var.s0(new mx7(this, (byte) 1), null);
                bb7Var.q0(true);
                this.c.T(bb7Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w8g.b():void");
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
                lr9 lr9Var = this.n;
                if (lr9Var != null && lr9Var.h()) {
                    td7 e = lr9Var.e();
                    zkf.h(e);
                    if ((e.n & 128) == 0 && e.J == 0) {
                        Integer num = (Integer) e.R.get(e.c);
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
            lr9 lr9Var2 = this.n;
            if (lr9Var2 != null && lr9Var2.h()) {
                td7 e2 = lr9Var2.e();
                zkf.h(e2);
                if ((e2.n & 64) == 0 && e2.J == 0) {
                    Integer num2 = (Integer) e2.R.get(e2.c);
                    if (num2 != null && num2.intValue() < e2.K.size() - 1) {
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

    public final Uri d(z67 z67Var) {
        lld lldVar;
        og1 og1Var = this.b.f;
        if (og1Var != null) {
            og1Var.b();
        }
        ArrayList arrayList = z67Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            lldVar = (lld) z67Var.a.get(0);
        } else {
            lldVar = null;
        }
        if (lldVar == null) {
            return null;
        }
        return lldVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        ei3 ei3Var;
        String str;
        MediaMetadata metadata;
        bb7 bb7Var = this.p;
        if (bb7Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        bb7 bb7Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (bb7Var2 != null && (metadata = ((a) ((aj4) bb7Var2.c).b).a.getMetadata()) != null) {
            ru ruVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        if (mediaMetadataCompat == null) {
            ei3Var = new ei3((byte) 23);
        } else {
            ei3Var = new ei3(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        ei3Var.Q0(str, bitmap);
        bb7Var.u0(new MediaMetadataCompat((Bundle) ei3Var.a));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.u28 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w8g.f(android.support.v4.media.session.f, java.lang.String, u28):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            rq9 rq9Var = this.k;
            f5e f5eVar = this.l;
            if (f5eVar != null) {
                rq9Var.removeCallbacks(f5eVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    rq9Var.postDelayed(f5eVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        qxf qxfVar = this.j;
        if (qxfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            rq2 rq2Var = qxfVar.i;
            rq2Var.K();
            rq2Var.f = null;
            NotificationManager notificationManager = qxfVar.b;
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
        bb7 bb7Var;
        z67 z67Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        ei3 ei3Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        vle vleVar;
        long j3;
        int i2;
        bb7 bb7Var2 = this.p;
        if (bb7Var2 != null) {
            oa7 oa7Var = (oa7) bb7Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            lr9 lr9Var = this.n;
            p48 p48Var = this.e;
            if (lr9Var != null && this.j != null) {
                if (lr9Var.s() != 0 && !lr9Var.j()) {
                    j2 = lr9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(1.0f, i, j2);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (p48Var != null) {
                        vleVar = p48Var.Z;
                    } else {
                        vleVar = null;
                    }
                    lr9 lr9Var2 = this.n;
                    if (lr9Var2 != null && !lr9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (vleVar != null) {
                        ArrayList a = j9g.a(vleVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                u28 u28Var = (u28) obj;
                                int i4 = size;
                                String str = u28Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, u28Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (p48Var != null) {
                        ArrayList arrayList2 = p48Var.a;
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
            bb7Var2.v0(b);
            if (p48Var != null && p48Var.a0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (p48Var != null && p48Var.b0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                oa7Var.a.setExtras(bundle);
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
                        oa7Var.a.setSessionActivity(activity);
                    }
                }
                lr9 lr9Var3 = this.n;
                if (lr9Var3 != null && (bb7Var = this.p) != null && mediaInfo != null && (z67Var = mediaInfo.d) != null) {
                    Bundle bundle2 = z67Var.b;
                    if (lr9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    z67.d(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    z67.d(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    bb7 bb7Var3 = this.p;
                    if (bb7Var3 != null && (metadata = ((a) ((aj4) bb7Var3.c).b).a.getMetadata()) != null) {
                        ru ruVar = MediaMetadataCompat.d;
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
                        ei3Var = new ei3((byte) 23);
                    } else {
                        ei3Var = new ei3(mediaMetadataCompat);
                    }
                    ei3Var.R0(j);
                    if (string != null) {
                        ei3Var.S0("android.media.metadata.TITLE", string);
                        ei3Var.S0("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        ei3Var.S0("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    bb7Var.u0(new MediaMetadataCompat((Bundle) ei3Var.a));
                    Uri d = d(z67Var);
                    if (d != null) {
                        this.h.J(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(z67Var);
                    if (d2 != null) {
                        this.i.J(d2);
                        return;
                    } else {
                        e(3, bitmap);
                        return;
                    }
                }
                return;
            }
            bb7Var2.u0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
