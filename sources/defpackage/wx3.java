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
public class wx3 implements as7 {
    public static final HashSet M = new HashSet();
    public static final HashSet N;
    public bf3 E;
    public pv4 F;
    public final FrameLayout H;
    public final wr1 I;
    public final long J;
    public final long K;
    public HashMap L;
    public final bw1 a;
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
    public final ArrayList G = new ArrayList();

    static {
        HashSet hashSet = new HashSet();
        N = hashSet;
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

    public wx3(bw1 bw1Var, FrameLayout frameLayout, wr1 wr1Var, int i, long j, long j2) {
        this.a = bw1Var;
        this.H = frameLayout;
        this.I = wr1Var;
        this.b = i;
        this.J = j;
        this.K = j2;
    }

    public static boolean a(ld2 ld2Var, float f, int i) {
        float s = ld2Var.getPhotoImage().s() + ld2Var.getY();
        if (s > f && s < i) {
            return true;
        }
        return false;
    }

    public static int f() {
        float min;
        float f;
        if (ol.P1()) {
            min = ol.Q0();
            f = 0.4f;
        } else {
            Point point = ol.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / ol.p);
    }

    public static java.lang.String p(java.lang.String r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx3.p(java.lang.String):java.lang.String");
    }

    public final void b() {
        if (!this.d) {
            TLRPC.TL_messages_stickerSet q0 = hw6.d0(this.b).q0("EmojiAnimations");
            this.c = q0;
            if (q0 == null) {
                q0 = hw6.d0(this.b).o0("EmojiAnimations");
                this.c = q0;
            }
            if (q0 == null) {
                hw6.d0(this.b).e1("EmojiAnimations", false, true);
            }
            if (this.c != null) {
                HashMap hashMap = new HashMap();
                for (int i = 0; i < this.c.documents.size(); i++) {
                    hashMap.put(Long.valueOf(this.c.documents.get(i).id), this.c.documents.get(i));
                }
                for (int i2 = 0; i2 < this.c.packs.size(); i2++) {
                    TLRPC.TL_stickerPack tL_stickerPack = this.c.packs.get(i2);
                    if (!N.contains(tL_stickerPack.emoticon) && tL_stickerPack.documents.size() > 0) {
                        String str = tL_stickerPack.emoticon;
                        HashSet hashSet = M;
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
            ArrayList arrayList = this.G;
            if (i < arrayList.size()) {
                ((vx3) arrayList.get(i)).r.K();
                if (((vx3) arrayList.get(i)).j != null) {
                    ((vx3) arrayList.get(i)).j.d(this.H);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, t87 t87Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        boolean z4;
        boolean z5;
        Random random;
        TLRPC.Document document2;
        boolean z6;
        TLRPC.VideoSize videoSize;
        int intValue;
        Random random2;
        Boolean bool;
        boolean z7;
        String str2;
        int intValue2;
        bf3 bf3Var;
        int intValue3;
        String str3;
        boolean z8;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        int i3 = i2;
        if (t87Var != null && t87Var.V3()) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (t87Var != null && t87Var.M0() != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 || z4 || M.contains(str)) {
            ArrayList arrayList = (ArrayList) this.e.get(str);
            if (z5 || ((arrayList != null && !arrayList.isEmpty()) || z4)) {
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    ArrayList arrayList2 = this.G;
                    if (i4 < arrayList2.size()) {
                        if (((vx3) arrayList2.get(i4)).p == i) {
                            i5++;
                            if (!z5 && (((vx3) arrayList2.get(i4)).r.y() == null || ((vx3) arrayList2.get(i4)).r.y().t())) {
                                return false;
                            }
                        }
                        if (((vx3) arrayList2.get(i4)).q != null && document != null && ((vx3) arrayList2.get(i4)).q.id == document.id) {
                            i6++;
                        }
                        i4++;
                    } else if (z && z4 && i5 > 0) {
                        t31 t31Var = t31.x;
                        if (t31Var != null && t31Var.b == t87Var.e1()) {
                            return false;
                        }
                        TLRPC.InputStickerSet j1 = t87.j1(t87Var.k);
                        if (j1.short_name != null) {
                            tL_messages_stickerSet = hw6.d0(this.b).q0(j1.short_name);
                        } else {
                            tL_messages_stickerSet = null;
                        }
                        if (tL_messages_stickerSet == null) {
                            tL_messages_stickerSet = hw6.d0(this.b).p0(j1.id);
                        }
                        if (tL_messages_stickerSet == null) {
                            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                            tL_messages_getStickerSet.stickerset = j1;
                            ConnectionsManager.getInstance(this.b).sendRequest(tL_messages_getStickerSet, new xl(this, t87Var, (byte) 29));
                            return false;
                        }
                        o(tL_messages_stickerSet, t87Var);
                        return false;
                    } else if (i5 >= 4) {
                        return false;
                    } else {
                        Random random3 = this.h;
                        if (z5) {
                            TLRPC.TL_availableEffect M0 = t87Var.M0();
                            TLRPC.messages_AvailableEffects E0 = zg7.s1(this.b).E0();
                            if (E0 == null) {
                                return false;
                            }
                            boolean z9 = z4;
                            long j = M0.effect_animation_id;
                            if (j == 0) {
                                j = M0.effect_sticker_id;
                            }
                            int i7 = 0;
                            while (true) {
                                if (i7 < E0.documents.size()) {
                                    document2 = E0.documents.get(i7);
                                    long j2 = j;
                                    if (document2 != null && document2.id == j2) {
                                        break;
                                    }
                                    i7++;
                                    j = j2;
                                } else {
                                    document2 = null;
                                    break;
                                }
                            }
                            if (document2 == null) {
                                return false;
                            }
                            if (M0.effect_sticker_id != 0) {
                                videoSize = t87.F1(document2);
                                if (videoSize != null) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                            } else {
                                z8 = z9;
                                videoSize = null;
                            }
                            z6 = z8;
                            random = random3;
                        } else {
                            boolean z10 = z4;
                            if (z10) {
                                document2 = t87Var.F0();
                                videoSize = t87.F1(t87Var.F0());
                                random = random3;
                                z6 = z10;
                            } else {
                                if (t87Var != null && t87Var.F2()) {
                                    if (i3 >= 0 && i3 <= arrayList.size() - 1) {
                                        intValue = i3;
                                        random = random3;
                                    } else {
                                        ArrayList arrayList3 = new ArrayList();
                                        int i8 = 0;
                                        while (i8 < arrayList.size()) {
                                            TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i8);
                                            if (document3 == null) {
                                                random2 = random3;
                                            } else {
                                                HashMap hashMap = this.L;
                                                random2 = random3;
                                                if (hashMap != null) {
                                                    bool = (Boolean) hashMap.get(Long.valueOf(document3.id));
                                                } else {
                                                    bool = null;
                                                }
                                                if (bool != null && bool.booleanValue()) {
                                                    arrayList3.add(Integer.valueOf(i8));
                                                }
                                            }
                                            i8++;
                                            random3 = random2;
                                        }
                                        random = random3;
                                        if (arrayList3.isEmpty()) {
                                            intValue = Math.abs(random.nextInt()) % arrayList.size();
                                        } else {
                                            intValue = ((Integer) arrayList3.get(Math.abs(random.nextInt()) % arrayList3.size())).intValue();
                                        }
                                    }
                                    document2 = (TLRPC.Document) arrayList.get(intValue);
                                    i3 = intValue;
                                } else {
                                    random = random3;
                                    if (i3 < 0 || i3 > arrayList.size() - 1) {
                                        i3 = Math.abs(random.nextInt()) % arrayList.size();
                                    }
                                    document2 = (TLRPC.Document) arrayList.get(i3);
                                }
                                z6 = z10;
                                videoSize = null;
                            }
                        }
                        if (document2 == null && videoSize == null) {
                            return false;
                        }
                        vx3 vx3Var = new vx3();
                        vx3Var.h = z6;
                        vx3Var.i = z5;
                        if (!z5) {
                            vx3Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            vx3Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        vx3Var.p = i;
                        vx3Var.q = document2;
                        vx3Var.m = z3;
                        ImageReceiver imageReceiver = vx3Var.r;
                        imageReceiver.u0 = true;
                        imageReceiver.t0 = z;
                        if (mka.o() > 1) {
                            boolean z11 = d21.a;
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        int i9 = i3;
                        HashMap hashMap2 = this.f;
                        boolean z12 = z6;
                        if (videoSize == null) {
                            int f3 = f();
                            Integer num = (Integer) hashMap2.get(Long.valueOf(document2.id));
                            if (num == null) {
                                intValue3 = 0;
                            } else {
                                intValue3 = num.intValue();
                            }
                            int i10 = intValue3 + 1;
                            hashMap2.put(Long.valueOf(document2.id), Integer.valueOf(i10));
                            dr5 b = dr5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(i10);
                            sb.append("_");
                            imageReceiver.w1 = dn9.l(sb, vx3Var.p, "_");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f3);
                            sb2.append("_");
                            sb2.append(f3);
                            if (!z7) {
                                str3 = "";
                            } else {
                                str3 = "_pcache";
                            }
                            sb2.append(str3);
                            vx3Var.r.d0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.h1 = new ux3(this, vx3Var, z, t87Var);
                            if (imageReceiver.y() != null) {
                                imageReceiver.y().I(0, false, true);
                            }
                        } else {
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
                                imageReceiver.w1 = dn9.l(sb3, vx3Var.p, "_");
                            }
                            vx3Var.q = document2;
                            dr5 d = dr5.d(videoSize, document2);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(f4);
                            sb4.append("_");
                            sb4.append(f4);
                            if (!z7) {
                                str2 = "";
                            } else {
                                str2 = "_pcache";
                            }
                            sb4.append(str2);
                            vx3Var.r.d0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.m0(Integer.MAX_VALUE);
                        imageReceiver.M(0);
                        if (imageReceiver.y() != null) {
                            if (vx3Var.h) {
                                imageReceiver.y().I(0, false, true);
                            }
                            imageReceiver.y().start();
                        }
                        arrayList2.add(vx3Var);
                        imageReceiver.I();
                        FrameLayout frameLayout = this.H;
                        imageReceiver.p0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z12 && ygc.h(this.b).n != this.J) {
                            int i11 = this.r;
                            if (i11 != 0 && i11 != i && (bf3Var = this.E) != null) {
                                ol.r(bf3Var);
                                this.E.run();
                            }
                            this.r = i;
                            this.w = str;
                            int i12 = (this.s > 0L ? 1 : (this.s == 0L ? 0 : -1));
                            ArrayList arrayList4 = this.y;
                            ArrayList arrayList5 = this.x;
                            if (i12 == 0) {
                                this.s = System.currentTimeMillis();
                                arrayList5.clear();
                                arrayList4.clear();
                                arrayList5.add(0L);
                                arrayList4.add(Integer.valueOf(i9));
                            } else {
                                arrayList5.add(Long.valueOf(System.currentTimeMillis() - this.s));
                                arrayList4.add(Integer.valueOf(i9));
                            }
                            bf3 bf3Var2 = this.E;
                            if (bf3Var2 != null) {
                                ol.r(bf3Var2);
                                this.E = null;
                            }
                            bf3 bf3Var3 = new bf3(this, (byte) 29);
                            this.E = bf3Var3;
                            ol.e3(bf3Var3, 500L);
                        }
                        if (z2) {
                            zg7.s1(this.b).O4(11, 0, this.J, this.K, str);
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
        Integer D1;
        if (i == es7.y0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = es7.W4;
        long j = this.J;
        if (i == i3) {
            if (this.a != null) {
                long longValue = ((Long) objArr[0]).longValue();
                TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = (TLRPC.TL_sendMessageEmojiInteraction) objArr[1];
                if (longValue == j && M.contains(tL_sendMessageEmojiInteraction.emoticon)) {
                    int i4 = tL_sendMessageEmojiInteraction.msg_id;
                    if (tL_sendMessageEmojiInteraction.interaction.data != null) {
                        try {
                            JSONArray jSONArray = new JSONObject(tL_sendMessageEmojiInteraction.interaction.data).getJSONArray("a");
                            for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i5);
                                ol.e3(new tx3(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        } else if (i == 2 && (D1 = zg7.s1(this.b).D1(j, this.K)) != null && D1.intValue() == 5) {
            pv4 pv4Var = this.F;
            if (pv4Var != null) {
                ol.r(pv4Var);
            }
            this.F = null;
        }
    }

    public final void e(Canvas canvas) {
        ArrayList arrayList;
        float f;
        float f2;
        boolean z;
        boolean z2;
        float f3;
        boolean z3;
        boolean z4;
        ImageReceiver imageReceiver;
        t87 t87Var;
        float f4;
        if (!this.G.isEmpty()) {
            int i = 0;
            while (true) {
                int size = this.G.size();
                arrayList = this.G;
                if (i >= size) {
                    break;
                }
                vx3 vx3Var = (vx3) arrayList.get(i);
                if (this.a != null) {
                    vx3Var.c = false;
                    int i2 = 0;
                    while (true) {
                        if (i2 < this.I.getChildCount()) {
                            View childAt = this.I.getChildAt(i2);
                            if (childAt instanceof ld2) {
                                ld2 ld2Var = (ld2) childAt;
                                t87Var = ld2Var.getMessageObject();
                                imageReceiver = ld2Var.getPhotoImage();
                            } else if (childAt instanceof em1) {
                                em1 em1Var = (em1) childAt;
                                t87Var = em1Var.getMessageObject();
                                imageReceiver = em1Var.getPhotoImage();
                            } else {
                                imageReceiver = null;
                                t87Var = null;
                            }
                            if (t87Var != null && t87Var.e1() == vx3Var.p) {
                                vx3Var.c = true;
                                float x = childAt.getX() + this.I.getX();
                                float y = childAt.getY() + this.I.getY();
                                f3 = childAt.getY();
                                f = 3.0f;
                                float f5 = imageReceiver.N0;
                                vx3Var.d = f5;
                                f2 = 2.0f;
                                vx3Var.e = imageReceiver.O0;
                                if (vx3Var.i && (childAt instanceof ld2)) {
                                    ld2 ld2Var2 = (ld2) childAt;
                                    float f6 = (f() * ol.p) / 1.3f;
                                    float f7 = f6 / 3.0f;
                                    vx3Var.d = f7;
                                    vx3Var.e = f7;
                                    float f8 = f6 / 2.0f;
                                    vx3Var.a = Utilities.i((ld2Var2.getTimeX() + x) - f8, ol.q.x - f6, 0.0f);
                                    vx3Var.b = (ld2Var2.getTimeY() + y) - f8;
                                } else {
                                    boolean z5 = vx3Var.h;
                                    float f9 = x + imageReceiver.L0;
                                    if (z5) {
                                        vx3Var.a = f9;
                                        vx3Var.b = y + imageReceiver.M0;
                                    } else {
                                        float f10 = y + imageReceiver.M0;
                                        if (vx3Var.m) {
                                            f4 = ((-f5) * 2.0f) + ol.M(24.0f) + f9;
                                        } else {
                                            f4 = (-ol.M(24.0f)) + f9;
                                        }
                                        vx3Var.a = f4;
                                        vx3Var.b = f10 - imageReceiver.N0;
                                    }
                                }
                            } else {
                                i2++;
                            }
                        } else {
                            f = 3.0f;
                            f2 = 2.0f;
                            f3 = 0.0f;
                            break;
                        }
                    }
                    if (!vx3Var.c || vx3Var.e + f3 < this.a.R9 || f3 > this.I.getMeasuredHeight() - this.a.ab) {
                        vx3Var.n = true;
                    }
                    if (vx3Var.h) {
                        float f11 = vx3Var.e / f2;
                        if (this.I.getMeasuredHeight() - f3 <= f11) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((f3 - this.a.R9) + f11 <= 0.0f) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z3 || z4) {
                            vx3Var.n = true;
                        }
                    }
                    if (vx3Var.n) {
                        float f12 = vx3Var.o;
                        if (f12 != 1.0f) {
                            float i3 = Utilities.i(f12 + 0.10666667f, 1.0f, 0.0f);
                            vx3Var.o = i3;
                            vx3Var.r.setAlpha(1.0f - i3);
                            this.a.m1.invalidate();
                        }
                    }
                } else {
                    f = 3.0f;
                    f2 = 2.0f;
                    g(vx3Var);
                }
                if (!vx3Var.l && vx3Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (vx3Var.h && !vx3Var.i) {
                        float f13 = vx3Var.e;
                        float f14 = 1.49926f * f13;
                        float f15 = 0.0546875f * f14;
                        float f16 = (((f13 / f2) + vx3Var.b) - (f14 / f2)) - (0.00279f * f14);
                        boolean z6 = vx3Var.m;
                        ImageReceiver imageReceiver2 = vx3Var.r;
                        float f17 = vx3Var.a;
                        if (!z6) {
                            imageReceiver2.i0(f17 - f15, f16, f14, f14);
                        } else {
                            imageReceiver2.i0(((f17 + vx3Var.d) - f14) + f15, f16, f14, f14);
                        }
                        if (!vx3Var.m) {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, vx3Var.r.r(), vx3Var.r.s());
                            vx3Var.r.h(canvas, null);
                            canvas.restore();
                        } else {
                            vx3Var.r.h(canvas, null);
                        }
                    } else {
                        fm fmVar = vx3Var.j;
                        if (fmVar != null) {
                            float f18 = vx3Var.a + vx3Var.f;
                            float f19 = vx3Var.b + vx3Var.g;
                            float f20 = vx3Var.d * f;
                            fmVar.e((int) f18, (int) f19, (int) (f18 + f20), (int) (f19 + f20));
                            vx3Var.j.b(canvas);
                        } else {
                            ImageReceiver imageReceiver3 = vx3Var.r;
                            float f21 = vx3Var.a + vx3Var.f;
                            float f22 = vx3Var.b + vx3Var.g;
                            float f23 = vx3Var.d * f;
                            imageReceiver3.i0(f21, f22, f23, f23);
                            if (!vx3Var.m) {
                                canvas.save();
                                canvas.scale(-1.0f, 1.0f, vx3Var.r.r(), vx3Var.r.s());
                                vx3Var.r.h(canvas, null);
                                canvas.restore();
                            } else {
                                vx3Var.r.h(canvas, null);
                            }
                        }
                    }
                }
                fm fmVar2 = vx3Var.j;
                if (fmVar2 != null) {
                    z2 = fmVar2.c();
                } else if (vx3Var.l && vx3Var.r.y() != null && vx3Var.r.y().b0 >= vx3Var.r.y().e[0] - 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (vx3Var.o != 1.0f && !z2 && !z) {
                    if (vx3Var.r.y() != null && vx3Var.r.y().l0) {
                        vx3Var.l = true;
                    } else if (vx3Var.r.y() != null && !vx3Var.r.y().l0) {
                        vx3Var.r.y().I(0, true, false);
                        vx3Var.r.y().start();
                    }
                } else {
                    vx3 vx3Var2 = (vx3) this.G.remove(i);
                    if (vx3Var.h && vx3Var.r.y() != null) {
                        vx3Var2.r.y().I(0, true, true);
                    }
                    vx3Var2.r.K();
                    fm fmVar3 = vx3Var2.j;
                    if (fmVar3 != null) {
                        fmVar3.d(this.H);
                    }
                    i--;
                }
                i++;
            }
            if (arrayList.isEmpty()) {
                h();
            }
            this.H.invalidate();
        }
    }

    public final void i() {
        this.n = true;
        b();
        es7.f(this.b).b(this, es7.y0);
        es7.f(this.b).b(this, es7.W4);
        es7.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G;
            if (i < arrayList.size()) {
                ((vx3) arrayList.get(i)).r.I();
                if (((vx3) arrayList.get(i)).j != null) {
                    ((vx3) arrayList.get(i)).j.f(this.H);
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
        es7.f(this.b).n(this, es7.y0);
        es7.f(this.b).n(this, es7.W4);
        es7.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.G;
            if (i < arrayList.size()) {
                ((vx3) arrayList.get(i)).r.K();
                if (((vx3) arrayList.get(i)).j != null) {
                    ((vx3) arrayList.get(i)).j.d(this.H);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final void k(ld2 ld2Var, bw1 bw1Var, boolean z) {
        TLRPC.Document V;
        if (!bw1Var.y() && ld2Var.getMessageObject() != null && ld2Var.getMessageObject().e1() >= 0) {
            if (ld2Var.getMessageObject().V3() || bw1Var.f != null) {
                boolean n = n(ld2Var, -1, z, false);
                if (z && n) {
                    String V1 = ld2Var.getMessageObject().V1();
                    if (!mz3.a(V1) && !"🍑".equals(V1) && !"⚰".equals(V1) && !ld2Var.getMessageObject().V3() && !ld2Var.getMessageObject().F2()) {
                        try {
                            ld2Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                }
                if (!ld2Var.getMessageObject().V3() && ld2Var.getEffect() == null && (z || ld2Var.getMessageObject().o == null)) {
                    Integer D1 = zg7.s1(this.b).D1(this.J, this.K);
                    if ((D1 == null || D1.intValue() != 5) && this.F == null && n) {
                        t31 t31Var = t31.x;
                        if ((t31Var == null || !t31Var.m) && mka.Y0 > 0 && ygc.h(this.b).e() != bw1Var.f.id) {
                            mka.Y0--;
                            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", mka.Y0).apply();
                            if (ld2Var.getMessageObject().F2()) {
                                V = ld2Var.getMessageObject().F0();
                            } else {
                                V = hw6.d0(this.b).V(ld2Var.getMessageObject().V1());
                            }
                            g9b g9bVar = new g9b(bw1Var.getParentActivity(), null, 1, -1, V, bw1Var.getResourceProvider());
                            g9bVar.c.setVisibility(8);
                            g9bVar.b.setText(sx3.m(ol.T2(pf6.a0("EmojiInteractionTapHint", null, 2131751134, bw1Var.f.first_name)), g9bVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                            g9bVar.b.setTypeface(null);
                            g9bVar.b.setMaxLines(3);
                            g9bVar.b.setSingleLine(false);
                            pv4 pv4Var = new pv4(this, t31.g(bw1Var, g9bVar, 2750), false, (byte) 7);
                            this.F = pv4Var;
                            ol.e3(pv4Var, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ld2Var.getMessageObject().R = false;
                ld2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                bw1Var.getMessagesStorage().Z1(this.J, ld2Var.getMessageObject().k);
            }
        }
    }

    public final void l(ld2 ld2Var) {
        ArrayList arrayList;
        t87 messageObject = ld2Var.getMessageObject();
        if (!messageObject.V3()) {
            String V1 = messageObject.V1();
            if (V1 == null) {
                V1 = messageObject.k.message;
            }
            String p = p(V1);
            if (M.contains(p) && (arrayList = (ArrayList) this.e.get(p)) != null && !arrayList.isEmpty()) {
                int min = Math.min(1, arrayList.size());
                for (int i = 0; i < min; i++) {
                    m((TLRPC.Document) arrayList.get(i));
                }
            }
        }
    }

    public final void m(TLRPC.Document document) {
        if (document != null) {
            HashMap hashMap = this.L;
            if (hashMap != null && hashMap.containsKey(Long.valueOf(document.id))) {
                return;
            }
            HashMap hashMap2 = this.L;
            if (hashMap2 == null) {
                hashMap2 = new HashMap();
                this.L = hashMap2;
            }
            hashMap2.put(Long.valueOf(document.id), Boolean.TRUE);
            hw6.d0(this.b).n1(dr5.b(document), 2);
        }
    }

    public final boolean n(ld2 ld2Var, int i, boolean z, boolean z2) {
        if (ld2Var != null && this.G.size() <= 12) {
            t87 messageObject = ld2Var.getMessageObject();
            if (ld2Var.getEffect() != null || ld2Var.getPhotoImage().E()) {
                String V1 = messageObject.V1();
                if (V1 == null) {
                    V1 = messageObject.k.message;
                }
                if (ld2Var.getEffect() != null || V1 != null) {
                    float f = ld2Var.getPhotoImage().O0;
                    float f2 = ld2Var.getPhotoImage().N0;
                    if (ld2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
                        return d(p(V1), ld2Var.getMessageObject().e1(), ld2Var.getMessageObject().F0(), messageObject, i, z, z2, f2, f, ld2Var.getMessageObject().O3());
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, t87 t87Var) {
        bw1 bw1Var = this.a;
        if (bw1Var != null && !zg7.s1(this.b).L3() && bw1Var.getParentActivity() != null) {
            g9b g9bVar = new g9b(this.H.getContext(), null, 1, -1, t87Var.F0(), bw1Var.getResourceProvider());
            g9bVar.b.setText(tL_messages_stickerSet.set.title);
            g9bVar.c.setText(pf6.M0(2131746664, null));
            r31 r31Var = new r31(bw1Var.getResourceProvider(), bw1Var.getParentActivity(), true);
            g9bVar.setButton(r31Var);
            r31Var.b = new ui3(this, t87Var, (byte) 27);
            r31Var.e(pf6.M0(2131743201, null));
            t31 g = t31.g(bw1Var, g9bVar, 2750);
            g.b = t87Var.e1();
            g.j();
        }
    }

    public void g(vx3 vx3Var) {
    }

    public void h() {
    }

    public wx3(int i, FrameLayout frameLayout) {
        this.H = frameLayout;
        this.b = i;
    }
}
