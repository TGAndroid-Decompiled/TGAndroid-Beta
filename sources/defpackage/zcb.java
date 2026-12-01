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
public final class zcb {
    public String A;
    public int A0;
    public String B;
    public int B0;
    public long C;
    public CharSequence C0;
    public long D;
    public float E;
    public teb E0;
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
    public dm2 S;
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
    public tr6 a1;
    public long b;
    public boolean b0;
    public Bitmap b1;
    public boolean c;
    public TLRPC.Document c0;
    public boolean c1;
    public long d;
    public iq7 d0;
    public ycb d1;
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
    public jr6 m0;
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
    public final int a = yfc.t0;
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
    public boolean y0 = zsb.I.o();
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
        if (((i2 * i3) << 3) <= maxMemory && Math.max(i2, i3) <= 4200 && sja.o() > 0) {
            return;
        }
        options.inScaled = true;
        options.inDensity = options.outWidth;
        options.inTargetDensity = i;
    }

    public static Boolean C(z77 z77Var) {
        TLRPC.Peer peer;
        if (z77Var != null) {
            int i = z77Var.K1;
            TLRPC.Message message = z77Var.k;
            if (message != null) {
                TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-bh3.n(message.peer_id)));
                if ((M0 != null && M0.noforwards) || !ae2.V(M0)) {
                    TLRPC.MessageFwdHeader messageFwdHeader = z77Var.k.fwd_from;
                    if (messageFwdHeader != null && (peer = messageFwdHeader.from_id) != null && (messageFwdHeader.flags & 4) != 0) {
                        long n = bh3.n(peer);
                        TLRPC.Chat M02 = fg7.s1(i).M0(Long.valueOf(-n));
                        if (n < 0 && ((M02 == null || !M02.noforwards) && ae2.V(M02))) {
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

    public static zcb a(dm2 dm2Var, ArrayList arrayList) {
        zcb zcbVar = new zcb();
        zcbVar.S = dm2Var;
        zcbVar.T = arrayList;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zcb zcbVar2 = (zcb) obj;
            if (zcbVar2.K) {
                zcbVar.K = true;
                zcbVar2.V = 0.0f;
                zcbVar2.W = Math.min(1.0f, 59000.0f / ((float) zcbVar2.h0));
            }
        }
        if (zcbVar.K) {
            zcbVar.k0 = 720;
            zcbVar.l0 = 1280;
            zcbVar.i0 = 720;
            zcbVar.j0 = 1280;
        } else {
            zcbVar.k0 = 1080;
            zcbVar.l0 = 1920;
            zcbVar.i0 = 1080;
            zcbVar.j0 = 1920;
        }
        zcbVar.z();
        return zcbVar;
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

    public static zcb l(rr6 rr6Var) {
        boolean z;
        int i;
        zcb zcbVar = new zcb();
        zcbVar.L = new File(rr6Var.I);
        zcbVar.Q = rr6Var.J;
        zcbVar.R = rr6Var.K;
        if (!rr6Var.d() && rr6Var.b) {
            z = true;
        } else {
            z = false;
        }
        zcbVar.K = z;
        zcbVar.N = rr6Var.c;
        long j = rr6Var.E * 1000;
        zcbVar.h0 = j;
        zcbVar.Z = 0.0f;
        zcbVar.a0 = Math.min(1.0f, 59000.0f / ((float) j));
        if (zcbVar.K && zcbVar.N == null) {
            zcbVar.N = "vthumb://" + rr6Var.C;
        }
        zcbVar.A0 = rr6Var.T;
        zcbVar.B0 = rr6Var.U;
        zcbVar.h(zcbVar.L.getAbsolutePath());
        int i2 = rr6Var.F;
        if (i2 > 0 && (i = rr6Var.G) > 0) {
            zcbVar.k0 = i2;
            zcbVar.l0 = i;
        }
        zcbVar.z();
        return zcbVar;
    }

    public static zcb m(File file, int i) {
        zcb zcbVar = new zcb();
        zcbVar.L = file;
        zcbVar.M = true;
        zcbVar.Q = i;
        zcbVar.R = 0;
        zcbVar.K = false;
        if (file != null) {
            zcbVar.h(file.getAbsolutePath());
        }
        zcbVar.z();
        return zcbVar;
    }

    public static zcb n(File file, TL_stories.StoryItem storyItem) {
        zcb zcbVar = new zcb();
        zcbVar.g = true;
        zcbVar.f = storyItem.id;
        zcbVar.L = file;
        zcbVar.M = false;
        zcbVar.k0 = 720;
        zcbVar.l0 = 1280;
        TLRPC.MessageMedia messageMedia = storyItem.media;
        boolean z = messageMedia instanceof TLRPC.TL_messageMediaPhoto;
        int i = zcbVar.a;
        if (z) {
            zcbVar.K = false;
            if (file != null) {
                zcbVar.h(file.getAbsolutePath());
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            zcbVar.K = true;
            TLRPC.Document document = messageMedia.document;
            if (document != null && document.attributes != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= storyItem.media.document.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i2);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                        zcbVar.k0 = documentAttribute.w;
                        zcbVar.l0 = documentAttribute.h;
                        zcbVar.i = documentAttribute.duration;
                        break;
                    }
                    i2++;
                }
            }
            TLRPC.Document document2 = storyItem.media.document;
            if (document2 != null) {
                String str = storyItem.firstFramePath;
                if (str != null) {
                    zcbVar.N = str;
                } else if (document2.thumbs != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= storyItem.media.document.thumbs.size()) {
                            break;
                        }
                        TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i3);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            zcbVar.O = hq5.B(null, photoSize.bytes);
                            break;
                        }
                        ud4.H(i);
                        File L = ud4.L(photoSize, null, true, true);
                        if (L != null && L.exists()) {
                            zcbVar.N = L.getAbsolutePath();
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        ArrayList arrayList = zcbVar.F0;
        arrayList.clear();
        ArrayList<TLRPC.PrivacyRule> arrayList2 = storyItem.privacy;
        fg7 s1 = fg7.s1(i);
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
        zcbVar.I0 = storyItem.expire_date - storyItem.date;
        try {
            CharSequence m = yw3.m(new SpannableString(storyItem.caption), zsb.o2.getFontMetricsInt(), true, null, 0);
            z77.b(m, storyItem.entities, true, false, true, false, 0);
            zcbVar.C0 = z77.A5(m, storyItem.entities, zsb.o2.getFontMetricsInt(), false);
        } catch (Exception unused) {
        }
        zcbVar.z();
        zcbVar.e(storyItem);
        zcbVar.m = storyItem.media_areas;
        zcbVar.v0 = fg7.s1(i).j1(storyItem.dialogId);
        return zcbVar;
    }

    public static zcb o(File file, String str, long j) {
        zcb zcbVar = new zcb();
        zcbVar.c1 = true;
        zcbVar.L = file;
        zcbVar.M = true;
        zcbVar.Q = 0;
        zcbVar.R = 0;
        zcbVar.K = true;
        zcbVar.h0 = j;
        zcbVar.N = str;
        zcbVar.Z = 0.0f;
        zcbVar.a0 = Math.min(1.0f, 59500.0f / ((float) j));
        return zcbVar;
    }

    public static long p(z77 z77Var) {
        Boolean C = C(z77Var);
        if (C == null) {
            return 0L;
        }
        if (C.booleanValue()) {
            return bh3.n(z77Var.k.fwd_from.from_id);
        }
        return z77.B0(z77Var.k);
    }

    public static Bitmap q(xcb xcbVar, int i, int i2, int i3, boolean z) {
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
        xcbVar.h(options);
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
            return xcbVar.h(options);
        }
        if (z && z2 && sja.o() >= 1) {
            Bitmap h = xcbVar.h(options);
            float max = Math.max(i5 / h.getWidth(), i4 / h.getHeight());
            Bitmap createBitmap = Bitmap.createBitmap((int) (h.getWidth() * max), (int) (h.getHeight() * max), Bitmap.Config.ARGB_8888);
            Utilities.y(h, createBitmap);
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
        return xcbVar.h(options);
    }

    public static boolean u(TLRPC.Document document, String str) {
        long j;
        if (document != null) {
            if (!"video/webm".equals(document.mime_type) && !"video/mp4".equals(document.mime_type)) {
                if (z77.K2(document, true)) {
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
        tL_fileLocationToBeDeprecated.local_id = sja.p();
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
        ud4.H(i);
        return ud4.L(tL_videoSize_layer127, str, true, true);
    }

    public static zcb x(ArrayList arrayList) {
        z77 z77Var;
        int i;
        zcb zcbVar = new zcb();
        zcbVar.u = true;
        zcbVar.v = arrayList;
        zcbVar.i0 = 1080;
        zcbVar.j0 = 1920;
        zcbVar.z0 = p((z77) arrayList.get(0));
        njc njcVar = new njc();
        njcVar.a = (byte) 6;
        njcVar.c = 0.5f;
        njcVar.d = 0.5f;
        ArrayList arrayList2 = new ArrayList();
        zcbVar.T0 = arrayList2;
        arrayList2.add(njcVar);
        if (arrayList.size() == 1 && (z77Var = (z77) arrayList.get(0)) != null && ((i = z77Var.D) == 8 || i == 3 || i == 5)) {
            TLRPC.Message message = z77Var.k;
            if (message != null && message.attachPath != null) {
                zcbVar.L = new File(z77Var.k.attachPath);
            }
            File file = zcbVar.L;
            if (file == null || !file.exists()) {
                ud4.H(zcbVar.a);
                zcbVar.L = ud4.O(z77Var.k, false, true);
            }
            File file2 = zcbVar.L;
            if (file2 != null && file2.exists()) {
                zcbVar.K = true;
                zcbVar.M = false;
                long L0 = (long) (z77Var.L0() * 1000.0d);
                zcbVar.h0 = L0;
                zcbVar.Z = 0.0f;
                zcbVar.a0 = Math.min(1.0f, 59500.0f / ((float) L0));
                return zcbVar;
            }
            zcbVar.L = null;
        }
        return zcbVar;
    }

    public final void A() {
        long j;
        if (this.K && !v() && !this.g && !this.n && this.h0 > 69000 && yfc.h(this.a).p()) {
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
        z77 z77Var;
        TLRPC.Message message;
        ArrayList arrayList3 = this.T0;
        if (!this.K && this.y == null && this.o0 == null && ((arrayList = this.v) == null || arrayList.size() != 1 || (z77Var = (z77) this.v.get(0)) == null || (message = z77Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionStarGiftUnique))) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    njc njcVar = (njc) arrayList3.get(i);
                    byte b = njcVar.a;
                    if (b == 0) {
                        if (!u(njcVar.B, njcVar.j)) {
                        }
                    } else {
                        if (b == 1 && (arrayList2 = njcVar.k) != null && !arrayList2.isEmpty()) {
                            for (int i2 = 0; i2 < njcVar.k.size(); i2++) {
                                mjc mjcVar = (mjc) njcVar.k.get(i2);
                                if (!u(mjcVar.document, mjcVar.a)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zcb.b(float, android.graphics.Bitmap):android.graphics.Bitmap");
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
            zd4.g(e, true);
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
                if (document != null && z77.V2(document)) {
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
            this.e1 = ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getAttachedStickers, new mu0(this, storyItem, tL_messages_getAttachedStickers, new ou9(this, (byte) 12), (byte) 26));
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

    public final zcb g() {
        zcb zcbVar = new zcb();
        zcbVar.b = this.b;
        zcbVar.c = this.c;
        zcbVar.d = this.d;
        zcbVar.e = this.e;
        zcbVar.f = this.f;
        zcbVar.g = this.g;
        zcbVar.h = this.h;
        zcbVar.i = this.i;
        zcbVar.j = this.j;
        zcbVar.k = this.k;
        zcbVar.l = this.l;
        zcbVar.m = this.m;
        zcbVar.w = this.w;
        zcbVar.x = this.x;
        zcbVar.y = this.y;
        zcbVar.z = this.z;
        zcbVar.A = this.A;
        zcbVar.B = this.B;
        zcbVar.C = this.C;
        zcbVar.D = this.D;
        zcbVar.E = this.E;
        zcbVar.F = this.F;
        zcbVar.G = this.G;
        zcbVar.H = this.H;
        zcbVar.I = this.I;
        zcbVar.J = this.J;
        zcbVar.K = this.K;
        zcbVar.L = this.L;
        zcbVar.M = this.M;
        boolean z = this.M;
        int i = this.a;
        if (z) {
            File w = w(i, k(this.L));
            zcbVar.L = w;
            gl.F(this.L, w);
        }
        zcbVar.N = this.N;
        zcbVar.Y = this.Y;
        zcbVar.Z = this.Z;
        zcbVar.a0 = this.a0;
        zcbVar.h0 = this.h0;
        zcbVar.k0 = this.k0;
        zcbVar.l0 = this.l0;
        zcbVar.i0 = this.i0;
        zcbVar.j0 = this.j0;
        zcbVar.v0 = this.v0;
        zcbVar.R = this.R;
        zcbVar.n0.set(this.n0);
        zcbVar.A0 = this.A0;
        zcbVar.B0 = this.B0;
        zcbVar.C0 = this.C0;
        zcbVar.D0 = this.D0;
        zcbVar.E0 = this.E0;
        ArrayList arrayList = zcbVar.F0;
        arrayList.clear();
        arrayList.addAll(this.F0);
        zcbVar.G0 = this.G0;
        zcbVar.H0 = this.H0;
        zcbVar.I0 = this.I0;
        zcbVar.M0 = this.M0;
        zcbVar.N0 = this.N0;
        zcbVar.w0 = this.w0;
        File file = this.N0;
        if (file != null && file.exists()) {
            File w2 = w(i, k(this.N0));
            zcbVar.N0 = w2;
            gl.F(this.N0, w2);
        }
        zcbVar.O0 = this.O0;
        File file2 = this.O0;
        if (file2 != null && file2.exists()) {
            File w3 = w(i, k(this.O0));
            zcbVar.O0 = w3;
            gl.F(this.O0, w3);
        }
        zcbVar.P0 = this.P0;
        File file3 = this.P0;
        if (file3 != null && file3.exists()) {
            File w4 = w(i, k(this.P0));
            zcbVar.P0 = w4;
            gl.F(this.P0, w4);
        }
        zcbVar.W0 = this.W0;
        File file4 = this.W0;
        if (file4 != null && file4.exists()) {
            File w5 = w(i, k(this.W0));
            zcbVar.W0 = w5;
            gl.F(this.W0, w5);
        }
        zcbVar.Y0 = this.Y0;
        File file5 = this.Y0;
        if (file5 != null && file5.exists()) {
            File w6 = w(i, k(this.Y0));
            zcbVar.Y0 = w6;
            gl.F(this.Y0, w6);
        }
        zcbVar.Q0 = this.Q0;
        File file6 = this.Q0;
        if (file6 != null && file6.exists()) {
            File w7 = w(i, k(this.Q0));
            zcbVar.Q0 = w7;
            gl.F(this.Q0, w7);
        }
        zcbVar.R0 = this.R0;
        File file7 = this.R0;
        if (file7 != null && file7.exists()) {
            File w8 = w(i, k(this.R0));
            zcbVar.R0 = w8;
            gl.F(this.R0, w8);
        }
        zcbVar.S0 = this.S0;
        zcbVar.T0 = new ArrayList();
        if (this.T0 != null) {
            for (int i2 = 0; i2 < this.T0.size(); i2++) {
                zcbVar.T0.add(((njc) this.T0.get(i2)).a());
            }
        }
        zcbVar.U0 = this.U0;
        zcbVar.V0 = this.V0;
        zcbVar.Z0 = this.Z0;
        File file8 = this.Z0;
        if (file8 != null && file8.exists()) {
            File w9 = w(i, k(this.Z0));
            zcbVar.Z0 = w9;
            gl.F(this.Z0, w9);
        }
        zcbVar.a1 = this.a1;
        zcbVar.b1 = this.b1;
        zcbVar.c1 = this.c1;
        zcbVar.O = this.O;
        zcbVar.n = this.n;
        zcbVar.o = this.o;
        zcbVar.o0 = this.o0;
        zcbVar.s0 = this.s0;
        zcbVar.t0 = this.t0;
        zcbVar.q0 = this.q0;
        zcbVar.p0 = this.p0;
        zcbVar.r0 = this.r0;
        zcbVar.u0 = this.u0;
        zcbVar.b0 = this.b0;
        zcbVar.J0 = this.J0;
        zcbVar.K0 = this.K0;
        zcbVar.L0 = this.L0;
        zcbVar.e0 = this.e0;
        zcbVar.T = this.T;
        zcbVar.S = this.S;
        zcbVar.U = this.U;
        zcbVar.X = this.X;
        zcbVar.P = this.P;
        return zcbVar;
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
                    njc njcVar = (njc) obj;
                    if (njcVar.a == 2 && !TextUtils.isEmpty(njcVar.t)) {
                        try {
                            new File(njcVar.t).delete();
                        } catch (Exception e) {
                            zd4.g(e, true);
                        }
                        njcVar.t = "";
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
                ((zcb) this.T.get(i2)).i(z);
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

    public final void s(phc phcVar) {
        String absolutePath;
        int i;
        String absolutePath2;
        int i2;
        if (!D()) {
            phcVar.a(null);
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
        dxa dxaVar = new dxa(this, absolutePath, iArr, phcVar, (byte) 10);
        if (v()) {
            String[] strArr = new String[this.T.size()];
            for (int i3 = 0; i3 < this.T.size(); i3++) {
                if (((zcb) this.T.get(i3)).L == null) {
                    absolutePath2 = null;
                } else {
                    absolutePath2 = ((zcb) this.T.get(i3)).L.getAbsolutePath();
                }
                strArr[i3] = absolutePath2;
                iArr[i3] = new int[11];
            }
            Utilities.e.c(new mxa((Object) strArr, (Object) iArr, (Object) dxaVar, (byte) 17));
        } else if (this.L == null) {
            dxaVar.run();
        } else {
            Utilities.e.c(new mxa((Object) absolutePath, (Object) iArr, (Object) dxaVar, (byte) 18));
        }
    }

    public final boolean t() {
        if (v()) {
            for (int i = 0; i < this.T.size(); i++) {
                if (((zcb) this.T.get(i)).K) {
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
                    int[] b = woe.b(bitmap, true);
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
                int[] b2 = woe.b(bitmap2, true);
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
        matrix.postTranslate(m00.c(f3, f4, this.i0, 2.0f), m00.c(i2, f4, this.j0, 2.0f));
    }
}
