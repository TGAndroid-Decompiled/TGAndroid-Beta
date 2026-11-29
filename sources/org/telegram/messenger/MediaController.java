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
public class MediaController implements AudioManager.OnAudioFocusChangeListener, kp7, SensorEventListener {
    public static final ConcurrentHashMap W1 = new ConcurrentHashMap();
    public static volatile MediaController X1;
    public static long Y1;
    public static boolean Z1;
    public boolean B0;
    public boolean C0;
    public byte C1;
    public mq6 D0;
    public boolean D1;
    public byte E;
    public g10 E0;
    public int E1;
    public int F;
    public mic F0;
    public boolean F1;
    public int G;
    public boolean G0;
    public u30 G1;
    public long H;
    public TextureView H0;
    public fp6 H1;
    public cr9 I0;
    public boolean I1;
    public boolean J;
    public ImageView J0;
    public boolean J1;
    public boolean K;
    public LaunchActivity K0;
    public boolean K1;
    public ViewGroup L0;
    public m30 L1;
    public boolean M;
    public jy M0;
    public dp6 M1;
    public boolean N;
    public boolean N0;
    public final aq3 N1;
    public boolean O;
    public FrameLayout O0;
    public final aq3 O1;
    public boolean P;
    public float P0;
    public boolean Q;
    public boolean Q0;
    public float Q1;
    public float R;
    public te7 R0;
    public ValueAnimator R1;
    public sw T1;
    public boolean U1;
    public byte V;
    public int V0;
    public oq6 V1;
    public boolean W;
    public boolean W0;
    public boolean X;
    public boolean Y0;
    public boolean Z;
    public long Z0;
    public int a1;
    public qq6 b0;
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
    public e97 q1;
    public boolean r;
    public s67 r1;
    public zv1 s;
    public s67 s1;
    public TL_stories.StoryItem t1;
    public float u0;
    public u7a u1;
    public s67 v0;
    public boolean w;
    public s67 w0;
    public long w1;
    public long x;
    public jq6 x0;
    public int y;
    public boolean y0;
    public final ByteBuffer z1;
    public final z00 a = new z00(this, (byte) 1);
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
    public mic j0 = null;
    public mic k0 = null;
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
    public final wp6 d1 = new wp6(this);
    public int h1 = -1;
    public short[] v1 = new short[1024];
    public final Object x1 = new Object();
    public final ArrayList y1 = new ArrayList();
    public int A1 = 1280;
    public char B1 = 48000;
    public final e14 P1 = new e14(this, (byte) 24);
    public final cf0 S1 = new cf0(this, (byte) 8);

    public MediaController() {
        aq3 aq3Var = new aq3("recordQueue");
        this.N1 = aq3Var;
        aq3Var.setPriority(10);
        aq3 aq3Var2 = new aq3("fileEncodingQueue");
        this.O1 = aq3Var2;
        aq3Var2.setPriority(10);
        aq3Var.c(new bp6(this, (byte) 0));
        Utilities.e.c(new bp6(this, (byte) 1));
        this.z1 = ByteBuffer.allocateDirect(1920);
        hm.c3(new bp6(this, (byte) 2));
    }

    public static int C(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            fd4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            fd4.g(th, true);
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
                                fd4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                fd4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    fd4.g(e4, true);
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
                                    fd4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                fd4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    fd4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void M0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = um8.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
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
            et3.d(mk9.k(length, "XMP segment too large: "));
        }
    }

    public static void R() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            hm.c3(new qi6((byte) 2));
        } else {
            rv4.a().b(0);
        }
    }

    public static int T(int r5, int r6, int r7, int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.T(int, int, int, int, int):int");
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static void f0(String str, String str2, Context context, rfc rfcVar) {
        ie ieVar;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && context != null) {
            File file = new File(str);
            File file2 = new File(str2);
            if (file.exists() && file2.exists()) {
                if (!hm.G1(Uri.fromFile(file), 0) && !hm.G1(Uri.fromFile(file2), 0)) {
                    boolean[] zArr = {false};
                    boolean[] zArr2 = new boolean[1];
                    try {
                        ie ieVar2 = new ie(2, null, context);
                        ieVar2.m(nd6.M0(2131748501, null));
                        ieVar2.setCanceledOnTouchOutside(false);
                        ieVar2.setCancelable(true);
                        ieVar2.setOnCancelListener(new ap1(zArr, (byte) 3));
                        hm.d3(new hp6(zArr2, ieVar2, (byte) 1), 250L);
                        ieVar = ieVar2;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        ieVar = null;
                    }
                    new Thread(new cb7(file, file2, zArr, rfcVar, ieVar, zArr2)).start();
                    return;
                }
                return;
            }
            g0(str, context, 0, null, null, rfcVar);
        }
    }

    public static void g0(java.lang.String r12, android.content.Context r13, int r14, java.lang.String r15, java.lang.String r16, defpackage.rfc r17) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.g0(java.lang.String, android.content.Context, int, java.lang.String, java.lang.String, rfc):void");
    }

    public static native byte[] getWaveform(String str);

    public static Uri h0(int i, File file, String str) {
        Uri contentUri;
        try {
            ContentValues contentValues = new ContentValues();
            String D = ad4.D(file);
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(D);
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
                    str = hm.p0(0, D);
                }
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", mimeTypeFromExtension);
            } else if (i == 1) {
                if (str == null) {
                    str = hm.p0(1, D);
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
                hm.D(fileInputStream, a.b.getContentResolver().openOutputStream(insert));
                fileInputStream.close();
            }
            return insert;
        } catch (Exception e) {
            fd4.g(e, true);
            return null;
        }
    }

    public static void i0(Context context, k5 k5Var, ArrayList arrayList, hh7 hh7Var) {
        f73 f73Var;
        if (arrayList.isEmpty()) {
            return;
        }
        ?? obj = new Object();
        obj.d = new HashMap();
        obj.a = k5Var;
        obj.c = arrayList;
        obj.s = hh7Var;
        obj.w = ((s67) arrayList.get(0)).I3();
        int i = k5Var.a;
        op7.f(i).a(obj, op7.Y1);
        op7.f(i).a(obj, op7.X1);
        op7.f(i).a(obj, op7.Z1);
        if (PhotoViewer.r0().V0()) {
            f73Var = new f73();
        } else {
            f73Var = null;
        }
        ie ieVar = new ie(2, f73Var, context);
        obj.b = ieVar;
        ieVar.m(nd6.M0(2131748501, null));
        ieVar.setCancelable(true);
        ieVar.I = true;
        ieVar.setOnCancelListener(new dt0(obj, (byte) 12));
        hm.d3(new gq6(obj, (byte) 1), 250L);
        new Thread(new gq6(obj, (byte) 2)).start();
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
            File f1 = hm.f1();
            f1.mkdirs();
            if (hm.G1(Uri.fromFile(f1), 0)) {
                return null;
            }
            int i = 0;
            do {
                File f12 = hm.f1();
                if (i == 0) {
                    file = new File(f12, str);
                } else {
                    if (str.lastIndexOf(".") > 0) {
                        file = new File(f12, str.substring(0, lastIndexOf) + " (" + i + ")" + str.substring(lastIndexOf));
                    } else {
                        file = new File(f12, str + " (" + i + ")");
                    }
                }
                i++;
            } while (file.exists());
            return file;
        } catch (Exception e) {
            fd4.g(e, true);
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
            for (AudioDeviceInfo audioDeviceInfo : nr7.p0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            fd4.g(e, true);
            return false;
        }
    }

    public static boolean v0(int i) {
        in0 in0Var = zkd.b;
        in0Var.a();
        if (in0Var.d) {
            in0Var.a();
            return in0Var.e;
        } else if (!ye7.t1(i).m4.s0.f) {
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

    public final void A0(zv1 zv1Var) {
        if (zv1Var != null) {
            if ((this.f != null || this.n != null) && this.e != null) {
                if (!rha.k(false)) {
                    s67 s67Var = this.v0;
                    if (s67Var != null) {
                        if (!s67.Q4(s67Var.k) && !this.v0.g4()) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.s = zv1Var;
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
                    Utilities.e.c(new bp6(this, (byte) 4));
                    this.Q = true;
                }
            }
        }
    }

    public final long B(s67 s67Var) {
        s67 s67Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && s67Var != null && s67Var2 != null && K(s67Var)) {
            try {
                mic micVar = this.j0;
                if (micVar != null) {
                    return micVar.S();
                }
                mic micVar2 = this.F0;
                if (micVar2 != null) {
                    return micVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void B0(int i, long j, s67 s67Var, s67 s67Var2, TL_stories.StoryItem storyItem, int i2, boolean z, u7a u7aVar, long j2, e97 e97Var) {
        boolean z2;
        long j3;
        long b2;
        long j4;
        s67 s67Var3 = this.v0;
        if (s67Var3 != null && H(s67Var3) && !G()) {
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
            hm.c3(new fu2(i, i2, (byte) 5));
        } else if (v0(i)) {
            this.I1 = true;
            this.J1 = false;
            this.K1 = false;
            this.i1 = i;
            this.h1 = i2;
            this.n1 = j;
            this.p1 = j2;
            this.q1 = e97Var;
            if (s67Var2 == null) {
                b2 = 0;
            } else {
                b2 = s67.b2(i, s67Var2.k, false, false);
            }
            this.o1 = b2;
            this.r1 = s67Var;
            this.s1 = s67Var2;
            this.t1 = storyItem;
            this.u1 = u7aVar;
            this.j1 = null;
            this.k1 = null;
            this.l1 = 0L;
            this.m1 = 0;
            this.w1 = 0L;
            this.C1 = (byte) 0;
            fp6 fp6Var = new fp6(this, i, j, i2, (byte) 0);
            this.H1 = fp6Var;
            if (z2) {
                j4 = 500;
            } else {
                j4 = 50;
            }
            hm.d3(fp6Var, j4);
        } else {
            if (f21.a) {
                fd4.b("AudioRecorder legacy selected: account=" + i + ", dialog=" + j + ", guid=" + i2);
            }
            dp6 dp6Var = new dp6(this, i, i2, j, j2, e97Var, s67Var2, s67Var, storyItem, u7aVar);
            this.M1 = dp6Var;
            if (z2) {
                j3 = 500;
            } else {
                j3 = 50;
            }
            this.N1.d(dp6Var, j3);
        }
    }

    public final void C0() {
        if (!this.c0.isEmpty()) {
            qq6 qq6Var = (qq6) this.c0.get(0);
            qhc qhcVar = qq6Var.b;
            synchronized (this.b) {
                if (qhcVar != null) {
                    qhcVar.V = false;
                }
            }
            new Thread(new z76(qq6Var, (byte) 19)).start();
        }
    }

    public final boolean D() {
        ArrayList arrayList;
        s67 s67Var = this.v0;
        if (s67Var == null || ((!s67.Q4(s67Var.k) && !this.v0.g4()) || (arrayList = this.f0) == null || arrayList.size() <= 1 || !this.f0.contains(this.v0) || this.f0.indexOf(this.v0) >= this.f0.size() - 1)) {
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
                    fd4.g(e, true);
                }
            }
        }
    }

    public final void E() {
        ImageView imageView = this.J0;
        if (imageView != null) {
            hm.B2(imageView);
            this.J0.setImageDrawable(null);
            this.J0 = null;
        }
    }

    public final void E0(zv1 zv1Var, boolean z, boolean z2) {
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
            if ((this.f != null || this.n != null) && this.e != null && this.s == zv1Var) {
                this.s = null;
                this.Q = false;
                this.w = false;
                this.J = false;
                this.r = false;
                this.M = false;
                Utilities.e.c(new bp6(this, (byte) 3));
                PowerManager.WakeLock wakeLock = this.d;
                if (wakeLock != null && wakeLock.isHeld()) {
                    this.d.release();
                }
            }
        }
    }

    public final void F0(final int i, final int i2, final boolean z, final boolean z2) {
        u30 u30Var;
        if (this.I1) {
            m30 m30Var = this.L1;
            if (m30Var != null) {
                this.L1 = null;
                if (i == 0) {
                    u(false);
                    return;
                }
                this.C1 = i;
                this.D1 = z;
                this.E1 = i2;
                this.F1 = z2;
                p(m30Var);
                return;
            } else if (this.J1) {
                if (this.C1 == 3) {
                    this.C1 = i;
                    this.D1 = z;
                    this.E1 = i2;
                    this.F1 = z2;
                    if (i == 0) {
                        u30 u30Var2 = this.G1;
                        if (u30Var2 != null) {
                            u30Var2.g = false;
                            u30Var2.b.b();
                        }
                        u(false);
                        return;
                    }
                    return;
                }
                return;
            } else if (i == 2 && (u30Var = this.G1) != null && u30Var.b()) {
                this.y0 = false;
                this.r = false;
                this.P = false;
                return;
            } else {
                fp6 fp6Var = this.H1;
                if (fp6Var != null) {
                    hm.r(fp6Var);
                    this.H1 = null;
                }
                this.J1 = true;
                this.C1 = i;
                this.D1 = z;
                this.E1 = i2;
                this.F1 = z2;
                u30 u30Var3 = this.G1;
                if (u30Var3 == null) {
                    u(false);
                } else {
                    h40 h40Var = u30Var3.b;
                    if (i == 0) {
                        u30Var3.g = false;
                        h40Var.b();
                        u(false);
                    } else {
                        u30Var3.g = true;
                        h40Var.getClass();
                        h40.q();
                        int i3 = h40Var.e().a;
                        if (u30Var3.g && (i3 == 3 || i3 == 5)) {
                            u30Var3.g = false;
                            h40Var.h();
                        }
                    }
                }
                try {
                    this.L0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                final int i4 = this.i1;
                final int i5 = this.h1;
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        int i6;
                        ConcurrentHashMap concurrentHashMap = MediaController.W1;
                        op7 f = op7.f(i4);
                        Integer valueOf = Integer.valueOf(i5);
                        if (i == 2) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        f.k(op7.n2, valueOf, Integer.valueOf(i6));
                    }
                });
                return;
            }
        }
        dp6 dp6Var = this.M1;
        aq3 aq3Var = this.N1;
        if (dp6Var != null) {
            aq3Var.a(dp6Var);
            this.M1 = null;
        }
        aq3Var.c(new Runnable() {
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
                    fd4.g(e, true);
                    if (mediaController.k1 != null) {
                        if (f21.a) {
                            fd4.d("delete voice file");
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
                hm.c3(new jx1(mediaController, b2, (byte) 4));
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
        final MediaController mediaController;
        final File file;
        if (i != 0 && (file = this.k1) != null) {
            final TLRPC.TL_document tL_document = this.g1;
            final File file2 = this.j1;
            if (f21.a) {
                fd4.b("stop recording internal filename " + this.k1.getPath());
            }
            mediaController = this;
            mediaController.O1.c(new Runnable() {
                @Override
                public final void run() {
                    ConcurrentHashMap concurrentHashMap = MediaController.W1;
                    MediaController.this.O(file2, file, tL_document, i, z, i2, z2);
                }
            });
        } else {
            mediaController = this;
            t70.b(mediaController.k1);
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
            fd4.g(e, true);
        }
        mediaController.g1 = null;
        mediaController.j1 = null;
        mediaController.k1 = null;
        mediaController.y0 = false;
        mediaController.r = false;
        mediaController.P = false;
    }

    public final boolean H(s67 s67Var) {
        s67 s67Var2;
        boolean z;
        if (s67Var == null || !s67Var.j2) {
            if ((this.j0 != null || this.F0 != null) && s67Var != null && (s67Var2 = this.v0) != null) {
                long j = s67Var2.T;
                if (j != 0 && j == s67Var.T) {
                    z = this.B0;
                } else if (K(s67Var)) {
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
            u30 u30Var = this.G1;
            if (u30Var != null) {
                if (u30Var.b()) {
                    b0(true);
                    l0(true);
                }
                u30 u30Var2 = this.G1;
                h40 h40Var = u30Var2.b;
                h40Var.getClass();
                h40.q();
                int i = h40Var.e().a;
                if (i == 6) {
                    u30Var2.i = !u30Var2.i;
                    return;
                }
                u30Var2.i = false;
                if (i == 3) {
                    u30Var2.b.n();
                    return;
                } else if (i == 5) {
                    h40 h40Var2 = u30Var2.b;
                    h40Var2.getClass();
                    h40.q();
                    if (h40Var2.G == 5) {
                        h40Var2.h.b("resume requested: trim=" + h40Var2.r + ".." + h40Var2.s + ", sourceDurationMs=" + h40Var2.j());
                        h40Var2.p();
                        h40Var2.s(6);
                        f40 f40Var = h40Var2.z;
                        if (f40Var == null) {
                            h40Var2.g(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j = h40Var2.r;
                        long j2 = h40Var2.s;
                        if (j2 >= h40.r(h40Var2.p)) {
                            z2 = true;
                        }
                        h40Var2.k(1);
                        long j3 = ((j2 - j) * 48000) / 1000;
                        h40Var2.p = j3;
                        h40Var2.r = 0L;
                        h40Var2.s = h40.r(j3);
                        h40Var2.d();
                        h40Var2.h.b("resume prefix selected: source=" + f40Var.b.getName() + ", trim=" + j + ".." + j2);
                        File file = f40Var.b;
                        if (z2) {
                            j2 = -1;
                        }
                        h40Var2.u(j, j2, file);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        this.N1.c(new cp6(this, z, (byte) 0));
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
        s67 s67Var;
        int i2;
        s67 s67Var2;
        int i3 = this.V0;
        int i4 = 0;
        if (ConnectionsManager.getInstance(aec.t0).getConnectionState() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.V0 += i;
        if (z) {
            while (this.V0 < arrayList.size() && (i2 = this.V0) >= 0 && ((s67Var2 = (s67) arrayList.get(i2)) == null || !s67Var2.z0)) {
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
                    s67Var = (s67) arrayList.get(i6);
                    if (s67Var == null && s67Var.z0) {
                        break;
                    }
                    this.V0 += i;
                } else {
                    if (i6 < i3) {
                        break;
                    }
                    s67Var = (s67) arrayList.get(i6);
                    if (s67Var == null) {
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
            u30 u30Var = this.G1;
            if (u30Var != null && u30Var.b()) {
                return true;
            }
            return false;
        }
        return this.e1;
    }

    public final void J0() {
        s67 s67Var = this.v0;
        if (s67Var != null && G() && this.i0 && (s67.Q4(s67Var.k) || s67Var.I3())) {
            V(s67Var);
        }
        this.i0 = false;
    }

    public final boolean K(s67 s67Var) {
        boolean z;
        boolean z2;
        s67 s67Var2 = this.v0;
        if (s67Var2 != null && s67.B0(s67Var2.k) == s67.B0(s67Var.k) && this.v0.e1() == s67Var.e1()) {
            if (this.v0.T == 0) {
                z = true;
            } else {
                z = false;
            }
            if (s67Var.T == 0) {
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

    public final void L0(s67 s67Var, int[] iArr, boolean z, boolean z2, int i) {
        s67 s67Var2;
        if (this.F0 != null) {
            if (i != 4 && i != 1) {
                try {
                    this.K0.getWindow().addFlags(128);
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            } else {
                try {
                    this.K0.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
            }
            wp6 wp6Var = this.d1;
            if (i == 3) {
                this.G0 = true;
                s67 s67Var3 = this.v0;
                if (s67Var3 != null && (s67.K4(s67Var3.k) || this.v0.g4())) {
                    hm.r(wp6Var);
                    ad4.G(s67Var.K1).Z(this.v0.F0(), true, false);
                }
                this.Q0 = true;
            } else if (i == 2) {
                if (z2 && (s67Var2 = this.v0) != null) {
                    if (s67.K4(s67Var2.k) || this.v0.g4()) {
                        if (this.G0) {
                            wp6Var.run();
                        } else {
                            hm.d3(wp6Var, 1000L);
                        }
                    }
                }
            } else if (this.F0.c0() && i == 4) {
                s67 s67Var4 = this.v0;
                if (s67Var4 != null && s67.K4(s67Var4.k) && !z && (iArr == null || iArr[0] < 4)) {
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
            File z = ad4.z(1);
            File file3 = new File(z, System.currentTimeMillis() + "_" + ad4.r(null, tL_document));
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

    public final void N(final int i, final int i2, long j, long j2, e97 e97Var, s67 s67Var, s67 s67Var2, TL_stories.StoryItem storyItem, u7a u7aVar) {
        String absolutePath;
        if (this.f1 != null) {
            hm.c3(new Runnable(this) {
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
                            op7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            op7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            op7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            op7.f(i4).k(156, Integer.valueOf(i3), Boolean.TRUE);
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
        tL_document.id = rha.p();
        this.g1.user_id = aec.h(i).e();
        TLRPC.TL_document tL_document2 = this.g1;
        tL_document2.mime_type = "audio/ogg";
        tL_document2.file_reference = new byte[0];
        rha.x();
        File z = ad4.z(1);
        this.k1 = new File(z, System.currentTimeMillis() + "_" + ad4.r(null, this.g1));
        ad4.z(4).mkdirs();
        if (f21.a) {
            fd4.b("start recording internal " + this.k1.getPath() + " " + this.k1.exists());
        }
        File file = this.k1;
        Set set = t70.a;
        if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
            t70.a.add(absolutePath);
        }
        try {
            if (startRecord(this.k1.getPath(), this.B1) == 0) {
                hm.c3(new Runnable(this) {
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
                                op7.f(i4).k(157, Integer.valueOf(i3));
                                return;
                            case 1:
                                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                                mediaController.M1 = null;
                                op7.f(i4).k(157, Integer.valueOf(i3));
                                return;
                            case 2:
                                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                                mediaController.M1 = null;
                                op7.f(i4).k(157, Integer.valueOf(i3));
                                return;
                            default:
                                ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                                mediaController.M1 = null;
                                op7.f(i4).k(156, Integer.valueOf(i3), Boolean.TRUE);
                                return;
                        }
                    }
                });
                if (f21.a) {
                    fd4.b("cant init encoder");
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
            this.q1 = e97Var;
            if (s67Var != null) {
                j3 = s67.b2(this.i1, s67Var.k, false, false);
            }
            this.o1 = j3;
            this.i1 = i;
            this.r1 = s67Var2;
            this.s1 = s67Var;
            this.t1 = storyItem;
            this.u1 = u7aVar;
            this.z1.rewind();
            this.f1.startRecording();
            this.N1.c(this.P1);
            hm.c3(new Runnable(this) {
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
                            op7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            op7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            op7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            op7.f(i4).k(156, Integer.valueOf(i3), Boolean.TRUE);
                            return;
                    }
                }
            });
        } catch (Exception e) {
            fd4.g(e, true);
            this.g1 = null;
            stopRecord();
            t70.b(this.k1);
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
                fd4.g(e2, true);
            }
            l0(false);
            hm.c3(new Runnable(this) {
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
                            op7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            op7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            op7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            op7.f(i4).k(156, Integer.valueOf(i3), Boolean.TRUE);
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
            if (f21.a) {
                fd4.b("stop recording recordingAudioFileToSend == null in queue");
                return;
            }
            return;
        }
        if (f21.a) {
            fd4.b("stop recording internal in queue " + M.exists() + " " + M.length());
        }
        hm.c3(new Runnable() {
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
                boolean z4 = f21.a;
                File file3 = M;
                if (z4) {
                    fd4.b("stop recording internal ".concat(file3.exists() + " " + file3.length() + "  recordTimeCount " + mediaController.l1 + " writedFrames" + mediaController.m1));
                }
                if (!file3.exists()) {
                    fd4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController.l1 + " writedFrames" + mediaController.m1), true);
                }
                iu6.d0(mediaController.i1).E1(mediaController.n1, mediaController.o1, null);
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
                        s67 s67Var = mediaController.r1;
                        s67 s67Var2 = mediaController.s1;
                        if (z2) {
                            i3 = Integer.MAX_VALUE;
                        } else {
                            i3 = 0;
                        }
                        c = 1;
                        b = 2;
                        z3 = false;
                        haa f = haa.f(tL_document2, null, absolutePath, j2, s67Var, s67Var2, null, null, null, null, z, i2, 0, i3, null, null, false);
                        f.R = mediaController.p1;
                        f.T = mediaController.q1;
                        f.H = mediaController.t1;
                        f.K = mediaController.u1;
                        f.Q = 0L;
                        jaa.B(mediaController.i1).q0(f);
                    } else {
                        c = 1;
                        b = 2;
                        z3 = false;
                    }
                    op7 f2 = op7.f(mediaController.i1);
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
                    f2.k(op7.r2, objArr);
                } else {
                    z3 = false;
                    op7.f(mediaController.i1).k(op7.s2, Integer.valueOf(mediaController.h1), Boolean.FALSE, Integer.valueOf((int) j));
                    t70.b(file3);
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
            hm.c3(new lh(this, M, z, tL_document, (byte) 24));
        }
    }

    public final void Q() {
        this.j1 = this.k1;
        File z = ad4.z(1);
        up6 up6Var = new up6(z, System.currentTimeMillis() + "_" + ad4.r(null, this.g1), (byte) 1);
        this.k1 = up6Var;
        if (startRecord(up6Var.getPath(), this.B1) == 0) {
            hm.c3(new bp6(this, (byte) 6));
            if (f21.a) {
                fd4.b("cant resume audio encoder");
                return;
            }
            return;
        }
        hm.c3(new bp6(this, (byte) 7));
    }

    public final void S() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.S():void");
    }

    public final boolean U(s67 s67Var, boolean z) {
        if ((this.j0 != null || this.F0 != null) && s67Var != null && this.v0 != null && K(s67Var)) {
            D0();
            try {
                if (this.j0 != null) {
                    if (z && !gp.w() && !s67.Q4(this.v0.k) && this.v0.L0() * (1.0f - this.v0.b0) > 1.0d && LaunchActivity.G1) {
                        ValueAnimator valueAnimator = this.R1;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            this.R1.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        this.R1 = ofFloat;
                        ofFloat.addUpdateListener(this.S1);
                        this.R1.setDuration(300L);
                        this.R1.addListener(new zb5(this, (byte) 16));
                        this.R1.start();
                    } else {
                        this.j0.f0();
                    }
                } else {
                    mic micVar = this.F0;
                    if (micVar != null) {
                        micVar.f0();
                    }
                }
                this.h0 = true;
                op7.f(this.v0.K1).k(op7.g2, Integer.valueOf(this.v0.e1()));
                try {
                    gp.b(1);
                    if (!this.U1) {
                        if (si2.C().G()) {
                            si2.C().R(x());
                        }
                        gp.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                fd4.g(e2, true);
                this.h0 = false;
            }
        }
        return false;
    }

    public final boolean V(final defpackage.s67 r44) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.V(s67):boolean");
    }

    public final void W(int i) {
        int i2 = this.V0;
        if (i2 >= 0) {
            ArrayList arrayList = this.S0;
            if (i2 < arrayList.size()) {
                this.V0 = i;
                this.C0 = true;
                s67 s67Var = (s67) arrayList.get(i);
                if (this.v0 != null && !K(s67Var)) {
                    this.v0.F5();
                }
                V(s67Var);
            }
        }
    }

    public final void X(boolean z) {
        ArrayList arrayList;
        boolean z2;
        int i;
        int i2;
        if (rha.J0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (z && (((i2 = rha.O0) == 2 || (i2 == 1 && arrayList.size() == 1)) && !this.W0)) {
            m(false, false, false, false);
            int i3 = this.V0;
            if (i3 >= 0 && i3 < arrayList.size()) {
                s67 s67Var = (s67) arrayList.get(this.V0);
                s67Var.b0 = 0.0f;
                s67Var.i0 = 0;
                V(s67Var);
                return;
            }
            return;
        }
        if (this.R0 != null) {
            if (!rha.K0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = rha.K0;
        }
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        if (I0(i, arrayList) && z && rha.O0 == 0 && !this.W0) {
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
                        fd4.g(e, true);
                    }
                    hm.r(this.d1);
                    ad4.G(this.v0.K1).Z(this.v0.F0(), true, false);
                } else {
                    return;
                }
            } else {
                jq6 jq6Var = this.x0;
                if (jq6Var != null) {
                    jq6Var.a();
                    this.x0 = null;
                }
                try {
                    this.j0.l0();
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
                this.j0 = null;
                brb.L1(this.v0);
            }
            D0();
            this.h0 = true;
            s67 s67Var2 = this.v0;
            s67Var2.b0 = 0.0f;
            s67Var2.i0 = 0;
            op7.f(s67Var2.K1).k(op7.e2, Integer.valueOf(this.v0.e1()), 0);
            op7.f(this.v0.K1).k(op7.g2, Integer.valueOf(this.v0.e1()));
            return;
        }
        int i4 = this.V0;
        if (i4 >= 0 && i4 < arrayList.size()) {
            s67 s67Var3 = this.v0;
            if (s67Var3 != null) {
                s67Var3.F5();
            }
            this.C0 = true;
            V((s67) arrayList.get(this.V0));
        }
    }

    public final void Y() {
        ArrayList arrayList;
        int i;
        boolean z;
        int i2;
        if (rha.J0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (!arrayList.isEmpty() && (i = this.V0) >= 0 && i < arrayList.size()) {
            s67 s67Var = (s67) arrayList.get(this.V0);
            if (s67Var.i0 > 10) {
                k0(s67Var, 0.0f);
                return;
            }
            if (this.R0 != null) {
                if (!rha.K0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = rha.K0;
            }
            if (z) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            I0(i2, arrayList);
            if (this.V0 < arrayList.size()) {
                this.C0 = true;
                V((s67) arrayList.get(this.V0));
            }
        }
    }

    public final void Z(boolean z) {
        u7a u7aVar;
        long j;
        if (this.g1 != null) {
            H0(false);
        } else if (z) {
            int currentAccount = this.s.getCurrentAccount();
            long a = this.s.a();
            zv1 zv1Var = this.s;
            s67 s67Var = zv1Var.m4;
            int classGuid = zv1Var.getClassGuid();
            zv1 zv1Var2 = this.s;
            e97 e97Var = null;
            if (zv1Var2 != null) {
                u7aVar = zv1Var2.X6();
            } else {
                u7aVar = null;
            }
            zv1 zv1Var3 = this.s;
            if (zv1Var3 != null) {
                j = zv1Var3.k7();
            } else {
                j = 0;
            }
            zv1 zv1Var4 = this.s;
            if (zv1Var4 != null) {
                e97Var = zv1Var4.y5;
            }
            B0(currentAccount, a, null, s67Var, null, classGuid, false, u7aVar, j, e97Var);
        } else {
            F0(2, 0, false, false);
        }
    }

    public final boolean a0() {
        m30 m30Var = this.L1;
        if (m30Var != null) {
            File file = (File) m30Var.b;
            t70.b(file);
            file.delete();
            c0();
            return true;
        }
        u30 u30Var = this.G1;
        if (u30Var != null && u30Var.b()) {
            this.G1 = null;
            if (!u30Var.a()) {
                u30Var.b.o();
                u30Var.h = true;
            }
            c0();
            return true;
        }
        return false;
    }

    public final void b() {
        s67 s67Var;
        ArrayList arrayList = this.S0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            ArrayList arrayList3 = this.U0;
            arrayList3.clear();
            int i = this.V0;
            if (i >= 0 && i < arrayList.size()) {
                s67Var = (s67) arrayList.get(this.V0);
                arrayList2.remove(this.V0);
            } else {
                s67Var = null;
            }
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                int nextInt = Utilities.b.nextInt(arrayList2.size());
                arrayList3.add((s67) arrayList2.get(nextInt));
                arrayList2.remove(nextInt);
            }
            if (s67Var != null) {
                arrayList3.add(s67Var);
                this.V0 = arrayList3.size() - 1;
            }
        }
    }

    public final void b0(boolean z) {
        boolean z2 = this.W;
        z00 z00Var = this.a;
        if (z) {
            if (!z2 && rha.B0 && nr7.p0.requestAudioFocus(z00Var, 3, 2) == 1) {
                this.W = true;
            }
        } else if (z2) {
            nr7.p0.abandonAudioFocus(z00Var);
            this.W = false;
        }
    }

    public final boolean c() {
        s67 s67Var = this.v0;
        if (s67Var != null) {
            if ((s67Var.I3() || s67.Q4(this.v0.k) || this.v0.g4()) && !this.v0.R4() && !this.v0.f4()) {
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

    public final void d(s67 s67Var) {
        if (s67Var != null && !this.c0.isEmpty()) {
            for (int i = 0; i < this.c0.size(); i++) {
                qq6 qq6Var = (qq6) this.c0.get(i);
                s67 s67Var2 = qq6Var.a;
                if (s67Var2.T(s67Var) && s67Var2.K1 == s67Var.K1) {
                    if (i == 0) {
                        synchronized (this.b) {
                            qq6Var.b.V = true;
                        }
                        return;
                    }
                    this.a0.remove((qq6) this.c0.remove(i));
                    f(true);
                    return;
                }
            }
        }
    }

    public final boolean d0() {
        ArrayList arrayList;
        int i;
        s67 s67Var;
        oq6 oq6Var = this.V1;
        if (oq6Var != null) {
            s67 s67Var2 = oq6Var.a;
            this.V1 = null;
            if (rha.J0) {
                arrayList = this.U0;
            } else {
                arrayList = this.S0;
            }
            if (arrayList != null && (i = this.V0) >= 0 && i < arrayList.size() && (s67Var = (s67) arrayList.get(this.V0)) != null && s67.B0(s67Var.k) == s67.B0(s67Var2.k) && s67Var.e1() == s67Var2.e1()) {
                this.C0 = false;
                float f = oq6Var.b;
                s67Var.c0 = f;
                s67Var.b0 = f;
                s67Var.d0 = oq6Var.c;
                s67Var.i0 = oq6Var.d;
                V(s67Var);
                U(s67Var, false);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        te7 te7Var;
        s67 s67Var;
        ArrayList arrayList;
        char c;
        int indexOf;
        int i3 = 0;
        if (i != op7.Y1 && i != op7.R1) {
            if (i == op7.v) {
                if (!((Boolean) objArr[2]).booleanValue()) {
                    long longValue = ((Long) objArr[1]).longValue();
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    s67 s67Var2 = this.v0;
                    if (s67Var2 != null && longValue == s67Var2.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(s67Var2.e1()))) {
                        m(true, true, false, false);
                    }
                    ArrayList arrayList3 = this.f0;
                    if (arrayList3 != null && !arrayList3.isEmpty() && longValue == ((s67) this.f0.get(0)).k.peer_id.channel_id) {
                        while (i3 < arrayList2.size()) {
                            Integer num = (Integer) arrayList2.get(i3);
                            s67 s67Var3 = (s67) this.g0.get(num.intValue());
                            this.g0.remove(num.intValue());
                            if (s67Var3 != null) {
                                this.f0.remove(s67Var3);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == op7.e0) {
                long longValue2 = ((Long) objArr[0]).longValue();
                s67 s67Var4 = this.v0;
                if (s67Var4 != null && s67.B0(s67Var4.k) == longValue2) {
                    m(false, true, false, false);
                    return;
                }
                return;
            } else {
                int i4 = op7.K0;
                int[] iArr = this.c1;
                HashMap hashMap = this.T0;
                ArrayList arrayList4 = this.S0;
                if (i == i4) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    long longValue4 = ((Long) objArr[3]).longValue();
                    s67 s67Var5 = this.v0;
                    if (s67Var5 != null && s67Var5.I3() && s67.B0(this.v0.k) == longValue3 && this.b1 == longValue4 && !this.v0.r1) {
                        arrayList4.addAll(0, (ArrayList) objArr[1]);
                        arrayList4.addAll((ArrayList) objArr[2]);
                        int size = arrayList4.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            s67 s67Var6 = (s67) arrayList4.get(i5);
                            hashMap.put(Integer.valueOf(s67Var6.e1()), s67Var6);
                            iArr[0] = Math.min(iArr[0], s67Var6.e1());
                        }
                        x0();
                        if (rha.J0) {
                            b();
                        } else {
                            s67 s67Var7 = this.v0;
                            if (s67Var7 != null && (indexOf = arrayList4.indexOf(s67Var7)) >= 0) {
                                this.V0 = indexOf;
                            }
                        }
                        this.a1 = ConnectionsManager.generateClassGuid();
                        return;
                    }
                    return;
                }
                int i6 = op7.V;
                int i7 = op7.L0;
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
                            s67 s67Var8 = (s67) arrayList5.get(i9);
                            if (!s67Var8.R4() && !hashMap.containsKey(Integer.valueOf(s67Var8.e1()))) {
                                i8++;
                                arrayList4.add(0, s67Var8);
                                hashMap.put(Integer.valueOf(s67Var8.e1()), s67Var8);
                                iArr[c] = Math.min(iArr[c], s67Var8.e1());
                            }
                        }
                        x0();
                        int indexOf2 = arrayList4.indexOf(this.v0);
                        if (indexOf2 >= 0) {
                            this.V0 = indexOf2;
                        }
                        this.Y0 = false;
                        if (rha.J0) {
                            b();
                        }
                        if (i8 != 0) {
                            op7.f(this.v0.K1).k(i7, Integer.valueOf(i8));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    if (!((Boolean) objArr[2]).booleanValue() && (arrayList = this.f0) != null && !arrayList.isEmpty() && ((Long) objArr[0]).longValue() == s67.B0(((s67) this.f0.get(0)).k)) {
                        ArrayList arrayList6 = (ArrayList) objArr[1];
                        while (i3 < arrayList6.size()) {
                            s67 s67Var9 = (s67) arrayList6.get(i3);
                            if ((s67.Q4(s67Var9.k) || s67Var9.g4()) && !s67Var9.R4() && !s67Var9.f4() && (!this.e0 || (s67Var9.k.media_unread && !s67Var9.N3()))) {
                                this.f0.add(s67Var9);
                                this.g0.put(s67Var9.e1(), s67Var9);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                } else if (i == op7.K4) {
                    mic micVar = (mic) objArr[0];
                    if (this.F0 != micVar && this.j0 != micVar) {
                        s67 s67Var10 = this.v0;
                        if (s67Var10 != null && H(s67Var10) && !G() && (s67Var10.I3() || s67.Q4(s67Var10.k))) {
                            this.i0 = true;
                        }
                        U(s67Var10, true);
                        return;
                    }
                    return;
                } else if (i == op7.V3 && (te7Var = this.R0) != null && objArr[0] == te7Var) {
                    int size2 = te7Var.c.size() - arrayList4.size();
                    arrayList4.clear();
                    arrayList4.addAll(this.R0.c);
                    x0();
                    if (rha.J0) {
                        b();
                    } else {
                        s67 s67Var11 = this.v0;
                        if (s67Var11 != null) {
                            int indexOf3 = arrayList4.indexOf(s67Var11);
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
                                    V((s67) arrayList4.get(0));
                                }
                            }
                        }
                    }
                    if (size2 != 0 && (s67Var = this.v0) != null) {
                        op7.f(s67Var.K1).k(i7, Integer.valueOf(size2));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
        }
        String str = (String) objArr[0];
        s67 s67Var12 = this.v0;
        if (s67Var12 != null && s67Var12.K1 == i2 && ad4.r(null, s67Var12.F0()).equals(str)) {
            if (this.B0) {
                this.C0 = true;
                V(this.v0);
            } else if (this.E0 == null) {
                try {
                    ad4.G(aec.t0);
                    this.E0 = g10.a(ad4.M(this.v0.k, false, true));
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
        }
    }

    public final void e(s67 s67Var) {
        byte b;
        int i;
        int requestAudioFocus;
        if (!s67.Q4(s67Var.k) && !s67Var.g4()) {
            b = 1;
        } else if (this.M) {
            b = 3;
        } else {
            b = 2;
        }
        if (this.V != b) {
            this.V = b;
            if (b == 3) {
                requestAudioFocus = nr7.p0.requestAudioFocus(this, 0, 1);
            } else {
                AudioManager audioManager = nr7.p0;
                if (b == 2 && !rha.C0) {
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
        s67 s67Var;
        mic micVar = this.j0;
        if (micVar != null && (s67Var = this.v0) != null && !this.h0) {
            if (micVar.d != null && micVar.M == 2) {
                m(false, false, false, false);
                V(s67Var);
                return;
            }
            micVar.g0();
        }
    }

    public final void f(boolean z) {
        qq6 qq6Var;
        if (!this.a0.isEmpty()) {
            qq6Var = (qq6) this.a0.get(0);
            this.b0 = qq6Var;
        } else {
            qq6Var = null;
            this.b0 = null;
        }
        if (qq6Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, VideoEncodingService.class));
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            } else if (z) {
                qq6 qq6Var2 = z().b0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != qq6Var2) {
                    if (qq6Var2 != null) {
                        videoEncodingService.a(qq6Var2);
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
        File M;
        sr3 q = sr3.q(i);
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
        if (rha.J0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (arrayList != null && arrayList.size() >= 2) {
            if (this.R0 != null) {
                if (!rha.K0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = rha.K0;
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
                s67 s67Var = (s67) arrayList.get(i2);
                File file = null;
                if (!TextUtils.isEmpty(s67Var.k.attachPath)) {
                    File file2 = new File(s67Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    M = file;
                } else {
                    ad4.G(i);
                    M = ad4.M(s67Var.k, false, true);
                }
                M.exists();
                if (M != file && !M.exists() && s67Var.I3()) {
                    ad4 G = ad4.G(i);
                    TLRPC.Document F0 = s67Var.F0();
                    if (!s67.Q5(s67Var.k)) {
                        i3 = 0;
                    }
                    G.X(F0, s67Var, 0, i3);
                }
            }
        }
    }

    public native byte[] getWaveform2(short[] sArr, int i);

    public final void h(int i) {
        File M;
        ArrayList arrayList = this.f0;
        if (arrayList != null) {
            int i2 = 2;
            if (arrayList.size() >= 2) {
                s67 s67Var = (s67) this.f0.get(1);
                String str = s67Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(s67Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    M = file;
                } else {
                    ad4.G(i);
                    M = ad4.M(s67Var.k, false, true);
                }
                M.exists();
                if (M != file && !M.exists()) {
                    ad4 G = ad4.G(i);
                    TLRPC.Document F0 = s67Var.F0();
                    if (!s67.Q5(s67Var.k)) {
                        i2 = 0;
                    }
                    G.X(F0, s67Var, 0, i2);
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
        u30 u30Var;
        u30 u30Var2;
        if (this.I1) {
            fp6 fp6Var = this.H1;
            if (fp6Var != null) {
                hm.r(fp6Var);
                this.H1 = null;
            }
            if (!z && (u30Var2 = this.G1) != null) {
                z2 = u30Var2.a();
            } else {
                z2 = false;
            }
            if (!z2 && (u30Var = this.G1) != null) {
                u30Var.g = false;
                u30Var.b.b();
            }
            if (z2 && (file3 = this.k1) != null) {
                t70.b(file3);
            }
            u(!z);
            return;
        }
        this.g1 = null;
        t70.b(this.k1);
        if (z && (file2 = this.k1) != null) {
            try {
                file2.delete();
            } catch (Exception e) {
                fd4.g(e, true);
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

    public final boolean j0(s67 s67Var, boolean z, boolean z2, boolean z3) {
        qhc qhcVar;
        if (s67Var != null) {
            qhcVar = s67Var.r0;
        } else {
            qhcVar = null;
        }
        if (s67Var != null && qhcVar != null) {
            ArrayList arrayList = this.c0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(s67Var.k.attachPath).delete();
                }
            }
            ?? obj = new Object();
            obj.a = s67Var;
            obj.c = s67Var.K1;
            obj.b = qhcVar;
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
            sr3 q = sr3.q(i);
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

    public final void k0(s67 s67Var, float f) {
        s67 s67Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && s67Var != null && s67Var2 != null && K(s67Var)) {
            try {
                mic micVar = this.j0;
                if (micVar != null) {
                    long U = micVar.U();
                    if (U == -9223372036854775807L) {
                        this.u0 = f;
                    } else {
                        s67Var2.b0 = f;
                        long j = (int) (((float) U) * f);
                        this.j0.p0(j, false);
                        s67Var2.e0 = j;
                        if (!this.U1) {
                            gp.x(j);
                        }
                    }
                } else {
                    mic micVar2 = this.F0;
                    if (micVar2 != null) {
                        micVar2.o0(((float) micVar2.U()) * f);
                        if (!this.U1) {
                            gp.x(((float) this.F0.U()) * f);
                        }
                    }
                }
                op7.f(s67Var.K1).k(op7.i2, Integer.valueOf(s67Var2.e1()), Float.valueOf(f));
            } catch (Exception e) {
                fd4.g(e, true);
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
            cr9 cr9Var = this.I0;
            if (z) {
                if (cr9Var != null) {
                    bitmap = cr9Var.a.d();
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
                        this.M0.addView(this.J0, dve.c(-1.0f, -1));
                    }
                    o();
                    return;
                }
                return;
            }
            if (cr9Var == null) {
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
        boolean z = rha.J0;
        if (i == 2) {
            rha.J0 = true;
            rha.K0 = false;
        } else if (i == 1) {
            rha.K0 = true;
            rha.J0 = false;
        } else {
            rha.K0 = false;
            rha.J0 = false;
        }
        MediaController z2 = z();
        s67 s67Var = z2.v0;
        if (s67Var != null && s67Var.I3()) {
            z2.g(z2.v0.K1);
        }
        SharedPreferences.Editor edit = ye7.f1().edit();
        edit.putBoolean("shuffleMusic", rha.J0);
        edit.putBoolean("playOrderReversed", rha.K0);
        edit.apply();
        boolean z3 = rha.J0;
        if (z != z3) {
            if (z3) {
                b();
                return;
            }
            s67 s67Var2 = this.v0;
            if (s67Var2 != null) {
                int indexOf = this.S0.indexOf(s67Var2);
                this.V0 = indexOf;
                if (indexOf == -1) {
                    n();
                    m(true, true, false, false);
                }
            }
        }
    }

    public final void o() {
        cr9 cr9Var = this.I0;
        if (cr9Var != null) {
            this.I0 = null;
            cr9Var.a();
        }
    }

    public final void o0(boolean z, float f) {
        String str;
        float f2;
        String str2;
        if (z) {
            if (this.r0 >= 6.0f && f == 1.0f && this.v0 != null) {
                this.j0.f0();
                s67 s67Var = this.v0;
                hm.d3(new du(this, s67Var, s67Var.b0, (byte) 1), 50L);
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
        mic micVar = this.j0;
        if (micVar != null) {
            micVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            mic micVar2 = this.F0;
            if (micVar2 != null) {
                micVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor edit = ye7.f1().edit();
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
        op7.e().k(op7.M4, new Object[0]);
        if (!this.U1) {
            gp.B(f);
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
        hm.c3(new om3(this, i, (byte) 20));
    }

    @Override
    public final void onSensorChanged(android.hardware.SensorEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.onSensorChanged(android.hardware.SensorEvent):void");
    }

    public final void p(m30 m30Var) {
        byte[] bArr;
        TLRPC.TL_document tL_document;
        int i;
        File file = (File) m30Var.b;
        this.k1 = file;
        long j = m30Var.a;
        this.l1 = j;
        byte[] bArr2 = (byte[]) m30Var.c;
        String str = null;
        if (bArr2 == null) {
            bArr = null;
        } else {
            bArr = (byte[]) bArr2.clone();
        }
        K0(file, j, bArr);
        if (this.C1 == 3) {
            this.L1 = m30Var;
            u30 u30Var = this.G1;
            if (u30Var != null) {
                u30Var.b.o();
                u30Var.h = true;
                this.G1 = null;
            }
            b0(false);
            l0(false);
            return;
        }
        iu6.d0(this.i1).E1(this.n1, this.o1, null);
        if (this.C1 == 1) {
            TLRPC.TL_document tL_document2 = this.g1;
            String absolutePath = file.getAbsolutePath();
            long j2 = this.n1;
            s67 s67Var = this.r1;
            s67 s67Var2 = this.s1;
            boolean z = this.D1;
            int i2 = this.E1;
            if (this.F1) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            haa f = haa.f(tL_document2, null, absolutePath, j2, s67Var, s67Var2, null, null, null, null, z, i2, 0, i, null, null, false);
            f.R = this.p1;
            f.T = this.q1;
            f.H = this.t1;
            f.K = this.u1;
            f.Q = 0L;
            jaa.B(this.i1).q0(f);
        }
        op7 f2 = op7.f(this.i1);
        Integer valueOf = Integer.valueOf(this.h1);
        if (this.C1 == 2) {
            TLRPC.TL_document tL_document3 = this.g1;
            str = file.getAbsolutePath();
            tL_document = tL_document3;
        } else {
            tL_document = null;
        }
        f2.k(op7.r2, valueOf, tL_document, str);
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
            mic micVar = this.j0;
            float f2 = 0.0f;
            if (micVar != null) {
                if (!gp.w()) {
                    f2 = f * this.Q1;
                }
                micVar.A0(f2);
                return;
            }
            mic micVar2 = this.F0;
            if (micVar2 != null) {
                if (gp.w()) {
                    f = 0.0f;
                }
                micVar2.A0(f);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final boolean q0(ArrayList arrayList, s67 s67Var, long j, boolean z, mq6 mq6Var, long j2) {
        HashMap hashMap;
        s67 s67Var2 = this.v0;
        ArrayList arrayList2 = this.S0;
        if (s67Var2 == s67Var) {
            int indexOf = arrayList2.indexOf(s67Var);
            if (indexOf >= 0) {
                this.V0 = indexOf;
            }
            return V(s67Var);
        }
        this.W0 = !z;
        this.Z0 = j;
        this.C0 = !arrayList2.isEmpty();
        n();
        this.D0 = mq6Var;
        this.b1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && fh3.B(s67.B0(((s67) arrayList.get(0)).k))) {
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
            s67 s67Var3 = (s67) arrayList.get(size);
            if (s67Var3.I3()) {
                int e1 = s67Var3.e1();
                if (e1 > 0 || z2) {
                    i = Math.min(i, e1);
                    i2 = Math.max(i2, e1);
                }
                arrayList2.add(s67Var3);
                hashMap.put(Integer.valueOf(e1), s67Var3);
            }
            size--;
        }
        x0();
        int indexOf2 = arrayList2.indexOf(s67Var);
        this.V0 = indexOf2;
        if (indexOf2 == -1) {
            n();
            this.V0 = arrayList2.size();
            arrayList2.add(s67Var);
            hashMap.put(Integer.valueOf(s67Var.e1()), s67Var);
        }
        if (s67Var.I3() && !s67Var.r1) {
            if (rha.J0) {
                b();
            }
            if (z) {
                if (this.D0 == null) {
                    final iu6 d0 = iu6.d0(s67Var.K1);
                    final long B0 = s67.B0(s67Var.k);
                    final long j3 = this.b1;
                    final long j4 = i;
                    final long j5 = i2;
                    d0.getMessagesStorage().a.c(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.ot6.run():void");
                        }
                    });
                } else {
                    this.a1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return V(s67Var);
    }

    public final void r0(boolean z) {
        an4 an4Var;
        float f;
        float f2;
        cr9 cr9Var = this.I0;
        if (cr9Var != null && (an4Var = cr9Var.a.e) != null && an4Var.P != z && an4Var.j != null) {
            an4Var.P = z;
            if (z) {
                an4Var.d();
            }
            AnimatorSet animatorSet = an4Var.Q;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            an4Var.Q = animatorSet2;
            animatorSet2.setDuration(150L);
            an4Var.Q.setInterpolator(r53.f);
            AnimatorSet animatorSet3 = an4Var.Q;
            zm4 zm4Var = an4Var.j;
            Property property = View.ALPHA;
            float f3 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(zm4Var, property, f);
            zm4 zm4Var2 = an4Var.j;
            Property property2 = View.SCALE_X;
            if (z) {
                f2 = 0.8f;
            } else {
                f2 = 1.0f;
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(zm4Var2, property2, f2);
            zm4 zm4Var3 = an4Var.j;
            Property property3 = View.SCALE_Y;
            if (z) {
                f3 = 0.8f;
            }
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(zm4Var3, property3, f3));
            an4Var.Q.start();
        }
    }

    public final void s0(TextureView textureView, jy jyVar, FrameLayout frameLayout, boolean z) {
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
                if (jyVar != null && jyVar.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.N0 = z2;
                this.H0 = textureView;
                if (this.I0 == null) {
                    this.F0.z0(textureView);
                }
                this.M0 = jyVar;
                this.O0 = frameLayout;
                if (this.Q0 && jyVar != null) {
                    jyVar.a(this.P0, 0);
                }
            }
        }
    }

    public final void t0() {
        this.M = true;
        AudioManager audioManager = nr7.p0;
        audioManager.setBluetoothScoOn(false);
        audioManager.setSpeakerphoneOn(false);
    }

    public final void u(boolean z) {
        File file;
        b0(false);
        l0(false);
        u30 u30Var = this.G1;
        if (u30Var != null) {
            u30Var.b.o();
            u30Var.h = true;
            this.G1 = null;
        }
        if (!z && (file = this.k1) != null) {
            t70.b(file);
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
                s67 s67Var = (s67) this.f0.get(i);
                this.g0.put(s67Var.e1(), s67Var);
            }
        }
    }

    public final Bitmap w() {
        jy jyVar;
        if (this.H0 != null && (jyVar = this.M0) != null && jyVar.getParent() != null && this.H0.isAvailable()) {
            try {
                return this.H0.getBitmap();
            } catch (Throwable th) {
                fd4.g(th, true);
            }
        }
        return null;
    }

    public final void w0(Bitmap bitmap) {
        if (this.F0 != null) {
            cr9 cr9Var = this.I0;
            if (cr9Var == null) {
                if (this.K0 == null) {
                    return;
                }
                cr9 cr9Var2 = new cr9();
                this.I0 = cr9Var2;
                try {
                    cr9Var2.b = cr9Var2.a.i(this.K0, bitmap, true);
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                if (cr9Var2.b == null) {
                    this.I0 = null;
                    cr9Var2.a();
                    return;
                }
            } else {
                cr9Var.a.e();
            }
            E();
            this.F0.z0(this.I0.b);
        }
    }

    public final defpackage.xi2 x() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.x():xi2");
    }

    public final void x0() {
        Collections.sort(this.S0, new cb6((byte) 3));
    }

    public final void y0(boolean z) {
        boolean z2;
        s67 s67Var = this.v0;
        if (s67Var != null) {
            int i = 0;
            op7.f(s67Var.K1).k(op7.t2, Boolean.valueOf(this.M));
            mic micVar = this.F0;
            if (micVar != null) {
                if (!this.M) {
                    i = 3;
                }
                micVar.w0(i);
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
            mic micVar2 = this.j0;
            if (micVar2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            s67 s67Var2 = this.v0;
            float f = s67Var2.b0;
            int i2 = s67Var2.j0;
            if (!z && micVar2 != null && micVar2.c0() && i2 * f <= 1.0f) {
                s67Var2.b0 = 0.0f;
            } else {
                s67Var2.b0 = f;
            }
            m(false, true, false, false);
            V(s67Var2);
            if (z) {
                if (z2) {
                    hm.d3(new mp6(this, s67Var2, (byte) 2), 100L);
                } else {
                    U(s67Var2, true);
                }
            }
        }
    }

    public final void z0(s67 s67Var) {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
            s67Var.S0();
            Timer timer2 = new Timer();
            this.z0 = timer2;
            timer2.schedule(new oz2(this, s67Var, (byte) 2), 0L, 17L);
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
