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
public final class zab {
    public String A;
    public int A0;
    public String B;
    public int B0;
    public long C;
    public CharSequence C0;
    public long D;
    public float E;
    public ucb E0;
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
    public hm2 S;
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
    public nq6 a1;
    public long b;
    public boolean b0;
    public Bitmap b1;
    public boolean c;
    public TLRPC.Document c0;
    public boolean c1;
    public long d;
    public e88 d0;
    public yab d1;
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
    public dq6 m0;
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
    public final int a = aec.t0;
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
    public boolean y0 = brb.I.o();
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
        if (((i2 * i3) << 3) <= maxMemory && Math.max(i2, i3) <= 4200 && rha.o() > 0) {
            return;
        }
        options.inScaled = true;
        options.inDensity = options.outWidth;
        options.inTargetDensity = i;
    }

    public static Boolean C(s67 s67Var) {
        TLRPC.Peer peer;
        if (s67Var != null) {
            int i = s67Var.K1;
            TLRPC.Message message = s67Var.k;
            if (message != null) {
                TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-fh3.n(message.peer_id)));
                if ((N0 != null && N0.noforwards) || !de2.V(N0)) {
                    TLRPC.MessageFwdHeader messageFwdHeader = s67Var.k.fwd_from;
                    if (messageFwdHeader != null && (peer = messageFwdHeader.from_id) != null && (messageFwdHeader.flags & 4) != 0) {
                        long n = fh3.n(peer);
                        TLRPC.Chat N02 = ye7.t1(i).N0(Long.valueOf(-n));
                        if (n < 0 && ((N02 == null || !N02.noforwards) && de2.V(N02))) {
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

    public static zab a(hm2 hm2Var, ArrayList arrayList) {
        zab zabVar = new zab();
        zabVar.S = hm2Var;
        zabVar.T = arrayList;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zab zabVar2 = (zab) obj;
            if (zabVar2.K) {
                zabVar.K = true;
                zabVar2.V = 0.0f;
                zabVar2.W = Math.min(1.0f, 59000.0f / ((float) zabVar2.h0));
            }
        }
        if (zabVar.K) {
            zabVar.k0 = 720;
            zabVar.l0 = 1280;
            zabVar.i0 = 720;
            zabVar.j0 = 1280;
        } else {
            zabVar.k0 = 1080;
            zabVar.l0 = 1920;
            zabVar.i0 = 1080;
            zabVar.j0 = 1920;
        }
        zabVar.z();
        return zabVar;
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

    public static zab l(lq6 lq6Var) {
        boolean z;
        int i;
        zab zabVar = new zab();
        zabVar.L = new File(lq6Var.I);
        zabVar.Q = lq6Var.J;
        zabVar.R = lq6Var.K;
        if (!lq6Var.d() && lq6Var.b) {
            z = true;
        } else {
            z = false;
        }
        zabVar.K = z;
        zabVar.N = lq6Var.c;
        long j = lq6Var.E * 1000;
        zabVar.h0 = j;
        zabVar.Z = 0.0f;
        zabVar.a0 = Math.min(1.0f, 59000.0f / ((float) j));
        if (zabVar.K && zabVar.N == null) {
            zabVar.N = "vthumb://" + lq6Var.C;
        }
        zabVar.A0 = lq6Var.T;
        zabVar.B0 = lq6Var.U;
        zabVar.h(zabVar.L.getAbsolutePath());
        int i2 = lq6Var.F;
        if (i2 > 0 && (i = lq6Var.G) > 0) {
            zabVar.k0 = i2;
            zabVar.l0 = i;
        }
        zabVar.z();
        return zabVar;
    }

    public static zab m(File file, int i) {
        zab zabVar = new zab();
        zabVar.L = file;
        zabVar.M = true;
        zabVar.Q = i;
        zabVar.R = 0;
        zabVar.K = false;
        if (file != null) {
            zabVar.h(file.getAbsolutePath());
        }
        zabVar.z();
        return zabVar;
    }

    public static zab n(File file, TL_stories.StoryItem storyItem) {
        zab zabVar = new zab();
        zabVar.g = true;
        zabVar.f = storyItem.id;
        zabVar.L = file;
        zabVar.M = false;
        zabVar.k0 = 720;
        zabVar.l0 = 1280;
        TLRPC.MessageMedia messageMedia = storyItem.media;
        boolean z = messageMedia instanceof TLRPC.TL_messageMediaPhoto;
        int i = zabVar.a;
        if (z) {
            zabVar.K = false;
            if (file != null) {
                zabVar.h(file.getAbsolutePath());
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            zabVar.K = true;
            TLRPC.Document document = messageMedia.document;
            if (document != null && document.attributes != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= storyItem.media.document.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i2);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                        zabVar.k0 = documentAttribute.w;
                        zabVar.l0 = documentAttribute.h;
                        zabVar.i = documentAttribute.duration;
                        break;
                    }
                    i2++;
                }
            }
            TLRPC.Document document2 = storyItem.media.document;
            if (document2 != null) {
                String str = storyItem.firstFramePath;
                if (str != null) {
                    zabVar.N = str;
                } else if (document2.thumbs != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= storyItem.media.document.thumbs.size()) {
                            break;
                        }
                        TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i3);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            zabVar.O = dp5.B(null, photoSize.bytes);
                            break;
                        }
                        ad4.G(i);
                        File J = ad4.J(photoSize, null, true, true);
                        if (J != null && J.exists()) {
                            zabVar.N = J.getAbsolutePath();
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        ArrayList arrayList = zabVar.F0;
        arrayList.clear();
        ArrayList<TLRPC.PrivacyRule> arrayList2 = storyItem.privacy;
        ye7 t1 = ye7.t1(i);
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
                        TLRPC.InputUser r1 = t1.r1(t1.Y1(l));
                        if (!(r1 instanceof TLRPC.TL_inputUserEmpty)) {
                            tL_inputPrivacyValueDisallowUsers.users.add(r1);
                        }
                    }
                    arrayList3.add(tL_inputPrivacyValueDisallowUsers);
                } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowUsers) {
                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = (TLRPC.TL_privacyValueAllowUsers) privacyRule;
                    TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = new TLRPC.TL_inputPrivacyValueAllowUsers();
                    for (int i6 = 0; i6 < tL_privacyValueAllowUsers.users.size(); i6++) {
                        Long l2 = tL_privacyValueAllowUsers.users.get(i6);
                        l2.getClass();
                        TLRPC.InputUser r12 = t1.r1(t1.Y1(l2));
                        if (!(r12 instanceof TLRPC.TL_inputUserEmpty)) {
                            tL_inputPrivacyValueAllowUsers.users.add(r12);
                        }
                    }
                    arrayList3.add(tL_inputPrivacyValueAllowUsers);
                }
            }
        }
        arrayList.addAll(arrayList3);
        zabVar.I0 = storyItem.expire_date - storyItem.date;
        try {
            CharSequence m = uw3.m(new SpannableString(storyItem.caption), brb.o2.getFontMetricsInt(), true, null, 0);
            s67.b(m, storyItem.entities, true, false, true, false, 0);
            zabVar.C0 = s67.A5(m, storyItem.entities, brb.o2.getFontMetricsInt(), false);
        } catch (Exception unused) {
        }
        zabVar.z();
        zabVar.e(storyItem);
        zabVar.m = storyItem.media_areas;
        zabVar.v0 = ye7.t1(i).k1(storyItem.dialogId);
        return zabVar;
    }

    public static zab o(File file, String str, long j) {
        zab zabVar = new zab();
        zabVar.c1 = true;
        zabVar.L = file;
        zabVar.M = true;
        zabVar.Q = 0;
        zabVar.R = 0;
        zabVar.K = true;
        zabVar.h0 = j;
        zabVar.N = str;
        zabVar.Z = 0.0f;
        zabVar.a0 = Math.min(1.0f, 59500.0f / ((float) j));
        return zabVar;
    }

    public static long p(s67 s67Var) {
        Boolean C = C(s67Var);
        if (C == null) {
            return 0L;
        }
        if (C.booleanValue()) {
            return fh3.n(s67Var.k.fwd_from.from_id);
        }
        return s67.B0(s67Var.k);
    }

    public static Bitmap q(xab xabVar, int i, int i2, int i3, boolean z) {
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
        xabVar.g(options);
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
            return xabVar.g(options);
        }
        if (z && z2 && rha.o() >= 1) {
            Bitmap g = xabVar.g(options);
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
        return xabVar.g(options);
    }

    public static boolean u(TLRPC.Document document, String str) {
        long j;
        if (document != null) {
            if (!"video/webm".equals(document.mime_type) && !"video/mp4".equals(document.mime_type)) {
                if (s67.K2(document, true)) {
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
        tL_fileLocationToBeDeprecated.local_id = rha.p();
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
        ad4.G(i);
        return ad4.J(tL_videoSize_layer127, str, true, true);
    }

    public static zab x(ArrayList arrayList) {
        s67 s67Var;
        int i;
        zab zabVar = new zab();
        zabVar.u = true;
        zabVar.v = arrayList;
        zabVar.i0 = 1080;
        zabVar.j0 = 1920;
        zabVar.z0 = p((s67) arrayList.get(0));
        ohc ohcVar = new ohc();
        ohcVar.a = (byte) 6;
        ohcVar.c = 0.5f;
        ohcVar.d = 0.5f;
        ArrayList arrayList2 = new ArrayList();
        zabVar.T0 = arrayList2;
        arrayList2.add(ohcVar);
        if (arrayList.size() == 1 && (s67Var = (s67) arrayList.get(0)) != null && ((i = s67Var.D) == 8 || i == 3 || i == 5)) {
            TLRPC.Message message = s67Var.k;
            if (message != null && message.attachPath != null) {
                zabVar.L = new File(s67Var.k.attachPath);
            }
            File file = zabVar.L;
            if (file == null || !file.exists()) {
                ad4.G(zabVar.a);
                zabVar.L = ad4.M(s67Var.k, false, true);
            }
            File file2 = zabVar.L;
            if (file2 != null && file2.exists()) {
                zabVar.K = true;
                zabVar.M = false;
                long L0 = (long) (s67Var.L0() * 1000.0d);
                zabVar.h0 = L0;
                zabVar.Z = 0.0f;
                zabVar.a0 = Math.min(1.0f, 59500.0f / ((float) L0));
                return zabVar;
            }
            zabVar.L = null;
        }
        return zabVar;
    }

    public final void A() {
        long j;
        if (this.K && !v() && !this.g && !this.n && this.h0 > 69000 && aec.h(this.a).p()) {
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
        s67 s67Var;
        TLRPC.Message message;
        ArrayList arrayList3 = this.T0;
        if (!this.K && this.y == null && this.o0 == null && ((arrayList = this.v) == null || arrayList.size() != 1 || (s67Var = (s67) this.v.get(0)) == null || (message = s67Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionStarGiftUnique))) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    ohc ohcVar = (ohc) arrayList3.get(i);
                    byte b = ohcVar.a;
                    if (b == 0) {
                        if (!u(ohcVar.B, ohcVar.j)) {
                        }
                    } else {
                        if (b == 1 && (arrayList2 = ohcVar.k) != null && !arrayList2.isEmpty()) {
                            for (int i2 = 0; i2 < ohcVar.k.size(); i2++) {
                                nhc nhcVar = (nhc) ohcVar.k.get(i2);
                                if (!u(nhcVar.document, nhcVar.a)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zab.b(float, android.graphics.Bitmap):android.graphics.Bitmap");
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
            fd4.g(e, true);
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
                if (document != null && s67.V2(document)) {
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
            this.e1 = ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getAttachedStickers, new av0(this, storyItem, tL_messages_getAttachedStickers, new qs9(this, (byte) 12), (byte) 26));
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

    public final zab g() {
        zab zabVar = new zab();
        zabVar.b = this.b;
        zabVar.c = this.c;
        zabVar.d = this.d;
        zabVar.e = this.e;
        zabVar.f = this.f;
        zabVar.g = this.g;
        zabVar.h = this.h;
        zabVar.i = this.i;
        zabVar.j = this.j;
        zabVar.k = this.k;
        zabVar.l = this.l;
        zabVar.m = this.m;
        zabVar.w = this.w;
        zabVar.x = this.x;
        zabVar.y = this.y;
        zabVar.z = this.z;
        zabVar.A = this.A;
        zabVar.B = this.B;
        zabVar.C = this.C;
        zabVar.D = this.D;
        zabVar.E = this.E;
        zabVar.F = this.F;
        zabVar.G = this.G;
        zabVar.H = this.H;
        zabVar.I = this.I;
        zabVar.J = this.J;
        zabVar.K = this.K;
        zabVar.L = this.L;
        zabVar.M = this.M;
        boolean z = this.M;
        int i = this.a;
        if (z) {
            File w = w(i, k(this.L));
            zabVar.L = w;
            hm.F(this.L, w);
        }
        zabVar.N = this.N;
        zabVar.Y = this.Y;
        zabVar.Z = this.Z;
        zabVar.a0 = this.a0;
        zabVar.h0 = this.h0;
        zabVar.k0 = this.k0;
        zabVar.l0 = this.l0;
        zabVar.i0 = this.i0;
        zabVar.j0 = this.j0;
        zabVar.v0 = this.v0;
        zabVar.R = this.R;
        zabVar.n0.set(this.n0);
        zabVar.A0 = this.A0;
        zabVar.B0 = this.B0;
        zabVar.C0 = this.C0;
        zabVar.D0 = this.D0;
        zabVar.E0 = this.E0;
        ArrayList arrayList = zabVar.F0;
        arrayList.clear();
        arrayList.addAll(this.F0);
        zabVar.G0 = this.G0;
        zabVar.H0 = this.H0;
        zabVar.I0 = this.I0;
        zabVar.M0 = this.M0;
        zabVar.N0 = this.N0;
        zabVar.w0 = this.w0;
        File file = this.N0;
        if (file != null && file.exists()) {
            File w2 = w(i, k(this.N0));
            zabVar.N0 = w2;
            hm.F(this.N0, w2);
        }
        zabVar.O0 = this.O0;
        File file2 = this.O0;
        if (file2 != null && file2.exists()) {
            File w3 = w(i, k(this.O0));
            zabVar.O0 = w3;
            hm.F(this.O0, w3);
        }
        zabVar.P0 = this.P0;
        File file3 = this.P0;
        if (file3 != null && file3.exists()) {
            File w4 = w(i, k(this.P0));
            zabVar.P0 = w4;
            hm.F(this.P0, w4);
        }
        zabVar.W0 = this.W0;
        File file4 = this.W0;
        if (file4 != null && file4.exists()) {
            File w5 = w(i, k(this.W0));
            zabVar.W0 = w5;
            hm.F(this.W0, w5);
        }
        zabVar.Y0 = this.Y0;
        File file5 = this.Y0;
        if (file5 != null && file5.exists()) {
            File w6 = w(i, k(this.Y0));
            zabVar.Y0 = w6;
            hm.F(this.Y0, w6);
        }
        zabVar.Q0 = this.Q0;
        File file6 = this.Q0;
        if (file6 != null && file6.exists()) {
            File w7 = w(i, k(this.Q0));
            zabVar.Q0 = w7;
            hm.F(this.Q0, w7);
        }
        zabVar.R0 = this.R0;
        File file7 = this.R0;
        if (file7 != null && file7.exists()) {
            File w8 = w(i, k(this.R0));
            zabVar.R0 = w8;
            hm.F(this.R0, w8);
        }
        zabVar.S0 = this.S0;
        zabVar.T0 = new ArrayList();
        if (this.T0 != null) {
            for (int i2 = 0; i2 < this.T0.size(); i2++) {
                zabVar.T0.add(((ohc) this.T0.get(i2)).a());
            }
        }
        zabVar.U0 = this.U0;
        zabVar.V0 = this.V0;
        zabVar.Z0 = this.Z0;
        File file8 = this.Z0;
        if (file8 != null && file8.exists()) {
            File w9 = w(i, k(this.Z0));
            zabVar.Z0 = w9;
            hm.F(this.Z0, w9);
        }
        zabVar.a1 = this.a1;
        zabVar.b1 = this.b1;
        zabVar.c1 = this.c1;
        zabVar.O = this.O;
        zabVar.n = this.n;
        zabVar.o = this.o;
        zabVar.o0 = this.o0;
        zabVar.s0 = this.s0;
        zabVar.t0 = this.t0;
        zabVar.q0 = this.q0;
        zabVar.p0 = this.p0;
        zabVar.r0 = this.r0;
        zabVar.u0 = this.u0;
        zabVar.b0 = this.b0;
        zabVar.J0 = this.J0;
        zabVar.K0 = this.K0;
        zabVar.L0 = this.L0;
        zabVar.e0 = this.e0;
        zabVar.T = this.T;
        zabVar.S = this.S;
        zabVar.U = this.U;
        zabVar.X = this.X;
        zabVar.P = this.P;
        return zabVar;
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
                    ohc ohcVar = (ohc) obj;
                    if (ohcVar.a == 2 && !TextUtils.isEmpty(ohcVar.t)) {
                        try {
                            new File(ohcVar.t).delete();
                        } catch (Exception e) {
                            fd4.g(e, true);
                        }
                        ohcVar.t = "";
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
                ((zab) this.T.get(i2)).i(z);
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

    public final void s(rfc rfcVar) {
        String absolutePath;
        int i;
        String absolutePath2;
        int i2;
        if (!D()) {
            rfcVar.a(null);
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
        gwa gwaVar = new gwa(this, absolutePath, iArr, rfcVar, (byte) 9);
        if (v()) {
            String[] strArr = new String[this.T.size()];
            for (int i3 = 0; i3 < this.T.size(); i3++) {
                if (((zab) this.T.get(i3)).L == null) {
                    absolutePath2 = null;
                } else {
                    absolutePath2 = ((zab) this.T.get(i3)).L.getAbsolutePath();
                }
                strArr[i3] = absolutePath2;
                iArr[i3] = new int[11];
            }
            Utilities.e.c(new kza(strArr, iArr, gwaVar, (byte) 12));
        } else if (this.L == null) {
            gwaVar.run();
        } else {
            Utilities.e.c(new kza(absolutePath, iArr, gwaVar, (byte) 13));
        }
    }

    public final boolean t() {
        if (v()) {
            for (int i = 0; i < this.T.size(); i++) {
                if (((zab) this.T.get(i)).K) {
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
                    int[] b = lme.b(bitmap, true);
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
                int[] b2 = lme.b(bitmap2, true);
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
        matrix.postTranslate(b10.c(f3, f4, this.i0, 2.0f), b10.c(i2, f4, this.j0, 2.0f));
    }
}
