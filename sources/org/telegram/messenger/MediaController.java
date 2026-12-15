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
public class MediaController implements AudioManager.OnAudioFocusChangeListener, kv7, SensorEventListener {
    public static final ConcurrentHashMap J1 = new ConcurrentHashMap();
    public static volatile MediaController K1;
    public static long L1;
    public static boolean M1;
    public boolean A1;
    public boolean B0;
    public t30 B1;
    public boolean C0;
    public hy6 C1;
    public ru6 D0;
    public float D1;
    public byte E;
    public o10 E0;
    public ValueAnimator E1;
    public int F;
    public mpc F0;
    public int G;
    public boolean G0;
    public pw G1;
    public long H;
    public TextureView H0;
    public boolean H1;
    public dx9 I0;
    public tu6 I1;
    public boolean J;
    public ImageView J0;
    public boolean K;
    public LaunchActivity K0;
    public ViewGroup L0;
    public boolean M;
    public gy M0;
    public boolean N;
    public boolean N0;
    public boolean O;
    public FrameLayout O0;
    public boolean P;
    public float P0;
    public boolean Q;
    public boolean Q0;
    public float R;
    public dj7 R0;
    public byte V;
    public int V0;
    public boolean W;
    public boolean W0;
    public boolean X;
    public boolean Y0;
    public boolean Z;
    public long Z0;
    public int a1;
    public vu6 b0;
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
    public md7 m1;
    public Sensor n;
    public int n0;
    public xa7 n1;
    public String o0;
    public xa7 o1;
    public long p0;
    public TL_stories.StoryItem p1;
    public xda q1;
    public boolean r;
    public gw1 s;
    public byte s1;
    public boolean t1;
    public float u0;
    public int u1;
    public xa7 v0;
    public boolean v1;
    public boolean w;
    public xa7 w0;
    public volatile b40 w1;
    public long x;
    public ou6 x0;
    public volatile tt6 x1;
    public int y;
    public boolean y0;
    public boolean y1;
    public boolean z1;
    public final i10 a = new i10(this, (byte) 1);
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
    public mpc j0 = null;
    public mpc k0 = null;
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
    public final bu6 d1 = new bu6(this);
    public int f1 = -1;
    public final Object r1 = new Object();
    public final lf0 F1 = new lf0(this, (byte) 8);

    public MediaController() {
        Utilities.e.b(new st6(this, (byte) 0));
        bm.f3(new st6(this, (byte) 1));
    }

    public static int B(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            zf4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            zf4.g(th, true);
        }
        return i;
    }

    public static boolean F(Uri uri) {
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
                                zf4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                zf4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    zf4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void G0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = zs8.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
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
            tu3.d(ms9.j(length, "XMP segment too large: "));
        }
    }

    public static boolean L(Uri uri) {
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
                                    zf4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                zf4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    zf4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void M() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            bm.f3(new in6((byte) 2));
        } else {
            ny4.a().b(0);
        }
    }

    public static int O(int r5, int r6, int r7, int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.O(int, int, int, int, int):int");
    }

    public static void a0(String str, String str2, Context context, qmc qmcVar) {
        de deVar;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && context != null) {
            File file = new File(str);
            File file2 = new File(str2);
            if (file.exists() && file2.exists()) {
                if (!bm.J1(Uri.fromFile(file), 0) && !bm.J1(Uri.fromFile(file2), 0)) {
                    boolean[] zArr = {false};
                    boolean[] zArr2 = new boolean[1];
                    try {
                        de deVar2 = new de(2, null, context);
                        deVar2.n(fi6.M0(2131748497, null));
                        deVar2.setCanceledOnTouchOutside(false);
                        deVar2.setCancelable(true);
                        deVar2.setOnCancelListener(new jp1(zArr, (byte) 3));
                        bm.g3(new ut6(zArr2, deVar2, (byte) 1), 250L);
                        deVar = deVar2;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        deVar = null;
                    }
                    new Thread(new wf7(file, file2, zArr, qmcVar, deVar, zArr2)).start();
                    return;
                }
                return;
            }
            b0(str, context, 0, null, null, qmcVar);
        }
    }

    public static void b0(java.lang.String r12, android.content.Context r13, int r14, java.lang.String r15, java.lang.String r16, defpackage.qmc r17) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.b0(java.lang.String, android.content.Context, int, java.lang.String, java.lang.String, qmc):void");
    }

    public static Uri c0(int i, File file, String str) {
        Uri contentUri;
        try {
            ContentValues contentValues = new ContentValues();
            String E = uf4.E(file);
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
                    str = bm.q0(0, E);
                }
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", mimeTypeFromExtension);
            } else if (i == 1) {
                if (str == null) {
                    str = bm.q0(1, E);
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
                bm.D(fileInputStream, a.b.getContentResolver().openOutputStream(insert));
                fileInputStream.close();
            }
            return insert;
        } catch (Exception e) {
            zf4.g(e, true);
            return null;
        }
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static void d0(Context context, k5 k5Var, ArrayList arrayList, pl7 pl7Var) {
        s83 s83Var;
        if (arrayList.isEmpty()) {
            return;
        }
        ?? obj = new Object();
        obj.d = new HashMap();
        obj.a = k5Var;
        obj.c = arrayList;
        obj.s = pl7Var;
        obj.w = ((xa7) arrayList.get(0)).K3();
        int i = k5Var.a;
        ov7.f(i).a(obj, ov7.a2);
        ov7.f(i).a(obj, ov7.Z1);
        ov7.f(i).a(obj, ov7.b2);
        if (PhotoViewer.r0().V0()) {
            s83Var = new s83();
        } else {
            s83Var = null;
        }
        de deVar = new de(2, s83Var, context);
        obj.b = deVar;
        deVar.n(fi6.M0(2131748497, null));
        deVar.setCancelable(true);
        deVar.I = true;
        deVar.setOnCancelListener(new lt0(obj, (byte) 13));
        bm.g3(new lu6(obj, (byte) 1), 250L);
        new Thread(new lu6(obj, (byte) 2)).start();
    }

    public static native byte[] getWaveform(String str);

    public static void h0(boolean r4) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.h0(boolean):void");
    }

    public static native int isOpusFile(String str);

    public static java.lang.String p(long r15, android.net.Uri r17, java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.p(long, android.net.Uri, java.lang.String):java.lang.String");
    }

    public static File q(String str) {
        int lastIndexOf;
        File file;
        try {
            File i1 = bm.i1();
            i1.mkdirs();
            if (bm.J1(Uri.fromFile(i1), 0)) {
                return null;
            }
            int i = 0;
            do {
                File i12 = bm.i1();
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
            zf4.g(e, true);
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
            for (AudioDeviceInfo audioDeviceInfo : mx7.p0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            zf4.g(e, true);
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

    public final long A(xa7 xa7Var) {
        xa7 xa7Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && xa7Var != null && xa7Var2 != null && K(xa7Var)) {
            try {
                mpc mpcVar = this.j0;
                if (mpcVar != null) {
                    return mpcVar.S();
                }
                mpc mpcVar2 = this.F0;
                if (mpcVar2 != null) {
                    return mpcVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void A0(final int i, int i2, boolean z, boolean z2) {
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
                        if (this.w1 != null) {
                            b40 b40Var = this.w1;
                            b40Var.h = false;
                            b40Var.b.b();
                        }
                        t(false);
                        return;
                    }
                    return;
                }
                return;
            } else if (i == 2 && this.w1 != null && this.w1.b()) {
                this.y0 = false;
                this.r = false;
                this.P = false;
                return;
            } else {
                if (this.x1 != null) {
                    bm.r(this.x1);
                    this.x1 = null;
                }
                this.z1 = true;
                this.s1 = i;
                this.t1 = z;
                this.u1 = i2;
                this.v1 = z2;
                if (this.w1 == null) {
                    t(false);
                } else {
                    b40 b40Var2 = this.w1;
                    if (i == 0) {
                        b40Var2.h = false;
                        b40Var2.b.b();
                        t(false);
                    } else {
                        b40Var2.h = true;
                        q40 q40Var = b40Var2.b;
                        q40Var.getClass();
                        q40.s();
                        int i3 = q40Var.e().a;
                        if (b40Var2.h && (i3 == 3 || i3 == 5)) {
                            b40Var2.h = false;
                            b40Var2.b.i();
                        }
                    }
                }
                try {
                    this.L0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                final int i4 = this.g1;
                final int i5 = this.f1;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i6;
                        ConcurrentHashMap concurrentHashMap = MediaController.J1;
                        ov7 f = ov7.f(i4);
                        Integer valueOf = Integer.valueOf(i5);
                        if (i == 2) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        f.k(ov7.p2, valueOf, Integer.valueOf(i6));
                    }
                });
                return;
            }
        }
        this.y0 = false;
        this.r = false;
        this.P = false;
    }

    public final void B0(boolean z) {
        if (this.y1) {
            this.A1 = z;
            if (this.w1 != null) {
                if (this.w1.b()) {
                    W(true);
                    h0(true);
                }
                b40 b40Var = this.w1;
                q40 q40Var = b40Var.b;
                q40Var.getClass();
                q40.s();
                int i = q40Var.e().a;
                if (i == 6) {
                    b40Var.j = !b40Var.j;
                    return;
                }
                boolean z2 = false;
                b40Var.j = false;
                if (i == 3) {
                    b40Var.b.o();
                } else if (i == 5) {
                    q40 q40Var2 = b40Var.b;
                    q40Var2.getClass();
                    q40.s();
                    if (q40Var2.G == 5) {
                        q40Var2.h.b("resume requested: trim=" + q40Var2.r + ".." + q40Var2.s + ", sourceDurationMs=" + q40Var2.k());
                        q40Var2.r();
                        q40Var2.u(6);
                        n40 n40Var = q40Var2.z;
                        if (n40Var == null) {
                            q40Var2.h(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j = q40Var2.r;
                        long j2 = q40Var2.s;
                        if (j2 >= q40.t(q40Var2.p)) {
                            z2 = true;
                        }
                        q40Var2.l(1);
                        long j3 = ((j2 - j) * 48000) / 1000;
                        q40Var2.p = j3;
                        q40Var2.r = 0L;
                        q40Var2.s = q40.t(j3);
                        q40Var2.d();
                        q40Var2.h.b("resume prefix selected: source=" + n40Var.b.getName() + ", trim=" + j + ".." + j2);
                        File file = n40Var.b;
                        if (z2) {
                            j2 = -1;
                        }
                        q40Var2.w(j, j2, file);
                    }
                }
            }
        }
    }

    public final boolean C() {
        ArrayList arrayList;
        xa7 xa7Var = this.v0;
        if (xa7Var == null || ((!xa7.T4(xa7Var.k) && !this.v0.i4()) || (arrayList = this.f0) == null || arrayList.size() <= 1 || !this.f0.contains(this.v0) || this.f0.indexOf(this.v0) >= this.f0.size() - 1)) {
            return true;
        }
        return false;
    }

    public final boolean C0(int i, ArrayList arrayList) {
        boolean z;
        int size;
        xa7 xa7Var;
        int i2;
        xa7 xa7Var2;
        int i3 = this.V0;
        int i4 = 0;
        if (ConnectionsManager.getInstance(wkc.t0).getConnectionState() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.V0 += i;
        if (z) {
            while (this.V0 < arrayList.size() && (i2 = this.V0) >= 0 && ((xa7Var2 = (xa7) arrayList.get(i2)) == null || !xa7Var2.z0)) {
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
                    xa7Var = (xa7) arrayList.get(i6);
                    if (xa7Var == null && xa7Var.z0) {
                        break;
                    }
                    this.V0 += i;
                } else {
                    if (i6 < i3) {
                        break;
                    }
                    xa7Var = (xa7) arrayList.get(i6);
                    if (xa7Var == null) {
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

    public final boolean D() {
        if (this.e1 != null) {
            if (J()) {
                gw1 gw1Var = this.s;
                if (gw1Var != null && this.f1 == gw1Var.getClassGuid()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void D0() {
        xa7 xa7Var = this.v0;
        if (xa7Var != null && G() && this.i0 && (xa7.T4(xa7Var.k) || xa7Var.K3())) {
            Q(xa7Var);
        }
        this.i0 = false;
    }

    public final void E() {
        ImageView imageView = this.J0;
        if (imageView != null) {
            bm.E2(imageView);
            this.J0.setImageDrawable(null);
            this.J0 = null;
        }
    }

    public final void E0(File file, long j, byte[] bArr) {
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

    public final void F0(xa7 xa7Var, int[] iArr, boolean z, boolean z2, int i) {
        xa7 xa7Var2;
        if (this.F0 != null) {
            if (i != 4 && i != 1) {
                try {
                    this.K0.getWindow().addFlags(128);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            } else {
                try {
                    this.K0.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
            }
            bu6 bu6Var = this.d1;
            if (i == 3) {
                this.G0 = true;
                xa7 xa7Var3 = this.v0;
                if (xa7Var3 != null && (xa7.N4(xa7Var3.k) || this.v0.i4())) {
                    bm.r(bu6Var);
                    uf4.H(xa7Var.K1).b0(this.v0.F0(), true, false);
                }
                this.Q0 = true;
            } else if (i == 2) {
                if (z2 && (xa7Var2 = this.v0) != null) {
                    if (xa7.N4(xa7Var2.k) || this.v0.i4()) {
                        if (this.G0) {
                            bu6Var.run();
                        } else {
                            bm.g3(bu6Var, 1000L);
                        }
                    }
                }
            } else if (this.F0.c0() && i == 4) {
                xa7 xa7Var4 = this.v0;
                if (xa7Var4 != null && xa7.N4(xa7Var4.k) && !z && (iArr == null || iArr[0] < 4)) {
                    this.F0.o0(0L);
                    if (iArr != null) {
                        iArr[0] = iArr[0] + 1;
                    }
                } else if (!Y()) {
                    l(true, C(), true, false);
                }
            }
        }
    }

    public final boolean G() {
        if (!this.h0 && !this.B0) {
            return false;
        }
        return true;
    }

    public final boolean H(xa7 xa7Var) {
        xa7 xa7Var2;
        boolean z;
        if (xa7Var == null || !xa7Var.j2) {
            if ((this.j0 != null || this.F0 != null) && xa7Var != null && (xa7Var2 = this.v0) != null) {
                long j = xa7Var2.T;
                if (j != 0 && j == xa7Var.T) {
                    z = this.B0;
                } else if (K(xa7Var)) {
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

    public final boolean I() {
        if (this.x1 == null && this.e1 == null) {
            return false;
        }
        return true;
    }

    public final boolean J() {
        if (this.y1 && this.w1 != null && this.w1.b()) {
            return true;
        }
        return false;
    }

    public final boolean K(xa7 xa7Var) {
        boolean z;
        boolean z2;
        xa7 xa7Var2 = this.v0;
        if (xa7Var2 != null && xa7.B0(xa7Var2.k) == xa7.B0(xa7Var.k) && this.v0.f1() == xa7Var.f1()) {
            if (this.v0.T == 0) {
                z = true;
            } else {
                z = false;
            }
            if (xa7Var.T == 0) {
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

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.N():void");
    }

    public final boolean P(xa7 xa7Var, boolean z) {
        if ((this.j0 != null || this.F0 != null) && xa7Var != null && this.v0 != null && K(xa7Var)) {
            y0();
            try {
                if (this.j0 != null) {
                    if (z && !gp.w() && !xa7.T4(this.v0.k) && this.v0.M0() * (1.0f - this.v0.b0) > 1.0d && LaunchActivity.H1) {
                        ValueAnimator valueAnimator = this.E1;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            this.E1.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        this.E1 = ofFloat;
                        ofFloat.addUpdateListener(this.F1);
                        this.E1.setDuration(300L);
                        this.E1.addListener(new nx4(this, (byte) 23));
                        this.E1.start();
                    } else {
                        this.j0.f0();
                    }
                } else {
                    mpc mpcVar = this.F0;
                    if (mpcVar != null) {
                        mpcVar.f0();
                    }
                }
                this.h0 = true;
                ov7.f(this.v0.K1).k(ov7.i2, Integer.valueOf(this.v0.f1()));
                try {
                    gp.b(1);
                    if (!this.H1) {
                        if (vj2.s().x()) {
                            vj2.s().M(w());
                        }
                        gp.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                zf4.g(e2, true);
                this.h0 = false;
            }
        }
        return false;
    }

    public final boolean Q(final defpackage.xa7 r44) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.Q(xa7):boolean");
    }

    public final void R(int i) {
        int i2 = this.V0;
        if (i2 >= 0) {
            ArrayList arrayList = this.S0;
            if (i2 < arrayList.size()) {
                this.V0 = i;
                this.C0 = true;
                xa7 xa7Var = (xa7) arrayList.get(i);
                if (this.v0 != null && !K(xa7Var)) {
                    this.v0.J5();
                }
                Q(xa7Var);
            }
        }
    }

    public final void S(boolean z) {
        ArrayList arrayList;
        boolean z2;
        int i;
        int i2;
        if (doa.J0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (z && (((i2 = doa.O0) == 2 || (i2 == 1 && arrayList.size() == 1)) && !this.W0)) {
            l(false, false, false, false);
            int i3 = this.V0;
            if (i3 >= 0 && i3 < arrayList.size()) {
                xa7 xa7Var = (xa7) arrayList.get(this.V0);
                xa7Var.b0 = 0.0f;
                xa7Var.i0 = 0;
                Q(xa7Var);
                return;
            }
            return;
        }
        if (this.R0 != null) {
            if (!doa.K0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = doa.K0;
        }
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        if (C0(i, arrayList) && z && doa.O0 == 0 && !this.W0) {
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
                        zf4.g(e, true);
                    }
                    bm.r(this.d1);
                    uf4.H(this.v0.K1).b0(this.v0.F0(), true, false);
                } else {
                    return;
                }
            } else {
                ou6 ou6Var = this.x0;
                if (ou6Var != null) {
                    ou6Var.a();
                    this.x0 = null;
                }
                try {
                    this.j0.l0();
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
                this.j0 = null;
                vxb.M1(this.v0);
            }
            y0();
            this.h0 = true;
            xa7 xa7Var2 = this.v0;
            xa7Var2.b0 = 0.0f;
            xa7Var2.i0 = 0;
            ov7.f(xa7Var2.K1).k(ov7.g2, Integer.valueOf(this.v0.f1()), 0);
            ov7.f(this.v0.K1).k(ov7.i2, Integer.valueOf(this.v0.f1()));
            return;
        }
        int i4 = this.V0;
        if (i4 >= 0 && i4 < arrayList.size()) {
            xa7 xa7Var3 = this.v0;
            if (xa7Var3 != null) {
                xa7Var3.J5();
            }
            this.C0 = true;
            Q((xa7) arrayList.get(this.V0));
        }
    }

    public final void T() {
        ArrayList arrayList;
        int i;
        boolean z;
        int i2;
        if (doa.J0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (!arrayList.isEmpty() && (i = this.V0) >= 0 && i < arrayList.size()) {
            xa7 xa7Var = (xa7) arrayList.get(this.V0);
            if (xa7Var.i0 > 10) {
                f0(xa7Var, 0.0f);
                return;
            }
            if (this.R0 != null) {
                if (!doa.K0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = doa.K0;
            }
            if (z) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            C0(i2, arrayList);
            if (this.V0 < arrayList.size()) {
                this.C0 = true;
                Q((xa7) arrayList.get(this.V0));
            }
        }
    }

    public final void U(boolean z) {
        xda xdaVar;
        long j;
        if (D()) {
            B0(false);
        } else if (z) {
            int currentAccount = this.s.getCurrentAccount();
            long a = this.s.a();
            gw1 gw1Var = this.s;
            xa7 xa7Var = gw1Var.m4;
            int classGuid = gw1Var.getClassGuid();
            gw1 gw1Var2 = this.s;
            md7 md7Var = null;
            if (gw1Var2 != null) {
                xdaVar = gw1Var2.W6();
            } else {
                xdaVar = null;
            }
            gw1 gw1Var3 = this.s;
            if (gw1Var3 != null) {
                j = gw1Var3.i7();
            } else {
                j = 0;
            }
            gw1 gw1Var4 = this.s;
            if (gw1Var4 != null) {
                md7Var = gw1Var4.y5;
            }
            w0(currentAccount, a, null, xa7Var, null, classGuid, false, xdaVar, j, md7Var);
        } else if (this.e1 != null && !D()) {
        } else {
            A0(2, 0, false, false);
        }
    }

    public final boolean V() {
        t30 t30Var = this.B1;
        if (t30Var != null) {
            File file = (File) t30Var.b;
            Set set = c80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                c80.a.remove(absolutePath);
            }
            file.delete();
            X();
            return true;
        }
        b40 b40Var = this.w1;
        if (b40Var != null && b40Var.b()) {
            this.w1 = null;
            if (!b40Var.a()) {
                b40Var.b.q();
                b40Var.i = true;
            }
            X();
            return true;
        }
        return false;
    }

    public final void W(boolean z) {
        boolean z2 = this.W;
        i10 i10Var = this.a;
        if (z) {
            if (!z2 && doa.A0 && mx7.p0.requestAudioFocus(i10Var, 3, 2) == 1) {
                this.W = true;
            }
        } else if (z2) {
            mx7.p0.abandonAudioFocus(i10Var);
            this.W = false;
        }
    }

    public final void X() {
        this.e1 = null;
        this.h1 = null;
        this.y1 = false;
        this.z1 = false;
        this.A1 = false;
        this.B1 = null;
        this.C1 = null;
        this.s1 = (byte) 0;
    }

    public final boolean Y() {
        ArrayList arrayList;
        int i;
        xa7 xa7Var;
        tu6 tu6Var = this.I1;
        if (tu6Var != null) {
            xa7 xa7Var2 = tu6Var.a;
            this.I1 = null;
            if (doa.J0) {
                arrayList = this.U0;
            } else {
                arrayList = this.S0;
            }
            if (arrayList != null && (i = this.V0) >= 0 && i < arrayList.size() && (xa7Var = (xa7) arrayList.get(this.V0)) != null && xa7.B0(xa7Var.k) == xa7.B0(xa7Var2.k) && xa7Var.f1() == xa7Var2.f1()) {
                this.C0 = false;
                float f = tu6Var.b;
                xa7Var.c0 = f;
                xa7Var.b0 = f;
                xa7Var.d0 = tu6Var.c;
                xa7Var.i0 = tu6Var.d;
                Q(xa7Var);
                P(xa7Var, false);
                return true;
            }
        }
        return false;
    }

    public final void Z() {
        xa7 xa7Var;
        mpc mpcVar = this.j0;
        if (mpcVar != null && (xa7Var = this.v0) != null && !this.h0) {
            if (mpcVar.d != null && mpcVar.M == 2) {
                l(false, false, false, false);
                Q(xa7Var);
                return;
            }
            mpcVar.g0();
        }
    }

    public final void a() {
        xa7 xa7Var;
        ArrayList arrayList = this.S0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            ArrayList arrayList3 = this.U0;
            arrayList3.clear();
            int i = this.V0;
            if (i >= 0 && i < arrayList.size()) {
                xa7Var = (xa7) arrayList.get(this.V0);
                arrayList2.remove(this.V0);
            } else {
                xa7Var = null;
            }
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                int nextInt = Utilities.b.nextInt(arrayList2.size());
                arrayList3.add((xa7) arrayList2.get(nextInt));
                arrayList2.remove(nextInt);
            }
            if (xa7Var != null) {
                arrayList3.add(xa7Var);
                this.V0 = arrayList3.size() - 1;
            }
        }
    }

    public final boolean b() {
        xa7 xa7Var = this.v0;
        if (xa7Var != null) {
            if ((xa7Var.K3() || xa7.T4(this.v0.k) || this.v0.i4()) && !this.v0.U4() && !this.v0.h4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c(xa7 xa7Var) {
        if (xa7Var != null && !this.c0.isEmpty()) {
            for (int i = 0; i < this.c0.size(); i++) {
                vu6 vu6Var = (vu6) this.c0.get(i);
                xa7 xa7Var2 = vu6Var.a;
                if (xa7Var2.T(xa7Var) && xa7Var2.K1 == xa7Var.K1) {
                    if (i == 0) {
                        synchronized (this.b) {
                            vu6Var.b.V = true;
                        }
                        return;
                    }
                    this.a0.remove((vu6) this.c0.remove(i));
                    e(true);
                    return;
                }
            }
        }
    }

    public final void d(xa7 xa7Var) {
        byte b;
        int i;
        int requestAudioFocus;
        if (!xa7.T4(xa7Var.k) && !xa7Var.i4()) {
            b = 1;
        } else if (this.M) {
            b = 3;
        } else {
            b = 2;
        }
        if (this.V != b) {
            this.V = b;
            if (b == 3) {
                requestAudioFocus = mx7.p0.requestAudioFocus(this, 0, 1);
            } else {
                AudioManager audioManager = mx7.p0;
                if (b == 2 && !doa.B0) {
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
        dj7 dj7Var;
        xa7 xa7Var;
        ArrayList arrayList;
        char c;
        int indexOf;
        int i3 = 0;
        if (i != ov7.a2 && i != ov7.T1) {
            if (i == ov7.v) {
                if (!((Boolean) objArr[2]).booleanValue()) {
                    long longValue = ((Long) objArr[1]).longValue();
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    xa7 xa7Var2 = this.v0;
                    if (xa7Var2 != null && longValue == xa7Var2.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(xa7Var2.f1()))) {
                        l(true, true, false, false);
                    }
                    ArrayList arrayList3 = this.f0;
                    if (arrayList3 != null && !arrayList3.isEmpty() && longValue == ((xa7) this.f0.get(0)).k.peer_id.channel_id) {
                        while (i3 < arrayList2.size()) {
                            Integer num = (Integer) arrayList2.get(i3);
                            xa7 xa7Var3 = (xa7) this.g0.get(num.intValue());
                            this.g0.remove(num.intValue());
                            if (xa7Var3 != null) {
                                this.f0.remove(xa7Var3);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == ov7.g0) {
                long longValue2 = ((Long) objArr[0]).longValue();
                xa7 xa7Var4 = this.v0;
                if (xa7Var4 != null && xa7.B0(xa7Var4.k) == longValue2) {
                    l(false, true, false, false);
                    return;
                }
                return;
            } else {
                int i4 = ov7.M0;
                int[] iArr = this.c1;
                HashMap hashMap = this.T0;
                ArrayList arrayList4 = this.S0;
                if (i == i4) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    long longValue4 = ((Long) objArr[3]).longValue();
                    xa7 xa7Var5 = this.v0;
                    if (xa7Var5 != null && xa7Var5.K3() && xa7.B0(this.v0.k) == longValue3 && this.b1 == longValue4 && !this.v0.r1) {
                        arrayList4.addAll(0, (ArrayList) objArr[1]);
                        arrayList4.addAll((ArrayList) objArr[2]);
                        int size = arrayList4.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            xa7 xa7Var6 = (xa7) arrayList4.get(i5);
                            hashMap.put(Integer.valueOf(xa7Var6.f1()), xa7Var6);
                            iArr[0] = Math.min(iArr[0], xa7Var6.f1());
                        }
                        s0();
                        if (doa.J0) {
                            a();
                        } else {
                            xa7 xa7Var7 = this.v0;
                            if (xa7Var7 != null && (indexOf = arrayList4.indexOf(xa7Var7)) >= 0) {
                                this.V0 = indexOf;
                            }
                        }
                        this.a1 = ConnectionsManager.generateClassGuid();
                        return;
                    }
                    return;
                }
                int i6 = ov7.X;
                int i7 = ov7.N0;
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
                            xa7 xa7Var8 = (xa7) arrayList5.get(i9);
                            if (!xa7Var8.U4() && !hashMap.containsKey(Integer.valueOf(xa7Var8.f1()))) {
                                i8++;
                                arrayList4.add(0, xa7Var8);
                                hashMap.put(Integer.valueOf(xa7Var8.f1()), xa7Var8);
                                iArr[c] = Math.min(iArr[c], xa7Var8.f1());
                            }
                        }
                        s0();
                        int indexOf2 = arrayList4.indexOf(this.v0);
                        if (indexOf2 >= 0) {
                            this.V0 = indexOf2;
                        }
                        this.Y0 = false;
                        if (doa.J0) {
                            a();
                        }
                        if (i8 != 0) {
                            ov7.f(this.v0.K1).k(i7, Integer.valueOf(i8));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    if (!((Boolean) objArr[2]).booleanValue() && (arrayList = this.f0) != null && !arrayList.isEmpty() && ((Long) objArr[0]).longValue() == xa7.B0(((xa7) this.f0.get(0)).k)) {
                        ArrayList arrayList6 = (ArrayList) objArr[1];
                        while (i3 < arrayList6.size()) {
                            xa7 xa7Var9 = (xa7) arrayList6.get(i3);
                            if ((xa7.T4(xa7Var9.k) || xa7Var9.i4()) && !xa7Var9.U4() && !xa7Var9.h4() && (!this.e0 || (xa7Var9.k.media_unread && !xa7Var9.P3()))) {
                                this.f0.add(xa7Var9);
                                this.g0.put(xa7Var9.f1(), xa7Var9);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                } else if (i == ov7.M4) {
                    mpc mpcVar = (mpc) objArr[0];
                    if (this.F0 != mpcVar && this.j0 != mpcVar) {
                        xa7 xa7Var10 = this.v0;
                        if (xa7Var10 != null && H(xa7Var10) && !G() && (xa7Var10.K3() || xa7.T4(xa7Var10.k))) {
                            this.i0 = true;
                        }
                        P(xa7Var10, true);
                        return;
                    }
                    return;
                } else if (i == ov7.X3 && (dj7Var = this.R0) != null && objArr[0] == dj7Var) {
                    int size2 = dj7Var.c.size() - arrayList4.size();
                    arrayList4.clear();
                    arrayList4.addAll(this.R0.c);
                    s0();
                    if (doa.J0) {
                        a();
                    } else {
                        xa7 xa7Var11 = this.v0;
                        if (xa7Var11 != null) {
                            int indexOf3 = arrayList4.indexOf(xa7Var11);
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
                                    Q((xa7) arrayList4.get(0));
                                }
                            }
                        }
                    }
                    if (size2 != 0 && (xa7Var = this.v0) != null) {
                        ov7.f(xa7Var.K1).k(i7, Integer.valueOf(size2));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
        }
        String str = (String) objArr[0];
        xa7 xa7Var12 = this.v0;
        if (xa7Var12 != null && xa7Var12.K1 == i2 && uf4.s(null, xa7Var12.F0()).equals(str)) {
            if (this.B0) {
                this.C0 = true;
                Q(this.v0);
            } else if (this.E0 == null) {
                try {
                    uf4.H(wkc.t0);
                    this.E0 = o10.a(uf4.O(this.v0.k, false, true));
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        }
    }

    public final void e(boolean z) {
        vu6 vu6Var;
        if (!this.a0.isEmpty()) {
            vu6Var = (vu6) this.a0.get(0);
            this.b0 = vu6Var;
        } else {
            vu6Var = null;
            this.b0 = null;
        }
        if (vu6Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, VideoEncodingService.class));
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            } else if (z) {
                vu6 vu6Var2 = y().b0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != vu6Var2) {
                    if (vu6Var2 != null) {
                        videoEncodingService.a(vu6Var2);
                    } else {
                        videoEncodingService.stopSelf();
                    }
                }
            }
        }
    }

    public final boolean e0(xa7 xa7Var, boolean z, boolean z2, boolean z3) {
        qoc qocVar;
        if (xa7Var != null) {
            qocVar = xa7Var.r0;
        } else {
            qocVar = null;
        }
        if (xa7Var != null && qocVar != null) {
            ArrayList arrayList = this.c0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(xa7Var.k.attachPath).delete();
                }
            }
            ?? obj = new Object();
            obj.a = xa7Var;
            obj.c = xa7Var.K1;
            obj.b = qocVar;
            obj.d = z3;
            arrayList.add(obj);
            if (z2) {
                this.a0.add(obj);
                e(false);
            }
            if (arrayList.size() == 1) {
                x0();
            }
            return true;
        }
        return false;
    }

    public final void f(int i) {
        ArrayList arrayList;
        boolean z;
        int i2;
        File O;
        it3 q = it3.q(i);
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
        if (doa.J0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (arrayList != null && arrayList.size() >= 2) {
            if (this.R0 != null) {
                if (!doa.K0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = doa.K0;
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
                xa7 xa7Var = (xa7) arrayList.get(i2);
                File file = null;
                if (!TextUtils.isEmpty(xa7Var.k.attachPath)) {
                    File file2 = new File(xa7Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    uf4.H(i);
                    O = uf4.O(xa7Var.k, false, true);
                }
                O.exists();
                if (O != file && !O.exists() && xa7Var.K3()) {
                    uf4 H = uf4.H(i);
                    TLRPC.Document F0 = xa7Var.F0();
                    if (!xa7.V5(xa7Var.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, xa7Var, 0, i3);
                }
            }
        }
    }

    public final void f0(xa7 xa7Var, float f) {
        xa7 xa7Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && xa7Var != null && xa7Var2 != null && K(xa7Var)) {
            try {
                mpc mpcVar = this.j0;
                if (mpcVar != null) {
                    long U = mpcVar.U();
                    if (U == -9223372036854775807L) {
                        this.u0 = f;
                    } else {
                        xa7Var2.b0 = f;
                        long j = (int) (((float) U) * f);
                        this.j0.p0(j, false);
                        xa7Var2.e0 = j;
                        if (!this.H1) {
                            gp.x(j);
                        }
                    }
                } else {
                    mpc mpcVar2 = this.F0;
                    if (mpcVar2 != null) {
                        mpcVar2.o0(((float) mpcVar2.U()) * f);
                        if (!this.H1) {
                            gp.x(((float) this.F0.U()) * f);
                        }
                    }
                }
                ov7.f(xa7Var.K1).k(ov7.k2, Integer.valueOf(xa7Var2.f1()), Float.valueOf(f));
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public final void g(int i) {
        File O;
        ArrayList arrayList = this.f0;
        if (arrayList != null) {
            int i2 = 2;
            if (arrayList.size() >= 2) {
                xa7 xa7Var = (xa7) this.f0.get(1);
                String str = xa7Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(xa7Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    uf4.H(i);
                    O = uf4.O(xa7Var.k, false, true);
                }
                O.exists();
                if (O != file && !O.exists()) {
                    uf4 H = uf4.H(i);
                    TLRPC.Document F0 = xa7Var.F0();
                    if (!xa7.V5(xa7Var.k)) {
                        i2 = 0;
                    }
                    H.Z(F0, xa7Var, 0, i2);
                }
            }
        }
    }

    public final void g0(xa7 xa7Var, long j) {
        long j2;
        xa7 xa7Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && xa7Var != null) {
            int i = xa7Var.K1;
            if (xa7Var2 != null && K(xa7Var)) {
                try {
                    mpc mpcVar = this.j0;
                    if (mpcVar != null) {
                        j2 = mpcVar.U();
                        if (j2 != -9223372036854775807L) {
                            xa7Var2.b0 = Utilities.l(((float) j) / ((float) j2));
                        }
                        this.j0.p0(j, false);
                        xa7Var2.e0 = j;
                        xa7Var2.i0 = (int) (j / 1000);
                        if (!this.H1) {
                            gp.x(j);
                        }
                    } else {
                        mpc mpcVar2 = this.F0;
                        if (mpcVar2 != null) {
                            j2 = mpcVar2.U();
                            this.F0.o0(j);
                            if (!this.H1) {
                                gp.x(j);
                            }
                        } else {
                            j2 = 1;
                        }
                    }
                    if (j2 != 0) {
                        ov7.f(i).k(ov7.k2, Integer.valueOf(xa7Var2.f1()), Float.valueOf(Utilities.l(((float) j) / ((float) j2))));
                        if (this.h0) {
                            ov7.f(i).k(ov7.g2, Integer.valueOf(xa7Var2.f1()), Float.valueOf(xa7Var2.b0));
                        }
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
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

    public final void i(boolean z) {
        boolean z2;
        File file;
        if (this.y1) {
            if (this.x1 != null) {
                bm.r(this.x1);
                this.x1 = null;
            }
            if (!z && this.w1 != null) {
                z2 = this.w1.a();
            } else {
                z2 = false;
            }
            if (!z2 && this.w1 != null) {
                b40 b40Var = this.w1;
                b40Var.h = false;
                b40Var.b.b();
            }
            if (z2 && (file = this.h1) != null) {
                Set set = c80.a;
                String absolutePath = file.getAbsolutePath();
                if (absolutePath != null) {
                    c80.a.remove(absolutePath);
                }
            }
            t(!z);
            return;
        }
        this.y0 = false;
        this.r = false;
        this.P = false;
    }

    public final void i0(boolean z) {
        Bitmap bitmap;
        boolean z2;
        if (this.M0 != null && this.F0 != null) {
            dx9 dx9Var = this.I0;
            if (z) {
                if (dx9Var != null) {
                    bitmap = dx9Var.a.d();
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
                        this.M0.addView(this.J0, x2f.c(-1.0f, -1));
                    }
                    n();
                    return;
                }
                return;
            }
            if (dx9Var == null) {
                r0(v());
            }
            if (this.I0 != null && this.M0.getParent() != null) {
                E();
                this.O0.removeView(this.M0);
            }
        }
    }

    public final void j() {
        l(true, true, false, false);
        this.E0 = null;
        this.C0 = false;
        for (int i = 0; i < 4; i++) {
            it3 q = it3.q(i);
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

    public final void j0(int i) {
        boolean z = doa.J0;
        if (i == 2) {
            doa.J0 = true;
            doa.K0 = false;
        } else if (i == 1) {
            doa.K0 = true;
            doa.J0 = false;
        } else {
            doa.K0 = false;
            doa.J0 = false;
        }
        MediaController y = y();
        xa7 xa7Var = y.v0;
        if (xa7Var != null && xa7Var.K3()) {
            y.f(y.v0.K1);
        }
        SharedPreferences.Editor edit = ij7.e1().edit();
        edit.putBoolean("shuffleMusic", doa.J0);
        edit.putBoolean("playOrderReversed", doa.K0);
        edit.apply();
        boolean z2 = doa.J0;
        if (z != z2) {
            if (z2) {
                a();
                return;
            }
            xa7 xa7Var2 = this.v0;
            if (xa7Var2 != null) {
                int indexOf = this.S0.indexOf(xa7Var2);
                this.V0 = indexOf;
                if (indexOf == -1) {
                    m();
                    l(true, true, false, false);
                }
            }
        }
    }

    public final void k(boolean z, boolean z2) {
        l(z, z2, false, false);
    }

    public final void k0(boolean z, float f) {
        String str;
        float f2;
        String str2;
        if (z) {
            if (this.r0 >= 6.0f && f == 1.0f && this.v0 != null) {
                this.j0.f0();
                xa7 xa7Var = this.v0;
                bm.g3(new cu(this, xa7Var, xa7Var.b0, (byte) 1), 50L);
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
        mpc mpcVar = this.j0;
        if (mpcVar != null) {
            mpcVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            mpc mpcVar2 = this.F0;
            if (mpcVar2 != null) {
                mpcVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor edit = ij7.e1().edit();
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
        ov7.e().k(ov7.O4, new Object[0]);
        if (!this.H1) {
            gp.B(f);
        }
    }

    public final void l(boolean r20, boolean r21, boolean r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.l(boolean, boolean, boolean, boolean):void");
    }

    public final void l0() {
        float f;
        try {
            if (this.Y != 1) {
                f = 1.0f;
            } else {
                f = 0.2f;
            }
            mpc mpcVar = this.j0;
            float f2 = 0.0f;
            if (mpcVar != null) {
                if (!gp.w()) {
                    f2 = f * this.D1;
                }
                mpcVar.A0(f2);
                return;
            }
            mpc mpcVar2 = this.F0;
            if (mpcVar2 != null) {
                if (gp.w()) {
                    f = 0.0f;
                }
                mpcVar2.A0(f);
            }
        } catch (Exception e) {
            zf4.g(e, true);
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

    public final boolean m0(ArrayList arrayList, xa7 xa7Var, long j, boolean z, ru6 ru6Var, long j2) {
        HashMap hashMap;
        xa7 xa7Var2 = this.v0;
        ArrayList arrayList2 = this.S0;
        if (xa7Var2 == xa7Var) {
            int indexOf = arrayList2.indexOf(xa7Var);
            if (indexOf >= 0) {
                this.V0 = indexOf;
            }
            return Q(xa7Var);
        }
        this.W0 = !z;
        this.Z0 = j;
        this.C0 = !arrayList2.isEmpty();
        m();
        this.D0 = ru6Var;
        this.b1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && ri3.B(xa7.B0(((xa7) arrayList.get(0)).k))) {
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
            xa7 xa7Var3 = (xa7) arrayList.get(size);
            if (xa7Var3.K3()) {
                int f1 = xa7Var3.f1();
                if (f1 > 0 || z2) {
                    i = Math.min(i, f1);
                    i2 = Math.max(i2, f1);
                }
                arrayList2.add(xa7Var3);
                hashMap.put(Integer.valueOf(f1), xa7Var3);
            }
            size--;
        }
        s0();
        int indexOf2 = arrayList2.indexOf(xa7Var);
        this.V0 = indexOf2;
        if (indexOf2 == -1) {
            m();
            this.V0 = arrayList2.size();
            arrayList2.add(xa7Var);
            hashMap.put(Integer.valueOf(xa7Var.f1()), xa7Var);
        }
        if (xa7Var.K3() && !xa7Var.r1) {
            if (doa.J0) {
                a();
            }
            if (z) {
                if (this.D0 == null) {
                    final my6 d0 = my6.d0(xa7Var.K1);
                    final long B0 = xa7.B0(xa7Var.k);
                    final long j3 = this.b1;
                    final long j4 = i;
                    final long j5 = i2;
                    d0.getMessagesStorage().a.b(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.sx6.run():void");
                        }
                    });
                } else {
                    this.a1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return Q(xa7Var);
    }

    public final void n() {
        dx9 dx9Var = this.I0;
        if (dx9Var != null) {
            this.I0 = null;
            dx9Var.a();
        }
    }

    public final void n0(boolean z) {
        rp4 rp4Var;
        float f;
        float f2;
        dx9 dx9Var = this.I0;
        if (dx9Var != null && (rp4Var = dx9Var.a.e) != null && rp4Var.P != z && rp4Var.j != null) {
            rp4Var.P = z;
            if (z) {
                rp4Var.d();
            }
            AnimatorSet animatorSet = rp4Var.Q;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            rp4Var.Q = animatorSet2;
            animatorSet2.setDuration(150L);
            rp4Var.Q.setInterpolator(f73.f);
            AnimatorSet animatorSet3 = rp4Var.Q;
            qp4 qp4Var = rp4Var.j;
            Property property = View.ALPHA;
            float f3 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qp4Var, property, f);
            qp4 qp4Var2 = rp4Var.j;
            Property property2 = View.SCALE_X;
            if (z) {
                f2 = 0.8f;
            } else {
                f2 = 1.0f;
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(qp4Var2, property2, f2);
            qp4 qp4Var3 = rp4Var.j;
            Property property3 = View.SCALE_Y;
            if (z) {
                f3 = 0.8f;
            }
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(qp4Var3, property3, f3));
            rp4Var.Q.start();
        }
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
        E0(file, j, bArr);
        if (this.s1 == 3) {
            this.B1 = t30Var;
            if (this.w1 != null) {
                b40 b40Var = this.w1;
                b40Var.b.q();
                b40Var.i = true;
                this.w1 = null;
            }
            W(false);
            h0(false);
            return;
        }
        my6.d0(this.g1).E1(this.j1, this.k1, null);
        if (this.s1 == 1) {
            TLRPC.TL_document tL_document2 = this.e1;
            String absolutePath = file.getAbsolutePath();
            long j2 = this.j1;
            xa7 xa7Var = this.n1;
            xa7 xa7Var2 = this.o1;
            boolean z = this.t1;
            int i2 = this.u1;
            if (this.v1) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            lga f = lga.f(tL_document2, null, absolutePath, j2, xa7Var, xa7Var2, null, null, null, null, z, i2, 0, i, null, null, false);
            f.T = this.l1;
            f.V = this.m1;
            f.H = this.p1;
            f.K = this.q1;
            f.S = 0L;
            nga.B(this.g1).q0(f);
        }
        ov7 f2 = ov7.f(this.g1);
        int i3 = ov7.t2;
        Integer valueOf = Integer.valueOf(this.f1);
        if (this.s1 == 2) {
            TLRPC.TL_document tL_document3 = this.e1;
            str = file.getAbsolutePath();
            tL_document = tL_document3;
        } else {
            tL_document = null;
        }
        f2.k(i3, valueOf, tL_document, str);
        t(true);
    }

    public final void o0(TextureView textureView, gy gyVar, FrameLayout frameLayout, boolean z) {
        boolean z2;
        if (textureView != null) {
            if (!z && this.H0 == textureView) {
                if (this.F0 != null && this.I0 == null) {
                    r0(v());
                }
                E();
                this.H0 = null;
                this.M0 = null;
                this.O0 = null;
            } else if (this.F0 != null && textureView != this.H0) {
                E();
                if (gyVar != null && gyVar.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.N0 = z2;
                this.H0 = textureView;
                if (this.I0 == null) {
                    this.F0.z0(textureView);
                }
                this.M0 = gyVar;
                this.O0 = frameLayout;
                if (this.Q0 && gyVar != null) {
                    gyVar.a(this.P0, 0);
                }
            }
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
        bm.f3(new f33(this, i, (byte) 23));
    }

    @Override
    public final void onSensorChanged(android.hardware.SensorEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.onSensorChanged(android.hardware.SensorEvent):void");
    }

    public final void p0() {
        this.M = true;
        AudioManager audioManager = mx7.p0;
        audioManager.setBluetoothScoOn(false);
        audioManager.setSpeakerphoneOn(false);
    }

    public final void q0(ArrayList arrayList, boolean z) {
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
                xa7 xa7Var = (xa7) this.f0.get(i);
                this.g0.put(xa7Var.f1(), xa7Var);
            }
        }
    }

    public final void r0(Bitmap bitmap) {
        if (this.F0 != null) {
            dx9 dx9Var = this.I0;
            if (dx9Var == null) {
                if (this.K0 == null) {
                    return;
                }
                dx9 dx9Var2 = new dx9();
                this.I0 = dx9Var2;
                try {
                    dx9Var2.b = dx9Var2.a.i(this.K0, bitmap, true);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                if (dx9Var2.b == null) {
                    this.I0 = null;
                    dx9Var2.a();
                    return;
                }
            } else {
                dx9Var.a.e();
            }
            E();
            this.F0.z0(this.I0.b);
        }
    }

    public final void s0() {
        Collections.sort(this.S0, new rf6((byte) 4));
    }

    public final void t(boolean z) {
        File file;
        W(false);
        h0(false);
        if (this.w1 != null) {
            b40 b40Var = this.w1;
            b40Var.b.q();
            b40Var.i = true;
            this.w1 = null;
        }
        if (!z && (file = this.h1) != null) {
            Set set = c80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                c80.a.remove(absolutePath);
            }
            this.h1.delete();
        }
        X();
        this.y0 = false;
        this.r = false;
        this.P = false;
    }

    public final void t0(boolean z) {
        boolean z2;
        xa7 xa7Var = this.v0;
        if (xa7Var != null) {
            int i = 0;
            ov7.f(xa7Var.K1).k(ov7.v2, Boolean.valueOf(this.M));
            mpc mpcVar = this.F0;
            if (mpcVar != null) {
                if (!this.M) {
                    i = 3;
                }
                mpcVar.w0(i);
                if (!z) {
                    if (this.F0.S() < 1000) {
                        this.F0.o0(0L);
                    }
                    this.F0.g0();
                    return;
                }
                P(this.v0, true);
                return;
            }
            mpc mpcVar2 = this.j0;
            if (mpcVar2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            xa7 xa7Var2 = this.v0;
            float f = xa7Var2.b0;
            int i2 = xa7Var2.j0;
            if (!z && mpcVar2 != null && mpcVar2.c0() && i2 * f <= 1.0f) {
                xa7Var2.b0 = 0.0f;
            } else {
                xa7Var2.b0 = f;
            }
            l(false, true, false, false);
            Q(xa7Var2);
            if (z) {
                if (z2) {
                    bm.g3(new lo6(this, xa7Var2, (byte) 6), 100L);
                } else {
                    P(xa7Var2, true);
                }
            }
        }
    }

    public final void u0(xa7 xa7Var) {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
            xa7Var.T0();
            Timer timer2 = new Timer();
            this.z0 = timer2;
            timer2.schedule(new z03(this, xa7Var, (byte) 2), 0L, 17L);
        }
    }

    public final Bitmap v() {
        gy gyVar;
        if (this.H0 != null && (gyVar = this.M0) != null && gyVar.getParent() != null && this.H0.isAvailable()) {
            try {
                return this.H0.getBitmap();
            } catch (Throwable th) {
                zf4.g(th, true);
            }
        }
        return null;
    }

    public final void v0(gw1 gw1Var) {
        if (gw1Var != null) {
            if ((this.f != null || this.n != null) && this.e != null) {
                if (!doa.k(false)) {
                    xa7 xa7Var = this.v0;
                    if (xa7Var != null) {
                        if (!xa7.T4(xa7Var.k) && !this.v0.i4()) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.s = gw1Var;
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
                    Utilities.e.b(new st6(this, (byte) 3));
                    this.Q = true;
                }
            }
        }
    }

    public final defpackage.ak2 w() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.w():ak2");
    }

    public final void w0(int i, long j, xa7 xa7Var, xa7 xa7Var2, TL_stories.StoryItem storyItem, int i2, boolean z, xda xdaVar, long j2, md7 md7Var) {
        boolean z2;
        long c2;
        long j3;
        xa7 xa7Var3 = this.v0;
        if (xa7Var3 != null && H(xa7Var3) && !G()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.y0 = z;
        W(true);
        try {
            this.L0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (this.y1 && !V()) {
            bm.f3(new qv2(i, i2, (byte) 5));
            return;
        }
        this.y1 = true;
        this.z1 = false;
        this.A1 = false;
        this.g1 = i;
        this.f1 = i2;
        this.j1 = j;
        this.l1 = j2;
        this.m1 = md7Var;
        if (xa7Var2 == null) {
            c2 = 0;
        } else {
            c2 = xa7.c2(i, xa7Var2.k, false, false);
        }
        this.k1 = c2;
        this.n1 = xa7Var;
        this.o1 = xa7Var2;
        this.p1 = storyItem;
        this.q1 = xdaVar;
        this.h1 = null;
        this.i1 = 0L;
        this.s1 = (byte) 0;
        this.x1 = new tt6(this, i, j, i2, (byte) 0);
        tt6 tt6Var = this.x1;
        if (z2) {
            j3 = 500;
        } else {
            j3 = 50;
        }
        bm.g3(tt6Var, j3);
    }

    public final void x0() {
        if (!this.c0.isEmpty()) {
            vu6 vu6Var = (vu6) this.c0.get(0);
            qoc qocVar = vu6Var.b;
            synchronized (this.b) {
                if (qocVar != null) {
                    qocVar.V = false;
                }
            }
            new Thread(new d86(vu6Var, (byte) 22)).start();
        }
    }

    public final void y0() {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        }
    }

    public final float z(boolean z) {
        if (z) {
            return this.r0;
        }
        return this.q0;
    }

    public final void z0(gw1 gw1Var, boolean z, boolean z2) {
        int i;
        if (this.P) {
            this.P = false;
            return;
        }
        if (z2) {
            if (this.e1 != null && !J()) {
                B0(false);
            } else {
                if (z) {
                    i = 2;
                } else {
                    i = 0;
                }
                A0(i, 0, false, false);
            }
        }
        if (this.Q && !this.P) {
            if ((this.f != null || this.n != null) && this.e != null && this.s == gw1Var) {
                this.s = null;
                this.Q = false;
                this.w = false;
                this.J = false;
                this.r = false;
                this.M = false;
                Utilities.e.b(new st6(this, (byte) 2));
                PowerManager.WakeLock wakeLock = this.d;
                if (wakeLock != null && wakeLock.isHeld()) {
                    this.d.release();
                }
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
