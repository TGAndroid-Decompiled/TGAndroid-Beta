package org.telegram.messenger;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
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
import android.os.Build;
import android.os.Environment;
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
public class MediaController implements AudioManager.OnAudioFocusChangeListener, ap7, SensorEventListener {
    public static final String[] W1;
    public static final String[] X1;
    public static final ConcurrentHashMap Y1;
    public static Runnable Z1;
    public static hp6 a2;
    public static hp6 b2;
    public static ArrayList c2;
    public static ArrayList d2;
    public static rt e2;
    public static boolean f2;
    public static volatile MediaController g2;
    public static long h2;
    public static final Object i2;
    public static boolean j2;
    public static boolean k2;
    public static int l2;
    public static boolean m2;
    public boolean B0;
    public boolean C0;
    public byte C1;
    public sp6 D0;
    public boolean D1;
    public byte E;
    public g00 E0;
    public int E1;
    public int F;
    public bic F0;
    public boolean F1;
    public int G;
    public boolean G0;
    public u20 G1;
    public long H;
    public TextureView H0;
    public lo6 H1;
    public sq9 I0;
    public boolean I1;
    public boolean J;
    public ImageView J0;
    public boolean J1;
    public boolean K;
    public LaunchActivity K0;
    public boolean K1;
    public ViewGroup L0;
    public m20 L1;
    public boolean M;
    public ix M0;
    public jo6 M1;
    public boolean N;
    public boolean N0;
    public final dp3 N1;
    public boolean O;
    public FrameLayout O0;
    public final dp3 O1;
    public boolean P;
    public float P0;
    public boolean Q;
    public boolean Q0;
    public float Q1;
    public float R;
    public xd7 R0;
    public ValueAnimator R1;
    public sv T1;
    public boolean U1;
    public byte V;
    public int V0;
    public up6 V1;
    public boolean W;
    public boolean W0;
    public boolean X;
    public boolean Y0;
    public boolean Z;
    public long Z0;
    public int a1;
    public wp6 b0;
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
    public i87 q1;
    public boolean r;
    public y57 r1;
    public cv1 s;
    public y57 s1;
    public TL_stories.StoryItem t1;
    public float u0;
    public n7a u1;
    public y57 v0;
    public boolean w;
    public y57 w0;
    public long w1;
    public long x;
    public pp6 x0;
    public int y;
    public boolean y0;
    public final ByteBuffer z1;
    public final zz a = new zz(this, (byte) 1);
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
    public bic j0 = null;
    public bic k0 = null;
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
    public final cp6 d1 = new cp6(this);
    public int h1 = -1;
    public short[] v1 = new short[1024];
    public final Object x1 = new Object();
    public final ArrayList y1 = new ArrayList();
    public int A1 = 1280;
    public char B1 = 48000;
    public final i04 P1 = new i04(this, (byte) 24);
    public final ce0 S1 = new ce0(this, (byte) 8);

    static {
        String str;
        String str2;
        int i = Build.VERSION.SDK_INT;
        if (i <= 28) {
            str = "datetaken";
        } else {
            str = "date_modified";
        }
        W1 = new String[]{"_id", "bucket_id", "bucket_display_name", "_data", str, "orientation", "width", "height", "_size"};
        if (i <= 28) {
            str2 = "datetaken";
        } else {
            str2 = "date_modified";
        }
        X1 = new String[]{"_id", "bucket_id", "bucket_display_name", "_data", str2, "duration", "width", "height", "_size"};
        Y1 = new ConcurrentHashMap();
        c2 = new ArrayList();
        d2 = new ArrayList();
        i2 = new Object();
    }

    public MediaController() {
        dp3 dp3Var = new dp3("recordQueue");
        this.N1 = dp3Var;
        dp3Var.setPriority(10);
        dp3 dp3Var2 = new dp3("fileEncodingQueue");
        this.O1 = dp3Var2;
        dp3Var2.setPriority(10);
        dp3Var.c(new ho6(this, (byte) 0));
        Utilities.e.c(new ho6(this, (byte) 1));
        this.z1 = ByteBuffer.allocateDirect(1920);
        gl.d3(new ho6(this, (byte) 2));
        ContentResolver contentResolver = a.b.getContentResolver();
        try {
            contentResolver.registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, new rd1(null, (byte) 1));
        } catch (Exception e) {
            yc4.g(e, true);
        }
        try {
            contentResolver.registerContentObserver(MediaStore.Images.Media.INTERNAL_CONTENT_URI, true, new rd1(null, (byte) 2));
        } catch (Exception e3) {
            yc4.g(e3, true);
        }
        try {
            contentResolver.registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, new rd1(null, (byte) 1));
        } catch (Exception e4) {
            yc4.g(e4, true);
        }
        try {
            contentResolver.registerContentObserver(MediaStore.Video.Media.INTERNAL_CONTENT_URI, true, new rd1(null, (byte) 2));
        } catch (Exception e5) {
            yc4.g(e5, true);
        }
    }

    public static int C(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            yc4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            yc4.g(th, true);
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
                                yc4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e3) {
                    yc4.g(e3, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e4) {
                yc4.g(e4, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e5) {
                    yc4.g(e5, true);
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
                                    yc4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e3) {
                    yc4.g(e3, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e4) {
                yc4.g(e4, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e5) {
                    yc4.g(e5, true);
                }
            }
            throw th;
        }
    }

    public static void N0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = km8.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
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
            bv3.e(ck9.k(length, "XMP segment too large: "));
        }
    }

    public static void R(int i) {
        synchronized (i2) {
            if (j2) {
                if (!k2 || i != 0) {
                    l2 = i;
                }
                k2 = true;
                return;
            }
            j2 = true;
            Thread thread = new Thread(new gw0(i, (byte) 6));
            thread.setPriority(1);
            thread.start();
        }
    }

    public static int T(int r5, int r6, int r7, int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.T(int, int, int, int, int):int");
    }

    public static void U() {
        if (a2 == null && b2 == null) {
            synchronized (i2) {
                if (!j2) {
                    return;
                }
            }
        }
        if (a.x) {
            f2 = true;
        } else {
            R(0);
        }
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j3);

    public static void g0(String str, String str2, Context context, gfc gfcVar) {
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
                        hdVar2.m(sc6.M0(2131748525, null));
                        hdVar2.setCanceledOnTouchOutside(false);
                        hdVar2.setCancelable(true);
                        hdVar2.setOnCancelListener(new bo1(zArr, (byte) 3));
                        gl.e3(new no6(zArr2, hdVar2, (byte) 1), 250L);
                        hdVar = hdVar2;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        hdVar = null;
                    }
                    new Thread(new ga7(file, file2, zArr, gfcVar, hdVar, zArr2)).start();
                    return;
                }
                return;
            }
            h0(str, context, 0, null, null, gfcVar);
        }
    }

    public static native byte[] getWaveform(String str);

    public static void h0(java.lang.String r12, android.content.Context r13, int r14, java.lang.String r15, java.lang.String r16, defpackage.gfc r17) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.h0(java.lang.String, android.content.Context, int, java.lang.String, java.lang.String, gfc):void");
    }

    public static Uri i0(int i, File file, String str) {
        Uri contentUri;
        try {
            ContentValues contentValues = new ContentValues();
            String E = tc4.E(file);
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
            yc4.g(e, true);
            return null;
        }
    }

    public static native int isOpusFile(String str);

    public static void j0(Context context, k5 k5Var, ArrayList arrayList, lg7 lg7Var) {
        g63 g63Var;
        if (arrayList.isEmpty()) {
            return;
        }
        ?? obj = new Object();
        obj.d = new HashMap();
        obj.a = k5Var;
        obj.c = arrayList;
        obj.s = lg7Var;
        obj.w = ((y57) arrayList.get(0)).I3();
        int i = k5Var.a;
        ep7.f(i).a(obj, ep7.Y1);
        ep7.f(i).a(obj, ep7.X1);
        ep7.f(i).a(obj, ep7.Z1);
        if (PhotoViewer.q0().V0()) {
            g63Var = new g63();
        } else {
            g63Var = null;
        }
        hd hdVar = new hd(2, g63Var, context);
        obj.b = hdVar;
        hdVar.m(sc6.M0(2131748525, null));
        hdVar.setCancelable(true);
        hdVar.I = true;
        hdVar.setOnCancelListener(new cs0(obj, (byte) 12));
        gl.e3(new mp6(obj, (byte) 1), 250L);
        new Thread(new mp6(obj, (byte) 2)).start();
    }

    public static native boolean joinOpusFiles(String str, String str2, String str3);

    public static void m0(boolean r4) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.m0(boolean):void");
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
            yc4.g(e, true);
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
            for (AudioDeviceInfo audioDeviceInfo : dr7.p0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            yc4.g(e, true);
            return false;
        }
    }

    public static boolean w0(int i) {
        im0 im0Var = mkd.b;
        im0Var.a();
        if (im0Var.c) {
            im0Var.a();
            return im0Var.d;
        } else if (!ce7.s1(i).l4.s0.f) {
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
        MediaController mediaController2 = g2;
        if (mediaController2 == null) {
            synchronized (MediaController.class) {
                mediaController = g2;
                if (mediaController == null) {
                    mediaController = new MediaController();
                    g2 = mediaController;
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

    public final void A0(y57 y57Var) {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
            y57Var.S0();
            Timer timer2 = new Timer();
            this.z0 = timer2;
            timer2.schedule(new ry2(this, y57Var, (byte) 2), 0L, 17L);
        }
    }

    public final long B(y57 y57Var) {
        y57 y57Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && y57Var != null && y57Var2 != null && K(y57Var)) {
            try {
                bic bicVar = this.j0;
                if (bicVar != null) {
                    return bicVar.S();
                }
                bic bicVar2 = this.F0;
                if (bicVar2 != null) {
                    return bicVar2.S();
                }
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final void B0(cv1 cv1Var) {
        if (cv1Var != null) {
            if ((this.f != null || this.n != null) && this.e != null) {
                if (!kha.k(false)) {
                    y57 y57Var = this.v0;
                    if (y57Var != null) {
                        if (!y57.Q4(y57Var.k) && !this.v0.g4()) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.s = cv1Var;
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
                    Utilities.e.c(new ho6(this, (byte) 4));
                    this.Q = true;
                }
            }
        }
    }

    public final void C0(int i, long j, y57 y57Var, y57 y57Var2, TL_stories.StoryItem storyItem, int i3, boolean z, n7a n7aVar, long j3, i87 i87Var) {
        boolean z2;
        long j4;
        long b22;
        long j5;
        y57 y57Var3 = this.v0;
        if (y57Var3 != null && H(y57Var3) && !G()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.y0 = z;
        c0(true);
        try {
            this.L0.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (this.I1 && !b0()) {
            gl.d3(new it2(i, i3, (byte) 5));
        } else if (w0(i)) {
            this.I1 = true;
            this.J1 = false;
            this.K1 = false;
            this.i1 = i;
            this.h1 = i3;
            this.n1 = j;
            this.p1 = j3;
            this.q1 = i87Var;
            if (y57Var2 == null) {
                b22 = 0;
            } else {
                b22 = y57.b2(i, y57Var2.k, false, false);
            }
            this.o1 = b22;
            this.r1 = y57Var;
            this.s1 = y57Var2;
            this.t1 = storyItem;
            this.u1 = n7aVar;
            this.j1 = null;
            this.k1 = null;
            this.l1 = 0L;
            this.m1 = 0;
            this.w1 = 0L;
            this.C1 = (byte) 0;
            lo6 lo6Var = new lo6(this, i, j, i3, (byte) 0);
            this.H1 = lo6Var;
            if (z2) {
                j5 = 500;
            } else {
                j5 = 50;
            }
            gl.e3(lo6Var, j5);
        } else {
            if (g11.a) {
                yc4.b("AudioRecorder legacy selected: account=" + i + ", dialog=" + j + ", guid=" + i3);
            }
            jo6 jo6Var = new jo6(this, i, i3, j, j3, i87Var, y57Var2, y57Var, storyItem, n7aVar);
            this.M1 = jo6Var;
            if (z2) {
                j4 = 500;
            } else {
                j4 = 50;
            }
            this.N1.d(jo6Var, j4);
        }
    }

    public final boolean D() {
        ArrayList arrayList;
        y57 y57Var = this.v0;
        if (y57Var == null || ((!y57.Q4(y57Var.k) && !this.v0.g4()) || (arrayList = this.f0) == null || arrayList.size() <= 1 || !this.f0.contains(this.v0) || this.f0.indexOf(this.v0) >= this.f0.size() - 1)) {
            return true;
        }
        return false;
    }

    public final void D0() {
        if (!this.c0.isEmpty()) {
            wp6 wp6Var = (wp6) this.c0.get(0);
            fhc fhcVar = wp6Var.b;
            synchronized (this.b) {
                if (fhcVar != null) {
                    fhcVar.V = false;
                }
            }
            new Thread(new gb6(wp6Var, (byte) 15)).start();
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

    public final void E0() {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
        }
    }

    public final void F0(cv1 cv1Var, boolean z, boolean z2) {
        int i;
        if (this.P) {
            this.P = false;
            return;
        }
        if (z2) {
            if (this.g1 != null && !J()) {
                I0(false);
            } else {
                if (z) {
                    i = 2;
                } else {
                    i = 0;
                }
                G0(i, 0, false, false);
            }
        }
        if (this.Q && !this.P) {
            if ((this.f != null || this.n != null) && this.e != null && this.s == cv1Var) {
                this.s = null;
                this.Q = false;
                this.w = false;
                this.J = false;
                this.r = false;
                this.M = false;
                Utilities.e.c(new ho6(this, (byte) 3));
                PowerManager.WakeLock wakeLock = this.d;
                if (wakeLock != null && wakeLock.isHeld()) {
                    this.d.release();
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

    public final void G0(final int i, final int i3, final boolean z, final boolean z2) {
        u20 u20Var;
        if (this.I1) {
            m20 m20Var = this.L1;
            if (m20Var != null) {
                this.L1 = null;
                if (i == 0) {
                    u(false);
                    return;
                }
                this.C1 = i;
                this.D1 = z;
                this.E1 = i3;
                this.F1 = z2;
                p(m20Var);
                return;
            } else if (this.J1) {
                if (this.C1 == 3) {
                    this.C1 = i;
                    this.D1 = z;
                    this.E1 = i3;
                    this.F1 = z2;
                    if (i == 0) {
                        u20 u20Var2 = this.G1;
                        if (u20Var2 != null) {
                            u20Var2.g = false;
                            u20Var2.b.b();
                        }
                        u(false);
                        return;
                    }
                    return;
                }
                return;
            } else if (i == 2 && (u20Var = this.G1) != null && u20Var.b()) {
                this.y0 = false;
                this.r = false;
                this.P = false;
                return;
            } else {
                lo6 lo6Var = this.H1;
                if (lo6Var != null) {
                    gl.r(lo6Var);
                    this.H1 = null;
                }
                this.J1 = true;
                this.C1 = i;
                this.D1 = z;
                this.E1 = i3;
                this.F1 = z2;
                u20 u20Var3 = this.G1;
                if (u20Var3 == null) {
                    u(false);
                } else {
                    h30 h30Var = u20Var3.b;
                    if (i == 0) {
                        u20Var3.g = false;
                        h30Var.b();
                        u(false);
                    } else {
                        u20Var3.g = true;
                        h30Var.getClass();
                        h30.q();
                        int i4 = h30Var.e().a;
                        if (u20Var3.g && (i4 == 3 || i4 == 5)) {
                            u20Var3.g = false;
                            h30Var.h();
                        }
                    }
                }
                try {
                    this.L0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                final int i5 = this.i1;
                final int i6 = this.h1;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i7;
                        String[] strArr = MediaController.W1;
                        ep7 f = ep7.f(i5);
                        Integer valueOf = Integer.valueOf(i6);
                        if (i == 2) {
                            i7 = 1;
                        } else {
                            i7 = 0;
                        }
                        f.k(ep7.n2, valueOf, Integer.valueOf(i7));
                    }
                });
                return;
            }
        }
        jo6 jo6Var = this.M1;
        dp3 dp3Var = this.N1;
        if (jo6Var != null) {
            dp3Var.a(jo6Var);
            this.M1 = null;
        }
        dp3Var.c(new Runnable() {
            @Override
            public final void run() {
                String[] strArr = MediaController.W1;
                MediaController mediaController = MediaController.this;
                byte b = mediaController.C1;
                byte b3 = i;
                boolean z3 = z;
                int i7 = i3;
                boolean z4 = z2;
                if (b == 3) {
                    mediaController.C1 = (byte) 0;
                    mediaController.H0(b3, i7, z3, z4);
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
                    mediaController.C1 = b3;
                    mediaController.D1 = z3;
                    mediaController.E1 = i7;
                    mediaController.F1 = z4;
                    audioRecord.stop();
                    MediaController.m0(false);
                } catch (Exception e) {
                    yc4.g(e, true);
                    if (mediaController.k1 != null) {
                        if (g11.a) {
                            yc4.d("delete voice file");
                        }
                        mediaController.k1.delete();
                    }
                }
                if (b3 == 0) {
                    mediaController.H0(0, 0, false, false);
                }
                try {
                    mediaController.L0.performHapticFeedback(3, 2);
                } catch (Exception unused2) {
                }
                gl.d3(new jw1(mediaController, b3, (byte) 4));
            }
        });
    }

    public final boolean H(y57 y57Var) {
        y57 y57Var2;
        boolean z;
        if (y57Var == null || !y57Var.j2) {
            if ((this.j0 != null || this.F0 != null) && y57Var != null && (y57Var2 = this.v0) != null) {
                long j = y57Var2.T;
                if (j != 0 && j == y57Var.T) {
                    z = this.B0;
                } else if (K(y57Var)) {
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

    public final void H0(final int i, final int i3, final boolean z, final boolean z2) {
        final MediaController mediaController;
        final File file;
        if (i != 0 && (file = this.k1) != null) {
            final TLRPC.TL_document tL_document = this.g1;
            final File file2 = this.j1;
            if (g11.a) {
                yc4.b("stop recording internal filename " + this.k1.getPath());
            }
            mediaController = this;
            mediaController.O1.c(new Runnable() {
                @Override
                public final void run() {
                    String[] strArr = MediaController.W1;
                    MediaController.this.O(file2, file, tL_document, i, z, i3, z2);
                }
            });
        } else {
            mediaController = this;
            t60.b(mediaController.k1);
            File file3 = mediaController.k1;
            if (file3 != null) {
                file3.delete();
            }
            mediaController.c0(false);
        }
        try {
            AudioRecord audioRecord = mediaController.f1;
            if (audioRecord != null) {
                audioRecord.release();
                mediaController.f1 = null;
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        mediaController.g1 = null;
        mediaController.j1 = null;
        mediaController.k1 = null;
        mediaController.y0 = false;
        mediaController.r = false;
        mediaController.P = false;
    }

    public final boolean I() {
        if (this.M1 == null && this.H1 == null && this.g1 == null) {
            return false;
        }
        return true;
    }

    public final void I0(boolean z) {
        boolean z2 = false;
        if (this.I1) {
            this.K1 = z;
            u20 u20Var = this.G1;
            if (u20Var != null) {
                if (u20Var.b()) {
                    c0(true);
                    m0(true);
                }
                u20 u20Var2 = this.G1;
                h30 h30Var = u20Var2.b;
                h30Var.getClass();
                h30.q();
                int i = h30Var.e().a;
                if (i == 6) {
                    u20Var2.i = !u20Var2.i;
                    return;
                }
                u20Var2.i = false;
                if (i == 3) {
                    u20Var2.b.n();
                    return;
                } else if (i == 5) {
                    h30 h30Var2 = u20Var2.b;
                    h30Var2.getClass();
                    h30.q();
                    if (h30Var2.G == 5) {
                        h30Var2.h.b("resume requested: trim=" + h30Var2.r + ".." + h30Var2.s + ", sourceDurationMs=" + h30Var2.j());
                        h30Var2.p();
                        h30Var2.s(6);
                        f30 f30Var = h30Var2.z;
                        if (f30Var == null) {
                            h30Var2.g(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j = h30Var2.r;
                        long j3 = h30Var2.s;
                        if (j3 >= h30.r(h30Var2.p)) {
                            z2 = true;
                        }
                        h30Var2.k(1);
                        long j4 = ((j3 - j) * 48000) / 1000;
                        h30Var2.p = j4;
                        h30Var2.r = 0L;
                        h30Var2.s = h30.r(j4);
                        h30Var2.d();
                        h30Var2.h.b("resume prefix selected: source=" + f30Var.b.getName() + ", trim=" + j + ".." + j3);
                        File file = f30Var.b;
                        if (z2) {
                            j3 = -1;
                        }
                        h30Var2.u(j, j3, file);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        this.N1.c(new io6(this, z, (byte) 0));
    }

    public final boolean J() {
        if (this.I1) {
            u20 u20Var = this.G1;
            if (u20Var != null && u20Var.b()) {
                return true;
            }
            return false;
        }
        return this.e1;
    }

    public final boolean J0(int i, ArrayList arrayList) {
        boolean z;
        int size;
        y57 y57Var;
        int i3;
        y57 y57Var2;
        int i4 = this.V0;
        int i5 = 0;
        if (ConnectionsManager.getInstance(pdc.t0).getConnectionState() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.V0 += i;
        if (z) {
            while (this.V0 < arrayList.size() && (i3 = this.V0) >= 0 && ((y57Var2 = (y57) arrayList.get(i3)) == null || !y57Var2.z0)) {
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
                int i6 = this.V0;
                if (i6 < 0 || i6 >= arrayList.size()) {
                    break;
                }
                int i7 = this.V0;
                if (i > 0) {
                    if (i7 > i4) {
                        break;
                    }
                    y57Var = (y57) arrayList.get(i7);
                    if (y57Var == null && y57Var.z0) {
                        break;
                    }
                    this.V0 += i;
                } else {
                    if (i7 < i4) {
                        break;
                    }
                    y57Var = (y57) arrayList.get(i7);
                    if (y57Var == null) {
                    }
                    this.V0 += i;
                }
            }
            if (this.V0 >= arrayList.size() || this.V0 < 0) {
                if (this.V0 < arrayList.size()) {
                    i5 = arrayList.size() - 1;
                }
                this.V0 = i5;
            }
        }
        return true;
    }

    public final boolean K(y57 y57Var) {
        boolean z;
        boolean z2;
        y57 y57Var2 = this.v0;
        if (y57Var2 != null && y57.B0(y57Var2.k) == y57.B0(y57Var.k) && this.v0.e1() == y57Var.e1()) {
            if (this.v0.T == 0) {
                z = true;
            } else {
                z = false;
            }
            if (y57Var.T == 0) {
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

    public final void K0() {
        y57 y57Var = this.v0;
        if (y57Var != null && G() && this.i0 && (y57.Q4(y57Var.k) || y57Var.I3())) {
            W(y57Var);
        }
        this.i0 = false;
    }

    public final void L0(File file, long j, byte[] bArr) {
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

    public final File M(File file, File file2, TLRPC.TL_document tL_document) {
        if (file != null && file2 != null) {
            File A = tc4.A(1);
            File file3 = new File(A, System.currentTimeMillis() + "_" + tc4.s(null, tL_document));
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

    public final void M0(y57 y57Var, int[] iArr, boolean z, boolean z2, int i) {
        y57 y57Var2;
        if (this.F0 != null) {
            if (i != 4 && i != 1) {
                try {
                    this.K0.getWindow().addFlags(128);
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            } else {
                try {
                    this.K0.getWindow().clearFlags(128);
                } catch (Exception e3) {
                    yc4.g(e3, true);
                }
            }
            cp6 cp6Var = this.d1;
            if (i == 3) {
                this.G0 = true;
                y57 y57Var3 = this.v0;
                if (y57Var3 != null && (y57.K4(y57Var3.k) || this.v0.g4())) {
                    gl.r(cp6Var);
                    tc4.H(y57Var.K1).a0(this.v0.F0(), true, false);
                }
                this.Q0 = true;
            } else if (i == 2) {
                if (z2 && (y57Var2 = this.v0) != null) {
                    if (y57.K4(y57Var2.k) || this.v0.g4()) {
                        if (this.G0) {
                            cp6Var.run();
                        } else {
                            gl.e3(cp6Var, 1000L);
                        }
                    }
                }
            } else if (this.F0.c0() && i == 4) {
                y57 y57Var4 = this.v0;
                if (y57Var4 != null && y57.K4(y57Var4.k) && !z && (iArr == null || iArr[0] < 4)) {
                    this.F0.o0(0L);
                    if (iArr != null) {
                        iArr[0] = iArr[0] + 1;
                    }
                } else if (!e0()) {
                    m(true, D(), true, false);
                }
            }
        }
    }

    public final void N(final int i, final int i3, long j, long j3, i87 i87Var, y57 y57Var, y57 y57Var2, TL_stories.StoryItem storyItem, n7a n7aVar) {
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
                    int i4 = i3;
                    int i5 = i;
                    MediaController mediaController = this.b;
                    switch (b) {
                        case 0:
                            String[] strArr = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(157, Integer.valueOf(i4));
                            return;
                        case 1:
                            String[] strArr2 = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(157, Integer.valueOf(i4));
                            return;
                        case 2:
                            String[] strArr3 = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(157, Integer.valueOf(i4));
                            return;
                        default:
                            String[] strArr4 = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(156, Integer.valueOf(i4), Boolean.TRUE);
                            return;
                    }
                }
            });
            return;
        }
        m0(true);
        this.C1 = (byte) 0;
        TLRPC.TL_document tL_document = new TLRPC.TL_document();
        this.g1 = tL_document;
        this.h1 = i3;
        tL_document.file_reference = new byte[0];
        tL_document.dc_id = Integer.MIN_VALUE;
        tL_document.id = kha.p();
        this.g1.user_id = pdc.h(i).e();
        TLRPC.TL_document tL_document2 = this.g1;
        tL_document2.mime_type = "audio/ogg";
        tL_document2.file_reference = new byte[0];
        kha.x();
        File A = tc4.A(1);
        this.k1 = new File(A, System.currentTimeMillis() + "_" + tc4.s(null, this.g1));
        tc4.A(4).mkdirs();
        if (g11.a) {
            yc4.b("start recording internal " + this.k1.getPath() + " " + this.k1.exists());
        }
        File file = this.k1;
        Set set = t60.a;
        if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
            t60.a.add(absolutePath);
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
                        int i4 = i3;
                        int i5 = i;
                        MediaController mediaController = this.b;
                        switch (b) {
                            case 0:
                                String[] strArr = MediaController.W1;
                                mediaController.M1 = null;
                                ep7.f(i5).k(157, Integer.valueOf(i4));
                                return;
                            case 1:
                                String[] strArr2 = MediaController.W1;
                                mediaController.M1 = null;
                                ep7.f(i5).k(157, Integer.valueOf(i4));
                                return;
                            case 2:
                                String[] strArr3 = MediaController.W1;
                                mediaController.M1 = null;
                                ep7.f(i5).k(157, Integer.valueOf(i4));
                                return;
                            default:
                                String[] strArr4 = MediaController.W1;
                                mediaController.M1 = null;
                                ep7.f(i5).k(156, Integer.valueOf(i4), Boolean.TRUE);
                                return;
                        }
                    }
                });
                if (g11.a) {
                    yc4.b("cant init encoder");
                    return;
                }
                return;
            }
            this.e1 = false;
            this.f1 = new AudioRecord(0, this.B1, 16, 2, this.A1);
            System.currentTimeMillis();
            long j4 = 0;
            this.l1 = 0L;
            this.m1 = 0;
            this.w1 = 0L;
            this.n1 = j;
            this.p1 = j3;
            this.q1 = i87Var;
            if (y57Var != null) {
                j4 = y57.b2(this.i1, y57Var.k, false, false);
            }
            this.o1 = j4;
            this.i1 = i;
            this.r1 = y57Var2;
            this.s1 = y57Var;
            this.t1 = storyItem;
            this.u1 = n7aVar;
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
                    int i4 = i3;
                    int i5 = i;
                    MediaController mediaController = this.b;
                    switch (b) {
                        case 0:
                            String[] strArr = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(157, Integer.valueOf(i4));
                            return;
                        case 1:
                            String[] strArr2 = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(157, Integer.valueOf(i4));
                            return;
                        case 2:
                            String[] strArr3 = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(157, Integer.valueOf(i4));
                            return;
                        default:
                            String[] strArr4 = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(156, Integer.valueOf(i4), Boolean.TRUE);
                            return;
                    }
                }
            });
        } catch (Exception e) {
            yc4.g(e, true);
            this.g1 = null;
            stopRecord();
            t60.b(this.k1);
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
            } catch (Exception e3) {
                yc4.g(e3, true);
            }
            m0(false);
            gl.d3(new Runnable(this) {
                public final MediaController b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    int i4 = i3;
                    int i5 = i;
                    MediaController mediaController = this.b;
                    switch (b) {
                        case 0:
                            String[] strArr = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(157, Integer.valueOf(i4));
                            return;
                        case 1:
                            String[] strArr2 = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(157, Integer.valueOf(i4));
                            return;
                        case 2:
                            String[] strArr3 = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(157, Integer.valueOf(i4));
                            return;
                        default:
                            String[] strArr4 = MediaController.W1;
                            mediaController.M1 = null;
                            ep7.f(i5).k(156, Integer.valueOf(i4), Boolean.TRUE);
                            return;
                    }
                }
            });
        }
    }

    public final void O(File file, File file2, final TLRPC.TL_document tL_document, final int i, final boolean z, final int i3, final boolean z2) {
        stopRecord();
        final File M = M(file, file2, tL_document);
        if (M == null) {
            if (g11.a) {
                yc4.b("stop recording recordingAudioFileToSend == null in queue");
                return;
            }
            return;
        }
        if (g11.a) {
            yc4.b("stop recording internal in queue " + M.exists() + " " + M.length());
        }
        gl.d3(new Runnable() {
            @Override
            public final void run() {
                boolean z3;
                char c;
                byte b;
                String str;
                int i4;
                String[] strArr = MediaController.W1;
                MediaController mediaController = MediaController.this;
                mediaController.getClass();
                boolean z4 = g11.a;
                File file3 = M;
                if (z4) {
                    yc4.b("stop recording internal ".concat(file3.exists() + " " + file3.length() + "  recordTimeCount " + mediaController.l1 + " writedFrames" + mediaController.m1));
                }
                if (!file3.exists()) {
                    yc4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController.l1 + " writedFrames" + mediaController.m1), true);
                }
                ot6.d0(mediaController.i1).E1(mediaController.n1, mediaController.o1, null);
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
                    byte b3 = i;
                    if (b3 == 1) {
                        String absolutePath = file3.getAbsolutePath();
                        long j3 = mediaController.n1;
                        y57 y57Var = mediaController.r1;
                        y57 y57Var2 = mediaController.s1;
                        if (z2) {
                            i4 = Integer.MAX_VALUE;
                        } else {
                            i4 = 0;
                        }
                        c = 1;
                        b = 2;
                        z3 = false;
                        caa f = caa.f(tL_document2, null, absolutePath, j3, y57Var, y57Var2, null, null, null, null, z, i3, 0, i4, null, null, false);
                        f.R = mediaController.p1;
                        f.T = mediaController.q1;
                        f.H = mediaController.t1;
                        f.K = mediaController.u1;
                        f.Q = 0L;
                        eaa.B(mediaController.i1).q0(f);
                    } else {
                        c = 1;
                        b = 2;
                        z3 = false;
                    }
                    ep7 f3 = ep7.f(mediaController.i1);
                    Integer valueOf = Integer.valueOf(mediaController.h1);
                    if (b3 == b) {
                        str = file3.getAbsolutePath();
                    } else {
                        tL_document2 = null;
                        str = null;
                    }
                    Object[] objArr = new Object[3];
                    objArr[z3 ? 1 : 0] = valueOf;
                    objArr[c] = tL_document2;
                    objArr[b] = str;
                    f3.k(ep7.s2, objArr);
                } else {
                    z3 = false;
                    ep7.f(mediaController.i1).k(ep7.t2, Integer.valueOf(mediaController.h1), Boolean.FALSE, Integer.valueOf((int) j));
                    t60.b(file3);
                    file3.delete();
                }
                mediaController.c0(z3);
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
        File A = tc4.A(1);
        ap6 ap6Var = new ap6(A, System.currentTimeMillis() + "_" + tc4.s(null, this.g1), (byte) 1);
        this.k1 = ap6Var;
        if (startRecord(ap6Var.getPath(), this.B1) == 0) {
            gl.d3(new ho6(this, (byte) 6));
            if (g11.a) {
                yc4.b("cant resume audio encoder");
                return;
            }
            return;
        }
        gl.d3(new ho6(this, (byte) 7));
    }

    public final void S() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.S():void");
    }

    public final boolean V(y57 y57Var, boolean z) {
        if ((this.j0 != null || this.F0 != null) && y57Var != null && this.v0 != null && K(y57Var)) {
            E0();
            try {
                if (this.j0 != null) {
                    if (z && !fo.w() && !y57.Q4(this.v0.k) && this.v0.L0() * (1.0f - this.v0.b0) > 1.0d && LaunchActivity.G1) {
                        ValueAnimator valueAnimator = this.R1;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            this.R1.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        this.R1 = ofFloat;
                        ofFloat.addUpdateListener(this.S1);
                        this.R1.setDuration(300L);
                        this.R1.addListener(new yd5(this, (byte) 14));
                        this.R1.start();
                    } else {
                        this.j0.f0();
                    }
                } else {
                    bic bicVar = this.F0;
                    if (bicVar != null) {
                        bicVar.f0();
                    }
                }
                this.h0 = true;
                ep7.f(this.v0.K1).k(ep7.g2, Integer.valueOf(this.v0.e1()));
                try {
                    fo.b(1);
                    if (!this.U1) {
                        if (th2.t().w()) {
                            th2.t().T(x());
                        }
                        fo.z(false);
                    }
                    return true;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return true;
                }
            } catch (Exception e3) {
                yc4.g(e3, true);
                this.h0 = false;
            }
        }
        return false;
    }

    public final boolean W(final defpackage.y57 r44) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.W(y57):boolean");
    }

    public final void X(int i) {
        int i3 = this.V0;
        if (i3 >= 0) {
            ArrayList arrayList = this.S0;
            if (i3 < arrayList.size()) {
                this.V0 = i;
                this.C0 = true;
                y57 y57Var = (y57) arrayList.get(i);
                if (this.v0 != null && !K(y57Var)) {
                    this.v0.F5();
                }
                W(y57Var);
            }
        }
    }

    public final void Y(boolean z) {
        ArrayList arrayList;
        boolean z2;
        int i;
        int i3;
        if (kha.J0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (z && (((i3 = kha.O0) == 2 || (i3 == 1 && arrayList.size() == 1)) && !this.W0)) {
            m(false, false, false, false);
            int i4 = this.V0;
            if (i4 >= 0 && i4 < arrayList.size()) {
                y57 y57Var = (y57) arrayList.get(this.V0);
                y57Var.b0 = 0.0f;
                y57Var.i0 = 0;
                W(y57Var);
                return;
            }
            return;
        }
        if (this.R0 != null) {
            if (!kha.K0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = kha.K0;
        }
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        if (J0(i, arrayList) && z && kha.O0 == 0 && !this.W0) {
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
                        yc4.g(e, true);
                    }
                    gl.r(this.d1);
                    tc4.H(this.v0.K1).a0(this.v0.F0(), true, false);
                } else {
                    return;
                }
            } else {
                pp6 pp6Var = this.x0;
                if (pp6Var != null) {
                    pp6Var.a();
                    this.x0 = null;
                }
                try {
                    this.j0.l0();
                } catch (Exception e3) {
                    yc4.g(e3, true);
                }
                this.j0 = null;
                pqb.L1(this.v0);
            }
            E0();
            this.h0 = true;
            y57 y57Var2 = this.v0;
            y57Var2.b0 = 0.0f;
            y57Var2.i0 = 0;
            ep7.f(y57Var2.K1).k(ep7.e2, Integer.valueOf(this.v0.e1()), 0);
            ep7.f(this.v0.K1).k(ep7.g2, Integer.valueOf(this.v0.e1()));
            return;
        }
        int i5 = this.V0;
        if (i5 >= 0 && i5 < arrayList.size()) {
            y57 y57Var3 = this.v0;
            if (y57Var3 != null) {
                y57Var3.F5();
            }
            this.C0 = true;
            W((y57) arrayList.get(this.V0));
        }
    }

    public final void Z() {
        ArrayList arrayList;
        int i;
        boolean z;
        int i3;
        if (kha.J0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (!arrayList.isEmpty() && (i = this.V0) >= 0 && i < arrayList.size()) {
            y57 y57Var = (y57) arrayList.get(this.V0);
            if (y57Var.i0 > 10) {
                l0(y57Var, 0.0f);
                return;
            }
            if (this.R0 != null) {
                if (!kha.K0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = kha.K0;
            }
            if (z) {
                i3 = -1;
            } else {
                i3 = 1;
            }
            J0(i3, arrayList);
            if (this.V0 < arrayList.size()) {
                this.C0 = true;
                W((y57) arrayList.get(this.V0));
            }
        }
    }

    public final void a0(boolean z) {
        n7a n7aVar;
        long j;
        if (this.g1 != null) {
            I0(false);
        } else if (z) {
            int currentAccount = this.s.getCurrentAccount();
            long a = this.s.a();
            cv1 cv1Var = this.s;
            y57 y57Var = cv1Var.m4;
            int classGuid = cv1Var.getClassGuid();
            cv1 cv1Var2 = this.s;
            i87 i87Var = null;
            if (cv1Var2 != null) {
                n7aVar = cv1Var2.W6();
            } else {
                n7aVar = null;
            }
            cv1 cv1Var3 = this.s;
            if (cv1Var3 != null) {
                j = cv1Var3.j7();
            } else {
                j = 0;
            }
            cv1 cv1Var4 = this.s;
            if (cv1Var4 != null) {
                i87Var = cv1Var4.y5;
            }
            C0(currentAccount, a, null, y57Var, null, classGuid, false, n7aVar, j, i87Var);
        } else {
            G0(2, 0, false, false);
        }
    }

    public final void b() {
        y57 y57Var;
        ArrayList arrayList = this.S0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            ArrayList arrayList3 = this.U0;
            arrayList3.clear();
            int i = this.V0;
            if (i >= 0 && i < arrayList.size()) {
                y57Var = (y57) arrayList.get(this.V0);
                arrayList2.remove(this.V0);
            } else {
                y57Var = null;
            }
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                int nextInt = Utilities.b.nextInt(arrayList2.size());
                arrayList3.add((y57) arrayList2.get(nextInt));
                arrayList2.remove(nextInt);
            }
            if (y57Var != null) {
                arrayList3.add(y57Var);
                this.V0 = arrayList3.size() - 1;
            }
        }
    }

    public final boolean b0() {
        m20 m20Var = this.L1;
        if (m20Var != null) {
            File file = (File) m20Var.b;
            t60.b(file);
            file.delete();
            d0();
            return true;
        }
        u20 u20Var = this.G1;
        if (u20Var != null && u20Var.b()) {
            this.G1 = null;
            if (!u20Var.a()) {
                u20Var.b.o();
                u20Var.h = true;
            }
            d0();
            return true;
        }
        return false;
    }

    public final boolean c() {
        y57 y57Var = this.v0;
        if (y57Var != null) {
            if ((y57Var.I3() || y57.Q4(this.v0.k) || this.v0.g4()) && !this.v0.R4() && !this.v0.f4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c0(boolean z) {
        boolean z2 = this.W;
        zz zzVar = this.a;
        if (z) {
            if (!z2 && kha.B0 && dr7.p0.requestAudioFocus(zzVar, 3, 2) == 1) {
                this.W = true;
            }
        } else if (z2) {
            dr7.p0.abandonAudioFocus(zzVar);
            this.W = false;
        }
    }

    public final void d(y57 y57Var) {
        if (y57Var != null && !this.c0.isEmpty()) {
            for (int i = 0; i < this.c0.size(); i++) {
                wp6 wp6Var = (wp6) this.c0.get(i);
                y57 y57Var2 = wp6Var.a;
                if (y57Var2.T(y57Var) && y57Var2.K1 == y57Var.K1) {
                    if (i == 0) {
                        synchronized (this.b) {
                            wp6Var.b.V = true;
                        }
                        return;
                    }
                    this.a0.remove((wp6) this.c0.remove(i));
                    f(true);
                    return;
                }
            }
        }
    }

    public final void d0() {
        this.g1 = null;
        this.j1 = null;
        this.k1 = null;
        this.I1 = false;
        this.J1 = false;
        this.K1 = false;
        this.L1 = null;
        this.C1 = (byte) 0;
    }

    @Override
    public final void didReceivedNotification(int i, int i3, Object... objArr) {
        xd7 xd7Var;
        y57 y57Var;
        ArrayList arrayList;
        char c;
        int indexOf;
        int i4 = 0;
        if (i != ep7.Y1 && i != ep7.R1) {
            if (i == ep7.v) {
                if (!((Boolean) objArr[2]).booleanValue()) {
                    long longValue = ((Long) objArr[1]).longValue();
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    y57 y57Var2 = this.v0;
                    if (y57Var2 != null && longValue == y57Var2.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(y57Var2.e1()))) {
                        m(true, true, false, false);
                    }
                    ArrayList arrayList3 = this.f0;
                    if (arrayList3 != null && !arrayList3.isEmpty() && longValue == ((y57) this.f0.get(0)).k.peer_id.channel_id) {
                        while (i4 < arrayList2.size()) {
                            Integer num = (Integer) arrayList2.get(i4);
                            y57 y57Var3 = (y57) this.g0.get(num.intValue());
                            this.g0.remove(num.intValue());
                            if (y57Var3 != null) {
                                this.f0.remove(y57Var3);
                            }
                            i4++;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == ep7.e0) {
                long longValue2 = ((Long) objArr[0]).longValue();
                y57 y57Var4 = this.v0;
                if (y57Var4 != null && y57.B0(y57Var4.k) == longValue2) {
                    m(false, true, false, false);
                    return;
                }
                return;
            } else {
                int i5 = ep7.K0;
                int[] iArr = this.c1;
                HashMap hashMap = this.T0;
                ArrayList arrayList4 = this.S0;
                if (i == i5) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    long longValue4 = ((Long) objArr[3]).longValue();
                    y57 y57Var5 = this.v0;
                    if (y57Var5 != null && y57Var5.I3() && y57.B0(this.v0.k) == longValue3 && this.b1 == longValue4 && !this.v0.r1) {
                        arrayList4.addAll(0, (ArrayList) objArr[1]);
                        arrayList4.addAll((ArrayList) objArr[2]);
                        int size = arrayList4.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            y57 y57Var6 = (y57) arrayList4.get(i6);
                            hashMap.put(Integer.valueOf(y57Var6.e1()), y57Var6);
                            iArr[0] = Math.min(iArr[0], y57Var6.e1());
                        }
                        y0();
                        if (kha.J0) {
                            b();
                        } else {
                            y57 y57Var7 = this.v0;
                            if (y57Var7 != null && (indexOf = arrayList4.indexOf(y57Var7)) >= 0) {
                                this.V0 = indexOf;
                            }
                        }
                        this.a1 = ConnectionsManager.generateClassGuid();
                        return;
                    }
                    return;
                }
                int i7 = ep7.V;
                int i8 = ep7.L0;
                if (i == i7) {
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
                        int i9 = 0;
                        for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                            y57 y57Var8 = (y57) arrayList5.get(i10);
                            if (!y57Var8.R4() && !hashMap.containsKey(Integer.valueOf(y57Var8.e1()))) {
                                i9++;
                                arrayList4.add(0, y57Var8);
                                hashMap.put(Integer.valueOf(y57Var8.e1()), y57Var8);
                                iArr[c] = Math.min(iArr[c], y57Var8.e1());
                            }
                        }
                        y0();
                        int indexOf2 = arrayList4.indexOf(this.v0);
                        if (indexOf2 >= 0) {
                            this.V0 = indexOf2;
                        }
                        this.Y0 = false;
                        if (kha.J0) {
                            b();
                        }
                        if (i9 != 0) {
                            ep7.f(this.v0.K1).k(i8, Integer.valueOf(i9));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    if (!((Boolean) objArr[2]).booleanValue() && (arrayList = this.f0) != null && !arrayList.isEmpty() && ((Long) objArr[0]).longValue() == y57.B0(((y57) this.f0.get(0)).k)) {
                        ArrayList arrayList6 = (ArrayList) objArr[1];
                        while (i4 < arrayList6.size()) {
                            y57 y57Var9 = (y57) arrayList6.get(i4);
                            if ((y57.Q4(y57Var9.k) || y57Var9.g4()) && !y57Var9.R4() && !y57Var9.f4() && (!this.e0 || (y57Var9.k.media_unread && !y57Var9.N3()))) {
                                this.f0.add(y57Var9);
                                this.g0.put(y57Var9.e1(), y57Var9);
                            }
                            i4++;
                        }
                        return;
                    }
                    return;
                } else if (i == ep7.K4) {
                    bic bicVar = (bic) objArr[0];
                    if (this.F0 != bicVar && this.j0 != bicVar) {
                        y57 y57Var10 = this.v0;
                        if (y57Var10 != null && H(y57Var10) && !G() && (y57Var10.I3() || y57.Q4(y57Var10.k))) {
                            this.i0 = true;
                        }
                        V(y57Var10, true);
                        return;
                    }
                    return;
                } else if (i == ep7.W3 && (xd7Var = this.R0) != null && objArr[0] == xd7Var) {
                    int size2 = xd7Var.c.size() - arrayList4.size();
                    arrayList4.clear();
                    arrayList4.addAll(this.R0.c);
                    y0();
                    if (kha.J0) {
                        b();
                    } else {
                        y57 y57Var11 = this.v0;
                        if (y57Var11 != null) {
                            int indexOf3 = arrayList4.indexOf(y57Var11);
                            if (indexOf3 >= 0) {
                                this.V0 = indexOf3;
                            } else {
                                int i11 = this.V0;
                                if (i11 < 0 || i11 >= arrayList4.size()) {
                                    this.V0 = 0;
                                }
                                if (arrayList4.size() == 0) {
                                    k();
                                } else {
                                    W((y57) arrayList4.get(0));
                                }
                            }
                        }
                    }
                    if (size2 != 0 && (y57Var = this.v0) != null) {
                        ep7.f(y57Var.K1).k(i8, Integer.valueOf(size2));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
        }
        String str = (String) objArr[0];
        y57 y57Var12 = this.v0;
        if (y57Var12 != null && y57Var12.K1 == i3 && tc4.s(null, y57Var12.F0()).equals(str)) {
            if (this.B0) {
                this.C0 = true;
                W(this.v0);
            } else if (this.E0 == null) {
                try {
                    tc4.H(pdc.t0);
                    this.E0 = g00.a(tc4.N(this.v0.k, false, true));
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
        }
    }

    public final void e(y57 y57Var) {
        byte b;
        int i;
        int requestAudioFocus;
        if (!y57.Q4(y57Var.k) && !y57Var.g4()) {
            b = 1;
        } else if (this.M) {
            b = 3;
        } else {
            b = 2;
        }
        if (this.V != b) {
            this.V = b;
            if (b == 3) {
                requestAudioFocus = dr7.p0.requestAudioFocus(this, 0, 1);
            } else {
                AudioManager audioManager = dr7.p0;
                if (b == 2 && !kha.C0) {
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

    public final boolean e0() {
        ArrayList arrayList;
        int i;
        y57 y57Var;
        up6 up6Var = this.V1;
        if (up6Var != null) {
            y57 y57Var2 = up6Var.a;
            this.V1 = null;
            if (kha.J0) {
                arrayList = this.U0;
            } else {
                arrayList = this.S0;
            }
            if (arrayList != null && (i = this.V0) >= 0 && i < arrayList.size() && (y57Var = (y57) arrayList.get(this.V0)) != null && y57.B0(y57Var.k) == y57.B0(y57Var2.k) && y57Var.e1() == y57Var2.e1()) {
                this.C0 = false;
                float f = up6Var.b;
                y57Var.c0 = f;
                y57Var.b0 = f;
                y57Var.d0 = up6Var.c;
                y57Var.i0 = up6Var.d;
                W(y57Var);
                V(y57Var, false);
                return true;
            }
        }
        return false;
    }

    public final void f(boolean z) {
        wp6 wp6Var;
        if (!this.a0.isEmpty()) {
            wp6Var = (wp6) this.a0.get(0);
            this.b0 = wp6Var;
        } else {
            wp6Var = null;
            this.b0 = null;
        }
        if (wp6Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, VideoEncodingService.class));
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            } else if (z) {
                wp6 wp6Var2 = z().b0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != wp6Var2) {
                    if (wp6Var2 != null) {
                        videoEncodingService.a(wp6Var2);
                    } else {
                        videoEncodingService.stopSelf();
                    }
                }
            }
        }
    }

    public final void f0() {
        y57 y57Var;
        bic bicVar = this.j0;
        if (bicVar != null && (y57Var = this.v0) != null && !this.h0) {
            if (bicVar.d != null && bicVar.M == 2) {
                m(false, false, false, false);
                W(y57Var);
                return;
            }
            bicVar.g0();
        }
    }

    public final void g(int i) {
        ArrayList arrayList;
        boolean z;
        int i3;
        File N;
        vq3 q = vq3.q(i);
        int e = a.e();
        int i4 = 2;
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
        if (kha.J0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (arrayList != null && arrayList.size() >= 2) {
            if (this.R0 != null) {
                if (!kha.K0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = kha.K0;
            }
            int i5 = this.V0;
            if (z) {
                i3 = i5 + 1;
                if (i3 >= arrayList.size()) {
                    i3 = 0;
                }
            } else {
                i3 = i5 - 1;
                if (i3 < 0) {
                    i3 = arrayList.size() - 1;
                }
            }
            if (i3 >= 0 && i3 < arrayList.size()) {
                y57 y57Var = (y57) arrayList.get(i3);
                File file = null;
                if (!TextUtils.isEmpty(y57Var.k.attachPath)) {
                    File file2 = new File(y57Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    N = file;
                } else {
                    tc4.H(i);
                    N = tc4.N(y57Var.k, false, true);
                }
                N.exists();
                if (N != file && !N.exists() && y57Var.I3()) {
                    tc4 H = tc4.H(i);
                    TLRPC.Document F0 = y57Var.F0();
                    if (!y57.Q5(y57Var.k)) {
                        i4 = 0;
                    }
                    H.Y(F0, y57Var, 0, i4);
                }
            }
        }
    }

    public native byte[] getWaveform2(short[] sArr, int i);

    public final void h(int i) {
        File N;
        ArrayList arrayList = this.f0;
        if (arrayList != null) {
            int i3 = 2;
            if (arrayList.size() >= 2) {
                y57 y57Var = (y57) this.f0.get(1);
                String str = y57Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(y57Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    N = file;
                } else {
                    tc4.H(i);
                    N = tc4.N(y57Var.k, false, true);
                }
                N.exists();
                if (N != file && !N.exists()) {
                    tc4 H = tc4.H(i);
                    TLRPC.Document F0 = y57Var.F0();
                    if (!y57.Q5(y57Var.k)) {
                        i3 = 0;
                    }
                    H.Y(F0, y57Var, 0, i3);
                }
            }
        }
    }

    public final void i() {
        int i;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - h2) >= 5000) {
                AudioManager audioManager = (AudioManager) a.b.getSystemService("audio");
                if (this.M) {
                    i = 0;
                } else {
                    i = 3;
                }
                int streamVolume = audioManager.getStreamVolume(i);
                if (streamVolume == 0) {
                    audioManager.adjustStreamVolume(i, streamVolume, 1);
                    h2 = currentTimeMillis;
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
        u20 u20Var;
        u20 u20Var2;
        if (this.I1) {
            lo6 lo6Var = this.H1;
            if (lo6Var != null) {
                gl.r(lo6Var);
                this.H1 = null;
            }
            if (!z && (u20Var2 = this.G1) != null) {
                z2 = u20Var2.a();
            } else {
                z2 = false;
            }
            if (!z2 && (u20Var = this.G1) != null) {
                u20Var.g = false;
                u20Var.b.b();
            }
            if (z2 && (file3 = this.k1) != null) {
                t60.b(file3);
            }
            u(!z);
            return;
        }
        this.g1 = null;
        t60.b(this.k1);
        if (z && (file2 = this.k1) != null) {
            try {
                file2.delete();
            } catch (Exception e) {
                yc4.g(e, true);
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

    public final void k() {
        m(true, true, false, false);
        this.E0 = null;
        this.C0 = false;
        for (int i = 0; i < 4; i++) {
            vq3 q = vq3.q(i);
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

    public final boolean k0(y57 y57Var, boolean z, boolean z2, boolean z3) {
        fhc fhcVar;
        if (y57Var != null) {
            fhcVar = y57Var.r0;
        } else {
            fhcVar = null;
        }
        if (y57Var != null && fhcVar != null) {
            ArrayList arrayList = this.c0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(y57Var.k.attachPath).delete();
                }
            }
            ?? obj = new Object();
            obj.a = y57Var;
            obj.c = y57Var.K1;
            obj.b = fhcVar;
            obj.d = z3;
            arrayList.add(obj);
            if (z2) {
                this.a0.add(obj);
                f(false);
            }
            if (arrayList.size() == 1) {
                D0();
            }
            return true;
        }
        return false;
    }

    public final void l(boolean z, boolean z2) {
        m(z, z2, false, false);
    }

    public final void l0(y57 y57Var, float f) {
        y57 y57Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && y57Var != null && y57Var2 != null && K(y57Var)) {
            try {
                bic bicVar = this.j0;
                if (bicVar != null) {
                    long U = bicVar.U();
                    if (U == -9223372036854775807L) {
                        this.u0 = f;
                    } else {
                        y57Var2.b0 = f;
                        long j = (int) (((float) U) * f);
                        this.j0.p0(j, false);
                        y57Var2.e0 = j;
                        if (!this.U1) {
                            fo.x(j);
                        }
                    }
                } else {
                    bic bicVar2 = this.F0;
                    if (bicVar2 != null) {
                        bicVar2.o0(((float) bicVar2.U()) * f);
                        if (!this.U1) {
                            fo.x(((float) this.F0.U()) * f);
                        }
                    }
                }
                ep7.f(y57Var.K1).k(ep7.i2, Integer.valueOf(y57Var2.e1()), Float.valueOf(f));
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    public final void m(boolean r20, boolean r21, boolean r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.m(boolean, boolean, boolean, boolean):void");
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

    public final void n0(boolean z) {
        Bitmap bitmap;
        boolean z2;
        if (this.M0 != null && this.F0 != null) {
            sq9 sq9Var = this.I0;
            if (z) {
                if (sq9Var != null) {
                    bitmap = sq9Var.a.d();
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
                        this.M0.addView(this.J0, que.c(-1.0f, -1));
                    }
                    o();
                    return;
                }
                return;
            }
            if (sq9Var == null) {
                x0(w());
            }
            if (this.I0 != null && this.M0.getParent() != null) {
                E();
                this.O0.removeView(this.M0);
            }
        }
    }

    public final void o() {
        sq9 sq9Var = this.I0;
        if (sq9Var != null) {
            this.I0 = null;
            sq9Var.a();
        }
    }

    public final void o0(int i) {
        boolean z = kha.J0;
        if (i == 2) {
            kha.J0 = true;
            kha.K0 = false;
        } else if (i == 1) {
            kha.K0 = true;
            kha.J0 = false;
        } else {
            kha.K0 = false;
            kha.J0 = false;
        }
        MediaController z2 = z();
        y57 y57Var = z2.v0;
        if (y57Var != null && y57Var.I3()) {
            z2.g(z2.v0.K1);
        }
        SharedPreferences.Editor edit = ce7.e1().edit();
        edit.putBoolean("shuffleMusic", kha.J0);
        edit.putBoolean("playOrderReversed", kha.K0);
        edit.apply();
        boolean z3 = kha.J0;
        if (z != z3) {
            if (z3) {
                b();
                return;
            }
            y57 y57Var2 = this.v0;
            if (y57Var2 != null) {
                int indexOf = this.S0.indexOf(y57Var2);
                this.V0 = indexOf;
                if (indexOf == -1) {
                    n();
                    m(true, true, false, false);
                }
            }
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
        gl.d3(new rl3(this, i, (byte) 20));
    }

    @Override
    public final void onSensorChanged(android.hardware.SensorEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.onSensorChanged(android.hardware.SensorEvent):void");
    }

    public final void p(m20 m20Var) {
        byte[] bArr;
        TLRPC.TL_document tL_document;
        int i;
        File file = (File) m20Var.b;
        this.k1 = file;
        long j = m20Var.a;
        this.l1 = j;
        byte[] bArr2 = (byte[]) m20Var.c;
        String str = null;
        if (bArr2 == null) {
            bArr = null;
        } else {
            bArr = (byte[]) bArr2.clone();
        }
        L0(file, j, bArr);
        if (this.C1 == 3) {
            this.L1 = m20Var;
            u20 u20Var = this.G1;
            if (u20Var != null) {
                u20Var.b.o();
                u20Var.h = true;
                this.G1 = null;
            }
            c0(false);
            m0(false);
            return;
        }
        ot6.d0(this.i1).E1(this.n1, this.o1, null);
        if (this.C1 == 1) {
            TLRPC.TL_document tL_document2 = this.g1;
            String absolutePath = file.getAbsolutePath();
            long j3 = this.n1;
            y57 y57Var = this.r1;
            y57 y57Var2 = this.s1;
            boolean z = this.D1;
            int i3 = this.E1;
            if (this.F1) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            caa f = caa.f(tL_document2, null, absolutePath, j3, y57Var, y57Var2, null, null, null, null, z, i3, 0, i, null, null, false);
            f.R = this.p1;
            f.T = this.q1;
            f.H = this.t1;
            f.K = this.u1;
            f.Q = 0L;
            eaa.B(this.i1).q0(f);
        }
        ep7 f3 = ep7.f(this.i1);
        Integer valueOf = Integer.valueOf(this.h1);
        if (this.C1 == 2) {
            TLRPC.TL_document tL_document3 = this.g1;
            str = file.getAbsolutePath();
            tL_document = tL_document3;
        } else {
            tL_document = null;
        }
        f3.k(ep7.s2, valueOf, tL_document, str);
        u(true);
    }

    public final void p0(boolean z, float f) {
        String str;
        float f3;
        String str2;
        if (z) {
            if (this.r0 >= 6.0f && f == 1.0f && this.v0 != null) {
                this.j0.f0();
                y57 y57Var = this.v0;
                gl.e3(new ct(this, y57Var, y57Var.b0, (byte) 1), 50L);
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
        bic bicVar = this.j0;
        if (bicVar != null) {
            bicVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            bic bicVar2 = this.F0;
            if (bicVar2 != null) {
                bicVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor edit = ce7.e1().edit();
        if (z) {
            str = "musicPlaybackSpeed";
        } else {
            str = "playbackSpeed";
        }
        SharedPreferences.Editor putFloat = edit.putFloat(str, f);
        if (z) {
            f3 = this.t0;
            str2 = "fastMusicPlaybackSpeed";
        } else {
            f3 = this.s0;
            str2 = "fastPlaybackSpeed";
        }
        putFloat.putFloat(str2, f3).commit();
        ep7.e().k(ep7.M4, new Object[0]);
        if (!this.U1) {
            fo.B(f);
        }
    }

    public final void q0() {
        float f;
        try {
            if (this.Y != 1) {
                f = 1.0f;
            } else {
                f = 0.2f;
            }
            bic bicVar = this.j0;
            float f3 = 0.0f;
            if (bicVar != null) {
                if (!fo.w()) {
                    f3 = f * this.Q1;
                }
                bicVar.A0(f3);
                return;
            }
            bic bicVar2 = this.F0;
            if (bicVar2 != null) {
                if (fo.w()) {
                    f = 0.0f;
                }
                bicVar2.A0(f);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final boolean r0(ArrayList arrayList, y57 y57Var, long j, boolean z, sp6 sp6Var, long j3) {
        HashMap hashMap;
        y57 y57Var2 = this.v0;
        ArrayList arrayList2 = this.S0;
        if (y57Var2 == y57Var) {
            int indexOf = arrayList2.indexOf(y57Var);
            if (indexOf >= 0) {
                this.V0 = indexOf;
            }
            return W(y57Var);
        }
        this.W0 = !z;
        this.Z0 = j;
        this.C0 = !arrayList2.isEmpty();
        n();
        this.D0 = sp6Var;
        this.b1 = j3;
        boolean z2 = false;
        if (!arrayList.isEmpty() && fg3.B(y57.B0(((y57) arrayList.get(0)).k))) {
            z2 = true;
        }
        int size = arrayList.size() - 1;
        int i = Integer.MAX_VALUE;
        int i3 = Integer.MIN_VALUE;
        while (true) {
            hashMap = this.T0;
            if (size < 0) {
                break;
            }
            y57 y57Var3 = (y57) arrayList.get(size);
            if (y57Var3.I3()) {
                int e1 = y57Var3.e1();
                if (e1 > 0 || z2) {
                    i = Math.min(i, e1);
                    i3 = Math.max(i3, e1);
                }
                arrayList2.add(y57Var3);
                hashMap.put(Integer.valueOf(e1), y57Var3);
            }
            size--;
        }
        y0();
        int indexOf2 = arrayList2.indexOf(y57Var);
        this.V0 = indexOf2;
        if (indexOf2 == -1) {
            n();
            this.V0 = arrayList2.size();
            arrayList2.add(y57Var);
            hashMap.put(Integer.valueOf(y57Var.e1()), y57Var);
        }
        if (y57Var.I3() && !y57Var.r1) {
            if (kha.J0) {
                b();
            }
            if (z) {
                if (this.D0 == null) {
                    final ot6 d0 = ot6.d0(y57Var.K1);
                    final long B0 = y57.B0(y57Var.k);
                    final long j4 = this.b1;
                    final long j5 = i;
                    final long j6 = i3;
                    d0.getMessagesStorage().a.c(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.us6.run():void");
                        }
                    });
                } else {
                    this.a1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return W(y57Var);
    }

    public final void s0(boolean z) {
        um4 um4Var;
        float f;
        float f3;
        sq9 sq9Var = this.I0;
        if (sq9Var != null && (um4Var = sq9Var.a.e) != null && um4Var.P != z && um4Var.j != null) {
            um4Var.P = z;
            if (z) {
                um4Var.d();
            }
            AnimatorSet animatorSet = um4Var.Q;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            um4Var.Q = animatorSet2;
            animatorSet2.setDuration(150L);
            um4Var.Q.setInterpolator(t43.f);
            AnimatorSet animatorSet3 = um4Var.Q;
            tm4 tm4Var = um4Var.j;
            Property property = View.ALPHA;
            float f4 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(tm4Var, property, f);
            tm4 tm4Var2 = um4Var.j;
            Property property2 = View.SCALE_X;
            if (z) {
                f3 = 0.8f;
            } else {
                f3 = 1.0f;
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(tm4Var2, property2, f3);
            tm4 tm4Var3 = um4Var.j;
            Property property3 = View.SCALE_Y;
            if (z) {
                f4 = 0.8f;
            }
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(tm4Var3, property3, f4));
            um4Var.Q.start();
        }
    }

    public final void t0(TextureView textureView, ix ixVar, FrameLayout frameLayout, boolean z) {
        boolean z2;
        if (textureView != null) {
            if (!z && this.H0 == textureView) {
                if (this.F0 != null && this.I0 == null) {
                    x0(w());
                }
                E();
                this.H0 = null;
                this.M0 = null;
                this.O0 = null;
            } else if (this.F0 != null && textureView != this.H0) {
                E();
                if (ixVar != null && ixVar.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.N0 = z2;
                this.H0 = textureView;
                if (this.I0 == null) {
                    this.F0.z0(textureView);
                }
                this.M0 = ixVar;
                this.O0 = frameLayout;
                if (this.Q0 && ixVar != null) {
                    ixVar.a(this.P0, 0);
                }
            }
        }
    }

    public final void u(boolean z) {
        File file;
        c0(false);
        m0(false);
        u20 u20Var = this.G1;
        if (u20Var != null) {
            u20Var.b.o();
            u20Var.h = true;
            this.G1 = null;
        }
        if (!z && (file = this.k1) != null) {
            t60.b(file);
            this.k1.delete();
        }
        d0();
        this.y0 = false;
        this.r = false;
        this.P = false;
    }

    public final void u0() {
        this.M = true;
        AudioManager audioManager = dr7.p0;
        audioManager.setBluetoothScoOn(false);
        audioManager.setSpeakerphoneOn(false);
    }

    public final void v0(ArrayList arrayList, boolean z) {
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
                y57 y57Var = (y57) this.f0.get(i);
                this.g0.put(y57Var.e1(), y57Var);
            }
        }
    }

    public final Bitmap w() {
        ix ixVar;
        if (this.H0 != null && (ixVar = this.M0) != null && ixVar.getParent() != null && this.H0.isAvailable()) {
            try {
                return this.H0.getBitmap();
            } catch (Throwable th) {
                yc4.g(th, true);
            }
        }
        return null;
    }

    public final defpackage.yh2 x() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.x():yh2");
    }

    public final void x0(Bitmap bitmap) {
        if (this.F0 != null) {
            sq9 sq9Var = this.I0;
            if (sq9Var == null) {
                if (this.K0 == null) {
                    return;
                }
                sq9 sq9Var2 = new sq9();
                this.I0 = sq9Var2;
                try {
                    sq9Var2.b = sq9Var2.a.i(this.K0, bitmap, true);
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                if (sq9Var2.b == null) {
                    this.I0 = null;
                    sq9Var2.a();
                    return;
                }
            } else {
                sq9Var.a.e();
            }
            E();
            this.F0.z0(this.I0.b);
        }
    }

    public final void y0() {
        Collections.sort(this.S0, new am6((byte) 1));
    }

    public final void z0(boolean z) {
        boolean z2;
        y57 y57Var = this.v0;
        if (y57Var != null) {
            int i = 0;
            ep7.f(y57Var.K1).k(ep7.u2, Boolean.valueOf(this.M));
            bic bicVar = this.F0;
            if (bicVar != null) {
                if (!this.M) {
                    i = 3;
                }
                bicVar.w0(i);
                if (!z) {
                    if (this.F0.S() < 1000) {
                        this.F0.o0(0L);
                    }
                    this.F0.g0();
                    return;
                }
                V(this.v0, true);
                return;
            }
            bic bicVar2 = this.j0;
            if (bicVar2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            y57 y57Var2 = this.v0;
            float f = y57Var2.b0;
            int i3 = y57Var2.j0;
            if (!z && bicVar2 != null && bicVar2.c0() && i3 * f <= 1.0f) {
                y57Var2.b0 = 0.0f;
            } else {
                y57Var2.b0 = f;
            }
            m(false, true, false, false);
            W(y57Var2);
            if (z) {
                if (z2) {
                    gl.e3(new ro6(this, y57Var2, (byte) 1), 100L);
                } else {
                    V(y57Var2, true);
                }
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
