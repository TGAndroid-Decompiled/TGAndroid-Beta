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
public class MusicPlayerService extends Service implements ss7 {
    public static final boolean s;
    public static f17 w;
    public RemoteControlClient a;
    public AudioManager b;
    public f c;
    public Bitmap d;
    public int e;
    public ImageReceiver f;
    public boolean h;
    public String n;
    public final gt r = new gt((byte) 2);

    static {
        boolean z;
        if (Build.VERSION.SDK_INT < 29 && !TextUtils.isEmpty(pm.n1("ro.miui.ui.version.code"))) {
            z = true;
        } else {
            z = false;
        }
        s = z;
    }

    public static int b(int i) {
        if (Build.VERSION.SDK_INT < 31 && efi.b()) {
            return i & (-100663297);
        }
        return i;
    }

    public static float d(z77 z77Var, boolean z) {
        if (z) {
            if (z77Var != null) {
                if (z77.f5(z77Var.k) || z77Var.u4()) {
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
            int i = oia.O0;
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

    public final void a(defpackage.z77 r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MusicPlayerService.a(z77, boolean):void");
    }

    public final Bitmap c(TLObject tLObject, boolean z, boolean z2) {
        int i;
        nd0 nd0Var;
        TLRPC.FileLocation fileLocation;
        TLRPC.FileLocation fileLocation2;
        if (z) {
            i = 600;
        } else {
            i = 100;
        }
        int i2 = i;
        try {
            if (tLObject instanceof s8d) {
                s8d s8dVar = (s8d) tLObject;
                q9d q9dVar = s8dVar.photo;
                if (z) {
                    fileLocation2 = q9dVar.photo_big;
                } else {
                    fileLocation2 = q9dVar.photo_small;
                }
                if (fileLocation2 != null) {
                    le4.I(zhf.w0);
                    File M = le4.M(fileLocation2, null, true, true);
                    if (M.exists()) {
                        float f = i2;
                        return sq5.H(M.getAbsolutePath(), null, f, f, false);
                    } else if (z) {
                        if (z2) {
                            this.n = le4.t(null, fileLocation2);
                            this.f.b0(tq5.l(zhf.w0, 0, s8dVar), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            } else {
                iqb iqbVar = (iqb) tLObject;
                wsb wsbVar = iqbVar.photo;
                if (z) {
                    fileLocation = wsbVar.photo_big;
                } else {
                    fileLocation = wsbVar.photo_small;
                }
                if (fileLocation != null) {
                    le4.I(zhf.w0);
                    File M2 = le4.M(fileLocation, null, true, true);
                    if (M2.exists()) {
                        float f2 = i2;
                        return sq5.H(M2.getAbsolutePath(), null, f2, f2, false);
                    } else if (z) {
                        if (z2) {
                            this.n = le4.t(null, fileLocation);
                            this.f.b0(tq5.a(0, iqbVar), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            qe4.g(th, true);
        }
        if (z) {
            return null;
        }
        ave.Q(this);
        if (tLObject instanceof s8d) {
            nd0Var = new nd0(0, (s8d) tLObject);
        } else {
            nd0Var = new nd0((iqb) tLObject);
        }
        nd0Var.r = 1;
        float f3 = i2;
        Bitmap createBitmap = Bitmap.createBitmap(pm.M(f3), pm.M(f3), Bitmap.Config.ARGB_8888);
        nd0Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        nd0Var.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        int i3;
        float f;
        if (i == ws7.i2) {
            z77 z77Var = MediaController.x().y0;
            if (z77Var != null) {
                a(z77Var, false);
            } else {
                stopSelf();
            }
        } else if (i == ws7.k2) {
            z77 z77Var2 = MediaController.x().y0;
            if (z77Var2 != null) {
                long round = Math.round(((Float) objArr[1]).floatValue() * z77Var2.j0) * 1000;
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
        } else if (i == ws7.T1) {
            String str3 = (String) objArr[0];
            z77 z77Var3 = MediaController.x().y0;
            if (z77Var3 != null && (str2 = this.n) != null && str2.equals(str3)) {
                a(z77Var3, false);
            }
        } else if (i == ws7.a2) {
            String str4 = (String) objArr[0];
            z77 z77Var4 = MediaController.x().y0;
            if (z77Var4 != null && (str = this.n) != null && str.equals(str4)) {
                a(z77Var4, false);
            }
        }
    }

    public final Bitmap e(String str, boolean z, boolean z2) {
        float f;
        File w2 = sq5.w(str);
        if (w2.exists()) {
            String absolutePath = w2.getAbsolutePath();
            if (z) {
                f = 600.0f;
            } else {
                f = 100.0f;
            }
            return sq5.H(absolutePath, null, f, f, false);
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
            z77 z77Var = MediaController.x().y0;
            if (z77Var != null && z77Var.W3()) {
                if (oia.J0) {
                    i3 = 2131232588;
                } else {
                    i3 = 2131232589;
                }
                f fVar2 = this.c;
                String M0 = rf6.M0(2131744845, null);
                if (!TextUtils.isEmpty(M0)) {
                    fVar2.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.shuffle", M0, i3, null));
                    j2 = 2360118;
                } else {
                    qf6.j("You must specify a name to build a CustomAction");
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
            fVar3.c(d(z77Var, z), i, j);
            fVar3.e = j2;
            if (z77Var != null && z77Var.W3()) {
                int i4 = oia.O0;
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
                String M02 = rf6.M0(2131745802, null);
                if (!TextUtils.isEmpty(M02)) {
                    fVar4.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.repeat", M02, i2, null));
                } else {
                    qf6.j("You must specify a name to build a CustomAction");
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
            ws7.f(i).a(this, ws7.k2);
            ws7.f(i).a(this, ws7.i2);
            ws7.f(i).a(this, ws7.T1);
            ws7.f(i).a(this, ws7.a2);
        }
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.f = imageReceiver;
        imageReceiver.k1 = new q56(this, (byte) 26);
        if (w == null) {
            w = new f17(getApplicationContext(), "telegramAudioPlayer", (ComponentName) null, (PendingIntent) null);
        }
        this.c = new f();
        this.d = Bitmap.createBitmap(pm.M(102.0f), pm.M(102.0f), Bitmap.Config.ARGB_8888);
        Drawable drawable = getResources().getDrawable(2131232479);
        drawable.setBounds(0, 0, this.d.getWidth(), this.d.getHeight());
        drawable.draw(new Canvas(this.d));
        w.m0(new en7(this, (byte) 0), null);
        w.k0(true);
        g();
        f17 f17Var = w;
        if (f17Var != null) {
            f17Var.v0(oia.J0 ? 1 : 0);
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
        f17 f17Var = w;
        if (f17Var != null) {
            f17Var.m0(null, null);
            w.r0(new PlaybackStateCompat(1, 0L, 0L, 0.0f, 0L, 0, null, SystemClock.elapsedRealtime(), new ArrayList(), -1L, null));
            w.q0(null);
            i = 0;
            w.k0(false);
        } else {
            i = 0;
        }
        for (int i2 = i; i2 < 4; i2++) {
            ws7.f(i2).n(this, ws7.k2);
            ws7.f(i2).n(this, ws7.i2);
            ws7.f(i2).n(this, ws7.T1);
            ws7.f(i2).n(this, ws7.a2);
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
        z77 z77Var = MediaController.x().y0;
        if (z77Var == null) {
            pm.h3(new pt6(this, (byte) 18));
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
                qe4.g(e2, true);
            }
        }
        a(z77Var, false);
        return 1;
    }
}
