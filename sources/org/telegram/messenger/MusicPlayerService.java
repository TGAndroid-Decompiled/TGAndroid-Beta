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
public class MusicPlayerService extends Service implements f38 {
    public static final boolean s;
    public static bb7 w;
    public RemoteControlClient a;
    public AudioManager b;
    public f c;
    public Bitmap d;
    public int e;
    public ImageReceiver f;
    public boolean h;
    public String n;
    public final ut r = new ut((byte) 2);

    static {
        boolean z;
        if (Build.VERSION.SDK_INT < 29 && !TextUtils.isEmpty(cn.n1("ro.miui.ui.version.code"))) {
            z = true;
        } else {
            z = false;
        }
        s = z;
    }

    public static int b(int i) {
        if (Build.VERSION.SDK_INT < 31 && esf.b()) {
            return i & (-100663297);
        }
        return i;
    }

    public static float d(fi7 fi7Var, boolean z) {
        if (z) {
            if (fi7Var != null) {
                if (fi7.d5(fi7Var.k) || fi7Var.s4()) {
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
            int i = yxa.O0;
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            }
            w.x0(i2);
        }
    }

    public final void a(defpackage.fi7 r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MusicPlayerService.a(fi7, boolean):void");
    }

    public final Bitmap c(TLObject tLObject, boolean z, boolean z2) {
        int i;
        le0 le0Var;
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
                    ok4.I(hwc.w0);
                    File M = ok4.M(fileLocation2, null, true, true);
                    if (M.exists()) {
                        float f = i2;
                        return wz5.H(M.getAbsolutePath(), null, f, f, false);
                    } else if (z) {
                        if (z2) {
                            this.n = ok4.t(null, fileLocation2);
                            this.f.c0(xz5.l(hwc.w0, 0, user), "", null, null, null, 0);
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
                    ok4.I(hwc.w0);
                    File M2 = ok4.M(fileLocation, null, true, true);
                    if (M2.exists()) {
                        float f2 = i2;
                        return wz5.H(M2.getAbsolutePath(), null, f2, f2, false);
                    } else if (z) {
                        if (z2) {
                            this.n = ok4.t(null, fileLocation);
                            this.f.c0(xz5.a(0, chat), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            tk4.g(th, true);
        }
        if (z) {
            return null;
        }
        l8c.Q(this);
        if (tLObject instanceof TLRPC.User) {
            le0Var = new le0(0, (TLRPC.User) tLObject);
        } else {
            le0Var = new le0((TLRPC.Chat) tLObject);
        }
        le0Var.r = 1;
        float f3 = i2;
        Bitmap createBitmap = Bitmap.createBitmap(cn.M(f3), cn.M(f3), Bitmap.Config.ARGB_8888);
        le0Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        le0Var.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        int i3;
        float f;
        if (i == j38.i2) {
            fi7 fi7Var = MediaController.x().y0;
            if (fi7Var != null) {
                a(fi7Var, false);
            } else {
                stopSelf();
            }
        } else if (i == j38.k2) {
            fi7 fi7Var2 = MediaController.x().y0;
            if (fi7Var2 != null) {
                long round = Math.round(((Float) objArr[1]).floatValue() * fi7Var2.j0) * 1000;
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
        } else if (i == j38.T1) {
            String str3 = (String) objArr[0];
            fi7 fi7Var3 = MediaController.x().y0;
            if (fi7Var3 != null && (str2 = this.n) != null && str2.equals(str3)) {
                a(fi7Var3, false);
            }
        } else if (i == j38.a2) {
            String str4 = (String) objArr[0];
            fi7 fi7Var4 = MediaController.x().y0;
            if (fi7Var4 != null && (str = this.n) != null && str.equals(str4)) {
                a(fi7Var4, false);
            }
        }
    }

    public final Bitmap e(String str, boolean z, boolean z2) {
        float f;
        File w2 = wz5.w(str);
        if (w2.exists()) {
            String absolutePath = w2.getAbsolutePath();
            if (z) {
                f = 600.0f;
            } else {
                f = 100.0f;
            }
            return wz5.H(absolutePath, null, f, f, false);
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
            fi7 fi7Var = MediaController.x().y0;
            if (fi7Var != null && fi7Var.U3()) {
                if (yxa.J0) {
                    i3 = 2131232588;
                } else {
                    i3 = 2131232589;
                }
                f fVar2 = this.c;
                String M0 = xo6.M0(2131744875, null);
                if (!TextUtils.isEmpty(M0)) {
                    fVar2.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.shuffle", M0, i3, null));
                    j2 = 2360118;
                } else {
                    wo6.j("You must specify a name to build a CustomAction");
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
            fVar3.c(d(fi7Var, z), i, j);
            fVar3.e = j2;
            if (fi7Var != null && fi7Var.U3()) {
                int i4 = yxa.O0;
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
                String M02 = xo6.M0(2131745832, null);
                if (!TextUtils.isEmpty(M02)) {
                    fVar4.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.repeat", M02, i2, null));
                } else {
                    wo6.j("You must specify a name to build a CustomAction");
                    return;
                }
            }
        }
        w.v0(this.c.b());
    }

    @Override
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public final void onCreate() {
        this.b = (AudioManager) getSystemService("audio");
        for (int i = 0; i < 4; i++) {
            j38.f(i).a(this, j38.k2);
            j38.f(i).a(this, j38.i2);
            j38.f(i).a(this, j38.T1);
            j38.f(i).a(this, j38.a2);
        }
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.f = imageReceiver;
        imageReceiver.k1 = new xs6(this, (byte) 21);
        if (w == null) {
            w = new bb7(getApplicationContext(), "telegramAudioPlayer", (ComponentName) null, (PendingIntent) null);
        }
        this.c = new f();
        this.d = Bitmap.createBitmap(cn.M(102.0f), cn.M(102.0f), Bitmap.Config.ARGB_8888);
        Drawable drawable = getResources().getDrawable(2131232479);
        drawable.setBounds(0, 0, this.d.getWidth(), this.d.getHeight());
        drawable.draw(new Canvas(this.d));
        w.s0(new mx7(this, (byte) 0), null);
        w.q0(true);
        g();
        bb7 bb7Var = w;
        if (bb7Var != null) {
            bb7Var.A0(yxa.J0 ? 1 : 0);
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
        bb7 bb7Var = w;
        if (bb7Var != null) {
            bb7Var.s0(null, null);
            w.v0(new PlaybackStateCompat(1, 0L, 0L, 0.0f, 0L, 0, null, SystemClock.elapsedRealtime(), new ArrayList(), -1L, null));
            w.u0(null);
            i = 0;
            w.q0(false);
        } else {
            i = 0;
        }
        for (int i2 = i; i2 < 4; i2++) {
            j38.f(i2).n(this, j38.k2);
            j38.f(i2).n(this, j38.i2);
            j38.f(i2).n(this, j38.T1);
            j38.f(i2).n(this, j38.a2);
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
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var == null) {
            cn.g3(new j57(this, (byte) 17));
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
                tk4.g(e2, true);
            }
        }
        a(fi7Var, false);
        return 1;
    }
}
