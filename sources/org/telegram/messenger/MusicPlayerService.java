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
public class MusicPlayerService extends Service implements uv7 {
    public static final boolean s;
    public static w37 w;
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
        if (Build.VERSION.SDK_INT < 31 && v2i.b()) {
            return i & (-100663297);
        }
        return i;
    }

    public static float d(xa7 xa7Var, boolean z) {
        if (z) {
            if (xa7Var != null) {
                if (xa7.e5(xa7Var.k) || xa7Var.t4()) {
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
            int i = fna.O0;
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

    public final void a(defpackage.xa7 r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MusicPlayerService.a(xa7, boolean):void");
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
            if (tLObject instanceof qzc) {
                qzc qzcVar = (qzc) tLObject;
                TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
                if (z) {
                    fileLocation2 = userProfilePhoto.photo_big;
                } else {
                    fileLocation2 = userProfilePhoto.photo_small;
                }
                if (fileLocation2 != null) {
                    og4.I(b6f.w0);
                    File M = og4.M(fileLocation2, null, true, true);
                    if (M.exists()) {
                        float f = i2;
                        return xt5.H(M.getAbsolutePath(), null, f, f, false);
                    } else if (z) {
                        if (z2) {
                            this.n = og4.t(null, fileLocation2);
                            this.f.b0(yt5.l(b6f.w0, 0, qzcVar), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            } else {
                tub tubVar = (tub) tLObject;
                TLRPC.ChatPhoto chatPhoto = tubVar.photo;
                if (z) {
                    fileLocation = chatPhoto.photo_big;
                } else {
                    fileLocation = chatPhoto.photo_small;
                }
                if (fileLocation != null) {
                    og4.I(b6f.w0);
                    File M2 = og4.M(fileLocation, null, true, true);
                    if (M2.exists()) {
                        float f2 = i2;
                        return xt5.H(M2.getAbsolutePath(), null, f2, f2, false);
                    } else if (z) {
                        if (z2) {
                            this.n = og4.t(null, fileLocation);
                            this.f.b0(yt5.a(0, tubVar), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            tg4.g(th, true);
        }
        if (z) {
            return null;
        }
        aje.Q(this);
        if (tLObject instanceof qzc) {
            sd0Var = new sd0(0, (qzc) tLObject);
        } else {
            sd0Var = new sd0((tub) tLObject);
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
        if (i == yv7.i2) {
            xa7 xa7Var = MediaController.x().y0;
            if (xa7Var != null) {
                a(xa7Var, false);
            } else {
                stopSelf();
            }
        } else if (i == yv7.k2) {
            xa7 xa7Var2 = MediaController.x().y0;
            if (xa7Var2 != null) {
                long round = Math.round(((Float) objArr[1]).floatValue() * xa7Var2.j0) * 1000;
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
        } else if (i == yv7.T1) {
            String str3 = (String) objArr[0];
            xa7 xa7Var3 = MediaController.x().y0;
            if (xa7Var3 != null && (str2 = this.n) != null && str2.equals(str3)) {
                a(xa7Var3, false);
            }
        } else if (i == yv7.a2) {
            String str4 = (String) objArr[0];
            xa7 xa7Var4 = MediaController.x().y0;
            if (xa7Var4 != null && (str = this.n) != null && str.equals(str4)) {
                a(xa7Var4, false);
            }
        }
    }

    public final Bitmap e(String str, boolean z, boolean z2) {
        float f;
        File w2 = xt5.w(str);
        if (w2.exists()) {
            String absolutePath = w2.getAbsolutePath();
            if (z) {
                f = 600.0f;
            } else {
                f = 100.0f;
            }
            return xt5.H(absolutePath, null, f, f, false);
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
            xa7 xa7Var = MediaController.x().y0;
            if (xa7Var != null && xa7Var.V3()) {
                if (fna.J0) {
                    i3 = 2131232588;
                } else {
                    i3 = 2131232589;
                }
                f fVar2 = this.c;
                String M0 = ki6.M0(2131744878, null);
                if (!TextUtils.isEmpty(M0)) {
                    fVar2.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.shuffle", M0, i3, null));
                    j2 = 2360118;
                } else {
                    ji6.l("You must specify a name to build a CustomAction");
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
            fVar3.c(d(xa7Var, z), i, j);
            fVar3.e = j2;
            if (xa7Var != null && xa7Var.V3()) {
                int i4 = fna.O0;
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
                String M02 = ki6.M0(2131745835, null);
                if (!TextUtils.isEmpty(M02)) {
                    fVar4.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.repeat", M02, i2, null));
                } else {
                    ji6.l("You must specify a name to build a CustomAction");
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
            yv7.f(i).a(this, yv7.k2);
            yv7.f(i).a(this, yv7.i2);
            yv7.f(i).a(this, yv7.T1);
            yv7.f(i).a(this, yv7.a2);
        }
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.f = imageReceiver;
        imageReceiver.k1 = new vl6(this, (byte) 21);
        if (w == null) {
            w = new w37(getApplicationContext(), "telegramAudioPlayer", (ComponentName) null, (PendingIntent) null);
        }
        this.c = new f();
        this.d = Bitmap.createBitmap(nm.M(102.0f), nm.M(102.0f), Bitmap.Config.ARGB_8888);
        Drawable drawable = getResources().getDrawable(2131232479);
        drawable.setBounds(0, 0, this.d.getWidth(), this.d.getHeight());
        drawable.draw(new Canvas(this.d));
        w.h0(new eq7(this, (byte) 0), null);
        w.f0(true);
        g();
        w37 w37Var = w;
        if (w37Var != null) {
            w37Var.o0(fna.J0 ? 1 : 0);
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
        w37 w37Var = w;
        if (w37Var != null) {
            w37Var.h0(null, null);
            w.k0(new PlaybackStateCompat(1, 0L, 0L, 0.0f, 0L, 0, null, SystemClock.elapsedRealtime(), new ArrayList(), -1L, null));
            w.j0(null);
            i = 0;
            w.f0(false);
        } else {
            i = 0;
        }
        for (int i2 = i; i2 < 4; i2++) {
            yv7.f(i2).n(this, yv7.k2);
            yv7.f(i2).n(this, yv7.i2);
            yv7.f(i2).n(this, yv7.T1);
            yv7.f(i2).n(this, yv7.a2);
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
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var == null) {
            nm.h3(new av6(this, (byte) 19));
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
                tg4.g(e2, true);
            }
        }
        a(xa7Var, false);
        return 1;
    }
}
