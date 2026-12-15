package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class xf4 extends zg0 {
    public static Pattern J;
    public static volatile tr3 K = new tr3("fileUploadQueue");
    public static SparseArray L = null;
    public static final xf4[] M = new xf4[4];
    public static final pf4 N = new Object();
    public final HashMap E;
    public et5 F;
    public int G;
    public final ConcurrentHashMap H;
    public final qf4 I;
    public int a;
    public final zf4[] b;
    public final zf4[] c;
    public final jg4 d;
    public final LinkedList e;
    public final LinkedList f;
    public final ConcurrentHashMap h;
    public final ConcurrentHashMap n;
    public int r;
    public int s;
    public final ConcurrentHashMap w;
    public final ConcurrentHashMap x;
    public final HashMap y;

    public xf4(int i) {
        super(i);
        this.b = new zf4[5];
        this.c = new zf4[5];
        this.e = new LinkedList();
        this.f = new LinkedList();
        this.h = new ConcurrentHashMap();
        this.n = new ConcurrentHashMap();
        this.r = 0;
        this.s = 0;
        this.w = new ConcurrentHashMap();
        this.x = new ConcurrentHashMap(10, 1.0f, 2);
        this.y = new HashMap();
        this.E = new HashMap();
        this.F = null;
        this.H = new ConcurrentHashMap();
        this.I = new qf4(this, (byte) 0);
        this.d = new jg4(i);
        int i2 = 0;
        while (true) {
            zf4[] zf4VarArr = this.b;
            if (i2 >= zf4VarArr.length) {
                break;
            }
            zf4VarArr[i2] = new zf4(i, 0, K);
            this.c[i2] = new zf4(i, 1, K);
            i2++;
        }
        if (!o21.a) {
            return;
        }
        K.a(this.I);
        K.c(this.I, 10000L);
    }

    public static File A(int i) {
        File file = (File) L.get(i);
        if (file == null && i != 4) {
            file = (File) L.get(4);
        }
        if (o21.b && file != null) {
            try {
                if (!file.isDirectory()) {
                    file.mkdirs();
                }
            } catch (Exception unused) {
            }
        }
        return file;
    }

    public static String B(TLRPC.Document document) {
        String str;
        String C = C(document);
        int lastIndexOf = C.lastIndexOf(46);
        if (lastIndexOf != -1) {
            str = C.substring(lastIndexOf + 1);
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            str = document.mime_type;
        }
        if (str == null) {
            str = "";
        }
        return str.toUpperCase();
    }

    public static String C(TLRPC.Document document) {
        String str = null;
        if (document == null) {
            return null;
        }
        String str2 = document.file_name_fixed;
        if (str2 != null) {
            return str2;
        }
        String str3 = document.file_name;
        if (str3 == null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeFilename) {
                    str = documentAttribute.file_name;
                }
            }
            str3 = str;
        }
        String r = r(str3);
        if (r != null) {
            return r;
        }
        return "";
    }

    public static String D(String str) {
        if (str != null) {
            char c = 65535;
            switch (str.hashCode()) {
                case 187091926:
                    if (str.equals("audio/ogg")) {
                        c = 0;
                        break;
                    }
                    break;
                case 1331848029:
                    if (str.equals("video/mp4")) {
                        c = 1;
                        break;
                    }
                    break;
                case 2039520277:
                    if (str.equals("video/x-matroska")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    return ".ogg";
                case 1:
                    return ".mp4";
                case 2:
                    return ".mkv";
                default:
                    return "";
            }
        }
        return "";
    }

    public static String E(File file) {
        String name = file.getName();
        try {
            return name.substring(name.lastIndexOf(46) + 1);
        } catch (Exception unused) {
            return "";
        }
    }

    public static ig4 F(Object obj) {
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.startsWith("sent_")) {
                Pattern pattern = J;
                if (pattern == null) {
                    pattern = Pattern.compile("sent_.*_([0-9]+)_([0-9]+)_([0-9]+)_([0-9]+)");
                    J = pattern;
                }
                try {
                    Matcher matcher = pattern.matcher(str);
                    if (matcher.matches()) {
                        ?? obj2 = new Object();
                        obj2.b = Integer.parseInt(matcher.group(1));
                        obj2.a = Long.parseLong(matcher.group(2));
                        obj2.c = Integer.parseInt(matcher.group(3));
                        obj2.d = Long.parseLong(matcher.group(4));
                        return obj2;
                    }
                    return null;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return null;
                }
            }
            return null;
        } else if (obj instanceof db7) {
            db7 db7Var = (db7) obj;
            ?? obj3 = new Object();
            obj3.b = db7Var.f1();
            obj3.a = db7.B0(db7Var.k);
            obj3.c = db7Var.D;
            obj3.d = db7Var.T1();
            return obj3;
        } else if (obj instanceof TL_stories.StoryItem) {
            ?? obj4 = new Object();
            obj4.a = ((TL_stories.StoryItem) obj).dialogId;
            obj4.c = 23;
            return obj4;
        } else {
            return null;
        }
    }

    public static xf4 H(int i) {
        xf4 xf4Var;
        xf4[] xf4VarArr = M;
        xf4 xf4Var2 = xf4VarArr[i];
        if (xf4Var2 == null) {
            synchronized (xf4.class) {
                xf4Var = xf4VarArr[i];
                if (xf4Var == null) {
                    xf4Var = new xf4(i);
                    xf4VarArr[i] = xf4Var;
                }
            }
            return xf4Var;
        }
        return xf4Var2;
    }

    public static String I(String str) {
        int lastIndexOf = str.lastIndexOf(47);
        if (lastIndexOf != -1) {
            return str.substring(lastIndexOf + 1);
        }
        return "";
    }

    public static File J(String str, TLObject tLObject, boolean z) {
        return L(tLObject, str, false, z);
    }

    public static File K(TLObject tLObject) {
        return L(tLObject, null, false, true);
    }

    public static java.io.File L(org.telegram.tgnet.TLObject r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf4.L(org.telegram.tgnet.TLObject, java.lang.String, boolean, boolean):java.io.File");
    }

    public static File M(TLObject tLObject, boolean z) {
        return L(tLObject, null, z, true);
    }

    public static File N(TLRPC.Message message) {
        return O(message, false, true);
    }

    public static File O(TLRPC.Message message, boolean z, boolean z2) {
        TLRPC.PhotoSize x;
        TLRPC.PhotoSize x2;
        TLRPC.PhotoSize x3;
        if (message == null) {
            return new File("");
        }
        boolean z3 = false;
        if (message instanceof TLRPC.TL_messageService) {
            TLRPC.Photo photo = message.action.photo;
            if (photo != null) {
                ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
                if (arrayList.size() > 0 && (x3 = x(arrayList, bm.a1(false), false, null, false)) != null) {
                    return L(x3, null, z, z2);
                }
            }
        } else if (db7.o1(message) instanceof TLRPC.TL_messageMediaDocument) {
            TLRPC.Document document = db7.o1(message).document;
            if (z || db7.o1(message).ttl_seconds != 0) {
                z3 = true;
            }
            return L(document, null, z3, z2);
        } else if (db7.o1(message) instanceof TLRPC.TL_messageMediaPhoto) {
            ArrayList<TLRPC.PhotoSize> arrayList2 = db7.o1(message).photo.sizes;
            if (arrayList2.size() > 0 && (x2 = x(arrayList2, bm.a1(true), false, null, true)) != null) {
                if (z || db7.o1(message).ttl_seconds != 0) {
                    z3 = true;
                }
                return L(x2, null, z3, z2);
            }
        } else if (db7.o1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            if (db7.o1(message).webpage.document != null) {
                return L(db7.o1(message).webpage.document, null, z, z2);
            }
            if (db7.o1(message).webpage.photo != null) {
                ArrayList<TLRPC.PhotoSize> arrayList3 = db7.o1(message).webpage.photo.sizes;
                if (arrayList3.size() > 0 && (x = x(arrayList3, bm.a1(false), false, null, false)) != null) {
                    return L(x, null, z, z2);
                }
            }
        } else if (db7.o1(message) instanceof TLRPC.TL_messageMediaInvoice) {
            return L(((TLRPC.TL_messageMediaInvoice) db7.o1(message)).photo, null, true, z2);
        }
        return new File("");
    }

    public static File P(TLRPC.Message message) {
        return O(message, false, true);
    }

    public static TLRPC.TL_photoStrippedSize S(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) arrayList.get(i);
            if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                return (TLRPC.TL_photoStrippedSize) photoSize;
            }
        }
        return null;
    }

    public static TLRPC.VideoSize T(TLRPC.Photo photo) {
        if (photo != null && photo.video_sizes != null) {
            for (int i = 0; i < photo.video_sizes.size(); i++) {
                TLRPC.VideoSize videoSize = photo.video_sizes.get(i);
                if ((videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) || (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                    return videoSize;
                }
            }
        }
        return null;
    }

    public static boolean W(TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, TLRPC.Photo photo) {
        if (tL_fileLocationToBeDeprecated != null && (photo instanceof TLRPC.TL_photo)) {
            int size = photo.sizes.size();
            for (int i = 0; i < size; i++) {
                TLRPC.FileLocation fileLocation = photo.sizes.get(i).location;
                if (fileLocation != null && fileLocation.local_id == tL_fileLocationToBeDeprecated.local_id && fileLocation.volume_id == tL_fileLocationToBeDeprecated.volume_id) {
                    return true;
                }
            }
            if ((-tL_fileLocationToBeDeprecated.volume_id) == photo.id) {
                return true;
            }
        }
        return false;
    }

    public static void a(CountDownLatch countDownLatch, boolean z) {
        try {
            countDownLatch.await();
        } catch (Exception e) {
            cg4.g(e, false);
            if (z) {
                a(countDownLatch, false);
            }
        }
    }

    public static File k(int i) {
        return (File) L.get(i);
    }

    public static boolean n(int i, long j) {
        boolean p = ilc.h(k5.a(i).a).p();
        if (j >= 2097152000) {
            if (j >= 4194304000L || !p) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void p(GZIPInputStream gZIPInputStream, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        byte[] bArr = new byte[4096];
        int i = 0;
        do {
            int read = gZIPInputStream.read(bArr);
            if (read <= 0) {
                break;
            }
            Thread.yield();
            fileOutputStream.write(bArr, 0, read);
            i += read;
        } while (i < 2097152);
        fileOutputStream.getFD().sync();
        fileOutputStream.close();
    }

    public static void q(int i, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        K.b(new mf4(arrayList, i));
    }

    public static String r(String str) {
        if (str != null) {
            return str.replaceAll("[\u0001-\u001f<>\u202e:\"/\\\\|?*\u007f]+", "").trim();
        }
        return str;
    }

    public static String s(String str, TLObject tLObject) {
        String str2 = "";
        if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            String C = C(document);
            int lastIndexOf = C.lastIndexOf(46);
            if (lastIndexOf != -1) {
                str2 = C.substring(lastIndexOf);
            }
            if (str2.length() <= 1) {
                str2 = D(document.mime_type);
            }
            int length = str2.length();
            int i = document.dc_id;
            if (length > 1) {
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                sb.append("_");
                return g37.p(sb, document.id, str2);
            }
            return i + "_" + document.id;
        } else if (tLObject instanceof n7a) {
            TLRPC.TL_secureFile tL_secureFile = ((n7a) tLObject).b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tL_secureFile.dc_id);
            sb2.append("_");
            return g37.p(sb2, tL_secureFile.id, ".jpg");
        } else if (tLObject instanceof TLRPC.TL_secureFile) {
            TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) tLObject;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(tL_secureFile2.dc_id);
            sb3.append("_");
            return g37.p(sb3, tL_secureFile2.id, ".jpg");
        } else if (tLObject instanceof p8d) {
            p8d p8dVar = (p8d) tLObject;
            return Utilities.a(p8dVar.a) + "." + ut5.x(p8dVar.a, I(p8dVar.e));
        } else {
            if (tLObject instanceof TLRPC.PhotoSize) {
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tLObject;
                TLRPC.FileLocation fileLocation = photoSize.location;
                if (fileLocation != null && !(fileLocation instanceof TLRPC.TL_fileLocationUnavailable)) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(photoSize.location.volume_id);
                    sb4.append("_");
                    sb4.append(photoSize.location.local_id);
                    sb4.append(".");
                    if (str == null) {
                        str = "jpg";
                    }
                    sb4.append(str);
                    return sb4.toString();
                }
            } else if (tLObject instanceof TLRPC.TL_videoSize) {
                TLRPC.TL_videoSize tL_videoSize = (TLRPC.TL_videoSize) tLObject;
                TLRPC.FileLocation fileLocation2 = tL_videoSize.location;
                if (fileLocation2 != null && !(fileLocation2 instanceof TLRPC.TL_fileLocationUnavailable)) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(tL_videoSize.location.volume_id);
                    sb5.append("_");
                    sb5.append(tL_videoSize.location.local_id);
                    sb5.append(".");
                    if (str == null) {
                        str = "mp4";
                    }
                    sb5.append(str);
                    return sb5.toString();
                }
            } else if (tLObject instanceof TLRPC.FileLocation) {
                if (!(tLObject instanceof TLRPC.TL_fileLocationUnavailable)) {
                    TLRPC.FileLocation fileLocation3 = (TLRPC.FileLocation) tLObject;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(fileLocation3.volume_id);
                    sb6.append("_");
                    sb6.append(fileLocation3.local_id);
                    sb6.append(".");
                    if (str == null) {
                        str = "jpg";
                    }
                    sb6.append(str);
                    return sb6.toString();
                }
            } else if (tLObject instanceof TLRPC.UserProfilePhoto) {
                TLRPC.UserProfilePhoto userProfilePhoto = (TLRPC.UserProfilePhoto) tLObject;
                if (userProfilePhoto.photo_small != null) {
                    if ("s".equals("s")) {
                        return s(str, userProfilePhoto.photo_small);
                    }
                    return s(str, userProfilePhoto.photo_big);
                }
                StringBuilder sb7 = new StringBuilder();
                sb7.append(userProfilePhoto.photo_id);
                sb7.append("_s.");
                if (str == null) {
                    str = "jpg";
                }
                sb7.append(str);
                return sb7.toString();
            } else if (tLObject instanceof TLRPC.ChatPhoto) {
                TLRPC.ChatPhoto chatPhoto = (TLRPC.ChatPhoto) tLObject;
                if (chatPhoto.photo_small != null) {
                    if ("s".equals(null)) {
                        return s(str, chatPhoto.photo_small);
                    }
                    return s(str, chatPhoto.photo_big);
                }
                StringBuilder sb8 = new StringBuilder();
                sb8.append(chatPhoto.photo_id);
                sb8.append("_null.");
                if (str == null) {
                    str = "jpg";
                }
                sb8.append(str);
                return sb8.toString();
            }
            return "";
        }
    }

    public static String t(TLObject tLObject) {
        return s(null, tLObject);
    }

    public static TLRPC.PhotoSize v(int i, ArrayList arrayList) {
        return x(arrayList, i, false, null, false);
    }

    public static TLRPC.PhotoSize w(int i, ArrayList arrayList, boolean z) {
        return x(arrayList, i, z, null, false);
    }

    public static org.telegram.tgnet.TLRPC.PhotoSize x(java.util.ArrayList r8, int r9, boolean r10, org.telegram.tgnet.TLRPC.PhotoSize r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf4.x(java.util.ArrayList, int, boolean, org.telegram.tgnet.TLRPC$PhotoSize, boolean):org.telegram.tgnet.TLRPC$PhotoSize");
    }

    public static TLRPC.VideoSize y(int i, ArrayList arrayList) {
        TLRPC.FileLocation fileLocation;
        TLRPC.VideoSize videoSize = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.VideoSize videoSize2 = (TLRPC.VideoSize) arrayList.get(i3);
                if (videoSize2 != null && !(videoSize2 instanceof TLRPC.TL_videoSizeEmojiMarkup) && !(videoSize2 instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                    int max = Math.max(videoSize2.w, videoSize2.h);
                    if (videoSize == null || ((i > 100 && (fileLocation = videoSize.location) != null && fileLocation.dc_id == Integer.MIN_VALUE) || (max <= i && i2 < max))) {
                        videoSize = videoSize2;
                        i2 = max;
                    }
                }
            }
        }
        return videoSize;
    }

    public final int G(Object obj) {
        int i = this.G;
        this.G = i + 1;
        this.H.put(Integer.valueOf(i), obj);
        return i;
    }

    public final int Q(int i) {
        int i2;
        int i3;
        if (i == 4) {
            return Integer.MAX_VALUE;
        }
        if (i == 3) {
            i2 = this.a;
            this.a = i2 + 1;
            i3 = 1048577;
        } else if (i == 2) {
            i2 = this.a;
            this.a = i2 + 1;
            i3 = 65537;
        } else if (i == 1) {
            return 65536;
        } else {
            return 0;
        }
        return i2 + i3;
    }

    public final void R(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().I);
        for (int i = 0; i < arrayList.size(); i++) {
            ((db7) arrayList.get(i)).Q = true;
        }
    }

    public final boolean U(String str) {
        if (str != null && this.x.containsKey(str)) {
            return true;
        }
        return false;
    }

    public final boolean V(TLRPC.Document document, boolean z) {
        String str;
        if (document != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(s(null, document));
            if (z) {
                str = "p";
            } else {
                str = "";
            }
            sb.append(str);
            if (this.E.containsKey(sb.toString())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X(vt5 vt5Var, Object obj, String str, int i, int i2) {
        int i3;
        if (vt5Var == null) {
            return;
        }
        if (i2 == 0 && (vt5Var.c != null || (vt5Var.k != null && vt5Var.r() == 0))) {
            i3 = 1;
        } else {
            i3 = i2;
        }
        Y(vt5Var.i, vt5Var.h, vt5Var.v, vt5Var.f, vt5Var, obj, str, vt5Var.r(), i, i3);
    }

    public final void Y(final TLRPC.Document document, final n7a n7aVar, final p8d p8dVar, final TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, final vt5 vt5Var, final Object obj, final String str, final long j, final int i, final int i2) {
        String str2;
        if (tL_fileLocationToBeDeprecated != null) {
            str2 = s(str, tL_fileLocationToBeDeprecated);
        } else {
            str2 = null;
            if (document != null) {
                str2 = s(null, document);
            } else if (p8dVar != null) {
                str2 = s(null, p8dVar);
            }
        }
        String str3 = str2;
        ?? r0 = new Runnable() {
            @Override
            public final void run() {
                xf4.this.a0(document, n7aVar, p8dVar, tL_fileLocationToBeDeprecated, vt5Var, obj, str, j, i, null, 0L, false, i2);
            }
        };
        if (i2 != 10 && !TextUtils.isEmpty(str3) && !str3.contains("-2147483648")) {
            ?? obj2 = new Object();
            obj2.a = r0;
            this.x.put(str3, obj2);
        }
        K.b(r0);
    }

    public final void Z(TLRPC.Document document, Object obj, int i, int i2) {
        int i3;
        if (document == null) {
            return;
        }
        if (i2 == 0 && document.key != null) {
            i3 = 1;
        } else {
            i3 = i2;
        }
        Y(document, null, null, null, null, obj, null, 0L, i, i3);
    }

    public final defpackage.hf4 a0(org.telegram.tgnet.TLRPC.Document r33, defpackage.n7a r34, defpackage.p8d r35, org.telegram.tgnet.TLRPC.TL_fileLocationToBeDeprecated r36, defpackage.vt5 r37, java.lang.Object r38, java.lang.String r39, long r40, int r42, defpackage.if4 r43, long r44, boolean r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf4.a0(org.telegram.tgnet.TLRPC$Document, n7a, p8d, org.telegram.tgnet.TLRPC$TL_fileLocationToBeDeprecated, vt5, java.lang.Object, java.lang.String, long, int, if4, long, boolean, int):hf4");
    }

    public final void b(String str, boolean z) {
        if (str == null) {
            return;
        }
        K.b(new sg7(this, z, str, (byte) 18));
    }

    public final void b0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            bm.f3(new rf4(this, document, z, (byte) 1));
        } else {
            c0(document, z);
        }
    }

    public final void c() {
        of4 of4Var;
        for (String str : this.x.keySet()) {
            wf4 wf4Var = (wf4) this.x.get(str);
            if (wf4Var != null) {
                of4Var = wf4Var.a;
            } else {
                of4Var = null;
            }
            if (of4Var != null) {
                K.a(of4Var);
            }
            K.b(new nf4(this, str, (byte) 0));
        }
    }

    public final void c0(TLRPC.Document document, boolean z) {
        String str;
        String s = s(null, document);
        StringBuilder r = jo4.r(s);
        if (z) {
            str = "p";
        } else {
            str = "";
        }
        r.append(str);
        if (this.E.remove(r.toString()) != null) {
            getNotificationCenter().k(uv7.j1, s);
        }
    }

    public final void d(TLRPC.Document document) {
        g(document);
    }

    public final void d0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            bm.f3(new rf4(this, document, z, (byte) 0));
        } else {
            f0(document, z);
        }
    }

    public final void e(TLRPC.Document document, n7a n7aVar, p8d p8dVar, TLRPC.FileLocation fileLocation, String str, String str2) {
        boolean z;
        if (fileLocation != null || document != null || p8dVar != null || n7aVar != null || !TextUtils.isEmpty(str2)) {
            of4 of4Var = null;
            if (fileLocation != null) {
                str2 = s(str, fileLocation);
            } else if (document != null) {
                str2 = s(null, document);
            } else if (n7aVar != null) {
                str2 = s(null, n7aVar);
            } else if (p8dVar != null) {
                str2 = s(null, p8dVar);
            }
            wf4 wf4Var = (wf4) this.x.remove(str2);
            if (wf4Var != null) {
                of4Var = wf4Var.a;
                z = true;
            } else {
                z = false;
            }
            if (of4Var != null) {
                K.a(of4Var);
            }
            K.b(new nf4(this, str2, (byte) 1));
            if (z && document != null) {
                bm.f3(new qf4(this, (byte) 1));
            }
        }
    }

    public final void e0(TLRPC.Document document, boolean z) {
        String str;
        if (document != null) {
            String s = s(null, document);
            StringBuilder r = jo4.r(s);
            String str2 = "p";
            if (!z) {
                str = "p";
            } else {
                str = "";
            }
            r.append(str);
            String sb = r.toString();
            HashMap hashMap = this.E;
            if (hashMap.containsKey(sb)) {
                StringBuilder r2 = jo4.r(s);
                if (!z) {
                    str2 = "";
                }
                r2.append(str2);
                hashMap.put(r2.toString(), Boolean.TRUE);
                getNotificationCenter().k(uv7.j1, s);
            }
        }
    }

    public final void f(TLRPC.PhotoSize photoSize) {
        e(null, null, null, photoSize.location, null, null);
    }

    public final void f0(TLRPC.Document document, boolean z) {
        String str;
        String s = s(null, document);
        StringBuilder r = jo4.r(s);
        if (z) {
            str = "p";
        } else {
            str = "";
        }
        r.append(str);
        this.E.put(r.toString(), Boolean.TRUE);
        getNotificationCenter().k(uv7.j1, s);
    }

    public final void g(TLRPC.Document document) {
        e(document, null, null, null, null, null);
    }

    public final void g0(String str, TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.Document;
        jg4 jg4Var = this.d;
        int i = 4;
        if (z) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            if (document.key == null) {
                if (db7.S4(document)) {
                    i = 1;
                } else if (db7.M4(document)) {
                    i = 2;
                } else {
                    i = 3;
                }
            }
            int i2 = i;
            long j = document.id;
            int i3 = document.dc_id;
            jg4Var.getClass();
            jg4Var.i(new gg4(jg4Var, j, i3, i2, str, 1));
        } else if (tLObject instanceof TLRPC.PhotoSize) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tLObject;
            if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
                TLRPC.FileLocation fileLocation = photoSize.location;
                if (fileLocation != null && fileLocation.key == null && ((fileLocation.volume_id != -2147483648L || fileLocation.local_id >= 0) && photoSize.size >= 0)) {
                    i = 0;
                }
                jg4Var.getClass();
                jg4Var.i(new gg4(jg4Var, fileLocation.volume_id, fileLocation.dc_id + (fileLocation.local_id << 16), i, str, 1));
            }
        }
    }

    public final void h(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e(null, null, null, null, null, (String) arrayList.get(i));
        }
    }

    public final void h0(final cnc cncVar, final String str) {
        final a34 a34Var = new a34(this, r0, (byte) 17);
        qv7[] qv7VarArr = {new qv7() {
            @Override
            public final void didReceivedNotification(int i, int i2, Object[] objArr) {
                int i3 = uv7.W1;
                String str2 = str;
                cnc cncVar2 = cncVar;
                a34 a34Var2 = a34Var;
                if (i == i3) {
                    if (objArr[0] == str2) {
                        cncVar2.a((TLRPC.InputFile) objArr[1]);
                        a34Var2.run();
                    }
                } else if (i == uv7.X1 && objArr[0] == str2) {
                    cncVar2.a(null);
                    a34Var2.run();
                }
            }
        }};
        getNotificationCenter().a(qv7VarArr[0], uv7.W1);
        getNotificationCenter().a(qv7VarArr[0], uv7.X1);
        j0(false, 67108864, str, false);
    }

    public final void i(int i, TLRPC.Document document, n7a n7aVar, p8d p8dVar, TLRPC.FileLocation fileLocation, String str) {
        String str2;
        if (fileLocation == null && document == null && p8dVar == null && n7aVar == null) {
            return;
        }
        if (fileLocation != null) {
            str2 = s(str, fileLocation);
        } else if (document != null) {
            str2 = s(null, document);
        } else if (n7aVar != null) {
            str2 = s(null, n7aVar);
        } else if (p8dVar != null) {
            str2 = s(null, p8dVar);
        } else {
            str2 = null;
        }
        K.b(new sf4(this, str2, i, (byte) 0));
    }

    public final void i0(final String str, final boolean z, final boolean z2, final long j, final int i, final boolean z3) {
        if (str == null) {
            return;
        }
        K.b(new Runnable() {
            @Override
            public final void run() {
                long j2;
                xf4 xf4Var = xf4.this;
                HashMap hashMap = xf4Var.y;
                ConcurrentHashMap concurrentHashMap = xf4Var.h;
                ConcurrentHashMap concurrentHashMap2 = xf4Var.n;
                boolean z4 = z;
                String str2 = str;
                if (z4) {
                    if (concurrentHashMap2.containsKey(str2)) {
                        return;
                    }
                } else if (concurrentHashMap.containsKey(str2)) {
                    return;
                }
                long j3 = j;
                int i2 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i2 != 0 && ((Long) hashMap.get(str2)) != null) {
                    hashMap.remove(str2);
                    j2 = 0;
                } else {
                    j2 = j3;
                }
                String str3 = str2;
                oh4 oh4Var = new oh4(xf4Var.currentAccount, i, j2, str3, z4);
                et5 et5Var = xf4Var.F;
                if (et5Var != null && i2 != 0) {
                    et5Var.a(oh4Var, str3, 0L, j3, z4);
                    oh4Var = oh4Var;
                    str3 = str3;
                    z4 = z4;
                }
                if (z4) {
                    concurrentHashMap2.put(str3, oh4Var);
                } else {
                    concurrentHashMap.put(str3, oh4Var);
                }
                if (z3) {
                    oh4Var.E = true;
                }
                boolean z5 = z2;
                oh4Var.o = new uf4(xf4Var, z4, str3, z5);
                if (z5) {
                    int i3 = xf4Var.s;
                    if (i3 < 1) {
                        xf4Var.s = i3 + 1;
                        oh4Var.c();
                        return;
                    }
                    xf4Var.f.add(oh4Var);
                    return;
                }
                int i4 = xf4Var.r;
                if (i4 < 1) {
                    xf4Var.r = i4 + 1;
                    oh4Var.c();
                    return;
                }
                xf4Var.e.add(oh4Var);
            }
        });
    }

    public final void j() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(getDownloadController().I);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((db7) arrayList2.get(i)).K(true);
            if (((db7) arrayList2.get(i)).z0) {
                arrayList.add((db7) arrayList2.get(i));
            }
        }
        if (!arrayList.isEmpty()) {
            bm.f3(new a34(this, arrayList, (byte) 19));
        }
    }

    public final void j0(boolean z, int i, String str, boolean z2) {
        i0(str, z, z2, 0L, i, false);
    }

    public final boolean l(String str) {
        hf4 hf4Var;
        if (str == null || (hf4Var = (hf4) this.w.get(str)) == null || !hf4Var.l) {
            return false;
        }
        hf4Var.l = false;
        return true;
    }

    public final void m(ArrayList arrayList) {
        jg4 jg4Var = this.d;
        jg4Var.getClass();
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            long currentTimeMillis = System.currentTimeMillis();
            long[] jArr = new long[1];
            kp1 kp1Var = new kp1(jg4Var, arrayList2, jArr, countDownLatch, (byte) 17);
            jg4Var.d();
            tr3 tr3Var = jg4Var.a;
            Handler handler = tr3Var.a;
            if (handler != null) {
                handler.postAtFrontOfQueue(kp1Var);
            } else {
                synchronized (tr3Var.b) {
                    ArrayList arrayList3 = tr3Var.c;
                    if (arrayList3 != null) {
                        arrayList3.add(new sr3(1, 0L, kp1Var));
                    } else {
                        tr3Var.a.postAtFrontOfQueue(kp1Var);
                    }
                }
            }
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                cg4.g(e, true);
            }
            StringBuilder sb = new StringBuilder("checkMediaExistance size=");
            sb.append(arrayList.size());
            sb.append(" time=");
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            sb.append(" thread_time=");
            ft8.r(jArr[0], sb);
            boolean z = o21.a;
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                cg4.g(new Exception("warning, not allowed in main thread"), true);
            }
        }
    }

    public final void o(String str, boolean z, long j, long j2, Float f) {
        K.b(new kf4(this, z, str, j, j2, f));
    }

    public final float u(String str, float f) {
        hf4 hf4Var;
        if (!TextUtils.isEmpty(str) && (hf4Var = (hf4) this.w.get(str)) != null) {
            ArrayList arrayList = hf4Var.N;
            long j = hf4Var.b0;
            if (j != 0 && arrayList != null) {
                return (((float) hf4Var.f((int) (((float) j) * f), j, arrayList)) / ((float) hf4Var.b0)) + f;
            }
        }
        return 0.0f;
    }

    public final void z(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().H);
        for (int i = 0; i < arrayList.size(); i++) {
            ((db7) arrayList.get(i)).Q = true;
        }
    }
}
