package defpackage;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getStickerSet;
public class w24 implements r28 {
    public static final HashSet P = new HashSet();
    public static final HashSet Q;
    public b24 H;
    public d25 I;
    public final FrameLayout K;
    public final tt1 L;
    public final long M;
    public final long N;
    public HashMap O;
    public final wx1 a;
    public int b;
    public TLRPC.TL_messages_stickerSet c;
    public boolean n;
    public String w;
    public boolean d = false;
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final Random h = new Random();
    public int r = -1;
    public long s = 0;
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList J = new ArrayList();

    static {
        HashSet hashSet = new HashSet();
        Q = hashSet;
        hashSet.add("0⃣");
        hashSet.add("1⃣");
        hashSet.add("2⃣");
        hashSet.add("3⃣");
        hashSet.add("4⃣");
        hashSet.add("5⃣");
        hashSet.add("6⃣");
        hashSet.add("7⃣");
        hashSet.add("8⃣");
        hashSet.add("9⃣");
    }

    public w24(wx1 wx1Var, FrameLayout frameLayout, tt1 tt1Var, int i, long j, long j2) {
        this.a = wx1Var;
        this.K = frameLayout;
        this.L = tt1Var;
        this.b = i;
        this.M = j;
        this.N = j2;
    }

    public static boolean a(dg2 dg2Var, float f, int i) {
        float r = dg2Var.getPhotoImage().r() + dg2Var.getY();
        if (r > f && r < i) {
            return true;
        }
        return false;
    }

    public static int f() {
        float min;
        float f;
        if (cn.S1()) {
            min = cn.S0();
            f = 0.4f;
        } else {
            Point point = cn.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / cn.p);
    }

    public static java.lang.String p(java.lang.String r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w24.p(java.lang.String):java.lang.String");
    }

    public final void b() {
        if (!this.d) {
            TLRPC.TL_messages_stickerSet r0 = i57.e0(this.b).r0("EmojiAnimations");
            this.c = r0;
            if (r0 == null) {
                r0 = i57.e0(this.b).p0("EmojiAnimations");
                this.c = r0;
            }
            if (r0 == null) {
                i57.e0(this.b).f1("EmojiAnimations", false, true);
            }
            if (this.c != null) {
                HashMap hashMap = new HashMap();
                for (int i = 0; i < this.c.documents.size(); i++) {
                    hashMap.put(Long.valueOf(this.c.documents.get(i).id), this.c.documents.get(i));
                }
                for (int i2 = 0; i2 < this.c.packs.size(); i2++) {
                    TLRPC.TL_stickerPack tL_stickerPack = this.c.packs.get(i2);
                    if (!Q.contains(tL_stickerPack.emoticon) && tL_stickerPack.documents.size() > 0) {
                        String str = tL_stickerPack.emoticon;
                        HashSet hashSet = P;
                        hashSet.add(str);
                        ArrayList arrayList = new ArrayList();
                        String str2 = tL_stickerPack.emoticon;
                        HashMap hashMap2 = this.e;
                        hashMap2.put(str2, arrayList);
                        for (int i3 = 0; i3 < tL_stickerPack.documents.size(); i3++) {
                            arrayList.add((TLRPC.Document) hashMap.get(tL_stickerPack.documents.get(i3)));
                        }
                        if (tL_stickerPack.emoticon.equals("❤")) {
                            String[] strArr = {"🧡", "💛", "💚", "💙", "💜", "🖤", "🤍", "🤎"};
                            for (int i4 = 0; i4 < 8; i4++) {
                                String str3 = strArr[i4];
                                hashSet.add(str3);
                                hashMap2.put(str3, arrayList);
                            }
                        }
                    }
                }
                this.d = true;
            }
        }
    }

    public final void c() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i < arrayList.size()) {
                ((v24) arrayList.get(i)).r.J();
                if (((v24) arrayList.get(i)).j != null) {
                    ((v24) arrayList.get(i)).j.d(this.K);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, qh7 qh7Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        boolean z4;
        boolean z5;
        Random random;
        long j;
        TLRPC.Document document2;
        int intValue;
        Boolean bool;
        TLRPC.VideoSize J1;
        boolean z6;
        String str2;
        int intValue2;
        b24 b24Var;
        int intValue3;
        String str3;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        int i3 = i2;
        if (qh7Var != null && qh7Var.h4()) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (qh7Var != null && qh7Var.Q0() != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 || z4 || P.contains(str)) {
            ArrayList arrayList = (ArrayList) this.e.get(str);
            if (z5 || ((arrayList != null && !arrayList.isEmpty()) || z4)) {
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    ArrayList arrayList2 = this.J;
                    if (i4 < arrayList2.size()) {
                        if (((v24) arrayList2.get(i4)).p == i) {
                            i5++;
                            if (!z5 && (((v24) arrayList2.get(i4)).r.x() == null || ((v24) arrayList2.get(i4)).r.x().u())) {
                                return false;
                            }
                        }
                        if (((v24) arrayList2.get(i4)).q != null && document != null && ((v24) arrayList2.get(i4)).q.id == document.id) {
                            i6++;
                        }
                        i4++;
                    } else if (z && z4 && i5 > 0) {
                        u51 u51Var = u51.x;
                        if (u51Var != null && u51Var.b == qh7Var.i1()) {
                            return false;
                        }
                        TLRPC.InputStickerSet n1 = qh7.n1(qh7Var.k);
                        if (n1.short_name != null) {
                            tL_messages_stickerSet = i57.e0(this.b).r0(n1.short_name);
                        } else {
                            tL_messages_stickerSet = null;
                        }
                        if (tL_messages_stickerSet == null) {
                            tL_messages_stickerSet = i57.e0(this.b).q0(n1.id);
                        }
                        if (tL_messages_stickerSet == null) {
                            TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
                            tLMethod_messages_getStickerSet.stickerset = n1;
                            ConnectionsManager.getInstance(this.b).sendRequest(tLMethod_messages_getStickerSet, new ln(this, qh7Var, (byte) 29));
                            return false;
                        }
                        o(tL_messages_stickerSet, qh7Var);
                        return false;
                    } else if (i5 >= 4) {
                        return false;
                    } else {
                        Random random2 = this.h;
                        if (z5) {
                            TLRPC.TL_availableEffect Q0 = qh7Var.Q0();
                            TLRPC.messages_AvailableEffects G0 = cq7.w1(this.b).G0();
                            if (G0 == null) {
                                return false;
                            }
                            j = 0;
                            long j2 = Q0.effect_animation_id;
                            if (j2 == 0) {
                                j2 = Q0.effect_sticker_id;
                            }
                            random = random2;
                            int i7 = 0;
                            while (true) {
                                if (i7 < G0.documents.size()) {
                                    document2 = G0.documents.get(i7);
                                    long j3 = j2;
                                    if (document2 != null && document2.id == j3) {
                                        break;
                                    }
                                    i7++;
                                    j2 = j3;
                                } else {
                                    document2 = null;
                                    break;
                                }
                            }
                            if (document2 == null) {
                                return false;
                            }
                            if (Q0.effect_sticker_id != 0) {
                                J1 = qh7.J1(document2);
                                if (J1 != null) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                            }
                            J1 = null;
                        } else {
                            random = random2;
                            j = 0;
                            if (z4) {
                                document2 = qh7Var.I0();
                                J1 = qh7.J1(qh7Var.I0());
                            } else {
                                if (qh7Var != null && qh7Var.P2()) {
                                    if (i3 >= 0 && i3 <= arrayList.size() - 1) {
                                        intValue = i3;
                                    } else {
                                        ArrayList arrayList3 = new ArrayList();
                                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                            TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i8);
                                            if (document3 != null) {
                                                HashMap hashMap = this.O;
                                                if (hashMap != null) {
                                                    bool = (Boolean) hashMap.get(Long.valueOf(document3.id));
                                                } else {
                                                    bool = null;
                                                }
                                                if (bool != null && bool.booleanValue()) {
                                                    arrayList3.add(Integer.valueOf(i8));
                                                }
                                            }
                                        }
                                        if (arrayList3.isEmpty()) {
                                            intValue = Math.abs(random.nextInt()) % arrayList.size();
                                        } else {
                                            intValue = ((Integer) arrayList3.get(Math.abs(random.nextInt()) % arrayList3.size())).intValue();
                                        }
                                    }
                                    document2 = (TLRPC.Document) arrayList.get(intValue);
                                    i3 = intValue;
                                } else {
                                    if (i3 < 0 || i3 > arrayList.size() - 1) {
                                        i3 = Math.abs(random.nextInt()) % arrayList.size();
                                    }
                                    document2 = (TLRPC.Document) arrayList.get(i3);
                                }
                                J1 = null;
                            }
                        }
                        if (document2 == null && J1 == null) {
                            return false;
                        }
                        v24 v24Var = new v24();
                        v24Var.h = z4;
                        v24Var.i = z5;
                        if (!z5) {
                            v24Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            v24Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        v24Var.p = i;
                        v24Var.q = document2;
                        v24Var.m = z3;
                        ImageReceiver imageReceiver = v24Var.r;
                        imageReceiver.x0 = true;
                        imageReceiver.w0 = z;
                        if (xwa.o() > 1) {
                            boolean z7 = e41.a;
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        int i9 = i3;
                        HashMap hashMap2 = this.f;
                        boolean z8 = z4;
                        if (J1 == null) {
                            int f3 = f();
                            boolean z9 = z6;
                            Integer num = (Integer) hashMap2.get(Long.valueOf(document2.id));
                            if (num == null) {
                                intValue3 = 0;
                            } else {
                                intValue3 = num.intValue();
                            }
                            int i10 = intValue3 + 1;
                            hashMap2.put(Long.valueOf(document2.id), Integer.valueOf(i10));
                            tz5 b = tz5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(i10);
                            sb.append("_");
                            imageReceiver.y1 = bxb.j(sb, v24Var.p, "_");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f3);
                            sb2.append("_");
                            sb2.append(f3);
                            if (!z9) {
                                str3 = "";
                            } else {
                                str3 = "_pcache";
                            }
                            sb2.append(str3);
                            v24Var.r.c0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.k1 = new u24(this, v24Var, z, qh7Var);
                            if (imageReceiver.x() != null) {
                                imageReceiver.x().J(0, false, true);
                            }
                        } else {
                            boolean z10 = z6;
                            int f4 = f();
                            if (i6 > 0) {
                                Integer num2 = (Integer) hashMap2.get(Long.valueOf(document2.id));
                                if (num2 == null) {
                                    intValue2 = 0;
                                } else {
                                    intValue2 = num2.intValue();
                                }
                                hashMap2.put(Long.valueOf(document2.id), Integer.valueOf((intValue2 + 1) % 4));
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(intValue2);
                                sb3.append("_");
                                imageReceiver.y1 = bxb.j(sb3, v24Var.p, "_");
                            }
                            v24Var.q = document2;
                            tz5 d = tz5.d(J1, document2);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(f4);
                            sb4.append("_");
                            sb4.append(f4);
                            if (!z10) {
                                str2 = "";
                            } else {
                                str2 = "_pcache";
                            }
                            sb4.append(str2);
                            v24Var.r.c0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.l0(Integer.MAX_VALUE);
                        imageReceiver.L(0);
                        if (imageReceiver.x() != null) {
                            if (v24Var.h) {
                                imageReceiver.x().J(0, false, true);
                            }
                            imageReceiver.x().start();
                        }
                        arrayList2.add(v24Var);
                        imageReceiver.H();
                        FrameLayout frameLayout = this.K;
                        imageReceiver.o0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z8 && yuc.h(this.b).n != this.M) {
                            int i11 = this.r;
                            if (i11 != 0 && i11 != i && (b24Var = this.H) != null) {
                                cn.r(b24Var);
                                this.H.run();
                            }
                            this.r = i;
                            this.w = str;
                            int i12 = (this.s > j ? 1 : (this.s == j ? 0 : -1));
                            ArrayList arrayList4 = this.y;
                            ArrayList arrayList5 = this.x;
                            if (i12 == 0) {
                                this.s = System.currentTimeMillis();
                                arrayList5.clear();
                                arrayList4.clear();
                                arrayList5.add(Long.valueOf(j));
                                arrayList4.add(Integer.valueOf(i9));
                            } else {
                                arrayList5.add(Long.valueOf(System.currentTimeMillis() - this.s));
                                arrayList4.add(Integer.valueOf(i9));
                            }
                            b24 b24Var2 = this.H;
                            if (b24Var2 != null) {
                                cn.r(b24Var2);
                                this.H = null;
                            }
                            b24 b24Var3 = new b24(this, (byte) 3);
                            this.H = b24Var3;
                            cn.h3(b24Var3, 500L);
                        }
                        if (z2) {
                            cq7.w1(this.b).V4(11, 0, this.M, this.N, str);
                            return true;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Integer H1;
        if (i == v28.A0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = v28.c5;
        long j = this.M;
        if (i == i3) {
            if (this.a != null) {
                long longValue = ((Long) objArr[0]).longValue();
                TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = (TLRPC.TL_sendMessageEmojiInteraction) objArr[1];
                if (longValue == j && P.contains(tL_sendMessageEmojiInteraction.emoticon)) {
                    int i4 = tL_sendMessageEmojiInteraction.msg_id;
                    if (tL_sendMessageEmojiInteraction.interaction.data != null) {
                        try {
                            JSONArray jSONArray = new JSONObject(tL_sendMessageEmojiInteraction.interaction.data).getJSONArray("a");
                            for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i5);
                                cn.h3(new t24(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        } else if (i == 2 && (H1 = cq7.w1(this.b).H1(j, this.N)) != null && H1.intValue() == 5) {
            d25 d25Var = this.I;
            if (d25Var != null) {
                cn.r(d25Var);
            }
            this.I = null;
        }
    }

    public final void e(Canvas canvas) {
        ArrayList arrayList;
        float f;
        boolean z;
        boolean z2;
        float f2;
        boolean z3;
        boolean z4;
        qh7 qh7Var;
        ImageReceiver imageReceiver;
        float f3;
        if (!this.J.isEmpty()) {
            int i = 0;
            while (true) {
                int size = this.J.size();
                arrayList = this.J;
                if (i >= size) {
                    break;
                }
                v24 v24Var = (v24) arrayList.get(i);
                if (this.a != null) {
                    v24Var.c = false;
                    int i2 = 0;
                    while (true) {
                        if (i2 < this.L.getChildCount()) {
                            View childAt = this.L.getChildAt(i2);
                            if (childAt instanceof dg2) {
                                dg2 dg2Var = (dg2) childAt;
                                qh7Var = dg2Var.getMessageObject();
                                imageReceiver = dg2Var.getPhotoImage();
                            } else if (childAt instanceof do1) {
                                do1 do1Var = (do1) childAt;
                                qh7Var = do1Var.getMessageObject();
                                imageReceiver = do1Var.getPhotoImage();
                            } else {
                                qh7Var = null;
                                imageReceiver = null;
                            }
                            if (qh7Var != null && qh7Var.i1() == v24Var.p) {
                                v24Var.c = true;
                                float x = childAt.getX() + this.L.getX();
                                float y = childAt.getY() + this.L.getY();
                                f2 = childAt.getY();
                                float f4 = imageReceiver.Q0;
                                v24Var.d = f4;
                                f = 3.0f;
                                v24Var.e = imageReceiver.R0;
                                if (v24Var.i && (childAt instanceof dg2)) {
                                    dg2 dg2Var2 = (dg2) childAt;
                                    float f5 = (f() * cn.p) / 1.3f;
                                    float f6 = f5 / 3.0f;
                                    v24Var.d = f6;
                                    v24Var.e = f6;
                                    float timeX = dg2Var2.getTimeX() + x;
                                    float f7 = f5 / 2.0f;
                                    v24Var.a = Utilities.i(timeX - f7, cn.q.x - f5, 0.0f);
                                    v24Var.b = (dg2Var2.getTimeY() + y) - f7;
                                } else {
                                    boolean z5 = v24Var.h;
                                    float f8 = x + imageReceiver.O0;
                                    if (z5) {
                                        v24Var.a = f8;
                                        v24Var.b = y + imageReceiver.P0;
                                    } else {
                                        float f9 = y + imageReceiver.P0;
                                        if (v24Var.m) {
                                            f3 = ((-f4) * 2.0f) + cn.M(24.0f) + f8;
                                        } else {
                                            f3 = (-cn.M(24.0f)) + f8;
                                        }
                                        v24Var.a = f3;
                                        v24Var.b = f9 - imageReceiver.Q0;
                                    }
                                }
                            } else {
                                i2++;
                            }
                        } else {
                            f = 3.0f;
                            f2 = 0.0f;
                            break;
                        }
                    }
                    if (!v24Var.c || v24Var.e + f2 < this.a.X9 || f2 > this.L.getMeasuredHeight() - this.a.jb) {
                        v24Var.n = true;
                    }
                    if (v24Var.h) {
                        float f10 = v24Var.e / 2.0f;
                        if (this.L.getMeasuredHeight() - f2 <= f10) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((f2 - this.a.X9) + f10 <= 0.0f) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z3 || z4) {
                            v24Var.n = true;
                        }
                    }
                    if (v24Var.n) {
                        float f11 = v24Var.o;
                        if (f11 != 1.0f) {
                            float i3 = Utilities.i(f11 + 0.10666667f, 1.0f, 0.0f);
                            v24Var.o = i3;
                            v24Var.r.setAlpha(1.0f - i3);
                            this.a.q1.invalidate();
                        }
                    }
                } else {
                    f = 3.0f;
                    g(v24Var);
                }
                if (!v24Var.l && v24Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (v24Var.h && !v24Var.i) {
                        float f12 = v24Var.e;
                        float f13 = 1.49926f * f12;
                        float f14 = 0.0546875f * f13;
                        float f15 = (((f12 / 2.0f) + v24Var.b) - (f13 / 2.0f)) - (0.00279f * f13);
                        boolean z6 = v24Var.m;
                        ImageReceiver imageReceiver2 = v24Var.r;
                        float f16 = v24Var.a;
                        if (!z6) {
                            imageReceiver2.h0(f16 - f14, f15, f13, f13);
                        } else {
                            imageReceiver2.h0(((f16 + v24Var.d) - f13) + f14, f15, f13, f13);
                        }
                        if (!v24Var.m) {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, v24Var.r.q(), v24Var.r.r());
                            v24Var.r.g(canvas);
                            canvas.restore();
                        } else {
                            v24Var.r.g(canvas);
                        }
                    } else {
                        tn tnVar = v24Var.j;
                        if (tnVar != null) {
                            float f17 = v24Var.a + v24Var.f;
                            float f18 = v24Var.b + v24Var.g;
                            float f19 = v24Var.d * f;
                            tnVar.e((int) f17, (int) f18, (int) (f17 + f19), (int) (f18 + f19));
                            v24Var.j.b(canvas);
                        } else {
                            ImageReceiver imageReceiver3 = v24Var.r;
                            float f20 = v24Var.a + v24Var.f;
                            float f21 = v24Var.b + v24Var.g;
                            float f22 = v24Var.d * f;
                            imageReceiver3.h0(f20, f21, f22, f22);
                            if (!v24Var.m) {
                                canvas.save();
                                canvas.scale(-1.0f, 1.0f, v24Var.r.q(), v24Var.r.r());
                                v24Var.r.g(canvas);
                                canvas.restore();
                            } else {
                                v24Var.r.g(canvas);
                            }
                        }
                    }
                }
                tn tnVar2 = v24Var.j;
                if (tnVar2 != null) {
                    z2 = tnVar2.c();
                } else if (v24Var.l && v24Var.r.x() != null && v24Var.r.x().e0 >= v24Var.r.x().e[0] - 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (v24Var.o != 1.0f && !z2 && !z) {
                    if (v24Var.r.x() != null && v24Var.r.x().m0) {
                        v24Var.l = true;
                    } else if (v24Var.r.x() != null && !v24Var.r.x().m0) {
                        v24Var.r.x().J(0, true, false);
                        v24Var.r.x().start();
                    }
                } else {
                    v24 v24Var2 = (v24) this.J.remove(i);
                    if (v24Var.h && v24Var.r.x() != null) {
                        v24Var2.r.x().J(0, true, true);
                    }
                    v24Var2.r.J();
                    tn tnVar3 = v24Var2.j;
                    if (tnVar3 != null) {
                        tnVar3.d(this.K);
                    }
                    i--;
                }
                i++;
            }
            if (arrayList.isEmpty()) {
                h();
            }
            this.K.invalidate();
        }
    }

    public final void i() {
        this.n = true;
        b();
        v28.f(this.b).b(this, v28.A0);
        v28.f(this.b).b(this, v28.c5);
        v28.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i < arrayList.size()) {
                ((v24) arrayList.get(i)).r.H();
                if (((v24) arrayList.get(i)).j != null) {
                    ((v24) arrayList.get(i)).j.f(this.K);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void j() {
        int i = 0;
        this.n = false;
        v28.f(this.b).n(this, v28.A0);
        v28.f(this.b).n(this, v28.c5);
        v28.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.J;
            if (i < arrayList.size()) {
                ((v24) arrayList.get(i)).r.J();
                if (((v24) arrayList.get(i)).j != null) {
                    ((v24) arrayList.get(i)).j.d(this.K);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final void k(dg2 dg2Var, wx1 wx1Var, boolean z) {
        TLRPC.Document W;
        if (!wx1Var.B() && dg2Var.getMessageObject() != null && dg2Var.getMessageObject().i1() >= 0) {
            if (dg2Var.getMessageObject().h4() || wx1Var.f != null) {
                boolean n = n(dg2Var, -1, z, false);
                if (z && n) {
                    String c2 = dg2Var.getMessageObject().c2();
                    if (!l44.a(c2) && !"🍑".equals(c2) && !"⚰".equals(c2) && !dg2Var.getMessageObject().h4() && !dg2Var.getMessageObject().P2()) {
                        try {
                            dg2Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                }
                if (!dg2Var.getMessageObject().h4() && dg2Var.getEffect() == null && (z || dg2Var.getMessageObject().o == null)) {
                    Integer H1 = cq7.w1(this.b).H1(this.M, this.N);
                    if ((H1 == null || H1.intValue() != 5) && this.I == null && n) {
                        u51 u51Var = u51.x;
                        if ((u51Var == null || !u51Var.m) && xwa.Z0 > 0 && yuc.h(this.b).e() != wx1Var.f.id) {
                            xwa.Z0--;
                            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", xwa.Z0).apply();
                            if (dg2Var.getMessageObject().P2()) {
                                W = dg2Var.getMessageObject().I0();
                            } else {
                                W = i57.e0(this.b).W(dg2Var.getMessageObject().c2());
                            }
                            dmb dmbVar = new dmb(wx1Var.getParentActivity(), null, 1, -1, W, wx1Var.getResourceProvider());
                            dmbVar.c.setVisibility(8);
                            dmbVar.b.setText(s24.m(cn.W2(uo6.a0("EmojiInteractionTapHint", null, 2131751100, wx1Var.f.first_name)), dmbVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                            dmbVar.b.setTypeface(null);
                            dmbVar.b.setMaxLines(3);
                            dmbVar.b.setSingleLine(false);
                            d25 d25Var = new d25((Object) this, (Object) u51.g(wx1Var, dmbVar, 2750), false, (byte) 7);
                            this.I = d25Var;
                            cn.h3(d25Var, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                dg2Var.getMessageObject().R = false;
                dg2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                wx1Var.getMessagesStorage().c2(this.M, dg2Var.getMessageObject().k);
            }
        }
    }

    public final void l(dg2 dg2Var) {
        ArrayList arrayList;
        qh7 messageObject = dg2Var.getMessageObject();
        if (!messageObject.h4()) {
            String c2 = messageObject.c2();
            if (c2 == null) {
                c2 = messageObject.k.message;
            }
            String p = p(c2);
            if (P.contains(p) && (arrayList = (ArrayList) this.e.get(p)) != null && !arrayList.isEmpty()) {
                int min = Math.min(1, arrayList.size());
                for (int i = 0; i < min; i++) {
                    m((TLRPC.Document) arrayList.get(i));
                }
            }
        }
    }

    public final void m(TLRPC.Document document) {
        if (document != null) {
            HashMap hashMap = this.O;
            if (hashMap != null && hashMap.containsKey(Long.valueOf(document.id))) {
                return;
            }
            HashMap hashMap2 = this.O;
            if (hashMap2 == null) {
                hashMap2 = new HashMap();
                this.O = hashMap2;
            }
            hashMap2.put(Long.valueOf(document.id), Boolean.TRUE);
            i57.e0(this.b).o1(tz5.b(document), 2);
        }
    }

    public final boolean n(dg2 dg2Var, int i, boolean z, boolean z2) {
        if (dg2Var != null && this.J.size() <= 12) {
            qh7 messageObject = dg2Var.getMessageObject();
            if (dg2Var.getEffect() != null || dg2Var.getPhotoImage().D()) {
                String c2 = messageObject.c2();
                if (c2 == null) {
                    c2 = messageObject.k.message;
                }
                if (dg2Var.getEffect() != null || c2 != null) {
                    float f = dg2Var.getPhotoImage().R0;
                    float f2 = dg2Var.getPhotoImage().Q0;
                    if (dg2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
                        return d(p(c2), dg2Var.getMessageObject().i1(), dg2Var.getMessageObject().I0(), messageObject, i, z, z2, f2, f, dg2Var.getMessageObject().a4());
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, qh7 qh7Var) {
        wx1 wx1Var = this.a;
        if (wx1Var != null && !cq7.w1(this.b).S3() && wx1Var.getParentActivity() != null) {
            dmb dmbVar = new dmb(this.K.getContext(), null, 1, -1, qh7Var.I0(), wx1Var.getResourceProvider());
            dmbVar.b.setText(tL_messages_stickerSet.set.title);
            dmbVar.c.setText(uo6.M0(2131746514, null));
            s51 s51Var = new s51(wx1Var.getResourceProvider(), wx1Var.getParentActivity(), true);
            dmbVar.setButton(s51Var);
            s51Var.b = new bk3(this, qh7Var, (byte) 29);
            s51Var.e(uo6.M0(2131743009, null));
            u51 g = u51.g(wx1Var, dmbVar, 2750);
            g.b = qh7Var.i1();
            g.j();
        }
    }

    public void h() {
    }

    public void g(v24 v24Var) {
    }

    public w24(int i, FrameLayout frameLayout) {
        this.K = frameLayout;
        this.b = i;
    }
}
