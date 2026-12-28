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
public class MediaController implements AudioManager.OnAudioFocusChangeListener, uv7, SensorEventListener {
    public static final ConcurrentHashMap N1 = new ConcurrentHashMap();
    public static volatile MediaController O1;
    public static long P1;
    public static boolean Q1;
    public su6 A0;
    public volatile zt6 A1;
    public boolean B0;
    public boolean B1;
    public boolean C1;
    public boolean D1;
    public boolean E0;
    public n40 E1;
    public boolean F0;
    public ny6 F1;
    public vu6 G0;
    public float G1;
    public byte H;
    public h20 H0;
    public ValueAnimator H1;
    public int I;
    public ccf I0;
    public int J;
    public boolean J0;
    public bx J1;
    public long K;
    public TextureView K0;
    public boolean K1;
    public ow9 L0;
    public sm4 L1;
    public boolean M;
    public ImageView M0;
    public xu6 M1;
    public boolean N;
    public LaunchActivity N0;
    public ViewGroup O0;
    public boolean P;
    public ry P0;
    public boolean Q;
    public boolean Q0;
    public boolean R;
    public FrameLayout R0;
    public boolean S;
    public float S0;
    public boolean T;
    public boolean T0;
    public float U;
    public bj7 U0;
    public byte Y;
    public int Y0;
    public boolean Z;
    public boolean Z0;
    public boolean a0;
    public boolean b1;
    public SensorManager c;
    public boolean c0;
    public long c1;
    public PowerManager.WakeLock d;
    public int d1;
    public Sensor e;
    public zu6 e0;
    public long e1;
    public Sensor f;
    public Sensor h;
    public boolean h0;
    public TLRPC.TL_document h1;
    public ArrayList i0;
    public SparseArray j0;
    public int j1;
    public File k1;
    public long l1;
    public long m1;
    public Sensor n;
    public long n1;
    public long o1;
    public boolean p0;
    public hd7 p1;
    public int q0;
    public xa7 q1;
    public boolean r;
    public String r0;
    public xa7 r1;
    public yv1 s;
    public long s0;
    public TL_stories.StoryItem s1;
    public fda t1;
    public byte v1;
    public boolean w;
    public boolean w1;
    public long x;
    public float x0;
    public int x1;
    public int y;
    public xa7 y0;
    public boolean y1;
    public xa7 z0;
    public volatile v40 z1;
    public final w10 a = new w10(this, (byte) 1);
    public final Object b = new Object();
    public long L = 0;
    public float O = -100.0f;
    public final float[] V = new float[3];
    public final float[] W = new float[3];
    public final float[] X = new float[3];
    public byte b0 = 0;
    public final ArrayList d0 = new ArrayList();
    public final ArrayList f0 = new ArrayList();
    public final HashMap g0 = new HashMap();
    public boolean k0 = false;
    public boolean l0 = false;
    public ccf m0 = null;
    public ccf n0 = null;
    public int o0 = 0;
    public float t0 = 1.0f;
    public float u0 = 1.0f;
    public float v0 = 1.0f;
    public float w0 = 1.0f;
    public Timer C0 = null;
    public final Object D0 = new Object();
    public final ArrayList V0 = new ArrayList();
    public final HashMap W0 = new HashMap();
    public final ArrayList X0 = new ArrayList();
    public final boolean[] a1 = {false, false};
    public final int[] f1 = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    public final hu6 g1 = new hu6(this);
    public int i1 = -1;
    public final Object u1 = new Object();
    public final bg0 I1 = new bg0(this, (byte) 7);

    public MediaController() {
        Utilities.e.b(new xt6(this, (byte) 0));
        nm.h3(new xt6(this, (byte) 1));
    }

    public static int B(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            tg4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            tg4.g(th, true);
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
                                tg4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                tg4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    tg4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void G0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = vs8.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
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
            as3.d(emb.j(length, "XMP segment too large: "));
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
                                    tg4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                tg4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    tg4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void M() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            nm.h3(new yt6((byte) 0));
        } else {
            rz4.a().b(0);
        }
    }

    public static int O(int r5, int r6, int r7, int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.O(int, int, int, int, int):int");
    }

    public static void a0(String str, String str2, Context context, d8f d8fVar) {
        ze zeVar;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && context != null) {
            File file = new File(str);
            File file2 = new File(str2);
            if (file.exists() && file2.exists()) {
                if (!nm.K1(Uri.fromFile(file), 0) && !nm.K1(Uri.fromFile(file2), 0)) {
                    boolean[] zArr = {false};
                    boolean[] zArr2 = new boolean[1];
                    try {
                        ze zeVar2 = new ze(2, null, context);
                        zeVar2.n(ki6.M0(2131748418, null));
                        zeVar2.setCanceledOnTouchOutside(false);
                        zeVar2.setCancelable(true);
                        zeVar2.setOnCancelListener(new lp1(zArr, (byte) 3));
                        nm.i3(new au6(zArr2, zeVar2, (byte) 1), 250L);
                        zeVar = zeVar2;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        zeVar = null;
                    }
                    new Thread(new jf7(file, file2, zArr, d8fVar, zeVar, zArr2)).start();
                    return;
                }
                return;
            }
            b0(str, context, 0, null, null, d8fVar);
        }
    }

    public static void b0(java.lang.String r14, android.content.Context r15, int r16, java.lang.String r17, java.lang.String r18, defpackage.d8f r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.b0(java.lang.String, android.content.Context, int, java.lang.String, java.lang.String, d8f):void");
    }

    public static Uri c0(int i, File file, String str) {
        Uri contentUri;
        try {
            ContentValues contentValues = new ContentValues();
            String F = og4.F(file);
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(F);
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
                    str = nm.q0(0, F);
                }
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", mimeTypeFromExtension);
            } else if (i == 1) {
                if (str == null) {
                    str = nm.q0(1, F);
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
                nm.D(fileInputStream, a.b.getContentResolver().openOutputStream(insert));
                fileInputStream.close();
            }
            return insert;
        } catch (Exception e) {
            tg4.g(e, true);
            return null;
        }
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static void d0(Context context, j5 j5Var, ArrayList arrayList, ql7 ql7Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        ru6 ru6Var = new ru6(context, j5Var, arrayList, ql7Var);
        nm.i3(new qu6(ru6Var, (byte) 2), 250L);
        new Thread(new qu6(ru6Var, (byte) 3)).start();
    }

    public static native byte[] getWaveform(String str);

    public static void h0(boolean r4) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.h0(boolean):void");
    }

    public static native int isOpusFile(String str);

    public static java.lang.String o(long r15, android.net.Uri r17, java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.o(long, android.net.Uri, java.lang.String):java.lang.String");
    }

    public static File p(String str) {
        int lastIndexOf;
        File file;
        try {
            File j1 = nm.j1();
            j1.mkdirs();
            if (nm.K1(Uri.fromFile(j1), 0)) {
                return null;
            }
            int i = 0;
            do {
                File j12 = nm.j1();
                if (i == 0) {
                    file = new File(j12, str);
                } else {
                    if (str.lastIndexOf(".") > 0) {
                        file = new File(j12, str.substring(0, lastIndexOf) + " (" + i + ")" + str.substring(lastIndexOf));
                    } else {
                        file = new File(j12, str + " (" + i + ")");
                    }
                }
                i++;
            } while (file.exists());
            return file;
        } catch (Exception e) {
            tg4.g(e, true);
            return null;
        }
    }

    public static int q(int r5, int r6, int r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.q(int, int, int, boolean):int");
    }

    public static int r(MediaExtractor mediaExtractor, boolean z) {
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

    public static boolean t() {
        AudioDeviceInfo[] devices;
        try {
            for (AudioDeviceInfo audioDeviceInfo : xx7.s0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            tg4.g(e, true);
            return false;
        }
    }

    public static java.lang.String w(android.net.Uri r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.w(android.net.Uri):java.lang.String");
    }

    public static MediaController x() {
        MediaController mediaController;
        MediaController mediaController2 = O1;
        if (mediaController2 == null) {
            synchronized (MediaController.class) {
                mediaController = O1;
                if (mediaController == null) {
                    mediaController = new MediaController();
                    O1 = mediaController;
                }
            }
            return mediaController;
        }
        return mediaController2;
    }

    public final long A(xa7 xa7Var) {
        long j;
        xa7 xa7Var2 = this.y0;
        if (this.I0 != null && this.m0 == null && xa7Var != null && xa7Var2 != null && K(xa7Var)) {
            try {
                ccf ccfVar = this.I0;
                long S = ccfVar.S();
                dsa dsaVar = ccfVar.j0;
                if (dsaVar != null) {
                    long nanoTime = System.nanoTime();
                    synchronized (dsaVar) {
                        long j2 = Long.MIN_VALUE;
                        long j3 = -1;
                        for (int i = 0; i < dsaVar.d; i++) {
                            long j4 = dsaVar.a[i];
                            if (j4 <= nanoTime && j4 > j2) {
                                j3 = dsaVar.b[i];
                                j2 = j4;
                            }
                        }
                        if (j3 < 0) {
                            j = -1;
                        } else {
                            j = j3 / 1000;
                        }
                    }
                    if (j >= 0) {
                        if (Math.abs(j - S) <= 500) {
                            return j;
                        }
                    }
                }
                return S;
            } catch (Exception unused) {
                return -1L;
            }
        }
        return z(xa7Var);
    }

    public final void A0(final int i, int i2, boolean z, boolean z2) {
        if (this.B1) {
            n40 n40Var = this.E1;
            if (n40Var != null) {
                this.E1 = null;
                if (i == 0) {
                    s(false);
                    return;
                }
                this.v1 = i;
                this.w1 = z;
                this.x1 = i2;
                this.y1 = z2;
                n(n40Var);
                return;
            } else if (this.C1) {
                if (this.v1 == 3) {
                    this.v1 = i;
                    this.w1 = z;
                    this.x1 = i2;
                    this.y1 = z2;
                    if (i == 0) {
                        if (this.z1 != null) {
                            v40 v40Var = this.z1;
                            v40Var.h = false;
                            v40Var.b.b();
                        }
                        s(false);
                        return;
                    }
                    return;
                }
                return;
            } else if (i == 2 && this.z1 != null && this.z1.b()) {
                this.B0 = false;
                this.r = false;
                this.S = false;
                return;
            } else {
                if (this.A1 != null) {
                    nm.r(this.A1);
                    this.A1 = null;
                }
                this.C1 = true;
                this.v1 = i;
                this.w1 = z;
                this.x1 = i2;
                this.y1 = z2;
                if (this.z1 == null) {
                    s(false);
                } else {
                    v40 v40Var2 = this.z1;
                    if (i == 0) {
                        v40Var2.h = false;
                        v40Var2.b.b();
                        s(false);
                    } else {
                        v40Var2.h = true;
                        j50 j50Var = v40Var2.b;
                        j50Var.getClass();
                        j50.s();
                        int i3 = j50Var.e().a;
                        if (v40Var2.h && (i3 == 3 || i3 == 5)) {
                            v40Var2.h = false;
                            v40Var2.b.i();
                        }
                    }
                }
                try {
                    this.O0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                final int i4 = this.j1;
                final int i5 = this.i1;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i6;
                        ConcurrentHashMap concurrentHashMap = MediaController.N1;
                        yv7 f = yv7.f(i4);
                        Integer valueOf = Integer.valueOf(i5);
                        if (i == 2) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        f.k(yv7.p2, valueOf, Integer.valueOf(i6));
                    }
                });
                return;
            }
        }
        this.B0 = false;
        this.r = false;
        this.S = false;
    }

    public final void B0(boolean z) {
        if (this.B1) {
            this.D1 = z;
            if (this.z1 != null) {
                if (this.z1.b()) {
                    W(true);
                    h0(true);
                }
                v40 v40Var = this.z1;
                j50 j50Var = v40Var.b;
                j50Var.getClass();
                j50.s();
                int i = j50Var.e().a;
                if (i == 6) {
                    v40Var.j = !v40Var.j;
                    return;
                }
                boolean z2 = false;
                v40Var.j = false;
                if (i == 3) {
                    v40Var.b.o();
                } else if (i == 5) {
                    j50 j50Var2 = v40Var.b;
                    j50Var2.getClass();
                    j50.s();
                    if (j50Var2.G == 5) {
                        j50Var2.h.b("resume requested: trim=" + j50Var2.r + ".." + j50Var2.s + ", sourceDurationMs=" + j50Var2.k());
                        j50Var2.r();
                        j50Var2.u(6);
                        g50 g50Var = j50Var2.z;
                        if (g50Var == null) {
                            j50Var2.h(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j = j50Var2.r;
                        long j2 = j50Var2.s;
                        if (j2 >= j50.t(j50Var2.p)) {
                            z2 = true;
                        }
                        j50Var2.l(1);
                        long j3 = ((j2 - j) * 48000) / 1000;
                        j50Var2.p = j3;
                        j50Var2.r = 0L;
                        j50Var2.s = j50.t(j3);
                        j50Var2.d();
                        j50Var2.h.b("resume prefix selected: source=" + g50Var.b.getName() + ", trim=" + j + ".." + j2);
                        File file = g50Var.b;
                        if (z2) {
                            j2 = -1;
                        }
                        j50Var2.w(j, j2, file);
                    }
                }
            }
        }
    }

    public final boolean C() {
        ArrayList arrayList;
        xa7 xa7Var = this.y0;
        if (xa7Var == null || ((!xa7.e5(xa7Var.k) && !this.y0.t4()) || (arrayList = this.i0) == null || arrayList.size() <= 1 || !this.i0.contains(this.y0) || this.i0.indexOf(this.y0) >= this.i0.size() - 1)) {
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
        int i3 = this.Y0;
        int i4 = 0;
        if (ConnectionsManager.getInstance(b6f.w0).getConnectionState() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.Y0 += i;
        if (z) {
            while (this.Y0 < arrayList.size() && (i2 = this.Y0) >= 0 && ((xa7Var2 = (xa7) arrayList.get(i2)) == null || !xa7Var2.z0)) {
                this.Y0 += i;
            }
        }
        if (this.Y0 < arrayList.size() && this.Y0 >= 0) {
            return false;
        }
        if (this.Y0 >= arrayList.size()) {
            size = 0;
        } else {
            size = arrayList.size() - 1;
        }
        this.Y0 = size;
        if (z) {
            while (true) {
                int i5 = this.Y0;
                if (i5 < 0 || i5 >= arrayList.size()) {
                    break;
                }
                int i6 = this.Y0;
                if (i > 0) {
                    if (i6 > i3) {
                        break;
                    }
                    xa7Var = (xa7) arrayList.get(i6);
                    if (xa7Var == null && xa7Var.z0) {
                        break;
                    }
                    this.Y0 += i;
                } else {
                    if (i6 < i3) {
                        break;
                    }
                    xa7Var = (xa7) arrayList.get(i6);
                    if (xa7Var == null) {
                    }
                    this.Y0 += i;
                }
            }
            if (this.Y0 >= arrayList.size() || this.Y0 < 0) {
                if (this.Y0 < arrayList.size()) {
                    i4 = arrayList.size() - 1;
                }
                this.Y0 = i4;
            }
        }
        return true;
    }

    public final boolean D() {
        if (this.h1 != null) {
            if (J()) {
                yv1 yv1Var = this.s;
                if (yv1Var != null && this.i1 == yv1Var.getClassGuid()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void D0() {
        xa7 xa7Var = this.y0;
        if (xa7Var != null && G() && this.l0 && (xa7.e5(xa7Var.k) || xa7Var.V3())) {
            Q(xa7Var);
        }
        this.l0 = false;
    }

    public final void E() {
        ImageView imageView = this.M0;
        if (imageView != null) {
            nm.F2(imageView);
            this.M0.setImageDrawable(null);
            this.M0 = null;
        }
    }

    public final void E0(File file, long j, byte[] bArr) {
        TLRPC.TL_document tL_document = this.h1;
        if (tL_document == null) {
            return;
        }
        tL_document.date = ConnectionsManager.getInstance(this.j1).getCurrentTime();
        this.h1.size = (int) file.length();
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
        tL_documentAttributeAudio.voice = true;
        tL_documentAttributeAudio.waveform = bArr;
        if (bArr != null) {
            tL_documentAttributeAudio.flags |= 4;
        }
        tL_documentAttributeAudio.duration = j / 1000.0d;
        this.h1.attributes.clear();
        this.h1.attributes.add(tL_documentAttributeAudio);
    }

    public final void F0(xa7 xa7Var, int[] iArr, boolean z, boolean z2, int i) {
        xa7 xa7Var2;
        if (this.I0 != null) {
            if (i != 4 && i != 1) {
                try {
                    this.N0.getWindow().addFlags(128);
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            } else {
                try {
                    this.N0.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
            }
            hu6 hu6Var = this.g1;
            if (i == 3) {
                this.J0 = true;
                xa7 xa7Var3 = this.y0;
                if (xa7Var3 != null && (xa7.Y4(xa7Var3.k) || this.y0.t4())) {
                    nm.r(hu6Var);
                    og4.I(xa7Var.K1).c0(this.y0.I0(), true, false);
                }
                this.T0 = true;
            } else if (i == 2) {
                if (z2 && (xa7Var2 = this.y0) != null) {
                    if (xa7.Y4(xa7Var2.k) || this.y0.t4()) {
                        if (this.J0) {
                            hu6Var.run();
                        } else {
                            nm.i3(hu6Var, 1000L);
                        }
                    }
                }
            } else if (this.I0.c0() && i == 4) {
                xa7 xa7Var4 = this.y0;
                if (xa7Var4 != null && xa7.Y4(xa7Var4.k) && !z && (iArr == null || iArr[0] < 4)) {
                    this.I0.o0(0L);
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
        if (!this.k0 && !this.E0) {
            return false;
        }
        return true;
    }

    public final boolean H(xa7 xa7Var) {
        xa7 xa7Var2;
        boolean z;
        if (xa7Var == null || !xa7Var.k2) {
            if ((this.m0 != null || this.I0 != null) && xa7Var != null && (xa7Var2 = this.y0) != null) {
                long j = xa7Var2.T;
                if (j != 0 && j == xa7Var.T) {
                    z = this.E0;
                } else if (K(xa7Var)) {
                    z = this.E0;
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
        if (this.A1 == null && this.h1 == null) {
            return false;
        }
        return true;
    }

    public final boolean J() {
        if (this.B1 && this.z1 != null && this.z1.b()) {
            return true;
        }
        return false;
    }

    public final boolean K(xa7 xa7Var) {
        boolean z;
        boolean z2;
        xa7 xa7Var2 = this.y0;
        if (xa7Var2 != null && xa7.E0(xa7Var2.k) == xa7.E0(xa7Var.k) && this.y0.j1() == xa7Var.j1()) {
            if (this.y0.T == 0) {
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
        if ((this.m0 != null || this.I0 != null) && xa7Var != null && this.y0 != null && K(xa7Var)) {
            y0();
            try {
                if (this.m0 != null) {
                    if (z && !sp.w() && !xa7.e5(this.y0.k) && this.y0.P0() * (1.0f - this.y0.b0) > 1.0d && LaunchActivity.M1) {
                        ValueAnimator valueAnimator = this.H1;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            this.H1.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        this.H1 = ofFloat;
                        ofFloat.addUpdateListener(this.I1);
                        this.H1.setDuration(300L);
                        this.H1.addListener(new ti4(this, (byte) 26));
                        this.H1.start();
                    } else {
                        this.m0.f0();
                    }
                } else {
                    ccf ccfVar = this.I0;
                    if (ccfVar != null) {
                        ccfVar.f0();
                    }
                }
                this.k0 = true;
                yv7.f(this.y0.K1).k(yv7.i2, Integer.valueOf(this.y0.j1()));
                try {
                    sp.b(1);
                    if (!this.K1) {
                        if (fj2.M().R()) {
                            fj2.M().j0(v());
                        }
                        sp.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
                this.k0 = false;
            }
        }
        return false;
    }

    public final boolean Q(final defpackage.xa7 r42) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.Q(xa7):boolean");
    }

    public final void R(int i) {
        int i2 = this.Y0;
        if (i2 >= 0) {
            ArrayList arrayList = this.V0;
            if (i2 < arrayList.size()) {
                this.Y0 = i;
                this.F0 = true;
                xa7 xa7Var = (xa7) arrayList.get(i);
                if (this.y0 != null && !K(xa7Var)) {
                    this.y0.U5();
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
        if (fna.J0) {
            arrayList = this.X0;
        } else {
            arrayList = this.V0;
        }
        if (z && (((i2 = fna.O0) == 2 || (i2 == 1 && arrayList.size() == 1)) && !this.Z0)) {
            l(false, false, false, false);
            int i3 = this.Y0;
            if (i3 >= 0 && i3 < arrayList.size()) {
                xa7 xa7Var = (xa7) arrayList.get(this.Y0);
                xa7Var.b0 = 0.0f;
                xa7Var.i0 = 0;
                Q(xa7Var);
                return;
            }
            return;
        }
        if (this.U0 != null) {
            if (!fna.K0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = fna.K0;
        }
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        if (C0(i, arrayList) && z && fna.O0 == 0 && !this.Z0) {
            if (this.m0 == null) {
                if (this.I0 != null) {
                    E();
                    this.P0 = null;
                    this.R0 = null;
                    this.T0 = false;
                    this.K0 = null;
                    this.I0.l0();
                    this.I0 = null;
                    try {
                        this.N0.getWindow().clearFlags(128);
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                    nm.r(this.g1);
                    og4.I(this.y0.K1).c0(this.y0.I0(), true, false);
                } else {
                    return;
                }
            } else {
                su6 su6Var = this.A0;
                if (su6Var != null) {
                    su6Var.a();
                    this.A0 = null;
                }
                try {
                    this.m0.l0();
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
                this.m0 = null;
                aje.N1(this.y0);
            }
            y0();
            this.k0 = true;
            xa7 xa7Var2 = this.y0;
            xa7Var2.b0 = 0.0f;
            xa7Var2.i0 = 0;
            yv7.f(xa7Var2.K1).k(yv7.g2, Integer.valueOf(this.y0.j1()), 0);
            yv7.f(this.y0.K1).k(yv7.i2, Integer.valueOf(this.y0.j1()));
            return;
        }
        int i4 = this.Y0;
        if (i4 >= 0 && i4 < arrayList.size()) {
            xa7 xa7Var3 = this.y0;
            if (xa7Var3 != null) {
                xa7Var3.U5();
            }
            this.F0 = true;
            Q((xa7) arrayList.get(this.Y0));
        }
    }

    public final void T() {
        ArrayList arrayList;
        int i;
        boolean z;
        int i2;
        if (fna.J0) {
            arrayList = this.X0;
        } else {
            arrayList = this.V0;
        }
        if (!arrayList.isEmpty() && (i = this.Y0) >= 0 && i < arrayList.size()) {
            xa7 xa7Var = (xa7) arrayList.get(this.Y0);
            if (xa7Var.i0 > 10) {
                f0(xa7Var, 0.0f);
                return;
            }
            if (this.U0 != null) {
                if (!fna.K0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = fna.K0;
            }
            if (z) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            C0(i2, arrayList);
            if (this.Y0 < arrayList.size()) {
                this.F0 = true;
                Q((xa7) arrayList.get(this.Y0));
            }
        }
    }

    public final void U(boolean z) {
        fda fdaVar;
        long j;
        if (D()) {
            B0(false);
        } else if (z) {
            int currentAccount = this.s.getCurrentAccount();
            long a = this.s.a();
            yv1 yv1Var = this.s;
            xa7 xa7Var = yv1Var.q4;
            int classGuid = yv1Var.getClassGuid();
            yv1 yv1Var2 = this.s;
            hd7 hd7Var = null;
            if (yv1Var2 != null) {
                fdaVar = yv1Var2.h7();
            } else {
                fdaVar = null;
            }
            yv1 yv1Var3 = this.s;
            if (yv1Var3 != null) {
                j = yv1Var3.t7();
            } else {
                j = 0;
            }
            yv1 yv1Var4 = this.s;
            if (yv1Var4 != null) {
                hd7Var = yv1Var4.D5;
            }
            w0(currentAccount, a, null, xa7Var, null, classGuid, false, fdaVar, j, hd7Var);
        } else if (this.h1 != null && !D()) {
        } else {
            A0(2, 0, false, false);
        }
    }

    public final boolean V() {
        n40 n40Var = this.E1;
        if (n40Var != null) {
            File file = (File) n40Var.b;
            Set set = v80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                v80.a.remove(absolutePath);
            }
            file.delete();
            X();
            return true;
        }
        v40 v40Var = this.z1;
        if (v40Var != null && v40Var.b()) {
            this.z1 = null;
            if (!v40Var.a()) {
                v40Var.b.q();
                v40Var.i = true;
            }
            X();
            return true;
        }
        return false;
    }

    public final void W(boolean z) {
        boolean z2 = this.Z;
        w10 w10Var = this.a;
        if (z) {
            if (!z2 && fna.z0 && xx7.s0.requestAudioFocus(w10Var, 3, 2) == 1) {
                this.Z = true;
            }
        } else if (z2) {
            xx7.s0.abandonAudioFocus(w10Var);
            this.Z = false;
        }
    }

    public final void X() {
        this.h1 = null;
        this.k1 = null;
        this.B1 = false;
        this.C1 = false;
        this.D1 = false;
        this.E1 = null;
        this.F1 = null;
        this.v1 = (byte) 0;
    }

    public final boolean Y() {
        ArrayList arrayList;
        int i;
        xa7 xa7Var;
        xu6 xu6Var = this.M1;
        if (xu6Var != null) {
            xa7 xa7Var2 = xu6Var.a;
            this.M1 = null;
            if (fna.J0) {
                arrayList = this.X0;
            } else {
                arrayList = this.V0;
            }
            if (arrayList != null && (i = this.Y0) >= 0 && i < arrayList.size() && (xa7Var = (xa7) arrayList.get(this.Y0)) != null && xa7.E0(xa7Var.k) == xa7.E0(xa7Var2.k) && xa7Var.j1() == xa7Var2.j1()) {
                this.F0 = false;
                float f = xu6Var.b;
                xa7Var.c0 = f;
                xa7Var.b0 = f;
                xa7Var.d0 = xu6Var.c;
                xa7Var.i0 = xu6Var.d;
                Q(xa7Var);
                P(xa7Var, false);
                return true;
            }
        }
        return false;
    }

    public final void Z() {
        xa7 xa7Var;
        ccf ccfVar = this.m0;
        if (ccfVar != null && (xa7Var = this.y0) != null && !this.k0) {
            if (ccfVar.d != null && ccfVar.Q == 2) {
                l(false, false, false, false);
                Q(xa7Var);
                return;
            }
            ccfVar.g0();
        }
    }

    public final void a() {
        xa7 xa7Var;
        ArrayList arrayList = this.V0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            ArrayList arrayList3 = this.X0;
            arrayList3.clear();
            int i = this.Y0;
            if (i >= 0 && i < arrayList.size()) {
                xa7Var = (xa7) arrayList.get(this.Y0);
                arrayList2.remove(this.Y0);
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
                this.Y0 = arrayList3.size() - 1;
            }
        }
    }

    public final boolean b() {
        xa7 xa7Var = this.y0;
        if (xa7Var != null) {
            if ((xa7Var.V3() || xa7.e5(this.y0.k) || this.y0.t4()) && !this.y0.f5() && !this.y0.s4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c(xa7 xa7Var) {
        if (xa7Var != null && !this.f0.isEmpty()) {
            for (int i = 0; i < this.f0.size(); i++) {
                zu6 zu6Var = (zu6) this.f0.get(i);
                xa7 xa7Var2 = zu6Var.a;
                if (xa7Var2.U(xa7Var) && xa7Var2.K1 == xa7Var.K1) {
                    if (i == 0) {
                        synchronized (this.b) {
                            zu6Var.b.W = true;
                        }
                        return;
                    }
                    this.d0.remove((zu6) this.f0.remove(i));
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
        if (!xa7.e5(xa7Var.k) && !xa7Var.t4()) {
            b = 1;
        } else if (this.P) {
            b = 3;
        } else {
            b = 2;
        }
        if (this.Y != b) {
            this.Y = b;
            if (b == 3) {
                requestAudioFocus = xx7.s0.requestAudioFocus(this, 0, 1);
            } else {
                AudioManager audioManager = xx7.s0;
                if (b == 2 && !fna.A0) {
                    i = 3;
                } else {
                    i = 1;
                }
                requestAudioFocus = audioManager.requestAudioFocus(this, 3, i);
            }
            if (requestAudioFocus == 1) {
                this.b0 = (byte) 2;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bj7 bj7Var;
        xa7 xa7Var;
        ArrayList arrayList;
        char c;
        int indexOf;
        int i3 = 0;
        if (i != yv7.a2 && i != yv7.T1) {
            if (i == yv7.v) {
                if (!((Boolean) objArr[2]).booleanValue()) {
                    long longValue = ((Long) objArr[1]).longValue();
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    xa7 xa7Var2 = this.y0;
                    if (xa7Var2 != null && longValue == xa7Var2.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(xa7Var2.j1()))) {
                        l(true, true, false, false);
                    }
                    ArrayList arrayList3 = this.i0;
                    if (arrayList3 != null && !arrayList3.isEmpty() && longValue == ((xa7) this.i0.get(0)).k.peer_id.channel_id) {
                        while (i3 < arrayList2.size()) {
                            Integer num = (Integer) arrayList2.get(i3);
                            xa7 xa7Var3 = (xa7) this.j0.get(num.intValue());
                            this.j0.remove(num.intValue());
                            if (xa7Var3 != null) {
                                this.i0.remove(xa7Var3);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == yv7.g0) {
                long longValue2 = ((Long) objArr[0]).longValue();
                xa7 xa7Var4 = this.y0;
                if (xa7Var4 != null && xa7.E0(xa7Var4.k) == longValue2) {
                    l(false, true, false, false);
                    return;
                }
                return;
            } else {
                int i4 = yv7.M0;
                int[] iArr = this.f1;
                HashMap hashMap = this.W0;
                ArrayList arrayList4 = this.V0;
                if (i == i4) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    long longValue4 = ((Long) objArr[3]).longValue();
                    xa7 xa7Var5 = this.y0;
                    if (xa7Var5 != null && xa7Var5.V3() && xa7.E0(this.y0.k) == longValue3 && this.e1 == longValue4 && !this.y0.r1) {
                        arrayList4.addAll(0, (ArrayList) objArr[1]);
                        arrayList4.addAll((ArrayList) objArr[2]);
                        int size = arrayList4.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            xa7 xa7Var6 = (xa7) arrayList4.get(i5);
                            hashMap.put(Integer.valueOf(xa7Var6.j1()), xa7Var6);
                            iArr[0] = Math.min(iArr[0], xa7Var6.j1());
                        }
                        s0();
                        if (fna.J0) {
                            a();
                        } else {
                            xa7 xa7Var7 = this.y0;
                            if (xa7Var7 != null && (indexOf = arrayList4.indexOf(xa7Var7)) >= 0) {
                                this.Y0 = indexOf;
                            }
                        }
                        this.d1 = ConnectionsManager.generateClassGuid();
                        return;
                    }
                    return;
                }
                int i6 = yv7.X;
                int i7 = yv7.N0;
                if (i == i6) {
                    if (((Integer) objArr[3]).intValue() == this.d1 && this.y0 != null) {
                        long longValue5 = ((Long) objArr[0]).longValue();
                        ((Integer) objArr[4]).getClass();
                        ArrayList arrayList5 = (ArrayList) objArr[2];
                        if (longValue5 == this.c1) {
                            c = 1;
                        } else {
                            c = 0;
                        }
                        if (!arrayList5.isEmpty()) {
                            this.a1[c] = ((Boolean) objArr[5]).booleanValue();
                        }
                        int i8 = 0;
                        for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                            xa7 xa7Var8 = (xa7) arrayList5.get(i9);
                            if (!xa7Var8.f5() && !hashMap.containsKey(Integer.valueOf(xa7Var8.j1()))) {
                                i8++;
                                arrayList4.add(0, xa7Var8);
                                hashMap.put(Integer.valueOf(xa7Var8.j1()), xa7Var8);
                                iArr[c] = Math.min(iArr[c], xa7Var8.j1());
                            }
                        }
                        s0();
                        int indexOf2 = arrayList4.indexOf(this.y0);
                        if (indexOf2 >= 0) {
                            this.Y0 = indexOf2;
                        }
                        this.b1 = false;
                        if (fna.J0) {
                            a();
                        }
                        if (i8 != 0) {
                            yv7.f(this.y0.K1).k(i7, Integer.valueOf(i8));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    if (!((Boolean) objArr[2]).booleanValue() && (arrayList = this.i0) != null && !arrayList.isEmpty() && ((Long) objArr[0]).longValue() == xa7.E0(((xa7) this.i0.get(0)).k)) {
                        ArrayList arrayList6 = (ArrayList) objArr[1];
                        while (i3 < arrayList6.size()) {
                            xa7 xa7Var9 = (xa7) arrayList6.get(i3);
                            if ((xa7.e5(xa7Var9.k) || xa7Var9.t4()) && !xa7Var9.f5() && !xa7Var9.s4() && (!this.h0 || (xa7Var9.k.media_unread && !xa7Var9.a4()))) {
                                this.i0.add(xa7Var9);
                                this.j0.put(xa7Var9.j1(), xa7Var9);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                } else if (i == yv7.Q4) {
                    ccf ccfVar = (ccf) objArr[0];
                    if (this.I0 != ccfVar && this.m0 != ccfVar) {
                        xa7 xa7Var10 = this.y0;
                        if (xa7Var10 != null && H(xa7Var10) && !G() && (xa7Var10.V3() || xa7.e5(xa7Var10.k))) {
                            this.l0 = true;
                        }
                        P(xa7Var10, true);
                        return;
                    }
                    return;
                } else if (i == yv7.a4 && (bj7Var = this.U0) != null && objArr[0] == bj7Var) {
                    int size2 = bj7Var.c.size() - arrayList4.size();
                    arrayList4.clear();
                    arrayList4.addAll(this.U0.c);
                    s0();
                    if (fna.J0) {
                        a();
                    } else {
                        xa7 xa7Var11 = this.y0;
                        if (xa7Var11 != null) {
                            int indexOf3 = arrayList4.indexOf(xa7Var11);
                            if (indexOf3 >= 0) {
                                this.Y0 = indexOf3;
                            } else {
                                int i10 = this.Y0;
                                if (i10 < 0 || i10 >= arrayList4.size()) {
                                    this.Y0 = 0;
                                }
                                if (arrayList4.size() == 0) {
                                    j();
                                } else {
                                    Q((xa7) arrayList4.get(0));
                                }
                            }
                        }
                    }
                    if (size2 != 0 && (xa7Var = this.y0) != null) {
                        yv7.f(xa7Var.K1).k(i7, Integer.valueOf(size2));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
        }
        String str = (String) objArr[0];
        xa7 xa7Var12 = this.y0;
        if (xa7Var12 != null && xa7Var12.K1 == i2 && og4.t(null, xa7Var12.I0()).equals(str)) {
            if (this.E0) {
                this.F0 = true;
                Q(this.y0);
            } else if (this.H0 == null) {
                try {
                    og4.I(b6f.w0);
                    this.H0 = h20.a(og4.P(this.y0.k, false, true));
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        }
    }

    public final void e(boolean z) {
        zu6 zu6Var;
        if (!this.d0.isEmpty()) {
            zu6Var = (zu6) this.d0.get(0);
            this.e0 = zu6Var;
        } else {
            zu6Var = null;
            this.e0 = null;
        }
        if (zu6Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, VideoEncodingService.class));
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            } else if (z) {
                zu6 zu6Var2 = x().e0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != zu6Var2) {
                    if (zu6Var2 != null) {
                        videoEncodingService.a(zu6Var2);
                    } else {
                        videoEncodingService.stopSelf();
                    }
                }
            }
        }
    }

    public final boolean e0(xa7 xa7Var, boolean z, boolean z2, boolean z3) {
        daf dafVar;
        if (xa7Var != null) {
            dafVar = xa7Var.r0;
        } else {
            dafVar = null;
        }
        if (xa7Var != null && dafVar != null) {
            ArrayList arrayList = this.f0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(xa7Var.k.attachPath).delete();
                }
            }
            ?? obj = new Object();
            obj.a = xa7Var;
            obj.c = xa7Var.K1;
            obj.b = dafVar;
            obj.d = z3;
            arrayList.add(obj);
            if (z2) {
                this.d0.add(obj);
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
        File P;
        au3 q = au3.q(i);
        int e = a.e();
        int i3 = 2;
        if (e == 1) {
            if (!q.R.g || !q.p().d) {
                return;
            }
        } else if (e == 2) {
            if (!q.S.g || !q.o().d) {
                return;
            }
        } else if (!q.Q.g || !q.n().d) {
            return;
        }
        if (fna.J0) {
            arrayList = this.X0;
        } else {
            arrayList = this.V0;
        }
        if (arrayList != null && arrayList.size() >= 2) {
            if (this.U0 != null) {
                if (!fna.K0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = fna.K0;
            }
            int i4 = this.Y0;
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
                    P = file;
                } else {
                    og4.I(i);
                    P = og4.P(xa7Var.k, false, true);
                }
                P.exists();
                if (P != file && !P.exists() && xa7Var.V3()) {
                    og4 I = og4.I(i);
                    TLRPC.Document I0 = xa7Var.I0();
                    if (!xa7.g6(xa7Var.k)) {
                        i3 = 0;
                    }
                    I.a0(I0, xa7Var, 0, i3);
                }
            }
        }
    }

    public final void f0(xa7 xa7Var, float f) {
        xa7 xa7Var2 = this.y0;
        if ((this.m0 != null || this.I0 != null) && xa7Var != null && xa7Var2 != null && K(xa7Var)) {
            try {
                ccf ccfVar = this.m0;
                if (ccfVar != null) {
                    long U = ccfVar.U();
                    if (U == -9223372036854775807L) {
                        this.x0 = f;
                    } else {
                        xa7Var2.b0 = f;
                        long j = (int) (((float) U) * f);
                        this.m0.p0(j, false);
                        xa7Var2.e0 = j;
                        if (!this.K1) {
                            sp.x(j);
                        }
                    }
                } else {
                    ccf ccfVar2 = this.I0;
                    if (ccfVar2 != null) {
                        ccfVar2.o0(((float) ccfVar2.U()) * f);
                        if (!this.K1) {
                            sp.x(((float) this.I0.U()) * f);
                        }
                    }
                }
                yv7.f(xa7Var.K1).k(yv7.k2, Integer.valueOf(xa7Var2.j1()), Float.valueOf(f));
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    public final void g(int i) {
        File P;
        ArrayList arrayList = this.i0;
        if (arrayList != null) {
            int i2 = 2;
            if (arrayList.size() >= 2) {
                xa7 xa7Var = (xa7) this.i0.get(1);
                String str = xa7Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(xa7Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    P = file;
                } else {
                    og4.I(i);
                    P = og4.P(xa7Var.k, false, true);
                }
                P.exists();
                if (P != file && !P.exists()) {
                    og4 I = og4.I(i);
                    TLRPC.Document I0 = xa7Var.I0();
                    if (!xa7.g6(xa7Var.k)) {
                        i2 = 0;
                    }
                    I.a0(I0, xa7Var, 0, i2);
                }
            }
        }
    }

    public final void g0(xa7 xa7Var, long j) {
        long j2;
        xa7 xa7Var2 = this.y0;
        if ((this.m0 != null || this.I0 != null) && xa7Var != null) {
            int i = xa7Var.K1;
            if (xa7Var2 != null && K(xa7Var)) {
                try {
                    ccf ccfVar = this.m0;
                    if (ccfVar != null) {
                        j2 = ccfVar.U();
                        if (j2 != -9223372036854775807L) {
                            xa7Var2.b0 = Utilities.l(((float) j) / ((float) j2));
                        }
                        this.m0.p0(j, false);
                        xa7Var2.e0 = j;
                        xa7Var2.i0 = (int) (j / 1000);
                        if (!this.K1) {
                            sp.x(j);
                        }
                    } else {
                        ccf ccfVar2 = this.I0;
                        if (ccfVar2 != null) {
                            j2 = ccfVar2.U();
                            this.I0.o0(j);
                            if (!this.K1) {
                                sp.x(j);
                            }
                        } else {
                            j2 = 1;
                        }
                    }
                    if (j2 != 0) {
                        yv7.f(i).k(yv7.k2, Integer.valueOf(xa7Var2.j1()), Float.valueOf(Utilities.l(((float) j) / ((float) j2))));
                        if (this.k0) {
                            yv7.f(i).k(yv7.g2, Integer.valueOf(xa7Var2.j1()), Float.valueOf(xa7Var2.b0));
                        }
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        }
    }

    public final void h() {
        int i;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - P1) >= 5000) {
                AudioManager audioManager = (AudioManager) a.b.getSystemService("audio");
                if (this.P) {
                    i = 0;
                } else {
                    i = 3;
                }
                int streamVolume = audioManager.getStreamVolume(i);
                if (streamVolume == 0) {
                    audioManager.adjustStreamVolume(i, streamVolume, 1);
                    P1 = currentTimeMillis;
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void i(boolean z) {
        boolean z2;
        File file;
        if (this.B1) {
            if (this.A1 != null) {
                nm.r(this.A1);
                this.A1 = null;
            }
            if (!z && this.z1 != null) {
                z2 = this.z1.a();
            } else {
                z2 = false;
            }
            if (!z2 && this.z1 != null) {
                v40 v40Var = this.z1;
                v40Var.h = false;
                v40Var.b.b();
            }
            if (z2 && (file = this.k1) != null) {
                Set set = v80.a;
                String absolutePath = file.getAbsolutePath();
                if (absolutePath != null) {
                    v80.a.remove(absolutePath);
                }
            }
            s(!z);
            return;
        }
        this.B0 = false;
        this.r = false;
        this.S = false;
    }

    public final void i0(boolean z) {
        Bitmap bitmap;
        boolean z2;
        if (this.P0 != null && this.I0 != null) {
            ow9 ow9Var = this.L0;
            if (z) {
                if (ow9Var != null) {
                    bitmap = ow9Var.a.d();
                } else {
                    bitmap = null;
                }
                if (this.L0 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.P0.getParent() == null) {
                    this.R0.addView(this.P0);
                }
                if (this.Q0) {
                    this.P0.setDrawingReady(true);
                }
                this.I0.z0(this.K0);
                if (z2) {
                    E();
                    if (bitmap != null && this.P0 != null) {
                        ImageView imageView = new ImageView(this.P0.getContext());
                        this.M0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        this.M0.setImageBitmap(bitmap);
                        this.P0.addView(this.M0, nqh.c(-1.0f, -1));
                    }
                    ow9 ow9Var2 = this.L0;
                    if (ow9Var2 != null) {
                        this.L0 = null;
                        ow9Var2.a();
                        return;
                    }
                    return;
                }
                return;
            }
            if (ow9Var == null) {
                r0(u());
            }
            if (this.L0 != null && this.P0.getParent() != null) {
                E();
                this.R0.removeView(this.P0);
            }
        }
    }

    public final void j() {
        l(true, true, false, false);
        this.H0 = null;
        this.F0 = false;
        for (int i = 0; i < 4; i++) {
            au3 q = au3.q(i);
            q.b.clear();
            q.c.clear();
            q.d.clear();
            q.e.clear();
            q.f.clear();
            q.h.clear();
            q.J.b();
        }
        this.f0.clear();
        this.g0.clear();
        this.M1 = null;
        this.i0 = null;
        this.j0 = null;
        m();
    }

    public final void j0(int i) {
        boolean z = fna.J0;
        if (i == 2) {
            fna.J0 = true;
            fna.K0 = false;
        } else if (i == 1) {
            fna.K0 = true;
            fna.J0 = false;
        } else {
            fna.K0 = false;
            fna.J0 = false;
        }
        MediaController x = x();
        xa7 xa7Var = x.y0;
        if (xa7Var != null && xa7Var.V3()) {
            x.f(x.y0.K1);
        }
        SharedPreferences.Editor edit = gj7.g1().edit();
        edit.putBoolean("shuffleMusic", fna.J0);
        edit.putBoolean("playOrderReversed", fna.K0);
        edit.apply();
        boolean z2 = fna.J0;
        if (z != z2) {
            if (z2) {
                a();
                return;
            }
            xa7 xa7Var2 = this.y0;
            if (xa7Var2 != null) {
                int indexOf = this.V0.indexOf(xa7Var2);
                this.Y0 = indexOf;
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
            if (this.u0 >= 6.0f && f == 1.0f && this.y0 != null) {
                this.m0.f0();
                xa7 xa7Var = this.y0;
                nm.i3(new ou(this, xa7Var, xa7Var.b0, (byte) 1), 50L);
            }
            this.u0 = f;
            if (Math.abs(f - 1.0f) > 0.001f) {
                this.w0 = f;
            }
        } else {
            this.t0 = f;
            if (Math.abs(f - 1.0f) > 0.001f) {
                this.v0 = f;
            }
        }
        ccf ccfVar = this.m0;
        if (ccfVar != null) {
            ccfVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            ccf ccfVar2 = this.I0;
            if (ccfVar2 != null) {
                ccfVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor edit = gj7.g1().edit();
        if (z) {
            str = "musicPlaybackSpeed";
        } else {
            str = "playbackSpeed";
        }
        SharedPreferences.Editor putFloat = edit.putFloat(str, f);
        if (z) {
            f2 = this.w0;
            str2 = "fastMusicPlaybackSpeed";
        } else {
            f2 = this.v0;
            str2 = "fastPlaybackSpeed";
        }
        putFloat.putFloat(str2, f2).commit();
        yv7.e().k(yv7.S4, new Object[0]);
        if (!this.K1) {
            sp.B(f);
        }
    }

    public final void l(boolean r21, boolean r22, boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.l(boolean, boolean, boolean, boolean):void");
    }

    public final void l0() {
        float f;
        try {
            if (this.b0 != 1) {
                f = 1.0f;
            } else {
                f = 0.2f;
            }
            ccf ccfVar = this.m0;
            float f2 = 0.0f;
            if (ccfVar != null) {
                if (!sp.w()) {
                    f2 = f * this.G1;
                }
                ccfVar.B0(f2);
                return;
            }
            ccf ccfVar2 = this.I0;
            if (ccfVar2 != null) {
                if (sp.w()) {
                    f = 0.0f;
                }
                ccfVar2.B0(f);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void m() {
        this.U0 = null;
        this.V0.clear();
        this.W0.clear();
        this.X0.clear();
        this.d1 = 0;
        boolean[] zArr = this.a1;
        zArr[1] = false;
        zArr[0] = false;
        this.c1 = 0L;
        this.e1 = 0L;
        int[] iArr = this.f1;
        iArr[1] = Integer.MAX_VALUE;
        iArr[0] = Integer.MAX_VALUE;
        this.b1 = false;
        this.G0 = null;
        this.M1 = null;
    }

    public final boolean m0(ArrayList arrayList, xa7 xa7Var, long j, boolean z, vu6 vu6Var, long j2) {
        HashMap hashMap;
        xa7 xa7Var2 = this.y0;
        ArrayList arrayList2 = this.V0;
        if (xa7Var2 == xa7Var) {
            int indexOf = arrayList2.indexOf(xa7Var);
            if (indexOf >= 0) {
                this.Y0 = indexOf;
            }
            return Q(xa7Var);
        }
        this.Z0 = !z;
        this.c1 = j;
        this.F0 = !arrayList2.isEmpty();
        m();
        this.G0 = vu6Var;
        this.e1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && fj3.B(xa7.E0(((xa7) arrayList.get(0)).k))) {
            z2 = true;
        }
        int size = arrayList.size() - 1;
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        while (true) {
            hashMap = this.W0;
            if (size < 0) {
                break;
            }
            xa7 xa7Var3 = (xa7) arrayList.get(size);
            if (xa7Var3.V3()) {
                int j1 = xa7Var3.j1();
                if (j1 > 0 || z2) {
                    i = Math.min(i, j1);
                    i2 = Math.max(i2, j1);
                }
                arrayList2.add(xa7Var3);
                hashMap.put(Integer.valueOf(j1), xa7Var3);
            }
            size--;
        }
        s0();
        int indexOf2 = arrayList2.indexOf(xa7Var);
        this.Y0 = indexOf2;
        if (indexOf2 == -1) {
            m();
            this.Y0 = arrayList2.size();
            arrayList2.add(xa7Var);
            hashMap.put(Integer.valueOf(xa7Var.j1()), xa7Var);
        }
        if (xa7Var.V3() && !xa7Var.r1) {
            if (fna.J0) {
                a();
            }
            if (z) {
                if (this.G0 == null) {
                    final sy6 e0 = sy6.e0(xa7Var.K1);
                    final long E0 = xa7.E0(xa7Var.k);
                    final long j3 = this.e1;
                    final long j4 = i;
                    final long j5 = i2;
                    e0.getMessagesStorage().a.b(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.ay6.run():void");
                        }
                    });
                } else {
                    this.d1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return Q(xa7Var);
    }

    public final void n(n40 n40Var) {
        byte[] bArr;
        TLRPC.TL_document tL_document;
        int i;
        File file = (File) n40Var.b;
        this.k1 = file;
        long j = n40Var.a;
        this.l1 = j;
        byte[] bArr2 = (byte[]) n40Var.c;
        String str = null;
        if (bArr2 == null) {
            bArr = null;
        } else {
            bArr = (byte[]) bArr2.clone();
        }
        E0(file, j, bArr);
        if (this.v1 == 3) {
            this.E1 = n40Var;
            if (this.z1 != null) {
                v40 v40Var = this.z1;
                v40Var.b.q();
                v40Var.i = true;
                this.z1 = null;
            }
            W(false);
            h0(false);
            return;
        }
        sy6.e0(this.j1).F1(this.m1, this.n1, null);
        if (this.v1 == 1) {
            TLRPC.TL_document tL_document2 = this.h1;
            String absolutePath = file.getAbsolutePath();
            long j2 = this.m1;
            xa7 xa7Var = this.q1;
            xa7 xa7Var2 = this.r1;
            boolean z = this.w1;
            int i2 = this.x1;
            if (this.y1) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            tfa g = tfa.g(tL_document2, null, absolutePath, j2, xa7Var, xa7Var2, null, null, null, null, z, i2, 0, i, null, null, false);
            g.T = this.o1;
            g.V = this.p1;
            g.H = this.s1;
            g.K = this.t1;
            g.S = 0L;
            sm4 sm4Var = this.L1;
            this.L1 = null;
            int i3 = this.j1;
            if (sm4Var == null) {
                vfa.B(i3).q0(g);
            } else {
                lb5 lb5Var = new lb5(sm4Var, g, i3, (byte) 7);
                if (sm4Var.b) {
                    lb5Var.run();
                } else {
                    sm4Var.d = lb5Var;
                    nm.i3(new xy5(sm4Var, (byte) 29), 3000L);
                }
            }
        } else {
            this.L1 = null;
        }
        yv7 f = yv7.f(this.j1);
        int i4 = yv7.t2;
        Integer valueOf = Integer.valueOf(this.i1);
        if (this.v1 == 2) {
            TLRPC.TL_document tL_document3 = this.h1;
            str = file.getAbsolutePath();
            tL_document = tL_document3;
        } else {
            tL_document = null;
        }
        f.k(i4, valueOf, tL_document, str);
        s(true);
    }

    public final void n0(boolean z) {
        oq4 oq4Var;
        float f;
        float f2;
        ow9 ow9Var = this.L0;
        if (ow9Var != null && (oq4Var = ow9Var.a.e) != null && oq4Var.Q != z && oq4Var.k != null) {
            oq4Var.Q = z;
            if (z) {
                oq4Var.d();
            }
            AnimatorSet animatorSet = oq4Var.R;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            oq4Var.R = animatorSet2;
            animatorSet2.setDuration(150L);
            oq4Var.R.setInterpolator(h63.f);
            AnimatorSet animatorSet3 = oq4Var.R;
            nq4 nq4Var = oq4Var.k;
            Property property = View.ALPHA;
            float f3 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(nq4Var, property, f);
            nq4 nq4Var2 = oq4Var.k;
            Property property2 = View.SCALE_X;
            if (z) {
                f2 = 0.8f;
            } else {
                f2 = 1.0f;
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(nq4Var2, property2, f2);
            nq4 nq4Var3 = oq4Var.k;
            Property property3 = View.SCALE_Y;
            if (z) {
                f3 = 0.8f;
            }
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(nq4Var3, property3, f3));
            oq4Var.R.start();
        }
    }

    public final void o0(TextureView textureView, ry ryVar, FrameLayout frameLayout, boolean z) {
        boolean z2;
        if (textureView != null) {
            if (!z && this.K0 == textureView) {
                if (this.I0 != null && this.L0 == null) {
                    r0(u());
                }
                E();
                this.K0 = null;
                this.P0 = null;
                this.R0 = null;
            } else if (this.I0 != null && textureView != this.K0) {
                E();
                if (ryVar != null && ryVar.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.Q0 = z2;
                this.K0 = textureView;
                if (this.L0 == null) {
                    this.I0.z0(textureView);
                }
                this.P0 = ryVar;
                this.R0 = frameLayout;
                if (this.T0 && ryVar != null) {
                    ryVar.a(this.S0, 0);
                }
            }
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
        nm.h3(new k23(this, i, (byte) 22));
    }

    @Override
    public final void onSensorChanged(android.hardware.SensorEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.onSensorChanged(android.hardware.SensorEvent):void");
    }

    public final void p0() {
        this.P = true;
        AudioManager audioManager = xx7.s0;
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
        this.i0 = arrayList2;
        if (arrayList2 != null) {
            this.h0 = z;
            this.j0 = new SparseArray();
            for (int i = 0; i < this.i0.size(); i++) {
                xa7 xa7Var = (xa7) this.i0.get(i);
                this.j0.put(xa7Var.j1(), xa7Var);
            }
        }
    }

    public final void r0(Bitmap bitmap) {
        if (this.I0 != null) {
            ow9 ow9Var = this.L0;
            if (ow9Var == null) {
                if (this.N0 == null) {
                    return;
                }
                ow9 ow9Var2 = new ow9();
                xm8 xm8Var = ow9Var2.a;
                this.L0 = ow9Var2;
                try {
                    ow9Var2.b = xm8Var.i(this.N0, bitmap, true);
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                if (ow9Var2.b == null) {
                    this.L0 = null;
                    xm8Var.b();
                    return;
                }
            } else {
                ow9Var.a.e();
            }
            E();
            this.I0.z0(this.L0.b);
        }
    }

    public final void s(boolean z) {
        File file;
        W(false);
        h0(false);
        if (this.z1 != null) {
            v40 v40Var = this.z1;
            v40Var.b.q();
            v40Var.i = true;
            this.z1 = null;
        }
        if (!z && (file = this.k1) != null) {
            Set set = v80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                v80.a.remove(absolutePath);
            }
            this.k1.delete();
        }
        X();
        this.B0 = false;
        this.r = false;
        this.S = false;
    }

    public final void s0() {
        Collections.sort(this.V0, new uf6((byte) 5));
    }

    public final void t0(boolean z) {
        boolean z2;
        xa7 xa7Var = this.y0;
        if (xa7Var != null) {
            int i = 0;
            yv7.f(xa7Var.K1).k(yv7.v2, Boolean.valueOf(this.P));
            ccf ccfVar = this.I0;
            if (ccfVar != null) {
                if (!this.P) {
                    i = 3;
                }
                ccfVar.w0(i);
                if (!z) {
                    if (this.I0.S() < 1000) {
                        this.I0.o0(0L);
                    }
                    this.I0.g0();
                    return;
                }
                P(this.y0, true);
                return;
            }
            ccf ccfVar2 = this.m0;
            if (ccfVar2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            xa7 xa7Var2 = this.y0;
            float f = xa7Var2.b0;
            int i2 = xa7Var2.j0;
            if (!z && ccfVar2 != null && ccfVar2.c0() && i2 * f <= 1.0f) {
                xa7Var2.b0 = 0.0f;
            } else {
                xa7Var2.b0 = f;
            }
            l(false, true, false, false);
            Q(xa7Var2);
            if (z) {
                if (z2) {
                    nm.i3(new vm6(this, xa7Var2, (byte) 16), 100L);
                } else {
                    P(xa7Var2, true);
                }
            }
        }
    }

    public final Bitmap u() {
        ry ryVar;
        if (this.K0 != null && (ryVar = this.P0) != null && ryVar.getParent() != null && this.K0.isAvailable()) {
            try {
                return this.K0.getBitmap();
            } catch (Throwable th) {
                tg4.g(th, true);
            }
        }
        return null;
    }

    public final void u0(xa7 xa7Var) {
        synchronized (this.D0) {
            Timer timer = this.C0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.C0 = null;
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
            xa7Var.W0();
            Timer timer2 = new Timer();
            this.C0 = timer2;
            timer2.schedule(new d03(this, xa7Var, (byte) 2), 0L, 17L);
        }
    }

    public final defpackage.kj2 v() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.v():kj2");
    }

    public final void v0(yv1 yv1Var) {
        if (yv1Var != null) {
            if ((this.f != null || this.n != null) && this.e != null) {
                if (!fna.k(false)) {
                    xa7 xa7Var = this.y0;
                    if (xa7Var != null) {
                        if (!xa7.e5(xa7Var.k) && !this.y0.t4()) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.s = yv1Var;
                if (!this.T) {
                    float[] fArr = this.V;
                    fArr[2] = 0.0f;
                    fArr[1] = 0.0f;
                    fArr[0] = 0.0f;
                    float[] fArr2 = this.X;
                    fArr2[2] = 0.0f;
                    fArr2[1] = 0.0f;
                    fArr2[0] = 0.0f;
                    float[] fArr3 = this.W;
                    fArr3[2] = 0.0f;
                    fArr3[1] = 0.0f;
                    fArr3[0] = 0.0f;
                    this.L = 0L;
                    this.U = 0.0f;
                    this.y = 0;
                    this.H = (byte) 0;
                    this.J = 0;
                    this.I = 0;
                    Utilities.e.b(new xt6(this, (byte) 3));
                    this.T = true;
                }
            }
        }
    }

    public final void w0(int i, long j, xa7 xa7Var, xa7 xa7Var2, TL_stories.StoryItem storyItem, int i2, boolean z, fda fdaVar, long j2, hd7 hd7Var) {
        boolean z2;
        long j22;
        long j3;
        xa7 xa7Var3 = this.y0;
        if (xa7Var3 != null && H(xa7Var3) && !G()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.B0 = z;
        W(true);
        try {
            this.O0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (this.B1 && !V()) {
            nm.h3(new dv2(i, i2, (byte) 5));
            return;
        }
        this.L1 = null;
        this.B1 = true;
        this.C1 = false;
        this.D1 = false;
        this.j1 = i;
        this.i1 = i2;
        this.m1 = j;
        this.o1 = j2;
        this.p1 = hd7Var;
        if (xa7Var2 == null) {
            j22 = 0;
        } else {
            j22 = xa7.j2(i, xa7Var2.k, false, false);
        }
        this.n1 = j22;
        this.q1 = xa7Var;
        this.r1 = xa7Var2;
        this.s1 = storyItem;
        this.t1 = fdaVar;
        this.k1 = null;
        this.l1 = 0L;
        this.v1 = (byte) 0;
        this.A1 = new zt6(this, i, j, i2, (byte) 0);
        zt6 zt6Var = this.A1;
        if (z2) {
            j3 = 500;
        } else {
            j3 = 50;
        }
        nm.i3(zt6Var, j3);
    }

    public final void x0() {
        if (!this.f0.isEmpty()) {
            zu6 zu6Var = (zu6) this.f0.get(0);
            daf dafVar = zu6Var.b;
            synchronized (this.b) {
                if (dafVar != null) {
                    dafVar.W = false;
                }
            }
            new Thread(new av6(zu6Var, (byte) 0)).start();
        }
    }

    public final float y(boolean z) {
        if (z) {
            return this.u0;
        }
        return this.t0;
    }

    public final void y0() {
        synchronized (this.D0) {
            Timer timer = this.C0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.C0 = null;
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        }
    }

    public final long z(xa7 xa7Var) {
        xa7 xa7Var2 = this.y0;
        if ((this.m0 != null || this.I0 != null) && xa7Var != null && xa7Var2 != null && K(xa7Var)) {
            try {
                ccf ccfVar = this.m0;
                if (ccfVar != null) {
                    return ccfVar.S();
                }
                ccf ccfVar2 = this.I0;
                if (ccfVar2 != null) {
                    return ccfVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void z0(yv1 yv1Var, boolean z, boolean z2) {
        int i;
        if (this.S) {
            this.S = false;
            return;
        }
        if (z2) {
            if (this.h1 != null && !J()) {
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
        if (this.T && !this.S) {
            if ((this.f != null || this.n != null) && this.e != null && this.s == yv1Var) {
                this.s = null;
                this.T = false;
                this.w = false;
                this.M = false;
                this.r = false;
                this.P = false;
                Utilities.e.b(new xt6(this, (byte) 2));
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
