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
public class MusicPlayerService extends Service implements as7 {
    public static final boolean s;
    public static o17 w;
    public RemoteControlClient a;
    public AudioManager b;
    public f c;
    public Bitmap d;
    public int e;
    public ImageReceiver f;
    public boolean h;
    public String n;
    public final fs r = new fs((byte) 2);

    static {
        boolean z;
        if (Build.VERSION.SDK_INT < 29 && !TextUtils.isEmpty(ol.k1("ro.miui.ui.version.code"))) {
            z = true;
        } else {
            z = false;
        }
        s = z;
    }

    public static int b(int i) {
        if (Build.VERSION.SDK_INT < 31 && daf.b()) {
            return i & (-100663297);
        }
        return i;
    }

    public static float d(t87 t87Var, boolean z) {
        if (z) {
            if (t87Var != null) {
                if (t87.Q4(t87Var.k) || t87Var.g4()) {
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
            int i = mka.N0;
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            }
            w.w0(i2);
        }
    }

    public final void a(defpackage.t87 r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MusicPlayerService.a(t87, boolean):void");
    }

    public final Bitmap c(TLObject tLObject, boolean z, boolean z2) {
        int i;
        oc0 oc0Var;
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
                    qe4.H(ygc.t0);
                    File L = qe4.L(fileLocation2, null, true, true);
                    if (L.exists()) {
                        float f = i2;
                        return cr5.H(L.getAbsolutePath(), null, f, f, false);
                    } else if (z) {
                        if (z2) {
                            this.n = qe4.s(null, fileLocation2);
                            this.f.d0(dr5.l(ygc.t0, 0, user), "", null, null, null, 0);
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
                    qe4.H(ygc.t0);
                    File L2 = qe4.L(fileLocation, null, true, true);
                    if (L2.exists()) {
                        float f2 = i2;
                        return cr5.H(L2.getAbsolutePath(), null, f2, f2, false);
                    } else if (z) {
                        if (z2) {
                            this.n = qe4.s(null, fileLocation);
                            this.f.d0(dr5.a(0, chat), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            ve4.g(th, true);
        }
        if (z) {
            return null;
        }
        xtb.S(this);
        if (tLObject instanceof TLRPC.User) {
            oc0Var = new oc0(0, (TLRPC.User) tLObject);
        } else {
            oc0Var = new oc0((TLRPC.Chat) tLObject);
        }
        oc0Var.r = 1;
        float f3 = i2;
        Bitmap createBitmap = Bitmap.createBitmap(ol.M(f3), ol.M(f3), Bitmap.Config.ARGB_8888);
        oc0Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        oc0Var.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        int i3;
        float f;
        if (i == es7.g2) {
            t87 t87Var = MediaController.y().v0;
            if (t87Var != null) {
                a(t87Var, false);
            } else {
                stopSelf();
            }
        } else if (i == es7.i2) {
            t87 t87Var2 = MediaController.y().v0;
            if (t87Var2 != null) {
                long round = Math.round(((Float) objArr[1]).floatValue() * t87Var2.j0) * 1000;
                f(round);
                RemoteControlClient remoteControlClient = this.a;
                if (remoteControlClient != null) {
                    if (MediaController.y().F()) {
                        i3 = 2;
                    } else {
                        i3 = 3;
                    }
                    if (MediaController.y().F()) {
                        f = 0.0f;
                    } else {
                        f = 1.0f;
                    }
                    remoteControlClient.setPlaybackState(i3, round, f);
                }
            }
        } else if (i == es7.R1) {
            String str3 = (String) objArr[0];
            t87 t87Var3 = MediaController.y().v0;
            if (t87Var3 != null && (str2 = this.n) != null && str2.equals(str3)) {
                a(t87Var3, false);
            }
        } else if (i == es7.Y1) {
            String str4 = (String) objArr[0];
            t87 t87Var4 = MediaController.y().v0;
            if (t87Var4 != null && (str = this.n) != null && str.equals(str4)) {
                a(t87Var4, false);
            }
        }
    }

    public final Bitmap e(String str, boolean z, boolean z2) {
        float f;
        File w2 = cr5.w(str);
        if (w2.exists()) {
            String absolutePath = w2.getAbsolutePath();
            if (z) {
                f = 600.0f;
            } else {
                f = 100.0f;
            }
            return cr5.H(absolutePath, null, f, f, false);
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
        boolean F = MediaController.y().F();
        boolean z = !F;
        if (MediaController.y().B0) {
            f fVar = this.c;
            fVar.c(6, 0L, 1.0f);
            fVar.e = 0L;
        } else {
            t87 t87Var = MediaController.y().v0;
            if (t87Var != null && t87Var.I3()) {
                if (mka.I0) {
                    i3 = 2131232577;
                } else {
                    i3 = 2131232578;
                }
                f fVar2 = this.c;
                String M0 = pf6.M0(2131745037, null);
                if (!TextUtils.isEmpty(M0)) {
                    fVar2.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.shuffle", M0, i3, null));
                    j2 = 2360118;
                } else {
                    of6.i("You must specify a name to build a CustomAction");
                    return;
                }
            } else {
                j2 = 2360070;
            }
            f fVar3 = this.c;
            if (!F) {
                i = 3;
            } else {
                i = 2;
            }
            fVar3.c(i, j, d(t87Var, z));
            fVar3.e = j2;
            if (t87Var != null && t87Var.I3()) {
                int i4 = mka.N0;
                if (i4 != 1) {
                    if (i4 != 2) {
                        i2 = 2131232572;
                    } else {
                        i2 = 2131232576;
                    }
                } else {
                    i2 = 2131232575;
                }
                f fVar4 = this.c;
                String M02 = pf6.M0(2131745987, null);
                if (!TextUtils.isEmpty(M02)) {
                    fVar4.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.repeat", M02, i2, null));
                } else {
                    of6.i("You must specify a name to build a CustomAction");
                    return;
                }
            }
        }
        w.u0(this.c.b());
    }

    @Override
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public final void onCreate() {
        this.b = (AudioManager) getSystemService("audio");
        for (int i = 0; i < 4; i++) {
            es7.f(i).a(this, es7.i2);
            es7.f(i).a(this, es7.g2);
            es7.f(i).a(this, es7.R1);
            es7.f(i).a(this, es7.Y1);
        }
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.f = imageReceiver;
        imageReceiver.h1 = new aq6(this, (byte) 17);
        if (w == null) {
            w = new o17(getApplicationContext(), "telegramAudioPlayer", (ComponentName) null, (PendingIntent) null);
        }
        this.c = new f();
        this.d = Bitmap.createBitmap(ol.M(102.0f), ol.M(102.0f), Bitmap.Config.ARGB_8888);
        Drawable drawable = getResources().getDrawable(2131232468);
        drawable.setBounds(0, 0, this.d.getWidth(), this.d.getHeight());
        drawable.draw(new Canvas(this.d));
        w.q0(new pn7(this, (byte) 0), null);
        w.n0(true);
        g();
        o17 o17Var = w;
        if (o17Var != null) {
            o17Var.x0(mka.I0 ? 1 : 0);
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
        o17 o17Var = w;
        if (o17Var != null) {
            o17Var.q0(null, null);
            w.n0(false);
        }
        for (int i = 0; i < 4; i++) {
            es7.f(i).n(this, es7.i2);
            es7.f(i).n(this, es7.g2);
            es7.f(i).n(this, es7.R1);
            es7.f(i).n(this, es7.Y1);
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null) {
            try {
                if ((getPackageName() + ".STOP_PLAYER").equals(intent.getAction())) {
                    MediaController.y().m(true, true, false, false);
                    return 2;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        t87 t87Var = MediaController.y().v0;
        if (t87Var == null) {
            ol.d3(new of7(this, (byte) 5));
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
                ve4.g(e2, true);
            }
        }
        a(t87Var, false);
        return 1;
    }
}
