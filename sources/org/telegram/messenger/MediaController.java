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
public class MediaController implements AudioManager.OnAudioFocusChangeListener, qv7, SensorEventListener {
    public static final ConcurrentHashMap K1 = new ConcurrentHashMap();
    public static volatile MediaController L1;
    public static long M1;
    public static boolean N1;
    public boolean A1;
    public boolean B0;
    public t30 B1;
    public boolean C0;
    public ny6 C1;
    public xu6 D0;
    public float D1;
    public byte E;
    public o10 E0;
    public ValueAnimator E1;
    public int F;
    public xpc F0;
    public int G;
    public boolean G0;
    public pw G1;
    public long H;
    public TextureView H0;
    public boolean H1;
    public jx9 I0;
    public uu6 I1;
    public boolean J;
    public ImageView J0;
    public zu6 J1;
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
    public jj7 R0;
    public byte V;
    public int V0;
    public boolean W;
    public boolean W0;
    public boolean X;
    public boolean Y0;
    public boolean Z;
    public long Z0;
    public int a1;
    public bv6 b0;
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
    public sd7 m1;
    public Sensor n;
    public int n0;
    public db7 n1;
    public String o0;
    public db7 o1;
    public long p0;
    public TL_stories.StoryItem p1;
    public dea q1;
    public boolean r;
    public gw1 s;
    public byte s1;
    public boolean t1;
    public float u0;
    public int u1;
    public db7 v0;
    public boolean v1;
    public boolean w;
    public db7 w0;
    public volatile b40 w1;
    public long x;
    public tu6 x0;
    public volatile yt6 x1;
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
    public xpc j0 = null;
    public xpc k0 = null;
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
    public final gu6 d1 = new gu6(this);
    public int f1 = -1;
    public final Object r1 = new Object();
    public final lf0 F1 = new lf0(this, (byte) 8);

    public MediaController() {
        Utilities.e.b(new xt6(this, (byte) 0));
        bm.f3(new xt6(this, (byte) 1));
    }

    public static int B(String str) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
        } catch (Exception e) {
            cg4.g(e, true);
            i = 0;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            cg4.g(th, true);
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
                                cg4.g(e, true);
                                return true;
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                cg4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    cg4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void G0(File file, File file2, OutputStream outputStream, boolean[] zArr) {
        String n = ft8.n(file2.length(), "<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?><x:xmpmeta xmlns:x=\"adobe:ns:meta/\"><rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\"><rdf:Description rdf:about=\"\" xmlns:GCamera=\"http://ns.google.com/photos/1.0/camera/\" xmlns:Container=\"http://ns.google.com/photos/1.0/container/\" xmlns:Item=\"http://ns.google.com/photos/1.0/container/item/\" GCamera:MotionPhoto=\"1\" GCamera:MotionPhotoVersion=\"1\" GCamera:MotionPhotoPresentationTimestampUs=\"0\"><Container:Directory><rdf:Seq><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"image/jpeg\" Item:Semantic=\"Primary\" Item:Length=\"0\" Item:Padding=\"0\"/></rdf:li><rdf:li rdf:parseType=\"Resource\"><Container:Item Item:Mime=\"video/mp4\" Item:Semantic=\"MotionPhoto\" Item:Length=\"", "\" Item:Padding=\"0\"/></rdf:li></rdf:Seq></Container:Directory></rdf:Description></rdf:RDF></x:xmpmeta><?xpacket end=\"w\"?>");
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
            wu3.d(ss9.j(length, "XMP segment too large: "));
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
                                    cg4.g(e, true);
                                    return true;
                                }
                            }
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return false;
                }
            } catch (Exception e3) {
                cg4.g(e3, true);
                return false;
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    cg4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static void M() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            bm.f3(new nn6((byte) 2));
        } else {
            sy4.a().b(0);
        }
    }

    public static int O(int r5, int r6, int r7, int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.O(int, int, int, int, int):int");
    }

    public static void a0(String str, String str2, Context context, cnc cncVar) {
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
                        deVar2.n(ki6.M0(2131748497, null));
                        deVar2.setCanceledOnTouchOutside(false);
                        deVar2.setCancelable(true);
                        deVar2.setOnCancelListener(new jp1(zArr, (byte) 3));
                        bm.g3(new zt6(zArr2, deVar2, (byte) 1), 250L);
                        deVar = deVar2;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        deVar = null;
                    }
                    new Thread(new cg7(file, file2, zArr, cncVar, deVar, zArr2)).start();
                    return;
                }
                return;
            }
            b0(str, context, 0, null, null, cncVar);
        }
    }

    public static void b0(java.lang.String r12, android.content.Context r13, int r14, java.lang.String r15, java.lang.String r16, defpackage.cnc r17) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.b0(java.lang.String, android.content.Context, int, java.lang.String, java.lang.String, cnc):void");
    }

    public static Uri c0(int i, File file, String str) {
        Uri contentUri;
        try {
            ContentValues contentValues = new ContentValues();
            String E = xf4.E(file);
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
            cg4.g(e, true);
            return null;
        }
    }

    public static native boolean cropOpusFile(String str, String str2, long j, long j2);

    public static void d0(Context context, k5 k5Var, ArrayList arrayList, vl7 vl7Var) {
        s83 s83Var;
        if (arrayList.isEmpty()) {
            return;
        }
        ?? obj = new Object();
        obj.d = new HashMap();
        obj.a = k5Var;
        obj.c = arrayList;
        obj.s = vl7Var;
        obj.w = ((db7) arrayList.get(0)).K3();
        int i = k5Var.a;
        uv7.f(i).a(obj, uv7.a2);
        uv7.f(i).a(obj, uv7.Z1);
        uv7.f(i).a(obj, uv7.b2);
        if (PhotoViewer.r0().V0()) {
            s83Var = new s83();
        } else {
            s83Var = null;
        }
        de deVar = new de(2, s83Var, context);
        obj.b = deVar;
        deVar.n(ki6.M0(2131748497, null));
        deVar.setCancelable(true);
        deVar.I = true;
        deVar.setOnCancelListener(new lt0(obj, (byte) 13));
        bm.g3(new qu6(obj, (byte) 1), 250L);
        new Thread(new qu6(obj, (byte) 2)).start();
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
            cg4.g(e, true);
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
            for (AudioDeviceInfo audioDeviceInfo : sx7.p0.getDevices(2)) {
                int type = audioDeviceInfo.getType();
                if ((type == 8 || type == 7 || type == 26 || type == 27 || type == 4 || type == 3) && audioDeviceInfo.isSink()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            cg4.g(e, true);
            return false;
        }
    }

    public static java.lang.String x(android.net.Uri r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.x(android.net.Uri):java.lang.String");
    }

    public static MediaController y() {
        MediaController mediaController;
        MediaController mediaController2 = L1;
        if (mediaController2 == null) {
            synchronized (MediaController.class) {
                mediaController = L1;
                if (mediaController == null) {
                    mediaController = new MediaController();
                    L1 = mediaController;
                }
            }
            return mediaController;
        }
        return mediaController2;
    }

    public final long A(db7 db7Var) {
        db7 db7Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && db7Var != null && db7Var2 != null && K(db7Var)) {
            try {
                xpc xpcVar = this.j0;
                if (xpcVar != null) {
                    return xpcVar.S();
                }
                xpc xpcVar2 = this.F0;
                if (xpcVar2 != null) {
                    return xpcVar2.S();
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
                        ConcurrentHashMap concurrentHashMap = MediaController.K1;
                        uv7 f = uv7.f(i4);
                        Integer valueOf = Integer.valueOf(i5);
                        if (i == 2) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        f.k(uv7.p2, valueOf, Integer.valueOf(i6));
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
        db7 db7Var = this.v0;
        if (db7Var == null || ((!db7.T4(db7Var.k) && !this.v0.i4()) || (arrayList = this.f0) == null || arrayList.size() <= 1 || !this.f0.contains(this.v0) || this.f0.indexOf(this.v0) >= this.f0.size() - 1)) {
            return true;
        }
        return false;
    }

    public final boolean C0(int i, ArrayList arrayList) {
        boolean z;
        int size;
        db7 db7Var;
        int i2;
        db7 db7Var2;
        int i3 = this.V0;
        int i4 = 0;
        if (ConnectionsManager.getInstance(ilc.t0).getConnectionState() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.V0 += i;
        if (z) {
            while (this.V0 < arrayList.size() && (i2 = this.V0) >= 0 && ((db7Var2 = (db7) arrayList.get(i2)) == null || !db7Var2.z0)) {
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
                    db7Var = (db7) arrayList.get(i6);
                    if (db7Var == null && db7Var.z0) {
                        break;
                    }
                    this.V0 += i;
                } else {
                    if (i6 < i3) {
                        break;
                    }
                    db7Var = (db7) arrayList.get(i6);
                    if (db7Var == null) {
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
        db7 db7Var = this.v0;
        if (db7Var != null && G() && this.i0 && (db7.T4(db7Var.k) || db7Var.K3())) {
            Q(db7Var);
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

    public final void F0(db7 db7Var, int[] iArr, boolean z, boolean z2, int i) {
        db7 db7Var2;
        if (this.F0 != null) {
            if (i != 4 && i != 1) {
                try {
                    this.K0.getWindow().addFlags(128);
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            } else {
                try {
                    this.K0.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
            }
            gu6 gu6Var = this.d1;
            if (i == 3) {
                this.G0 = true;
                db7 db7Var3 = this.v0;
                if (db7Var3 != null && (db7.N4(db7Var3.k) || this.v0.i4())) {
                    bm.r(gu6Var);
                    xf4.H(db7Var.K1).b0(this.v0.F0(), true, false);
                }
                this.Q0 = true;
            } else if (i == 2) {
                if (z2 && (db7Var2 = this.v0) != null) {
                    if (db7.N4(db7Var2.k) || this.v0.i4()) {
                        if (this.G0) {
                            gu6Var.run();
                        } else {
                            bm.g3(gu6Var, 1000L);
                        }
                    }
                }
            } else if (this.F0.c0() && i == 4) {
                db7 db7Var4 = this.v0;
                if (db7Var4 != null && db7.N4(db7Var4.k) && !z && (iArr == null || iArr[0] < 4)) {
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

    public final boolean H(db7 db7Var) {
        db7 db7Var2;
        boolean z;
        if (db7Var == null || !db7Var.j2) {
            if ((this.j0 != null || this.F0 != null) && db7Var != null && (db7Var2 = this.v0) != null) {
                long j = db7Var2.T;
                if (j != 0 && j == db7Var.T) {
                    z = this.B0;
                } else if (K(db7Var)) {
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

    public final boolean K(db7 db7Var) {
        boolean z;
        boolean z2;
        db7 db7Var2 = this.v0;
        if (db7Var2 != null && db7.B0(db7Var2.k) == db7.B0(db7Var.k) && this.v0.f1() == db7Var.f1()) {
            if (this.v0.T == 0) {
                z = true;
            } else {
                z = false;
            }
            if (db7Var.T == 0) {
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

    public final boolean P(db7 db7Var, boolean z) {
        if ((this.j0 != null || this.F0 != null) && db7Var != null && this.v0 != null && K(db7Var)) {
            y0();
            try {
                if (this.j0 != null) {
                    if (z && !gp.w() && !db7.T4(this.v0.k) && this.v0.M0() * (1.0f - this.v0.b0) > 1.0d && LaunchActivity.H1) {
                        ValueAnimator valueAnimator = this.E1;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            this.E1.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        this.E1 = ofFloat;
                        ofFloat.addUpdateListener(this.F1);
                        this.E1.setDuration(300L);
                        this.E1.addListener(new sx4(this, (byte) 23));
                        this.E1.start();
                    } else {
                        this.j0.f0();
                    }
                } else {
                    xpc xpcVar = this.F0;
                    if (xpcVar != null) {
                        xpcVar.f0();
                    }
                }
                this.h0 = true;
                uv7.f(this.v0.K1).k(uv7.i2, Integer.valueOf(this.v0.f1()));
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
                    cg4.g(e, true);
                    return true;
                }
            } catch (Exception e2) {
                cg4.g(e2, true);
                this.h0 = false;
            }
        }
        return false;
    }

    public final boolean Q(final defpackage.db7 r44) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.Q(db7):boolean");
    }

    public final void R(int i) {
        int i2 = this.V0;
        if (i2 >= 0) {
            ArrayList arrayList = this.S0;
            if (i2 < arrayList.size()) {
                this.V0 = i;
                this.C0 = true;
                db7 db7Var = (db7) arrayList.get(i);
                if (this.v0 != null && !K(db7Var)) {
                    this.v0.J5();
                }
                Q(db7Var);
            }
        }
    }

    public final void S(boolean z) {
        ArrayList arrayList;
        boolean z2;
        int i;
        int i2;
        if (joa.J0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (z && (((i2 = joa.O0) == 2 || (i2 == 1 && arrayList.size() == 1)) && !this.W0)) {
            l(false, false, false, false);
            int i3 = this.V0;
            if (i3 >= 0 && i3 < arrayList.size()) {
                db7 db7Var = (db7) arrayList.get(this.V0);
                db7Var.b0 = 0.0f;
                db7Var.i0 = 0;
                Q(db7Var);
                return;
            }
            return;
        }
        if (this.R0 != null) {
            if (!joa.K0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = joa.K0;
        }
        if (z2) {
            i = 1;
        } else {
            i = -1;
        }
        if (C0(i, arrayList) && z && joa.O0 == 0 && !this.W0) {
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
                        cg4.g(e, true);
                    }
                    bm.r(this.d1);
                    xf4.H(this.v0.K1).b0(this.v0.F0(), true, false);
                } else {
                    return;
                }
            } else {
                tu6 tu6Var = this.x0;
                if (tu6Var != null) {
                    tu6Var.a();
                    this.x0 = null;
                }
                try {
                    this.j0.l0();
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
                this.j0 = null;
                gyb.M1(this.v0);
            }
            y0();
            this.h0 = true;
            db7 db7Var2 = this.v0;
            db7Var2.b0 = 0.0f;
            db7Var2.i0 = 0;
            uv7.f(db7Var2.K1).k(uv7.g2, Integer.valueOf(this.v0.f1()), 0);
            uv7.f(this.v0.K1).k(uv7.i2, Integer.valueOf(this.v0.f1()));
            return;
        }
        int i4 = this.V0;
        if (i4 >= 0 && i4 < arrayList.size()) {
            db7 db7Var3 = this.v0;
            if (db7Var3 != null) {
                db7Var3.J5();
            }
            this.C0 = true;
            Q((db7) arrayList.get(this.V0));
        }
    }

    public final void T() {
        ArrayList arrayList;
        int i;
        boolean z;
        int i2;
        if (joa.J0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (!arrayList.isEmpty() && (i = this.V0) >= 0 && i < arrayList.size()) {
            db7 db7Var = (db7) arrayList.get(this.V0);
            if (db7Var.i0 > 10) {
                f0(db7Var, 0.0f);
                return;
            }
            if (this.R0 != null) {
                if (!joa.K0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = joa.K0;
            }
            if (z) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            C0(i2, arrayList);
            if (this.V0 < arrayList.size()) {
                this.C0 = true;
                Q((db7) arrayList.get(this.V0));
            }
        }
    }

    public final void U(boolean z) {
        dea deaVar;
        long j;
        if (D()) {
            B0(false);
        } else if (z) {
            int currentAccount = this.s.getCurrentAccount();
            long a = this.s.a();
            gw1 gw1Var = this.s;
            db7 db7Var = gw1Var.m4;
            int classGuid = gw1Var.getClassGuid();
            gw1 gw1Var2 = this.s;
            sd7 sd7Var = null;
            if (gw1Var2 != null) {
                deaVar = gw1Var2.W6();
            } else {
                deaVar = null;
            }
            gw1 gw1Var3 = this.s;
            if (gw1Var3 != null) {
                j = gw1Var3.i7();
            } else {
                j = 0;
            }
            gw1 gw1Var4 = this.s;
            if (gw1Var4 != null) {
                sd7Var = gw1Var4.y5;
            }
            w0(currentAccount, a, null, db7Var, null, classGuid, false, deaVar, j, sd7Var);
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
            if (!z2 && joa.A0 && sx7.p0.requestAudioFocus(i10Var, 3, 2) == 1) {
                this.W = true;
            }
        } else if (z2) {
            sx7.p0.abandonAudioFocus(i10Var);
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
        db7 db7Var;
        zu6 zu6Var = this.J1;
        if (zu6Var != null) {
            db7 db7Var2 = zu6Var.a;
            this.J1 = null;
            if (joa.J0) {
                arrayList = this.U0;
            } else {
                arrayList = this.S0;
            }
            if (arrayList != null && (i = this.V0) >= 0 && i < arrayList.size() && (db7Var = (db7) arrayList.get(this.V0)) != null && db7.B0(db7Var.k) == db7.B0(db7Var2.k) && db7Var.f1() == db7Var2.f1()) {
                this.C0 = false;
                float f = zu6Var.b;
                db7Var.c0 = f;
                db7Var.b0 = f;
                db7Var.d0 = zu6Var.c;
                db7Var.i0 = zu6Var.d;
                Q(db7Var);
                P(db7Var, false);
                return true;
            }
        }
        return false;
    }

    public final void Z() {
        db7 db7Var;
        xpc xpcVar = this.j0;
        if (xpcVar != null && (db7Var = this.v0) != null && !this.h0) {
            if (xpcVar.d != null && xpcVar.M == 2) {
                l(false, false, false, false);
                Q(db7Var);
                return;
            }
            xpcVar.g0();
        }
    }

    public final void a() {
        db7 db7Var;
        ArrayList arrayList = this.S0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            ArrayList arrayList3 = this.U0;
            arrayList3.clear();
            int i = this.V0;
            if (i >= 0 && i < arrayList.size()) {
                db7Var = (db7) arrayList.get(this.V0);
                arrayList2.remove(this.V0);
            } else {
                db7Var = null;
            }
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                int nextInt = Utilities.b.nextInt(arrayList2.size());
                arrayList3.add((db7) arrayList2.get(nextInt));
                arrayList2.remove(nextInt);
            }
            if (db7Var != null) {
                arrayList3.add(db7Var);
                this.V0 = arrayList3.size() - 1;
            }
        }
    }

    public final boolean b() {
        db7 db7Var = this.v0;
        if (db7Var != null) {
            if ((db7Var.K3() || db7.T4(this.v0.k) || this.v0.i4()) && !this.v0.U4() && !this.v0.h4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c(db7 db7Var) {
        if (db7Var != null && !this.c0.isEmpty()) {
            for (int i = 0; i < this.c0.size(); i++) {
                bv6 bv6Var = (bv6) this.c0.get(i);
                db7 db7Var2 = bv6Var.a;
                if (db7Var2.T(db7Var) && db7Var2.K1 == db7Var.K1) {
                    if (i == 0) {
                        synchronized (this.b) {
                            bv6Var.b.V = true;
                        }
                        return;
                    }
                    this.a0.remove((bv6) this.c0.remove(i));
                    e(true);
                    return;
                }
            }
        }
    }

    public final void d(db7 db7Var) {
        byte b;
        int i;
        int requestAudioFocus;
        if (!db7.T4(db7Var.k) && !db7Var.i4()) {
            b = 1;
        } else if (this.M) {
            b = 3;
        } else {
            b = 2;
        }
        if (this.V != b) {
            this.V = b;
            if (b == 3) {
                requestAudioFocus = sx7.p0.requestAudioFocus(this, 0, 1);
            } else {
                AudioManager audioManager = sx7.p0;
                if (b == 2 && !joa.B0) {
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
        jj7 jj7Var;
        db7 db7Var;
        ArrayList arrayList;
        char c;
        int indexOf;
        int i3 = 0;
        if (i != uv7.a2 && i != uv7.T1) {
            if (i == uv7.v) {
                if (!((Boolean) objArr[2]).booleanValue()) {
                    long longValue = ((Long) objArr[1]).longValue();
                    ArrayList arrayList2 = (ArrayList) objArr[0];
                    db7 db7Var2 = this.v0;
                    if (db7Var2 != null && longValue == db7Var2.k.peer_id.channel_id && arrayList2.contains(Integer.valueOf(db7Var2.f1()))) {
                        l(true, true, false, false);
                    }
                    ArrayList arrayList3 = this.f0;
                    if (arrayList3 != null && !arrayList3.isEmpty() && longValue == ((db7) this.f0.get(0)).k.peer_id.channel_id) {
                        while (i3 < arrayList2.size()) {
                            Integer num = (Integer) arrayList2.get(i3);
                            db7 db7Var3 = (db7) this.g0.get(num.intValue());
                            this.g0.remove(num.intValue());
                            if (db7Var3 != null) {
                                this.f0.remove(db7Var3);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                }
                return;
            } else if (i == uv7.g0) {
                long longValue2 = ((Long) objArr[0]).longValue();
                db7 db7Var4 = this.v0;
                if (db7Var4 != null && db7.B0(db7Var4.k) == longValue2) {
                    l(false, true, false, false);
                    return;
                }
                return;
            } else {
                int i4 = uv7.M0;
                int[] iArr = this.c1;
                HashMap hashMap = this.T0;
                ArrayList arrayList4 = this.S0;
                if (i == i4) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    long longValue4 = ((Long) objArr[3]).longValue();
                    db7 db7Var5 = this.v0;
                    if (db7Var5 != null && db7Var5.K3() && db7.B0(this.v0.k) == longValue3 && this.b1 == longValue4 && !this.v0.r1) {
                        arrayList4.addAll(0, (ArrayList) objArr[1]);
                        arrayList4.addAll((ArrayList) objArr[2]);
                        int size = arrayList4.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            db7 db7Var6 = (db7) arrayList4.get(i5);
                            hashMap.put(Integer.valueOf(db7Var6.f1()), db7Var6);
                            iArr[0] = Math.min(iArr[0], db7Var6.f1());
                        }
                        s0();
                        if (joa.J0) {
                            a();
                        } else {
                            db7 db7Var7 = this.v0;
                            if (db7Var7 != null && (indexOf = arrayList4.indexOf(db7Var7)) >= 0) {
                                this.V0 = indexOf;
                            }
                        }
                        this.a1 = ConnectionsManager.generateClassGuid();
                        return;
                    }
                    return;
                }
                int i6 = uv7.X;
                int i7 = uv7.N0;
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
                            db7 db7Var8 = (db7) arrayList5.get(i9);
                            if (!db7Var8.U4() && !hashMap.containsKey(Integer.valueOf(db7Var8.f1()))) {
                                i8++;
                                arrayList4.add(0, db7Var8);
                                hashMap.put(Integer.valueOf(db7Var8.f1()), db7Var8);
                                iArr[c] = Math.min(iArr[c], db7Var8.f1());
                            }
                        }
                        s0();
                        int indexOf2 = arrayList4.indexOf(this.v0);
                        if (indexOf2 >= 0) {
                            this.V0 = indexOf2;
                        }
                        this.Y0 = false;
                        if (joa.J0) {
                            a();
                        }
                        if (i8 != 0) {
                            uv7.f(this.v0.K1).k(i7, Integer.valueOf(i8));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 1) {
                    if (!((Boolean) objArr[2]).booleanValue() && (arrayList = this.f0) != null && !arrayList.isEmpty() && ((Long) objArr[0]).longValue() == db7.B0(((db7) this.f0.get(0)).k)) {
                        ArrayList arrayList6 = (ArrayList) objArr[1];
                        while (i3 < arrayList6.size()) {
                            db7 db7Var9 = (db7) arrayList6.get(i3);
                            if ((db7.T4(db7Var9.k) || db7Var9.i4()) && !db7Var9.U4() && !db7Var9.h4() && (!this.e0 || (db7Var9.k.media_unread && !db7Var9.P3()))) {
                                this.f0.add(db7Var9);
                                this.g0.put(db7Var9.f1(), db7Var9);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                } else if (i == uv7.M4) {
                    xpc xpcVar = (xpc) objArr[0];
                    if (this.F0 != xpcVar && this.j0 != xpcVar) {
                        db7 db7Var10 = this.v0;
                        if (db7Var10 != null && H(db7Var10) && !G() && (db7Var10.K3() || db7.T4(db7Var10.k))) {
                            this.i0 = true;
                        }
                        P(db7Var10, true);
                        return;
                    }
                    return;
                } else if (i == uv7.X3 && (jj7Var = this.R0) != null && objArr[0] == jj7Var) {
                    int size2 = jj7Var.c.size() - arrayList4.size();
                    arrayList4.clear();
                    arrayList4.addAll(this.R0.c);
                    s0();
                    if (joa.J0) {
                        a();
                    } else {
                        db7 db7Var11 = this.v0;
                        if (db7Var11 != null) {
                            int indexOf3 = arrayList4.indexOf(db7Var11);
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
                                    Q((db7) arrayList4.get(0));
                                }
                            }
                        }
                    }
                    if (size2 != 0 && (db7Var = this.v0) != null) {
                        uv7.f(db7Var.K1).k(i7, Integer.valueOf(size2));
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
        }
        String str = (String) objArr[0];
        db7 db7Var12 = this.v0;
        if (db7Var12 != null && db7Var12.K1 == i2 && xf4.s(null, db7Var12.F0()).equals(str)) {
            if (this.B0) {
                this.C0 = true;
                Q(this.v0);
            } else if (this.E0 == null) {
                try {
                    xf4.H(ilc.t0);
                    this.E0 = o10.a(xf4.O(this.v0.k, false, true));
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
        }
    }

    public final void e(boolean z) {
        bv6 bv6Var;
        if (!this.a0.isEmpty()) {
            bv6Var = (bv6) this.a0.get(0);
            this.b0 = bv6Var;
        } else {
            bv6Var = null;
            this.b0 = null;
        }
        if (bv6Var != null || z) {
            if (VideoEncodingService.e == null) {
                try {
                    a.b.startService(new Intent(a.b, VideoEncodingService.class));
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            } else if (z) {
                bv6 bv6Var2 = y().b0;
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService.b != bv6Var2) {
                    if (bv6Var2 != null) {
                        videoEncodingService.a(bv6Var2);
                    } else {
                        videoEncodingService.stopSelf();
                    }
                }
            }
        }
    }

    public final boolean e0(db7 db7Var, boolean z, boolean z2, boolean z3) {
        bpc bpcVar;
        if (db7Var != null) {
            bpcVar = db7Var.r0;
        } else {
            bpcVar = null;
        }
        if (db7Var != null && bpcVar != null) {
            ArrayList arrayList = this.c0;
            if (z) {
                if (arrayList.isEmpty()) {
                    new File(db7Var.k.attachPath).delete();
                }
            }
            ?? obj = new Object();
            obj.a = db7Var;
            obj.c = db7Var.K1;
            obj.b = bpcVar;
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
        lt3 q = lt3.q(i);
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
        if (joa.J0) {
            arrayList = this.U0;
        } else {
            arrayList = this.S0;
        }
        if (arrayList != null && arrayList.size() >= 2) {
            if (this.R0 != null) {
                if (!joa.K0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = joa.K0;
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
                db7 db7Var = (db7) arrayList.get(i2);
                File file = null;
                if (!TextUtils.isEmpty(db7Var.k.attachPath)) {
                    File file2 = new File(db7Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    xf4.H(i);
                    O = xf4.O(db7Var.k, false, true);
                }
                O.exists();
                if (O != file && !O.exists() && db7Var.K3()) {
                    xf4 H = xf4.H(i);
                    TLRPC.Document F0 = db7Var.F0();
                    if (!db7.V5(db7Var.k)) {
                        i3 = 0;
                    }
                    H.Z(F0, db7Var, 0, i3);
                }
            }
        }
    }

    public final void f0(db7 db7Var, float f) {
        db7 db7Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && db7Var != null && db7Var2 != null && K(db7Var)) {
            try {
                xpc xpcVar = this.j0;
                if (xpcVar != null) {
                    long U = xpcVar.U();
                    if (U == -9223372036854775807L) {
                        this.u0 = f;
                    } else {
                        db7Var2.b0 = f;
                        long j = (int) (((float) U) * f);
                        this.j0.p0(j, false);
                        db7Var2.e0 = j;
                        if (!this.H1) {
                            gp.x(j);
                        }
                    }
                } else {
                    xpc xpcVar2 = this.F0;
                    if (xpcVar2 != null) {
                        xpcVar2.o0(((float) xpcVar2.U()) * f);
                        if (!this.H1) {
                            gp.x(((float) this.F0.U()) * f);
                        }
                    }
                }
                uv7.f(db7Var.K1).k(uv7.k2, Integer.valueOf(db7Var2.f1()), Float.valueOf(f));
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    public final void g(int i) {
        File O;
        ArrayList arrayList = this.f0;
        if (arrayList != null) {
            int i2 = 2;
            if (arrayList.size() >= 2) {
                db7 db7Var = (db7) this.f0.get(1);
                String str = db7Var.k.attachPath;
                File file = null;
                if (str != null && str.length() > 0) {
                    File file2 = new File(db7Var.k.attachPath);
                    if (file2.exists()) {
                        file = file2;
                    }
                }
                if (file != null) {
                    O = file;
                } else {
                    xf4.H(i);
                    O = xf4.O(db7Var.k, false, true);
                }
                O.exists();
                if (O != file && !O.exists()) {
                    xf4 H = xf4.H(i);
                    TLRPC.Document F0 = db7Var.F0();
                    if (!db7.V5(db7Var.k)) {
                        i2 = 0;
                    }
                    H.Z(F0, db7Var, 0, i2);
                }
            }
        }
    }

    public final void g0(db7 db7Var, long j) {
        long j2;
        db7 db7Var2 = this.v0;
        if ((this.j0 != null || this.F0 != null) && db7Var != null) {
            int i = db7Var.K1;
            if (db7Var2 != null && K(db7Var)) {
                try {
                    xpc xpcVar = this.j0;
                    if (xpcVar != null) {
                        j2 = xpcVar.U();
                        if (j2 != -9223372036854775807L) {
                            db7Var2.b0 = Utilities.l(((float) j) / ((float) j2));
                        }
                        this.j0.p0(j, false);
                        db7Var2.e0 = j;
                        db7Var2.i0 = (int) (j / 1000);
                        if (!this.H1) {
                            gp.x(j);
                        }
                    } else {
                        xpc xpcVar2 = this.F0;
                        if (xpcVar2 != null) {
                            j2 = xpcVar2.U();
                            this.F0.o0(j);
                            if (!this.H1) {
                                gp.x(j);
                            }
                        } else {
                            j2 = 1;
                        }
                    }
                    if (j2 != 0) {
                        uv7.f(i).k(uv7.k2, Integer.valueOf(db7Var2.f1()), Float.valueOf(Utilities.l(((float) j) / ((float) j2))));
                        if (this.h0) {
                            uv7.f(i).k(uv7.g2, Integer.valueOf(db7Var2.f1()), Float.valueOf(db7Var2.b0));
                        }
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
        }
    }

    public final void h() {
        int i;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - M1) >= 5000) {
                AudioManager audioManager = (AudioManager) a.b.getSystemService("audio");
                if (this.M) {
                    i = 0;
                } else {
                    i = 3;
                }
                int streamVolume = audioManager.getStreamVolume(i);
                if (streamVolume == 0) {
                    audioManager.adjustStreamVolume(i, streamVolume, 1);
                    M1 = currentTimeMillis;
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
            jx9 jx9Var = this.I0;
            if (z) {
                if (jx9Var != null) {
                    bitmap = jx9Var.a.d();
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
                        this.M0.addView(this.J0, l3f.c(-1.0f, -1));
                    }
                    n();
                    return;
                }
                return;
            }
            if (jx9Var == null) {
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
            lt3 q = lt3.q(i);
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
        this.J1 = null;
        this.f0 = null;
        this.g0 = null;
        m();
    }

    public final void j0(int i) {
        boolean z = joa.J0;
        if (i == 2) {
            joa.J0 = true;
            joa.K0 = false;
        } else if (i == 1) {
            joa.K0 = true;
            joa.J0 = false;
        } else {
            joa.K0 = false;
            joa.J0 = false;
        }
        MediaController y = y();
        db7 db7Var = y.v0;
        if (db7Var != null && db7Var.K3()) {
            y.f(y.v0.K1);
        }
        SharedPreferences.Editor edit = oj7.e1().edit();
        edit.putBoolean("shuffleMusic", joa.J0);
        edit.putBoolean("playOrderReversed", joa.K0);
        edit.apply();
        boolean z2 = joa.J0;
        if (z != z2) {
            if (z2) {
                a();
                return;
            }
            db7 db7Var2 = this.v0;
            if (db7Var2 != null) {
                int indexOf = this.S0.indexOf(db7Var2);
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
                db7 db7Var = this.v0;
                bm.g3(new cu(this, db7Var, db7Var.b0, (byte) 1), 50L);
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
        xpc xpcVar = this.j0;
        if (xpcVar != null) {
            xpcVar.u0(Math.round(f * 10.0f) / 10.0f);
        } else {
            xpc xpcVar2 = this.F0;
            if (xpcVar2 != null) {
                xpcVar2.u0(Math.round(f * 10.0f) / 10.0f);
            }
        }
        SharedPreferences.Editor edit = oj7.e1().edit();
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
        uv7.e().k(uv7.O4, new Object[0]);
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
            xpc xpcVar = this.j0;
            float f2 = 0.0f;
            if (xpcVar != null) {
                if (!gp.w()) {
                    f2 = f * this.D1;
                }
                xpcVar.A0(f2);
                return;
            }
            xpc xpcVar2 = this.F0;
            if (xpcVar2 != null) {
                if (gp.w()) {
                    f = 0.0f;
                }
                xpcVar2.A0(f);
            }
        } catch (Exception e) {
            cg4.g(e, true);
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
        this.J1 = null;
    }

    public final boolean m0(ArrayList arrayList, db7 db7Var, long j, boolean z, xu6 xu6Var, long j2) {
        HashMap hashMap;
        db7 db7Var2 = this.v0;
        ArrayList arrayList2 = this.S0;
        if (db7Var2 == db7Var) {
            int indexOf = arrayList2.indexOf(db7Var);
            if (indexOf >= 0) {
                this.V0 = indexOf;
            }
            return Q(db7Var);
        }
        this.W0 = !z;
        this.Z0 = j;
        this.C0 = !arrayList2.isEmpty();
        m();
        this.D0 = xu6Var;
        this.b1 = j2;
        boolean z2 = false;
        if (!arrayList.isEmpty() && si3.B(db7.B0(((db7) arrayList.get(0)).k))) {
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
            db7 db7Var3 = (db7) arrayList.get(size);
            if (db7Var3.K3()) {
                int f1 = db7Var3.f1();
                if (f1 > 0 || z2) {
                    i = Math.min(i, f1);
                    i2 = Math.max(i2, f1);
                }
                arrayList2.add(db7Var3);
                hashMap.put(Integer.valueOf(f1), db7Var3);
            }
            size--;
        }
        s0();
        int indexOf2 = arrayList2.indexOf(db7Var);
        this.V0 = indexOf2;
        if (indexOf2 == -1) {
            m();
            this.V0 = arrayList2.size();
            arrayList2.add(db7Var);
            hashMap.put(Integer.valueOf(db7Var.f1()), db7Var);
        }
        if (db7Var.K3() && !db7Var.r1) {
            if (joa.J0) {
                a();
            }
            if (z) {
                if (this.D0 == null) {
                    final sy6 d0 = sy6.d0(db7Var.K1);
                    final long B0 = db7.B0(db7Var.k);
                    final long j3 = this.b1;
                    final long j4 = i;
                    final long j5 = i2;
                    d0.getMessagesStorage().a.b(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.yx6.run():void");
                        }
                    });
                } else {
                    this.a1 = ConnectionsManager.generateClassGuid();
                }
            }
        }
        return Q(db7Var);
    }

    public final void n() {
        jx9 jx9Var = this.I0;
        if (jx9Var != null) {
            this.I0 = null;
            jx9Var.a();
        }
    }

    public final void n0(boolean z) {
        up4 up4Var;
        float f;
        float f2;
        jx9 jx9Var = this.I0;
        if (jx9Var != null && (up4Var = jx9Var.a.e) != null && up4Var.P != z && up4Var.j != null) {
            up4Var.P = z;
            if (z) {
                up4Var.d();
            }
            AnimatorSet animatorSet = up4Var.Q;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            up4Var.Q = animatorSet2;
            animatorSet2.setDuration(150L);
            up4Var.Q.setInterpolator(f73.f);
            AnimatorSet animatorSet3 = up4Var.Q;
            tp4 tp4Var = up4Var.j;
            Property property = View.ALPHA;
            float f3 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(tp4Var, property, f);
            tp4 tp4Var2 = up4Var.j;
            Property property2 = View.SCALE_X;
            if (z) {
                f2 = 0.8f;
            } else {
                f2 = 1.0f;
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(tp4Var2, property2, f2);
            tp4 tp4Var3 = up4Var.j;
            Property property3 = View.SCALE_Y;
            if (z) {
                f3 = 0.8f;
            }
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(tp4Var3, property3, f3));
            up4Var.Q.start();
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
        sy6.d0(this.g1).E1(this.j1, this.k1, null);
        if (this.s1 == 1) {
            TLRPC.TL_document tL_document2 = this.e1;
            String absolutePath = file.getAbsolutePath();
            long j2 = this.j1;
            db7 db7Var = this.n1;
            db7 db7Var2 = this.o1;
            boolean z = this.t1;
            int i2 = this.u1;
            if (this.v1) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            rga f = rga.f(tL_document2, null, absolutePath, j2, db7Var, db7Var2, null, null, null, null, z, i2, 0, i, null, null, false);
            f.T = this.l1;
            f.V = this.m1;
            f.H = this.p1;
            f.K = this.q1;
            f.S = 0L;
            uu6 uu6Var = this.I1;
            this.I1 = null;
            int i3 = this.g1;
            if (uu6Var == null) {
                tga.B(i3).q0(f);
            } else {
                yc5 yc5Var = new yc5(uu6Var, f, i3, (byte) 6);
                if (uu6Var.a) {
                    yc5Var.run();
                } else {
                    uu6Var.d = yc5Var;
                    bm.g3(new g76(uu6Var, (byte) 22), 3000L);
                }
            }
        } else {
            this.I1 = null;
        }
        uv7 f2 = uv7.f(this.g1);
        int i4 = uv7.t2;
        Integer valueOf = Integer.valueOf(this.f1);
        if (this.s1 == 2) {
            TLRPC.TL_document tL_document3 = this.e1;
            str = file.getAbsolutePath();
            tL_document = tL_document3;
        } else {
            tL_document = null;
        }
        f2.k(i4, valueOf, tL_document, str);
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
        AudioManager audioManager = sx7.p0;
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
                db7 db7Var = (db7) this.f0.get(i);
                this.g0.put(db7Var.f1(), db7Var);
            }
        }
    }

    public final void r0(Bitmap bitmap) {
        if (this.F0 != null) {
            jx9 jx9Var = this.I0;
            if (jx9Var == null) {
                if (this.K0 == null) {
                    return;
                }
                jx9 jx9Var2 = new jx9();
                this.I0 = jx9Var2;
                try {
                    jx9Var2.b = jx9Var2.a.i(this.K0, bitmap, true);
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                if (jx9Var2.b == null) {
                    this.I0 = null;
                    jx9Var2.a();
                    return;
                }
            } else {
                jx9Var.a.e();
            }
            E();
            this.F0.z0(this.I0.b);
        }
    }

    public final void s0() {
        Collections.sort(this.S0, new wf6((byte) 4));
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
        db7 db7Var = this.v0;
        if (db7Var != null) {
            int i = 0;
            uv7.f(db7Var.K1).k(uv7.v2, Boolean.valueOf(this.M));
            xpc xpcVar = this.F0;
            if (xpcVar != null) {
                if (!this.M) {
                    i = 3;
                }
                xpcVar.w0(i);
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
            xpc xpcVar2 = this.j0;
            if (xpcVar2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            db7 db7Var2 = this.v0;
            float f = db7Var2.b0;
            int i2 = db7Var2.j0;
            if (!z && xpcVar2 != null && xpcVar2.c0() && i2 * f <= 1.0f) {
                db7Var2.b0 = 0.0f;
            } else {
                db7Var2.b0 = f;
            }
            l(false, true, false, false);
            Q(db7Var2);
            if (z) {
                if (z2) {
                    bm.g3(new qo6(this, db7Var2, (byte) 6), 100L);
                } else {
                    P(db7Var2, true);
                }
            }
        }
    }

    public final void u0(db7 db7Var) {
        synchronized (this.A0) {
            Timer timer = this.z0;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.z0 = null;
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
            db7Var.T0();
            Timer timer2 = new Timer();
            this.z0 = timer2;
            timer2.schedule(new z03(this, db7Var, (byte) 2), 0L, 17L);
        }
    }

    public final Bitmap v() {
        gy gyVar;
        if (this.H0 != null && (gyVar = this.M0) != null && gyVar.getParent() != null && this.H0.isAvailable()) {
            try {
                return this.H0.getBitmap();
            } catch (Throwable th) {
                cg4.g(th, true);
            }
        }
        return null;
    }

    public final void v0(gw1 gw1Var) {
        if (gw1Var != null) {
            if ((this.f != null || this.n != null) && this.e != null) {
                if (!joa.k(false)) {
                    db7 db7Var = this.v0;
                    if (db7Var != null) {
                        if (!db7.T4(db7Var.k) && !this.v0.i4()) {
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
                    Utilities.e.b(new xt6(this, (byte) 3));
                    this.Q = true;
                }
            }
        }
    }

    public final defpackage.ak2 w() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.MediaController.w():ak2");
    }

    public final void w0(int i, long j, db7 db7Var, db7 db7Var2, TL_stories.StoryItem storyItem, int i2, boolean z, dea deaVar, long j2, sd7 sd7Var) {
        boolean z2;
        long c2;
        long j3;
        db7 db7Var3 = this.v0;
        if (db7Var3 != null && H(db7Var3) && !G()) {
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
        this.I1 = null;
        this.y1 = true;
        this.z1 = false;
        this.A1 = false;
        this.g1 = i;
        this.f1 = i2;
        this.j1 = j;
        this.l1 = j2;
        this.m1 = sd7Var;
        if (db7Var2 == null) {
            c2 = 0;
        } else {
            c2 = db7.c2(i, db7Var2.k, false, false);
        }
        this.k1 = c2;
        this.n1 = db7Var;
        this.o1 = db7Var2;
        this.p1 = storyItem;
        this.q1 = deaVar;
        this.h1 = null;
        this.i1 = 0L;
        this.s1 = (byte) 0;
        this.x1 = new yt6(this, i, j, i2, (byte) 0);
        yt6 yt6Var = this.x1;
        if (z2) {
            j3 = 500;
        } else {
            j3 = 50;
        }
        bm.g3(yt6Var, j3);
    }

    public final void x0() {
        if (!this.c0.isEmpty()) {
            bv6 bv6Var = (bv6) this.c0.get(0);
            bpc bpcVar = bv6Var.b;
            synchronized (this.b) {
                if (bpcVar != null) {
                    bpcVar.V = false;
                }
            }
            new Thread(new g76(bv6Var, (byte) 23)).start();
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
                    cg4.g(e, true);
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
