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
import android.media.AudioRecord;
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
import java.nio.ByteBuffer;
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
public class MediaController implements AudioManager.OnAudioFocusChangeListener, as7, SensorEventListener {
    public static final ConcurrentHashMap W1 = new ConcurrentHashMap();
    public static volatile MediaController X1;
    public static long Y1;
    public static boolean Z1;
    public boolean B0;
    public boolean C0;
    public byte C1;
    public ms6 D0;
    public boolean D1;
    public byte E;
    public e10 E0;
    public int E1;
    public int F;
    public mlc F0;
    public boolean F1;
    public int G;
    public boolean G0;
    public r30 G1;
    public long H;
    public TextureView H0;
    public fr6 H1;
    public ut9 I0;
    public boolean I1;
    public boolean J;
    public ImageView J0;
    public boolean J1;
    public boolean K;
    public LaunchActivity K0;
    public boolean K1;
    public ViewGroup L0;
    public j30 L1;
    public boolean M;
    public ux M0;
    public dr6 M1;
    public boolean N;
    public boolean N0;
    public final uq3 N1;
    public boolean O;
    public FrameLayout O0;
    public final uq3 O1;
    public boolean P;
    public float P0;
    public boolean Q;
    public boolean Q0;
    public float Q1;
    public float R;
    public ug7 R0;
    public ValueAnimator R1;
    public ew T1;
    public boolean U1;
    public byte V;
    public int V0;
    public os6 V1;
    public boolean W;
    public boolean W0;
    public boolean X;
    public boolean Y0;
    public boolean Z;
    public long Z0;
    public int a1;
    public qs6 b0;
    public long b1;
    public SensorManager c;
    public PowerManager.WakeLock d;
    public Sensor e;
    public boolean e0;
    public boolean e1;
    public Sensor f;
    public ArrayList f0;
    public AudioRecord f1;
    public SparseArray g0;
    public TLRPC.TL_document g1;
    public Sensor h;
    public int i1;
    public File j1;
    public File k1;
    public long l1;
    public boolean m0;
    public int m1;
    public Sensor n;
    public int n0;
    public long n1;
    public String o0;
    public long o1;
    public long p0;
    public long p1;
    public eb7 q1;
    public boolean r;
    public t87 r1;
    public bw1 s;
    public t87 s1;
    public TL_stories.StoryItem t1;
    public float u0;
    public naa u1;
    public t87 v0;
    public boolean w;
    public t87 w0;
    public long w1;
    public long x;
    public js6 x0;
    public int y;
    public boolean y0;
    public final ByteBuffer z1;
    public final x00 a = new x00(this, (byte) 1);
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
    public mlc j0 = null;
    public mlc k0 = null;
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
    public final wr6 d1 = new wr6(this);
    public int h1 = -1;
    public short[] v1 = new short[1024];
    public final Object x1 = new Object();
    public final ArrayList y1 = new ArrayList();
    public int A1 = 1280;
    public char B1 = 48000;
    public final fw3 P1 = new fw3(this, (byte) 26);
    public final ze0 S1 = new ze0(this, (byte) 8);

    public MediaController() {
        uq3 uq3Var = new uq3("recordQueue");
        this.N1 = uq3Var;
        uq3Var.setPriority(10);
        uq3 uq3Var2 = new uq3("fileEncodingQueue");
        this.O1 = uq3Var2;
        uq3Var2.setPriority(10);
        uq3Var.c(new br6(this, (byte) 0));
        Utilities.e.c(new br6(this, (byte) 1));
        this.z1 = ByteBuffer.allocateDirect(1920);
        ol.d3(new br6(this, (byte) 2));
    }

    public static int B(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            ve4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            ve4.g(th, true);
        }
        return i;
    }

    public static boolean E(Uri uri) {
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
                                ve4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                ve4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    ve4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static boolean K(Uri uri) {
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
                                    ve4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                ve4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    ve4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void L0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = op8.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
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
            xt3.e(dn9.k(length, "XMP segment too large: "));
        }
    }

    public static void Q() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            ol.d3(new rk6((byte) 2));
        } else {
            ix4.a().b(0);
        }
    }

    public static int S(int r5, int r6, int r7, int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.S(int, int, int, int, int):int");
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static void e0(String str, String str2, Context context, qic qicVar) {
        pd pdVar;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && context != null) {
            File file = new File(str);
            File file2 = new File(str2);
            if (file.exists() && file2.exists()) {
                if (!ol.H1(Uri.fromFile(file), 0) && !ol.H1(Uri.fromFile(file2), 0)) {
                    boolean[] zArr = {false};
                    boolean[] zArr2 = new boolean[1];
                    try {
                        pd pdVar2 = new pd(2, null, context);
                        pdVar2.m(pf6.M0(2131748522, null));
                        pdVar2.setCanceledOnTouchOutside(false);
                        pdVar2.setCancelable(true);
                        pdVar2.setOnCancelListener(new bp1(zArr, (byte) 3));
                        ol.e3(new hr6(zArr2, pdVar2, (byte) 1), 250L);
                        pdVar = pdVar2;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        pdVar = null;
                    }
                    new Thread(new cd7(file, file2, zArr, qicVar, pdVar, zArr2)).start();
                    return;
                }
                return;
            }
            f0(str, context, 0, null, null, qicVar);
        }
    }

    public static void f0(java.lang.String r12, android.content.Context r13, int r14, java.lang.String r15, java.lang.String r16, defpackage.qic r17) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.f0(java.lang.String, android.content.Context, int, java.lang.String, java.lang.String, qic):void");
    }

    public static Uri g0(int i, File file, String str) {
        Uri contentUri;
        try {
            ContentValues contentValues = new ContentValues();
            String E = qe4.E(file);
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
                    str = ol.q0(0, E);
                }
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", mimeTypeFromExtension);
            } else if (i == 1) {
                if (str == null) {
                    str = ol.q0(1, E);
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
                ol.D(fileInputStream, a.b.getContentResolver().openOutputStream(insert));
                fileInputStream.close();
            }
            return insert;
        } catch (Exception e) {
            ve4.g(e, true);
            return null;
        }
    }

    public static native byte[] getWaveform(String str);

    public static void h0(Context context, k5 k5Var, ArrayList arrayList, ij7 ij7Var) {
        w73 w73Var;
        if (arrayList.isEmpty()) {
            return;
        }
        ?? obj = new Object();
        obj.d = new HashMap();
        obj.a = k5Var;
        obj.c = arrayList;
        obj.s = ij7Var;
        obj.w = ((t87) arrayList.get(0)).I3();
        int i = k5Var.a;
        es7.f(i).a(obj, es7.Y1);
        es7.f(i).a(obj, es7.X1);
        es7.f(i).a(obj, es7.Z1);
        if (PhotoViewer.r0().V0()) {
            w73Var = new w73();
        } else {
            w73Var = null;
        }
        pd pdVar = new pd(2, w73Var, context);
        obj.b = pdVar;
        pdVar.m(pf6.M0(2131748522, null));
        pdVar.setCancelable(true);
        pdVar.I = true;
        pdVar.setOnCancelListener(new at0(obj, (byte) 13));
        ol.e3(new gs6(obj, (byte) 1), 250L);
        new Thread(new gs6(obj, (byte) 2)).start();
    }

    public static native int isOpusFile(String str);

    public static native boolean joinOpusFiles(String str, String str2, String str3);

    public static void k0(boolean r4) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.k0(boolean):void");
    }

    public static java.lang.String p(long r15, android.net.Uri r17, java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.p(long, android.net.Uri, java.lang.String):java.lang.String");
    }

    public static File q(String str) {
        int lastIndexOf;
        File file;
        try {
            File g1 = ol.g1();
            g1.mkdirs();
            if (ol.H1(Uri.fromFile(g1), 0)) {
                return null;
            }
            int i = 0;
            do {
                File g12 = ol.g1();
                if (i == 0) {
                    file = new File(g12, str);
                } else {
                    if (str.lastIndexOf(".") > 0) {
                        file = new File(g12, str.substring(0, lastIndexOf) + " (" + i + ")" + str.substring(lastIndexOf));
                    } else {
                        file = new File(g12, str + " (" + i + ")");
                    }
                }
                i++;
            } while (file.exists());
            return file;
        } catch (Exception e) {
            ve4.g(e, true);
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

    private native int startRecord(String str, int i);

    private native void stopRecord();

    public static boolean u() {
        AudioDeviceInfo[] devices;
        try {
            for (AudioDeviceInfo audioDeviceInfo : fu7.p0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            ve4.g(e, true);
            return false;
        }
    }

    public static boolean u0(int i) {
        fn0 fn0Var = lod.b;
        fn0Var.a();
        if (fn0Var.d) {
            fn0Var.a();
            return fn0Var.e;
        } else if (!zg7.s1(i).l4.s0.f) {
            return true;
        } else {
            return false;
        }
    }

    public native int writeFrame(ByteBuffer byteBuffer, int i);

    public static java.lang.String x(android.net.Uri r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.x(android.net.Uri):java.lang.String");
    }

    public static MediaController y() {
        MediaController mediaController;
        MediaController mediaController2 = X1;
        if (mediaController2 == null) {
            synchronized (MediaController.class) {
                mediaController = X1;
                if (mediaController == null) {
                    mediaController = new MediaController();
                    X1 = mediaController;
                }
            }
            return mediaController;
        }
        return mediaController2;
    }

    public final long A(t87 t87Var) {
        t87 t87Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && t87Var != null && t87Var2 != null && J(t87Var)) {
            try {
                mlc mlcVar = this.j0;
                if (mlcVar != null) {
                    return mlcVar.S();
                }
                mlc mlcVar2 = this.F0;
                if (mlcVar2 != null) {
                    return mlcVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void A0(int i, long j, t87 t87Var, t87 t87Var2, TL_stories.StoryItem storyItem, int i2, boolean z, naa naaVar, long j2, eb7 eb7Var) {
        boolean z2;
        long j3;
        long b2;
        long j4;
        t87 t87Var3 = this.v0;
        if (t87Var3 != null && G(t87Var3) && !F()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.y0 = z;
        a0(true);
        try {
            this.L0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (this.I1 && !Z()) {
            ol.d3(new vu2(i, i2, (byte) 5));
        } else if (u0(i)) {
            this.I1 = true;
            this.J1 = false;
            this.K1 = false;
            this.i1 = i;
            this.h1 = i2;
            this.n1 = j;
            this.p1 = j2;
            this.q1 = eb7Var;
            if (t87Var2 == null) {
                b2 = 0;
            } else {
                b2 = t87.b2(i, t87Var2.k, false, false);
            }
            this.o1 = b2;
            this.r1 = t87Var;
            this.s1 = t87Var2;
            this.t1 = storyItem;
            this.u1 = naaVar;
            this.j1 = null;
            this.k1 = null;
            this.l1 = 0L;
            this.m1 = 0;
            this.w1 = 0L;
            this.C1 = (byte) 0;
            fr6 fr6Var = new fr6(this, i, j, i2, (byte) 0);
            this.H1 = fr6Var;
            if (z2) {
                j4 = 500;
            } else {
                j4 = 50;
            }
            ol.e3(fr6Var, j4);
        } else {
            if (d21.a) {
                ve4.b("AudioRecorder legacy selected: account=" + i + ", dialog=" + j + ", guid=" + i2);
            }
            dr6 dr6Var = new dr6(this, i, i2, j, j2, eb7Var, t87Var2, t87Var, storyItem, naaVar);
            this.M1 = dr6Var;
            if (z2) {
                j3 = 500;
            } else {
                j3 = 50;
            }
            this.N1.d(dr6Var, j3);
        }
    }

    public final void B0() {
        if (!this.c0.isEmpty()) {
            qs6 qs6Var = (qs6) this.c0.get(0);
            pkc pkcVar = qs6Var.b;
            synchronized (this.b) {
                if (pkcVar != null) {
                    pkcVar.V = false;
                }
            }
            new Thread(new qc6(qs6Var, (byte) 18)).start();
        }
    }

    public final boolean C() {
        ArrayList arrayList;
        t87 t87Var = this.v0;
        if (t87Var == null || ((!t87.Q4(t87Var.k) && !this.v0.g4()) || (arrayList = this.f0) == null || arrayList.size() <= 1 || !this.f0.contains(this.v0) || this.f0.indexOf(this.v0) >= this.f0.size() - 1)) {
            return true;
        }
        return false;
    }

    public final void C0() {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        }
    }

    public final void D() {
        ImageView imageView = this.J0;
        if (imageView != null) {
            ol.C2(imageView);
            this.J0.setImageDrawable(null);
            this.J0 = null;
        }
    }

    public final void D0(bw1 bw1Var, boolean z, boolean z2) {
        int i;
        if (this.P) {
            this.P = false;
            return;
        }
        if (z2) {
            if (this.g1 != null && !I()) {
                G0(false);
            } else {
                if (z) {
                    i = 2;
                } else {
                    i = 0;
                }
                E0(i, 0, false, false);
            }
        }
        if (this.Q && !this.P) {
            if ((this.f != null || this.n != null) && this.e != null && this.s == bw1Var) {
                this.s = null;
                this.Q = false;
                this.w = false;
                this.J = false;
                this.r = false;
                this.M = false;
                Utilities.e.c(new br6(this, (byte) 3));
                PowerManager.WakeLock wakeLock = this.d;
                if (wakeLock != null && wakeLock.isHeld()) {
                    this.d.release();
                }
            }
        }
    }

    public final void E0(final int i, final int i2, final boolean z, final boolean z2) {
        r30 r30Var;
        if (this.I1) {
            j30 j30Var = this.L1;
            if (j30Var != null) {
                this.L1 = null;
                if (i == 0) {
                    t(false);
                    return;
                }
                this.C1 = i;
                this.D1 = z;
                this.E1 = i2;
                this.F1 = z2;
                o(j30Var);
                return;
            } else if (this.J1) {
                if (this.C1 == 3) {
                    this.C1 = i;
                    this.D1 = z;
                    this.E1 = i2;
                    this.F1 = z2;
                    if (i == 0) {
                        r30 r30Var2 = this.G1;
                        if (r30Var2 != null) {
                            r30Var2.g = false;
                            r30Var2.b.b();
                        }
                        t(false);
                        return;
                    }
                    return;
                }
                return;
            } else if (i == 2 && (r30Var = this.G1) != null && r30Var.b()) {
                this.y0 = false;
                this.r = false;
                this.P = false;
                return;
            } else {
                fr6 fr6Var = this.H1;
                if (fr6Var != null) {
                    ol.r(fr6Var);
                    this.H1 = null;
                }
                this.J1 = true;
                this.C1 = i;
                this.D1 = z;
                this.E1 = i2;
                this.F1 = z2;
                r30 r30Var3 = this.G1;
                if (r30Var3 == null) {
                    t(false);
                } else {
                    e40 e40Var = r30Var3.b;
                    if (i == 0) {
                        r30Var3.g = false;
                        e40Var.b();
                        t(false);
                    } else {
                        r30Var3.g = true;
                        e40Var.getClass();
                        e40.q();
                        int i3 = e40Var.e().a;
                        if (r30Var3.g && (i3 == 3 || i3 == 5)) {
                            r30Var3.g = false;
                            e40Var.h();
                        }
                    }
                }
                try {
                    this.L0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                final int i4 = this.i1;
                final int i5 = this.h1;
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i6;
                        ConcurrentHashMap concurrentHashMap = MediaController.W1;
                        es7 f = es7.f(i4);
                        Integer valueOf = Integer.valueOf(i5);
                        if (i == 2) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        f.k(es7.n2, valueOf, Integer.valueOf(i6));
                    }
                });
                return;
            }
        }
        dr6 dr6Var = this.M1;
        uq3 uq3Var = this.N1;
        if (dr6Var != null) {
            uq3Var.a(dr6Var);
            this.M1 = null;
        }
        uq3Var.c(new Runnable() {
            @Override
            public final void run() {
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                MediaController mediaController = MediaController.this;
                byte b = mediaController.C1;
                byte b2 = i;
                boolean z3 = z;
                int i6 = i2;
                boolean z4 = z2;
                if (b == 3) {
                    mediaController.C1 = (byte) 0;
                    mediaController.F0(b2, i6, z3, z4);
                    return;
                }
                AudioRecord audioRecord = mediaController.f1;
                if (audioRecord == null) {
                    mediaController.g1 = null;
                    mediaController.y0 = false;
                    mediaController.r = false;
                    mediaController.P = false;
                    return;
                }
                try {
                    mediaController.C1 = b2;
                    mediaController.D1 = z3;
                    mediaController.E1 = i6;
                    mediaController.F1 = z4;
                    audioRecord.stop();
                    MediaController.k0(false);
                } catch (Exception e) {
                    ve4.g(e, true);
                    if (mediaController.k1 != null) {
                        if (d21.a) {
                            ve4.d("delete voice file");
                        }
                        mediaController.k1.delete();
                    }
                }
                if (b2 == 0) {
                    mediaController.F0(0, 0, false, false);
                }
                try {
                    mediaController.L0.performHapticFeedback(3, 2);
                } catch (Exception unused2) {
                }
                ol.d3(new ix1(mediaController, b2, (byte) 4));
            }
        });
    }

    public final boolean F() {
        if (!this.h0 && !this.B0) {
            return false;
        }
        return true;
    }

    public final void F0(final int i, final int i2, final boolean z, final boolean z2) {
        final MediaController mediaController;
        final File file;
        if (i != 0 && (file = this.k1) != null) {
            final TLRPC.TL_document tL_document = this.g1;
            final File file2 = this.j1;
            if (d21.a) {
                ve4.b("stop recording internal filename " + this.k1.getPath());
            }
            mediaController = this;
            mediaController.O1.c(new Runnable() {
                @Override
                public final void run() {
                    ConcurrentHashMap concurrentHashMap = MediaController.W1;
                    MediaController.this.N(file2, file, tL_document, i, z, i2, z2);
                }
            });
        } else {
            mediaController = this;
            q70.b(mediaController.k1);
            File file3 = mediaController.k1;
            if (file3 != null) {
                file3.delete();
            }
            mediaController.a0(false);
        }
        try {
            AudioRecord audioRecord = mediaController.f1;
            if (audioRecord != null) {
                audioRecord.release();
                mediaController.f1 = null;
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        mediaController.g1 = null;
        mediaController.j1 = null;
        mediaController.k1 = null;
        mediaController.y0 = false;
        mediaController.r = false;
        mediaController.P = false;
    }

    public final boolean G(t87 t87Var) {
        t87 t87Var2;
        boolean z;
        if (t87Var == null || !t87Var.j2) {
            if ((this.j0 != null || this.F0 != null) && t87Var != null && (t87Var2 = this.v0) != null) {
                long j = t87Var2.T;
                if (j != 0 && j == t87Var.T) {
                    z = this.B0;
                } else if (J(t87Var)) {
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

    public final void G0(boolean z) {
        boolean z2 = false;
        if (this.I1) {
            this.K1 = z;
            r30 r30Var = this.G1;
            if (r30Var != null) {
                if (r30Var.b()) {
                    a0(true);
                    k0(true);
                }
                r30 r30Var2 = this.G1;
                e40 e40Var = r30Var2.b;
                e40Var.getClass();
                e40.q();
                int i = e40Var.e().a;
                if (i == 6) {
                    r30Var2.i = !r30Var2.i;
                    return;
                }
                r30Var2.i = false;
                if (i == 3) {
                    r30Var2.b.n();
                    return;
                } else if (i == 5) {
                    e40 e40Var2 = r30Var2.b;
                    e40Var2.getClass();
                    e40.q();
                    if (e40Var2.G == 5) {
                        e40Var2.h.b("resume requested: trim=" + e40Var2.r + ".." + e40Var2.s + ", sourceDurationMs=" + e40Var2.j());
                        e40Var2.p();
                        e40Var2.s(6);
                        c40 c40Var = e40Var2.z;
                        if (c40Var == null) {
                            e40Var2.g(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j = e40Var2.r;
                        long j2 = e40Var2.s;
                        if (j2 >= e40.r(e40Var2.p)) {
                            z2 = true;
                        }
                        e40Var2.k(1);
                        long j3 = ((j2 - j) * 48000) / 1000;
                        e40Var2.p = j3;
                        e40Var2.r = 0L;
                        e40Var2.s = e40.r(j3);
                        e40Var2.d();
                        e40Var2.h.b("resume prefix selected: source=" + c40Var.b.getName() + ", trim=" + j + ".." + j2);
                        File file = c40Var.b;
                        if (z2) {
                            j2 = -1;
                        }
                        e40Var2.u(j, j2, file);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        this.N1.c(new cr6(this, z, (byte) 0));
    }

    public final boolean H() {
        if (this.M1 == null && this.H1 == null && this.g1 == null) {
            return false;
        }
        return true;
    }

    public final boolean H0(int i, ArrayList arrayList) {
        boolean z;
        int size;
        t87 t87Var;
        int i2;
        t87 t87Var2;
        int i3 = this.V0;
        int i4 = 0;
        if (ConnectionsManager.getInstance(ygc.t0).getConnectionState() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.V0 += i;
        if (z) {
            while (this.V0 < arrayList.size() && (i2 = this.V0) >= 0 && ((t87Var2 = (t87) arrayList.get(i2)) == null || !t87Var2.z0)) {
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
                    t87Var = (t87) arrayList.get(i6);
                    if (t87Var == null && t87Var.z0) {
                        break;
                    }
                    this.V0 += i;
                } else {
                    if (i6 < i3) {
                        break;
                    }
                    t87Var = (t87) arrayList.get(i6);
                    if (t87Var == null) {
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

    public final boolean I() {
        if (this.I1) {
            r30 r30Var = this.G1;
            if (r30Var != null && r30Var.b()) {
                return true;
            }
            return false;
        }
        return this.e1;
    }

    public final void I0() {
        t87 t87Var = this.v0;
        if (t87Var != null && F() && this.i0 && (t87.Q4(t87Var.k) || t87Var.I3())) {
            U(t87Var);
        }
        this.i0 = false;
    }

    public final boolean J(t87 t87Var) {
        boolean z;
        boolean z2;
        t87 t87Var2 = this.v0;
        if (t87Var2 != null && t87.B0(t87Var2.k) == t87.B0(t87Var.k) && this.v0.e1() == t87Var.e1()) {
            if (this.v0.T == 0) {
                z = true;
            } else {
                z = false;
            }
            if (t87Var.T == 0) {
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

    public final void J0(File file, long j, byte[] bArr) {
        TLRPC.TL_document tL_document = this.g1;
        if (tL_document == null) {
            return;
        }
        tL_document.date = ConnectionsManager.getInstance(this.i1).getCurrentTime();
        this.g1.size = (int) file.length();
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
        tL_documentAttributeAudio.voice = true;
        tL_documentAttributeAudio.waveform = bArr;
        if (bArr != null) {
            tL_documentAttributeAudio.flags |= 4;
        }
        tL_documentAttributeAudio.duration = j / 1000.0d;
        this.g1.attributes.clear();
        this.g1.attributes.add(tL_documentAttributeAudio);
    }

    public final void K0(t87 t87Var, int[] iArr, boolean z, boolean z2, int i) {
        t87 t87Var2;
        if (this.F0 != null) {
            if (i != 4 && i != 1) {
                try {
                    this.K0.getWindow().addFlags(128);
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            } else {
                try {
                    this.K0.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
            }
            wr6 wr6Var = this.d1;
            if (i == 3) {
                this.G0 = true;
                t87 t87Var3 = this.v0;
                if (t87Var3 != null && (t87.K4(t87Var3.k) || this.v0.g4())) {
                    ol.r(wr6Var);
                    qe4.H(t87Var.K1).b0(this.v0.F0(), true, false);
                }
                this.Q0 = true;
            } else if (i == 2) {
                if (z2 && (t87Var2 = this.v0) != null) {
                    if (t87.K4(t87Var2.k) || this.v0.g4()) {
                        if (this.G0) {
                            wr6Var.run();
                        } else {
                            ol.e3(wr6Var, 1000L);
                        }
                    }
                }
            } else if (this.F0.c0() && i == 4) {
                t87 t87Var4 = this.v0;
                if (t87Var4 != null && t87.K4(t87Var4.k) && !z && (iArr == null || iArr[0] < 4)) {
                    this.F0.o0(0L);
                    if (iArr != null) {
                        iArr[0] = iArr[0] + 1;
                    }
                } else if (!c0()) {
                    m(true, C(), true, false);
                }
            }
        }
    }

    public final File L(File file, File file2, TLRPC.TL_document tL_document) {
        if (file != null && file2 != null) {
            File A = qe4.A(1);
            File file3 = new File(A, System.currentTimeMillis() + "_" + qe4.s(null, tL_document));
            if (joinOpusFiles(file.getAbsolutePath(), file2.getAbsolutePath(), file3.getAbsolutePath())) {
                file2.delete();
                if (file2 == this.k1) {
                    this.k1 = file3;
                }
                file2 = file3;
            }
            file.delete();
            if (file == this.j1) {
                this.j1 = null;
            }
        }
        return file2;
    }

    public final void M(final int i, final int i2, long j, long j2, eb7 eb7Var, t87 t87Var, t87 t87Var2, TL_stories.StoryItem storyItem, naa naaVar) {
        String absolutePath;
        if (this.f1 != null) {
            ol.d3(new Runnable(this) {
                public final MediaController b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    int i3 = i2;
                    int i4 = i;
                    MediaController mediaController = this.b;
                    switch (b) {
                        case 0:
                            ConcurrentHashMap concurrentHashMap = MediaController.W1;
                            mediaController.M1 = null;
                            es7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            es7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            es7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            es7.f(i4).k(156, Integer.valueOf(i3), Boolean.TRUE);
                            return;
                    }
                }
            });
            return;
        }
        k0(true);
        this.C1 = (byte) 0;
        TLRPC.TL_document tL_document = new TLRPC.TL_document();
        this.g1 = tL_document;
        this.h1 = i2;
        tL_document.file_reference = new byte[0];
        tL_document.dc_id = Integer.MIN_VALUE;
        tL_document.id = mka.p();
        this.g1.user_id = ygc.h(i).e();
        TLRPC.TL_document tL_document2 = this.g1;
        tL_document2.mime_type = "audio/ogg";
        tL_document2.file_reference = new byte[0];
        mka.x();
        File A = qe4.A(1);
        this.k1 = new File(A, System.currentTimeMillis() + "_" + qe4.s(null, this.g1));
        qe4.A(4).mkdirs();
        if (d21.a) {
            ve4.b("start recording internal " + this.k1.getPath() + " " + this.k1.exists());
        }
        File file = this.k1;
        Set set = q70.a;
        if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
            q70.a.add(absolutePath);
        }
        try {
            if (startRecord(this.k1.getPath(), this.B1) == 0) {
                ol.d3(new Runnable(this) {
                    public final MediaController b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        int i3 = i2;
                        int i4 = i;
                        MediaController mediaController = this.b;
                        switch (b) {
                            case 0:
                                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                                mediaController.M1 = null;
                                es7.f(i4).k(157, Integer.valueOf(i3));
                                return;
                            case 1:
                                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                                mediaController.M1 = null;
                                es7.f(i4).k(157, Integer.valueOf(i3));
                                return;
                            case 2:
                                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                                mediaController.M1 = null;
                                es7.f(i4).k(157, Integer.valueOf(i3));
                                return;
                            default:
                                ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                                mediaController.M1 = null;
                                es7.f(i4).k(156, Integer.valueOf(i3), Boolean.TRUE);
                                return;
                        }
                    }
                });
                if (d21.a) {
                    ve4.b("cant init encoder");
                    return;
                }
                return;
            }
            this.e1 = false;
            this.f1 = new AudioRecord(0, this.B1, 16, 2, this.A1);
            System.currentTimeMillis();
            long j3 = 0;
            this.l1 = 0L;
            this.m1 = 0;
            this.w1 = 0L;
            this.n1 = j;
            this.p1 = j2;
            this.q1 = eb7Var;
            if (t87Var != null) {
                j3 = t87.b2(this.i1, t87Var.k, false, false);
            }
            this.o1 = j3;
            this.i1 = i;
            this.r1 = t87Var2;
            this.s1 = t87Var;
            this.t1 = storyItem;
            this.u1 = naaVar;
            this.z1.rewind();
            this.f1.startRecording();
            this.N1.c(this.P1);
            ol.d3(new Runnable(this) {
                public final MediaController b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    int i3 = i2;
                    int i4 = i;
                    MediaController mediaController = this.b;
                    switch (b) {
                        case 0:
                            ConcurrentHashMap concurrentHashMap = MediaController.W1;
                            mediaController.M1 = null;
                            es7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            es7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            es7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            es7.f(i4).k(156, Integer.valueOf(i3), Boolean.TRUE);
                            return;
                    }
                }
            });
        } catch (Exception e) {
            ve4.g(e, true);
            this.g1 = null;
            stopRecord();
            q70.b(this.k1);
            this.k1.delete();
            this.k1 = null;
            File file2 = this.j1;
            if (file2 != null) {
                file2.delete();
                this.j1 = null;
            }
            try {
                this.f1.release();
                this.f1 = null;
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
            k0(false);
            ol.d3(new Runnable(this) {
                public final MediaController b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    int i3 = i2;
                    int i4 = i;
                    MediaController mediaController = this.b;
                    switch (b) {
                        case 0:
                            ConcurrentHashMap concurrentHashMap = MediaController.W1;
                            mediaController.M1 = null;
                            es7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            es7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            es7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            es7.f(i4).k(156, Integer.valueOf(i3), Boolean.TRUE);
                            return;
                    }
                }
            });
        }
    }

    public final void N(File file, File file2, final TLRPC.TL_document tL_document, final int i, final boolean z, final int i2, final boolean z2) {
        stopRecord();
        final File L = L(file, file2, tL_document);
        if (L == null) {
            if (d21.a) {
                ve4.b("stop recording recordingAudioFileToSend == null in queue");
                return;
            }
            return;
        }
        if (d21.a) {
            ve4.b("stop recording internal in queue " + L.exists() + " " + L.length());
        }
        ol.d3(new Runnable() {
            @Override
            public final void run() {
                boolean z3;
                char c;
                byte b;
                String str;
                int i3;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                MediaController mediaController = MediaController.this;
                mediaController.getClass();
                boolean z4 = d21.a;
                File file3 = L;
                if (z4) {
                    ve4.b("stop recording internal ".concat(file3.exists() + " " + file3.length() + "  recordTimeCount " + mediaController.l1 + " writedFrames" + mediaController.m1));
                }
                if (!file3.exists()) {
                    ve4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController.l1 + " writedFrames" + mediaController.m1), true);
                }
                hw6.d0(mediaController.i1).E1(mediaController.n1, mediaController.o1, null);
                int currentTime = ConnectionsManager.getInstance(mediaController.i1).getCurrentTime();
                TLRPC.TL_document tL_document2 = tL_document;
                tL_document2.date = currentTime;
                tL_document2.size = (int) file3.length();
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                tL_documentAttributeAudio.voice = true;
                byte[] waveform = MediaController.getWaveform(file3.getAbsolutePath());
                tL_documentAttributeAudio.waveform = waveform;
                if (waveform != null) {
                    tL_documentAttributeAudio.flags |= 4;
                }
                long j = mediaController.l1;
                tL_documentAttributeAudio.duration = j / 1000.0d;
                tL_document2.attributes.clear();
                tL_document2.attributes.add(tL_documentAttributeAudio);
                if (j > 700) {
                    byte b2 = i;
                    if (b2 == 1) {
                        String absolutePath = file3.getAbsolutePath();
                        long j2 = mediaController.n1;
                        t87 t87Var = mediaController.r1;
                        t87 t87Var2 = mediaController.s1;
                        if (z2) {
                            i3 = Integer.MAX_VALUE;
                        } else {
                            i3 = 0;
                        }
                        c = 1;
                        b = 2;
                        z3 = false;
                        bda f = bda.f(tL_document2, null, absolutePath, j2, t87Var, t87Var2, null, null, null, null, z, i2, 0, i3, null, null, false);
                        f.R = mediaController.p1;
                        f.T = mediaController.q1;
                        f.H = mediaController.t1;
                        f.K = mediaController.u1;
                        f.Q = 0L;
                        dda.B(mediaController.i1).q0(f);
                    } else {
                        c = 1;
                        b = 2;
                        z3 = false;
                    }
                    es7 f2 = es7.f(mediaController.i1);
                    Integer valueOf = Integer.valueOf(mediaController.h1);
                    if (b2 == b) {
                        str = file3.getAbsolutePath();
                    } else {
                        tL_document2 = null;
                        str = null;
                    }
                    Object[] objArr = new Object[3];
                    objArr[z3 ? 1 : 0] = valueOf;
                    objArr[c] = tL_document2;
                    objArr[b] = str;
                    f2.k(es7.r2, objArr);
                } else {
                    z3 = false;
                    es7.f(mediaController.i1).k(es7.s2, Integer.valueOf(mediaController.h1), Boolean.FALSE, Integer.valueOf((int) j));
                    q70.b(file3);
                    file3.delete();
                }
                mediaController.a0(z3);
            }
        });
    }

    public final void O(boolean z) {
        stopRecord();
        TLRPC.TL_document tL_document = this.g1;
        File L = L(this.j1, this.k1, tL_document);
        if (tL_document != null && L != null) {
            ol.d3(new sg(this, L, z, tL_document, (byte) 24));
        }
    }

    public final void P() {
        this.j1 = this.k1;
        File A = qe4.A(1);
        ur6 ur6Var = new ur6(A, System.currentTimeMillis() + "_" + qe4.s(null, this.g1), (byte) 1);
        this.k1 = ur6Var;
        if (startRecord(ur6Var.getPath(), this.B1) == 0) {
            ol.d3(new br6(this, (byte) 6));
            if (d21.a) {
                ve4.b("cant resume audio encoder");
                return;
            }
            return;
        }
        ol.d3(new br6(this, (byte) 7));
    }

    public final void R() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.R():void");
    }

    public final boolean T(t87 t87Var, boolean z) {
        if ((this.j0 != null || this.F0 != null) && t87Var != null && this.v0 != null && J(t87Var)) {
            C0();
            try {
                if (this.j0 != null) {
                    if (z && !so.w() && !t87.Q4(this.v0.k) && this.v0.L0() * (1.0f - this.v0.b0) > 1.0d && LaunchActivity.G1) {
                        ValueAnimator valueAnimator = this.R1;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            this.R1.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        this.R1 = ofFloat;
                        ofFloat.addUpdateListener(this.S1);
                        this.R1.setDuration(300L);
                        this.R1.addListener(new ae5(this, (byte) 16));
                        this.R1.start();
                    } else {
                        this.j0.f0();
                    }
                } else {
                    mlc mlcVar = this.F0;
                    if (mlcVar != null) {
                        mlcVar.f0();
                    }
                }
                this.h0 = true;
                es7.f(this.v0.K1).k(es7.g2, Integer.valueOf(this.v0.e1()));
                try {
                    so.b(1);
                    if (!this.U1) {
                        if (aj2.z().C()) {
                            aj2.z().P(w());
                        }
                        so.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
                this.h0 = false;
            }
        }
        return false;
    }

    public final boolean U(final defpackage.t87 r42) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.U(t87):boolean");
    }

    public final void V(int i) {
        int i2 = this.V0;
        if (i2 >= 0) {
            ArrayList arrayList = this.S0;
            if (i2 < arrayList.size()) {
                this.V0 = i;
                this.C0 = true;
                t87 t87Var = (t87) arrayList.get(i);
                if (this.v0 != null && !J(t87Var)) {
                    this.v0.G5();
                }
                U(t87Var);
            }
        }
    }

    public final void W(boolean z) {
        ArrayList arrayList;
        boolean z2;
        int i;
        int i2;
        if (mka.I0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (z && (((i2 = mka.N0) == 2 || (i2 == 1 && arrayList.size() == 1)) && !this.W0)) {
            m(false, false, false, false);
            int i3 = this.V0;
            if (i3 >= 0 && i3 < arrayList.size()) {
                t87 t87Var = (t87) arrayList.get(this.V0);
                t87Var.b0 = 0.0f;
                t87Var.i0 = 0;
                U(t87Var);
                return;
            }
            return;
        }
        if (this.R0 != null) {
            if (!mka.J0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = mka.J0;
        }
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        if (H0(i, arrayList) && z && mka.N0 == 0 && !this.W0) {
            if (this.j0 == null) {
                if (this.F0 != null) {
                    D();
                    this.M0 = null;
                    this.O0 = null;
                    this.Q0 = false;
                    this.H0 = null;
                    this.F0.l0();
                    this.F0 = null;
                    try {
                        this.K0.getWindow().clearFlags(128);
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                    ol.r(this.d1);
                    qe4.H(this.v0.K1).b0(this.v0.F0(), true, false);
                } else {
                    return;
                }
            } else {
                js6 js6Var = this.x0;
                if (js6Var != null) {
                    js6Var.a();
                    this.x0 = null;
                }
                try {
                    this.j0.l0();
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
                this.j0 = null;
                xtb.L1(this.v0);
            }
            C0();
            this.h0 = true;
            t87 t87Var2 = this.v0;
            t87Var2.b0 = 0.0f;
            t87Var2.i0 = 0;
            es7.f(t87Var2.K1).k(es7.e2, Integer.valueOf(this.v0.e1()), 0);
            es7.f(this.v0.K1).k(es7.g2, Integer.valueOf(this.v0.e1()));
            return;
        }
        int i4 = this.V0;
        if (i4 >= 0 && i4 < arrayList.size()) {
            t87 t87Var3 = this.v0;
            if (t87Var3 != null) {
                t87Var3.G5();
            }
            this.C0 = true;
            U((t87) arrayList.get(this.V0));
        }
    }

    public final void X() {
        ArrayList arrayList;
        int i;
        boolean z;
        int i2;
        if (mka.I0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (!arrayList.isEmpty() && (i = this.V0) >= 0 && i < arrayList.size()) {
            t87 t87Var = (t87) arrayList.get(this.V0);
            if (t87Var.i0 > 10) {
                j0(t87Var, 0.0f);
                return;
            }
            if (this.R0 != null) {
                if (!mka.J0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = mka.J0;
            }
            if (z) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            H0(i2, arrayList);
            if (this.V0 < arrayList.size()) {
                this.C0 = true;
                U((t87) arrayList.get(this.V0));
            }
        }
    }

    public final void Y(boolean z) {
        naa naaVar;
        long j;
        if (this.g1 != null) {
            G0(false);
        } else if (z) {
            int currentAccount = this.s.getCurrentAccount();
            long a = this.s.a();
            bw1 bw1Var = this.s;
            t87 t87Var = bw1Var.m4;
            int classGuid = bw1Var.getClassGuid();
            bw1 bw1Var2 = this.s;
            eb7 eb7Var = null;
            if (bw1Var2 != null) {
                naaVar = bw1Var2.X6();
            } else {
                naaVar = null;
            }
            bw1 bw1Var3 = this.s;
            if (bw1Var3 != null) {
                j = bw1Var3.j7();
            } else {
                j = 0;
            }
            bw1 bw1Var4 = this.s;
            if (bw1Var4 != null) {
                eb7Var = bw1Var4.y5;
            }
            A0(currentAccount, a, null, t87Var, null, classGuid, false, naaVar, j, eb7Var);
        } else {
            E0(2, 0, false, false);
        }
    }

    public final boolean Z() {
        j30 j30Var = this.L1;
        if (j30Var != null) {
            File file = (File) j30Var.b;
            q70.b(file);
            file.delete();
            b0();
            return true;
        }
        r30 r30Var = this.G1;
        if (r30Var != null && r30Var.b()) {
            this.G1 = null;
            if (!r30Var.a()) {
                r30Var.b.o();
                r30Var.h = true;
            }
            b0();
            return true;
        }
        return false;
    }

    public final void a0(boolean z) {
        boolean z2 = this.W;
        x00 x00Var = this.a;
        if (z) {
            if (!z2 && mka.A0 && fu7.p0.requestAudioFocus(x00Var, 3, 2) == 1) {
                this.W = true;
            }
        } else if (z2) {
            fu7.p0.abandonAudioFocus(x00Var);
            this.W = false;
        }
    }

    public final void b() {
        t87 t87Var;
        ArrayList arrayList = this.S0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            ArrayList arrayList3 = this.U0;
            arrayList3.clear();
            int i = this.V0;
            if (i >= 0 && i < arrayList.size()) {
                t87Var = (t87) arrayList.get(this.V0);
                arrayList2.remove(this.V0);
            } else {
                t87Var = null;
            }
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                int nextInt = Utilities.b.nextInt(arrayList2.size());
                arrayList3.add((t87) arrayList2.get(nextInt));
                arrayList2.remove(nextInt);
            }
            if (t87Var != null) {
                arrayList3.add(t87Var);
                this.V0 = arrayList3.size() - 1;
            }
        }
    }

    public final void b0() {
        this.g1 = null;
        this.j1 = null;
        this.k1 = null;
        this.I1 = false;
        this.J1 = false;
        this.K1 = false;
        this.L1 = null;
        this.C1 = (byte) 0;
    }

    public final boolean c() {
        t87 t87Var = this.v0;
        if (t87Var != null) {
            if ((t87Var.I3() || t87.Q4(this.v0.k) || this.v0.g4()) && !this.v0.R4() && !this.v0.f4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean c0() {
        ArrayList arrayList;
        int i;
        t87 t87Var;
        os6 os6Var = this.V1;
        if (os6Var != null) {
            t87 t87Var2 = os6Var.a;
            this.V1 = null;
            if (mka.I0) {
                arrayList = this.U0;
            } else {
                arrayList = this.S0;
            }
            if (arrayList != null && (i = this.V0) >= 0 && i < arrayList.size() && (t87Var = (t87) arrayList.get(this.V0)) != null && t87.B0(t87Var.k) == t87.B0(t87Var2.k) && t87Var.e1() == t87Var2.e1()) {
                this.C0 = false;
                float f = os6Var.b;
                t87Var.c0 = f;
                t87Var.b0 = f;
                t87Var.d0 = os6Var.c;
                t87Var.i0 = os6Var.d;
                U(t87Var);
                T(t87Var, false);
                return true;
            }
        }
        return false;
    }

    public final void d(t87 t87Var) {
        if (t87Var != null && !this.c0.isEmpty()) {
            for (int i = 0; i < this.c0.size(); i++) {
                qs6 qs6Var = (qs6) this.c0.get(i);
                t87 t87Var2 = qs6Var.a;
                if (t87Var2.T(t87Var) && t87Var2.K1 == t87Var.K1) {
                    if (i == 0) {
                        synchronized (this.b) {
                            qs6Var.b.V = true;
                        }
                        return;
                    }
                    this.a0.remove((qs6) this.c0.remove(i));
                    f(true);
                    return;
                }
            }
        }
    }

    public final void d0() {
        t87 t87Var;
        mlc mlcVar = this.j0;
        if (mlcVar != null && (t87Var = this.v0) != null && !this.h0) {
            if (mlcVar.d != null && mlcVar.M == 2) {
                m(false, false, false, false);
                U(t87Var);
                return;
            }
            mlcVar.g0();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ug7 ug7Var;
        t87 t87Var;
        ArrayList arrayList;
        char c;
        int indexOf;
        int i3 = 0;
        if (i != es7.Y1 && i != es7.R1) {
            if (i == es7.v) {
                if (!((Boolean) objArr[2]).booleanValue()) {
                    long longValue = ((Long) objArr[1]).longValue();
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    t87 t87Var2 = this.v0;
                    if (t87Var2 != null && longValue == t87Var2.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(t87Var2.e1()))) {
                        m(true, true, false, false);
                    }
                    ArrayList arrayList3 = this.f0;
                    if (arrayList3 != null && !arrayList3.isEmpty() && longValue == ((t87) this.f0.get(0)).k.peer_id.channel_id) {
                        while (i3 < arrayList2.size()) {
                            Integer num = (Integer) arrayList2.get(i3);
                            t87 t87Var3 = (t87) this.g0.get(num.intValue());
                            this.g0.remove(num.intValue());
                            if (t87Var3 != null) {
                                this.f0.remove(t87Var3);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == es7.e0) {
                long longValue2 = ((Long) objArr[0]).longValue();
                t87 t87Var4 = this.v0;
                if (t87Var4 != null && t87.B0(t87Var4.k) == longValue2) {
                    m(false, true, false, false);
                    return;
                }
                return;
            } else {
                int i4 = es7.K0;
                int[] iArr = this.c1;
                HashMap hashMap = this.T0;
                ArrayList arrayList4 = this.S0;
                if (i == i4) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    long longValue4 = ((Long) objArr[3]).longValue();
                    t87 t87Var5 = this.v0;
                    if (t87Var5 != null && t87Var5.I3() && t87.B0(this.v0.k) == longValue3 && this.b1 == longValue4 && !this.v0.r1) {
                        arrayList4.addAll(0, (ArrayList) objArr[1]);
                        arrayList4.addAll((ArrayList) objArr[2]);
                        int size = arrayList4.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            t87 t87Var6 = (t87) arrayList4.get(i5);
                            hashMap.put(Integer.valueOf(t87Var6.e1()), t87Var6);
                            iArr[0] = Math.min(iArr[0], t87Var6.e1());
                        }
                        w0();
                        if (mka.I0) {
                            b();
                        } else {
                            t87 t87Var7 = this.v0;
                            if (t87Var7 != null && (indexOf = arrayList4.indexOf(t87Var7)) >= 0) {
                                this.V0 = indexOf;
                            }
                        }
                        this.a1 = ConnectionsManager.generateClassGuid();
                        return;
                    }
                    return;
                }
                int i6 = es7.V;
                int i7 = es7.L0;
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
                            t87 t87Var8 = (t87) arrayList5.get(i9);
                            if (!t87Var8.R4() && !hashMap.containsKey(Integer.valueOf(t87Var8.e1()))) {
                                i8++;
                                arrayList4.add(0, t87Var8);
                                hashMap.put(Integer.valueOf(t87Var8.e1()), t87Var8);
                                iArr[c] = Math.min(iArr[c], t87Var8.e1());
                            }
                        }
                        w0();
                        int indexOf2 = arrayList4.indexOf(this.v0);
                        if (indexOf2 >= 0) {
                            this.V0 = indexOf2;
                        }
                        this.Y0 = false;
                        if (mka.I0) {
                            b();
                        }
                        if (i8 != 0) {
                            es7.f(this.v0.K1).k(i7, Integer.valueOf(i8));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    if (!((Boolean) objArr[2]).booleanValue() && (arrayList = this.f0) != null && !arrayList.isEmpty() && ((Long) objArr[0]).longValue() == t87.B0(((t87) this.f0.get(0)).k)) {
                        ArrayList arrayList6 = (ArrayList) objArr[1];
                        while (i3 < arrayList6.size()) {
                            t87 t87Var9 = (t87) arrayList6.get(i3);
                            if ((t87.Q4(t87Var9.k) || t87Var9.g4()) && !t87Var9.R4() && !t87Var9.f4() && (!this.e0 || (t87Var9.k.media_unread && !t87Var9.N3()))) {
                                this.f0.add(t87Var9);
                                this.g0.put(t87Var9.e1(), t87Var9);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                } else if (i == es7.K4) {
                    mlc mlcVar = (mlc) objArr[0];
                    if (this.F0 != mlcVar && this.j0 != mlcVar) {
                        t87 t87Var10 = this.v0;
                        if (t87Var10 != null && G(t87Var10) && !F() && (t87Var10.I3() || t87.Q4(t87Var10.k))) {
                            this.i0 = true;
                        }
                        T(t87Var10, true);
                        return;
                    }
                    return;
                } else if (i == es7.V3 && (ug7Var = this.R0) != null && objArr[0] == ug7Var) {
                    int size2 = ug7Var.c.size() - arrayList4.size();
                    arrayList4.clear();
                    arrayList4.addAll(this.R0.c);
                    w0();
                    if (mka.I0) {
                        b();
                    } else {
                        t87 t87Var11 = this.v0;
                        if (t87Var11 != null) {
                            int indexOf3 = arrayList4.indexOf(t87Var11);
                            if (indexOf3 >= 0) {
                                this.V0 = indexOf3;
                            } else {
                                int i10 = this.V0;
                                if (i10 < 0 || i10 >= arrayList4.size()) {
                                    this.V0 = 0;
                                }
                                if (arrayList4.size() == 0) {
                                    k();
                                } else {
                                    U((t87) arrayList4.get(0));
                                }
                            }
                        }
                    }
                    if (size2 != 0 && (t87Var = this.v0) != null) {
                        es7.f(t87Var.K1).k(i7, Integer.valueOf(size2));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
        }
        String str = (String) objArr[0];
        t87 t87Var12 = this.v0;
        if (t87Var12 != null && t87Var12.K1 == i2 && qe4.s(null, t87Var12.F0()).equals(str)) {
            if (this.B0) {
                this.C0 = true;
                U(this.v0);
            } else if (this.E0 == null) {
                try {
                    qe4.H(ygc.t0);
                    this.E0 = e10.a(qe4.O(this.v0.k, false, true));
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        }
    }

    public final void e(t87 t87Var) {
        byte b;
        int i;
        int requestAudioFocus;
        if (!t87.Q4(t87Var.k) && !t87Var.g4()) {
            b = 1;
        } else if (this.M) {
            b = 3;
        } else {
            b = 2;
        }
        if (this.V != b) {
            this.V = b;
            if (b == 3) {
                requestAudioFocus = fu7.p0.requestAudioFocus(this, 0, 1);
            } else {
                AudioManager audioManager = fu7.p0;
                if (b == 2 && !mka.B0) {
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

    public final void f(boolean z) {
        qs6 qs6Var;
        if (!this.a0.isEmpty()) {
            qs6Var = (qs6) this.a0.get(0);
            this.b0 = qs6Var;
        } else {
            qs6Var = null;
            this.b0 = null;
        }
        if (qs6Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, VideoEncodingService.class));
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            } else if (z) {
                qs6 qs6Var2 = y().b0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != qs6Var2) {
                    if (qs6Var2 != null) {
                        videoEncodingService.a(qs6Var2);
                    } else {
                        videoEncodingService.stopSelf();
                    }
                }
            }
        }
    }

    public final void g(int i) {
        ArrayList arrayList;
        boolean z;
        int i2;
        File O;
        ms3 q = ms3.q(i);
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
        if (mka.I0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (arrayList != null && arrayList.size() >= 2) {
            if (this.R0 != null) {
                if (!mka.J0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = mka.J0;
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
                t87 t87Var = (t87) arrayList.get(i2);
                File file = null;
                if (!TextUtils.isEmpty(t87Var.k.attachPath)) {
                    File file2 = new File(t87Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    qe4.H(i);
                    O = qe4.O(t87Var.k, false, true);
                }
                O.exists();
                if (O != file && !O.exists() && t87Var.I3()) {
                    qe4 H = qe4.H(i);
                    TLRPC.Document F0 = t87Var.F0();
                    if (!t87.R5(t87Var.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, t87Var, 0, i3);
                }
            }
        }
    }

    public native byte[] getWaveform2(short[] sArr, int i);

    public final void h(int i) {
        File O;
        ArrayList arrayList = this.f0;
        if (arrayList != null) {
            int i2 = 2;
            if (arrayList.size() >= 2) {
                t87 t87Var = (t87) this.f0.get(1);
                String str = t87Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(t87Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    qe4.H(i);
                    O = qe4.O(t87Var.k, false, true);
                }
                O.exists();
                if (O != file && !O.exists()) {
                    qe4 H = qe4.H(i);
                    TLRPC.Document F0 = t87Var.F0();
                    if (!t87.R5(t87Var.k)) {
                        i2 = 0;
                    }
                    H.Z(F0, t87Var, 0, i2);
                }
            }
        }
    }

    public final void i() {
        int i;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - Y1) >= 5000) {
                AudioManager audioManager = (AudioManager) a.b.getSystemService("audio");
                if (this.M) {
                    i = 0;
                } else {
                    i = 3;
                }
                int streamVolume = audioManager.getStreamVolume(i);
                if (streamVolume == 0) {
                    audioManager.adjustStreamVolume(i, streamVolume, 1);
                    Y1 = currentTimeMillis;
                }
            }
        } catch (Exception unused) {
        }
    }

    public final boolean i0(t87 t87Var, boolean z, boolean z2, boolean z3) {
        pkc pkcVar;
        if (t87Var != null) {
            pkcVar = t87Var.r0;
        } else {
            pkcVar = null;
        }
        if (t87Var != null && pkcVar != null) {
            ArrayList arrayList = this.c0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(t87Var.k.attachPath).delete();
                }
            }
            ?? obj = new Object();
            obj.a = t87Var;
            obj.c = t87Var.K1;
            obj.b = pkcVar;
            obj.d = z3;
            arrayList.add(obj);
            if (z2) {
                this.a0.add(obj);
                f(false);
            }
            if (arrayList.size() == 1) {
                B0();
            }
            return true;
        }
        return false;
    }

    public final void j(boolean z) {
        File file;
        File file2;
        boolean z2;
        File file3;
        r30 r30Var;
        r30 r30Var2;
        if (this.I1) {
            fr6 fr6Var = this.H1;
            if (fr6Var != null) {
                ol.r(fr6Var);
                this.H1 = null;
            }
            if (!z && (r30Var2 = this.G1) != null) {
                z2 = r30Var2.a();
            } else {
                z2 = false;
            }
            if (!z2 && (r30Var = this.G1) != null) {
                r30Var.g = false;
                r30Var.b.b();
            }
            if (z2 && (file3 = this.k1) != null) {
                q70.b(file3);
            }
            t(!z);
            return;
        }
        this.g1 = null;
        q70.b(this.k1);
        if (z && (file2 = this.k1) != null) {
            try {
                file2.delete();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        this.k1 = null;
        if (z && (file = this.j1) != null) {
            file.delete();
        }
        this.j1 = null;
        this.y0 = false;
        this.r = false;
        this.P = false;
    }

    public final void j0(t87 t87Var, float f) {
        t87 t87Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && t87Var != null && t87Var2 != null && J(t87Var)) {
            try {
                mlc mlcVar = this.j0;
                if (mlcVar != null) {
                    long U = mlcVar.U();
                    if (U == -9223372036854775807L) {
                        this.u0 = f;
                    } else {
                        t87Var2.b0 = f;
                        long j = (int) (((float) U) * f);
                        this.j0.p0(j, false);
                        t87Var2.e0 = j;
                        if (!this.U1) {
                            so.x(j);
                        }
                    }
                } else {
                    mlc mlcVar2 = this.F0;
                    if (mlcVar2 != null) {
                        mlcVar2.o0(((float) mlcVar2.U()) * f);
                        if (!this.U1) {
                            so.x(((float) this.F0.U()) * f);
                        }
                    }
                }
                es7.f(t87Var.K1).k(es7.i2, Integer.valueOf(t87Var2.e1()), Float.valueOf(f));
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public final void k() {
        m(true, true, false, false);
        this.E0 = null;
        this.C0 = false;
        for (int i = 0; i < 4; i++) {
            ms3 q = ms3.q(i);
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
        this.V1 = null;
        this.f0 = null;
        this.g0 = null;
        n();
    }

    public final void l(boolean z, boolean z2) {
        m(z, z2, false, false);
    }

    public final void l0(boolean z) {
        Bitmap bitmap;
        boolean z2;
        if (this.M0 != null && this.F0 != null) {
            ut9 ut9Var = this.I0;
            if (z) {
                if (ut9Var != null) {
                    bitmap = ut9Var.a.d();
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
                    D();
                    if (bitmap != null && this.M0 != null) {
                        ImageView imageView = new ImageView(this.M0.getContext());
                        this.J0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        this.J0.setImageBitmap(bitmap);
                        this.M0.addView(this.J0, tye.c(-1.0f, -1));
                    }
                    ut9 ut9Var2 = this.I0;
                    if (ut9Var2 != null) {
                        this.I0 = null;
                        ut9Var2.a();
                        return;
                    }
                    return;
                }
                return;
            }
            if (ut9Var == null) {
                v0(v());
            }
            if (this.I0 != null && this.M0.getParent() != null) {
                D();
                this.O0.removeView(this.M0);
            }
        }
    }

    public final void m(boolean r21, boolean r22, boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.m(boolean, boolean, boolean, boolean):void");
    }

    public final void m0(int i) {
        boolean z = mka.I0;
        if (i == 2) {
            mka.I0 = true;
            mka.J0 = false;
        } else if (i == 1) {
            mka.J0 = true;
            mka.I0 = false;
        } else {
            mka.J0 = false;
            mka.I0 = false;
        }
        MediaController y = y();
        t87 t87Var = y.v0;
        if (t87Var != null && t87Var.I3()) {
            y.g(y.v0.K1);
        }
        SharedPreferences.Editor edit = zg7.e1().edit();
        edit.putBoolean("shuffleMusic", mka.I0);
        edit.putBoolean("playOrderReversed", mka.J0);
        edit.apply();
        boolean z2 = mka.I0;
        if (z != z2) {
            if (z2) {
                b();
                return;
            }
            t87 t87Var2 = this.v0;
            if (t87Var2 != null) {
                int indexOf = this.S0.indexOf(t87Var2);
                this.V0 = indexOf;
                if (indexOf == -1) {
                    n();
                    m(true, true, false, false);
                }
            }
        }
    }

    public final void n() {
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
        this.V1 = null;
    }

    public final void n0(boolean z, float f) {
        String str;
        float f2;
        String str2;
        if (z) {
            if (this.r0 >= 6.0f && f == 1.0f && this.v0 != null) {
                this.j0.f0();
                t87 t87Var = this.v0;
                ol.e3(new pt(this, t87Var, t87Var.b0, (byte) 1), 50L);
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
        mlc mlcVar = this.j0;
        if (mlcVar != null) {
            mlcVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            mlc mlcVar2 = this.F0;
            if (mlcVar2 != null) {
                mlcVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor edit = zg7.e1().edit();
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
        es7.e().k(es7.M4, new Object[0]);
        if (!this.U1) {
            so.B(f);
        }
    }

    public final void o(j30 j30Var) {
        byte[] bArr;
        TLRPC.TL_document tL_document;
        int i;
        File file = (File) j30Var.b;
        this.k1 = file;
        long j = j30Var.a;
        this.l1 = j;
        byte[] bArr2 = (byte[]) j30Var.c;
        String str = null;
        if (bArr2 == null) {
            bArr = null;
        } else {
            bArr = (byte[]) bArr2.clone();
        }
        J0(file, j, bArr);
        if (this.C1 == 3) {
            this.L1 = j30Var;
            r30 r30Var = this.G1;
            if (r30Var != null) {
                r30Var.b.o();
                r30Var.h = true;
                this.G1 = null;
            }
            a0(false);
            k0(false);
            return;
        }
        hw6.d0(this.i1).E1(this.n1, this.o1, null);
        if (this.C1 == 1) {
            TLRPC.TL_document tL_document2 = this.g1;
            String absolutePath = file.getAbsolutePath();
            long j2 = this.n1;
            t87 t87Var = this.r1;
            t87 t87Var2 = this.s1;
            boolean z = this.D1;
            int i2 = this.E1;
            if (this.F1) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            bda f = bda.f(tL_document2, null, absolutePath, j2, t87Var, t87Var2, null, null, null, null, z, i2, 0, i, null, null, false);
            f.R = this.p1;
            f.T = this.q1;
            f.H = this.t1;
            f.K = this.u1;
            f.Q = 0L;
            dda.B(this.i1).q0(f);
        }
        es7 f2 = es7.f(this.i1);
        Integer valueOf = Integer.valueOf(this.h1);
        if (this.C1 == 2) {
            TLRPC.TL_document tL_document3 = this.g1;
            str = file.getAbsolutePath();
            tL_document = tL_document3;
        } else {
            tL_document = null;
        }
        f2.k(es7.r2, valueOf, tL_document, str);
        t(true);
    }

    public final void o0() {
        float f;
        try {
            if (this.Y != 1) {
                f = 1.0f;
            } else {
                f = 0.2f;
            }
            mlc mlcVar = this.j0;
            float f2 = 0.0f;
            if (mlcVar != null) {
                if (!so.w()) {
                    f2 = f * this.Q1;
                }
                mlcVar.A0(f2);
                return;
            }
            mlc mlcVar2 = this.F0;
            if (mlcVar2 != null) {
                if (so.w()) {
                    f = 0.0f;
                }
                mlcVar2.A0(f);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
        ol.d3(new en3(this, i, (byte) 21));
    }

    @Override
    public final void onSensorChanged(android.hardware.SensorEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.onSensorChanged(android.hardware.SensorEvent):void");
    }

    public final boolean p0(ArrayList arrayList, t87 t87Var, long j, boolean z, ms6 ms6Var, long j2) {
        HashMap hashMap;
        t87 t87Var2 = this.v0;
        ArrayList arrayList2 = this.S0;
        if (t87Var2 == t87Var) {
            int indexOf = arrayList2.indexOf(t87Var);
            if (indexOf >= 0) {
                this.V0 = indexOf;
            }
            return U(t87Var);
        }
        this.W0 = !z;
        this.Z0 = j;
        this.C0 = !arrayList2.isEmpty();
        n();
        this.D0 = ms6Var;
        this.b1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && uh3.B(t87.B0(((t87) arrayList.get(0)).k))) {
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
            t87 t87Var3 = (t87) arrayList.get(size);
            if (t87Var3.I3()) {
                int e1 = t87Var3.e1();
                if (e1 > 0 || z2) {
                    i = Math.min(i, e1);
                    i2 = Math.max(i2, e1);
                }
                arrayList2.add(t87Var3);
                hashMap.put(Integer.valueOf(e1), t87Var3);
            }
            size--;
        }
        w0();
        int indexOf2 = arrayList2.indexOf(t87Var);
        this.V0 = indexOf2;
        if (indexOf2 == -1) {
            n();
            this.V0 = arrayList2.size();
            arrayList2.add(t87Var);
            hashMap.put(Integer.valueOf(t87Var.e1()), t87Var);
        }
        if (t87Var.I3() && !t87Var.r1) {
            if (mka.I0) {
                b();
            }
            if (z) {
                if (this.D0 == null) {
                    final hw6 d0 = hw6.d0(t87Var.K1);
                    final long B0 = t87.B0(t87Var.k);
                    final long j3 = this.b1;
                    final long j4 = i;
                    final long j5 = i2;
                    d0.getMessagesStorage().a.c(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.nv6.run():void");
                        }
                    });
                } else {
                    this.a1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return U(t87Var);
    }

    public final void q0(boolean z) {
        qo4 qo4Var;
        float f;
        float f2;
        ut9 ut9Var = this.I0;
        if (ut9Var != null && (qo4Var = ut9Var.a.e) != null && qo4Var.P != z && qo4Var.j != null) {
            qo4Var.P = z;
            if (z) {
                qo4Var.d();
            }
            AnimatorSet animatorSet = qo4Var.Q;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            qo4Var.Q = animatorSet2;
            animatorSet2.setDuration(150L);
            qo4Var.Q.setInterpolator(j63.f);
            AnimatorSet animatorSet3 = qo4Var.Q;
            po4 po4Var = qo4Var.j;
            Property property = View.ALPHA;
            float f3 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(po4Var, property, f);
            po4 po4Var2 = qo4Var.j;
            Property property2 = View.SCALE_X;
            if (z) {
                f2 = 0.8f;
            } else {
                f2 = 1.0f;
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(po4Var2, property2, f2);
            po4 po4Var3 = qo4Var.j;
            Property property3 = View.SCALE_Y;
            if (z) {
                f3 = 0.8f;
            }
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(po4Var3, property3, f3));
            qo4Var.Q.start();
        }
    }

    public final void r0(TextureView textureView, ux uxVar, FrameLayout frameLayout, boolean z) {
        boolean z2;
        if (textureView != null) {
            if (!z && this.H0 == textureView) {
                if (this.F0 != null && this.I0 == null) {
                    v0(v());
                }
                D();
                this.H0 = null;
                this.M0 = null;
                this.O0 = null;
            } else if (this.F0 != null && textureView != this.H0) {
                D();
                if (uxVar != null && uxVar.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.N0 = z2;
                this.H0 = textureView;
                if (this.I0 == null) {
                    this.F0.z0(textureView);
                }
                this.M0 = uxVar;
                this.O0 = frameLayout;
                if (this.Q0 && uxVar != null) {
                    uxVar.a(this.P0, 0);
                }
            }
        }
    }

    public final void s0() {
        this.M = true;
        AudioManager audioManager = fu7.p0;
        audioManager.setBluetoothScoOn(false);
        audioManager.setSpeakerphoneOn(false);
    }

    public final void t(boolean z) {
        File file;
        a0(false);
        k0(false);
        r30 r30Var = this.G1;
        if (r30Var != null) {
            r30Var.b.o();
            r30Var.h = true;
            this.G1 = null;
        }
        if (!z && (file = this.k1) != null) {
            q70.b(file);
            this.k1.delete();
        }
        b0();
        this.y0 = false;
        this.r = false;
        this.P = false;
    }

    public final void t0(ArrayList arrayList, boolean z) {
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
                t87 t87Var = (t87) this.f0.get(i);
                this.g0.put(t87Var.e1(), t87Var);
            }
        }
    }

    public final Bitmap v() {
        ux uxVar;
        if (this.H0 != null && (uxVar = this.M0) != null && uxVar.getParent() != null && this.H0.isAvailable()) {
            try {
                return this.H0.getBitmap();
            } catch (Throwable th) {
                ve4.g(th, true);
            }
        }
        return null;
    }

    public final void v0(Bitmap bitmap) {
        if (this.F0 != null) {
            ut9 ut9Var = this.I0;
            if (ut9Var == null) {
                if (this.K0 == null) {
                    return;
                }
                ut9 ut9Var2 = new ut9();
                this.I0 = ut9Var2;
                try {
                    ut9Var2.b = ut9Var2.a.i(this.K0, bitmap, true);
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                if (ut9Var2.b == null) {
                    this.I0 = null;
                    ut9Var2.a();
                    return;
                }
            } else {
                ut9Var.a.e();
            }
            D();
            this.F0.z0(this.I0.b);
        }
    }

    public final defpackage.fj2 w() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.w():fj2");
    }

    public final void w0() {
        Collections.sort(this.S0, new dd6((byte) 3));
    }

    public final void x0(boolean z) {
        boolean z2;
        t87 t87Var = this.v0;
        if (t87Var != null) {
            int i = 0;
            es7.f(t87Var.K1).k(es7.t2, Boolean.valueOf(this.M));
            mlc mlcVar = this.F0;
            if (mlcVar != null) {
                if (!this.M) {
                    i = 3;
                }
                mlcVar.w0(i);
                if (!z) {
                    if (this.F0.S() < 1000) {
                        this.F0.o0(0L);
                    }
                    this.F0.g0();
                    return;
                }
                T(this.v0, true);
                return;
            }
            mlc mlcVar2 = this.j0;
            if (mlcVar2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            t87 t87Var2 = this.v0;
            float f = t87Var2.b0;
            int i2 = t87Var2.j0;
            if (!z && mlcVar2 != null && mlcVar2.c0() && i2 * f <= 1.0f) {
                t87Var2.b0 = 0.0f;
            } else {
                t87Var2.b0 = f;
            }
            m(false, true, false, false);
            U(t87Var2);
            if (z) {
                if (z2) {
                    ol.e3(new mr6(this, t87Var2, (byte) 1), 100L);
                } else {
                    T(t87Var2, true);
                }
            }
        }
    }

    public final void y0(t87 t87Var) {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
            t87Var.S0();
            Timer timer2 = new Timer();
            this.z0 = timer2;
            timer2.schedule(new f03(this, t87Var, (byte) 2), 0L, 17L);
        }
    }

    public final float z(boolean z) {
        if (z) {
            return this.r0;
        }
        return this.q0;
    }

    public final void z0(bw1 bw1Var) {
        if (bw1Var != null) {
            if ((this.f != null || this.n != null) && this.e != null) {
                if (!mka.k(false)) {
                    t87 t87Var = this.v0;
                    if (t87Var != null) {
                        if (!t87.Q4(t87Var.k) && !this.v0.g4()) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.s = bw1Var;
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
                    Utilities.e.c(new br6(this, (byte) 4));
                    this.Q = true;
                }
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
