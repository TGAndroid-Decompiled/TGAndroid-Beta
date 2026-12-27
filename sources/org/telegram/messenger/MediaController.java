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
public class MediaController implements AudioManager.OnAudioFocusChangeListener, a38, SensorEventListener {
    public static final ConcurrentHashMap N1 = new ConcurrentHashMap();
    public static volatile MediaController O1;
    public static long P1;
    public static boolean Q1;
    public q17 A0;
    public volatile x07 A1;
    public boolean B0;
    public boolean B1;
    public boolean C1;
    public boolean D1;
    public boolean E0;
    public c50 E1;
    public boolean F0;
    public l57 F1;
    public u17 G0;
    public float G1;
    public byte H;
    public w20 H0;
    public ValueAnimator H1;
    public int I;
    public rle I0;
    public int J;
    public boolean J0;
    public px J1;
    public long K;
    public TextureView K0;
    public boolean K1;
    public w5a L0;
    public r17 L1;
    public boolean M;
    public ImageView M0;
    public w17 M1;
    public boolean N;
    public LaunchActivity N0;
    public ViewGroup O0;
    public boolean P;
    public gz P0;
    public boolean Q;
    public boolean Q0;
    public boolean R;
    public FrameLayout R0;
    public boolean S;
    public float S0;
    public boolean T;
    public boolean T0;
    public float U;
    public fq7 U0;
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
    public y17 e0;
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
    public kk7 p1;
    public int q0;
    public vh7 q1;
    public boolean r;
    public String r0;
    public vh7 r1;
    public rx1 s;
    public long s0;
    public TL_stories.StoryItem s1;
    public hna t1;
    public byte v1;
    public boolean w;
    public boolean w1;
    public long x;
    public float x0;
    public int x1;
    public int y;
    public vh7 y0;
    public boolean y1;
    public vh7 z0;
    public volatile k50 z1;
    public final l20 a = new l20(this, (byte) 1);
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
    public rle m0 = null;
    public rle n0 = null;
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
    public final f17 g1 = new f17(this);
    public int i1 = -1;
    public final Object u1 = new Object();
    public final ug0 I1 = new ug0(this, (byte) 7);

    public MediaController() {
        Utilities.e.b(new v07(this, (byte) 0));
        an.h3(new v07(this, (byte) 1));
    }

    public static int B(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            mk4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            mk4.g(th, true);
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
                                mk4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                mk4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    mk4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void G0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = g19.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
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
            po6.o(ayb.i(length, "XMP segment too large: "));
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
                                    mk4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                mk4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    mk4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void M() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            an.h3(new w07((byte) 0));
        } else {
            s35.a().b(0);
        }
    }

    public static int O(int r5, int r6, int r7, int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.O(int, int, int, int, int):int");
    }

    public static void a0(String str, String str2, Context context, qhe qheVar) {
        df dfVar;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && context != null) {
            File file = new File(str);
            File file2 = new File(str2);
            if (file.exists() && file2.exists()) {
                if (!an.K1(Uri.fromFile(file), 0) && !an.K1(Uri.fromFile(file2), 0)) {
                    boolean[] zArr = {false};
                    boolean[] zArr2 = new boolean[1];
                    try {
                        df dfVar2 = new df(2, null, context);
                        dfVar2.n(qo6.M0(2131748418, null));
                        dfVar2.setCanceledOnTouchOutside(false);
                        dfVar2.setCancelable(true);
                        dfVar2.setOnCancelListener(new wq1(zArr, (byte) 3));
                        an.i3(new y07(zArr2, dfVar2, (byte) 1), 250L);
                        dfVar = dfVar2;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        dfVar = null;
                    }
                    new Thread(new ul7(file, file2, zArr, qheVar, dfVar, zArr2)).start();
                    return;
                }
                return;
            }
            b0(str, context, 0, null, null, qheVar);
        }
    }

    public static void b0(java.lang.String r14, android.content.Context r15, int r16, java.lang.String r17, java.lang.String r18, defpackage.qhe r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.b0(java.lang.String, android.content.Context, int, java.lang.String, java.lang.String, qhe):void");
    }

    public static Uri c0(int i, File file, String str) {
        Uri contentUri;
        try {
            ContentValues contentValues = new ContentValues();
            String F = hk4.F(file);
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
                    str = an.q0(0, F);
                }
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", mimeTypeFromExtension);
            } else if (i == 1) {
                if (str == null) {
                    str = an.q0(1, F);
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
                an.D(fileInputStream, a.b.getContentResolver().openOutputStream(insert));
                fileInputStream.close();
            }
            return insert;
        } catch (Exception e) {
            mk4.g(e, true);
            return null;
        }
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static void d0(Context context, k5 k5Var, ArrayList arrayList, ts7 ts7Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        p17 p17Var = new p17(context, k5Var, arrayList, ts7Var);
        an.i3(new o17(p17Var, (byte) 2), 250L);
        new Thread(new o17(p17Var, (byte) 3)).start();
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
            File j1 = an.j1();
            j1.mkdirs();
            if (an.K1(Uri.fromFile(j1), 0)) {
                return null;
            }
            int i = 0;
            do {
                File j12 = an.j1();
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
            mk4.g(e, true);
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
            for (AudioDeviceInfo audioDeviceInfo : c58.s0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            mk4.g(e, true);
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

    public final long A(vh7 vh7Var) {
        long j;
        vh7 vh7Var2 = this.y0;
        if (this.I0 != null && this.m0 == null && vh7Var != null && vh7Var2 != null && K(vh7Var)) {
            try {
                rle rleVar = this.I0;
                long S = rleVar.S();
                b3b b3bVar = rleVar.j0;
                if (b3bVar != null) {
                    long nanoTime = System.nanoTime();
                    synchronized (b3bVar) {
                        long j2 = Long.MIN_VALUE;
                        long j3 = -1;
                        for (int i = 0; i < b3bVar.d; i++) {
                            long j4 = b3bVar.a[i];
                            if (j4 <= nanoTime && j4 > j2) {
                                j3 = b3bVar.b[i];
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
        return z(vh7Var);
    }

    public final void A0(final int i, int i2, boolean z, boolean z2) {
        if (this.B1) {
            c50 c50Var = this.E1;
            if (c50Var != null) {
                this.E1 = null;
                if (i == 0) {
                    s(false);
                    return;
                }
                this.v1 = i;
                this.w1 = z;
                this.x1 = i2;
                this.y1 = z2;
                n(c50Var);
                return;
            } else if (this.C1) {
                if (this.v1 == 3) {
                    this.v1 = i;
                    this.w1 = z;
                    this.x1 = i2;
                    this.y1 = z2;
                    if (i == 0) {
                        if (this.z1 != null) {
                            k50 k50Var = this.z1;
                            k50Var.h = false;
                            k50Var.b.b();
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
                    an.r(this.A1);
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
                    k50 k50Var2 = this.z1;
                    if (i == 0) {
                        k50Var2.h = false;
                        k50Var2.b.b();
                        s(false);
                    } else {
                        k50Var2.h = true;
                        y50 y50Var = k50Var2.b;
                        y50Var.getClass();
                        y50.s();
                        int i3 = y50Var.e().a;
                        if (k50Var2.h && (i3 == 3 || i3 == 5)) {
                            k50Var2.h = false;
                            k50Var2.b.i();
                        }
                    }
                }
                try {
                    this.O0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                final int i4 = this.j1;
                final int i5 = this.i1;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i6;
                        ConcurrentHashMap concurrentHashMap = MediaController.N1;
                        e38 f = e38.f(i4);
                        Integer valueOf = Integer.valueOf(i5);
                        if (i == 2) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        f.k(e38.p2, valueOf, Integer.valueOf(i6));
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
                k50 k50Var = this.z1;
                y50 y50Var = k50Var.b;
                y50Var.getClass();
                y50.s();
                int i = y50Var.e().a;
                if (i == 6) {
                    k50Var.j = !k50Var.j;
                    return;
                }
                boolean z2 = false;
                k50Var.j = false;
                if (i == 3) {
                    k50Var.b.o();
                } else if (i == 5) {
                    y50 y50Var2 = k50Var.b;
                    y50Var2.getClass();
                    y50.s();
                    if (y50Var2.G == 5) {
                        y50Var2.h.b("resume requested: trim=" + y50Var2.r + ".." + y50Var2.s + ", sourceDurationMs=" + y50Var2.k());
                        y50Var2.r();
                        y50Var2.u(6);
                        v50 v50Var = y50Var2.z;
                        if (v50Var == null) {
                            y50Var2.h(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j = y50Var2.r;
                        long j2 = y50Var2.s;
                        if (j2 >= y50.t(y50Var2.p)) {
                            z2 = true;
                        }
                        y50Var2.l(1);
                        long j3 = ((j2 - j) * 48000) / 1000;
                        y50Var2.p = j3;
                        y50Var2.r = 0L;
                        y50Var2.s = y50.t(j3);
                        y50Var2.d();
                        y50Var2.h.b("resume prefix selected: source=" + v50Var.b.getName() + ", trim=" + j + ".." + j2);
                        File file = v50Var.b;
                        if (z2) {
                            j2 = -1;
                        }
                        y50Var2.w(j, j2, file);
                    }
                }
            }
        }
    }

    public final boolean C() {
        ArrayList arrayList;
        vh7 vh7Var = this.y0;
        if (vh7Var == null || ((!vh7.d5(vh7Var.k) && !this.y0.s4()) || (arrayList = this.i0) == null || arrayList.size() <= 1 || !this.i0.contains(this.y0) || this.i0.indexOf(this.y0) >= this.i0.size() - 1)) {
            return true;
        }
        return false;
    }

    public final boolean C0(int i, ArrayList arrayList) {
        boolean z;
        int size;
        vh7 vh7Var;
        int i2;
        vh7 vh7Var2;
        int i3 = this.Y0;
        int i4 = 0;
        if (ConnectionsManager.getInstance(mfe.w0).getConnectionState() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.Y0 += i;
        if (z) {
            while (this.Y0 < arrayList.size() && (i2 = this.Y0) >= 0 && ((vh7Var2 = (vh7) arrayList.get(i2)) == null || !vh7Var2.z0)) {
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
                    vh7Var = (vh7) arrayList.get(i6);
                    if (vh7Var == null && vh7Var.z0) {
                        break;
                    }
                    this.Y0 += i;
                } else {
                    if (i6 < i3) {
                        break;
                    }
                    vh7Var = (vh7) arrayList.get(i6);
                    if (vh7Var == null) {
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
                rx1 rx1Var = this.s;
                if (rx1Var != null && this.i1 == rx1Var.getClassGuid()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void D0() {
        vh7 vh7Var = this.y0;
        if (vh7Var != null && G() && this.l0 && (vh7.d5(vh7Var.k) || vh7Var.U3())) {
            Q(vh7Var);
        }
        this.l0 = false;
    }

    public final void E() {
        ImageView imageView = this.M0;
        if (imageView != null) {
            an.F2(imageView);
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

    public final void F0(vh7 vh7Var, int[] iArr, boolean z, boolean z2, int i) {
        vh7 vh7Var2;
        if (this.I0 != null) {
            if (i != 4 && i != 1) {
                try {
                    this.N0.getWindow().addFlags(128);
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            } else {
                try {
                    this.N0.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
            }
            f17 f17Var = this.g1;
            if (i == 3) {
                this.J0 = true;
                vh7 vh7Var3 = this.y0;
                if (vh7Var3 != null && (vh7.X4(vh7Var3.k) || this.y0.s4())) {
                    an.r(f17Var);
                    hk4.I(vh7Var.K1).c0(this.y0.I0(), true, false);
                }
                this.T0 = true;
            } else if (i == 2) {
                if (z2 && (vh7Var2 = this.y0) != null) {
                    if (vh7.X4(vh7Var2.k) || this.y0.s4()) {
                        if (this.J0) {
                            f17Var.run();
                        } else {
                            an.i3(f17Var, 1000L);
                        }
                    }
                }
            } else if (this.I0.c0() && i == 4) {
                vh7 vh7Var4 = this.y0;
                if (vh7Var4 != null && vh7.X4(vh7Var4.k) && !z && (iArr == null || iArr[0] < 4)) {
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

    public final boolean H(vh7 vh7Var) {
        vh7 vh7Var2;
        boolean z;
        if (vh7Var == null || !vh7Var.k2) {
            if ((this.m0 != null || this.I0 != null) && vh7Var != null && (vh7Var2 = this.y0) != null) {
                long j = vh7Var2.T;
                if (j != 0 && j == vh7Var.T) {
                    z = this.E0;
                } else if (K(vh7Var)) {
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

    public final boolean K(vh7 vh7Var) {
        boolean z;
        boolean z2;
        vh7 vh7Var2 = this.y0;
        if (vh7Var2 != null && vh7.E0(vh7Var2.k) == vh7.E0(vh7Var.k) && this.y0.i1() == vh7Var.i1()) {
            if (this.y0.T == 0) {
                z = true;
            } else {
                z = false;
            }
            if (vh7Var.T == 0) {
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

    public final boolean P(vh7 vh7Var, boolean z) {
        if ((this.m0 != null || this.I0 != null) && vh7Var != null && this.y0 != null && K(vh7Var)) {
            y0();
            try {
                if (this.m0 != null) {
                    if (z && !fq.w() && !vh7.d5(this.y0.k) && this.y0.P0() * (1.0f - this.y0.b0) > 1.0d && LaunchActivity.M1) {
                        ValueAnimator valueAnimator = this.H1;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            this.H1.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        this.H1 = ofFloat;
                        ofFloat.addUpdateListener(this.I1);
                        this.H1.setDuration(300L);
                        this.H1.addListener(new jo4(this, (byte) 25));
                        this.H1.start();
                    } else {
                        this.m0.f0();
                    }
                } else {
                    rle rleVar = this.I0;
                    if (rleVar != null) {
                        rleVar.f0();
                    }
                }
                this.k0 = true;
                e38.f(this.y0.K1).k(e38.i2, Integer.valueOf(this.y0.i1()));
                try {
                    fq.b(1);
                    if (!this.K1) {
                        if (sl2.R().V()) {
                            sl2.R().a0(v());
                        }
                        fq.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                mk4.g(e2, true);
                this.k0 = false;
            }
        }
        return false;
    }

    public final boolean Q(final defpackage.vh7 r42) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.Q(vh7):boolean");
    }

    public final void R(int i) {
        int i2 = this.Y0;
        if (i2 >= 0) {
            ArrayList arrayList = this.V0;
            if (i2 < arrayList.size()) {
                this.Y0 = i;
                this.F0 = true;
                vh7 vh7Var = (vh7) arrayList.get(i);
                if (this.y0 != null && !K(vh7Var)) {
                    this.y0.T5();
                }
                Q(vh7Var);
            }
        }
    }

    public final void S(boolean z) {
        ArrayList arrayList;
        boolean z2;
        int i;
        int i2;
        if (pxa.J0) {
            arrayList = this.X0;
        } else {
            arrayList = this.V0;
        }
        if (z && (((i2 = pxa.O0) == 2 || (i2 == 1 && arrayList.size() == 1)) && !this.Z0)) {
            l(false, false, false, false);
            int i3 = this.Y0;
            if (i3 >= 0 && i3 < arrayList.size()) {
                vh7 vh7Var = (vh7) arrayList.get(this.Y0);
                vh7Var.b0 = 0.0f;
                vh7Var.i0 = 0;
                Q(vh7Var);
                return;
            }
            return;
        }
        if (this.U0 != null) {
            if (!pxa.K0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = pxa.K0;
        }
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        if (C0(i, arrayList) && z && pxa.O0 == 0 && !this.Z0) {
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
                        mk4.g(e, true);
                    }
                    an.r(this.g1);
                    hk4.I(this.y0.K1).c0(this.y0.I0(), true, false);
                } else {
                    return;
                }
            } else {
                q17 q17Var = this.A0;
                if (q17Var != null) {
                    q17Var.a();
                    this.A0 = null;
                }
                try {
                    this.m0.l0();
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
                this.m0 = null;
                ord.N1(this.y0);
            }
            y0();
            this.k0 = true;
            vh7 vh7Var2 = this.y0;
            vh7Var2.b0 = 0.0f;
            vh7Var2.i0 = 0;
            e38.f(vh7Var2.K1).k(e38.g2, Integer.valueOf(this.y0.i1()), 0);
            e38.f(this.y0.K1).k(e38.i2, Integer.valueOf(this.y0.i1()));
            return;
        }
        int i4 = this.Y0;
        if (i4 >= 0 && i4 < arrayList.size()) {
            vh7 vh7Var3 = this.y0;
            if (vh7Var3 != null) {
                vh7Var3.T5();
            }
            this.F0 = true;
            Q((vh7) arrayList.get(this.Y0));
        }
    }

    public final void T() {
        ArrayList arrayList;
        int i;
        boolean z;
        int i2;
        if (pxa.J0) {
            arrayList = this.X0;
        } else {
            arrayList = this.V0;
        }
        if (!arrayList.isEmpty() && (i = this.Y0) >= 0 && i < arrayList.size()) {
            vh7 vh7Var = (vh7) arrayList.get(this.Y0);
            if (vh7Var.i0 > 10) {
                f0(vh7Var, 0.0f);
                return;
            }
            if (this.U0 != null) {
                if (!pxa.K0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = pxa.K0;
            }
            if (z) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            C0(i2, arrayList);
            if (this.Y0 < arrayList.size()) {
                this.F0 = true;
                Q((vh7) arrayList.get(this.Y0));
            }
        }
    }

    public final void U(boolean z) {
        hna hnaVar;
        long j;
        if (D()) {
            B0(false);
        } else if (z) {
            int currentAccount = this.s.getCurrentAccount();
            long a = this.s.a();
            rx1 rx1Var = this.s;
            vh7 vh7Var = rx1Var.q4;
            int classGuid = rx1Var.getClassGuid();
            rx1 rx1Var2 = this.s;
            kk7 kk7Var = null;
            if (rx1Var2 != null) {
                hnaVar = rx1Var2.h7();
            } else {
                hnaVar = null;
            }
            rx1 rx1Var3 = this.s;
            if (rx1Var3 != null) {
                j = rx1Var3.t7();
            } else {
                j = 0;
            }
            rx1 rx1Var4 = this.s;
            if (rx1Var4 != null) {
                kk7Var = rx1Var4.D5;
            }
            w0(currentAccount, a, null, vh7Var, null, classGuid, false, hnaVar, j, kk7Var);
        } else if (this.h1 != null && !D()) {
        } else {
            A0(2, 0, false, false);
        }
    }

    public final boolean V() {
        c50 c50Var = this.E1;
        if (c50Var != null) {
            File file = (File) c50Var.b;
            Set set = l90.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                l90.a.remove(absolutePath);
            }
            file.delete();
            X();
            return true;
        }
        k50 k50Var = this.z1;
        if (k50Var != null && k50Var.b()) {
            this.z1 = null;
            if (!k50Var.a()) {
                k50Var.b.q();
                k50Var.i = true;
            }
            X();
            return true;
        }
        return false;
    }

    public final void W(boolean z) {
        boolean z2 = this.Z;
        l20 l20Var = this.a;
        if (z) {
            if (!z2 && pxa.z0 && c58.s0.requestAudioFocus(l20Var, 3, 2) == 1) {
                this.Z = true;
            }
        } else if (z2) {
            c58.s0.abandonAudioFocus(l20Var);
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
        vh7 vh7Var;
        w17 w17Var = this.M1;
        if (w17Var != null) {
            vh7 vh7Var2 = w17Var.a;
            this.M1 = null;
            if (pxa.J0) {
                arrayList = this.X0;
            } else {
                arrayList = this.V0;
            }
            if (arrayList != null && (i = this.Y0) >= 0 && i < arrayList.size() && (vh7Var = (vh7) arrayList.get(this.Y0)) != null && vh7.E0(vh7Var.k) == vh7.E0(vh7Var2.k) && vh7Var.i1() == vh7Var2.i1()) {
                this.F0 = false;
                float f = w17Var.b;
                vh7Var.c0 = f;
                vh7Var.b0 = f;
                vh7Var.d0 = w17Var.c;
                vh7Var.i0 = w17Var.d;
                Q(vh7Var);
                P(vh7Var, false);
                return true;
            }
        }
        return false;
    }

    public final void Z() {
        vh7 vh7Var;
        rle rleVar = this.m0;
        if (rleVar != null && (vh7Var = this.y0) != null && !this.k0) {
            if (rleVar.d != null && rleVar.Q == 2) {
                l(false, false, false, false);
                Q(vh7Var);
                return;
            }
            rleVar.g0();
        }
    }

    public final void a() {
        vh7 vh7Var;
        ArrayList arrayList = this.V0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            ArrayList arrayList3 = this.X0;
            arrayList3.clear();
            int i = this.Y0;
            if (i >= 0 && i < arrayList.size()) {
                vh7Var = (vh7) arrayList.get(this.Y0);
                arrayList2.remove(this.Y0);
            } else {
                vh7Var = null;
            }
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                int nextInt = Utilities.b.nextInt(arrayList2.size());
                arrayList3.add((vh7) arrayList2.get(nextInt));
                arrayList2.remove(nextInt);
            }
            if (vh7Var != null) {
                arrayList3.add(vh7Var);
                this.Y0 = arrayList3.size() - 1;
            }
        }
    }

    public final boolean b() {
        vh7 vh7Var = this.y0;
        if (vh7Var != null) {
            if ((vh7Var.U3() || vh7.d5(this.y0.k) || this.y0.s4()) && !this.y0.e5() && !this.y0.r4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c(vh7 vh7Var) {
        if (vh7Var != null && !this.f0.isEmpty()) {
            for (int i = 0; i < this.f0.size(); i++) {
                y17 y17Var = (y17) this.f0.get(i);
                vh7 vh7Var2 = y17Var.a;
                if (vh7Var2.U(vh7Var) && vh7Var2.K1 == vh7Var.K1) {
                    if (i == 0) {
                        synchronized (this.b) {
                            y17Var.b.W = true;
                        }
                        return;
                    }
                    this.d0.remove((y17) this.f0.remove(i));
                    e(true);
                    return;
                }
            }
        }
    }

    public final void d(vh7 vh7Var) {
        byte b;
        int i;
        int requestAudioFocus;
        if (!vh7.d5(vh7Var.k) && !vh7Var.s4()) {
            b = 1;
        } else if (this.P) {
            b = 3;
        } else {
            b = 2;
        }
        if (this.Y != b) {
            this.Y = b;
            if (b == 3) {
                requestAudioFocus = c58.s0.requestAudioFocus(this, 0, 1);
            } else {
                AudioManager audioManager = c58.s0;
                if (b == 2 && !pxa.A0) {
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
        fq7 fq7Var;
        vh7 vh7Var;
        ArrayList arrayList;
        char c;
        int indexOf;
        int i3 = 0;
        if (i != e38.a2 && i != e38.T1) {
            if (i == e38.v) {
                if (!((Boolean) objArr[2]).booleanValue()) {
                    long longValue = ((Long) objArr[1]).longValue();
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    vh7 vh7Var2 = this.y0;
                    if (vh7Var2 != null && longValue == vh7Var2.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(vh7Var2.i1()))) {
                        l(true, true, false, false);
                    }
                    ArrayList arrayList3 = this.i0;
                    if (arrayList3 != null && !arrayList3.isEmpty() && longValue == ((vh7) this.i0.get(0)).k.peer_id.channel_id) {
                        while (i3 < arrayList2.size()) {
                            Integer num = (Integer) arrayList2.get(i3);
                            vh7 vh7Var3 = (vh7) this.j0.get(num.intValue());
                            this.j0.remove(num.intValue());
                            if (vh7Var3 != null) {
                                this.i0.remove(vh7Var3);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == e38.g0) {
                long longValue2 = ((Long) objArr[0]).longValue();
                vh7 vh7Var4 = this.y0;
                if (vh7Var4 != null && vh7.E0(vh7Var4.k) == longValue2) {
                    l(false, true, false, false);
                    return;
                }
                return;
            } else {
                int i4 = e38.M0;
                int[] iArr = this.f1;
                HashMap hashMap = this.W0;
                ArrayList arrayList4 = this.V0;
                if (i == i4) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    long longValue4 = ((Long) objArr[3]).longValue();
                    vh7 vh7Var5 = this.y0;
                    if (vh7Var5 != null && vh7Var5.U3() && vh7.E0(this.y0.k) == longValue3 && this.e1 == longValue4 && !this.y0.r1) {
                        arrayList4.addAll(0, (ArrayList) objArr[1]);
                        arrayList4.addAll((ArrayList) objArr[2]);
                        int size = arrayList4.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            vh7 vh7Var6 = (vh7) arrayList4.get(i5);
                            hashMap.put(Integer.valueOf(vh7Var6.i1()), vh7Var6);
                            iArr[0] = Math.min(iArr[0], vh7Var6.i1());
                        }
                        s0();
                        if (pxa.J0) {
                            a();
                        } else {
                            vh7 vh7Var7 = this.y0;
                            if (vh7Var7 != null && (indexOf = arrayList4.indexOf(vh7Var7)) >= 0) {
                                this.Y0 = indexOf;
                            }
                        }
                        this.d1 = ConnectionsManager.generateClassGuid();
                        return;
                    }
                    return;
                }
                int i6 = e38.X;
                int i7 = e38.N0;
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
                            vh7 vh7Var8 = (vh7) arrayList5.get(i9);
                            if (!vh7Var8.e5() && !hashMap.containsKey(Integer.valueOf(vh7Var8.i1()))) {
                                i8++;
                                arrayList4.add(0, vh7Var8);
                                hashMap.put(Integer.valueOf(vh7Var8.i1()), vh7Var8);
                                iArr[c] = Math.min(iArr[c], vh7Var8.i1());
                            }
                        }
                        s0();
                        int indexOf2 = arrayList4.indexOf(this.y0);
                        if (indexOf2 >= 0) {
                            this.Y0 = indexOf2;
                        }
                        this.b1 = false;
                        if (pxa.J0) {
                            a();
                        }
                        if (i8 != 0) {
                            e38.f(this.y0.K1).k(i7, Integer.valueOf(i8));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    if (!((Boolean) objArr[2]).booleanValue() && (arrayList = this.i0) != null && !arrayList.isEmpty() && ((Long) objArr[0]).longValue() == vh7.E0(((vh7) this.i0.get(0)).k)) {
                        ArrayList arrayList6 = (ArrayList) objArr[1];
                        while (i3 < arrayList6.size()) {
                            vh7 vh7Var9 = (vh7) arrayList6.get(i3);
                            if ((vh7.d5(vh7Var9.k) || vh7Var9.s4()) && !vh7Var9.e5() && !vh7Var9.r4() && (!this.h0 || (vh7Var9.k.media_unread && !vh7Var9.Z3()))) {
                                this.i0.add(vh7Var9);
                                this.j0.put(vh7Var9.i1(), vh7Var9);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                } else if (i == e38.Q4) {
                    rle rleVar = (rle) objArr[0];
                    if (this.I0 != rleVar && this.m0 != rleVar) {
                        vh7 vh7Var10 = this.y0;
                        if (vh7Var10 != null && H(vh7Var10) && !G() && (vh7Var10.U3() || vh7.d5(vh7Var10.k))) {
                            this.l0 = true;
                        }
                        P(vh7Var10, true);
                        return;
                    }
                    return;
                } else if (i == e38.a4 && (fq7Var = this.U0) != null && objArr[0] == fq7Var) {
                    int size2 = fq7Var.c.size() - arrayList4.size();
                    arrayList4.clear();
                    arrayList4.addAll(this.U0.c);
                    s0();
                    if (pxa.J0) {
                        a();
                    } else {
                        vh7 vh7Var11 = this.y0;
                        if (vh7Var11 != null) {
                            int indexOf3 = arrayList4.indexOf(vh7Var11);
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
                                    Q((vh7) arrayList4.get(0));
                                }
                            }
                        }
                    }
                    if (size2 != 0 && (vh7Var = this.y0) != null) {
                        e38.f(vh7Var.K1).k(i7, Integer.valueOf(size2));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
        }
        String str = (String) objArr[0];
        vh7 vh7Var12 = this.y0;
        if (vh7Var12 != null && vh7Var12.K1 == i2 && hk4.t(null, vh7Var12.I0()).equals(str)) {
            if (this.E0) {
                this.F0 = true;
                Q(this.y0);
            } else if (this.H0 == null) {
                try {
                    hk4.I(mfe.w0);
                    this.H0 = w20.a(hk4.P(this.y0.k, false, true));
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
    }

    public final void e(boolean z) {
        y17 y17Var;
        if (!this.d0.isEmpty()) {
            y17Var = (y17) this.d0.get(0);
            this.e0 = y17Var;
        } else {
            y17Var = null;
            this.e0 = null;
        }
        if (y17Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, VideoEncodingService.class));
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            } else if (z) {
                y17 y17Var2 = x().e0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != y17Var2) {
                    if (y17Var2 != null) {
                        videoEncodingService.a(y17Var2);
                    } else {
                        videoEncodingService.stopSelf();
                    }
                }
            }
        }
    }

    public final boolean e0(vh7 vh7Var, boolean z, boolean z2, boolean z3) {
        sje sjeVar;
        if (vh7Var != null) {
            sjeVar = vh7Var.r0;
        } else {
            sjeVar = null;
        }
        if (vh7Var != null && sjeVar != null) {
            ArrayList arrayList = this.f0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(vh7Var.k.attachPath).delete();
                }
            }
            ?? obj = new Object();
            obj.a = vh7Var;
            obj.c = vh7Var.K1;
            obj.b = sjeVar;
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
        cx3 q = cx3.q(i);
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
        if (pxa.J0) {
            arrayList = this.X0;
        } else {
            arrayList = this.V0;
        }
        if (arrayList != null && arrayList.size() >= 2) {
            if (this.U0 != null) {
                if (!pxa.K0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = pxa.K0;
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
                vh7 vh7Var = (vh7) arrayList.get(i2);
                File file = null;
                if (!TextUtils.isEmpty(vh7Var.k.attachPath)) {
                    File file2 = new File(vh7Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    P = file;
                } else {
                    hk4.I(i);
                    P = hk4.P(vh7Var.k, false, true);
                }
                P.exists();
                if (P != file && !P.exists() && vh7Var.U3()) {
                    hk4 I = hk4.I(i);
                    TLRPC.Document I0 = vh7Var.I0();
                    if (!vh7.f6(vh7Var.k)) {
                        i3 = 0;
                    }
                    I.a0(I0, vh7Var, 0, i3);
                }
            }
        }
    }

    public final void f0(vh7 vh7Var, float f) {
        vh7 vh7Var2 = this.y0;
        if ((this.m0 != null || this.I0 != null) && vh7Var != null && vh7Var2 != null && K(vh7Var)) {
            try {
                rle rleVar = this.m0;
                if (rleVar != null) {
                    long U = rleVar.U();
                    if (U == -9223372036854775807L) {
                        this.x0 = f;
                    } else {
                        vh7Var2.b0 = f;
                        long j = (int) (((float) U) * f);
                        this.m0.p0(j, false);
                        vh7Var2.e0 = j;
                        if (!this.K1) {
                            fq.x(j);
                        }
                    }
                } else {
                    rle rleVar2 = this.I0;
                    if (rleVar2 != null) {
                        rleVar2.o0(((float) rleVar2.U()) * f);
                        if (!this.K1) {
                            fq.x(((float) this.I0.U()) * f);
                        }
                    }
                }
                e38.f(vh7Var.K1).k(e38.k2, Integer.valueOf(vh7Var2.i1()), Float.valueOf(f));
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    public final void g(int i) {
        File P;
        ArrayList arrayList = this.i0;
        if (arrayList != null) {
            int i2 = 2;
            if (arrayList.size() >= 2) {
                vh7 vh7Var = (vh7) this.i0.get(1);
                String str = vh7Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(vh7Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    P = file;
                } else {
                    hk4.I(i);
                    P = hk4.P(vh7Var.k, false, true);
                }
                P.exists();
                if (P != file && !P.exists()) {
                    hk4 I = hk4.I(i);
                    TLRPC.Document I0 = vh7Var.I0();
                    if (!vh7.f6(vh7Var.k)) {
                        i2 = 0;
                    }
                    I.a0(I0, vh7Var, 0, i2);
                }
            }
        }
    }

    public final void g0(vh7 vh7Var, long j) {
        long j2;
        vh7 vh7Var2 = this.y0;
        if ((this.m0 != null || this.I0 != null) && vh7Var != null) {
            int i = vh7Var.K1;
            if (vh7Var2 != null && K(vh7Var)) {
                try {
                    rle rleVar = this.m0;
                    if (rleVar != null) {
                        j2 = rleVar.U();
                        if (j2 != -9223372036854775807L) {
                            vh7Var2.b0 = Utilities.l(((float) j) / ((float) j2));
                        }
                        this.m0.p0(j, false);
                        vh7Var2.e0 = j;
                        vh7Var2.i0 = (int) (j / 1000);
                        if (!this.K1) {
                            fq.x(j);
                        }
                    } else {
                        rle rleVar2 = this.I0;
                        if (rleVar2 != null) {
                            j2 = rleVar2.U();
                            this.I0.o0(j);
                            if (!this.K1) {
                                fq.x(j);
                            }
                        } else {
                            j2 = 1;
                        }
                    }
                    if (j2 != 0) {
                        e38.f(i).k(e38.k2, Integer.valueOf(vh7Var2.i1()), Float.valueOf(Utilities.l(((float) j) / ((float) j2))));
                        if (this.k0) {
                            e38.f(i).k(e38.g2, Integer.valueOf(vh7Var2.i1()), Float.valueOf(vh7Var2.b0));
                        }
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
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
                an.r(this.A1);
                this.A1 = null;
            }
            if (!z && this.z1 != null) {
                z2 = this.z1.a();
            } else {
                z2 = false;
            }
            if (!z2 && this.z1 != null) {
                k50 k50Var = this.z1;
                k50Var.h = false;
                k50Var.b.b();
            }
            if (z2 && (file = this.k1) != null) {
                Set set = l90.a;
                String absolutePath = file.getAbsolutePath();
                if (absolutePath != null) {
                    l90.a.remove(absolutePath);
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
            w5a w5aVar = this.L0;
            if (z) {
                if (w5aVar != null) {
                    bitmap = w5aVar.a.d();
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
                        this.P0.addView(this.M0, tzg.c(-1.0f, -1));
                    }
                    w5a w5aVar2 = this.L0;
                    if (w5aVar2 != null) {
                        this.L0 = null;
                        w5aVar2.a();
                        return;
                    }
                    return;
                }
                return;
            }
            if (w5aVar == null) {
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
            cx3 q = cx3.q(i);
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
        boolean z = pxa.J0;
        if (i == 2) {
            pxa.J0 = true;
            pxa.K0 = false;
        } else if (i == 1) {
            pxa.K0 = true;
            pxa.J0 = false;
        } else {
            pxa.K0 = false;
            pxa.J0 = false;
        }
        MediaController x = x();
        vh7 vh7Var = x.y0;
        if (vh7Var != null && vh7Var.U3()) {
            x.f(x.y0.K1);
        }
        SharedPreferences.Editor edit = kq7.g1().edit();
        edit.putBoolean("shuffleMusic", pxa.J0);
        edit.putBoolean("playOrderReversed", pxa.K0);
        edit.apply();
        boolean z2 = pxa.J0;
        if (z != z2) {
            if (z2) {
                a();
                return;
            }
            vh7 vh7Var2 = this.y0;
            if (vh7Var2 != null) {
                int indexOf = this.V0.indexOf(vh7Var2);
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
                vh7 vh7Var = this.y0;
                an.i3(new cv(this, vh7Var, vh7Var.b0, (byte) 1), 50L);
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
        rle rleVar = this.m0;
        if (rleVar != null) {
            rleVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            rle rleVar2 = this.I0;
            if (rleVar2 != null) {
                rleVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor edit = kq7.g1().edit();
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
        e38.e().k(e38.S4, new Object[0]);
        if (!this.K1) {
            fq.B(f);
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
            rle rleVar = this.m0;
            float f2 = 0.0f;
            if (rleVar != null) {
                if (!fq.w()) {
                    f2 = f * this.G1;
                }
                rleVar.B0(f2);
                return;
            }
            rle rleVar2 = this.I0;
            if (rleVar2 != null) {
                if (fq.w()) {
                    f = 0.0f;
                }
                rleVar2.B0(f);
            }
        } catch (Exception e) {
            mk4.g(e, true);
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

    public final boolean m0(ArrayList arrayList, vh7 vh7Var, long j, boolean z, u17 u17Var, long j2) {
        HashMap hashMap;
        vh7 vh7Var2 = this.y0;
        ArrayList arrayList2 = this.V0;
        if (vh7Var2 == vh7Var) {
            int indexOf = arrayList2.indexOf(vh7Var);
            if (indexOf >= 0) {
                this.Y0 = indexOf;
            }
            return Q(vh7Var);
        }
        this.Z0 = !z;
        this.c1 = j;
        this.F0 = !arrayList2.isEmpty();
        m();
        this.G0 = u17Var;
        this.e1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && dm3.B(vh7.E0(((vh7) arrayList.get(0)).k))) {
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
            vh7 vh7Var3 = (vh7) arrayList.get(size);
            if (vh7Var3.U3()) {
                int i1 = vh7Var3.i1();
                if (i1 > 0 || z2) {
                    i = Math.min(i, i1);
                    i2 = Math.max(i2, i1);
                }
                arrayList2.add(vh7Var3);
                hashMap.put(Integer.valueOf(i1), vh7Var3);
            }
            size--;
        }
        s0();
        int indexOf2 = arrayList2.indexOf(vh7Var);
        this.Y0 = indexOf2;
        if (indexOf2 == -1) {
            m();
            this.Y0 = arrayList2.size();
            arrayList2.add(vh7Var);
            hashMap.put(Integer.valueOf(vh7Var.i1()), vh7Var);
        }
        if (vh7Var.U3() && !vh7Var.r1) {
            if (pxa.J0) {
                a();
            }
            if (z) {
                if (this.G0 == null) {
                    final q57 e0 = q57.e0(vh7Var.K1);
                    final long E0 = vh7.E0(vh7Var.k);
                    final long j3 = this.e1;
                    final long j4 = i;
                    final long j5 = i2;
                    e0.getMessagesStorage().a.b(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.t47.run():void");
                        }
                    });
                } else {
                    this.d1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return Q(vh7Var);
    }

    public final void n(c50 c50Var) {
        byte[] bArr;
        TLRPC.TL_document tL_document;
        int i;
        File file = (File) c50Var.b;
        this.k1 = file;
        long j = c50Var.a;
        this.l1 = j;
        byte[] bArr2 = (byte[]) c50Var.c;
        String str = null;
        if (bArr2 == null) {
            bArr = null;
        } else {
            bArr = (byte[]) bArr2.clone();
        }
        E0(file, j, bArr);
        if (this.v1 == 3) {
            this.E1 = c50Var;
            if (this.z1 != null) {
                k50 k50Var = this.z1;
                k50Var.b.q();
                k50Var.i = true;
                this.z1 = null;
            }
            W(false);
            h0(false);
            return;
        }
        q57.e0(this.j1).F1(this.m1, this.n1, null);
        if (this.v1 == 1) {
            TLRPC.TL_document tL_document2 = this.h1;
            String absolutePath = file.getAbsolutePath();
            long j2 = this.m1;
            vh7 vh7Var = this.q1;
            vh7 vh7Var2 = this.r1;
            boolean z = this.w1;
            int i2 = this.x1;
            if (this.y1) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            upa f = upa.f(tL_document2, null, absolutePath, j2, vh7Var, vh7Var2, null, null, null, null, z, i2, 0, i, null, null, false);
            f.T = this.o1;
            f.V = this.p1;
            f.H = this.s1;
            f.K = this.t1;
            f.S = 0L;
            r17 r17Var = this.L1;
            this.L1 = null;
            int i3 = this.j1;
            if (r17Var == null) {
                wpa.B(i3).q0(f);
            } else {
                pf5 pf5Var = new pf5(r17Var, f, i3, (byte) 7);
                if (r17Var.a) {
                    pf5Var.run();
                } else {
                    r17Var.d = pf5Var;
                    an.i3(new m46(r17Var, (byte) 27), 3000L);
                }
            }
        } else {
            this.L1 = null;
        }
        e38 f2 = e38.f(this.j1);
        int i4 = e38.t2;
        Integer valueOf = Integer.valueOf(this.i1);
        if (this.v1 == 2) {
            TLRPC.TL_document tL_document3 = this.h1;
            str = file.getAbsolutePath();
            tL_document = tL_document3;
        } else {
            tL_document = null;
        }
        f2.k(i4, valueOf, tL_document, str);
        s(true);
    }

    public final void n0(boolean z) {
        mu4 mu4Var;
        float f;
        float f2;
        w5a w5aVar = this.L0;
        if (w5aVar != null && (mu4Var = w5aVar.a.e) != null && mu4Var.Q != z && mu4Var.k != null) {
            mu4Var.Q = z;
            if (z) {
                mu4Var.d();
            }
            AnimatorSet animatorSet = mu4Var.R;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            mu4Var.R = animatorSet2;
            animatorSet2.setDuration(150L);
            mu4Var.R.setInterpolator(d93.f);
            AnimatorSet animatorSet3 = mu4Var.R;
            lu4 lu4Var = mu4Var.k;
            Property property = View.ALPHA;
            float f3 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(lu4Var, property, f);
            lu4 lu4Var2 = mu4Var.k;
            Property property2 = View.SCALE_X;
            if (z) {
                f2 = 0.8f;
            } else {
                f2 = 1.0f;
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(lu4Var2, property2, f2);
            lu4 lu4Var3 = mu4Var.k;
            Property property3 = View.SCALE_Y;
            if (z) {
                f3 = 0.8f;
            }
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(lu4Var3, property3, f3));
            mu4Var.R.start();
        }
    }

    public final void o0(TextureView textureView, gz gzVar, FrameLayout frameLayout, boolean z) {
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
                if (gzVar != null && gzVar.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.Q0 = z2;
                this.K0 = textureView;
                if (this.L0 == null) {
                    this.I0.z0(textureView);
                }
                this.P0 = gzVar;
                this.R0 = frameLayout;
                if (this.T0 && gzVar != null) {
                    gzVar.a(this.S0, 0);
                }
            }
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
        an.h3(new f53(this, i, (byte) 22));
    }

    @Override
    public final void onSensorChanged(android.hardware.SensorEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.onSensorChanged(android.hardware.SensorEvent):void");
    }

    public final void p0() {
        this.P = true;
        AudioManager audioManager = c58.s0;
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
                vh7 vh7Var = (vh7) this.i0.get(i);
                this.j0.put(vh7Var.i1(), vh7Var);
            }
        }
    }

    public final void r0(Bitmap bitmap) {
        if (this.I0 != null) {
            w5a w5aVar = this.L0;
            if (w5aVar == null) {
                if (this.N0 == null) {
                    return;
                }
                w5a w5aVar2 = new w5a();
                hv8 hv8Var = w5aVar2.a;
                this.L0 = w5aVar2;
                try {
                    w5aVar2.b = hv8Var.i(this.N0, bitmap, true);
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                if (w5aVar2.b == null) {
                    this.L0 = null;
                    hv8Var.b();
                    return;
                }
            } else {
                w5aVar.a.e();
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
            k50 k50Var = this.z1;
            k50Var.b.q();
            k50Var.i = true;
            this.z1 = null;
        }
        if (!z && (file = this.k1) != null) {
            Set set = l90.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                l90.a.remove(absolutePath);
            }
            this.k1.delete();
        }
        X();
        this.B0 = false;
        this.r = false;
        this.S = false;
    }

    public final void s0() {
        Collections.sort(this.V0, new cm6((byte) 4));
    }

    public final void t0(boolean z) {
        boolean z2;
        vh7 vh7Var = this.y0;
        if (vh7Var != null) {
            int i = 0;
            e38.f(vh7Var.K1).k(e38.v2, Boolean.valueOf(this.P));
            rle rleVar = this.I0;
            if (rleVar != null) {
                if (!this.P) {
                    i = 3;
                }
                rleVar.w0(i);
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
            rle rleVar2 = this.m0;
            if (rleVar2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            vh7 vh7Var2 = this.y0;
            float f = vh7Var2.b0;
            int i2 = vh7Var2.j0;
            if (!z && rleVar2 != null && rleVar2.c0() && i2 * f <= 1.0f) {
                vh7Var2.b0 = 0.0f;
            } else {
                vh7Var2.b0 = f;
            }
            l(false, true, false, false);
            Q(vh7Var2);
            if (z) {
                if (z2) {
                    an.i3(new dt6(this, vh7Var2, (byte) 17), 100L);
                } else {
                    P(vh7Var2, true);
                }
            }
        }
    }

    public final Bitmap u() {
        gz gzVar;
        if (this.K0 != null && (gzVar = this.P0) != null && gzVar.getParent() != null && this.K0.isAvailable()) {
            try {
                return this.K0.getBitmap();
            } catch (Throwable th) {
                mk4.g(th, true);
            }
        }
        return null;
    }

    public final void u0(vh7 vh7Var) {
        synchronized (this.D0) {
            Timer timer = this.C0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.C0 = null;
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
            vh7Var.W0();
            Timer timer2 = new Timer();
            this.C0 = timer2;
            timer2.schedule(new y23(this, vh7Var, (byte) 2), 0L, 17L);
        }
    }

    public final defpackage.xl2 v() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.v():xl2");
    }

    public final void v0(rx1 rx1Var) {
        if (rx1Var != null) {
            if ((this.f != null || this.n != null) && this.e != null) {
                if (!pxa.k(false)) {
                    vh7 vh7Var = this.y0;
                    if (vh7Var != null) {
                        if (!vh7.d5(vh7Var.k) && !this.y0.s4()) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.s = rx1Var;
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
                    Utilities.e.b(new v07(this, (byte) 3));
                    this.T = true;
                }
            }
        }
    }

    public final void w0(int i, long j, vh7 vh7Var, vh7 vh7Var2, TL_stories.StoryItem storyItem, int i2, boolean z, hna hnaVar, long j2, kk7 kk7Var) {
        boolean z2;
        long i22;
        long j3;
        vh7 vh7Var3 = this.y0;
        if (vh7Var3 != null && H(vh7Var3) && !G()) {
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
            an.h3(new vx2(i, i2, (byte) 5));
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
        this.p1 = kk7Var;
        if (vh7Var2 == null) {
            i22 = 0;
        } else {
            i22 = vh7.i2(i, vh7Var2.k, false, false);
        }
        this.n1 = i22;
        this.q1 = vh7Var;
        this.r1 = vh7Var2;
        this.s1 = storyItem;
        this.t1 = hnaVar;
        this.k1 = null;
        this.l1 = 0L;
        this.v1 = (byte) 0;
        this.A1 = new x07(this, i, j, i2, (byte) 0);
        x07 x07Var = this.A1;
        if (z2) {
            j3 = 500;
        } else {
            j3 = 50;
        }
        an.i3(x07Var, j3);
    }

    public final void x0() {
        if (!this.f0.isEmpty()) {
            y17 y17Var = (y17) this.f0.get(0);
            sje sjeVar = y17Var.b;
            synchronized (this.b) {
                if (sjeVar != null) {
                    sjeVar.W = false;
                }
            }
            new Thread(new m46(y17Var, (byte) 28)).start();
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
                    mk4.g(e, true);
                }
            }
        }
    }

    public final long z(vh7 vh7Var) {
        vh7 vh7Var2 = this.y0;
        if ((this.m0 != null || this.I0 != null) && vh7Var != null && vh7Var2 != null && K(vh7Var)) {
            try {
                rle rleVar = this.m0;
                if (rleVar != null) {
                    return rleVar.S();
                }
                rle rleVar2 = this.I0;
                if (rleVar2 != null) {
                    return rleVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void z0(rx1 rx1Var, boolean z, boolean z2) {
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
            if ((this.f != null || this.n != null) && this.e != null && this.s == rx1Var) {
                this.s = null;
                this.T = false;
                this.w = false;
                this.M = false;
                this.r = false;
                this.P = false;
                Utilities.e.b(new v07(this, (byte) 2));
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
