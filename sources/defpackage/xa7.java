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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.LaunchActivity;
public class xa7 {
    public static SpannableStringBuilder A3;
    public static SpannableStringBuilder B3;
    public static Pattern u3;
    public static Pattern v3;
    public static Pattern w3;
    public static final String[] x3 = {" vs. ", " vs ", " versus ", " ft. ", " ft ", " featuring ", " feat. ", " feat ", " presents ", " pres. ", " pres ", " and ", " & ", " . "};
    public static Pattern y3;
    public static CharSequence[] z3;
    public CharSequence A;
    public uu6 A0;
    public boolean A1;
    public ylc A2;
    public SpannableString B;
    public boolean B0;
    public ArrayList B1;
    public boolean B2;
    public xa7 C;
    public boolean C0;
    public String C1;
    public ArrayList C2;
    public int D;
    public String D0;
    public TLRPC.MessageMedia D1;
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
    public final lob H1;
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
    public final dsb L1;
    public boolean L2;
    public boolean M;
    public boolean M0;
    public boolean M1;
    public boolean M2;
    public boolean N;
    public boolean N0;
    public sa7 N1;
    public boolean N2;
    public boolean O;
    public boolean O0;
    public boolean O1;
    public boolean O2;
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
    public ub2 U;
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
    public Boolean W2;
    public final int X;
    public String X0;
    public float X1;
    public boolean X2;
    public final String Y;
    public String Y0;
    public boolean Y1;
    public byte Y2;
    public boolean Z;
    public TLRPC.PeerColor Z0;
    public boolean Z1;
    public byte Z2;
    public byte a;
    public boolean a0;
    public TLRPC.MessageMedia a1;
    public StringBuilder a2;
    public byte a3;
    public final String b;
    public float b0;
    public boolean b1;
    public ArrayList b2;
    public Integer b3;
    public String c;
    public float c0;
    public boolean c1;
    public boolean c2;
    public Boolean c3;
    public long d;
    public int d0;
    public boolean d1;
    public CharSequence d2;
    public SpannableString d3;
    public long e;
    public long e0;
    public int e1;
    public int e2;
    public SpannableString e3;
    public final boolean f;
    public long f0;
    public long f1;
    public yt5 f2;
    public Integer f3;
    public final boolean g;
    public float g0;
    public TLRPC.TL_peerColorCollectible g1;
    public yt5 g2;
    public xx9 g3;
    public Boolean h;
    public float h0;
    public boolean h1;
    public boolean h2;
    public h1d h3;
    public final boolean i;
    public int i0;
    public boolean i1;
    public cic i2;
    public int i3;
    public qdb j;
    public int j0;
    public TLRPC.TL_forumTopic j1;
    public final Drawable[] j2;
    public k2d j3;
    public TLRPC.Message k;
    public double k0;
    public boolean k1;
    public final boolean k2;
    public boolean k3;
    public final TL_stories.StoryItem l;
    public boolean l0;
    public boolean l1;
    public final boolean l2;
    public Boolean l3;
    public ceb m;
    public boolean m0;
    public int m1;
    public boolean m2;
    public ArrayList m3;
    public TLRPC.Document n;
    public TLObject n0;
    public boolean n1;
    public Drawable n2;
    public TLRPC.Document n3;
    public Long o;
    public TLRPC.Photo o0;
    public boolean o1;
    public boolean o2;
    public bcf o3;
    public boolean p;
    public ArrayList p0;
    public boolean p1;
    public boolean p2;
    public bcf p3;
    public boolean q;
    public ArrayList q0;
    public boolean q1;
    public final int q2;
    public bcf q3;
    public boolean r;
    public daf r0;
    public boolean r1;
    public ne r2;
    public boolean r3;
    public TLRPC.VideoSize s;
    public ArrayList s0;
    public boolean s1;
    public byte[] s2;
    public Integer s3;
    public boolean t;
    public boolean t0;
    public boolean t1;
    public boolean t2;
    public Float t3;
    public String u;
    public boolean u0;
    public boolean u1;
    public Boolean u2;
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
    public ft9 z2;

    public xa7(int r38, defpackage.dsb r39, java.util.ArrayList r40, java.util.HashMap r41, defpackage.tub r42, int[] r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.<init>(int, dsb, java.util.ArrayList, java.util.HashMap, tub, int[], boolean):void");
    }

    public static boolean A(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        rjc rjcVar = tL_messageMediaPoll.results;
        if (rjcVar != null && !rjcVar.results.isEmpty()) {
            ojc ojcVar = tL_messageMediaPoll.poll;
            if (ojcVar.public_voters) {
                if (!ojcVar.closed && !ojcVar.creator) {
                    if (j5(tL_messageMediaPoll) && !tL_messageMediaPoll.poll.hide_results_until_close) {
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
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && !documentAttribute.voice) {
                    String str = documentAttribute.performer;
                    if (TextUtils.isEmpty(str)) {
                        return ki6.M0(2131753854, null);
                    }
                    return str;
                }
            }
        }
        return ki6.M0(2131753854, null);
    }

    public static int C0(TLRPC.TL_messageMediaToDo tL_messageMediaToDo) {
        osc oscVar = tL_messageMediaToDo.todo;
        if (oscVar == null || oscVar.list == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < tL_messageMediaToDo.completions.size(); i2++) {
            lsc lscVar = tL_messageMediaToDo.completions.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 >= tL_messageMediaToDo.todo.list.size()) {
                    break;
                } else if (tL_messageMediaToDo.todo.list.get(i3).id == lscVar.id) {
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
            return ki6.M0(2131753853, null);
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                String str = documentAttribute.title;
                if (str != null && !str.isEmpty()) {
                    return str;
                }
                String D = og4.D(document);
                if (TextUtils.isEmpty(D)) {
                    return ki6.M0(2131753853, null);
                }
                return D;
            }
        }
        String D2 = og4.D(document);
        if (!TextUtils.isEmpty(D2)) {
            return D2;
        }
        return ki6.M0(2131753853, null);
    }

    public static boolean E(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        rjc rjcVar = tL_messageMediaPoll.results;
        if (rjcVar != null && !rjcVar.results.isEmpty() && !tL_messageMediaPoll.poll.revoting_disabled) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                if (tL_messageMediaPoll.results.results.get(i).chosen) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long E0(TLRPC.Message message) {
        cic cicVar;
        long j = message.dialog_id;
        if (j == 0 && (cicVar = message.peer_id) != null) {
            long j2 = cicVar.chat_id;
            if (j2 != 0) {
                long j3 = -j2;
                message.dialog_id = j3;
                return j3;
            }
            long j4 = cicVar.channel_id;
            if (j4 != 0) {
                long j5 = -j4;
                message.dialog_id = j5;
                return j5;
            }
            cic cicVar2 = message.from_id;
            if (cicVar2 != null && !message.out && message.guestchat_via_from == null) {
                long j6 = cicVar2.user_id;
                message.dialog_id = j6;
                return j6;
            }
            long j7 = cicVar.user_id;
            message.dialog_id = j7;
            return j7;
        }
        return j;
    }

    public static boolean E3(zuf zufVar) {
        if (zufVar != null) {
            if (!zufVar.e.equals("image/gif")) {
                if ("video/mp4".equals(zufVar.e)) {
                    int i = 0;
                    int i2 = 0;
                    for (int i3 = 0; i3 < zufVar.c.size(); i3++) {
                        TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) zufVar.c.get(i3);
                        if (!(documentAttribute instanceof TLRPC.TL_documentAttributeAnimated) && (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                            i = documentAttribute.w;
                            i2 = documentAttribute.h;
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

    public static boolean F3(TLRPC.Document document, boolean z) {
        String str;
        if (document != null && (str = document.mime_type) != null) {
            if ((str.equals("image/gif") && !z) || Z3(document)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void F5(TLRPC.Message message) {
        cic cicVar = message.from_id;
        if (cicVar == null) {
            message.flags &= -257;
        }
        if (cicVar == null) {
            message.flags &= -5;
        }
        if (message.reply_to == null) {
            message.flags &= -9;
        }
        if (message.media == null) {
            message.flags &= -513;
        }
        if (message.reply_markup == null) {
            message.flags &= -65;
        }
        if (message.replies == null) {
            message.flags &= -8388609;
        }
        if (message.reactions == null) {
            message.flags &= -1048577;
        }
    }

    public static CharSequence G() {
        if (B3 == null) {
            B3 = new SpannableStringBuilder("c");
            so2 so2Var = new so2(2131232174, 0);
            so2Var.L = 0.7f;
            so2Var.M = 0.7f;
            B3.setSpan(so2Var, 0, 1, 33);
        }
        return B3;
    }

    public static long G1(cic cicVar) {
        long j;
        if (cicVar == null) {
            return 0L;
        }
        if (cicVar instanceof ric) {
            j = cicVar.chat_id;
        } else if (cicVar instanceof pic) {
            j = cicVar.channel_id;
        } else {
            return cicVar.user_id;
        }
        return -j;
    }

    public static boolean G3(TLRPC.Message message) {
        boolean z;
        if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return F3(s1(message).webpage.document, false);
        }
        if (s1(message) != null) {
            TLRPC.Document document = s1(message).document;
            if (message.grouped_id != 0) {
                z = true;
            } else {
                z = false;
            }
            if (F3(document, z)) {
                return true;
            }
        }
        return false;
    }

    public static boolean G4(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker) {
                    if (!"image/webp".equals(document.mime_type) && !"video/webm".equals(document.mime_type)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static TLRPC.Photo H1(TLRPC.Message message) {
        ylc ylcVar;
        if (message != null && (ylcVar = message.rich_message) != null) {
            return X(ylcVar, TL_iv.pageBlockGroup.unwrap(ylcVar.blocks));
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return s1(message).webpage.photo;
        }
        if (s1(message) != null) {
            return s1(message).photo;
        }
        return null;
    }

    public static boolean H4(TLRPC.Document document) {
        x7c x7cVar;
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) && (x7cVar = documentAttribute.stickerset) != null && !(x7cVar instanceof e8c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence H5(int i, long j) {
        CharSequence v2;
        if (j >= 0) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
            if (b2 != null) {
                return nm.E2(n6f.r(b2));
            }
            return "";
        }
        tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            if (pe2.V(O0)) {
                v2 = G();
            } else {
                v2 = v2();
            }
            return new SpannableStringBuilder(v2).append((CharSequence) " ").append((CharSequence) nm.E2(O0.title));
        }
        return "";
    }

    public static boolean I4(TLRPC.Message message) {
        if (s1(message) != null && G4(s1(message).document)) {
            return true;
        }
        return false;
    }

    public static CharSequence I5(int i, cic cicVar, boolean z) {
        tub O0;
        CharSequence v2;
        CharSequence v22;
        if (cicVar instanceof tic) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(cicVar.user_id));
            if (b2 != null) {
                if (z) {
                    return new SpannableStringBuilder(w6()).append((CharSequence) " ").append((CharSequence) n6f.r(b2));
                }
                return n6f.r(b2);
            }
            return "";
        } else if (cicVar instanceof ric) {
            tub O02 = gj7.w1(i).O0(Long.valueOf(cicVar.chat_id));
            if (O02 != null) {
                if (z) {
                    if (pe2.V(O02)) {
                        v22 = G();
                    } else {
                        v22 = v2();
                    }
                    return new SpannableStringBuilder(v22).append((CharSequence) " ").append((CharSequence) O02.title);
                }
                return O02.title;
            }
            return "";
        } else if ((cicVar instanceof pic) && (O0 = gj7.w1(i).O0(Long.valueOf(cicVar.channel_id))) != null) {
            if (z) {
                if (pe2.V(O0)) {
                    v2 = G();
                } else {
                    v2 = v2();
                }
                return new SpannableStringBuilder(v2).append((CharSequence) " ").append((CharSequence) O0.title);
            }
            return O0.title;
        } else {
            return "";
        }
    }

    public static TLRPC.Document J0(TLRPC.Message message) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        ylc ylcVar;
        if (message != null && (ylcVar = message.rich_message) != null) {
            return b0(ylcVar, TL_iv.pageBlockGroup.unwrap(ylcVar.blocks));
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return s1(message).webpage.document;
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaGame) {
            return s1(message).game.document;
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaStory) {
            TL_stories.StoryItem storyItem = ((TLRPC.TL_messageMediaStory) s1(message)).storyItem;
            if (storyItem != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                return document;
            }
        } else if (s1(message) instanceof TLRPC.TL_messageMediaPaidMedia) {
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) s1(message);
            if (tL_messageMediaPaidMedia.extended_media.size() == 1 && (tL_messageMediaPaidMedia.extended_media.get(0) instanceof ffc)) {
                return ((ffc) tL_messageMediaPaidMedia.extended_media.get(0)).media.document;
            }
        }
        if (s1(message) != null) {
            return s1(message).document;
        }
        return null;
    }

    public static pjc J1(TLRPC.TL_messageMediaPoll tL_messageMediaPoll, byte[] bArr) {
        rjc rjcVar = tL_messageMediaPoll.results;
        if (rjcVar != null && !rjcVar.results.isEmpty()) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                pjc pjcVar = tL_messageMediaPoll.results.results.get(i);
                if (Arrays.equals(pjcVar.option, bArr)) {
                    return pjcVar;
                }
            }
            return null;
        }
        return null;
    }

    public static boolean J2(TLRPC.Message message) {
        if (message != null && message.transcribed && !TextUtils.isEmpty(message.message)) {
            if (e5(message) || v4(message)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean J5(p5c p5cVar, p5c p5cVar2) {
        if (p5cVar == null) {
            if (p5cVar2 == null) {
                return true;
            }
        } else if (p5cVar2 != null) {
            if ((p5cVar instanceof v5c) && (p5cVar2 instanceof v5c)) {
                if (p5cVar.chat_id != p5cVar2.chat_id) {
                    return false;
                }
                return true;
            } else if ((p5cVar instanceof r5c) && (p5cVar2 instanceof r5c)) {
                if (p5cVar.channel_id != p5cVar2.channel_id) {
                    return false;
                }
                return true;
            } else if ((p5cVar instanceof z5c) && (p5cVar2 instanceof z5c)) {
                if (p5cVar.user_id != p5cVar2.user_id) {
                    return false;
                }
                return true;
            } else if (!(p5cVar instanceof y5c) || !(p5cVar2 instanceof y5c)) {
                return false;
            } else {
                return true;
            }
        }
        return false;
    }

    public static double K0(TLRPC.Document document) {
        if (document == null) {
            return 0.0d;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                return documentAttribute.duration;
            }
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                return documentAttribute.duration;
            }
        }
        return 0.0d;
    }

    public static TLRPC.VideoSize K1(TLRPC.Document document) {
        if (document != null && document.thumbs != null) {
            for (int i = 0; i < document.video_thumbs.size(); i++) {
                if ("f".equals(document.video_thumbs.get(i).type)) {
                    return document.video_thumbs.get(i);
                }
            }
        }
        return null;
    }

    public static boolean K5(cic cicVar, cic cicVar2) {
        if (cicVar == null) {
            if (cicVar2 == null) {
                return true;
            }
        } else if (cicVar2 != null) {
            if ((cicVar instanceof ric) && (cicVar2 instanceof ric)) {
                if (cicVar.chat_id == cicVar2.chat_id) {
                    return true;
                }
                return false;
            } else if ((cicVar instanceof pic) && (cicVar2 instanceof pic)) {
                if (cicVar.channel_id == cicVar2.channel_id) {
                    return true;
                }
                return false;
            } else if ((cicVar instanceof tic) && (cicVar2 instanceof tic) && cicVar.user_id == cicVar2.user_id) {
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
        return i6(i, str);
    }

    public static int M1(int i, TLRPC.Message message) {
        p99 d;
        if (message == null) {
            return 0;
        }
        if ((message.flags & 1073741824) != 0) {
            return message.quick_reply_shortcut_id;
        }
        q6c q6cVar = message.quick_reply_shortcut;
        if (q6cVar instanceof s6c) {
            return ((s6c) q6cVar).shortcut_id;
        }
        String O1 = O1(message);
        if (O1 == null || (d = q99.f(i).d(O1)) == null) {
            return 0;
        }
        return d.a;
    }

    public static TLRPC.TL_textWithEntities M5(TLRPC.TL_textWithEntities tL_textWithEntities) {
        if (tL_textWithEntities == null) {
            return null;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
        tL_textWithEntities2.text = tL_textWithEntities.text;
        for (int i = 0; i < tL_textWithEntities.entities.size(); i++) {
            TLRPC.MessageEntity messageEntity = tL_textWithEntities.entities.get(i);
            if (!(messageEntity instanceof TLRPC.TL_messageEntityUrl) && !(messageEntity instanceof TLRPC.TL_messageEntityTextUrl)) {
                tL_textWithEntities2.entities.add(messageEntity);
            }
        }
        return tL_textWithEntities2;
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

    public static TLRPC.VideoSize N0(TLRPC.Document document) {
        if (document != null && !document.video_thumbs.isEmpty()) {
            return document.video_thumbs.get(0);
        }
        return null;
    }

    public static int N1(TLRPC.Message message) {
        if (message == null) {
            return 0;
        }
        if ((message.flags & 1073741824) != 0) {
            return message.quick_reply_shortcut_id;
        }
        q6c q6cVar = message.quick_reply_shortcut;
        if (!(q6cVar instanceof s6c)) {
            return 0;
        }
        return ((s6c) q6cVar).shortcut_id;
    }

    public static boolean N4(xa7 xa7Var) {
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            if ((message instanceof TLRPC.TL_messageService) && (((TLRPC.TL_messageService) message).action instanceof hcc)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void N5(CharSequence charSequence) {
        URLSpan[] uRLSpanArr;
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (URLSpan uRLSpan : (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class)) {
                if (!(uRLSpan instanceof gt4)) {
                    spannable.removeSpan(uRLSpan);
                }
            }
        }
    }

    public static TLRPC.Document O0(j2d j2dVar, long j) {
        if (j2dVar.cached_page != null) {
            TLRPC.Document document = j2dVar.document;
            if (document != null && document.id == j) {
                return document;
            }
            for (int i = 0; i < j2dVar.cached_page.documents.size(); i++) {
                TLRPC.Document document2 = j2dVar.cached_page.documents.get(i);
                if (document2.id == j) {
                    return document2;
                }
            }
            return null;
        }
        return null;
    }

    public static String O1(TLRPC.Message message) {
        if (message == null) {
            return null;
        }
        q6c q6cVar = message.quick_reply_shortcut;
        if (!(q6cVar instanceof r6c)) {
            return null;
        }
        return ((r6c) q6cVar).shortcut;
    }

    public static boolean O4(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        n1(document);
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                x7c x7cVar = documentAttribute.stickerset;
                if ((x7cVar instanceof f8c) && x7cVar.id == 1269403972611866647L) {
                    return true;
                }
                return ((TLRPC.TL_documentAttributeCustomEmoji) documentAttribute).text_color;
            }
        }
        return false;
    }

    public static Spannable P5(CharSequence charSequence, ArrayList arrayList, Paint.FontMetricsInt fontMetricsInt, boolean z) {
        return Q5(charSequence, arrayList, fontMetricsInt, z, 1.2f, 0);
    }

    public static boolean Q4(xa7 xa7Var) {
        TLRPC.Message message;
        if (xa7Var == null || (message = xa7Var.k) == null) {
            return false;
        }
        ibc ibcVar = message.action;
        if (!(ibcVar instanceof yec) && !(ibcVar instanceof zec)) {
            return false;
        }
        return true;
    }

    public static Spannable Q5(CharSequence charSequence, ArrayList arrayList, Paint.FontMetricsInt fontMetricsInt, boolean z, float f, int i) {
        Spannable spannableString;
        int i2;
        kz3 kz3Var;
        nn nnVar;
        kz3 kz3Var2;
        kz3 kz3Var3 = null;
        if (charSequence == null) {
            return null;
        }
        if (charSequence instanceof Spannable) {
            spannableString = (Spannable) charSequence;
        } else {
            spannableString = new SpannableString(charSequence);
        }
        if (arrayList != null) {
            if (fna.o() >= 2) {
                i2 = 100;
            } else {
                i2 = 50;
            }
            int i3 = i2 - i;
            kz3[] kz3VarArr = (kz3[]) spannableString.getSpans(0, spannableString.length(), kz3.class);
            int i4 = 0;
            while (i4 < arrayList.size() && i3 > 0) {
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i4);
                if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                    int i5 = 0;
                    while (i5 < kz3VarArr.length) {
                        kz3 kz3Var4 = kz3VarArr[i5];
                        if (kz3Var4 != null) {
                            int spanStart = spannableString.getSpanStart(kz3Var4);
                            int spanEnd = spannableString.getSpanEnd(kz3Var4);
                            int i6 = tL_messageEntityCustomEmoji.offset;
                            kz3Var2 = kz3Var3;
                            if (nm.D1(i6, tL_messageEntityCustomEmoji.length + i6, spanStart, spanEnd)) {
                                spannableString.removeSpan(kz3Var4);
                                kz3VarArr[i5] = kz3Var2;
                            }
                        } else {
                            kz3Var2 = kz3Var3;
                        }
                        i5++;
                        kz3Var3 = kz3Var2;
                    }
                    kz3Var = kz3Var3;
                    if (messageEntity.offset + messageEntity.length <= spannableString.length()) {
                        int i7 = messageEntity.offset;
                        nn[] nnVarArr = (nn[]) spannableString.getSpans(i7, messageEntity.length + i7, nn.class);
                        if (nnVarArr != null && nnVarArr.length > 0) {
                            for (nn nnVar2 : nnVarArr) {
                                spannableString.removeSpan(nnVar2);
                            }
                        }
                        if (tL_messageEntityCustomEmoji.document != null) {
                            nnVar = new nn(tL_messageEntityCustomEmoji.document, f, fontMetricsInt);
                        } else {
                            nnVar = new nn(tL_messageEntityCustomEmoji.document_id, f, fontMetricsInt);
                        }
                        nnVar.top = z;
                        int i8 = messageEntity.offset;
                        spannableString.setSpan(nnVar, i8, messageEntity.length + i8, 33);
                        i3--;
                    }
                } else {
                    kz3Var = kz3Var3;
                }
                i4++;
                kz3Var3 = kz3Var;
            }
        }
        return spannableString;
    }

    public static boolean R3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) && documentAttribute.mask) {
                    return true;
                }
            }
        }
        return false;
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
        Object[] objArr = (ea9[]) spanned.getSpans(0, spanned.length(), ea9.class);
        int i6 = 0;
        while (true) {
            int i7 = 1;
            if (i6 >= objArr.length) {
                break;
            }
            ea9 ea9Var = objArr[i6];
            ea9Var.a.b = false;
            int spanStart = spanned.getSpanStart(ea9Var);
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
        Object[] objArr2 = (cm2[]) spanned.getSpans(0, spanned.length(), cm2.class);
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
                arrayList.add(new va7(i11, i14, z4, z5, z6, str2));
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
            arrayList.add(new va7(i11, length, z, z2, z6, null));
        }
    }

    public static boolean S2(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                return true;
            }
        }
        return false;
    }

    public static CharSequence S5(CharSequence charSequence, String str, TLObject tLObject) {
        CharSequence charSequence2;
        String str2;
        String str3;
        xzb xzbVar;
        int indexOf = TextUtils.indexOf(charSequence, str);
        if (indexOf >= 0) {
            TLObject tLObject2 = null;
            if (tLObject instanceof qzc) {
                qzc qzcVar = (qzc) tLObject;
                charSequence2 = n6f.r(qzcVar).replace('\n', ' ');
                str2 = String.valueOf(qzcVar.id);
            } else if (tLObject instanceof tub) {
                tub tubVar = (tub) tLObject;
                charSequence2 = tubVar.title.replace('\n', ' ');
                str2 = String.valueOf(-tubVar.id);
            } else if (tLObject instanceof s0c) {
                charSequence2 = ((s0c) tLObject).title.replace('\n', ' ');
                str2 = "game";
            } else {
                if (tLObject instanceof xzb) {
                    xzb xzbVar2 = (xzb) tLObject;
                    charSequence2 = xzbVar2.link.replace('\n', ' ');
                    str3 = "invite";
                    xzbVar = xzbVar2;
                } else if (tLObject instanceof TLRPC.ForumTopic) {
                    charSequence2 = kt4.j((TLRPC.ForumTopic) tLObject, null, null);
                    str3 = "topic";
                    xzbVar = tLObject;
                } else {
                    charSequence2 = "";
                    str2 = "0";
                }
                String str4 = str3;
                tLObject2 = xzbVar;
                str2 = str4;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(TextUtils.replace(charSequence, new String[]{str}, new CharSequence[]{charSequence2}));
            i3f i3fVar = new i3f(str2);
            i3fVar.c = tLObject2;
            spannableStringBuilder.setSpan(i3fVar, indexOf, charSequence2.length() + indexOf, 33);
            return spannableStringBuilder;
        }
        return charSequence;
    }

    public static int T(int i) {
        if (s3(i)) {
            return i & (-1879048193);
        }
        return i;
    }

    public static boolean T3(TLRPC.Message message, boolean z) {
        if (message != null && s1(message) != null && !(s1(message) instanceof TLRPC.TL_messageMediaEmpty)) {
            if (!z || !(s1(message) instanceof TLRPC.TL_messageMediaWebPage)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static String V(TLRPC.Document document) {
        return W(document, "😀", null);
    }

    public static TLRPC.TL_documentAttributeVideo V1(TLRPC.Document document) {
        if (document != null && document.attributes != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeVideo) && documentAttribute.round_message) {
                    return (TLRPC.TL_documentAttributeVideo) documentAttribute;
                }
            }
        }
        return null;
    }

    public static boolean V2(TLRPC.Document document, boolean z) {
        if (document != null && (("application/x-tgsticker".equals(document.mime_type) && !document.thumbs.isEmpty()) || "application/x-tgsdice".equals(document.mime_type))) {
            if (!z) {
                int size = document.attributes.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                        return documentAttribute.stickerset instanceof h8c;
                    }
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                        return true;
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static int[] V5(TLRPC.Message message) {
        int i;
        int i2;
        ArrayList<ysc> arrayList = message.transcription_timestamps;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        String str = message.message;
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
            ysc yscVar = arrayList.get(i6);
            if (yscVar != null && (i = yscVar.offset) >= 0 && (i2 = yscVar.time_ms) >= i3 && i2 >= 0) {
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
                        iArr[i5 - 1] = yscVar.time_ms;
                    }
                    iArr[i5] = i;
                    iArr[i5 + 1] = length;
                    int i8 = i5 + 3;
                    int i9 = yscVar.time_ms;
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

    public static String W(TLRPC.Document document, String str, Integer num) {
        if (document != null) {
            int size = document.attributes.size();
            for (int i = 0; i < size; i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) || (documentAttribute instanceof TLRPC.TL_documentAttributeSticker)) {
                    if (num != null) {
                        TLRPC.TL_messages_stickerSet o0 = sy6.e0(num.intValue()).o0(documentAttribute.stickerset, true);
                        StringBuilder sb = new StringBuilder("");
                        if (o0 != null && o0.packs != null) {
                            for (int i2 = 0; i2 < o0.packs.size(); i2++) {
                                qrc qrcVar = o0.packs.get(i2);
                                if (qrcVar.documents.contains(Long.valueOf(document.id))) {
                                    sb.append(qrcVar.emoticon);
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(sb)) {
                            return sb.toString();
                        }
                    }
                    return documentAttribute.alt;
                }
            }
        }
        return str;
    }

    public static boolean W2(TLRPC.Message message) {
        boolean z;
        boolean B = fj3.B(message.dialog_id);
        if ((!B || message.stickerVerified == 1) && s1(message) != null) {
            TLRPC.Document document = s1(message).document;
            if (B && !message.out) {
                z = false;
            } else {
                z = true;
            }
            if (V2(document, z)) {
                return true;
            }
        }
        return false;
    }

    public static boolean W3(TLRPC.Document document) {
        TLRPC.DocumentAttribute documentAttribute;
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeAudio) {
                    return !documentAttribute.voice;
                }
            }
            if (!TextUtils.isEmpty(document.mime_type)) {
                String lowerCase = document.mime_type.toLowerCase();
                if (lowerCase.equals("audio/flac") || lowerCase.equals("audio/ogg") || lowerCase.equals("audio/opus") || lowerCase.equals("audio/x-opus+ogg") || (lowerCase.equals("application/octet-stream") && og4.D(document).endsWith(".opus"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TLRPC.Photo X(ylc ylcVar, ArrayList arrayList) {
        if (arrayList != null && ylcVar != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                    ArrayList<TLRPC.Photo> arrayList2 = ylcVar.photos;
                    long j = ((TL_iv.pageBlockPhoto) pageBlock).photo_id;
                    Typeface typeface = nm.a;
                    if (arrayList2 != null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            TLRPC.Photo photo = arrayList2.get(i2);
                            if (photo != null && photo.id == j) {
                                return photo;
                            }
                        }
                    }
                    return null;
                } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    return X(ylcVar, ((TL_iv.pageBlockCollage) pageBlock).items);
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                        return X(ylcVar, ((TL_iv.pageBlockSlideshow) pageBlock).items);
                    }
                }
            }
        }
        return null;
    }

    public static String X0(TLRPC.Message message) {
        TLRPC.PhotoSize y;
        if (s1(message) instanceof TLRPC.TL_messageMediaDocument) {
            return og4.t(null, J0(message));
        }
        if (s1(message) instanceof TLRPC.TL_messageMediaPhoto) {
            ArrayList<TLRPC.PhotoSize> arrayList = s1(message).photo.sizes;
            if (arrayList.size() > 0 && (y = og4.y(arrayList, nm.b1(false), false, null, false)) != null) {
                return og4.t(null, y);
            }
            return "";
        } else if ((s1(message) instanceof TLRPC.TL_messageMediaWebPage) && s1(message).webpage != null) {
            return og4.t(null, s1(message).webpage.document);
        } else {
            return "";
        }
    }

    public static boolean X3(TLRPC.Message message) {
        if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return W3(s1(message).webpage.document);
        }
        if (s1(message) != null && W3(s1(message).document)) {
            return true;
        }
        return false;
    }

    public static boolean X4(TLRPC.Document document) {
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
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                        if (documentAttribute.round_message) {
                            break;
                        }
                        i2 = documentAttribute.w;
                        i3 = documentAttribute.h;
                        z2 = true;
                    } else if (documentAttribute instanceof TLRPC.TL_documentAttributeAnimated) {
                        z = true;
                    } else if (documentAttribute instanceof TLRPC.TL_documentAttributeFilename) {
                        str = documentAttribute.file_name;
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
                    if (fna.x0 && !z2 && "video/x-matroska".equals(document.mime_type)) {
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

    public static TLRPC.PollAnswer Y(xa7 xa7Var, byte[] bArr) {
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll;
        ojc ojcVar;
        TLRPC.MessageMedia r1 = r1(xa7Var);
        if ((r1 instanceof TLRPC.TL_messageMediaPoll) && (ojcVar = (tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1).poll) != null && ojcVar.answers != null) {
            for (int i = 0; i < tL_messageMediaPoll.poll.answers.size(); i++) {
                TLRPC.PollAnswer pollAnswer = tL_messageMediaPoll.poll.answers.get(i);
                if (Arrays.equals(pollAnswer.option, bArr)) {
                    return pollAnswer;
                }
            }
        }
        return null;
    }

    public static String Y0(TLRPC.MessageMedia messageMedia) {
        j2d j2dVar;
        TLRPC.PhotoSize y;
        if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            return og4.t(null, messageMedia.document);
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            ArrayList<TLRPC.PhotoSize> arrayList = messageMedia.photo.sizes;
            if (arrayList.size() > 0 && (y = og4.y(arrayList, nm.b1(false), false, null, false)) != null) {
                return og4.t(null, y);
            }
            return "";
        } else if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (j2dVar = messageMedia.webpage) != null) {
            return og4.t(null, j2dVar.document);
        } else {
            return "";
        }
    }

    public static long Y1(long j, TLRPC.Message message) {
        cic cicVar;
        cic cicVar2 = message.saved_peer_id;
        if (cicVar2 != null) {
            long j2 = cicVar2.chat_id;
            if (j2 == 0) {
                j2 = cicVar2.channel_id;
                if (j2 == 0) {
                    return cicVar2.user_id;
                }
            }
            return -j2;
        } else if (message.from_id.user_id != j) {
            return 0L;
        } else {
            hfc hfcVar = message.fwd_from;
            if (hfcVar != null && (cicVar = hfcVar.saved_from_peer) != null) {
                return fj3.n(cicVar);
            }
            if ((hfcVar == null || hfcVar.from_id == null) && hfcVar != null) {
                return 2666000L;
            }
            return j;
        }
    }

    public static boolean Y2(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                return true;
            }
        }
        return false;
    }

    public static boolean Y4(TLRPC.Message message) {
        ylc ylcVar;
        if (message != null && (ylcVar = message.rich_message) != null) {
            return X4(b0(ylcVar, TL_iv.pageBlockGroup.unwrap(ylcVar.blocks)));
        }
        if (s1(message) == null || !a5(s1(message).document)) {
            if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                return X4(s1(message).webpage.document);
            }
            if (s1(message) != null && X4(s1(message).document)) {
                return true;
            }
            return false;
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

    public static boolean Z2(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockTable) && !(pageBlock instanceof TL_iv.pageBlockMath) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockCollage) && !(pageBlock instanceof TL_iv.pageBlockSlideshow)) {
            return false;
        }
        return true;
    }

    public static boolean Z3(TLRPC.Document document) {
        if (document != null && "video/mp4".equals(document.mime_type)) {
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAnimated) {
                    z = true;
                } else if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    i = documentAttribute.w;
                    i2 = documentAttribute.h;
                }
            }
            if (z && i <= 1280 && i2 <= 1280) {
                return true;
            }
        }
        return false;
    }

    public static void a(Spannable spannable, ArrayList arrayList, boolean z) {
        b(spannable, arrayList, z, false, false, false, 0);
    }

    public static nsc a0(int i, xa7 xa7Var) {
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        osc oscVar;
        TLRPC.MessageMedia r1 = r1(xa7Var);
        if ((r1 instanceof TLRPC.TL_messageMediaToDo) && (oscVar = (tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) r1).todo) != null && oscVar.list != null) {
            for (int i2 = 0; i2 < tL_messageMediaToDo.todo.list.size(); i2++) {
                nsc nscVar = tL_messageMediaToDo.todo.list.get(i2);
                if (nscVar.id == i) {
                    return nscVar;
                }
            }
        }
        return null;
    }

    public static boolean a5(TLRPC.Document document) {
        if (document != null && b5(document)) {
            return true;
        }
        return false;
    }

    public static boolean b(java.lang.CharSequence r21, java.util.ArrayList r22, boolean r23, boolean r24, boolean r25, boolean r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.b(java.lang.CharSequence, java.util.ArrayList, boolean, boolean, boolean, boolean, int):boolean");
    }

    public static TLRPC.Document b0(ylc ylcVar, ArrayList arrayList) {
        if (arrayList != null && ylcVar != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    return nm.a0(((TL_iv.pageBlockVideo) pageBlock).video_id, ylcVar.documents);
                } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    return b0(ylcVar, ((TL_iv.pageBlockCollage) pageBlock).items);
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                        return b0(ylcVar, ((TL_iv.pageBlockSlideshow) pageBlock).items);
                    }
                }
            }
        }
        return null;
    }

    public static boolean b5(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                    return "video/webm".equals(document.mime_type);
                }
            }
        }
        return false;
    }

    public static void b6(int i, TLRPC.Message message) {
        boolean z;
        boolean z2 = false;
        if ((i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        message.unread = z;
        if ((i & 2) == 0) {
            z2 = true;
        }
        message.media_unread = z2;
    }

    public static void c0(ArrayList arrayList, long j) {
        if (arrayList != null && !arrayList.isEmpty() && j != 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                if (message instanceof TLRPC.TL_messageEmpty) {
                    ?? tLObject = new TLObject();
                    message.peer_id = tLObject;
                    tLObject.channel_id = j;
                }
            }
        }
    }

    public static void d(CharSequence charSequence, boolean z) {
        e(z, charSequence, true, false, false);
    }

    public static void d0(TL_iv.PageBlock pageBlock, int i, SpannableStringBuilder spannableStringBuilder, ylc ylcVar) {
        if (!(pageBlock instanceof TL_iv.pageBlockTitle) && !(pageBlock instanceof TL_iv.pageBlockHeader) && !(pageBlock instanceof TL_iv.pageBlockSubheader) && !(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6) && !(pageBlock instanceof TL_iv.pageBlockBlockquote) && !(pageBlock instanceof TL_iv.pageBlockPullquote)) {
            int i2 = 0;
            if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !(pageBlock instanceof TL_iv.pageBlockKicker)) {
                if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                    TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                    while (i2 < pageblockblockquoteblocks.blocks.size()) {
                        if (i2 > 0) {
                            spannableStringBuilder.append("  ");
                        }
                        d0(pageblockblockquoteblocks.blocks.get(i2), i, spannableStringBuilder, ylcVar);
                        if (spannableStringBuilder.length() >= i) {
                            spannableStringBuilder.delete(i, spannableStringBuilder.length());
                            spannableStringBuilder.append("…");
                            return;
                        }
                        i2++;
                    }
                    return;
                } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                    g0(((TL_iv.pageBlockDetails) pageBlock).title, i, spannableStringBuilder, 0);
                    return;
                } else if (pageBlock instanceof TL_iv.pageBlockAuthorDate) {
                    g0(((TL_iv.pageBlockAuthorDate) pageBlock).author, i, spannableStringBuilder, 0);
                    return;
                } else {
                    TLRPC.Document document = null;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        spannableStringBuilder.append((CharSequence) i6(2131231565, "fx")).append(" ").append((CharSequence) ki6.M0(2131754859, null));
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockMap) {
                        spannableStringBuilder.append((CharSequence) ki6.M0(2131748329, null));
                        ghc ghcVar = pageBlock.caption;
                        if (ghcVar != null && !(ghcVar.text instanceof TL_iv.textEmpty)) {
                            spannableStringBuilder.append("  ");
                            g0(pageBlock.caption.text, i, spannableStringBuilder, 0);
                            return;
                        }
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                        g0(pageBlock.text, i, spannableStringBuilder, 4);
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockList) {
                        TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                        for (int i3 = 0; i3 < pageblocklist.items.size(); i3++) {
                            if (i3 > 0) {
                                spannableStringBuilder.append("  ");
                            }
                            hhc hhcVar = pageblocklist.items.get(i3);
                            if (hhcVar instanceof khc) {
                                khc khcVar = (khc) hhcVar;
                                if (khcVar.checkbox) {
                                    spannableStringBuilder.append((CharSequence) M(khcVar.checked)).append(" ");
                                } else {
                                    spannableStringBuilder.append("• ");
                                }
                                g0(khcVar.text, i, spannableStringBuilder, 0);
                            } else if (hhcVar instanceof ihc) {
                                ihc ihcVar = (ihc) hhcVar;
                                if (ihcVar.checkbox) {
                                    spannableStringBuilder.append((CharSequence) M(ihcVar.checked)).append(" ");
                                } else {
                                    spannableStringBuilder.append("• ");
                                }
                                for (int i4 = 0; i4 < ihcVar.blocks.size(); i4++) {
                                    if (i4 > 0) {
                                        spannableStringBuilder.append("  ");
                                    }
                                    d0(ihcVar.blocks.get(i4), i, spannableStringBuilder, ylcVar);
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
                    } else if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                        TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
                        for (int i5 = 0; i5 < pageblockorderedlist.items.size(); i5++) {
                            if (i5 > 0) {
                                spannableStringBuilder.append("  ");
                            }
                            mhc mhcVar = pageblockorderedlist.items.get(i5);
                            if (mhcVar instanceof ohc) {
                                ohc ohcVar = (ohc) mhcVar;
                                spannableStringBuilder.append((CharSequence) ohcVar.num);
                                spannableStringBuilder.append(". ");
                                if (ohcVar.checkbox) {
                                    spannableStringBuilder.append((CharSequence) M(ohcVar.checked)).append(" ");
                                }
                                g0(ohcVar.text, i, spannableStringBuilder, 0);
                            } else if (mhcVar instanceof nhc) {
                                nhc nhcVar = (nhc) mhcVar;
                                spannableStringBuilder.append((CharSequence) nhcVar.num);
                                spannableStringBuilder.append(". ");
                                if (nhcVar.checkbox) {
                                    spannableStringBuilder.append((CharSequence) M(nhcVar.checked)).append(" ");
                                }
                                for (int i6 = 0; i6 < nhcVar.blocks.size(); i6++) {
                                    if (i6 > 0) {
                                        spannableStringBuilder.append("  ");
                                    }
                                    d0(nhcVar.blocks.get(i6), i, spannableStringBuilder, ylcVar);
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
                    } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                        spannableStringBuilder.append((CharSequence) i6(2131231587, "⊞")).append(" ");
                        TL_iv.RichText richText = ((TL_iv.pageBlockTable) pageBlock).title;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            g0(richText, i, spannableStringBuilder, 0);
                            return;
                        } else {
                            spannableStringBuilder.append((CharSequence) ki6.M0(2131754850, null));
                            return;
                        }
                    } else if (pageBlock instanceof TL_iv.pageBlockAudio) {
                        TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock;
                        while (true) {
                            if (i2 >= ylcVar.documents.size()) {
                                break;
                            } else if (ylcVar.documents.get(i2).id == pageblockaudio.audio_id) {
                                document = ylcVar.documents.get(i2);
                                break;
                            } else {
                                i2++;
                            }
                        }
                        if (document != null) {
                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) nm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes);
                            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = (TLRPC.TL_documentAttributeFilename) nm.W(TLRPC.TL_documentAttributeFilename.class, document.attributes);
                            if (tL_documentAttributeAudio != null) {
                                if (!TextUtils.isEmpty(tL_documentAttributeAudio.title) && !TextUtils.isEmpty(tL_documentAttributeAudio.performer)) {
                                    spannableStringBuilder.append((CharSequence) i6(2131231557, "🎵")).append(" ").append((CharSequence) tL_documentAttributeAudio.performer).append(" – ").append((CharSequence) tL_documentAttributeAudio.title);
                                    return;
                                } else if (!TextUtils.isEmpty(tL_documentAttributeAudio.title)) {
                                    spannableStringBuilder.append((CharSequence) i6(2131231557, "🎵")).append(" ").append((CharSequence) tL_documentAttributeAudio.title);
                                    return;
                                } else if (tL_documentAttributeFilename != null && tL_documentAttributeFilename.file_name != null) {
                                    spannableStringBuilder.append((CharSequence) i6(2131231557, "🎵")).append(" ").append((CharSequence) tL_documentAttributeFilename.file_name);
                                    return;
                                } else {
                                    return;
                                }
                            } else if (tL_documentAttributeFilename != null && tL_documentAttributeFilename.file_name != null) {
                                spannableStringBuilder.append((CharSequence) i6(2131231557, "🎵")).append(" ").append((CharSequence) tL_documentAttributeFilename.file_name);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
                        TLRPC.Document a0 = nm.a0(((TL_iv.pageBlockDocument) pageBlock).document_id, ylcVar.documents);
                        if (a0 != null) {
                            String D = og4.D(a0);
                            SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) i6(2131232150, "📎")).append(" ");
                            if (TextUtils.isEmpty(D)) {
                                D = ki6.M0(2131753928, null);
                            }
                            append.append((CharSequence) D);
                            return;
                        }
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockCover) {
                        d0(((TL_iv.pageBlockCover) pageBlock).cover, i, spannableStringBuilder, ylcVar);
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                        spannableStringBuilder.append((CharSequence) ki6.M0(2131753901, null));
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
                        spannableStringBuilder.append((CharSequence) ki6.M0(2131753886, null));
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                        spannableStringBuilder.append((CharSequence) ki6.M0(2131754891, null));
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                        spannableStringBuilder.append((CharSequence) ki6.M0(2131754851, null));
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockUnsupported) {
                        spannableStringBuilder.append((CharSequence) ki6.M0(2131743282, null));
                        return;
                    } else if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                        TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                        for (int i7 = 0; i7 < pageblockbuttonrow.buttons.size(); i7++) {
                            if (i7 > 0) {
                                spannableStringBuilder.append("  ");
                            }
                            g0(pageblockbuttonrow.buttons.get(i7).text, i, spannableStringBuilder, 0);
                        }
                        return;
                    } else {
                        return;
                    }
                }
            }
            g0(pageBlock.text, i, spannableStringBuilder, 0);
            return;
        }
        g0(pageBlock.text, i, spannableStringBuilder, 1);
    }

    public static boolean d3(int i, xa7 xa7Var) {
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        osc oscVar;
        TLRPC.MessageMedia r1 = r1(xa7Var);
        if ((r1 instanceof TLRPC.TL_messageMediaToDo) && (oscVar = (tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) r1).todo) != null && oscVar.list != null) {
            for (int i2 = 0; i2 < tL_messageMediaToDo.completions.size(); i2++) {
                if (tL_messageMediaToDo.completions.get(i2).id == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean d5(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    return documentAttribute.voice;
                }
            }
        }
        return false;
    }

    public static void e(boolean z, CharSequence charSequence, boolean z2, boolean z4, boolean z5) {
        if ((charSequence instanceof Spannable) && N(charSequence)) {
            try {
                nm.c((Spannable) charSequence, 1, z5, false);
            } catch (Exception e) {
                tg4.g(e, true);
            }
            h(z, charSequence, z2, 0, 0, z4);
        }
    }

    public static SpannableStringBuilder e0(ylc ylcVar) {
        return f0(ylcVar, 1024);
    }

    public static long e1(TLRPC.Message message) {
        return G1(message.from_id);
    }

    public static boolean e4(TLRPC.Message message) {
        TLRPC.Photo photo;
        ylc ylcVar;
        if (message != null && (ylcVar = message.rich_message) != null) {
            if (X(ylcVar, TL_iv.pageBlockGroup.unwrap(ylcVar.blocks)) != null) {
                return true;
            }
            return false;
        } else if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            if ((s1(message).webpage.photo instanceof TLRPC.TL_photo) && !(s1(message).webpage.document instanceof TLRPC.TL_document)) {
                return true;
            }
            return false;
        } else {
            ibc ibcVar = message.action;
            if (ibcVar != null && (photo = ibcVar.photo) != null) {
                return photo instanceof TLRPC.TL_photo;
            }
            return s1(message) instanceof TLRPC.TL_messageMediaPhoto;
        }
    }

    public static boolean e5(TLRPC.Message message) {
        if (s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
            return d5(s1(message).webpage.document);
        }
        if (s1(message) != null && d5(s1(message).document)) {
            return true;
        }
        return false;
    }

    public static SpannableStringBuilder f0(ylc ylcVar, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (ylcVar != null) {
            ArrayList<TL_iv.PageBlock> unwrap = TL_iv.pageBlockGroup.unwrap(ylcVar.blocks);
            for (int i2 = 0; i2 < unwrap.size(); i2++) {
                TL_iv.PageBlock pageBlock = unwrap.get(i2);
                if (i2 > 0) {
                    spannableStringBuilder.append((CharSequence) "  ");
                }
                d0(pageBlock, i, spannableStringBuilder, ylcVar);
                if (spannableStringBuilder.length() >= i) {
                    spannableStringBuilder.delete(i, spannableStringBuilder.length());
                    spannableStringBuilder.append((CharSequence) "…");
                    return spannableStringBuilder;
                }
            }
        }
        return spannableStringBuilder;
    }

    public static CharSequence f2(qwb qwbVar) {
        String str;
        if (qwbVar instanceof rwb) {
            return ki6.M0(2131754244, null);
        }
        if (qwbVar instanceof twb) {
            twb twbVar = (twb) qwbVar;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i = 0; i < twbVar.reactions.size(); i++) {
                if (i != 0) {
                    spannableStringBuilder.append((CharSequence) " ");
                }
                TLRPC.Reaction reaction = twbVar.reactions.get(i);
                if (reaction instanceof TLRPC.TL_reactionEmoji) {
                    str = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
                } else if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d");
                    spannableStringBuilder2.setSpan(new nn(((TLRPC.TL_reactionCustomEmoji) reaction).document_id, (Paint.FontMetricsInt) null), 0, 1, 0);
                    str = spannableStringBuilder2;
                } else {
                    str = "";
                }
                spannableStringBuilder.append(nz3.m(str, null, false, null, 0));
            }
            return spannableStringBuilder;
        }
        return ki6.M0(2131747744, null);
    }

    public static void g(int i, qfc qfcVar, int i2, long j, boolean z) {
        tfc tfcVar = null;
        boolean z2 = false;
        TLRPC.ReactionCount reactionCount = null;
        for (int i3 = 0; i3 < qfcVar.results.size(); i3++) {
            if (qfcVar.results.get(i3).reaction instanceof TLRPC.TL_reactionPaid) {
                reactionCount = qfcVar.results.get(i3);
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 >= qfcVar.top_reactors.size()) {
                break;
            } else if (qfcVar.top_reactors.get(i4).my) {
                tfcVar = qfcVar.top_reactors.get(i4);
                break;
            } else {
                i4++;
            }
        }
        if (reactionCount == null && i2 > 0) {
            reactionCount = new TLRPC.TL_reactionCount();
            reactionCount.reaction = new TLRPC.TL_reactionPaid();
            qfcVar.results.add(0, reactionCount);
        }
        if (reactionCount != null) {
            reactionCount.chosen = z;
            int max = Math.max(0, reactionCount.count + i2);
            reactionCount.count = max;
            if (max <= 0) {
                qfcVar.results.remove(reactionCount);
            }
        }
        tfc tfcVar2 = tfcVar;
        tfcVar2 = tfcVar;
        if (tfcVar == null && i2 > 0) {
            ?? tLObject = new TLObject();
            tLObject.my = true;
            qfcVar.top_reactors.add(tLObject);
            tfcVar2 = tLObject;
        }
        if (tfcVar2 != null) {
            tfcVar2.count = Math.max(0, tfcVar2.count + i2);
            int i5 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
            if (i5 == 0) {
                z2 = true;
            }
            tfcVar2.anonymous = z2;
            if (j != 0 && i5 != 0) {
                tfcVar2.peer_id = gj7.w1(i).C1(j);
            } else {
                tfcVar2.peer_id = gj7.w1(i).C1(b6f.h(i).e());
            }
            if (tfcVar2.count <= 0) {
                qfcVar.top_reactors.remove(tfcVar2);
            }
        }
    }

    public static void g0(TL_iv.RichText richText, int i, SpannableStringBuilder spannableStringBuilder, int i2) {
        if (richText != null) {
            int length = spannableStringBuilder.length();
            if (richText instanceof TL_iv.textPlain) {
                spannableStringBuilder.append((CharSequence) ((TL_iv.textPlain) richText).text);
            } else if (richText instanceof TL_iv.textButton) {
                g0(richText.text, i, spannableStringBuilder, i2);
            } else if (richText instanceof TL_iv.textBold) {
                g0(richText.text, i, spannableStringBuilder, i2 | 1);
            } else if (richText instanceof TL_iv.textItalic) {
                g0(richText.text, i, spannableStringBuilder, i2 | 2);
            } else if (richText instanceof TL_iv.textUnderline) {
                g0(richText.text, i, spannableStringBuilder, i2 | 16);
            } else if (richText instanceof TL_iv.textStrike) {
                g0(richText.text, i, spannableStringBuilder, i2 | 8);
            } else if (richText instanceof TL_iv.textFixed) {
                g0(richText.text, i, spannableStringBuilder, i2 | 4);
            } else if (richText instanceof TL_iv.textSpoiler) {
                g0(richText.text, i, spannableStringBuilder, i2 | 256);
            } else if (richText instanceof TL_iv.textUrl) {
                g0(richText.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    ?? obj = new Object();
                    obj.a = i2;
                    spannableStringBuilder.setSpan(new f3f(richText.url, obj), length, spannableStringBuilder.length(), 33);
                }
            } else if (richText instanceof TL_iv.textEmail) {
                g0(richText.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    ?? obj2 = new Object();
                    obj2.a = i2;
                    spannableStringBuilder.setSpan(new j3f("mailto:" + richText.email, obj2), length, spannableStringBuilder.length(), 33);
                }
            } else if (richText instanceof TL_iv.textMath) {
                spannableStringBuilder.append((CharSequence) i6(2131231565, "fx")).append(" ").append((CharSequence) ki6.M0(2131754859, null));
            } else if (richText instanceof TL_iv.textPhone) {
                g0(richText.text, i, spannableStringBuilder, i2);
                if (spannableStringBuilder.length() > length) {
                    TL_iv.textPhone textphone = (TL_iv.textPhone) richText;
                    String i3 = sf8.i(textphone.phone, false);
                    if (textphone.phone.startsWith("+")) {
                        i3 = h50.i("+", i3);
                    }
                    ?? obj3 = new Object();
                    obj3.a = i2;
                    spannableStringBuilder.setSpan(new h3f(h50.i("tel:", i3), (she) obj3), length, spannableStringBuilder.length(), 33);
                }
            } else if (richText instanceof TL_iv.textConcat) {
                ArrayList<TL_iv.RichText> arrayList = ((TL_iv.textConcat) richText).texts;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    TL_iv.RichText richText2 = arrayList.get(i4);
                    i4++;
                    g0(richText2, i, spannableStringBuilder, i2);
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
                spannableStringBuilder.setSpan(new the(obj4, 0), length, spannableStringBuilder.length(), 33);
            }
        }
    }

    public static int g1(ibc ibcVar) {
        return Math.round(ibcVar.days / 30.0f);
    }

    public static boolean g4(rrc rrcVar) {
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet;
        if (rrcVar != null && (stickerSet = rrcVar.set) != null && !stickerSet.emojis) {
            return false;
        }
        if (rrcVar instanceof trc) {
            arrayList = ((trc) rrcVar).documents;
        } else {
            arrayList = rrcVar.covers;
        }
        if (rrcVar != null && arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (!z3(arrayList.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean g6(TLRPC.Message message) {
        int i;
        if ((message == null || message.media == null || ((!d5(J0(message)) && !v4(message)) || message.media.ttl_seconds != Integer.MAX_VALUE)) && !(s1(message) instanceof TLRPC.TL_messageMediaPaidMedia)) {
            if (message instanceof TLRPC.TL_message_secret) {
                if (((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || Y4(message)) && (i = message.ttl) > 0 && i <= 60) {
                    return true;
                }
                return false;
            } else if (((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || (s1(message) instanceof TLRPC.TL_messageMediaDocument)) && s1(message).ttl_seconds != 0) {
                return true;
            } else {
                return false;
            }
        }
        return true;
    }

    public static void h(boolean r18, java.lang.CharSequence r19, boolean r20, int r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.h(boolean, java.lang.CharSequence, boolean, int, int, boolean):void");
    }

    public static long h2(int i, TLRPC.Message message, int i2) {
        long j2 = j2(i, message, esg.a(i2, 1), esg.a(i2, 4));
        if (j2 == 0 && esg.a(i2, 8)) {
            return -1L;
        }
        return j2;
    }

    public static boolean h4(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.StickerSet stickerSet;
        if ((tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.emojis) && tL_messages_stickerSet != null && tL_messages_stickerSet.documents != null) {
            for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                if (!z3(tL_messages_stickerSet.documents.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean h5(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        rjc rjcVar;
        if (tL_messageMediaPoll != null && (rjcVar = tL_messageMediaPoll.results) != null && !rjcVar.results.isEmpty()) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                if (tL_messageMediaPoll.results.results.get(i).voters > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence i0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        aje.M();
        TextPaint textPaint = aje.m2;
        if (textPaint == null) {
            textPaint = new TextPaint(1);
            textPaint.setTypeface(nm.o());
            textPaint.setTextSize(nm.M(Math.max(16, fna.S0) - 2));
        }
        return k0(tL_textWithEntities, z, false, textPaint);
    }

    public static long i2(int i, TLRPC.Message message, boolean z) {
        return j2(i, message, z, false);
    }

    public static boolean i3(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                if (document.attributes.get(i) instanceof TLRPC.TL_documentAttributeHasStickers) {
                    return true;
                }
            }
        }
        return false;
    }

    public static SpannableStringBuilder i6(int i, String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new so2(i, 0), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static CharSequence j0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, TextPaint textPaint) {
        return k0(tL_textWithEntities, z, false, textPaint);
    }

    public static long j2(int i, TLRPC.Message message, boolean z, boolean z2) {
        int i2;
        long e = b6f.h(i).e();
        if (z2) {
            return z1(message);
        }
        if ((message.flags & 1073741824) != 0 && fj3.n(message.peer_id) == e) {
            i2 = message.quick_reply_shortcut_id;
        } else if (!z && i >= 0 && fj3.n(message.peer_id) == e) {
            return Y1(e, message);
        } else {
            ibc ibcVar = message.action;
            if (ibcVar instanceof yec) {
                i2 = message.id;
            } else {
                TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
                if (messageReplyHeader != null && messageReplyHeader.forum_topic) {
                    if ((message instanceof TLRPC.TL_messageService) && !(ibcVar instanceof pdc)) {
                        i2 = messageReplyHeader.reply_to_msg_id;
                        if (i2 == 0) {
                            i2 = messageReplyHeader.reply_to_top_id;
                        }
                    } else {
                        i2 = messageReplyHeader.reply_to_top_id;
                        if (i2 == 0) {
                            i2 = messageReplyHeader.reply_to_msg_id;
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

    public static boolean j4(TLRPC.Document document) {
        if (document != null && document.thumbs != null) {
            for (int i = 0; i < document.video_thumbs.size(); i++) {
                if ("f".equals(document.video_thumbs.get(i).type)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean j5(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        rjc rjcVar;
        if (tL_messageMediaPoll != null && (rjcVar = tL_messageMediaPoll.results) != null && !rjcVar.results.isEmpty()) {
            int size = tL_messageMediaPoll.results.results.size();
            for (int i = 0; i < size; i++) {
                if (tL_messageMediaPoll.results.results.get(i).chosen) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence k0(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, boolean z2, TextPaint textPaint) {
        if (tL_textWithEntities != null && tL_textWithEntities.text != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            b(spannableStringBuilder, tL_textWithEntities.entities, z, false, z2, false, 0);
            return P5(nz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        }
        return "";
    }

    public static int k1(frb frbVar) {
        int s2 = (int) s2(frbVar.content);
        if (s2 == 0) {
            return (int) s2(frbVar.thumb);
        }
        return s2;
    }

    public static int k2(TLRPC.Message message) {
        int i = !message.unread ? 1 : 0;
        if (!message.media_unread) {
            return i | 2;
        }
        return i;
    }

    public static int[] l1(frb frbVar) {
        int[] t2 = t2(frbVar.content);
        if (t2 == null) {
            int[] t22 = t2(frbVar.thumb);
            return t22 == null ? new int[]{0, 0} : t22;
        }
        return t2;
    }

    public static String m2(TLObject tLObject, ArrayList arrayList, int i) {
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
            if (tLObject instanceof qzc) {
                qzc qzcVar = (qzc) tLObject;
                if (qzcVar.deleted) {
                    str = ki6.M0(2131748970, null);
                } else {
                    str = hx2.m(0, qzcVar.first_name, qzcVar.last_name);
                }
                K = n6f.p(qzcVar);
                j = qzcVar.id;
            } else {
                tub tubVar = (tub) tLObject;
                str = tubVar.title;
                K = pe2.K(tubVar, false);
                j = -tubVar.id;
            }
            str2 = str;
            str3 = K;
            j2 = j;
        }
        if (i >= 0) {
            TLRPC.TL_messageEntityMentionName tL_messageEntityMentionName = new TLRPC.TL_messageEntityMentionName();
            tL_messageEntityMentionName.user_id = j2;
            tL_messageEntityMentionName.offset = i;
            tL_messageEntityMentionName.length = str2.length();
            arrayList.add(tL_messageEntityMentionName);
        }
        if (!TextUtils.isEmpty(str3)) {
            if (i >= 0) {
                TLRPC.TL_messageEntityMentionName tL_messageEntityMentionName2 = new TLRPC.TL_messageEntityMentionName();
                tL_messageEntityMentionName2.user_id = j2;
                tL_messageEntityMentionName2.offset = str2.length() + i + 2;
                tL_messageEntityMentionName2.length = str3.length() + 1;
                arrayList.add(tL_messageEntityMentionName2);
            }
            return String.format("%1$s (@%2$s)", str2, str3);
        }
        return str2;
    }

    public static x7c n1(TLRPC.Document document) {
        if (document == null) {
            return null;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                x7c x7cVar = documentAttribute.stickerset;
                if (x7cVar instanceof e8c) {
                    return null;
                }
                return x7cVar;
            }
        }
        return null;
    }

    public static String n2(ArrayList arrayList) {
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
        return ki6.M0(2131743110, null).toLowerCase();
    }

    public static boolean n4(TLRPC.Message message) {
        if (message != null) {
            if ((message.flags & 1073741824) != 0 || message.quick_reply_shortcut != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static x7c o1(TLRPC.Message message) {
        TLRPC.Document J0 = J0(message);
        if (J0 != null) {
            return n1(J0);
        }
        return null;
    }

    public static void o6(int i, long j, TLRPC.TL_messageMediaToDo tL_messageMediaToDo, int i2, boolean z, int i3) {
        int i4 = 0;
        while (i4 < tL_messageMediaToDo.completions.size()) {
            if (tL_messageMediaToDo.completions.get(i4).id == i2) {
                tL_messageMediaToDo.completions.remove(i4);
                if (tL_messageMediaToDo.completions.isEmpty()) {
                    tL_messageMediaToDo.flags &= -2;
                }
                i4--;
            }
            i4++;
        }
        if (z) {
            ?? tLObject = new TLObject();
            tLObject.id = i2;
            tLObject.completed_by = gj7.w1(i).C1(j);
            tLObject.date = i3;
            tL_messageMediaToDo.flags |= 1;
            tL_messageMediaToDo.completions.add(tLObject);
        }
    }

    public static boolean p(TLRPC.Document document) {
        if ((V2(document, true) || b5(document)) && crh.e(1)) {
            return true;
        }
        return false;
    }

    public static boolean p3(TLRPC.Message message) {
        if (message != null) {
            if (s3(message.id) || message.ephemeralReceiverBotId != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int q2(TLRPC.TL_document tL_document) {
        if (tL_document != null) {
            int size = tL_document.attributes.size();
            for (int i = 0; i < size; i++) {
                TLRPC.DocumentAttribute documentAttribute = tL_document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    return documentAttribute.w;
                }
            }
        }
        return 0;
    }

    public static boolean q5(TLRPC.Message message) {
        if (p3(message)) {
            if (message.ephemeralReceiverBotId == -1 || message.ephemeralAnchorMsgId != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean r(int i, boolean z, TLRPC.Message message, tub tubVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        cic cicVar;
        if (message != null) {
            if (!pe2.V(tubVar) || !(message.action instanceof ccc)) {
                if (message.id >= 0) {
                    if (tubVar == null && (cicVar = message.peer_id) != null && cicVar.channel_id != 0) {
                        tubVar = gj7.w1(i).O0(Long.valueOf(message.peer_id.channel_id));
                    }
                    if (pe2.T(tubVar)) {
                        if (z && !tubVar.megagroup) {
                            if (!tubVar.creator) {
                                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = tubVar.admin_rights;
                                if (tL_chatAdminRights2 != null) {
                                    if (!tL_chatAdminRights2.delete_messages && !message.out) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            }
                        } else {
                            boolean z2 = message.out;
                            if (z2 && (message instanceof TLRPC.TL_messageService)) {
                                if (message.id == 1 || !pe2.y(13, tubVar)) {
                                    return false;
                                }
                            } else if (!z) {
                                if (message.id != 1) {
                                    if (!tubVar.creator && (((tL_chatAdminRights = tubVar.admin_rights) == null || (!tL_chatAdminRights.delete_messages && (!z2 || (!tubVar.megagroup && !tL_chatAdminRights.post_messages)))) && (!tubVar.megagroup || !z2))) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            }
                        }
                    } else if (!z && !message.out && pe2.T(tubVar)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public static TLRPC.MessageMedia r1(xa7 xa7Var) {
        TLRPC.Message message;
        if (xa7Var != null && (message = xa7Var.k) != null) {
            TLRPC.MessageMedia messageMedia = xa7Var.a1;
            if (messageMedia != null) {
                return messageMedia;
            }
            return s1(message);
        }
        return null;
    }

    public static boolean r3(TLRPC.Message message) {
        if (p3(message) && !q5(message)) {
            return true;
        }
        return false;
    }

    public static void r6(ArrayList arrayList, List list) {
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

    public static TLRPC.MessageMedia s1(TLRPC.Message message) {
        TLRPC.MessageMedia messageMedia = message.media;
        if (messageMedia != null && !(messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) && !messageMedia.extended_media.isEmpty() && (message.media.extended_media.get(0) instanceof ffc)) {
            return ((ffc) message.media.extended_media.get(0)).media;
        }
        return message.media;
    }

    public static double s2(f2d f2dVar) {
        if (f2dVar == null) {
            return 0.0d;
        }
        int size = f2dVar.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = f2dVar.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                return documentAttribute.duration;
            }
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                return documentAttribute.duration;
            }
        }
        return 0.0d;
    }

    public static boolean s3(int i) {
        if ((i & 1879048192) == 1610612736) {
            return true;
        }
        return false;
    }

    public static void s5(TLRPC.Message message, TLRPC.Message message2) {
        if (message != null && message2 != null) {
            message2.via_bot_id = message.via_bot_id;
            message2.via_bot_name = message.via_bot_name;
            int i = message.flags & 2048;
            int i2 = message2.flags;
            if (i != 0) {
                message2.flags = i2 | 2048;
            } else {
                message2.flags = i2 & (-2049);
            }
        }
    }

    public static void s6(TLRPC.TL_messageMediaPoll tL_messageMediaPoll, rjc rjcVar) {
        ojc ojcVar;
        ArrayList<pjc> arrayList;
        ArrayList arrayList2;
        byte[] bArr;
        ArrayList<pjc> arrayList3;
        if (tL_messageMediaPoll != null && rjcVar != null) {
            int i = rjcVar.flags & 2;
            boolean z = rjcVar.min;
            if (i != 0) {
                if (z && (arrayList3 = tL_messageMediaPoll.results.results) != null) {
                    int size = arrayList3.size();
                    arrayList2 = null;
                    bArr = null;
                    for (int i2 = 0; i2 < size; i2++) {
                        pjc pjcVar = tL_messageMediaPoll.results.results.get(i2);
                        if (pjcVar.chosen) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(pjcVar.option);
                        }
                        if (pjcVar.correct) {
                            bArr = pjcVar.option;
                        }
                    }
                } else {
                    arrayList2 = null;
                    bArr = null;
                }
                rjc rjcVar2 = tL_messageMediaPoll.results;
                ArrayList<pjc> arrayList4 = rjcVar.results;
                rjcVar2.results = arrayList4;
                if (arrayList2 != null || bArr != null) {
                    int size2 = arrayList4.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        pjc pjcVar2 = tL_messageMediaPoll.results.results.get(i3);
                        if (arrayList2 != null) {
                            int size3 = arrayList2.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size3) {
                                    break;
                                } else if (Arrays.equals(pjcVar2.option, (byte[]) arrayList2.get(i4))) {
                                    pjcVar2.chosen = true;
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
                        if (bArr != null && Arrays.equals(pjcVar2.option, bArr)) {
                            pjcVar2.correct = true;
                            bArr = null;
                        }
                        if (arrayList2 == null && bArr == null) {
                            break;
                        }
                    }
                }
                tL_messageMediaPoll.results.flags |= 2;
            } else if (!z && (ojcVar = tL_messageMediaPoll.poll) != null && ojcVar.hide_results_until_close && ((arrayList = rjcVar.results) == null || arrayList.isEmpty())) {
                tL_messageMediaPoll.results.results = new ArrayList<>();
                rjc rjcVar3 = tL_messageMediaPoll.results;
                rjcVar3.flags = esg.b(rjcVar3.flags, 2, false);
            }
            if ((rjcVar.flags & 4) != 0) {
                rjc rjcVar4 = tL_messageMediaPoll.results;
                rjcVar4.total_voters = rjcVar.total_voters;
                rjcVar4.flags |= 4;
            }
            if ((rjcVar.flags & 8) != 0) {
                rjc rjcVar5 = tL_messageMediaPoll.results;
                rjcVar5.recent_voters = rjcVar.recent_voters;
                rjcVar5.flags |= 8;
            }
            if ((rjcVar.flags & 16) != 0) {
                rjc rjcVar6 = tL_messageMediaPoll.results;
                rjcVar6.solution = rjcVar.solution;
                rjcVar6.solution_entities = rjcVar.solution_entities;
                rjcVar6.flags |= 16;
            }
            if (!rjcVar.min) {
                rjc rjcVar7 = tL_messageMediaPoll.results;
                rjcVar7.has_unread_votes = rjcVar.has_unread_votes;
                rjcVar7.can_view_stats = rjcVar.can_view_stats;
            }
        }
    }

    public static int[] t2(f2d f2dVar) {
        if (f2dVar == null) {
            return null;
        }
        int size = f2dVar.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = f2dVar.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                return new int[]{documentAttribute.w, documentAttribute.h};
            }
            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                return new int[]{documentAttribute.w, documentAttribute.h};
            }
        }
        return null;
    }

    public static String u0(TLRPC.Document document, boolean z) {
        String str;
        if (document != null && !"audio/ogg".equals(document.mime_type)) {
            int size = document.attributes.size();
            for (int i = 0; i < size; i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    if (!documentAttribute.voice) {
                        String str2 = documentAttribute.performer;
                        String str3 = documentAttribute.title;
                        if (!TextUtils.isEmpty(str2)) {
                            for (int i2 = 0; i2 < 14; i2++) {
                                str2 = str2.replace(x3[i2], " ");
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

    public static long u1(TLRPC.MessageMedia messageMedia) {
        TLRPC.Document document;
        j2d j2dVar;
        if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (j2dVar = messageMedia.webpage) != null) {
            document = j2dVar.document;
        } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
            document = messageMedia.game.document;
        } else if (messageMedia != null) {
            document = messageMedia.document;
        } else {
            document = null;
        }
        if (document != null) {
            return document.size;
        }
        return 0L;
    }

    public static boolean u4(TLRPC.Document document) {
        if (document != null && "video/mp4".equals(document.mime_type)) {
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    i = documentAttribute.w;
                    i2 = documentAttribute.h;
                    z = documentAttribute.round_message;
                }
            }
            if (z && i <= 1280 && i2 <= 1280) {
                return true;
            }
        }
        return false;
    }

    public static StaticLayout u5(CharSequence charSequence, TextPaint textPaint, int i, float f, float f2, boolean z, Layout.Alignment alignment, boolean z2) {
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

    public static void u6(TLRPC.Message message, qfc qfcVar) {
        if (message != null && qfcVar != null) {
            qfc qfcVar2 = message.reactions;
            if (qfcVar2 != null) {
                int size = qfcVar2.results.size();
                boolean z = false;
                for (int i = 0; i < size; i++) {
                    TLRPC.ReactionCount reactionCount = message.reactions.results.get(i);
                    int size2 = qfcVar.results.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        TLRPC.ReactionCount reactionCount2 = qfcVar.results.get(i2);
                        if (jd9.g(reactionCount.reaction, reactionCount2.reaction)) {
                            if (!z && qfcVar.min && reactionCount.chosen) {
                                reactionCount2.chosen = true;
                                z = true;
                            }
                            reactionCount2.lastDrawnPosition = reactionCount.lastDrawnPosition;
                        }
                    }
                    if (reactionCount.chosen) {
                        z = true;
                    }
                }
            }
            message.reactions = qfcVar;
            message.flags |= 1048576;
        }
    }

    public static CharSequence v2() {
        if (A3 == null) {
            A3 = new SpannableStringBuilder("g");
            so2 so2Var = new so2(2131232175, 0);
            so2Var.L = 0.7f;
            so2Var.M = 0.7f;
            A3.setSpan(so2Var, 0, 1, 33);
        }
        return A3;
    }

    public static boolean v4(TLRPC.Message message) {
        if ((s1(message) instanceof TLRPC.TL_messageMediaWebPage) && s1(message).webpage != null) {
            return u4(s1(message).webpage.document);
        }
        if (s1(message) != null && u4(s1(message).document)) {
            return true;
        }
        return false;
    }

    public static StaticLayout v5(CharSequence charSequence, TextPaint textPaint, int i, float f, boolean z) {
        return u5(charSequence, textPaint, i, 1.0f, f, z, Layout.Alignment.ALIGN_NORMAL, false);
    }

    public static long w0(TLRPC.Message message) {
        cic cicVar = message.peer_id;
        if (cicVar != null) {
            return cicVar.channel_id;
        }
        return 0L;
    }

    public static CharSequence w6() {
        CharSequence[] charSequenceArr = z3;
        if (charSequenceArr == null) {
            charSequenceArr = new CharSequence[2];
            z3 = charSequenceArr;
        }
        if (charSequenceArr[0] == null) {
            charSequenceArr[0] = new SpannableStringBuilder("u");
            so2 so2Var = new so2(2131231984, 0);
            so2Var.K = 0.9f;
            so2Var.r = 0.0f;
            so2Var.s = nm.M(1.0f);
            ((SpannableStringBuilder) z3[0]).setSpan(so2Var, 0, 1, 33);
        }
        return z3[0];
    }

    public static boolean y(TLRPC.Document document) {
        String str;
        if (document != null && (str = document.mime_type) != null) {
            if ((j3(document) && (str.equalsIgnoreCase("image/png") || str.equalsIgnoreCase("image/jpg") || str.equalsIgnoreCase("image/jpeg"))) || (Build.VERSION.SDK_INT >= 26 && str.equalsIgnoreCase("image/heic"))) {
                for (int i = 0; i < document.attributes.size(); i++) {
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                        TLRPC.TL_documentAttributeImageSize tL_documentAttributeImageSize = (TLRPC.TL_documentAttributeImageSize) documentAttribute;
                        if (tL_documentAttributeImageSize.w >= 6000 || tL_documentAttributeImageSize.h >= 6000) {
                            return false;
                        }
                        return true;
                    }
                }
            } else {
                boolean z = y21.a;
            }
        }
        return false;
    }

    public static boolean y3(TLRPC.Message message) {
        if ((message.flags & 4) != 0 && message.fwd_from != null) {
            return true;
        }
        return false;
    }

    public static boolean y4(TLRPC.Message message) {
        if (message instanceof TLRPC.TL_message_secret) {
            if (((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || v4(message) || Y4(message)) && s1(message).ttl_seconds != 0) {
                return true;
            }
            return false;
        } else if (message instanceof TLRPC.TL_message) {
            if (((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || (s1(message) instanceof TLRPC.TL_messageMediaDocument)) && s1(message).ttl_seconds != 0) {
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    public static long z1(TLRPC.Message message) {
        cic cicVar;
        if (message == null || (cicVar = message.saved_peer_id) == null) {
            return 0L;
        }
        long j = cicVar.chat_id;
        if (j == 0) {
            j = cicVar.channel_id;
            if (j == 0) {
                return cicVar.user_id;
            }
        }
        return -j;
    }

    public static boolean z3(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        int size = document.attributes.size();
        for (int i = 0; i < size; i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                return ((TLRPC.TL_documentAttributeCustomEmoji) documentAttribute).free;
            }
        }
        return false;
    }

    public final int A0() {
        if (y2()) {
            return nm.M(52.0f);
        }
        return 0;
    }

    public final boolean A2() {
        TLRPC.MessageMedia messageMedia = this.k.media;
        if (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || messageMedia.extended_media.isEmpty() || !(this.k.media.extended_media.get(0) instanceof gfc)) {
            return false;
        }
        return true;
    }

    public final boolean A3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.A3():boolean");
    }

    public final boolean A4() {
        TLRPC.Message message = this.k;
        if (message.send_state == 1 && message.id < 0) {
            return true;
        }
        return false;
    }

    public final boolean A5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.A5():boolean");
    }

    public final boolean B() {
        if (O2(true)) {
            return true;
        }
        TLRPC.Document I0 = I0();
        if (I0 != null && !(I0 instanceof TLRPC.TL_documentEncrypted)) {
            if (fna.w0) {
                return true;
            }
            for (int i = 0; i < I0.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    return documentAttribute.supports_streaming;
                }
            }
            if (fna.x0 && "video/x-matroska".equals(I0.mime_type)) {
                return true;
            }
        }
        return false;
    }

    public final int B0() {
        if (fna.B0 && !b4() && c3()) {
            return nm.M(3.0f);
        }
        return 0;
    }

    public final java.lang.String B1(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.B1(boolean):java.lang.String");
    }

    public final boolean B2() {
        ArrayList arrayList = this.b2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean B3() {
        TLRPC.Message message = this.k;
        if (message == null) {
            return false;
        }
        cic cicVar = message.peer_id;
        tub tubVar = null;
        if (cicVar != null) {
            long j = cicVar.channel_id;
            if (j != 0) {
                tubVar = x0(null, null, j);
            }
        }
        if (!(this.k.from_id instanceof pic) || !pe2.T(tubVar) || !tubVar.megagroup) {
            return false;
        }
        return true;
    }

    public final boolean B4() {
        int i;
        tub O0;
        Boolean bool = this.u2;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.k != null && (((i = this.D) == 1 || i == 3 || i == 9 || i == 8 || i == 5) && !this.B0 && !this.k2 && !b4())) {
            TLRPC.Message message = this.k;
            if (message.send_state == 0) {
                if (!message.restriction_reason.isEmpty()) {
                    for (int i2 = 0; i2 < this.k.restriction_reason.size(); i2++) {
                        wlc wlcVar = this.k.restriction_reason.get(i2);
                        if ("sensitive".equals(wlcVar.reason)) {
                            if (!"all".equals(wlcVar.platform)) {
                                if ("android".equals(wlcVar.platform) || "android-ios".equals(wlcVar.platform) || "ios-android".equals(wlcVar.platform)) {
                                    a.t();
                                    if (!y21.a()) {
                                    }
                                }
                                if ("android-all".equals(wlcVar.platform)) {
                                }
                            }
                            this.u2 = Boolean.TRUE;
                            return true;
                        }
                    }
                }
                if (E0(this.k) < 0 && (O0 = gj7.w1(this.K1).O0(Long.valueOf(-E0(this.k)))) != null && O0.restriction_reason != null) {
                    for (int i3 = 0; i3 < O0.restriction_reason.size(); i3++) {
                        wlc wlcVar2 = O0.restriction_reason.get(i3);
                        if ("sensitive".equals(wlcVar2.reason)) {
                            if (!"all".equals(wlcVar2.platform)) {
                                if ("android".equals(wlcVar2.platform) || "android-ios".equals(wlcVar2.platform) || "ios-android".equals(wlcVar2.platform)) {
                                    a.t();
                                    if (!y21.a()) {
                                    }
                                }
                                if ("android-all".equals(wlcVar2.platform)) {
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

    public final boolean B5() {
        if (!this.k2) {
            if (!A2()) {
                TLRPC.Message message = this.k;
                if (message instanceof TLRPC.TL_message_secret) {
                    int max = Math.max(message.ttl, s1(message).ttl_seconds);
                    if (max > 0) {
                        if ((((s1(this.k) instanceof TLRPC.TL_messageMediaPhoto) || Y4(this.k) || G3(this.k)) && max <= 60) || t4()) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                } else if ((message instanceof TLRPC.TL_message) && s1(message) != null && s1(this.k).ttl_seconds != 0) {
                    if ((s1(this.k) instanceof TLRPC.TL_messageMediaPhoto) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument)) {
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

    public final boolean C() {
        if (this.k != null && !this.Q2 && !this.M2 && g5()) {
            TLRPC.Message message = this.k;
            if (message.voiceTranscriptionFinal && !TextUtils.isEmpty(message.voiceTranscription)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean C2() {
        TLRPC.Message message;
        if (!this.G0 && !this.k2 && (message = this.k) != null) {
            if (!this.O2) {
                TLRPC.ReplyMarkup replyMarkup = message.reply_markup;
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

    public final boolean C3() {
        TLRPC.Message message = this.k;
        if ((message.from_id instanceof tic) && !message.post) {
            return true;
        }
        return false;
    }

    public final boolean C4() {
        TLRPC.Message message = this.k;
        if (message.send_state != 0 && message.id <= 0) {
            return false;
        }
        return true;
    }

    public boolean C5() {
        hfc hfcVar;
        if (this.D != 23 || t3()) {
            if (E0(this.k) != 489000) {
                boolean z = this.o2;
                TLRPC.Message message = this.k;
                int i = this.K1;
                if (z) {
                    if (message != null && message.fwd_from != null) {
                        long e = b6f.h(i).e();
                        long Y1 = Y1(e, this.k);
                        long n = fj3.n(this.k.fwd_from.saved_from_peer);
                        if (n >= 0) {
                            n = fj3.n(this.k.fwd_from.from_id);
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
                } else if (((message.flags & 4) != 0 || (r1(this) instanceof TLRPC.TL_messageMediaPaidMedia)) && (hfcVar = this.k.fwd_from) != null && !hfcVar.imported) {
                    cic cicVar = hfcVar.saved_from_peer;
                    if (cicVar != null) {
                        cic cicVar2 = hfcVar.from_id;
                        if ((cicVar2 instanceof pic) && cicVar.channel_id == cicVar2.channel_id) {
                            return false;
                        }
                    }
                    if (b6f.h(i).e() != E0(this.k)) {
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

    public final boolean D() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaPoll)) {
            return false;
        }
        return E((TLRPC.TL_messageMediaPoll) s1);
    }

    public final long D0() {
        return E0(this.k);
    }

    public final String D1(boolean z) {
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            for (int i = 0; i < L0.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = L0.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    if (documentAttribute.voice) {
                        if (!z) {
                            return null;
                        }
                        return ki6.s(this.k.date, true);
                    }
                    String str = documentAttribute.title;
                    if (str != null && str.length() != 0) {
                        return str;
                    }
                    String D = og4.D(L0);
                    if (TextUtils.isEmpty(D) && z) {
                        return ki6.M0(2131753853, null);
                    }
                    return D;
                } else if ((documentAttribute instanceof TLRPC.TL_documentAttributeVideo) && documentAttribute.round_message) {
                    boolean n4 = n4(this.k);
                    TLRPC.Message message = this.k;
                    if (n4) {
                        StringBuilder sb = new StringBuilder("/");
                        String O1 = O1(message);
                        if (O1 == null) {
                            p99 c = q99.f(this.K1).c(N1(this.k));
                            if (c != null) {
                                O1 = c.b;
                            } else {
                                O1 = "";
                            }
                        }
                        sb.append(O1);
                        return ki6.a0(null, null, 2131752669, sb.toString());
                    }
                    return ki6.s(message.date, true);
                }
            }
            String D2 = og4.D(L0);
            if (!TextUtils.isEmpty(D2)) {
                return D2;
            }
        }
        return ki6.M0(2131753853, null);
    }

    public final boolean D2() {
        TLRPC.MessageMedia messageMedia;
        if ((!this.k2 && (((messageMedia = this.k.media) != null && messageMedia.spoiler) || B5())) || K3()) {
            return true;
        }
        return false;
    }

    public final boolean D3() {
        return G3(this.k);
    }

    public final boolean D4() {
        if (this.R0 != null) {
            return true;
        }
        return false;
    }

    public boolean D5() {
        TLRPC.Message message;
        hfc hfcVar;
        if (!this.k2 && !this.X2 && E0(this.k) != 489000) {
            boolean z = this.o2;
            int i = this.K1;
            if (z) {
                long j = b6f.h(i).n;
                long Y1 = Y1(j, this.k);
                if (Y1 != j && Y1 != 2666000 && (message = this.k) != null && (hfcVar = message.fwd_from) != null) {
                    if (hfcVar.from_id != null || hfcVar.saved_from_id != null) {
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (this.D != 27 && !D4() && !this.D2 && !this.t1 && !this.r1 && this.T == 0) {
                if (this.q2 != 2) {
                    TLRPC.Message message2 = this.k;
                    if (!message2.noforwards) {
                        if (message2.fwd_from != null && !b4()) {
                            TLRPC.Message message3 = this.k;
                            if (message3.fwd_from.saved_from_peer != null && E0(message3) == b6f.h(i).e()) {
                                return true;
                            }
                        }
                        int i2 = this.D;
                        if (i2 != 13 && i2 != 15 && i2 != 19) {
                            hfc hfcVar2 = this.k.fwd_from;
                            if (hfcVar2 == null || !(hfcVar2.from_id instanceof pic) || b4()) {
                                if (C3()) {
                                    qzc b2 = gj7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
                                    if (b2 == null || !b2.bot || (!"reviews_bot".equals(n6f.p(b2)) && !"ReviewInsightsBot".equals(n6f.p(b2)))) {
                                        if (!(s1(this.k) instanceof TLRPC.TL_messageMediaEmpty) && s1(this.k) != null) {
                                            if (!(s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) || (s1(this.k).webpage instanceof k2d)) {
                                                if (b2 == null || !b2.bot || z2()) {
                                                    if (!a4()) {
                                                        if (!(s1(this.k) instanceof TLRPC.TL_messageMediaGame)) {
                                                            if ((!(s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) || z2()) && !(s1(this.k) instanceof TLRPC.TL_messageMediaWebPage)) {
                                                                cic cicVar = this.k.peer_id;
                                                                tub tubVar = null;
                                                                if (cicVar != null) {
                                                                    long j2 = cicVar.channel_id;
                                                                    if (j2 != 0) {
                                                                        tubVar = x0(null, null, j2);
                                                                    }
                                                                }
                                                                if (pe2.T(tubVar) && tubVar.megagroup && pe2.t0(tubVar) && !(s1(this.k) instanceof TLRPC.TL_messageMediaContact) && !(s1(this.k) instanceof TLRPC.TL_messageMediaGeo)) {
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
                                TLRPC.Message message4 = this.k;
                                if ((message4.from_id instanceof pic) || message4.post) {
                                    if (!(s1(message4) instanceof TLRPC.TL_messageMediaWebPage) || b4()) {
                                        if (!M4()) {
                                            TLRPC.Message message5 = this.k;
                                            if (message5.peer_id.channel_id != 0) {
                                                if (message5.via_bot_id != 0 || message5.reply_to != null) {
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

    public final Long E1() {
        qfc qfcVar;
        ArrayList<tfc> arrayList;
        TLRPC.Message message = this.k;
        if (message == null || (qfcVar = message.reactions) == null || (arrayList = qfcVar.top_reactors) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            tfc tfcVar = arrayList.get(i);
            i++;
            tfc tfcVar2 = tfcVar;
            if (tfcVar2 != null && tfcVar2.my) {
                if (tfcVar2.anonymous) {
                    return 2666000L;
                }
                cic cicVar = tfcVar2.peer_id;
                if (cicVar != null) {
                    return Long.valueOf(fj3.n(cicVar));
                }
            }
        }
        return null;
    }

    public final boolean E2() {
        TLRPC.Message message = this.k;
        if (message != null && message.entities != null) {
            for (int i = 0; i < this.k.entities.size(); i++) {
                if (!(this.k.entities.get(i) instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean E4() {
        TLRPC.Message message = this.k;
        if (message != null) {
            ibc ibcVar = message.action;
            if ((ibcVar instanceof cec) || (ibcVar instanceof gec)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean E5() {
        long E0 = E0(this.k);
        int i = this.K1;
        if (pe2.o0(i, E0) && d1() != b6f.h(i).e() && !b4()) {
            return true;
        }
        return false;
    }

    public final boolean F() {
        int i;
        if (this.k.action == null) {
            if (!H2()) {
                xa7 xa7Var = this.C;
                if (xa7Var == null || xa7Var.k.replies == null) {
                    TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
                    if (messageReplyHeader != null) {
                        i = messageReplyHeader.reply_to_top_id;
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
        if (!g3()) {
            return null;
        }
        TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) s1(this.k);
        if (TextUtils.isEmpty(tL_messageMediaDice.emoticon)) {
            return "🎲";
        }
        return tL_messageMediaDice.emoticon.replace("️", "");
    }

    public final int F1() {
        int i;
        int M;
        int i2;
        if (this.t1 && (i2 = this.e2) > 0) {
            return i2;
        }
        if (nm.S1()) {
            if (this.D == 36) {
                Point point = nm.q;
                i = point.x;
                if (!nm.E) {
                    if (!nm.R1() || i > point.y) {
                        M = nm.o1(i, 0, 0);
                    } else {
                        return i;
                    }
                } else {
                    return i;
                }
            } else {
                return nm.S0();
            }
        } else {
            Point point2 = nm.q;
            i = point2.x;
            if (i > point2.y) {
                M = nm.M(50.0f);
            } else {
                return i;
            }
        }
        return i - M;
    }

    public final boolean F2(id9 id9Var) {
        if (G2() && id9Var != null) {
            for (int i = 0; i < this.k.reactions.results.size(); i++) {
                if (id9Var.f(this.k.reactions.results.get(i).reaction)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean F4() {
        int i = this.D;
        if (i != 1000) {
            if (i != 13) {
                return false;
            }
            return true;
        }
        TLRPC.Document L0 = L0();
        if (!G4(L0) && !a5(L0)) {
            return false;
        }
        return true;
    }

    public final int G0() {
        if (s1(this.k) instanceof TLRPC.TL_messageMediaDice) {
            return ((TLRPC.TL_messageMediaDice) s1(this.k)).value;
        }
        return -1;
    }

    public final boolean G2() {
        qfc qfcVar = this.k.reactions;
        if (qfcVar != null && !qfcVar.results.isEmpty()) {
            return true;
        }
        return false;
    }

    public final hd7 G5() {
        TLRPC.Message message;
        xa7 xa7Var = this.C;
        if (xa7Var != null && (message = xa7Var.k) != null) {
            gsc gscVar = message.suggested_post;
            if (gscVar != null) {
                return hd7.b(gscVar);
            }
            ibc ibcVar = message.action;
            if (ibcVar instanceof tec) {
                tec tecVar = (tec) ibcVar;
                return new hd7(uk.m(tecVar.price), tecVar.schedule_date);
            }
        }
        return null;
    }

    public final void H() {
        nn[] nnVarArr;
        int i;
        this.n = null;
        this.o = null;
        if (this.P1 == 1 && !(s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && !(s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) && ((s1(this.k) instanceof TLRPC.TL_messageMediaEmpty) || s1(this.k) == null)) {
            TLRPC.Message message = this.k;
            if (message.grouped_id == 0) {
                boolean isEmpty = message.entities.isEmpty();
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
                    if (TextUtils.isEmpty(this.u) || f14.k.contains(str.toString())) {
                        this.n = sy6.e0(i2).W(str);
                    }
                } else if (this.k.entities.size() == 1 && (this.k.entities.get(0) instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                    try {
                        Long valueOf = Long.valueOf(((TLRPC.TL_messageEntityCustomEmoji) this.k.entities.get(0)).document_id);
                        this.o = valueOf;
                        TLRPC.Document e = cn.e(i2, valueOf.longValue());
                        this.n = e;
                        if (e == null) {
                            CharSequence charSequence2 = this.v;
                            if ((charSequence2 instanceof Spanned) && (nnVarArr = (nn[]) ((Spanned) charSequence2).getSpans(0, charSequence2.length(), nn.class)) != null && nnVarArr.length == 1) {
                                this.n = nnVarArr[0].document;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        if (this.n == null && this.o == null) {
            o0(null);
        } else if (F4()) {
            this.D = 13;
        } else if (U2()) {
            this.D = 15;
        } else {
            this.D = 1000;
        }
    }

    public defpackage.ylc H0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.H0():ylc");
    }

    public final boolean H2() {
        vfc vfcVar = this.k.replies;
        if (vfcVar != null && vfcVar.replies > 0) {
            return true;
        }
        return false;
    }

    public final boolean H3() {
        if (this.D == 26) {
            return true;
        }
        return false;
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
        if (valueOf != null && valueOf.intValue() >= 1 && this.k != null && !E2()) {
            CharSequence charSequence = this.v;
            kz3[] kz3VarArr = (kz3[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), kz3.class);
            CharSequence charSequence2 = this.v;
            nn[] nnVarArr = (nn[]) ((Spannable) charSequence2).getSpans(0, charSequence2.length(), nn.class);
            int intValue = valueOf.intValue();
            if (kz3VarArr == null) {
                length = 0;
            } else {
                length = kz3VarArr.length;
            }
            if (nnVarArr == null) {
                length2 = 0;
            } else {
                length2 = nnVarArr.length;
            }
            this.P1 = Math.max(intValue, length + length2);
            if (nnVarArr == null) {
                length3 = 0;
            } else {
                length3 = nnVarArr.length;
            }
            this.R1 = length3;
            this.Q1 = 0;
            if (nnVarArr != null) {
                for (nn nnVar : nnVarArr) {
                    if (!nnVar.standard) {
                        this.Q1++;
                    }
                }
            }
            int i2 = this.P1;
            if (kz3VarArr == null) {
                length4 = 0;
            } else {
                length4 = kz3VarArr.length;
            }
            int i3 = i2 - length4;
            if (nnVarArr == null) {
                length5 = 0;
            } else {
                length5 = nnVarArr.length;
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
                        TextPaint[] textPaintArr = aje.s2;
                        if (z2) {
                            textPaint = textPaintArr[0];
                        } else {
                            textPaint = textPaintArr[2];
                        }
                        i5 = 1;
                        break;
                    case 3:
                        TextPaint[] textPaintArr2 = aje.s2;
                        if (z2) {
                            textPaint = textPaintArr2[1];
                        } else {
                            textPaint = textPaintArr2[3];
                        }
                        i5 = 1;
                        break;
                    case 4:
                        TextPaint[] textPaintArr3 = aje.s2;
                        if (z2) {
                            textPaint = textPaintArr3[2];
                        } else {
                            textPaint = textPaintArr3[4];
                        }
                        i5 = 1;
                        break;
                    case 5:
                        TextPaint[] textPaintArr4 = aje.s2;
                        if (z2) {
                            textPaint = textPaintArr4[3];
                            break;
                        } else {
                            textPaint = textPaintArr4[5];
                            break;
                        }
                    case 6:
                        TextPaint[] textPaintArr5 = aje.s2;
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
                        textPaint = aje.s2[5];
                        i5 = i;
                        break;
                }
                int textSize = (int) (textPaint.getTextSize() + nm.M(4.0f));
                if (kz3VarArr != null && kz3VarArr.length > 0) {
                    for (kz3 kz3Var : kz3VarArr) {
                        kz3Var.a = textPaint.getFontMetricsInt();
                        kz3Var.c = textSize;
                    }
                }
                if (nnVarArr != null && nnVarArr.length > 0) {
                    for (int i6 = 0; i6 < nnVarArr.length; i6++) {
                        nnVarArr[i6].replaceFontMetrics(textPaint.getFontMetricsInt(), textSize, i5);
                        nnVarArr[i6].full = true;
                    }
                    return;
                }
                return;
            } else if (nnVarArr != null && nnVarArr.length > 0) {
                for (int i7 = 0; i7 < nnVarArr.length; i7++) {
                    nnVarArr[i7].replaceFontMetrics(aje.i2.getFontMetricsInt(), (int) (aje.i2.getTextSize() + nm.M(4.0f)), -1);
                    nnVarArr[i7].full = false;
                }
                return;
            } else {
                return;
            }
        }
        CharSequence charSequence3 = this.v;
        nn[] nnVarArr2 = (nn[]) ((Spannable) charSequence3).getSpans(0, charSequence3.length(), nn.class);
        if (nnVarArr2 != null && nnVarArr2.length > 0) {
            this.R1 = nnVarArr2.length;
            for (int i8 = 0; i8 < nnVarArr2.length; i8++) {
                nnVarArr2[i8].replaceFontMetrics(aje.i2.getFontMetricsInt(), (int) (aje.i2.getTextSize() + nm.M(4.0f)), -1);
                nnVarArr2[i8].full = false;
            }
            return;
        }
        this.R1 = 0;
    }

    public final TLRPC.Document I0() {
        bcf bcfVar;
        TLRPC.Document document = this.n;
        if (document != null) {
            return document;
        }
        if (O2(true) && (bcfVar = this.o3) != null) {
            return bcfVar.g;
        }
        return J0(this.k);
    }

    public final long I1() {
        if (this.D != 17) {
            return 0L;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaPoll)) {
            return 0L;
        }
        return ((TLRPC.TL_messageMediaPoll) s1).poll.id;
    }

    public final boolean I2() {
        TLRPC.MessageMedia messageMedia = this.k.media;
        if (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || messageMedia.extended_media.isEmpty() || !(this.k.media.extended_media.get(0) instanceof ffc)) {
            return false;
        }
        return true;
    }

    public final boolean I3() {
        if (!H3() && !J3()) {
            return false;
        }
        return true;
    }

    public final boolean J() {
        CharSequence charSequence;
        qzc qzcVar;
        TextPaint textPaint;
        int[] iArr;
        int F1;
        float f;
        int M;
        int i = this.D;
        if ((i == 0 || i == 19 || i == 36) && this.k.peer_id != null && (charSequence = this.v) != null && (charSequence.length() != 0 || this.Z1)) {
            if (this.S1) {
                if (nm.S1() && this.T != 0) {
                    F1 = nm.M(530.0f);
                } else {
                    F1 = F1();
                }
                TextPaint textPaint2 = aje.i2;
                if (textPaint2 != null) {
                    f = textPaint2.getTextSize();
                } else {
                    f = 0.0f;
                }
                if (this.D == 36) {
                    M = 0;
                } else {
                    M = nm.M(52.0f);
                }
                if (Math.abs(this.T1 - F1) > M || this.U1 != nm.p || this.X1 != f || this.V1 != fna.B0 || this.W1 != A0()) {
                    this.S1 = false;
                }
            }
            if (!this.S1) {
                this.S1 = true;
                if (C3()) {
                    qzcVar = gj7.w1(this.K1).b2(Long.valueOf(this.k.from_id.user_id));
                } else {
                    qzcVar = null;
                }
                if (s1(this.k) instanceof TLRPC.TL_messageMediaGame) {
                    textPaint = aje.r2;
                } else {
                    textPaint = aje.i2;
                }
                if (i()) {
                    iArr = new int[1];
                } else {
                    iArr = null;
                }
                CharSequence m = nz3.m(this.v, textPaint.getFontMetricsInt(), false, iArr, 0);
                this.v = m;
                Spannable O5 = O5(m, textPaint.getFontMetricsInt());
                this.v = O5;
                if (iArr != null && iArr[0] > 1) {
                    R5(O5, iArr);
                }
                I(iArr);
                H();
                a6();
                o0(qzcVar);
                if (this.z != null) {
                    this.z = null;
                    l0();
                }
                return true;
            }
        }
        return false;
    }

    public final boolean J3() {
        if (this.D == 28) {
            return true;
        }
        return false;
    }

    public final boolean J4() {
        if (this.l != null) {
            return true;
        }
        return false;
    }

    public final void K() {
        L(true);
    }

    public final boolean K2() {
        int i;
        if (h1() != 0) {
            ArrayList arrayList = this.p0;
            if ((arrayList != null && !arrayList.isEmpty()) || (i = this.D) == 3 || i == 1 || V3() || h3()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean K3() {
        if (B4() && !gj7.w1(this.K1).n5()) {
            return true;
        }
        return false;
    }

    public final boolean K4() {
        TLRPC.Message message = this.k;
        if (message != null && (message.media instanceof TLRPC.TL_messageMediaStory)) {
            return true;
        }
        return false;
    }

    public final void L(boolean z) {
        int i;
        bcf bcfVar;
        File P;
        boolean z2;
        this.y0 = false;
        this.z0 = false;
        int i2 = this.D;
        int i3 = this.K1;
        if (i2 == 20) {
            gfc gfcVar = (gfc) this.k.media.extended_media.get(0);
            if (gfcVar.thumb != null) {
                og4.I(i3);
                File M = og4.M(gfcVar.thumb, null, z, true);
                if (!this.z0) {
                    if (!bh4.e(M) && !(gfcVar.thumb instanceof TLRPC.TL_photoStrippedSize)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    this.z0 = z2;
                }
            }
        } else if (i2 == 1 && og4.y(this.p0, nm.b1(true), false, null, false) != null) {
            og4.I(i3);
            File P2 = og4.P(this.k, false, z);
            if (B5()) {
                this.z0 = bh4.e(new File(P2.getAbsolutePath() + ".enc"));
            }
            if (!this.z0) {
                this.z0 = bh4.e(P2);
            }
        }
        if ((!this.z0 && this.D == 8) || (i = this.D) == 3 || i == 9 || i == 2 || i == 14 || i == 5) {
            String str = this.k.attachPath;
            if (str != null && str.length() > 0) {
                this.y0 = bh4.e(new File(this.k.attachPath));
            }
            if (!this.y0) {
                if (this.D == 3 && B5() && Q3() && L0() != null) {
                    og4.I(i3);
                    P = og4.M(L0(), null, true, z);
                } else {
                    og4.I(i3);
                    P = og4.P(this.k, false, z);
                }
                if ((this.D == 3 && B5()) || f5() || s4()) {
                    this.z0 = bh4.e(new File(P.getAbsolutePath() + ".enc"));
                }
                if (!this.z0) {
                    this.z0 = bh4.e(P);
                }
            }
        }
        if (!this.z0) {
            TLRPC.Document L0 = L0();
            if (L0 != null) {
                if ((s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && s1(this.k).webpage != null && "telegram_background".equals(s1(this.k).webpage.type)) {
                    og4.I(i3);
                    this.z0 = bh4.e(og4.M(L0, null, true, z));
                } else {
                    og4.I(i3);
                    this.z0 = bh4.e(og4.M(L0, null, false, z));
                }
            } else {
                int i4 = this.D;
                if (i4 == 0) {
                    TLRPC.PhotoSize y = og4.y(this.p0, nm.b1(false), false, null, false);
                    if (y != null) {
                        og4.I(i3);
                        this.z0 = bh4.e(og4.M(y, null, true, z));
                    } else {
                        return;
                    }
                } else if (i4 == 11) {
                    TLRPC.Photo photo = this.k.action.photo;
                    if (photo != null && !photo.video_sizes.isEmpty()) {
                        og4.I(i3);
                        this.z0 = bh4.e(og4.M(photo.video_sizes.get(0), null, true, z));
                    } else {
                        return;
                    }
                }
            }
        }
        t6(z);
        if (!this.z0 && Boolean.TRUE.equals(this.l3) && (bcfVar = this.o3) != null) {
            this.z0 = bcfVar.b();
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
            if ((arrayList != null && !arrayList.isEmpty()) || (i = this.D) == 3 || i == 1 || i == 14 || i == 9) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean L3() {
        hfc hfcVar = this.k.fwd_from;
        if (hfcVar != null && hfcVar.imported) {
            return true;
        }
        return false;
    }

    public final boolean L4() {
        if (this.D == 24 && !t3()) {
            return true;
        }
        return false;
    }

    public final boolean L5() {
        if (!f5() && I0() != null && uu9.i.contains(I0().mime_type) && I0().size < (gj7.w1(this.K1).r4.h1.f() << 1)) {
            for (int i = 0; i < I0().attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = I0().attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration < 5.0d) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String M0() {
        return og4.D(L0());
    }

    public final boolean M2() {
        xa7 xa7Var;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.Message message = this.k;
        if ((message == null || (messageReplyHeader = message.reply_to) == null || !messageReplyHeader.forum_topic || messageReplyHeader.reply_to_msg_id != messageReplyHeader.reply_to_top_id) && (xa7Var = this.C) != null) {
            TLRPC.Message message2 = xa7Var.k;
            if (!(message2 instanceof TLRPC.TL_messageEmpty)) {
                ibc ibcVar = message2.action;
                if (!(ibcVar instanceof ycc) && !(ibcVar instanceof yec)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean M3() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaInvoice;
    }

    public final boolean M4() {
        if (this.g) {
            return true;
        }
        Boolean bool = this.h;
        if (bool != null) {
            return bool.booleanValue();
        }
        cic cicVar = this.k.peer_id;
        if (cicVar != null) {
            long j = cicVar.channel_id;
            if (j != 0) {
                tub x0 = x0(null, null, j);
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

    public final boolean N2() {
        return O2(true);
    }

    public final boolean N3() {
        j2d j2dVar;
        String str = null;
        if (!this.G0 && !this.O2 && (s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && (s1(this.k).webpage instanceof k2d)) {
            j2dVar = s1(this.k).webpage;
        } else {
            j2dVar = null;
        }
        if (j2dVar != null) {
            str = j2dVar.type;
        }
        if (j2dVar == null || !TextUtils.isEmpty(j2dVar.description) || !TextUtils.isEmpty(j2dVar.title)) {
            if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && !"telegram_bot".equals(str) && !"telegram_botinvite".equals(str) && !"telegram_user".equals(str) && !"telegram_channel".equals(str) && !"telegram_megagroup".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_chat".equals(str)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final void O(xa7 xa7Var) {
        ArrayList arrayList;
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.ReactionCount> arrayList2;
        qfc qfcVar;
        this.m1 = xa7Var.m1;
        TLRPC.Message message = this.k;
        message.premiumEffectWasPlayed = xa7Var.k.premiumEffectWasPlayed;
        this.R = xa7Var.R;
        this.Y1 = xa7Var.Y1;
        qfc qfcVar2 = message.reactions;
        int i = 0;
        if (qfcVar2 != null && (arrayList2 = qfcVar2.results) != null && !arrayList2.isEmpty() && (qfcVar = xa7Var.k.reactions) != null && qfcVar.results != null) {
            for (int i2 = 0; i2 < this.k.reactions.results.size(); i2++) {
                TLRPC.ReactionCount reactionCount = this.k.reactions.results.get(i2);
                for (int i3 = 0; i3 < xa7Var.k.reactions.results.size(); i3++) {
                    TLRPC.ReactionCount reactionCount2 = xa7Var.k.reactions.results.get(i3);
                    if (jd9.g(reactionCount.reaction, reactionCount2.reaction)) {
                        reactionCount.lastDrawnPosition = reactionCount2.lastDrawnPosition;
                    }
                }
            }
        }
        boolean z = xa7Var.N0;
        this.N0 = z;
        TLRPC.Message message2 = this.k;
        TLRPC.Message message3 = xa7Var.k;
        message2.replyStory = message3.replyStory;
        TLRPC.MessageMedia messageMedia2 = message2.media;
        if (messageMedia2 != null && (messageMedia = message3.media) != null) {
            messageMedia2.storyItem = messageMedia.storyItem;
        }
        if (z && (arrayList = this.C2) != null) {
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ta7) obj).y.clear();
            }
        }
    }

    public final boolean O2(boolean z) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.MessageMedia messageMedia2;
        ArrayList X;
        if (this.l3 == null) {
            try {
                TLRPC.Message message = this.k;
                boolean z2 = false;
                if (message != null && (messageMedia = message.media) != null && messageMedia.document != null && !messageMedia.alt_documents.isEmpty()) {
                    int i = this.K1;
                    TLRPC.Message message2 = this.k;
                    if (message2 != null) {
                        messageMedia2 = message2.media;
                    } else {
                        messageMedia2 = null;
                    }
                    if (!(messageMedia2 instanceof TLRPC.TL_messageMediaDocument)) {
                        int i2 = ccf.s0;
                        X = new ArrayList();
                    } else {
                        X = ccf.X(i, messageMedia2.document, messageMedia2.alt_documents, 0, z);
                    }
                    this.m3 = X;
                    if (X.size() > 1) {
                        z2 = true;
                    }
                    this.l3 = Boolean.valueOf(z2);
                    this.o3 = ccf.a0(this.m3);
                    this.p3 = ccf.b0(this.m3);
                    this.q3 = ccf.O(this.m3);
                } else {
                    this.l3 = Boolean.FALSE;
                    return false;
                }
            } catch (Exception e) {
                tg4.g(e, true);
                this.l3 = Boolean.FALSE;
            }
        }
        return this.l3.booleanValue();
    }

    public final boolean O3(long j) {
        vfc vfcVar = this.k.replies;
        if (vfcVar != null) {
            if (j == 0 || vfcVar.channel_id == j) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final Spannable O5(CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        return P5(charSequence, S0(), fontMetricsInt, false);
    }

    public final void P(int i, dsb dsbVar, ArrayList arrayList, HashMap hashMap, boolean z) {
        String str = this.W;
        if (((ArrayList) hashMap.get(str)) == null) {
            hashMap.put(str, new ArrayList());
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = ki6.u(dsbVar.date, false);
            tL_message.id = 0;
            tL_message.date = dsbVar.date;
            xa7 xa7Var = new xa7(i, tL_message, false, false);
            xa7Var.D = 10;
            xa7Var.U = ub2.b;
            xa7Var.l0 = true;
            if (z) {
                arrayList.add(0, xa7Var);
            } else {
                arrayList.add(xa7Var);
            }
        }
    }

    public final double P0() {
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        double d = this.k0;
        if (d > 0.0d) {
            return d;
        }
        TLRPC.Document L0 = L0();
        if (L0 == null && this.D == 23 && (storyItem = s1(this.k).storyItem) != null && (messageMedia = storyItem.media) != null) {
            L0 = messageMedia.document;
        }
        if (L0 == null) {
            return 0.0d;
        }
        int i = this.j0;
        if (i > 0) {
            return i;
        }
        for (int i2 = 0; i2 < L0.attributes.size(); i2++) {
            TLRPC.DocumentAttribute documentAttribute = L0.attributes.get(i2);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                double d2 = documentAttribute.duration;
                this.k0 = d2;
                return d2;
            } else if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                double d3 = documentAttribute.duration;
                this.k0 = d3;
                return d3;
            }
        }
        return this.j0;
    }

    public final kfc P1() {
        ArrayList<kfc> arrayList;
        qfc qfcVar = this.k.reactions;
        if (qfcVar != null && (arrayList = qfcVar.recent_reactions) != null && !arrayList.isEmpty()) {
            return this.k.reactions.recent_reactions.get(0);
        }
        return null;
    }

    public final boolean P2() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaPoll)) {
            return false;
        }
        return h5((TLRPC.TL_messageMediaPoll) s1);
    }

    public final boolean P3() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaGeoLive;
    }

    public final boolean P4() {
        if (this.D == 17 && (s1(this.k) instanceof TLRPC.TL_messageMediaToDo)) {
            return true;
        }
        return false;
    }

    public final void Q(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.Q(boolean):void");
    }

    public final cqb Q0() {
        TLRPC.Message message = this.k;
        if (message != null && (message.flags2 & 4) != 0) {
            return gj7.w1(this.K1).b1(this.k.effect);
        }
        return null;
    }

    public final int Q1() {
        TLRPC.Message message = this.k;
        int i = message.realId;
        if (i != 0) {
            return i;
        }
        return message.id;
    }

    public final boolean Q2() {
        if (R2() && S2(I0())) {
            return true;
        }
        return false;
    }

    public final boolean Q3() {
        TLRPC.MessageMedia r1 = r1(this);
        if (r1 != null && r1.live_photo) {
            return true;
        }
        return false;
    }

    public final void R() {
        if (this.p0 != null) {
            if ((fna.o() == 2 || A2()) && this.I1 == null) {
                try {
                    String str = "b";
                    if (t4()) {
                        str = "br";
                    }
                    int size = this.p0.size();
                    for (int i = 0; i < size; i++) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.p0.get(i);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            this.I1 = new BitmapDrawable(a.b.getResources(), xt5.B(str, photoSize.bytes));
                            return;
                        }
                    }
                } catch (Throwable th) {
                    tg4.g(th, true);
                }
            }
        }
    }

    public final long R0() {
        TLRPC.Message message = this.k;
        if (message != null && (message.flags2 & 4) != 0) {
            return message.effect;
        }
        return 0L;
    }

    public final int R1() {
        vfc vfcVar = this.k.replies;
        if (vfcVar != null) {
            return vfcVar.replies;
        }
        return 0;
    }

    public final boolean R2() {
        if (this.n == null && this.o == null) {
            return false;
        }
        return true;
    }

    public final boolean R4() {
        if (C() && !this.k.voiceTranscriptionExpanded) {
            return true;
        }
        return false;
    }

    public final void R5(Spannable spannable, int[] iArr) {
        int length;
        boolean z;
        CharSequence charSequence;
        if (vs8.B(spannable)) {
            Object[] objArr = (kz3[]) spannable.getSpans(0, spannable.length(), kz3.class);
            nn[] nnVarArr = (nn[]) spannable.getSpans(0, spannable.length(), nn.class);
            if (objArr != null) {
                int length2 = iArr[0] - objArr.length;
                if (nnVarArr == null) {
                    length = 0;
                } else {
                    length = nnVarArr.length;
                }
                if (length2 - length <= 0) {
                    for (int i = 0; i < objArr.length; i++) {
                        String str = objArr[i].d;
                        if (nz3.b(str)) {
                            z = true;
                            charSequence = str.subSequence(0, str.length() - 2);
                        } else {
                            z = false;
                            charSequence = str;
                        }
                        TLRPC.Document W = sy6.e0(this.K1).W(charSequence);
                        if (W != null) {
                            int spanStart = spannable.getSpanStart(objArr[i]);
                            int spanEnd = spannable.getSpanEnd(objArr[i]);
                            spannable.removeSpan(objArr[i]);
                            nn nnVar = new nn(W, objArr[i].a);
                            nnVar.standard = true;
                            nnVar.invert = z;
                            spannable.setSpan(nnVar, spanStart, spanEnd, 33);
                        }
                    }
                }
            }
        }
    }

    public final ArrayList S0() {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message = this.k;
        if (message != null) {
            boolean z = this.N2;
            boolean z2 = this.M2;
            if (z) {
                if (z2 && (tL_textWithEntities = message.translatedSummaryText) != null) {
                    return tL_textWithEntities.entities;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities2 = message.summaryText;
                if (tL_textWithEntities2 != null) {
                    return tL_textWithEntities2.entities;
                }
                return null;
            } else if (z2) {
                if (message.voiceTranscriptionOpen) {
                    TLRPC.TL_textWithEntities tL_textWithEntities3 = message.translatedVoiceTranscription;
                    if (tL_textWithEntities3 != null) {
                        return tL_textWithEntities3.entities;
                    }
                    return null;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities4 = message.translatedText;
                if (tL_textWithEntities4 != null) {
                    return tL_textWithEntities4.entities;
                }
                return null;
            } else {
                return message.entities;
            }
        }
        return null;
    }

    public final int S1() {
        TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
        if (messageReplyHeader != null) {
            return messageReplyHeader.reply_to_msg_id;
        }
        return 0;
    }

    public final boolean S3() {
        return T3(this.k, true);
    }

    public final boolean S4() {
        TLRPC.Message message = this.k;
        if (message != null && message.unread) {
            return true;
        }
        return false;
    }

    public final int T0() {
        if (p3(this.k)) {
            return T(this.k.id);
        }
        return 0;
    }

    public final CharSequence T1() {
        CharSequence charSequence;
        CharSequence charSequence2;
        boolean z;
        CharSequence I5;
        TLRPC.Message message = this.k;
        if (message == null) {
            return "";
        }
        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
        int i = this.K1;
        if (messageReplyHeader == null) {
            boolean y = fj3.y(E0(message));
            TLRPC.Message message2 = this.k;
            if (y) {
                I5 = H5(i, E0(message2));
                charSequence2 = I5;
                charSequence = null;
            } else {
                charSequence = H5(i, E0(message2));
                charSequence2 = null;
            }
        } else {
            if (messageReplyHeader.reply_from != null) {
                cic cicVar = messageReplyHeader.reply_to_peer_id;
                if (cicVar != null && fj3.n(cicVar) == E0(this.k)) {
                    z = false;
                } else {
                    z = true;
                }
                hfc hfcVar = this.k.reply_to.reply_from;
                cic cicVar2 = hfcVar.from_id;
                if (cicVar2 != null) {
                    if (cicVar2 instanceof tic) {
                        charSequence = I5(i, cicVar2, z);
                        charSequence2 = null;
                    } else {
                        I5 = I5(i, cicVar2, z);
                        charSequence2 = I5;
                        charSequence = null;
                    }
                } else {
                    cic cicVar3 = hfcVar.saved_from_peer;
                    if (cicVar3 != null) {
                        if (cicVar3 instanceof tic) {
                            charSequence = I5(i, cicVar3, z);
                        } else {
                            I5 = I5(i, cicVar3, z);
                            charSequence2 = I5;
                            charSequence = null;
                        }
                    } else if (!TextUtils.isEmpty(hfcVar.from_name)) {
                        if (z) {
                            charSequence = new SpannableStringBuilder(w6()).append((CharSequence) " ").append((CharSequence) this.k.reply_to.reply_from.from_name);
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
        cic cicVar4 = this.k.reply_to.reply_to_peer_id;
        if (cicVar4 != null && fj3.n(cicVar4) != E0(this.k)) {
            cic cicVar5 = this.k.reply_to.reply_to_peer_id;
            boolean z2 = cicVar5 instanceof tic;
            if (z2) {
                charSequence = I5(i, cicVar5, true);
            } else {
                charSequence2 = I5(i, cicVar5, !z2);
            }
        }
        xa7 xa7Var = this.C;
        if (xa7Var != null) {
            if (fj3.y(xa7Var.Z1())) {
                if (charSequence2 == null) {
                    charSequence2 = H5(i, this.C.Z1());
                }
            } else if (charSequence == null) {
                charSequence = H5(i, this.C.Z1());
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
            return ki6.M0(2131748418, null);
        }
    }

    public final boolean T2() {
        if (this.D == 19) {
            return true;
        }
        return false;
    }

    public final boolean T4() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaUnsupported;
    }

    public final CharSequence T5(String str, ArrayList arrayList, AbstractMap abstractMap, xo6 xo6Var) {
        qzc qzcVar;
        if (TextUtils.indexOf(str, "un2") >= 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
            for (int i = 0; i < arrayList.size(); i++) {
                if (abstractMap != null) {
                    qzcVar = (qzc) abstractMap.get(arrayList.get(i));
                } else if (xo6Var != null) {
                    qzcVar = (qzc) xo6Var.f(((Long) arrayList.get(i)).longValue());
                } else {
                    qzcVar = null;
                }
                if (qzcVar == null) {
                    qzcVar = gj7.w1(this.K1).b2((Long) arrayList.get(i));
                }
                if (qzcVar != null) {
                    String r = n6f.r(qzcVar);
                    int length = spannableStringBuilder.length();
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                    spannableStringBuilder.append((CharSequence) r);
                    spannableStringBuilder.setSpan(new i3f(String.valueOf(qzcVar.id)), length, r.length() + length, 33);
                }
            }
            return TextUtils.replace(str, new String[]{"un2"}, new CharSequence[]{spannableStringBuilder});
        }
        return str;
    }

    public final boolean U(xa7 xa7Var) {
        if (xa7Var == null || j1() != xa7Var.j1() || E0(this.k) != E0(xa7Var.k)) {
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
        TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
        if (messageReplyHeader != null) {
            if (z && (messageReplyHeader.flags & 2) > 0 && messageReplyHeader.reply_to_top_id == 0) {
                return 1;
            }
            return messageReplyHeader.reply_to_top_id;
        }
        return 0;
    }

    public final boolean U2() {
        int i = this.D;
        boolean z = false;
        if (i != 1000) {
            if (i != 15) {
                return false;
            }
            return true;
        }
        boolean B = fj3.B(E0(this.k));
        if (B && this.k.stickerVerified != 1) {
            return false;
        }
        if (this.o != null && this.n == null) {
            return true;
        }
        TLRPC.Document L0 = L0();
        if (this.n != null || !B || a4()) {
            z = true;
        }
        return V2(L0, z);
    }

    public final boolean U3() {
        TLRPC.Message message = this.k;
        if (message != null && s1(message) != null && !(s1(message) instanceof TLRPC.TL_messageMediaEmpty)) {
            return false;
        }
        return true;
    }

    public final boolean U4() {
        return Y4(this.k);
    }

    public final void U5() {
        this.b0 = 0.0f;
        this.i0 = 0;
        this.g0 = 0.0f;
    }

    public final g0c V0() {
        g0c g0cVar;
        ic4 b = ic4.b(this.K1);
        LongSparseArray longSparseArray = b.c;
        LongSparseArray longSparseArray2 = b.b;
        TLRPC.Message message = this.k;
        if (message != null && (g0cVar = message.factcheck) != null) {
            if (!g0cVar.need_check) {
                if (longSparseArray2.get(g0cVar.hash) == null) {
                    g0c g0cVar2 = this.k.factcheck;
                    longSparseArray2.put(g0cVar2.hash, g0cVar2);
                    g0c g0cVar3 = this.k.factcheck;
                    int i = b.a;
                    if (g0cVar3 != null) {
                        xl7 b0 = xl7.b0(i);
                        b0.a.b(new b04(b0, g0cVar3, (byte) 14));
                        if (!b.f) {
                            b.f = true;
                            xl7 b02 = xl7.b0(i);
                            b02.a.b(new lj7(b02, (byte) 9));
                        }
                    }
                }
                return this.k.factcheck;
            }
            long E0 = E0(message);
            int j1 = j1();
            long j = this.k.factcheck.hash;
            hc4 hc4Var = new hc4(E0, j1, j);
            if (j1 < 0) {
                return null;
            }
            g0c g0cVar4 = (g0c) longSparseArray2.get(j);
            if (g0cVar4 != null) {
                this.k.factcheck = g0cVar4;
                return g0cVar4;
            } else if (b.d.contains(hc4Var)) {
                return this.k.factcheck;
            } else {
                HashMap hashMap = (HashMap) longSparseArray.get(E0);
                if (hashMap == null) {
                    hashMap = new HashMap();
                    longSparseArray.put(E0, hashMap);
                }
                if (!hashMap.containsKey(hc4Var)) {
                    hashMap.put(hc4Var, new sh7(b, hc4Var, this, (byte) 18));
                    wy3 wy3Var = b.e;
                    nm.r(wy3Var);
                    nm.i3(wy3Var, 80L);
                }
                return this.k.factcheck;
            }
        }
        return null;
    }

    public final boolean V3() {
        if (X3(this.k) && !Y4(this.k) && !t4()) {
            return true;
        }
        return false;
    }

    public final boolean V4() {
        TLRPC.Photo photo;
        ibc ibcVar = this.k.action;
        if (ibcVar != null && (photo = ibcVar.photo) != null && !photo.video_sizes.isEmpty()) {
            return true;
        }
        return false;
    }

    public final String W0() {
        if (I0() != null) {
            return og4.t(null, I0());
        }
        return X0(this.k);
    }

    public final xx9 W1(int i) {
        h1d o2 = o2();
        xx9 xx9Var = null;
        if (o2 == null) {
            return null;
        }
        if (i <= 0) {
            i = 30;
        }
        if (this.h3 != o2 || this.i3 != i) {
            this.h3 = o2;
            this.i3 = i;
            TLRPC.TL_documentAttributeVideo V1 = V1(I0());
            if (V1 != null) {
                xx9Var = xx9.c(o2, V1.w, V1.h, i);
            }
            this.g3 = xx9Var;
        }
        return this.g3;
    }

    public final boolean W4() {
        ibc ibcVar = this.k.action;
        if (!(ibcVar instanceof odc) || !ibcVar.video) {
            if ((ibcVar instanceof gcc) && ibcVar.video) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean W5(defpackage.id9 r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.W5(id9, boolean):boolean");
    }

    public final long X1() {
        return Y1(b6f.h(this.K1).e(), this.k);
    }

    public final boolean X2() {
        int i = this.D;
        if (i != 13 && i != 15 && i != 19) {
            return false;
        }
        return true;
    }

    public final void X5() {
        this.k.unread = false;
    }

    public final boolean Y3() {
        if (s1(this.k) != null && Z3(L0())) {
            return true;
        }
        return false;
    }

    public final void Y5(long j) {
        qfc qfcVar;
        ArrayList<tfc> arrayList;
        boolean z;
        TLRPC.Message message = this.k;
        if (message != null && (qfcVar = message.reactions) != null && (arrayList = qfcVar.top_reactors) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                tfc tfcVar = arrayList.get(i);
                i++;
                tfc tfcVar2 = tfcVar;
                if (tfcVar2 != null && tfcVar2.my) {
                    if (j == 2666000) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tfcVar2.anonymous = z;
                    int i2 = tfcVar2.flags;
                    if (z) {
                        tfcVar2.flags = i2 & (-9);
                        tfcVar2.peer_id = null;
                    } else {
                        tfcVar2.flags = i2 | 8;
                        tfcVar2.peer_id = gj7.w1(this.K1).C1(j);
                    }
                }
            }
        }
    }

    public final String Z0() {
        if (L0() != null) {
            return og4.t(null, L0());
        }
        return X0(this.k);
    }

    public final long Z1() {
        cic cicVar;
        TLRPC.Message message = this.k;
        hfc hfcVar = message.fwd_from;
        if (hfcVar != null && (cicVar = hfcVar.saved_from_peer) != null) {
            long j = cicVar.user_id;
            if (j != 0) {
                cic cicVar2 = hfcVar.from_id;
                if (cicVar2 instanceof tic) {
                    return cicVar2.user_id;
                }
                return j;
            } else if (cicVar.channel_id != 0) {
                if (w4()) {
                    cic cicVar3 = this.k.fwd_from.from_id;
                    if (cicVar3 instanceof tic) {
                        return cicVar3.user_id;
                    }
                }
                hfc hfcVar2 = this.k.fwd_from;
                cic cicVar4 = hfcVar2.from_id;
                if (cicVar4 instanceof pic) {
                    return -cicVar4.channel_id;
                }
                if (cicVar4 instanceof ric) {
                    return -cicVar4.chat_id;
                }
                return -hfcVar2.saved_from_peer.channel_id;
            } else {
                long j2 = cicVar.chat_id;
                if (j2 != 0) {
                    cic cicVar5 = hfcVar.from_id;
                    if (cicVar5 instanceof tic) {
                        return cicVar5.user_id;
                    }
                    if (cicVar5 instanceof pic) {
                        return -cicVar5.channel_id;
                    }
                    if (cicVar5 instanceof ric) {
                        return -cicVar5.chat_id;
                    }
                    return -j2;
                }
            }
        } else {
            cic cicVar6 = message.from_id;
            if (cicVar6 instanceof tic) {
                return cicVar6.user_id;
            }
            if (cicVar6 instanceof pic) {
                return -cicVar6.channel_id;
            }
            if (cicVar6 instanceof ric) {
                return -cicVar6.chat_id;
            }
            if (message.post) {
                return message.peer_id.channel_id;
            }
        }
        return 0L;
    }

    public final boolean Z4() {
        if (I0() != null && b5(I0())) {
            return true;
        }
        return false;
    }

    public final void Z5(String str, boolean z) {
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
        TLRPC.MessageReplyHeader messageReplyHeader = this.k.reply_to;
        if (messageReplyHeader != null && !TextUtils.isEmpty(messageReplyHeader.quote_text)) {
            String lowerCase2 = this.k.reply_to.quote_text.trim().toLowerCase();
            if (lowerCase2.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
                w2(arrayList, split, true, z);
                return;
            }
            arrayList2.addAll(Arrays.asList(lowerCase2.split("[^\\p{L}#$]+")));
        }
        if (!TextUtils.isEmpty(this.k.message)) {
            String lowerCase3 = this.k.message.trim().toLowerCase();
            if (lowerCase3.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
                w2(arrayList, split, false, z);
                return;
            }
            arrayList2.addAll(Arrays.asList(lowerCase3.split("[^\\p{L}#$]+")));
        }
        if (I0() != null) {
            String lowerCase4 = og4.D(I0()).toLowerCase();
            if (lowerCase4.contains(lowerCase) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
            }
            arrayList2.addAll(Arrays.asList(lowerCase4.split("[^\\p{L}#$]+")));
        }
        if ((s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && (s1(this.k).webpage instanceof k2d)) {
            j2d j2dVar = s1(this.k).webpage;
            String str3 = j2dVar.title;
            if (str3 == null) {
                str3 = j2dVar.site_name;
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
        w2(arrayList, split, false, z);
    }

    public final Long a1() {
        hfc hfcVar;
        cic cicVar;
        TLRPC.Message message = this.k;
        if (message == null || (hfcVar = message.fwd_from) == null || (cicVar = hfcVar.from_id) == null) {
            return null;
        }
        return Long.valueOf(fj3.n(cicVar));
    }

    public final long a2() {
        bcf bcfVar = this.o3;
        if (bcfVar != null) {
            return bcfVar.g.size;
        }
        bcf bcfVar2 = this.p3;
        if (bcfVar2 != null) {
            return bcfVar2.g.size;
        }
        bcf bcfVar3 = this.q3;
        if (bcfVar3 != null) {
            return bcfVar3.g.size;
        }
        return u1(s1(this.k));
    }

    public final boolean a3() {
        qzc qzcVar;
        byte b = this.Y2;
        if (b == 0) {
            if (E0(this.k) > 0) {
                qzcVar = gj7.w1(this.K1).b2(Long.valueOf(E0(this.k)));
            } else {
                qzcVar = null;
            }
            if (qzcVar != null && qzcVar.bot) {
                b = 2;
            } else {
                b = 1;
            }
            this.Y2 = b;
        }
        if (b == 2) {
            return true;
        }
        return false;
    }

    public boolean a4() {
        return this.k.out;
    }

    public final void a6() {
        int i;
        int i2;
        int i3 = this.D;
        this.D = 1000;
        this.S = (byte) 0;
        boolean D4 = D4();
        int i4 = this.K1;
        if (D4) {
            this.D = 0;
        } else {
            int i5 = 1;
            if (this.h1) {
                this.U = ub2.a;
                this.D = 27;
                this.i1 = gj7.w1(i4).d4.getBoolean("c" + E0(this.k) + "_rec", true);
            } else {
                TLRPC.Message message = this.k;
                if (!(message instanceof TLRPC.TL_message) && !(message instanceof TLRPC.TL_messageForwarded_old2)) {
                    dsb dsbVar = this.L1;
                    if (dsbVar != null) {
                        esb esbVar = dsbVar.action;
                        if (esbVar instanceof vsb) {
                            vsb vsbVar = (vsb) esbVar;
                            this.U = ub2.b;
                            s1d s1dVar = vsbVar.new_value;
                            if ((s1dVar instanceof x1d) && s1dVar.id == 0 && s1dVar.settings == null) {
                                this.D = 10;
                            } else {
                                this.D = 22;
                                ArrayList arrayList = new ArrayList();
                                this.p0 = arrayList;
                                TLRPC.Document document = vsbVar.new_value.document;
                                if (document != null) {
                                    arrayList.addAll(document.thumbs);
                                    this.n0 = vsbVar.new_value.document;
                                }
                            }
                        }
                    }
                    if (message instanceof TLRPC.TL_messageService) {
                        ibc ibcVar = message.action;
                        if (!(ibcVar instanceof nbc) && !(ibcVar instanceof cdc) && !(ibcVar instanceof bdc)) {
                            if (ibcVar instanceof TLRPC.TL_messageActionSetSameChatWallPaper) {
                                this.U = ub2.b;
                                this.D = 10;
                            } else if (ibcVar instanceof ydc) {
                                this.U = ub2.b;
                                this.D = 22;
                                ydc ydcVar = (ydc) ibcVar;
                                ArrayList arrayList2 = new ArrayList();
                                this.p0 = arrayList2;
                                TLRPC.Document document2 = ydcVar.wallpaper.document;
                                if (document2 != null) {
                                    arrayList2.addAll(document2.thumbs);
                                    this.n0 = ydcVar.wallpaper.document;
                                }
                            } else if (ibcVar instanceof sec) {
                                this.U = ub2.b;
                                this.D = 21;
                                ArrayList arrayList3 = new ArrayList();
                                this.p0 = arrayList3;
                                arrayList3.addAll(this.k.action.photo.sizes);
                                this.n0 = this.k.action.photo;
                            } else if (ibcVar instanceof TLRPC.TL_messageActionLoginUnknownLocation) {
                                this.D = 0;
                            } else {
                                boolean z = ibcVar instanceof mcc;
                                if (z && ((mcc) ibcVar).boost_peer != null) {
                                    this.U = ub2.b;
                                    this.D = 25;
                                } else if (!(ibcVar instanceof ncc) && !z) {
                                    if (!(ibcVar instanceof occ) && !(ibcVar instanceof cec) && !(ibcVar instanceof sdc) && ((!(ibcVar instanceof gec) || !((gec) ibcVar).refunded) && !(ibcVar instanceof pcc))) {
                                        if (!(ibcVar instanceof ybc) && !(ibcVar instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                            if (ibcVar instanceof TLRPC.TL_messageEncryptedAction) {
                                                TLRPC.DecryptedMessageAction decryptedMessageAction = ibcVar.encryptedAction;
                                                if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                                                    this.U = ub2.y;
                                                    this.D = -1;
                                                } else {
                                                    this.U = ub2.b;
                                                    this.D = 10;
                                                }
                                            } else if (ibcVar instanceof ycc) {
                                                this.U = ub2.y;
                                                this.D = -1;
                                            } else if (!(ibcVar instanceof odc) && !(ibcVar instanceof gcc)) {
                                                if ((ibcVar instanceof wdc) && (((wdc) ibcVar).theme instanceof wwb)) {
                                                    this.D = 31;
                                                    this.U = ub2.b;
                                                } else if (l18.o(message)) {
                                                    this.D = 10;
                                                    this.U = ub2.b;
                                                } else {
                                                    ibc ibcVar2 = this.k.action;
                                                    if (!(ibcVar2 instanceof eec) && !(ibcVar2 instanceof dec)) {
                                                        if ((ibcVar2 instanceof mbc) && ((mbc) ibcVar2).community_id != 0) {
                                                            this.D = 37;
                                                            this.U = ub2.b;
                                                        } else if (ibcVar2 instanceof fec) {
                                                            this.D = 34;
                                                            this.U = ub2.b;
                                                        } else if (ibcVar2 instanceof rec) {
                                                            this.D = 32;
                                                            this.U = ub2.b;
                                                        } else if (ibcVar2 instanceof ddc) {
                                                            this.D = 35;
                                                            this.U = ub2.b;
                                                        } else {
                                                            this.U = ub2.b;
                                                            this.D = 10;
                                                        }
                                                    } else {
                                                        this.D = 33;
                                                        this.U = ub2.b;
                                                    }
                                                }
                                            } else {
                                                this.D = 16;
                                            }
                                        } else {
                                            this.U = ub2.b;
                                            this.D = 11;
                                        }
                                    } else {
                                        this.U = ub2.b;
                                        this.D = 30;
                                    }
                                } else {
                                    this.U = ub2.b;
                                    this.D = 18;
                                }
                            }
                        } else {
                            this.U = ub2.b;
                            this.D = 10;
                        }
                    }
                } else if (s1(message) instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.U = ub2.s;
                    this.D = 38;
                } else if (this.G0) {
                    this.D = 0;
                } else {
                    TLRPC.Message message2 = this.k;
                    if (message2.rich_message == null && !(s1(message2) instanceof TLRPC.TL_messageMediaWidget)) {
                        if (this.n == null && this.o == null) {
                            TLRPC.Message message3 = this.k;
                            if (message3.media instanceof TLRPC.TL_messageMediaPaidMedia) {
                                this.D = 29;
                            } else if (T3(message3, false) && !g3() && !D4() && this.P1 >= 1 && !this.O1 && this.k != null && !E2()) {
                                this.D = 19;
                            } else if (S3()) {
                                this.D = 0;
                                if (TextUtils.isEmpty(this.v) && this.T == 0) {
                                    this.v = "";
                                }
                            } else if (A2()) {
                                this.D = 20;
                            } else if (s1(this.k).ttl_seconds != 0 && ((s1(this.k).photo instanceof TLRPC.TL_photoEmpty) || (L0() instanceof TLRPC.TL_documentEmpty) || (((s1(this.k) instanceof TLRPC.TL_messageMediaDocument) && L0() == null) || this.I0))) {
                                this.U = ub2.b;
                                this.D = 10;
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaGiveaway) {
                                this.D = 26;
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaGiveawayResults) {
                                this.D = 28;
                            } else if (s1(this.k) instanceof TLRPC.TL_messageMediaDice) {
                                this.D = 15;
                                if (s1(this.k).document == null) {
                                    s1(this.k).document = new TLRPC.TL_document();
                                    s1(this.k).document.file_reference = new byte[0];
                                    s1(this.k).document.mime_type = "application/x-tgsdice";
                                    s1(this.k).document.dc_id = Integer.MIN_VALUE;
                                    s1(this.k).document.id = -2147483648L;
                                    TLRPC.TL_documentAttributeImageSize tL_documentAttributeImageSize = new TLRPC.TL_documentAttributeImageSize();
                                    tL_documentAttributeImageSize.w = 512;
                                    tL_documentAttributeImageSize.h = 512;
                                    s1(this.k).document.attributes.add(tL_documentAttributeImageSize);
                                }
                            } else {
                                boolean z2 = s1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
                                TLRPC.Message message4 = this.k;
                                if (z2) {
                                    if (Y4(message4)) {
                                        i5 = 3;
                                    }
                                    this.D = i5;
                                } else if (!(s1(message4) instanceof TLRPC.TL_messageMediaGeo) && !(s1(this.k) instanceof TLRPC.TL_messageMediaVenue) && !(s1(this.k) instanceof TLRPC.TL_messageMediaGeoLive)) {
                                    if (t4()) {
                                        this.D = 5;
                                    } else if (Y4(this.k)) {
                                        this.D = 3;
                                    } else if (e5(this.k)) {
                                        this.D = 2;
                                    } else if (V3()) {
                                        this.D = 14;
                                    } else if (s1(this.k) instanceof TLRPC.TL_messageMediaContact) {
                                        this.D = 12;
                                    } else if (!(s1(this.k) instanceof TLRPC.TL_messageMediaPoll) && !(s1(this.k) instanceof TLRPC.TL_messageMediaToDo)) {
                                        if (s1(this.k) instanceof TLRPC.TL_messageMediaUnsupported) {
                                            this.D = 0;
                                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaDocument) {
                                            TLRPC.Document L0 = L0();
                                            if (L0 != null && L0.mime_type != null) {
                                                if (F3(L0, K2())) {
                                                    this.D = 8;
                                                } else if (F4()) {
                                                    this.D = 13;
                                                } else if (U2()) {
                                                    this.D = 15;
                                                } else {
                                                    this.D = 9;
                                                }
                                            } else {
                                                this.D = 9;
                                            }
                                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaGame) {
                                            this.D = 0;
                                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                            this.D = 0;
                                        } else if (s1(this.k) instanceof TLRPC.TL_messageMediaStory) {
                                            if (s1(this.k).via_mention) {
                                                i = 24;
                                            } else {
                                                i = 23;
                                            }
                                            this.D = i;
                                            if (i == 24) {
                                                this.U = ub2.b;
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
                        } else if (F4()) {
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
            q6(gj7.w1(i4).d, gj7.w1(i4).b, null, null);
            s0(false);
        }
    }

    public final TLObject b1() {
        Long a1 = a1();
        if (a1 == null) {
            return null;
        }
        return gj7.w1(this.K1).f2(a1.longValue());
    }

    public final long b2() {
        mbd mbdVar;
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaDice) || (mbdVar = ((TLRPC.TL_messageMediaDice) s1).game_outcome) == null) {
            return 0L;
        }
        long j = mbdVar.ton_amount;
        if (j > 0) {
            return j;
        }
        return -mbdVar.stake_ton_amount;
    }

    public final boolean b3() {
        byte b = this.Z2;
        if (b == 0) {
            if (E0(this.k) < 0 && pe2.V(gj7.w1(this.K1).O0(Long.valueOf(-E0(this.k))))) {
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
        boolean z = true;
        if (this.u1) {
            return true;
        }
        Boolean bool = this.c3;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (q5(this.k) && !o5()) {
            this.c3 = Boolean.FALSE;
            return false;
        }
        long e = b6f.h(this.K1).e();
        if (!this.o2 && E0(this.k) != e) {
            cic cicVar = this.k.peer_id;
            tub tubVar = null;
            if (cicVar != null) {
                long j = cicVar.channel_id;
                if (j != 0) {
                    tubVar = x0(null, null, j);
                }
            }
            TLRPC.Message message = this.k;
            if (message.out) {
                cic cicVar2 = message.from_id;
                if ((cicVar2 instanceof tic) || ((cicVar2 instanceof pic) && !pe2.V(tubVar))) {
                    TLRPC.Message message2 = this.k;
                    if (!message2.post) {
                        hfc hfcVar = message2.fwd_from;
                        if (hfcVar == null) {
                            this.c3 = Boolean.TRUE;
                            return true;
                        }
                        cic cicVar3 = hfcVar.saved_from_peer;
                        if (cicVar3 != null && cicVar3.user_id != e) {
                            z = false;
                        }
                        this.c3 = Boolean.valueOf(z);
                        return z;
                    }
                }
            }
            this.c3 = Boolean.FALSE;
            return false;
        }
        hfc hfcVar2 = this.k.fwd_from;
        if (hfcVar2 != null) {
            cic cicVar4 = hfcVar2.from_id;
            if ((cicVar4 == null || cicVar4.user_id != e) && !hfcVar2.saved_out) {
                z = false;
            }
            this.c3 = Boolean.valueOf(z);
            return z;
        }
        this.c3 = Boolean.TRUE;
        return true;
    }

    public final boolean c(CharSequence charSequence, boolean z, boolean z2) {
        if (charSequence == null) {
            return false;
        }
        if (!this.G0 && !(s1(this.k) instanceof TLRPC.TL_messageMediaUnsupported)) {
            return b(charSequence, S0(), b4(), true, z, z2, 0);
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityItalic tL_messageEntityItalic = new TLRPC.TL_messageEntityItalic();
        tL_messageEntityItalic.offset = 0;
        tL_messageEntityItalic.length = charSequence.length();
        arrayList.add(tL_messageEntityItalic);
        return b(charSequence, arrayList, b4(), true, z, z2, 0);
    }

    public final String c1() {
        hfc hfcVar = this.k.fwd_from;
        if (hfcVar != null) {
            cic cicVar = hfcVar.from_id;
            boolean z = cicVar instanceof pic;
            int i = this.K1;
            if (z) {
                tub O0 = gj7.w1(i).O0(Long.valueOf(this.k.fwd_from.from_id.channel_id));
                if (O0 != null) {
                    return O0.title;
                }
                return null;
            } else if (cicVar instanceof ric) {
                tub O02 = gj7.w1(i).O0(Long.valueOf(this.k.fwd_from.from_id.chat_id));
                if (O02 != null) {
                    return O02.title;
                }
                return null;
            } else if (cicVar instanceof tic) {
                qzc b2 = gj7.w1(i).b2(Long.valueOf(this.k.fwd_from.from_id.user_id));
                if (b2 != null) {
                    return n6f.r(b2);
                }
                return null;
            } else {
                String str = hfcVar.from_name;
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
            ArrayList<TLRPC.DocumentAttribute> arrayList = L0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeSticker) {
                    return documentAttribute2.alt;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean c3() {
        if (!b3()) {
            if (!a3() || b4()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean c4() {
        TLRPC.Message message = this.k;
        if (message != null) {
            if (message.paid_suggested_post_stars || message.paid_suggested_post_ton) {
                int i = this.K1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (currentTime - this.k.date < gj7.w1(i).r4.h.g(TimeUnit.SECONDS)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean c5() {
        return e5(this.k);
    }

    public final boolean c6() {
        if (this.Y1) {
            if (this.D != 5 && !e5(this.k)) {
                if (!X2() || this.N1 == null) {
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

    public final long d1() {
        return G1(this.k.from_id);
    }

    public final String d2() {
        TLRPC.Document I0 = I0();
        if (I0 == null) {
            return null;
        }
        for (int i = 0; i < I0.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji)) {
                String str = documentAttribute.alt;
                if (str != null && str.length() > 0) {
                    return documentAttribute.alt;
                }
                return null;
            }
        }
        return null;
    }

    public final boolean d4() {
        return e4(this.k);
    }

    public final boolean d6() {
        if (this.k2) {
            return false;
        }
        return true;
    }

    public final j2d e2() {
        if (!L4()) {
            return null;
        }
        k2d k2dVar = this.j3;
        if (k2dVar != null) {
            return k2dVar;
        }
        ?? j2dVar = new j2d();
        j2dVar.type = "telegram_story";
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory = new TLRPC.TL_webPageAttributeStory();
        tL_webPageAttributeStory.id = this.k.media.id;
        tL_webPageAttributeStory.peer = gj7.w1(this.K1).C1(this.k.media.user_id);
        TL_stories.StoryItem storyItem = this.k.media.storyItem;
        if (storyItem != null) {
            tL_webPageAttributeStory.flags |= 1;
            tL_webPageAttributeStory.storyItem = storyItem;
        }
        j2dVar.attributes.add(tL_webPageAttributeStory);
        this.j3 = j2dVar;
        return j2dVar;
    }

    public final boolean e3() {
        return this.k.media_unread;
    }

    public final boolean e6() {
        if (!D4()) {
            int i = this.D;
            if (i == 13 || i == 15 || i == 5 || i == 19 || t3()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(int i, long j, boolean z) {
        boolean z2;
        TLRPC.Message message = this.k;
        if (message.reactions == null) {
            message.reactions = new qfc();
            TLRPC.Message message2 = this.k;
            qfc qfcVar = message2.reactions;
            boolean z4 = false;
            if (E0(message2) == b6f.h(this.K1).e()) {
                z2 = true;
            } else {
                z2 = false;
            }
            qfcVar.reactions_as_tags = z2;
            qfc qfcVar2 = this.k.reactions;
            if (B3() || C3()) {
                z4 = true;
            }
            qfcVar2.can_see_list = z4;
        }
        g(this.K1, this.k.reactions, i, j, z);
    }

    public final TLObject f1() {
        TLRPC.Message message = this.k;
        if (message != null) {
            cic cicVar = message.from_id;
            boolean z = cicVar instanceof pic;
            int i = this.K1;
            if (z) {
                return gj7.w1(i).O0(Long.valueOf(this.k.from_id.channel_id));
            }
            if (cicVar instanceof tic) {
                return gj7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
            }
            if (cicVar instanceof ric) {
                return gj7.w1(i).O0(Long.valueOf(this.k.from_id.chat_id));
            }
            return null;
        }
        return null;
    }

    public final boolean f3() {
        TLRPC.Message message;
        ibc ibcVar;
        rzc c2;
        s1d s1dVar;
        if (!k5() || (message = this.k) == null || (ibcVar = message.action) == null || ibcVar.wallpaper == null || (c2 = gj7.w1(this.K1).c2(E0(this.k))) == null || (s1dVar = c2.wallpaper) == null || !c2.wallpaper_overridden || this.k.action.wallpaper.id != s1dVar.id) {
            return false;
        }
        return true;
    }

    public final boolean f4() {
        if (this.D == 17 && (s1(this.k) instanceof TLRPC.TL_messageMediaPoll)) {
            return true;
        }
        return false;
    }

    public final boolean f5() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (e5(this.k) && (message = this.k) != null && (messageMedia = message.media) != null && messageMedia.ttl_seconds == Integer.MAX_VALUE) {
            return true;
        }
        return false;
    }

    public final boolean f6() {
        return g6(this.k);
    }

    public final long g2() {
        int i = this.K1;
        tub O0 = gj7.w1(i).O0(Long.valueOf(-E0(this.k)));
        return h2(i, this.k, esg.b(esg.b(esg.b(0, 1, pe2.c0(O0)), 4, pe2.p0(O0)), 8, n6f.w(gj7.w1(i).b2(Long.valueOf(E0(this.k))))));
    }

    public final boolean g3() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaDice;
    }

    public final boolean g5() {
        TLRPC.Message message = this.k;
        if (message != null) {
            if (e5(message) || (t4() && xxe.p(this))) {
                TLRPC.Message message2 = this.k;
                if (message2.voiceTranscriptionOpen && message2.voiceTranscription != null) {
                    if (message2.voiceTranscriptionFinal || xxe.o(this)) {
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

    public final Spannable h0(nsc nscVar) {
        CharSequence i0 = i0(nscVar.title, b4());
        if (!(i0 instanceof Spannable)) {
            i0 = new SpannableStringBuilder(i0);
        }
        Spannable spannable = (Spannable) i0;
        spannable.setSpan(new h3f("task?" + nscVar.id, 0), 0, i0.length(), 33);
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
        if (L0() != null && !Y4(this.k) && !V3() && !e5(this.k) && !X2()) {
            return true;
        }
        return false;
    }

    public final boolean h6() {
        TLRPC.Message message = this.k;
        if (message != null && message.peer_id != null && !a4() && !D4() && gj7.w1(this.K1).S2(E0(this.k))) {
            return true;
        }
        return false;
    }

    public final boolean i() {
        cic cicVar;
        if (!fna.P0) {
            return false;
        }
        TLRPC.Message message = this.k;
        if (message != null && (cicVar = message.peer_id) != null && (cicVar.channel_id != 0 || cicVar.chat_id != 0)) {
            gj7 w1 = gj7.w1(this.K1);
            cic cicVar2 = this.k.peer_id;
            long j = cicVar2.channel_id;
            if (j == 0) {
                j = cicVar2.chat_id;
            }
            tub O0 = w1.O0(Long.valueOf(j));
            if ((O0 == null || !O0.gigagroup) && O0 != null && ((pe2.C(O0.banned_rights, 8) || pe2.C(O0.default_banned_rights, 8)) && !pe2.N(O0))) {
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

    public final boolean i4() {
        if (s1(this.k) != null && s1(this.k).nopremium) {
            return false;
        }
        return j4(I0());
    }

    public final boolean i5() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaPoll)) {
            return false;
        }
        return j5((TLRPC.TL_messageMediaPoll) s1);
    }

    public final void j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.j():void");
    }

    public final int j1() {
        TLRPC.Message message = this.k;
        int i = message.ephemeralAnchorMsgId;
        if (i != 0) {
            return i;
        }
        return message.id;
    }

    public final void j6() {
        TLRPC.Message message;
        if (!this.L2 && this.v != null && (message = this.k) != null && message.entities != null) {
            cic cicVar = message.from_id;
            if (cicVar instanceof tic) {
                long j = cicVar.user_id;
                if (j == 777000 || j == 489000) {
                    Pattern pattern = y3;
                    if (pattern == null) {
                        pattern = Pattern.compile("[\\d\\-]{5,8}");
                        y3 = pattern;
                    }
                    try {
                        Matcher matcher = pattern.matcher(this.v);
                        if (matcher.find()) {
                            TLRPC.TL_messageEntitySpoiler tL_messageEntitySpoiler = new TLRPC.TL_messageEntitySpoiler();
                            tL_messageEntitySpoiler.offset = matcher.start();
                            tL_messageEntitySpoiler.length = matcher.end() - tL_messageEntitySpoiler.offset;
                            this.k.entities.add(tL_messageEntitySpoiler);
                        }
                    } catch (Exception e) {
                        tg4.g(e, false);
                    }
                    this.L2 = true;
                }
            }
        }
    }

    public final void k(CharSequence charSequence) {
        qzc qzcVar;
        TextPaint textPaint;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        int[] iArr = null;
        if (C3()) {
            qzcVar = gj7.w1(this.K1).b2(Long.valueOf(this.k.from_id.user_id));
        } else {
            qzcVar = null;
        }
        this.v = charSequence;
        ArrayList S0 = S0();
        if (s1(this.k) instanceof TLRPC.TL_messageMediaGame) {
            textPaint = aje.r2;
        } else {
            textPaint = aje.i2;
        }
        if (i()) {
            iArr = new int[1];
        }
        CharSequence m = nz3.m(this.v, textPaint.getFontMetricsInt(), false, iArr, 0);
        this.v = m;
        Spannable P5 = P5(m, S0, textPaint.getFontMetricsInt(), false);
        this.v = P5;
        if (iArr != null && iArr[0] > 1) {
            R5(P5, iArr);
        }
        I(iArr);
        o0(qzcVar);
        a6();
    }

    public final boolean k3() {
        TLRPC.Message message = this.k;
        if (message != null && (message.flags & 32768) != 0 && message.edit_date != 0 && !message.edit_hide) {
            return true;
        }
        return false;
    }

    public final boolean k4() {
        hfc hfcVar = this.k.fwd_from;
        if (hfcVar != null && !TextUtils.isEmpty(hfcVar.from_name)) {
            return true;
        }
        return false;
    }

    public final boolean k5() {
        if (this.D != 22) {
            TLRPC.Message message = this.k;
            if (message == null || !(message.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final int k6() {
        int i;
        ft9 ft9Var = this.z2;
        if (ft9Var != null) {
            return ft9Var.t();
        }
        if (this.C2 == null) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.C2.size(); i3++) {
            int i4 = ((ta7) this.C2.get(i3)).f;
            ta7 ta7Var = (ta7) this.C2.get(i3);
            if (ta7Var.N && ta7Var.h()) {
                i = ta7Var.J;
            } else {
                i = ta7Var.w;
            }
            i2 += i + i4 + ((ta7) this.C2.get(i3)).h;
        }
        return i2;
    }

    public final void l(int i, String str) {
        TLRPC.Message message = this.k;
        if (message == null) {
            return;
        }
        if (i != 0) {
            message.flags |= 1073741824;
            message.quick_reply_shortcut_id = i;
            ?? tLObject = new TLObject();
            tLObject.shortcut_id = i;
            this.k.quick_reply_shortcut = tLObject;
        } else if (str != null) {
            ?? tLObject2 = new TLObject();
            tLObject2.shortcut = str;
            this.k.quick_reply_shortcut = tLObject2;
        } else {
            message.flags &= -1073741825;
            message.quick_reply_shortcut_id = 0;
            message.quick_reply_shortcut = null;
        }
    }

    public final void l0() {
        boolean z;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        boolean z2;
        boolean z4;
        TL_stories.StoryItem storyItem;
        boolean z5;
        if (!t4()) {
            if (J2(this.k)) {
                this.z = null;
                return;
            }
            boolean h6 = h6();
            if (this.z != null) {
                if (this.M2) {
                    TLRPC.Message message = this.k;
                    if (message.translatedText != null || (this.N2 && message.translatedSummaryText != null)) {
                        z5 = true;
                        if (z5 == this.S2 && this.N2 == this.U2 && h6 == this.T2) {
                            return;
                        }
                    }
                }
                z5 = false;
                if (z5 == this.S2) {
                    return;
                }
            }
            this.T2 = h6;
            TLRPC.Message message2 = this.k;
            String str = message2.message;
            ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
            if (this.D == 23) {
                TLRPC.MessageMedia messageMedia = message2.media;
                if (messageMedia != null && (storyItem = messageMedia.storyItem) != null) {
                    str = storyItem.caption;
                    arrayList = storyItem.entities;
                    z = true;
                    TLRPC.Message message3 = this.k;
                    tL_textWithEntities = message3.translatedSummaryText;
                    if (tL_textWithEntities == null && this.N2 && this.M2) {
                        this.U2 = true;
                        this.S2 = true;
                        str = tL_textWithEntities.text;
                        arrayList = tL_textWithEntities.entities;
                    } else {
                        tL_textWithEntities2 = message3.summaryText;
                        if (tL_textWithEntities2 == null && this.N2) {
                            this.U2 = true;
                            this.S2 = false;
                            str = tL_textWithEntities2.text;
                            arrayList = tL_textWithEntities2.entities;
                        } else {
                            tL_textWithEntities3 = message3.translatedText;
                            if (tL_textWithEntities3 == null && this.M2) {
                                this.U2 = false;
                                this.S2 = true;
                                str = tL_textWithEntities3.text;
                                arrayList = tL_textWithEntities3.entities;
                            } else {
                                this.U2 = false;
                                this.S2 = false;
                            }
                        }
                    }
                    if (S3() && !(s1(this.k) instanceof TLRPC.TL_messageMediaGame) && !TextUtils.isEmpty(str)) {
                        CharSequence m = nz3.m(str, aje.i2.getFontMetricsInt(), false, null, 0);
                        this.z = m;
                        this.z = P5(m, arrayList, aje.i2.getFontMetricsInt(), false);
                        if (this.k.send_state != 0) {
                            z2 = false;
                        } else {
                            z2 = !arrayList.isEmpty();
                        }
                        if (!z && (z2 || (this.T == 0 && !(s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_old) && !(s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_layer68) && !(s1(this.k) instanceof TLRPC.TL_messageMediaPhoto_layer74) && !(s1(this.k) instanceof TLRPC.TL_messageMediaDocument_old) && !(s1(this.k) instanceof TLRPC.TL_messageMediaDocument_layer68) && !(s1(this.k) instanceof TLRPC.TL_messageMediaDocument_layer74) && ((!a4() || this.k.send_state == 0) && this.k.id >= 0)))) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            if (N(this.z)) {
                                try {
                                    nm.c((Spannable) this.z, 5, false, true);
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                }
                            }
                            h(b4(), this.z, true, 0, 0, true);
                        }
                        c(this.z, false, z4);
                        this.z = gt4.a(this.z, true);
                        if (Y4(this.k)) {
                            h(b4(), this.z, true, 3, (int) P0(), false);
                        } else if (V3() || e5(this.k)) {
                            h(b4(), this.z, true, 4, (int) P0(), false);
                        }
                        n(this.z);
                        if (this.T2) {
                            N5(this.z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                arrayList = new ArrayList<>();
                str = "";
            } else if (z2()) {
                TLRPC.Message message4 = this.k;
                str = message4.media.description;
                message4.message = str;
            }
            z = false;
            TLRPC.Message message32 = this.k;
            tL_textWithEntities = message32.translatedSummaryText;
            if (tL_textWithEntities == null) {
            }
            tL_textWithEntities2 = message32.summaryText;
            if (tL_textWithEntities2 == null) {
            }
            tL_textWithEntities3 = message32.translatedText;
            if (tL_textWithEntities3 == null) {
            }
            this.U2 = false;
            this.S2 = false;
            if (S3()) {
            }
        }
    }

    public final qzc l2(AbstractMap abstractMap, xo6 xo6Var, long j) {
        qzc qzcVar;
        if (abstractMap != null) {
            qzcVar = (qzc) abstractMap.get(Long.valueOf(j));
        } else if (xo6Var != null) {
            qzcVar = (qzc) xo6Var.f(j);
        } else {
            qzcVar = null;
        }
        if (qzcVar == null) {
            return gj7.w1(this.K1).b2(Long.valueOf(j));
        }
        return qzcVar;
    }

    public final boolean l3() {
        TLRPC.Message message = this.k;
        if (message.send_state == 3 && message.id > 0) {
            return true;
        }
        return false;
    }

    public final boolean l4() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaPoll)) {
            return false;
        }
        return ((TLRPC.TL_messageMediaPoll) s1).poll.public_voters;
    }

    public final boolean l5() {
        TLRPC.Message message;
        if (k5() && (message = this.k) != null) {
            ibc ibcVar = message.action;
            if ((ibcVar instanceof ydc) && ((ydc) ibcVar).for_both) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int l6(vd2 vd2Var) {
        if (this.C2 == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.C2.size(); i2++) {
            i += ((ta7) this.C2.get(i2)).l(vd2Var) + ((ta7) this.C2.get(i2)).f + ((ta7) this.C2.get(i2)).h;
        }
        return i;
    }

    public final void m() {
        n(this.v);
    }

    public final void m0() {
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        rjc rjcVar;
        if (this.D != 17) {
            return;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if ((s1 instanceof TLRPC.TL_messageMediaPoll) && (rjcVar = ((TLRPC.TL_messageMediaPoll) s1).results) != null) {
            str = rjcVar.solution;
            arrayList = rjcVar.solution_entities;
        } else {
            str = null;
            arrayList = null;
        }
        if (str != null) {
            CharSequence m = nz3.m(str, aje.V2.getFontMetricsInt(), false, null, 0);
            this.A = m;
            Spannable P5 = P5(m, arrayList, aje.V2.getFontMetricsInt(), false);
            this.A = P5;
            b(P5, arrayList, b4(), true, false, false, 0);
            return;
        }
        this.A = null;
    }

    public final x7c m1() {
        return o1(this.k);
    }

    public final boolean m3() {
        boolean z = s1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
        TLRPC.Message message = this.k;
        if (z) {
            if (s1(message).photo.id == 0) {
                return true;
            }
            return false;
        } else if ((s1(message) instanceof TLRPC.TL_messageMediaDocument) && s1(this.k).document.dc_id == 0) {
            return true;
        } else {
            return false;
        }
    }

    public final boolean m4() {
        return n4(this.k);
    }

    public final boolean m5() {
        return s1(this.k) instanceof TLRPC.TL_messageMediaWebPage;
    }

    public final int m6() {
        int i;
        ft9 ft9Var = this.z2;
        if (ft9Var != null) {
            return ft9Var.t();
        }
        Integer num = this.b3;
        if (num != null) {
            return num.intValue();
        }
        if (this.C2 == null) {
            this.b3 = 0;
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.C2.size(); i3++) {
            int i4 = ((ta7) this.C2.get(i3)).f;
            ta7 ta7Var = (ta7) this.C2.get(i3);
            if (ta7Var.N) {
                i = ta7Var.J;
            } else {
                i = ta7Var.w;
            }
            i2 += i4 + i + ((ta7) this.C2.get(i3)).h;
        }
        this.b3 = Integer.valueOf(i2);
        return i2;
    }

    public final void n(CharSequence charSequence) {
        TLRPC.Message message;
        xa7 xa7Var = this.C;
        if (xa7Var != null) {
            if (xa7Var.r5()) {
                h(b4(), charSequence, false, 3, Integer.MAX_VALUE, false);
            } else if (Y4(xa7Var.k)) {
                h(b4(), charSequence, false, 3, (int) xa7Var.P0(), false);
            } else {
                if (xa7Var.V3() || e5(xa7Var.k)) {
                    h(b4(), charSequence, false, 4, (int) xa7Var.P0(), false);
                }
                if (charSequence == this.v && (message = this.k) != null) {
                    ibc ibcVar = message.action;
                    if ((ibcVar instanceof xec) || (ibcVar instanceof wec)) {
                        p6();
                    }
                }
            }
        }
    }

    public final void n0(qzc qzcVar) {
        s0c s0cVar;
        int i = this.K1;
        if (qzcVar == null && C3()) {
            qzcVar = gj7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
        }
        xa7 xa7Var = this.C;
        if (xa7Var != null && r1(xa7Var) != null && r1(this.C).game != null) {
            s0cVar = r1(this.C).game;
        } else {
            s0cVar = null;
        }
        if (s0cVar == null) {
            if (qzcVar != null && qzcVar.id == b6f.h(i).e()) {
                this.v = ki6.a0("ActionYouScored", null, 2131754485, ki6.G(this.k.action.score, "Points", new Object[0]));
                return;
            } else {
                this.v = S5(ki6.a0("ActionUserScored", null, 2131754499, ki6.G(this.k.action.score, "Points", new Object[0])), "un1", qzcVar);
                return;
            }
        }
        if (qzcVar != null && qzcVar.id == b6f.h(i).e()) {
            this.v = ki6.a0("ActionYouScoredInGame", null, 2131754484, ki6.G(this.k.action.score, "Points", new Object[0]));
        } else {
            this.v = S5(ki6.a0("ActionUserScoredInGame", null, 2131754498, ki6.G(this.k.action.score, "Points", new Object[0])), "un1", qzcVar);
        }
        this.v = S5(this.v, "un2", s0cVar);
    }

    public final boolean n3() {
        TLRPC.MessageMedia messageMedia;
        j2d j2dVar;
        TLRPC.MessageMedia messageMedia2;
        Boolean bool = this.W2;
        TLRPC.Message message = this.k;
        boolean z = false;
        if (bool != null) {
            if (message == null || (messageMedia2 = message.media) == null || messageMedia2.webpage == null || !bool.booleanValue()) {
                return false;
            }
            return true;
        }
        if (message != null && (messageMedia = message.media) != null && (j2dVar = messageMedia.webpage) != null && !TextUtils.isEmpty(awf.e(j2dVar.url))) {
            z = true;
        }
        this.W2 = Boolean.valueOf(z);
        return z;
    }

    public final boolean n5() {
        if (!(s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) || s1(this.k).webpage.document == null || F3(s1(this.k).webpage.document, false)) {
            return false;
        }
        return true;
    }

    public final void n6() {
        boolean z = !this.i1;
        this.i1 = z;
        gj7.w1(this.K1).d4.edit().putBoolean("c" + E0(this.k) + "_rec", z).apply();
    }

    public final boolean o() {
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaToDo) || y3(this.k)) {
            return false;
        }
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) s1;
        if (tL_messageMediaToDo.todo.list.size() >= gj7.w1(this.K1).r4.N3.f()) {
            return false;
        }
        if (!b4()) {
            osc oscVar = tL_messageMediaToDo.todo;
            if (!oscVar.others_can_complete || !oscVar.others_can_append) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void o0(defpackage.qzc r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.o0(qzc):void");
    }

    public final h1d o2() {
        TLRPC.TL_documentAttributeVideo V1;
        if (!t4() || (V1 = V1(I0())) == null) {
            return null;
        }
        return V1.display_metadata;
    }

    public final boolean o3() {
        return p3(this.k);
    }

    public final boolean o4() {
        if (this.D != 17) {
            return false;
        }
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaPoll)) {
            return false;
        }
        return ((TLRPC.TL_messageMediaPoll) s1).poll.quiz;
    }

    public final boolean o5() {
        TLRPC.Message message = this.k;
        if (p3(message) && message.ephemeralAnchorMsgId != 0) {
            return true;
        }
        return false;
    }

    public final void p0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.p0():void");
    }

    public final int p1() {
        ft9 ft9Var = this.z2;
        if (ft9Var != null) {
            ArrayList arrayList = ft9Var.h;
            ArrayList arrayList2 = ft9Var.g;
            if (!arrayList2.isEmpty() && !ft9Var.d && !ft9Var.H()) {
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (((yr9) obj).b >= arrayList2.size() - 1) {
                            return ft9Var.C;
                        }
                    }
                }
                bs9 bs9Var = (bs9) h50.g(1, arrayList2);
                if (bs9Var.w()) {
                    return ft9Var.C;
                }
                return bs9Var.K();
            }
            return ft9Var.C;
        }
        return this.v2;
    }

    public final int p2() {
        String str;
        Integer num = this.s3;
        if (num != null) {
            return num.intValue();
        }
        if (!Y4(this.k)) {
            this.s3 = -1;
            return -1;
        }
        TLRPC.MessageMedia r1 = r1(this);
        int i = r1.video_timestamp;
        if (i != 0) {
            return i;
        }
        j2d j2dVar = r1.webpage;
        if (j2dVar != null && (str = j2dVar.url) != null) {
            try {
                int V = LaunchActivity.V(Uri.parse(str));
                this.s3 = Integer.valueOf(V);
                return V;
            } catch (Exception unused) {
            }
        }
        this.s3 = -1;
        return -1;
    }

    public final boolean p4() {
        if (!l3() && !D4() && C4() && !p3(this.k) && !t3() && z()) {
            return true;
        }
        return false;
    }

    public final boolean p5() {
        return q5(this.k);
    }

    public final void p6() {
        int i = this.K1;
        q6(gj7.w1(i).d, gj7.w1(i).b, null, null);
    }

    public final boolean q() {
        TLRPC.MessageMedia s1 = s1(this.k);
        if (!(s1 instanceof TLRPC.TL_messageMediaToDo) || y3(this.k)) {
            return false;
        }
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) s1;
        if (!b4() && !tL_messageMediaToDo.todo.others_can_complete) {
            return false;
        }
        return true;
    }

    public final void q0(qzc qzcVar, boolean z) {
        String str;
        String str2;
        String a0;
        if (qzcVar == null) {
            qzcVar = gj7.w1(this.K1).b2(Long.valueOf(E0(this.k)));
        }
        if (qzcVar != null) {
            str = n6f.k(qzcVar, true);
        } else {
            str = "";
        }
        try {
            if ("XTR".equals(this.k.action.currency)) {
                str2 = "XTR " + this.k.action.total_amount;
            } else {
                ki6 D0 = ki6.D0();
                ibc ibcVar = this.k.action;
                str2 = D0.p(ibcVar.total_amount, ibcVar.currency);
            }
        } catch (Exception e) {
            tg4.g(e, true);
            str2 = "<error>";
        }
        xa7 xa7Var = this.C;
        if (xa7Var != null && (r1(xa7Var) instanceof TLRPC.TL_messageMediaInvoice)) {
            ibc ibcVar2 = this.k.action;
            if (ibcVar2.subscription_until_date != 0) {
                xa7 xa7Var2 = this.C;
                if (z) {
                    a0 = ki6.a0(null, null, 2131746929, str, str2, r1(xa7Var2).title, ki6.x(this.k.action.subscription_until_date, false));
                    this.v = a0;
                } else {
                    a0 = ki6.a0(null, null, 2131746925, str2, str, r1(xa7Var2).title, ki6.x(this.k.action.subscription_until_date, false));
                    this.v = a0;
                }
            } else if (ibcVar2.recurring_init && !z) {
                a0 = ki6.a0(null, null, 2131746926, str2, str, r1(this.C).title);
                this.v = a0;
            } else {
                a0 = ki6.a0(null, null, 2131746931, str2, str, r1(this.C).title);
                this.v = a0;
            }
        } else {
            ibc ibcVar3 = this.k.action;
            int i = ibcVar3.subscription_until_date;
            if (i != 0) {
                long j = i;
                if (z) {
                    a0 = ki6.a0(null, null, 2131746930, str, str2, ki6.x(j, false));
                    this.v = a0;
                } else {
                    a0 = ki6.a0(null, null, 2131746924, str2, str, ki6.x(j, false));
                    this.v = a0;
                }
            } else if (ibcVar3.recurring_init && !z) {
                a0 = ki6.a0(null, null, 2131746927, str2, str);
                this.v = a0;
            } else {
                a0 = ki6.a0(null, null, 2131746928, str2, str);
                this.v = a0;
            }
        }
        this.v = s7b.b1(a0);
    }

    public final int q1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.q1():int");
    }

    public final boolean q3() {
        return r3(this.k);
    }

    public final boolean q4() {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        xa7 xa7Var = this.C;
        if ((xa7Var == null || !(xa7Var.k instanceof TLRPC.TL_messageEmpty)) && (messageReplyHeader = (message = this.k).reply_to) != null) {
            if ((messageReplyHeader.reply_to_msg_id != 0 || messageReplyHeader.reply_to_random_id != 0) && (message.flags & 8) != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void q6(java.util.AbstractMap r38, java.util.AbstractMap r39, defpackage.xo6 r40, defpackage.xo6 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.q6(java.util.AbstractMap, java.util.AbstractMap, xo6, xo6):void");
    }

    public final void r0(tub tubVar, qzc qzcVar) {
        boolean z;
        String r;
        if (qzcVar == null && tubVar == null) {
            boolean C3 = C3();
            int i = this.K1;
            if (C3) {
                qzcVar = gj7.w1(i).b2(Long.valueOf(this.k.from_id.user_id));
            }
            if (qzcVar == null) {
                cic cicVar = this.k.peer_id;
                if (cicVar instanceof pic) {
                    tubVar = gj7.w1(i).O0(Long.valueOf(this.k.peer_id.channel_id));
                } else if (cicVar instanceof ric) {
                    tubVar = gj7.w1(i).O0(Long.valueOf(this.k.peer_id.chat_id));
                }
            }
        }
        xa7 xa7Var = this.C;
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            if (!(message instanceof TLRPC.TL_messageEmpty) && !(message.action instanceof ycc)) {
                if (xa7Var.V3()) {
                    String M0 = ki6.M0(2131754587, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M0, "un1", tubVar);
                    return;
                } else if (Y4(this.C.k)) {
                    String M02 = ki6.M0(2131754579, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M02, "un1", tubVar);
                    return;
                } else if (G3(this.C.k)) {
                    String M03 = ki6.M0(2131754588, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M03, "un1", tubVar);
                    return;
                } else if (e5(this.C.k)) {
                    String M04 = ki6.M0(2131754578, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M04, "un1", tubVar);
                    return;
                } else if (this.C.t4()) {
                    String M05 = ki6.M0(2131754582, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M05, "un1", tubVar);
                    return;
                } else if ((this.C.F4() || this.C.U2()) && !this.C.R2()) {
                    String M06 = ki6.M0(2131754581, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M06, "un1", tubVar);
                    return;
                } else if (r1(this.C) instanceof TLRPC.TL_messageMediaDocument) {
                    String M07 = ki6.M0(2131754592, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M07, "un1", tubVar);
                    return;
                } else if (r1(this.C) instanceof TLRPC.TL_messageMediaGeo) {
                    String M08 = ki6.M0(2131754590, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M08, "un1", tubVar);
                    return;
                } else if (r1(this.C) instanceof TLRPC.TL_messageMediaGeoLive) {
                    String M09 = ki6.M0(2131754589, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M09, "un1", tubVar);
                    return;
                } else if (r1(this.C) instanceof TLRPC.TL_messageMediaContact) {
                    String M010 = ki6.M0(2131754593, null);
                    if (qzcVar != 0) {
                        tubVar = qzcVar;
                    }
                    this.v = S5(M010, "un1", tubVar);
                    return;
                } else {
                    boolean z2 = r1(this.C) instanceof TLRPC.TL_messageMediaPoll;
                    xa7 xa7Var2 = this.C;
                    if (z2) {
                        if (((TLRPC.TL_messageMediaPoll) r1(xa7Var2)).poll.quiz) {
                            String M011 = ki6.M0(2131754583, null);
                            if (qzcVar != 0) {
                                tubVar = qzcVar;
                            }
                            this.v = S5(M011, "un1", tubVar);
                            return;
                        }
                        String M012 = ki6.M0(2131754584, null);
                        if (qzcVar != 0) {
                            tubVar = qzcVar;
                        }
                        this.v = S5(M012, "un1", tubVar);
                        return;
                    } else if (r1(xa7Var2) instanceof TLRPC.TL_messageMediaPhoto) {
                        String M013 = ki6.M0(2131754585, null);
                        if (qzcVar != 0) {
                            tubVar = qzcVar;
                        }
                        this.v = S5(M013, "un1", tubVar);
                        return;
                    } else {
                        boolean z4 = r1(this.C) instanceof TLRPC.TL_messageMediaPaidMedia;
                        xa7 xa7Var3 = this.C;
                        if (z4) {
                            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) r1(xa7Var3);
                            if (tubVar != null) {
                                r = tubVar.title;
                            } else {
                                r = n6f.r(qzcVar);
                            }
                            this.v = ki6.G((int) tL_messageMediaPaidMedia.stars_amount, "NotificationPinnedPaidMedia", r);
                            return;
                        }
                        boolean z5 = r1(xa7Var3) instanceof TLRPC.TL_messageMediaGame;
                        xa7 xa7Var4 = this.C;
                        if (z5) {
                            String a0 = ki6.a0("ActionPinnedGame", null, 2131754591, "🎮 " + r1(xa7Var4).game.title);
                            if (qzcVar != 0) {
                                tubVar = qzcVar;
                            }
                            CharSequence S5 = S5(a0, "un1", tubVar);
                            this.v = S5;
                            this.v = nz3.m(S5, aje.i2.getFontMetricsInt(), false, null, 0);
                            return;
                        }
                        CharSequence charSequence = xa7Var4.v;
                        if (charSequence != null && charSequence.length() > 0) {
                            CharSequence cloneSpans = nn.cloneSpans(this.C.v);
                            if (cloneSpans.length() > 20) {
                                cloneSpans = cloneSpans.subSequence(0, 20);
                                z = true;
                            } else {
                                z = false;
                            }
                            SpannableStringBuilder m = nz3.m(cloneSpans, aje.i2.getFontMetricsInt(), true, null, 0);
                            xa7 xa7Var5 = this.C;
                            if (xa7Var5 != null && xa7Var5.k != null) {
                                m = xa7Var5.O5(m, aje.i2.getFontMetricsInt());
                            }
                            sy6.g(this.C, (Spannable) m);
                            if (z) {
                                if (m instanceof SpannableStringBuilder) {
                                    ((SpannableStringBuilder) m).append((CharSequence) "...");
                                } else if (m != null) {
                                    m = new SpannableStringBuilder(m).append((CharSequence) "...");
                                }
                            }
                            SpannableStringBuilder n0 = nm.n0(ki6.M0(2131754580, null), m);
                            if (qzcVar != 0) {
                                tubVar = qzcVar;
                            }
                            this.v = S5(n0, "un1", tubVar);
                            return;
                        }
                        String M014 = ki6.M0(2131754586, null);
                        if (qzcVar != 0) {
                            tubVar = qzcVar;
                        }
                        this.v = S5(M014, "un1", tubVar);
                        return;
                    }
                }
            }
        }
        String M015 = ki6.M0(2131754586, null);
        if (qzcVar != null) {
            tubVar = qzcVar;
        }
        this.v = S5(M015, "un1", tubVar);
    }

    public final CharSequence r2() {
        String str;
        String str2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message = this.k;
        if (message == null || (str = message.voiceTranscription) == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            SpannableString spannableString = new SpannableString(ki6.M0(2131747697, null));
            spannableString.setSpan(new yv4((byte) 2), 0, spannableString.length(), 33);
            return spannableString;
        }
        if (this.M2 && (tL_textWithEntities = this.k.translatedVoiceTranscription) != null) {
            str2 = tL_textWithEntities.text;
        } else {
            str2 = this.k.voiceTranscription;
        }
        if (!TextUtils.isEmpty(str2)) {
            return nz3.m(str2, aje.i2.getFontMetricsInt(), false, null, 0);
        }
        return str2;
    }

    public final boolean r4() {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        xa7 xa7Var = this.C;
        if ((xa7Var == null || !(xa7Var.k instanceof TLRPC.TL_messageEmpty)) && (messageReplyHeader = (message = this.k).reply_to) != null && messageReplyHeader.story_id != 0 && (message.flags & 8) != 0) {
            return true;
        }
        return false;
    }

    public final boolean r5() {
        if ((s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && s1(this.k).webpage != null && !TextUtils.isEmpty(s1(this.k).webpage.embed_url) && "YouTube".equals(s1(this.k).webpage.site_name)) {
            return true;
        }
        return false;
    }

    public boolean s(tub tubVar, boolean z) {
        TLRPC.Message message;
        boolean J4 = J4();
        int i = this.K1;
        if (!J4 || (message = this.k) == null || message.dialog_id != b6f.h(i).e()) {
            if ((this.T == 0 && this.R0 == null && r(i, z, this.k, tubVar)) || p3(this.k)) {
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
        ylc ylcVar;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        boolean A2 = A2();
        TLRPC.Message message = this.k;
        if (A2) {
            gfc gfcVar = (gfc) message.media.extended_media.get(0);
            if (!z) {
                this.p0 = new ArrayList(Collections.singletonList(gfcVar.thumb));
            } else {
                r6(this.p0, Collections.singletonList(gfcVar.thumb));
            }
            this.n0 = this.k;
            if (this.I1 == null) {
                R();
            }
        } else if (message instanceof TLRPC.TL_messageService) {
            ibc ibcVar = message.action;
            if (ibcVar instanceof ybc) {
                TLRPC.Photo photo = ibcVar.photo;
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
            TLRPC.MessageMedia s1 = s1(message);
            TLRPC.Photo photo2 = null;
            if (s1 != null && !(s1(this.k) instanceof TLRPC.TL_messageMediaEmpty)) {
                boolean z2 = s1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
                TLRPC.Message message2 = this.k;
                if (z2) {
                    TLRPC.Photo photo3 = s1(message2).photo;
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
                boolean z4 = s1(message2) instanceof TLRPC.TL_messageMediaDocument;
                TLRPC.Message message3 = this.k;
                if (z4) {
                    TLRPC.Photo photo4 = ((TLRPC.TL_messageMediaDocument) s1(message3)).video_cover;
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
                    if (j3(L0)) {
                        if (z && (arrayList8 = this.p0) != null) {
                            if (!arrayList8.isEmpty()) {
                                r6(this.p0, L0.thumbs);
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
                boolean z5 = s1(message3) instanceof TLRPC.TL_messageMediaGame;
                TLRPC.Message message4 = this.k;
                if (z5) {
                    TLRPC.Document document = s1(message4).game.document;
                    if (document != null && j3(document)) {
                        if (!z) {
                            ArrayList arrayList16 = new ArrayList();
                            this.p0 = arrayList16;
                            arrayList16.addAll(document.thumbs);
                        } else {
                            ArrayList arrayList17 = this.p0;
                            if (arrayList17 != null && !arrayList17.isEmpty()) {
                                r6(this.p0, document.thumbs);
                            }
                        }
                        this.n0 = document;
                    }
                    TLRPC.Photo photo5 = s1(this.k).game.photo;
                    if (photo5 != null) {
                        if (z && (arrayList7 = this.q0) != null) {
                            if (!arrayList7.isEmpty()) {
                                r6(this.q0, photo5.sizes);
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
                } else if (s1(message4) instanceof TLRPC.TL_messageMediaWebPage) {
                    TLRPC.Photo photo6 = s1(this.k).webpage.photo;
                    TLRPC.Document document2 = s1(this.k).webpage.document;
                    if (photo6 != null) {
                        if (z && (arrayList5 = this.p0) != null) {
                            if (!arrayList5.isEmpty()) {
                                r6(this.p0, photo6.sizes);
                            }
                        } else {
                            this.p0 = new ArrayList(photo6.sizes);
                        }
                        this.n0 = photo6;
                        return;
                    } else if (document2 != null && j3(document2)) {
                        if (!z) {
                            ArrayList arrayList18 = new ArrayList();
                            this.p0 = arrayList18;
                            arrayList18.addAll(document2.thumbs);
                        } else {
                            ArrayList arrayList19 = this.p0;
                            if (arrayList19 != null && !arrayList19.isEmpty()) {
                                r6(this.p0, document2.thumbs);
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
            TLRPC.Message message5 = this.k;
            if (message5 != null && (ylcVar = message5.rich_message) != null) {
                TLRPC.Document b0 = b0(ylcVar, TL_iv.pageBlockGroup.unwrap(ylcVar.blocks));
                ylc ylcVar2 = this.k.rich_message;
                if (ylcVar2 != null) {
                    photo2 = X(ylcVar2, TL_iv.pageBlockGroup.unwrap(ylcVar2.blocks));
                }
                if (b0 != null) {
                    if (j3(b0)) {
                        if (!z) {
                            ArrayList arrayList20 = new ArrayList();
                            this.p0 = arrayList20;
                            arrayList20.addAll(b0.thumbs);
                        } else {
                            ArrayList arrayList21 = this.p0;
                            if (arrayList21 != null && !arrayList21.isEmpty()) {
                                r6(this.p0, b0.thumbs);
                            }
                        }
                        this.n0 = b0;
                        return;
                    }
                    return;
                } else if (photo2 != null) {
                    if (z && (arrayList4 = this.p0) != null) {
                        if (!arrayList4.isEmpty()) {
                            r6(this.p0, photo2.sizes);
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
            TLRPC.MessageMedia messageMedia = this.a1;
            if (messageMedia != null) {
                TLRPC.Photo photo7 = messageMedia.photo;
                TLRPC.Document document3 = messageMedia.document;
                if (photo7 != null) {
                    if (z && (arrayList3 = this.p0) != null) {
                        if (!arrayList3.isEmpty()) {
                            r6(this.p0, photo7.sizes);
                        }
                    } else {
                        this.p0 = new ArrayList(photo7.sizes);
                    }
                    this.n0 = photo7;
                } else if (document3 != null && j3(document3)) {
                    if (!z) {
                        ArrayList arrayList22 = new ArrayList();
                        this.p0 = arrayList22;
                        arrayList22.addAll(document3.thumbs);
                    } else {
                        ArrayList arrayList23 = this.p0;
                        if (arrayList23 != null && !arrayList23.isEmpty()) {
                            r6(this.p0, document3.thumbs);
                        }
                    }
                    this.n0 = document3;
                }
            } else if (this.V0 != null) {
                if (z && (arrayList2 = this.p0) != null) {
                    if (!arrayList2.isEmpty()) {
                        r6(this.p0, this.V0.sizes);
                    }
                } else {
                    this.p0 = new ArrayList(this.V0.sizes);
                }
                this.n0 = this.V0;
                if (this.I1 == null) {
                    R();
                }
            }
        } else if (TextUtils.isEmpty(this.u) && j3(this.n)) {
            if (z && (arrayList = this.p0) != null) {
                if (!arrayList.isEmpty()) {
                    r6(this.p0, this.n.thumbs);
                }
            } else {
                ArrayList arrayList24 = new ArrayList();
                this.p0 = arrayList24;
                arrayList24.addAll(this.n.thumbs);
            }
            this.n0 = this.n;
        }
    }

    public final boolean s4() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (t4() && (message = this.k) != null && (messageMedia = message.media) != null && messageMedia.ttl_seconds == Integer.MAX_VALUE) {
            return true;
        }
        return false;
    }

    public final boolean t() {
        if (!x4() && !r3(this.k)) {
            if (s1(this.k) instanceof TLRPC.TL_messageMediaPhoto) {
                return true;
            }
            if (s1(this.k) instanceof TLRPC.TL_messageMediaDocument) {
                if (e5(this.k) || F4() || U2() || t4()) {
                    return false;
                }
                return true;
            } else if (S3()) {
                return true;
            }
        }
        return false;
    }

    public final android.text.SpannableStringBuilder t0(java.lang.String r18, java.lang.String r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.t0(java.lang.String, java.lang.String):android.text.SpannableStringBuilder");
    }

    public final int t1() {
        boolean z = this.y0;
        if (this.z0) {
            return (z ? 1 : 0) | 2;
        }
        return z ? 1 : 0;
    }

    public final boolean t3() {
        int i = this.D;
        if ((i == 23 || i == 24) && (this.k.media.storyItem instanceof TL_stories.TL_storyItemDeleted)) {
            return true;
        }
        return false;
    }

    public final boolean t4() {
        byte b = this.S;
        if (b == 0) {
            if (this.D != 5 && !v4(this.k)) {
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

    public final void t5() {
        if (this.n == null && this.o != null && !this.t) {
            this.t = true;
            cn.g(this.K1).b(this.o.longValue(), new na7(this, (byte) 0));
        }
    }

    public final void t6(boolean z) {
        ArrayList arrayList = this.m3;
        if (arrayList == null) {
            this.q3 = null;
            O2(z);
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((zbf) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                ((bcf) obj2).e(z);
            }
        }
        this.o3 = ccf.a0(this.m3);
        this.p3 = ccf.b0(this.m3);
        this.q3 = ccf.O(this.m3);
    }

    public final boolean u(defpackage.tub r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.u(tub):boolean");
    }

    public final ArrayList u2() {
        j2d j2dVar;
        fhc fhcVar;
        ArrayList arrayList = new ArrayList();
        if (s1(this.k) != null && s1(this.k).webpage != null && (fhcVar = (j2dVar = s1(this.k).webpage).cached_page) != null) {
            ArrayList<TL_iv.PageBlock> arrayList2 = fhcVar.blocks;
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_iv.PageBlock pageBlock = arrayList2.get(i);
                if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                    TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                    for (int i2 = 0; i2 < pageblockslideshow.items.size(); i2++) {
                        arrayList.add(w1(j2dVar, pageblockslideshow.items.get(i2)));
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                    for (int i3 = 0; i3 < pageblockcollage.items.size(); i3++) {
                        arrayList.add(w1(j2dVar, pageblockcollage.items.get(i3)));
                    }
                }
            }
        }
        return arrayList;
    }

    public final boolean u3() {
        if (j1() >= 0 && !D4()) {
            int i = this.D;
            if (i == 0 || i == 2 || i == 1 || i == 3 || i == 8 || i == 9) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean v(tub tubVar) {
        TLRPC.Message message = this.k;
        if (!message.video_processing_pending) {
            if (tubVar != null || message.peer_id.channel_id == 0 || (tubVar = gj7.w1(this.K1).O0(Long.valueOf(message.peer_id.channel_id))) != null) {
                if (pe2.T(tubVar) && !tubVar.megagroup && !tubVar.creator) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = tubVar.admin_rights;
                    if (tL_chatAdminRights != null) {
                        if (!tL_chatAdminRights.edit_messages && !message.out) {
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

    public final java.lang.CharSequence v1(org.telegram.tgnet.TLRPC.MessageMedia r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.v1(org.telegram.tgnet.TLRPC$MessageMedia):java.lang.CharSequence");
    }

    public final boolean v3() {
        if (this.a != 0) {
            return true;
        }
        return false;
    }

    public final boolean v6(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.v6(boolean):boolean");
    }

    public final boolean w() {
        int i;
        if (n4(this.k) || (i = this.D) == 30 || i == 31 || i == 32 || i == 33 || i == 35 || i == 37 || (this.k instanceof TLRPC.TL_message_secret) || B5() || P3() || this.D == 16 || D4() || this.k.noforwards) {
            return false;
        }
        return true;
    }

    public final xa7 w1(j2d j2dVar, TL_iv.PageBlock pageBlock) {
        TLRPC.TL_message tL_message = null;
        r2 = null;
        TLRPC.Photo photo = null;
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            long j = ((TL_iv.pageBlockPhoto) pageBlock).photo_id;
            if (j2dVar.cached_page != null) {
                TLRPC.Photo photo2 = j2dVar.photo;
                if (photo2 != null && photo2.id == j) {
                    photo = photo2;
                } else {
                    int i = 0;
                    while (true) {
                        if (i >= j2dVar.cached_page.photos.size()) {
                            break;
                        }
                        TLRPC.Photo photo3 = j2dVar.cached_page.photos.get(i);
                        if (photo3.id == j) {
                            photo = photo3;
                            break;
                        }
                        i++;
                    }
                }
            }
            if (photo != j2dVar.photo) {
                TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = new TLRPC.TL_messageMediaPhoto();
                tL_message2.media = tL_messageMediaPhoto;
                tL_messageMediaPhoto.photo = photo;
                tL_message = tL_message2;
                tL_message.message = "";
                tL_message.realId = j1();
                tL_message.id = Utilities.b.nextInt();
                TLRPC.Message message = this.k;
                tL_message.date = message.date;
                tL_message.peer_id = message.peer_id;
                tL_message.out = message.out;
                tL_message.from_id = message.from_id;
                return new xa7(this.K1, tL_message, false, true);
            }
            return this;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            if (O0(j2dVar, pageblockvideo.video_id) != j2dVar.document) {
                tL_message = new TLRPC.TL_message();
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.document = O0(j2dVar, pageblockvideo.video_id);
            }
            return this;
        }
        tL_message.message = "";
        tL_message.realId = j1();
        tL_message.id = Utilities.b.nextInt();
        TLRPC.Message message2 = this.k;
        tL_message.date = message2.date;
        tL_message.peer_id = message2.peer_id;
        tL_message.out = message2.out;
        tL_message.from_id = message2.from_id;
        return new xa7(this.K1, tL_message, false, true);
    }

    public final void w2(ArrayList arrayList, String[] strArr, boolean z, boolean z2) {
        CharSequence charSequence;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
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
                    Collections.sort(arrayList, new uf6((byte) 14));
                    arrayList.clear();
                    arrayList.add((String) arrayList.get(0));
                }
            }
            this.b2 = arrayList;
            if (this.k.message != null) {
                j();
                if (!TextUtils.isEmpty(this.z)) {
                    charSequence = this.z;
                } else if (J2(this.k)) {
                    charSequence = this.k.message;
                } else {
                    charSequence = this.v;
                }
                CharSequence N2 = nm.N2(charSequence, " ", "\n");
                if (z && (message = this.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.quote_text != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.k.reply_to.quote_text);
                    b(spannableStringBuilder, this.k.reply_to.quote_entities, b4(), false, false, false, 0);
                    SpannableString spannableString = new SpannableString("q ");
                    so2 so2Var = new so2(2131231980, 0);
                    so2Var.y = aje.v0(null, aje.k6, false);
                    spannableString.setSpan(so2Var, 0, 1, 33);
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

    public final boolean w3() {
        return y3(this.k);
    }

    public final boolean w4() {
        cic cicVar;
        hfc hfcVar = this.k.fwd_from;
        if (hfcVar != null && (cicVar = hfcVar.saved_from_peer) != null && cicVar.channel_id != 0) {
            return pe2.n0(gj7.w1(this.K1).O0(Long.valueOf(this.k.fwd_from.saved_from_peer.channel_id)));
        }
        return false;
    }

    public final void w5() {
        qfc qfcVar = this.k.reactions;
        if (qfcVar != null && qfcVar.recent_reactions != null) {
            boolean z = false;
            for (int i = 0; i < this.k.reactions.recent_reactions.size(); i++) {
                if (this.k.reactions.recent_reactions.get(i).unread) {
                    this.k.reactions.recent_reactions.get(i).unread = false;
                    z = true;
                }
            }
            if (z) {
                int i2 = this.K1;
                xl7 b0 = xl7.b0(i2);
                TLRPC.Message message = this.k;
                b0.K(new lk7(b0, message.dialog_id, j2(i2, message, false, false), this.k.id, (byte) 7));
            }
        }
    }

    public final boolean x() {
        return y(I0());
    }

    public final tub x0(AbstractMap abstractMap, xo6 xo6Var, long j) {
        tub tubVar;
        if (abstractMap != null) {
            tubVar = (tub) abstractMap.get(Long.valueOf(j));
        } else if (xo6Var != null) {
            tubVar = (tub) xo6Var.f(j);
        } else {
            tubVar = null;
        }
        if (tubVar == null) {
            return gj7.w1(this.K1).O0(Long.valueOf(j));
        }
        return tubVar;
    }

    public final CharSequence x1(ra7 ra7Var, int[] iArr) {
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
        CharSequence g7 = yv1.g7(this, ra7Var, iArr);
        if (g7 == null && f4()) {
            try {
                ojc ojcVar = ((TLRPC.TL_messageMediaPoll) this.k.media).poll;
                StringBuilder sb = new StringBuilder(ojcVar.question.text);
                sb.append("\n");
                ArrayList<TLRPC.PollAnswer> arrayList = ojcVar.answers;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    TLRPC.PollAnswer pollAnswer = arrayList.get(i2);
                    i2++;
                    sb.append("\n🔘 ");
                    TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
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
        if (g7 == null && T3(this.k, true)) {
            g7 = yv1.i7(0L, this, false);
        }
        if (g7 != null && nz3.d(g7)) {
            return null;
        }
        return g7;
    }

    public final boolean x2() {
        boolean z = s1(this.k) instanceof TLRPC.TL_messageMediaPhoto;
        TLRPC.Message message = this.k;
        if (z) {
            if (s1(message).photo == null || !s1(this.k).photo.has_stickers) {
                return false;
            }
            return true;
        } else if (!(s1(message) instanceof TLRPC.TL_messageMediaDocument)) {
            return false;
        } else {
            return i3(s1(this.k).document);
        }
    }

    public final boolean x3() {
        hfc hfcVar;
        TLRPC.Message message = this.k;
        cic cicVar = message.from_id;
        if ((cicVar instanceof pic) && (hfcVar = message.fwd_from) != null && hfcVar.channel_post != 0) {
            cic cicVar2 = hfcVar.saved_from_peer;
            if ((cicVar2 instanceof pic) && cicVar.channel_id == cicVar2.channel_id) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean x4() {
        int i;
        TLRPC.Message message = this.k;
        if (message instanceof TLRPC.TL_message_secret) {
            if ((((s1(message) instanceof TLRPC.TL_messageMediaPhoto) || G3(this.k)) && (i = this.k.ttl) > 0 && i <= 60) || e5(this.k) || t4() || Y4(this.k)) {
                return true;
            }
            return false;
        } else if ((message instanceof TLRPC.TL_message) && s1(message) != null && s1(this.k).ttl_seconds != 0 && ((s1(this.k) instanceof TLRPC.TL_messageMediaPhoto) || (s1(this.k) instanceof TLRPC.TL_messageMediaDocument))) {
            return true;
        } else {
            return false;
        }
    }

    public final void x5() {
        boolean z;
        int i;
        qfc qfcVar;
        CharSequence m;
        boolean z2;
        boolean z4;
        gsc gscVar;
        TLRPC.Message message;
        if (!this.G0) {
            this.x0 = 0;
            this.r2 = null;
            ArrayList arrayList = new ArrayList();
            boolean h6 = h6();
            this.O2 = h6;
            if (!h6 && (message = this.k) != null) {
                TLRPC.ReplyMarkup replyMarkup = message.reply_markup;
                if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                    TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = (TLRPC.TL_replyInlineMarkup) replyMarkup;
                    if (tL_replyInlineMarkup.rows != null) {
                        for (int i2 = 0; i2 < tL_replyInlineMarkup.rows.size(); i2++) {
                            ArrayList<TL_keyboard.KeyboardInlineButton> arrayList2 = tL_replyInlineMarkup.rows.get(i2).buttons;
                            ds0[] ds0VarArr = new ds0[arrayList2.size()];
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ds0VarArr[i3] = new ds0(arrayList2.get(i3));
                            }
                            arrayList.add(ds0VarArr);
                        }
                    }
                }
            }
            TLRPC.Message message2 = this.k;
            if (message2 != null && (gscVar = message2.suggested_post) != null && !gscVar.rejected && !gscVar.accepted && !z4() && !A4()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                long e = b6f.h(this.K1).e();
                long n = fj3.n(this.k.saved_peer_id);
                long n2 = fj3.n(this.k.from_id);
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
                arrayList.add(new cs0[]{new es0(1, 2131746652, 2131231091), new es0(2, 2131746653, 2131231090)});
                arrayList.add(new cs0[]{new es0(3, 2131746651, 2131231092)});
            } else {
                i = 0;
            }
            if (!arrayList.isEmpty()) {
                this.r2 = new ne((cs0[][]) arrayList.toArray(new cs0[arrayList.size()]), i, (byte) 2);
            }
            ne neVar = this.r2;
            if ((neVar != null && !z2()) || ((qfcVar = this.k.reactions) != null && !qfcVar.results.isEmpty())) {
                aje.N();
                StringBuilder sb = this.F0;
                if (sb == null) {
                    this.F0 = new StringBuilder();
                } else {
                    sb.setLength(0);
                }
            }
            if (neVar != null) {
                cs0[][] cs0VarArr = (cs0[][]) neVar.c;
                if (!z2()) {
                    for (int i4 = 0; i4 < cs0VarArr.length; i4++) {
                        int length = cs0VarArr[i4].length;
                        int i5 = 0;
                        for (int i6 = 0; i6 < length; i6++) {
                            cs0 cs0Var = cs0VarArr[i4][i6];
                            StringBuilder sb2 = this.F0;
                            sb2.append(i4);
                            sb2.append(i6);
                            if ((cs0Var instanceof ds0) && njd.c(((ds0) cs0Var).a, TL_keyboard.TL_inlineButtonTypeBuy.class) && (s1(this.k).flags & 4) != 0) {
                                m = ki6.M0(2131746947, null);
                            } else {
                                String d = cs0Var.d();
                                if (d == null) {
                                    d = "";
                                }
                                m = nz3.m(d, aje.q2.getFontMetricsInt(), false, null, 0);
                            }
                            StaticLayout staticLayout = new StaticLayout(m, aje.q2, nm.M(2000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            if (staticLayout.getLineCount() > 0) {
                                float lineWidth = staticLayout.getLineWidth(0);
                                float lineLeft = staticLayout.getLineLeft(0);
                                if (lineLeft < lineWidth) {
                                    lineWidth -= lineLeft;
                                }
                                if (cs0Var.c() != 0) {
                                    lineWidth += nm.M(36.0f);
                                }
                                if (cs0Var.b() != 0) {
                                    lineWidth += nm.M(36.0f);
                                }
                                i5 = ss6.e(4.0f, (int) Math.ceil(lineWidth), i5);
                            }
                        }
                        this.x0 = Math.max(this.x0, ((length - 1) * nm.M(5.0f)) + ((nm.M(12.0f) + i5) * length));
                    }
                }
            }
        }
    }

    public final long y0() {
        cic cicVar = this.k.peer_id;
        if (cicVar instanceof ric) {
            return cicVar.chat_id;
        }
        if (cicVar instanceof pic) {
            return cicVar.channel_id;
        }
        return 0L;
    }

    public final String y1() {
        TLRPC.Document L0 = L0();
        if (L0 != null) {
            return L0.mime_type;
        }
        boolean z = s1(this.k) instanceof TLRPC.TL_messageMediaInvoice;
        TLRPC.Message message = this.k;
        if (z) {
            f2d f2dVar = ((TLRPC.TL_messageMediaInvoice) s1(message)).webPhoto;
            if (f2dVar != null) {
                return f2dVar.mime_type;
            }
            return "";
        } else if (s1(message) instanceof TLRPC.TL_messageMediaPhoto) {
            return "image/jpeg";
        } else {
            if ((s1(this.k) instanceof TLRPC.TL_messageMediaWebPage) && s1(this.k).webpage.photo != null) {
                return "image/jpeg";
            }
            return "";
        }
    }

    public final boolean y2() {
        TLRPC.Message message;
        if (fna.B0 && !b4() && !this.X2 && this.D != 27 && !D4() && (message = this.k) != null && !message.isThreadMessage) {
            byte b = this.a3;
            if (b == 0) {
                if (A5()) {
                    b = 2;
                } else {
                    b = 1;
                }
                this.a3 = b;
            }
            if ((b == 2 || E0(this.k) > 0) && !c3()) {
                if (this.G != null || d1() != 0 || this.k.post) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean y5() {
        bcf bcfVar;
        if (O2(true) && (bcfVar = this.o3) != null) {
            return bcfVar.b();
        }
        return this.z0;
    }

    public final boolean z() {
        if (p3(this.k)) {
            return false;
        }
        TLRPC.Message message = this.k;
        if (message instanceof TLRPC.TL_messageService) {
            return message.reactions_are_possible;
        }
        return true;
    }

    public final ArrayList z0() {
        ArrayList arrayList = new ArrayList();
        if (this.k.reactions != null) {
            for (int i = 0; i < this.k.reactions.results.size(); i++) {
                if (this.k.reactions.results.get(i).chosen) {
                    arrayList.add(id9.e(this.k.reactions.results.get(i).reaction));
                }
            }
        }
        return arrayList;
    }

    public final boolean z2() {
        TLRPC.MessageMedia messageMedia = this.k.media;
        if (messageMedia != null && !(messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) && !messageMedia.extended_media.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean z4() {
        int i;
        TLRPC.Message message = this.k;
        if (message.send_state != 2 || message.id >= 0) {
            if (this.r1 && message.id > 0) {
                int i2 = message.date;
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

    public boolean z5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa7.z5():boolean");
    }

    public xa7(int i, TLRPC.Message message, String str, String str2, String str3, boolean z, boolean z2, boolean z4, boolean z5) {
        this.D = 1000;
        this.U = ub2.a;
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
        this.k = message;
        this.f = z2;
        this.g = z4;
        this.i = z5;
    }

    public xa7(int i, TLRPC.Message message, boolean z, boolean z2) {
        this(i, message, null, null, null, null, null, z, z2, 0L);
    }

    public xa7(int i, TLRPC.Message message, xa7 xa7Var, boolean z, boolean z2) {
        this(i, message, xa7Var, null, null, null, null, z, z2, 0L);
    }

    public xa7(int i, TLRPC.Message message, AbstractMap abstractMap, AbstractMap abstractMap2, boolean z, boolean z2) {
        this(i, message, abstractMap, abstractMap2, z, z2, 0L);
    }

    public xa7(int i, TLRPC.Message message, AbstractMap abstractMap, AbstractMap abstractMap2, boolean z, boolean z2, long j) {
        this(i, message, null, abstractMap, abstractMap2, null, null, z, z2, j);
    }

    public xa7(int i, TLRPC.Message message, xo6 xo6Var, xo6 xo6Var2, boolean z, boolean z2) {
        this(i, message, null, null, null, xo6Var, xo6Var2, z, z2, 0L, false, false, false, 0);
    }

    public xa7(int i, TLRPC.Message message, xa7 xa7Var, AbstractMap abstractMap, AbstractMap abstractMap2, xo6 xo6Var, xo6 xo6Var2, boolean z, boolean z2, long j) {
        this(i, message, xa7Var, abstractMap, abstractMap2, xo6Var, xo6Var2, z, z2, j, false, false, false, 0);
    }

    public xa7(int i, TLRPC.Message message, xa7 xa7Var, AbstractMap abstractMap, AbstractMap abstractMap2, xo6 xo6Var, xo6 xo6Var2, boolean z, boolean z2, long j, boolean z4, boolean z5, boolean z6, int i2) {
        AbstractMap abstractMap3;
        xo6 xo6Var3;
        ?? r15;
        TextPaint textPaint;
        this.D = 1000;
        this.U = ub2.a;
        this.c0 = -1.0f;
        this.J0 = -1L;
        this.e1 = -1;
        this.f1 = -1L;
        this.c2 = true;
        this.j2 = new Drawable[1];
        this.L2 = false;
        this.M2 = false;
        this.N2 = false;
        aje.N();
        this.k2 = z4;
        this.l2 = z5;
        this.o2 = z6 || E0(message) == b6f.h(i).e();
        this.q2 = i2;
        this.K1 = i;
        this.k = message;
        this.C = xa7Var;
        this.T = j;
        this.n1 = !message.out && message.unread;
        TLRPC.Message message2 = message.replyMessage;
        if (message2 != null) {
            xo6Var3 = xo6Var;
            r15 = 0;
            abstractMap3 = abstractMap;
            this.C = new xa7(i, message2, null, abstractMap3, abstractMap2, xo6Var3, xo6Var2, false, z2, j);
        } else {
            abstractMap3 = abstractMap;
            xo6Var3 = xo6Var;
            r15 = 0;
        }
        cic cicVar = message.from_id;
        if (cicVar instanceof tic) {
            l2(abstractMap3, xo6Var3, cicVar.user_id);
        }
        if (!J2(message)) {
            if (message.voiceTranscription != null && !message.voiceTranscriptionLocal && message.voiceTranscriptionId == 0 && message.voiceTranscriptionFinal && message.voiceTranscriptionRated) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionOpen = r15;
                message.voiceTranscriptionFinal = r15;
                message.voiceTranscriptionRated = r15;
                message.voiceTranscriptionExpanded = r15;
            }
        } else if (!message.voiceTranscriptionLocal || message.voiceTranscription == null) {
            if (message.message.equals(message.voiceTranscription) && message.voiceTranscriptionFinal) {
                message.voiceTranscriptionWords = V5(message);
            } else {
                boolean z7 = message.voiceTranscription == null ? true : r15;
                message.voiceTranscription = message.message;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionRated = true;
                message.voiceTranscriptionId = 0L;
                message.voiceTranscriptionWords = V5(message);
                if (z7 && !message.voiceTranscriptionExpanded) {
                    message.voiceTranscriptionOpen = true;
                }
            }
        }
        q6(abstractMap3, abstractMap2, xo6Var3, xo6Var2);
        a6();
        if (z) {
            gj7.w1(i).o4.a(this.k);
            v6(r15);
        }
        x5();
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
            if (s1(this.k) instanceof TLRPC.TL_messageMediaGame) {
                textPaint = aje.r2;
            } else {
                textPaint = aje.i2;
            }
            int[] iArr = i() ? new int[1] : null;
            CharSequence m = nz3.m(this.v, textPaint.getFontMetricsInt(), r15, iArr, r15);
            this.v = m;
            Spannable O5 = O5(m, textPaint.getFontMetricsInt());
            this.v = O5;
            if (iArr != null && iArr[r15] > 1) {
                R5(O5, iArr);
            }
            I(iArr);
            H();
            a6();
            TLRPC.Document L0 = L0();
            if (L0 != null) {
                this.H1 = at3.f(L0, aje.Wc, 1.0f, null);
            }
        }
        this.S1 = z;
        s0(r15);
        if (z2) {
            L(true);
        }
    }

    public xa7(int i, TL_stories.StoryItem storyItem) {
        this.D = 1000;
        this.U = ub2.a;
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
        this.l = storyItem;
        if (storyItem != null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            this.k = tL_message;
            tL_message.id = storyItem.messageId;
            tL_message.realId = storyItem.id;
            tL_message.date = storyItem.date;
            tL_message.dialog_id = storyItem.dialogId;
            tL_message.message = storyItem.caption;
            tL_message.entities = storyItem.entities;
            tL_message.media = storyItem.media;
            tL_message.attachPath = storyItem.attachPath;
        }
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
    }
}
