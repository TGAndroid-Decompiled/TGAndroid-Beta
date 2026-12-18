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
public class MusicPlayerService extends Service implements r18 {
    public static final boolean s;
    public static p97 w;
    public RemoteControlClient a;
    public AudioManager b;
    public f c;
    public Bitmap d;
    public int e;
    public ImageReceiver f;
    public boolean h;
    public String n;
    public final ts r = new ts((byte) 2);

    static {
        boolean z;
        if (Build.VERSION.SDK_INT < 29 && !TextUtils.isEmpty(cm.m1("ro.miui.ui.version.code"))) {
            z = true;
        } else {
            z = false;
        }
        s = z;
    }

    public static int b(int i) {
        if (Build.VERSION.SDK_INT < 31 && rpf.b()) {
            return i & (-100663297);
        }
        return i;
    }

    public static float d(ug7 ug7Var, boolean z) {
        if (z) {
            if (ug7Var != null) {
                if (ug7.W4(ug7Var.k) || ug7Var.l4()) {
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
            int i = hwa.O0;
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            }
            w.y0(i2);
        }
    }

    public final void a(defpackage.ug7 r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MusicPlayerService.a(ug7, boolean):void");
    }

    public final Bitmap c(TLObject tLObject, boolean z, boolean z2) {
        int i;
        ld0 ld0Var;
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
                    kj4.H(ztc.w0);
                    File L = kj4.L(fileLocation2, null, true, true);
                    if (L.exists()) {
                        float f = i2;
                        return py5.H(L.getAbsolutePath(), null, f, f, false);
                    } else if (z) {
                        if (z2) {
                            this.n = kj4.s(null, fileLocation2);
                            this.f.c0(qy5.l(ztc.w0, 0, user), "", null, null, null, 0);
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
                    kj4.H(ztc.w0);
                    File L2 = kj4.L(fileLocation, null, true, true);
                    if (L2.exists()) {
                        float f2 = i2;
                        return py5.H(L2.getAbsolutePath(), null, f2, f2, false);
                    } else if (z) {
                        if (z2) {
                            this.n = kj4.s(null, fileLocation);
                            this.f.c0(qy5.a(0, chat), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            pj4.g(th, true);
        }
        if (z) {
            return null;
        }
        j6c.P(this);
        if (tLObject instanceof TLRPC.User) {
            ld0Var = new ld0(0, (TLRPC.User) tLObject);
        } else {
            ld0Var = new ld0((TLRPC.Chat) tLObject);
        }
        ld0Var.r = 1;
        float f3 = i2;
        Bitmap createBitmap = Bitmap.createBitmap(cm.M(f3), cm.M(f3), Bitmap.Config.ARGB_8888);
        ld0Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ld0Var.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        int i3;
        float f;
        if (i == v18.i2) {
            ug7 ug7Var = MediaController.x().y0;
            if (ug7Var != null) {
                a(ug7Var, false);
            } else {
                stopSelf();
            }
        } else if (i == v18.k2) {
            ug7 ug7Var2 = MediaController.x().y0;
            if (ug7Var2 != null) {
                long round = Math.round(((Float) objArr[1]).floatValue() * ug7Var2.j0) * 1000;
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
        } else if (i == v18.T1) {
            String str3 = (String) objArr[0];
            ug7 ug7Var3 = MediaController.x().y0;
            if (ug7Var3 != null && (str2 = this.n) != null && str2.equals(str3)) {
                a(ug7Var3, false);
            }
        } else if (i == v18.a2) {
            String str4 = (String) objArr[0];
            ug7 ug7Var4 = MediaController.x().y0;
            if (ug7Var4 != null && (str = this.n) != null && str.equals(str4)) {
                a(ug7Var4, false);
            }
        }
    }

    public final Bitmap e(String str, boolean z, boolean z2) {
        float f;
        File w2 = py5.w(str);
        if (w2.exists()) {
            String absolutePath = w2.getAbsolutePath();
            if (z) {
                f = 600.0f;
            } else {
                f = 100.0f;
            }
            return py5.H(absolutePath, null, f, f, false);
        } else if (z2) {
            this.n = w2.getAbsolutePath();
            if (!z) {
                this.f.d0(str, "48_48", null, null, 0L);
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
            ug7 ug7Var = MediaController.x().y0;
            if (ug7Var != null && ug7Var.N3()) {
                if (hwa.J0) {
                    i3 = 2131232587;
                } else {
                    i3 = 2131232588;
                }
                f fVar2 = this.c;
                String M0 = on6.M0(2131744920, null);
                if (!TextUtils.isEmpty(M0)) {
                    fVar2.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.shuffle", M0, i3, null));
                    j2 = 2360118;
                } else {
                    nn6.k("You must specify a name to build a CustomAction");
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
            fVar3.c(d(ug7Var, z), i, j);
            fVar3.e = j2;
            if (ug7Var != null && ug7Var.N3()) {
                int i4 = hwa.O0;
                if (i4 != 1) {
                    if (i4 != 2) {
                        i2 = 2131232582;
                    } else {
                        i2 = 2131232586;
                    }
                } else {
                    i2 = 2131232585;
                }
                f fVar4 = this.c;
                String M02 = on6.M0(2131745877, null);
                if (!TextUtils.isEmpty(M02)) {
                    fVar4.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.repeat", M02, i2, null));
                } else {
                    nn6.k("You must specify a name to build a CustomAction");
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
            v18.f(i).a(this, v18.k2);
            v18.f(i).a(this, v18.i2);
            v18.f(i).a(this, v18.T1);
            v18.f(i).a(this, v18.a2);
        }
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.f = imageReceiver;
        imageReceiver.k1 = new vw6(this, (byte) 18);
        if (w == null) {
            w = new p97(getApplicationContext(), "telegramAudioPlayer", (ComponentName) null, (PendingIntent) null);
        }
        this.c = new f();
        this.d = Bitmap.createBitmap(cm.M(102.0f), cm.M(102.0f), Bitmap.Config.ARGB_8888);
        Drawable drawable = getResources().getDrawable(2131232478);
        drawable.setBounds(0, 0, this.d.getWidth(), this.d.getHeight());
        drawable.draw(new Canvas(this.d));
        w.q0(new bw7(this, (byte) 0), null);
        w.o0(true);
        g();
        p97 p97Var = w;
        if (p97Var != null) {
            p97Var.z0(hwa.J0 ? 1 : 0);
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
        p97 p97Var = w;
        if (p97Var != null) {
            p97Var.q0(null, null);
            w.u0(new PlaybackStateCompat(1, 0L, 0L, 0.0f, 0L, 0, null, SystemClock.elapsedRealtime(), new ArrayList(), -1L, null));
            w.t0(null);
            i = 0;
            w.o0(false);
        } else {
            i = 0;
        }
        for (int i2 = i; i2 < 4; i2++) {
            v18.f(i2).n(this, v18.k2);
            v18.f(i2).n(this, v18.i2);
            v18.f(i2).n(this, v18.T1);
            v18.f(i2).n(this, v18.a2);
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
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var == null) {
            cm.f3(new vf7(this, (byte) 11));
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
                pj4.g(e2, true);
            }
        }
        a(ug7Var, false);
        return 1;
    }
}
