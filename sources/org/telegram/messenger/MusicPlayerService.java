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
public class MusicPlayerService extends Service implements tw7 {
    public static final boolean s;
    public static b57 w;
    public RemoteControlClient a;
    public AudioManager b;
    public f c;
    public Bitmap d;
    public int e;
    public ImageReceiver f;
    public boolean h;
    public String n;
    public final ss r = new ss((byte) 2);

    static {
        boolean z;
        if (Build.VERSION.SDK_INT < 29 && !TextUtils.isEmpty(bm.n1("ro.miui.ui.version.code"))) {
            z = true;
        } else {
            z = false;
        }
        s = z;
    }

    public static int b(int i) {
        if (Build.VERSION.SDK_INT < 31 && bif.b()) {
            return i & (-100663297);
        }
        return i;
    }

    public static float d(fc7 fc7Var, boolean z) {
        if (z) {
            if (fc7Var != null) {
                if (fc7.b5(fc7Var.k) || fc7Var.q4()) {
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
            int i = hqa.P0;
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

    public final void a(defpackage.fc7 r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MusicPlayerService.a(fc7, boolean):void");
    }

    public final Bitmap c(TLObject tLObject, boolean z, boolean z2) {
        int i;
        ad0 ad0Var;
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
                    uf4.I(znc.t0);
                    File M = uf4.M(fileLocation2, null, true, true);
                    if (M.exists()) {
                        float f = i2;
                        return fu5.H(M.getAbsolutePath(), null, f, f, false);
                    } else if (z) {
                        if (z2) {
                            this.n = uf4.t(null, fileLocation2);
                            this.f.b0(gu5.l(znc.t0, 0, user), "", null, null, null, 0);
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
                    uf4.I(znc.t0);
                    File M2 = uf4.M(fileLocation, null, true, true);
                    if (M2.exists()) {
                        float f2 = i2;
                        return fu5.H(M2.getAbsolutePath(), null, f2, f2, false);
                    } else if (z) {
                        if (z2) {
                            this.n = uf4.t(null, fileLocation);
                            this.f.b0(gu5.a(0, chat), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            zf4.g(th, true);
        }
        if (z) {
            return null;
        }
        p0c.Q(this);
        if (tLObject instanceof TLRPC.User) {
            ad0Var = new ad0(0, (TLRPC.User) tLObject);
        } else {
            ad0Var = new ad0((TLRPC.Chat) tLObject);
        }
        ad0Var.r = 1;
        float f3 = i2;
        Bitmap createBitmap = Bitmap.createBitmap(bm.M(f3), bm.M(f3), Bitmap.Config.ARGB_8888);
        ad0Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ad0Var.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        int i3;
        float f;
        if (i == xw7.i2) {
            fc7 fc7Var = MediaController.y().v0;
            if (fc7Var != null) {
                a(fc7Var, false);
            } else {
                stopSelf();
            }
        } else if (i == xw7.k2) {
            fc7 fc7Var2 = MediaController.y().v0;
            if (fc7Var2 != null) {
                long round = Math.round(((Float) objArr[1]).floatValue() * fc7Var2.j0) * 1000;
                f(round);
                RemoteControlClient remoteControlClient = this.a;
                if (remoteControlClient != null) {
                    if (MediaController.y().G()) {
                        i3 = 2;
                    } else {
                        i3 = 3;
                    }
                    if (MediaController.y().G()) {
                        f = 0.0f;
                    } else {
                        f = 1.0f;
                    }
                    remoteControlClient.setPlaybackState(i3, round, f);
                }
            }
        } else if (i == xw7.T1) {
            String str3 = (String) objArr[0];
            fc7 fc7Var3 = MediaController.y().v0;
            if (fc7Var3 != null && (str2 = this.n) != null && str2.equals(str3)) {
                a(fc7Var3, false);
            }
        } else if (i == xw7.a2) {
            String str4 = (String) objArr[0];
            fc7 fc7Var4 = MediaController.y().v0;
            if (fc7Var4 != null && (str = this.n) != null && str.equals(str4)) {
                a(fc7Var4, false);
            }
        }
    }

    public final Bitmap e(String str, boolean z, boolean z2) {
        float f;
        File w2 = fu5.w(str);
        if (w2.exists()) {
            String absolutePath = w2.getAbsolutePath();
            if (z) {
                f = 600.0f;
            } else {
                f = 100.0f;
            }
            return fu5.H(absolutePath, null, f, f, false);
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
        boolean G = MediaController.y().G();
        boolean z = !G;
        if (MediaController.y().B0) {
            f fVar = this.c;
            fVar.c(6, 0L, 1.0f);
            fVar.e = 0L;
        } else {
            fc7 fc7Var = MediaController.y().v0;
            if (fc7Var != null && fc7Var.S3()) {
                if (hqa.K0) {
                    i3 = 2131232587;
                } else {
                    i3 = 2131232588;
                }
                f fVar2 = this.c;
                String M0 = wi6.M0(2131744906, null);
                if (!TextUtils.isEmpty(M0)) {
                    fVar2.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.shuffle", M0, i3, null));
                    j2 = 2360118;
                } else {
                    vi6.i("You must specify a name to build a CustomAction");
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
            fVar3.c(i, j, d(fc7Var, z));
            fVar3.e = j2;
            if (fc7Var != null && fc7Var.S3()) {
                int i4 = hqa.P0;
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
                String M02 = wi6.M0(2131745863, null);
                if (!TextUtils.isEmpty(M02)) {
                    fVar4.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.repeat", M02, i2, null));
                } else {
                    vi6.i("You must specify a name to build a CustomAction");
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
            xw7.f(i).a(this, xw7.k2);
            xw7.f(i).a(this, xw7.i2);
            xw7.f(i).a(this, xw7.T1);
            xw7.f(i).a(this, xw7.a2);
        }
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.f = imageReceiver;
        imageReceiver.h1 = new rq6(this, (byte) 19);
        if (w == null) {
            w = new b57(getApplicationContext(), "telegramAudioPlayer", (ComponentName) null, (PendingIntent) null);
        }
        this.c = new f();
        this.d = Bitmap.createBitmap(bm.M(102.0f), bm.M(102.0f), Bitmap.Config.ARGB_8888);
        Drawable drawable = getResources().getDrawable(2131232478);
        drawable.setBounds(0, 0, this.d.getWidth(), this.d.getHeight());
        drawable.draw(new Canvas(this.d));
        w.p0(new er7(this, (byte) 0), null);
        w.n0(true);
        g();
        b57 b57Var = w;
        if (b57Var != null) {
            b57Var.w0(hqa.K0 ? 1 : 0);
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
        b57 b57Var = w;
        if (b57Var != null) {
            b57Var.p0(null, null);
            w.s0(new PlaybackStateCompat(1, 0L, 0L, 0.0f, 0L, 0, null, SystemClock.elapsedRealtime(), new ArrayList(), -1L, null));
            w.r0(null);
            i = 0;
            w.n0(false);
        } else {
            i = 0;
        }
        for (int i2 = i; i2 < 4; i2++) {
            xw7.f(i2).n(this, xw7.k2);
            xw7.f(i2).n(this, xw7.i2);
            xw7.f(i2).n(this, xw7.T1);
            xw7.f(i2).n(this, xw7.a2);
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
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var == null) {
            bm.g3(new hb7(this, (byte) 9));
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
                zf4.g(e2, true);
            }
        }
        a(fc7Var, false);
        return 1;
    }
}
