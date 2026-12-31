package defpackage;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.media.AudioManager;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import j$.util.Comparator$CC;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.NotificationRepeat;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class vu7 extends jh0 implements ss7 {
    public static String n0;
    public static bu7 p0;
    public static NotificationManager q0;
    public static AudioManager s0;
    public static volatile vu7[] t0;
    public static final Object[] u0;
    public static final bm6 v0;
    public final ArrayList H;
    public final bm6 I;
    public long J;
    public long K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public int P;
    public boolean Q;
    public int R;
    public long S;
    public Boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public final ju7 Y;
    public final PowerManager.WakeLock Z;
    public final ArrayList a;
    public long a0;
    public final ArrayList b;
    public SoundPool b0;
    public final bm6 c;
    public int c0;
    public final bm6 d;
    public int d0;
    public final bm6 e;
    public boolean e0;
    public final bm6 f;
    public boolean f0;
    public final AlarmManager g0;
    public final bm6 h;
    public final int h0;
    public final String i0;
    public final ssa j0;
    public final jv7 k0;
    public final char[] l0;
    public final ju7 m0;
    public final bm6 n;
    public final bm6 r;
    public final HashSet s;
    public final ArrayList w;
    public ArrayList x;
    public final HashSet y;
    public static final tq3 o0 = new tq3("notificationsQueue");
    public static final long r0 = nth.E(1);

    static {
        p0 = null;
        q0 = null;
        if (Build.VERSION.SDK_INT >= 26 && a.b != null) {
            p0 = new bu7(a.b);
            q0 = (NotificationManager) a.b.getSystemService("notification");
            c();
        }
        s0 = (AudioManager) a.b.getSystemService("audio");
        t0 = new vu7[4];
        u0 = new Object[4];
        for (int i = 0; i < 4; i++) {
            u0[i] = new Object();
        }
        v0 = new bm6();
    }

    public vu7(int i) {
        super(i);
        Object valueOf;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new bm6();
        this.d = new bm6();
        this.e = new bm6();
        this.f = new bm6();
        this.h = new bm6();
        this.n = new bm6();
        this.r = new bm6();
        this.s = new HashSet();
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new HashSet();
        this.H = new ArrayList();
        this.I = new bm6();
        this.J = 0L;
        this.K = 0L;
        this.L = 5000;
        this.M = 0;
        this.N = 0;
        this.O = false;
        this.P = 0;
        this.R = -1;
        this.j0 = new ssa();
        this.l0 = new char[]{10252, 10338, 10385, 10280, 10277, 10286, 10321};
        this.m0 = new ju7(this, (byte) 11);
        this.h0 = this.currentAccount + 1;
        StringBuilder sb = new StringBuilder("messages");
        int i2 = this.currentAccount;
        if (i2 == 0) {
            valueOf = "";
        } else {
            valueOf = Integer.valueOf(i2);
        }
        sb.append(valueOf);
        this.i0 = sb.toString();
        SharedPreferences d = getAccountInstance().d();
        this.Q = d.getBoolean("EnableInChatSound", true);
        this.V = d.getBoolean("badgeNumber", true);
        this.W = d.getBoolean("badgeNumberMuted", false);
        this.X = d.getBoolean("badgeNumberMessages", true);
        p0 = new bu7(a.b);
        q0 = (NotificationManager) a.b.getSystemService("notification");
        try {
            s0 = (AudioManager) a.b.getSystemService("audio");
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            this.g0 = (AlarmManager) a.b.getSystemService("alarm");
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        try {
            PowerManager.WakeLock newWakeLock = ((PowerManager) a.b.getSystemService("power")).newWakeLock(1, "telegram:notification_delay_lock");
            this.Z = newWakeLock;
            newWakeLock.setReferenceCounted(false);
        } catch (Exception e3) {
            qe4.g(e3, true);
        }
        this.Y = new ju7(this, (byte) 12);
        this.k0 = new jv7(this.currentAccount);
        pm.h3(new ju7(this, (byte) 13));
    }

    public static boolean B(z77 z77Var) {
        gac gacVar;
        fac facVar = z77Var.k;
        bnc bncVar = facVar.peer_id;
        if ((bncVar != null && bncVar.chat_id == 0 && bncVar.channel_id == 0 && ((gacVar = facVar.action) == null || (gacVar instanceof jbc))) || z77Var.J) {
            return true;
        }
        return false;
    }

    public static Bitmap I(ArrayList arrayList) {
        float f;
        int i;
        Bitmap bitmap;
        Paint paint;
        boolean z;
        float f2;
        float size;
        float size2;
        float f3;
        float f4;
        float f5;
        float f6;
        Object obj;
        ArrayList arrayList2 = arrayList;
        if (Build.VERSION.SDK_INT >= 28 && arrayList2.size() != 0) {
            int M = pm.M(64.0f);
            Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            Matrix matrix = new Matrix();
            Paint paint2 = new Paint(3);
            boolean z2 = true;
            Paint paint3 = new Paint(1);
            Rect rect = new Rect();
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            if (arrayList2.size() == 1) {
                f = 1.0f;
            } else if (arrayList2.size() == 2) {
                f = 0.65f;
            } else {
                f = 0.5f;
            }
            int i2 = 0;
            TextPaint textPaint = null;
            while (i2 < arrayList2.size()) {
                float f7 = M;
                float f8 = (1.0f - f) * f7;
                try {
                    size = (f8 / arrayList2.size()) * ((arrayList2.size() - 1) - i2);
                    size2 = i2 * (f8 / arrayList2.size());
                    f3 = f7 * f;
                    f4 = f3 / 2.0f;
                    i = M;
                    f5 = size + f4;
                    bitmap = createBitmap;
                    f6 = size2 + f4;
                    f2 = f;
                    try {
                        canvas.drawCircle(f5, f6, pm.M(2.0f) + f4, paint3);
                        obj = arrayList2.get(i2);
                        paint = paint3;
                    } catch (Throwable unused) {
                        paint = paint3;
                    }
                } catch (Throwable unused2) {
                    i = M;
                    bitmap = createBitmap;
                    paint = paint3;
                    z = z2;
                    f2 = f;
                }
                if (obj instanceof File) {
                    String absolutePath = ((File) arrayList2.get(i2)).getAbsolutePath();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    z = true;
                    try {
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(absolutePath, options);
                        int i3 = (int) f3;
                        options.inSampleSize = bbb.d(options, i3, i3);
                        options.inJustDecodeBounds = false;
                        options.inDither = true;
                        Bitmap decodeFile = BitmapFactory.decodeFile(absolutePath, options);
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        BitmapShader bitmapShader = new BitmapShader(decodeFile, tileMode, tileMode);
                        matrix.reset();
                        matrix.postScale(f3 / decodeFile.getWidth(), f3 / decodeFile.getHeight());
                        matrix.postTranslate(size, size2);
                        bitmapShader.setLocalMatrix(matrix);
                        paint2.setShader(bitmapShader);
                        canvas.drawCircle(f5, f6, f4, paint2);
                        decodeFile.recycle();
                        z = true;
                    } catch (Throwable unused3) {
                    }
                    i2++;
                    z2 = z;
                    M = i;
                    createBitmap = bitmap;
                    f = f2;
                    paint3 = paint;
                    arrayList2 = arrayList;
                } else {
                    if (obj instanceof s8d) {
                        s8d s8dVar = (s8d) obj;
                        paint2.setShader(new LinearGradient(size, size2, size, size2 + f3, new int[]{ave.v0(null, ave.j8[nd0.d(s8dVar.id)], false), ave.v0(null, ave.k8[nd0.d(s8dVar.id)], false)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        canvas.drawCircle(f5, f6, f4, paint2);
                        if (textPaint == null) {
                            z = true;
                            TextPaint textPaint2 = new TextPaint(1);
                            try {
                                textPaint2.setTypeface(pm.o());
                                textPaint2.setTextSize(f7 * 0.25f);
                                textPaint2.setColor(-1);
                                textPaint = textPaint2;
                            } catch (Throwable unused4) {
                                textPaint = textPaint2;
                            }
                        } else {
                            z = true;
                        }
                        StringBuilder sb = new StringBuilder();
                        nd0.a(s8dVar.first_name, s8dVar.last_name, null, sb);
                        String sb2 = sb.toString();
                        textPaint.getTextBounds(sb2, 0, sb2.length(), rect);
                        canvas.drawText(sb2, (f5 - (rect.width() / 2.0f)) - rect.left, (f6 - (rect.height() / 2.0f)) - rect.top, textPaint);
                        i2++;
                        z2 = z;
                        M = i;
                        createBitmap = bitmap;
                        f = f2;
                        paint3 = paint;
                        arrayList2 = arrayList;
                    }
                    z = true;
                    i2++;
                    z2 = z;
                    M = i;
                    createBitmap = bitmap;
                    f = f2;
                    paint3 = paint;
                    arrayList2 = arrayList;
                }
            }
            return createBitmap;
        }
        return null;
    }

    public static void Z(Notification notification, jt7 jt7Var, boolean z) {
        if (z) {
            jt7Var.y = n0;
        } else {
            jt7Var.y = notification.getChannelId();
        }
    }

    public static int a(java.util.ArrayList r3, defpackage.z77 r4, long r5, boolean r7, android.content.SharedPreferences r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu7.a(java.util.ArrayList, z77, long, boolean, android.content.SharedPreferences):int");
    }

    public static void c() {
        String str;
        SharedPreferences sharedPreferences;
        if (Build.VERSION.SDK_INT >= 26) {
            String str2 = n0;
            if (str2 == null) {
                sharedPreferences = a.b.getSharedPreferences("Notifications", 0);
                str = sharedPreferences.getString("OtherKey", "Other3");
                n0 = str;
            } else {
                str = str2;
                sharedPreferences = null;
            }
            NotificationChannel notificationChannel = q0.getNotificationChannel(str);
            if (notificationChannel != null && notificationChannel.getImportance() == 0) {
                try {
                    q0.deleteNotificationChannel(n0);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                n0 = null;
                notificationChannel = null;
            }
            if (n0 == null) {
                if (sharedPreferences == null) {
                    sharedPreferences = a.b.getSharedPreferences("Notifications", 0);
                }
                n0 = "Other" + Utilities.b.nextLong();
                sharedPreferences.edit().putString("OtherKey", n0).commit();
            }
            String M0 = rf6.M0(2131748831, null);
            if (notificationChannel != null && !TextUtils.equals(notificationChannel.getName(), M0)) {
                notificationChannel.setName(M0);
                try {
                    q0.createNotificationChannel(notificationChannel);
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
            }
            if (notificationChannel == null) {
                ol.g();
                NotificationChannel notificationChannel2 = new NotificationChannel(n0, M0, 3);
                notificationChannel2.enableLights(false);
                notificationChannel2.enableVibration(false);
                notificationChannel2.setSound(null, null);
                try {
                    q0.createNotificationChannel(notificationChannel2);
                } catch (Exception e3) {
                    qe4.g(e3, true);
                }
            }
        }
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(32);
        if (indexOf >= 0) {
            String substring = str.substring(0, indexOf);
            String str2 = "…";
            if (!str.endsWith("…")) {
                str2 = "";
            }
            return substring.concat(str2);
        }
        return str;
    }

    public static boolean e0() {
        if (Build.VERSION.SDK_INT >= 29 && oia.l0) {
            return false;
        }
        return true;
    }

    public static HashMap k() {
        StatusBarNotification[] activeNotifications;
        HashMap hashMap = new HashMap();
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                for (StatusBarNotification statusBarNotification : q0.getActiveNotifications()) {
                    if ((statusBarNotification.getNotification().flags & 4096) != 0) {
                        hashMap.put(Integer.valueOf(statusBarNotification.getId()), statusBarNotification.getNotification().getShortcutId());
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
                return hashMap;
            }
        }
        return hashMap;
    }

    public static String l(int i) {
        if (i == 0) {
            return "EnableGroup2";
        }
        if (i == 1) {
            return "EnableAll2";
        }
        return "EnableChannel2";
    }

    public static String m(z77 z77Var, String str) {
        boolean z;
        int i;
        fac facVar = z77Var.k;
        xbc xbcVar = (xbc) facVar.action;
        boolean C = iif.C(z77.E0(facVar));
        if (C && !TextUtils.isEmpty(xbcVar.onramp_provider_name)) {
            return rf6.a0(null, null, 2131747569, c.y(xbcVar.amount, false), b53.d(xbcVar.onramp_provider_name, Locale.getDefault()));
        }
        if (!xbcVar.comment_encrypted && !TextUtils.isEmpty(xbcVar.comment)) {
            z = true;
        } else {
            z = false;
        }
        if (C) {
            if (z) {
                i = 2131747567;
            } else {
                i = 2131747568;
            }
        } else if (z) {
            i = 2131747570;
        } else {
            i = 2131747571;
        }
        return rf6.a0(null, null, i, str, c.y(xbcVar.amount, false), xbcVar.comment);
    }

    public static fjc n(SharedPreferences sharedPreferences, String str, String str2, String str3) {
        long j = sharedPreferences.getLong(str2, 0L);
        String string = sharedPreferences.getString(str3, "NoSound");
        if (j != 0) {
            ?? tLObject = new TLObject();
            tLObject.id = j;
            return tLObject;
        } else if (string != null) {
            if (string.equalsIgnoreCase("NoSound")) {
                return new TLObject();
            }
            ?? tLObject2 = new TLObject();
            tLObject2.title = sharedPreferences.getString(str, null);
            tLObject2.data = string;
            return tLObject2;
        } else {
            return new TLObject();
        }
    }

    public static vu7 o(int i) {
        vu7 vu7Var;
        vu7 vu7Var2 = t0[i];
        if (vu7Var2 == null) {
            synchronized (u0[i]) {
                vu7Var = t0[i];
                if (vu7Var == null) {
                    vu7[] vu7VarArr = t0;
                    vu7 vu7Var3 = new vu7(i);
                    vu7VarArr[i] = vu7Var3;
                    vu7Var = vu7Var3;
                }
            }
            return vu7Var;
        }
        return vu7Var2;
    }

    public static HashMap q() {
        HashMap hashMap = new HashMap();
        try {
            List l = bna.l(a.b, 10);
            for (int i = 0; i < l.size(); i++) {
                wma wmaVar = (wma) l.get(i);
                PersistableBundle persistableBundle = wmaVar.n;
                if (persistableBundle != null && persistableBundle.containsKey("contentHash")) {
                    hashMap.put(wmaVar.b, Integer.valueOf(persistableBundle.getInt("contentHash")));
                }
            }
            return hashMap;
        } catch (Exception e) {
            qe4.g(e, true);
            return hashMap;
        }
    }

    public static String r(long j, long j2, boolean z) {
        String valueOf;
        if (z) {
            if (j2 != 0) {
                Locale locale = Locale.US;
                return j + "_" + j2;
            }
            return String.valueOf(j);
        }
        long j3 = (j2 << 12) + j;
        bm6 bm6Var = v0;
        int h = bm6Var.h(j3);
        if (h >= 0) {
            return (String) bm6Var.n(h);
        }
        if (j2 != 0) {
            Locale locale2 = Locale.US;
            valueOf = j + "_" + j2;
        } else {
            valueOf = String.valueOf(j);
        }
        bm6Var.k(j3, valueOf);
        return valueOf;
    }

    public final boolean A(long r1, java.lang.Boolean r3, boolean r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu7.A(long, java.lang.Boolean, boolean, boolean):boolean");
    }

    public final void C() {
        PowerManager.WakeLock wakeLock = this.Z;
        p0.b(this.currentAccount, "wallet_tonconnect");
        this.J = 0L;
        this.K = 0L;
        this.M = 0;
        this.N = 0;
        this.a.clear();
        this.c.b();
        this.d.b();
        this.f.b();
        this.h.b();
        this.n.b();
        this.y.clear();
        this.b.clear();
        this.O = false;
        this.R = 0;
        try {
            if (wakeLock.isHeld()) {
                wakeLock.release();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        j();
        V(v());
        SharedPreferences.Editor edit = getAccountInstance().d().edit();
        edit.clear();
        edit.commit();
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                q0.deleteNotificationChannelGroup("channels" + this.currentAccount);
                q0.deleteNotificationChannelGroup("groups" + this.currentAccount);
                q0.deleteNotificationChannelGroup("private" + this.currentAccount);
                q0.deleteNotificationChannelGroup("stories" + this.currentAccount);
                q0.deleteNotificationChannelGroup("other" + this.currentAccount);
                String str = this.currentAccount + "channel";
                List<NotificationChannel> notificationChannels = q0.getNotificationChannels();
                int size = notificationChannels.size();
                for (int i = 0; i < size; i++) {
                    String id = xi7.f(notificationChannels.get(i)).getId();
                    if (id.startsWith(str)) {
                        try {
                            q0.deleteNotificationChannel(id);
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                        }
                        if (n21.a) {
                            qe4.b("delete channel cleanup " + id);
                        }
                    }
                }
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
    }

    public final void D() {
        try {
            SharedPreferences d = getAccountInstance().d();
            Map<String, ?> all = d.getAll();
            SharedPreferences.Editor edit = d.edit();
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                if (key.startsWith("org.telegram.key")) {
                    if (!key.endsWith("_s")) {
                        String str = (String) entry.getValue();
                        q0.deleteNotificationChannel(str);
                        if (n21.a) {
                            qe4.b("delete all channel " + str);
                        }
                    }
                    edit.remove(key);
                }
            }
            edit.commit();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void F(ArrayList arrayList, bm6 bm6Var, ArrayList arrayList2, Collection collection) {
        long j;
        long j2;
        boolean z;
        int i;
        int i2;
        int i3;
        int intValue;
        long j3;
        boolean z2;
        int i4;
        jfc jfcVar;
        long j4;
        long j5;
        fac facVar;
        long j6;
        fac facVar2;
        SparseArray sparseArray;
        z77 z77Var;
        long j7;
        boolean z3;
        boolean z4;
        SparseArray sparseArray2;
        int intValue2;
        this.f.b();
        this.a.clear();
        this.c.b();
        this.H.clear();
        this.I.b();
        boolean z5 = false;
        this.M = 0;
        this.N = 0;
        getAccountInstance().d();
        bm6 bm6Var2 = new bm6();
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            fac facVar3 = (fac) arrayList.get(i5);
            if (facVar3 != null && ((jfcVar = facVar3.fwd_from) == null || !jfcVar.imported)) {
                gac gacVar = facVar3.action;
                if (!(gacVar instanceof edc) && (!facVar3.silent || (!(gacVar instanceof hbc) && !(gacVar instanceof TLRPC.TL_messageActionUserJoined)))) {
                    long j8 = facVar3.peer_id.channel_id;
                    if (j8 != 0) {
                        j4 = -j8;
                    } else {
                        j4 = 0;
                    }
                    SparseArray sparseArray3 = (SparseArray) this.c.f(j4);
                    if (sparseArray3 == null || sparseArray3.indexOfKey(facVar3.id) < 0) {
                        z77 z77Var2 = new z77(this.currentAccount, facVar3, false, false);
                        if (B(z77Var2)) {
                            this.N++;
                        }
                        long E0 = z77.E0(z77Var2.k);
                        long j22 = z77.j2(this.currentAccount, z77Var2.k, getMessagesController().A2(z77Var2), false);
                        if (z77Var2.k.mentioned) {
                            facVar = facVar3;
                            j6 = z77Var2.d1();
                            j5 = j4;
                        } else {
                            j5 = j4;
                            facVar = facVar3;
                            j6 = E0;
                        }
                        int h = bm6Var2.h(j6);
                        if (h >= 0 && j22 == 0) {
                            z4 = ((Boolean) bm6Var2.n(h)).booleanValue();
                            facVar2 = facVar;
                            sparseArray = sparseArray3;
                            z77Var = z77Var2;
                            j7 = j5;
                        } else {
                            int p = p(j6, j22);
                            if (p == -1) {
                                facVar2 = facVar;
                                sparseArray = sparseArray3;
                                j7 = j5;
                                z4 = A(j6, null, z77Var2.I, z77Var2.J);
                                z77Var = z77Var2;
                            } else {
                                facVar2 = facVar;
                                sparseArray = sparseArray3;
                                z77Var = z77Var2;
                                j7 = j5;
                                if (p != 2) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z4 = z3;
                            }
                            bm6Var2.k(j6, Boolean.valueOf(z4));
                        }
                        if (z4 && (j6 != this.J || !a.w)) {
                            if (sparseArray == null) {
                                sparseArray2 = new SparseArray();
                                this.c.k(j7, sparseArray2);
                            } else {
                                sparseArray2 = sparseArray;
                            }
                            sparseArray2.put(facVar2.id, z77Var);
                            b(z77Var);
                            if (E0 != j6) {
                                Integer num = (Integer) this.r.f(E0);
                                bm6 bm6Var3 = this.r;
                                if (num == null) {
                                    intValue2 = 1;
                                } else {
                                    intValue2 = num.intValue() + 1;
                                }
                                bm6Var3.k(E0, Integer.valueOf(intValue2));
                            }
                        }
                    }
                }
            }
        }
        long j9 = 0;
        int i6 = 0;
        while (i6 < bm6Var.m()) {
            long j10 = bm6Var.j(i6);
            int h2 = bm6Var2.h(j10);
            if (h2 >= 0) {
                z2 = ((Boolean) bm6Var2.n(h2)).booleanValue();
            } else {
                int p2 = p(j10, j9);
                if (p2 == -1) {
                    z2 = A(j10, null, false, false);
                } else if (p2 != 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bm6Var2.k(j10, Boolean.valueOf(z2));
            }
            if (z2) {
                Integer num2 = (Integer) bm6Var.n(i6);
                int intValue3 = num2.intValue();
                this.f.k(j10, num2);
                if (!getMessagesController().r2(j10)) {
                    boolean z22 = getMessagesController().z2(j10);
                    int i7 = this.M;
                    if (z22) {
                        if (intValue3 > 0) {
                            i4 = 1;
                        } else {
                            i4 = 0;
                        }
                        this.M = i7 + i4;
                    } else {
                        this.M = i7 + intValue3;
                    }
                }
            }
            i6++;
            j9 = 0;
        }
        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
            z77 z77Var3 = (z77) arrayList2.get(i8);
            int j1 = z77Var3.j1();
            if (this.c.h(j1) < 0) {
                if (B(z77Var3)) {
                    this.N++;
                }
                long E02 = z77.E0(z77Var3.k);
                long j23 = z77.j2(this.currentAccount, z77Var3.k, getMessagesController().A2(z77Var3), false);
                fac facVar4 = z77Var3.k;
                long j11 = facVar4.random_id;
                if (facVar4.mentioned) {
                    j = z77Var3.d1();
                } else {
                    j = E02;
                }
                int h3 = bm6Var2.h(j);
                if (h3 >= 0 && j23 == 0) {
                    long j12 = j;
                    z = ((Boolean) bm6Var2.n(h3)).booleanValue();
                    j2 = j12;
                } else {
                    int p3 = p(j, j23);
                    if (p3 == -1) {
                        j2 = j;
                        z = A(j2, null, z77Var3.I, z77Var3.J);
                    } else {
                        j2 = j;
                        if (p3 != 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    bm6Var2.k(j2, Boolean.valueOf(z));
                }
                if (z && (j2 != this.J || !a.w)) {
                    if (j1 != 0) {
                        boolean z6 = z77Var3.J;
                        fac facVar5 = z77Var3.k;
                        if (z6) {
                            j3 = z77.E0(facVar5);
                        } else {
                            long j13 = facVar5.peer_id.channel_id;
                            if (j13 != 0) {
                                j3 = -j13;
                            } else {
                                j3 = 0;
                            }
                        }
                        SparseArray sparseArray4 = (SparseArray) this.c.f(j3);
                        if (sparseArray4 == null) {
                            sparseArray4 = new SparseArray();
                            this.c.k(j3, sparseArray4);
                        }
                        sparseArray4.put(j1, z77Var3);
                    } else if (j11 != 0) {
                        this.d.k(j11, z77Var3);
                    }
                    b(z77Var3);
                    if (E02 != j2) {
                        Integer num3 = (Integer) this.r.f(E02);
                        bm6 bm6Var4 = this.r;
                        if (num3 == null) {
                            intValue = 1;
                        } else {
                            intValue = num3.intValue() + 1;
                        }
                        bm6Var4.k(E02, Integer.valueOf(intValue));
                    }
                    Integer num4 = (Integer) this.f.f(j2);
                    if (num4 != null) {
                        i = num4.intValue() + 1;
                    } else {
                        i = 1;
                    }
                    if (!getMessagesController().r2(j2)) {
                        if (getMessagesController().z2(j2)) {
                            if (num4 != null) {
                                int i9 = this.M;
                                if (num4.intValue() > 0) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                this.M = i9 - i3;
                            }
                            int i10 = this.M;
                            if (i > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            this.M = i10 + i2;
                        } else {
                            if (num4 != null) {
                                this.M -= num4.intValue();
                            }
                            this.M += i;
                        }
                    }
                    this.f.k(j2, Integer.valueOf(i));
                }
            }
        }
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                uu7 uu7Var = (uu7) it.next();
                long j14 = uu7Var.a;
                uu7 uu7Var2 = (uu7) this.I.f(j14);
                if (uu7Var2 != null) {
                    uu7Var2.c.putAll(uu7Var.c);
                } else {
                    this.H.add(uu7Var);
                    this.I.k(j14, uu7Var);
                }
            }
            Collections.sort(this.H, Comparator$CC.comparingLong(new sf((byte) 3)));
        }
        pm.h3(new pu7(this, this.f.m(), (byte) 4));
        if (SystemClock.elapsedRealtime() / 1000 < 60) {
            z5 = true;
        }
        c0(z5);
        if (this.V) {
            V(v());
        }
    }

    public final void G(java.util.ArrayList r43, java.util.ArrayList r44, boolean r45, boolean r46, java.util.concurrent.CountDownLatch r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu7.G(java.util.ArrayList, java.util.ArrayList, boolean, boolean, java.util.concurrent.CountDownLatch):void");
    }

    public final void H(long j, String str) {
        boolean z;
        String M0;
        if (getUserConfig().o()) {
            if (oia.M0 || this.currentAccount == zhf.w0) {
                try {
                    String str2 = "wallet_tonconnect_" + this.currentAccount;
                    if (Build.VERSION.SDK_INT >= 26) {
                        NotificationManager notificationManager = q0;
                        ol.g();
                        notificationManager.createNotificationChannel(new NotificationChannel(str2, "TON Connect", 3));
                    }
                    if (!pm.r2(false) && !oia.A && getAccountInstance().d().getBoolean("EnablePreviewAll", true)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!TextUtils.isEmpty(str) && !z) {
                        M0 = rf6.a0(null, null, 2131747457, str);
                    } else {
                        M0 = rf6.M0(2131747458, null);
                    }
                    Intent intent = new Intent(a.b, LaunchActivity.class);
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse("tg://resolve?domain=sendgrams"));
                    intent.putExtra("currentAccount", this.currentAccount);
                    intent.addFlags(67108864);
                    PendingIntent activity = PendingIntent.getActivity(a.b, this.currentAccount, intent, 201326592);
                    jt7 jt7Var = new jt7(a.b, str2);
                    jt7Var.F.icon = 2131232483;
                    jt7Var.e = jt7.c(rf6.M0(2131689472, null));
                    jt7Var.f = jt7.c(M0);
                    et7 et7Var = new et7((byte) 0);
                    et7Var.f = jt7.c(M0);
                    jt7Var.i(et7Var);
                    jt7Var.u = "event";
                    jt7Var.x = 0;
                    jt7Var.F.when = j;
                    jt7Var.f(16, true);
                    jt7Var.g = activity;
                    p0.e("wallet_tonconnect", this.currentAccount, jt7Var.b());
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
    }

    public final void J(long j, long j2, boolean z) {
        boolean z2;
        int i = this.currentAccount;
        if (z) {
            o(i).K(j, Integer.MAX_VALUE, j2);
            return;
        }
        boolean A = o(i).A(j, null, false, false);
        int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i2 != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        SharedPreferences.Editor edit = gg7.w1(this.currentAccount).c4.edit();
        if (A && !z2) {
            edit.remove("notify2_" + r(j, j2, false));
        } else {
            edit.putInt("notify2_" + r(j, j2, false), 0);
        }
        if (i2 == 0) {
            getMessagesStorage().L1(j, 0L);
            qub qubVar = (qub) getMessagesController().W.f(j);
            if (qubVar != null) {
                qubVar.notify_settings = new TLObject();
            }
        }
        edit.apply();
        g0(j, j2, true);
    }

    public final void K(long j, int i, long j2) {
        boolean z;
        long j3 = 0;
        if (j != 0) {
            SharedPreferences.Editor edit = gg7.w1(this.currentAccount).c4.edit();
            int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i2 != 0) {
                z = true;
            } else {
                z = false;
            }
            boolean A = o(this.currentAccount).A(j, null, false, false);
            String r = r(j, j2, false);
            if (i == Integer.MAX_VALUE) {
                if (!A && !z) {
                    edit.remove("notify2_" + r);
                } else {
                    edit.putInt("notify2_" + r, 2);
                    j3 = 1L;
                }
            } else {
                edit.putInt("notify2_" + r, 3);
                edit.putInt("notifyuntil_" + r, getConnectionsManager().getCurrentTime() + i);
                j3 = (((long) i) << 32) | 1;
            }
            edit.apply();
            if (i2 == 0) {
                o(this.currentAccount).Q(j);
                wi7.c0(this.currentAccount).L1(j, j3);
                qub qubVar = (qub) gg7.w1(this.currentAccount).W.f(j);
                if (qubVar != null) {
                    ?? tLObject = new TLObject();
                    qubVar.notify_settings = tLObject;
                    if (i != Integer.MAX_VALUE || A) {
                        tLObject.mute_until = i;
                    }
                }
            }
            o(this.currentAccount).g0(j, j2, true);
        }
    }

    public final Pair L(ArrayList arrayList, ArrayList arrayList2) {
        String str;
        TLRPC.FileLocation fileLocation;
        ArrayList arrayList3 = this.H;
        int min = Math.min(3, arrayList3.size());
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < min; i2++) {
            uu7 uu7Var = (uu7) arrayList3.get(i2);
            HashMap hashMap = uu7Var.c;
            long j = uu7Var.a;
            i += hashMap.size();
            z |= uu7Var.d;
            s8d b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 == null && (b2 = getMessagesStorage().l0(j)) != null) {
                getMessagesController().n4(b2, true, false);
            }
            File file = null;
            if (b2 != null) {
                str = iif.r(b2);
                q9d q9dVar = b2.photo;
                if (q9dVar != null && (fileLocation = q9dVar.photo_small) != null && fileLocation.volume_id != 0 && fileLocation.local_id != 0) {
                    le4 fileLoader = getFileLoader();
                    TLRPC.FileLocation fileLocation2 = b2.photo.photo_small;
                    fileLoader.getClass();
                    File M = le4.M(fileLocation2, null, true, true);
                    if (!M.exists()) {
                        if (b2.photo.photo_big != null) {
                            le4 fileLoader2 = getFileLoader();
                            TLRPC.FileLocation fileLocation3 = b2.photo.photo_big;
                            fileLoader2.getClass();
                            M = le4.M(fileLocation3, null, true, true);
                        } else {
                            M = null;
                        }
                        if (M != null && !M.exists()) {
                            M = null;
                        }
                    }
                    if (M != null) {
                        file = M;
                    }
                }
            } else {
                str = uu7Var.b;
                if (str == null) {
                }
            }
            if (str.length() > 50) {
                str = str.substring(0, 25).concat("…");
            }
            arrayList.add(str);
            if (file == null) {
                if (b2 != null) {
                    arrayList2.add(b2);
                }
            } else {
                arrayList2.add(file);
            }
        }
        if (z) {
            arrayList2.clear();
        }
        return new Pair(Integer.valueOf(i), Boolean.valueOf(z));
    }

    public final void M(LongSparseIntArray longSparseIntArray) {
        o0.b(new ou7(this, longSparseIntArray, new ArrayList(), (byte) 0));
    }

    public final void N(ArrayList arrayList, boolean z, boolean z2, CountDownLatch countDownLatch) {
        boolean z3;
        boolean z4;
        if (n21.a) {
            StringBuilder sb = new StringBuilder("NotificationsController: processNewMessages msgs.size()=");
            sb.append(Integer.valueOf(arrayList.size()));
            sb.append(" isLast=");
            z3 = z;
            sb.append(z3);
            sb.append(" isFcm=");
            z4 = z2;
            sb.append(z4);
            sb.append(")");
            qe4.b(sb.toString());
        } else {
            z3 = z;
            z4 = z2;
        }
        int i = 0;
        while (i < arrayList.size()) {
            z77 z77Var = (z77) arrayList.get(i);
            if (z77Var != null && z77Var.k != null && !z77Var.c4()) {
                gac gacVar = z77Var.k.action;
                if (gacVar instanceof gbc) {
                    gbc gbcVar = (gbc) gacVar;
                    if (!gbcVar.active && !gbcVar.missed && getConnectionsManager().getCurrentTime() - z77Var.k.date < getMessagesController().f3 / 1000) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(z77.E0(z77Var.k)));
                        ArrayList<bnc> arrayList2 = gbcVar.other_participants;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size) {
                            bnc bncVar = arrayList2.get(i2);
                            i2++;
                            hashSet.add(Long.valueOf(nth.n(bncVar)));
                        }
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            long longValue = ((Long) it.next()).longValue();
                            if (sb2.length() > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(nth.r(this.currentAccount, longValue));
                        }
                        VoIPGroupNotification.request(a.b, this.currentAccount, z77.E0(z77Var.k), sb2.toString(), gbcVar.call_id, z77Var.j1(), gbcVar.video);
                        arrayList.remove(i);
                        i--;
                    } else {
                        VoIPGroupNotification.hide(a.b, this.currentAccount, z77Var.j1());
                    }
                }
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            if (countDownLatch != null) {
                countDownLatch.countDown();
                return;
            }
            return;
        }
        o0.b(new ge7(this, arrayList, new ArrayList(0), z4, z3, countDownLatch, (byte) 2));
    }

    public final void O(LongSparseIntArray longSparseIntArray, long j, int i, int i2, boolean z) {
        o0.b(new it6(this, longSparseIntArray, new ArrayList(0), j, i2, i, z));
    }

    public final void P(bm6 bm6Var, boolean z) {
        o0.b(new jf7(this, bm6Var, z, new ArrayList(0), (byte) 5));
    }

    public final void Q(long j) {
        O(null, j, 0, Integer.MAX_VALUE, false);
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        longSparseIntArray.put(j, 0);
        M(longSparseIntArray);
    }

    public final String R(z77 z77Var) {
        String str;
        fac facVar = z77Var.k;
        if (facVar != null && (str = facVar.message) != null && facVar.entities != null) {
            StringBuilder sb = new StringBuilder(str);
            if (z77Var.L2) {
                return sb.toString();
            }
            for (int i = 0; i < z77Var.k.entities.size(); i++) {
                if (z77Var.k.entities.get(i) instanceof zec) {
                    zec zecVar = (zec) z77Var.k.entities.get(i);
                    for (int i2 = 0; i2 < zecVar.length; i2++) {
                        char[] cArr = this.l0;
                        sb.setCharAt(zecVar.offset + i2, cArr[i2 % cArr.length]);
                    }
                }
            }
            return sb.toString();
        }
        return null;
    }

    public final void S(jt7 jt7Var, long j, long j2, String str, long[] jArr, int i, Uri uri, int i2, boolean z, boolean z2, boolean z3, int i3) {
        qe4.b("resetNotificationSound");
        Uri uri2 = Settings.System.DEFAULT_RINGTONE_URI;
        if (uri2 != null && uri != null && !TextUtils.equals(uri2.toString(), uri.toString())) {
            SharedPreferences.Editor edit = getAccountInstance().d().edit();
            String uri3 = uri2.toString();
            String M0 = rf6.M0(2131751522, null);
            if (z) {
                if (i3 == 2) {
                    edit.putString("ChannelSound", M0);
                } else if (i3 == 0) {
                    edit.putString("GroupSound", M0);
                } else if (i3 == 1) {
                    edit.putString("GlobalSound", M0);
                } else if (i3 == 3) {
                    edit.putString("StoriesSound", M0);
                } else if (i3 == 4 || i3 == 5) {
                    edit.putString("ReactionSound", M0);
                }
                if (i3 == 2) {
                    edit.putString("ChannelSoundPath", uri3);
                } else if (i3 == 0) {
                    edit.putString("GroupSoundPath", uri3);
                } else if (i3 == 1) {
                    edit.putString("GlobalSoundPath", uri3);
                } else if (i3 == 3) {
                    edit.putString("StoriesSoundPath", uri3);
                } else if (i3 == 4 || i3 == 5) {
                    edit.putString("ReactionSound", uri3);
                }
                getNotificationsController().h(i3);
            } else {
                edit.putString("sound_" + r(j, j2, false), M0);
                edit.putString("sound_path_" + r(j, j2, false), uri3);
                i(j, j2);
            }
            edit.commit();
            jt7Var.y = i0(j, j2, str, jArr, i, uri2, i2, z, z2, z3, i3);
            p0.e(null, this.h0, jt7Var.b());
        }
    }

    public final void T(boolean z) {
        int i;
        ju7 ju7Var = this.Y;
        try {
            if (n21.a) {
                qe4.b("delay notification start, onlineReason = " + z);
            }
            this.Z.acquire(10000L);
            tq3 tq3Var = o0;
            tq3Var.a(ju7Var);
            if (z) {
                i = 3000;
            } else {
                i = 1000;
            }
            tq3Var.c(ju7Var, i);
        } catch (Exception e) {
            qe4.g(e, true);
            c0(this.O);
        }
    }

    public final void U() {
        try {
            Intent intent = new Intent(a.b, NotificationRepeat.class);
            intent.putExtra("currentAccount", this.currentAccount);
            PendingIntent service = PendingIntent.getService(a.b, 0, intent, 33554432);
            int i = getAccountInstance().d().getInt("repeat_messages", 60);
            if (i > 0 && this.N > 0) {
                this.g0.set(2, SystemClock.elapsedRealtime() + (i * 60000), service);
            } else {
                this.g0.cancel(service);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void V(int i) {
        if (this.R != i) {
            qe4.b("setBadge " + i);
            this.R = i;
            try {
                if (ms7.c == null && !ms7.b) {
                    ms7.b();
                    ms7.b = true;
                }
                ks7 ks7Var = ms7.c;
                if (ks7Var != null) {
                    ks7Var.a(i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void W(long j, int i, long j2) {
        SharedPreferences.Editor edit = getAccountInstance().d().edit();
        qub qubVar = (qub) gg7.w1(zhf.w0).W.f(j);
        if (i == 4) {
            if (A(j, null, false, false)) {
                edit.remove("notify2_" + r(j, j2, false));
            } else {
                edit.putInt("notify2_" + r(j, j2, false), 0);
            }
            getMessagesStorage().L1(j, 0L);
            if (qubVar != null) {
                qubVar.notify_settings = new TLObject();
            }
        } else {
            int currentTime = ConnectionsManager.getInstance(zhf.w0).getCurrentTime();
            if (i == 0) {
                currentTime += 3600;
            } else if (i == 1) {
                currentTime += 28800;
            } else if (i == 2) {
                currentTime += 172800;
            } else if (i == 3) {
                currentTime = Integer.MAX_VALUE;
            }
            long j3 = 1;
            if (i == 3) {
                edit.putInt("notify2_" + r(j, j2, false), 2);
            } else {
                edit.putInt("notify2_" + r(j, j2, false), 3);
                edit.putInt("notifyuntil_" + r(j, j2, false), currentTime);
                j3 = 1 | (((long) currentTime) << 32);
            }
            o(zhf.w0).Q(j);
            wi7.c0(zhf.w0).L1(j, j3);
            if (qubVar != null) {
                ?? tLObject = new TLObject();
                qubVar.notify_settings = tLObject;
                tLObject.mute_until = currentTime;
            }
        }
        edit.commit();
        g0(j, j2, true);
    }

    public final void X(int i, int i2) {
        getAccountInstance().d().edit().putInt(l(i), i2).commit();
        f0(i);
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new sg7(messagesStorage, (byte) 14));
        g(i);
    }

    public final void Y(int i) {
        o0.b(new pu7(this, i, (byte) 7));
    }

    public final void a0(defpackage.jt7 r88, java.lang.String r89, long r90, long r92, java.lang.String r94, long[] r95, int r96, android.net.Uri r97, int r98, boolean r99, boolean r100, boolean r101, int r102) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu7.a0(jt7, java.lang.String, long, long, java.lang.String, long[], int, android.net.Uri, int, boolean, boolean, boolean, int):void");
    }

    public final void b(z77 z77Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i < arrayList.size()) {
                if (((z77) arrayList.get(i)).j1() == z77Var.j1() && z77.E0(((z77) arrayList.get(i)).k) == z77.E0(z77Var.k) && ((z77) arrayList.get(i)).K == z77Var.K) {
                    return;
                }
                i++;
            } else {
                arrayList.add(0, z77Var);
                return;
            }
        }
    }

    public final void b0() {
        o0.b(new ju7(this, (byte) 4));
    }

    public final void c0(boolean r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu7.c0(boolean):void");
    }

    public final java.lang.String d(defpackage.jt7 r21, java.lang.String r22, java.util.HashMap r23, java.lang.String r24, long r25, long r27, boolean r29, java.lang.String r30, defpackage.s8d r31, defpackage.iqb r32, defpackage.kc8 r33, java.lang.String r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu7.d(jt7, java.lang.String, java.util.HashMap, java.lang.String, long, long, boolean, java.lang.String, s8d, iqb, kc8, java.lang.String):java.lang.String");
    }

    public final void d0(long j, String str) {
        o0.b(new ag6(this, str, j, (byte) 24));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.a2) {
            o0.b(new dr7(this, (String) objArr[0], (byte) 8));
        }
    }

    public final void f(long j, long j2) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        o0.b(new ku7(this, j, j2, (byte) 1));
    }

    public final void f0(int i) {
        SharedPreferences d = getAccountInstance().d();
        if (i != 4 && i != 5) {
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.settings = tLObject;
            tLObject.flags = 5;
            if (i == 0) {
                tLMethod.peer = new v3c((byte) 1);
                tLMethod.settings.mute_until = d.getInt("EnableGroup2", 0);
                tLMethod.settings.show_previews = d.getBoolean("EnablePreviewGroup", true);
                i4c i4cVar = tLMethod.settings;
                i4cVar.flags |= 8;
                i4cVar.sound = n(d, "GroupSound", "GroupSoundDocId", "GroupSoundPath");
            } else if (i != 1 && i != 3) {
                tLMethod.peer = new v3c((byte) 0);
                tLMethod.settings.mute_until = d.getInt("EnableChannel2", 0);
                tLMethod.settings.show_previews = d.getBoolean("EnablePreviewChannel", true);
                i4c i4cVar2 = tLMethod.settings;
                i4cVar2.flags |= 8;
                i4cVar2.sound = n(d, "ChannelSound", "ChannelSoundDocId", "ChannelSoundPath");
            } else {
                tLMethod.peer = new v3c((byte) 2);
                tLMethod.settings.mute_until = d.getInt("EnableAll2", 0);
                tLMethod.settings.show_previews = d.getBoolean("EnablePreviewAll", true);
                i4c i4cVar3 = tLMethod.settings;
                i4cVar3.flags |= 128;
                i4cVar3.stories_hide_sender = d.getBoolean("EnableHideStoriesSenders", false);
                if (d.contains("EnableAllStories")) {
                    i4c i4cVar4 = tLMethod.settings;
                    i4cVar4.flags |= 64;
                    i4cVar4.stories_muted = !d.getBoolean("EnableAllStories", true);
                }
                i4c i4cVar5 = tLMethod.settings;
                i4cVar5.flags |= 8;
                i4cVar5.sound = n(d, "GlobalSound", "GlobalSoundDocId", "GlobalSoundPath");
                i4c i4cVar6 = tLMethod.settings;
                i4cVar6.flags |= 256;
                i4cVar6.stories_sound = n(d, "StoriesSound", "StoriesSoundDocId", "StoriesSoundPath");
            }
            getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2));
            return;
        }
        ?? tLMethod2 = new TLMethod();
        tLMethod2.settings = new TLObject();
        boolean z = d.getBoolean("EnableReactionsMessages", true);
        tqc tqcVar = tqc.reactionNotificationsFromAll;
        tqc tqcVar2 = tqc.reactionNotificationsFromContacts;
        if (z) {
            tLMethod2.settings.flags |= 1;
            boolean z2 = d.getBoolean("EnableReactionsMessagesContacts", false);
            yqc yqcVar = tLMethod2.settings;
            if (z2) {
                yqcVar.messages_notify_from = tqcVar2;
            } else {
                yqcVar.messages_notify_from = tqcVar;
            }
        }
        if (d.getBoolean("EnableReactionsStories", true)) {
            tLMethod2.settings.flags |= 2;
            boolean z3 = d.getBoolean("EnableReactionsStoriesContacts", false);
            yqc yqcVar2 = tLMethod2.settings;
            if (z3) {
                yqcVar2.stories_notify_from = tqcVar2;
            } else {
                yqcVar2.stories_notify_from = tqcVar;
            }
        }
        tLMethod2.settings.show_previews = d.getBoolean("EnableReactionsPreview", true);
        tLMethod2.settings.sound = n(d, "ReactionSound", "ReactionSoundDocId", "ReactionSoundPath");
        getConnectionsManager().sendRequest(tLMethod2, new mf1((byte) 2));
    }

    public final void g(int i) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        o0.b(new pu7(this, i, (byte) 8));
    }

    public final void g0(long j, long j2, boolean z) {
        vu7 vu7Var;
        int i;
        if (z) {
            getNotificationCenter().k(ws7.h0, new Object[0]);
        }
        if (nth.B(j)) {
            return;
        }
        SharedPreferences d = getAccountInstance().d();
        ?? tLMethod = new TLMethod();
        tLMethod.settings = new TLObject();
        String r = r(j, j2, false);
        i4c i4cVar = tLMethod.settings;
        i4cVar.flags |= 1;
        i4cVar.show_previews = d.getBoolean("content_preview_" + r, true);
        i4c i4cVar2 = tLMethod.settings;
        i4cVar2.flags = i4cVar2.flags | 2;
        i4cVar2.silent = d.getBoolean("silent_" + r, false);
        if (d.contains("stories_" + r)) {
            i4c i4cVar3 = tLMethod.settings;
            i4cVar3.flags |= 64;
            i4cVar3.stories_muted = !d.getBoolean("stories_" + r, true);
        }
        int i2 = d.getInt("notify2_" + r(j, j2, false), -1);
        if (i2 != -1) {
            i4c i4cVar4 = tLMethod.settings;
            i4cVar4.flags |= 4;
            if (i2 == 3) {
                i4cVar4.mute_until = d.getInt("notifyuntil_" + r(j, j2, false), 0);
            } else {
                if (i2 != 2) {
                    i = 0;
                } else {
                    i = Integer.MAX_VALUE;
                }
                i4cVar4.mute_until = i;
            }
        }
        long j3 = d.getLong("sound_document_id_" + r(j, j2, false), 0L);
        String string = d.getString("sound_path_" + r(j, j2, false), null);
        i4c i4cVar5 = tLMethod.settings;
        i4cVar5.flags = i4cVar5.flags | 8;
        if (j3 != 0) {
            ?? tLObject = new TLObject();
            tLObject.id = j3;
            tLMethod.settings.sound = tLObject;
        } else if (string != null) {
            if (string.equalsIgnoreCase("NoSound")) {
                tLMethod.settings.sound = new TLObject();
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.title = d.getString("sound_" + r(j, j2, false), null);
                tLObject2.data = string;
                tLMethod.settings.sound = tLObject2;
            }
        } else {
            i4cVar5.sound = new TLObject();
        }
        if (j2 != 0 && j != getUserConfig().e()) {
            ?? tLObject3 = new TLObject();
            tLObject3.peer = getMessagesController().n1(j);
            tLObject3.top_msg_id = (int) j2;
            tLMethod.peer = tLObject3;
            vu7Var = this;
        } else {
            vu7Var = this;
            int i3 = vu7Var.currentAccount;
            if (j < 0 && gd2.Y(gg7.w1(i3).O0(Long.valueOf(-j)))) {
                ?? tLObject4 = new TLObject();
                tLObject4.community = vu7Var.getMessagesController().j1(-j);
                tLMethod.peer = tLObject4;
            } else {
                ?? tLObject5 = new TLObject();
                tLObject5.peer = vu7Var.getMessagesController().n1(j);
                tLMethod.peer = tLObject5;
            }
        }
        vu7Var.getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2));
    }

    public final void h(int i) {
        String str;
        String str2;
        String str3;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                SharedPreferences d = getAccountInstance().d();
                SharedPreferences.Editor edit = d.edit();
                if (i == 2) {
                    str = "channels";
                } else if (i == 0) {
                    str = "groups";
                } else if (i == 3) {
                    str = "stories";
                } else if (i != 4 && i != 5) {
                    str = "private";
                } else {
                    str = "reactions";
                }
                String string = d.getString(str, null);
                if (string != null) {
                    edit.remove(str).remove(str.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string);
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                    if (n21.a) {
                        qe4.b("delete channel global internal ".concat(string));
                    }
                }
                if (i == 2) {
                    str2 = "channels_ia";
                } else if (i == 0) {
                    str2 = "groups_ia";
                } else if (i == 3) {
                    str2 = "stories_ia";
                } else if (i != 4 && i != 5) {
                    str2 = "private_ia";
                } else {
                    str2 = "reactions_ia";
                }
                String string2 = d.getString(str2, null);
                if (string2 != null) {
                    edit.remove(str2).remove(str2.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string2);
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                    }
                    if (n21.a) {
                        qe4.b("delete channel global internal ".concat(string2));
                    }
                }
                if (i == 2) {
                    str3 = "overwrite_channel";
                } else if (i == 0) {
                    str3 = "overwrite_group";
                } else if (i == 3) {
                    str3 = "overwrite_stories";
                } else if (i != 4 && i != 5) {
                    str3 = "overwrite_private";
                } else {
                    str3 = "overwrite_reactions";
                }
                edit.remove(str3);
                edit.commit();
            } catch (Exception e3) {
                qe4.g(e3, true);
            }
        }
    }

    public final void h0() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            for (Pair pair : ((uu7) arrayList.get(i)).c.values()) {
                j = Math.min(j, ((Long) pair.second).longValue());
            }
            i++;
        }
        tq3 tq3Var = o0;
        ju7 ju7Var = this.m0;
        tq3Var.a(ju7Var);
        long currentTimeMillis = j - System.currentTimeMillis();
        if (j != Long.MAX_VALUE) {
            tq3Var.c(ju7Var, Math.max(0L, currentTimeMillis));
        }
    }

    public final void i(long j, long j2) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                SharedPreferences d = getAccountInstance().d();
                SharedPreferences.Editor edit = d.edit();
                String str = "org.telegram.key" + j;
                if (j2 != 0) {
                    str = str + ".topic" + j2;
                }
                String string = d.getString(str, null);
                if (string != null) {
                    edit.remove(str).remove(str.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string);
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                    if (n21.a) {
                        qe4.b("delete channel internal ".concat(string));
                    }
                }
                String str2 = "org.telegram.keyia" + j;
                String string2 = d.getString(str2, null);
                if (string2 != null) {
                    edit.remove(str2).remove(str2.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string2);
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                    }
                    if (n21.a) {
                        qe4.b("delete channel internal ".concat(string2));
                    }
                }
                edit.commit();
            } catch (Exception e3) {
                qe4.g(e3, true);
            }
        }
    }

    public final java.lang.String i0(long r45, long r47, java.lang.String r49, long[] r50, int r51, android.net.Uri r52, int r53, boolean r54, boolean r55, boolean r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu7.i0(long, long, java.lang.String, long[], int, android.net.Uri, int, boolean, boolean, boolean, int):java.lang.String");
    }

    public final void j() {
        bm6 bm6Var = this.h;
        qe4.b("NotificationsController dismissNotification");
        try {
            p0.b(this.h0, null);
            this.a.clear();
            this.c.b();
            this.n.b();
            for (int i = 0; i < bm6Var.m(); i++) {
                if (!this.y.contains(Long.valueOf(bm6Var.j(i)))) {
                    p0.b(((Integer) bm6Var.n(i)).intValue(), null);
                }
            }
            bm6Var.b();
            pm.h3(new uj6((byte) 10));
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final int p(long j, long j2) {
        int c = this.k0.c(-1, j, j2, "notify2_");
        if (c == 3 && this.k0.c(0, j, j2, "notifyuntil_") >= getConnectionsManager().getCurrentTime()) {
            return 2;
        }
        return c;
    }

    public final java.lang.String s(defpackage.z77 r31, java.lang.String[] r32, boolean[] r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu7.s(z77, java.lang.String[], boolean[]):java.lang.String");
    }

    public final java.lang.String t(defpackage.z77 r30, boolean[] r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu7.t(z77, boolean[]):java.lang.String");
    }

    public final String u(iqb iqbVar) {
        if (iqbVar == null) {
            return null;
        }
        if (iqbVar.monoforum) {
            return xq4.i(this.currentAccount, iqbVar, false);
        }
        return iqbVar.title;
    }

    public final int v() {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (zhf.h(i2).o() && (oia.M0 || zhf.w0 == i2)) {
                vu7 o = o(i2);
                if (o.V) {
                    boolean z = o.X;
                    boolean z2 = o.W;
                    if (z) {
                        if (z2) {
                            try {
                                ArrayList arrayList = new ArrayList(gg7.w1(i2).y);
                                int size = arrayList.size();
                                for (int i3 = 0; i3 < size; i3++) {
                                    qub qubVar = (qub) arrayList.get(i3);
                                    if (qubVar != null && nth.y(qubVar.id)) {
                                        iqb O0 = getMessagesController().O0(Long.valueOf(-qubVar.id));
                                        if (!gd2.r0(O0)) {
                                            if (gd2.Y(O0)) {
                                            }
                                        }
                                    }
                                    if (qubVar != null) {
                                        i += gg7.w1(i2).X0(qubVar);
                                    }
                                }
                            } catch (Exception e) {
                                qe4.g(e, true);
                            }
                        } else {
                            i += o.M;
                        }
                    } else if (z2) {
                        try {
                            int size2 = gg7.w1(i2).y.size();
                            for (int i4 = 0; i4 < size2; i4++) {
                                qub qubVar2 = (qub) gg7.w1(i2).y.get(i4);
                                if (nth.y(qubVar2.id)) {
                                    iqb O02 = getMessagesController().O0(Long.valueOf(-qubVar2.id));
                                    if (!gd2.r0(O02)) {
                                        if (gd2.Y(O02)) {
                                        }
                                    }
                                }
                                if (gg7.w1(i2).X0(qubVar2) != 0) {
                                    i++;
                                }
                            }
                        } catch (Exception e2) {
                            qe4.g(e2, false);
                        }
                    } else {
                        i += o.f.m();
                    }
                }
            }
        }
        return i;
    }

    public final boolean w(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (z77.E0(((z77) arrayList.get(i)).k) == j) {
                return true;
            }
            i++;
        }
    }

    public final boolean x() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return false;
            }
            z77 z77Var = (z77) arrayList.get(i);
            long E0 = z77.E0(z77Var.k);
            if (!z77Var.I) {
                fac facVar = z77Var.k;
                if ((!facVar.mentioned || !(facVar.action instanceof scc)) && !nth.B(E0) && ((z77Var.k.peer_id.channel_id == 0 || z77Var.N4()) && E0 != 489000 && E0 != 489001)) {
                    return true;
                }
            }
            i++;
        }
    }

    public final boolean y(int i) {
        if (i == 4) {
            return getAccountInstance().d().getBoolean("EnableReactionsMessages", true);
        }
        if (i == 5) {
            return getAccountInstance().d().getBoolean("EnableReactionsStories", true);
        }
        if (i == 3) {
            return getAccountInstance().d().getBoolean("EnableAllStories", true);
        }
        if (getAccountInstance().d().getInt(l(i), 0) < getConnectionsManager().getCurrentTime()) {
            return true;
        }
        return false;
    }

    public final boolean z(long j) {
        return A(j, null, false, false);
    }
}
