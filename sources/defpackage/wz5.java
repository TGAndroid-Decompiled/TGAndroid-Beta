package defpackage;

import android.app.ActivityManager;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.net.InetAddress;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.zip.GZIPInputStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wz5 {
    public static Bitmap M;
    public final ConcurrentHashMap A;
    public final LinkedList B;
    public final HashMap C;
    public final HashMap D;
    public int E;
    public String F;
    public int G;
    public File H;
    public final cz5 b;
    public final cz5 c;
    public final dz5 d;
    public final cz5 e;
    public final q13 p;
    public final pv3 q;
    public final pv3 r;
    public final pv3 s;
    public final HashMap t;
    public final ConcurrentHashMap u;
    public final HashMap v;
    public final HashMap w;
    public int x;
    public int y;
    public final boolean z;
    public static final ThreadLocal I = new ThreadLocal();
    public static final ThreadLocal J = new ThreadLocal();
    public static final byte[] K = new byte[12];
    public static final byte[] L = new byte[12];
    public static volatile wz5 N = null;
    public final HashMap a = new HashMap();
    public final ArrayList f = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashMap h = new HashMap();
    public final ConcurrentHashMap i = new ConcurrentHashMap();
    public final HashSet j = new HashSet();
    public final SparseArray k = new SparseArray();
    public final HashMap l = new HashMap();
    public final SparseArray m = new SparseArray();
    public final LinkedList n = new LinkedList();
    public final LinkedList o = new LinkedList();

    public wz5() {
        boolean z;
        int i;
        q13 q13Var = new q13((byte) 1);
        q13Var.b = new sv3(q13Var, new PriorityBlockingQueue(10, new y77((byte) 6)));
        this.p = q13Var;
        this.q = new pv3("cacheThumbOutQueue");
        pv3 pv3Var = new pv3("thumbGeneratingQueue");
        this.r = pv3Var;
        this.s = new pv3("imageLoadQueue");
        this.t = new HashMap();
        this.u = new ConcurrentHashMap();
        this.v = new HashMap();
        this.w = new HashMap();
        this.x = 0;
        this.y = 0;
        this.A = new ConcurrentHashMap();
        this.B = new LinkedList();
        this.C = new HashMap();
        this.D = new HashMap();
        this.E = 0;
        this.F = null;
        this.G = 0;
        this.H = null;
        pv3Var.setPriority(1);
        int memoryClass = ((ActivityManager) a.b.getSystemService("activity")).getMemoryClass();
        if (memoryClass >= 192) {
            z = true;
        } else {
            z = false;
        }
        this.z = z;
        if (z) {
            i = 30;
        } else {
            i = 15;
        }
        int min = Math.min(i, memoryClass / 7) << 20;
        float f = min;
        this.c = new cz5(this, (int) (0.8f * f), (byte) 0);
        this.b = new cz5(this, (int) (f * 0.2f), (byte) 1);
        this.d = new js(min / 4);
        this.e = new cz5(this);
        SparseArray sparseArray = new SparseArray();
        File F0 = cn.F0();
        if (!F0.isDirectory()) {
            try {
                F0.mkdirs();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        cn.H(new File(F0, ".nomedia"));
        sparseArray.put(4, F0);
        for (int i2 = 0; i2 < 4; i2++) {
            ok4.I(i2).I = new gz5(this, i2);
        }
        ok4.O = sparseArray;
        vl vlVar = new vl(this, (byte) 5);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
        intentFilter.addAction("android.intent.action.MEDIA_CHECKING");
        intentFilter.addAction("android.intent.action.MEDIA_EJECT");
        intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_NOFS");
        intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
        intentFilter.addAction("android.intent.action.MEDIA_SHARED");
        intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTABLE");
        intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
        intentFilter.addDataScheme("file");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                a.b.registerReceiver(vlVar, intentFilter, 4);
            } else {
                a.b.registerReceiver(vlVar, intentFilter);
            }
        } catch (Throwable unused) {
        }
        e(null);
    }

    public static File A() {
        File file = a.b.getExternalMediaDirs()[0];
        if (!TextUtils.isEmpty(yxa.c0)) {
            for (int i = 0; i < a.b.getExternalMediaDirs().length; i++) {
                File file2 = a.b.getExternalMediaDirs()[i];
                if (file2 != null && file2.getPath().startsWith(yxa.c0)) {
                    file = a.b.getExternalMediaDirs()[i];
                }
            }
        }
        return file;
    }

    public static Bitmap B(String str, byte[] bArr) {
        boolean z;
        Bitmap.Config config;
        if (bArr != null && bArr.length >= 3) {
            try {
                int length = bArr.length;
                byte[] bArr2 = qf1.a;
                byte[] bArr3 = qf1.b;
                int i = length + 622;
                ThreadLocal threadLocal = I;
                byte[] bArr4 = (byte[]) threadLocal.get();
                if (bArr4 == null || bArr4.length < i) {
                    bArr4 = null;
                }
                if (bArr4 == null) {
                    bArr4 = new byte[i];
                    threadLocal.set(bArr4);
                }
                System.arraycopy(bArr2, 0, bArr4, 0, 623);
                System.arraycopy(bArr, 3, bArr4, 623, bArr.length - 3);
                System.arraycopy(bArr3, 0, bArr4, bArr.length + 620, 2);
                bArr4[164] = bArr[1];
                bArr4[166] = bArr[2];
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (!TextUtils.isEmpty(str) && str.contains("r")) {
                    z = true;
                } else {
                    z = false;
                }
                if (!yxa.j() && !z) {
                    config = Bitmap.Config.RGB_565;
                } else {
                    config = Bitmap.Config.ARGB_8888;
                }
                options.inPreferredConfig = config;
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr4, 0, i, options);
                if (decodeByteArray == null) {
                    return C();
                }
                if (z) {
                    Bitmap createBitmap = Bitmap.createBitmap(decodeByteArray.getWidth(), decodeByteArray.getHeight(), decodeByteArray.getConfig());
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.save();
                    canvas.scale(1.2f, 1.2f, decodeByteArray.getWidth() / 2.0f, decodeByteArray.getHeight() / 2.0f);
                    canvas.drawBitmap(decodeByteArray, 0.0f, 0.0f, (Paint) null);
                    canvas.restore();
                    Path path = new Path();
                    path.addCircle(decodeByteArray.getWidth() / 2.0f, decodeByteArray.getHeight() / 2.0f, Math.min(decodeByteArray.getWidth(), decodeByteArray.getHeight()) / 2.0f, Path.Direction.CW);
                    canvas.clipPath(path);
                    canvas.drawBitmap(decodeByteArray, 0.0f, 0.0f, (Paint) null);
                    decodeByteArray.recycle();
                    decodeByteArray = createBitmap;
                }
                if (!TextUtils.isEmpty(str) && str.contains("b")) {
                    Utilities.blurBitmap(decodeByteArray, 3);
                }
                return decodeByteArray;
            } catch (Exception e) {
                tk4.g(e, true);
                return C();
            }
        }
        return C();
    }

    public static synchronized Bitmap C() {
        Bitmap bitmap;
        synchronized (wz5.class) {
            Bitmap bitmap2 = M;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
                M = createBitmap;
                createBitmap.eraseColor(-16777216);
            }
            bitmap = M;
        }
        return bitmap;
    }

    public static boolean E(String str) {
        if (str != null && str.endsWith("avatar")) {
            return true;
        }
        return false;
    }

    public static boolean G(URL url) {
        InetAddress[] allByName;
        byte[] address;
        int i;
        String protocol = url.getProtocol();
        if ("http".equalsIgnoreCase(protocol) || "https".equalsIgnoreCase(protocol)) {
            String host = url.getHost();
            if (!TextUtils.isEmpty(host) && (allByName = InetAddress.getAllByName(host)) != null && allByName.length != 0) {
                for (InetAddress inetAddress : allByName) {
                    if (!inetAddress.isAnyLocalAddress() && !inetAddress.isLoopbackAddress() && !inetAddress.isLinkLocalAddress() && !inetAddress.isSiteLocalAddress() && !inetAddress.isMulticastAddress() && ((address = inetAddress.getAddress()) == null || ((address.length != 4 || ((i = address[0] & 255) != 0 && (i != 100 || (address[1] & 192) != 64))) && (address.length != 16 || (address[0] & 254) != 252)))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static android.graphics.Bitmap H(java.lang.String r18, android.net.Uri r19, float r20, float r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz5.H(java.lang.String, android.net.Uri, float, float, boolean):android.graphics.Bitmap");
    }

    public static void S(org.telegram.tgnet.TLRPC.Message r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz5.S(org.telegram.tgnet.TLRPC$Message):void");
    }

    public static void T(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                S((TLRPC.Message) arrayList.get(i));
            }
        }
    }

    public static TLRPC.PhotoSize U(Bitmap bitmap, float f, float f2, int i, int i2, int i3) {
        return X(null, bitmap, Bitmap.CompressFormat.JPEG, f, f2, i, false, i2, i3, false);
    }

    public static TLRPC.PhotoSize V(Bitmap bitmap, float f, float f2, int i, boolean z) {
        return X(null, bitmap, Bitmap.CompressFormat.JPEG, f, f2, i, z, 0, 0, false);
    }

    public static TLRPC.PhotoSize W(Bitmap bitmap, Bitmap.CompressFormat compressFormat, float f, float f2, int i) {
        return X(null, bitmap, compressFormat, f, f2, i, false, 101, 101, false);
    }

    public static org.telegram.tgnet.TLRPC.PhotoSize X(org.telegram.tgnet.TLRPC.PhotoSize r17, android.graphics.Bitmap r18, android.graphics.Bitmap.CompressFormat r19, float r20, float r21, int r22, boolean r23, int r24, int r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz5.X(org.telegram.tgnet.TLRPC$PhotoSize, android.graphics.Bitmap, android.graphics.Bitmap$CompressFormat, float, float, int, boolean, int, int, boolean):org.telegram.tgnet.TLRPC$PhotoSize");
    }

    public static org.telegram.tgnet.TLRPC.PhotoSize Y(org.telegram.tgnet.TLRPC.PhotoSize r5, android.graphics.Bitmap r6, android.graphics.Bitmap.CompressFormat r7, int r8, int r9, float r10, int r11, boolean r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz5.Y(org.telegram.tgnet.TLRPC$PhotoSize, android.graphics.Bitmap, android.graphics.Bitmap$CompressFormat, int, int, float, int, boolean, boolean, boolean):org.telegram.tgnet.TLRPC$PhotoSize");
    }

    public static boolean Z(Uri uri, String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        if (str == null && uri != null && uri.getScheme() != null) {
            if (uri.getScheme().contains("file")) {
                str = uri.getPath();
            } else {
                try {
                    str = cn.V0(uri);
                } catch (Throwable th) {
                    tk4.g(th, true);
                }
            }
        }
        if (str != null) {
            BitmapFactory.decodeFile(str, options);
        } else if (uri != null) {
            try {
                InputStream openInputStream = a.b.getContentResolver().openInputStream(uri);
                BitmapFactory.decodeStream(openInputStream, null, options);
                openInputStream.close();
            } catch (Throwable th2) {
                tk4.g(th2, true);
                return false;
            }
        }
        float f = options.outWidth;
        float f2 = options.outHeight;
        if (f / f2 > 10.0f || f2 / f > 10.0f) {
            return true;
        }
        return false;
    }

    public static int a0(BitmapDrawable bitmapDrawable) {
        if (bitmapDrawable instanceof ho) {
            ho hoVar = (ho) bitmapDrawable;
            return (Math.max(hoVar.getIntrinsicHeight() * hoVar.getIntrinsicWidth(), hoVar.n0 * hoVar.m0) << 2) * 3;
        } else if (bitmapDrawable instanceof vj9) {
            vj9 vj9Var = (vj9) bitmapDrawable;
            int i = vj9Var.b * vj9Var.c;
            if (vj9Var.K) {
                return i << 1;
            }
            return i << 3;
        } else {
            return bitmapDrawable.getBitmap().getByteCount();
        }
    }

    public static boolean b(File file, File file2, int i) {
        File file3;
        File file4;
        byte[] bArr;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                if (i == 0) {
                    file3 = new File(file, "000000000_999999_temp.f");
                    file4 = new File(file2, "000000000_999999.f");
                } else if (i != 3 && i != 5 && i != 6) {
                    if (i == 1) {
                        file3 = new File(file, "000000000_999999_temp.f");
                        file4 = new File(file2, "000000000_999999.f");
                    } else if (i == 2) {
                        file3 = new File(file, "000000000_999999_temp.f");
                        file4 = new File(file2, "000000000_999999.f");
                    } else {
                        file4 = null;
                        file3 = null;
                    }
                } else {
                    file3 = new File(file, "000000000_999999_temp.f");
                    file4 = new File(file2, "000000000_999999.f");
                }
                bArr = new byte[1024];
                file3.createNewFile();
                randomAccessFile = new RandomAccessFile(file3, "rws");
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            randomAccessFile.write(bArr);
            randomAccessFile.close();
            boolean renameTo = file3.renameTo(file4);
            file3.delete();
            file4.delete();
            if (renameTo) {
                return true;
            }
            return false;
        } catch (Exception e2) {
            e = e2;
            randomAccessFile2 = randomAccessFile;
            tk4.g(e, true);
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                    return false;
                } catch (Exception e3) {
                    tk4.g(e3, true);
                    return false;
                }
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (Exception e4) {
                    tk4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static boolean b0(xz5 xz5Var, String str) {
        if (!str.endsWith("_firstframe") && !str.endsWith("_lastframe")) {
            if ((xz5Var != null && (fi7.U2(xz5Var.i, true) || xz5Var.p == 1 || fi7.Z4(xz5Var.i))) || E(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static BitmapDrawable i(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) instanceof TLRPC.TL_photoStrippedSize) {
                return new BitmapDrawable(a.b.getResources(), B("b", ((TLRPC.TL_photoStrippedSize) arrayList.get(i)).bytes));
            }
        }
        return null;
    }

    public static String j(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(64);
        if (indexOf >= 0) {
            return str.substring(0, indexOf);
        }
        return str;
    }

    public static String k(File file) {
        StringBuilder sb = new StringBuilder();
        if (file == null) {
            return "";
        }
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file));
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(gZIPInputStream, "UTF-8"));
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        sb.append(readLine);
                    } else {
                        String sb2 = sb.toString();
                        bufferedReader.close();
                        gZIPInputStream.close();
                        return sb2;
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (Exception unused) {
            return "";
        }
    }

    public static TLRPC.TL_photoSize_layer127 m(String str) {
        File B;
        if (str == null) {
            return null;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
            tL_fileLocationToBeDeprecated.volume_id = -2147483648L;
            tL_fileLocationToBeDeprecated.dc_id = Integer.MIN_VALUE;
            tL_fileLocationToBeDeprecated.local_id = yxa.p();
            tL_fileLocationToBeDeprecated.file_reference = new byte[0];
            TLRPC.TL_photoSize_layer127 tL_photoSize_layer127 = new TLRPC.TL_photoSize_layer127();
            tL_photoSize_layer127.location = tL_fileLocationToBeDeprecated;
            tL_photoSize_layer127.w = i;
            tL_photoSize_layer127.h = i2;
            if (i <= 100 && i2 <= 100) {
                tL_photoSize_layer127.type = "s";
            } else if (i <= 320 && i2 <= 320) {
                tL_photoSize_layer127.type = "m";
            } else if (i <= 800 && i2 <= 800) {
                tL_photoSize_layer127.type = "x";
            } else if (i <= 1280 && i2 <= 1280) {
                tL_photoSize_layer127.type = "y";
            } else {
                tL_photoSize_layer127.type = "w";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(tL_fileLocationToBeDeprecated.volume_id);
            sb.append("_");
            String i3 = xyb.i(sb, tL_fileLocationToBeDeprecated.local_id, ".jpg");
            if (tL_fileLocationToBeDeprecated.volume_id != -2147483648L) {
                B = ok4.B(0);
            } else {
                B = ok4.B(4);
            }
            File file = new File(B, i3);
            new File(str).renameTo(file);
            tL_photoSize_layer127.size = (int) file.length();
            return tL_photoSize_layer127;
        } catch (Exception e) {
            tk4.g(e, true);
            return null;
        }
    }

    public static void n(TLRPC.PhotoSize photoSize) {
        if (photoSize != null) {
            byte[] bArr = photoSize.bytes;
            if (bArr == null || bArr.length == 0) {
                ok4.I(hwc.w0);
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(ok4.M(photoSize, null, true, true), "r");
                    if (((int) randomAccessFile.length()) < 20000) {
                        int length = (int) randomAccessFile.length();
                        byte[] bArr2 = new byte[length];
                        photoSize.bytes = bArr2;
                        randomAccessFile.readFully(bArr2, 0, length);
                    }
                } catch (Throwable th) {
                    tk4.g(th, true);
                }
            }
        }
    }

    public static Drawable o(String str, List list) {
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                ImageReceiver imageReceiver = (ImageReceiver) list.get(i);
                if (str.equals(imageReceiver.U)) {
                    return imageReceiver.W;
                }
                if (str.equals(imageReceiver.l0)) {
                    return imageReceiver.n0;
                }
            }
            return null;
        }
        return null;
    }

    public static TLRPC.PhotoSize p(TLRPC.Message message) {
        TLRPC.MessageMedia messageMedia = message.media;
        int i = 0;
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            int size = messageMedia.photo.sizes.size();
            while (i < size) {
                TLRPC.PhotoSize photoSize = message.media.photo.sizes.get(i);
                if (photoSize instanceof TLRPC.TL_photoCachedSize) {
                    return photoSize;
                }
                i++;
            }
            return null;
        } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                int size2 = document.thumbs.size();
                while (i < size2) {
                    TLRPC.PhotoSize photoSize2 = message.media.document.thumbs.get(i);
                    if (photoSize2 instanceof TLRPC.TL_photoCachedSize) {
                        return photoSize2;
                    }
                    i++;
                }
                return null;
            }
            return null;
        } else if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
            TLRPC.Photo photo = messageMedia.webpage.photo;
            if (photo != null) {
                int size3 = photo.sizes.size();
                while (i < size3) {
                    TLRPC.PhotoSize photoSize3 = message.media.webpage.photo.sizes.get(i);
                    if (photoSize3 instanceof TLRPC.TL_photoCachedSize) {
                        return photoSize3;
                    }
                    i++;
                }
                return null;
            }
            return null;
        } else if ((messageMedia instanceof TLRPC.TL_messageMediaInvoice) && !messageMedia.extended_media.isEmpty() && (message.media.extended_media.get(0) instanceof TLRPC.TL_messageExtendedMediaPreview)) {
            return ((TLRPC.TL_messageExtendedMediaPreview) message.media.extended_media.get(0)).thumb;
        } else {
            return null;
        }
    }

    public static sz5 q(TLRPC.Message message) {
        int i;
        int i2;
        float f;
        Bitmap B;
        byte[] bArr;
        float f2;
        TLRPC.PhotoSize p = p(message);
        if (p != null && (bArr = p.bytes) != null && bArr.length != 0) {
            ok4.I(hwc.w0);
            File M2 = ok4.M(p, null, true, true);
            TLRPC.TL_photoSize_layer127 tL_photoSize_layer127 = new TLRPC.TL_photoSize_layer127();
            tL_photoSize_layer127.w = p.w;
            tL_photoSize_layer127.h = p.h;
            tL_photoSize_layer127.location = p.location;
            tL_photoSize_layer127.size = p.size;
            tL_photoSize_layer127.type = p.type;
            if (M2.exists() && message.grouped_id == 0) {
                PointF V1 = eg2.V1(p.w, p.h, 0, 0);
                Locale locale = Locale.US;
                TLRPC.FileLocation fileLocation = p.location;
                long j = fileLocation.volume_id;
                int i3 = fileLocation.local_id;
                float f3 = V1.x;
                String str = j + "_" + i3 + "@" + ((int) (f3 / f2)) + "_" + ((int) (V1.y / cn.p)) + "_b";
                if (!z().F(str, false)) {
                    String path = M2.getPath();
                    float f4 = V1.x;
                    float f5 = cn.p;
                    Bitmap H = H(path, null, (int) (f4 / f5), (int) (V1.y / f5), false);
                    if (H != null) {
                        Utilities.blurBitmap(H, 3);
                        float f6 = V1.x;
                        float f7 = cn.p;
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(H, (int) (f6 / f7), (int) (V1.y / f7), true);
                        if (createScaledBitmap != H) {
                            H.recycle();
                            H = createScaledBitmap;
                        }
                        return new sz5(str, new BitmapDrawable(H));
                    }
                }
            }
        } else {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                int size = messageMedia.document.thumbs.size();
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.PhotoSize photoSize = message.media.document.thumbs.get(i4);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        TLRPC.PhotoSize y = ok4.y(message.media.document.thumbs, 320, false, null, false);
                        if (y != null) {
                            i2 = y.h;
                            i = y.w;
                        } else {
                            int i5 = 0;
                            while (true) {
                                if (i5 < message.media.document.attributes.size()) {
                                    if (message.media.document.attributes.get(i5) instanceof TLRPC.TL_documentAttributeVideo) {
                                        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) message.media.document.attributes.get(i5);
                                        i2 = tL_documentAttributeVideo.h;
                                        i = tL_documentAttributeVideo.w;
                                        break;
                                    }
                                    i5++;
                                } else {
                                    i = 0;
                                    i2 = 0;
                                    break;
                                }
                            }
                        }
                        PointF V12 = eg2.V1(i, i2, 0, 0);
                        Locale locale2 = Locale.US;
                        String s = xz5.s(message, message, photoSize);
                        float f8 = V12.x;
                        String str2 = s + "_false@" + ((int) (f8 / f)) + "_" + ((int) (V12.y / cn.p)) + "_b";
                        if (!z().F(str2, false) && (B = B(null, photoSize.bytes)) != null) {
                            Utilities.blurBitmap(B, 3);
                            float f9 = V12.x;
                            float f10 = cn.p;
                            Bitmap createScaledBitmap2 = Bitmap.createScaledBitmap(B, (int) (f9 / f10), (int) (V12.y / f10), true);
                            if (createScaledBitmap2 != B) {
                                B.recycle();
                                B = createScaledBitmap2;
                            }
                            return new sz5(str2, new BitmapDrawable(B));
                        }
                    }
                }
            }
        }
        return null;
    }

    public static File w(String str) {
        String x = x(str, "jpg");
        File B = ok4.B(4);
        return new File(B, Utilities.a(str) + "." + x);
    }

    public static java.lang.String x(java.lang.String r6, java.lang.String r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz5.x(java.lang.String, java.lang.String):java.lang.String");
    }

    public static wz5 z() {
        wz5 wz5Var;
        wz5 wz5Var2 = N;
        if (wz5Var2 == null) {
            synchronized (wz5.class) {
                wz5Var = N;
                if (wz5Var == null) {
                    wz5Var = new wz5();
                    N = wz5Var;
                }
            }
            return wz5Var;
        }
        return wz5Var2;
    }

    public final void D(String str) {
        HashMap hashMap = this.a;
        Integer num = (Integer) hashMap.get(str);
        if (num == null) {
            hashMap.put(str, 1);
        } else {
            hashMap.put(str, Integer.valueOf(num.intValue() + 1));
        }
    }

    public final boolean F(String str, boolean z) {
        if (z) {
            if (u(str) != null) {
                return true;
            }
            return false;
        } else if (v(str) != null) {
            return true;
        } else {
            return false;
        }
    }

    public final void I(int i, String str, String str2) {
        if (str != null && str.length() != 0) {
            HashMap hashMap = this.C;
            if (!hashMap.containsKey(str)) {
                String x = x(str, str2);
                File B = ok4.B(4);
                File file = new File(B, Utilities.a(str) + "_temp." + x);
                file.delete();
                nz5 nz5Var = new nz5(this, str, file, x, i);
                this.B.add(nz5Var);
                hashMap.put(str, nz5Var);
                cn.g3(new jk4(this, (Object) null, 0, (byte) 4));
            }
        }
    }

    public final void J(org.telegram.messenger.ImageReceiver r38, java.util.List r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz5.J(org.telegram.messenger.ImageReceiver, java.util.List):void");
    }

    public final void K(String str, String str2) {
        cz5 cz5Var = this.c;
        BitmapDrawable bitmapDrawable = (BitmapDrawable) cz5Var.j(str);
        if (bitmapDrawable == null) {
            cz5Var = this.b;
            bitmapDrawable = (BitmapDrawable) cz5Var.j(str);
        }
        this.t.put(str, str2);
        if (bitmapDrawable != null) {
            BitmapDrawable bitmapDrawable2 = (BitmapDrawable) cz5Var.j(str2);
            if (bitmapDrawable2 != null && bitmapDrawable2.getBitmap() != null && bitmapDrawable.getBitmap() != null) {
                Bitmap bitmap = bitmapDrawable2.getBitmap();
                Bitmap bitmap2 = bitmapDrawable.getBitmap();
                if (bitmap.getWidth() > bitmap2.getWidth() || bitmap.getHeight() > bitmap2.getHeight()) {
                    cz5Var.r(str);
                }
            }
            this.F = str;
            cz5Var.r(str);
            cz5Var.p(str2, bitmapDrawable);
            this.F = null;
        }
        HashMap hashMap = this.a;
        Integer num = (Integer) hashMap.get(str);
        if (num != null) {
            hashMap.put(str2, num);
            hashMap.remove(str);
        }
    }

    public final void L(BitmapDrawable bitmapDrawable, String str, boolean z) {
        if (str.endsWith("_nocache")) {
            return;
        }
        if (z) {
            this.b.p(str, bitmapDrawable);
        } else {
            this.c.p(str, bitmapDrawable);
        }
    }

    public final void M(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            L(((sz5) arrayList.get(i)).a, ((sz5) arrayList.get(i)).b, true);
        }
    }

    public final void N(String str) {
        this.a.remove(str);
        this.c.r(str);
        this.b.r(str);
    }

    public final void O(String str, String str2, xz5 xz5Var, boolean z) {
        if (z) {
            cn.g3(new xi5((Object) this, str, (Serializable) str2, (Object) xz5Var, (byte) 6));
        } else {
            P(str, str2, xz5Var);
        }
    }

    public final void P(String str, String str2, xz5 xz5Var) {
        for (int i = 0; i < 2; i++) {
            ArrayList arrayList = null;
            if (i == 0) {
                ArrayList arrayList2 = (ArrayList) ((LinkedHashMap) this.c.d).get(str);
                if (arrayList2 != null) {
                    arrayList = new ArrayList(arrayList2);
                }
            } else {
                ArrayList arrayList3 = (ArrayList) ((LinkedHashMap) this.b.d).get(str);
                if (arrayList3 != null) {
                    arrayList = new ArrayList(arrayList3);
                }
            }
            int i2 = j38.v4;
            if (arrayList != null) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String str3 = (String) arrayList.get(i3);
                    String m = yz6.m(str, "@", str3);
                    String str4 = str2 + "@" + str3;
                    K(m, str4);
                    j38.e().k(i2, m, str4, xz5Var);
                }
            } else {
                K(str, str2);
                j38.e().k(i2, str, str2, xz5Var);
            }
        }
    }

    public final void Q(boolean z) {
        if (z) {
            this.y--;
        }
        while (this.y < 4) {
            LinkedList linkedList = this.o;
            if (!linkedList.isEmpty()) {
                try {
                    ((jz5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    this.y++;
                } catch (Throwable unused) {
                    Q(false);
                }
            } else {
                return;
            }
        }
    }

    public final void R(boolean z) {
        if (z) {
            this.x--;
        }
        while (this.x < 4) {
            LinkedList linkedList = this.n;
            if (!linkedList.isEmpty()) {
                rz5 rz5Var = (rz5) linkedList.poll();
                if (rz5Var != null) {
                    rz5Var.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    this.x++;
                }
            } else {
                return;
            }
        }
    }

    public final void a(String str, kld kldVar) {
        if (str != null && kldVar != null) {
            this.A.put(str, kldVar);
        }
    }

    public final void c(String str) {
        HashMap hashMap = this.C;
        nz5 nz5Var = (nz5) hashMap.get(str);
        if (nz5Var != null) {
            nz5Var.cancel(true);
            hashMap.remove(str);
            this.B.remove(nz5Var);
        }
        Runnable runnable = (Runnable) this.D.get(str);
        if (runnable != null) {
            cn.r(runnable);
        }
        cn.g3(new jk4(this, (Object) null, 0, (byte) 4));
    }

    public final void d(ImageReceiver imageReceiver, boolean z) {
        ArrayList arrayList = imageReceiver.z1;
        HashMap hashMap = sld.f;
        if (hashMap != null) {
            Iterator it = hashMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                ArrayList arrayList2 = (ArrayList) entry.getValue();
                int i = 0;
                while (true) {
                    if (i >= arrayList2.size()) {
                        break;
                    } else if (((Pair) arrayList2.get(i)).first == imageReceiver) {
                        arrayList2.remove(i);
                        break;
                    } else {
                        i++;
                    }
                }
                if (arrayList2.isEmpty()) {
                    sld.f.remove(str);
                    break;
                }
            }
        }
        boolean isEmpty = arrayList.isEmpty();
        pv3 pv3Var = this.s;
        if (!isEmpty) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                pv3Var.a((Runnable) arrayList.get(i2));
            }
            arrayList.clear();
        }
        arrayList.add(null);
        pv3Var.b(new xn7(this, z, imageReceiver, (byte) 25));
    }

    public final void e(Runnable runnable) {
        ((sv3) this.p.b).execute(new ef5(this, runnable, (byte) 16));
    }

    public final void f() {
        this.b.w(-1, null);
        this.c.w(-1, null);
        this.e.w(-1, null);
    }

    public final void g(final ImageReceiver imageReceiver, final String str, final String str2, final String str3, final xz5 xz5Var, final String str4, final long j, final int i, final int i2, final int i3, final int i4) {
        final boolean z;
        long j2;
        if (str2 != null && str != null && xz5Var != null) {
            int z2 = imageReceiver.z(i2);
            if (z2 == 0) {
                z2 = this.G;
                if (i2 == 1) {
                    imageReceiver.d0 = z2;
                } else if (i2 == 3) {
                    imageReceiver.m0 = z2;
                } else {
                    imageReceiver.V = z2;
                }
                int i5 = z2 + 1;
                this.G = i5;
                if (i5 == Integer.MAX_VALUE) {
                    this.G = 0;
                }
            }
            final int i6 = z2;
            final boolean z3 = imageReceiver.J0;
            final Object obj = imageReceiver.h;
            final TLRPC.Document document = imageReceiver.L0;
            final boolean z4 = imageReceiver.K0;
            final int i7 = imageReceiver.d;
            if (i2 == 0 && imageReceiver.M0) {
                z = true;
            } else {
                z = false;
            }
            Runnable runnable = new Runnable() {
                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.bz5.run():void");
                }
            };
            if (imageReceiver.w == 0) {
                j2 = 0;
            } else {
                j2 = 1;
            }
            this.s.c(runnable, j2);
            imageReceiver.z1.add(runnable);
        }
    }

    public final android.util.SparseArray h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz5.h():android.util.SparseArray");
    }

    public final boolean l(String str) {
        HashMap hashMap = this.a;
        Integer num = (Integer) hashMap.get(str);
        if (num == null) {
            return true;
        }
        if (num.intValue() == 1) {
            hashMap.remove(str);
            return true;
        }
        hashMap.put(str, Integer.valueOf(num.intValue() - 1));
        return false;
    }

    public final void r(int i, File file, uz5 uz5Var) {
        if ((i == 0 || i == 2 || i == 3) && file != null) {
            if (((vz5) this.v.get(ok4.t(null, uz5Var.a))) == null) {
                this.r.b(new vz5(this, i, file, uz5Var));
            }
        }
    }

    public final Float s(String str) {
        long[] jArr;
        if (str == null || (jArr = (long[]) this.u.get(str)) == null) {
            return null;
        }
        long j = jArr[1];
        if (j == 0) {
            return Float.valueOf(0.0f);
        }
        return Float.valueOf(Math.min(1.0f, ((float) jArr[0]) / ((float) j)));
    }

    public final long[] t(String str) {
        if (str == null) {
            return null;
        }
        return (long[]) this.u.get(str);
    }

    public final BitmapDrawable u(String str) {
        BitmapDrawable bitmapDrawable = (BitmapDrawable) this.e.j(str);
        if (bitmapDrawable instanceof ho) {
            ho hoVar = (ho) bitmapDrawable;
            if (!hoVar.g0 && hoVar.I0 < 15) {
                return bitmapDrawable;
            }
            this.e.r(str);
            return null;
        }
        return bitmapDrawable;
    }

    public final BitmapDrawable v(String str) {
        BitmapDrawable bitmapDrawable = (BitmapDrawable) this.c.j(str);
        if (bitmapDrawable == null) {
            bitmapDrawable = (BitmapDrawable) this.b.j(str);
        }
        if (bitmapDrawable == null) {
            bitmapDrawable = (BitmapDrawable) this.d.j(str);
        }
        if (bitmapDrawable == null) {
            return u(str);
        }
        return bitmapDrawable;
    }

    public final BitmapDrawable y(TLObject tLObject) {
        String str = null;
        if (tLObject == null) {
            return null;
        }
        if (tLObject instanceof TLRPC.FileLocation) {
            TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) tLObject;
            str = fileLocation.volume_id + "_" + fileLocation.local_id;
        } else if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            str = document.dc_id + "_" + document.id;
        } else if (tLObject instanceof tga) {
            TLRPC.TL_secureFile tL_secureFile = ((tga) tLObject).b;
            str = tL_secureFile.dc_id + "_" + tL_secureFile.id;
        } else if (tLObject instanceof kld) {
            str = Utilities.a(((kld) tLObject).a);
        }
        return v(str + "@50_50");
    }
}
