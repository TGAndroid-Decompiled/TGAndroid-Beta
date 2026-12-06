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
public class MusicPlayerService extends Service implements ut7 {
    public static final boolean s;
    public static f27 w;
    public RemoteControlClient a;
    public AudioManager b;
    public f c;
    public Bitmap d;
    public int e;
    public ImageReceiver f;
    public boolean h;
    public String n;
    public final ls r = new ls((byte) 2);

    static {
        boolean z;
        if (Build.VERSION.SDK_INT < 29 && !TextUtils.isEmpty(ul.l1("ro.miui.ui.version.code"))) {
            z = true;
        } else {
            z = false;
        }
        s = z;
    }

    public static int b(int i) {
        if (Build.VERSION.SDK_INT < 31 && bcf.b()) {
            return i & (-100663297);
        }
        return i;
    }

    public static float d(k97 k97Var, boolean z) {
        if (z) {
            if (k97Var != null) {
                if (k97.R4(k97Var.k) || k97Var.h4()) {
                    return MediaController.z().q0;
                }
                return 1.0f;
            }
            return 1.0f;
        }
        return 0.0f;
    }

    public static void g() {
        if (w != null) {
            int i = fma.N0;
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            }
            w.u0(i2);
        }
    }

    public final void a(defpackage.k97 r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MusicPlayerService.a(k97, boolean):void");
    }

    public final Bitmap c(TLObject tLObject, boolean z, boolean z2) {
        int i;
        uc0 uc0Var;
        TLRPC.FileLocation fileLocation;
        TLRPC.FileLocation fileLocation2;
        if (z) {
            i = 600;
        } else {
            i = 100;
        }
        int i2 = i;
        try {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                if (z) {
                    fileLocation2 = userProfilePhoto.photo_big;
                } else {
                    fileLocation2 = userProfilePhoto.photo_small;
                }
                if (fileLocation2 != null) {
                    df4.H(uic.t0);
                    File L = df4.L(fileLocation2, null, true, true);
                    if (L.exists()) {
                        float f = i2;
                        return rr5.H(L.getAbsolutePath(), null, f, f, false);
                    } else if (z) {
                        if (z2) {
                            this.n = df4.s(null, fileLocation2);
                            this.f.d0(sr5.l(uic.t0, 0, user), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            } else {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                TLRPC.ChatPhoto chatPhoto = chat.photo;
                if (z) {
                    fileLocation = chatPhoto.photo_big;
                } else {
                    fileLocation = chatPhoto.photo_small;
                }
                if (fileLocation != null) {
                    df4.H(uic.t0);
                    File L2 = df4.L(fileLocation, null, true, true);
                    if (L2.exists()) {
                        float f2 = i2;
                        return rr5.H(L2.getAbsolutePath(), null, f2, f2, false);
                    } else if (z) {
                        if (z2) {
                            this.n = df4.s(null, fileLocation);
                            this.f.d0(sr5.a(0, chat), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            if4.g(th, true);
        }
        if (z) {
            return null;
        }
        svb.S(this);
        if (tLObject instanceof TLRPC.User) {
            uc0Var = new uc0(0, (TLRPC.User) tLObject);
        } else {
            uc0Var = new uc0((TLRPC.Chat) tLObject);
        }
        uc0Var.r = 1;
        float f3 = i2;
        Bitmap createBitmap = Bitmap.createBitmap(ul.M(f3), ul.M(f3), Bitmap.Config.ARGB_8888);
        uc0Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        uc0Var.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        int i3;
        float f;
        if (i == yt7.i2) {
            k97 k97Var = MediaController.z().v0;
            if (k97Var != null) {
                a(k97Var, false);
            } else {
                stopSelf();
            }
        } else if (i == yt7.k2) {
            k97 k97Var2 = MediaController.z().v0;
            if (k97Var2 != null) {
                long round = Math.round(((Float) objArr[1]).floatValue() * k97Var2.j0) * 1000;
                f(round);
                RemoteControlClient remoteControlClient = this.a;
                if (remoteControlClient != null) {
                    if (MediaController.z().G()) {
                        i3 = 2;
                    } else {
                        i3 = 3;
                    }
                    if (MediaController.z().G()) {
                        f = 0.0f;
                    } else {
                        f = 1.0f;
                    }
                    remoteControlClient.setPlaybackState(i3, round, f);
                }
            }
        } else if (i == yt7.T1) {
            String str3 = (String) objArr[0];
            k97 k97Var3 = MediaController.z().v0;
            if (k97Var3 != null && (str2 = this.n) != null && str2.equals(str3)) {
                a(k97Var3, false);
            }
        } else if (i == yt7.a2) {
            String str4 = (String) objArr[0];
            k97 k97Var4 = MediaController.z().v0;
            if (k97Var4 != null && (str = this.n) != null && str.equals(str4)) {
                a(k97Var4, false);
            }
        }
    }

    public final Bitmap e(String str, boolean z, boolean z2) {
        float f;
        File w2 = rr5.w(str);
        if (w2.exists()) {
            String absolutePath = w2.getAbsolutePath();
            if (z) {
                f = 600.0f;
            } else {
                f = 100.0f;
            }
            return rr5.H(absolutePath, null, f, f, false);
        } else if (z2) {
            this.n = w2.getAbsolutePath();
            if (!z) {
                this.f.e0(str, "48_48", null, null, 0L);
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
        boolean G = MediaController.z().G();
        boolean z = !G;
        if (MediaController.z().B0) {
            f fVar = this.c;
            fVar.c(6, 0L, 1.0f);
            fVar.e = 0L;
        } else {
            k97 k97Var = MediaController.z().v0;
            if (k97Var != null && k97Var.J3()) {
                if (fma.I0) {
                    i3 = 2131232581;
                } else {
                    i3 = 2131232582;
                }
                f fVar2 = this.c;
                String M0 = fg6.M0(2131744995, null);
                if (!TextUtils.isEmpty(M0)) {
                    fVar2.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.shuffle", M0, i3, null));
                    j2 = 2360118;
                } else {
                    eg6.i("You must specify a name to build a CustomAction");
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
            fVar3.c(i, j, d(k97Var, z));
            fVar3.e = j2;
            if (k97Var != null && k97Var.J3()) {
                int i4 = fma.N0;
                if (i4 != 1) {
                    if (i4 != 2) {
                        i2 = 2131232576;
                    } else {
                        i2 = 2131232580;
                    }
                } else {
                    i2 = 2131232579;
                }
                f fVar4 = this.c;
                String M02 = fg6.M0(2131745946, null);
                if (!TextUtils.isEmpty(M02)) {
                    fVar4.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.repeat", M02, i2, null));
                } else {
                    eg6.i("You must specify a name to build a CustomAction");
                    return;
                }
            }
        }
        w.s0(this.c.b());
    }

    @Override
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public final void onCreate() {
        this.b = (AudioManager) getSystemService("audio");
        for (int i = 0; i < 4; i++) {
            yt7.f(i).a(this, yt7.k2);
            yt7.f(i).a(this, yt7.i2);
            yt7.f(i).a(this, yt7.T1);
            yt7.f(i).a(this, yt7.a2);
        }
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.f = imageReceiver;
        imageReceiver.h1 = new sq6(this, (byte) 17);
        if (w == null) {
            w = new f27(getApplicationContext(), "telegramAudioPlayer", (ComponentName) null, (PendingIntent) null);
        }
        this.c = new f();
        this.d = Bitmap.createBitmap(ul.M(102.0f), ul.M(102.0f), Bitmap.Config.ARGB_8888);
        Drawable drawable = getResources().getDrawable(2131232472);
        drawable.setBounds(0, 0, this.d.getWidth(), this.d.getHeight());
        drawable.draw(new Canvas(this.d));
        w.p0(new go7(this, (byte) 0), null);
        w.m0(true);
        g();
        f27 f27Var = w;
        if (f27Var != null) {
            f27Var.v0(fma.I0 ? 1 : 0);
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
        f27 f27Var = w;
        if (f27Var != null) {
            f27Var.p0(null, null);
            w.s0(new PlaybackStateCompat(1, 0L, 0L, 0.0f, 0L, 0, null, SystemClock.elapsedRealtime(), new ArrayList(), -1L, null));
            w.r0(null);
            i = 0;
            w.m0(false);
        } else {
            i = 0;
        }
        for (int i2 = i; i2 < 4; i2++) {
            yt7.f(i2).n(this, yt7.k2);
            yt7.f(i2).n(this, yt7.i2);
            yt7.f(i2).n(this, yt7.T1);
            yt7.f(i2).n(this, yt7.a2);
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null) {
            try {
                if ((getPackageName() + ".STOP_PLAYER").equals(intent.getAction())) {
                    MediaController.z().m(true, true, false, false);
                    return 2;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        k97 k97Var = MediaController.z().v0;
        if (k97Var == null) {
            ul.e3(new ub7(this, (byte) 6));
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
                if4.g(e2, true);
            }
        }
        a(k97Var, false);
        return 1;
    }
}
