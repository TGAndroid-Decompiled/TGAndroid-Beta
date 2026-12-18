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
public class MediaController implements AudioManager.OnAudioFocusChangeListener, r18, SensorEventListener {
    public static final ConcurrentHashMap N1 = new ConcurrentHashMap();
    public static volatile MediaController O1;
    public static long P1;
    public static boolean Q1;
    public m07 A0;
    public volatile tz6 A1;
    public boolean B0;
    public boolean B1;
    public boolean C1;
    public boolean D1;
    public boolean E0;
    public d40 E1;
    public boolean F0;
    public g47 F1;
    public q07 G0;
    public float G1;
    public byte H;
    public y10 H0;
    public ValueAnimator H1;
    public int I;
    public b0d I0;
    public int J;
    public boolean J0;
    public rw J1;
    public long K;
    public TextureView K0;
    public boolean K1;
    public q4a L0;
    public n07 L1;
    public boolean M;
    public ImageView M0;
    public s07 M1;
    public boolean N;
    public LaunchActivity N0;
    public ViewGroup O0;
    public boolean P;
    public iy P0;
    public boolean Q;
    public boolean Q0;
    public boolean R;
    public FrameLayout R0;
    public boolean S;
    public float S0;
    public boolean T;
    public boolean T0;
    public float U;
    public zo7 U0;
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
    public u07 e0;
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
    public ij7 p1;
    public int q0;
    public ug7 q1;
    public boolean r;
    public String r0;
    public ug7 r1;
    public zw1 s;
    public long s0;
    public TL_stories.StoryItem s1;
    public yla t1;
    public byte v1;
    public boolean w;
    public boolean w1;
    public long x;
    public float x0;
    public int x1;
    public int y;
    public ug7 y0;
    public boolean y1;
    public ug7 z0;
    public volatile l40 z1;
    public final n10 a = new n10(this, (byte) 1);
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
    public b0d m0 = null;
    public b0d n0 = null;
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
    public final b07 g1 = new b07(this);
    public int i1 = -1;
    public final Object u1 = new Object();
    public final wf0 I1 = new wf0(this, (byte) 7);

    public MediaController() {
        Utilities.e.b(new sz6(this, (byte) 0));
        cm.f3(new sz6(this, (byte) 1));
    }

    public static int B(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            pj4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            pj4.g(th, true);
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
                                pj4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                pj4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    pj4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void G0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = wz8.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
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
            nn6.o(le9.l(length, "XMP segment too large: "));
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
                                    pj4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                pj4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    pj4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void M() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            cm.f3(new us6((byte) 2));
        } else {
            t25.a().b(0);
        }
    }

    public static int O(int r5, int r6, int r7, int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.O(int, int, int, int, int):int");
    }

    public static void a0(String str, String str2, Context context, yvc yvcVar) {
        ee eeVar;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && context != null) {
            File file = new File(str);
            File file2 = new File(str2);
            if (file.exists() && file2.exists()) {
                if (!cm.J1(Uri.fromFile(file), 0) && !cm.J1(Uri.fromFile(file2), 0)) {
                    boolean[] zArr = {false};
                    boolean[] zArr2 = new boolean[1];
                    try {
                        ee eeVar2 = new ee(2, null, context);
                        eeVar2.n(on6.M0(2131748461, null));
                        eeVar2.setCanceledOnTouchOutside(false);
                        eeVar2.setCancelable(true);
                        eeVar2.setOnCancelListener(new dq1(zArr, (byte) 3));
                        cm.g3(new uz6(zArr2, eeVar2, (byte) 1), 250L);
                        eeVar = eeVar2;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        eeVar = null;
                    }
                    new Thread(new rl7(file, file2, zArr, yvcVar, eeVar, zArr2)).start();
                    return;
                }
                return;
            }
            b0(str, context, 0, null, null, yvcVar);
        }
    }

    public static void b0(java.lang.String r12, android.content.Context r13, int r14, java.lang.String r15, java.lang.String r16, defpackage.yvc r17) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.b0(java.lang.String, android.content.Context, int, java.lang.String, java.lang.String, yvc):void");
    }

    public static Uri c0(int i, File file, String str) {
        Uri contentUri;
        try {
            ContentValues contentValues = new ContentValues();
            String E = kj4.E(file);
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
                    str = cm.q0(0, E);
                }
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", mimeTypeFromExtension);
            } else if (i == 1) {
                if (str == null) {
                    str = cm.q0(1, E);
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
                cm.D(fileInputStream, a.b.getContentResolver().openOutputStream(insert));
                fileInputStream.close();
            }
            return insert;
        } catch (Exception e) {
            pj4.g(e, true);
            return null;
        }
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static void d0(Context context, k5 k5Var, ArrayList arrayList, lr7 lr7Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        l07 l07Var = new l07(context, k5Var, arrayList, lr7Var);
        cm.g3(new k07(l07Var, (byte) 2), 250L);
        new Thread(new k07(l07Var, (byte) 3)).start();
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
            File i1 = cm.i1();
            i1.mkdirs();
            if (cm.J1(Uri.fromFile(i1), 0)) {
                return null;
            }
            int i = 0;
            do {
                File i12 = cm.i1();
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
            pj4.g(e, true);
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
            for (AudioDeviceInfo audioDeviceInfo : t38.s0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            pj4.g(e, true);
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

    public final long A(ug7 ug7Var) {
        long j;
        ug7 ug7Var2 = this.y0;
        if (this.I0 != null && this.m0 == null && ug7Var != null && ug7Var2 != null && K(ug7Var)) {
            try {
                b0d b0dVar = this.I0;
                long S = b0dVar.S();
                v1b v1bVar = b0dVar.i0;
                if (v1bVar != null) {
                    long nanoTime = System.nanoTime();
                    synchronized (v1bVar) {
                        long j2 = Long.MIN_VALUE;
                        long j3 = -1;
                        for (int i = 0; i < v1bVar.d; i++) {
                            long j4 = v1bVar.a[i];
                            if (j4 <= nanoTime && j4 > j2) {
                                j3 = v1bVar.b[i];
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
        return z(ug7Var);
    }

    public final void A0(final int i, int i2, boolean z, boolean z2) {
        if (this.B1) {
            d40 d40Var = this.E1;
            if (d40Var != null) {
                this.E1 = null;
                if (i == 0) {
                    s(false);
                    return;
                }
                this.v1 = i;
                this.w1 = z;
                this.x1 = i2;
                this.y1 = z2;
                n(d40Var);
                return;
            } else if (this.C1) {
                if (this.v1 == 3) {
                    this.v1 = i;
                    this.w1 = z;
                    this.x1 = i2;
                    this.y1 = z2;
                    if (i == 0) {
                        if (this.z1 != null) {
                            l40 l40Var = this.z1;
                            l40Var.h = false;
                            l40Var.b.b();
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
                    cm.r(this.A1);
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
                    l40 l40Var2 = this.z1;
                    if (i == 0) {
                        l40Var2.h = false;
                        l40Var2.b.b();
                        s(false);
                    } else {
                        l40Var2.h = true;
                        a50 a50Var = l40Var2.b;
                        a50Var.getClass();
                        a50.s();
                        int i3 = a50Var.e().a;
                        if (l40Var2.h && (i3 == 3 || i3 == 5)) {
                            l40Var2.h = false;
                            l40Var2.b.i();
                        }
                    }
                }
                try {
                    this.O0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                final int i4 = this.j1;
                final int i5 = this.i1;
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i6;
                        ConcurrentHashMap concurrentHashMap = MediaController.N1;
                        v18 f = v18.f(i4);
                        Integer valueOf = Integer.valueOf(i5);
                        if (i == 2) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        f.k(v18.p2, valueOf, Integer.valueOf(i6));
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
                l40 l40Var = this.z1;
                a50 a50Var = l40Var.b;
                a50Var.getClass();
                a50.s();
                int i = a50Var.e().a;
                if (i == 6) {
                    l40Var.j = !l40Var.j;
                    return;
                }
                boolean z2 = false;
                l40Var.j = false;
                if (i == 3) {
                    l40Var.b.o();
                } else if (i == 5) {
                    a50 a50Var2 = l40Var.b;
                    a50Var2.getClass();
                    a50.s();
                    if (a50Var2.G == 5) {
                        a50Var2.h.b("resume requested: trim=" + a50Var2.r + ".." + a50Var2.s + ", sourceDurationMs=" + a50Var2.k());
                        a50Var2.r();
                        a50Var2.u(6);
                        x40 x40Var = a50Var2.z;
                        if (x40Var == null) {
                            a50Var2.h(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j = a50Var2.r;
                        long j2 = a50Var2.s;
                        if (j2 >= a50.t(a50Var2.p)) {
                            z2 = true;
                        }
                        a50Var2.l(1);
                        long j3 = ((j2 - j) * 48000) / 1000;
                        a50Var2.p = j3;
                        a50Var2.r = 0L;
                        a50Var2.s = a50.t(j3);
                        a50Var2.d();
                        a50Var2.h.b("resume prefix selected: source=" + x40Var.b.getName() + ", trim=" + j + ".." + j2);
                        File file = x40Var.b;
                        if (z2) {
                            j2 = -1;
                        }
                        a50Var2.w(j, j2, file);
                    }
                }
            }
        }
    }

    public final boolean C() {
        ArrayList arrayList;
        ug7 ug7Var = this.y0;
        if (ug7Var == null || ((!ug7.W4(ug7Var.k) && !this.y0.l4()) || (arrayList = this.i0) == null || arrayList.size() <= 1 || !this.i0.contains(this.y0) || this.i0.indexOf(this.y0) >= this.i0.size() - 1)) {
            return true;
        }
        return false;
    }

    public final boolean C0(int i, ArrayList arrayList) {
        boolean z;
        int size;
        ug7 ug7Var;
        int i2;
        ug7 ug7Var2;
        int i3 = this.Y0;
        int i4 = 0;
        if (ConnectionsManager.getInstance(ztc.w0).getConnectionState() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.Y0 += i;
        if (z) {
            while (this.Y0 < arrayList.size() && (i2 = this.Y0) >= 0 && ((ug7Var2 = (ug7) arrayList.get(i2)) == null || !ug7Var2.z0)) {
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
                    ug7Var = (ug7) arrayList.get(i6);
                    if (ug7Var == null && ug7Var.z0) {
                        break;
                    }
                    this.Y0 += i;
                } else {
                    if (i6 < i3) {
                        break;
                    }
                    ug7Var = (ug7) arrayList.get(i6);
                    if (ug7Var == null) {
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
                zw1 zw1Var = this.s;
                if (zw1Var != null && this.i1 == zw1Var.getClassGuid()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void D0() {
        ug7 ug7Var = this.y0;
        if (ug7Var != null && G() && this.l0 && (ug7.W4(ug7Var.k) || ug7Var.N3())) {
            Q(ug7Var);
        }
        this.l0 = false;
    }

    public final void E() {
        ImageView imageView = this.M0;
        if (imageView != null) {
            cm.E2(imageView);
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

    public final void F0(ug7 ug7Var, int[] iArr, boolean z, boolean z2, int i) {
        ug7 ug7Var2;
        if (this.I0 != null) {
            if (i != 4 && i != 1) {
                try {
                    this.N0.getWindow().addFlags(128);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            } else {
                try {
                    this.N0.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
            }
            b07 b07Var = this.g1;
            if (i == 3) {
                this.J0 = true;
                ug7 ug7Var3 = this.y0;
                if (ug7Var3 != null && (ug7.Q4(ug7Var3.k) || this.y0.l4())) {
                    cm.r(b07Var);
                    kj4.H(ug7Var.K1).b0(this.y0.F0(), true, false);
                }
                this.T0 = true;
            } else if (i == 2) {
                if (z2 && (ug7Var2 = this.y0) != null) {
                    if (ug7.Q4(ug7Var2.k) || this.y0.l4()) {
                        if (this.J0) {
                            b07Var.run();
                        } else {
                            cm.g3(b07Var, 1000L);
                        }
                    }
                }
            } else if (this.I0.c0() && i == 4) {
                ug7 ug7Var4 = this.y0;
                if (ug7Var4 != null && ug7.Q4(ug7Var4.k) && !z && (iArr == null || iArr[0] < 4)) {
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

    public final boolean H(ug7 ug7Var) {
        ug7 ug7Var2;
        boolean z;
        if (ug7Var == null || !ug7Var.j2) {
            if ((this.m0 != null || this.I0 != null) && ug7Var != null && (ug7Var2 = this.y0) != null) {
                long j = ug7Var2.T;
                if (j != 0 && j == ug7Var.T) {
                    z = this.E0;
                } else if (K(ug7Var)) {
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

    public final boolean K(ug7 ug7Var) {
        boolean z;
        boolean z2;
        ug7 ug7Var2 = this.y0;
        if (ug7Var2 != null && ug7.B0(ug7Var2.k) == ug7.B0(ug7Var.k) && this.y0.f1() == ug7Var.f1()) {
            if (this.y0.T == 0) {
                z = true;
            } else {
                z = false;
            }
            if (ug7Var.T == 0) {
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

    public final boolean P(ug7 ug7Var, boolean z) {
        if ((this.m0 != null || this.I0 != null) && ug7Var != null && this.y0 != null && K(ug7Var)) {
            y0();
            try {
                if (this.m0 != null) {
                    if (z && !hp.w() && !ug7.W4(this.y0.k) && this.y0.M0() * (1.0f - this.y0.b0) > 1.0d && LaunchActivity.K1) {
                        ValueAnimator valueAnimator = this.H1;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            this.H1.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        this.H1 = ofFloat;
                        ofFloat.addUpdateListener(this.I1);
                        this.H1.setDuration(300L);
                        this.H1.addListener(new g15(this, (byte) 23));
                        this.H1.start();
                    } else {
                        this.m0.f0();
                    }
                } else {
                    b0d b0dVar = this.I0;
                    if (b0dVar != null) {
                        b0dVar.f0();
                    }
                }
                this.k0 = true;
                v18.f(this.y0.K1).k(v18.i2, Integer.valueOf(this.y0.f1()));
                try {
                    hp.b(1);
                    if (!this.K1) {
                        if (yk2.A().I()) {
                            yk2.A().b0(v());
                        }
                        hp.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
                this.k0 = false;
            }
        }
        return false;
    }

    public final boolean Q(final defpackage.ug7 r42) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.Q(ug7):boolean");
    }

    public final void R(int i) {
        int i2 = this.Y0;
        if (i2 >= 0) {
            ArrayList arrayList = this.V0;
            if (i2 < arrayList.size()) {
                this.Y0 = i;
                this.F0 = true;
                ug7 ug7Var = (ug7) arrayList.get(i);
                if (this.y0 != null && !K(ug7Var)) {
                    this.y0.M5();
                }
                Q(ug7Var);
            }
        }
    }

    public final void S(boolean z) {
        ArrayList arrayList;
        boolean z2;
        int i;
        int i2;
        if (hwa.J0) {
            arrayList = this.X0;
        } else {
            arrayList = this.V0;
        }
        if (z && (((i2 = hwa.O0) == 2 || (i2 == 1 && arrayList.size() == 1)) && !this.Z0)) {
            l(false, false, false, false);
            int i3 = this.Y0;
            if (i3 >= 0 && i3 < arrayList.size()) {
                ug7 ug7Var = (ug7) arrayList.get(this.Y0);
                ug7Var.b0 = 0.0f;
                ug7Var.i0 = 0;
                Q(ug7Var);
                return;
            }
            return;
        }
        if (this.U0 != null) {
            if (!hwa.K0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = hwa.K0;
        }
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        if (C0(i, arrayList) && z && hwa.O0 == 0 && !this.Z0) {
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
                        pj4.g(e, true);
                    }
                    cm.r(this.g1);
                    kj4.H(this.y0.K1).b0(this.y0.F0(), true, false);
                } else {
                    return;
                }
            } else {
                m07 m07Var = this.A0;
                if (m07Var != null) {
                    m07Var.a();
                    this.A0 = null;
                }
                try {
                    this.m0.l0();
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
                this.m0 = null;
                j6c.M1(this.y0);
            }
            y0();
            this.k0 = true;
            ug7 ug7Var2 = this.y0;
            ug7Var2.b0 = 0.0f;
            ug7Var2.i0 = 0;
            v18.f(ug7Var2.K1).k(v18.g2, Integer.valueOf(this.y0.f1()), 0);
            v18.f(this.y0.K1).k(v18.i2, Integer.valueOf(this.y0.f1()));
            return;
        }
        int i4 = this.Y0;
        if (i4 >= 0 && i4 < arrayList.size()) {
            ug7 ug7Var3 = this.y0;
            if (ug7Var3 != null) {
                ug7Var3.M5();
            }
            this.F0 = true;
            Q((ug7) arrayList.get(this.Y0));
        }
    }

    public final void T() {
        ArrayList arrayList;
        int i;
        boolean z;
        int i2;
        if (hwa.J0) {
            arrayList = this.X0;
        } else {
            arrayList = this.V0;
        }
        if (!arrayList.isEmpty() && (i = this.Y0) >= 0 && i < arrayList.size()) {
            ug7 ug7Var = (ug7) arrayList.get(this.Y0);
            if (ug7Var.i0 > 10) {
                f0(ug7Var, 0.0f);
                return;
            }
            if (this.U0 != null) {
                if (!hwa.K0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = hwa.K0;
            }
            if (z) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            C0(i2, arrayList);
            if (this.Y0 < arrayList.size()) {
                this.F0 = true;
                Q((ug7) arrayList.get(this.Y0));
            }
        }
    }

    public final void U(boolean z) {
        yla ylaVar;
        long j;
        if (D()) {
            B0(false);
        } else if (z) {
            int currentAccount = this.s.getCurrentAccount();
            long a = this.s.a();
            zw1 zw1Var = this.s;
            ug7 ug7Var = zw1Var.p4;
            int classGuid = zw1Var.getClassGuid();
            zw1 zw1Var2 = this.s;
            ij7 ij7Var = null;
            if (zw1Var2 != null) {
                ylaVar = zw1Var2.d7();
            } else {
                ylaVar = null;
            }
            zw1 zw1Var3 = this.s;
            if (zw1Var3 != null) {
                j = zw1Var3.p7();
            } else {
                j = 0;
            }
            zw1 zw1Var4 = this.s;
            if (zw1Var4 != null) {
                ij7Var = zw1Var4.B5;
            }
            w0(currentAccount, a, null, ug7Var, null, classGuid, false, ylaVar, j, ij7Var);
        } else if (this.h1 != null && !D()) {
        } else {
            A0(2, 0, false, false);
        }
    }

    public final boolean V() {
        d40 d40Var = this.E1;
        if (d40Var != null) {
            File file = (File) d40Var.b;
            Set set = n80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                n80.a.remove(absolutePath);
            }
            file.delete();
            X();
            return true;
        }
        l40 l40Var = this.z1;
        if (l40Var != null && l40Var.b()) {
            this.z1 = null;
            if (!l40Var.a()) {
                l40Var.b.q();
                l40Var.i = true;
            }
            X();
            return true;
        }
        return false;
    }

    public final void W(boolean z) {
        boolean z2 = this.Z;
        n10 n10Var = this.a;
        if (z) {
            if (!z2 && hwa.A0 && t38.s0.requestAudioFocus(n10Var, 3, 2) == 1) {
                this.Z = true;
            }
        } else if (z2) {
            t38.s0.abandonAudioFocus(n10Var);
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
        ug7 ug7Var;
        s07 s07Var = this.M1;
        if (s07Var != null) {
            ug7 ug7Var2 = s07Var.a;
            this.M1 = null;
            if (hwa.J0) {
                arrayList = this.X0;
            } else {
                arrayList = this.V0;
            }
            if (arrayList != null && (i = this.Y0) >= 0 && i < arrayList.size() && (ug7Var = (ug7) arrayList.get(this.Y0)) != null && ug7.B0(ug7Var.k) == ug7.B0(ug7Var2.k) && ug7Var.f1() == ug7Var2.f1()) {
                this.F0 = false;
                float f = s07Var.b;
                ug7Var.c0 = f;
                ug7Var.b0 = f;
                ug7Var.d0 = s07Var.c;
                ug7Var.i0 = s07Var.d;
                Q(ug7Var);
                P(ug7Var, false);
                return true;
            }
        }
        return false;
    }

    public final void Z() {
        ug7 ug7Var;
        b0d b0dVar = this.m0;
        if (b0dVar != null && (ug7Var = this.y0) != null && !this.k0) {
            if (b0dVar.d != null && b0dVar.P == 2) {
                l(false, false, false, false);
                Q(ug7Var);
                return;
            }
            b0dVar.g0();
        }
    }

    public final void a() {
        ug7 ug7Var;
        ArrayList arrayList = this.V0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            ArrayList arrayList3 = this.X0;
            arrayList3.clear();
            int i = this.Y0;
            if (i >= 0 && i < arrayList.size()) {
                ug7Var = (ug7) arrayList.get(this.Y0);
                arrayList2.remove(this.Y0);
            } else {
                ug7Var = null;
            }
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                int nextInt = Utilities.b.nextInt(arrayList2.size());
                arrayList3.add((ug7) arrayList2.get(nextInt));
                arrayList2.remove(nextInt);
            }
            if (ug7Var != null) {
                arrayList3.add(ug7Var);
                this.Y0 = arrayList3.size() - 1;
            }
        }
    }

    public final boolean b() {
        ug7 ug7Var = this.y0;
        if (ug7Var != null) {
            if ((ug7Var.N3() || ug7.W4(this.y0.k) || this.y0.l4()) && !this.y0.X4() && !this.y0.k4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c(ug7 ug7Var) {
        if (ug7Var != null && !this.f0.isEmpty()) {
            for (int i = 0; i < this.f0.size(); i++) {
                u07 u07Var = (u07) this.f0.get(i);
                ug7 ug7Var2 = u07Var.a;
                if (ug7Var2.T(ug7Var) && ug7Var2.K1 == ug7Var.K1) {
                    if (i == 0) {
                        synchronized (this.b) {
                            u07Var.b.W = true;
                        }
                        return;
                    }
                    this.d0.remove((u07) this.f0.remove(i));
                    e(true);
                    return;
                }
            }
        }
    }

    public final void d(ug7 ug7Var) {
        byte b;
        int i;
        int requestAudioFocus;
        if (!ug7.W4(ug7Var.k) && !ug7Var.l4()) {
            b = 1;
        } else if (this.P) {
            b = 3;
        } else {
            b = 2;
        }
        if (this.Y != b) {
            this.Y = b;
            if (b == 3) {
                requestAudioFocus = t38.s0.requestAudioFocus(this, 0, 1);
            } else {
                AudioManager audioManager = t38.s0;
                if (b == 2 && !hwa.B0) {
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
        zo7 zo7Var;
        ug7 ug7Var;
        ArrayList arrayList;
        char c;
        int indexOf;
        int i3 = 0;
        if (i != v18.a2 && i != v18.T1) {
            if (i == v18.v) {
                if (!((Boolean) objArr[2]).booleanValue()) {
                    long longValue = ((Long) objArr[1]).longValue();
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    ug7 ug7Var2 = this.y0;
                    if (ug7Var2 != null && longValue == ug7Var2.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(ug7Var2.f1()))) {
                        l(true, true, false, false);
                    }
                    ArrayList arrayList3 = this.i0;
                    if (arrayList3 != null && !arrayList3.isEmpty() && longValue == ((ug7) this.i0.get(0)).k.peer_id.channel_id) {
                        while (i3 < arrayList2.size()) {
                            Integer num = (Integer) arrayList2.get(i3);
                            ug7 ug7Var3 = (ug7) this.j0.get(num.intValue());
                            this.j0.remove(num.intValue());
                            if (ug7Var3 != null) {
                                this.i0.remove(ug7Var3);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == v18.g0) {
                long longValue2 = ((Long) objArr[0]).longValue();
                ug7 ug7Var4 = this.y0;
                if (ug7Var4 != null && ug7.B0(ug7Var4.k) == longValue2) {
                    l(false, true, false, false);
                    return;
                }
                return;
            } else {
                int i4 = v18.M0;
                int[] iArr = this.f1;
                HashMap hashMap = this.W0;
                ArrayList arrayList4 = this.V0;
                if (i == i4) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    long longValue4 = ((Long) objArr[3]).longValue();
                    ug7 ug7Var5 = this.y0;
                    if (ug7Var5 != null && ug7Var5.N3() && ug7.B0(this.y0.k) == longValue3 && this.e1 == longValue4 && !this.y0.r1) {
                        arrayList4.addAll(0, (ArrayList) objArr[1]);
                        arrayList4.addAll((ArrayList) objArr[2]);
                        int size = arrayList4.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            ug7 ug7Var6 = (ug7) arrayList4.get(i5);
                            hashMap.put(Integer.valueOf(ug7Var6.f1()), ug7Var6);
                            iArr[0] = Math.min(iArr[0], ug7Var6.f1());
                        }
                        s0();
                        if (hwa.J0) {
                            a();
                        } else {
                            ug7 ug7Var7 = this.y0;
                            if (ug7Var7 != null && (indexOf = arrayList4.indexOf(ug7Var7)) >= 0) {
                                this.Y0 = indexOf;
                            }
                        }
                        this.d1 = ConnectionsManager.generateClassGuid();
                        return;
                    }
                    return;
                }
                int i6 = v18.X;
                int i7 = v18.N0;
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
                            ug7 ug7Var8 = (ug7) arrayList5.get(i9);
                            if (!ug7Var8.X4() && !hashMap.containsKey(Integer.valueOf(ug7Var8.f1()))) {
                                i8++;
                                arrayList4.add(0, ug7Var8);
                                hashMap.put(Integer.valueOf(ug7Var8.f1()), ug7Var8);
                                iArr[c] = Math.min(iArr[c], ug7Var8.f1());
                            }
                        }
                        s0();
                        int indexOf2 = arrayList4.indexOf(this.y0);
                        if (indexOf2 >= 0) {
                            this.Y0 = indexOf2;
                        }
                        this.b1 = false;
                        if (hwa.J0) {
                            a();
                        }
                        if (i8 != 0) {
                            v18.f(this.y0.K1).k(i7, Integer.valueOf(i8));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    if (!((Boolean) objArr[2]).booleanValue() && (arrayList = this.i0) != null && !arrayList.isEmpty() && ((Long) objArr[0]).longValue() == ug7.B0(((ug7) this.i0.get(0)).k)) {
                        ArrayList arrayList6 = (ArrayList) objArr[1];
                        while (i3 < arrayList6.size()) {
                            ug7 ug7Var9 = (ug7) arrayList6.get(i3);
                            if ((ug7.W4(ug7Var9.k) || ug7Var9.l4()) && !ug7Var9.X4() && !ug7Var9.k4() && (!this.h0 || (ug7Var9.k.media_unread && !ug7Var9.S3()))) {
                                this.i0.add(ug7Var9);
                                this.j0.put(ug7Var9.f1(), ug7Var9);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                } else if (i == v18.M4) {
                    b0d b0dVar = (b0d) objArr[0];
                    if (this.I0 != b0dVar && this.m0 != b0dVar) {
                        ug7 ug7Var10 = this.y0;
                        if (ug7Var10 != null && H(ug7Var10) && !G() && (ug7Var10.N3() || ug7.W4(ug7Var10.k))) {
                            this.l0 = true;
                        }
                        P(ug7Var10, true);
                        return;
                    }
                    return;
                } else if (i == v18.X3 && (zo7Var = this.U0) != null && objArr[0] == zo7Var) {
                    int size2 = zo7Var.c.size() - arrayList4.size();
                    arrayList4.clear();
                    arrayList4.addAll(this.U0.c);
                    s0();
                    if (hwa.J0) {
                        a();
                    } else {
                        ug7 ug7Var11 = this.y0;
                        if (ug7Var11 != null) {
                            int indexOf3 = arrayList4.indexOf(ug7Var11);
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
                                    Q((ug7) arrayList4.get(0));
                                }
                            }
                        }
                    }
                    if (size2 != 0 && (ug7Var = this.y0) != null) {
                        v18.f(ug7Var.K1).k(i7, Integer.valueOf(size2));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
        }
        String str = (String) objArr[0];
        ug7 ug7Var12 = this.y0;
        if (ug7Var12 != null && ug7Var12.K1 == i2 && kj4.s(null, ug7Var12.F0()).equals(str)) {
            if (this.E0) {
                this.F0 = true;
                Q(this.y0);
            } else if (this.H0 == null) {
                try {
                    kj4.H(ztc.w0);
                    this.H0 = y10.a(kj4.O(this.y0.k, false, true));
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
    }

    public final void e(boolean z) {
        u07 u07Var;
        if (!this.d0.isEmpty()) {
            u07Var = (u07) this.d0.get(0);
            this.e0 = u07Var;
        } else {
            u07Var = null;
            this.e0 = null;
        }
        if (u07Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, VideoEncodingService.class));
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            } else if (z) {
                u07 u07Var2 = x().e0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != u07Var2) {
                    if (u07Var2 != null) {
                        videoEncodingService.a(u07Var2);
                    } else {
                        videoEncodingService.stopSelf();
                    }
                }
            }
        }
    }

    public final boolean e0(ug7 ug7Var, boolean z, boolean z2, boolean z3) {
        byc bycVar;
        if (ug7Var != null) {
            bycVar = ug7Var.r0;
        } else {
            bycVar = null;
        }
        if (ug7Var != null && bycVar != null) {
            ArrayList arrayList = this.f0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(ug7Var.k.attachPath).delete();
                }
            }
            ?? obj = new Object();
            obj.a = ug7Var;
            obj.c = ug7Var.K1;
            obj.b = bycVar;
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
        File O;
        bw3 q = bw3.q(i);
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
        if (hwa.J0) {
            arrayList = this.X0;
        } else {
            arrayList = this.V0;
        }
        if (arrayList != null && arrayList.size() >= 2) {
            if (this.U0 != null) {
                if (!hwa.K0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = hwa.K0;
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
                ug7 ug7Var = (ug7) arrayList.get(i2);
                File file = null;
                if (!TextUtils.isEmpty(ug7Var.k.attachPath)) {
                    File file2 = new File(ug7Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    kj4.H(i);
                    O = kj4.O(ug7Var.k, false, true);
                }
                O.exists();
                if (O != file && !O.exists() && ug7Var.N3()) {
                    kj4 H = kj4.H(i);
                    TLRPC.Document F0 = ug7Var.F0();
                    if (!ug7.Y5(ug7Var.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, ug7Var, 0, i3);
                }
            }
        }
    }

    public final void f0(ug7 ug7Var, float f) {
        ug7 ug7Var2 = this.y0;
        if ((this.m0 != null || this.I0 != null) && ug7Var != null && ug7Var2 != null && K(ug7Var)) {
            try {
                b0d b0dVar = this.m0;
                if (b0dVar != null) {
                    long U = b0dVar.U();
                    if (U == -9223372036854775807L) {
                        this.x0 = f;
                    } else {
                        ug7Var2.b0 = f;
                        long j = (int) (((float) U) * f);
                        this.m0.p0(j, false);
                        ug7Var2.e0 = j;
                        if (!this.K1) {
                            hp.x(j);
                        }
                    }
                } else {
                    b0d b0dVar2 = this.I0;
                    if (b0dVar2 != null) {
                        b0dVar2.o0(((float) b0dVar2.U()) * f);
                        if (!this.K1) {
                            hp.x(((float) this.I0.U()) * f);
                        }
                    }
                }
                v18.f(ug7Var.K1).k(v18.k2, Integer.valueOf(ug7Var2.f1()), Float.valueOf(f));
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public final void g(int i) {
        File O;
        ArrayList arrayList = this.i0;
        if (arrayList != null) {
            int i2 = 2;
            if (arrayList.size() >= 2) {
                ug7 ug7Var = (ug7) this.i0.get(1);
                String str = ug7Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(ug7Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    kj4.H(i);
                    O = kj4.O(ug7Var.k, false, true);
                }
                O.exists();
                if (O != file && !O.exists()) {
                    kj4 H = kj4.H(i);
                    TLRPC.Document F0 = ug7Var.F0();
                    if (!ug7.Y5(ug7Var.k)) {
                        i2 = 0;
                    }
                    H.Z(F0, ug7Var, 0, i2);
                }
            }
        }
    }

    public final void g0(ug7 ug7Var, long j) {
        long j2;
        ug7 ug7Var2 = this.y0;
        if ((this.m0 != null || this.I0 != null) && ug7Var != null) {
            int i = ug7Var.K1;
            if (ug7Var2 != null && K(ug7Var)) {
                try {
                    b0d b0dVar = this.m0;
                    if (b0dVar != null) {
                        j2 = b0dVar.U();
                        if (j2 != -9223372036854775807L) {
                            ug7Var2.b0 = Utilities.l(((float) j) / ((float) j2));
                        }
                        this.m0.p0(j, false);
                        ug7Var2.e0 = j;
                        ug7Var2.i0 = (int) (j / 1000);
                        if (!this.K1) {
                            hp.x(j);
                        }
                    } else {
                        b0d b0dVar2 = this.I0;
                        if (b0dVar2 != null) {
                            j2 = b0dVar2.U();
                            this.I0.o0(j);
                            if (!this.K1) {
                                hp.x(j);
                            }
                        } else {
                            j2 = 1;
                        }
                    }
                    if (j2 != 0) {
                        v18.f(i).k(v18.k2, Integer.valueOf(ug7Var2.f1()), Float.valueOf(Utilities.l(((float) j) / ((float) j2))));
                        if (this.k0) {
                            v18.f(i).k(v18.g2, Integer.valueOf(ug7Var2.f1()), Float.valueOf(ug7Var2.b0));
                        }
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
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
                cm.r(this.A1);
                this.A1 = null;
            }
            if (!z && this.z1 != null) {
                z2 = this.z1.a();
            } else {
                z2 = false;
            }
            if (!z2 && this.z1 != null) {
                l40 l40Var = this.z1;
                l40Var.h = false;
                l40Var.b.b();
            }
            if (z2 && (file = this.k1) != null) {
                Set set = n80.a;
                String absolutePath = file.getAbsolutePath();
                if (absolutePath != null) {
                    n80.a.remove(absolutePath);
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
            q4a q4aVar = this.L0;
            if (z) {
                if (q4aVar != null) {
                    bitmap = q4aVar.a.d();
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
                        this.P0.addView(this.M0, zdf.c(-1.0f, -1));
                    }
                    q4a q4aVar2 = this.L0;
                    if (q4aVar2 != null) {
                        this.L0 = null;
                        q4aVar2.b();
                        return;
                    }
                    return;
                }
                return;
            }
            if (q4aVar == null) {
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
            bw3 q = bw3.q(i);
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
        boolean z = hwa.J0;
        if (i == 2) {
            hwa.J0 = true;
            hwa.K0 = false;
        } else if (i == 1) {
            hwa.K0 = true;
            hwa.J0 = false;
        } else {
            hwa.K0 = false;
            hwa.J0 = false;
        }
        MediaController x = x();
        ug7 ug7Var = x.y0;
        if (ug7Var != null && ug7Var.N3()) {
            x.f(x.y0.K1);
        }
        SharedPreferences.Editor edit = ep7.e1().edit();
        edit.putBoolean("shuffleMusic", hwa.J0);
        edit.putBoolean("playOrderReversed", hwa.K0);
        edit.apply();
        boolean z2 = hwa.J0;
        if (z != z2) {
            if (z2) {
                a();
                return;
            }
            ug7 ug7Var2 = this.y0;
            if (ug7Var2 != null) {
                int indexOf = this.V0.indexOf(ug7Var2);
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
                ug7 ug7Var = this.y0;
                cm.g3(new eu(this, ug7Var, ug7Var.b0, (byte) 1), 50L);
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
        b0d b0dVar = this.m0;
        if (b0dVar != null) {
            b0dVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            b0d b0dVar2 = this.I0;
            if (b0dVar2 != null) {
                b0dVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor edit = ep7.e1().edit();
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
        v18.e().k(v18.O4, new Object[0]);
        if (!this.K1) {
            hp.B(f);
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
            b0d b0dVar = this.m0;
            float f2 = 0.0f;
            if (b0dVar != null) {
                if (!hp.w()) {
                    f2 = f * this.G1;
                }
                b0dVar.B0(f2);
                return;
            }
            b0d b0dVar2 = this.I0;
            if (b0dVar2 != null) {
                if (hp.w()) {
                    f = 0.0f;
                }
                b0dVar2.B0(f);
            }
        } catch (Exception e) {
            pj4.g(e, true);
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

    public final boolean m0(ArrayList arrayList, ug7 ug7Var, long j, boolean z, q07 q07Var, long j2) {
        HashMap hashMap;
        ug7 ug7Var2 = this.y0;
        ArrayList arrayList2 = this.V0;
        if (ug7Var2 == ug7Var) {
            int indexOf = arrayList2.indexOf(ug7Var);
            if (indexOf >= 0) {
                this.Y0 = indexOf;
            }
            return Q(ug7Var);
        }
        this.Z0 = !z;
        this.c1 = j;
        this.F0 = !arrayList2.isEmpty();
        m();
        this.G0 = q07Var;
        this.e1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && gl3.B(ug7.B0(((ug7) arrayList.get(0)).k))) {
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
            ug7 ug7Var3 = (ug7) arrayList.get(size);
            if (ug7Var3.N3()) {
                int f1 = ug7Var3.f1();
                if (f1 > 0 || z2) {
                    i = Math.min(i, f1);
                    i2 = Math.max(i2, f1);
                }
                arrayList2.add(ug7Var3);
                hashMap.put(Integer.valueOf(f1), ug7Var3);
            }
            size--;
        }
        s0();
        int indexOf2 = arrayList2.indexOf(ug7Var);
        this.Y0 = indexOf2;
        if (indexOf2 == -1) {
            m();
            this.Y0 = arrayList2.size();
            arrayList2.add(ug7Var);
            hashMap.put(Integer.valueOf(ug7Var.f1()), ug7Var);
        }
        if (ug7Var.N3() && !ug7Var.r1) {
            if (hwa.J0) {
                a();
            }
            if (z) {
                if (this.G0 == null) {
                    final l47 d0 = l47.d0(ug7Var.K1);
                    final long B0 = ug7.B0(ug7Var.k);
                    final long j3 = this.e1;
                    final long j4 = i;
                    final long j5 = i2;
                    d0.getMessagesStorage().a.b(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.r37.run():void");
                        }
                    });
                } else {
                    this.d1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return Q(ug7Var);
    }

    public final void n(d40 d40Var) {
        byte[] bArr;
        TLRPC.TL_document tL_document;
        int i;
        File file = (File) d40Var.b;
        this.k1 = file;
        long j = d40Var.a;
        this.l1 = j;
        byte[] bArr2 = (byte[]) d40Var.c;
        String str = null;
        if (bArr2 == null) {
            bArr = null;
        } else {
            bArr = (byte[]) bArr2.clone();
        }
        E0(file, j, bArr);
        if (this.v1 == 3) {
            this.E1 = d40Var;
            if (this.z1 != null) {
                l40 l40Var = this.z1;
                l40Var.b.q();
                l40Var.i = true;
                this.z1 = null;
            }
            W(false);
            h0(false);
            return;
        }
        l47.d0(this.j1).E1(this.m1, this.n1, null);
        if (this.v1 == 1) {
            TLRPC.TL_document tL_document2 = this.h1;
            String absolutePath = file.getAbsolutePath();
            long j2 = this.m1;
            ug7 ug7Var = this.q1;
            ug7 ug7Var2 = this.r1;
            boolean z = this.w1;
            int i2 = this.x1;
            if (this.y1) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            loa f = loa.f(tL_document2, null, absolutePath, j2, ug7Var, ug7Var2, null, null, null, null, z, i2, 0, i, null, null, false);
            f.T = this.o1;
            f.V = this.p1;
            f.H = this.s1;
            f.K = this.t1;
            f.S = 0L;
            n07 n07Var = this.L1;
            this.L1 = null;
            int i3 = this.j1;
            if (n07Var == null) {
                noa.B(i3).q0(f);
            } else {
                rh5 rh5Var = new rh5(n07Var, f, i3, (byte) 6);
                if (n07Var.a) {
                    rh5Var.run();
                } else {
                    n07Var.d = rh5Var;
                    cm.g3(new nd6(n07Var, (byte) 21), 3000L);
                }
            }
        } else {
            this.L1 = null;
        }
        v18 f2 = v18.f(this.j1);
        int i4 = v18.t2;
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
        nt4 nt4Var;
        float f;
        float f2;
        q4a q4aVar = this.L0;
        if (q4aVar != null && (nt4Var = q4aVar.a.e) != null && nt4Var.Q != z && nt4Var.k != null) {
            nt4Var.Q = z;
            if (z) {
                nt4Var.d();
            }
            AnimatorSet animatorSet = nt4Var.R;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            nt4Var.R = animatorSet2;
            animatorSet2.setDuration(150L);
            nt4Var.R.setInterpolator(i83.f);
            AnimatorSet animatorSet3 = nt4Var.R;
            mt4 mt4Var = nt4Var.k;
            Property property = View.ALPHA;
            float f3 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mt4Var, property, f);
            mt4 mt4Var2 = nt4Var.k;
            Property property2 = View.SCALE_X;
            if (z) {
                f2 = 0.8f;
            } else {
                f2 = 1.0f;
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(mt4Var2, property2, f2);
            mt4 mt4Var3 = nt4Var.k;
            Property property3 = View.SCALE_Y;
            if (z) {
                f3 = 0.8f;
            }
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(mt4Var3, property3, f3));
            nt4Var.R.start();
        }
    }

    public final void o0(TextureView textureView, iy iyVar, FrameLayout frameLayout, boolean z) {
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
                if (iyVar != null && iyVar.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.Q0 = z2;
                this.K0 = textureView;
                if (this.L0 == null) {
                    this.I0.z0(textureView);
                }
                this.P0 = iyVar;
                this.R0 = frameLayout;
                if (this.T0 && iyVar != null) {
                    iyVar.a(this.S0, 0);
                }
            }
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
        cm.f3(new k43(this, i, (byte) 23));
    }

    @Override
    public final void onSensorChanged(android.hardware.SensorEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.onSensorChanged(android.hardware.SensorEvent):void");
    }

    public final void p0() {
        this.P = true;
        AudioManager audioManager = t38.s0;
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
                ug7 ug7Var = (ug7) this.i0.get(i);
                this.j0.put(ug7Var.f1(), ug7Var);
            }
        }
    }

    public final void r0(Bitmap bitmap) {
        if (this.I0 != null) {
            q4a q4aVar = this.L0;
            if (q4aVar == null) {
                if (this.N0 == null) {
                    return;
                }
                q4a q4aVar2 = new q4a();
                zt8 zt8Var = q4aVar2.a;
                this.L0 = q4aVar2;
                try {
                    q4aVar2.b = zt8Var.i(this.N0, bitmap, true);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                if (q4aVar2.b == null) {
                    this.L0 = null;
                    zt8Var.b();
                    return;
                }
            } else {
                q4aVar.a.e();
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
            l40 l40Var = this.z1;
            l40Var.b.q();
            l40Var.i = true;
            this.z1 = null;
        }
        if (!z && (file = this.k1) != null) {
            Set set = n80.a;
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                n80.a.remove(absolutePath);
            }
            this.k1.delete();
        }
        X();
        this.B0 = false;
        this.r = false;
        this.S = false;
    }

    public final void s0() {
        Collections.sort(this.V0, new al6((byte) 4));
    }

    public final void t0(boolean z) {
        boolean z2;
        ug7 ug7Var = this.y0;
        if (ug7Var != null) {
            int i = 0;
            v18.f(ug7Var.K1).k(v18.v2, Boolean.valueOf(this.P));
            b0d b0dVar = this.I0;
            if (b0dVar != null) {
                if (!this.P) {
                    i = 3;
                }
                b0dVar.w0(i);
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
            b0d b0dVar2 = this.m0;
            if (b0dVar2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            ug7 ug7Var2 = this.y0;
            float f = ug7Var2.b0;
            int i2 = ug7Var2.j0;
            if (!z && b0dVar2 != null && b0dVar2.c0() && i2 * f <= 1.0f) {
                ug7Var2.b0 = 0.0f;
            } else {
                ug7Var2.b0 = f;
            }
            l(false, true, false, false);
            Q(ug7Var2);
            if (z) {
                if (z2) {
                    cm.g3(new ps6(this, ug7Var2, (byte) 15), 100L);
                } else {
                    P(ug7Var2, true);
                }
            }
        }
    }

    public final Bitmap u() {
        iy iyVar;
        if (this.K0 != null && (iyVar = this.P0) != null && iyVar.getParent() != null && this.K0.isAvailable()) {
            try {
                return this.K0.getBitmap();
            } catch (Throwable th) {
                pj4.g(th, true);
            }
        }
        return null;
    }

    public final void u0(ug7 ug7Var) {
        synchronized (this.D0) {
            Timer timer = this.C0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.C0 = null;
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
            ug7Var.T0();
            Timer timer2 = new Timer();
            this.C0 = timer2;
            timer2.schedule(new e23(this, ug7Var, (byte) 2), 0L, 17L);
        }
    }

    public final defpackage.dl2 v() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.v():dl2");
    }

    public final void v0(zw1 zw1Var) {
        if (zw1Var != null) {
            if ((this.f != null || this.n != null) && this.e != null) {
                if (!hwa.k(false)) {
                    ug7 ug7Var = this.y0;
                    if (ug7Var != null) {
                        if (!ug7.W4(ug7Var.k) && !this.y0.l4()) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.s = zw1Var;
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
                    Utilities.e.b(new sz6(this, (byte) 3));
                    this.T = true;
                }
            }
        }
    }

    public final void w0(int i, long j, ug7 ug7Var, ug7 ug7Var2, TL_stories.StoryItem storyItem, int i2, boolean z, yla ylaVar, long j2, ij7 ij7Var) {
        boolean z2;
        long e2;
        long j3;
        ug7 ug7Var3 = this.y0;
        if (ug7Var3 != null && H(ug7Var3) && !G()) {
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
            cm.f3(new vw2(i, i2, (byte) 5));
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
        this.p1 = ij7Var;
        if (ug7Var2 == null) {
            e2 = 0;
        } else {
            e2 = ug7.e2(i, ug7Var2.k, false, false);
        }
        this.n1 = e2;
        this.q1 = ug7Var;
        this.r1 = ug7Var2;
        this.s1 = storyItem;
        this.t1 = ylaVar;
        this.k1 = null;
        this.l1 = 0L;
        this.v1 = (byte) 0;
        this.A1 = new tz6(this, i, j, i2, (byte) 0);
        tz6 tz6Var = this.A1;
        if (z2) {
            j3 = 500;
        } else {
            j3 = 50;
        }
        cm.g3(tz6Var, j3);
    }

    public final void x0() {
        if (!this.f0.isEmpty()) {
            u07 u07Var = (u07) this.f0.get(0);
            byc bycVar = u07Var.b;
            synchronized (this.b) {
                if (bycVar != null) {
                    bycVar.W = false;
                }
            }
            new Thread(new nd6(u07Var, (byte) 22)).start();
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
                    pj4.g(e, true);
                }
            }
        }
    }

    public final long z(ug7 ug7Var) {
        ug7 ug7Var2 = this.y0;
        if ((this.m0 != null || this.I0 != null) && ug7Var != null && ug7Var2 != null && K(ug7Var)) {
            try {
                b0d b0dVar = this.m0;
                if (b0dVar != null) {
                    return b0dVar.S();
                }
                b0d b0dVar2 = this.I0;
                if (b0dVar2 != null) {
                    return b0dVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void z0(zw1 zw1Var, boolean z, boolean z2) {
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
            if ((this.f != null || this.n != null) && this.e != null && this.s == zw1Var) {
                this.s = null;
                this.T = false;
                this.w = false;
                this.M = false;
                this.r = false;
                this.P = false;
                Utilities.e.b(new sz6(this, (byte) 2));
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
