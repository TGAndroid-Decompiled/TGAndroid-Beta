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
public final class xtf {
    public static final dk6 v = new dk6("MediaSessionManager", null);
    public final Context a;
    public final ve1 b;
    public final gqd c;
    public final tha d;
    public final xv7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final ao2 h;
    public final ao2 i;
    public final qif j;
    public final vg9 k;
    public final r1e l;
    public final pof m;
    public ph9 n;
    public CastDevice o;
    public x27 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public xtf(Context context, ve1 ve1Var, gqd gqdVar) {
        tha thaVar;
        xv7 xv7Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        xv7 xv7Var2;
        int size;
        this.a = context;
        this.b = ve1Var;
        this.c = gqdVar;
        dk6 dk6Var = se1.l;
        f5f.e("Must be called from the main thread.");
        se1 se1Var = se1.n;
        qif qifVar = null;
        if (se1Var != null) {
            thaVar = se1Var.b();
        } else {
            thaVar = null;
        }
        this.d = thaVar;
        te1 te1Var = ve1Var.f;
        if (te1Var == null) {
            xv7Var = null;
        } else {
            xv7Var = te1Var.d;
        }
        this.e = xv7Var;
        this.m = new pof(this, (byte) 2);
        if (te1Var == null) {
            str = null;
        } else {
            str = te1Var.b;
        }
        if (!TextUtils.isEmpty(str)) {
            componentName = new ComponentName(context, str);
        } else {
            componentName = null;
        }
        this.f = componentName;
        if (te1Var == null) {
            str2 = null;
        } else {
            str2 = te1Var.a;
        }
        if (!TextUtils.isEmpty(str2)) {
            componentName2 = new ComponentName(context, str2);
        } else {
            componentName2 = null;
        }
        this.g = componentName2;
        ao2 ao2Var = new ao2(context);
        this.h = ao2Var;
        ao2Var.f = new lrd(this);
        ao2 ao2Var2 = new ao2(context);
        this.i = ao2Var2;
        ao2Var2.f = new r6d(this, (byte) 13);
        this.k = new vg9(Looper.getMainLooper(), (byte) 3);
        dk6 dk6Var2 = qif.u;
        te1 te1Var2 = ve1Var.f;
        if (te1Var2 != null && (xv7Var2 = te1Var2.d) != null) {
            t6e t6eVar = xv7Var2.W;
            if (t6eVar != null) {
                ArrayList a = kuf.a(t6eVar);
                int[] b = kuf.b(t6eVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(dk6Var2.a, dk6Var2.d(eu7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r1 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(dk6Var2.a, dk6Var2.d(eu7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(dk6Var2.a, dk6Var2.d(eu7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(dk6Var2.a, dk6Var2.d(eu7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            qifVar = new qif(context);
        }
        this.j = qifVar;
        this.l = new r1e(this, (byte) 4);
    }

    public final void a(ph9 ph9Var, CastDevice castDevice) {
        te1 te1Var;
        ComponentName componentName;
        ve1 ve1Var = this.b;
        if (ve1Var == null) {
            te1Var = null;
        } else {
            te1Var = ve1Var.f;
        }
        if (!this.q && ve1Var != null && te1Var != null && this.e != null && ph9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = ph9Var;
            ph9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (te1Var.f) {
                x27 x27Var = new x27(context, "CastMediaSession", componentName, broadcast);
                this.p = x27Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    ot otVar = MediaMetadataCompat.d;
                    if (otVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) otVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        ih6.i("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        x27Var.q0(new MediaMetadataCompat(bundle));
                    }
                }
                x27Var.n0(new ap7(this, (byte) 1), null);
                x27Var.l0(true);
                this.c.T(x27Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xtf.b():void");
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
                ph9 ph9Var = this.n;
                if (ph9Var != null && ph9Var.h()) {
                    p57 e = ph9Var.e();
                    f5f.h(e);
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
            ph9 ph9Var2 = this.n;
            if (ph9Var2 != null && ph9Var2.h()) {
                p57 e2 = ph9Var2.e();
                f5f.h(e2);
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

    public final Uri d(ty6 ty6Var) {
        h6d h6dVar;
        te1 te1Var = this.b.f;
        if (te1Var != null) {
            te1Var.b();
        }
        ArrayList arrayList = ty6Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            h6dVar = (h6d) ty6Var.a.get(0);
        } else {
            h6dVar = null;
        }
        if (h6dVar == null) {
            return null;
        }
        return h6dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        vy6 vy6Var;
        String str;
        MediaMetadata metadata;
        x27 x27Var = this.p;
        if (x27Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        x27 x27Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (x27Var2 != null && (metadata = ((a) ((it4) x27Var2.c).b).a.getMetadata()) != null) {
            ot otVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        if (mediaMetadataCompat == null) {
            vy6Var = new vy6();
        } else {
            vy6Var = new vy6(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        vy6Var.h(str, bitmap);
        x27Var.q0(new MediaMetadataCompat(vy6Var.a));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.du7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xtf.f(android.support.v4.media.session.f, java.lang.String, du7):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            vg9 vg9Var = this.k;
            r1e r1eVar = this.l;
            if (r1eVar != null) {
                vg9Var.removeCallbacks(r1eVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    vg9Var.postDelayed(r1eVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        qif qifVar = this.j;
        if (qifVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            ao2 ao2Var = qifVar.i;
            ao2Var.K();
            ao2Var.f = null;
            NotificationManager notificationManager = qifVar.b;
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
        x27 x27Var;
        ty6 ty6Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        vy6 vy6Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        t6e t6eVar;
        long j3;
        int i2;
        x27 x27Var2 = this.p;
        if (x27Var2 != null) {
            k27 k27Var = (k27) x27Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            ph9 ph9Var = this.n;
            xv7 xv7Var = this.e;
            if (ph9Var != null && this.j != null) {
                if (ph9Var.s() != 0 && !ph9Var.j()) {
                    j2 = ph9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(i, j2, 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (xv7Var != null) {
                        t6eVar = xv7Var.W;
                    } else {
                        t6eVar = null;
                    }
                    ph9 ph9Var2 = this.n;
                    if (ph9Var2 != null && !ph9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (t6eVar != null) {
                        ArrayList a = kuf.a(t6eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                du7 du7Var = (du7) obj;
                                int i4 = size;
                                String str = du7Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, du7Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (xv7Var != null) {
                        ArrayList arrayList2 = xv7Var.a;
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
            x27Var2.r0(b);
            if (xv7Var != null && xv7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (xv7Var != null && xv7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                k27Var.a.setExtras(bundle);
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
                        k27Var.a.setSessionActivity(activity);
                    }
                }
                ph9 ph9Var3 = this.n;
                if (ph9Var3 != null && (x27Var = this.p) != null && mediaInfo != null && (ty6Var = mediaInfo.d) != null) {
                    Bundle bundle2 = ty6Var.b;
                    if (ph9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    ty6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    ty6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    x27 x27Var3 = this.p;
                    if (x27Var3 != null && (metadata = ((a) ((it4) x27Var3.c).b).a.getMetadata()) != null) {
                        ot otVar = MediaMetadataCompat.d;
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
                        vy6Var = new vy6();
                    } else {
                        vy6Var = new vy6(mediaMetadataCompat);
                    }
                    vy6Var.i(j);
                    if (string != null) {
                        vy6Var.j("android.media.metadata.TITLE", string);
                        vy6Var.j("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        vy6Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    x27Var.q0(new MediaMetadataCompat(vy6Var.a));
                    Uri d = d(ty6Var);
                    if (d != null) {
                        this.h.J(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(ty6Var);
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
            x27Var2.q0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
