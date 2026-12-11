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
public class MusicPlayerService extends Service implements nu7 {
    public static final boolean s;
    public static x27 w;
    public RemoteControlClient a;
    public AudioManager b;
    public f c;
    public Bitmap d;
    public int e;
    public ImageReceiver f;
    public boolean h;
    public String n;
    public final rs r = new rs((byte) 2);

    static {
        boolean z;
        if (Build.VERSION.SDK_INT < 29 && !TextUtils.isEmpty(am.m1("ro.miui.ui.version.code"))) {
            z = true;
        } else {
            z = false;
        }
        s = z;
    }

    public static int b(int i) {
        if (Build.VERSION.SDK_INT < 31 && ncf.b()) {
            return i & (-100663297);
        }
        return i;
    }

    public static float d(ca7 ca7Var, boolean z) {
        if (z) {
            if (ca7Var != null) {
                if (ca7.R4(ca7Var.k) || ca7Var.h4()) {
                    return MediaController.y().q0;
                }
                return 1.0f;
            }
            return 1.0f;
        }
        return 0.0f;
    }

    public static void g() {
        if (w != null) {
            int i = uma.N0;
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            }
            w.t0(i2);
        }
    }

    public final void a(defpackage.ca7 r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MusicPlayerService.a(ca7, boolean):void");
    }

    public final Bitmap c(TLObject tLObject, boolean z, boolean z2) {
        int i;
        zc0 zc0Var;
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
                    gf4.H(djc.t0);
                    File L = gf4.L(fileLocation2, null, true, true);
                    if (L.exists()) {
                        float f = i2;
                        return us5.H(L.getAbsolutePath(), null, f, f, false);
                    } else if (z) {
                        if (z2) {
                            this.n = gf4.s(null, fileLocation2);
                            this.f.d0(vs5.l(djc.t0, 0, user), "", null, null, null, 0);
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
                    gf4.H(djc.t0);
                    File L2 = gf4.L(fileLocation, null, true, true);
                    if (L2.exists()) {
                        float f2 = i2;
                        return us5.H(L2.getAbsolutePath(), null, f2, f2, false);
                    } else if (z) {
                        if (z2) {
                            this.n = gf4.s(null, fileLocation);
                            this.f.d0(vs5.a(0, chat), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            lf4.g(th, true);
        }
        if (z) {
            return null;
        }
        jwb.S(this);
        if (tLObject instanceof TLRPC.User) {
            zc0Var = new zc0(0, (TLRPC.User) tLObject);
        } else {
            zc0Var = new zc0((TLRPC.Chat) tLObject);
        }
        zc0Var.r = 1;
        float f3 = i2;
        Bitmap createBitmap = Bitmap.createBitmap(am.M(f3), am.M(f3), Bitmap.Config.ARGB_8888);
        zc0Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        zc0Var.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        int i3;
        float f;
        if (i == ru7.i2) {
            ca7 ca7Var = MediaController.y().v0;
            if (ca7Var != null) {
                a(ca7Var, false);
            } else {
                stopSelf();
            }
        } else if (i == ru7.k2) {
            ca7 ca7Var2 = MediaController.y().v0;
            if (ca7Var2 != null) {
                long round = Math.round(((Float) objArr[1]).floatValue() * ca7Var2.j0) * 1000;
                f(round);
                RemoteControlClient remoteControlClient = this.a;
                if (remoteControlClient != null) {
                    if (MediaController.y().H()) {
                        i3 = 2;
                    } else {
                        i3 = 3;
                    }
                    if (MediaController.y().H()) {
                        f = 0.0f;
                    } else {
                        f = 1.0f;
                    }
                    remoteControlClient.setPlaybackState(i3, round, f);
                }
            }
        } else if (i == ru7.T1) {
            String str3 = (String) objArr[0];
            ca7 ca7Var3 = MediaController.y().v0;
            if (ca7Var3 != null && (str2 = this.n) != null && str2.equals(str3)) {
                a(ca7Var3, false);
            }
        } else if (i == ru7.a2) {
            String str4 = (String) objArr[0];
            ca7 ca7Var4 = MediaController.y().v0;
            if (ca7Var4 != null && (str = this.n) != null && str.equals(str4)) {
                a(ca7Var4, false);
            }
        }
    }

    public final Bitmap e(String str, boolean z, boolean z2) {
        float f;
        File w2 = us5.w(str);
        if (w2.exists()) {
            String absolutePath = w2.getAbsolutePath();
            if (z) {
                f = 600.0f;
            } else {
                f = 100.0f;
            }
            return us5.H(absolutePath, null, f, f, false);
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
        boolean H = MediaController.y().H();
        boolean z = !H;
        if (MediaController.y().B0) {
            f fVar = this.c;
            fVar.c(6, 0L, 1.0f);
            fVar.e = 0L;
        } else {
            ca7 ca7Var = MediaController.y().v0;
            if (ca7Var != null && ca7Var.J3()) {
                if (uma.I0) {
                    i3 = 2131232583;
                } else {
                    i3 = 2131232584;
                }
                f fVar2 = this.c;
                String M0 = jh6.M0(2131744972, null);
                if (!TextUtils.isEmpty(M0)) {
                    fVar2.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.shuffle", M0, i3, null));
                    j2 = 2360118;
                } else {
                    ih6.i("You must specify a name to build a CustomAction");
                    return;
                }
            } else {
                j2 = 2360070;
            }
            f fVar3 = this.c;
            if (!H) {
                i = 3;
            } else {
                i = 2;
            }
            fVar3.c(i, j, d(ca7Var, z));
            fVar3.e = j2;
            if (ca7Var != null && ca7Var.J3()) {
                int i4 = uma.N0;
                if (i4 != 1) {
                    if (i4 != 2) {
                        i2 = 2131232578;
                    } else {
                        i2 = 2131232582;
                    }
                } else {
                    i2 = 2131232581;
                }
                f fVar4 = this.c;
                String M02 = jh6.M0(2131745929, null);
                if (!TextUtils.isEmpty(M02)) {
                    fVar4.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.repeat", M02, i2, null));
                } else {
                    ih6.i("You must specify a name to build a CustomAction");
                    return;
                }
            }
        }
        w.r0(this.c.b());
    }

    @Override
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public final void onCreate() {
        this.b = (AudioManager) getSystemService("audio");
        for (int i = 0; i < 4; i++) {
            ru7.f(i).a(this, ru7.k2);
            ru7.f(i).a(this, ru7.i2);
            ru7.f(i).a(this, ru7.T1);
            ru7.f(i).a(this, ru7.a2);
        }
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.f = imageReceiver;
        imageReceiver.h1 = new cp6(this, (byte) 18);
        if (w == null) {
            w = new x27(getApplicationContext(), "telegramAudioPlayer", (ComponentName) null, (PendingIntent) null);
        }
        this.c = new f();
        this.d = Bitmap.createBitmap(am.M(102.0f), am.M(102.0f), Bitmap.Config.ARGB_8888);
        Drawable drawable = getResources().getDrawable(2131232474);
        drawable.setBounds(0, 0, this.d.getWidth(), this.d.getHeight());
        drawable.draw(new Canvas(this.d));
        w.n0(new ap7(this, (byte) 0), null);
        w.l0(true);
        g();
        x27 x27Var = w;
        if (x27Var != null) {
            x27Var.u0(uma.I0 ? 1 : 0);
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
        x27 x27Var = w;
        if (x27Var != null) {
            x27Var.n0(null, null);
            w.r0(new PlaybackStateCompat(1, 0L, 0L, 0.0f, 0L, 0, null, SystemClock.elapsedRealtime(), new ArrayList(), -1L, null));
            w.q0(null);
            i = 0;
            w.l0(false);
        } else {
            i = 0;
        }
        for (int i2 = i; i2 < 4; i2++) {
            ru7.f(i2).n(this, ru7.k2);
            ru7.f(i2).n(this, ru7.i2);
            ru7.f(i2).n(this, ru7.T1);
            ru7.f(i2).n(this, ru7.a2);
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null) {
            try {
                if ((getPackageName() + ".STOP_PLAYER").equals(intent.getAction())) {
                    MediaController.y().l(true, true, false, false);
                    return 2;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var == null) {
            am.f3(new qa7(this, (byte) 8));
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
                lf4.g(e2, true);
            }
        }
        a(ca7Var, false);
        return 1;
    }
}
