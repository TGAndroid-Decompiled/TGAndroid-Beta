package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.util.LongSparseArray;
import java.io.File;
import java.net.URLEncoder;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.LaunchActivity;
public class z77 {
    public static CharSequence[] A3;
    public static SpannableStringBuilder B3;
    public static SpannableStringBuilder C3;
    public static Pattern v3;
    public static Pattern w3;
    public static Pattern x3;
    public static final String[] y3 = {" vs. ", " vs ", " versus ", " ft. ", " ft ", " featuring ", " feat. ", " feat ", " presents ", " pres. ", " pres ", " and ", " & ", " . "};
    public static Pattern z3;
    public CharSequence A;
    public ds6 A0;
    public boolean A1;
    public trc A2;
    public SpannableString B;
    public boolean B0;
    public ArrayList B1;
    public boolean B2;
    public z77 C;
    public boolean C0;
    public String C1;
    public ArrayList C2;
    public int D;
    public String D0;
    public mfc D1;
    public boolean D2;
    public long E;
    public boolean E0;
    public TLRPC.TL_document E1;
    public boolean E2;
    public long F;
    public StringBuilder F0;
    public ArrayList F1;
    public boolean F2;
    public String G;
    public boolean G0;
    public String G1;
    public boolean G2;
    public boolean H;
    public long H0;
    public final ijb H1;
    public boolean H2;
    public boolean I;
    public boolean I0;
    public BitmapDrawable I1;
    public boolean I2;
    public boolean J;
    public long J0;
    public Bitmap J1;
    public boolean J2;
    public boolean K;
    public HashSet K0;
    public final int K1;
    public boolean K2;
    public boolean L;
    public boolean L0;
    public final snb L1;
    public boolean L2;
    public boolean M;
    public boolean M0;
    public boolean M1;
    public boolean M2;
    public boolean N;
    public boolean N0;
    public v77 N1;
    public boolean N2;
    public boolean O;
    public boolean O0;
    public boolean O1;
    public TLRPC.TL_textWithEntities O2;
    public boolean P;
    public boolean P0;
    public int P1;
    public boolean P2;
    public boolean Q;
    public boolean Q0;
    public int Q1;
    public boolean Q2;
    public boolean R;
    public byte[] R0;
    public int R1;
    public boolean R2;
    public byte S;
    public String S0;
    public boolean S1;
    public boolean S2;
    public long T;
    public String T0;
    public int T1;
    public boolean T2;
    public na2 U;
    public boolean U0;
    public float U1;
    public boolean U2;
    public final int V;
    public TLRPC.Photo V0;
    public boolean V1;
    public boolean V2;
    public final String W;
    public String W0;
    public int W1;
    public boolean W2;
    public final int X;
    public String X0;
    public float X1;
    public Boolean X2;
    public final String Y;
    public String Y0;
    public boolean Y1;
    public boolean Y2;
    public boolean Z;
    public dnc Z0;
    public boolean Z1;
    public byte Z2;
    public byte a;
    public boolean a0;
    public mfc a1;
    public StringBuilder a2;
    public byte a3;
    public final String b;
    public float b0;
    public boolean b1;
    public ArrayList b2;
    public byte b3;
    public String c;
    public float c0;
    public boolean c1;
    public boolean c2;
    public Integer c3;
    public long d;
    public int d0;
    public boolean d1;
    public CharSequence d2;
    public Boolean d3;
    public long e;
    public long e0;
    public int e1;
    public int e2;
    public SpannableString e3;
    public final boolean f;
    public long f0;
    public long f1;
    public tq5 f2;
    public SpannableString f3;
    public final boolean g;
    public float g0;
    public gnc g1;
    public tq5 g2;
    public Integer g3;
    public Boolean h;
    public float h0;
    public boolean h1;
    public boolean h2;
    public st9 h3;
    public final boolean i;
    public int i0;
    public boolean i1;
    public bnc i2;
    public tad i3;
    public f8b j;
    public int j0;
    public fyb j1;
    public final Drawable[] j2;
    public int j3;
    public fac k;
    public double k0;
    public boolean k1;
    public final boolean k2;
    public edd k3;
    public final e0d l;
    public boolean l0;
    public boolean l1;
    public final boolean l2;
    public boolean l3;
    public s8b m;
    public boolean m0;
    public int m1;
    public boolean m2;
    public Boolean m3;
    public TLRPC.Document n;
    public TLObject n0;
    public boolean n1;
    public Drawable n2;
    public ArrayList n3;
    public Long o;
    public TLRPC.Photo o0;
    public boolean o1;
    public boolean o2;
    public TLRPC.Document o3;
    public boolean p;
    public ArrayList p0;
    public boolean p1;
    public boolean p2;
    public aof p3;
    public boolean q;
    public ArrayList q0;
    public boolean q1;
    public final int q2;
    public aof q3;
    public boolean r;
    public bmf r0;
    public boolean r1;
    public pe r2;
    public aof r3;
    public dbd s;
    public ArrayList s0;
    public boolean s1;
    public byte[] s2;
    public boolean s3;
    public boolean t;
    public boolean t0;
    public boolean t1;
    public boolean t2;
    public Integer t3;
    public String u;
    public boolean u0;
    public boolean u1;
    public Boolean u2;
    public Float u3;
    public CharSequence v;
    public boolean v0;
    public boolean v1;
    public int v2;
    public CharSequence w;
    public long w0;
    public boolean w1;
    public int w2;
    public SpannableStringBuilder x;
    public int x0;
    public ArrayList x1;
    public boolean x2;
    public CharSequence y;
    public boolean y0;
    public CharSequence y1;
    public float y2;
    public CharSequence z;
    public boolean z0;
    public ArrayList z1;
    public fp9 z2;

    public z77(int r38, defpackage.snb r39, java.util.ArrayList r40, java.util.HashMap r41, defpackage.iqb r42, int[] r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.<init>(int, snb, java.util.ArrayList, java.util.HashMap, iqb, int[], boolean):void");
    }

    public static boolean A(hgc hgcVar) {
        apc apcVar = hgcVar.results;
        if (apcVar != null && !apcVar.results.isEmpty()) {
            soc socVar = hgcVar.poll;
            if (socVar.public_voters) {
                if (!socVar.closed && !socVar.creator) {
                    if (k5(hgcVar) && !hgcVar.poll.hide_results_until_close) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public static String A1(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                jvb jvbVar = document.attributes.get(i);
                if ((jvbVar instanceof TLRPC.TL_documentAttributeAudio) && !jvbVar.voice) {
                    String str = jvbVar.performer;
                    if (TextUtils.isEmpty(str)) {
                        return rf6.M0(2131753854, null);
                    }
                    return str;
                }
            }
        }
        return rf6.M0(2131753854, null);
    }

    public static boolean A3(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            jvb jvbVar = document.attributes.get(i);
            if (jvbVar instanceof lvb) {
                return ((lvb) jvbVar).free;
            }
        }
        return false;
    }

    public static int C0(kgc kgcVar) {
        q1d q1dVar = kgcVar.todo;
        if (q1dVar == null || q1dVar.list == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < kgcVar.completions.size(); i2++) {
            m1d m1dVar = kgcVar.completions.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 >= kgcVar.todo.list.size()) {
                    break;
                } else if (kgcVar.todo.list.get(i3).id == m1dVar.id) {
                    i++;
                    break;
                } else {
                    i3++;
                }
            }
        }
        return i;
    }

    public static String C1(TLRPC.Document document) {
        if (document == null) {
            return rf6.M0(2131753853, null);
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            jvb jvbVar = document.attributes.get(i);
            if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                String str = jvbVar.title;
                if (str != null && !str.isEmpty()) {
                    return str;
                }
                String D = le4.D(document);
                if (TextUtils.isEmpty(D)) {
                    return rf6.M0(2131753853, null);
                }
                return D;
            }
        }
        String D2 = le4.D(document);
        if (!TextUtils.isEmpty(D2)) {
            return D2;
        }
        return rf6.M0(2131753853, null);
    }

    public static boolean E(hgc hgcVar) {
        apc apcVar = hgcVar.results;
        if (apcVar != null && !apcVar.results.isEmpty() && !hgcVar.poll.revoting_disabled) {
            int size = hgcVar.results.results.size();
            for (int i = 0; i < size; i++) {
                if (hgcVar.results.results.get(i).chosen) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long E0(fac facVar) {
        bnc bncVar;
        long j = facVar.dialog_id;
        if (j == 0 && (bncVar = facVar.peer_id) != null) {
            long j2 = bncVar.chat_id;
            if (j2 != 0) {
                long j3 = -j2;
                facVar.dialog_id = j3;
                return j3;
            }
            long j4 = bncVar.channel_id;
            if (j4 != 0) {
                long j5 = -j4;
                facVar.dialog_id = j5;
                return j5;
            }
            bnc bncVar2 = facVar.from_id;
            if (bncVar2 != null && !facVar.out && facVar.guestchat_via_from == null) {
                long j6 = bncVar2.user_id;
                facVar.dialog_id = j6;
                return j6;
            }
            long j7 = bncVar.user_id;
            facVar.dialog_id = j7;
            return j7;
        }
        return j;
    }

    public static boolean F3(o6g o6gVar) {
        if (o6gVar != null) {
            if (!o6gVar.e.equals("image/gif")) {
                if ("video/mp4".equals(o6gVar.e)) {
                    int i = 0;
                    int i2 = 0;
                    for (int i3 = 0; i3 < o6gVar.c.size(); i3++) {
                        jvb jvbVar = (jvb) o6gVar.c.get(i3);
                        if (!(jvbVar instanceof kvb) && (jvbVar instanceof qvb)) {
                            i = jvbVar.w;
                            i2 = jvbVar.h;
                        }
                    }
                    if (i <= 1280 && i2 <= 1280) {
                        return true;
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static CharSequence G() {
        if (C3 == null) {
            C3 = new SpannableStringBuilder("c");
            fn2 fn2Var = new fn2(2131232174, 0);
            fn2Var.L = 0.7f;
            fn2Var.M = 0.7f;
            C3.setSpan(fn2Var, 0, 1, 33);
        }
        return C3;
    }

    public static long G1(bnc bncVar) {
        long j;
        if (bncVar == null) {
            return 0L;
        }
        if (bncVar instanceof unc) {
            j = bncVar.chat_id;
        } else if (bncVar instanceof snc) {
            j = bncVar.channel_id;
        } else {
            return bncVar.user_id;
        }
        return -j;
    }

    public static boolean G3(TLRPC.Document document, boolean z) {
        String str;
        if (document != null && (str = document.mime_type) != null) {
            if ((str.equals("image/gif") && !z) || a4(document)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void G5(fac facVar) {
        bnc bncVar = facVar.from_id;
        if (bncVar == null) {
            facVar.flags &= -257;
        }
        if (bncVar == null) {
            facVar.flags &= -5;
        }
        if (facVar.reply_to == null) {
            facVar.flags &= -9;
        }
        if (facVar.media == null) {
            facVar.flags &= -513;
        }
        if (facVar.reply_markup == null) {
            facVar.flags &= -65;
        }
        if (facVar.replies == null) {
            facVar.flags &= -8388609;
        }
        if (facVar.reactions == null) {
            facVar.flags &= -1048577;
        }
    }

    public static TLRPC.Photo H1(fac facVar) {
        trc trcVar;
        if (facVar != null && (trcVar = facVar.rich_message) != null) {
            return X(trcVar, qbi.b(trcVar.blocks));
        }
        if (s1(facVar) instanceof ogc) {
            return s1(facVar).webpage.photo;
        }
        if (s1(facVar) != null) {
            return s1(facVar).photo;
        }
        return null;
    }

    public static boolean H3(fac facVar) {
        boolean z;
        if (s1(facVar) instanceof ogc) {
            return G3(s1(facVar).webpage.document, false);
        }
        if (s1(facVar) != null) {
            TLRPC.Document document = s1(facVar).document;
            if (facVar.grouped_id != 0) {
                z = true;
            } else {
                z = false;
            }
            if (G3(document, z)) {
                return true;
            }
        }
        return false;
    }

    public static boolean H4(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof pvb) {
                    if (!"image/webp".equals(document.mime_type) && !"video/webm".equals(document.mime_type)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean I4(TLRPC.Document document) {
        q6c q6cVar;
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                jvb jvbVar = document.attributes.get(i);
                if ((jvbVar instanceof pvb) && (q6cVar = jvbVar.stickerset) != null && !(q6cVar instanceof z6c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence I5(int i, long j) {
        CharSequence w2;
        if (j >= 0) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
            if (b2 != null) {
                return pm.E2(iif.r(b2));
            }
            return "";
        }
        iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            if (gd2.V(O0)) {
                w2 = G();
            } else {
                w2 = w2();
            }
            return new SpannableStringBuilder(w2).append((CharSequence) " ").append((CharSequence) pm.E2(O0.title));
        }
        return "";
    }

    public static TLRPC.Document J0(fac facVar) {
        mfc mfcVar;
        TLRPC.Document document;
        trc trcVar;
        if (facVar != null && (trcVar = facVar.rich_message) != null) {
            return b0(trcVar, qbi.b(trcVar.blocks));
        }
        if (s1(facVar) instanceof ogc) {
            return s1(facVar).webpage.document;
        }
        if (s1(facVar) instanceof wfc) {
            return s1(facVar).game.document;
        }
        if (s1(facVar) instanceof jgc) {
            e0d e0dVar = ((jgc) s1(facVar)).storyItem;
            if (e0dVar != null && (mfcVar = e0dVar.media) != null && (document = mfcVar.document) != null) {
                return document;
            }
        } else if (s1(facVar) instanceof egc) {
            egc egcVar = (egc) s1(facVar);
            if (egcVar.extended_media.size() == 1 && (egcVar.extended_media.get(0) instanceof hfc)) {
                return ((hfc) egcVar.extended_media.get(0)).media.document;
            }
        }
        if (s1(facVar) != null) {
            return s1(facVar).document;
        }
        return null;
    }

    public static uoc J1(hgc hgcVar, byte[] bArr) {
        apc apcVar = hgcVar.results;
        if (apcVar != null && !apcVar.results.isEmpty()) {
            int size = hgcVar.results.results.size();
            for (int i = 0; i < size; i++) {
                uoc uocVar = hgcVar.results.results.get(i);
                if (Arrays.equals(uocVar.option, bArr)) {
                    return uocVar;
                }
            }
            return null;
        }
        return null;
    }

    public static boolean J4(fac facVar) {
        if (s1(facVar) != null && H4(s1(facVar).document)) {
            return true;
        }
        return false;
    }

    public static CharSequence J5(int i, bnc bncVar, boolean z) {
        iqb O0;
        CharSequence w2;
        CharSequence w22;
        if (bncVar instanceof wnc) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(bncVar.user_id));
            if (b2 != null) {
                if (z) {
                    return new SpannableStringBuilder(x6()).append((CharSequence) " ").append((CharSequence) iif.r(b2));
                }
                return iif.r(b2);
            }
            return "";
        } else if (bncVar instanceof unc) {
            iqb O02 = gg7.w1(i).O0(Long.valueOf(bncVar.chat_id));
            if (O02 != null) {
                if (z) {
                    if (gd2.V(O02)) {
                        w22 = G();
                    } else {
                        w22 = w2();
                    }
                    return new SpannableStringBuilder(w22).append((CharSequence) " ").append((CharSequence) O02.title);
                }
                return O02.title;
            }
            return "";
        } else if ((bncVar instanceof snc) && (O0 = gg7.w1(i).O0(Long.valueOf(bncVar.channel_id))) != null) {
            if (z) {
                if (gd2.V(O0)) {
                    w2 = G();
                } else {
                    w2 = w2();
                }
                return new SpannableStringBuilder(w2).append((CharSequence) " ").append((CharSequence) O0.title);
            }
            return O0.title;
        } else {
            return "";
        }
    }

    public static double K0(TLRPC.Document document) {
        if (document == null) {
            return 0.0d;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            jvb jvbVar = document.attributes.get(i);
            if (jvbVar instanceof qvb) {
                return jvbVar.duration;
            }
            if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                return jvbVar.duration;
            }
        }
        return 0.0d;
    }

    public static dbd K1(TLRPC.Document document) {
        if (document != null && document.thumbs != null) {
            for (int i = 0; i < document.video_thumbs.size(); i++) {
                if ("f".equals(document.video_thumbs.get(i).type)) {
                    return document.video_thumbs.get(i);
                }
            }
        }
        return null;
    }

    public static boolean K2(fac facVar) {
        if (facVar != null && facVar.transcribed && !TextUtils.isEmpty(facVar.message)) {
            if (f5(facVar) || w4(facVar)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean K5(h4c h4cVar, h4c h4cVar2) {
        if (h4cVar == null) {
            if (h4cVar2 == null) {
                return true;
            }
        } else if (h4cVar2 != null) {
            if ((h4cVar instanceof n4c) && (h4cVar2 instanceof n4c)) {
                if (h4cVar.chat_id != h4cVar2.chat_id) {
                    return false;
                }
                return true;
            } else if ((h4cVar instanceof j4c) && (h4cVar2 instanceof j4c)) {
                if (h4cVar.channel_id != h4cVar2.channel_id) {
                    return false;
                }
                return true;
            } else if ((h4cVar instanceof r4c) && (h4cVar2 instanceof r4c)) {
                if (h4cVar.user_id != h4cVar2.user_id) {
                    return false;
                }
                return true;
            } else if (!(h4cVar instanceof q4c) || !(h4cVar2 instanceof q4c)) {
                return false;
            } else {
                return true;
            }
        }
        return false;
    }

    public static boolean L5(bnc bncVar, bnc bncVar2) {
        if (bncVar == null) {
            if (bncVar2 == null) {
                return true;
            }
        } else if (bncVar2 != null) {
            if ((bncVar instanceof unc) && (bncVar2 instanceof unc)) {
                if (bncVar.chat_id == bncVar2.chat_id) {
                    return true;
                }
                return false;
            } else if ((bncVar instanceof snc) && (bncVar2 instanceof snc)) {
                if (bncVar.channel_id == bncVar2.channel_id) {
                    return true;
                }
                return false;
            } else if ((bncVar instanceof wnc) && (bncVar2 instanceof wnc) && bncVar.user_id == bncVar2.user_id) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public static SpannableStringBuilder M(boolean z) {
        String str;
        int i;
        if (z) {
            str = "✅";
            i = 2131231560;
        } else {
            str = "☑️";
            i = 2131231559;
        }
        return j6(i, str);
    }

    public static int M1(int i, fac facVar) {
        b69 d;
        if (facVar == null) {
            return 0;
        }
        if ((facVar.flags & 1073741824) != 0) {
            return facVar.quick_reply_shortcut_id;
        }
        i5c i5cVar = facVar.quick_reply_shortcut;
        if (i5cVar instanceof k5c) {
            return ((k5c) i5cVar).shortcut_id;
        }
        String O1 = O1(facVar);
        if (O1 == null || (d = c69.f(i).d(O1)) == null) {
            return 0;
        }
        return d.a;
    }

    public static boolean N(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() >= 2 && charSequence.length() <= 20480) {
            int length = charSequence.length();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            char c = 0;
            while (i < length) {
                char charAt = charSequence.charAt(i);
                if (charAt >= '0' && charAt <= '9') {
                    i2++;
                    if (i2 >= 6) {
                        return true;
                    }
                    i3 = 0;
                    i4 = 0;
                } else if (charAt == ' ' || i2 <= 0) {
                    i2 = 0;
                }
                if ((charAt != '@' && charAt != '#' && charAt != '/' && charAt != '$') || i != 0) {
                    if (i != 0) {
                        int i5 = i - 1;
                        if (charSequence.charAt(i5) != ' ') {
                            if (charSequence.charAt(i5) == '\n') {
                            }
                        }
                    }
                    if (charAt == ':') {
                        if (i3 == 0) {
                            i3 = 1;
                        }
                        i3 = 0;
                    } else if (charAt == '/') {
                        if (i3 == 2) {
                            return true;
                        }
                        if (i3 == 1) {
                            i3++;
                        }
                        i3 = 0;
                    } else {
                        if (charAt == '.') {
                            if (i4 == 0 && c != ' ') {
                                i4++;
                            }
                        } else if (charAt != ' ' && c == '.' && i4 == 1) {
                            return true;
                        }
                        i4 = 0;
                    }
                    i++;
                    c = charAt;
                }
                return true;
            }
        }
        return false;
    }

    public static dbd N0(TLRPC.Document document) {
        if (document != null && !document.video_thumbs.isEmpty()) {
            return document.video_thumbs.get(0);
        }
        return null;
    }

    public static int N1(fac facVar) {
        if (facVar == null) {
            return 0;
        }
        if ((facVar.flags & 1073741824) != 0) {
            return facVar.quick_reply_shortcut_id;
        }
        i5c i5cVar = facVar.quick_reply_shortcut;
        if (!(i5cVar instanceof k5c)) {
            return 0;
        }
        return ((k5c) i5cVar).shortcut_id;
    }

    public static TLRPC.TL_textWithEntities N5(TLRPC.TL_textWithEntities tL_textWithEntities) {
        if (tL_textWithEntities == null) {
            return null;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
        tL_textWithEntities2.text = tL_textWithEntities.text;
        for (int i = 0; i < tL_textWithEntities.entities.size(); i++) {
            fec fecVar = tL_textWithEntities.entities.get(i);
            if (!(fecVar instanceof ffc) && !(fecVar instanceof bfc)) {
                tL_textWithEntities2.entities.add(fecVar);
            }
        }
        return tL_textWithEntities2;
    }

    public static TLRPC.Document O0(tcd tcdVar, long j) {
        if (tcdVar.cached_page != null) {
            TLRPC.Document document = tcdVar.document;
            if (document != null && document.id == j) {
                return document;
            }
            for (int i = 0; i < tcdVar.cached_page.documents.size(); i++) {
                TLRPC.Document document2 = tcdVar.cached_page.documents.get(i);
                if (document2.id == j) {
                    return document2;
                }
            }
            return null;
        }
        return null;
    }

    public static String O1(fac facVar) {
        if (facVar == null) {
            return null;
        }
        i5c i5cVar = facVar.quick_reply_shortcut;
        if (!(i5cVar instanceof j5c)) {
            return null;
        }
        return ((j5c) i5cVar).shortcut;
    }

    public static boolean O4(z77 z77Var) {
        if (z77Var != null) {
            fac facVar = z77Var.k;
            if ((facVar instanceof whc) && (((whc) facVar).action instanceof hbc)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void O5(CharSequence charSequence) {
        URLSpan[] uRLSpanArr;
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (URLSpan uRLSpan : (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class)) {
                if (!(uRLSpan instanceof tq4)) {
                    spannable.removeSpan(uRLSpan);
                }
            }
        }
    }

    public static boolean P4(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        o1(document);
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            jvb jvbVar = document.attributes.get(i);
            if (jvbVar instanceof lvb) {
                q6c q6cVar = jvbVar.stickerset;
                if ((q6cVar instanceof a7c) && q6cVar.id == 1269403972611866647L) {
                    return true;
                }
                return ((lvb) jvbVar).text_color;
            }
        }
        return false;
    }

    public static Spannable Q5(CharSequence charSequence, ArrayList arrayList, Paint.FontMetricsInt fontMetricsInt, boolean z) {
        return R5(charSequence, arrayList, fontMetricsInt, z, 1.2f, 0);
    }

    public static boolean R4(z77 z77Var) {
        fac facVar;
        if (z77Var == null || (facVar = z77Var.k) == null) {
            return false;
        }
        gac gacVar = facVar.action;
        if (!(gacVar instanceof zdc) && !(gacVar instanceof aec)) {
            return false;
        }
        return true;
    }

    public static Spannable R5(CharSequence charSequence, ArrayList arrayList, Paint.FontMetricsInt fontMetricsInt, boolean z, float f, int i) {
        Spannable spannableString;
        int i2;
        tx3 tx3Var;
        pn pnVar;
        tx3 tx3Var2;
        tx3 tx3Var3 = null;
        if (charSequence == null) {
            return null;
        }
        if (charSequence instanceof Spannable) {
            spannableString = (Spannable) charSequence;
        } else {
            spannableString = new SpannableString(charSequence);
        }
        if (arrayList != null) {
            if (oia.o() >= 2) {
                i2 = 100;
            } else {
                i2 = 50;
            }
            int i3 = i2 - i;
            tx3[] tx3VarArr = (tx3[]) spannableString.getSpans(0, spannableString.length(), tx3.class);
            int i4 = 0;
            while (i4 < arrayList.size() && i3 > 0) {
                fec fecVar = (fec) arrayList.get(i4);
                if (fecVar instanceof nec) {
                    nec necVar = (nec) fecVar;
                    int i5 = 0;
                    while (i5 < tx3VarArr.length) {
                        tx3 tx3Var4 = tx3VarArr[i5];
                        if (tx3Var4 != null) {
                            int spanStart = spannableString.getSpanStart(tx3Var4);
                            int spanEnd = spannableString.getSpanEnd(tx3Var4);
                            int i6 = necVar.offset;
                            tx3Var2 = tx3Var3;
                            if (pm.D1(i6, necVar.length + i6, spanStart, spanEnd)) {
                                spannableString.removeSpan(tx3Var4);
                                tx3VarArr[i5] = tx3Var2;
                            }
                        } else {
                            tx3Var2 = tx3Var3;
                        }
                        i5++;
                        tx3Var3 = tx3Var2;
                    }
                    tx3Var = tx3Var3;
                    if (fecVar.offset + fecVar.length <= spannableString.length()) {
                        int i7 = fecVar.offset;
                        pn[] pnVarArr = (pn[]) spannableString.getSpans(i7, fecVar.length + i7, pn.class);
                        if (pnVarArr != null && pnVarArr.length > 0) {
                            for (pn pnVar2 : pnVarArr) {
                                spannableString.removeSpan(pnVar2);
                            }
                        }
                        if (necVar.document != null) {
                            pnVar = new pn(necVar.document, f, fontMetricsInt);
                        } else {
                            pnVar = new pn(necVar.document_id, f, fontMetricsInt);
                        }
                        pnVar.top = z;
                        int i8 = fecVar.offset;
                        spannableString.setSpan(pnVar, i8, fecVar.length + i8, 33);
                        i3--;
                    }
                } else {
                    tx3Var = tx3Var3;
                }
                i4++;
                tx3Var3 = tx3Var;
            }
        }
        return spannableString;
    }

    public static void S(Spanned spanned, ArrayList arrayList) {
        boolean z;
        boolean z2;
        String str;
        boolean z4;
        boolean z5;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        TreeSet treeSet = new TreeSet();
        HashMap hashMap = new HashMap();
        Object[] objArr = (p69[]) spanned.getSpans(0, spanned.length(), p69.class);
        int i6 = 0;
        while (true) {
            int i7 = 1;
            if (i6 >= objArr.length) {
                break;
            }
            p69 p69Var = objArr[i6];
            p69Var.a.b = false;
            int spanStart = spanned.getSpanStart(p69Var);
            int spanEnd = spanned.getSpanEnd(objArr[i6]);
            treeSet.add(Integer.valueOf(spanStart));
            Integer valueOf = Integer.valueOf(spanStart);
            if (hashMap.containsKey(Integer.valueOf(spanStart))) {
                i4 = ((Integer) hashMap.get(Integer.valueOf(spanStart))).intValue();
            } else {
                i4 = 0;
            }
            if (objArr[i6].a.e) {
                i7 = 16;
            }
            hashMap.put(valueOf, Integer.valueOf(i4 | i7));
            treeSet.add(Integer.valueOf(spanEnd));
            Integer valueOf2 = Integer.valueOf(spanEnd);
            if (hashMap.containsKey(Integer.valueOf(spanEnd))) {
                i5 = ((Integer) hashMap.get(Integer.valueOf(spanEnd))).intValue();
            } else {
                i5 = 0;
            }
            hashMap.put(valueOf2, Integer.valueOf(i5 | 2));
            i6++;
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int intValue = num.intValue();
            if (intValue >= 0 && intValue < spanned.length() && hashMap.containsKey(num)) {
                int intValue2 = ((Integer) hashMap.get(num)).intValue();
                if ((intValue2 & 17) != 0 && (intValue2 & 2) != 0 && spanned.charAt(intValue) != '\n' && (intValue - 1 <= 0 || spanned.charAt(i3) != '\n')) {
                    it.remove();
                    hashMap.remove(num);
                }
            }
        }
        Object[] objArr2 = (qk2[]) spanned.getSpans(0, spanned.length(), qk2.class);
        for (int i8 = 0; i8 < objArr2.length; i8++) {
            int spanStart2 = spanned.getSpanStart(objArr2[i8]);
            int spanEnd2 = spanned.getSpanEnd(objArr2[i8]);
            treeSet.add(Integer.valueOf(spanStart2));
            Integer valueOf3 = Integer.valueOf(spanStart2);
            if (hashMap.containsKey(Integer.valueOf(spanStart2))) {
                i = ((Integer) hashMap.get(Integer.valueOf(spanStart2))).intValue();
            } else {
                i = 0;
            }
            hashMap.put(valueOf3, Integer.valueOf(i | 4));
            treeSet.add(Integer.valueOf(spanEnd2));
            Integer valueOf4 = Integer.valueOf(spanEnd2);
            if (hashMap.containsKey(Integer.valueOf(spanEnd2))) {
                i2 = ((Integer) hashMap.get(Integer.valueOf(spanEnd2))).intValue();
            } else {
                i2 = 0;
            }
            hashMap.put(valueOf4, Integer.valueOf(i2 | 8));
        }
        Iterator it2 = treeSet.iterator();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        boolean z6 = false;
        int i12 = 0;
        while (it2.hasNext()) {
            Integer num2 = (Integer) it2.next();
            int intValue3 = num2.intValue();
            int intValue4 = ((Integer) hashMap.get(num2)).intValue();
            if (i11 != intValue3) {
                int i13 = intValue3 - 1;
                if (i13 >= 0 && i13 < spanned.length() && spanned.charAt(i13) == '\n') {
                    intValue3--;
                }
                int i14 = intValue3;
                if ((intValue4 & 8) != 0 && i10 < objArr2.length) {
                    str = objArr2[i10].a;
                    i10++;
                } else {
                    str = null;
                }
                int i15 = i10;
                String str2 = str;
                if (i9 > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (i12 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                arrayList.add(new y77(i11, i14, z4, z5, z6, str2));
                i11 = i14 + 1;
                if (i11 >= spanned.length() || spanned.charAt(i14) != '\n') {
                    i11 = i14;
                }
                i10 = i15;
            }
            if ((intValue4 & 2) != 0) {
                i9--;
            }
            if ((intValue4 & 1) != 0 || (intValue4 & 16) != 0) {
                i9++;
                if ((intValue4 & 16) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
            if ((intValue4 & 8) != 0) {
                i12--;
            }
            if ((intValue4 & 4) != 0) {
                i12++;
            }
        }
        if (i11 < spanned.length()) {
            int length = spanned.length();
            if (i9 > 0) {
                z = true;
            } else {
                z = false;
            }
            if (i12 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            arrayList.add(new y77(i11, length, z, z2, z6, null));
        }
    }

    public static boolean S3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                jvb jvbVar = document.attributes.get(i);
                if ((jvbVar instanceof pvb) && jvbVar.mask) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int T(int i) {
        if (t3(i)) {
            return i & (-1879048193);
        }
        return i;
    }

    public static boolean T2(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            if (document.attributes.get(i) instanceof lvb) {
                return true;
            }
        }
        return false;
    }

    public static CharSequence T5(CharSequence charSequence, String str, TLObject tLObject) {
        CharSequence charSequence2;
        String str2;
        String str3;
        kxb kxbVar;
        int indexOf = TextUtils.indexOf(charSequence, str);
        if (indexOf >= 0) {
            TLObject tLObject2 = null;
            if (tLObject instanceof s8d) {
                s8d s8dVar = (s8d) tLObject;
                charSequence2 = iif.r(s8dVar).replace('\n', ' ');
                str2 = String.valueOf(s8dVar.id);
            } else if (tLObject instanceof iqb) {
                iqb iqbVar = (iqb) tLObject;
                charSequence2 = iqbVar.title.replace('\n', ' ');
                str2 = String.valueOf(-iqbVar.id);
            } else if (tLObject instanceof kyb) {
                charSequence2 = ((kyb) tLObject).title.replace('\n', ' ');
                str2 = "game";
            } else {
                if (tLObject instanceof kxb) {
                    kxb kxbVar2 = (kxb) tLObject;
                    charSequence2 = kxbVar2.link.replace('\n', ' ');
                    str3 = "invite";
                    kxbVar = kxbVar2;
                } else if (tLObject instanceof fyb) {
                    charSequence2 = xq4.j((fyb) tLObject, null, null);
                    str3 = "topic";
                    kxbVar = tLObject;
                } else {
                    charSequence2 = "";
                    str2 = "0";
                }
                String str4 = str3;
                tLObject2 = kxbVar;
                str2 = str4;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.replace(charSequence, new String[]{str}, new CharSequence[]{charSequence2}));
            fff fffVar = new fff(str2);
            fffVar.c = tLObject2;
            spannableStringBuilder.setSpan(fffVar, indexOf, charSequence2.length() + indexOf, 33);
            return spannableStringBuilder;
        }
        return charSequence;
    }

    public static boolean U3(fac facVar, boolean z) {
        if (facVar != null && s1(facVar) != null && !(s1(facVar) instanceof vfc)) {
            if (!z || !(s1(facVar) instanceof ogc)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static String V(TLRPC.Document document) {
        return W(document, "😀", null);
    }

    public static qvb V1(TLRPC.Document document) {
        if (document != null && document.attributes != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                jvb jvbVar = document.attributes.get(i);
                if ((jvbVar instanceof qvb) && jvbVar.round_message) {
                    return (qvb) jvbVar;
                }
            }
        }
        return null;
    }

    public static String W(TLRPC.Document document, String str, Integer num) {
        if (document != null) {
            int size = document.attributes.size();
            for (int i = 0; i < size; i++) {
                jvb jvbVar = document.attributes.get(i);
                if ((jvbVar instanceof lvb) || (jvbVar instanceof pvb)) {
                    if (num != null) {
                        dpd o0 = cw6.e0(num.intValue()).o0(jvbVar.stickerset, true);
                        StringBuilder sb = new StringBuilder("");
                        if (o0 != null && o0.packs != null) {
                            for (int i2 = 0; i2 < o0.packs.size(); i2++) {
                                qzc qzcVar = o0.packs.get(i2);
                                if (qzcVar.documents.contains(Long.valueOf(document.id))) {
                                    sb.append(qzcVar.emoticon);
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(sb)) {
                            return sb.toString();
                        }
                    }
                    return jvbVar.alt;
                }
            }
        }
        return str;
    }

    public static boolean W2(TLRPC.Document document, boolean z) {
        if (document != null && (("application/x-tgsticker".equals(document.mime_type) && !document.thumbs.isEmpty()) || "application/x-tgsdice".equals(document.mime_type))) {
            if (!z) {
                int size = document.attributes.size();
                for (int i = 0; i < size; i++) {
                    jvb jvbVar = document.attributes.get(i);
                    if (jvbVar instanceof pvb) {
                        return jvbVar.stickerset instanceof c7c;
                    }
                    if (jvbVar instanceof lvb) {
                        return true;
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static int[] W5(fac facVar) {
        int i;
        int i2;
        ArrayList<z1d> arrayList = facVar.transcription_timestamps;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        String str = facVar.message;
        int length = str.length();
        while (length > 0 && Character.isWhitespace(str.charAt(length - 1))) {
            length--;
        }
        int size = arrayList.size() << 2;
        int[] iArr = new int[size];
        int i3 = -1;
        int i4 = -1;
        int i5 = 0;
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            z1d z1dVar = arrayList.get(i6);
            if (z1dVar != null && (i = z1dVar.offset) >= 0 && (i2 = z1dVar.time_ms) >= i3 && i2 >= 0) {
                while (i < length && Character.isWhitespace(str.charAt(i))) {
                    i++;
                }
                if (i > i4 && i < length) {
                    if (i5 > 0) {
                        int i7 = i;
                        while (i7 > i4 + 1 && Character.isWhitespace(str.charAt(i7 - 1))) {
                            i7--;
                        }
                        iArr[i5 - 3] = i7;
                        iArr[i5 - 1] = z1dVar.time_ms;
                    }
                    iArr[i5] = i;
                    iArr[i5 + 1] = length;
                    int i8 = i5 + 3;
                    int i9 = z1dVar.time_ms;
                    iArr[i5 + 2] = i9;
                    i5 += 4;
                    iArr[i8] = i9 + 600;
                    i3 = i9;
                    i4 = i;
                }
            }
        }
        if (i5 == 0) {
            return null;
        }
        if (i5 == size) {
            return iArr;
        }
        return Arrays.copyOf(iArr, i5);
    }

    public static TLRPC.Photo X(trc trcVar, ArrayList arrayList) {
        if (arrayList != null && trcVar != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                wjc wjcVar = (wjc) obj;
                if (wjcVar instanceof jlc) {
                    ArrayList<TLRPC.Photo> arrayList2 = trcVar.photos;
                    long j = ((jlc) wjcVar).photo_id;
                    Typeface typeface = pm.a;
                    if (arrayList2 != null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            TLRPC.Photo photo = arrayList2.get(i2);
                            if (photo != null && photo.id == j) {
                                return photo;
                            }
                        }
                    }
                    return null;
                } else if (wjcVar instanceof jkc) {
                    return X(trcVar, ((jkc) wjcVar).items);
                } else {
                    if (wjcVar instanceof olc) {
                        return X(trcVar, ((olc) wjcVar).items);
                    }
                }
            }
        }
        return null;
    }

    public static String X0(fac facVar) {
        TLRPC.PhotoSize y;
        if (s1(facVar) instanceof rfc) {
            return le4.t(null, J0(facVar));
        }
        if (s1(facVar) instanceof fgc) {
            ArrayList<TLRPC.PhotoSize> arrayList = s1(facVar).photo.sizes;
            if (arrayList.size() > 0 && (y = le4.y(arrayList, pm.b1(false), false, null, false)) != null) {
                return le4.t(null, y);
            }
            return "";
        } else if ((s1(facVar) instanceof ogc) && s1(facVar).webpage != null) {
            return le4.t(null, s1(facVar).webpage.document);
        } else {
            return "";
        }
    }

    public static boolean X2(fac facVar) {
        boolean z;
        boolean B = nth.B(facVar.dialog_id);
        if ((!B || facVar.stickerVerified == 1) && s1(facVar) != null) {
            TLRPC.Document document = s1(facVar).document;
            if (B && !facVar.out) {
                z = false;
            } else {
                z = true;
            }
            if (W2(document, z)) {
                return true;
            }
        }
        return false;
    }

    public static boolean X3(TLRPC.Document document) {
        jvb jvbVar;
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeAudio) {
                    return !jvbVar.voice;
                }
            }
            if (!TextUtils.isEmpty(document.mime_type)) {
                String lowerCase = document.mime_type.toLowerCase();
                if (lowerCase.equals("audio/flac") || lowerCase.equals("audio/ogg") || lowerCase.equals("audio/opus") || lowerCase.equals("audio/x-opus+ogg") || (lowerCase.equals("application/octet-stream") && le4.D(document).endsWith(".opus"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static toc Y(z77 z77Var, byte[] bArr) {
        hgc hgcVar;
        soc socVar;
        mfc r1 = r1(z77Var);
        if ((r1 instanceof hgc) && (socVar = (hgcVar = (hgc) r1).poll) != null && socVar.answers != null) {
            for (int i = 0; i < hgcVar.poll.answers.size(); i++) {
                toc tocVar = hgcVar.poll.answers.get(i);
                if (Arrays.equals(tocVar.option, bArr)) {
                    return tocVar;
                }
            }
        }
        return null;
    }

    public static String Y0(mfc mfcVar) {
        tcd tcdVar;
        TLRPC.PhotoSize y;
        if (mfcVar instanceof rfc) {
            return le4.t(null, mfcVar.document);
        }
        if (mfcVar instanceof fgc) {
            ArrayList<TLRPC.PhotoSize> arrayList = mfcVar.photo.sizes;
            if (arrayList.size() > 0 && (y = le4.y(arrayList, pm.b1(false), false, null, false)) != null) {
                return le4.t(null, y);
            }
            return "";
        } else if ((mfcVar instanceof ogc) && (tcdVar = mfcVar.webpage) != null) {
            return le4.t(null, tcdVar.document);
        } else {
            return "";
        }
    }

    public static long Y1(long j, fac facVar) {
        bnc bncVar;
        bnc bncVar2 = facVar.saved_peer_id;
        if (bncVar2 != null) {
            long j2 = bncVar2.chat_id;
            if (j2 == 0) {
                j2 = bncVar2.channel_id;
                if (j2 == 0) {
                    return bncVar2.user_id;
                }
            }
            return -j2;
        } else if (facVar.from_id.user_id != j) {
            return 0L;
        } else {
            jfc jfcVar = facVar.fwd_from;
            if (jfcVar != null && (bncVar = jfcVar.saved_from_peer) != null) {
                return nth.n(bncVar);
            }
            if ((jfcVar == null || jfcVar.from_id == null) && jfcVar != null) {
                return 2666000L;
            }
            return j;
        }
    }

    public static boolean Y3(fac facVar) {
        if (s1(facVar) instanceof ogc) {
            return X3(s1(facVar).webpage.document);
        }
        if (s1(facVar) != null && X3(s1(facVar).document)) {
            return true;
        }
        return false;
    }

    public static boolean Y4(TLRPC.Document document) {
        int lastIndexOf;
        if (document != null) {
            String str = null;
            int i = 0;
            boolean z = false;
            int i2 = 0;
            int i3 = 0;
            boolean z2 = false;
            while (true) {
                if (i < document.attributes.size()) {
                    jvb jvbVar = document.attributes.get(i);
                    if (jvbVar instanceof qvb) {
                        if (jvbVar.round_message) {
                            break;
                        }
                        i2 = jvbVar.w;
                        i3 = jvbVar.h;
                        z2 = true;
                    } else if (jvbVar instanceof kvb) {
                        z = true;
                    } else if (jvbVar instanceof mvb) {
                        str = jvbVar.file_name;
                    }
                    i++;
                } else {
                    if (str != null && (lastIndexOf = str.lastIndexOf(".")) >= 0) {
                        switch (str.substring(lastIndexOf + 1).toLowerCase().hashCode()) {
                            case -1535907675:
                            case -1422950858:
                            case -1253501876:
                            case -907685685:
                            case -788047292:
                            case -338481545:
                            case 3106:
                            case 3184:
                            case 3215:
                            case 3401:
                            case 3479:
                            case 3494:
                            case 3580:
                            case 3581:
                            case 3593:
                            case 3632:
                            case 3669:
                            case 3756:
                            case 3804:
                            case 96400:
                            case 96586:
                            case 96796:
                            case 96801:
                            case 96894:
                            case 97013:
                            case 97300:
                            case 97301:
                            case 97543:
                            case 98437:
                            case 98472:
                            case 98618:
                            case 98689:
                            case 98719:
                            case 98789:
                            case 98808:
                            case 98819:
                            case 99338:
                            case 99351:
                            case 99548:
                            case 99556:
                            case 99582:
                            case 99640:
                            case 99752:
                            case 100208:
                            case 100511:
                            case 100542:
                            case 100730:
                            case 100882:
                            case 100958:
                            case 101460:
                            case 101671:
                            case 101854:
                            case 102556:
                            case 102572:
                            case 103404:
                            case 103438:
                            case 103637:
                            case 103649:
                            case 104074:
                            case 104269:
                            case 104417:
                            case 104430:
                            case 104435:
                            case 104474:
                            case 104479:
                            case 104582:
                            case 104587:
                            case 104987:
                            case 105532:
                            case 105543:
                            case 105551:
                            case 106202:
                            case 106496:
                            case 107141:
                            case 107305:
                            case 107932:
                            case 107988:
                            case 107989:
                            case 108341:
                            case 108382:
                            case 108413:
                            case 108419:
                            case 108426:
                            case 108430:
                            case 108570:
                            case 109824:
                            case 109860:
                            case 110754:
                            case 110801:
                            case 110834:
                            case 110883:
                            case 110968:
                            case 110989:
                            case 111052:
                            case 111220:
                            case 111265:
                            case 111269:
                            case 111390:
                            case 111420:
                            case 111482:
                            case 111494:
                            case 112185:
                            case 112712:
                            case 112788:
                            case 112862:
                            case 113115:
                            case 113132:
                            case 113291:
                            case 113698:
                            case 113700:
                            case 113837:
                            case 113854:
                            case 114101:
                            case 114130:
                            case 114276:
                            case 114381:
                            case 114809:
                            case 114922:
                            case 114970:
                            case 115161:
                            case 115312:
                            case 115639:
                            case 116079:
                            case 116537:
                            case 116551:
                            case 116609:
                            case 117218:
                            case 117537:
                            case 117840:
                            case 117938:
                            case 118023:
                            case 118026:
                            case 118028:
                            case 118439:
                            case 118783:
                            case 118807:
                            case 118939:
                            case 120703:
                            case 3003834:
                            case 3016404:
                            case 3088960:
                            case 3213227:
                            case 3271912:
                            case 3358271:
                            case 3444044:
                            case 3446979:
                            case 3447940:
                            case 3524225:
                            case 3524692:
                            case 3526257:
                            case 3682393:
                            case 35379135:
                            case 114035747:
                                break;
                        }
                    }
                    if (z && (i2 > 1280 || i3 > 1280)) {
                        z = false;
                    }
                    if (oia.x0 && !z2 && "video/x-matroska".equals(document.mime_type)) {
                        z2 = true;
                    }
                    if (!z2 || z) {
                        break;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static int Z(int i, String str, String str2) {
        if (str == null || str2 == null) {
            return -1;
        }
        if (i == -1) {
            return str.indexOf(str2);
        }
        if (str2.length() + i < str.length() && str.startsWith(str2, i)) {
            return i;
        }
        int indexOf = str.indexOf(str2, i);
        int lastIndexOf = str.lastIndexOf(str2, i);
        if (indexOf != -1 && (lastIndexOf == -1 || indexOf - i < i - lastIndexOf)) {
            return indexOf;
        }
        return lastIndexOf;
    }

    public static boolean Z2(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            jvb jvbVar = document.attributes.get(i);
            if ((jvbVar instanceof pvb) || (jvbVar instanceof lvb)) {
                return true;
            }
        }
        return false;
    }

    public static boolean Z4(fac facVar) {
        trc trcVar;
        if (facVar != null && (trcVar = facVar.rich_message) != null) {
            return Y4(b0(trcVar, qbi.b(trcVar.blocks)));
        }
        if (s1(facVar) == null || !b5(s1(facVar).document)) {
            if (s1(facVar) instanceof ogc) {
                return Y4(s1(facVar).webpage.document);
            }
            if (s1(facVar) != null && Y4(s1(facVar).document)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void a(Spannable spannable, ArrayList arrayList, boolean z) {
        b(spannable, arrayList, z, false, false, false, 0);
    }

    public static p1d a0(int i, z77 z77Var) {
        kgc kgcVar;
        q1d q1dVar;
        mfc r1 = r1(z77Var);
        if ((r1 instanceof kgc) && (q1dVar = (kgcVar = (kgc) r1).todo) != null && q1dVar.list != null) {
            for (int i2 = 0; i2 < kgcVar.todo.list.size(); i2++) {
                p1d p1dVar = kgcVar.todo.list.get(i2);
                if (p1dVar.id == i) {
                    return p1dVar;
                }
            }
        }
        return null;
    }

    public static boolean a3(wjc wjcVar) {
        if (!(wjcVar instanceof slc) && !(wjcVar instanceof flc) && !(wjcVar instanceof zjc) && !(wjcVar instanceof okc) && !(wjcVar instanceof elc) && !(wjcVar instanceof jlc) && !(wjcVar instanceof wlc) && !(wjcVar instanceof jkc) && !(wjcVar instanceof olc)) {
            return false;
        }
        return true;
    }

    public static boolean a4(TLRPC.Document document) {
        if (document != null && "video/mp4".equals(document.mime_type)) {
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                jvb jvbVar = document.attributes.get(i3);
                if (jvbVar instanceof kvb) {
                    z = true;
                } else if (jvbVar instanceof qvb) {
                    i = jvbVar.w;
                    i2 = jvbVar.h;
                }
            }
            if (z && i <= 1280 && i2 <= 1280) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(java.lang.CharSequence r20, java.util.ArrayList r21, boolean r22, boolean r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.b(java.lang.CharSequence, java.util.ArrayList, boolean, boolean, boolean, boolean, int):boolean");
    }

    public static TLRPC.Document b0(trc trcVar, ArrayList arrayList) {
        if (arrayList != null && trcVar != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                wjc wjcVar = (wjc) obj;
                if (wjcVar instanceof wlc) {
                    return pm.a0(((wlc) wjcVar).video_id, trcVar.documents);
                } else if (wjcVar instanceof jkc) {
                    return b0(trcVar, ((jkc) wjcVar).items);
                } else {
                    if (wjcVar instanceof olc) {
                        return b0(trcVar, ((olc) wjcVar).items);
                    }
                }
            }
        }
        return null;
    }

    public static boolean b5(TLRPC.Document document) {
        if (document != null && c5(document)) {
            return true;
        }
        return false;
    }

    public static void c0(ArrayList arrayList, long j) {
        if (arrayList != null && !arrayList.isEmpty() && j != 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                fac facVar = (fac) arrayList.get(i);
                if (facVar instanceof uhc) {
                    ?? tLObject = new TLObject();
                    facVar.peer_id = tLObject;
                    tLObject.channel_id = j;
                }
            }
        }
    }

    public static boolean c5(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                jvb jvbVar = document.attributes.get(i);
                if ((jvbVar instanceof pvb) || (jvbVar instanceof lvb)) {
                    return "video/webm".equals(document.mime_type);
                }
            }
        }
        return false;
    }

    public static void c6(int i, fac facVar) {
        boolean z;
        boolean z2 = false;
        if ((i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        facVar.unread = z;
        if ((i & 2) == 0) {
            z2 = true;
        }
        facVar.media_unread = z2;
    }

    public static void d(CharSequence charSequence, boolean z) {
        e(z, charSequence, true, false, false);
    }

    public static void d0(wjc wjcVar, int i, SpannableStringBuilder spannableStringBuilder, trc trcVar) {
        if (!(wjcVar instanceof ulc) && !(wjcVar instanceof vkc) && !(wjcVar instanceof qlc) && !(wjcVar instanceof wkc) && !(wjcVar instanceof xkc) && !(wjcVar instanceof ykc) && !(wjcVar instanceof zkc) && !(wjcVar instanceof alc) && !(wjcVar instanceof blc) && !(wjcVar instanceof dkc) && !(wjcVar instanceof mlc)) {
            int i2 = 0;
            if (!(wjcVar instanceof ilc) && !(wjcVar instanceof tkc) && !(wjcVar instanceof clc)) {
                if (wjcVar instanceof ekc) {
                    ekc ekcVar = (ekc) wjcVar;
                    while (i2 < ekcVar.blocks.size()) {
                        if (i2 > 0) {
                            spannableStringBuilder.append("  ");
                        }
                        d0(ekcVar.blocks.get(i2), i, spannableStringBuilder, trcVar);
                        if (spannableStringBuilder.length() >= i) {
                            spannableStringBuilder.delete(i, spannableStringBuilder.length());
                            spannableStringBuilder.append("…");
                            return;
                        }
                        i2++;
                    }
                    return;
                } else if (wjcVar instanceof mkc) {
                    g0(((mkc) wjcVar).title, i, spannableStringBuilder, 0);
                    return;
                } else if (wjcVar instanceof bkc) {
                    g0(((bkc) wjcVar).author, i, spannableStringBuilder, 0);
                    return;
                } else {
                    TLRPC.Document document = null;
                    if (wjcVar instanceof flc) {
                        spannableStringBuilder.append((CharSequence) j6(2131231565, "fx")).append(" ").append((CharSequence) rf6.M0(2131754859, null));
                        return;
                    } else if (wjcVar instanceof elc) {
                        spannableStringBuilder.append((CharSequence) rf6.M0(2131748296, null));
                        ylc ylcVar = wjcVar.caption;
                        if (ylcVar != null && !(ylcVar.text instanceof isc)) {
                            spannableStringBuilder.append("  ");
                            g0(wjcVar.caption.text, i, spannableStringBuilder, 0);
                            return;
                        }
                        return;
                    } else if (wjcVar instanceof llc) {
                        g0(wjcVar.text, i, spannableStringBuilder, 4);
                        return;
                    } else if (wjcVar instanceof dlc) {
                        dlc dlcVar = (dlc) wjcVar;
                        for (int i3 = 0; i3 < dlcVar.items.size(); i3++) {
                            if (i3 > 0) {
                                spannableStringBuilder.append("  ");
                            }
                            zlc zlcVar = dlcVar.items.get(i3);
                            if (zlcVar instanceof cmc) {
                                cmc cmcVar = (cmc) zlcVar;
                                if (cmcVar.checkbox) {
                                    spannableStringBuilder.append((CharSequence) M(cmcVar.checked)).append(" ");
                                } else {
                                    spannableStringBuilder.append("• ");
                                }
                                g0(cmcVar.text, i, spannableStringBuilder, 0);
                            } else if (zlcVar instanceof amc) {
                                amc amcVar = (amc) zlcVar;
                                if (amcVar.checkbox) {
                                    spannableStringBuilder.append((CharSequence) M(amcVar.checked)).append(" ");
                                } else {
                                    spannableStringBuilder.append("• ");
                                }
                                for (int i4 = 0; i4 < amcVar.blocks.size(); i4++) {
                                    if (i4 > 0) {
                                        spannableStringBuilder.append("  ");
                                    }
                                    d0(amcVar.blocks.get(i4), i, spannableStringBuilder, trcVar);
                                    if (spannableStringBuilder.length() >= i) {
                                        spannableStringBuilder.delete(i, spannableStringBuilder.length());
                                        spannableStringBuilder.append("…");
                                        return;
                                    }
                                }
                            }
                            if (spannableStringBuilder.length() >= i) {
                                spannableStringBuilder.delete(i, spannableStringBuilder.length());
                                spannableStringBuilder.append("…");
                                return;
                            }
                        }
                        return;
                    } else if (wjcVar instanceof glc) {
                        glc glcVar = (glc) wjcVar;
                        for (int i5 = 0; i5 < glcVar.items.size(); i5++) {
                            if (i5 > 0) {
                                spannableStringBuilder.append("  ");
                            }
                            emc emcVar = glcVar.items.get(i5);
                            if (emcVar instanceof hmc) {
                                hmc hmcVar = (hmc) emcVar;
                                spannableStringBuilder.append((CharSequence) hmcVar.num);
                                spannableStringBuilder.append(". ");
                                if (hmcVar.checkbox) {
                                    spannableStringBuilder.append((CharSequence) M(hmcVar.checked)).append(" ");
                                }
                                g0(hmcVar.text, i, spannableStringBuilder, 0);
                            } else if (emcVar instanceof fmc) {
                                fmc fmcVar = (fmc) emcVar;
                                spannableStringBuilder.append((CharSequence) fmcVar.num);
                                spannableStringBuilder.append(". ");
                                if (fmcVar.checkbox) {
                                    spannableStringBuilder.append((CharSequence) M(fmcVar.checked)).append(" ");
                                }
                                for (int i6 = 0; i6 < fmcVar.blocks.size(); i6++) {
                                    if (i6 > 0) {
                                        spannableStringBuilder.append("  ");
                                    }
                                    d0(fmcVar.blocks.get(i6), i, spannableStringBuilder, trcVar);
                                    if (spannableStringBuilder.length() >= i) {
                                        spannableStringBuilder.delete(i, spannableStringBuilder.length());
                                        spannableStringBuilder.append("…");
                                        return;
                                    }
                                }
                            }
                            if (spannableStringBuilder.length() >= i) {
                                spannableStringBuilder.delete(i, spannableStringBuilder.length());
                                spannableStringBuilder.append("…");
                                return;
                            }
                        }
                        return;
                    } else if (wjcVar instanceof slc) {
                        spannableStringBuilder.append((CharSequence) j6(2131231587, "⊞")).append(" ");
                        urc urcVar = ((slc) wjcVar).title;
                        if (urcVar != null && !(urcVar instanceof isc)) {
                            g0(urcVar, i, spannableStringBuilder, 0);
                            return;
                        } else {
                            spannableStringBuilder.append((CharSequence) rf6.M0(2131754850, null));
                            return;
                        }
                    } else if (wjcVar instanceof zjc) {
                        zjc zjcVar = (zjc) wjcVar;
                        while (true) {
                            if (i2 >= trcVar.documents.size()) {
                                break;
                            } else if (trcVar.documents.get(i2).id == zjcVar.audio_id) {
                                document = trcVar.documents.get(i2);
                                break;
                            } else {
                                i2++;
                            }
                        }
                        if (document != null) {
                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) pm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes);
                            mvb mvbVar = (mvb) pm.W(mvb.class, document.attributes);
                            if (tL_documentAttributeAudio != null) {
                                if (!TextUtils.isEmpty(tL_documentAttributeAudio.title) && !TextUtils.isEmpty(tL_documentAttributeAudio.performer)) {
                                    spannableStringBuilder.append((CharSequence) j6(2131231557, "🎵")).append(" ").append((CharSequence) tL_documentAttributeAudio.performer).append(" – ").append((CharSequence) tL_documentAttributeAudio.title);
                                    return;
                                } else if (!TextUtils.isEmpty(tL_documentAttributeAudio.title)) {
                                    spannableStringBuilder.append((CharSequence) j6(2131231557, "🎵")).append(" ").append((CharSequence) tL_documentAttributeAudio.title);
                                    return;
                                } else if (mvbVar != null && mvbVar.file_name != null) {
                                    spannableStringBuilder.append((CharSequence) j6(2131231557, "🎵")).append(" ").append((CharSequence) mvbVar.file_name);
                                    return;
                                } else {
                                    return;
                                }
                            } else if (mvbVar != null && mvbVar.file_name != null) {
                                spannableStringBuilder.append((CharSequence) j6(2131231557, "🎵")).append(" ").append((CharSequence) mvbVar.file_name);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (wjcVar instanceof okc) {
                        TLRPC.Document a0 = pm.a0(((okc) wjcVar).document_id, trcVar.documents);
                        if (a0 != null) {
                            String D = le4.D(a0);
                            SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) j6(2131232150, "📎")).append(" ");
                            if (TextUtils.isEmpty(D)) {
                                D = rf6.M0(2131753928, null);
                            }
                            append.append((CharSequence) D);
                            return;
                        }
                        return;
                    } else if (wjcVar instanceof lkc) {
                        d0(((lkc) wjcVar).cover, i, spannableStringBuilder, trcVar);
                        return;
                    } else if (wjcVar instanceof jlc) {
                        spannableStringBuilder.append((CharSequence) rf6.M0(2131753901, null));
                        return;
                    } else if (wjcVar instanceof wlc) {
                        spannableStringBuilder.append((CharSequence) rf6.M0(2131753886, null));
                        return;
                    } else if (wjcVar instanceof jkc) {
                        spannableStringBuilder.append((CharSequence) rf6.M0(2131754891, null));
                        return;
                    } else if (wjcVar instanceof olc) {
                        spannableStringBuilder.append((CharSequence) rf6.M0(2131754851, null));
                        return;
                    } else if (wjcVar instanceof vlc) {
                        spannableStringBuilder.append((CharSequence) rf6.M0(2131743246, null));
                        return;
                    } else if (wjcVar instanceof hkc) {
                        hkc hkcVar = (hkc) wjcVar;
                        for (int i7 = 0; i7 < hkcVar.buttons.size(); i7++) {
                            if (i7 > 0) {
                                spannableStringBuilder.append("  ");
                            }
                            g0(hkcVar.buttons.get(i7).text, i, spannableStringBuilder, 0);
                        }
                        return;
                    } else {
                        return;
                    }
                }
            }
            g0(wjcVar.text, i, spannableStringBuilder, 0);
            return;
        }
        g0(wjcVar.text, i, spannableStringBuilder, 1);
    }

    public static void e(boolean z, CharSequence charSequence, boolean z2, boolean z4, boolean z5) {
        if ((charSequence instanceof Spannable) && N(charSequence)) {
            try {
                pm.c((Spannable) charSequence, 1, z5, false);
            } catch (Exception e) {
                qe4.g(e, true);
            }
            h(z, charSequence, z2, 0, 0, z4);
        }
    }

    public static SpannableStringBuilder e0(trc trcVar) {
        return f0(trcVar, 1024);
    }

    public static long e1(fac facVar) {
        return G1(facVar.from_id);
    }

    public static boolean e3(int i, z77 z77Var) {
        kgc kgcVar;
        q1d q1dVar;
        mfc r1 = r1(z77Var);
        if ((r1 instanceof kgc) && (q1dVar = (kgcVar = (kgc) r1).todo) != null && q1dVar.list != null) {
            for (int i2 = 0; i2 < kgcVar.completions.size(); i2++) {
                if (kgcVar.completions.get(i2).id == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e5(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                jvb jvbVar = document.attributes.get(i);
                if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                    return jvbVar.voice;
                }
            }
        }
        return false;
    }

    public static SpannableStringBuilder f0(trc trcVar, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (trcVar != null) {
            ArrayList b = qbi.b(trcVar.blocks);
            for (int i2 = 0; i2 < b.size(); i2++) {
                wjc wjcVar = (wjc) b.get(i2);
                if (i2 > 0) {
                    spannableStringBuilder.append((CharSequence) "  ");
                }
                d0(wjcVar, i, spannableStringBuilder, trcVar);
                if (spannableStringBuilder.length() >= i) {
                    spannableStringBuilder.delete(i, spannableStringBuilder.length());
                    spannableStringBuilder.append((CharSequence) "…");
                    return spannableStringBuilder;
                }
            }
        }
        return spannableStringBuilder;
    }

    public static CharSequence f2(zsb zsbVar) {
        String str;
        if (zsbVar instanceof atb) {
            return rf6.M0(2131754244, null);
        }
        if (zsbVar instanceof ctb) {
            ctb ctbVar = (ctb) zsbVar;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i = 0; i < ctbVar.reactions.size(); i++) {
                if (i != 0) {
                    spannableStringBuilder.append((CharSequence) " ");
                }
                qqc qqcVar = ctbVar.reactions.get(i);
                if (qqcVar instanceof vqc) {
                    str = ((vqc) qqcVar).emoticon;
                } else if (qqcVar instanceof uqc) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d");
                    spannableStringBuilder2.setSpan(new pn(((uqc) qqcVar).document_id, (Paint.FontMetricsInt) null), 0, 1, 0);
                    str = spannableStringBuilder2;
                } else {
                    str = "";
                }
                spannableStringBuilder.append(wx3.m(str, null, false, null, 0));
            }
            return spannableStringBuilder;
        }
        return rf6.M0(2131747711, null);
    }

    public static boolean f4(fac facVar) {
        TLRPC.Photo photo;
        trc trcVar;
        if (facVar != null && (trcVar = facVar.rich_message) != null) {
            if (X(trcVar, qbi.b(trcVar.blocks)) != null) {
                return true;
            }
            return false;
        } else if (s1(facVar) instanceof ogc) {
            if ((s1(facVar).webpage.photo instanceof TLRPC.TL_photo) && !(s1(facVar).webpage.document instanceof TLRPC.TL_document)) {
                return true;
            }
            return false;
        } else {
            gac gacVar = facVar.action;
            if (gacVar != null && (photo = gacVar.photo) != null) {
                return photo instanceof TLRPC.TL_photo;
            }
            return s1(facVar) instanceof fgc;
        }
    }

    public static boolean f5(fac facVar) {
        if (s1(facVar) instanceof ogc) {
            return e5(s1(facVar).webpage.document);
        }
        if (s1(facVar) != null && e5(s1(facVar).document)) {
            return true;
        }
        return false;
    }

    public static void g(int i, ygc ygcVar, int i2, long j, boolean z) {
        dhc dhcVar = null;
        boolean z2 = false;
        rqc rqcVar = 0;
        int i3 = 0;
        while (i3 < ygcVar.results.size()) {
            if (ygcVar.results.get(i3).reaction instanceof xqc) {
                rqcVar = ygcVar.results.get(i3);
            }
            i3++;
            rqcVar = rqcVar;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= ygcVar.top_reactors.size()) {
                break;
            } else if (ygcVar.top_reactors.get(i4).my) {
                dhcVar = ygcVar.top_reactors.get(i4);
                break;
            } else {
                i4++;
            }
        }
        if (rqcVar == 0 && i2 > 0) {
            rqcVar = new TLObject();
            rqcVar.reaction = new TLObject();
            ygcVar.results.add(0, rqcVar);
        }
        if (rqcVar != 0) {
            rqcVar.chosen = z;
            int max = Math.max(0, rqcVar.count + i2);
            rqcVar.count = max;
            if (max <= 0) {
                ygcVar.results.remove((Object) rqcVar);
            }
        }
        dhc dhcVar2 = dhcVar;
        dhcVar2 = dhcVar;
        if (dhcVar == null && i2 > 0) {
            ?? tLObject = new TLObject();
            tLObject.my = true;
            ygcVar.top_reactors.add(tLObject);
            dhcVar2 = tLObject;
        }
        if (dhcVar2 != null) {
            dhcVar2.count = Math.max(0, dhcVar2.count + i2);
            int i5 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
            if (i5 == 0) {
                z2 = true;
            }
            dhcVar2.anonymous = z2;
            if (j != 0 && i5 != 0) {
                dhcVar2.peer_id = gg7.w1(i).C1(j);
            } else {
                dhcVar2.peer_id = gg7.w1(i).C1(zhf.h(i).e());
            }
            if (dhcVar2.count <= 0) {
                ygcVar.top_reactors.remove(dhcVar2);
            }
        }
    }

    public static void g0(urc urcVar, int i, SpannableStringBuilder spannableStringBuilder, int i2) {
        if (urcVar != null) {
            int length = spannableStringBuilder.length();
            if (urcVar instanceof ssc) {
                spannableStringBuilder.append((CharSequence) ((ssc) urcVar).text_plain);
            } else if (urcVar instanceof TL_iv.textButton) {
                g0(urcVar.text, i, spannableStringBuilder, i2);
            } else if (urcVar instanceof asc) {
                g0(urcVar.text, i, spannableStringBuilder, i2 | 1);
            } else if (urcVar instanceof msc) {
                g0(urcVar.text, i, spannableStringBuilder, i2 | 2);
            } else if (urcVar instanceof ysc) {
                g0(urcVar.text, i, spannableStringBuilder, i2 | 16);
            } else if (urcVar instanceof usc) {
                g0(urcVar.text, i, spannableStringBuilder, i2 | 8);
            } else if (urcVar instanceof jsc) {
                g0(urcVar.text, i, spannableStringBuilder, i2 | 4);
            } else if (urcVar instanceof tsc) {
                g0(urcVar.text, i, spannableStringBuilder, i2 | 256);
            } else if (urcVar instanceof zsc) {
                g0(urcVar.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    ?? obj = new Object();
                    obj.a = i2;
                    spannableStringBuilder.setSpan(new cff(urcVar.url, obj), length, spannableStringBuilder.length(), 33);
                }
            } else if (urcVar instanceof hsc) {
                g0(urcVar.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    ?? obj2 = new Object();
                    obj2.a = i2;
                    spannableStringBuilder.setSpan(new gff("mailto:" + urcVar.email, obj2), length, spannableStringBuilder.length(), 33);
                }
            } else if (urcVar instanceof osc) {
                spannableStringBuilder.append((CharSequence) j6(2131231565, "fx")).append(" ").append((CharSequence) rf6.M0(2131754859, null));
            } else if (urcVar instanceof rsc) {
                g0(urcVar.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    rsc rscVar = (rsc) urcVar;
                    String i3 = oc8.i(rscVar.phone, false);
                    if (rscVar.phone.startsWith("+")) {
                        i3 = c50.i("+", i3);
                    }
                    ?? obj3 = new Object();
                    obj3.a = i2;
                    spannableStringBuilder.setSpan(new eff(c50.i("tel:", i3), (qte) obj3), length, spannableStringBuilder.length(), 33);
                }
            } else if (urcVar instanceof dsc) {
                ArrayList<urc> arrayList = ((dsc) urcVar).texts;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    urc urcVar2 = arrayList.get(i4);
                    i4++;
                    g0(urcVar2, i, spannableStringBuilder, i2);
                    if (spannableStringBuilder.length() >= i) {
                        spannableStringBuilder.delete(i, spannableStringBuilder.length());
                        spannableStringBuilder.append("…");
                        return;
                    }
                }
            }
            if (spannableStringBuilder.length() > length && i2 != 0) {
                ?? obj4 = new Object();
                obj4.a = i2;
                spannableStringBuilder.setSpan(new rte(obj4, 0), length, spannableStringBuilder.length(), 33);
            }
        }
    }

    public static int g1(gac gacVar) {
        return Math.round(gacVar.days / 30.0f);
    }

    public static void h(boolean r18, java.lang.CharSequence r19, boolean r20, int r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.h(boolean, java.lang.CharSequence, boolean, int, int, boolean):void");
    }

    public static long h2(int i, fac facVar, int i2) {
        long j2 = j2(i, facVar, o3h.a(i2, 1), o3h.a(i2, 4));
        if (j2 == 0 && o3h.a(i2, 8)) {
            return -1L;
        }
        return j2;
    }

    public static boolean h4(szc szcVar) {
        ArrayList<TLRPC.Document> arrayList;
        rzc rzcVar;
        if (szcVar != null && (rzcVar = szcVar.set) != null && !rzcVar.emojis) {
            return false;
        }
        if (szcVar instanceof uzc) {
            arrayList = ((uzc) szcVar).documents;
        } else {
            arrayList = szcVar.covers;
        }
        if (szcVar != null && arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (!A3(arrayList.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean h6(fac facVar) {
        int i;
        if ((facVar == null || facVar.media == null || ((!e5(J0(facVar)) && !w4(facVar)) || facVar.media.ttl_seconds != Integer.MAX_VALUE)) && !(s1(facVar) instanceof egc)) {
            if (facVar instanceof TLRPC.TL_message_secret) {
                if (((s1(facVar) instanceof fgc) || Z4(facVar)) && (i = facVar.ttl) > 0 && i <= 60) {
                    return true;
                }
                return false;
            } else if (((s1(facVar) instanceof fgc) || (s1(facVar) instanceof rfc)) && s1(facVar).ttl_seconds != 0) {
                return true;
            } else {
                return false;
            }
        }
        return true;
    }

    public static CharSequence i0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        ave.M();
        TextPaint textPaint = ave.m2;
        if (textPaint == null) {
            textPaint = new TextPaint(1);
            textPaint.setTypeface(pm.o());
            textPaint.setTextSize(pm.M(Math.max(16, oia.S0) - 2));
        }
        return k0(tL_textWithEntities, z, false, textPaint);
    }

    public static long i2(int i, fac facVar, boolean z) {
        return j2(i, facVar, z, false);
    }

    public static boolean i4(dpd dpdVar) {
        rzc rzcVar;
        if ((dpdVar == null || (rzcVar = dpdVar.set) == null || rzcVar.emojis) && dpdVar != null && dpdVar.documents != null) {
            for (int i = 0; i < dpdVar.documents.size(); i++) {
                if (!A3(dpdVar.documents.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean i5(hgc hgcVar) {
        apc apcVar;
        if (hgcVar != null && (apcVar = hgcVar.results) != null && !apcVar.results.isEmpty()) {
            int size = hgcVar.results.results.size();
            for (int i = 0; i < size; i++) {
                if (hgcVar.results.results.get(i).voters > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence j0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, TextPaint textPaint) {
        return k0(tL_textWithEntities, z, false, textPaint);
    }

    public static long j2(int i, fac facVar, boolean z, boolean z2) {
        int i2;
        long e = zhf.h(i).e();
        if (z2) {
            return z1(facVar);
        }
        if ((facVar.flags & 1073741824) != 0 && nth.n(facVar.peer_id) == e) {
            i2 = facVar.quick_reply_shortcut_id;
        } else if (!z && i >= 0 && nth.n(facVar.peer_id) == e) {
            return Y1(e, facVar);
        } else {
            gac gacVar = facVar.action;
            if (gacVar instanceof zdc) {
                i2 = facVar.id;
            } else {
                ihc ihcVar = facVar.reply_to;
                if (ihcVar != null && ihcVar.forum_topic) {
                    if ((facVar instanceof whc) && !(gacVar instanceof scc)) {
                        i2 = ihcVar.reply_to_msg_id;
                        if (i2 == 0) {
                            i2 = ihcVar.reply_to_top_id;
                        }
                    } else {
                        i2 = ihcVar.reply_to_top_id;
                        if (i2 == 0) {
                            i2 = ihcVar.reply_to_msg_id;
                        }
                    }
                } else if (z) {
                    return 1L;
                } else {
                    return 0L;
                }
            }
        }
        return i2;
    }

    public static boolean j3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof nvb) {
                    return true;
                }
            }
        }
        return false;
    }

    public static SpannableStringBuilder j6(int i, String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new fn2(i, 0), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static CharSequence k0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, boolean z2, TextPaint textPaint) {
        if (tL_textWithEntities != null && tL_textWithEntities.text != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            b(spannableStringBuilder, tL_textWithEntities.entities, z, false, z2, false, 0);
            return Q5(wx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        }
        return "";
    }

    public static int k1(pmb pmbVar) {
        int t2 = (int) t2(pmbVar.content);
        if (t2 == 0) {
            return (int) t2(pmbVar.thumb);
        }
        return t2;
    }

    public static int k2(fac facVar) {
        int i = !facVar.unread ? 1 : 0;
        if (!facVar.media_unread) {
            return i | 2;
        }
        return i;
    }

    public static boolean k3(TLRPC.Document document) {
        if (document != null && !document.thumbs.isEmpty()) {
            int size = document.thumbs.size();
            for (int i = 0; i < size; i++) {
                TLRPC.PhotoSize photoSize = document.thumbs.get(i);
                if (photoSize != null && !(photoSize instanceof TLRPC.TL_photoSizeEmpty) && (!(photoSize.location instanceof TLRPC.TL_fileLocationUnavailable) || photoSize.bytes != null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean k4(TLRPC.Document document) {
        if (document != null && document.thumbs != null) {
            for (int i = 0; i < document.video_thumbs.size(); i++) {
                if ("f".equals(document.video_thumbs.get(i).type)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean k5(hgc hgcVar) {
        apc apcVar;
        if (hgcVar != null && (apcVar = hgcVar.results) != null && !apcVar.results.isEmpty()) {
            int size = hgcVar.results.results.size();
            for (int i = 0; i < size; i++) {
                if (hgcVar.results.results.get(i).chosen) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int[] l1(pmb pmbVar) {
        int[] u2 = u2(pmbVar.content);
        if (u2 == null) {
            int[] u22 = u2(pmbVar.thumb);
            return u22 == null ? new int[]{0, 0} : u22;
        }
        return u2;
    }

    public static q6c n1(fac facVar) {
        TLRPC.Document J0 = J0(facVar);
        if (J0 != null) {
            return o1(J0);
        }
        return null;
    }

    public static String n2(TLObject tLObject, ArrayList arrayList, int i) {
        String str;
        String K;
        long j;
        String str2;
        long j2;
        String str3 = null;
        if (tLObject == null) {
            str2 = "";
            j2 = 0;
        } else {
            if (tLObject instanceof s8d) {
                s8d s8dVar = (s8d) tLObject;
                if (s8dVar.deleted) {
                    str = rf6.M0(2131748970, null);
                } else {
                    str = uv2.m(0, s8dVar.first_name, s8dVar.last_name);
                }
                K = iif.p(s8dVar);
                j = s8dVar.id;
            } else {
                iqb iqbVar = (iqb) tLObject;
                str = iqbVar.title;
                K = gd2.K(false, iqbVar);
                j = -iqbVar.id;
            }
            str2 = str;
            str3 = K;
            j2 = j;
        }
        if (i >= 0) {
            ?? tLObject2 = new TLObject();
            tLObject2.user_id = j2;
            tLObject2.offset = i;
            tLObject2.length = str2.length();
            arrayList.add(tLObject2);
        }
        if (!TextUtils.isEmpty(str3)) {
            if (i >= 0) {
                ?? tLObject3 = new TLObject();
                tLObject3.user_id = j2;
                tLObject3.offset = str2.length() + i + 2;
                tLObject3.length = str3.length() + 1;
                arrayList.add(tLObject3);
            }
            return String.format("%1$s (@%2$s)", str2, str3);
        }
        return str2;
    }

    public static q6c o1(TLRPC.Document document) {
        if (document == null) {
            return null;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            jvb jvbVar = document.attributes.get(i);
            if ((jvbVar instanceof pvb) || (jvbVar instanceof lvb)) {
                q6c q6cVar = jvbVar.stickerset;
                if (q6cVar instanceof z6c) {
                    return null;
                }
                return q6cVar;
            }
        }
        return null;
    }

    public static String o2(ArrayList arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < arrayList.size(); i++) {
                sb.append("@");
                sb.append((String) arrayList.get(i));
                if (i < arrayList.size() - 1) {
                    sb.append(", ");
                }
            }
            return sb.toString();
        }
        return rf6.M0(2131743074, null).toLowerCase();
    }

    public static boolean o4(fac facVar) {
        if (facVar != null) {
            if ((facVar.flags & 1073741824) != 0 || facVar.quick_reply_shortcut != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean p(TLRPC.Document document) {
        if ((W2(document, true) || c5(document)) && a3i.e(1)) {
            return true;
        }
        return false;
    }

    public static void p6(int i, long j, kgc kgcVar, int i2, boolean z, int i3) {
        int i4 = 0;
        while (i4 < kgcVar.completions.size()) {
            if (kgcVar.completions.get(i4).id == i2) {
                kgcVar.completions.remove(i4);
                if (kgcVar.completions.isEmpty()) {
                    kgcVar.flags &= -2;
                }
                i4--;
            }
            i4++;
        }
        if (z) {
            ?? tLObject = new TLObject();
            tLObject.id = i2;
            tLObject.completed_by = gg7.w1(i).C1(j);
            tLObject.date = i3;
            kgcVar.flags |= 1;
            kgcVar.completions.add(tLObject);
        }
    }

    public static boolean q3(fac facVar) {
        if (facVar != null) {
            if (t3(facVar.id) || facVar.ephemeralReceiverBotId != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean r(int i, boolean z, fac facVar, iqb iqbVar) {
        jqb jqbVar;
        bnc bncVar;
        if (facVar != null) {
            if (!gd2.V(iqbVar) || !(facVar.action instanceof cbc)) {
                if (facVar.id >= 0) {
                    if (iqbVar == null && (bncVar = facVar.peer_id) != null && bncVar.channel_id != 0) {
                        iqbVar = gg7.w1(i).O0(Long.valueOf(facVar.peer_id.channel_id));
                    }
                    if (gd2.T(iqbVar)) {
                        if (z && !iqbVar.megagroup) {
                            if (!iqbVar.creator) {
                                jqb jqbVar2 = iqbVar.admin_rights;
                                if (jqbVar2 != null) {
                                    if (!jqbVar2.delete_messages && !facVar.out) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            }
                        } else {
                            boolean z2 = facVar.out;
                            if (z2 && (facVar instanceof whc)) {
                                if (facVar.id == 1 || !gd2.y(13, iqbVar)) {
                                    return false;
                                }
                            } else if (!z) {
                                if (facVar.id != 1) {
                                    if (!iqbVar.creator && (((jqbVar = iqbVar.admin_rights) == null || (!jqbVar.delete_messages && (!z2 || (!iqbVar.megagroup && !jqbVar.post_messages)))) && (!iqbVar.megagroup || !z2))) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            }
                        }
                    } else if (!z && !facVar.out && gd2.T(iqbVar)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public static mfc r1(z77 z77Var) {
        fac facVar;
        if (z77Var != null && (facVar = z77Var.k) != null) {
            mfc mfcVar = z77Var.a1;
            if (mfcVar != null) {
                return mfcVar;
            }
            return s1(facVar);
        }
        return null;
    }

    public static int r2(TLRPC.TL_document tL_document) {
        if (tL_document != null) {
            int size = tL_document.attributes.size();
            for (int i = 0; i < size; i++) {
                jvb jvbVar = tL_document.attributes.get(i);
                if (jvbVar instanceof qvb) {
                    return jvbVar.w;
                }
            }
        }
        return 0;
    }

    public static boolean r5(fac facVar) {
        if (q3(facVar)) {
            if (facVar.ephemeralReceiverBotId == -1 || facVar.ephemeralAnchorMsgId != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static mfc s1(fac facVar) {
        mfc mfcVar = facVar.media;
        if (mfcVar != null && !(mfcVar instanceof egc) && !mfcVar.extended_media.isEmpty() && (facVar.media.extended_media.get(0) instanceof hfc)) {
            return ((hfc) facVar.media.extended_media.get(0)).media;
        }
        return facVar.media;
    }

    public static boolean s3(fac facVar) {
        if (q3(facVar) && !r5(facVar)) {
            return true;
        }
        return false;
    }

    public static void s6(ArrayList arrayList, List list) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) arrayList.get(i);
            if (photoSize != null) {
                int size2 = list.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size2) {
                        TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) list.get(i2);
                        if (!(photoSize2 instanceof TLRPC.TL_photoSizeEmpty) && !(photoSize2 instanceof TLRPC.TL_photoCachedSize) && photoSize2 != null && photoSize2.type.equals(photoSize.type)) {
                            photoSize.location = photoSize2.location;
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
    }

    public static double t2(ocd ocdVar) {
        if (ocdVar == null) {
            return 0.0d;
        }
        int size = ocdVar.attributes.size();
        for (int i = 0; i < size; i++) {
            jvb jvbVar = ocdVar.attributes.get(i);
            if (jvbVar instanceof qvb) {
                return jvbVar.duration;
            }
            if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                return jvbVar.duration;
            }
        }
        return 0.0d;
    }

    public static boolean t3(int i) {
        if ((i & 1879048192) == 1610612736) {
            return true;
        }
        return false;
    }

    public static void t5(fac facVar, fac facVar2) {
        if (facVar != null && facVar2 != null) {
            facVar2.via_bot_id = facVar.via_bot_id;
            facVar2.via_bot_name = facVar.via_bot_name;
            int i = facVar.flags & 2048;
            int i2 = facVar2.flags;
            if (i != 0) {
                facVar2.flags = i2 | 2048;
            } else {
                facVar2.flags = i2 & (-2049);
            }
        }
    }

    public static void t6(hgc hgcVar, apc apcVar) {
        soc socVar;
        ArrayList<uoc> arrayList;
        ArrayList arrayList2;
        byte[] bArr;
        ArrayList<uoc> arrayList3;
        if (hgcVar != null && apcVar != null) {
            int i = apcVar.flags & 2;
            boolean z = apcVar.min;
            if (i != 0) {
                if (z && (arrayList3 = hgcVar.results.results) != null) {
                    int size = arrayList3.size();
                    arrayList2 = null;
                    bArr = null;
                    for (int i2 = 0; i2 < size; i2++) {
                        uoc uocVar = hgcVar.results.results.get(i2);
                        if (uocVar.chosen) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(uocVar.option);
                        }
                        if (uocVar.correct) {
                            bArr = uocVar.option;
                        }
                    }
                } else {
                    arrayList2 = null;
                    bArr = null;
                }
                apc apcVar2 = hgcVar.results;
                ArrayList<uoc> arrayList4 = apcVar.results;
                apcVar2.results = arrayList4;
                if (arrayList2 != null || bArr != null) {
                    int size2 = arrayList4.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        uoc uocVar2 = hgcVar.results.results.get(i3);
                        if (arrayList2 != null) {
                            int size3 = arrayList2.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size3) {
                                    break;
                                } else if (Arrays.equals(uocVar2.option, (byte[]) arrayList2.get(i4))) {
                                    uocVar2.chosen = true;
                                    arrayList2.remove(i4);
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList2 = null;
                            }
                        }
                        if (bArr != null && Arrays.equals(uocVar2.option, bArr)) {
                            uocVar2.correct = true;
                            bArr = null;
                        }
                        if (arrayList2 == null && bArr == null) {
                            break;
                        }
                    }
                }
                hgcVar.results.flags |= 2;
            } else if (!z && (socVar = hgcVar.poll) != null && socVar.hide_results_until_close && ((arrayList = apcVar.results) == null || arrayList.isEmpty())) {
                hgcVar.results.results = new ArrayList<>();
                apc apcVar3 = hgcVar.results;
                apcVar3.flags = o3h.b(apcVar3.flags, 2, false);
            }
            if ((apcVar.flags & 4) != 0) {
                apc apcVar4 = hgcVar.results;
                apcVar4.total_voters = apcVar.total_voters;
                apcVar4.flags |= 4;
            }
            if ((apcVar.flags & 8) != 0) {
                apc apcVar5 = hgcVar.results;
                apcVar5.recent_voters = apcVar.recent_voters;
                apcVar5.flags |= 8;
            }
            if ((apcVar.flags & 16) != 0) {
                apc apcVar6 = hgcVar.results;
                apcVar6.solution = apcVar.solution;
                apcVar6.solution_entities = apcVar.solution_entities;
                apcVar6.flags |= 16;
            }
            if (!apcVar.min) {
                apc apcVar7 = hgcVar.results;
                apcVar7.has_unread_votes = apcVar.has_unread_votes;
                apcVar7.can_view_stats = apcVar.can_view_stats;
            }
        }
    }

    public static String u0(TLRPC.Document document, boolean z) {
        String str;
        if (document != null && !"audio/ogg".equals(document.mime_type)) {
            int size = document.attributes.size();
            for (int i = 0; i < size; i++) {
                jvb jvbVar = document.attributes.get(i);
                if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                    if (!jvbVar.voice) {
                        String str2 = jvbVar.performer;
                        String str3 = jvbVar.title;
                        if (!TextUtils.isEmpty(str2)) {
                            for (int i2 = 0; i2 < 14; i2++) {
                                str2 = str2.replace(y3[i2], " ");
                            }
                        }
                        if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3)) {
                            try {
                                StringBuilder sb = new StringBuilder();
                                sb.append("athumb://itunes.apple.com/search?term=");
                                sb.append(URLEncoder.encode(str2 + " - " + str3, "UTF-8"));
                                sb.append("&entity=song&limit=4");
                                if (z) {
                                    str = "&s=1";
                                } else {
                                    str = "";
                                }
                                sb.append(str);
                                return sb.toString();
                            } catch (Exception unused) {
                                continue;
                            }
                        } else {
                            return null;
                        }
                    } else {
                        return null;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static long u1(mfc mfcVar) {
        TLRPC.Document document;
        tcd tcdVar;
        if ((mfcVar instanceof ogc) && (tcdVar = mfcVar.webpage) != null) {
            document = tcdVar.document;
        } else if (mfcVar instanceof wfc) {
            document = mfcVar.game.document;
        } else if (mfcVar != null) {
            document = mfcVar.document;
        } else {
            document = null;
        }
        if (document != null) {
            return document.size;
        }
        return 0L;
    }

    public static int[] u2(ocd ocdVar) {
        if (ocdVar == null) {
            return null;
        }
        int size = ocdVar.attributes.size();
        for (int i = 0; i < size; i++) {
            jvb jvbVar = ocdVar.attributes.get(i);
            if (jvbVar instanceof ovb) {
                return new int[]{jvbVar.w, jvbVar.h};
            }
            if (jvbVar instanceof qvb) {
                return new int[]{jvbVar.w, jvbVar.h};
            }
        }
        return null;
    }

    public static boolean v4(TLRPC.Document document) {
        if (document != null && "video/mp4".equals(document.mime_type)) {
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                jvb jvbVar = document.attributes.get(i3);
                if (jvbVar instanceof qvb) {
                    i = jvbVar.w;
                    i2 = jvbVar.h;
                    z = jvbVar.round_message;
                }
            }
            if (z && i <= 1280 && i2 <= 1280) {
                return true;
            }
        }
        return false;
    }

    public static StaticLayout v5(CharSequence charSequence, TextPaint textPaint, int i, float f, float f2, boolean z, Layout.Alignment alignment, boolean z2) {
        if (i <= 0) {
            i = 1;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            StaticLayout.Builder alignment2 = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setLineSpacing(f2, f).setBreakStrategy(!z2 ? 1 : 0).setHyphenationFrequency(0).setAlignment(alignment);
            if (z) {
                alignment2.setIncludePad(false);
            }
            if (i2 >= 28) {
                alignment2.setUseLineSpacingFromFallbacks(false);
            }
            StaticLayout build = alignment2.build();
            for (int i3 = 0; i3 < build.getLineCount(); i3++) {
                if (build.getLineRight(i3) > i) {
                    StaticLayout.Builder alignment3 = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setLineSpacing(f2, f).setBreakStrategy(0).setHyphenationFrequency(0).setAlignment(alignment);
                    if (z) {
                        alignment3.setIncludePad(false);
                    }
                    if (Build.VERSION.SDK_INT >= 28) {
                        alignment3.setUseLineSpacingFromFallbacks(false);
                    }
                    return alignment3.build();
                }
            }
            return build;
        }
        return new StaticLayout(charSequence, textPaint, i, alignment, f, f2, false);
    }

    public static void v6(fac facVar, ygc ygcVar) {
        if (facVar != null && ygcVar != null) {
            ygc ygcVar2 = facVar.reactions;
            if (ygcVar2 != null) {
                int size = ygcVar2.results.size();
                boolean z = false;
                for (int i = 0; i < size; i++) {
                    rqc rqcVar = facVar.reactions.results.get(i);
                    int size2 = ygcVar.results.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        rqc rqcVar2 = ygcVar.results.get(i2);
                        if (q99.g(rqcVar.reaction, rqcVar2.reaction)) {
                            if (!z && ygcVar.min && rqcVar.chosen) {
                                rqcVar2.chosen = true;
                                z = true;
                            }
                            rqcVar2.lastDrawnPosition = rqcVar.lastDrawnPosition;
                        }
                    }
                    if (rqcVar.chosen) {
                        z = true;
                    }
                }
            }
            facVar.reactions = ygcVar;
            facVar.flags |= 1048576;
        }
    }

    public static long w0(fac facVar) {
        bnc bncVar = facVar.peer_id;
        if (bncVar != null) {
            return bncVar.channel_id;
        }
        return 0L;
    }

    public static CharSequence w2() {
        if (B3 == null) {
            B3 = new SpannableStringBuilder("g");
            fn2 fn2Var = new fn2(2131232175, 0);
            fn2Var.L = 0.7f;
            fn2Var.M = 0.7f;
            B3.setSpan(fn2Var, 0, 1, 33);
        }
        return B3;
    }

    public static boolean w4(fac facVar) {
        if ((s1(facVar) instanceof ogc) && s1(facVar).webpage != null) {
            return v4(s1(facVar).webpage.document);
        }
        if (s1(facVar) != null && v4(s1(facVar).document)) {
            return true;
        }
        return false;
    }

    public static StaticLayout w5(CharSequence charSequence, TextPaint textPaint, int i, float f, boolean z) {
        return v5(charSequence, textPaint, i, 1.0f, f, z, Layout.Alignment.ALIGN_NORMAL, false);
    }

    public static CharSequence x6() {
        CharSequence[] charSequenceArr = A3;
        if (charSequenceArr == null) {
            charSequenceArr = new CharSequence[2];
            A3 = charSequenceArr;
        }
        if (charSequenceArr[0] == null) {
            charSequenceArr[0] = new SpannableStringBuilder("u");
            fn2 fn2Var = new fn2(2131231984, 0);
            fn2Var.K = 0.9f;
            fn2Var.r = 0.0f;
            fn2Var.s = pm.M(1.0f);
            ((SpannableStringBuilder) A3[0]).setSpan(fn2Var, 0, 1, 33);
        }
        return A3[0];
    }

    public static boolean y(TLRPC.Document document) {
        String str;
        if (document != null && (str = document.mime_type) != null) {
            if ((k3(document) && (str.equalsIgnoreCase("image/png") || str.equalsIgnoreCase("image/jpg") || str.equalsIgnoreCase("image/jpeg"))) || (Build.VERSION.SDK_INT >= 26 && str.equalsIgnoreCase("image/heic"))) {
                for (int i = 0; i < document.attributes.size(); i++) {
                    jvb jvbVar = document.attributes.get(i);
                    if (jvbVar instanceof ovb) {
                        ovb ovbVar = (ovb) jvbVar;
                        if (ovbVar.w >= 6000 || ovbVar.h >= 6000) {
                            return false;
                        }
                        return true;
                    }
                }
            } else {
                boolean z = n21.a;
            }
        }
        return false;
    }

    public static long z1(fac facVar) {
        bnc bncVar;
        if (facVar == null || (bncVar = facVar.saved_peer_id) == null) {
            return 0L;
        }
        long j = bncVar.chat_id;
        if (j == 0) {
            j = bncVar.channel_id;
            if (j == 0) {
                return bncVar.user_id;
            }
        }
        return -j;
    }

    public static boolean z3(fac facVar) {
        if ((facVar.flags & 4) != 0 && facVar.fwd_from != null) {
            return true;
        }
        return false;
    }

    public static boolean z4(fac facVar) {
        if (facVar instanceof TLRPC.TL_message_secret) {
            if (((s1(facVar) instanceof fgc) || w4(facVar) || Z4(facVar)) && s1(facVar).ttl_seconds != 0) {
                return true;
            }
            return false;
        } else if (facVar instanceof thc) {
            if (((s1(facVar) instanceof fgc) || (s1(facVar) instanceof rfc)) && s1(facVar).ttl_seconds != 0) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public final int A0() {
        if (z2()) {
            return pm.M(52.0f);
        }
        return 0;
    }

    public final boolean A2() {
        mfc mfcVar = this.k.media;
        if (mfcVar != null && !(mfcVar instanceof egc) && !mfcVar.extended_media.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean A4() {
        int i;
        fac facVar = this.k;
        if (facVar.send_state != 2 || facVar.id >= 0) {
            if (this.r1 && facVar.id > 0) {
                int i2 = facVar.date;
                int currentTime = ConnectionsManager.getInstance(this.K1).getCurrentTime();
                if (this.k.video_processing_pending) {
                    i = 300;
                } else {
                    i = 60;
                }
                if (i2 < currentTime - i) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public boolean A5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.A5():boolean");
    }

    public final boolean B() {
        if (P2(true)) {
            return true;
        }
        TLRPC.Document I0 = I0();
        if (I0 != null && !(I0 instanceof TLRPC.TL_documentEncrypted)) {
            if (oia.w0) {
                return true;
            }
            for (int i = 0; i < I0.attributes.size(); i++) {
                jvb jvbVar = I0.attributes.get(i);
                if (jvbVar instanceof qvb) {
                    return jvbVar.supports_streaming;
                }
            }
            if (oia.x0 && "video/x-matroska".equals(I0.mime_type)) {
                return true;
            }
        }
        return false;
    }

    public final int B0() {
        if (oia.B0 && !c4() && d3()) {
            return pm.M(3.0f);
        }
        return 0;
    }

    public final java.lang.String B1(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.B1(boolean):java.lang.String");
    }

    public final boolean B2() {
        mfc mfcVar = this.k.media;
        if (mfcVar == null || (mfcVar instanceof egc) || mfcVar.extended_media.isEmpty() || !(this.k.media.extended_media.get(0) instanceof ifc)) {
            return false;
        }
        return true;
    }

    public final boolean B3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.B3():boolean");
    }

    public final boolean B4() {
        fac facVar = this.k;
        if (facVar.send_state == 1 && facVar.id < 0) {
            return true;
        }
        return false;
    }

    public final boolean B5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.B5():boolean");
    }

    public final boolean C() {
        if (this.k != null && !this.R2 && !this.M2 && h5()) {
            fac facVar = this.k;
            if (facVar.voiceTranscriptionFinal && !TextUtils.isEmpty(facVar.voiceTranscription)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean C2() {
        ArrayList arrayList = this.b2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean C3() {
        fac facVar = this.k;
        if (facVar == null) {
            return false;
        }
        bnc bncVar = facVar.peer_id;
        iqb iqbVar = null;
        if (bncVar != null) {
            long j = bncVar.channel_id;
            if (j != 0) {
                iqbVar = x0(null, null, j);
            }
        }
        if (!(this.k.from_id instanceof snc) || !gd2.T(iqbVar) || !iqbVar.megagroup) {
            return false;
        }
        return true;
    }

    public final boolean C4() {
        int i;
        iqb O0;
        Boolean bool = this.u2;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.k != null && (((i = this.D) == 1 || i == 3 || i == 9 || i == 8 || i == 5) && !this.B0 && !this.k2 && !c4())) {
            fac facVar = this.k;
            if (facVar.send_state == 0) {
                if (!facVar.restriction_reason.isEmpty()) {
                    for (int i2 = 0; i2 < this.k.restriction_reason.size(); i2++) {
                        rrc rrcVar = this.k.restriction_reason.get(i2);
                        if ("sensitive".equals(rrcVar.reason)) {
                            if (!"all".equals(rrcVar.platform)) {
                                if ("android".equals(rrcVar.platform) || "android-ios".equals(rrcVar.platform) || "ios-android".equals(rrcVar.platform)) {
                                    a.t();
                                    if (!n21.a()) {
                                    }
                                }
                                if ("android-all".equals(rrcVar.platform)) {
                                }
                            }
                            this.u2 = Boolean.TRUE;
                            return true;
                        }
                    }
                }
                if (E0(this.k) < 0 && (O0 = gg7.w1(this.K1).O0(Long.valueOf(-E0(this.k)))) != null && O0.restriction_reason != null) {
                    for (int i3 = 0; i3 < O0.restriction_reason.size(); i3++) {
                        rrc rrcVar2 = O0.restriction_reason.get(i3);
                        if ("sensitive".equals(rrcVar2.reason)) {
                            if (!"all".equals(rrcVar2.platform)) {
                                if ("android".equals(rrcVar2.platform) || "android-ios".equals(rrcVar2.platform) || "ios-android".equals(rrcVar2.platform)) {
                                    a.t();
                                    if (!n21.a()) {
                                    }
                                }
                                if ("android-all".equals(rrcVar2.platform)) {
                                }
                            }
                            this.u2 = Boolean.TRUE;
                            return true;
                        }
                    }
                }
                this.u2 = Boolean.FALSE;
            }
        }
        return false;
    }

    public final boolean C5() {
        if (!this.k2) {
            if (!B2()) {
                fac facVar = this.k;
                if (facVar instanceof TLRPC.TL_message_secret) {
                    int max = Math.max(facVar.ttl, s1(facVar).ttl_seconds);
                    if (max > 0) {
                        if ((((s1(this.k) instanceof fgc) || Z4(this.k) || H3(this.k)) && max <= 60) || u4()) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                } else if ((facVar instanceof thc) && s1(facVar) != null && s1(this.k).ttl_seconds != 0) {
                    if ((s1(this.k) instanceof fgc) || (s1(this.k) instanceof rfc)) {
                        return true;
                    }
                    return false;
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean D() {
        if (this.D != 17) {
            return false;
        }
        mfc s1 = s1(this.k);
        if (!(s1 instanceof hgc)) {
            return false;
        }
        return E((hgc) s1);
    }

    public final long D0() {
        return E0(this.k);
    }

    public final String D1(boolean z) {
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            for (int i = 0; i < L0.attributes.size(); i++) {
                jvb jvbVar = L0.attributes.get(i);
                if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                    if (jvbVar.voice) {
                        if (!z) {
                            return null;
                        }
                        return rf6.s(this.k.date, true);
                    }
                    String str = jvbVar.title;
                    if (str != null && str.length() != 0) {
                        return str;
                    }
                    String D = le4.D(L0);
                    if (TextUtils.isEmpty(D) && z) {
                        return rf6.M0(2131753853, null);
                    }
                    return D;
                } else if ((jvbVar instanceof qvb) && jvbVar.round_message) {
                    boolean o4 = o4(this.k);
                    fac facVar = this.k;
                    if (o4) {
                        StringBuilder sb = new StringBuilder("/");
                        String O1 = O1(facVar);
                        if (O1 == null) {
                            b69 c = c69.f(this.K1).c(N1(this.k));
                            if (c != null) {
                                O1 = c.b;
                            } else {
                                O1 = "";
                            }
                        }
                        sb.append(O1);
                        return rf6.a0(null, null, 2131752669, sb.toString());
                    }
                    return rf6.s(facVar.date, true);
                }
            }
            String D2 = le4.D(L0);
            if (!TextUtils.isEmpty(D2)) {
                return D2;
            }
        }
        return rf6.M0(2131753853, null);
    }

    public final boolean D2() {
        fac facVar;
        if (!this.G0 && !this.k2 && (facVar = this.k) != null) {
            if (!this.P2) {
                TLRPC.ReplyMarkup replyMarkup = facVar.reply_markup;
                if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                    return true;
                }
            }
            if (this.r2 != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean D3() {
        fac facVar = this.k;
        if ((facVar.from_id instanceof wnc) && !facVar.post) {
            return true;
        }
        return false;
    }

    public final boolean D4() {
        fac facVar = this.k;
        if (facVar.send_state != 0 && facVar.id <= 0) {
            return false;
        }
        return true;
    }

    public boolean D5() {
        jfc jfcVar;
        if (this.D != 23 || u3()) {
            if (E0(this.k) != 489000) {
                boolean z = this.o2;
                fac facVar = this.k;
                int i = this.K1;
                if (z) {
                    if (facVar != null && facVar.fwd_from != null) {
                        long e = zhf.h(i).e();
                        long Y1 = Y1(e, this.k);
                        long n = nth.n(this.k.fwd_from.saved_from_peer);
                        if (n >= 0) {
                            n = nth.n(this.k.fwd_from.from_id);
                        }
                        if (n == 0) {
                            if (Y1 >= 0 && Y1 != 2666000) {
                                return true;
                            }
                            return false;
                        } else if (Y1 != n && n != e) {
                            return true;
                        } else {
                            return false;
                        }
                    }
                    return false;
                } else if (((facVar.flags & 4) != 0 || (r1(this) instanceof egc)) && (jfcVar = this.k.fwd_from) != null && !jfcVar.imported) {
                    bnc bncVar = jfcVar.saved_from_peer;
                    if (bncVar != null) {
                        bnc bncVar2 = jfcVar.from_id;
                        if ((bncVar2 instanceof snc) && bncVar.channel_id == bncVar2.channel_id) {
                            return false;
                        }
                    }
                    if (zhf.h(i).e() != E0(this.k)) {
                        return true;
                    }
                    return false;
                } else {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public final Long E1() {
        ygc ygcVar;
        ArrayList<dhc> arrayList;
        fac facVar = this.k;
        if (facVar == null || (ygcVar = facVar.reactions) == null || (arrayList = ygcVar.top_reactors) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            dhc dhcVar = arrayList.get(i);
            i++;
            dhc dhcVar2 = dhcVar;
            if (dhcVar2 != null && dhcVar2.my) {
                if (dhcVar2.anonymous) {
                    return 2666000L;
                }
                bnc bncVar = dhcVar2.peer_id;
                if (bncVar != null) {
                    return Long.valueOf(nth.n(bncVar));
                }
            }
        }
        return null;
    }

    public final boolean E2() {
        mfc mfcVar;
        if ((!this.k2 && (((mfcVar = this.k.media) != null && mfcVar.spoiler) || C5())) || L3()) {
            return true;
        }
        return false;
    }

    public final boolean E3() {
        return H3(this.k);
    }

    public final boolean E4() {
        if (this.R0 != null) {
            return true;
        }
        return false;
    }

    public boolean E5() {
        fac facVar;
        jfc jfcVar;
        if (!this.k2 && !this.Y2 && E0(this.k) != 489000) {
            boolean z = this.o2;
            int i = this.K1;
            if (z) {
                long j = zhf.h(i).n;
                long Y1 = Y1(j, this.k);
                if (Y1 != j && Y1 != 2666000 && (facVar = this.k) != null && (jfcVar = facVar.fwd_from) != null) {
                    if (jfcVar.from_id != null || jfcVar.saved_from_id != null) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (this.D != 27 && !E4() && !this.D2 && !this.t1 && !this.r1 && this.T == 0) {
                if (this.q2 != 2) {
                    fac facVar2 = this.k;
                    if (!facVar2.noforwards) {
                        if (facVar2.fwd_from != null && !c4()) {
                            fac facVar3 = this.k;
                            if (facVar3.fwd_from.saved_from_peer != null && E0(facVar3) == zhf.h(i).e()) {
                                return true;
                            }
                        }
                        int i2 = this.D;
                        if (i2 != 13 && i2 != 15 && i2 != 19) {
                            jfc jfcVar2 = this.k.fwd_from;
                            if (jfcVar2 == null || !(jfcVar2.from_id instanceof snc) || c4()) {
                                if (D3()) {
                                    s8d b2 = gg7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
                                    if (b2 == null || !b2.bot || (!"reviews_bot".equals(iif.p(b2)) && !"ReviewInsightsBot".equals(iif.p(b2)))) {
                                        if (!(s1(this.k) instanceof vfc) && s1(this.k) != null) {
                                            if (!(s1(this.k) instanceof ogc) || (s1(this.k).webpage instanceof edd)) {
                                                if (b2 == null || !b2.bot || A2()) {
                                                    if (!b4()) {
                                                        if (!(s1(this.k) instanceof wfc)) {
                                                            if ((!(s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) || A2()) && !(s1(this.k) instanceof ogc)) {
                                                                bnc bncVar = this.k.peer_id;
                                                                iqb iqbVar = null;
                                                                if (bncVar != null) {
                                                                    long j2 = bncVar.channel_id;
                                                                    if (j2 != 0) {
                                                                        iqbVar = x0(null, null, j2);
                                                                    }
                                                                }
                                                                if (gd2.T(iqbVar) && iqbVar.megagroup && gd2.t0(iqbVar) && !(s1(this.k) instanceof nfc) && !(s1(this.k) instanceof xfc)) {
                                                                    return true;
                                                                }
                                                                return false;
                                                            }
                                                            return true;
                                                        }
                                                        return true;
                                                    }
                                                    return false;
                                                }
                                                return true;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    return true;
                                }
                                fac facVar4 = this.k;
                                if ((facVar4.from_id instanceof snc) || facVar4.post) {
                                    if (!(s1(facVar4) instanceof ogc) || c4()) {
                                        if (!N4()) {
                                            fac facVar5 = this.k;
                                            if (facVar5.peer_id.channel_id != 0) {
                                                if (facVar5.via_bot_id != 0 || facVar5.reply_to != null) {
                                                    int i3 = this.D;
                                                    if (i3 != 13 && i3 != 15) {
                                                        return true;
                                                    }
                                                    return false;
                                                }
                                                return true;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    return true;
                                }
                                return false;
                            }
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final boolean F() {
        int i;
        if (this.k.action == null) {
            if (!I2()) {
                z77 z77Var = this.C;
                if (z77Var == null || z77Var.k.replies == null) {
                    ihc ihcVar = this.k.reply_to;
                    if (ihcVar != null) {
                        i = ihcVar.reply_to_top_id;
                    } else {
                        i = 0;
                    }
                    if (i != 0) {
                        return true;
                    }
                } else {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public final String F0() {
        if (!h3()) {
            return null;
        }
        pfc pfcVar = (pfc) s1(this.k);
        if (TextUtils.isEmpty(pfcVar.emoticon)) {
            return "🎲";
        }
        return pfcVar.emoticon.replace("️", "");
    }

    public final int F1() {
        int i;
        int M;
        int i2;
        if (this.t1 && (i2 = this.e2) > 0) {
            return i2;
        }
        if (pm.S1()) {
            if (this.D == 36) {
                Point point = pm.q;
                i = point.x;
                if (!pm.E) {
                    if (!pm.R1() || i > point.y) {
                        M = pm.o1(i, 0, 0);
                    } else {
                        return i;
                    }
                } else {
                    return i;
                }
            } else {
                return pm.S0();
            }
        } else {
            Point point2 = pm.q;
            i = point2.x;
            if (i > point2.y) {
                M = pm.M(50.0f);
            } else {
                return i;
            }
        }
        return i - M;
    }

    public final boolean F2() {
        fac facVar = this.k;
        if (facVar != null && facVar.entities != null) {
            for (int i = 0; i < this.k.entities.size(); i++) {
                if (!(this.k.entities.get(i) instanceof nec)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean F4() {
        fac facVar = this.k;
        if (facVar != null) {
            gac gacVar = facVar.action;
            if ((gacVar instanceof hdc) || (gacVar instanceof ldc)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean F5() {
        long E0 = E0(this.k);
        int i = this.K1;
        if (gd2.o0(i, E0) && d1() != zhf.h(i).e() && !c4()) {
            return true;
        }
        return false;
    }

    public final int G0() {
        if (s1(this.k) instanceof pfc) {
            return ((pfc) s1(this.k)).value;
        }
        return -1;
    }

    public final boolean G2(p99 p99Var) {
        if (H2() && p99Var != null) {
            for (int i = 0; i < this.k.reactions.results.size(); i++) {
                if (p99Var.f(this.k.reactions.results.get(i).reaction)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean G4() {
        int i = this.D;
        if (i != 1000) {
            if (i != 13) {
                return false;
            }
            return true;
        }
        TLRPC.Document L0 = L0();
        if (!H4(L0) && !b5(L0)) {
            return false;
        }
        return true;
    }

    public final void H() {
        pn[] pnVarArr;
        int i;
        this.n = null;
        this.o = null;
        if (this.P1 == 1 && !(s1(this.k) instanceof ogc) && !(s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) && ((s1(this.k) instanceof vfc) || s1(this.k) == null)) {
            fac facVar = this.k;
            if (facVar.grouped_id == 0) {
                boolean isEmpty = facVar.entities.isEmpty();
                int i2 = this.K1;
                if (isEmpty) {
                    String str = this.v;
                    int indexOf = TextUtils.indexOf(str, "🏻");
                    if (indexOf >= 0) {
                        this.u = "_c1";
                        str = str.subSequence(0, indexOf);
                    } else {
                        indexOf = TextUtils.indexOf(str, "🏼");
                        if (indexOf >= 0) {
                            this.u = "_c2";
                            str = str.subSequence(0, indexOf);
                        } else {
                            indexOf = TextUtils.indexOf(str, "🏽");
                            if (indexOf >= 0) {
                                this.u = "_c3";
                                str = str.subSequence(0, indexOf);
                            } else {
                                indexOf = TextUtils.indexOf(str, "🏾");
                                if (indexOf >= 0) {
                                    this.u = "_c4";
                                    str = str.subSequence(0, indexOf);
                                } else {
                                    indexOf = TextUtils.indexOf(str, "🏿");
                                    if (indexOf >= 0) {
                                        this.u = "_c5";
                                        str = str.subSequence(0, indexOf);
                                    } else {
                                        this.u = "";
                                    }
                                }
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(this.u) && (i = indexOf + 2) < this.v.length()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str.toString());
                        CharSequence charSequence = this.v;
                        sb.append(charSequence.subSequence(i, charSequence.length()).toString());
                        str = sb.toString();
                    }
                    if (TextUtils.isEmpty(this.u) || pz3.k.contains(str.toString())) {
                        this.n = cw6.e0(i2).W(str);
                    }
                } else if (this.k.entities.size() == 1 && (this.k.entities.get(0) instanceof nec)) {
                    try {
                        Long valueOf = Long.valueOf(((nec) this.k.entities.get(0)).document_id);
                        this.o = valueOf;
                        TLRPC.Document e = en.e(i2, valueOf.longValue());
                        this.n = e;
                        if (e == null) {
                            CharSequence charSequence2 = this.v;
                            if ((charSequence2 instanceof Spanned) && (pnVarArr = (pn[]) ((Spanned) charSequence2).getSpans(0, charSequence2.length(), pn.class)) != null && pnVarArr.length == 1) {
                                this.n = pnVarArr[0].document;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        if (this.n == null && this.o == null) {
            o0(null);
        } else if (G4()) {
            this.D = 13;
        } else if (V2()) {
            this.D = 15;
        } else {
            this.D = 1000;
        }
    }

    public defpackage.trc H0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.H0():trc");
    }

    public final boolean H2() {
        ygc ygcVar = this.k.reactions;
        if (ygcVar != null && !ygcVar.results.isEmpty()) {
            return true;
        }
        return false;
    }

    public final ha7 H5() {
        fac facVar;
        z77 z77Var = this.C;
        if (z77Var != null && (facVar = z77Var.k) != null) {
            b1d b1dVar = facVar.suggested_post;
            if (b1dVar != null) {
                return ha7.b(b1dVar);
            }
            gac gacVar = facVar.action;
            if (gacVar instanceof udc) {
                udc udcVar = (udc) gacVar;
                return new ha7(wk.m(udcVar.price), udcVar.schedule_date);
            }
        }
        return null;
    }

    public final void I(int[] iArr) {
        Integer valueOf;
        int length;
        int length2;
        int length3;
        int length4;
        int length5;
        boolean z;
        boolean z2;
        TextPaint textPaint;
        if (iArr == null) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(iArr[0]);
        }
        int i = -1;
        if (valueOf != null && valueOf.intValue() >= 1 && this.k != null && !F2()) {
            CharSequence charSequence = this.v;
            tx3[] tx3VarArr = (tx3[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), tx3.class);
            CharSequence charSequence2 = this.v;
            pn[] pnVarArr = (pn[]) ((Spannable) charSequence2).getSpans(0, charSequence2.length(), pn.class);
            int intValue = valueOf.intValue();
            if (tx3VarArr == null) {
                length = 0;
            } else {
                length = tx3VarArr.length;
            }
            if (pnVarArr == null) {
                length2 = 0;
            } else {
                length2 = pnVarArr.length;
            }
            this.P1 = Math.max(intValue, length + length2);
            if (pnVarArr == null) {
                length3 = 0;
            } else {
                length3 = pnVarArr.length;
            }
            this.R1 = length3;
            this.Q1 = 0;
            if (pnVarArr != null) {
                for (pn pnVar : pnVarArr) {
                    if (!pnVar.standard) {
                        this.Q1++;
                    }
                }
            }
            int i2 = this.P1;
            if (tx3VarArr == null) {
                length4 = 0;
            } else {
                length4 = tx3VarArr.length;
            }
            int i3 = i2 - length4;
            if (pnVarArr == null) {
                length5 = 0;
            } else {
                length5 = pnVarArr.length;
            }
            if (i3 - length5 > 0) {
                z = true;
            } else {
                z = false;
            }
            this.O1 = z;
            if (i2 != 0 && !z) {
                int i4 = this.Q1;
                if (i2 == i4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i5 = 2;
                switch (Math.max(i2, i4)) {
                    case 0:
                    case 1:
                    case 2:
                        TextPaint[] textPaintArr = ave.s2;
                        if (z2) {
                            textPaint = textPaintArr[0];
                        } else {
                            textPaint = textPaintArr[2];
                        }
                        i5 = 1;
                        break;
                    case 3:
                        TextPaint[] textPaintArr2 = ave.s2;
                        if (z2) {
                            textPaint = textPaintArr2[1];
                        } else {
                            textPaint = textPaintArr2[3];
                        }
                        i5 = 1;
                        break;
                    case 4:
                        TextPaint[] textPaintArr3 = ave.s2;
                        if (z2) {
                            textPaint = textPaintArr3[2];
                        } else {
                            textPaint = textPaintArr3[4];
                        }
                        i5 = 1;
                        break;
                    case 5:
                        TextPaint[] textPaintArr4 = ave.s2;
                        if (z2) {
                            textPaint = textPaintArr4[3];
                            break;
                        } else {
                            textPaint = textPaintArr4[5];
                            break;
                        }
                    case 6:
                        TextPaint[] textPaintArr5 = ave.s2;
                        if (z2) {
                            textPaint = textPaintArr5[4];
                            break;
                        } else {
                            textPaint = textPaintArr5[5];
                            break;
                        }
                    default:
                        if (this.P1 > 9) {
                            i = 0;
                        }
                        textPaint = ave.s2[5];
                        i5 = i;
                        break;
                }
                int textSize = (int) (textPaint.getTextSize() + pm.M(4.0f));
                if (tx3VarArr != null && tx3VarArr.length > 0) {
                    for (tx3 tx3Var : tx3VarArr) {
                        tx3Var.a = textPaint.getFontMetricsInt();
                        tx3Var.c = textSize;
                    }
                }
                if (pnVarArr != null && pnVarArr.length > 0) {
                    for (int i6 = 0; i6 < pnVarArr.length; i6++) {
                        pnVarArr[i6].replaceFontMetrics(textPaint.getFontMetricsInt(), textSize, i5);
                        pnVarArr[i6].full = true;
                    }
                    return;
                }
                return;
            } else if (pnVarArr != null && pnVarArr.length > 0) {
                for (int i7 = 0; i7 < pnVarArr.length; i7++) {
                    pnVarArr[i7].replaceFontMetrics(ave.i2.getFontMetricsInt(), (int) (ave.i2.getTextSize() + pm.M(4.0f)), -1);
                    pnVarArr[i7].full = false;
                }
                return;
            } else {
                return;
            }
        }
        CharSequence charSequence3 = this.v;
        pn[] pnVarArr2 = (pn[]) ((Spannable) charSequence3).getSpans(0, charSequence3.length(), pn.class);
        if (pnVarArr2 != null && pnVarArr2.length > 0) {
            this.R1 = pnVarArr2.length;
            for (int i8 = 0; i8 < pnVarArr2.length; i8++) {
                pnVarArr2[i8].replaceFontMetrics(ave.i2.getFontMetricsInt(), (int) (ave.i2.getTextSize() + pm.M(4.0f)), -1);
                pnVarArr2[i8].full = false;
            }
            return;
        }
        this.R1 = 0;
    }

    public final TLRPC.Document I0() {
        aof aofVar;
        TLRPC.Document document = this.n;
        if (document != null) {
            return document;
        }
        if (P2(true) && (aofVar = this.p3) != null) {
            return aofVar.g;
        }
        return J0(this.k);
    }

    public final long I1() {
        if (this.D != 17) {
            return 0L;
        }
        mfc s1 = s1(this.k);
        if (!(s1 instanceof hgc)) {
            return 0L;
        }
        return ((hgc) s1).poll.id;
    }

    public final boolean I2() {
        fhc fhcVar = this.k.replies;
        if (fhcVar != null && fhcVar.replies > 0) {
            return true;
        }
        return false;
    }

    public final boolean I3() {
        if (this.D == 26) {
            return true;
        }
        return false;
    }

    public final boolean J() {
        CharSequence charSequence;
        s8d s8dVar;
        TextPaint textPaint;
        int[] iArr;
        int F1;
        float f;
        int M;
        int i = this.D;
        if ((i == 0 || i == 19 || i == 36) && this.k.peer_id != null && (charSequence = this.v) != null && (charSequence.length() != 0 || this.Z1)) {
            if (this.S1) {
                if (pm.S1() && this.T != 0) {
                    F1 = pm.M(530.0f);
                } else {
                    F1 = F1();
                }
                TextPaint textPaint2 = ave.i2;
                if (textPaint2 != null) {
                    f = textPaint2.getTextSize();
                } else {
                    f = 0.0f;
                }
                if (this.D == 36) {
                    M = 0;
                } else {
                    M = pm.M(52.0f);
                }
                if (Math.abs(this.T1 - F1) > M || this.U1 != pm.p || this.X1 != f || this.V1 != oia.B0 || this.W1 != A0()) {
                    this.S1 = false;
                }
            }
            if (!this.S1) {
                this.S1 = true;
                if (D3()) {
                    s8dVar = gg7.w1(this.K1).b2(Long.valueOf(this.k.from_id.user_id));
                } else {
                    s8dVar = null;
                }
                if (s1(this.k) instanceof wfc) {
                    textPaint = ave.r2;
                } else {
                    textPaint = ave.i2;
                }
                if (i()) {
                    iArr = new int[1];
                } else {
                    iArr = null;
                }
                CharSequence m = wx3.m(this.v, textPaint.getFontMetricsInt(), false, iArr, 0);
                this.v = m;
                Spannable P5 = P5(m, textPaint.getFontMetricsInt());
                this.v = P5;
                if (iArr != null && iArr[0] > 1) {
                    S5(P5, iArr);
                }
                I(iArr);
                H();
                b6();
                o0(s8dVar);
                if (this.z != null) {
                    this.z = null;
                    l0();
                }
                return true;
            }
        }
        return false;
    }

    public final boolean J2() {
        mfc mfcVar = this.k.media;
        if (mfcVar == null || (mfcVar instanceof egc) || mfcVar.extended_media.isEmpty() || !(this.k.media.extended_media.get(0) instanceof hfc)) {
            return false;
        }
        return true;
    }

    public final boolean J3() {
        if (!I3() && !K3()) {
            return false;
        }
        return true;
    }

    public final void K() {
        L(true);
    }

    public final boolean K3() {
        if (this.D == 28) {
            return true;
        }
        return false;
    }

    public final boolean K4() {
        if (this.l != null) {
            return true;
        }
        return false;
    }

    public final void L(boolean z) {
        int i;
        aof aofVar;
        File P;
        boolean z2;
        this.y0 = false;
        this.z0 = false;
        int i2 = this.D;
        int i3 = this.K1;
        if (i2 == 20) {
            ifc ifcVar = (ifc) this.k.media.extended_media.get(0);
            if (ifcVar.thumb != null) {
                le4.I(i3);
                File M = le4.M(ifcVar.thumb, null, z, true);
                if (!this.z0) {
                    if (!ye4.e(M) && !(ifcVar.thumb instanceof TLRPC.TL_photoStrippedSize)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    this.z0 = z2;
                }
            }
        } else if (i2 == 1 && le4.y(this.p0, pm.b1(true), false, null, false) != null) {
            le4.I(i3);
            File P2 = le4.P(this.k, false, z);
            if (C5()) {
                this.z0 = ye4.e(new File(P2.getAbsolutePath() + ".enc"));
            }
            if (!this.z0) {
                this.z0 = ye4.e(P2);
            }
        }
        if ((!this.z0 && this.D == 8) || (i = this.D) == 3 || i == 9 || i == 2 || i == 14 || i == 5) {
            String str = this.k.attachPath;
            if (str != null && str.length() > 0) {
                this.y0 = ye4.e(new File(this.k.attachPath));
            }
            if (!this.y0) {
                if (this.D == 3 && C5() && R3() && L0() != null) {
                    le4.I(i3);
                    P = le4.M(L0(), null, true, z);
                } else {
                    le4.I(i3);
                    P = le4.P(this.k, false, z);
                }
                if ((this.D == 3 && C5()) || g5() || t4()) {
                    this.z0 = ye4.e(new File(P.getAbsolutePath() + ".enc"));
                }
                if (!this.z0) {
                    this.z0 = ye4.e(P);
                }
            }
        }
        if (!this.z0) {
            TLRPC.Document L0 = L0();
            if (L0 != null) {
                if ((s1(this.k) instanceof ogc) && s1(this.k).webpage != null && "telegram_background".equals(s1(this.k).webpage.type)) {
                    le4.I(i3);
                    this.z0 = ye4.e(le4.M(L0, null, true, z));
                } else {
                    le4.I(i3);
                    this.z0 = ye4.e(le4.M(L0, null, false, z));
                }
            } else {
                int i4 = this.D;
                if (i4 == 0) {
                    TLRPC.PhotoSize y = le4.y(this.p0, pm.b1(false), false, null, false);
                    if (y != null) {
                        le4.I(i3);
                        this.z0 = ye4.e(le4.M(y, null, true, z));
                    } else {
                        return;
                    }
                } else if (i4 == 11) {
                    TLRPC.Photo photo = this.k.action.photo;
                    if (photo != null && !photo.video_sizes.isEmpty()) {
                        le4.I(i3);
                        this.z0 = ye4.e(le4.M(photo.video_sizes.get(0), null, true, z));
                    } else {
                        return;
                    }
                }
            }
        }
        u6(z);
        if (!this.z0 && Boolean.TRUE.equals(this.m3) && (aofVar = this.p3) != null) {
            this.z0 = aofVar.b();
        }
    }

    public final TLRPC.Document L0() {
        TLRPC.Document document = this.n;
        if (document != null) {
            return document;
        }
        return J0(this.k);
    }

    public float L1() {
        return 0.0f;
    }

    public final boolean L2() {
        int i;
        if (h1() != 0) {
            ArrayList arrayList = this.p0;
            if ((arrayList != null && !arrayList.isEmpty()) || (i = this.D) == 3 || i == 1 || W3() || i3()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean L3() {
        if (C4() && !gg7.w1(this.K1).l5()) {
            return true;
        }
        return false;
    }

    public final boolean L4() {
        fac facVar = this.k;
        if (facVar != null && (facVar.media instanceof jgc)) {
            return true;
        }
        return false;
    }

    public final String M0() {
        return le4.D(L0());
    }

    public final boolean M2() {
        int i;
        if (h1() != 0) {
            ArrayList arrayList = this.p0;
            if ((arrayList != null && !arrayList.isEmpty()) || (i = this.D) == 3 || i == 1 || i == 14 || i == 9) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean M3() {
        jfc jfcVar = this.k.fwd_from;
        if (jfcVar != null && jfcVar.imported) {
            return true;
        }
        return false;
    }

    public final boolean M4() {
        if (this.D == 24 && !u3()) {
            return true;
        }
        return false;
    }

    public final boolean M5() {
        if (!g5() && I0() != null && pq9.i.contains(I0().mime_type) && I0().size < (gg7.w1(this.K1).r4.j1.f() << 1)) {
            for (int i = 0; i < I0().attributes.size(); i++) {
                jvb jvbVar = I0().attributes.get(i);
                if ((jvbVar instanceof TLRPC.TL_documentAttributeAudio) && jvbVar.duration < 5.0d) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean N2() {
        z77 z77Var;
        ihc ihcVar;
        fac facVar = this.k;
        if ((facVar == null || (ihcVar = facVar.reply_to) == null || !ihcVar.forum_topic || ihcVar.reply_to_msg_id != ihcVar.reply_to_top_id) && (z77Var = this.C) != null) {
            fac facVar2 = z77Var.k;
            if (!(facVar2 instanceof uhc)) {
                gac gacVar = facVar2.action;
                if (!(gacVar instanceof bcc) && !(gacVar instanceof zdc)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean N3() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaInvoice;
    }

    public final boolean N4() {
        if (this.g) {
            return true;
        }
        Boolean bool = this.h;
        if (bool != null) {
            return bool.booleanValue();
        }
        bnc bncVar = this.k.peer_id;
        if (bncVar != null) {
            long j = bncVar.channel_id;
            if (j != 0) {
                iqb x0 = x0(null, null, j);
                if (x0 == null) {
                    return false;
                }
                boolean z = x0.megagroup;
                this.h = Boolean.valueOf(z);
                return z;
            }
        }
        this.h = Boolean.FALSE;
        return false;
    }

    public final void O(z77 z77Var) {
        ArrayList arrayList;
        mfc mfcVar;
        ArrayList<rqc> arrayList2;
        ygc ygcVar;
        this.m1 = z77Var.m1;
        fac facVar = this.k;
        facVar.premiumEffectWasPlayed = z77Var.k.premiumEffectWasPlayed;
        this.R = z77Var.R;
        this.Y1 = z77Var.Y1;
        ygc ygcVar2 = facVar.reactions;
        int i = 0;
        if (ygcVar2 != null && (arrayList2 = ygcVar2.results) != null && !arrayList2.isEmpty() && (ygcVar = z77Var.k.reactions) != null && ygcVar.results != null) {
            for (int i2 = 0; i2 < this.k.reactions.results.size(); i2++) {
                rqc rqcVar = this.k.reactions.results.get(i2);
                for (int i3 = 0; i3 < z77Var.k.reactions.results.size(); i3++) {
                    rqc rqcVar2 = z77Var.k.reactions.results.get(i3);
                    if (q99.g(rqcVar.reaction, rqcVar2.reaction)) {
                        rqcVar.lastDrawnPosition = rqcVar2.lastDrawnPosition;
                    }
                }
            }
        }
        boolean z = z77Var.N0;
        this.N0 = z;
        fac facVar2 = this.k;
        fac facVar3 = z77Var.k;
        facVar2.replyStory = facVar3.replyStory;
        mfc mfcVar2 = facVar2.media;
        if (mfcVar2 != null && (mfcVar = facVar3.media) != null) {
            mfcVar2.storyItem = mfcVar.storyItem;
        }
        if (z && (arrayList = this.C2) != null) {
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((w77) obj).y.clear();
            }
        }
    }

    public final boolean O2() {
        return P2(true);
    }

    public final boolean O3() {
        tcd tcdVar;
        String str = null;
        if (!this.G0 && !this.P2 && (s1(this.k) instanceof ogc) && (s1(this.k).webpage instanceof edd)) {
            tcdVar = s1(this.k).webpage;
        } else {
            tcdVar = null;
        }
        if (tcdVar != null) {
            str = tcdVar.type;
        }
        if (tcdVar == null || !TextUtils.isEmpty(tcdVar.description) || !TextUtils.isEmpty(tcdVar.title)) {
            if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && !"telegram_bot".equals(str) && !"telegram_botinvite".equals(str) && !"telegram_user".equals(str) && !"telegram_channel".equals(str) && !"telegram_megagroup".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_chat".equals(str)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final void P(int i, snb snbVar, ArrayList arrayList, HashMap hashMap, boolean z) {
        String str = this.W;
        if (((ArrayList) hashMap.get(str)) == null) {
            hashMap.put(str, new ArrayList());
            fac facVar = new fac();
            facVar.message = rf6.u(snbVar.date, false);
            facVar.id = 0;
            facVar.date = snbVar.date;
            z77 z77Var = new z77(i, facVar, false, false);
            z77Var.D = 10;
            z77Var.U = na2.b;
            z77Var.l0 = true;
            if (z) {
                arrayList.add(0, z77Var);
            } else {
                arrayList.add(z77Var);
            }
        }
    }

    public final double P0() {
        e0d e0dVar;
        mfc mfcVar;
        double d = this.k0;
        if (d > 0.0d) {
            return d;
        }
        TLRPC.Document L0 = L0();
        if (L0 == null && this.D == 23 && (e0dVar = s1(this.k).storyItem) != null && (mfcVar = e0dVar.media) != null) {
            L0 = mfcVar.document;
        }
        if (L0 == null) {
            return 0.0d;
        }
        int i = this.j0;
        if (i > 0) {
            return i;
        }
        for (int i2 = 0; i2 < L0.attributes.size(); i2++) {
            jvb jvbVar = L0.attributes.get(i2);
            if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                double d2 = jvbVar.duration;
                this.k0 = d2;
                return d2;
            } else if (jvbVar instanceof qvb) {
                double d3 = jvbVar.duration;
                this.k0 = d3;
                return d3;
            }
        }
        return this.j0;
    }

    public final rgc P1() {
        ArrayList<rgc> arrayList;
        ygc ygcVar = this.k.reactions;
        if (ygcVar != null && (arrayList = ygcVar.recent_reactions) != null && !arrayList.isEmpty()) {
            return this.k.reactions.recent_reactions.get(0);
        }
        return null;
    }

    public final boolean P2(boolean z) {
        mfc mfcVar;
        mfc mfcVar2;
        ArrayList X;
        if (this.m3 == null) {
            try {
                fac facVar = this.k;
                boolean z2 = false;
                if (facVar != null && (mfcVar = facVar.media) != null && mfcVar.document != null && !mfcVar.alt_documents.isEmpty()) {
                    int i = this.K1;
                    fac facVar2 = this.k;
                    if (facVar2 != null) {
                        mfcVar2 = facVar2.media;
                    } else {
                        mfcVar2 = null;
                    }
                    if (!(mfcVar2 instanceof rfc)) {
                        int i2 = bof.s0;
                        X = new ArrayList();
                    } else {
                        X = bof.X(i, mfcVar2.document, mfcVar2.alt_documents, 0, z);
                    }
                    this.n3 = X;
                    if (X.size() > 1) {
                        z2 = true;
                    }
                    this.m3 = Boolean.valueOf(z2);
                    this.p3 = bof.a0(this.n3);
                    this.q3 = bof.b0(this.n3);
                    this.r3 = bof.O(this.n3);
                } else {
                    this.m3 = Boolean.FALSE;
                    return false;
                }
            } catch (Exception e) {
                qe4.g(e, true);
                this.m3 = Boolean.FALSE;
            }
        }
        return this.m3.booleanValue();
    }

    public final boolean P3(long j) {
        fhc fhcVar = this.k.replies;
        if (fhcVar != null) {
            if (j == 0 || fhcVar.channel_id == j) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final Spannable P5(CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        return Q5(charSequence, S0(), fontMetricsInt, false);
    }

    public final void Q(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.Q(boolean):void");
    }

    public final alb Q0() {
        fac facVar = this.k;
        if (facVar != null && (facVar.flags2 & 4) != 0) {
            return gg7.w1(this.K1).b1(this.k.effect);
        }
        return null;
    }

    public final int Q1() {
        fac facVar = this.k;
        int i = facVar.realId;
        if (i != 0) {
            return i;
        }
        return facVar.id;
    }

    public final boolean Q2() {
        if (this.D != 17) {
            return false;
        }
        mfc s1 = s1(this.k);
        if (!(s1 instanceof hgc)) {
            return false;
        }
        return i5((hgc) s1);
    }

    public final boolean Q3() {
        return s1(this.k) instanceof yfc;
    }

    public final boolean Q4() {
        if (this.D == 17 && (s1(this.k) instanceof kgc)) {
            return true;
        }
        return false;
    }

    public final void R() {
        if (this.p0 != null) {
            if ((oia.o() == 2 || B2()) && this.I1 == null) {
                try {
                    String str = "b";
                    if (u4()) {
                        str = "br";
                    }
                    int size = this.p0.size();
                    for (int i = 0; i < size; i++) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.p0.get(i);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            this.I1 = new BitmapDrawable(a.b.getResources(), sq5.B(str, photoSize.bytes));
                            return;
                        }
                    }
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
            }
        }
    }

    public final long R0() {
        fac facVar = this.k;
        if (facVar != null && (facVar.flags2 & 4) != 0) {
            return facVar.effect;
        }
        return 0L;
    }

    public final int R1() {
        fhc fhcVar = this.k.replies;
        if (fhcVar != null) {
            return fhcVar.replies;
        }
        return 0;
    }

    public final boolean R2() {
        if (S2() && T2(I0())) {
            return true;
        }
        return false;
    }

    public final boolean R3() {
        mfc r1 = r1(this);
        if (r1 != null && r1.live_photo) {
            return true;
        }
        return false;
    }

    public final ArrayList S0() {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fac facVar = this.k;
        if (facVar != null) {
            boolean z = this.N2;
            boolean z2 = this.M2;
            if (z) {
                if (z2 && (tL_textWithEntities = facVar.translatedSummaryText) != null) {
                    return tL_textWithEntities.entities;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities2 = facVar.summaryText;
                if (tL_textWithEntities2 != null) {
                    return tL_textWithEntities2.entities;
                }
                return null;
            } else if (z2) {
                if (facVar.voiceTranscriptionOpen) {
                    TLRPC.TL_textWithEntities tL_textWithEntities3 = facVar.translatedVoiceTranscription;
                    if (tL_textWithEntities3 != null) {
                        return tL_textWithEntities3.entities;
                    }
                    return null;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities4 = facVar.translatedText;
                if (tL_textWithEntities4 != null) {
                    return tL_textWithEntities4.entities;
                }
                return null;
            } else {
                return facVar.entities;
            }
        }
        return null;
    }

    public final int S1() {
        ihc ihcVar = this.k.reply_to;
        if (ihcVar != null) {
            return ihcVar.reply_to_msg_id;
        }
        return 0;
    }

    public final boolean S2() {
        if (this.n == null && this.o == null) {
            return false;
        }
        return true;
    }

    public final boolean S4() {
        if (C() && !this.k.voiceTranscriptionExpanded) {
            return true;
        }
        return false;
    }

    public final void S5(Spannable spannable, int[] iArr) {
        int length;
        boolean z;
        CharSequence charSequence;
        if (qp8.B(spannable)) {
            Object[] objArr = (tx3[]) spannable.getSpans(0, spannable.length(), tx3.class);
            pn[] pnVarArr = (pn[]) spannable.getSpans(0, spannable.length(), pn.class);
            if (objArr != null) {
                int length2 = iArr[0] - objArr.length;
                if (pnVarArr == null) {
                    length = 0;
                } else {
                    length = pnVarArr.length;
                }
                if (length2 - length <= 0) {
                    for (int i = 0; i < objArr.length; i++) {
                        String str = objArr[i].d;
                        if (wx3.b(str)) {
                            z = true;
                            charSequence = str.subSequence(0, str.length() - 2);
                        } else {
                            z = false;
                            charSequence = str;
                        }
                        TLRPC.Document W = cw6.e0(this.K1).W(charSequence);
                        if (W != null) {
                            int spanStart = spannable.getSpanStart(objArr[i]);
                            int spanEnd = spannable.getSpanEnd(objArr[i]);
                            spannable.removeSpan(objArr[i]);
                            pn pnVar = new pn(W, objArr[i].a);
                            pnVar.standard = true;
                            pnVar.invert = z;
                            spannable.setSpan(pnVar, spanStart, spanEnd, 33);
                        }
                    }
                }
            }
        }
    }

    public final int T0() {
        if (q3(this.k)) {
            return T(this.k.id);
        }
        return 0;
    }

    public final CharSequence T1() {
        CharSequence charSequence;
        CharSequence charSequence2;
        boolean z;
        CharSequence J5;
        fac facVar = this.k;
        if (facVar == null) {
            return "";
        }
        ihc ihcVar = facVar.reply_to;
        int i = this.K1;
        if (ihcVar == null) {
            boolean y = nth.y(E0(facVar));
            fac facVar2 = this.k;
            if (y) {
                J5 = I5(i, E0(facVar2));
                charSequence2 = J5;
                charSequence = null;
            } else {
                charSequence = I5(i, E0(facVar2));
                charSequence2 = null;
            }
        } else {
            if (ihcVar.reply_from != null) {
                bnc bncVar = ihcVar.reply_to_peer_id;
                if (bncVar != null && nth.n(bncVar) == E0(this.k)) {
                    z = false;
                } else {
                    z = true;
                }
                jfc jfcVar = this.k.reply_to.reply_from;
                bnc bncVar2 = jfcVar.from_id;
                if (bncVar2 != null) {
                    if (bncVar2 instanceof wnc) {
                        charSequence = J5(i, bncVar2, z);
                        charSequence2 = null;
                    } else {
                        J5 = J5(i, bncVar2, z);
                        charSequence2 = J5;
                        charSequence = null;
                    }
                } else {
                    bnc bncVar3 = jfcVar.saved_from_peer;
                    if (bncVar3 != null) {
                        if (bncVar3 instanceof wnc) {
                            charSequence = J5(i, bncVar3, z);
                        } else {
                            J5 = J5(i, bncVar3, z);
                            charSequence2 = J5;
                            charSequence = null;
                        }
                    } else if (!TextUtils.isEmpty(jfcVar.from_name)) {
                        if (z) {
                            charSequence = new SpannableStringBuilder(x6()).append((CharSequence) " ").append((CharSequence) this.k.reply_to.reply_from.from_name);
                        } else {
                            charSequence = new SpannableStringBuilder(this.k.reply_to.reply_from.from_name);
                        }
                    }
                    charSequence2 = null;
                }
            }
            charSequence = null;
            charSequence2 = null;
        }
        bnc bncVar4 = this.k.reply_to.reply_to_peer_id;
        if (bncVar4 != null && nth.n(bncVar4) != E0(this.k)) {
            bnc bncVar5 = this.k.reply_to.reply_to_peer_id;
            boolean z2 = bncVar5 instanceof wnc;
            if (z2) {
                charSequence = J5(i, bncVar5, true);
            } else {
                charSequence2 = J5(i, bncVar5, !z2);
            }
        }
        z77 z77Var = this.C;
        if (z77Var != null) {
            if (nth.y(z77Var.Z1())) {
                if (charSequence2 == null) {
                    charSequence2 = I5(i, this.C.Z1());
                }
            } else if (charSequence == null) {
                charSequence = I5(i, this.C.Z1());
            }
        }
        if (charSequence2 != null) {
            if (charSequence != null) {
                return new SpannableStringBuilder(charSequence).append((CharSequence) " ").append(charSequence2);
            }
            return charSequence2;
        } else if (charSequence != null) {
            return charSequence;
        } else {
            return rf6.M0(2131748415, null);
        }
    }

    public final boolean T3() {
        return U3(this.k, true);
    }

    public final boolean T4() {
        fac facVar = this.k;
        if (facVar != null && facVar.unread) {
            return true;
        }
        return false;
    }

    public final boolean U(z77 z77Var) {
        if (z77Var == null || j1() != z77Var.j1() || E0(this.k) != E0(z77Var.k)) {
            return false;
        }
        return true;
    }

    public final String U0() {
        String str;
        String W0 = W0();
        int lastIndexOf = W0.lastIndexOf(46);
        if (lastIndexOf != -1) {
            str = W0.substring(lastIndexOf + 1);
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            str = I0().mime_type;
        }
        if (str == null) {
            str = "";
        }
        return str.toUpperCase();
    }

    public final int U1(boolean z) {
        ihc ihcVar = this.k.reply_to;
        if (ihcVar != null) {
            if (z && (ihcVar.flags & 2) > 0 && ihcVar.reply_to_top_id == 0) {
                return 1;
            }
            return ihcVar.reply_to_top_id;
        }
        return 0;
    }

    public final boolean U2() {
        if (this.D == 19) {
            return true;
        }
        return false;
    }

    public final boolean U4() {
        return s1(this.k) instanceof lgc;
    }

    public final CharSequence U5(String str, ArrayList arrayList, AbstractMap abstractMap, bm6 bm6Var) {
        s8d s8dVar;
        if (TextUtils.indexOf(str, "un2") >= 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
            for (int i = 0; i < arrayList.size(); i++) {
                if (abstractMap != null) {
                    s8dVar = (s8d) abstractMap.get(arrayList.get(i));
                } else if (bm6Var != null) {
                    s8dVar = (s8d) bm6Var.f(((Long) arrayList.get(i)).longValue());
                } else {
                    s8dVar = null;
                }
                if (s8dVar == null) {
                    s8dVar = gg7.w1(this.K1).b2((Long) arrayList.get(i));
                }
                if (s8dVar != null) {
                    String r = iif.r(s8dVar);
                    int length = spannableStringBuilder.length();
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                    spannableStringBuilder.append((CharSequence) r);
                    spannableStringBuilder.setSpan(new fff(String.valueOf(s8dVar.id)), length, r.length() + length, 33);
                }
            }
            return TextUtils.replace(str, new String[]{"un2"}, new CharSequence[]{spannableStringBuilder});
        }
        return str;
    }

    public final uxb V0() {
        uxb uxbVar;
        ia4 b = ia4.b(this.K1);
        LongSparseArray longSparseArray = b.c;
        LongSparseArray longSparseArray2 = b.b;
        fac facVar = this.k;
        if (facVar != null && (uxbVar = facVar.factcheck) != null) {
            if (!uxbVar.need_check) {
                if (longSparseArray2.get(uxbVar.hash) == null) {
                    uxb uxbVar2 = this.k.factcheck;
                    longSparseArray2.put(uxbVar2.hash, uxbVar2);
                    uxb uxbVar3 = this.k.factcheck;
                    int i = b.a;
                    if (uxbVar3 != null) {
                        wi7 c0 = wi7.c0(i);
                        c0.a.b(new ly3(c0, uxbVar3, (byte) 14));
                        if (!b.f) {
                            b.f = true;
                            wi7 c02 = wi7.c0(i);
                            c02.a.b(new sg7(c02, (byte) 9));
                        }
                    }
                }
                return this.k.factcheck;
            }
            long E0 = E0(facVar);
            int j1 = j1();
            long j = this.k.factcheck.hash;
            ha4 ha4Var = new ha4(E0, j1, j);
            if (j1 < 0) {
                return null;
            }
            uxb uxbVar4 = (uxb) longSparseArray2.get(j);
            if (uxbVar4 != null) {
                this.k.factcheck = uxbVar4;
                return uxbVar4;
            } else if (b.d.contains(ha4Var)) {
                return this.k.factcheck;
            } else {
                HashMap hashMap = (HashMap) longSparseArray.get(E0);
                if (hashMap == null) {
                    hashMap = new HashMap();
                    longSparseArray.put(E0, hashMap);
                }
                if (!hashMap.containsKey(ha4Var)) {
                    hashMap.put(ha4Var, new se7(b, ha4Var, this, (byte) 19));
                    xx3 xx3Var = b.e;
                    pm.r(xx3Var);
                    pm.i3(xx3Var, 80L);
                }
                return this.k.factcheck;
            }
        }
        return null;
    }

    public final boolean V2() {
        int i = this.D;
        boolean z = false;
        if (i != 1000) {
            if (i != 15) {
                return false;
            }
            return true;
        }
        boolean B = nth.B(E0(this.k));
        if (B && this.k.stickerVerified != 1) {
            return false;
        }
        if (this.o != null && this.n == null) {
            return true;
        }
        TLRPC.Document L0 = L0();
        if (this.n != null || !B || b4()) {
            z = true;
        }
        return W2(L0, z);
    }

    public final boolean V3() {
        fac facVar = this.k;
        if (facVar != null && s1(facVar) != null && !(s1(facVar) instanceof vfc)) {
            return false;
        }
        return true;
    }

    public final boolean V4() {
        return Z4(this.k);
    }

    public final void V5() {
        this.b0 = 0.0f;
        this.i0 = 0;
        this.g0 = 0.0f;
    }

    public final String W0() {
        if (I0() != null) {
            return le4.t(null, I0());
        }
        return X0(this.k);
    }

    public final st9 W1(int i) {
        tad p2 = p2();
        st9 st9Var = null;
        if (p2 == null) {
            return null;
        }
        if (i <= 0) {
            i = 30;
        }
        if (this.i3 != p2 || this.j3 != i) {
            this.i3 = p2;
            this.j3 = i;
            qvb V1 = V1(I0());
            if (V1 != null) {
                st9Var = st9.c(p2, V1.w, V1.h, i);
            }
            this.h3 = st9Var;
        }
        return this.h3;
    }

    public final boolean W3() {
        if (Y3(this.k) && !Z4(this.k) && !u4()) {
            return true;
        }
        return false;
    }

    public final boolean W4() {
        TLRPC.Photo photo;
        gac gacVar = this.k.action;
        if (gacVar != null && (photo = gacVar.photo) != null && !photo.video_sizes.isEmpty()) {
            return true;
        }
        return false;
    }

    public final long X1() {
        return Y1(zhf.h(this.K1).e(), this.k);
    }

    public final boolean X4() {
        gac gacVar = this.k.action;
        if (!(gacVar instanceof rcc) || !gacVar.video) {
            if ((gacVar instanceof gbc) && gacVar.video) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean X5(defpackage.p99 r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.X5(p99, boolean):boolean");
    }

    public final boolean Y2() {
        int i = this.D;
        if (i != 13 && i != 15 && i != 19) {
            return false;
        }
        return true;
    }

    public final void Y5() {
        this.k.unread = false;
    }

    public final String Z0() {
        if (L0() != null) {
            return le4.t(null, L0());
        }
        return X0(this.k);
    }

    public final long Z1() {
        bnc bncVar;
        fac facVar = this.k;
        jfc jfcVar = facVar.fwd_from;
        if (jfcVar != null && (bncVar = jfcVar.saved_from_peer) != null) {
            long j = bncVar.user_id;
            if (j != 0) {
                bnc bncVar2 = jfcVar.from_id;
                if (bncVar2 instanceof wnc) {
                    return bncVar2.user_id;
                }
                return j;
            } else if (bncVar.channel_id != 0) {
                if (x4()) {
                    bnc bncVar3 = this.k.fwd_from.from_id;
                    if (bncVar3 instanceof wnc) {
                        return bncVar3.user_id;
                    }
                }
                jfc jfcVar2 = this.k.fwd_from;
                bnc bncVar4 = jfcVar2.from_id;
                if (bncVar4 instanceof snc) {
                    return -bncVar4.channel_id;
                }
                if (bncVar4 instanceof unc) {
                    return -bncVar4.chat_id;
                }
                return -jfcVar2.saved_from_peer.channel_id;
            } else {
                long j2 = bncVar.chat_id;
                if (j2 != 0) {
                    bnc bncVar5 = jfcVar.from_id;
                    if (bncVar5 instanceof wnc) {
                        return bncVar5.user_id;
                    }
                    if (bncVar5 instanceof snc) {
                        return -bncVar5.channel_id;
                    }
                    if (bncVar5 instanceof unc) {
                        return -bncVar5.chat_id;
                    }
                    return -j2;
                }
            }
        } else {
            bnc bncVar6 = facVar.from_id;
            if (bncVar6 instanceof wnc) {
                return bncVar6.user_id;
            }
            if (bncVar6 instanceof snc) {
                return -bncVar6.channel_id;
            }
            if (bncVar6 instanceof unc) {
                return -bncVar6.chat_id;
            }
            if (facVar.post) {
                return facVar.peer_id.channel_id;
            }
        }
        return 0L;
    }

    public final boolean Z3() {
        if (s1(this.k) != null && a4(L0())) {
            return true;
        }
        return false;
    }

    public final void Z5(long j) {
        ygc ygcVar;
        ArrayList<dhc> arrayList;
        boolean z;
        fac facVar = this.k;
        if (facVar != null && (ygcVar = facVar.reactions) != null && (arrayList = ygcVar.top_reactors) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                dhc dhcVar = arrayList.get(i);
                i++;
                dhc dhcVar2 = dhcVar;
                if (dhcVar2 != null && dhcVar2.my) {
                    if (j == 2666000) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dhcVar2.anonymous = z;
                    int i2 = dhcVar2.flags;
                    if (z) {
                        dhcVar2.flags = i2 & (-9);
                        dhcVar2.peer_id = null;
                    } else {
                        dhcVar2.flags = i2 | 8;
                        dhcVar2.peer_id = gg7.w1(this.K1).C1(j);
                    }
                }
            }
        }
    }

    public final Long a1() {
        jfc jfcVar;
        bnc bncVar;
        fac facVar = this.k;
        if (facVar == null || (jfcVar = facVar.fwd_from) == null || (bncVar = jfcVar.from_id) == null) {
            return null;
        }
        return Long.valueOf(nth.n(bncVar));
    }

    public final long a2() {
        aof aofVar = this.p3;
        if (aofVar != null) {
            return aofVar.g.size;
        }
        aof aofVar2 = this.q3;
        if (aofVar2 != null) {
            return aofVar2.g.size;
        }
        aof aofVar3 = this.r3;
        if (aofVar3 != null) {
            return aofVar3.g.size;
        }
        return u1(s1(this.k));
    }

    public final boolean a5() {
        if (I0() != null && c5(I0())) {
            return true;
        }
        return false;
    }

    public final void a6(String str, boolean z) {
        String str2;
        int indexOf;
        if (TextUtils.isEmpty(str)) {
            this.b2 = null;
            this.d2 = null;
            this.c2 = true;
            return;
        }
        ArrayList arrayList = new ArrayList();
        String lowerCase = str.trim().toLowerCase();
        String[] split = lowerCase.split("[^\\p{L}#$]+");
        ArrayList arrayList2 = new ArrayList();
        ihc ihcVar = this.k.reply_to;
        if (ihcVar != null && !TextUtils.isEmpty(ihcVar.quote_text)) {
            String lowerCase2 = this.k.reply_to.quote_text.trim().toLowerCase();
            if (lowerCase2.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
                x2(arrayList, split, true, z);
                return;
            }
            arrayList2.addAll(Arrays.asList(lowerCase2.split("[^\\p{L}#$]+")));
        }
        if (!TextUtils.isEmpty(this.k.message)) {
            String lowerCase3 = this.k.message.trim().toLowerCase();
            if (lowerCase3.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
                x2(arrayList, split, false, z);
                return;
            }
            arrayList2.addAll(Arrays.asList(lowerCase3.split("[^\\p{L}#$]+")));
        }
        if (I0() != null) {
            String lowerCase4 = le4.D(I0()).toLowerCase();
            if (lowerCase4.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
            }
            arrayList2.addAll(Arrays.asList(lowerCase4.split("[^\\p{L}#$]+")));
        }
        if ((s1(this.k) instanceof ogc) && (s1(this.k).webpage instanceof edd)) {
            tcd tcdVar = s1(this.k).webpage;
            String str3 = tcdVar.title;
            if (str3 == null) {
                str3 = tcdVar.site_name;
            }
            if (str3 != null) {
                String lowerCase5 = str3.toLowerCase();
                if (lowerCase5.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                    arrayList.add(lowerCase);
                }
                arrayList2.addAll(Arrays.asList(lowerCase5.split("[^\\p{L}#$]+")));
            }
        }
        String B1 = B1(true);
        if (B1 != null) {
            String lowerCase6 = B1.toLowerCase();
            if (lowerCase6.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
            }
            arrayList2.addAll(Arrays.asList(lowerCase6.split("[^\\p{L}#$]+")));
        }
        for (String str4 : split) {
            if (str4.length() >= 2) {
                for (int i = 0; i < arrayList2.size(); i++) {
                    if (!arrayList.contains(arrayList2.get(i)) && (indexOf = (str2 = (String) arrayList2.get(i)).indexOf(str4.charAt(0))) >= 0) {
                        int max = Math.max(str4.length(), str2.length());
                        if (indexOf != 0) {
                            str2 = str2.substring(indexOf);
                        }
                        int min = Math.min(str4.length(), str2.length());
                        int i2 = 0;
                        for (int i3 = 0; i3 < min && str2.charAt(i3) == str4.charAt(i3); i3++) {
                            i2++;
                        }
                        if (i2 / max >= 0.5d) {
                            arrayList.add((String) arrayList2.get(i));
                        }
                    }
                }
            }
        }
        x2(arrayList, split, false, z);
    }

    public final TLObject b1() {
        Long a1 = a1();
        if (a1 == null) {
            return null;
        }
        return gg7.w1(this.K1).f2(a1.longValue());
    }

    public final long b2() {
        nmd nmdVar;
        mfc s1 = s1(this.k);
        if (!(s1 instanceof pfc) || (nmdVar = ((pfc) s1).game_outcome) == null) {
            return 0L;
        }
        long j = nmdVar.ton_amount;
        if (j > 0) {
            return j;
        }
        return -nmdVar.stake_ton_amount;
    }

    public final boolean b3() {
        s8d s8dVar;
        byte b = this.Z2;
        if (b == 0) {
            if (E0(this.k) > 0) {
                s8dVar = gg7.w1(this.K1).b2(Long.valueOf(E0(this.k)));
            } else {
                s8dVar = null;
            }
            if (s8dVar != null && s8dVar.bot) {
                b = 2;
            } else {
                b = 1;
            }
            this.Z2 = b;
        }
        if (b == 2) {
            return true;
        }
        return false;
    }

    public boolean b4() {
        return this.k.out;
    }

    public final void b6() {
        int i;
        int i2;
        int i3 = this.D;
        this.D = 1000;
        this.S = (byte) 0;
        boolean E4 = E4();
        int i4 = this.K1;
        if (E4) {
            this.D = 0;
        } else {
            int i5 = 1;
            if (this.h1) {
                this.U = na2.a;
                this.D = 27;
                this.i1 = gg7.w1(i4).d4.getBoolean("c" + E0(this.k) + "_rec", true);
            } else {
                fac facVar = this.k;
                if (!(facVar instanceof thc) && !(facVar instanceof TLRPC.TL_messageForwarded_old2)) {
                    snb snbVar = this.L1;
                    if (snbVar != null) {
                        tnb tnbVar = snbVar.action;
                        if (tnbVar instanceof kob) {
                            kob kobVar = (kob) tnbVar;
                            this.U = na2.b;
                            ibd ibdVar = kobVar.new_value;
                            if ((ibdVar instanceof nbd) && ibdVar.id == 0 && ibdVar.settings == null) {
                                this.D = 10;
                            } else {
                                this.D = 22;
                                ArrayList arrayList = new ArrayList();
                                this.p0 = arrayList;
                                TLRPC.Document document = kobVar.new_value.document;
                                if (document != null) {
                                    arrayList.addAll(document.thumbs);
                                    this.n0 = kobVar.new_value.document;
                                }
                            }
                        }
                    }
                    if (facVar instanceof whc) {
                        gac gacVar = facVar.action;
                        if (!(gacVar instanceof nac) && !(gacVar instanceof fcc) && !(gacVar instanceof ecc)) {
                            if (gacVar instanceof gdc) {
                                this.U = na2.b;
                                this.D = 10;
                            } else if (gacVar instanceof cdc) {
                                this.U = na2.b;
                                this.D = 22;
                                cdc cdcVar = (cdc) gacVar;
                                ArrayList arrayList2 = new ArrayList();
                                this.p0 = arrayList2;
                                TLRPC.Document document2 = cdcVar.wallpaper.document;
                                if (document2 != null) {
                                    arrayList2.addAll(document2.thumbs);
                                    this.n0 = cdcVar.wallpaper.document;
                                }
                            } else if (gacVar instanceof tdc) {
                                this.U = na2.b;
                                this.D = 21;
                                ArrayList arrayList3 = new ArrayList();
                                this.p0 = arrayList3;
                                arrayList3.addAll(this.k.action.photo.sizes);
                                this.n0 = this.k.action.photo;
                            } else if (gacVar instanceof TLRPC.TL_messageActionLoginUnknownLocation) {
                                this.D = 0;
                            } else {
                                boolean z = gacVar instanceof mbc;
                                if (z && ((mbc) gacVar).boost_peer != null) {
                                    this.U = na2.b;
                                    this.D = 25;
                                } else if (!(gacVar instanceof obc) && !z) {
                                    if (!(gacVar instanceof rbc) && !(gacVar instanceof hdc) && !(gacVar instanceof vcc) && ((!(gacVar instanceof ldc) || !((ldc) gacVar).refunded) && !(gacVar instanceof sbc))) {
                                        if (!(gacVar instanceof yac) && !(gacVar instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                            if (gacVar instanceof TLRPC.TL_messageEncryptedAction) {
                                                TLRPC.DecryptedMessageAction decryptedMessageAction = gacVar.encryptedAction;
                                                if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                                                    this.U = na2.y;
                                                    this.D = -1;
                                                } else {
                                                    this.U = na2.b;
                                                    this.D = 10;
                                                }
                                            } else if (gacVar instanceof bcc) {
                                                this.U = na2.y;
                                                this.D = -1;
                                            } else if (!(gacVar instanceof rcc) && !(gacVar instanceof gbc)) {
                                                if ((gacVar instanceof adc) && (((adc) gacVar).theme instanceof ftb)) {
                                                    this.D = 31;
                                                    this.U = na2.b;
                                                } else if (uy7.o(facVar)) {
                                                    this.D = 10;
                                                    this.U = na2.b;
                                                } else {
                                                    gac gacVar2 = this.k.action;
                                                    if (!(gacVar2 instanceof jdc) && !(gacVar2 instanceof idc)) {
                                                        if ((gacVar2 instanceof mac) && ((mac) gacVar2).community_id != 0) {
                                                            this.D = 37;
                                                            this.U = na2.b;
                                                        } else if (gacVar2 instanceof kdc) {
                                                            this.D = 34;
                                                            this.U = na2.b;
                                                        } else if (gacVar2 instanceof sdc) {
                                                            this.D = 32;
                                                            this.U = na2.b;
                                                        } else if (gacVar2 instanceof gcc) {
                                                            this.D = 35;
                                                            this.U = na2.b;
                                                        } else {
                                                            this.U = na2.b;
                                                            this.D = 10;
                                                        }
                                                    } else {
                                                        this.D = 33;
                                                        this.U = na2.b;
                                                    }
                                                }
                                            } else {
                                                this.D = 16;
                                            }
                                        } else {
                                            this.U = na2.b;
                                            this.D = 11;
                                        }
                                    } else {
                                        this.U = na2.b;
                                        this.D = 30;
                                    }
                                } else {
                                    this.U = na2.b;
                                    this.D = 18;
                                }
                            }
                        } else {
                            this.U = na2.b;
                            this.D = 10;
                        }
                    }
                } else if (s1(facVar) instanceof lgc) {
                    this.U = na2.s;
                    this.D = 38;
                } else if (this.G0) {
                    this.D = 0;
                } else {
                    fac facVar2 = this.k;
                    if (facVar2.rich_message == null && !(s1(facVar2) instanceof qgc)) {
                        if (this.n == null && this.o == null) {
                            fac facVar3 = this.k;
                            if (facVar3.media instanceof egc) {
                                this.D = 29;
                            } else if (U3(facVar3, false) && !h3() && !E4() && this.P1 >= 1 && !this.O1 && this.k != null && !F2()) {
                                this.D = 19;
                            } else if (T3()) {
                                this.D = 0;
                                if (TextUtils.isEmpty(this.v) && this.T == 0) {
                                    this.v = "";
                                }
                            } else if (B2()) {
                                this.D = 20;
                            } else if (s1(this.k).ttl_seconds != 0 && ((s1(this.k).photo instanceof TLRPC.TL_photoEmpty) || (L0() instanceof TLRPC.TL_documentEmpty) || (((s1(this.k) instanceof rfc) && L0() == null) || this.I0))) {
                                this.U = na2.b;
                                this.D = 10;
                            } else if (s1(this.k) instanceof agc) {
                                this.D = 26;
                            } else if (s1(this.k) instanceof bgc) {
                                this.D = 28;
                            } else if (s1(this.k) instanceof pfc) {
                                this.D = 15;
                                if (s1(this.k).document == null) {
                                    s1(this.k).document = new TLRPC.TL_document();
                                    s1(this.k).document.file_reference = new byte[0];
                                    s1(this.k).document.mime_type = "application/x-tgsdice";
                                    s1(this.k).document.dc_id = Integer.MIN_VALUE;
                                    s1(this.k).document.id = -2147483648L;
                                    ?? tLObject = new TLObject();
                                    tLObject.w = 512;
                                    tLObject.h = 512;
                                    s1(this.k).document.attributes.add(tLObject);
                                }
                            } else {
                                boolean z2 = s1(this.k) instanceof fgc;
                                fac facVar4 = this.k;
                                if (z2) {
                                    if (Z4(facVar4)) {
                                        i5 = 3;
                                    }
                                    this.D = i5;
                                } else if (!(s1(facVar4) instanceof xfc) && !(s1(this.k) instanceof mgc) && !(s1(this.k) instanceof yfc)) {
                                    if (u4()) {
                                        this.D = 5;
                                    } else if (Z4(this.k)) {
                                        this.D = 3;
                                    } else if (f5(this.k)) {
                                        this.D = 2;
                                    } else if (W3()) {
                                        this.D = 14;
                                    } else if (s1(this.k) instanceof nfc) {
                                        this.D = 12;
                                    } else if (!(s1(this.k) instanceof hgc) && !(s1(this.k) instanceof kgc)) {
                                        if (s1(this.k) instanceof lgc) {
                                            this.D = 0;
                                        } else if (s1(this.k) instanceof rfc) {
                                            TLRPC.Document L0 = L0();
                                            if (L0 != null && L0.mime_type != null) {
                                                if (G3(L0, L2())) {
                                                    this.D = 8;
                                                } else if (G4()) {
                                                    this.D = 13;
                                                } else if (V2()) {
                                                    this.D = 15;
                                                } else {
                                                    this.D = 9;
                                                }
                                            } else {
                                                this.D = 9;
                                            }
                                        } else if (s1(this.k) instanceof wfc) {
                                            this.D = 0;
                                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                            this.D = 0;
                                        } else if (s1(this.k) instanceof jgc) {
                                            if (s1(this.k).via_mention) {
                                                i = 24;
                                            } else {
                                                i = 23;
                                            }
                                            this.D = i;
                                            if (i == 24) {
                                                this.U = na2.b;
                                            }
                                        }
                                    } else {
                                        this.D = 17;
                                        this.x1 = new ArrayList();
                                    }
                                } else {
                                    this.D = 4;
                                }
                            }
                        } else if (G4()) {
                            this.D = 13;
                        } else {
                            this.D = 15;
                        }
                    } else {
                        this.D = 36;
                    }
                }
            }
        }
        if (i3 != 1000 && i3 != (i2 = this.D) && i2 != 19) {
            r6(gg7.w1(i4).d, gg7.w1(i4).b, null, null);
            s0(false);
        }
    }

    public final boolean c(CharSequence charSequence, boolean z, boolean z2) {
        if (charSequence == null) {
            return false;
        }
        if (!this.G0 && !(s1(this.k) instanceof lgc)) {
            return b(charSequence, S0(), c4(), true, z, z2, 0);
        }
        ArrayList arrayList = new ArrayList();
        ?? tLObject = new TLObject();
        tLObject.offset = 0;
        tLObject.length = charSequence.length();
        arrayList.add(tLObject);
        return b(charSequence, arrayList, c4(), true, z, z2, 0);
    }

    public final String c1() {
        jfc jfcVar = this.k.fwd_from;
        if (jfcVar != null) {
            bnc bncVar = jfcVar.from_id;
            boolean z = bncVar instanceof snc;
            int i = this.K1;
            if (z) {
                iqb O0 = gg7.w1(i).O0(Long.valueOf(this.k.fwd_from.from_id.channel_id));
                if (O0 != null) {
                    return O0.title;
                }
                return null;
            } else if (bncVar instanceof unc) {
                iqb O02 = gg7.w1(i).O0(Long.valueOf(this.k.fwd_from.from_id.chat_id));
                if (O02 != null) {
                    return O02.title;
                }
                return null;
            } else if (bncVar instanceof wnc) {
                s8d b2 = gg7.w1(i).b2(Long.valueOf(this.k.fwd_from.from_id.user_id));
                if (b2 != null) {
                    return iif.r(b2);
                }
                return null;
            } else {
                String str = jfcVar.from_name;
                if (str != null) {
                    return str;
                }
                return null;
            }
        }
        return null;
    }

    public final String c2() {
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            ArrayList<jvb> arrayList = L0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                jvb jvbVar = arrayList.get(i);
                i++;
                jvb jvbVar2 = jvbVar;
                if (jvbVar2 instanceof pvb) {
                    return jvbVar2.alt;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean c3() {
        byte b = this.a3;
        if (b == 0) {
            if (E0(this.k) < 0 && gd2.V(gg7.w1(this.K1).O0(Long.valueOf(-E0(this.k))))) {
                b = 2;
            } else {
                b = 1;
            }
            this.a3 = b;
        }
        if (b == 2) {
            return true;
        }
        return false;
    }

    public boolean c4() {
        boolean z = true;
        if (this.u1) {
            return true;
        }
        Boolean bool = this.d3;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (r5(this.k) && !p5()) {
            this.d3 = Boolean.FALSE;
            return false;
        }
        long e = zhf.h(this.K1).e();
        if (!this.o2 && E0(this.k) != e) {
            bnc bncVar = this.k.peer_id;
            iqb iqbVar = null;
            if (bncVar != null) {
                long j = bncVar.channel_id;
                if (j != 0) {
                    iqbVar = x0(null, null, j);
                }
            }
            fac facVar = this.k;
            if (facVar.out) {
                bnc bncVar2 = facVar.from_id;
                if ((bncVar2 instanceof wnc) || ((bncVar2 instanceof snc) && !gd2.V(iqbVar))) {
                    fac facVar2 = this.k;
                    if (!facVar2.post) {
                        jfc jfcVar = facVar2.fwd_from;
                        if (jfcVar == null) {
                            this.d3 = Boolean.TRUE;
                            return true;
                        }
                        bnc bncVar3 = jfcVar.saved_from_peer;
                        if (bncVar3 != null && bncVar3.user_id != e) {
                            z = false;
                        }
                        this.d3 = Boolean.valueOf(z);
                        return z;
                    }
                }
            }
            this.d3 = Boolean.FALSE;
            return false;
        }
        jfc jfcVar2 = this.k.fwd_from;
        if (jfcVar2 != null) {
            bnc bncVar4 = jfcVar2.from_id;
            if ((bncVar4 == null || bncVar4.user_id != e) && !jfcVar2.saved_out) {
                z = false;
            }
            this.d3 = Boolean.valueOf(z);
            return z;
        }
        this.d3 = Boolean.TRUE;
        return true;
    }

    public final long d1() {
        return G1(this.k.from_id);
    }

    public final String d2() {
        TLRPC.Document I0 = I0();
        if (I0 == null) {
            return null;
        }
        for (int i = 0; i < I0.attributes.size(); i++) {
            jvb jvbVar = I0.attributes.get(i);
            if ((jvbVar instanceof pvb) || (jvbVar instanceof lvb)) {
                String str = jvbVar.alt;
                if (str != null && str.length() > 0) {
                    return jvbVar.alt;
                }
                return null;
            }
        }
        return null;
    }

    public final boolean d3() {
        if (!c3()) {
            if (!b3() || c4()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean d4() {
        fac facVar = this.k;
        if (facVar != null) {
            if (facVar.paid_suggested_post_stars || facVar.paid_suggested_post_ton) {
                int i = this.K1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (currentTime - this.k.date < gg7.w1(i).r4.h.g(TimeUnit.SECONDS)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean d5() {
        return f5(this.k);
    }

    public final boolean d6() {
        if (this.Y1) {
            if (this.D != 5 && !f5(this.k)) {
                if (!Y2() || this.N1 == null) {
                    if (this.v != null && this.N1 != null) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final tcd e2() {
        if (!M4()) {
            return null;
        }
        edd eddVar = this.k3;
        if (eddVar != null) {
            return eddVar;
        }
        ?? tcdVar = new tcd();
        tcdVar.type = "telegram_story";
        ?? tLObject = new TLObject();
        tLObject.id = this.k.media.id;
        tLObject.peer = gg7.w1(this.K1).C1(this.k.media.user_id);
        e0d e0dVar = this.k.media.storyItem;
        if (e0dVar != null) {
            tLObject.flags |= 1;
            tLObject.storyItem = e0dVar;
        }
        tcdVar.attributes.add(tLObject);
        this.k3 = tcdVar;
        return tcdVar;
    }

    public final boolean e4() {
        return f4(this.k);
    }

    public final boolean e6() {
        if (this.k2) {
            return false;
        }
        return true;
    }

    public final void f(int i, long j, boolean z) {
        boolean z2;
        fac facVar = this.k;
        if (facVar.reactions == null) {
            facVar.reactions = new ygc();
            fac facVar2 = this.k;
            ygc ygcVar = facVar2.reactions;
            boolean z4 = false;
            if (E0(facVar2) == zhf.h(this.K1).e()) {
                z2 = true;
            } else {
                z2 = false;
            }
            ygcVar.reactions_as_tags = z2;
            ygc ygcVar2 = this.k.reactions;
            if (C3() || D3()) {
                z4 = true;
            }
            ygcVar2.can_see_list = z4;
        }
        g(this.K1, this.k.reactions, i, j, z);
    }

    public final TLObject f1() {
        fac facVar = this.k;
        if (facVar != null) {
            bnc bncVar = facVar.from_id;
            boolean z = bncVar instanceof snc;
            int i = this.K1;
            if (z) {
                return gg7.w1(i).O0(Long.valueOf(this.k.from_id.channel_id));
            }
            if (bncVar instanceof wnc) {
                return gg7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
            }
            if (bncVar instanceof unc) {
                return gg7.w1(i).O0(Long.valueOf(this.k.from_id.chat_id));
            }
            return null;
        }
        return null;
    }

    public final boolean f3() {
        return this.k.media_unread;
    }

    public final boolean f6() {
        if (!E4()) {
            int i = this.D;
            if (i == 13 || i == 15 || i == 5 || i == 19 || u3()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long g2() {
        int i = this.K1;
        iqb O0 = gg7.w1(i).O0(Long.valueOf(-E0(this.k)));
        return h2(i, this.k, o3h.b(o3h.b(o3h.b(0, 1, gd2.c0(O0)), 4, gd2.p0(O0)), 8, iif.w(gg7.w1(i).b2(Long.valueOf(E0(this.k))))));
    }

    public final boolean g3() {
        fac facVar;
        gac gacVar;
        t8d c2;
        ibd ibdVar;
        if (!l5() || (facVar = this.k) == null || (gacVar = facVar.action) == null || gacVar.wallpaper == null || (c2 = gg7.w1(this.K1).c2(E0(this.k))) == null || (ibdVar = c2.wallpaper) == null || !c2.wallpaper_overridden || this.k.action.wallpaper.id != ibdVar.id) {
            return false;
        }
        return true;
    }

    public final boolean g4() {
        if (this.D == 17 && (s1(this.k) instanceof hgc)) {
            return true;
        }
        return false;
    }

    public final boolean g5() {
        fac facVar;
        mfc mfcVar;
        if (f5(this.k) && (facVar = this.k) != null && (mfcVar = facVar.media) != null && mfcVar.ttl_seconds == Integer.MAX_VALUE) {
            return true;
        }
        return false;
    }

    public final boolean g6() {
        return h6(this.k);
    }

    public final Spannable h0(p1d p1dVar) {
        CharSequence i0 = i0(p1dVar.title, c4());
        if (!(i0 instanceof Spannable)) {
            i0 = new SpannableStringBuilder(i0);
        }
        Spannable spannable = (Spannable) i0;
        spannable.setSpan(new eff("task?" + p1dVar.id, 0), 0, i0.length(), 33);
        return spannable;
    }

    public final long h1() {
        long j = this.d;
        if (j != 0) {
            return j;
        }
        return i1();
    }

    public final boolean h3() {
        return s1(this.k) instanceof pfc;
    }

    public final boolean h5() {
        fac facVar = this.k;
        if (facVar != null) {
            if (f5(facVar) || (u4() && k9f.p(this))) {
                fac facVar2 = this.k;
                if (facVar2.voiceTranscriptionOpen && facVar2.voiceTranscription != null) {
                    if (facVar2.voiceTranscriptionFinal || k9f.o(this)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean i() {
        bnc bncVar;
        if (!oia.P0) {
            return false;
        }
        fac facVar = this.k;
        if (facVar != null && (bncVar = facVar.peer_id) != null && (bncVar.channel_id != 0 || bncVar.chat_id != 0)) {
            gg7 w1 = gg7.w1(this.K1);
            bnc bncVar2 = this.k.peer_id;
            long j = bncVar2.channel_id;
            if (j == 0) {
                j = bncVar2.chat_id;
            }
            iqb O0 = w1.O0(Long.valueOf(j));
            if ((O0 == null || !O0.gigagroup) && O0 != null && ((gd2.C(O0.banned_rights, 8) || gd2.C(O0.default_banned_rights, 8)) && !gd2.N(O0))) {
                return false;
            }
        }
        return true;
    }

    public final long i1() {
        long j = this.e;
        if (j != 0) {
            return j;
        }
        return this.k.grouped_id;
    }

    public final boolean i3() {
        if (L0() != null && !Z4(this.k) && !W3() && !f5(this.k) && !Y2()) {
            return true;
        }
        return false;
    }

    public final boolean i6() {
        fac facVar = this.k;
        if (facVar != null && facVar.peer_id != null && !b4() && !E4() && gg7.w1(this.K1).Q2(E0(this.k))) {
            return true;
        }
        return false;
    }

    public final void j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.j():void");
    }

    public final int j1() {
        fac facVar = this.k;
        int i = facVar.ephemeralAnchorMsgId;
        if (i != 0) {
            return i;
        }
        return facVar.id;
    }

    public final boolean j4() {
        if (s1(this.k) != null && s1(this.k).nopremium) {
            return false;
        }
        return k4(I0());
    }

    public final boolean j5() {
        if (this.D != 17) {
            return false;
        }
        mfc s1 = s1(this.k);
        if (!(s1 instanceof hgc)) {
            return false;
        }
        return k5((hgc) s1);
    }

    public final void k(CharSequence charSequence) {
        s8d s8dVar;
        TextPaint textPaint;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        int[] iArr = null;
        if (D3()) {
            s8dVar = gg7.w1(this.K1).b2(Long.valueOf(this.k.from_id.user_id));
        } else {
            s8dVar = null;
        }
        this.v = charSequence;
        ArrayList S0 = S0();
        if (s1(this.k) instanceof wfc) {
            textPaint = ave.r2;
        } else {
            textPaint = ave.i2;
        }
        if (i()) {
            iArr = new int[1];
        }
        CharSequence m = wx3.m(this.v, textPaint.getFontMetricsInt(), false, iArr, 0);
        this.v = m;
        Spannable Q5 = Q5(m, S0, textPaint.getFontMetricsInt(), false);
        this.v = Q5;
        if (iArr != null && iArr[0] > 1) {
            S5(Q5, iArr);
        }
        I(iArr);
        o0(s8dVar);
        b6();
    }

    public final void k6() {
        fac facVar;
        if (!this.L2 && this.v != null && (facVar = this.k) != null && facVar.entities != null) {
            bnc bncVar = facVar.from_id;
            if (bncVar instanceof wnc) {
                long j = bncVar.user_id;
                if (j == 777000 || j == 489000) {
                    Pattern pattern = z3;
                    if (pattern == null) {
                        pattern = Pattern.compile("[\\d\\-]{5,8}");
                        z3 = pattern;
                    }
                    try {
                        Matcher matcher = pattern.matcher(this.v);
                        if (matcher.find()) {
                            ?? tLObject = new TLObject();
                            tLObject.offset = matcher.start();
                            tLObject.length = matcher.end() - tLObject.offset;
                            this.k.entities.add(tLObject);
                        }
                    } catch (Exception e) {
                        qe4.g(e, false);
                    }
                    this.L2 = true;
                }
            }
        }
    }

    public final void l(int i, String str) {
        fac facVar = this.k;
        if (facVar == null) {
            return;
        }
        if (i != 0) {
            facVar.flags |= 1073741824;
            facVar.quick_reply_shortcut_id = i;
            ?? tLObject = new TLObject();
            tLObject.shortcut_id = i;
            this.k.quick_reply_shortcut = tLObject;
        } else if (str != null) {
            ?? tLObject2 = new TLObject();
            tLObject2.shortcut = str;
            this.k.quick_reply_shortcut = tLObject2;
        } else {
            facVar.flags &= -1073741825;
            facVar.quick_reply_shortcut_id = 0;
            facVar.quick_reply_shortcut = null;
        }
    }

    public final void l0() {
        boolean z;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        boolean z2;
        boolean z4;
        e0d e0dVar;
        boolean z5;
        if (!u4()) {
            if (K2(this.k)) {
                this.z = null;
                return;
            }
            boolean i6 = i6();
            if (this.z != null) {
                if (this.M2) {
                    fac facVar = this.k;
                    if (facVar.translatedText != null || (this.N2 && facVar.translatedSummaryText != null)) {
                        z5 = true;
                        if (z5 == this.T2 && this.N2 == this.V2 && i6 == this.U2) {
                            return;
                        }
                    }
                }
                z5 = false;
                if (z5 == this.T2) {
                    return;
                }
            }
            this.U2 = i6;
            fac facVar2 = this.k;
            String str = facVar2.message;
            ArrayList<fec> arrayList = facVar2.entities;
            if (this.D == 23) {
                mfc mfcVar = facVar2.media;
                if (mfcVar != null && (e0dVar = mfcVar.storyItem) != null) {
                    str = e0dVar.caption;
                    arrayList = e0dVar.entities;
                    z = true;
                    fac facVar3 = this.k;
                    tL_textWithEntities = facVar3.translatedSummaryText;
                    if (tL_textWithEntities == null && this.N2 && this.M2) {
                        this.V2 = true;
                        this.T2 = true;
                        str = tL_textWithEntities.text;
                        arrayList = tL_textWithEntities.entities;
                    } else {
                        tL_textWithEntities2 = facVar3.summaryText;
                        if (tL_textWithEntities2 == null && this.N2) {
                            this.V2 = true;
                            this.T2 = false;
                            str = tL_textWithEntities2.text;
                            arrayList = tL_textWithEntities2.entities;
                        } else {
                            tL_textWithEntities3 = facVar3.translatedText;
                            if (tL_textWithEntities3 == null && this.M2) {
                                this.V2 = false;
                                this.T2 = true;
                                str = tL_textWithEntities3.text;
                                arrayList = tL_textWithEntities3.entities;
                            } else {
                                this.V2 = false;
                                this.T2 = false;
                            }
                        }
                    }
                    if (T3() && !(s1(this.k) instanceof wfc) && !TextUtils.isEmpty(str)) {
                        CharSequence m = wx3.m(str, ave.i2.getFontMetricsInt(), false, null, 0);
                        this.z = m;
                        this.z = Q5(m, arrayList, ave.i2.getFontMetricsInt(), false);
                        if (this.k.send_state != 0) {
                            z2 = false;
                        } else {
                            z2 = !arrayList.isEmpty();
                        }
                        if (!z && (z2 || (this.T == 0 && !(s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_old) && !(s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_layer68) && !(s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_layer74) && !(s1(this.k) instanceof TLRPC.TL_messageMediaDocument_old) && !(s1(this.k) instanceof TLRPC.TL_messageMediaDocument_layer68) && !(s1(this.k) instanceof TLRPC.TL_messageMediaDocument_layer74) && ((!b4() || this.k.send_state == 0) && this.k.id >= 0)))) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            if (N(this.z)) {
                                try {
                                    pm.c((Spannable) this.z, 5, false, true);
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                }
                            }
                            h(c4(), this.z, true, 0, 0, true);
                        }
                        c(this.z, false, z4);
                        this.z = tq4.a(this.z, true);
                        if (Z4(this.k)) {
                            h(c4(), this.z, true, 3, (int) P0(), false);
                        } else if (W3() || f5(this.k)) {
                            h(c4(), this.z, true, 4, (int) P0(), false);
                        }
                        n(this.z);
                        if (this.U2) {
                            O5(this.z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                arrayList = new ArrayList<>();
                str = "";
            } else if (A2()) {
                fac facVar4 = this.k;
                str = facVar4.media.description;
                facVar4.message = str;
            }
            z = false;
            fac facVar32 = this.k;
            tL_textWithEntities = facVar32.translatedSummaryText;
            if (tL_textWithEntities == null) {
            }
            tL_textWithEntities2 = facVar32.summaryText;
            if (tL_textWithEntities2 == null) {
            }
            tL_textWithEntities3 = facVar32.translatedText;
            if (tL_textWithEntities3 == null) {
            }
            this.V2 = false;
            this.T2 = false;
            if (T3()) {
            }
        }
    }

    public final int l2() {
        fac facVar;
        if (this.M2 && !this.N2 && (facVar = this.k) != null && !facVar.voiceTranscriptionOpen && facVar.translatedText != null) {
            return facVar.translatedUntranslatedStart;
        }
        return -1;
    }

    public final boolean l3() {
        fac facVar = this.k;
        if (facVar != null && (facVar.flags & 32768) != 0 && facVar.edit_date != 0 && !facVar.edit_hide) {
            return true;
        }
        return false;
    }

    public final boolean l4() {
        jfc jfcVar = this.k.fwd_from;
        if (jfcVar != null && !TextUtils.isEmpty(jfcVar.from_name)) {
            return true;
        }
        return false;
    }

    public final boolean l5() {
        if (this.D != 22) {
            fac facVar = this.k;
            if (facVar == null || !(facVar.action instanceof gdc)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final int l6() {
        int i;
        fp9 fp9Var = this.z2;
        if (fp9Var != null) {
            return fp9Var.t();
        }
        if (this.C2 == null) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.C2.size(); i3++) {
            int i4 = ((w77) this.C2.get(i3)).f;
            w77 w77Var = (w77) this.C2.get(i3);
            if (w77Var.N && w77Var.h()) {
                i = w77Var.J;
            } else {
                i = w77Var.w;
            }
            i2 += i + i4 + ((w77) this.C2.get(i3)).h;
        }
        return i2;
    }

    public final void m() {
        n(this.v);
    }

    public final void m0() {
        String str;
        ArrayList<fec> arrayList;
        apc apcVar;
        if (this.D != 17) {
            return;
        }
        mfc s1 = s1(this.k);
        if ((s1 instanceof hgc) && (apcVar = ((hgc) s1).results) != null) {
            str = apcVar.solution;
            arrayList = apcVar.solution_entities;
        } else {
            str = null;
            arrayList = null;
        }
        if (str != null) {
            CharSequence m = wx3.m(str, ave.V2.getFontMetricsInt(), false, null, 0);
            this.A = m;
            Spannable Q5 = Q5(m, arrayList, ave.V2.getFontMetricsInt(), false);
            this.A = Q5;
            b(Q5, arrayList, c4(), true, false, false, 0);
            return;
        }
        this.A = null;
    }

    public final q6c m1() {
        return n1(this.k);
    }

    public final s8d m2(AbstractMap abstractMap, bm6 bm6Var, long j) {
        s8d s8dVar;
        if (abstractMap != null) {
            s8dVar = (s8d) abstractMap.get(Long.valueOf(j));
        } else if (bm6Var != null) {
            s8dVar = (s8d) bm6Var.f(j);
        } else {
            s8dVar = null;
        }
        if (s8dVar == null) {
            return gg7.w1(this.K1).b2(Long.valueOf(j));
        }
        return s8dVar;
    }

    public final boolean m3() {
        fac facVar = this.k;
        if (facVar.send_state == 3 && facVar.id > 0) {
            return true;
        }
        return false;
    }

    public final boolean m4() {
        if (this.D != 17) {
            return false;
        }
        mfc s1 = s1(this.k);
        if (!(s1 instanceof hgc)) {
            return false;
        }
        return ((hgc) s1).poll.public_voters;
    }

    public final boolean m5() {
        fac facVar;
        if (l5() && (facVar = this.k) != null) {
            gac gacVar = facVar.action;
            if ((gacVar instanceof cdc) && ((cdc) gacVar).for_both) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int m6(nc2 nc2Var) {
        if (this.C2 == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.C2.size(); i2++) {
            i += ((w77) this.C2.get(i2)).n(nc2Var) + ((w77) this.C2.get(i2)).f + ((w77) this.C2.get(i2)).h;
        }
        return i;
    }

    public final void n(CharSequence charSequence) {
        fac facVar;
        z77 z77Var = this.C;
        if (z77Var != null) {
            if (z77Var.s5()) {
                h(c4(), charSequence, false, 3, Integer.MAX_VALUE, false);
            } else if (Z4(z77Var.k)) {
                h(c4(), charSequence, false, 3, (int) z77Var.P0(), false);
            } else {
                if (z77Var.W3() || f5(z77Var.k)) {
                    h(c4(), charSequence, false, 4, (int) z77Var.P0(), false);
                }
                if (charSequence == this.v && (facVar = this.k) != null) {
                    gac gacVar = facVar.action;
                    if ((gacVar instanceof ydc) || (gacVar instanceof xdc)) {
                        q6();
                    }
                }
            }
        }
    }

    public final void n0(s8d s8dVar) {
        kyb kybVar;
        int i = this.K1;
        if (s8dVar == null && D3()) {
            s8dVar = gg7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
        }
        z77 z77Var = this.C;
        if (z77Var != null && r1(z77Var) != null && r1(this.C).game != null) {
            kybVar = r1(this.C).game;
        } else {
            kybVar = null;
        }
        if (kybVar == null) {
            if (s8dVar != null && s8dVar.id == zhf.h(i).e()) {
                this.v = rf6.a0("ActionYouScored", null, 2131754485, rf6.G(this.k.action.score, "Points", new Object[0]));
                return;
            } else {
                this.v = T5(rf6.a0("ActionUserScored", null, 2131754499, rf6.G(this.k.action.score, "Points", new Object[0])), "un1", s8dVar);
                return;
            }
        }
        if (s8dVar != null && s8dVar.id == zhf.h(i).e()) {
            this.v = rf6.a0("ActionYouScoredInGame", null, 2131754484, rf6.G(this.k.action.score, "Points", new Object[0]));
        } else {
            this.v = T5(rf6.a0("ActionUserScoredInGame", null, 2131754498, rf6.G(this.k.action.score, "Points", new Object[0])), "un1", s8dVar);
        }
        this.v = T5(this.v, "un2", kybVar);
    }

    public final boolean n3() {
        boolean z = s1(this.k) instanceof fgc;
        fac facVar = this.k;
        if (z) {
            if (s1(facVar).photo.id == 0) {
                return true;
            }
            return false;
        } else if ((s1(facVar) instanceof rfc) && s1(this.k).document.dc_id == 0) {
            return true;
        } else {
            return false;
        }
    }

    public final boolean n4() {
        return o4(this.k);
    }

    public final boolean n5() {
        return s1(this.k) instanceof ogc;
    }

    public final int n6() {
        int i;
        fp9 fp9Var = this.z2;
        if (fp9Var != null) {
            return fp9Var.t();
        }
        Integer num = this.c3;
        if (num != null) {
            return num.intValue();
        }
        if (this.C2 == null) {
            this.c3 = 0;
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.C2.size(); i3++) {
            int i4 = ((w77) this.C2.get(i3)).f;
            w77 w77Var = (w77) this.C2.get(i3);
            if (w77Var.N) {
                i = w77Var.J;
            } else {
                i = w77Var.w;
            }
            i2 += i4 + i + ((w77) this.C2.get(i3)).h;
        }
        this.c3 = Integer.valueOf(i2);
        return i2;
    }

    public final boolean o() {
        mfc s1 = s1(this.k);
        if (!(s1 instanceof kgc) || z3(this.k)) {
            return false;
        }
        kgc kgcVar = (kgc) s1;
        if (kgcVar.todo.list.size() >= gg7.w1(this.K1).r4.P3.f()) {
            return false;
        }
        if (!c4()) {
            q1d q1dVar = kgcVar.todo;
            if (!q1dVar.others_can_complete || !q1dVar.others_can_append) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void o0(defpackage.s8d r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.o0(s8d):void");
    }

    public final boolean o3() {
        mfc mfcVar;
        tcd tcdVar;
        mfc mfcVar2;
        Boolean bool = this.X2;
        fac facVar = this.k;
        boolean z = false;
        if (bool != null) {
            if (facVar == null || (mfcVar2 = facVar.media) == null || mfcVar2.webpage == null || !bool.booleanValue()) {
                return false;
            }
            return true;
        }
        if (facVar != null && (mfcVar = facVar.media) != null && (tcdVar = mfcVar.webpage) != null && !TextUtils.isEmpty(n7g.e(tcdVar.url))) {
            z = true;
        }
        this.X2 = Boolean.valueOf(z);
        return z;
    }

    public final boolean o5() {
        if (!(s1(this.k) instanceof ogc) || s1(this.k).webpage.document == null || G3(s1(this.k).webpage.document, false)) {
            return false;
        }
        return true;
    }

    public final void o6() {
        boolean z = !this.i1;
        this.i1 = z;
        gg7.w1(this.K1).d4.edit().putBoolean("c" + E0(this.k) + "_rec", z).apply();
    }

    public final void p0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.p0():void");
    }

    public final int p1() {
        fp9 fp9Var = this.z2;
        if (fp9Var != null) {
            ArrayList arrayList = fp9Var.h;
            ArrayList arrayList2 = fp9Var.g;
            if (!arrayList2.isEmpty() && !fp9Var.d && !fp9Var.H()) {
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (((yn9) obj).b >= arrayList2.size() - 1) {
                            return fp9Var.C;
                        }
                    }
                }
                bo9 bo9Var = (bo9) c50.g(1, arrayList2);
                if (bo9Var.w()) {
                    return fp9Var.C;
                }
                return bo9Var.K();
            }
            return fp9Var.C;
        }
        return this.v2;
    }

    public final tad p2() {
        qvb V1;
        if (!u4() || (V1 = V1(I0())) == null) {
            return null;
        }
        return V1.display_metadata;
    }

    public final boolean p3() {
        return q3(this.k);
    }

    public final boolean p4() {
        if (this.D != 17) {
            return false;
        }
        mfc s1 = s1(this.k);
        if (!(s1 instanceof hgc)) {
            return false;
        }
        return ((hgc) s1).poll.quiz;
    }

    public final boolean p5() {
        fac facVar = this.k;
        if (q3(facVar) && facVar.ephemeralAnchorMsgId != 0) {
            return true;
        }
        return false;
    }

    public final boolean q() {
        mfc s1 = s1(this.k);
        if (!(s1 instanceof kgc) || z3(this.k)) {
            return false;
        }
        kgc kgcVar = (kgc) s1;
        if (!c4() && !kgcVar.todo.others_can_complete) {
            return false;
        }
        return true;
    }

    public final void q0(s8d s8dVar, boolean z) {
        String str;
        String str2;
        String a0;
        if (s8dVar == null) {
            s8dVar = gg7.w1(this.K1).b2(Long.valueOf(E0(this.k)));
        }
        if (s8dVar != null) {
            str = iif.k(s8dVar, true);
        } else {
            str = "";
        }
        try {
            if ("XTR".equals(this.k.action.currency)) {
                str2 = "XTR " + this.k.action.total_amount;
            } else {
                rf6 D0 = rf6.D0();
                gac gacVar = this.k.action;
                str2 = D0.p(gacVar.total_amount, gacVar.currency);
            }
        } catch (Exception e) {
            qe4.g(e, true);
            str2 = "<error>";
        }
        z77 z77Var = this.C;
        if (z77Var != null && (r1(z77Var) instanceof TLRPC.TL_messageMediaInvoice)) {
            gac gacVar2 = this.k.action;
            if (gacVar2.subscription_until_date != 0) {
                z77 z77Var2 = this.C;
                if (z) {
                    a0 = rf6.a0(null, null, 2131746896, str, str2, r1(z77Var2).title, rf6.x(this.k.action.subscription_until_date, false));
                    this.v = a0;
                } else {
                    a0 = rf6.a0(null, null, 2131746892, str2, str, r1(z77Var2).title, rf6.x(this.k.action.subscription_until_date, false));
                    this.v = a0;
                }
            } else if (gacVar2.recurring_init && !z) {
                a0 = rf6.a0(null, null, 2131746893, str2, str, r1(this.C).title);
                this.v = a0;
            } else {
                a0 = rf6.a0(null, null, 2131746898, str2, str, r1(this.C).title);
                this.v = a0;
            }
        } else {
            gac gacVar3 = this.k.action;
            int i = gacVar3.subscription_until_date;
            if (i != 0) {
                long j = i;
                if (z) {
                    a0 = rf6.a0(null, null, 2131746897, str, str2, rf6.x(j, false));
                    this.v = a0;
                } else {
                    a0 = rf6.a0(null, null, 2131746891, str2, str, rf6.x(j, false));
                    this.v = a0;
                }
            } else if (gacVar3.recurring_init && !z) {
                a0 = rf6.a0(null, null, 2131746894, str2, str);
                this.v = a0;
            } else {
                a0 = rf6.a0(null, null, 2131746895, str2, str);
                this.v = a0;
            }
        }
        this.v = n2b.c1(a0);
    }

    public final int q1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.q1():int");
    }

    public final int q2() {
        String str;
        Integer num = this.t3;
        if (num != null) {
            return num.intValue();
        }
        if (!Z4(this.k)) {
            this.t3 = -1;
            return -1;
        }
        mfc r1 = r1(this);
        int i = r1.video_timestamp;
        if (i != 0) {
            return i;
        }
        tcd tcdVar = r1.webpage;
        if (tcdVar != null && (str = tcdVar.url) != null) {
            try {
                int V = LaunchActivity.V(Uri.parse(str));
                this.t3 = Integer.valueOf(V);
                return V;
            } catch (Exception unused) {
            }
        }
        this.t3 = -1;
        return -1;
    }

    public final boolean q4() {
        if (!m3() && !E4() && D4() && !q3(this.k) && !u3() && z()) {
            return true;
        }
        return false;
    }

    public final boolean q5() {
        return r5(this.k);
    }

    public final void q6() {
        int i = this.K1;
        r6(gg7.w1(i).d, gg7.w1(i).b, null, null);
    }

    public final void r0(iqb iqbVar, s8d s8dVar) {
        boolean z;
        String r;
        if (s8dVar == null && iqbVar == null) {
            boolean D3 = D3();
            int i = this.K1;
            if (D3) {
                s8dVar = gg7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
            }
            if (s8dVar == null) {
                bnc bncVar = this.k.peer_id;
                if (bncVar instanceof snc) {
                    iqbVar = gg7.w1(i).O0(Long.valueOf(this.k.peer_id.channel_id));
                } else if (bncVar instanceof unc) {
                    iqbVar = gg7.w1(i).O0(Long.valueOf(this.k.peer_id.chat_id));
                }
            }
        }
        z77 z77Var = this.C;
        if (z77Var != null) {
            fac facVar = z77Var.k;
            if (!(facVar instanceof uhc) && !(facVar.action instanceof bcc)) {
                if (z77Var.W3()) {
                    String M0 = rf6.M0(2131754587, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M0, "un1", iqbVar);
                    return;
                } else if (Z4(this.C.k)) {
                    String M02 = rf6.M0(2131754579, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M02, "un1", iqbVar);
                    return;
                } else if (H3(this.C.k)) {
                    String M03 = rf6.M0(2131754588, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M03, "un1", iqbVar);
                    return;
                } else if (f5(this.C.k)) {
                    String M04 = rf6.M0(2131754578, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M04, "un1", iqbVar);
                    return;
                } else if (this.C.u4()) {
                    String M05 = rf6.M0(2131754582, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M05, "un1", iqbVar);
                    return;
                } else if ((this.C.G4() || this.C.V2()) && !this.C.S2()) {
                    String M06 = rf6.M0(2131754581, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M06, "un1", iqbVar);
                    return;
                } else if (r1(this.C) instanceof rfc) {
                    String M07 = rf6.M0(2131754592, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M07, "un1", iqbVar);
                    return;
                } else if (r1(this.C) instanceof xfc) {
                    String M08 = rf6.M0(2131754590, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M08, "un1", iqbVar);
                    return;
                } else if (r1(this.C) instanceof yfc) {
                    String M09 = rf6.M0(2131754589, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M09, "un1", iqbVar);
                    return;
                } else if (r1(this.C) instanceof nfc) {
                    String M010 = rf6.M0(2131754593, null);
                    if (s8dVar != 0) {
                        iqbVar = s8dVar;
                    }
                    this.v = T5(M010, "un1", iqbVar);
                    return;
                } else {
                    boolean z2 = r1(this.C) instanceof hgc;
                    z77 z77Var2 = this.C;
                    if (z2) {
                        if (((hgc) r1(z77Var2)).poll.quiz) {
                            String M011 = rf6.M0(2131754583, null);
                            if (s8dVar != 0) {
                                iqbVar = s8dVar;
                            }
                            this.v = T5(M011, "un1", iqbVar);
                            return;
                        }
                        String M012 = rf6.M0(2131754584, null);
                        if (s8dVar != 0) {
                            iqbVar = s8dVar;
                        }
                        this.v = T5(M012, "un1", iqbVar);
                        return;
                    } else if (r1(z77Var2) instanceof fgc) {
                        String M013 = rf6.M0(2131754585, null);
                        if (s8dVar != 0) {
                            iqbVar = s8dVar;
                        }
                        this.v = T5(M013, "un1", iqbVar);
                        return;
                    } else {
                        boolean z4 = r1(this.C) instanceof egc;
                        z77 z77Var3 = this.C;
                        if (z4) {
                            egc egcVar = (egc) r1(z77Var3);
                            if (iqbVar != null) {
                                r = iqbVar.title;
                            } else {
                                r = iif.r(s8dVar);
                            }
                            this.v = rf6.G((int) egcVar.stars_amount, "NotificationPinnedPaidMedia", r);
                            return;
                        }
                        boolean z5 = r1(z77Var3) instanceof wfc;
                        z77 z77Var4 = this.C;
                        if (z5) {
                            String a0 = rf6.a0("ActionPinnedGame", null, 2131754591, "🎮 " + r1(z77Var4).game.title);
                            if (s8dVar != 0) {
                                iqbVar = s8dVar;
                            }
                            CharSequence T5 = T5(a0, "un1", iqbVar);
                            this.v = T5;
                            this.v = wx3.m(T5, ave.i2.getFontMetricsInt(), false, null, 0);
                            return;
                        }
                        CharSequence charSequence = z77Var4.v;
                        if (charSequence != null && charSequence.length() > 0) {
                            CharSequence cloneSpans = pn.cloneSpans(this.C.v);
                            if (cloneSpans.length() > 20) {
                                cloneSpans = cloneSpans.subSequence(0, 20);
                                z = true;
                            } else {
                                z = false;
                            }
                            SpannableStringBuilder m = wx3.m(cloneSpans, ave.i2.getFontMetricsInt(), true, null, 0);
                            z77 z77Var5 = this.C;
                            if (z77Var5 != null && z77Var5.k != null) {
                                m = z77Var5.P5(m, ave.i2.getFontMetricsInt());
                            }
                            cw6.g(this.C, (Spannable) m);
                            if (z) {
                                if (m instanceof SpannableStringBuilder) {
                                    ((SpannableStringBuilder) m).append((CharSequence) "...");
                                } else if (m != null) {
                                    m = new SpannableStringBuilder(m).append((CharSequence) "...");
                                }
                            }
                            SpannableStringBuilder n0 = pm.n0(rf6.M0(2131754580, null), m);
                            if (s8dVar != 0) {
                                iqbVar = s8dVar;
                            }
                            this.v = T5(n0, "un1", iqbVar);
                            return;
                        }
                        String M014 = rf6.M0(2131754586, null);
                        if (s8dVar != 0) {
                            iqbVar = s8dVar;
                        }
                        this.v = T5(M014, "un1", iqbVar);
                        return;
                    }
                }
            }
        }
        String M015 = rf6.M0(2131754586, null);
        if (s8dVar != null) {
            iqbVar = s8dVar;
        }
        this.v = T5(M015, "un1", iqbVar);
    }

    public final boolean r3() {
        return s3(this.k);
    }

    public final boolean r4() {
        fac facVar;
        ihc ihcVar;
        z77 z77Var = this.C;
        if ((z77Var == null || !(z77Var.k instanceof uhc)) && (ihcVar = (facVar = this.k).reply_to) != null) {
            if ((ihcVar.reply_to_msg_id != 0 || ihcVar.reply_to_random_id != 0) && (facVar.flags & 8) != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r6(java.util.AbstractMap r38, java.util.AbstractMap r39, defpackage.bm6 r40, defpackage.bm6 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.r6(java.util.AbstractMap, java.util.AbstractMap, bm6, bm6):void");
    }

    public boolean s(boolean z, iqb iqbVar) {
        fac facVar;
        boolean K4 = K4();
        int i = this.K1;
        if (!K4 || (facVar = this.k) == null || facVar.dialog_id != zhf.h(i).e()) {
            if ((this.T == 0 && this.R0 == null && r(i, z, this.k, iqbVar)) || q3(this.k)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void s0(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        trc trcVar;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        boolean B2 = B2();
        fac facVar = this.k;
        if (B2) {
            ifc ifcVar = (ifc) facVar.media.extended_media.get(0);
            if (!z) {
                this.p0 = new ArrayList(Collections.singletonList(ifcVar.thumb));
            } else {
                s6(this.p0, Collections.singletonList(ifcVar.thumb));
            }
            this.n0 = this.k;
            if (this.I1 == null) {
                R();
            }
        } else if (facVar instanceof whc) {
            gac gacVar = facVar.action;
            if (gacVar instanceof yac) {
                TLRPC.Photo photo = gacVar.photo;
                if (!z) {
                    this.p0 = new ArrayList(photo.sizes);
                } else {
                    ArrayList arrayList12 = this.p0;
                    if (arrayList12 != null && !arrayList12.isEmpty()) {
                        for (int i = 0; i < this.p0.size(); i++) {
                            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.p0.get(i);
                            int i2 = 0;
                            while (true) {
                                if (i2 < photo.sizes.size()) {
                                    TLRPC.PhotoSize photoSize2 = photo.sizes.get(i2);
                                    if (!(photoSize2 instanceof TLRPC.TL_photoSizeEmpty) && photoSize2.type.equals(photoSize.type)) {
                                        photoSize.location = photoSize2.location;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        }
                    }
                }
                if (photo.dc_id != 0 && (arrayList11 = this.p0) != null) {
                    int size = arrayList11.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        TLRPC.FileLocation fileLocation = ((TLRPC.PhotoSize) this.p0.get(i3)).location;
                        if (fileLocation != null) {
                            fileLocation.dc_id = photo.dc_id;
                            fileLocation.file_reference = photo.file_reference;
                        }
                    }
                }
                this.n0 = this.k.action.photo;
            }
        } else if (this.n == null && this.o == null) {
            mfc s1 = s1(facVar);
            TLRPC.Photo photo2 = null;
            if (s1 != null && !(s1(this.k) instanceof vfc)) {
                boolean z2 = s1(this.k) instanceof fgc;
                fac facVar2 = this.k;
                if (z2) {
                    TLRPC.Photo photo3 = s1(facVar2).photo;
                    if (z && ((arrayList10 = this.p0) == null || arrayList10.size() == photo3.sizes.size())) {
                        ArrayList arrayList13 = this.p0;
                        if (arrayList13 != null && !arrayList13.isEmpty()) {
                            for (int i4 = 0; i4 < this.p0.size(); i4++) {
                                TLRPC.PhotoSize photoSize3 = (TLRPC.PhotoSize) this.p0.get(i4);
                                if (photoSize3 != null) {
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= photo3.sizes.size()) {
                                            break;
                                        }
                                        TLRPC.PhotoSize photoSize4 = photo3.sizes.get(i5);
                                        if (photoSize4 != null && !(photoSize4 instanceof TLRPC.TL_photoSizeEmpty)) {
                                            if (photoSize4.type.equals(photoSize3.type)) {
                                                photoSize3.location = photoSize4.location;
                                                break;
                                            } else if ("s".equals(photoSize3.type) && (photoSize4 instanceof TLRPC.TL_photoStrippedSize)) {
                                                this.p0.set(i4, photoSize4);
                                                break;
                                            }
                                        }
                                        i5++;
                                    }
                                }
                            }
                        }
                    } else {
                        this.p0 = new ArrayList(photo3.sizes);
                    }
                    this.n0 = s1(this.k).photo;
                    return;
                }
                boolean z4 = s1(facVar2) instanceof rfc;
                fac facVar3 = this.k;
                if (z4) {
                    TLRPC.Photo photo4 = ((rfc) s1(facVar3)).video_cover;
                    if (photo4 != null) {
                        if (z && ((arrayList9 = this.p0) == null || arrayList9.size() == photo4.sizes.size())) {
                            ArrayList arrayList14 = this.p0;
                            if (arrayList14 != null && !arrayList14.isEmpty()) {
                                for (int i6 = 0; i6 < this.p0.size(); i6++) {
                                    TLRPC.PhotoSize photoSize5 = (TLRPC.PhotoSize) this.p0.get(i6);
                                    if (photoSize5 != null) {
                                        int i7 = 0;
                                        while (true) {
                                            if (i7 >= photo4.sizes.size()) {
                                                break;
                                            }
                                            TLRPC.PhotoSize photoSize6 = photo4.sizes.get(i7);
                                            if (photoSize6 != null && !(photoSize6 instanceof TLRPC.TL_photoSizeEmpty)) {
                                                if (photoSize6.type.equals(photoSize5.type)) {
                                                    photoSize5.location = photoSize6.location;
                                                    break;
                                                } else if ("s".equals(photoSize5.type) && (photoSize6 instanceof TLRPC.TL_photoStrippedSize)) {
                                                    this.p0.set(i6, photoSize6);
                                                    break;
                                                }
                                            }
                                            i7++;
                                        }
                                    }
                                }
                            }
                        } else {
                            this.p0 = new ArrayList(photo4.sizes);
                        }
                        this.n0 = photo4;
                        return;
                    }
                    TLRPC.Document L0 = L0();
                    if (k3(L0)) {
                        if (z && (arrayList8 = this.p0) != null) {
                            if (!arrayList8.isEmpty()) {
                                s6(this.p0, L0.thumbs);
                            }
                        } else {
                            ArrayList arrayList15 = new ArrayList();
                            this.p0 = arrayList15;
                            arrayList15.addAll(L0.thumbs);
                        }
                        this.n0 = L0;
                        return;
                    }
                    return;
                }
                boolean z5 = s1(facVar3) instanceof wfc;
                fac facVar4 = this.k;
                if (z5) {
                    TLRPC.Document document = s1(facVar4).game.document;
                    if (document != null && k3(document)) {
                        if (!z) {
                            ArrayList arrayList16 = new ArrayList();
                            this.p0 = arrayList16;
                            arrayList16.addAll(document.thumbs);
                        } else {
                            ArrayList arrayList17 = this.p0;
                            if (arrayList17 != null && !arrayList17.isEmpty()) {
                                s6(this.p0, document.thumbs);
                            }
                        }
                        this.n0 = document;
                    }
                    TLRPC.Photo photo5 = s1(this.k).game.photo;
                    if (photo5 != null) {
                        if (z && (arrayList7 = this.q0) != null) {
                            if (!arrayList7.isEmpty()) {
                                s6(this.q0, photo5.sizes);
                            }
                        } else {
                            this.q0 = new ArrayList(photo5.sizes);
                        }
                        this.o0 = photo5;
                    }
                    if (this.p0 == null && (arrayList6 = this.q0) != null) {
                        this.p0 = arrayList6;
                        this.q0 = null;
                        this.n0 = this.o0;
                        this.o0 = null;
                        return;
                    }
                    return;
                } else if (s1(facVar4) instanceof ogc) {
                    TLRPC.Photo photo6 = s1(this.k).webpage.photo;
                    TLRPC.Document document2 = s1(this.k).webpage.document;
                    if (photo6 != null) {
                        if (z && (arrayList5 = this.p0) != null) {
                            if (!arrayList5.isEmpty()) {
                                s6(this.p0, photo6.sizes);
                            }
                        } else {
                            this.p0 = new ArrayList(photo6.sizes);
                        }
                        this.n0 = photo6;
                        return;
                    } else if (document2 != null && k3(document2)) {
                        if (!z) {
                            ArrayList arrayList18 = new ArrayList();
                            this.p0 = arrayList18;
                            arrayList18.addAll(document2.thumbs);
                        } else {
                            ArrayList arrayList19 = this.p0;
                            if (arrayList19 != null && !arrayList19.isEmpty()) {
                                s6(this.p0, document2.thumbs);
                            }
                        }
                        this.n0 = document2;
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            fac facVar5 = this.k;
            if (facVar5 != null && (trcVar = facVar5.rich_message) != null) {
                TLRPC.Document b0 = b0(trcVar, qbi.b(trcVar.blocks));
                trc trcVar2 = this.k.rich_message;
                if (trcVar2 != null) {
                    photo2 = X(trcVar2, qbi.b(trcVar2.blocks));
                }
                if (b0 != null) {
                    if (k3(b0)) {
                        if (!z) {
                            ArrayList arrayList20 = new ArrayList();
                            this.p0 = arrayList20;
                            arrayList20.addAll(b0.thumbs);
                        } else {
                            ArrayList arrayList21 = this.p0;
                            if (arrayList21 != null && !arrayList21.isEmpty()) {
                                s6(this.p0, b0.thumbs);
                            }
                        }
                        this.n0 = b0;
                        return;
                    }
                    return;
                } else if (photo2 != null) {
                    if (z && (arrayList4 = this.p0) != null) {
                        if (!arrayList4.isEmpty()) {
                            s6(this.p0, photo2.sizes);
                        }
                    } else {
                        this.p0 = new ArrayList(photo2.sizes);
                    }
                    this.n0 = photo2;
                    if (this.I1 == null) {
                        R();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            mfc mfcVar = this.a1;
            if (mfcVar != null) {
                TLRPC.Photo photo7 = mfcVar.photo;
                TLRPC.Document document3 = mfcVar.document;
                if (photo7 != null) {
                    if (z && (arrayList3 = this.p0) != null) {
                        if (!arrayList3.isEmpty()) {
                            s6(this.p0, photo7.sizes);
                        }
                    } else {
                        this.p0 = new ArrayList(photo7.sizes);
                    }
                    this.n0 = photo7;
                } else if (document3 != null && k3(document3)) {
                    if (!z) {
                        ArrayList arrayList22 = new ArrayList();
                        this.p0 = arrayList22;
                        arrayList22.addAll(document3.thumbs);
                    } else {
                        ArrayList arrayList23 = this.p0;
                        if (arrayList23 != null && !arrayList23.isEmpty()) {
                            s6(this.p0, document3.thumbs);
                        }
                    }
                    this.n0 = document3;
                }
            } else if (this.V0 != null) {
                if (z && (arrayList2 = this.p0) != null) {
                    if (!arrayList2.isEmpty()) {
                        s6(this.p0, this.V0.sizes);
                    }
                } else {
                    this.p0 = new ArrayList(this.V0.sizes);
                }
                this.n0 = this.V0;
                if (this.I1 == null) {
                    R();
                }
            }
        } else if (TextUtils.isEmpty(this.u) && k3(this.n)) {
            if (z && (arrayList = this.p0) != null) {
                if (!arrayList.isEmpty()) {
                    s6(this.p0, this.n.thumbs);
                }
            } else {
                ArrayList arrayList24 = new ArrayList();
                this.p0 = arrayList24;
                arrayList24.addAll(this.n.thumbs);
            }
            this.n0 = this.n;
        }
    }

    public final CharSequence s2() {
        String str;
        String str2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fac facVar = this.k;
        if (facVar == null || (str = facVar.voiceTranscription) == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            SpannableString spannableString = new SpannableString(rf6.M0(2131747664, null));
            spannableString.setSpan(new ul2((byte) 3), 0, spannableString.length(), 33);
            return spannableString;
        }
        if (this.M2 && (tL_textWithEntities = this.k.translatedVoiceTranscription) != null) {
            str2 = tL_textWithEntities.text;
        } else {
            str2 = this.k.voiceTranscription;
        }
        if (!TextUtils.isEmpty(str2)) {
            return wx3.m(str2, ave.i2.getFontMetricsInt(), false, null, 0);
        }
        return str2;
    }

    public final boolean s4() {
        fac facVar;
        ihc ihcVar;
        z77 z77Var = this.C;
        if ((z77Var == null || !(z77Var.k instanceof uhc)) && (ihcVar = (facVar = this.k).reply_to) != null && ihcVar.story_id != 0 && (facVar.flags & 8) != 0) {
            return true;
        }
        return false;
    }

    public final boolean s5() {
        if ((s1(this.k) instanceof ogc) && s1(this.k).webpage != null && !TextUtils.isEmpty(s1(this.k).webpage.embed_url) && "YouTube".equals(s1(this.k).webpage.site_name)) {
            return true;
        }
        return false;
    }

    public final boolean t() {
        if (!y4() && !s3(this.k)) {
            if (s1(this.k) instanceof fgc) {
                return true;
            }
            if (s1(this.k) instanceof rfc) {
                if (f5(this.k) || G4() || V2() || u4()) {
                    return false;
                }
                return true;
            } else if (T3()) {
                return true;
            }
        }
        return false;
    }

    public final android.text.SpannableStringBuilder t0(java.lang.String r18, java.lang.String r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.t0(java.lang.String, java.lang.String):android.text.SpannableStringBuilder");
    }

    public final int t1() {
        boolean z = this.y0;
        if (this.z0) {
            return (z ? 1 : 0) | 2;
        }
        return z ? 1 : 0;
    }

    public final boolean t4() {
        fac facVar;
        mfc mfcVar;
        if (u4() && (facVar = this.k) != null && (mfcVar = facVar.media) != null && mfcVar.ttl_seconds == Integer.MAX_VALUE) {
            return true;
        }
        return false;
    }

    public final boolean u(defpackage.iqb r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.u(iqb):boolean");
    }

    public final boolean u3() {
        int i = this.D;
        if ((i == 23 || i == 24) && (this.k.media.storyItem instanceof g0d)) {
            return true;
        }
        return false;
    }

    public final boolean u4() {
        byte b = this.S;
        if (b == 0) {
            if (this.D != 5 && !w4(this.k)) {
                b = 2;
            } else {
                b = 1;
            }
            this.S = b;
        }
        if (b == 1) {
            return true;
        }
        return false;
    }

    public final void u5() {
        if (this.n == null && this.o != null && !this.t) {
            this.t = true;
            en.g(this.K1).b(this.o.longValue(), new q77(this, (byte) 0));
        }
    }

    public final void u6(boolean z) {
        ArrayList arrayList = this.n3;
        if (arrayList == null) {
            this.r3 = null;
            P2(z);
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((ynf) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                ((aof) obj2).e(z);
            }
        }
        this.p3 = bof.a0(this.n3);
        this.q3 = bof.b0(this.n3);
        this.r3 = bof.O(this.n3);
    }

    public final boolean v(iqb iqbVar) {
        fac facVar = this.k;
        if (!facVar.video_processing_pending) {
            if (iqbVar != null || facVar.peer_id.channel_id == 0 || (iqbVar = gg7.w1(this.K1).O0(Long.valueOf(facVar.peer_id.channel_id))) != null) {
                if (gd2.T(iqbVar) && !iqbVar.megagroup && !iqbVar.creator) {
                    jqb jqbVar = iqbVar.admin_rights;
                    if (jqbVar != null) {
                        if (!jqbVar.edit_messages && !facVar.out) {
                            return false;
                        }
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final String v0(boolean z) {
        return u0(L0(), z);
    }

    public final java.lang.CharSequence v1(defpackage.mfc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.v1(mfc):java.lang.CharSequence");
    }

    public final ArrayList v2() {
        tcd tcdVar;
        vjc vjcVar;
        ArrayList arrayList = new ArrayList();
        if (s1(this.k) != null && s1(this.k).webpage != null && (vjcVar = (tcdVar = s1(this.k).webpage).cached_page) != null) {
            ArrayList<wjc> arrayList2 = vjcVar.blocks;
            for (int i = 0; i < arrayList2.size(); i++) {
                wjc wjcVar = arrayList2.get(i);
                if (wjcVar instanceof olc) {
                    olc olcVar = (olc) wjcVar;
                    for (int i2 = 0; i2 < olcVar.items.size(); i2++) {
                        arrayList.add(w1(tcdVar, olcVar.items.get(i2)));
                    }
                } else if (wjcVar instanceof jkc) {
                    jkc jkcVar = (jkc) wjcVar;
                    for (int i3 = 0; i3 < jkcVar.items.size(); i3++) {
                        arrayList.add(w1(tcdVar, jkcVar.items.get(i3)));
                    }
                }
            }
        }
        return arrayList;
    }

    public final boolean v3() {
        if (j1() >= 0 && !E4()) {
            int i = this.D;
            if (i == 0 || i == 2 || i == 1 || i == 3 || i == 8 || i == 9) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean w() {
        int i;
        if (o4(this.k) || (i = this.D) == 30 || i == 31 || i == 32 || i == 33 || i == 35 || i == 37 || (this.k instanceof TLRPC.TL_message_secret) || C5() || Q3() || this.D == 16 || E4() || this.k.noforwards) {
            return false;
        }
        return true;
    }

    public final z77 w1(tcd tcdVar, wjc wjcVar) {
        fac facVar = null;
        r2 = null;
        TLRPC.Photo photo = null;
        if (wjcVar instanceof jlc) {
            long j = ((jlc) wjcVar).photo_id;
            if (tcdVar.cached_page != null) {
                TLRPC.Photo photo2 = tcdVar.photo;
                if (photo2 != null && photo2.id == j) {
                    photo = photo2;
                } else {
                    int i = 0;
                    while (true) {
                        if (i >= tcdVar.cached_page.photos.size()) {
                            break;
                        }
                        TLRPC.Photo photo3 = tcdVar.cached_page.photos.get(i);
                        if (photo3.id == j) {
                            photo = photo3;
                            break;
                        }
                        i++;
                    }
                }
            }
            if (photo != tcdVar.photo) {
                fac facVar2 = new fac();
                mfc mfcVar = new mfc();
                facVar2.media = mfcVar;
                mfcVar.photo = photo;
                facVar = facVar2;
                facVar.message = "";
                facVar.realId = j1();
                facVar.id = Utilities.b.nextInt();
                fac facVar3 = this.k;
                facVar.date = facVar3.date;
                facVar.peer_id = facVar3.peer_id;
                facVar.out = facVar3.out;
                facVar.from_id = facVar3.from_id;
                return new z77(this.K1, facVar, false, true);
            }
            return this;
        }
        if (wjcVar instanceof wlc) {
            wlc wlcVar = (wlc) wjcVar;
            if (O0(tcdVar, wlcVar.video_id) != tcdVar.document) {
                facVar = new fac();
                mfc mfcVar2 = new mfc();
                facVar.media = mfcVar2;
                mfcVar2.document = O0(tcdVar, wlcVar.video_id);
            }
            return this;
        }
        facVar.message = "";
        facVar.realId = j1();
        facVar.id = Utilities.b.nextInt();
        fac facVar32 = this.k;
        facVar.date = facVar32.date;
        facVar.peer_id = facVar32.peer_id;
        facVar.out = facVar32.out;
        facVar.from_id = facVar32.from_id;
        return new z77(this.K1, facVar, false, true);
    }

    public final boolean w3() {
        if (this.a != 0) {
            return true;
        }
        return false;
    }

    public final boolean w6(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.w6(boolean):boolean");
    }

    public final boolean x() {
        return y(I0());
    }

    public final iqb x0(AbstractMap abstractMap, bm6 bm6Var, long j) {
        iqb iqbVar;
        if (abstractMap != null) {
            iqbVar = (iqb) abstractMap.get(Long.valueOf(j));
        } else if (bm6Var != null) {
            iqbVar = (iqb) bm6Var.f(j);
        } else {
            iqbVar = null;
        }
        if (iqbVar == null) {
            return gg7.w1(this.K1).O0(Long.valueOf(j));
        }
        return iqbVar;
    }

    public final CharSequence x1(u77 u77Var, int[] iArr) {
        String str;
        if (this.M2 || this.G0) {
            return null;
        }
        if (this.N2) {
            return this.v;
        }
        int i = this.D;
        if (i == 19 || i == 15 || i == 13) {
            return null;
        }
        CharSequence g7 = wu1.g7(this, u77Var, iArr);
        if (g7 == null && g4()) {
            try {
                soc socVar = ((hgc) this.k.media).poll;
                StringBuilder sb = new StringBuilder(socVar.question.text);
                sb.append("\n");
                ArrayList<toc> arrayList = socVar.answers;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    toc tocVar = arrayList.get(i2);
                    i2++;
                    sb.append("\n🔘 ");
                    TLRPC.TL_textWithEntities tL_textWithEntities = tocVar.text;
                    if (tL_textWithEntities == null) {
                        str = "";
                    } else {
                        str = tL_textWithEntities.text;
                    }
                    sb.append(str);
                }
                g7 = sb.toString();
            } catch (Exception unused) {
            }
        }
        if (g7 == null && U3(this.k, true)) {
            g7 = wu1.i7(0L, this, false);
        }
        if (g7 != null && wx3.d(g7)) {
            return null;
        }
        return g7;
    }

    public final void x2(ArrayList arrayList, String[] strArr, boolean z, boolean z2) {
        CharSequence charSequence;
        fac facVar;
        ihc ihcVar;
        if (!arrayList.isEmpty()) {
            boolean z4 = false;
            for (int i = 0; i < arrayList.size(); i++) {
                int i2 = 0;
                while (true) {
                    if (i2 >= strArr.length) {
                        break;
                    } else if (((String) arrayList.get(i)).contains(strArr[i2])) {
                        z4 = true;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (z4) {
                    break;
                }
            }
            if (z4) {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < strArr.length) {
                            if (!((String) arrayList.get(i3)).contains(strArr[i4])) {
                                i4++;
                            }
                        } else {
                            arrayList.remove(i3);
                            i3--;
                            break;
                        }
                    }
                    i3++;
                }
                if (arrayList.size() > 0) {
                    Collections.sort(arrayList, new ic6((byte) 17));
                    arrayList.clear();
                    arrayList.add((String) arrayList.get(0));
                }
            }
            this.b2 = arrayList;
            if (this.k.message != null) {
                j();
                if (!TextUtils.isEmpty(this.z)) {
                    charSequence = this.z;
                } else if (K2(this.k)) {
                    charSequence = this.k.message;
                } else {
                    charSequence = this.v;
                }
                CharSequence N2 = pm.N2(charSequence, " ", "\n");
                if (z && (facVar = this.k) != null && (ihcVar = facVar.reply_to) != null && ihcVar.quote_text != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.k.reply_to.quote_text);
                    b(spannableStringBuilder, this.k.reply_to.quote_entities, c4(), false, false, false, 0);
                    SpannableString spannableString = new SpannableString("q ");
                    fn2 fn2Var = new fn2(2131231980, 0);
                    fn2Var.y = ave.v0(null, ave.k6, false);
                    spannableString.setSpan(fn2Var, 0, 1, 33);
                    N2 = new SpannableStringBuilder(spannableString).append((CharSequence) spannableStringBuilder).append('\n').append(N2);
                }
                String charSequence2 = N2.toString();
                int length = charSequence2.length();
                int indexOf = charSequence2.toLowerCase().indexOf((String) arrayList.get(0));
                if (indexOf < 0) {
                    indexOf = 0;
                }
                if (length > 120 && z2) {
                    int max = Math.max(0, indexOf - 12);
                    int min = Math.min(length, (indexOf - max) + indexOf + 108);
                    if (max > 0) {
                        while (max < indexOf && !Character.isWhitespace(charSequence2.charAt(max))) {
                            max++;
                        }
                        while (max < indexOf && Character.isWhitespace(charSequence2.charAt(max))) {
                            max++;
                        }
                    }
                    N2 = N2.subSequence(max, min);
                    if (max > 0) {
                        N2 = new SpannableStringBuilder("…").append(N2);
                    }
                }
                this.d2 = N2;
                this.c2 = z2;
            }
        }
    }

    public final boolean x3() {
        return z3(this.k);
    }

    public final boolean x4() {
        bnc bncVar;
        jfc jfcVar = this.k.fwd_from;
        if (jfcVar != null && (bncVar = jfcVar.saved_from_peer) != null && bncVar.channel_id != 0) {
            return gd2.n0(gg7.w1(this.K1).O0(Long.valueOf(this.k.fwd_from.saved_from_peer.channel_id)));
        }
        return false;
    }

    public final void x5() {
        ygc ygcVar = this.k.reactions;
        if (ygcVar != null && ygcVar.recent_reactions != null) {
            boolean z = false;
            for (int i = 0; i < this.k.reactions.recent_reactions.size(); i++) {
                if (this.k.reactions.recent_reactions.get(i).unread) {
                    this.k.reactions.recent_reactions.get(i).unread = false;
                    z = true;
                }
            }
            if (z) {
                int i2 = this.K1;
                wi7 c0 = wi7.c0(i2);
                fac facVar = this.k;
                c0.L(new mh7(c0, facVar.dialog_id, j2(i2, facVar, false, false), this.k.id, (byte) 7));
            }
        }
    }

    public final long y0() {
        bnc bncVar = this.k.peer_id;
        if (bncVar instanceof unc) {
            return bncVar.chat_id;
        }
        if (bncVar instanceof snc) {
            return bncVar.channel_id;
        }
        return 0L;
    }

    public final String y1() {
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            return L0.mime_type;
        }
        boolean z = s1(this.k) instanceof TLRPC.TL_messageMediaInvoice;
        fac facVar = this.k;
        if (z) {
            ocd ocdVar = ((TLRPC.TL_messageMediaInvoice) s1(facVar)).webPhoto;
            if (ocdVar != null) {
                return ocdVar.mime_type;
            }
            return "";
        } else if (s1(facVar) instanceof fgc) {
            return "image/jpeg";
        } else {
            if ((s1(this.k) instanceof ogc) && s1(this.k).webpage.photo != null) {
                return "image/jpeg";
            }
            return "";
        }
    }

    public final boolean y2() {
        boolean z = s1(this.k) instanceof fgc;
        fac facVar = this.k;
        if (z) {
            if (s1(facVar).photo == null || !s1(this.k).photo.has_stickers) {
                return false;
            }
            return true;
        } else if (!(s1(facVar) instanceof rfc)) {
            return false;
        } else {
            return j3(s1(this.k).document);
        }
    }

    public final boolean y3() {
        jfc jfcVar;
        fac facVar = this.k;
        bnc bncVar = facVar.from_id;
        if ((bncVar instanceof snc) && (jfcVar = facVar.fwd_from) != null && jfcVar.channel_post != 0) {
            bnc bncVar2 = jfcVar.saved_from_peer;
            if ((bncVar2 instanceof snc) && bncVar.channel_id == bncVar2.channel_id) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean y4() {
        int i;
        fac facVar = this.k;
        if (facVar instanceof TLRPC.TL_message_secret) {
            if ((((s1(facVar) instanceof fgc) || H3(this.k)) && (i = this.k.ttl) > 0 && i <= 60) || f5(this.k) || u4() || Z4(this.k)) {
                return true;
            }
            return false;
        } else if ((facVar instanceof thc) && s1(facVar) != null && s1(this.k).ttl_seconds != 0 && ((s1(this.k) instanceof fgc) || (s1(this.k) instanceof rfc))) {
            return true;
        } else {
            return false;
        }
    }

    public final void y5() {
        boolean z;
        int i;
        ygc ygcVar;
        CharSequence m;
        boolean z2;
        boolean z4;
        b1d b1dVar;
        fac facVar;
        if (!this.G0) {
            this.x0 = 0;
            this.r2 = null;
            ArrayList arrayList = new ArrayList();
            boolean i6 = i6();
            this.P2 = i6;
            if (!i6 && (facVar = this.k) != null) {
                TLRPC.ReplyMarkup replyMarkup = facVar.reply_markup;
                if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                    TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = (TLRPC.TL_replyInlineMarkup) replyMarkup;
                    if (tL_replyInlineMarkup.rows != null) {
                        for (int i2 = 0; i2 < tL_replyInlineMarkup.rows.size(); i2++) {
                            ArrayList<TL_keyboard.KeyboardInlineButton> arrayList2 = tL_replyInlineMarkup.rows.get(i2).buttons;
                            vr0[] vr0VarArr = new vr0[arrayList2.size()];
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                vr0VarArr[i3] = new vr0(arrayList2.get(i3));
                            }
                            arrayList.add(vr0VarArr);
                        }
                    }
                }
            }
            fac facVar2 = this.k;
            if (facVar2 != null && (b1dVar = facVar2.suggested_post) != null && !b1dVar.rejected && !b1dVar.accepted && !A4() && !B4()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                long e = zhf.h(this.K1).e();
                long n = nth.n(this.k.saved_peer_id);
                long n2 = nth.n(this.k.from_id);
                if (e == n) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (n == n2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!z2 ? !z4 : z4) {
                    z = false;
                }
            }
            if (z) {
                if (!arrayList.isEmpty()) {
                    i = 1 << (arrayList.size() - 1);
                } else {
                    i = 0;
                }
                arrayList.add(new ur0[]{new wr0(1, 2131746619, 2131231091), new wr0(2, 2131746620, 2131231090)});
                arrayList.add(new ur0[]{new wr0(3, 2131746618, 2131231092)});
            } else {
                i = 0;
            }
            if (!arrayList.isEmpty()) {
                this.r2 = new pe((ur0[][]) arrayList.toArray(new ur0[arrayList.size()]), i, (byte) 2);
            }
            pe peVar = this.r2;
            if ((peVar != null && !A2()) || ((ygcVar = this.k.reactions) != null && !ygcVar.results.isEmpty())) {
                ave.N();
                StringBuilder sb = this.F0;
                if (sb == null) {
                    this.F0 = new StringBuilder();
                } else {
                    sb.setLength(0);
                }
            }
            if (peVar != null) {
                ur0[][] ur0VarArr = (ur0[][]) peVar.c;
                if (!A2()) {
                    for (int i4 = 0; i4 < ur0VarArr.length; i4++) {
                        int length = ur0VarArr[i4].length;
                        int i5 = 0;
                        for (int i7 = 0; i7 < length; i7++) {
                            ur0 ur0Var = ur0VarArr[i4][i7];
                            StringBuilder sb2 = this.F0;
                            sb2.append(i4);
                            sb2.append(i7);
                            if ((ur0Var instanceof vr0) && jvd.c(((vr0) ur0Var).a, TL_keyboard.TL_inlineButtonTypeBuy.class) && (s1(this.k).flags & 4) != 0) {
                                m = rf6.M0(2131746914, null);
                            } else {
                                String d = ur0Var.d();
                                if (d == null) {
                                    d = "";
                                }
                                m = wx3.m(d, ave.q2.getFontMetricsInt(), false, null, 0);
                            }
                            StaticLayout staticLayout = new StaticLayout(m, ave.q2, pm.M(2000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            if (staticLayout.getLineCount() > 0) {
                                float lineWidth = staticLayout.getLineWidth(0);
                                float lineLeft = staticLayout.getLineLeft(0);
                                if (lineLeft < lineWidth) {
                                    lineWidth -= lineLeft;
                                }
                                if (ur0Var.c() != 0) {
                                    lineWidth += pm.M(36.0f);
                                }
                                if (ur0Var.b() != 0) {
                                    lineWidth += pm.M(36.0f);
                                }
                                i5 = zo6.f(4.0f, (int) Math.ceil(lineWidth), i5);
                            }
                        }
                        this.x0 = Math.max(this.x0, ((length - 1) * pm.M(5.0f)) + ((pm.M(12.0f) + i5) * length));
                    }
                }
            }
        }
    }

    public final boolean z() {
        if (q3(this.k)) {
            return false;
        }
        fac facVar = this.k;
        if (facVar instanceof whc) {
            return facVar.reactions_are_possible;
        }
        return true;
    }

    public final ArrayList z0() {
        ArrayList arrayList = new ArrayList();
        if (this.k.reactions != null) {
            for (int i = 0; i < this.k.reactions.results.size(); i++) {
                if (this.k.reactions.results.get(i).chosen) {
                    arrayList.add(p99.e(this.k.reactions.results.get(i).reaction));
                }
            }
        }
        return arrayList;
    }

    public final boolean z2() {
        fac facVar;
        if (oia.B0 && !c4() && !this.Y2 && this.D != 27 && !E4() && (facVar = this.k) != null && !facVar.isThreadMessage) {
            byte b = this.b3;
            if (b == 0) {
                if (B5()) {
                    b = 2;
                } else {
                    b = 1;
                }
                this.b3 = b;
            }
            if ((b == 2 || E0(this.k) > 0) && !d3()) {
                if (this.G != null || d1() != 0 || this.k.post) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean z5() {
        aof aofVar;
        if (P2(true) && (aofVar = this.p3) != null) {
            return aofVar.b();
        }
        return this.z0;
    }

    public z77(int i, fac facVar, String str, String str2, String str3, boolean z, boolean z2, boolean z4, boolean z5) {
        this.D = 1000;
        this.U = na2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        this.a = z ? (byte) 2 : (byte) 1;
        this.K1 = i;
        this.b = str2;
        this.c = str3;
        this.v = str;
        this.k = facVar;
        this.f = z2;
        this.g = z4;
        this.i = z5;
    }

    public z77(int i, fac facVar, boolean z, boolean z2) {
        this(i, facVar, null, null, null, null, null, z, z2, 0L);
    }

    public z77(int i, fac facVar, z77 z77Var, boolean z, boolean z2) {
        this(i, facVar, z77Var, null, null, null, null, z, z2, 0L);
    }

    public z77(int i, fac facVar, AbstractMap abstractMap, AbstractMap abstractMap2, boolean z, boolean z2) {
        this(i, facVar, abstractMap, abstractMap2, z, z2, 0L);
    }

    public z77(int i, fac facVar, AbstractMap abstractMap, AbstractMap abstractMap2, boolean z, boolean z2, long j) {
        this(i, facVar, null, abstractMap, abstractMap2, null, null, z, z2, j);
    }

    public z77(int i, fac facVar, bm6 bm6Var, bm6 bm6Var2, boolean z, boolean z2) {
        this(i, facVar, null, null, null, bm6Var, bm6Var2, z, z2, 0L, false, false, false, 0);
    }

    public z77(int i, fac facVar, z77 z77Var, AbstractMap abstractMap, AbstractMap abstractMap2, bm6 bm6Var, bm6 bm6Var2, boolean z, boolean z2, long j) {
        this(i, facVar, z77Var, abstractMap, abstractMap2, bm6Var, bm6Var2, z, z2, j, false, false, false, 0);
    }

    public z77(int i, fac facVar, z77 z77Var, AbstractMap abstractMap, AbstractMap abstractMap2, bm6 bm6Var, bm6 bm6Var2, boolean z, boolean z2, long j, boolean z4, boolean z5, boolean z6, int i2) {
        AbstractMap abstractMap3;
        bm6 bm6Var3;
        ?? r15;
        TextPaint textPaint;
        this.D = 1000;
        this.U = na2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        ave.N();
        this.k2 = z4;
        this.l2 = z5;
        this.o2 = z6 || E0(facVar) == zhf.h(i).e();
        this.q2 = i2;
        this.K1 = i;
        this.k = facVar;
        this.C = z77Var;
        this.T = j;
        this.n1 = !facVar.out && facVar.unread;
        fac facVar2 = facVar.replyMessage;
        if (facVar2 != null) {
            bm6Var3 = bm6Var;
            r15 = 0;
            abstractMap3 = abstractMap;
            this.C = new z77(i, facVar2, null, abstractMap3, abstractMap2, bm6Var3, bm6Var2, false, z2, j);
        } else {
            abstractMap3 = abstractMap;
            bm6Var3 = bm6Var;
            r15 = 0;
        }
        bnc bncVar = facVar.from_id;
        if (bncVar instanceof wnc) {
            m2(abstractMap3, bm6Var3, bncVar.user_id);
        }
        if (!K2(facVar)) {
            if (facVar.voiceTranscription != null && !facVar.voiceTranscriptionLocal && facVar.voiceTranscriptionId == 0 && facVar.voiceTranscriptionFinal && facVar.voiceTranscriptionRated) {
                facVar.voiceTranscription = null;
                facVar.voiceTranscriptionWords = null;
                facVar.voiceTranscriptionOpen = r15;
                facVar.voiceTranscriptionFinal = r15;
                facVar.voiceTranscriptionRated = r15;
                facVar.voiceTranscriptionExpanded = r15;
            }
        } else if (!facVar.voiceTranscriptionLocal || facVar.voiceTranscription == null) {
            if (facVar.message.equals(facVar.voiceTranscription) && facVar.voiceTranscriptionFinal) {
                facVar.voiceTranscriptionWords = W5(facVar);
            } else {
                boolean z7 = facVar.voiceTranscription == null ? true : r15;
                facVar.voiceTranscription = facVar.message;
                facVar.voiceTranscriptionFinal = true;
                facVar.voiceTranscriptionRated = true;
                facVar.voiceTranscriptionId = 0L;
                facVar.voiceTranscriptionWords = W5(facVar);
                if (z7 && !facVar.voiceTranscriptionExpanded) {
                    facVar.voiceTranscriptionOpen = true;
                }
            }
        }
        r6(abstractMap3, abstractMap2, bm6Var3, bm6Var2);
        b6();
        if (z) {
            gg7.w1(i).o4.b(this.k);
            w6(r15);
        }
        y5();
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(this.k.date * 1000);
        int i3 = gregorianCalendar.get(6);
        int i4 = gregorianCalendar.get(1);
        int i5 = gregorianCalendar.get(2);
        Integer valueOf = Integer.valueOf(i4);
        Integer valueOf2 = Integer.valueOf(i5);
        Integer valueOf3 = Integer.valueOf(i3);
        Object[] objArr = new Object[3];
        objArr[r15] = valueOf;
        objArr[1] = valueOf2;
        objArr[2] = valueOf3;
        this.W = String.format("%d_%02d_%02d", objArr);
        this.X = (i3 * 1000000) + (i5 * 10000) + i4;
        Integer valueOf4 = Integer.valueOf(i4);
        Integer valueOf5 = Integer.valueOf(i5);
        Object[] objArr2 = new Object[2];
        objArr2[r15] = valueOf4;
        objArr2[1] = valueOf5;
        this.Y = String.format("%d_%02d", objArr2);
        Q(r15);
        l0();
        if (z) {
            if (s1(this.k) instanceof wfc) {
                textPaint = ave.r2;
            } else {
                textPaint = ave.i2;
            }
            int[] iArr = i() ? new int[1] : null;
            CharSequence m = wx3.m(this.v, textPaint.getFontMetricsInt(), r15, iArr, r15);
            this.v = m;
            Spannable P5 = P5(m, textPaint.getFontMetricsInt());
            this.v = P5;
            if (iArr != null && iArr[r15] > 1) {
                S5(P5, iArr);
            }
            I(iArr);
            H();
            b6();
            TLRPC.Document L0 = L0();
            if (L0 != null) {
                this.H1 = lr3.f(L0, ave.Wc, 1.0f, null);
            }
        }
        this.S1 = z;
        s0(r15);
        if (z2) {
            L(true);
        }
    }

    public z77(int i, e0d e0dVar) {
        this.D = 1000;
        this.U = na2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        this.K1 = i;
        this.l = e0dVar;
        if (e0dVar != null) {
            fac facVar = new fac();
            this.k = facVar;
            facVar.id = e0dVar.messageId;
            facVar.realId = e0dVar.id;
            facVar.date = e0dVar.date;
            facVar.dialog_id = e0dVar.dialogId;
            facVar.message = e0dVar.caption;
            facVar.entities = e0dVar.entities;
            facVar.media = e0dVar.media;
            facVar.attachPath = e0dVar.attachPath;
        }
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
    }
}
