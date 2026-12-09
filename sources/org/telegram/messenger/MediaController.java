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
public class MediaController implements AudioManager.OnAudioFocusChangeListener, zu7, SensorEventListener {
    public static final ConcurrentHashMap W1 = new ConcurrentHashMap();
    public static volatile MediaController X1;
    public static long Y1;
    public static boolean Z1;
    public boolean B0;
    public boolean C0;
    public byte C1;
    public iu6 D0;
    public boolean D1;
    public byte E;
    public p10 E0;
    public int E1;
    public int F;
    public doc F0;
    public boolean F1;
    public int G;
    public boolean G0;
    public c40 G1;
    public long H;
    public TextureView H0;
    public ct6 H1;
    public gw9 I0;
    public boolean I1;
    public boolean J;
    public ImageView J0;
    public boolean J1;
    public boolean K;
    public LaunchActivity K0;
    public boolean K1;
    public ViewGroup L0;
    public u30 L1;
    public boolean M;
    public gy M0;
    public at6 M1;
    public boolean N;
    public boolean N0;
    public final dr3 N1;
    public boolean O;
    public FrameLayout O0;
    public final dr3 O1;
    public boolean P;
    public float P0;
    public boolean Q;
    public boolean Q0;
    public float Q1;
    public float R;
    public si7 R0;
    public ValueAnimator R1;
    public pw T1;
    public boolean U1;
    public byte V;
    public int V0;
    public ku6 V1;
    public boolean W;
    public boolean W0;
    public boolean X;
    public boolean Y0;
    public boolean Z;
    public long Z0;
    public int a1;
    public mu6 b0;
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
    public bd7 q1;
    public boolean r;
    public pa7 r1;
    public kw1 s;
    public pa7 s1;
    public TL_stories.StoryItem t1;
    public float u0;
    public ada u1;
    public pa7 v0;
    public boolean w;
    public pa7 w0;
    public long w1;
    public long x;
    public fu6 x0;
    public int y;
    public boolean y0;
    public final ByteBuffer z1;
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
    public doc j0 = null;
    public doc k0 = null;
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
    public final st6 d1 = new st6(this);
    public int h1 = -1;
    public short[] v1 = new short[1024];
    public final Object x1 = new Object();
    public final ArrayList y1 = new ArrayList();
    public int A1 = 1280;
    public char B1 = 48000;
    public final qw3 P1 = new qw3(this, (byte) 26);
    public final kf0 S1 = new kf0(this, (byte) 8);

    public MediaController() {
        dr3 dr3Var = new dr3("recordQueue");
        this.N1 = dr3Var;
        dr3Var.setPriority(10);
        dr3 dr3Var2 = new dr3("fileEncodingQueue");
        this.O1 = dr3Var2;
        dr3Var2.setPriority(10);
        dr3Var.b(new ys6(this, (byte) 0));
        Utilities.e.b(new ys6(this, (byte) 1));
        this.z1 = ByteBuffer.allocateDirect(1920);
        bm.f3(new ys6(this, (byte) 2));
    }

    public static int C(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            mf4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            mf4.g(th, true);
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
                                mf4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                mf4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    mf4.g(e4, true);
                }
            }
            throw th;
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
                                    mf4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                mf4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    mf4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void M0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = js8.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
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
            hu3.d(op9.k(length, "XMP segment too large: "));
        }
    }

    public static void R() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            bm.f3(new lm6((byte) 3));
        } else {
            by4.a().b(0);
        }
    }

    public static int T(int r5, int r6, int r7, int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.T(int, int, int, int, int):int");
    }

    public static int a(MediaController mediaController, ByteBuffer byteBuffer, int i) {
        return mediaController.writeFrame(byteBuffer, i);
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static void f0(String str, String str2, Context context, glc glcVar) {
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
                        deVar2.n(kh6.M0(2131748514, null));
                        deVar2.setCanceledOnTouchOutside(false);
                        deVar2.setCancelable(true);
                        deVar2.setOnCancelListener(new mp1(zArr, (byte) 3));
                        bm.g3(new et6(zArr2, deVar2, (byte) 1), 250L);
                        deVar = deVar2;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        deVar = null;
                    }
                    new Thread(new lf7(file, file2, zArr, glcVar, deVar, zArr2)).start();
                    return;
                }
                return;
            }
            g0(str, context, 0, null, null, glcVar);
        }
    }

    public static void g0(java.lang.String r12, android.content.Context r13, int r14, java.lang.String r15, java.lang.String r16, defpackage.glc r17) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.g0(java.lang.String, android.content.Context, int, java.lang.String, java.lang.String, glc):void");
    }

    public static native byte[] getWaveform(String str);

    public static Uri h0(int i, File file, String str) {
        Uri contentUri;
        try {
            ContentValues contentValues = new ContentValues();
            String E = hf4.E(file);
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
            mf4.g(e, true);
            return null;
        }
    }

    public static void i0(Context context, k5 k5Var, ArrayList arrayList, fl7 fl7Var) {
        g83 g83Var;
        if (arrayList.isEmpty()) {
            return;
        }
        ?? obj = new Object();
        obj.d = new HashMap();
        obj.a = k5Var;
        obj.c = arrayList;
        obj.s = fl7Var;
        obj.w = ((pa7) arrayList.get(0)).J3();
        int i = k5Var.a;
        dv7.f(i).a(obj, dv7.a2);
        dv7.f(i).a(obj, dv7.Z1);
        dv7.f(i).a(obj, dv7.b2);
        if (PhotoViewer.r0().V0()) {
            g83Var = new g83();
        } else {
            g83Var = null;
        }
        de deVar = new de(2, g83Var, context);
        obj.b = deVar;
        deVar.n(kh6.M0(2131748514, null));
        deVar.setCancelable(true);
        deVar.I = true;
        deVar.setOnCancelListener(new lt0(obj, (byte) 13));
        bm.g3(new cu6(obj, (byte) 1), 250L);
        new Thread(new cu6(obj, (byte) 2)).start();
    }

    public static native int isOpusFile(String str);

    public static native boolean joinOpusFiles(String str, String str2, String str3);

    public static void l0(boolean r4) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.l0(boolean):void");
    }

    public static java.lang.String q(long r15, android.net.Uri r17, java.lang.String r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.q(long, android.net.Uri, java.lang.String):java.lang.String");
    }

    public static File r(String str) {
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
            mf4.g(e, true);
            return null;
        }
    }

    public static int s(int r5, int r6, int r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.s(int, int, int, boolean):int");
    }

    private native int startRecord(String str, int i);

    private native void stopRecord();

    public static int t(MediaExtractor mediaExtractor, boolean z) {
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

    public static boolean v() {
        AudioDeviceInfo[] devices;
        try {
            for (AudioDeviceInfo audioDeviceInfo : cx7.p0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            mf4.g(e, true);
            return false;
        }
    }

    public static boolean v0(int i) {
        qn0 qn0Var = xqd.a;
        qn0Var.a();
        if (qn0Var.c) {
            qn0Var.a();
            return qn0Var.d;
        } else if (!xi7.s1(i).n4.u0.f) {
            return true;
        } else {
            return false;
        }
    }

    public native int writeFrame(ByteBuffer byteBuffer, int i);

    public static java.lang.String y(android.net.Uri r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.y(android.net.Uri):java.lang.String");
    }

    public static MediaController z() {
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

    public final float A(boolean z) {
        if (z) {
            return this.r0;
        }
        return this.q0;
    }

    public final void A0(kw1 kw1Var) {
        if (kw1Var != null) {
            if ((this.f != null || this.n != null) && this.e != null) {
                if (!bna.k(false)) {
                    pa7 pa7Var = this.v0;
                    if (pa7Var != null) {
                        if (!pa7.R4(pa7Var.k) && !this.v0.h4()) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.s = kw1Var;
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
                    Utilities.e.b(new ys6(this, (byte) 4));
                    this.Q = true;
                }
            }
        }
    }

    public final long B(pa7 pa7Var) {
        pa7 pa7Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && pa7Var != null && pa7Var2 != null && K(pa7Var)) {
            try {
                doc docVar = this.j0;
                if (docVar != null) {
                    return docVar.S();
                }
                doc docVar2 = this.F0;
                if (docVar2 != null) {
                    return docVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void B0(int i, long j, pa7 pa7Var, pa7 pa7Var2, TL_stories.StoryItem storyItem, int i2, boolean z, ada adaVar, long j2, bd7 bd7Var) {
        boolean z2;
        long j3;
        long c2;
        long j4;
        pa7 pa7Var3 = this.v0;
        if (pa7Var3 != null && H(pa7Var3) && !G()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.y0 = z;
        b0(true);
        try {
            this.L0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (this.I1 && !a0()) {
            bm.f3(new fv2(i, i2, (byte) 5));
        } else if (v0(i)) {
            this.I1 = true;
            this.J1 = false;
            this.K1 = false;
            this.i1 = i;
            this.h1 = i2;
            this.n1 = j;
            this.p1 = j2;
            this.q1 = bd7Var;
            if (pa7Var2 == null) {
                c2 = 0;
            } else {
                c2 = pa7.c2(i, pa7Var2.k, false, false);
            }
            this.o1 = c2;
            this.r1 = pa7Var;
            this.s1 = pa7Var2;
            this.t1 = storyItem;
            this.u1 = adaVar;
            this.j1 = null;
            this.k1 = null;
            this.l1 = 0L;
            this.m1 = 0;
            this.w1 = 0L;
            this.C1 = (byte) 0;
            ct6 ct6Var = new ct6(this, i, j, i2, (byte) 0);
            this.H1 = ct6Var;
            if (z2) {
                j4 = 500;
            } else {
                j4 = 50;
            }
            bm.g3(ct6Var, j4);
        } else {
            if (o21.a) {
                mf4.b("AudioRecorder legacy selected: account=" + i + ", dialog=" + j + ", guid=" + i2);
            }
            at6 at6Var = new at6(this, i, i2, j, j2, bd7Var, pa7Var2, pa7Var, storyItem, adaVar);
            this.M1 = at6Var;
            if (z2) {
                j3 = 500;
            } else {
                j3 = 50;
            }
            this.N1.c(at6Var, j3);
        }
    }

    public final void C0() {
        if (!this.c0.isEmpty()) {
            mu6 mu6Var = (mu6) this.c0.get(0);
            gnc gncVar = mu6Var.b;
            synchronized (this.b) {
                if (gncVar != null) {
                    gncVar.V = false;
                }
            }
            new Thread(new l66(mu6Var, (byte) 23)).start();
        }
    }

    public final boolean D() {
        ArrayList arrayList;
        pa7 pa7Var = this.v0;
        if (pa7Var == null || ((!pa7.R4(pa7Var.k) && !this.v0.h4()) || (arrayList = this.f0) == null || arrayList.size() <= 1 || !this.f0.contains(this.v0) || this.f0.indexOf(this.v0) >= this.f0.size() - 1)) {
            return true;
        }
        return false;
    }

    public final void D0() {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
        }
    }

    public final void E() {
        ImageView imageView = this.J0;
        if (imageView != null) {
            bm.E2(imageView);
            this.J0.setImageDrawable(null);
            this.J0 = null;
        }
    }

    public final void E0(kw1 kw1Var, boolean z, boolean z2) {
        int i;
        if (this.P) {
            this.P = false;
            return;
        }
        if (z2) {
            if (this.g1 != null && !J()) {
                H0(false);
            } else {
                if (z) {
                    i = 2;
                } else {
                    i = 0;
                }
                F0(i, 0, false, false);
            }
        }
        if (this.Q && !this.P) {
            if ((this.f != null || this.n != null) && this.e != null && this.s == kw1Var) {
                this.s = null;
                this.Q = false;
                this.w = false;
                this.J = false;
                this.r = false;
                this.M = false;
                Utilities.e.b(new ys6(this, (byte) 3));
                PowerManager.WakeLock wakeLock = this.d;
                if (wakeLock != null && wakeLock.isHeld()) {
                    this.d.release();
                }
            }
        }
    }

    public final void F0(final int i, final int i2, final boolean z, final boolean z2) {
        c40 c40Var;
        if (this.I1) {
            u30 u30Var = this.L1;
            if (u30Var != null) {
                this.L1 = null;
                if (i == 0) {
                    u(false);
                    return;
                }
                this.C1 = i;
                this.D1 = z;
                this.E1 = i2;
                this.F1 = z2;
                p(u30Var);
                return;
            } else if (this.J1) {
                if (this.C1 == 3) {
                    this.C1 = i;
                    this.D1 = z;
                    this.E1 = i2;
                    this.F1 = z2;
                    if (i == 0) {
                        c40 c40Var2 = this.G1;
                        if (c40Var2 != null) {
                            c40Var2.g = false;
                            c40Var2.b.b();
                        }
                        u(false);
                        return;
                    }
                    return;
                }
                return;
            } else if (i == 2 && (c40Var = this.G1) != null && c40Var.b()) {
                this.y0 = false;
                this.r = false;
                this.P = false;
                return;
            } else {
                ct6 ct6Var = this.H1;
                if (ct6Var != null) {
                    bm.r(ct6Var);
                    this.H1 = null;
                }
                this.J1 = true;
                this.C1 = i;
                this.D1 = z;
                this.E1 = i2;
                this.F1 = z2;
                c40 c40Var3 = this.G1;
                if (c40Var3 == null) {
                    u(false);
                } else {
                    p40 p40Var = c40Var3.b;
                    if (i == 0) {
                        c40Var3.g = false;
                        p40Var.b();
                        u(false);
                    } else {
                        c40Var3.g = true;
                        p40Var.getClass();
                        p40.q();
                        int i3 = p40Var.e().a;
                        if (c40Var3.g && (i3 == 3 || i3 == 5)) {
                            c40Var3.g = false;
                            p40Var.h();
                        }
                    }
                }
                try {
                    this.L0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                final int i4 = this.i1;
                final int i5 = this.h1;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i6;
                        ConcurrentHashMap concurrentHashMap = MediaController.W1;
                        dv7 f = dv7.f(i4);
                        Integer valueOf = Integer.valueOf(i5);
                        if (i == 2) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        f.k(dv7.p2, valueOf, Integer.valueOf(i6));
                    }
                });
                return;
            }
        }
        at6 at6Var = this.M1;
        dr3 dr3Var = this.N1;
        if (at6Var != null) {
            dr3Var.a(at6Var);
            this.M1 = null;
        }
        dr3Var.b(new Runnable() {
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
                    mediaController.G0(b2, i6, z3, z4);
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
                    MediaController.l0(false);
                } catch (Exception e) {
                    mf4.g(e, true);
                    if (mediaController.k1 != null) {
                        if (o21.a) {
                            mf4.d("delete voice file");
                        }
                        mediaController.k1.delete();
                    }
                }
                if (b2 == 0) {
                    mediaController.G0(0, 0, false, false);
                }
                try {
                    mediaController.L0.performHapticFeedback(3, 2);
                } catch (Exception unused2) {
                }
                bm.f3(new rx1(mediaController, b2, (byte) 4));
            }
        });
    }

    public final boolean G() {
        if (!this.h0 && !this.B0) {
            return false;
        }
        return true;
    }

    public final void G0(final int i, final int i2, final boolean z, final boolean z2) {
        MediaController mediaController;
        final File file;
        if (i != 0 && (file = this.k1) != null) {
            final TLRPC.TL_document tL_document = this.g1;
            final File file2 = this.j1;
            if (o21.a) {
                mf4.b("stop recording internal filename " + this.k1.getPath());
            }
            mediaController = this;
            mediaController.O1.b(new Runnable() {
                @Override
                public final void run() {
                    ConcurrentHashMap concurrentHashMap = MediaController.W1;
                    MediaController.this.O(file2, file, tL_document, i, z, i2, z2);
                }
            });
        } else {
            mediaController = this;
            b80.b(mediaController.k1);
            File file3 = mediaController.k1;
            if (file3 != null) {
                file3.delete();
            }
            mediaController.b0(false);
        }
        try {
            AudioRecord audioRecord = mediaController.f1;
            if (audioRecord != null) {
                audioRecord.release();
                mediaController.f1 = null;
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        mediaController.g1 = null;
        mediaController.j1 = null;
        mediaController.k1 = null;
        mediaController.y0 = false;
        mediaController.r = false;
        mediaController.P = false;
    }

    public final boolean H(pa7 pa7Var) {
        pa7 pa7Var2;
        boolean z;
        if (pa7Var == null || !pa7Var.j2) {
            if ((this.j0 != null || this.F0 != null) && pa7Var != null && (pa7Var2 = this.v0) != null) {
                long j = pa7Var2.T;
                if (j != 0 && j == pa7Var.T) {
                    z = this.B0;
                } else if (K(pa7Var)) {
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

    public final void H0(boolean z) {
        boolean z2 = false;
        if (this.I1) {
            this.K1 = z;
            c40 c40Var = this.G1;
            if (c40Var != null) {
                if (c40Var.b()) {
                    b0(true);
                    l0(true);
                }
                c40 c40Var2 = this.G1;
                p40 p40Var = c40Var2.b;
                p40Var.getClass();
                p40.q();
                int i = p40Var.e().a;
                if (i == 6) {
                    c40Var2.i = !c40Var2.i;
                    return;
                }
                c40Var2.i = false;
                if (i == 3) {
                    c40Var2.b.n();
                    return;
                } else if (i == 5) {
                    p40 p40Var2 = c40Var2.b;
                    p40Var2.getClass();
                    p40.q();
                    if (p40Var2.G == 5) {
                        p40Var2.h.b("resume requested: trim=" + p40Var2.r + ".." + p40Var2.s + ", sourceDurationMs=" + p40Var2.j());
                        p40Var2.p();
                        p40Var2.s(6);
                        n40 n40Var = p40Var2.z;
                        if (n40Var == null) {
                            p40Var2.g(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j = p40Var2.r;
                        long j2 = p40Var2.s;
                        if (j2 >= p40.r(p40Var2.p)) {
                            z2 = true;
                        }
                        p40Var2.k(1);
                        long j3 = ((j2 - j) * 48000) / 1000;
                        p40Var2.p = j3;
                        p40Var2.r = 0L;
                        p40Var2.s = p40.r(j3);
                        p40Var2.d();
                        p40Var2.h.b("resume prefix selected: source=" + n40Var.b.getName() + ", trim=" + j + ".." + j2);
                        File file = n40Var.b;
                        if (z2) {
                            j2 = -1;
                        }
                        p40Var2.u(j, j2, file);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        this.N1.b(new zs6(this, z, (byte) 0));
    }

    public final boolean I() {
        if (this.M1 == null && this.H1 == null && this.g1 == null) {
            return false;
        }
        return true;
    }

    public final boolean I0(int i, ArrayList arrayList) {
        boolean z;
        int size;
        pa7 pa7Var;
        int i2;
        pa7 pa7Var2;
        int i3 = this.V0;
        int i4 = 0;
        if (ConnectionsManager.getInstance(njc.t0).getConnectionState() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.V0 += i;
        if (z) {
            while (this.V0 < arrayList.size() && (i2 = this.V0) >= 0 && ((pa7Var2 = (pa7) arrayList.get(i2)) == null || !pa7Var2.z0)) {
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
                    pa7Var = (pa7) arrayList.get(i6);
                    if (pa7Var == null && pa7Var.z0) {
                        break;
                    }
                    this.V0 += i;
                } else {
                    if (i6 < i3) {
                        break;
                    }
                    pa7Var = (pa7) arrayList.get(i6);
                    if (pa7Var == null) {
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

    public final boolean J() {
        if (this.I1) {
            c40 c40Var = this.G1;
            if (c40Var != null && c40Var.b()) {
                return true;
            }
            return false;
        }
        return this.e1;
    }

    public final void J0() {
        pa7 pa7Var = this.v0;
        if (pa7Var != null && G() && this.i0 && (pa7.R4(pa7Var.k) || pa7Var.J3())) {
            V(pa7Var);
        }
        this.i0 = false;
    }

    public final boolean K(pa7 pa7Var) {
        boolean z;
        boolean z2;
        pa7 pa7Var2 = this.v0;
        if (pa7Var2 != null && pa7.B0(pa7Var2.k) == pa7.B0(pa7Var.k) && this.v0.f1() == pa7Var.f1()) {
            if (this.v0.T == 0) {
                z = true;
            } else {
                z = false;
            }
            if (pa7Var.T == 0) {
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

    public final void K0(File file, long j, byte[] bArr) {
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

    public final void L0(pa7 pa7Var, int[] iArr, boolean z, boolean z2, int i) {
        pa7 pa7Var2;
        if (this.F0 != null) {
            if (i != 4 && i != 1) {
                try {
                    this.K0.getWindow().addFlags(128);
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            } else {
                try {
                    this.K0.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
            }
            st6 st6Var = this.d1;
            if (i == 3) {
                this.G0 = true;
                pa7 pa7Var3 = this.v0;
                if (pa7Var3 != null && (pa7.L4(pa7Var3.k) || this.v0.h4())) {
                    bm.r(st6Var);
                    hf4.H(pa7Var.K1).b0(this.v0.F0(), true, false);
                }
                this.Q0 = true;
            } else if (i == 2) {
                if (z2 && (pa7Var2 = this.v0) != null) {
                    if (pa7.L4(pa7Var2.k) || this.v0.h4()) {
                        if (this.G0) {
                            st6Var.run();
                        } else {
                            bm.g3(st6Var, 1000L);
                        }
                    }
                }
            } else if (this.F0.c0() && i == 4) {
                pa7 pa7Var4 = this.v0;
                if (pa7Var4 != null && pa7.L4(pa7Var4.k) && !z && (iArr == null || iArr[0] < 4)) {
                    this.F0.o0(0L);
                    if (iArr != null) {
                        iArr[0] = iArr[0] + 1;
                    }
                } else if (!d0()) {
                    m(true, D(), true, false);
                }
            }
        }
    }

    public final File M(File file, File file2, TLRPC.TL_document tL_document) {
        if (file != null && file2 != null) {
            File A = hf4.A(1);
            File file3 = new File(A, System.currentTimeMillis() + "_" + hf4.s(null, tL_document));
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

    public final void N(final int i, final int i2, long j, long j2, bd7 bd7Var, pa7 pa7Var, pa7 pa7Var2, TL_stories.StoryItem storyItem, ada adaVar) {
        String absolutePath;
        if (this.f1 != null) {
            bm.f3(new Runnable(this) {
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
                            dv7.f(i4).k(159, Integer.valueOf(i3));
                            return;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            dv7.f(i4).k(159, Integer.valueOf(i3));
                            return;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            dv7.f(i4).k(159, Integer.valueOf(i3));
                            return;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            dv7.f(i4).k(158, Integer.valueOf(i3), Boolean.TRUE);
                            return;
                    }
                }
            });
            return;
        }
        l0(true);
        this.C1 = (byte) 0;
        TLRPC.TL_document tL_document = new TLRPC.TL_document();
        this.g1 = tL_document;
        this.h1 = i2;
        tL_document.file_reference = new byte[0];
        tL_document.dc_id = Integer.MIN_VALUE;
        tL_document.id = bna.p();
        this.g1.user_id = njc.h(i).e();
        TLRPC.TL_document tL_document2 = this.g1;
        tL_document2.mime_type = "audio/ogg";
        tL_document2.file_reference = new byte[0];
        bna.x();
        File A = hf4.A(1);
        this.k1 = new File(A, System.currentTimeMillis() + "_" + hf4.s(null, this.g1));
        hf4.A(4).mkdirs();
        if (o21.a) {
            mf4.b("start recording internal " + this.k1.getPath() + " " + this.k1.exists());
        }
        File file = this.k1;
        Set set = b80.a;
        if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
            b80.a.add(absolutePath);
        }
        try {
            if (startRecord(this.k1.getPath(), this.B1) == 0) {
                bm.f3(new Runnable(this) {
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
                                dv7.f(i4).k(159, Integer.valueOf(i3));
                                return;
                            case 1:
                                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                                mediaController.M1 = null;
                                dv7.f(i4).k(159, Integer.valueOf(i3));
                                return;
                            case 2:
                                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                                mediaController.M1 = null;
                                dv7.f(i4).k(159, Integer.valueOf(i3));
                                return;
                            default:
                                ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                                mediaController.M1 = null;
                                dv7.f(i4).k(158, Integer.valueOf(i3), Boolean.TRUE);
                                return;
                        }
                    }
                });
                if (o21.a) {
                    mf4.b("cant init encoder");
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
            this.q1 = bd7Var;
            if (pa7Var != null) {
                j3 = pa7.c2(this.i1, pa7Var.k, false, false);
            }
            this.o1 = j3;
            this.i1 = i;
            this.r1 = pa7Var2;
            this.s1 = pa7Var;
            this.t1 = storyItem;
            this.u1 = adaVar;
            this.z1.rewind();
            this.f1.startRecording();
            this.N1.b(this.P1);
            bm.f3(new Runnable(this) {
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
                            dv7.f(i4).k(159, Integer.valueOf(i3));
                            return;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            dv7.f(i4).k(159, Integer.valueOf(i3));
                            return;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            dv7.f(i4).k(159, Integer.valueOf(i3));
                            return;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            dv7.f(i4).k(158, Integer.valueOf(i3), Boolean.TRUE);
                            return;
                    }
                }
            });
        } catch (Exception e) {
            mf4.g(e, true);
            this.g1 = null;
            stopRecord();
            b80.b(this.k1);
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
                mf4.g(e2, true);
            }
            l0(false);
            bm.f3(new Runnable(this) {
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
                            dv7.f(i4).k(159, Integer.valueOf(i3));
                            return;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            dv7.f(i4).k(159, Integer.valueOf(i3));
                            return;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            dv7.f(i4).k(159, Integer.valueOf(i3));
                            return;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            dv7.f(i4).k(158, Integer.valueOf(i3), Boolean.TRUE);
                            return;
                    }
                }
            });
        }
    }

    public final void O(File file, File file2, final TLRPC.TL_document tL_document, final int i, final boolean z, final int i2, final boolean z2) {
        stopRecord();
        final File M = M(file, file2, tL_document);
        if (M == null) {
            if (o21.a) {
                mf4.b("stop recording recordingAudioFileToSend == null in queue");
                return;
            }
            return;
        }
        if (o21.a) {
            mf4.b("stop recording internal in queue " + M.exists() + " " + M.length());
        }
        bm.f3(new Runnable() {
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
                boolean z4 = o21.a;
                File file3 = M;
                if (z4) {
                    mf4.b("stop recording internal ".concat(file3.exists() + " " + file3.length() + "  recordTimeCount " + mediaController.l1 + " writedFrames" + mediaController.m1));
                }
                if (!file3.exists()) {
                    mf4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController.l1 + " writedFrames" + mediaController.m1), true);
                }
                dy6.d0(mediaController.i1).E1(mediaController.n1, mediaController.o1, null);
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
                        pa7 pa7Var = mediaController.r1;
                        pa7 pa7Var2 = mediaController.s1;
                        if (z2) {
                            i3 = Integer.MAX_VALUE;
                        } else {
                            i3 = 0;
                        }
                        c = 1;
                        b = 2;
                        z3 = false;
                        ofa f = ofa.f(tL_document2, null, absolutePath, j2, pa7Var, pa7Var2, null, null, null, null, z, i2, 0, i3, null, null, false);
                        f.R = mediaController.p1;
                        f.T = mediaController.q1;
                        f.H = mediaController.t1;
                        f.K = mediaController.u1;
                        f.Q = 0L;
                        qfa.B(mediaController.i1).q0(f);
                    } else {
                        c = 1;
                        b = 2;
                        z3 = false;
                    }
                    dv7 f2 = dv7.f(mediaController.i1);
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
                    f2.k(dv7.t2, objArr);
                } else {
                    z3 = false;
                    dv7.f(mediaController.i1).k(dv7.u2, Integer.valueOf(mediaController.h1), Boolean.FALSE, Integer.valueOf((int) j));
                    b80.b(file3);
                    file3.delete();
                }
                mediaController.b0(z3);
            }
        });
    }

    public final void P(boolean z) {
        stopRecord();
        TLRPC.TL_document tL_document = this.g1;
        File M = M(this.j1, this.k1, tL_document);
        if (tL_document != null && M != null) {
            bm.f3(new fh(this, M, z, tL_document, (byte) 24));
        }
    }

    public final void Q() {
        this.j1 = this.k1;
        File A = hf4.A(1);
        qt6 qt6Var = new qt6(A, System.currentTimeMillis() + "_" + hf4.s(null, this.g1), (byte) 1);
        this.k1 = qt6Var;
        if (startRecord(qt6Var.getPath(), this.B1) == 0) {
            bm.f3(new ys6(this, (byte) 6));
            if (o21.a) {
                mf4.b("cant resume audio encoder");
                return;
            }
            return;
        }
        bm.f3(new ys6(this, (byte) 7));
    }

    public final void S() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.S():void");
    }

    public final boolean U(pa7 pa7Var, boolean z) {
        if ((this.j0 != null || this.F0 != null) && pa7Var != null && this.v0 != null && K(pa7Var)) {
            D0();
            try {
                if (this.j0 != null) {
                    if (z && !fp.w() && !pa7.R4(this.v0.k) && this.v0.M0() * (1.0f - this.v0.b0) > 1.0d && LaunchActivity.G1) {
                        ValueAnimator valueAnimator = this.R1;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            this.R1.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        this.R1 = ofFloat;
                        ofFloat.addUpdateListener(this.S1);
                        this.R1.setDuration(300L);
                        this.R1.addListener(new cx4(this, (byte) 22));
                        this.R1.start();
                    } else {
                        this.j0.f0();
                    }
                } else {
                    doc docVar = this.F0;
                    if (docVar != null) {
                        docVar.f0();
                    }
                }
                this.h0 = true;
                dv7.f(this.v0.K1).k(dv7.i2, Integer.valueOf(this.v0.f1()));
                try {
                    fp.b(1);
                    if (!this.U1) {
                        if (jj2.r().u()) {
                            jj2.r().I(x());
                        }
                        fp.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                mf4.g(e2, true);
                this.h0 = false;
            }
        }
        return false;
    }

    public final boolean V(final defpackage.pa7 r44) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.V(pa7):boolean");
    }

    public final void W(int i) {
        int i2 = this.V0;
        if (i2 >= 0) {
            ArrayList arrayList = this.S0;
            if (i2 < arrayList.size()) {
                this.V0 = i;
                this.C0 = true;
                pa7 pa7Var = (pa7) arrayList.get(i);
                if (this.v0 != null && !K(pa7Var)) {
                    this.v0.H5();
                }
                V(pa7Var);
            }
        }
    }

    public final void X(boolean z) {
        ArrayList arrayList;
        boolean z2;
        int i;
        int i2;
        if (bna.I0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (z && (((i2 = bna.N0) == 2 || (i2 == 1 && arrayList.size() == 1)) && !this.W0)) {
            m(false, false, false, false);
            int i3 = this.V0;
            if (i3 >= 0 && i3 < arrayList.size()) {
                pa7 pa7Var = (pa7) arrayList.get(this.V0);
                pa7Var.b0 = 0.0f;
                pa7Var.i0 = 0;
                V(pa7Var);
                return;
            }
            return;
        }
        if (this.R0 != null) {
            if (!bna.J0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = bna.J0;
        }
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        if (I0(i, arrayList) && z && bna.N0 == 0 && !this.W0) {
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
                        mf4.g(e, true);
                    }
                    bm.r(this.d1);
                    hf4.H(this.v0.K1).b0(this.v0.F0(), true, false);
                } else {
                    return;
                }
            } else {
                fu6 fu6Var = this.x0;
                if (fu6Var != null) {
                    fu6Var.a();
                    this.x0 = null;
                }
                try {
                    this.j0.l0();
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
                this.j0 = null;
                nwb.N1(this.v0);
            }
            D0();
            this.h0 = true;
            pa7 pa7Var2 = this.v0;
            pa7Var2.b0 = 0.0f;
            pa7Var2.i0 = 0;
            dv7.f(pa7Var2.K1).k(dv7.g2, Integer.valueOf(this.v0.f1()), 0);
            dv7.f(this.v0.K1).k(dv7.i2, Integer.valueOf(this.v0.f1()));
            return;
        }
        int i4 = this.V0;
        if (i4 >= 0 && i4 < arrayList.size()) {
            pa7 pa7Var3 = this.v0;
            if (pa7Var3 != null) {
                pa7Var3.H5();
            }
            this.C0 = true;
            V((pa7) arrayList.get(this.V0));
        }
    }

    public final void Y() {
        ArrayList arrayList;
        int i;
        boolean z;
        int i2;
        if (bna.I0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (!arrayList.isEmpty() && (i = this.V0) >= 0 && i < arrayList.size()) {
            pa7 pa7Var = (pa7) arrayList.get(this.V0);
            if (pa7Var.i0 > 10) {
                k0(pa7Var, 0.0f);
                return;
            }
            if (this.R0 != null) {
                if (!bna.J0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = bna.J0;
            }
            if (z) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            I0(i2, arrayList);
            if (this.V0 < arrayList.size()) {
                this.C0 = true;
                V((pa7) arrayList.get(this.V0));
            }
        }
    }

    public final void Z(boolean z) {
        ada adaVar;
        long j;
        if (this.g1 != null) {
            H0(false);
        } else if (z) {
            int currentAccount = this.s.getCurrentAccount();
            long a = this.s.a();
            kw1 kw1Var = this.s;
            pa7 pa7Var = kw1Var.m4;
            int classGuid = kw1Var.getClassGuid();
            kw1 kw1Var2 = this.s;
            bd7 bd7Var = null;
            if (kw1Var2 != null) {
                adaVar = kw1Var2.X6();
            } else {
                adaVar = null;
            }
            kw1 kw1Var3 = this.s;
            if (kw1Var3 != null) {
                j = kw1Var3.j7();
            } else {
                j = 0;
            }
            kw1 kw1Var4 = this.s;
            if (kw1Var4 != null) {
                bd7Var = kw1Var4.y5;
            }
            B0(currentAccount, a, null, pa7Var, null, classGuid, false, adaVar, j, bd7Var);
        } else {
            F0(2, 0, false, false);
        }
    }

    public final boolean a0() {
        u30 u30Var = this.L1;
        if (u30Var != null) {
            File file = (File) u30Var.b;
            b80.b(file);
            file.delete();
            c0();
            return true;
        }
        c40 c40Var = this.G1;
        if (c40Var != null && c40Var.b()) {
            this.G1 = null;
            if (!c40Var.a()) {
                c40Var.b.o();
                c40Var.h = true;
            }
            c0();
            return true;
        }
        return false;
    }

    public final void b() {
        pa7 pa7Var;
        ArrayList arrayList = this.S0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            ArrayList arrayList3 = this.U0;
            arrayList3.clear();
            int i = this.V0;
            if (i >= 0 && i < arrayList.size()) {
                pa7Var = (pa7) arrayList.get(this.V0);
                arrayList2.remove(this.V0);
            } else {
                pa7Var = null;
            }
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                int nextInt = Utilities.b.nextInt(arrayList2.size());
                arrayList3.add((pa7) arrayList2.get(nextInt));
                arrayList2.remove(nextInt);
            }
            if (pa7Var != null) {
                arrayList3.add(pa7Var);
                this.V0 = arrayList3.size() - 1;
            }
        }
    }

    public final void b0(boolean z) {
        boolean z2 = this.W;
        i10 i10Var = this.a;
        if (z) {
            if (!z2 && bna.A0 && cx7.p0.requestAudioFocus(i10Var, 3, 2) == 1) {
                this.W = true;
            }
        } else if (z2) {
            cx7.p0.abandonAudioFocus(i10Var);
            this.W = false;
        }
    }

    public final boolean c() {
        pa7 pa7Var = this.v0;
        if (pa7Var != null) {
            if ((pa7Var.J3() || pa7.R4(this.v0.k) || this.v0.h4()) && !this.v0.S4() && !this.v0.g4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c0() {
        this.g1 = null;
        this.j1 = null;
        this.k1 = null;
        this.I1 = false;
        this.J1 = false;
        this.K1 = false;
        this.L1 = null;
        this.C1 = (byte) 0;
    }

    public final void d(pa7 pa7Var) {
        if (pa7Var != null && !this.c0.isEmpty()) {
            for (int i = 0; i < this.c0.size(); i++) {
                mu6 mu6Var = (mu6) this.c0.get(i);
                pa7 pa7Var2 = mu6Var.a;
                if (pa7Var2.T(pa7Var) && pa7Var2.K1 == pa7Var.K1) {
                    if (i == 0) {
                        synchronized (this.b) {
                            mu6Var.b.V = true;
                        }
                        return;
                    }
                    this.a0.remove((mu6) this.c0.remove(i));
                    f(true);
                    return;
                }
            }
        }
    }

    public final boolean d0() {
        ArrayList arrayList;
        int i;
        pa7 pa7Var;
        ku6 ku6Var = this.V1;
        if (ku6Var != null) {
            pa7 pa7Var2 = ku6Var.a;
            this.V1 = null;
            if (bna.I0) {
                arrayList = this.U0;
            } else {
                arrayList = this.S0;
            }
            if (arrayList != null && (i = this.V0) >= 0 && i < arrayList.size() && (pa7Var = (pa7) arrayList.get(this.V0)) != null && pa7.B0(pa7Var.k) == pa7.B0(pa7Var2.k) && pa7Var.f1() == pa7Var2.f1()) {
                this.C0 = false;
                float f = ku6Var.b;
                pa7Var.c0 = f;
                pa7Var.b0 = f;
                pa7Var.d0 = ku6Var.c;
                pa7Var.i0 = ku6Var.d;
                V(pa7Var);
                U(pa7Var, false);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        si7 si7Var;
        pa7 pa7Var;
        ArrayList arrayList;
        char c;
        int indexOf;
        int i3 = 0;
        if (i != dv7.a2 && i != dv7.T1) {
            if (i == dv7.v) {
                if (!((Boolean) objArr[2]).booleanValue()) {
                    long longValue = ((Long) objArr[1]).longValue();
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    pa7 pa7Var2 = this.v0;
                    if (pa7Var2 != null && longValue == pa7Var2.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(pa7Var2.f1()))) {
                        m(true, true, false, false);
                    }
                    ArrayList arrayList3 = this.f0;
                    if (arrayList3 != null && !arrayList3.isEmpty() && longValue == ((pa7) this.f0.get(0)).k.peer_id.channel_id) {
                        while (i3 < arrayList2.size()) {
                            Integer num = (Integer) arrayList2.get(i3);
                            pa7 pa7Var3 = (pa7) this.g0.get(num.intValue());
                            this.g0.remove(num.intValue());
                            if (pa7Var3 != null) {
                                this.f0.remove(pa7Var3);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == dv7.g0) {
                long longValue2 = ((Long) objArr[0]).longValue();
                pa7 pa7Var4 = this.v0;
                if (pa7Var4 != null && pa7.B0(pa7Var4.k) == longValue2) {
                    m(false, true, false, false);
                    return;
                }
                return;
            } else {
                int i4 = dv7.M0;
                int[] iArr = this.c1;
                HashMap hashMap = this.T0;
                ArrayList arrayList4 = this.S0;
                if (i == i4) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    long longValue4 = ((Long) objArr[3]).longValue();
                    pa7 pa7Var5 = this.v0;
                    if (pa7Var5 != null && pa7Var5.J3() && pa7.B0(this.v0.k) == longValue3 && this.b1 == longValue4 && !this.v0.r1) {
                        arrayList4.addAll(0, (ArrayList) objArr[1]);
                        arrayList4.addAll((ArrayList) objArr[2]);
                        int size = arrayList4.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            pa7 pa7Var6 = (pa7) arrayList4.get(i5);
                            hashMap.put(Integer.valueOf(pa7Var6.f1()), pa7Var6);
                            iArr[0] = Math.min(iArr[0], pa7Var6.f1());
                        }
                        x0();
                        if (bna.I0) {
                            b();
                        } else {
                            pa7 pa7Var7 = this.v0;
                            if (pa7Var7 != null && (indexOf = arrayList4.indexOf(pa7Var7)) >= 0) {
                                this.V0 = indexOf;
                            }
                        }
                        this.a1 = ConnectionsManager.generateClassGuid();
                        return;
                    }
                    return;
                }
                int i6 = dv7.X;
                int i7 = dv7.N0;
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
                            pa7 pa7Var8 = (pa7) arrayList5.get(i9);
                            if (!pa7Var8.S4() && !hashMap.containsKey(Integer.valueOf(pa7Var8.f1()))) {
                                i8++;
                                arrayList4.add(0, pa7Var8);
                                hashMap.put(Integer.valueOf(pa7Var8.f1()), pa7Var8);
                                iArr[c] = Math.min(iArr[c], pa7Var8.f1());
                            }
                        }
                        x0();
                        int indexOf2 = arrayList4.indexOf(this.v0);
                        if (indexOf2 >= 0) {
                            this.V0 = indexOf2;
                        }
                        this.Y0 = false;
                        if (bna.I0) {
                            b();
                        }
                        if (i8 != 0) {
                            dv7.f(this.v0.K1).k(i7, Integer.valueOf(i8));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    if (!((Boolean) objArr[2]).booleanValue() && (arrayList = this.f0) != null && !arrayList.isEmpty() && ((Long) objArr[0]).longValue() == pa7.B0(((pa7) this.f0.get(0)).k)) {
                        ArrayList arrayList6 = (ArrayList) objArr[1];
                        while (i3 < arrayList6.size()) {
                            pa7 pa7Var9 = (pa7) arrayList6.get(i3);
                            if ((pa7.R4(pa7Var9.k) || pa7Var9.h4()) && !pa7Var9.S4() && !pa7Var9.g4() && (!this.e0 || (pa7Var9.k.media_unread && !pa7Var9.O3()))) {
                                this.f0.add(pa7Var9);
                                this.g0.put(pa7Var9.f1(), pa7Var9);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                } else if (i == dv7.M4) {
                    doc docVar = (doc) objArr[0];
                    if (this.F0 != docVar && this.j0 != docVar) {
                        pa7 pa7Var10 = this.v0;
                        if (pa7Var10 != null && H(pa7Var10) && !G() && (pa7Var10.J3() || pa7.R4(pa7Var10.k))) {
                            this.i0 = true;
                        }
                        U(pa7Var10, true);
                        return;
                    }
                    return;
                } else if (i == dv7.X3 && (si7Var = this.R0) != null && objArr[0] == si7Var) {
                    int size2 = si7Var.c.size() - arrayList4.size();
                    arrayList4.clear();
                    arrayList4.addAll(this.R0.c);
                    x0();
                    if (bna.I0) {
                        b();
                    } else {
                        pa7 pa7Var11 = this.v0;
                        if (pa7Var11 != null) {
                            int indexOf3 = arrayList4.indexOf(pa7Var11);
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
                                    V((pa7) arrayList4.get(0));
                                }
                            }
                        }
                    }
                    if (size2 != 0 && (pa7Var = this.v0) != null) {
                        dv7.f(pa7Var.K1).k(i7, Integer.valueOf(size2));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
        }
        String str = (String) objArr[0];
        pa7 pa7Var12 = this.v0;
        if (pa7Var12 != null && pa7Var12.K1 == i2 && hf4.s(null, pa7Var12.F0()).equals(str)) {
            if (this.B0) {
                this.C0 = true;
                V(this.v0);
            } else if (this.E0 == null) {
                try {
                    hf4.H(njc.t0);
                    this.E0 = p10.a(hf4.O(this.v0.k, false, true));
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
        }
    }

    public final void e(pa7 pa7Var) {
        byte b;
        int i;
        int requestAudioFocus;
        if (!pa7.R4(pa7Var.k) && !pa7Var.h4()) {
            b = 1;
        } else if (this.M) {
            b = 3;
        } else {
            b = 2;
        }
        if (this.V != b) {
            this.V = b;
            if (b == 3) {
                requestAudioFocus = cx7.p0.requestAudioFocus(this, 0, 1);
            } else {
                AudioManager audioManager = cx7.p0;
                if (b == 2 && !bna.B0) {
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

    public final void e0() {
        pa7 pa7Var;
        doc docVar = this.j0;
        if (docVar != null && (pa7Var = this.v0) != null && !this.h0) {
            if (docVar.d != null && docVar.M == 2) {
                m(false, false, false, false);
                V(pa7Var);
                return;
            }
            docVar.g0();
        }
    }

    public final void f(boolean z) {
        mu6 mu6Var;
        if (!this.a0.isEmpty()) {
            mu6Var = (mu6) this.a0.get(0);
            this.b0 = mu6Var;
        } else {
            mu6Var = null;
            this.b0 = null;
        }
        if (mu6Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, VideoEncodingService.class));
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            } else if (z) {
                mu6 mu6Var2 = z().b0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != mu6Var2) {
                    if (mu6Var2 != null) {
                        videoEncodingService.a(mu6Var2);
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
        ws3 q = ws3.q(i);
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
        if (bna.I0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (arrayList != null && arrayList.size() >= 2) {
            if (this.R0 != null) {
                if (!bna.J0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = bna.J0;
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
                pa7 pa7Var = (pa7) arrayList.get(i2);
                File file = null;
                if (!TextUtils.isEmpty(pa7Var.k.attachPath)) {
                    File file2 = new File(pa7Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    hf4.H(i);
                    O = hf4.O(pa7Var.k, false, true);
                }
                O.exists();
                if (O != file && !O.exists() && pa7Var.J3()) {
                    hf4 H = hf4.H(i);
                    TLRPC.Document F0 = pa7Var.F0();
                    if (!pa7.S5(pa7Var.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, pa7Var, 0, i3);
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
                pa7 pa7Var = (pa7) this.f0.get(1);
                String str = pa7Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(pa7Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    hf4.H(i);
                    O = hf4.O(pa7Var.k, false, true);
                }
                O.exists();
                if (O != file && !O.exists()) {
                    hf4 H = hf4.H(i);
                    TLRPC.Document F0 = pa7Var.F0();
                    if (!pa7.S5(pa7Var.k)) {
                        i2 = 0;
                    }
                    H.Z(F0, pa7Var, 0, i2);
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

    public final void j(boolean z) {
        File file;
        File file2;
        boolean z2;
        File file3;
        c40 c40Var;
        c40 c40Var2;
        if (this.I1) {
            ct6 ct6Var = this.H1;
            if (ct6Var != null) {
                bm.r(ct6Var);
                this.H1 = null;
            }
            if (!z && (c40Var2 = this.G1) != null) {
                z2 = c40Var2.a();
            } else {
                z2 = false;
            }
            if (!z2 && (c40Var = this.G1) != null) {
                c40Var.g = false;
                c40Var.b.b();
            }
            if (z2 && (file3 = this.k1) != null) {
                b80.b(file3);
            }
            u(!z);
            return;
        }
        this.g1 = null;
        b80.b(this.k1);
        if (z && (file2 = this.k1) != null) {
            try {
                file2.delete();
            } catch (Exception e) {
                mf4.g(e, true);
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

    public final boolean j0(pa7 pa7Var, boolean z, boolean z2, boolean z3) {
        gnc gncVar;
        if (pa7Var != null) {
            gncVar = pa7Var.r0;
        } else {
            gncVar = null;
        }
        if (pa7Var != null && gncVar != null) {
            ArrayList arrayList = this.c0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(pa7Var.k.attachPath).delete();
                }
            }
            ?? obj = new Object();
            obj.a = pa7Var;
            obj.c = pa7Var.K1;
            obj.b = gncVar;
            obj.d = z3;
            arrayList.add(obj);
            if (z2) {
                this.a0.add(obj);
                f(false);
            }
            if (arrayList.size() == 1) {
                C0();
            }
            return true;
        }
        return false;
    }

    public final void k() {
        m(true, true, false, false);
        this.E0 = null;
        this.C0 = false;
        for (int i = 0; i < 4; i++) {
            ws3 q = ws3.q(i);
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

    public final void k0(pa7 pa7Var, float f) {
        pa7 pa7Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && pa7Var != null && pa7Var2 != null && K(pa7Var)) {
            try {
                doc docVar = this.j0;
                if (docVar != null) {
                    long U = docVar.U();
                    if (U == -9223372036854775807L) {
                        this.u0 = f;
                    } else {
                        pa7Var2.b0 = f;
                        long j = (int) (((float) U) * f);
                        this.j0.p0(j, false);
                        pa7Var2.e0 = j;
                        if (!this.U1) {
                            fp.x(j);
                        }
                    }
                } else {
                    doc docVar2 = this.F0;
                    if (docVar2 != null) {
                        docVar2.o0(((float) docVar2.U()) * f);
                        if (!this.U1) {
                            fp.x(((float) this.F0.U()) * f);
                        }
                    }
                }
                dv7.f(pa7Var.K1).k(dv7.k2, Integer.valueOf(pa7Var2.f1()), Float.valueOf(f));
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    public final void l(boolean z, boolean z2) {
        m(z, z2, false, false);
    }

    public final void m(boolean r20, boolean r21, boolean r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.m(boolean, boolean, boolean, boolean):void");
    }

    public final void m0(boolean z) {
        Bitmap bitmap;
        boolean z2;
        if (this.M0 != null && this.F0 != null) {
            gw9 gw9Var = this.I0;
            if (z) {
                if (gw9Var != null) {
                    bitmap = gw9Var.a.d();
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
                        this.M0.addView(this.J0, k1f.c(-1.0f, -1));
                    }
                    o();
                    return;
                }
                return;
            }
            if (gw9Var == null) {
                w0(w());
            }
            if (this.I0 != null && this.M0.getParent() != null) {
                E();
                this.O0.removeView(this.M0);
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

    public final void n0(int i) {
        boolean z = bna.I0;
        if (i == 2) {
            bna.I0 = true;
            bna.J0 = false;
        } else if (i == 1) {
            bna.J0 = true;
            bna.I0 = false;
        } else {
            bna.J0 = false;
            bna.I0 = false;
        }
        MediaController z2 = z();
        pa7 pa7Var = z2.v0;
        if (pa7Var != null && pa7Var.J3()) {
            z2.g(z2.v0.K1);
        }
        SharedPreferences.Editor edit = xi7.e1().edit();
        edit.putBoolean("shuffleMusic", bna.I0);
        edit.putBoolean("playOrderReversed", bna.J0);
        edit.apply();
        boolean z3 = bna.I0;
        if (z != z3) {
            if (z3) {
                b();
                return;
            }
            pa7 pa7Var2 = this.v0;
            if (pa7Var2 != null) {
                int indexOf = this.S0.indexOf(pa7Var2);
                this.V0 = indexOf;
                if (indexOf == -1) {
                    n();
                    m(true, true, false, false);
                }
            }
        }
    }

    public final void o() {
        gw9 gw9Var = this.I0;
        if (gw9Var != null) {
            this.I0 = null;
            gw9Var.a();
        }
    }

    public final void o0(boolean z, float f) {
        String str;
        float f2;
        String str2;
        if (z) {
            if (this.r0 >= 6.0f && f == 1.0f && this.v0 != null) {
                this.j0.f0();
                pa7 pa7Var = this.v0;
                bm.g3(new bu(this, pa7Var, pa7Var.b0, (byte) 1), 50L);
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
        doc docVar = this.j0;
        if (docVar != null) {
            docVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            doc docVar2 = this.F0;
            if (docVar2 != null) {
                docVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor edit = xi7.e1().edit();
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
        dv7.e().k(dv7.O4, new Object[0]);
        if (!this.U1) {
            fp.B(f);
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
        bm.f3(new v23(this, i, (byte) 22));
    }

    @Override
    public final void onSensorChanged(android.hardware.SensorEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.onSensorChanged(android.hardware.SensorEvent):void");
    }

    public final void p(u30 u30Var) {
        byte[] bArr;
        TLRPC.TL_document tL_document;
        int i;
        File file = (File) u30Var.b;
        this.k1 = file;
        long j = u30Var.a;
        this.l1 = j;
        byte[] bArr2 = (byte[]) u30Var.c;
        String str = null;
        if (bArr2 == null) {
            bArr = null;
        } else {
            bArr = (byte[]) bArr2.clone();
        }
        K0(file, j, bArr);
        if (this.C1 == 3) {
            this.L1 = u30Var;
            c40 c40Var = this.G1;
            if (c40Var != null) {
                c40Var.b.o();
                c40Var.h = true;
                this.G1 = null;
            }
            b0(false);
            l0(false);
            return;
        }
        dy6.d0(this.i1).E1(this.n1, this.o1, null);
        if (this.C1 == 1) {
            TLRPC.TL_document tL_document2 = this.g1;
            String absolutePath = file.getAbsolutePath();
            long j2 = this.n1;
            pa7 pa7Var = this.r1;
            pa7 pa7Var2 = this.s1;
            boolean z = this.D1;
            int i2 = this.E1;
            if (this.F1) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            ofa f = ofa.f(tL_document2, null, absolutePath, j2, pa7Var, pa7Var2, null, null, null, null, z, i2, 0, i, null, null, false);
            f.R = this.p1;
            f.T = this.q1;
            f.H = this.t1;
            f.K = this.u1;
            f.Q = 0L;
            qfa.B(this.i1).q0(f);
        }
        dv7 f2 = dv7.f(this.i1);
        Integer valueOf = Integer.valueOf(this.h1);
        if (this.C1 == 2) {
            TLRPC.TL_document tL_document3 = this.g1;
            str = file.getAbsolutePath();
            tL_document = tL_document3;
        } else {
            tL_document = null;
        }
        f2.k(dv7.t2, valueOf, tL_document, str);
        u(true);
    }

    public final void p0() {
        float f;
        try {
            if (this.Y != 1) {
                f = 1.0f;
            } else {
                f = 0.2f;
            }
            doc docVar = this.j0;
            float f2 = 0.0f;
            if (docVar != null) {
                if (!fp.w()) {
                    f2 = f * this.Q1;
                }
                docVar.A0(f2);
                return;
            }
            doc docVar2 = this.F0;
            if (docVar2 != null) {
                if (fp.w()) {
                    f = 0.0f;
                }
                docVar2.A0(f);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final boolean q0(ArrayList arrayList, pa7 pa7Var, long j, boolean z, iu6 iu6Var, long j2) {
        HashMap hashMap;
        pa7 pa7Var2 = this.v0;
        ArrayList arrayList2 = this.S0;
        if (pa7Var2 == pa7Var) {
            int indexOf = arrayList2.indexOf(pa7Var);
            if (indexOf >= 0) {
                this.V0 = indexOf;
            }
            return V(pa7Var);
        }
        this.W0 = !z;
        this.Z0 = j;
        this.C0 = !arrayList2.isEmpty();
        n();
        this.D0 = iu6Var;
        this.b1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && gi3.B(pa7.B0(((pa7) arrayList.get(0)).k))) {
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
            pa7 pa7Var3 = (pa7) arrayList.get(size);
            if (pa7Var3.J3()) {
                int f1 = pa7Var3.f1();
                if (f1 > 0 || z2) {
                    i = Math.min(i, f1);
                    i2 = Math.max(i2, f1);
                }
                arrayList2.add(pa7Var3);
                hashMap.put(Integer.valueOf(f1), pa7Var3);
            }
            size--;
        }
        x0();
        int indexOf2 = arrayList2.indexOf(pa7Var);
        this.V0 = indexOf2;
        if (indexOf2 == -1) {
            n();
            this.V0 = arrayList2.size();
            arrayList2.add(pa7Var);
            hashMap.put(Integer.valueOf(pa7Var.f1()), pa7Var);
        }
        if (pa7Var.J3() && !pa7Var.r1) {
            if (bna.I0) {
                b();
            }
            if (z) {
                if (this.D0 == null) {
                    final dy6 d0 = dy6.d0(pa7Var.K1);
                    final long B0 = pa7.B0(pa7Var.k);
                    final long j3 = this.b1;
                    final long j4 = i;
                    final long j5 = i2;
                    d0.getMessagesStorage().a.b(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.jx6.run():void");
                        }
                    });
                } else {
                    this.a1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return V(pa7Var);
    }

    public final void r0(boolean z) {
        gp4 gp4Var;
        float f;
        float f2;
        gw9 gw9Var = this.I0;
        if (gw9Var != null && (gp4Var = gw9Var.a.e) != null && gp4Var.P != z && gp4Var.j != null) {
            gp4Var.P = z;
            if (z) {
                gp4Var.d();
            }
            AnimatorSet animatorSet = gp4Var.Q;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            gp4Var.Q = animatorSet2;
            animatorSet2.setDuration(150L);
            gp4Var.Q.setInterpolator(t63.f);
            AnimatorSet animatorSet3 = gp4Var.Q;
            fp4 fp4Var = gp4Var.j;
            Property property = View.ALPHA;
            float f3 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fp4Var, property, f);
            fp4 fp4Var2 = gp4Var.j;
            Property property2 = View.SCALE_X;
            if (z) {
                f2 = 0.8f;
            } else {
                f2 = 1.0f;
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fp4Var2, property2, f2);
            fp4 fp4Var3 = gp4Var.j;
            Property property3 = View.SCALE_Y;
            if (z) {
                f3 = 0.8f;
            }
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(fp4Var3, property3, f3));
            gp4Var.Q.start();
        }
    }

    public final void s0(TextureView textureView, gy gyVar, FrameLayout frameLayout, boolean z) {
        boolean z2;
        if (textureView != null) {
            if (!z && this.H0 == textureView) {
                if (this.F0 != null && this.I0 == null) {
                    w0(w());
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

    public final void t0() {
        this.M = true;
        AudioManager audioManager = cx7.p0;
        audioManager.setBluetoothScoOn(false);
        audioManager.setSpeakerphoneOn(false);
    }

    public final void u(boolean z) {
        File file;
        b0(false);
        l0(false);
        c40 c40Var = this.G1;
        if (c40Var != null) {
            c40Var.b.o();
            c40Var.h = true;
            this.G1 = null;
        }
        if (!z && (file = this.k1) != null) {
            b80.b(file);
            this.k1.delete();
        }
        c0();
        this.y0 = false;
        this.r = false;
        this.P = false;
    }

    public final void u0(ArrayList arrayList, boolean z) {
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
                pa7 pa7Var = (pa7) this.f0.get(i);
                this.g0.put(pa7Var.f1(), pa7Var);
            }
        }
    }

    public final Bitmap w() {
        gy gyVar;
        if (this.H0 != null && (gyVar = this.M0) != null && gyVar.getParent() != null && this.H0.isAvailable()) {
            try {
                return this.H0.getBitmap();
            } catch (Throwable th) {
                mf4.g(th, true);
            }
        }
        return null;
    }

    public final void w0(Bitmap bitmap) {
        if (this.F0 != null) {
            gw9 gw9Var = this.I0;
            if (gw9Var == null) {
                if (this.K0 == null) {
                    return;
                }
                gw9 gw9Var2 = new gw9();
                this.I0 = gw9Var2;
                try {
                    gw9Var2.b = gw9Var2.a.i(this.K0, bitmap, true);
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                if (gw9Var2.b == null) {
                    this.I0 = null;
                    gw9Var2.a();
                    return;
                }
            } else {
                gw9Var.a.e();
            }
            E();
            this.F0.z0(this.I0.b);
        }
    }

    public final defpackage.oj2 x() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.x():oj2");
    }

    public final void x0() {
        Collections.sort(this.S0, new we6((byte) 4));
    }

    public final void y0(boolean z) {
        boolean z2;
        pa7 pa7Var = this.v0;
        if (pa7Var != null) {
            int i = 0;
            dv7.f(pa7Var.K1).k(dv7.v2, Boolean.valueOf(this.M));
            doc docVar = this.F0;
            if (docVar != null) {
                if (!this.M) {
                    i = 3;
                }
                docVar.w0(i);
                if (!z) {
                    if (this.F0.S() < 1000) {
                        this.F0.o0(0L);
                    }
                    this.F0.g0();
                    return;
                }
                U(this.v0, true);
                return;
            }
            doc docVar2 = this.j0;
            if (docVar2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            pa7 pa7Var2 = this.v0;
            float f = pa7Var2.b0;
            int i2 = pa7Var2.j0;
            if (!z && docVar2 != null && docVar2.c0() && i2 * f <= 1.0f) {
                pa7Var2.b0 = 0.0f;
            } else {
                pa7Var2.b0 = f;
            }
            m(false, true, false, false);
            V(pa7Var2);
            if (z) {
                if (z2) {
                    bm.g3(new qn6(this, pa7Var2, (byte) 6), 100L);
                } else {
                    U(pa7Var2, true);
                }
            }
        }
    }

    public final void z0(pa7 pa7Var) {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
            pa7Var.T0();
            Timer timer2 = new Timer();
            this.z0 = timer2;
            timer2.schedule(new p03(this, pa7Var, (byte) 2), 0L, 17L);
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
