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
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.f;
import android.text.TextUtils;
import java.io.File;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class MusicPlayerService extends Service implements gr7 {
    public static final boolean s;
    public static u07 w;
    public RemoteControlClient a;
    public AudioManager b;
    public f c;
    public Bitmap d;
    public int e;
    public ImageReceiver f;
    public boolean h;
    public String n;
    public final sr r = new sr((byte) 2);

    static {
        boolean z;
        if (Build.VERSION.SDK_INT < 29 && !TextUtils.isEmpty(gl.k1("ro.miui.ui.version.code"))) {
            z = true;
        } else {
            z = false;
        }
        s = z;
    }

    public static int b(int i) {
        if (Build.VERSION.SDK_INT < 31 && z8f.b()) {
            return i & (-100663297);
        }
        return i;
    }

    public static float d(z77 z77Var, boolean z) {
        if (z) {
            if (z77Var != null) {
                if (z77.Q4(z77Var.k) || z77Var.g4()) {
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
            int i = sja.O0;
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            }
            w.v0(i2);
        }
    }

    public final void a(defpackage.z77 r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MusicPlayerService.a(z77, boolean):void");
    }

    public final Bitmap c(TLObject tLObject, boolean z, boolean z2) {
        int i;
        bc0 bc0Var;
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
                    ud4.H(yfc.t0);
                    File L = ud4.L(fileLocation2, null, true, true);
                    if (L.exists()) {
                        float f = i2;
                        return hq5.G(L.getAbsolutePath(), null, f, f, false);
                    } else if (z) {
                        if (z2) {
                            this.n = ud4.s(null, fileLocation2);
                            this.f.d0(iq5.l(yfc.t0, 0, user), "", null, null, null, 0);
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
                    ud4.H(yfc.t0);
                    File L2 = ud4.L(fileLocation, null, true, true);
                    if (L2.exists()) {
                        float f2 = i2;
                        return hq5.G(L2.getAbsolutePath(), null, f2, f2, false);
                    } else if (z) {
                        if (z2) {
                            this.n = ud4.s(null, fileLocation);
                            this.f.d0(iq5.a(0, chat), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            zd4.g(th, true);
        }
        if (z) {
            return null;
        }
        zsb.S(this);
        if (tLObject instanceof TLRPC.User) {
            bc0Var = new bc0(0, (TLRPC.User) tLObject);
        } else {
            bc0Var = new bc0((TLRPC.Chat) tLObject);
        }
        bc0Var.r = 1;
        float f3 = i2;
        Bitmap createBitmap = Bitmap.createBitmap(gl.M(f3), gl.M(f3), Bitmap.Config.ARGB_8888);
        bc0Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        bc0Var.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        int i3;
        float f;
        if (i == kr7.g2) {
            z77 z77Var = MediaController.z().v0;
            if (z77Var != null) {
                a(z77Var, false);
            } else {
                stopSelf();
            }
        } else if (i == kr7.i2) {
            z77 z77Var2 = MediaController.z().v0;
            if (z77Var2 != null) {
                long round = Math.round(((Float) objArr[1]).floatValue() * z77Var2.j0) * 1000;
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
        } else if (i == kr7.R1) {
            String str3 = (String) objArr[0];
            z77 z77Var3 = MediaController.z().v0;
            if (z77Var3 != null && (str2 = this.n) != null && str2.equals(str3)) {
                a(z77Var3, false);
            }
        } else if (i == kr7.Y1) {
            String str4 = (String) objArr[0];
            z77 z77Var4 = MediaController.z().v0;
            if (z77Var4 != null && (str = this.n) != null && str.equals(str4)) {
                a(z77Var4, false);
            }
        }
    }

    public final Bitmap e(String str, boolean z, boolean z2) {
        float f;
        File w2 = hq5.w(str);
        if (w2.exists()) {
            String absolutePath = w2.getAbsolutePath();
            if (z) {
                f = 600.0f;
            } else {
                f = 100.0f;
            }
            return hq5.G(absolutePath, null, f, f, false);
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
            z77 z77Var = MediaController.z().v0;
            if (z77Var != null && z77Var.I3()) {
                if (sja.J0) {
                    i3 = 2131232576;
                } else {
                    i3 = 2131232577;
                }
                f fVar2 = this.c;
                String M0 = ue6.M0(2131745042, null);
                if (!TextUtils.isEmpty(M0)) {
                    fVar2.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.shuffle", M0, i3, null));
                    j2 = 2360118;
                } else {
                    te6.j("You must specify a name to build a CustomAction");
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
            fVar3.c(i, j, d(z77Var, z));
            fVar3.e = j2;
            if (z77Var != null && z77Var.I3()) {
                int i4 = sja.O0;
                if (i4 != 1) {
                    if (i4 != 2) {
                        i2 = 2131232571;
                    } else {
                        i2 = 2131232575;
                    }
                } else {
                    i2 = 2131232574;
                }
                f fVar4 = this.c;
                String M02 = ue6.M0(2131745992, null);
                if (!TextUtils.isEmpty(M02)) {
                    fVar4.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.repeat", M02, i2, null));
                } else {
                    te6.j("You must specify a name to build a CustomAction");
                    return;
                }
            }
        }
        w.t0(this.c.b());
    }

    @Override
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public final void onCreate() {
        this.b = (AudioManager) getSystemService("audio");
        for (int i = 0; i < 4; i++) {
            kr7.f(i).a(this, kr7.i2);
            kr7.f(i).a(this, kr7.g2);
            kr7.f(i).a(this, kr7.R1);
            kr7.f(i).a(this, kr7.Y1);
        }
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.f = imageReceiver;
        imageReceiver.h1 = new gp6(this, (byte) 17);
        if (w == null) {
            w = new u07(getApplicationContext(), "telegramAudioPlayer", (ComponentName) null, (PendingIntent) null);
        }
        this.c = new f();
        this.d = Bitmap.createBitmap(gl.M(102.0f), gl.M(102.0f), Bitmap.Config.ARGB_8888);
        Drawable drawable = getResources().getDrawable(2131232467);
        drawable.setBounds(0, 0, this.d.getWidth(), this.d.getHeight());
        drawable.draw(new Canvas(this.d));
        w.p0(new ym7(this, (byte) 0), null);
        w.m0(true);
        g();
        u07 u07Var = w;
        if (u07Var != null) {
            u07Var.w0(sja.J0 ? 1 : 0);
        }
        registerReceiver(this.r, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
        super.onCreate();
    }

    @Override
    public final void onDestroy() {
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
        u07 u07Var = w;
        if (u07Var != null) {
            u07Var.p0(null, null);
            w.m0(false);
        }
        for (int i = 0; i < 4; i++) {
            kr7.f(i).n(this, kr7.i2);
            kr7.f(i).n(this, kr7.g2);
            kr7.f(i).n(this, kr7.R1);
            kr7.f(i).n(this, kr7.Y1);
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
        z77 z77Var = MediaController.z().v0;
        if (z77Var == null) {
            gl.d3(new ja7(this, (byte) 6));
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
                zd4.g(e2, true);
            }
        }
        a(z77Var, false);
        return 1;
    }
}
