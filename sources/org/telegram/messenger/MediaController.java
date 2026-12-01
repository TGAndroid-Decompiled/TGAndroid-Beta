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
public class MediaController implements AudioManager.OnAudioFocusChangeListener, gr7, SensorEventListener {
    public static final ConcurrentHashMap W1 = new ConcurrentHashMap();
    public static volatile MediaController X1;
    public static long Y1;
    public static boolean Z1;
    public boolean B0;
    public boolean C0;
    public byte C1;
    public sr6 D0;
    public boolean D1;
    public byte E;
    public r00 E0;
    public int E1;
    public int F;
    public lkc F0;
    public boolean F1;
    public int G;
    public boolean G0;
    public e30 G1;
    public long H;
    public TextureView H0;
    public lq6 H1;
    public at9 I0;
    public boolean I1;
    public boolean J;
    public ImageView J0;
    public boolean J1;
    public boolean K;
    public LaunchActivity K0;
    public boolean K1;
    public ViewGroup L0;
    public w20 L1;
    public boolean M;
    public hx M0;
    public jq6 M1;
    public boolean N;
    public boolean N0;
    public final zp3 N1;
    public boolean O;
    public FrameLayout O0;
    public final zp3 O1;
    public boolean P;
    public float P0;
    public boolean Q;
    public boolean Q0;
    public float Q1;
    public float R;
    public ag7 R0;
    public ValueAnimator R1;
    public rv T1;
    public boolean U1;
    public byte V;
    public int V0;
    public ur6 V1;
    public boolean W;
    public boolean W0;
    public boolean X;
    public boolean Y0;
    public boolean Z;
    public long Z0;
    public int a1;
    public wr6 b0;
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
    public la7 q1;
    public boolean r;
    public z77 r1;
    public ov1 s;
    public z77 s1;
    public TL_stories.StoryItem t1;
    public float u0;
    public u9a u1;
    public z77 v0;
    public boolean w;
    public z77 w0;
    public long w1;
    public long x;
    public pr6 x0;
    public int y;
    public boolean y0;
    public final ByteBuffer z1;
    public final k00 a = new k00(this, (byte) 1);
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
    public lkc j0 = null;
    public lkc k0 = null;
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
    public final cr6 d1 = new cr6(this);
    public int h1 = -1;
    public short[] v1 = new short[1024];
    public final Object x1 = new Object();
    public final ArrayList y1 = new ArrayList();
    public int A1 = 1280;
    public char B1 = 48000;
    public final lv3 P1 = new lv3(this, (byte) 26);
    public final me0 S1 = new me0(this, (byte) 8);

    public MediaController() {
        zp3 zp3Var = new zp3("recordQueue");
        this.N1 = zp3Var;
        zp3Var.setPriority(10);
        zp3 zp3Var2 = new zp3("fileEncodingQueue");
        this.O1 = zp3Var2;
        zp3Var2.setPriority(10);
        zp3Var.c(new hq6(this, (byte) 0));
        Utilities.e.c(new hq6(this, (byte) 1));
        this.z1 = ByteBuffer.allocateDirect(1920);
        gl.d3(new hq6(this, (byte) 2));
    }

    public static int C(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            zd4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            zd4.g(th, true);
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
                                zd4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                zd4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    zd4.g(e4, true);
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
                                    zd4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                zd4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    zd4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void M0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = vo8.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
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
            dt3.d(jm9.j(length, "XMP segment too large: "));
        }
    }

    public static void R() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            gl.d3(new wj6((byte) 2));
        } else {
            nw4.a().b(0);
        }
    }

    public static int T(int r5, int r6, int r7, int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.T(int, int, int, int, int):int");
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static void f0(String str, String str2, Context context, phc phcVar) {
        hd hdVar;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && context != null) {
            File file = new File(str);
            File file2 = new File(str2);
            if (file.exists() && file2.exists()) {
                if (!gl.H1(Uri.fromFile(file), 0) && !gl.H1(Uri.fromFile(file2), 0)) {
                    boolean[] zArr = {false};
                    boolean[] zArr2 = new boolean[1];
                    try {
                        hd hdVar2 = new hd(2, null, context);
                        hdVar2.m(ue6.M0(2131748525, null));
                        hdVar2.setCanceledOnTouchOutside(false);
                        hdVar2.setCancelable(true);
                        hdVar2.setOnCancelListener(new oo1(zArr, (byte) 3));
                        gl.e3(new nq6(zArr2, hdVar2, (byte) 1), 250L);
                        hdVar = hdVar2;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        hdVar = null;
                    }
                    new Thread(new jc7(file, file2, zArr, phcVar, hdVar, zArr2)).start();
                    return;
                }
                return;
            }
            g0(str, context, 0, null, null, phcVar);
        }
    }

    public static void g0(java.lang.String r12, android.content.Context r13, int r14, java.lang.String r15, java.lang.String r16, defpackage.phc r17) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.g0(java.lang.String, android.content.Context, int, java.lang.String, java.lang.String, phc):void");
    }

    public static native byte[] getWaveform(String str);

    public static Uri h0(int i, File file, String str) {
        Uri contentUri;
        try {
            ContentValues contentValues = new ContentValues();
            String E = ud4.E(file);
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
                    str = gl.q0(0, E);
                }
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", mimeTypeFromExtension);
            } else if (i == 1) {
                if (str == null) {
                    str = gl.q0(1, E);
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
                gl.D(fileInputStream, a.b.getContentResolver().openOutputStream(insert));
                fileInputStream.close();
            }
            return insert;
        } catch (Exception e) {
            zd4.g(e, true);
            return null;
        }
    }

    public static void i0(Context context, k5 k5Var, ArrayList arrayList, oi7 oi7Var) {
        d73 d73Var;
        if (arrayList.isEmpty()) {
            return;
        }
        ?? obj = new Object();
        obj.d = new HashMap();
        obj.a = k5Var;
        obj.c = arrayList;
        obj.s = oi7Var;
        obj.w = ((z77) arrayList.get(0)).I3();
        int i = k5Var.a;
        kr7.f(i).a(obj, kr7.Y1);
        kr7.f(i).a(obj, kr7.X1);
        kr7.f(i).a(obj, kr7.Z1);
        if (PhotoViewer.r0().V0()) {
            d73Var = new d73();
        } else {
            d73Var = null;
        }
        hd hdVar = new hd(2, d73Var, context);
        obj.b = hdVar;
        hdVar.m(ue6.M0(2131748525, null));
        hdVar.setCancelable(true);
        hdVar.I = true;
        hdVar.setOnCancelListener(new os0(obj, (byte) 13));
        gl.e3(new mr6(obj, (byte) 1), 250L);
        new Thread(new mr6(obj, (byte) 2)).start();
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
            File g1 = gl.g1();
            g1.mkdirs();
            if (gl.H1(Uri.fromFile(g1), 0)) {
                return null;
            }
            int i = 0;
            do {
                File g12 = gl.g1();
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
            zd4.g(e, true);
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
            for (AudioDeviceInfo audioDeviceInfo : lt7.p0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            zd4.g(e, true);
            return false;
        }
    }

    public static boolean v0(int i) {
        tm0 tm0Var = hnd.b;
        tm0Var.a();
        if (tm0Var.d) {
            tm0Var.a();
            return tm0Var.e;
        } else if (!fg7.s1(i).l4.s0.f) {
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

    public final void A0(ov1 ov1Var) {
        if (ov1Var != null) {
            if ((this.f != null || this.n != null) && this.e != null) {
                if (!sja.k(false)) {
                    z77 z77Var = this.v0;
                    if (z77Var != null) {
                        if (!z77.Q4(z77Var.k) && !this.v0.g4()) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.s = ov1Var;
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
                    Utilities.e.c(new hq6(this, (byte) 4));
                    this.Q = true;
                }
            }
        }
    }

    public final long B(z77 z77Var) {
        z77 z77Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && z77Var != null && z77Var2 != null && K(z77Var)) {
            try {
                lkc lkcVar = this.j0;
                if (lkcVar != null) {
                    return lkcVar.S();
                }
                lkc lkcVar2 = this.F0;
                if (lkcVar2 != null) {
                    return lkcVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void B0(int i, long j, z77 z77Var, z77 z77Var2, TL_stories.StoryItem storyItem, int i2, boolean z, u9a u9aVar, long j2, la7 la7Var) {
        boolean z2;
        long j3;
        long b2;
        long j4;
        z77 z77Var3 = this.v0;
        if (z77Var3 != null && H(z77Var3) && !G()) {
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
            gl.d3(new cu2(i, i2, (byte) 5));
        } else if (v0(i)) {
            this.I1 = true;
            this.J1 = false;
            this.K1 = false;
            this.i1 = i;
            this.h1 = i2;
            this.n1 = j;
            this.p1 = j2;
            this.q1 = la7Var;
            if (z77Var2 == null) {
                b2 = 0;
            } else {
                b2 = z77.b2(i, z77Var2.k, false, false);
            }
            this.o1 = b2;
            this.r1 = z77Var;
            this.s1 = z77Var2;
            this.t1 = storyItem;
            this.u1 = u9aVar;
            this.j1 = null;
            this.k1 = null;
            this.l1 = 0L;
            this.m1 = 0;
            this.w1 = 0L;
            this.C1 = (byte) 0;
            lq6 lq6Var = new lq6(this, i, j, i2, (byte) 0);
            this.H1 = lq6Var;
            if (z2) {
                j4 = 500;
            } else {
                j4 = 50;
            }
            gl.e3(lq6Var, j4);
        } else {
            if (r11.a) {
                zd4.b("AudioRecorder legacy selected: account=" + i + ", dialog=" + j + ", guid=" + i2);
            }
            jq6 jq6Var = new jq6(this, i, i2, j, j2, la7Var, z77Var2, z77Var, storyItem, u9aVar);
            this.M1 = jq6Var;
            if (z2) {
                j3 = 500;
            } else {
                j3 = 50;
            }
            this.N1.d(jq6Var, j3);
        }
    }

    public final void C0() {
        if (!this.c0.isEmpty()) {
            wr6 wr6Var = (wr6) this.c0.get(0);
            pjc pjcVar = wr6Var.b;
            synchronized (this.b) {
                if (pjcVar != null) {
                    pjcVar.V = false;
                }
            }
            new Thread(new f96(wr6Var, (byte) 19)).start();
        }
    }

    public final boolean D() {
        ArrayList arrayList;
        z77 z77Var = this.v0;
        if (z77Var == null || ((!z77.Q4(z77Var.k) && !this.v0.g4()) || (arrayList = this.f0) == null || arrayList.size() <= 1 || !this.f0.contains(this.v0) || this.f0.indexOf(this.v0) >= this.f0.size() - 1)) {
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
                    zd4.g(e, true);
                }
            }
        }
    }

    public final void E() {
        ImageView imageView = this.J0;
        if (imageView != null) {
            gl.C2(imageView);
            this.J0.setImageDrawable(null);
            this.J0 = null;
        }
    }

    public final void E0(ov1 ov1Var, boolean z, boolean z2) {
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
            if ((this.f != null || this.n != null) && this.e != null && this.s == ov1Var) {
                this.s = null;
                this.Q = false;
                this.w = false;
                this.J = false;
                this.r = false;
                this.M = false;
                Utilities.e.c(new hq6(this, (byte) 3));
                PowerManager.WakeLock wakeLock = this.d;
                if (wakeLock != null && wakeLock.isHeld()) {
                    this.d.release();
                }
            }
        }
    }

    public final void F0(final int i, final int i2, final boolean z, final boolean z2) {
        e30 e30Var;
        if (this.I1) {
            w20 w20Var = this.L1;
            if (w20Var != null) {
                this.L1 = null;
                if (i == 0) {
                    u(false);
                    return;
                }
                this.C1 = i;
                this.D1 = z;
                this.E1 = i2;
                this.F1 = z2;
                p(w20Var);
                return;
            } else if (this.J1) {
                if (this.C1 == 3) {
                    this.C1 = i;
                    this.D1 = z;
                    this.E1 = i2;
                    this.F1 = z2;
                    if (i == 0) {
                        e30 e30Var2 = this.G1;
                        if (e30Var2 != null) {
                            e30Var2.g = false;
                            e30Var2.b.b();
                        }
                        u(false);
                        return;
                    }
                    return;
                }
                return;
            } else if (i == 2 && (e30Var = this.G1) != null && e30Var.b()) {
                this.y0 = false;
                this.r = false;
                this.P = false;
                return;
            } else {
                lq6 lq6Var = this.H1;
                if (lq6Var != null) {
                    gl.r(lq6Var);
                    this.H1 = null;
                }
                this.J1 = true;
                this.C1 = i;
                this.D1 = z;
                this.E1 = i2;
                this.F1 = z2;
                e30 e30Var3 = this.G1;
                if (e30Var3 == null) {
                    u(false);
                } else {
                    r30 r30Var = e30Var3.b;
                    if (i == 0) {
                        e30Var3.g = false;
                        r30Var.b();
                        u(false);
                    } else {
                        e30Var3.g = true;
                        r30Var.getClass();
                        r30.q();
                        int i3 = r30Var.e().a;
                        if (e30Var3.g && (i3 == 3 || i3 == 5)) {
                            e30Var3.g = false;
                            r30Var.h();
                        }
                    }
                }
                try {
                    this.L0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                final int i4 = this.i1;
                final int i5 = this.h1;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i6;
                        ConcurrentHashMap concurrentHashMap = MediaController.W1;
                        kr7 f = kr7.f(i4);
                        Integer valueOf = Integer.valueOf(i5);
                        if (i == 2) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        f.k(kr7.n2, valueOf, Integer.valueOf(i6));
                    }
                });
                return;
            }
        }
        jq6 jq6Var = this.M1;
        zp3 zp3Var = this.N1;
        if (jq6Var != null) {
            zp3Var.a(jq6Var);
            this.M1 = null;
        }
        zp3Var.c(new Runnable() {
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
                    zd4.g(e, true);
                    if (mediaController.k1 != null) {
                        if (r11.a) {
                            zd4.d("delete voice file");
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
                gl.d3(new vw1(mediaController, b2, (byte) 4));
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
            if (r11.a) {
                zd4.b("stop recording internal filename " + this.k1.getPath());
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
            d70.b(mediaController.k1);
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
            zd4.g(e, true);
        }
        mediaController.g1 = null;
        mediaController.j1 = null;
        mediaController.k1 = null;
        mediaController.y0 = false;
        mediaController.r = false;
        mediaController.P = false;
    }

    public final boolean H(z77 z77Var) {
        z77 z77Var2;
        boolean z;
        if (z77Var == null || !z77Var.j2) {
            if ((this.j0 != null || this.F0 != null) && z77Var != null && (z77Var2 = this.v0) != null) {
                long j = z77Var2.T;
                if (j != 0 && j == z77Var.T) {
                    z = this.B0;
                } else if (K(z77Var)) {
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
            e30 e30Var = this.G1;
            if (e30Var != null) {
                if (e30Var.b()) {
                    b0(true);
                    l0(true);
                }
                e30 e30Var2 = this.G1;
                r30 r30Var = e30Var2.b;
                r30Var.getClass();
                r30.q();
                int i = r30Var.e().a;
                if (i == 6) {
                    e30Var2.i = !e30Var2.i;
                    return;
                }
                e30Var2.i = false;
                if (i == 3) {
                    e30Var2.b.n();
                    return;
                } else if (i == 5) {
                    r30 r30Var2 = e30Var2.b;
                    r30Var2.getClass();
                    r30.q();
                    if (r30Var2.G == 5) {
                        r30Var2.h.b("resume requested: trim=" + r30Var2.r + ".." + r30Var2.s + ", sourceDurationMs=" + r30Var2.j());
                        r30Var2.p();
                        r30Var2.s(6);
                        p30 p30Var = r30Var2.z;
                        if (p30Var == null) {
                            r30Var2.g(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j = r30Var2.r;
                        long j2 = r30Var2.s;
                        if (j2 >= r30.r(r30Var2.p)) {
                            z2 = true;
                        }
                        r30Var2.k(1);
                        long j3 = ((j2 - j) * 48000) / 1000;
                        r30Var2.p = j3;
                        r30Var2.r = 0L;
                        r30Var2.s = r30.r(j3);
                        r30Var2.d();
                        r30Var2.h.b("resume prefix selected: source=" + p30Var.b.getName() + ", trim=" + j + ".." + j2);
                        File file = p30Var.b;
                        if (z2) {
                            j2 = -1;
                        }
                        r30Var2.u(j, j2, file);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        this.N1.c(new iq6(this, z, (byte) 0));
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
        z77 z77Var;
        int i2;
        z77 z77Var2;
        int i3 = this.V0;
        int i4 = 0;
        if (ConnectionsManager.getInstance(yfc.t0).getConnectionState() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.V0 += i;
        if (z) {
            while (this.V0 < arrayList.size() && (i2 = this.V0) >= 0 && ((z77Var2 = (z77) arrayList.get(i2)) == null || !z77Var2.z0)) {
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
                    z77Var = (z77) arrayList.get(i6);
                    if (z77Var == null && z77Var.z0) {
                        break;
                    }
                    this.V0 += i;
                } else {
                    if (i6 < i3) {
                        break;
                    }
                    z77Var = (z77) arrayList.get(i6);
                    if (z77Var == null) {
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
            e30 e30Var = this.G1;
            if (e30Var != null && e30Var.b()) {
                return true;
            }
            return false;
        }
        return this.e1;
    }

    public final void J0() {
        z77 z77Var = this.v0;
        if (z77Var != null && G() && this.i0 && (z77.Q4(z77Var.k) || z77Var.I3())) {
            V(z77Var);
        }
        this.i0 = false;
    }

    public final boolean K(z77 z77Var) {
        boolean z;
        boolean z2;
        z77 z77Var2 = this.v0;
        if (z77Var2 != null && z77.B0(z77Var2.k) == z77.B0(z77Var.k) && this.v0.e1() == z77Var.e1()) {
            if (this.v0.T == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z77Var.T == 0) {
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

    public final void L0(z77 z77Var, int[] iArr, boolean z, boolean z2, int i) {
        z77 z77Var2;
        if (this.F0 != null) {
            if (i != 4 && i != 1) {
                try {
                    this.K0.getWindow().addFlags(128);
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            } else {
                try {
                    this.K0.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
            }
            cr6 cr6Var = this.d1;
            if (i == 3) {
                this.G0 = true;
                z77 z77Var3 = this.v0;
                if (z77Var3 != null && (z77.K4(z77Var3.k) || this.v0.g4())) {
                    gl.r(cr6Var);
                    ud4.H(z77Var.K1).b0(this.v0.F0(), true, false);
                }
                this.Q0 = true;
            } else if (i == 2) {
                if (z2 && (z77Var2 = this.v0) != null) {
                    if (z77.K4(z77Var2.k) || this.v0.g4()) {
                        if (this.G0) {
                            cr6Var.run();
                        } else {
                            gl.e3(cr6Var, 1000L);
                        }
                    }
                }
            } else if (this.F0.c0() && i == 4) {
                z77 z77Var4 = this.v0;
                if (z77Var4 != null && z77.K4(z77Var4.k) && !z && (iArr == null || iArr[0] < 4)) {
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
            File A = ud4.A(1);
            File file3 = new File(A, System.currentTimeMillis() + "_" + ud4.s(null, tL_document));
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

    public final void N(final int i, final int i2, long j, long j2, la7 la7Var, z77 z77Var, z77 z77Var2, TL_stories.StoryItem storyItem, u9a u9aVar) {
        String absolutePath;
        if (this.f1 != null) {
            gl.d3(new Runnable(this) {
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
                            kr7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            kr7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            kr7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            kr7.f(i4).k(156, Integer.valueOf(i3), Boolean.TRUE);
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
        tL_document.id = sja.p();
        this.g1.user_id = yfc.h(i).e();
        TLRPC.TL_document tL_document2 = this.g1;
        tL_document2.mime_type = "audio/ogg";
        tL_document2.file_reference = new byte[0];
        sja.x();
        File A = ud4.A(1);
        this.k1 = new File(A, System.currentTimeMillis() + "_" + ud4.s(null, this.g1));
        ud4.A(4).mkdirs();
        if (r11.a) {
            zd4.b("start recording internal " + this.k1.getPath() + " " + this.k1.exists());
        }
        File file = this.k1;
        Set set = d70.a;
        if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
            d70.a.add(absolutePath);
        }
        try {
            if (startRecord(this.k1.getPath(), this.B1) == 0) {
                gl.d3(new Runnable(this) {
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
                                kr7.f(i4).k(157, Integer.valueOf(i3));
                                return;
                            case 1:
                                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                                mediaController.M1 = null;
                                kr7.f(i4).k(157, Integer.valueOf(i3));
                                return;
                            case 2:
                                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                                mediaController.M1 = null;
                                kr7.f(i4).k(157, Integer.valueOf(i3));
                                return;
                            default:
                                ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                                mediaController.M1 = null;
                                kr7.f(i4).k(156, Integer.valueOf(i3), Boolean.TRUE);
                                return;
                        }
                    }
                });
                if (r11.a) {
                    zd4.b("cant init encoder");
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
            this.q1 = la7Var;
            if (z77Var != null) {
                j3 = z77.b2(this.i1, z77Var.k, false, false);
            }
            this.o1 = j3;
            this.i1 = i;
            this.r1 = z77Var2;
            this.s1 = z77Var;
            this.t1 = storyItem;
            this.u1 = u9aVar;
            this.z1.rewind();
            this.f1.startRecording();
            this.N1.c(this.P1);
            gl.d3(new Runnable(this) {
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
                            kr7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            kr7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            kr7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            kr7.f(i4).k(156, Integer.valueOf(i3), Boolean.TRUE);
                            return;
                    }
                }
            });
        } catch (Exception e) {
            zd4.g(e, true);
            this.g1 = null;
            stopRecord();
            d70.b(this.k1);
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
                zd4.g(e2, true);
            }
            l0(false);
            gl.d3(new Runnable(this) {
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
                            kr7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            kr7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            kr7.f(i4).k(157, Integer.valueOf(i3));
                            return;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            kr7.f(i4).k(156, Integer.valueOf(i3), Boolean.TRUE);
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
            if (r11.a) {
                zd4.b("stop recording recordingAudioFileToSend == null in queue");
                return;
            }
            return;
        }
        if (r11.a) {
            zd4.b("stop recording internal in queue " + M.exists() + " " + M.length());
        }
        gl.d3(new Runnable() {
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
                boolean z4 = r11.a;
                File file3 = M;
                if (z4) {
                    zd4.b("stop recording internal ".concat(file3.exists() + " " + file3.length() + "  recordTimeCount " + mediaController.l1 + " writedFrames" + mediaController.m1));
                }
                if (!file3.exists()) {
                    zd4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController.l1 + " writedFrames" + mediaController.m1), true);
                }
                nv6.d0(mediaController.i1).E1(mediaController.n1, mediaController.o1, null);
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
                        z77 z77Var = mediaController.r1;
                        z77 z77Var2 = mediaController.s1;
                        if (z2) {
                            i3 = Integer.MAX_VALUE;
                        } else {
                            i3 = 0;
                        }
                        c = 1;
                        b = 2;
                        z3 = false;
                        ica f = ica.f(tL_document2, null, absolutePath, j2, z77Var, z77Var2, null, null, null, null, z, i2, 0, i3, null, null, false);
                        f.R = mediaController.p1;
                        f.T = mediaController.q1;
                        f.H = mediaController.t1;
                        f.K = mediaController.u1;
                        f.Q = 0L;
                        kca.B(mediaController.i1).q0(f);
                    } else {
                        c = 1;
                        b = 2;
                        z3 = false;
                    }
                    kr7 f2 = kr7.f(mediaController.i1);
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
                    f2.k(kr7.r2, objArr);
                } else {
                    z3 = false;
                    kr7.f(mediaController.i1).k(kr7.s2, Integer.valueOf(mediaController.h1), Boolean.FALSE, Integer.valueOf((int) j));
                    d70.b(file3);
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
            gl.d3(new kg(this, M, z, tL_document, (byte) 24));
        }
    }

    public final void Q() {
        this.j1 = this.k1;
        File A = ud4.A(1);
        ar6 ar6Var = new ar6(A, System.currentTimeMillis() + "_" + ud4.s(null, this.g1), (byte) 1);
        this.k1 = ar6Var;
        if (startRecord(ar6Var.getPath(), this.B1) == 0) {
            gl.d3(new hq6(this, (byte) 6));
            if (r11.a) {
                zd4.b("cant resume audio encoder");
                return;
            }
            return;
        }
        gl.d3(new hq6(this, (byte) 7));
    }

    public final void S() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.S():void");
    }

    public final boolean U(z77 z77Var, boolean z) {
        if ((this.j0 != null || this.F0 != null) && z77Var != null && this.v0 != null && K(z77Var)) {
            D0();
            try {
                if (this.j0 != null) {
                    if (z && !fo.w() && !z77.Q4(this.v0.k) && this.v0.L0() * (1.0f - this.v0.b0) > 1.0d && LaunchActivity.G1) {
                        ValueAnimator valueAnimator = this.R1;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            this.R1.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        this.R1 = ofFloat;
                        ofFloat.addUpdateListener(this.S1);
                        this.R1.setDuration(300L);
                        this.R1.addListener(new fd5(this, (byte) 16));
                        this.R1.start();
                    } else {
                        this.j0.f0();
                    }
                } else {
                    lkc lkcVar = this.F0;
                    if (lkcVar != null) {
                        lkcVar.f0();
                    }
                }
                this.h0 = true;
                kr7.f(this.v0.K1).k(kr7.g2, Integer.valueOf(this.v0.e1()));
                try {
                    fo.b(1);
                    if (!this.U1) {
                        if (ni2.u().y()) {
                            ni2.u().N(x());
                        }
                        fo.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                zd4.g(e2, true);
                this.h0 = false;
            }
        }
        return false;
    }

    public final boolean V(final defpackage.z77 r44) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.V(z77):boolean");
    }

    public final void W(int i) {
        int i2 = this.V0;
        if (i2 >= 0) {
            ArrayList arrayList = this.S0;
            if (i2 < arrayList.size()) {
                this.V0 = i;
                this.C0 = true;
                z77 z77Var = (z77) arrayList.get(i);
                if (this.v0 != null && !K(z77Var)) {
                    this.v0.F5();
                }
                V(z77Var);
            }
        }
    }

    public final void X(boolean z) {
        ArrayList arrayList;
        boolean z2;
        int i;
        int i2;
        if (sja.J0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (z && (((i2 = sja.O0) == 2 || (i2 == 1 && arrayList.size() == 1)) && !this.W0)) {
            m(false, false, false, false);
            int i3 = this.V0;
            if (i3 >= 0 && i3 < arrayList.size()) {
                z77 z77Var = (z77) arrayList.get(this.V0);
                z77Var.b0 = 0.0f;
                z77Var.i0 = 0;
                V(z77Var);
                return;
            }
            return;
        }
        if (this.R0 != null) {
            if (!sja.K0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = sja.K0;
        }
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        if (I0(i, arrayList) && z && sja.O0 == 0 && !this.W0) {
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
                        zd4.g(e, true);
                    }
                    gl.r(this.d1);
                    ud4.H(this.v0.K1).b0(this.v0.F0(), true, false);
                } else {
                    return;
                }
            } else {
                pr6 pr6Var = this.x0;
                if (pr6Var != null) {
                    pr6Var.a();
                    this.x0 = null;
                }
                try {
                    this.j0.l0();
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
                this.j0 = null;
                zsb.L1(this.v0);
            }
            D0();
            this.h0 = true;
            z77 z77Var2 = this.v0;
            z77Var2.b0 = 0.0f;
            z77Var2.i0 = 0;
            kr7.f(z77Var2.K1).k(kr7.e2, Integer.valueOf(this.v0.e1()), 0);
            kr7.f(this.v0.K1).k(kr7.g2, Integer.valueOf(this.v0.e1()));
            return;
        }
        int i4 = this.V0;
        if (i4 >= 0 && i4 < arrayList.size()) {
            z77 z77Var3 = this.v0;
            if (z77Var3 != null) {
                z77Var3.F5();
            }
            this.C0 = true;
            V((z77) arrayList.get(this.V0));
        }
    }

    public final void Y() {
        ArrayList arrayList;
        int i;
        boolean z;
        int i2;
        if (sja.J0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (!arrayList.isEmpty() && (i = this.V0) >= 0 && i < arrayList.size()) {
            z77 z77Var = (z77) arrayList.get(this.V0);
            if (z77Var.i0 > 10) {
                k0(z77Var, 0.0f);
                return;
            }
            if (this.R0 != null) {
                if (!sja.K0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = sja.K0;
            }
            if (z) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            I0(i2, arrayList);
            if (this.V0 < arrayList.size()) {
                this.C0 = true;
                V((z77) arrayList.get(this.V0));
            }
        }
    }

    public final void Z(boolean z) {
        u9a u9aVar;
        long j;
        if (this.g1 != null) {
            H0(false);
        } else if (z) {
            int currentAccount = this.s.getCurrentAccount();
            long a = this.s.a();
            ov1 ov1Var = this.s;
            z77 z77Var = ov1Var.m4;
            int classGuid = ov1Var.getClassGuid();
            ov1 ov1Var2 = this.s;
            la7 la7Var = null;
            if (ov1Var2 != null) {
                u9aVar = ov1Var2.W6();
            } else {
                u9aVar = null;
            }
            ov1 ov1Var3 = this.s;
            if (ov1Var3 != null) {
                j = ov1Var3.i7();
            } else {
                j = 0;
            }
            ov1 ov1Var4 = this.s;
            if (ov1Var4 != null) {
                la7Var = ov1Var4.y5;
            }
            B0(currentAccount, a, null, z77Var, null, classGuid, false, u9aVar, j, la7Var);
        } else {
            F0(2, 0, false, false);
        }
    }

    public final boolean a0() {
        w20 w20Var = this.L1;
        if (w20Var != null) {
            File file = (File) w20Var.b;
            d70.b(file);
            file.delete();
            c0();
            return true;
        }
        e30 e30Var = this.G1;
        if (e30Var != null && e30Var.b()) {
            this.G1 = null;
            if (!e30Var.a()) {
                e30Var.b.o();
                e30Var.h = true;
            }
            c0();
            return true;
        }
        return false;
    }

    public final void b() {
        z77 z77Var;
        ArrayList arrayList = this.S0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            ArrayList arrayList3 = this.U0;
            arrayList3.clear();
            int i = this.V0;
            if (i >= 0 && i < arrayList.size()) {
                z77Var = (z77) arrayList.get(this.V0);
                arrayList2.remove(this.V0);
            } else {
                z77Var = null;
            }
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                int nextInt = Utilities.b.nextInt(arrayList2.size());
                arrayList3.add((z77) arrayList2.get(nextInt));
                arrayList2.remove(nextInt);
            }
            if (z77Var != null) {
                arrayList3.add(z77Var);
                this.V0 = arrayList3.size() - 1;
            }
        }
    }

    public final void b0(boolean z) {
        boolean z2 = this.W;
        k00 k00Var = this.a;
        if (z) {
            if (!z2 && sja.B0 && lt7.p0.requestAudioFocus(k00Var, 3, 2) == 1) {
                this.W = true;
            }
        } else if (z2) {
            lt7.p0.abandonAudioFocus(k00Var);
            this.W = false;
        }
    }

    public final boolean c() {
        z77 z77Var = this.v0;
        if (z77Var != null) {
            if ((z77Var.I3() || z77.Q4(this.v0.k) || this.v0.g4()) && !this.v0.R4() && !this.v0.f4()) {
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

    public final void d(z77 z77Var) {
        if (z77Var != null && !this.c0.isEmpty()) {
            for (int i = 0; i < this.c0.size(); i++) {
                wr6 wr6Var = (wr6) this.c0.get(i);
                z77 z77Var2 = wr6Var.a;
                if (z77Var2.T(z77Var) && z77Var2.K1 == z77Var.K1) {
                    if (i == 0) {
                        synchronized (this.b) {
                            wr6Var.b.V = true;
                        }
                        return;
                    }
                    this.a0.remove((wr6) this.c0.remove(i));
                    f(true);
                    return;
                }
            }
        }
    }

    public final boolean d0() {
        ArrayList arrayList;
        int i;
        z77 z77Var;
        ur6 ur6Var = this.V1;
        if (ur6Var != null) {
            z77 z77Var2 = ur6Var.a;
            this.V1 = null;
            if (sja.J0) {
                arrayList = this.U0;
            } else {
                arrayList = this.S0;
            }
            if (arrayList != null && (i = this.V0) >= 0 && i < arrayList.size() && (z77Var = (z77) arrayList.get(this.V0)) != null && z77.B0(z77Var.k) == z77.B0(z77Var2.k) && z77Var.e1() == z77Var2.e1()) {
                this.C0 = false;
                float f = ur6Var.b;
                z77Var.c0 = f;
                z77Var.b0 = f;
                z77Var.d0 = ur6Var.c;
                z77Var.i0 = ur6Var.d;
                V(z77Var);
                U(z77Var, false);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ag7 ag7Var;
        z77 z77Var;
        ArrayList arrayList;
        char c;
        int indexOf;
        int i3 = 0;
        if (i != kr7.Y1 && i != kr7.R1) {
            if (i == kr7.v) {
                if (!((Boolean) objArr[2]).booleanValue()) {
                    long longValue = ((Long) objArr[1]).longValue();
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    z77 z77Var2 = this.v0;
                    if (z77Var2 != null && longValue == z77Var2.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(z77Var2.e1()))) {
                        m(true, true, false, false);
                    }
                    ArrayList arrayList3 = this.f0;
                    if (arrayList3 != null && !arrayList3.isEmpty() && longValue == ((z77) this.f0.get(0)).k.peer_id.channel_id) {
                        while (i3 < arrayList2.size()) {
                            Integer num = (Integer) arrayList2.get(i3);
                            z77 z77Var3 = (z77) this.g0.get(num.intValue());
                            this.g0.remove(num.intValue());
                            if (z77Var3 != null) {
                                this.f0.remove(z77Var3);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == kr7.e0) {
                long longValue2 = ((Long) objArr[0]).longValue();
                z77 z77Var4 = this.v0;
                if (z77Var4 != null && z77.B0(z77Var4.k) == longValue2) {
                    m(false, true, false, false);
                    return;
                }
                return;
            } else {
                int i4 = kr7.K0;
                int[] iArr = this.c1;
                HashMap hashMap = this.T0;
                ArrayList arrayList4 = this.S0;
                if (i == i4) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    long longValue4 = ((Long) objArr[3]).longValue();
                    z77 z77Var5 = this.v0;
                    if (z77Var5 != null && z77Var5.I3() && z77.B0(this.v0.k) == longValue3 && this.b1 == longValue4 && !this.v0.r1) {
                        arrayList4.addAll(0, (ArrayList) objArr[1]);
                        arrayList4.addAll((ArrayList) objArr[2]);
                        int size = arrayList4.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            z77 z77Var6 = (z77) arrayList4.get(i5);
                            hashMap.put(Integer.valueOf(z77Var6.e1()), z77Var6);
                            iArr[0] = Math.min(iArr[0], z77Var6.e1());
                        }
                        x0();
                        if (sja.J0) {
                            b();
                        } else {
                            z77 z77Var7 = this.v0;
                            if (z77Var7 != null && (indexOf = arrayList4.indexOf(z77Var7)) >= 0) {
                                this.V0 = indexOf;
                            }
                        }
                        this.a1 = ConnectionsManager.generateClassGuid();
                        return;
                    }
                    return;
                }
                int i6 = kr7.V;
                int i7 = kr7.L0;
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
                            z77 z77Var8 = (z77) arrayList5.get(i9);
                            if (!z77Var8.R4() && !hashMap.containsKey(Integer.valueOf(z77Var8.e1()))) {
                                i8++;
                                arrayList4.add(0, z77Var8);
                                hashMap.put(Integer.valueOf(z77Var8.e1()), z77Var8);
                                iArr[c] = Math.min(iArr[c], z77Var8.e1());
                            }
                        }
                        x0();
                        int indexOf2 = arrayList4.indexOf(this.v0);
                        if (indexOf2 >= 0) {
                            this.V0 = indexOf2;
                        }
                        this.Y0 = false;
                        if (sja.J0) {
                            b();
                        }
                        if (i8 != 0) {
                            kr7.f(this.v0.K1).k(i7, Integer.valueOf(i8));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    if (!((Boolean) objArr[2]).booleanValue() && (arrayList = this.f0) != null && !arrayList.isEmpty() && ((Long) objArr[0]).longValue() == z77.B0(((z77) this.f0.get(0)).k)) {
                        ArrayList arrayList6 = (ArrayList) objArr[1];
                        while (i3 < arrayList6.size()) {
                            z77 z77Var9 = (z77) arrayList6.get(i3);
                            if ((z77.Q4(z77Var9.k) || z77Var9.g4()) && !z77Var9.R4() && !z77Var9.f4() && (!this.e0 || (z77Var9.k.media_unread && !z77Var9.N3()))) {
                                this.f0.add(z77Var9);
                                this.g0.put(z77Var9.e1(), z77Var9);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                } else if (i == kr7.K4) {
                    lkc lkcVar = (lkc) objArr[0];
                    if (this.F0 != lkcVar && this.j0 != lkcVar) {
                        z77 z77Var10 = this.v0;
                        if (z77Var10 != null && H(z77Var10) && !G() && (z77Var10.I3() || z77.Q4(z77Var10.k))) {
                            this.i0 = true;
                        }
                        U(z77Var10, true);
                        return;
                    }
                    return;
                } else if (i == kr7.V3 && (ag7Var = this.R0) != null && objArr[0] == ag7Var) {
                    int size2 = ag7Var.c.size() - arrayList4.size();
                    arrayList4.clear();
                    arrayList4.addAll(this.R0.c);
                    x0();
                    if (sja.J0) {
                        b();
                    } else {
                        z77 z77Var11 = this.v0;
                        if (z77Var11 != null) {
                            int indexOf3 = arrayList4.indexOf(z77Var11);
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
                                    V((z77) arrayList4.get(0));
                                }
                            }
                        }
                    }
                    if (size2 != 0 && (z77Var = this.v0) != null) {
                        kr7.f(z77Var.K1).k(i7, Integer.valueOf(size2));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
        }
        String str = (String) objArr[0];
        z77 z77Var12 = this.v0;
        if (z77Var12 != null && z77Var12.K1 == i2 && ud4.s(null, z77Var12.F0()).equals(str)) {
            if (this.B0) {
                this.C0 = true;
                V(this.v0);
            } else if (this.E0 == null) {
                try {
                    ud4.H(yfc.t0);
                    this.E0 = r00.a(ud4.O(this.v0.k, false, true));
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
        }
    }

    public final void e(z77 z77Var) {
        byte b;
        int i;
        int requestAudioFocus;
        if (!z77.Q4(z77Var.k) && !z77Var.g4()) {
            b = 1;
        } else if (this.M) {
            b = 3;
        } else {
            b = 2;
        }
        if (this.V != b) {
            this.V = b;
            if (b == 3) {
                requestAudioFocus = lt7.p0.requestAudioFocus(this, 0, 1);
            } else {
                AudioManager audioManager = lt7.p0;
                if (b == 2 && !sja.C0) {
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
        z77 z77Var;
        lkc lkcVar = this.j0;
        if (lkcVar != null && (z77Var = this.v0) != null && !this.h0) {
            if (lkcVar.d != null && lkcVar.M == 2) {
                m(false, false, false, false);
                V(z77Var);
                return;
            }
            lkcVar.g0();
        }
    }

    public final void f(boolean z) {
        wr6 wr6Var;
        if (!this.a0.isEmpty()) {
            wr6Var = (wr6) this.a0.get(0);
            this.b0 = wr6Var;
        } else {
            wr6Var = null;
            this.b0 = null;
        }
        if (wr6Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, VideoEncodingService.class));
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            } else if (z) {
                wr6 wr6Var2 = z().b0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != wr6Var2) {
                    if (wr6Var2 != null) {
                        videoEncodingService.a(wr6Var2);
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
        if (sja.J0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (arrayList != null && arrayList.size() >= 2) {
            if (this.R0 != null) {
                if (!sja.K0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = sja.K0;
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
                z77 z77Var = (z77) arrayList.get(i2);
                File file = null;
                if (!TextUtils.isEmpty(z77Var.k.attachPath)) {
                    File file2 = new File(z77Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    ud4.H(i);
                    O = ud4.O(z77Var.k, false, true);
                }
                O.exists();
                if (O != file && !O.exists() && z77Var.I3()) {
                    ud4 H = ud4.H(i);
                    TLRPC.Document F0 = z77Var.F0();
                    if (!z77.Q5(z77Var.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, z77Var, 0, i3);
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
                z77 z77Var = (z77) this.f0.get(1);
                String str = z77Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(z77Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    ud4.H(i);
                    O = ud4.O(z77Var.k, false, true);
                }
                O.exists();
                if (O != file && !O.exists()) {
                    ud4 H = ud4.H(i);
                    TLRPC.Document F0 = z77Var.F0();
                    if (!z77.Q5(z77Var.k)) {
                        i2 = 0;
                    }
                    H.Z(F0, z77Var, 0, i2);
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
        e30 e30Var;
        e30 e30Var2;
        if (this.I1) {
            lq6 lq6Var = this.H1;
            if (lq6Var != null) {
                gl.r(lq6Var);
                this.H1 = null;
            }
            if (!z && (e30Var2 = this.G1) != null) {
                z2 = e30Var2.a();
            } else {
                z2 = false;
            }
            if (!z2 && (e30Var = this.G1) != null) {
                e30Var.g = false;
                e30Var.b.b();
            }
            if (z2 && (file3 = this.k1) != null) {
                d70.b(file3);
            }
            u(!z);
            return;
        }
        this.g1 = null;
        d70.b(this.k1);
        if (z && (file2 = this.k1) != null) {
            try {
                file2.delete();
            } catch (Exception e) {
                zd4.g(e, true);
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

    public final boolean j0(z77 z77Var, boolean z, boolean z2, boolean z3) {
        pjc pjcVar;
        if (z77Var != null) {
            pjcVar = z77Var.r0;
        } else {
            pjcVar = null;
        }
        if (z77Var != null && pjcVar != null) {
            ArrayList arrayList = this.c0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(z77Var.k.attachPath).delete();
                }
            }
            ?? obj = new Object();
            obj.a = z77Var;
            obj.c = z77Var.K1;
            obj.b = pjcVar;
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

    public final void k0(z77 z77Var, float f) {
        z77 z77Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && z77Var != null && z77Var2 != null && K(z77Var)) {
            try {
                lkc lkcVar = this.j0;
                if (lkcVar != null) {
                    long U = lkcVar.U();
                    if (U == -9223372036854775807L) {
                        this.u0 = f;
                    } else {
                        z77Var2.b0 = f;
                        long j = (int) (((float) U) * f);
                        this.j0.p0(j, false);
                        z77Var2.e0 = j;
                        if (!this.U1) {
                            fo.x(j);
                        }
                    }
                } else {
                    lkc lkcVar2 = this.F0;
                    if (lkcVar2 != null) {
                        lkcVar2.o0(((float) lkcVar2.U()) * f);
                        if (!this.U1) {
                            fo.x(((float) this.F0.U()) * f);
                        }
                    }
                }
                kr7.f(z77Var.K1).k(kr7.i2, Integer.valueOf(z77Var2.e1()), Float.valueOf(f));
            } catch (Exception e) {
                zd4.g(e, true);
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
            at9 at9Var = this.I0;
            if (z) {
                if (at9Var != null) {
                    bitmap = at9Var.a.d();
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
                        this.M0.addView(this.J0, rxe.c(-1.0f, -1));
                    }
                    o();
                    return;
                }
                return;
            }
            if (at9Var == null) {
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
        boolean z = sja.J0;
        if (i == 2) {
            sja.J0 = true;
            sja.K0 = false;
        } else if (i == 1) {
            sja.K0 = true;
            sja.J0 = false;
        } else {
            sja.K0 = false;
            sja.J0 = false;
        }
        MediaController z2 = z();
        z77 z77Var = z2.v0;
        if (z77Var != null && z77Var.I3()) {
            z2.g(z2.v0.K1);
        }
        SharedPreferences.Editor edit = fg7.e1().edit();
        edit.putBoolean("shuffleMusic", sja.J0);
        edit.putBoolean("playOrderReversed", sja.K0);
        edit.apply();
        boolean z3 = sja.J0;
        if (z != z3) {
            if (z3) {
                b();
                return;
            }
            z77 z77Var2 = this.v0;
            if (z77Var2 != null) {
                int indexOf = this.S0.indexOf(z77Var2);
                this.V0 = indexOf;
                if (indexOf == -1) {
                    n();
                    m(true, true, false, false);
                }
            }
        }
    }

    public final void o() {
        at9 at9Var = this.I0;
        if (at9Var != null) {
            this.I0 = null;
            at9Var.a();
        }
    }

    public final void o0(boolean z, float f) {
        String str;
        float f2;
        String str2;
        if (z) {
            if (this.r0 >= 6.0f && f == 1.0f && this.v0 != null) {
                this.j0.f0();
                z77 z77Var = this.v0;
                gl.e3(new bt(this, z77Var, z77Var.b0, (byte) 1), 50L);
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
        lkc lkcVar = this.j0;
        if (lkcVar != null) {
            lkcVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            lkc lkcVar2 = this.F0;
            if (lkcVar2 != null) {
                lkcVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor edit = fg7.e1().edit();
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
        kr7.e().k(kr7.M4, new Object[0]);
        if (!this.U1) {
            fo.B(f);
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
        gl.d3(new lm3(this, i, (byte) 20));
    }

    @Override
    public final void onSensorChanged(android.hardware.SensorEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.onSensorChanged(android.hardware.SensorEvent):void");
    }

    public final void p(w20 w20Var) {
        byte[] bArr;
        TLRPC.TL_document tL_document;
        int i;
        File file = (File) w20Var.b;
        this.k1 = file;
        long j = w20Var.a;
        this.l1 = j;
        byte[] bArr2 = (byte[]) w20Var.c;
        String str = null;
        if (bArr2 == null) {
            bArr = null;
        } else {
            bArr = (byte[]) bArr2.clone();
        }
        K0(file, j, bArr);
        if (this.C1 == 3) {
            this.L1 = w20Var;
            e30 e30Var = this.G1;
            if (e30Var != null) {
                e30Var.b.o();
                e30Var.h = true;
                this.G1 = null;
            }
            b0(false);
            l0(false);
            return;
        }
        nv6.d0(this.i1).E1(this.n1, this.o1, null);
        if (this.C1 == 1) {
            TLRPC.TL_document tL_document2 = this.g1;
            String absolutePath = file.getAbsolutePath();
            long j2 = this.n1;
            z77 z77Var = this.r1;
            z77 z77Var2 = this.s1;
            boolean z = this.D1;
            int i2 = this.E1;
            if (this.F1) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            ica f = ica.f(tL_document2, null, absolutePath, j2, z77Var, z77Var2, null, null, null, null, z, i2, 0, i, null, null, false);
            f.R = this.p1;
            f.T = this.q1;
            f.H = this.t1;
            f.K = this.u1;
            f.Q = 0L;
            kca.B(this.i1).q0(f);
        }
        kr7 f2 = kr7.f(this.i1);
        Integer valueOf = Integer.valueOf(this.h1);
        if (this.C1 == 2) {
            TLRPC.TL_document tL_document3 = this.g1;
            str = file.getAbsolutePath();
            tL_document = tL_document3;
        } else {
            tL_document = null;
        }
        f2.k(kr7.r2, valueOf, tL_document, str);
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
            lkc lkcVar = this.j0;
            float f2 = 0.0f;
            if (lkcVar != null) {
                if (!fo.w()) {
                    f2 = f * this.Q1;
                }
                lkcVar.A0(f2);
                return;
            }
            lkc lkcVar2 = this.F0;
            if (lkcVar2 != null) {
                if (fo.w()) {
                    f = 0.0f;
                }
                lkcVar2.A0(f);
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final boolean q0(ArrayList arrayList, z77 z77Var, long j, boolean z, sr6 sr6Var, long j2) {
        HashMap hashMap;
        z77 z77Var2 = this.v0;
        ArrayList arrayList2 = this.S0;
        if (z77Var2 == z77Var) {
            int indexOf = arrayList2.indexOf(z77Var);
            if (indexOf >= 0) {
                this.V0 = indexOf;
            }
            return V(z77Var);
        }
        this.W0 = !z;
        this.Z0 = j;
        this.C0 = !arrayList2.isEmpty();
        n();
        this.D0 = sr6Var;
        this.b1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && bh3.B(z77.B0(((z77) arrayList.get(0)).k))) {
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
            z77 z77Var3 = (z77) arrayList.get(size);
            if (z77Var3.I3()) {
                int e1 = z77Var3.e1();
                if (e1 > 0 || z2) {
                    i = Math.min(i, e1);
                    i2 = Math.max(i2, e1);
                }
                arrayList2.add(z77Var3);
                hashMap.put(Integer.valueOf(e1), z77Var3);
            }
            size--;
        }
        x0();
        int indexOf2 = arrayList2.indexOf(z77Var);
        this.V0 = indexOf2;
        if (indexOf2 == -1) {
            n();
            this.V0 = arrayList2.size();
            arrayList2.add(z77Var);
            hashMap.put(Integer.valueOf(z77Var.e1()), z77Var);
        }
        if (z77Var.I3() && !z77Var.r1) {
            if (sja.J0) {
                b();
            }
            if (z) {
                if (this.D0 == null) {
                    final nv6 d0 = nv6.d0(z77Var.K1);
                    final long B0 = z77.B0(z77Var.k);
                    final long j3 = this.b1;
                    final long j4 = i;
                    final long j5 = i2;
                    d0.getMessagesStorage().a.c(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.tu6.run():void");
                        }
                    });
                } else {
                    this.a1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return V(z77Var);
    }

    public final void r0(boolean z) {
        wn4 wn4Var;
        float f;
        float f2;
        at9 at9Var = this.I0;
        if (at9Var != null && (wn4Var = at9Var.a.e) != null && wn4Var.P != z && wn4Var.j != null) {
            wn4Var.P = z;
            if (z) {
                wn4Var.d();
            }
            AnimatorSet animatorSet = wn4Var.Q;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            wn4Var.Q = animatorSet2;
            animatorSet2.setDuration(150L);
            wn4Var.Q.setInterpolator(q53.f);
            AnimatorSet animatorSet3 = wn4Var.Q;
            vn4 vn4Var = wn4Var.j;
            Property property = View.ALPHA;
            float f3 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vn4Var, property, f);
            vn4 vn4Var2 = wn4Var.j;
            Property property2 = View.SCALE_X;
            if (z) {
                f2 = 0.8f;
            } else {
                f2 = 1.0f;
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(vn4Var2, property2, f2);
            vn4 vn4Var3 = wn4Var.j;
            Property property3 = View.SCALE_Y;
            if (z) {
                f3 = 0.8f;
            }
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(vn4Var3, property3, f3));
            wn4Var.Q.start();
        }
    }

    public final void s0(TextureView textureView, hx hxVar, FrameLayout frameLayout, boolean z) {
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
                if (hxVar != null && hxVar.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.N0 = z2;
                this.H0 = textureView;
                if (this.I0 == null) {
                    this.F0.z0(textureView);
                }
                this.M0 = hxVar;
                this.O0 = frameLayout;
                if (this.Q0 && hxVar != null) {
                    hxVar.a(this.P0, 0);
                }
            }
        }
    }

    public final void t0() {
        this.M = true;
        AudioManager audioManager = lt7.p0;
        audioManager.setBluetoothScoOn(false);
        audioManager.setSpeakerphoneOn(false);
    }

    public final void u(boolean z) {
        File file;
        b0(false);
        l0(false);
        e30 e30Var = this.G1;
        if (e30Var != null) {
            e30Var.b.o();
            e30Var.h = true;
            this.G1 = null;
        }
        if (!z && (file = this.k1) != null) {
            d70.b(file);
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
                z77 z77Var = (z77) this.f0.get(i);
                this.g0.put(z77Var.e1(), z77Var);
            }
        }
    }

    public final Bitmap w() {
        hx hxVar;
        if (this.H0 != null && (hxVar = this.M0) != null && hxVar.getParent() != null && this.H0.isAvailable()) {
            try {
                return this.H0.getBitmap();
            } catch (Throwable th) {
                zd4.g(th, true);
            }
        }
        return null;
    }

    public final void w0(Bitmap bitmap) {
        if (this.F0 != null) {
            at9 at9Var = this.I0;
            if (at9Var == null) {
                if (this.K0 == null) {
                    return;
                }
                at9 at9Var2 = new at9();
                this.I0 = at9Var2;
                try {
                    at9Var2.b = at9Var2.a.i(this.K0, bitmap, true);
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                if (at9Var2.b == null) {
                    this.I0 = null;
                    at9Var2.a();
                    return;
                }
            } else {
                at9Var.a.e();
            }
            E();
            this.F0.z0(this.I0.b);
        }
    }

    public final defpackage.si2 x() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.x():si2");
    }

    public final void x0() {
        Collections.sort(this.S0, new ic6((byte) 3));
    }

    public final void y0(boolean z) {
        boolean z2;
        z77 z77Var = this.v0;
        if (z77Var != null) {
            int i = 0;
            kr7.f(z77Var.K1).k(kr7.t2, Boolean.valueOf(this.M));
            lkc lkcVar = this.F0;
            if (lkcVar != null) {
                if (!this.M) {
                    i = 3;
                }
                lkcVar.w0(i);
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
            lkc lkcVar2 = this.j0;
            if (lkcVar2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            z77 z77Var2 = this.v0;
            float f = z77Var2.b0;
            int i2 = z77Var2.j0;
            if (!z && lkcVar2 != null && lkcVar2.c0() && i2 * f <= 1.0f) {
                z77Var2.b0 = 0.0f;
            } else {
                z77Var2.b0 = f;
            }
            m(false, true, false, false);
            V(z77Var2);
            if (z) {
                if (z2) {
                    gl.e3(new sq6(this, z77Var2, (byte) 1), 100L);
                } else {
                    U(z77Var2, true);
                }
            }
        }
    }

    public final void z0(z77 z77Var) {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
            z77Var.S0();
            Timer timer2 = new Timer();
            this.z0 = timer2;
            timer2.schedule(new mz2(this, z77Var, (byte) 2), 0L, 17L);
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
