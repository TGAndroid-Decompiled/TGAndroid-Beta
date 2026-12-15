package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.provider.MediaStore;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.RLottieNative;
public final class whb {
    public String A;
    public int A0;
    public String B;
    public int B0;
    public long C;
    public CharSequence C0;
    public long D;
    public float E;
    public pjb E0;
    public long H;
    public boolean H0;
    public long I;
    public long J;
    public long J0;
    public boolean K;
    public File L;
    public TLRPC.InputMedia L0;
    public boolean M;
    public Bitmap M0;
    public String N;
    public File N0;
    public Bitmap O;
    public File O0;
    public File P0;
    public int Q;
    public File Q0;
    public int R;
    public File R0;
    public mn2 S;
    public ArrayList T;
    public ArrayList T0;
    public ArrayList U0;
    public ArrayList V0;
    public File W0;
    public long X;
    public File X0;
    public boolean Y;
    public File Y0;
    public float Z;
    public File Z0;
    public su6 a1;
    public long b;
    public boolean b0;
    public Bitmap b1;
    public boolean c;
    public TLRPC.Document c0;
    public boolean c1;
    public long d;
    public ut7 d0;
    public vhb d1;
    public long e;
    public int f;
    public boolean f0;
    public boolean g;
    public Bitmap g0;
    public boolean h;
    public long h0;
    public boolean j;
    public boolean k;
    public int k0;
    public boolean l;
    public int l0;
    public ArrayList m;
    public iu6 m0;
    public boolean n;
    public boolean o;
    public File o0;
    public SpannableStringBuilder p;
    public String p0;
    public TLRPC.Peer q;
    public long q0;
    public int r;
    public long r0;
    public String s;
    public float s0;
    public TLRPC.MessageMedia t;
    public boolean u;
    public ArrayList v;
    public TLRPC.InputPeer v0;
    public boolean w;
    public HashSet w0;
    public TLRPC.TL_error x;
    public Drawable x0;
    public String y;
    public TLRPC.InputDocument z;
    public final int a = wkc.t0;
    public double i = -1.0d;
    public float F = 1.0f;
    public float G = 1.0f;
    public float P = 1.0f;
    public boolean U = false;
    public float V = 0.0f;
    public float W = 1.0f;
    public float a0 = 1.0f;
    public long e0 = -1;
    public int i0 = 720;
    public int j0 = 1280;
    public final Matrix n0 = new Matrix();
    public float t0 = 1.0f;
    public float u0 = 1.0f;
    public boolean y0 = vxb.I.o();
    public long z0 = Long.MIN_VALUE;
    public boolean D0 = true;
    public final ArrayList F0 = new ArrayList();
    public boolean G0 = true;
    public int I0 = 86400;
    public String K0 = "";
    public long S0 = 5000;
    public int e1 = 0;

    public static void B(BitmapFactory.Options options, int i) {
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory());
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        if (((i2 * i3) << 3) <= maxMemory && Math.max(i2, i3) <= 4200 && doa.o() > 0) {
            return;
        }
        options.inScaled = true;
        options.inDensity = options.outWidth;
        options.inTargetDensity = i;
    }

    public static Boolean C(xa7 xa7Var) {
        TLRPC.Peer peer;
        if (xa7Var != null) {
            int i = xa7Var.K1;
            TLRPC.Message message = xa7Var.k;
            if (message != null) {
                TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-ri3.n(message.peer_id)));
                if ((M0 != null && M0.noforwards) || !bf2.V(M0)) {
                    TLRPC.MessageFwdHeader messageFwdHeader = xa7Var.k.fwd_from;
                    if (messageFwdHeader != null && (peer = messageFwdHeader.from_id) != null && (messageFwdHeader.flags & 4) != 0) {
                        long n = ri3.n(peer);
                        TLRPC.Chat M02 = ij7.s1(i).M0(Long.valueOf(-n));
                        if (n < 0 && ((M02 == null || !M02.noforwards) && bf2.V(M02))) {
                            return Boolean.TRUE;
                        }
                    }
                    return null;
                }
                return Boolean.FALSE;
            }
        }
        return null;
    }

    public static whb a(mn2 mn2Var, ArrayList arrayList) {
        whb whbVar = new whb();
        whbVar.S = mn2Var;
        whbVar.T = arrayList;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            whb whbVar2 = (whb) obj;
            if (whbVar2.K) {
                whbVar.K = true;
                whbVar2.V = 0.0f;
                whbVar2.W = Math.min(1.0f, 59000.0f / ((float) whbVar2.h0));
            }
        }
        if (whbVar.K) {
            whbVar.k0 = 720;
            whbVar.l0 = 1280;
            whbVar.i0 = 720;
            whbVar.j0 = 1280;
        } else {
            whbVar.k0 = 1080;
            whbVar.l0 = 1920;
            whbVar.i0 = 1080;
            whbVar.j0 = 1920;
        }
        whbVar.z();
        return whbVar;
    }

    public static int d(BitmapFactory.Options options, int i, int i2) {
        int min;
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        if (i3 <= i2 && i4 <= i) {
            min = 1;
        } else {
            min = Math.min((int) Math.ceil(i3 / i2), (int) Math.ceil(i4 / i));
        }
        double d = min;
        return Math.max(1, (int) Math.pow(d, Math.floor(Math.log(d) / 0.6931471805599453d)));
    }

    public static void j(Canvas canvas, Drawable drawable, int i, int i2) {
        if (drawable == null) {
            return;
        }
        Rect rect = new Rect(drawable.getBounds());
        Drawable.Callback callback = drawable.getCallback();
        drawable.setCallback(null);
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            float width = bitmapDrawable.getBitmap().getWidth();
            float height = bitmapDrawable.getBitmap().getHeight();
            float max = Math.max(i / width, i2 / height);
            drawable.setBounds(0, 0, (int) (width * max), (int) (height * max));
            drawable.draw(canvas);
        } else {
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
        }
        drawable.setBounds(rect);
        drawable.setCallback(callback);
    }

    public static String k(File file) {
        String path;
        int lastIndexOf;
        if (file != null && (lastIndexOf = (path = file.getPath()).lastIndexOf(46)) > 0) {
            return path.substring(lastIndexOf + 1);
        }
        return null;
    }

    public static whb l(qu6 qu6Var) {
        boolean z;
        int i;
        whb whbVar = new whb();
        whbVar.L = new File(qu6Var.I);
        whbVar.Q = qu6Var.J;
        whbVar.R = qu6Var.K;
        if (!qu6Var.d() && qu6Var.b) {
            z = true;
        } else {
            z = false;
        }
        whbVar.K = z;
        whbVar.N = qu6Var.c;
        long j = qu6Var.E * 1000;
        whbVar.h0 = j;
        whbVar.Z = 0.0f;
        whbVar.a0 = Math.min(1.0f, 59000.0f / ((float) j));
        if (whbVar.K && whbVar.N == null) {
            whbVar.N = "vthumb://" + qu6Var.C;
        }
        whbVar.A0 = qu6Var.T;
        whbVar.B0 = qu6Var.U;
        whbVar.h(whbVar.L.getAbsolutePath());
        int i2 = qu6Var.F;
        if (i2 > 0 && (i = qu6Var.G) > 0) {
            whbVar.k0 = i2;
            whbVar.l0 = i;
        }
        whbVar.z();
        return whbVar;
    }

    public static whb m(File file, int i) {
        whb whbVar = new whb();
        whbVar.L = file;
        whbVar.M = true;
        whbVar.Q = i;
        whbVar.R = 0;
        whbVar.K = false;
        if (file != null) {
            whbVar.h(file.getAbsolutePath());
        }
        whbVar.z();
        return whbVar;
    }

    public static whb n(File file, TL_stories.StoryItem storyItem) {
        whb whbVar = new whb();
        whbVar.g = true;
        whbVar.f = storyItem.id;
        whbVar.L = file;
        whbVar.M = false;
        whbVar.k0 = 720;
        whbVar.l0 = 1280;
        TLRPC.MessageMedia messageMedia = storyItem.media;
        boolean z = messageMedia instanceof TLRPC.TL_messageMediaPhoto;
        int i = whbVar.a;
        if (z) {
            whbVar.K = false;
            if (file != null) {
                whbVar.h(file.getAbsolutePath());
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            whbVar.K = true;
            TLRPC.Document document = messageMedia.document;
            if (document != null && document.attributes != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= storyItem.media.document.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i2);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                        whbVar.k0 = documentAttribute.w;
                        whbVar.l0 = documentAttribute.h;
                        whbVar.i = documentAttribute.duration;
                        break;
                    }
                    i2++;
                }
            }
            TLRPC.Document document2 = storyItem.media.document;
            if (document2 != null) {
                String str = storyItem.firstFramePath;
                if (str != null) {
                    whbVar.N = str;
                } else if (document2.thumbs != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= storyItem.media.document.thumbs.size()) {
                            break;
                        }
                        TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i3);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            whbVar.O = pt5.B(null, photoSize.bytes);
                            break;
                        }
                        uf4.H(i);
                        File L = uf4.L(photoSize, null, true, true);
                        if (L != null && L.exists()) {
                            whbVar.N = L.getAbsolutePath();
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        ArrayList arrayList = whbVar.F0;
        arrayList.clear();
        ArrayList<TLRPC.PrivacyRule> arrayList2 = storyItem.privacy;
        ij7 s1 = ij7.s1(i);
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            TLRPC.PrivacyRule privacyRule = arrayList2.get(i4);
            if (privacyRule != null) {
                if (privacyRule instanceof TLRPC.TL_privacyValueAllowAll) {
                    arrayList3.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowCloseFriends) {
                    arrayList3.add(new TLRPC.TL_inputPrivacyValueAllowCloseFriends());
                } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowContacts) {
                    arrayList3.add(new TLRPC.TL_inputPrivacyValueAllowContacts());
                } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowUsers) {
                    TLRPC.TL_privacyValueDisallowUsers tL_privacyValueDisallowUsers = (TLRPC.TL_privacyValueDisallowUsers) privacyRule;
                    TLRPC.TL_inputPrivacyValueDisallowUsers tL_inputPrivacyValueDisallowUsers = new TLRPC.TL_inputPrivacyValueDisallowUsers();
                    for (int i5 = 0; i5 < tL_privacyValueDisallowUsers.users.size(); i5++) {
                        Long l = tL_privacyValueDisallowUsers.users.get(i5);
                        l.getClass();
                        TLRPC.InputUser q1 = s1.q1(s1.X1(l));
                        if (!(q1 instanceof TLRPC.TL_inputUserEmpty)) {
                            tL_inputPrivacyValueDisallowUsers.users.add(q1);
                        }
                    }
                    arrayList3.add(tL_inputPrivacyValueDisallowUsers);
                } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowUsers) {
                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = (TLRPC.TL_privacyValueAllowUsers) privacyRule;
                    TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = new TLRPC.TL_inputPrivacyValueAllowUsers();
                    for (int i6 = 0; i6 < tL_privacyValueAllowUsers.users.size(); i6++) {
                        Long l2 = tL_privacyValueAllowUsers.users.get(i6);
                        l2.getClass();
                        TLRPC.InputUser q12 = s1.q1(s1.X1(l2));
                        if (!(q12 instanceof TLRPC.TL_inputUserEmpty)) {
                            tL_inputPrivacyValueAllowUsers.users.add(q12);
                        }
                    }
                    arrayList3.add(tL_inputPrivacyValueAllowUsers);
                }
            }
        }
        arrayList.addAll(arrayList3);
        whbVar.I0 = storyItem.expire_date - storyItem.date;
        try {
            CharSequence m = oy3.m(new SpannableString(storyItem.caption), vxb.i2.getFontMetricsInt(), true, null, 0);
            xa7.b(m, storyItem.entities, true, false, true, false, 0);
            whbVar.C0 = xa7.E5(m, storyItem.entities, vxb.i2.getFontMetricsInt(), false);
        } catch (Exception unused) {
        }
        whbVar.z();
        whbVar.e(storyItem);
        whbVar.m = storyItem.media_areas;
        whbVar.v0 = ij7.s1(i).j1(storyItem.dialogId);
        return whbVar;
    }

    public static whb o(File file, String str, long j) {
        whb whbVar = new whb();
        whbVar.c1 = true;
        whbVar.L = file;
        whbVar.M = true;
        whbVar.Q = 0;
        whbVar.R = 0;
        whbVar.K = true;
        whbVar.h0 = j;
        whbVar.N = str;
        whbVar.Z = 0.0f;
        whbVar.a0 = Math.min(1.0f, 59500.0f / ((float) j));
        return whbVar;
    }

    public static long p(xa7 xa7Var) {
        Boolean C = C(xa7Var);
        if (C == null) {
            return 0L;
        }
        if (C.booleanValue()) {
            return ri3.n(xa7Var.k.fwd_from.from_id);
        }
        return xa7.B0(xa7Var.k);
    }

    public static Bitmap q(uhb uhbVar, int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        if (i3 != 90 && i3 != 270) {
            i5 = i;
            i4 = i2;
        } else {
            i4 = i;
            i5 = i2;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        uhbVar.g(options);
        boolean z2 = false;
        options.inJustDecodeBounds = false;
        options.inScaled = false;
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory());
        int i6 = options.outWidth;
        int i7 = options.outHeight;
        if ((((i6 * i7) << 2) + ((i5 * i4) << 2)) * 1.1d <= maxMemory) {
            z2 = true;
        }
        if (i6 <= i5 && i7 <= i4) {
            return uhbVar.g(options);
        }
        if (z && z2 && doa.o() >= 1) {
            Bitmap g = uhbVar.g(options);
            float max = Math.max(i5 / g.getWidth(), i4 / g.getHeight());
            Bitmap createBitmap = Bitmap.createBitmap((int) (g.getWidth() * max), (int) (g.getHeight() * max), Bitmap.Config.ARGB_8888);
            Utilities.y(g, createBitmap);
            return createBitmap;
        }
        options.inScaled = true;
        int i8 = options.outWidth;
        int i9 = options.outHeight;
        if (i5 / i8 > i4 / i9) {
            options.inDensity = i8;
            options.inTargetDensity = i5;
        } else {
            options.inDensity = i9;
            options.inTargetDensity = i4;
        }
        return uhbVar.g(options);
    }

    public static boolean u(TLRPC.Document document, String str) {
        long j;
        if (document != null) {
            if (!"video/webm".equals(document.mime_type) && !"video/mp4".equals(document.mime_type)) {
                if (xa7.M2(document, true)) {
                    RLottieNative a = RLottieNative.a(str, null, null, null, 0, null);
                    if (a != null) {
                        int i = a.a[0];
                        a.d();
                        j = i;
                    } else {
                        j = 0;
                    }
                    if (j > 1) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static File w(int i, String str) {
        TLRPC.TL_videoSize_layer127 tL_videoSize_layer127;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
        tL_fileLocationToBeDeprecated.volume_id = -2147483648L;
        tL_fileLocationToBeDeprecated.dc_id = Integer.MIN_VALUE;
        tL_fileLocationToBeDeprecated.local_id = doa.p();
        tL_fileLocationToBeDeprecated.file_reference = new byte[0];
        if (!"mp4".equals(str) && !"webm".equals(str)) {
            ?? tL_photoSize_layer127 = new TLRPC.TL_photoSize_layer127();
            tL_photoSize_layer127.location = tL_fileLocationToBeDeprecated;
            tL_videoSize_layer127 = tL_photoSize_layer127;
        } else {
            TLRPC.TL_videoSize_layer127 tL_videoSize_layer1272 = new TLRPC.TL_videoSize_layer127();
            tL_videoSize_layer1272.location = tL_fileLocationToBeDeprecated;
            tL_videoSize_layer127 = tL_videoSize_layer1272;
        }
        uf4.H(i);
        return uf4.L(tL_videoSize_layer127, str, true, true);
    }

    public static whb x(ArrayList arrayList) {
        xa7 xa7Var;
        int i;
        whb whbVar = new whb();
        whbVar.u = true;
        whbVar.v = arrayList;
        whbVar.i0 = 1080;
        whbVar.j0 = 1920;
        whbVar.z0 = p((xa7) arrayList.get(0));
        ooc oocVar = new ooc();
        oocVar.a = (byte) 6;
        oocVar.c = 0.5f;
        oocVar.d = 0.5f;
        ArrayList arrayList2 = new ArrayList();
        whbVar.T0 = arrayList2;
        arrayList2.add(oocVar);
        if (arrayList.size() == 1 && (xa7Var = (xa7) arrayList.get(0)) != null && ((i = xa7Var.D) == 8 || i == 3 || i == 5)) {
            TLRPC.Message message = xa7Var.k;
            if (message != null && message.attachPath != null) {
                whbVar.L = new File(xa7Var.k.attachPath);
            }
            File file = whbVar.L;
            if (file == null || !file.exists()) {
                uf4.H(whbVar.a);
                whbVar.L = uf4.O(xa7Var.k, false, true);
            }
            File file2 = whbVar.L;
            if (file2 != null && file2.exists()) {
                whbVar.K = true;
                whbVar.M = false;
                long M0 = (long) (xa7Var.M0() * 1000.0d);
                whbVar.h0 = M0;
                whbVar.Z = 0.0f;
                whbVar.a0 = Math.min(1.0f, 59500.0f / ((float) M0));
                return whbVar;
            }
            whbVar.L = null;
        }
        return whbVar;
    }

    public final void A() {
        long j;
        if (this.K && !v() && !this.g && !this.n && this.h0 > 69000 && wkc.h(this.a).p()) {
            long j2 = this.h0 - 59000;
            if (j2 > 10000) {
                j = Math.min(59000L, j2) + 59000;
            } else {
                j = 59000;
            }
            long j3 = this.h0 - j;
            if (j3 > 10000) {
                j += Math.min(59000L, j3);
            }
            this.a0 = Math.min(1.0f, ((float) j) / ((float) this.h0));
        }
    }

    public final boolean D() {
        ArrayList arrayList;
        ArrayList arrayList2;
        xa7 xa7Var;
        TLRPC.Message message;
        ArrayList arrayList3 = this.T0;
        if (!this.K && this.y == null && this.o0 == null && ((arrayList = this.v) == null || arrayList.size() != 1 || (xa7Var = (xa7) this.v.get(0)) == null || (message = xa7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionStarGiftUnique))) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    ooc oocVar = (ooc) arrayList3.get(i);
                    byte b = oocVar.a;
                    if (b == 0) {
                        if (!u(oocVar.B, oocVar.j)) {
                        }
                    } else {
                        if (b == 1 && (arrayList2 = oocVar.k) != null && !arrayList2.isEmpty()) {
                            for (int i2 = 0; i2 < oocVar.k.size(); i2++) {
                                noc nocVar = (noc) oocVar.k.get(i2);
                                if (!u(nocVar.document, nocVar.a)) {
                                }
                            }
                            continue;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final android.graphics.Bitmap b(float r27, android.graphics.Bitmap r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.whb.b(float, android.graphics.Bitmap):android.graphics.Bitmap");
    }

    public final void c(File file) {
        Bitmap b = b(1.0f, null);
        Bitmap bitmap = this.b1;
        if (bitmap != null) {
            bitmap.recycle();
            this.b1 = null;
        }
        this.b1 = Bitmap.createScaledBitmap(b, 40, 22, true);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            b.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
            fileOutputStream.close();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        b.recycle();
    }

    public final void e(TL_stories.StoryItem storyItem) {
        if (storyItem != null && storyItem.media != null) {
            TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = new TLRPC.TL_messages_getAttachedStickers();
            TLRPC.MessageMedia messageMedia = storyItem.media;
            TLRPC.Photo photo = messageMedia.photo;
            if (photo != null) {
                if (photo.has_stickers) {
                    TLRPC.TL_inputStickeredMediaPhoto tL_inputStickeredMediaPhoto = new TLRPC.TL_inputStickeredMediaPhoto();
                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                    tL_inputStickeredMediaPhoto.id = tL_inputPhoto;
                    tL_inputPhoto.id = photo.id;
                    tL_inputPhoto.access_hash = photo.access_hash;
                    byte[] bArr = photo.file_reference;
                    tL_inputPhoto.file_reference = bArr;
                    if (bArr == null) {
                        tL_inputPhoto.file_reference = new byte[0];
                    }
                    tL_messages_getAttachedStickers.media = tL_inputStickeredMediaPhoto;
                } else {
                    return;
                }
            } else {
                TLRPC.Document document = messageMedia.document;
                if (document != null && xa7.X2(document)) {
                    TLRPC.TL_inputStickeredMediaDocument tL_inputStickeredMediaDocument = new TLRPC.TL_inputStickeredMediaDocument();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_inputStickeredMediaDocument.id = tL_inputDocument;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    byte[] bArr2 = document.file_reference;
                    tL_inputDocument.file_reference = bArr2;
                    if (bArr2 == null) {
                        tL_inputDocument.file_reference = new byte[0];
                    }
                    tL_messages_getAttachedStickers.media = tL_inputStickeredMediaDocument;
                } else {
                    return;
                }
            }
            this.e1 = ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getAttachedStickers, new jv0(this, storyItem, tL_messages_getAttachedStickers, new rv9(this, (byte) 13), (byte) 28));
        }
    }

    public final void f() {
        File file = this.P0;
        if (file != null) {
            file.delete();
            this.P0 = null;
        }
        File file2 = this.Y0;
        if (file2 != null) {
            file2.delete();
            this.Y0 = null;
        }
        File file3 = this.W0;
        if (file3 != null) {
            file3.delete();
            this.W0 = null;
        }
        File file4 = this.X0;
        if (file4 != null) {
            file4.delete();
            this.X0 = null;
        }
        File file5 = this.R0;
        if (file5 != null) {
            file5.delete();
            this.R0 = null;
        }
    }

    public final whb g() {
        whb whbVar = new whb();
        whbVar.b = this.b;
        whbVar.c = this.c;
        whbVar.d = this.d;
        whbVar.e = this.e;
        whbVar.f = this.f;
        whbVar.g = this.g;
        whbVar.h = this.h;
        whbVar.i = this.i;
        whbVar.j = this.j;
        whbVar.k = this.k;
        whbVar.l = this.l;
        whbVar.m = this.m;
        whbVar.w = this.w;
        whbVar.x = this.x;
        whbVar.y = this.y;
        whbVar.z = this.z;
        whbVar.A = this.A;
        whbVar.B = this.B;
        whbVar.C = this.C;
        whbVar.D = this.D;
        whbVar.E = this.E;
        whbVar.F = this.F;
        whbVar.G = this.G;
        whbVar.H = this.H;
        whbVar.I = this.I;
        whbVar.J = this.J;
        whbVar.K = this.K;
        whbVar.L = this.L;
        whbVar.M = this.M;
        boolean z = this.M;
        int i = this.a;
        if (z) {
            File w = w(i, k(this.L));
            whbVar.L = w;
            bm.F(this.L, w);
        }
        whbVar.N = this.N;
        whbVar.Y = this.Y;
        whbVar.Z = this.Z;
        whbVar.a0 = this.a0;
        whbVar.h0 = this.h0;
        whbVar.k0 = this.k0;
        whbVar.l0 = this.l0;
        whbVar.i0 = this.i0;
        whbVar.j0 = this.j0;
        whbVar.v0 = this.v0;
        whbVar.R = this.R;
        whbVar.n0.set(this.n0);
        whbVar.A0 = this.A0;
        whbVar.B0 = this.B0;
        whbVar.C0 = this.C0;
        whbVar.D0 = this.D0;
        whbVar.E0 = this.E0;
        ArrayList arrayList = whbVar.F0;
        arrayList.clear();
        arrayList.addAll(this.F0);
        whbVar.G0 = this.G0;
        whbVar.H0 = this.H0;
        whbVar.I0 = this.I0;
        whbVar.M0 = this.M0;
        whbVar.N0 = this.N0;
        whbVar.w0 = this.w0;
        File file = this.N0;
        if (file != null && file.exists()) {
            File w2 = w(i, k(this.N0));
            whbVar.N0 = w2;
            bm.F(this.N0, w2);
        }
        whbVar.O0 = this.O0;
        File file2 = this.O0;
        if (file2 != null && file2.exists()) {
            File w3 = w(i, k(this.O0));
            whbVar.O0 = w3;
            bm.F(this.O0, w3);
        }
        whbVar.P0 = this.P0;
        File file3 = this.P0;
        if (file3 != null && file3.exists()) {
            File w4 = w(i, k(this.P0));
            whbVar.P0 = w4;
            bm.F(this.P0, w4);
        }
        whbVar.W0 = this.W0;
        File file4 = this.W0;
        if (file4 != null && file4.exists()) {
            File w5 = w(i, k(this.W0));
            whbVar.W0 = w5;
            bm.F(this.W0, w5);
        }
        whbVar.Y0 = this.Y0;
        File file5 = this.Y0;
        if (file5 != null && file5.exists()) {
            File w6 = w(i, k(this.Y0));
            whbVar.Y0 = w6;
            bm.F(this.Y0, w6);
        }
        whbVar.Q0 = this.Q0;
        File file6 = this.Q0;
        if (file6 != null && file6.exists()) {
            File w7 = w(i, k(this.Q0));
            whbVar.Q0 = w7;
            bm.F(this.Q0, w7);
        }
        whbVar.R0 = this.R0;
        File file7 = this.R0;
        if (file7 != null && file7.exists()) {
            File w8 = w(i, k(this.R0));
            whbVar.R0 = w8;
            bm.F(this.R0, w8);
        }
        whbVar.S0 = this.S0;
        whbVar.T0 = new ArrayList();
        if (this.T0 != null) {
            for (int i2 = 0; i2 < this.T0.size(); i2++) {
                whbVar.T0.add(((ooc) this.T0.get(i2)).a());
            }
        }
        whbVar.U0 = this.U0;
        whbVar.V0 = this.V0;
        whbVar.Z0 = this.Z0;
        File file8 = this.Z0;
        if (file8 != null && file8.exists()) {
            File w9 = w(i, k(this.Z0));
            whbVar.Z0 = w9;
            bm.F(this.Z0, w9);
        }
        whbVar.a1 = this.a1;
        whbVar.b1 = this.b1;
        whbVar.c1 = this.c1;
        whbVar.O = this.O;
        whbVar.n = this.n;
        whbVar.o = this.o;
        whbVar.o0 = this.o0;
        whbVar.s0 = this.s0;
        whbVar.t0 = this.t0;
        whbVar.q0 = this.q0;
        whbVar.p0 = this.p0;
        whbVar.r0 = this.r0;
        whbVar.u0 = this.u0;
        whbVar.b0 = this.b0;
        whbVar.J0 = this.J0;
        whbVar.K0 = this.K0;
        whbVar.L0 = this.L0;
        whbVar.e0 = this.e0;
        whbVar.T = this.T;
        whbVar.S = this.S;
        whbVar.U = this.U;
        whbVar.X = this.X;
        whbVar.P = this.P;
        return whbVar;
    }

    public final void h(String str) {
        if (str != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(str, options);
                this.k0 = options.outWidth;
                this.l0 = options.outHeight;
            } catch (Exception unused) {
            }
        }
        if (!this.K) {
            if (((int) Math.max(this.k0, (this.l0 / 16.0f) * 9.0f)) <= 900) {
                this.i0 = 720;
                this.j0 = 1280;
                return;
            }
            this.i0 = 1080;
            this.j0 = 1920;
        }
    }

    public final void i(boolean z) {
        if (this.M0 != null) {
            this.M0 = null;
        }
        File file = this.N0;
        if (file != null) {
            file.delete();
            this.N0 = null;
        }
        if (!z) {
            f();
            File file2 = this.Z0;
            if (file2 != null) {
                file2.delete();
                this.Z0 = null;
            }
            File file3 = this.L;
            if (file3 != null) {
                if (this.M && (!this.g || this.j)) {
                    file3.delete();
                }
                this.L = null;
            }
            if (this.N != null) {
                if (this.M) {
                    new File(this.N).delete();
                }
                this.N = null;
            }
            ArrayList arrayList = this.T0;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ooc oocVar = (ooc) obj;
                    if (oocVar.a == 2 && !TextUtils.isEmpty(oocVar.t)) {
                        try {
                            new File(oocVar.t).delete();
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        oocVar.t = "";
                    }
                }
            }
            File file4 = this.o0;
            if (file4 != null && (!this.g || this.j)) {
                file4.delete();
                this.o0 = null;
            }
            if (this.p0 != null && (!this.g || this.j)) {
                try {
                    new File(this.p0).delete();
                } catch (Exception unused) {
                }
                this.p0 = null;
            }
        }
        this.O = null;
        if (this.T != null) {
            for (int i2 = 0; i2 < this.T.size(); i2++) {
                ((whb) this.T.get(i2)).i(z);
            }
        }
        if (this.e1 != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.e1, true);
        }
    }

    public final int r() {
        long j;
        if (this.K && !v() && !this.g) {
            long j2 = this.h0;
            if (j2 > 0 && !this.n) {
                if ((this.a0 - this.Z) * ((float) j2) >= 68999) {
                    return (int) Math.ceil(((float) j) / 59000.0f);
                }
                return 1;
            }
            return 1;
        }
        return 1;
    }

    public final void s(qmc qmcVar) {
        String absolutePath;
        int i;
        String absolutePath2;
        int i2;
        if (!D()) {
            qmcVar.a(null);
            return;
        }
        if (!this.K && ((i2 = this.i0) > 720 || this.j0 > 1280)) {
            float f = 720.0f / i2;
            this.n0.postScale(f, f, 0.0f, 0.0f);
            this.i0 = 720;
            this.j0 = 1280;
        }
        File file = this.L;
        if (file == null) {
            absolutePath = null;
        } else {
            absolutePath = file.getAbsolutePath();
        }
        if (v()) {
            i = this.T.size();
        } else {
            i = 0;
        }
        int[][] iArr = (int[][]) Array.newInstance(Integer.TYPE, Math.max(1, i), 11);
        iArr[0] = new int[11];
        x1b x1bVar = new x1b(this, absolutePath, iArr, qmcVar, (byte) 11);
        if (v()) {
            String[] strArr = new String[this.T.size()];
            for (int i3 = 0; i3 < this.T.size(); i3++) {
                if (((whb) this.T.get(i3)).L == null) {
                    absolutePath2 = null;
                } else {
                    absolutePath2 = ((whb) this.T.get(i3)).L.getAbsolutePath();
                }
                strArr[i3] = absolutePath2;
                iArr[i3] = new int[11];
            }
            Utilities.e.b(new gza(strArr, iArr, x1bVar, (byte) 23));
        } else if (this.L == null) {
            x1bVar.run();
        } else {
            Utilities.e.b(new gza(absolutePath, iArr, x1bVar, (byte) 24));
        }
    }

    public final boolean t() {
        if (v()) {
            for (int i = 0; i < this.T.size(); i++) {
                if (((whb) this.T.get(i)).K) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean v() {
        if (this.S != null && this.T != null) {
            return true;
        }
        return false;
    }

    public final void y(Runnable runnable) {
        Bitmap bitmap;
        if (this.K && this.A0 == 0 && this.B0 == 0) {
            if (this.N != null) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    if (this.N.startsWith("vthumb://")) {
                        long parseInt = Integer.parseInt(this.N.substring(9));
                        options.inJustDecodeBounds = true;
                        MediaStore.Video.Thumbnails.getThumbnail(a.b.getContentResolver(), parseInt, 1, options);
                        options.inSampleSize = d(options, 240, 240);
                        options.inJustDecodeBounds = false;
                        options.inPreferredConfig = Bitmap.Config.RGB_565;
                        options.inDither = true;
                        bitmap = MediaStore.Video.Thumbnails.getThumbnail(a.b.getContentResolver(), parseInt, 1, options);
                    } else {
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(this.N);
                        options.inSampleSize = d(options, 240, 240);
                        options.inJustDecodeBounds = false;
                        options.inPreferredConfig = Bitmap.Config.RGB_565;
                        options.inDither = true;
                        bitmap = BitmapFactory.decodeFile(this.N);
                    }
                } catch (Exception unused) {
                    bitmap = null;
                }
                if (bitmap != null) {
                    int[] b = bue.b(bitmap, true);
                    this.A0 = b[0];
                    this.B0 = b[1];
                    bitmap.recycle();
                    runnable.run();
                    return;
                }
                return;
            }
            Bitmap bitmap2 = this.O;
            if (bitmap2 != null) {
                int[] b2 = bue.b(bitmap2, true);
                this.A0 = b2[0];
                this.B0 = b2[1];
                runnable.run();
            }
        }
    }

    public final void z() {
        float f;
        Matrix matrix = this.n0;
        matrix.reset();
        int i = this.k0;
        int i2 = this.l0;
        int i3 = this.Q;
        int i4 = this.R;
        float f2 = 1.0f;
        if (i4 == 1) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (i4 == 2) {
            f2 = -1.0f;
        }
        matrix.postScale(f, f2, i / 2.0f, i2 / 2.0f);
        if (i3 != 0) {
            matrix.postTranslate((-i) / 2.0f, (-i2) / 2.0f);
            matrix.postRotate(i3);
            if (i3 == 90 || i3 == 270) {
                i2 = i;
                i = i2;
            }
            matrix.postTranslate(i / 2.0f, i2 / 2.0f);
        }
        float f3 = i;
        float f4 = this.i0 / f3;
        if (this.J0 != 0) {
            f4 = Math.min(f4, this.j0 / i2);
        } else {
            float f5 = i2;
            if (f5 / f3 > 1.29f) {
                f4 = Math.max(f4, this.j0 / f5);
            }
        }
        matrix.postScale(f4, f4);
        matrix.postTranslate(o40.c(f3, f4, this.i0, 2.0f), o40.c(i2, f4, this.j0, 2.0f));
    }
}
