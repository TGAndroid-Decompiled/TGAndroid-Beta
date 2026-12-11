package org.telegram.messenger;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Environment;
import android.os.Looper;
import android.os.PowerManager;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Property;
import android.util.SparseArray;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.Timer;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public class MediaController implements AudioManager.OnAudioFocusChangeListener, nu7, SensorEventListener {
    public static final ConcurrentHashMap J1 = new ConcurrentHashMap();
    public static volatile MediaController K1;
    public static long L1;
    public static boolean M1;
    public boolean A1;
    public boolean B0;
    public t30 B1;
    public boolean C0;
    public mx6 C1;
    public wt6 D0;
    public float D1;
    public byte E;
    public o10 E0;
    public ValueAnimator E1;
    public int F;
    public tnc F0;
    public int G;
    public boolean G0;
    public ow G1;
    public long H;
    public TextureView H0;
    public boolean H1;
    public wv9 I0;
    public yt6 I1;
    public boolean J;
    public ImageView J0;
    public boolean K;
    public LaunchActivity K0;
    public ViewGroup L0;
    public boolean M;
    public fy M0;
    public boolean N;
    public boolean N0;
    public boolean O;
    public FrameLayout O0;
    public boolean P;
    public float P0;
    public boolean Q;
    public boolean Q0;
    public float R;
    public gi7 R0;
    public byte V;
    public int V0;
    public boolean W;
    public boolean W0;
    public boolean X;
    public boolean Y0;
    public boolean Z;
    public long Z0;
    public int a1;
    public au6 b0;
    public long b1;
    public SensorManager c;
    public PowerManager.WakeLock d;
    public Sensor e;
    public boolean e0;
    public TLRPC.TL_document e1;
    public Sensor f;
    public ArrayList f0;
    public SparseArray g0;
    public int g1;
    public Sensor h;
    public File h1;
    public long i1;
    public long j1;
    public long k1;
    public long l1;
    public boolean m0;
    public pc7 m1;
    public Sensor n;
    public int n0;
    public ca7 n1;
    public String o0;
    public ca7 o1;
    public long p0;
    public TL_stories.StoryItem p1;
    public tca q1;
    public boolean r;
    public hw1 s;
    public byte s1;
    public boolean t1;
    public float u0;
    public int u1;
    public ca7 v0;
    public boolean v1;
    public boolean w;
    public ca7 w0;
    public b40 w1;
    public long x;
    public tt6 x0;
    public ys6 x1;
    public int y;
    public boolean y0;
    public boolean y1;
    public boolean z1;
    public final h10 a = new h10(this, (byte) 1);
    public final Object b = new Object();
    public long I = 0;
    public float L = -100.0f;
    public final float[] S = new float[3];
    public final float[] T = new float[3];
    public final float[] U = new float[3];
    public byte Y = 0;
    public final ArrayList a0 = new ArrayList();
    public final ArrayList c0 = new ArrayList();
    public final HashMap d0 = new HashMap();
    public boolean h0 = false;
    public boolean i0 = false;
    public tnc j0 = null;
    public tnc k0 = null;
    public int l0 = 0;
    public float q0 = 1.0f;
    public float r0 = 1.0f;
    public float s0 = 1.0f;
    public float t0 = 1.0f;
    public Timer z0 = null;
    public final Object A0 = new Object();
    public final ArrayList S0 = new ArrayList();
    public final HashMap T0 = new HashMap();
    public final ArrayList U0 = new ArrayList();
    public final boolean[] X0 = {false, false};
    public final int[] c1 = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    public final gt6 d1 = new gt6(this);
    public int f1 = -1;
    public final Object r1 = new Object();
    public final kf0 F1 = new kf0(this, (byte) 8);

    public MediaController() {
        Utilities.e.b(new xs6(this, (byte) 0));
        am.f3(new xs6(this, (byte) 1));
    }

    public static int B(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            lf4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            lf4.g(th, true);
        }
        return i;
    }

    public static boolean G(Uri uri) {
        InputStream inputStream = null;
        try {
            try {
                try {
                    inputStream = a.b.getContentResolver().openInputStream(uri);
                    byte[] bArr = new byte[3];
                    if (inputStream.read(bArr, 0, 3) == 3) {
                        if (new String(bArr).equalsIgnoreCase("gif")) {
                            try {
                                inputStream.close();
                                return true;
                            } catch (Exception e) {
                                lf4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                lf4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    lf4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void H0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = zr8.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
        byte[] bytes = "http://ns.adobe.com/xap/1.0/\u0000".getBytes("UTF-8");
        byte[] bytes2 = n.getBytes("UTF-8");
        int length = bytes.length + bytes2.length + 2;
        if (length <= 65535) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                int read = fileInputStream.read();
                int read2 = fileInputStream.read();
                if (read == 255 && read2 == 216) {
                    outputStream.write(255);
                    outputStream.write(216);
                    outputStream.write(255);
                    outputStream.write(225);
                    outputStream.write((length >> 8) & 255);
                    outputStream.write(length & 255);
                    outputStream.write(bytes);
                    outputStream.write(bytes2);
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int read3 = fileInputStream.read(bArr);
                        if (read3 > 0) {
                            if (zArr != null && zArr[0]) {
                                fileInputStream.close();
                                return;
                            }
                            outputStream.write(bArr, 0, read3);
                        } else {
                            fileInputStream.close();
                            fileInputStream = new FileInputStream(file2);
                            try {
                                byte[] bArr2 = new byte[65536];
                                while (true) {
                                    int read4 = fileInputStream.read(bArr2);
                                    if (read4 <= 0 || (zArr != null && zArr[0])) {
                                        break;
                                    }
                                    outputStream.write(bArr2, 0, read4);
                                }
                                fileInputStream.close();
                                return;
                            } finally {
                            }
                        }
                    }
                } else {
                    throw new IOException("Not a JPEG: " + file);
                }
            } finally {
            }
        } else {
            fu3.d(gp9.k(length, "XMP segment too large: "));
        }
    }

    public static boolean M(Uri uri) {
        InputStream inputStream = null;
        try {
            try {
                try {
                    inputStream = a.b.getContentResolver().openInputStream(uri);
                    byte[] bArr = new byte[12];
                    if (inputStream.read(bArr, 0, 12) == 12) {
                        String lowerCase = new String(bArr).toLowerCase();
                        if (lowerCase.startsWith("riff")) {
                            if (lowerCase.endsWith("webp")) {
                                try {
                                    inputStream.close();
                                    return true;
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                lf4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    lf4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void N() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            am.f3(new km6((byte) 3));
        } else {
            zx4.a().b(0);
        }
    }

    public static int P(int r5, int r6, int r7, int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.P(int, int, int, int, int):int");
    }

    public static void b0(String str, String str2, Context context, xkc xkcVar) {
        ce ceVar;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && context != null) {
            File file = new File(str);
            File file2 = new File(str2);
            if (file.exists() && file2.exists()) {
                if (!am.J1(Uri.fromFile(file), 0) && !am.J1(Uri.fromFile(file2), 0)) {
                    boolean[] zArr = {false};
                    boolean[] zArr2 = new boolean[1];
                    try {
                        ce ceVar2 = new ce(2, null, context);
                        ceVar2.n(jh6.M0(2131748506, null));
                        ceVar2.setCanceledOnTouchOutside(false);
                        ceVar2.setCancelable(true);
                        ceVar2.setOnCancelListener(new kp1(zArr, (byte) 3));
                        am.g3(new zs6(zArr2, ceVar2, (byte) 1), 250L);
                        ceVar = ceVar2;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        ceVar = null;
                    }
                    new Thread(new ze7(file, file2, zArr, xkcVar, ceVar, zArr2)).start();
                    return;
                }
                return;
            }
            c0(str, context, 0, null, null, xkcVar);
        }
    }

    public static void c0(java.lang.String r12, android.content.Context r13, int r14, java.lang.String r15, java.lang.String r16, defpackage.xkc r17) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.c0(java.lang.String, android.content.Context, int, java.lang.String, java.lang.String, xkc):void");
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static Uri d0(int i, File file, String str) {
        Uri contentUri;
        try {
            ContentValues contentValues = new ContentValues();
            String E = gf4.E(file);
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(E);
            if ((i == 0 || i == 1) && mimeTypeFromExtension != null) {
                if (mimeTypeFromExtension.startsWith("image")) {
                    i = 0;
                }
                if (mimeTypeFromExtension.startsWith("video")) {
                    i = 1;
                }
            }
            if (i == 0) {
                if (str == null) {
                    str = am.q0(0, E);
                }
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", mimeTypeFromExtension);
            } else if (i == 1) {
                if (str == null) {
                    str = am.q0(1, E);
                }
                contentValues.put("relative_path", new File(Environment.DIRECTORY_MOVIES, "Telegram") + File.separator);
                contentUri = MediaStore.Video.Media.getContentUri("external_primary");
                contentValues.put("_display_name", str);
            } else if (i == 2) {
                if (str == null) {
                    str = file.getName();
                }
                contentValues.put("relative_path", new File(Environment.DIRECTORY_DOWNLOADS, "Telegram") + File.separator);
                contentUri = MediaStore.Downloads.getContentUri("external_primary");
                contentValues.put("_display_name", str);
            } else {
                if (str == null) {
                    str = file.getName();
                }
                contentValues.put("relative_path", new File(Environment.DIRECTORY_MUSIC, "Telegram") + File.separator);
                contentUri = MediaStore.Audio.Media.getContentUri("external_primary");
                contentValues.put("_display_name", str);
            }
            contentValues.put("mime_type", mimeTypeFromExtension);
            Uri insert = a.b.getContentResolver().insert(contentUri, contentValues);
            if (insert != null) {
                FileInputStream fileInputStream = new FileInputStream(file);
                am.D(fileInputStream, a.b.getContentResolver().openOutputStream(insert));
                fileInputStream.close();
            }
            return insert;
        } catch (Exception e) {
            lf4.g(e, true);
            return null;
        }
    }

    public static void e0(Context context, k5 k5Var, ArrayList arrayList, sk7 sk7Var) {
        e83 e83Var;
        if (arrayList.isEmpty()) {
            return;
        }
        ?? obj = new Object();
        obj.d = new HashMap();
        obj.a = k5Var;
        obj.c = arrayList;
        obj.s = sk7Var;
        obj.w = ((ca7) arrayList.get(0)).J3();
        int i = k5Var.a;
        ru7.f(i).a(obj, ru7.a2);
        ru7.f(i).a(obj, ru7.Z1);
        ru7.f(i).a(obj, ru7.b2);
        if (PhotoViewer.r0().V0()) {
            e83Var = new e83();
        } else {
            e83Var = null;
        }
        ce ceVar = new ce(2, e83Var, context);
        obj.b = ceVar;
        ceVar.n(jh6.M0(2131748506, null));
        ceVar.setCancelable(true);
        ceVar.I = true;
        ceVar.setOnCancelListener(new lt0(obj, (byte) 13));
        am.g3(new qt6(obj, (byte) 1), 250L);
        new Thread(new qt6(obj, (byte) 2)).start();
    }

    public static native byte[] getWaveform(String str);

    public static void i0(boolean r4) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.i0(boolean):void");
    }

    public static native int isOpusFile(String str);

    public static java.lang.String p(long r15, android.net.Uri r17, java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.p(long, android.net.Uri, java.lang.String):java.lang.String");
    }

    public static File q(String str) {
        int lastIndexOf;
        File file;
        try {
            File i1 = am.i1();
            i1.mkdirs();
            if (am.J1(Uri.fromFile(i1), 0)) {
                return null;
            }
            int i = 0;
            do {
                File i12 = am.i1();
                if (i == 0) {
                    file = new File(i12, str);
                } else {
                    if (str.lastIndexOf(".") > 0) {
                        file = new File(i12, str.substring(0, lastIndexOf) + " (" + i + ")" + str.substring(lastIndexOf));
                    } else {
                        file = new File(i12, str + " (" + i + ")");
                    }
                }
                i++;
            } while (file.exists());
            return file;
        } catch (Exception e) {
            lf4.g(e, true);
            return null;
        }
    }

    public static int r(int r5, int r6, int r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.r(int, int, int, boolean):int");
    }

    public static int s(MediaExtractor mediaExtractor, boolean z) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            String string = mediaExtractor.getTrackFormat(i).getString("mime");
            if (z) {
                if (string.startsWith("audio/")) {
                    return i;
                }
            } else if (string.startsWith("video/")) {
                return i;
            }
        }
        return -5;
    }

    public static boolean u() {
        AudioDeviceInfo[] devices;
        try {
            for (AudioDeviceInfo audioDeviceInfo : pw7.p0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            lf4.g(e, true);
            return false;
        }
    }

    public static java.lang.String x(android.net.Uri r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.x(android.net.Uri):java.lang.String");
    }

    public static MediaController y() {
        MediaController mediaController;
        MediaController mediaController2 = K1;
        if (mediaController2 == null) {
            synchronized (MediaController.class) {
                mediaController = K1;
                if (mediaController == null) {
                    mediaController = new MediaController();
                    K1 = mediaController;
                }
            }
            return mediaController;
        }
        return mediaController2;
    }

    public final long A(ca7 ca7Var) {
        ca7 ca7Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && ca7Var != null && ca7Var2 != null && L(ca7Var)) {
            try {
                tnc tncVar = this.j0;
                if (tncVar != null) {
                    return tncVar.S();
                }
                tnc tncVar2 = this.F0;
                if (tncVar2 != null) {
                    return tncVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void A0(hw1 hw1Var, boolean z, boolean z2) {
        int i;
        if (this.P) {
            this.P = false;
            return;
        }
        if (z2) {
            if (this.e1 != null && !K()) {
                C0(false);
            } else {
                if (z) {
                    i = 2;
                } else {
                    i = 0;
                }
                B0(i, 0, false, false);
            }
        }
        if (this.Q && !this.P) {
            if ((this.f != null || this.n != null) && this.e != null && this.s == hw1Var) {
                this.s = null;
                this.Q = false;
                this.w = false;
                this.J = false;
                this.r = false;
                this.M = false;
                Utilities.e.b(new xs6(this, (byte) 2));
                PowerManager.WakeLock wakeLock = this.d;
                if (wakeLock != null && wakeLock.isHeld()) {
                    this.d.release();
                }
            }
        }
    }

    public final void B0(final int i, int i2, boolean z, boolean z2) {
        b40 b40Var;
        if (this.y1) {
            t30 t30Var = this.B1;
            if (t30Var != null) {
                this.B1 = null;
                if (i == 0) {
                    t(false);
                    return;
                }
                this.s1 = i;
                this.t1 = z;
                this.u1 = i2;
                this.v1 = z2;
                o(t30Var);
                return;
            } else if (this.z1) {
                if (this.s1 == 3) {
                    this.s1 = i;
                    this.t1 = z;
                    this.u1 = i2;
                    this.v1 = z2;
                    if (i == 0) {
                        b40 b40Var2 = this.w1;
                        if (b40Var2 != null) {
                            b40Var2.g = false;
                            b40Var2.b.b();
                        }
                        t(false);
                        return;
                    }
                    return;
                }
                return;
            } else if (i == 2 && (b40Var = this.w1) != null && b40Var.b()) {
                this.y0 = false;
                this.r = false;
                this.P = false;
                return;
            } else {
                ys6 ys6Var = this.x1;
                if (ys6Var != null) {
                    am.r(ys6Var);
                    this.x1 = null;
                }
                this.z1 = true;
                this.s1 = i;
                this.t1 = z;
                this.u1 = i2;
                this.v1 = z2;
                b40 b40Var3 = this.w1;
                if (b40Var3 == null) {
                    t(false);
                } else {
                    p40 p40Var = b40Var3.b;
                    if (i == 0) {
                        b40Var3.g = false;
                        p40Var.b();
                        t(false);
                    } else {
                        b40Var3.g = true;
                        p40Var.getClass();
                        p40.s();
                        int i3 = p40Var.e().a;
                        if (b40Var3.g && (i3 == 3 || i3 == 5)) {
                            b40Var3.g = false;
                            p40Var.i();
                        }
                    }
                }
                try {
                    this.L0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                final int i4 = this.g1;
                final int i5 = this.f1;
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i6;
                        ConcurrentHashMap concurrentHashMap = MediaController.J1;
                        ru7 f = ru7.f(i4);
                        Integer valueOf = Integer.valueOf(i5);
                        if (i == 2) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        f.k(ru7.p2, valueOf, Integer.valueOf(i6));
                    }
                });
                return;
            }
        }
        this.y0 = false;
        this.r = false;
        this.P = false;
    }

    public final boolean C() {
        ArrayList arrayList;
        ca7 ca7Var = this.v0;
        if (ca7Var == null || ((!ca7.R4(ca7Var.k) && !this.v0.h4()) || (arrayList = this.f0) == null || arrayList.size() <= 1 || !this.f0.contains(this.v0) || this.f0.indexOf(this.v0) >= this.f0.size() - 1)) {
            return true;
        }
        return false;
    }

    public final void C0(boolean z) {
        if (this.y1) {
            this.A1 = z;
            b40 b40Var = this.w1;
            if (b40Var != null) {
                if (b40Var.b()) {
                    X(true);
                    i0(true);
                }
                b40 b40Var2 = this.w1;
                p40 p40Var = b40Var2.b;
                p40Var.getClass();
                p40.s();
                int i = p40Var.e().a;
                if (i == 6) {
                    b40Var2.i = !b40Var2.i;
                    return;
                }
                boolean z2 = false;
                b40Var2.i = false;
                if (i == 3) {
                    b40Var2.b.o();
                } else if (i == 5) {
                    p40 p40Var2 = b40Var2.b;
                    p40Var2.getClass();
                    p40.s();
                    if (p40Var2.G == 5) {
                        p40Var2.h.b("resume requested: trim=" + p40Var2.r + ".." + p40Var2.s + ", sourceDurationMs=" + p40Var2.k());
                        p40Var2.r();
                        p40Var2.u(6);
                        n40 n40Var = p40Var2.z;
                        if (n40Var == null) {
                            p40Var2.h(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j = p40Var2.r;
                        long j2 = p40Var2.s;
                        if (j2 >= p40.t(p40Var2.p)) {
                            z2 = true;
                        }
                        p40Var2.l(1);
                        long j3 = ((j2 - j) * 48000) / 1000;
                        p40Var2.p = j3;
                        p40Var2.r = 0L;
                        p40Var2.s = p40.t(j3);
                        p40Var2.d();
                        p40Var2.h.b("resume prefix selected: source=" + n40Var.b.getName() + ", trim=" + j + ".." + j2);
                        File file = n40Var.b;
                        if (z2) {
                            j2 = -1;
                        }
                        p40Var2.w(j, j2, file);
                    }
                }
            }
        }
    }

    public final boolean D() {
        if (this.e1 != null) {
            if (K()) {
                hw1 hw1Var = this.s;
                if (hw1Var != null && this.f1 == hw1Var.getClassGuid()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean D0(int i, ArrayList arrayList) {
        boolean z;
        int size;
        ca7 ca7Var;
        int i2;
        ca7 ca7Var2;
        int i3 = this.V0;
        int i4 = 0;
        if (ConnectionsManager.getInstance(djc.t0).getConnectionState() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.V0 += i;
        if (z) {
            while (this.V0 < arrayList.size() && (i2 = this.V0) >= 0 && ((ca7Var2 = (ca7) arrayList.get(i2)) == null || !ca7Var2.z0)) {
                this.V0 += i;
            }
        }
        if (this.V0 < arrayList.size() && this.V0 >= 0) {
            return false;
        }
        if (this.V0 >= arrayList.size()) {
            size = 0;
        } else {
            size = arrayList.size() - 1;
        }
        this.V0 = size;
        if (z) {
            while (true) {
                int i5 = this.V0;
                if (i5 < 0 || i5 >= arrayList.size()) {
                    break;
                }
                int i6 = this.V0;
                if (i > 0) {
                    if (i6 > i3) {
                        break;
                    }
                    ca7Var = (ca7) arrayList.get(i6);
                    if (ca7Var == null && ca7Var.z0) {
                        break;
                    }
                    this.V0 += i;
                } else {
                    if (i6 < i3) {
                        break;
                    }
                    ca7Var = (ca7) arrayList.get(i6);
                    if (ca7Var == null) {
                    }
                    this.V0 += i;
                }
            }
            if (this.V0 >= arrayList.size() || this.V0 < 0) {
                if (this.V0 < arrayList.size()) {
                    i4 = arrayList.size() - 1;
                }
                this.V0 = i4;
            }
        }
        return true;
    }

    public final void E() {
        ImageView imageView = this.J0;
        if (imageView != null) {
            am.E2(imageView);
            this.J0.setImageDrawable(null);
            this.J0 = null;
        }
    }

    public final void E0() {
        ca7 ca7Var = this.v0;
        if (ca7Var != null && H() && this.i0 && (ca7.R4(ca7Var.k) || ca7Var.J3())) {
            R(ca7Var);
        }
        this.i0 = false;
    }

    public final boolean F() {
        if (this.x1 == null) {
            b40 b40Var = this.w1;
            if (b40Var != null) {
                p40 p40Var = b40Var.b;
                p40Var.getClass();
                p40.s();
                int i = p40Var.e().a;
                if (i != 2 && i != 3 && i != 6) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void F0(File file, long j, byte[] bArr) {
        TLRPC.TL_document tL_document = this.e1;
        if (tL_document == null) {
            return;
        }
        tL_document.date = ConnectionsManager.getInstance(this.g1).getCurrentTime();
        this.e1.size = (int) file.length();
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
        tL_documentAttributeAudio.voice = true;
        tL_documentAttributeAudio.waveform = bArr;
        if (bArr != null) {
            tL_documentAttributeAudio.flags |= 4;
        }
        tL_documentAttributeAudio.duration = j / 1000.0d;
        this.e1.attributes.clear();
        this.e1.attributes.add(tL_documentAttributeAudio);
    }

    public final void G0(ca7 ca7Var, int[] iArr, boolean z, boolean z2, int i) {
        ca7 ca7Var2;
        if (this.F0 != null) {
            if (i != 4 && i != 1) {
                try {
                    this.K0.getWindow().addFlags(128);
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            } else {
                try {
                    this.K0.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
            }
            gt6 gt6Var = this.d1;
            if (i == 3) {
                this.G0 = true;
                ca7 ca7Var3 = this.v0;
                if (ca7Var3 != null && (ca7.L4(ca7Var3.k) || this.v0.h4())) {
                    am.r(gt6Var);
                    gf4.H(ca7Var.K1).b0(this.v0.F0(), true, false);
                }
                this.Q0 = true;
            } else if (i == 2) {
                if (z2 && (ca7Var2 = this.v0) != null) {
                    if (ca7.L4(ca7Var2.k) || this.v0.h4()) {
                        if (this.G0) {
                            gt6Var.run();
                        } else {
                            am.g3(gt6Var, 1000L);
                        }
                    }
                }
            } else if (this.F0.c0() && i == 4) {
                ca7 ca7Var4 = this.v0;
                if (ca7Var4 != null && ca7.L4(ca7Var4.k) && !z && (iArr == null || iArr[0] < 4)) {
                    this.F0.o0(0L);
                    if (iArr != null) {
                        iArr[0] = iArr[0] + 1;
                    }
                } else if (!Z()) {
                    l(true, C(), true, false);
                }
            }
        }
    }

    public final boolean H() {
        if (!this.h0 && !this.B0) {
            return false;
        }
        return true;
    }

    public final boolean I(ca7 ca7Var) {
        ca7 ca7Var2;
        boolean z;
        if (ca7Var == null || !ca7Var.j2) {
            if ((this.j0 != null || this.F0 != null) && ca7Var != null && (ca7Var2 = this.v0) != null) {
                long j = ca7Var2.T;
                if (j != 0 && j == ca7Var.T) {
                    z = this.B0;
                } else if (L(ca7Var)) {
                    z = this.B0;
                } else {
                    return false;
                }
                return !z;
            }
            return false;
        }
        return false;
    }

    public final boolean J() {
        if (this.x1 == null && this.e1 == null) {
            return false;
        }
        return true;
    }

    public final boolean K() {
        b40 b40Var;
        if (this.y1 && (b40Var = this.w1) != null && b40Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean L(ca7 ca7Var) {
        boolean z;
        boolean z2;
        ca7 ca7Var2 = this.v0;
        if (ca7Var2 != null && ca7.B0(ca7Var2.k) == ca7.B0(ca7Var.k) && this.v0.f1() == ca7Var.f1()) {
            if (this.v0.T == 0) {
                z = true;
            } else {
                z = false;
            }
            if (ca7Var.T == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                return true;
            }
        }
        return false;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.O():void");
    }

    public final boolean Q(ca7 ca7Var, boolean z) {
        if ((this.j0 != null || this.F0 != null) && ca7Var != null && this.v0 != null && L(ca7Var)) {
            z0();
            try {
                if (this.j0 != null) {
                    if (z && !fp.w() && !ca7.R4(this.v0.k) && this.v0.M0() * (1.0f - this.v0.b0) > 1.0d && LaunchActivity.H1) {
                        ValueAnimator valueAnimator = this.E1;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            this.E1.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        this.E1 = ofFloat;
                        ofFloat.addUpdateListener(this.F1);
                        this.E1.setDuration(300L);
                        this.E1.addListener(new ax4(this, (byte) 22));
                        this.E1.start();
                    } else {
                        this.j0.f0();
                    }
                } else {
                    tnc tncVar = this.F0;
                    if (tncVar != null) {
                        tncVar.f0();
                    }
                }
                this.h0 = true;
                ru7.f(this.v0.K1).k(ru7.i2, Integer.valueOf(this.v0.f1()));
                try {
                    fp.b(1);
                    if (!this.H1) {
                        if (jj2.x().A()) {
                            jj2.x().N(w());
                        }
                        fp.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                lf4.g(e2, true);
                this.h0 = false;
            }
        }
        return false;
    }

    public final boolean R(final defpackage.ca7 r44) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.R(ca7):boolean");
    }

    public final void S(int i) {
        int i2 = this.V0;
        if (i2 >= 0) {
            ArrayList arrayList = this.S0;
            if (i2 < arrayList.size()) {
                this.V0 = i;
                this.C0 = true;
                ca7 ca7Var = (ca7) arrayList.get(i);
                if (this.v0 != null && !L(ca7Var)) {
                    this.v0.I5();
                }
                R(ca7Var);
            }
        }
    }

    public final void T(boolean z) {
        ArrayList arrayList;
        boolean z2;
        int i;
        int i2;
        if (uma.I0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (z && (((i2 = uma.N0) == 2 || (i2 == 1 && arrayList.size() == 1)) && !this.W0)) {
            l(false, false, false, false);
            int i3 = this.V0;
            if (i3 >= 0 && i3 < arrayList.size()) {
                ca7 ca7Var = (ca7) arrayList.get(this.V0);
                ca7Var.b0 = 0.0f;
                ca7Var.i0 = 0;
                R(ca7Var);
                return;
            }
            return;
        }
        if (this.R0 != null) {
            if (!uma.J0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = uma.J0;
        }
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        if (D0(i, arrayList) && z && uma.N0 == 0 && !this.W0) {
            if (this.j0 == null) {
                if (this.F0 != null) {
                    E();
                    this.M0 = null;
                    this.O0 = null;
                    this.Q0 = false;
                    this.H0 = null;
                    this.F0.l0();
                    this.F0 = null;
                    try {
                        this.K0.getWindow().clearFlags(128);
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                    am.r(this.d1);
                    gf4.H(this.v0.K1).b0(this.v0.F0(), true, false);
                } else {
                    return;
                }
            } else {
                tt6 tt6Var = this.x0;
                if (tt6Var != null) {
                    tt6Var.a();
                    this.x0 = null;
                }
                try {
                    this.j0.l0();
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
                this.j0 = null;
                jwb.N1(this.v0);
            }
            z0();
            this.h0 = true;
            ca7 ca7Var2 = this.v0;
            ca7Var2.b0 = 0.0f;
            ca7Var2.i0 = 0;
            ru7.f(ca7Var2.K1).k(ru7.g2, Integer.valueOf(this.v0.f1()), 0);
            ru7.f(this.v0.K1).k(ru7.i2, Integer.valueOf(this.v0.f1()));
            return;
        }
        int i4 = this.V0;
        if (i4 >= 0 && i4 < arrayList.size()) {
            ca7 ca7Var3 = this.v0;
            if (ca7Var3 != null) {
                ca7Var3.I5();
            }
            this.C0 = true;
            R((ca7) arrayList.get(this.V0));
        }
    }

    public final void U() {
        ArrayList arrayList;
        int i;
        boolean z;
        int i2;
        if (uma.I0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (!arrayList.isEmpty() && (i = this.V0) >= 0 && i < arrayList.size()) {
            ca7 ca7Var = (ca7) arrayList.get(this.V0);
            if (ca7Var.i0 > 10) {
                g0(ca7Var, 0.0f);
                return;
            }
            if (this.R0 != null) {
                if (!uma.J0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = uma.J0;
            }
            if (z) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            D0(i2, arrayList);
            if (this.V0 < arrayList.size()) {
                this.C0 = true;
                R((ca7) arrayList.get(this.V0));
            }
        }
    }

    public final void V(boolean z) {
        tca tcaVar;
        long j;
        if (D()) {
            C0(false);
        } else if (z) {
            int currentAccount = this.s.getCurrentAccount();
            long a = this.s.a();
            hw1 hw1Var = this.s;
            ca7 ca7Var = hw1Var.m4;
            int classGuid = hw1Var.getClassGuid();
            hw1 hw1Var2 = this.s;
            pc7 pc7Var = null;
            if (hw1Var2 != null) {
                tcaVar = hw1Var2.Y6();
            } else {
                tcaVar = null;
            }
            hw1 hw1Var3 = this.s;
            if (hw1Var3 != null) {
                j = hw1Var3.k7();
            } else {
                j = 0;
            }
            hw1 hw1Var4 = this.s;
            if (hw1Var4 != null) {
                pc7Var = hw1Var4.y5;
            }
            x0(currentAccount, a, null, ca7Var, null, classGuid, false, tcaVar, j, pc7Var);
        } else if (this.e1 != null && !D()) {
        } else {
            B0(2, 0, false, false);
        }
    }

    public final boolean W() {
        t30 t30Var = this.B1;
        if (t30Var != null) {
            File file = (File) t30Var.b;
            Set set = b80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                b80.a.remove(absolutePath);
            }
            file.delete();
            Y();
            return true;
        }
        b40 b40Var = this.w1;
        if (b40Var != null && b40Var.b()) {
            this.w1 = null;
            if (!b40Var.a()) {
                b40Var.b.q();
                b40Var.h = true;
            }
            Y();
            return true;
        }
        return false;
    }

    public final void X(boolean z) {
        boolean z2 = this.W;
        h10 h10Var = this.a;
        if (z) {
            if (!z2 && uma.A0 && pw7.p0.requestAudioFocus(h10Var, 3, 2) == 1) {
                this.W = true;
            }
        } else if (z2) {
            pw7.p0.abandonAudioFocus(h10Var);
            this.W = false;
        }
    }

    public final void Y() {
        this.e1 = null;
        this.h1 = null;
        this.y1 = false;
        this.z1 = false;
        this.A1 = false;
        this.B1 = null;
        this.C1 = null;
        this.s1 = (byte) 0;
    }

    public final boolean Z() {
        ArrayList arrayList;
        int i;
        ca7 ca7Var;
        yt6 yt6Var = this.I1;
        if (yt6Var != null) {
            ca7 ca7Var2 = yt6Var.a;
            this.I1 = null;
            if (uma.I0) {
                arrayList = this.U0;
            } else {
                arrayList = this.S0;
            }
            if (arrayList != null && (i = this.V0) >= 0 && i < arrayList.size() && (ca7Var = (ca7) arrayList.get(this.V0)) != null && ca7.B0(ca7Var.k) == ca7.B0(ca7Var2.k) && ca7Var.f1() == ca7Var2.f1()) {
                this.C0 = false;
                float f = yt6Var.b;
                ca7Var.c0 = f;
                ca7Var.b0 = f;
                ca7Var.d0 = yt6Var.c;
                ca7Var.i0 = yt6Var.d;
                R(ca7Var);
                Q(ca7Var, false);
                return true;
            }
        }
        return false;
    }

    public final void a() {
        ca7 ca7Var;
        ArrayList arrayList = this.S0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            ArrayList arrayList3 = this.U0;
            arrayList3.clear();
            int i = this.V0;
            if (i >= 0 && i < arrayList.size()) {
                ca7Var = (ca7) arrayList.get(this.V0);
                arrayList2.remove(this.V0);
            } else {
                ca7Var = null;
            }
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                int nextInt = Utilities.b.nextInt(arrayList2.size());
                arrayList3.add((ca7) arrayList2.get(nextInt));
                arrayList2.remove(nextInt);
            }
            if (ca7Var != null) {
                arrayList3.add(ca7Var);
                this.V0 = arrayList3.size() - 1;
            }
        }
    }

    public final void a0() {
        ca7 ca7Var;
        tnc tncVar = this.j0;
        if (tncVar != null && (ca7Var = this.v0) != null && !this.h0) {
            if (tncVar.d != null && tncVar.M == 2) {
                l(false, false, false, false);
                R(ca7Var);
                return;
            }
            tncVar.g0();
        }
    }

    public final boolean b() {
        ca7 ca7Var = this.v0;
        if (ca7Var != null) {
            if ((ca7Var.J3() || ca7.R4(this.v0.k) || this.v0.h4()) && !this.v0.S4() && !this.v0.g4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c(ca7 ca7Var) {
        if (ca7Var != null && !this.c0.isEmpty()) {
            for (int i = 0; i < this.c0.size(); i++) {
                au6 au6Var = (au6) this.c0.get(i);
                ca7 ca7Var2 = au6Var.a;
                if (ca7Var2.T(ca7Var) && ca7Var2.K1 == ca7Var.K1) {
                    if (i == 0) {
                        synchronized (this.b) {
                            au6Var.b.V = true;
                        }
                        return;
                    }
                    this.a0.remove((au6) this.c0.remove(i));
                    e(true);
                    return;
                }
            }
        }
    }

    public final void d(ca7 ca7Var) {
        byte b;
        int i;
        int requestAudioFocus;
        if (!ca7.R4(ca7Var.k) && !ca7Var.h4()) {
            b = 1;
        } else if (this.M) {
            b = 3;
        } else {
            b = 2;
        }
        if (this.V != b) {
            this.V = b;
            if (b == 3) {
                requestAudioFocus = pw7.p0.requestAudioFocus(this, 0, 1);
            } else {
                AudioManager audioManager = pw7.p0;
                if (b == 2 && !uma.B0) {
                    i = 3;
                } else {
                    i = 1;
                }
                requestAudioFocus = audioManager.requestAudioFocus(this, 3, i);
            }
            if (requestAudioFocus == 1) {
                this.Y = (byte) 2;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gi7 gi7Var;
        ca7 ca7Var;
        ArrayList arrayList;
        char c;
        int indexOf;
        int i3 = 0;
        if (i != ru7.a2 && i != ru7.T1) {
            if (i == ru7.v) {
                if (!((Boolean) objArr[2]).booleanValue()) {
                    long longValue = ((Long) objArr[1]).longValue();
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    ca7 ca7Var2 = this.v0;
                    if (ca7Var2 != null && longValue == ca7Var2.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(ca7Var2.f1()))) {
                        l(true, true, false, false);
                    }
                    ArrayList arrayList3 = this.f0;
                    if (arrayList3 != null && !arrayList3.isEmpty() && longValue == ((ca7) this.f0.get(0)).k.peer_id.channel_id) {
                        while (i3 < arrayList2.size()) {
                            Integer num = (Integer) arrayList2.get(i3);
                            ca7 ca7Var3 = (ca7) this.g0.get(num.intValue());
                            this.g0.remove(num.intValue());
                            if (ca7Var3 != null) {
                                this.f0.remove(ca7Var3);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == ru7.g0) {
                long longValue2 = ((Long) objArr[0]).longValue();
                ca7 ca7Var4 = this.v0;
                if (ca7Var4 != null && ca7.B0(ca7Var4.k) == longValue2) {
                    l(false, true, false, false);
                    return;
                }
                return;
            } else {
                int i4 = ru7.M0;
                int[] iArr = this.c1;
                HashMap hashMap = this.T0;
                ArrayList arrayList4 = this.S0;
                if (i == i4) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    long longValue4 = ((Long) objArr[3]).longValue();
                    ca7 ca7Var5 = this.v0;
                    if (ca7Var5 != null && ca7Var5.J3() && ca7.B0(this.v0.k) == longValue3 && this.b1 == longValue4 && !this.v0.r1) {
                        arrayList4.addAll(0, (ArrayList) objArr[1]);
                        arrayList4.addAll((ArrayList) objArr[2]);
                        int size = arrayList4.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            ca7 ca7Var6 = (ca7) arrayList4.get(i5);
                            hashMap.put(Integer.valueOf(ca7Var6.f1()), ca7Var6);
                            iArr[0] = Math.min(iArr[0], ca7Var6.f1());
                        }
                        t0();
                        if (uma.I0) {
                            a();
                        } else {
                            ca7 ca7Var7 = this.v0;
                            if (ca7Var7 != null && (indexOf = arrayList4.indexOf(ca7Var7)) >= 0) {
                                this.V0 = indexOf;
                            }
                        }
                        this.a1 = ConnectionsManager.generateClassGuid();
                        return;
                    }
                    return;
                }
                int i6 = ru7.X;
                int i7 = ru7.N0;
                if (i == i6) {
                    if (((Integer) objArr[3]).intValue() == this.a1 && this.v0 != null) {
                        long longValue5 = ((Long) objArr[0]).longValue();
                        ((Integer) objArr[4]).getClass();
                        ArrayList arrayList5 = (ArrayList) objArr[2];
                        if (longValue5 == this.Z0) {
                            c = 1;
                        } else {
                            c = 0;
                        }
                        if (!arrayList5.isEmpty()) {
                            this.X0[c] = ((Boolean) objArr[5]).booleanValue();
                        }
                        int i8 = 0;
                        for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                            ca7 ca7Var8 = (ca7) arrayList5.get(i9);
                            if (!ca7Var8.S4() && !hashMap.containsKey(Integer.valueOf(ca7Var8.f1()))) {
                                i8++;
                                arrayList4.add(0, ca7Var8);
                                hashMap.put(Integer.valueOf(ca7Var8.f1()), ca7Var8);
                                iArr[c] = Math.min(iArr[c], ca7Var8.f1());
                            }
                        }
                        t0();
                        int indexOf2 = arrayList4.indexOf(this.v0);
                        if (indexOf2 >= 0) {
                            this.V0 = indexOf2;
                        }
                        this.Y0 = false;
                        if (uma.I0) {
                            a();
                        }
                        if (i8 != 0) {
                            ru7.f(this.v0.K1).k(i7, Integer.valueOf(i8));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    if (!((Boolean) objArr[2]).booleanValue() && (arrayList = this.f0) != null && !arrayList.isEmpty() && ((Long) objArr[0]).longValue() == ca7.B0(((ca7) this.f0.get(0)).k)) {
                        ArrayList arrayList6 = (ArrayList) objArr[1];
                        while (i3 < arrayList6.size()) {
                            ca7 ca7Var9 = (ca7) arrayList6.get(i3);
                            if ((ca7.R4(ca7Var9.k) || ca7Var9.h4()) && !ca7Var9.S4() && !ca7Var9.g4() && (!this.e0 || (ca7Var9.k.media_unread && !ca7Var9.O3()))) {
                                this.f0.add(ca7Var9);
                                this.g0.put(ca7Var9.f1(), ca7Var9);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                } else if (i == ru7.M4) {
                    tnc tncVar = (tnc) objArr[0];
                    if (this.F0 != tncVar && this.j0 != tncVar) {
                        ca7 ca7Var10 = this.v0;
                        if (ca7Var10 != null && I(ca7Var10) && !H() && (ca7Var10.J3() || ca7.R4(ca7Var10.k))) {
                            this.i0 = true;
                        }
                        Q(ca7Var10, true);
                        return;
                    }
                    return;
                } else if (i == ru7.X3 && (gi7Var = this.R0) != null && objArr[0] == gi7Var) {
                    int size2 = gi7Var.c.size() - arrayList4.size();
                    arrayList4.clear();
                    arrayList4.addAll(this.R0.c);
                    t0();
                    if (uma.I0) {
                        a();
                    } else {
                        ca7 ca7Var11 = this.v0;
                        if (ca7Var11 != null) {
                            int indexOf3 = arrayList4.indexOf(ca7Var11);
                            if (indexOf3 >= 0) {
                                this.V0 = indexOf3;
                            } else {
                                int i10 = this.V0;
                                if (i10 < 0 || i10 >= arrayList4.size()) {
                                    this.V0 = 0;
                                }
                                if (arrayList4.size() == 0) {
                                    j();
                                } else {
                                    R((ca7) arrayList4.get(0));
                                }
                            }
                        }
                    }
                    if (size2 != 0 && (ca7Var = this.v0) != null) {
                        ru7.f(ca7Var.K1).k(i7, Integer.valueOf(size2));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
        }
        String str = (String) objArr[0];
        ca7 ca7Var12 = this.v0;
        if (ca7Var12 != null && ca7Var12.K1 == i2 && gf4.s(null, ca7Var12.F0()).equals(str)) {
            if (this.B0) {
                this.C0 = true;
                R(this.v0);
            } else if (this.E0 == null) {
                try {
                    gf4.H(djc.t0);
                    this.E0 = o10.a(gf4.O(this.v0.k, false, true));
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
        }
    }

    public final void e(boolean z) {
        au6 au6Var;
        if (!this.a0.isEmpty()) {
            au6Var = (au6) this.a0.get(0);
            this.b0 = au6Var;
        } else {
            au6Var = null;
            this.b0 = null;
        }
        if (au6Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, VideoEncodingService.class));
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            } else if (z) {
                au6 au6Var2 = y().b0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != au6Var2) {
                    if (au6Var2 != null) {
                        videoEncodingService.a(au6Var2);
                    } else {
                        videoEncodingService.stopSelf();
                    }
                }
            }
        }
    }

    public final void f(int i) {
        ArrayList arrayList;
        boolean z;
        int i2;
        File O;
        us3 q = us3.q(i);
        int e = a.e();
        int i3 = 2;
        if (e == 1) {
            if (!q.O.g || !q.p().d) {
                return;
            }
        } else if (e == 2) {
            if (!q.P.g || !q.o().d) {
                return;
            }
        } else if (!q.N.g || !q.n().d) {
            return;
        }
        if (uma.I0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (arrayList != null && arrayList.size() >= 2) {
            if (this.R0 != null) {
                if (!uma.J0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = uma.J0;
            }
            int i4 = this.V0;
            if (z) {
                i2 = i4 + 1;
                if (i2 >= arrayList.size()) {
                    i2 = 0;
                }
            } else {
                i2 = i4 - 1;
                if (i2 < 0) {
                    i2 = arrayList.size() - 1;
                }
            }
            if (i2 >= 0 && i2 < arrayList.size()) {
                ca7 ca7Var = (ca7) arrayList.get(i2);
                File file = null;
                if (!TextUtils.isEmpty(ca7Var.k.attachPath)) {
                    File file2 = new File(ca7Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    gf4.H(i);
                    O = gf4.O(ca7Var.k, false, true);
                }
                O.exists();
                if (O != file && !O.exists() && ca7Var.J3()) {
                    gf4 H = gf4.H(i);
                    TLRPC.Document F0 = ca7Var.F0();
                    if (!ca7.T5(ca7Var.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, ca7Var, 0, i3);
                }
            }
        }
    }

    public final boolean f0(ca7 ca7Var, boolean z, boolean z2, boolean z3) {
        wmc wmcVar;
        if (ca7Var != null) {
            wmcVar = ca7Var.r0;
        } else {
            wmcVar = null;
        }
        if (ca7Var != null && wmcVar != null) {
            ArrayList arrayList = this.c0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(ca7Var.k.attachPath).delete();
                }
            }
            ?? obj = new Object();
            obj.a = ca7Var;
            obj.c = ca7Var.K1;
            obj.b = wmcVar;
            obj.d = z3;
            arrayList.add(obj);
            if (z2) {
                this.a0.add(obj);
                e(false);
            }
            if (arrayList.size() == 1) {
                y0();
            }
            return true;
        }
        return false;
    }

    public final void g(int i) {
        File O;
        ArrayList arrayList = this.f0;
        if (arrayList != null) {
            int i2 = 2;
            if (arrayList.size() >= 2) {
                ca7 ca7Var = (ca7) this.f0.get(1);
                String str = ca7Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(ca7Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    gf4.H(i);
                    O = gf4.O(ca7Var.k, false, true);
                }
                O.exists();
                if (O != file && !O.exists()) {
                    gf4 H = gf4.H(i);
                    TLRPC.Document F0 = ca7Var.F0();
                    if (!ca7.T5(ca7Var.k)) {
                        i2 = 0;
                    }
                    H.Z(F0, ca7Var, 0, i2);
                }
            }
        }
    }

    public final void g0(ca7 ca7Var, float f) {
        ca7 ca7Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && ca7Var != null && ca7Var2 != null && L(ca7Var)) {
            try {
                tnc tncVar = this.j0;
                if (tncVar != null) {
                    long U = tncVar.U();
                    if (U == -9223372036854775807L) {
                        this.u0 = f;
                    } else {
                        ca7Var2.b0 = f;
                        long j = (int) (((float) U) * f);
                        this.j0.p0(j, false);
                        ca7Var2.e0 = j;
                        if (!this.H1) {
                            fp.x(j);
                        }
                    }
                } else {
                    tnc tncVar2 = this.F0;
                    if (tncVar2 != null) {
                        tncVar2.o0(((float) tncVar2.U()) * f);
                        if (!this.H1) {
                            fp.x(((float) this.F0.U()) * f);
                        }
                    }
                }
                ru7.f(ca7Var.K1).k(ru7.k2, Integer.valueOf(ca7Var2.f1()), Float.valueOf(f));
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    public final void h() {
        int i;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - L1) >= 5000) {
                AudioManager audioManager = (AudioManager) a.b.getSystemService("audio");
                if (this.M) {
                    i = 0;
                } else {
                    i = 3;
                }
                int streamVolume = audioManager.getStreamVolume(i);
                if (streamVolume == 0) {
                    audioManager.adjustStreamVolume(i, streamVolume, 1);
                    L1 = currentTimeMillis;
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void h0(ca7 ca7Var, long j) {
        long j2;
        ca7 ca7Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && ca7Var != null) {
            int i = ca7Var.K1;
            if (ca7Var2 != null && L(ca7Var)) {
                try {
                    tnc tncVar = this.j0;
                    if (tncVar != null) {
                        j2 = tncVar.U();
                        if (j2 != -9223372036854775807L) {
                            ca7Var2.b0 = Utilities.l(((float) j) / ((float) j2));
                        }
                        this.j0.p0(j, false);
                        ca7Var2.e0 = j;
                        ca7Var2.i0 = (int) (j / 1000);
                        if (!this.H1) {
                            fp.x(j);
                        }
                    } else {
                        tnc tncVar2 = this.F0;
                        if (tncVar2 != null) {
                            j2 = tncVar2.U();
                            this.F0.o0(j);
                            if (!this.H1) {
                                fp.x(j);
                            }
                        } else {
                            j2 = 1;
                        }
                    }
                    if (j2 != 0) {
                        ru7.f(i).k(ru7.k2, Integer.valueOf(ca7Var2.f1()), Float.valueOf(Utilities.l(((float) j) / ((float) j2))));
                        if (this.h0) {
                            ru7.f(i).k(ru7.g2, Integer.valueOf(ca7Var2.f1()), Float.valueOf(ca7Var2.b0));
                        }
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        File file;
        b40 b40Var;
        b40 b40Var2;
        if (this.y1) {
            ys6 ys6Var = this.x1;
            if (ys6Var != null) {
                am.r(ys6Var);
                this.x1 = null;
            }
            if (!z && (b40Var2 = this.w1) != null) {
                z2 = b40Var2.a();
            } else {
                z2 = false;
            }
            if (!z2 && (b40Var = this.w1) != null) {
                b40Var.g = false;
                b40Var.b.b();
            }
            if (z2 && (file = this.h1) != null) {
                Set set = b80.a;
                String absolutePath = file.getAbsolutePath();
                if (absolutePath != null) {
                    b80.a.remove(absolutePath);
                }
            }
            t(!z);
            return;
        }
        this.y0 = false;
        this.r = false;
        this.P = false;
    }

    public final void j() {
        l(true, true, false, false);
        this.E0 = null;
        this.C0 = false;
        for (int i = 0; i < 4; i++) {
            us3 q = us3.q(i);
            q.b.clear();
            q.c.clear();
            q.d.clear();
            q.e.clear();
            q.f.clear();
            q.h.clear();
            q.G.b();
        }
        this.c0.clear();
        this.d0.clear();
        this.I1 = null;
        this.f0 = null;
        this.g0 = null;
        m();
    }

    public final void j0(boolean z) {
        Bitmap bitmap;
        boolean z2;
        if (this.M0 != null && this.F0 != null) {
            wv9 wv9Var = this.I0;
            if (z) {
                if (wv9Var != null) {
                    bitmap = wv9Var.a.d();
                } else {
                    bitmap = null;
                }
                if (this.I0 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.M0.getParent() == null) {
                    this.O0.addView(this.M0);
                }
                if (this.N0) {
                    this.M0.setDrawingReady(true);
                }
                this.F0.z0(this.H0);
                if (z2) {
                    E();
                    if (bitmap != null && this.M0 != null) {
                        ImageView imageView = new ImageView(this.M0.getContext());
                        this.J0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        this.J0.setImageBitmap(bitmap);
                        this.M0.addView(this.J0, b1f.c(-1.0f, -1));
                    }
                    n();
                    return;
                }
                return;
            }
            if (wv9Var == null) {
                s0(v());
            }
            if (this.I0 != null && this.M0.getParent() != null) {
                E();
                this.O0.removeView(this.M0);
            }
        }
    }

    public final void k(boolean z, boolean z2) {
        l(z, z2, false, false);
    }

    public final void k0(int i) {
        boolean z = uma.I0;
        if (i == 2) {
            uma.I0 = true;
            uma.J0 = false;
        } else if (i == 1) {
            uma.J0 = true;
            uma.I0 = false;
        } else {
            uma.J0 = false;
            uma.I0 = false;
        }
        MediaController y = y();
        ca7 ca7Var = y.v0;
        if (ca7Var != null && ca7Var.J3()) {
            y.f(y.v0.K1);
        }
        SharedPreferences.Editor edit = li7.e1().edit();
        edit.putBoolean("shuffleMusic", uma.I0);
        edit.putBoolean("playOrderReversed", uma.J0);
        edit.apply();
        boolean z2 = uma.I0;
        if (z != z2) {
            if (z2) {
                a();
                return;
            }
            ca7 ca7Var2 = this.v0;
            if (ca7Var2 != null) {
                int indexOf = this.S0.indexOf(ca7Var2);
                this.V0 = indexOf;
                if (indexOf == -1) {
                    m();
                    l(true, true, false, false);
                }
            }
        }
    }

    public final void l(boolean r20, boolean r21, boolean r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.l(boolean, boolean, boolean, boolean):void");
    }

    public final void l0(boolean z, float f) {
        String str;
        float f2;
        String str2;
        if (z) {
            if (this.r0 >= 6.0f && f == 1.0f && this.v0 != null) {
                this.j0.f0();
                ca7 ca7Var = this.v0;
                am.g3(new bu(this, ca7Var, ca7Var.b0, (byte) 1), 50L);
            }
            this.r0 = f;
            if (Math.abs(f - 1.0f) > 0.001f) {
                this.t0 = f;
            }
        } else {
            this.q0 = f;
            if (Math.abs(f - 1.0f) > 0.001f) {
                this.s0 = f;
            }
        }
        tnc tncVar = this.j0;
        if (tncVar != null) {
            tncVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            tnc tncVar2 = this.F0;
            if (tncVar2 != null) {
                tncVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor edit = li7.e1().edit();
        if (z) {
            str = "musicPlaybackSpeed";
        } else {
            str = "playbackSpeed";
        }
        SharedPreferences.Editor putFloat = edit.putFloat(str, f);
        if (z) {
            f2 = this.t0;
            str2 = "fastMusicPlaybackSpeed";
        } else {
            f2 = this.s0;
            str2 = "fastPlaybackSpeed";
        }
        putFloat.putFloat(str2, f2).commit();
        ru7.e().k(ru7.O4, new Object[0]);
        if (!this.H1) {
            fp.B(f);
        }
    }

    public final void m() {
        this.R0 = null;
        this.S0.clear();
        this.T0.clear();
        this.U0.clear();
        this.a1 = 0;
        boolean[] zArr = this.X0;
        zArr[1] = false;
        zArr[0] = false;
        this.Z0 = 0L;
        this.b1 = 0L;
        int[] iArr = this.c1;
        iArr[1] = Integer.MAX_VALUE;
        iArr[0] = Integer.MAX_VALUE;
        this.Y0 = false;
        this.D0 = null;
        this.I1 = null;
    }

    public final void m0() {
        float f;
        try {
            if (this.Y != 1) {
                f = 1.0f;
            } else {
                f = 0.2f;
            }
            tnc tncVar = this.j0;
            float f2 = 0.0f;
            if (tncVar != null) {
                if (!fp.w()) {
                    f2 = f * this.D1;
                }
                tncVar.A0(f2);
                return;
            }
            tnc tncVar2 = this.F0;
            if (tncVar2 != null) {
                if (fp.w()) {
                    f = 0.0f;
                }
                tncVar2.A0(f);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void n() {
        wv9 wv9Var = this.I0;
        if (wv9Var != null) {
            this.I0 = null;
            wv9Var.a();
        }
    }

    public final boolean n0(ArrayList arrayList, ca7 ca7Var, long j, boolean z, wt6 wt6Var, long j2) {
        HashMap hashMap;
        ca7 ca7Var2 = this.v0;
        ArrayList arrayList2 = this.S0;
        if (ca7Var2 == ca7Var) {
            int indexOf = arrayList2.indexOf(ca7Var);
            if (indexOf >= 0) {
                this.V0 = indexOf;
            }
            return R(ca7Var);
        }
        this.W0 = !z;
        this.Z0 = j;
        this.C0 = !arrayList2.isEmpty();
        m();
        this.D0 = wt6Var;
        this.b1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && fi3.B(ca7.B0(((ca7) arrayList.get(0)).k))) {
            z2 = true;
        }
        int size = arrayList.size() - 1;
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        while (true) {
            hashMap = this.T0;
            if (size < 0) {
                break;
            }
            ca7 ca7Var3 = (ca7) arrayList.get(size);
            if (ca7Var3.J3()) {
                int f1 = ca7Var3.f1();
                if (f1 > 0 || z2) {
                    i = Math.min(i, f1);
                    i2 = Math.max(i2, f1);
                }
                arrayList2.add(ca7Var3);
                hashMap.put(Integer.valueOf(f1), ca7Var3);
            }
            size--;
        }
        t0();
        int indexOf2 = arrayList2.indexOf(ca7Var);
        this.V0 = indexOf2;
        if (indexOf2 == -1) {
            m();
            this.V0 = arrayList2.size();
            arrayList2.add(ca7Var);
            hashMap.put(Integer.valueOf(ca7Var.f1()), ca7Var);
        }
        if (ca7Var.J3() && !ca7Var.r1) {
            if (uma.I0) {
                a();
            }
            if (z) {
                if (this.D0 == null) {
                    final rx6 d0 = rx6.d0(ca7Var.K1);
                    final long B0 = ca7.B0(ca7Var.k);
                    final long j3 = this.b1;
                    final long j4 = i;
                    final long j5 = i2;
                    d0.getMessagesStorage().a.b(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.xw6.run():void");
                        }
                    });
                } else {
                    this.a1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return R(ca7Var);
    }

    public final void o(t30 t30Var) {
        byte[] bArr;
        TLRPC.TL_document tL_document;
        int i;
        File file = (File) t30Var.b;
        this.h1 = file;
        long j = t30Var.a;
        this.i1 = j;
        byte[] bArr2 = (byte[]) t30Var.c;
        String str = null;
        if (bArr2 == null) {
            bArr = null;
        } else {
            bArr = (byte[]) bArr2.clone();
        }
        F0(file, j, bArr);
        if (this.s1 == 3) {
            this.B1 = t30Var;
            b40 b40Var = this.w1;
            if (b40Var != null) {
                b40Var.b.q();
                b40Var.h = true;
                this.w1 = null;
            }
            X(false);
            i0(false);
            return;
        }
        rx6.d0(this.g1).E1(this.j1, this.k1, null);
        if (this.s1 == 1) {
            TLRPC.TL_document tL_document2 = this.e1;
            String absolutePath = file.getAbsolutePath();
            long j2 = this.j1;
            ca7 ca7Var = this.n1;
            ca7 ca7Var2 = this.o1;
            boolean z = this.t1;
            int i2 = this.u1;
            if (this.v1) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            gfa f = gfa.f(tL_document2, null, absolutePath, j2, ca7Var, ca7Var2, null, null, null, null, z, i2, 0, i, null, null, false);
            f.R = this.l1;
            f.T = this.m1;
            f.H = this.p1;
            f.K = this.q1;
            f.Q = 0L;
            ifa.B(this.g1).q0(f);
        }
        ru7 f2 = ru7.f(this.g1);
        Integer valueOf = Integer.valueOf(this.f1);
        if (this.s1 == 2) {
            TLRPC.TL_document tL_document3 = this.e1;
            str = file.getAbsolutePath();
            tL_document = tL_document3;
        } else {
            tL_document = null;
        }
        f2.k(ru7.t2, valueOf, tL_document, str);
        t(true);
    }

    public final void o0(boolean z) {
        ep4 ep4Var;
        float f;
        float f2;
        wv9 wv9Var = this.I0;
        if (wv9Var != null && (ep4Var = wv9Var.a.e) != null && ep4Var.P != z && ep4Var.j != null) {
            ep4Var.P = z;
            if (z) {
                ep4Var.d();
            }
            AnimatorSet animatorSet = ep4Var.Q;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            ep4Var.Q = animatorSet2;
            animatorSet2.setDuration(150L);
            ep4Var.Q.setInterpolator(r63.f);
            AnimatorSet animatorSet3 = ep4Var.Q;
            dp4 dp4Var = ep4Var.j;
            Property property = View.ALPHA;
            float f3 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(dp4Var, property, f);
            dp4 dp4Var2 = ep4Var.j;
            Property property2 = View.SCALE_X;
            if (z) {
                f2 = 0.8f;
            } else {
                f2 = 1.0f;
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(dp4Var2, property2, f2);
            dp4 dp4Var3 = ep4Var.j;
            Property property3 = View.SCALE_Y;
            if (z) {
                f3 = 0.8f;
            }
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(dp4Var3, property3, f3));
            ep4Var.Q.start();
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
        am.f3(new t23(this, i, (byte) 23));
    }

    @Override
    public final void onSensorChanged(android.hardware.SensorEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.onSensorChanged(android.hardware.SensorEvent):void");
    }

    public final void p0(TextureView textureView, fy fyVar, FrameLayout frameLayout, boolean z) {
        boolean z2;
        if (textureView != null) {
            if (!z && this.H0 == textureView) {
                if (this.F0 != null && this.I0 == null) {
                    s0(v());
                }
                E();
                this.H0 = null;
                this.M0 = null;
                this.O0 = null;
            } else if (this.F0 != null && textureView != this.H0) {
                E();
                if (fyVar != null && fyVar.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.N0 = z2;
                this.H0 = textureView;
                if (this.I0 == null) {
                    this.F0.z0(textureView);
                }
                this.M0 = fyVar;
                this.O0 = frameLayout;
                if (this.Q0 && fyVar != null) {
                    fyVar.a(this.P0, 0);
                }
            }
        }
    }

    public final void q0() {
        this.M = true;
        AudioManager audioManager = pw7.p0;
        audioManager.setBluetoothScoOn(false);
        audioManager.setSpeakerphoneOn(false);
    }

    public final void r0(ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        if (arrayList != null) {
            arrayList2 = new ArrayList(arrayList);
        } else {
            arrayList2 = null;
        }
        this.f0 = arrayList2;
        if (arrayList2 != null) {
            this.e0 = z;
            this.g0 = new SparseArray();
            for (int i = 0; i < this.f0.size(); i++) {
                ca7 ca7Var = (ca7) this.f0.get(i);
                this.g0.put(ca7Var.f1(), ca7Var);
            }
        }
    }

    public final void s0(Bitmap bitmap) {
        if (this.F0 != null) {
            wv9 wv9Var = this.I0;
            if (wv9Var == null) {
                if (this.K0 == null) {
                    return;
                }
                wv9 wv9Var2 = new wv9();
                this.I0 = wv9Var2;
                try {
                    wv9Var2.b = wv9Var2.a.i(this.K0, bitmap, true);
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                if (wv9Var2.b == null) {
                    this.I0 = null;
                    wv9Var2.a();
                    return;
                }
            } else {
                wv9Var.a.e();
            }
            E();
            this.F0.z0(this.I0.b);
        }
    }

    public final void t(boolean z) {
        File file;
        X(false);
        i0(false);
        b40 b40Var = this.w1;
        if (b40Var != null) {
            b40Var.b.q();
            b40Var.h = true;
            this.w1 = null;
        }
        if (!z && (file = this.h1) != null) {
            Set set = b80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                b80.a.remove(absolutePath);
            }
            this.h1.delete();
        }
        Y();
        this.y0 = false;
        this.r = false;
        this.P = false;
    }

    public final void t0() {
        Collections.sort(this.S0, new ve6((byte) 4));
    }

    public final void u0(boolean z) {
        boolean z2;
        ca7 ca7Var = this.v0;
        if (ca7Var != null) {
            int i = 0;
            ru7.f(ca7Var.K1).k(ru7.v2, Boolean.valueOf(this.M));
            tnc tncVar = this.F0;
            if (tncVar != null) {
                if (!this.M) {
                    i = 3;
                }
                tncVar.w0(i);
                if (!z) {
                    if (this.F0.S() < 1000) {
                        this.F0.o0(0L);
                    }
                    this.F0.g0();
                    return;
                }
                Q(this.v0, true);
                return;
            }
            tnc tncVar2 = this.j0;
            if (tncVar2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            ca7 ca7Var2 = this.v0;
            float f = ca7Var2.b0;
            int i2 = ca7Var2.j0;
            if (!z && tncVar2 != null && tncVar2.c0() && i2 * f <= 1.0f) {
                ca7Var2.b0 = 0.0f;
            } else {
                ca7Var2.b0 = f;
            }
            l(false, true, false, false);
            R(ca7Var2);
            if (z) {
                if (z2) {
                    am.g3(new jn6(this, ca7Var2, (byte) 7), 100L);
                } else {
                    Q(ca7Var2, true);
                }
            }
        }
    }

    public final Bitmap v() {
        fy fyVar;
        if (this.H0 != null && (fyVar = this.M0) != null && fyVar.getParent() != null && this.H0.isAvailable()) {
            try {
                return this.H0.getBitmap();
            } catch (Throwable th) {
                lf4.g(th, true);
            }
        }
        return null;
    }

    public final void v0(ca7 ca7Var) {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
            ca7Var.T0();
            Timer timer2 = new Timer();
            this.z0 = timer2;
            timer2.schedule(new m03(this, ca7Var, (byte) 2), 0L, 17L);
        }
    }

    public final defpackage.oj2 w() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.w():oj2");
    }

    public final void w0(hw1 hw1Var) {
        if (hw1Var != null) {
            if ((this.f != null || this.n != null) && this.e != null) {
                if (!uma.k(false)) {
                    ca7 ca7Var = this.v0;
                    if (ca7Var != null) {
                        if (!ca7.R4(ca7Var.k) && !this.v0.h4()) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.s = hw1Var;
                if (!this.Q) {
                    float[] fArr = this.S;
                    fArr[2] = 0.0f;
                    fArr[1] = 0.0f;
                    fArr[0] = 0.0f;
                    float[] fArr2 = this.U;
                    fArr2[2] = 0.0f;
                    fArr2[1] = 0.0f;
                    fArr2[0] = 0.0f;
                    float[] fArr3 = this.T;
                    fArr3[2] = 0.0f;
                    fArr3[1] = 0.0f;
                    fArr3[0] = 0.0f;
                    this.I = 0L;
                    this.R = 0.0f;
                    this.y = 0;
                    this.E = (byte) 0;
                    this.G = 0;
                    this.F = 0;
                    Utilities.e.b(new xs6(this, (byte) 3));
                    this.Q = true;
                }
            }
        }
    }

    public final void x0(int i, long j, ca7 ca7Var, ca7 ca7Var2, TL_stories.StoryItem storyItem, int i2, boolean z, tca tcaVar, long j2, pc7 pc7Var) {
        boolean z2;
        long c2;
        long j3;
        ca7 ca7Var3 = this.v0;
        if (ca7Var3 != null && I(ca7Var3) && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.y0 = z;
        X(true);
        try {
            this.L0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (this.y1 && !W()) {
            am.f3(new dv2(i, i2, (byte) 5));
            return;
        }
        this.y1 = true;
        this.z1 = false;
        this.A1 = false;
        this.g1 = i;
        this.f1 = i2;
        this.j1 = j;
        this.l1 = j2;
        this.m1 = pc7Var;
        if (ca7Var2 == null) {
            c2 = 0;
        } else {
            c2 = ca7.c2(i, ca7Var2.k, false, false);
        }
        this.k1 = c2;
        this.n1 = ca7Var;
        this.o1 = ca7Var2;
        this.p1 = storyItem;
        this.q1 = tcaVar;
        this.h1 = null;
        this.i1 = 0L;
        this.s1 = (byte) 0;
        ys6 ys6Var = new ys6(this, i, j, i2, (byte) 0);
        this.x1 = ys6Var;
        if (z2) {
            j3 = 500;
        } else {
            j3 = 50;
        }
        am.g3(ys6Var, j3);
    }

    public final void y0() {
        if (!this.c0.isEmpty()) {
            au6 au6Var = (au6) this.c0.get(0);
            wmc wmcVar = au6Var.b;
            synchronized (this.b) {
                if (wmcVar != null) {
                    wmcVar.V = false;
                }
            }
            new Thread(new s76(au6Var, (byte) 21)).start();
        }
    }

    public final float z(boolean z) {
        if (z) {
            return this.r0;
        }
        return this.q0;
    }

    public final void z0() {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
