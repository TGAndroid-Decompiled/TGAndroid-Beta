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
public class MediaController implements AudioManager.OnAudioFocusChangeListener, ut7, SensorEventListener {
    public static final ConcurrentHashMap W1 = new ConcurrentHashMap();
    public static volatile MediaController X1;
    public static long Y1;
    public static boolean Z1;
    public boolean B0;
    public boolean C0;
    public byte C1;
    public dt6 D0;
    public boolean D1;
    public byte E;
    public k10 E0;
    public int E1;
    public int F;
    public inc F0;
    public boolean F1;
    public int G;
    public boolean G0;
    public x30 G1;
    public long H;
    public TextureView H0;
    public xr6 H1;
    public kv9 I0;
    public boolean I1;
    public boolean J;
    public ImageView J0;
    public boolean J1;
    public boolean K;
    public LaunchActivity K0;
    public boolean K1;
    public ViewGroup L0;
    public p30 L1;
    public boolean M;
    public ay M0;
    public vr6 M1;
    public boolean N;
    public boolean N0;
    public final ar3 N1;
    public boolean O;
    public FrameLayout O0;
    public final ar3 O1;
    public boolean P;
    public float P0;
    public boolean Q;
    public boolean Q0;
    public float Q1;
    public float R;
    public lh7 R0;
    public ValueAnimator R1;
    public kw T1;
    public boolean U1;
    public byte V;
    public int V0;
    public ft6 V1;
    public boolean W;
    public boolean W0;
    public boolean X;
    public boolean Y0;
    public boolean Z;
    public long Z0;
    public int a1;
    public ht6 b0;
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
    public wb7 q1;
    public boolean r;
    public k97 r1;
    public gw1 s;
    public k97 s1;
    public TL_stories.StoryItem t1;
    public float u0;
    public gca u1;
    public k97 v0;
    public boolean w;
    public k97 w0;
    public long w1;
    public long x;
    public at6 x0;
    public int y;
    public boolean y0;
    public final ByteBuffer z1;
    public final d10 a = new d10(this, (byte) 1);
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
    public inc j0 = null;
    public inc k0 = null;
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
    public final ns6 d1 = new ns6(this);
    public int h1 = -1;
    public short[] v1 = new short[1024];
    public final Object x1 = new Object();
    public final ArrayList y1 = new ArrayList();
    public int A1 = 1280;
    public char B1 = 48000;
    public final lw3 P1 = new lw3(this, (byte) 26);
    public final ff0 S1 = new ff0(this, (byte) 8);

    public MediaController() {
        ar3 ar3Var = new ar3("recordQueue");
        this.N1 = ar3Var;
        ar3Var.setPriority(10);
        ar3 ar3Var2 = new ar3("fileEncodingQueue");
        this.O1 = ar3Var2;
        ar3Var2.setPriority(10);
        ar3Var.b(new tr6(this, (byte) 0));
        Utilities.e.b(new tr6(this, (byte) 1));
        this.z1 = ByteBuffer.allocateDirect(1920);
        ul.e3(new tr6(this, (byte) 2));
    }

    public static int C(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            if4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            if4.g(th, true);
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
                                if4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                if4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    if4.g(e4, true);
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
                                    if4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                if4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    if4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void M0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = er8.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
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
            du3.d(to9.k(length, "XMP segment too large: "));
        }
    }

    public static void R() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            ul.e3(new hl6((byte) 2));
        } else {
            xx4.a().b(0);
        }
    }

    public static int T(int r5, int r6, int r7, int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.T(int, int, int, int, int):int");
    }

    public static int a(MediaController mediaController, ByteBuffer byteBuffer, int i) {
        return mediaController.writeFrame(byteBuffer, i);
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static void f0(String str, String str2, Context context, mkc mkcVar) {
        wd wdVar;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && context != null) {
            File file = new File(str);
            File file2 = new File(str2);
            if (file.exists() && file2.exists()) {
                if (!ul.I1(Uri.fromFile(file), 0) && !ul.I1(Uri.fromFile(file2), 0)) {
                    boolean[] zArr = {false};
                    boolean[] zArr2 = new boolean[1];
                    try {
                        wd wdVar2 = new wd(2, null, context);
                        wdVar2.p(fg6.M0(2131748523, null));
                        wdVar2.setCanceledOnTouchOutside(false);
                        wdVar2.setCancelable(true);
                        wdVar2.setOnCancelListener(new ip1(zArr, (byte) 3));
                        ul.f3(new zr6(zArr2, wdVar2, (byte) 1), 250L);
                        wdVar = wdVar2;
                    } catch (Exception e) {
                        if4.g(e, true);
                        wdVar = null;
                    }
                    new Thread(new ge7(file, file2, zArr, mkcVar, wdVar, zArr2)).start();
                    return;
                }
                return;
            }
            g0(str, context, 0, null, null, mkcVar);
        }
    }

    public static void g0(java.lang.String r12, android.content.Context r13, int r14, java.lang.String r15, java.lang.String r16, defpackage.mkc r17) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.g0(java.lang.String, android.content.Context, int, java.lang.String, java.lang.String, mkc):void");
    }

    public static native byte[] getWaveform(String str);

    public static Uri h0(int i, File file, String str) {
        Uri contentUri;
        try {
            ContentValues contentValues = new ContentValues();
            String E = df4.E(file);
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
                    str = ul.q0(0, E);
                }
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", mimeTypeFromExtension);
            } else if (i == 1) {
                if (str == null) {
                    str = ul.q0(1, E);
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
                ul.D(fileInputStream, a.b.getContentResolver().openOutputStream(insert));
                fileInputStream.close();
            }
            return insert;
        } catch (Exception e) {
            if4.g(e, true);
            return null;
        }
    }

    public static void i0(Context context, k5 k5Var, ArrayList arrayList, zj7 zj7Var) {
        b83 b83Var;
        if (arrayList.isEmpty()) {
            return;
        }
        ?? obj = new Object();
        obj.d = new HashMap();
        obj.a = k5Var;
        obj.c = arrayList;
        obj.s = zj7Var;
        obj.w = ((k97) arrayList.get(0)).J3();
        int i = k5Var.a;
        yt7.f(i).a(obj, yt7.a2);
        yt7.f(i).a(obj, yt7.Z1);
        yt7.f(i).a(obj, yt7.b2);
        if (PhotoViewer.r0().V0()) {
            b83Var = new b83();
        } else {
            b83Var = null;
        }
        wd wdVar = new wd(2, b83Var, context);
        obj.b = wdVar;
        wdVar.p(fg6.M0(2131748523, null));
        wdVar.setCancelable(true);
        wdVar.I = true;
        wdVar.setOnCancelListener(new gt0(obj, (byte) 13));
        ul.f3(new xs6(obj, (byte) 1), 250L);
        new Thread(new xs6(obj, (byte) 2)).start();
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
            File h1 = ul.h1();
            h1.mkdirs();
            if (ul.I1(Uri.fromFile(h1), 0)) {
                return null;
            }
            int i = 0;
            do {
                File h12 = ul.h1();
                if (i == 0) {
                    file = new File(h12, str);
                } else {
                    if (str.lastIndexOf(".") > 0) {
                        file = new File(h12, str.substring(0, lastIndexOf) + " (" + i + ")" + str.substring(lastIndexOf));
                    } else {
                        file = new File(h12, str + " (" + i + ")");
                    }
                }
                i++;
            } while (file.exists());
            return file;
        } catch (Exception e) {
            if4.g(e, true);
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
            for (AudioDeviceInfo audioDeviceInfo : xv7.p0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            if4.g(e, true);
            return false;
        }
    }

    public static boolean v0(int i) {
        ln0 ln0Var = eqd.a;
        ln0Var.a();
        if (ln0Var.c) {
            ln0Var.a();
            return ln0Var.d;
        } else if (!qh7.s1(i).n4.u0.f) {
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

    public final void A0(gw1 gw1Var) {
        if (gw1Var != null) {
            if ((this.f != null || this.n != null) && this.e != null) {
                if (!fma.k(false)) {
                    k97 k97Var = this.v0;
                    if (k97Var != null) {
                        if (!k97.R4(k97Var.k) && !this.v0.h4()) {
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
                    Utilities.e.b(new tr6(this, (byte) 4));
                    this.Q = true;
                }
            }
        }
    }

    public final long B(k97 k97Var) {
        k97 k97Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && k97Var != null && k97Var2 != null && K(k97Var)) {
            try {
                inc incVar = this.j0;
                if (incVar != null) {
                    return incVar.S();
                }
                inc incVar2 = this.F0;
                if (incVar2 != null) {
                    return incVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void B0(int i, long j, k97 k97Var, k97 k97Var2, TL_stories.StoryItem storyItem, int i2, boolean z, gca gcaVar, long j2, wb7 wb7Var) {
        boolean z2;
        long j3;
        long c2;
        long j4;
        k97 k97Var3 = this.v0;
        if (k97Var3 != null && H(k97Var3) && !G()) {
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
            ul.e3(new av2(i, i2, (byte) 5));
        } else if (v0(i)) {
            this.I1 = true;
            this.J1 = false;
            this.K1 = false;
            this.i1 = i;
            this.h1 = i2;
            this.n1 = j;
            this.p1 = j2;
            this.q1 = wb7Var;
            if (k97Var2 == null) {
                c2 = 0;
            } else {
                c2 = k97.c2(i, k97Var2.k, false, false);
            }
            this.o1 = c2;
            this.r1 = k97Var;
            this.s1 = k97Var2;
            this.t1 = storyItem;
            this.u1 = gcaVar;
            this.j1 = null;
            this.k1 = null;
            this.l1 = 0L;
            this.m1 = 0;
            this.w1 = 0L;
            this.C1 = (byte) 0;
            xr6 xr6Var = new xr6(this, i, j, i2, (byte) 0);
            this.H1 = xr6Var;
            if (z2) {
                j4 = 500;
            } else {
                j4 = 50;
            }
            ul.f3(xr6Var, j4);
        } else {
            if (j21.a) {
                if4.b("AudioRecorder legacy selected: account=" + i + ", dialog=" + j + ", guid=" + i2);
            }
            vr6 vr6Var = new vr6(this, i, i2, j, j2, wb7Var, k97Var2, k97Var, storyItem, gcaVar);
            this.M1 = vr6Var;
            if (z2) {
                j3 = 500;
            } else {
                j3 = 50;
            }
            this.N1.c(vr6Var, j3);
        }
    }

    public final void C0() {
        if (!this.c0.isEmpty()) {
            ht6 ht6Var = (ht6) this.c0.get(0);
            lmc lmcVar = ht6Var.b;
            synchronized (this.b) {
                if (lmcVar != null) {
                    lmcVar.V = false;
                }
            }
            new Thread(new pa6(ht6Var, (byte) 19)).start();
        }
    }

    public final boolean D() {
        ArrayList arrayList;
        k97 k97Var = this.v0;
        if (k97Var == null || ((!k97.R4(k97Var.k) && !this.v0.h4()) || (arrayList = this.f0) == null || arrayList.size() <= 1 || !this.f0.contains(this.v0) || this.f0.indexOf(this.v0) >= this.f0.size() - 1)) {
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
                    if4.g(e, true);
                }
            }
        }
    }

    public final void E() {
        ImageView imageView = this.J0;
        if (imageView != null) {
            ul.D2(imageView);
            this.J0.setImageDrawable(null);
            this.J0 = null;
        }
    }

    public final void E0(gw1 gw1Var, boolean z, boolean z2) {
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
            if ((this.f != null || this.n != null) && this.e != null && this.s == gw1Var) {
                this.s = null;
                this.Q = false;
                this.w = false;
                this.J = false;
                this.r = false;
                this.M = false;
                Utilities.e.b(new tr6(this, (byte) 3));
                PowerManager.WakeLock wakeLock = this.d;
                if (wakeLock != null && wakeLock.isHeld()) {
                    this.d.release();
                }
            }
        }
    }

    public final void F0(final int i, final int i2, final boolean z, final boolean z2) {
        x30 x30Var;
        if (this.I1) {
            p30 p30Var = this.L1;
            if (p30Var != null) {
                this.L1 = null;
                if (i == 0) {
                    u(false);
                    return;
                }
                this.C1 = i;
                this.D1 = z;
                this.E1 = i2;
                this.F1 = z2;
                p(p30Var);
                return;
            } else if (this.J1) {
                if (this.C1 == 3) {
                    this.C1 = i;
                    this.D1 = z;
                    this.E1 = i2;
                    this.F1 = z2;
                    if (i == 0) {
                        x30 x30Var2 = this.G1;
                        if (x30Var2 != null) {
                            x30Var2.g = false;
                            x30Var2.b.b();
                        }
                        u(false);
                        return;
                    }
                    return;
                }
                return;
            } else if (i == 2 && (x30Var = this.G1) != null && x30Var.b()) {
                this.y0 = false;
                this.r = false;
                this.P = false;
                return;
            } else {
                xr6 xr6Var = this.H1;
                if (xr6Var != null) {
                    ul.r(xr6Var);
                    this.H1 = null;
                }
                this.J1 = true;
                this.C1 = i;
                this.D1 = z;
                this.E1 = i2;
                this.F1 = z2;
                x30 x30Var3 = this.G1;
                if (x30Var3 == null) {
                    u(false);
                } else {
                    k40 k40Var = x30Var3.b;
                    if (i == 0) {
                        x30Var3.g = false;
                        k40Var.b();
                        u(false);
                    } else {
                        x30Var3.g = true;
                        k40Var.getClass();
                        k40.q();
                        int i3 = k40Var.e().a;
                        if (x30Var3.g && (i3 == 3 || i3 == 5)) {
                            x30Var3.g = false;
                            k40Var.h();
                        }
                    }
                }
                try {
                    this.L0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                final int i4 = this.i1;
                final int i5 = this.h1;
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        int i6;
                        ConcurrentHashMap concurrentHashMap = MediaController.W1;
                        yt7 f = yt7.f(i4);
                        Integer valueOf = Integer.valueOf(i5);
                        if (i == 2) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        f.k(yt7.p2, valueOf, Integer.valueOf(i6));
                    }
                });
                return;
            }
        }
        vr6 vr6Var = this.M1;
        ar3 ar3Var = this.N1;
        if (vr6Var != null) {
            ar3Var.a(vr6Var);
            this.M1 = null;
        }
        ar3Var.b(new Runnable() {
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
                    if4.g(e, true);
                    if (mediaController.k1 != null) {
                        if (j21.a) {
                            if4.d("delete voice file");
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
                ul.e3(new nx1(mediaController, b2, (byte) 4));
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
            if (j21.a) {
                if4.b("stop recording internal filename " + this.k1.getPath());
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
            w70.b(mediaController.k1);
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
            if4.g(e, true);
        }
        mediaController.g1 = null;
        mediaController.j1 = null;
        mediaController.k1 = null;
        mediaController.y0 = false;
        mediaController.r = false;
        mediaController.P = false;
    }

    public final boolean H(k97 k97Var) {
        k97 k97Var2;
        boolean z;
        if (k97Var == null || !k97Var.j2) {
            if ((this.j0 != null || this.F0 != null) && k97Var != null && (k97Var2 = this.v0) != null) {
                long j = k97Var2.T;
                if (j != 0 && j == k97Var.T) {
                    z = this.B0;
                } else if (K(k97Var)) {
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
            x30 x30Var = this.G1;
            if (x30Var != null) {
                if (x30Var.b()) {
                    b0(true);
                    l0(true);
                }
                x30 x30Var2 = this.G1;
                k40 k40Var = x30Var2.b;
                k40Var.getClass();
                k40.q();
                int i = k40Var.e().a;
                if (i == 6) {
                    x30Var2.i = !x30Var2.i;
                    return;
                }
                x30Var2.i = false;
                if (i == 3) {
                    x30Var2.b.n();
                    return;
                } else if (i == 5) {
                    k40 k40Var2 = x30Var2.b;
                    k40Var2.getClass();
                    k40.q();
                    if (k40Var2.G == 5) {
                        k40Var2.h.b("resume requested: trim=" + k40Var2.r + ".." + k40Var2.s + ", sourceDurationMs=" + k40Var2.j());
                        k40Var2.p();
                        k40Var2.s(6);
                        i40 i40Var = k40Var2.z;
                        if (i40Var == null) {
                            k40Var2.g(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j = k40Var2.r;
                        long j2 = k40Var2.s;
                        if (j2 >= k40.r(k40Var2.p)) {
                            z2 = true;
                        }
                        k40Var2.k(1);
                        long j3 = ((j2 - j) * 48000) / 1000;
                        k40Var2.p = j3;
                        k40Var2.r = 0L;
                        k40Var2.s = k40.r(j3);
                        k40Var2.d();
                        k40Var2.h.b("resume prefix selected: source=" + i40Var.b.getName() + ", trim=" + j + ".." + j2);
                        File file = i40Var.b;
                        if (z2) {
                            j2 = -1;
                        }
                        k40Var2.u(j, j2, file);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        this.N1.b(new ur6(this, z, (byte) 0));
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
        k97 k97Var;
        int i2;
        k97 k97Var2;
        int i3 = this.V0;
        int i4 = 0;
        if (ConnectionsManager.getInstance(uic.t0).getConnectionState() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.V0 += i;
        if (z) {
            while (this.V0 < arrayList.size() && (i2 = this.V0) >= 0 && ((k97Var2 = (k97) arrayList.get(i2)) == null || !k97Var2.z0)) {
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
                    k97Var = (k97) arrayList.get(i6);
                    if (k97Var == null && k97Var.z0) {
                        break;
                    }
                    this.V0 += i;
                } else {
                    if (i6 < i3) {
                        break;
                    }
                    k97Var = (k97) arrayList.get(i6);
                    if (k97Var == null) {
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
            x30 x30Var = this.G1;
            if (x30Var != null && x30Var.b()) {
                return true;
            }
            return false;
        }
        return this.e1;
    }

    public final void J0() {
        k97 k97Var = this.v0;
        if (k97Var != null && G() && this.i0 && (k97.R4(k97Var.k) || k97Var.J3())) {
            V(k97Var);
        }
        this.i0 = false;
    }

    public final boolean K(k97 k97Var) {
        boolean z;
        boolean z2;
        k97 k97Var2 = this.v0;
        if (k97Var2 != null && k97.B0(k97Var2.k) == k97.B0(k97Var.k) && this.v0.f1() == k97Var.f1()) {
            if (this.v0.T == 0) {
                z = true;
            } else {
                z = false;
            }
            if (k97Var.T == 0) {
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

    public final void L0(k97 k97Var, int[] iArr, boolean z, boolean z2, int i) {
        k97 k97Var2;
        if (this.F0 != null) {
            if (i != 4 && i != 1) {
                try {
                    this.K0.getWindow().addFlags(128);
                } catch (Exception e) {
                    if4.g(e, true);
                }
            } else {
                try {
                    this.K0.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
            }
            ns6 ns6Var = this.d1;
            if (i == 3) {
                this.G0 = true;
                k97 k97Var3 = this.v0;
                if (k97Var3 != null && (k97.L4(k97Var3.k) || this.v0.h4())) {
                    ul.r(ns6Var);
                    df4.H(k97Var.K1).b0(this.v0.F0(), true, false);
                }
                this.Q0 = true;
            } else if (i == 2) {
                if (z2 && (k97Var2 = this.v0) != null) {
                    if (k97.L4(k97Var2.k) || this.v0.h4()) {
                        if (this.G0) {
                            ns6Var.run();
                        } else {
                            ul.f3(ns6Var, 1000L);
                        }
                    }
                }
            } else if (this.F0.c0() && i == 4) {
                k97 k97Var4 = this.v0;
                if (k97Var4 != null && k97.L4(k97Var4.k) && !z && (iArr == null || iArr[0] < 4)) {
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
            File A = df4.A(1);
            File file3 = new File(A, System.currentTimeMillis() + "_" + df4.s(null, tL_document));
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

    public final void N(final int i, final int i2, long j, long j2, wb7 wb7Var, k97 k97Var, k97 k97Var2, TL_stories.StoryItem storyItem, gca gcaVar) {
        String absolutePath;
        if (this.f1 != null) {
            ul.e3(new Runnable(this) {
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
                            yt7.f(i4).k(159, Integer.valueOf(i3));
                            return;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            yt7.f(i4).k(159, Integer.valueOf(i3));
                            return;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            yt7.f(i4).k(159, Integer.valueOf(i3));
                            return;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            yt7.f(i4).k(158, Integer.valueOf(i3), Boolean.TRUE);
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
        tL_document.id = fma.p();
        this.g1.user_id = uic.h(i).e();
        TLRPC.TL_document tL_document2 = this.g1;
        tL_document2.mime_type = "audio/ogg";
        tL_document2.file_reference = new byte[0];
        fma.x();
        File A = df4.A(1);
        this.k1 = new File(A, System.currentTimeMillis() + "_" + df4.s(null, this.g1));
        df4.A(4).mkdirs();
        if (j21.a) {
            if4.b("start recording internal " + this.k1.getPath() + " " + this.k1.exists());
        }
        File file = this.k1;
        Set set = w70.a;
        if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
            w70.a.add(absolutePath);
        }
        try {
            if (startRecord(this.k1.getPath(), this.B1) == 0) {
                ul.e3(new Runnable(this) {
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
                                yt7.f(i4).k(159, Integer.valueOf(i3));
                                return;
                            case 1:
                                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                                mediaController.M1 = null;
                                yt7.f(i4).k(159, Integer.valueOf(i3));
                                return;
                            case 2:
                                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                                mediaController.M1 = null;
                                yt7.f(i4).k(159, Integer.valueOf(i3));
                                return;
                            default:
                                ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                                mediaController.M1 = null;
                                yt7.f(i4).k(158, Integer.valueOf(i3), Boolean.TRUE);
                                return;
                        }
                    }
                });
                if (j21.a) {
                    if4.b("cant init encoder");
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
            this.q1 = wb7Var;
            if (k97Var != null) {
                j3 = k97.c2(this.i1, k97Var.k, false, false);
            }
            this.o1 = j3;
            this.i1 = i;
            this.r1 = k97Var2;
            this.s1 = k97Var;
            this.t1 = storyItem;
            this.u1 = gcaVar;
            this.z1.rewind();
            this.f1.startRecording();
            this.N1.b(this.P1);
            ul.e3(new Runnable(this) {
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
                            yt7.f(i4).k(159, Integer.valueOf(i3));
                            return;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            yt7.f(i4).k(159, Integer.valueOf(i3));
                            return;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            yt7.f(i4).k(159, Integer.valueOf(i3));
                            return;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            yt7.f(i4).k(158, Integer.valueOf(i3), Boolean.TRUE);
                            return;
                    }
                }
            });
        } catch (Exception e) {
            if4.g(e, true);
            this.g1 = null;
            stopRecord();
            w70.b(this.k1);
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
                if4.g(e2, true);
            }
            l0(false);
            ul.e3(new Runnable(this) {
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
                            yt7.f(i4).k(159, Integer.valueOf(i3));
                            return;
                        case 1:
                            ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                            mediaController.M1 = null;
                            yt7.f(i4).k(159, Integer.valueOf(i3));
                            return;
                        case 2:
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.M1 = null;
                            yt7.f(i4).k(159, Integer.valueOf(i3));
                            return;
                        default:
                            ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                            mediaController.M1 = null;
                            yt7.f(i4).k(158, Integer.valueOf(i3), Boolean.TRUE);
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
            if (j21.a) {
                if4.b("stop recording recordingAudioFileToSend == null in queue");
                return;
            }
            return;
        }
        if (j21.a) {
            if4.b("stop recording internal in queue " + M.exists() + " " + M.length());
        }
        ul.e3(new Runnable() {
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
                boolean z4 = j21.a;
                File file3 = M;
                if (z4) {
                    if4.b("stop recording internal ".concat(file3.exists() + " " + file3.length() + "  recordTimeCount " + mediaController.l1 + " writedFrames" + mediaController.m1));
                }
                if (!file3.exists()) {
                    if4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController.l1 + " writedFrames" + mediaController.m1), true);
                }
                yw6.d0(mediaController.i1).E1(mediaController.n1, mediaController.o1, null);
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
                        k97 k97Var = mediaController.r1;
                        k97 k97Var2 = mediaController.s1;
                        if (z2) {
                            i3 = Integer.MAX_VALUE;
                        } else {
                            i3 = 0;
                        }
                        c = 1;
                        b = 2;
                        z3 = false;
                        tea f = tea.f(tL_document2, null, absolutePath, j2, k97Var, k97Var2, null, null, null, null, z, i2, 0, i3, null, null, false);
                        f.R = mediaController.p1;
                        f.T = mediaController.q1;
                        f.H = mediaController.t1;
                        f.K = mediaController.u1;
                        f.Q = 0L;
                        vea.B(mediaController.i1).q0(f);
                    } else {
                        c = 1;
                        b = 2;
                        z3 = false;
                    }
                    yt7 f2 = yt7.f(mediaController.i1);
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
                    f2.k(yt7.t2, objArr);
                } else {
                    z3 = false;
                    yt7.f(mediaController.i1).k(yt7.u2, Integer.valueOf(mediaController.h1), Boolean.FALSE, Integer.valueOf((int) j));
                    w70.b(file3);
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
            ul.e3(new zg(this, M, z, tL_document, (byte) 24));
        }
    }

    public final void Q() {
        this.j1 = this.k1;
        File A = df4.A(1);
        ls6 ls6Var = new ls6(A, System.currentTimeMillis() + "_" + df4.s(null, this.g1), (byte) 1);
        this.k1 = ls6Var;
        if (startRecord(ls6Var.getPath(), this.B1) == 0) {
            ul.e3(new tr6(this, (byte) 6));
            if (j21.a) {
                if4.b("cant resume audio encoder");
                return;
            }
            return;
        }
        ul.e3(new tr6(this, (byte) 7));
    }

    public final void S() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.S():void");
    }

    public final boolean U(k97 k97Var, boolean z) {
        if ((this.j0 != null || this.F0 != null) && k97Var != null && this.v0 != null && K(k97Var)) {
            D0();
            try {
                if (this.j0 != null) {
                    if (z && !yo.w() && !k97.R4(this.v0.k) && this.v0.M0() * (1.0f - this.v0.b0) > 1.0d && LaunchActivity.G1) {
                        ValueAnimator valueAnimator = this.R1;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            this.R1.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        this.R1 = ofFloat;
                        ofFloat.addUpdateListener(this.S1);
                        this.R1.setDuration(300L);
                        this.R1.addListener(new xw4(this, (byte) 20));
                        this.R1.start();
                    } else {
                        this.j0.f0();
                    }
                } else {
                    inc incVar = this.F0;
                    if (incVar != null) {
                        incVar.f0();
                    }
                }
                this.h0 = true;
                yt7.f(this.v0.K1).k(yt7.i2, Integer.valueOf(this.v0.f1()));
                try {
                    yo.b(1);
                    if (!this.U1) {
                        if (fj2.x().A()) {
                            fj2.x().L(x());
                        }
                        yo.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    if4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                if4.g(e2, true);
                this.h0 = false;
            }
        }
        return false;
    }

    public final boolean V(final defpackage.k97 r44) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.V(k97):boolean");
    }

    public final void W(int i) {
        int i2 = this.V0;
        if (i2 >= 0) {
            ArrayList arrayList = this.S0;
            if (i2 < arrayList.size()) {
                this.V0 = i;
                this.C0 = true;
                k97 k97Var = (k97) arrayList.get(i);
                if (this.v0 != null && !K(k97Var)) {
                    this.v0.H5();
                }
                V(k97Var);
            }
        }
    }

    public final void X(boolean z) {
        ArrayList arrayList;
        boolean z2;
        int i;
        int i2;
        if (fma.I0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (z && (((i2 = fma.N0) == 2 || (i2 == 1 && arrayList.size() == 1)) && !this.W0)) {
            m(false, false, false, false);
            int i3 = this.V0;
            if (i3 >= 0 && i3 < arrayList.size()) {
                k97 k97Var = (k97) arrayList.get(this.V0);
                k97Var.b0 = 0.0f;
                k97Var.i0 = 0;
                V(k97Var);
                return;
            }
            return;
        }
        if (this.R0 != null) {
            if (!fma.J0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = fma.J0;
        }
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        if (I0(i, arrayList) && z && fma.N0 == 0 && !this.W0) {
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
                        if4.g(e, true);
                    }
                    ul.r(this.d1);
                    df4.H(this.v0.K1).b0(this.v0.F0(), true, false);
                } else {
                    return;
                }
            } else {
                at6 at6Var = this.x0;
                if (at6Var != null) {
                    at6Var.a();
                    this.x0 = null;
                }
                try {
                    this.j0.l0();
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
                this.j0 = null;
                svb.N1(this.v0);
            }
            D0();
            this.h0 = true;
            k97 k97Var2 = this.v0;
            k97Var2.b0 = 0.0f;
            k97Var2.i0 = 0;
            yt7.f(k97Var2.K1).k(yt7.g2, Integer.valueOf(this.v0.f1()), 0);
            yt7.f(this.v0.K1).k(yt7.i2, Integer.valueOf(this.v0.f1()));
            return;
        }
        int i4 = this.V0;
        if (i4 >= 0 && i4 < arrayList.size()) {
            k97 k97Var3 = this.v0;
            if (k97Var3 != null) {
                k97Var3.H5();
            }
            this.C0 = true;
            V((k97) arrayList.get(this.V0));
        }
    }

    public final void Y() {
        ArrayList arrayList;
        int i;
        boolean z;
        int i2;
        if (fma.I0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (!arrayList.isEmpty() && (i = this.V0) >= 0 && i < arrayList.size()) {
            k97 k97Var = (k97) arrayList.get(this.V0);
            if (k97Var.i0 > 10) {
                k0(k97Var, 0.0f);
                return;
            }
            if (this.R0 != null) {
                if (!fma.J0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = fma.J0;
            }
            if (z) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            I0(i2, arrayList);
            if (this.V0 < arrayList.size()) {
                this.C0 = true;
                V((k97) arrayList.get(this.V0));
            }
        }
    }

    public final void Z(boolean z) {
        gca gcaVar;
        long j;
        if (this.g1 != null) {
            H0(false);
        } else if (z) {
            int currentAccount = this.s.getCurrentAccount();
            long a = this.s.a();
            gw1 gw1Var = this.s;
            k97 k97Var = gw1Var.m4;
            int classGuid = gw1Var.getClassGuid();
            gw1 gw1Var2 = this.s;
            wb7 wb7Var = null;
            if (gw1Var2 != null) {
                gcaVar = gw1Var2.X6();
            } else {
                gcaVar = null;
            }
            gw1 gw1Var3 = this.s;
            if (gw1Var3 != null) {
                j = gw1Var3.j7();
            } else {
                j = 0;
            }
            gw1 gw1Var4 = this.s;
            if (gw1Var4 != null) {
                wb7Var = gw1Var4.y5;
            }
            B0(currentAccount, a, null, k97Var, null, classGuid, false, gcaVar, j, wb7Var);
        } else {
            F0(2, 0, false, false);
        }
    }

    public final boolean a0() {
        p30 p30Var = this.L1;
        if (p30Var != null) {
            File file = (File) p30Var.b;
            w70.b(file);
            file.delete();
            c0();
            return true;
        }
        x30 x30Var = this.G1;
        if (x30Var != null && x30Var.b()) {
            this.G1 = null;
            if (!x30Var.a()) {
                x30Var.b.o();
                x30Var.h = true;
            }
            c0();
            return true;
        }
        return false;
    }

    public final void b() {
        k97 k97Var;
        ArrayList arrayList = this.S0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            ArrayList arrayList3 = this.U0;
            arrayList3.clear();
            int i = this.V0;
            if (i >= 0 && i < arrayList.size()) {
                k97Var = (k97) arrayList.get(this.V0);
                arrayList2.remove(this.V0);
            } else {
                k97Var = null;
            }
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                int nextInt = Utilities.b.nextInt(arrayList2.size());
                arrayList3.add((k97) arrayList2.get(nextInt));
                arrayList2.remove(nextInt);
            }
            if (k97Var != null) {
                arrayList3.add(k97Var);
                this.V0 = arrayList3.size() - 1;
            }
        }
    }

    public final void b0(boolean z) {
        boolean z2 = this.W;
        d10 d10Var = this.a;
        if (z) {
            if (!z2 && fma.A0 && xv7.p0.requestAudioFocus(d10Var, 3, 2) == 1) {
                this.W = true;
            }
        } else if (z2) {
            xv7.p0.abandonAudioFocus(d10Var);
            this.W = false;
        }
    }

    public final boolean c() {
        k97 k97Var = this.v0;
        if (k97Var != null) {
            if ((k97Var.J3() || k97.R4(this.v0.k) || this.v0.h4()) && !this.v0.S4() && !this.v0.g4()) {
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

    public final void d(k97 k97Var) {
        if (k97Var != null && !this.c0.isEmpty()) {
            for (int i = 0; i < this.c0.size(); i++) {
                ht6 ht6Var = (ht6) this.c0.get(i);
                k97 k97Var2 = ht6Var.a;
                if (k97Var2.T(k97Var) && k97Var2.K1 == k97Var.K1) {
                    if (i == 0) {
                        synchronized (this.b) {
                            ht6Var.b.V = true;
                        }
                        return;
                    }
                    this.a0.remove((ht6) this.c0.remove(i));
                    f(true);
                    return;
                }
            }
        }
    }

    public final boolean d0() {
        ArrayList arrayList;
        int i;
        k97 k97Var;
        ft6 ft6Var = this.V1;
        if (ft6Var != null) {
            k97 k97Var2 = ft6Var.a;
            this.V1 = null;
            if (fma.I0) {
                arrayList = this.U0;
            } else {
                arrayList = this.S0;
            }
            if (arrayList != null && (i = this.V0) >= 0 && i < arrayList.size() && (k97Var = (k97) arrayList.get(this.V0)) != null && k97.B0(k97Var.k) == k97.B0(k97Var2.k) && k97Var.f1() == k97Var2.f1()) {
                this.C0 = false;
                float f = ft6Var.b;
                k97Var.c0 = f;
                k97Var.b0 = f;
                k97Var.d0 = ft6Var.c;
                k97Var.i0 = ft6Var.d;
                V(k97Var);
                U(k97Var, false);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lh7 lh7Var;
        k97 k97Var;
        ArrayList arrayList;
        char c;
        int indexOf;
        int i3 = 0;
        if (i != yt7.a2 && i != yt7.T1) {
            if (i == yt7.v) {
                if (!((Boolean) objArr[2]).booleanValue()) {
                    long longValue = ((Long) objArr[1]).longValue();
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    k97 k97Var2 = this.v0;
                    if (k97Var2 != null && longValue == k97Var2.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(k97Var2.f1()))) {
                        m(true, true, false, false);
                    }
                    ArrayList arrayList3 = this.f0;
                    if (arrayList3 != null && !arrayList3.isEmpty() && longValue == ((k97) this.f0.get(0)).k.peer_id.channel_id) {
                        while (i3 < arrayList2.size()) {
                            Integer num = (Integer) arrayList2.get(i3);
                            k97 k97Var3 = (k97) this.g0.get(num.intValue());
                            this.g0.remove(num.intValue());
                            if (k97Var3 != null) {
                                this.f0.remove(k97Var3);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == yt7.g0) {
                long longValue2 = ((Long) objArr[0]).longValue();
                k97 k97Var4 = this.v0;
                if (k97Var4 != null && k97.B0(k97Var4.k) == longValue2) {
                    m(false, true, false, false);
                    return;
                }
                return;
            } else {
                int i4 = yt7.M0;
                int[] iArr = this.c1;
                HashMap hashMap = this.T0;
                ArrayList arrayList4 = this.S0;
                if (i == i4) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    long longValue4 = ((Long) objArr[3]).longValue();
                    k97 k97Var5 = this.v0;
                    if (k97Var5 != null && k97Var5.J3() && k97.B0(this.v0.k) == longValue3 && this.b1 == longValue4 && !this.v0.r1) {
                        arrayList4.addAll(0, (ArrayList) objArr[1]);
                        arrayList4.addAll((ArrayList) objArr[2]);
                        int size = arrayList4.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            k97 k97Var6 = (k97) arrayList4.get(i5);
                            hashMap.put(Integer.valueOf(k97Var6.f1()), k97Var6);
                            iArr[0] = Math.min(iArr[0], k97Var6.f1());
                        }
                        x0();
                        if (fma.I0) {
                            b();
                        } else {
                            k97 k97Var7 = this.v0;
                            if (k97Var7 != null && (indexOf = arrayList4.indexOf(k97Var7)) >= 0) {
                                this.V0 = indexOf;
                            }
                        }
                        this.a1 = ConnectionsManager.generateClassGuid();
                        return;
                    }
                    return;
                }
                int i6 = yt7.X;
                int i7 = yt7.N0;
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
                            k97 k97Var8 = (k97) arrayList5.get(i9);
                            if (!k97Var8.S4() && !hashMap.containsKey(Integer.valueOf(k97Var8.f1()))) {
                                i8++;
                                arrayList4.add(0, k97Var8);
                                hashMap.put(Integer.valueOf(k97Var8.f1()), k97Var8);
                                iArr[c] = Math.min(iArr[c], k97Var8.f1());
                            }
                        }
                        x0();
                        int indexOf2 = arrayList4.indexOf(this.v0);
                        if (indexOf2 >= 0) {
                            this.V0 = indexOf2;
                        }
                        this.Y0 = false;
                        if (fma.I0) {
                            b();
                        }
                        if (i8 != 0) {
                            yt7.f(this.v0.K1).k(i7, Integer.valueOf(i8));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    if (!((Boolean) objArr[2]).booleanValue() && (arrayList = this.f0) != null && !arrayList.isEmpty() && ((Long) objArr[0]).longValue() == k97.B0(((k97) this.f0.get(0)).k)) {
                        ArrayList arrayList6 = (ArrayList) objArr[1];
                        while (i3 < arrayList6.size()) {
                            k97 k97Var9 = (k97) arrayList6.get(i3);
                            if ((k97.R4(k97Var9.k) || k97Var9.h4()) && !k97Var9.S4() && !k97Var9.g4() && (!this.e0 || (k97Var9.k.media_unread && !k97Var9.O3()))) {
                                this.f0.add(k97Var9);
                                this.g0.put(k97Var9.f1(), k97Var9);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                } else if (i == yt7.M4) {
                    inc incVar = (inc) objArr[0];
                    if (this.F0 != incVar && this.j0 != incVar) {
                        k97 k97Var10 = this.v0;
                        if (k97Var10 != null && H(k97Var10) && !G() && (k97Var10.J3() || k97.R4(k97Var10.k))) {
                            this.i0 = true;
                        }
                        U(k97Var10, true);
                        return;
                    }
                    return;
                } else if (i == yt7.X3 && (lh7Var = this.R0) != null && objArr[0] == lh7Var) {
                    int size2 = lh7Var.c.size() - arrayList4.size();
                    arrayList4.clear();
                    arrayList4.addAll(this.R0.c);
                    x0();
                    if (fma.I0) {
                        b();
                    } else {
                        k97 k97Var11 = this.v0;
                        if (k97Var11 != null) {
                            int indexOf3 = arrayList4.indexOf(k97Var11);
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
                                    V((k97) arrayList4.get(0));
                                }
                            }
                        }
                    }
                    if (size2 != 0 && (k97Var = this.v0) != null) {
                        yt7.f(k97Var.K1).k(i7, Integer.valueOf(size2));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
        }
        String str = (String) objArr[0];
        k97 k97Var12 = this.v0;
        if (k97Var12 != null && k97Var12.K1 == i2 && df4.s(null, k97Var12.F0()).equals(str)) {
            if (this.B0) {
                this.C0 = true;
                V(this.v0);
            } else if (this.E0 == null) {
                try {
                    df4.H(uic.t0);
                    this.E0 = k10.a(df4.O(this.v0.k, false, true));
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
        }
    }

    public final void e(k97 k97Var) {
        byte b;
        int i;
        int requestAudioFocus;
        if (!k97.R4(k97Var.k) && !k97Var.h4()) {
            b = 1;
        } else if (this.M) {
            b = 3;
        } else {
            b = 2;
        }
        if (this.V != b) {
            this.V = b;
            if (b == 3) {
                requestAudioFocus = xv7.p0.requestAudioFocus(this, 0, 1);
            } else {
                AudioManager audioManager = xv7.p0;
                if (b == 2 && !fma.B0) {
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
        k97 k97Var;
        inc incVar = this.j0;
        if (incVar != null && (k97Var = this.v0) != null && !this.h0) {
            if (incVar.d != null && incVar.M == 2) {
                m(false, false, false, false);
                V(k97Var);
                return;
            }
            incVar.g0();
        }
    }

    public final void f(boolean z) {
        ht6 ht6Var;
        if (!this.a0.isEmpty()) {
            ht6Var = (ht6) this.a0.get(0);
            this.b0 = ht6Var;
        } else {
            ht6Var = null;
            this.b0 = null;
        }
        if (ht6Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, VideoEncodingService.class));
                } catch (Exception e) {
                    if4.g(e, true);
                }
            } else if (z) {
                ht6 ht6Var2 = z().b0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != ht6Var2) {
                    if (ht6Var2 != null) {
                        videoEncodingService.a(ht6Var2);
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
        ss3 q = ss3.q(i);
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
        if (fma.I0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (arrayList != null && arrayList.size() >= 2) {
            if (this.R0 != null) {
                if (!fma.J0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = fma.J0;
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
                k97 k97Var = (k97) arrayList.get(i2);
                File file = null;
                if (!TextUtils.isEmpty(k97Var.k.attachPath)) {
                    File file2 = new File(k97Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    df4.H(i);
                    O = df4.O(k97Var.k, false, true);
                }
                O.exists();
                if (O != file && !O.exists() && k97Var.J3()) {
                    df4 H = df4.H(i);
                    TLRPC.Document F0 = k97Var.F0();
                    if (!k97.S5(k97Var.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, k97Var, 0, i3);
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
                k97 k97Var = (k97) this.f0.get(1);
                String str = k97Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(k97Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    df4.H(i);
                    O = df4.O(k97Var.k, false, true);
                }
                O.exists();
                if (O != file && !O.exists()) {
                    df4 H = df4.H(i);
                    TLRPC.Document F0 = k97Var.F0();
                    if (!k97.S5(k97Var.k)) {
                        i2 = 0;
                    }
                    H.Z(F0, k97Var, 0, i2);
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
        x30 x30Var;
        x30 x30Var2;
        if (this.I1) {
            xr6 xr6Var = this.H1;
            if (xr6Var != null) {
                ul.r(xr6Var);
                this.H1 = null;
            }
            if (!z && (x30Var2 = this.G1) != null) {
                z2 = x30Var2.a();
            } else {
                z2 = false;
            }
            if (!z2 && (x30Var = this.G1) != null) {
                x30Var.g = false;
                x30Var.b.b();
            }
            if (z2 && (file3 = this.k1) != null) {
                w70.b(file3);
            }
            u(!z);
            return;
        }
        this.g1 = null;
        w70.b(this.k1);
        if (z && (file2 = this.k1) != null) {
            try {
                file2.delete();
            } catch (Exception e) {
                if4.g(e, true);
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

    public final boolean j0(k97 k97Var, boolean z, boolean z2, boolean z3) {
        lmc lmcVar;
        if (k97Var != null) {
            lmcVar = k97Var.r0;
        } else {
            lmcVar = null;
        }
        if (k97Var != null && lmcVar != null) {
            ArrayList arrayList = this.c0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(k97Var.k.attachPath).delete();
                }
            }
            ?? obj = new Object();
            obj.a = k97Var;
            obj.c = k97Var.K1;
            obj.b = lmcVar;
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
            ss3 q = ss3.q(i);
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

    public final void k0(k97 k97Var, float f) {
        k97 k97Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && k97Var != null && k97Var2 != null && K(k97Var)) {
            try {
                inc incVar = this.j0;
                if (incVar != null) {
                    long U = incVar.U();
                    if (U == -9223372036854775807L) {
                        this.u0 = f;
                    } else {
                        k97Var2.b0 = f;
                        long j = (int) (((float) U) * f);
                        this.j0.p0(j, false);
                        k97Var2.e0 = j;
                        if (!this.U1) {
                            yo.x(j);
                        }
                    }
                } else {
                    inc incVar2 = this.F0;
                    if (incVar2 != null) {
                        incVar2.o0(((float) incVar2.U()) * f);
                        if (!this.U1) {
                            yo.x(((float) this.F0.U()) * f);
                        }
                    }
                }
                yt7.f(k97Var.K1).k(yt7.k2, Integer.valueOf(k97Var2.f1()), Float.valueOf(f));
            } catch (Exception e) {
                if4.g(e, true);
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
            kv9 kv9Var = this.I0;
            if (z) {
                if (kv9Var != null) {
                    bitmap = kv9Var.a.d();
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
                        this.M0.addView(this.J0, n0f.c(-1.0f, -1));
                    }
                    o();
                    return;
                }
                return;
            }
            if (kv9Var == null) {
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
        boolean z = fma.I0;
        if (i == 2) {
            fma.I0 = true;
            fma.J0 = false;
        } else if (i == 1) {
            fma.J0 = true;
            fma.I0 = false;
        } else {
            fma.J0 = false;
            fma.I0 = false;
        }
        MediaController z2 = z();
        k97 k97Var = z2.v0;
        if (k97Var != null && k97Var.J3()) {
            z2.g(z2.v0.K1);
        }
        SharedPreferences.Editor edit = qh7.e1().edit();
        edit.putBoolean("shuffleMusic", fma.I0);
        edit.putBoolean("playOrderReversed", fma.J0);
        edit.apply();
        boolean z3 = fma.I0;
        if (z != z3) {
            if (z3) {
                b();
                return;
            }
            k97 k97Var2 = this.v0;
            if (k97Var2 != null) {
                int indexOf = this.S0.indexOf(k97Var2);
                this.V0 = indexOf;
                if (indexOf == -1) {
                    n();
                    m(true, true, false, false);
                }
            }
        }
    }

    public final void o() {
        kv9 kv9Var = this.I0;
        if (kv9Var != null) {
            this.I0 = null;
            kv9Var.a();
        }
    }

    public final void o0(boolean z, float f) {
        String str;
        float f2;
        String str2;
        if (z) {
            if (this.r0 >= 6.0f && f == 1.0f && this.v0 != null) {
                this.j0.f0();
                k97 k97Var = this.v0;
                ul.f3(new vt(this, k97Var, k97Var.b0, (byte) 1), 50L);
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
        inc incVar = this.j0;
        if (incVar != null) {
            incVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            inc incVar2 = this.F0;
            if (incVar2 != null) {
                incVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor edit = qh7.e1().edit();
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
        yt7.e().k(yt7.O4, new Object[0]);
        if (!this.U1) {
            yo.B(f);
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
        ul.e3(new kn3(this, i, (byte) 21));
    }

    @Override
    public final void onSensorChanged(android.hardware.SensorEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.onSensorChanged(android.hardware.SensorEvent):void");
    }

    public final void p(p30 p30Var) {
        byte[] bArr;
        TLRPC.TL_document tL_document;
        int i;
        File file = (File) p30Var.b;
        this.k1 = file;
        long j = p30Var.a;
        this.l1 = j;
        byte[] bArr2 = (byte[]) p30Var.c;
        String str = null;
        if (bArr2 == null) {
            bArr = null;
        } else {
            bArr = (byte[]) bArr2.clone();
        }
        K0(file, j, bArr);
        if (this.C1 == 3) {
            this.L1 = p30Var;
            x30 x30Var = this.G1;
            if (x30Var != null) {
                x30Var.b.o();
                x30Var.h = true;
                this.G1 = null;
            }
            b0(false);
            l0(false);
            return;
        }
        yw6.d0(this.i1).E1(this.n1, this.o1, null);
        if (this.C1 == 1) {
            TLRPC.TL_document tL_document2 = this.g1;
            String absolutePath = file.getAbsolutePath();
            long j2 = this.n1;
            k97 k97Var = this.r1;
            k97 k97Var2 = this.s1;
            boolean z = this.D1;
            int i2 = this.E1;
            if (this.F1) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            tea f = tea.f(tL_document2, null, absolutePath, j2, k97Var, k97Var2, null, null, null, null, z, i2, 0, i, null, null, false);
            f.R = this.p1;
            f.T = this.q1;
            f.H = this.t1;
            f.K = this.u1;
            f.Q = 0L;
            vea.B(this.i1).q0(f);
        }
        yt7 f2 = yt7.f(this.i1);
        Integer valueOf = Integer.valueOf(this.h1);
        if (this.C1 == 2) {
            TLRPC.TL_document tL_document3 = this.g1;
            str = file.getAbsolutePath();
            tL_document = tL_document3;
        } else {
            tL_document = null;
        }
        f2.k(yt7.t2, valueOf, tL_document, str);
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
            inc incVar = this.j0;
            float f2 = 0.0f;
            if (incVar != null) {
                if (!yo.w()) {
                    f2 = f * this.Q1;
                }
                incVar.A0(f2);
                return;
            }
            inc incVar2 = this.F0;
            if (incVar2 != null) {
                if (yo.w()) {
                    f = 0.0f;
                }
                incVar2.A0(f);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final boolean q0(ArrayList arrayList, k97 k97Var, long j, boolean z, dt6 dt6Var, long j2) {
        HashMap hashMap;
        k97 k97Var2 = this.v0;
        ArrayList arrayList2 = this.S0;
        if (k97Var2 == k97Var) {
            int indexOf = arrayList2.indexOf(k97Var);
            if (indexOf >= 0) {
                this.V0 = indexOf;
            }
            return V(k97Var);
        }
        this.W0 = !z;
        this.Z0 = j;
        this.C0 = !arrayList2.isEmpty();
        n();
        this.D0 = dt6Var;
        this.b1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && ai3.B(k97.B0(((k97) arrayList.get(0)).k))) {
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
            k97 k97Var3 = (k97) arrayList.get(size);
            if (k97Var3.J3()) {
                int f1 = k97Var3.f1();
                if (f1 > 0 || z2) {
                    i = Math.min(i, f1);
                    i2 = Math.max(i2, f1);
                }
                arrayList2.add(k97Var3);
                hashMap.put(Integer.valueOf(f1), k97Var3);
            }
            size--;
        }
        x0();
        int indexOf2 = arrayList2.indexOf(k97Var);
        this.V0 = indexOf2;
        if (indexOf2 == -1) {
            n();
            this.V0 = arrayList2.size();
            arrayList2.add(k97Var);
            hashMap.put(Integer.valueOf(k97Var.f1()), k97Var);
        }
        if (k97Var.J3() && !k97Var.r1) {
            if (fma.I0) {
                b();
            }
            if (z) {
                if (this.D0 == null) {
                    final yw6 d0 = yw6.d0(k97Var.K1);
                    final long B0 = k97.B0(k97Var.k);
                    final long j3 = this.b1;
                    final long j4 = i;
                    final long j5 = i2;
                    d0.getMessagesStorage().a.b(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.ew6.run():void");
                        }
                    });
                } else {
                    this.a1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return V(k97Var);
    }

    public final void r0(boolean z) {
        ap4 ap4Var;
        float f;
        float f2;
        kv9 kv9Var = this.I0;
        if (kv9Var != null && (ap4Var = kv9Var.a.e) != null && ap4Var.P != z && ap4Var.j != null) {
            ap4Var.P = z;
            if (z) {
                ap4Var.d();
            }
            AnimatorSet animatorSet = ap4Var.Q;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            ap4Var.Q = animatorSet2;
            animatorSet2.setDuration(150L);
            ap4Var.Q.setInterpolator(n63.f);
            AnimatorSet animatorSet3 = ap4Var.Q;
            zo4 zo4Var = ap4Var.j;
            Property property = View.ALPHA;
            float f3 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(zo4Var, property, f);
            zo4 zo4Var2 = ap4Var.j;
            Property property2 = View.SCALE_X;
            if (z) {
                f2 = 0.8f;
            } else {
                f2 = 1.0f;
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(zo4Var2, property2, f2);
            zo4 zo4Var3 = ap4Var.j;
            Property property3 = View.SCALE_Y;
            if (z) {
                f3 = 0.8f;
            }
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(zo4Var3, property3, f3));
            ap4Var.Q.start();
        }
    }

    public final void s0(TextureView textureView, ay ayVar, FrameLayout frameLayout, boolean z) {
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
                if (ayVar != null && ayVar.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.N0 = z2;
                this.H0 = textureView;
                if (this.I0 == null) {
                    this.F0.z0(textureView);
                }
                this.M0 = ayVar;
                this.O0 = frameLayout;
                if (this.Q0 && ayVar != null) {
                    ayVar.a(this.P0, 0);
                }
            }
        }
    }

    public final void t0() {
        this.M = true;
        AudioManager audioManager = xv7.p0;
        audioManager.setBluetoothScoOn(false);
        audioManager.setSpeakerphoneOn(false);
    }

    public final void u(boolean z) {
        File file;
        b0(false);
        l0(false);
        x30 x30Var = this.G1;
        if (x30Var != null) {
            x30Var.b.o();
            x30Var.h = true;
            this.G1 = null;
        }
        if (!z && (file = this.k1) != null) {
            w70.b(file);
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
                k97 k97Var = (k97) this.f0.get(i);
                this.g0.put(k97Var.f1(), k97Var);
            }
        }
    }

    public final Bitmap w() {
        ay ayVar;
        if (this.H0 != null && (ayVar = this.M0) != null && ayVar.getParent() != null && this.H0.isAvailable()) {
            try {
                return this.H0.getBitmap();
            } catch (Throwable th) {
                if4.g(th, true);
            }
        }
        return null;
    }

    public final void w0(Bitmap bitmap) {
        if (this.F0 != null) {
            kv9 kv9Var = this.I0;
            if (kv9Var == null) {
                if (this.K0 == null) {
                    return;
                }
                kv9 kv9Var2 = new kv9();
                this.I0 = kv9Var2;
                try {
                    kv9Var2.b = kv9Var2.a.i(this.K0, bitmap, true);
                } catch (Exception e) {
                    if4.g(e, true);
                }
                if (kv9Var2.b == null) {
                    this.I0 = null;
                    kv9Var2.a();
                    return;
                }
            } else {
                kv9Var.a.e();
            }
            E();
            this.F0.z0(this.I0.b);
        }
    }

    public final defpackage.kj2 x() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.x():kj2");
    }

    public final void x0() {
        Collections.sort(this.S0, new sd6((byte) 3));
    }

    public final void y0(boolean z) {
        boolean z2;
        k97 k97Var = this.v0;
        if (k97Var != null) {
            int i = 0;
            yt7.f(k97Var.K1).k(yt7.v2, Boolean.valueOf(this.M));
            inc incVar = this.F0;
            if (incVar != null) {
                if (!this.M) {
                    i = 3;
                }
                incVar.w0(i);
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
            inc incVar2 = this.j0;
            if (incVar2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            k97 k97Var2 = this.v0;
            float f = k97Var2.b0;
            int i2 = k97Var2.j0;
            if (!z && incVar2 != null && incVar2.c0() && i2 * f <= 1.0f) {
                k97Var2.b0 = 0.0f;
            } else {
                k97Var2.b0 = f;
            }
            m(false, true, false, false);
            V(k97Var2);
            if (z) {
                if (z2) {
                    ul.f3(new qq6(this, k97Var2, (byte) 3), 100L);
                } else {
                    U(k97Var2, true);
                }
            }
        }
    }

    public final void z0(k97 k97Var) {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
            k97Var.T0();
            Timer timer2 = new Timer();
            this.z0 = timer2;
            timer2.schedule(new k03(this, k97Var, (byte) 2), 0L, 17L);
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
