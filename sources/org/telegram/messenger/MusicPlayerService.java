package org.telegram.messenger;

import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.media.RemoteControlClient;
import android.os.Build;
import android.os.IBinder;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.f;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class MusicPlayerService extends Service implements ax7 {
    public static final boolean s;
    public static d57 w;
    public RemoteControlClient a;
    public AudioManager b;
    public f c;
    public Bitmap d;
    public int e;
    public ImageReceiver f;
    public boolean h;
    public String n;
    public final et r = new et((byte) 2);

    static {
        boolean z;
        if (Build.VERSION.SDK_INT < 29 && !TextUtils.isEmpty(nm.n1("ro.miui.ui.version.code"))) {
            z = true;
        } else {
            z = false;
        }
        s = z;
    }

    public static int b(int i) {
        if (Build.VERSION.SDK_INT < 31 && n6i.b()) {
            return i & (-100663297);
        }
        return i;
    }

    public static float d(dc7 dc7Var, boolean z) {
        if (z) {
            if (dc7Var != null) {
                if (dc7.f5(dc7Var.k) || dc7Var.u4()) {
                    return MediaController.x().t0;
                }
                return 1.0f;
            }
            return 1.0f;
        }
        return 0.0f;
    }

    public static void g() {
        if (w != null) {
            int i = apa.O0;
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            }
            w.m0(i2);
        }
    }

    public final void a(defpackage.dc7 r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MusicPlayerService.a(dc7, boolean):void");
    }

    public final Bitmap c(TLObject tLObject, boolean z, boolean z2) {
        int i;
        sd0 sd0Var;
        TLRPC.FileLocation fileLocation;
        TLRPC.FileLocation fileLocation2;
        if (z) {
            i = 600;
        } else {
            i = 100;
        }
        int i2 = i;
        try {
            if (tLObject instanceof k2d) {
                k2d k2dVar = (k2d) tLObject;
                TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
                if (z) {
                    fileLocation2 = userProfilePhoto.photo_big;
                } else {
                    fileLocation2 = userProfilePhoto.photo_small;
                }
                if (fileLocation2 != null) {
                    pg4.I(t9f.w0);
                    File M = pg4.M(fileLocation2, null, true, true);
                    if (M.exists()) {
                        float f = i2;
                        return zt5.H(M.getAbsolutePath(), null, f, f, false);
                    } else if (z) {
                        if (z2) {
                            this.n = pg4.t(null, fileLocation2);
                            this.f.b0(au5.l(t9f.w0, 0, k2dVar), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            } else {
                bxb bxbVar = (bxb) tLObject;
                TLRPC.ChatPhoto chatPhoto = bxbVar.photo;
                if (z) {
                    fileLocation = chatPhoto.photo_big;
                } else {
                    fileLocation = chatPhoto.photo_small;
                }
                if (fileLocation != null) {
                    pg4.I(t9f.w0);
                    File M2 = pg4.M(fileLocation, null, true, true);
                    if (M2.exists()) {
                        float f2 = i2;
                        return zt5.H(M2.getAbsolutePath(), null, f2, f2, false);
                    } else if (z) {
                        if (z2) {
                            this.n = pg4.t(null, fileLocation);
                            this.f.b0(au5.a(0, bxbVar), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            ug4.g(th, true);
        }
        if (z) {
            return null;
        }
        yle.Q(this);
        if (tLObject instanceof k2d) {
            sd0Var = new sd0(0, (k2d) tLObject);
        } else {
            sd0Var = new sd0((bxb) tLObject);
        }
        sd0Var.r = 1;
        float f3 = i2;
        Bitmap createBitmap = Bitmap.createBitmap(nm.M(f3), nm.M(f3), Bitmap.Config.ARGB_8888);
        sd0Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        sd0Var.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        int i3;
        float f;
        if (i == ex7.i2) {
            dc7 dc7Var = MediaController.x().y0;
            if (dc7Var != null) {
                a(dc7Var, false);
            } else {
                stopSelf();
            }
        } else if (i == ex7.k2) {
            dc7 dc7Var2 = MediaController.x().y0;
            if (dc7Var2 != null) {
                long round = Math.round(((Float) objArr[1]).floatValue() * dc7Var2.j0) * 1000;
                f(round);
                RemoteControlClient remoteControlClient = this.a;
                if (remoteControlClient != null) {
                    if (MediaController.x().G()) {
                        i3 = 2;
                    } else {
                        i3 = 3;
                    }
                    if (MediaController.x().G()) {
                        f = 0.0f;
                    } else {
                        f = 1.0f;
                    }
                    remoteControlClient.setPlaybackState(i3, round, f);
                }
            }
        } else if (i == ex7.T1) {
            String str3 = (String) objArr[0];
            dc7 dc7Var3 = MediaController.x().y0;
            if (dc7Var3 != null && (str2 = this.n) != null && str2.equals(str3)) {
                a(dc7Var3, false);
            }
        } else if (i == ex7.a2) {
            String str4 = (String) objArr[0];
            dc7 dc7Var4 = MediaController.x().y0;
            if (dc7Var4 != null && (str = this.n) != null && str.equals(str4)) {
                a(dc7Var4, false);
            }
        }
    }

    public final Bitmap e(String str, boolean z, boolean z2) {
        float f;
        File w2 = zt5.w(str);
        if (w2.exists()) {
            String absolutePath = w2.getAbsolutePath();
            if (z) {
                f = 600.0f;
            } else {
                f = 100.0f;
            }
            return zt5.H(absolutePath, null, f, f, false);
        } else if (z2) {
            this.n = w2.getAbsolutePath();
            if (!z) {
                this.f.c0(str, "48_48", null, null, 0L);
            }
            return null;
        } else {
            this.n = null;
            return null;
        }
    }

    public final void f(long j) {
        long j2;
        int i;
        int i2;
        int i3;
        this.c = new f();
        boolean G = MediaController.x().G();
        boolean z = !G;
        if (MediaController.x().E0) {
            f fVar = this.c;
            fVar.c(1.0f, 6, 0L);
            fVar.e = 0L;
        } else {
            dc7 dc7Var = MediaController.x().y0;
            if (dc7Var != null && dc7Var.W3()) {
                if (apa.J0) {
                    i3 = 2131232588;
                } else {
                    i3 = 2131232589;
                }
                f fVar2 = this.c;
                String M0 = fj6.M0(2131744845, null);
                if (!TextUtils.isEmpty(M0)) {
                    fVar2.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.shuffle", M0, i3, null));
                    j2 = 2360118;
                } else {
                    ej6.j("You must specify a name to build a CustomAction");
                    return;
                }
            } else {
                j2 = 2360070;
            }
            f fVar3 = this.c;
            if (!G) {
                i = 3;
            } else {
                i = 2;
            }
            fVar3.c(d(dc7Var, z), i, j);
            fVar3.e = j2;
            if (dc7Var != null && dc7Var.W3()) {
                int i4 = apa.O0;
                if (i4 != 1) {
                    if (i4 != 2) {
                        i2 = 2131232583;
                    } else {
                        i2 = 2131232587;
                    }
                } else {
                    i2 = 2131232586;
                }
                f fVar4 = this.c;
                String M02 = fj6.M0(2131745802, null);
                if (!TextUtils.isEmpty(M02)) {
                    fVar4.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.repeat", M02, i2, null));
                } else {
                    ej6.j("You must specify a name to build a CustomAction");
                    return;
                }
            }
        }
        w.k0(this.c.b());
    }

    @Override
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public final void onCreate() {
        this.b = (AudioManager) getSystemService("audio");
        for (int i = 0; i < 4; i++) {
            ex7.f(i).a(this, ex7.k2);
            ex7.f(i).a(this, ex7.i2);
            ex7.f(i).a(this, ex7.T1);
            ex7.f(i).a(this, ex7.a2);
        }
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.f = imageReceiver;
        imageReceiver.k1 = new b96(this, (byte) 24);
        if (w == null) {
            w = new d57(getApplicationContext(), "telegramAudioPlayer", (ComponentName) null, (PendingIntent) null);
        }
        this.c = new f();
        this.d = Bitmap.createBitmap(nm.M(102.0f), nm.M(102.0f), Bitmap.Config.ARGB_8888);
        Drawable drawable = getResources().getDrawable(2131232479);
        drawable.setBounds(0, 0, this.d.getWidth(), this.d.getHeight());
        drawable.draw(new Canvas(this.d));
        w.h0(new jr7(this, (byte) 0), null);
        w.f0(true);
        g();
        d57 d57Var = w;
        if (d57Var != null) {
            d57Var.p0(apa.J0 ? 1 : 0);
        }
        registerReceiver(this.r, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
        super.onCreate();
    }

    @Override
    public final void onDestroy() {
        int i;
        unregisterReceiver(this.r);
        super.onDestroy();
        stopForeground(true);
        RemoteControlClient remoteControlClient = this.a;
        if (remoteControlClient != null) {
            RemoteControlClient.MetadataEditor editMetadata = remoteControlClient.editMetadata(true);
            editMetadata.clear();
            editMetadata.apply();
            this.b.unregisterRemoteControlClient(this.a);
        }
        d57 d57Var = w;
        if (d57Var != null) {
            d57Var.h0(null, null);
            w.k0(new PlaybackStateCompat(1, 0L, 0L, 0.0f, 0L, 0, null, SystemClock.elapsedRealtime(), new ArrayList(), -1L, null));
            w.j0(null);
            i = 0;
            w.f0(false);
        } else {
            i = 0;
        }
        for (int i2 = i; i2 < 4; i2++) {
            ex7.f(i2).n(this, ex7.k2);
            ex7.f(i2).n(this, ex7.i2);
            ex7.f(i2).n(this, ex7.T1);
            ex7.f(i2).n(this, ex7.a2);
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null) {
            try {
                if ((getPackageName() + ".STOP_PLAYER").equals(intent.getAction())) {
                    MediaController.x().l(true, true, false, false);
                    return 2;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        dc7 dc7Var = MediaController.x().y0;
        if (dc7Var == null) {
            nm.h3(new yv6(this, (byte) 21));
            return 1;
        }
        if (s) {
            ComponentName componentName = new ComponentName(getApplicationContext(), MusicPlayerReceiver.class.getName());
            try {
                if (this.a == null) {
                    this.b.registerMediaButtonEventReceiver(componentName);
                    Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
                    intent2.setComponent(componentName);
                    RemoteControlClient remoteControlClient = new RemoteControlClient(PendingIntent.getBroadcast(this, 0, intent2, b(33554432)));
                    this.a = remoteControlClient;
                    this.b.registerRemoteControlClient(remoteControlClient);
                }
                this.a.setTransportControlFlags(189);
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        }
        a(dc7Var, false);
        return 1;
    }
}
