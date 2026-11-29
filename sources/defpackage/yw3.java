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
public class yw3 implements kp7 {
    public static final HashSet M = new HashSet();
    public static final HashSet N;
    public ke3 E;
    public zt4 F;
    public final FrameLayout H;
    public final wr1 I;
    public final long J;
    public final long K;
    public HashMap L;
    public final zv1 a;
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

    public yw3(zv1 zv1Var, FrameLayout frameLayout, wr1 wr1Var, int i, long j, long j2) {
        this.a = zv1Var;
        this.H = frameLayout;
        this.I = wr1Var;
        this.b = i;
        this.J = j;
        this.K = j2;
    }

    public static boolean a(bd2 bd2Var, float f, int i) {
        float s = bd2Var.getPhotoImage().s() + bd2Var.getY();
        if (s > f && s < i) {
            return true;
        }
        return false;
    }

    public static int f() {
        float min;
        float f;
        if (hm.O1()) {
            min = hm.P0();
            f = 0.4f;
        } else {
            Point point = hm.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / hm.p);
    }

    public static java.lang.String p(java.lang.String r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yw3.p(java.lang.String):java.lang.String");
    }

    public final void b() {
        if (!this.d) {
            TLRPC.TL_messages_stickerSet q0 = iu6.d0(this.b).q0("EmojiAnimations");
            this.c = q0;
            if (q0 == null) {
                q0 = iu6.d0(this.b).o0("EmojiAnimations");
                this.c = q0;
            }
            if (q0 == null) {
                iu6.d0(this.b).e1("EmojiAnimations", false, true);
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
                ((xw3) arrayList.get(i)).r.K();
                if (((xw3) arrayList.get(i)).j != null) {
                    ((xw3) arrayList.get(i)).j.d(this.H);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, s67 s67Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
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
        ke3 ke3Var;
        int intValue3;
        String str3;
        boolean z8;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        int i3 = i2;
        if (s67Var != null && s67Var.V3()) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (s67Var != null && s67Var.M0() != null) {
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
                        if (((xw3) arrayList2.get(i4)).p == i) {
                            i5++;
                            if (!z5 && (((xw3) arrayList2.get(i4)).r.y() == null || ((xw3) arrayList2.get(i4)).r.y().t())) {
                                return false;
                            }
                        }
                        if (((xw3) arrayList2.get(i4)).q != null && document != null && ((xw3) arrayList2.get(i4)).q.id == document.id) {
                            i6++;
                        }
                        i4++;
                    } else if (z && z4 && i5 > 0) {
                        v31 v31Var = v31.x;
                        if (v31Var != null && v31Var.b == s67Var.e1()) {
                            return false;
                        }
                        TLRPC.InputStickerSet j1 = s67.j1(s67Var.k);
                        if (j1.short_name != null) {
                            tL_messages_stickerSet = iu6.d0(this.b).q0(j1.short_name);
                        } else {
                            tL_messages_stickerSet = null;
                        }
                        if (tL_messages_stickerSet == null) {
                            tL_messages_stickerSet = iu6.d0(this.b).p0(j1.id);
                        }
                        if (tL_messages_stickerSet == null) {
                            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                            tL_messages_getStickerSet.stickerset = j1;
                            ConnectionsManager.getInstance(this.b).sendRequest(tL_messages_getStickerSet, new qm(this, s67Var, (byte) 29));
                            return false;
                        }
                        o(tL_messages_stickerSet, s67Var);
                        return false;
                    } else if (i5 >= 4) {
                        return false;
                    } else {
                        Random random3 = this.h;
                        if (z5) {
                            TLRPC.TL_availableEffect M0 = s67Var.M0();
                            TLRPC.messages_AvailableEffects F0 = ye7.t1(this.b).F0();
                            if (F0 == null) {
                                return false;
                            }
                            boolean z9 = z4;
                            long j = M0.effect_animation_id;
                            if (j == 0) {
                                j = M0.effect_sticker_id;
                            }
                            int i7 = 0;
                            while (true) {
                                if (i7 < F0.documents.size()) {
                                    document2 = F0.documents.get(i7);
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
                                videoSize = s67.F1(document2);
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
                                document2 = s67Var.F0();
                                videoSize = s67.F1(s67Var.F0());
                                random = random3;
                                z6 = z10;
                            } else {
                                if (s67Var != null && s67Var.F2()) {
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
                        xw3 xw3Var = new xw3();
                        xw3Var.h = z6;
                        xw3Var.i = z5;
                        if (!z5) {
                            xw3Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            xw3Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        xw3Var.p = i;
                        xw3Var.q = document2;
                        xw3Var.m = z3;
                        ImageReceiver imageReceiver = xw3Var.r;
                        imageReceiver.u0 = true;
                        imageReceiver.t0 = z;
                        if (rha.o() > 1) {
                            boolean z11 = f21.a;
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
                            ep5 b = ep5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(i10);
                            sb.append("_");
                            imageReceiver.w1 = mk9.l(sb, xw3Var.p, "_");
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
                            xw3Var.r.d0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.h1 = new ww3(this, xw3Var, z, s67Var);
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
                                imageReceiver.w1 = mk9.l(sb3, xw3Var.p, "_");
                            }
                            xw3Var.q = document2;
                            ep5 d = ep5.d(videoSize, document2);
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
                            xw3Var.r.d0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.m0(Integer.MAX_VALUE);
                        imageReceiver.M(0);
                        if (imageReceiver.y() != null) {
                            if (xw3Var.h) {
                                imageReceiver.y().I(0, false, true);
                            }
                            imageReceiver.y().start();
                        }
                        arrayList2.add(xw3Var);
                        imageReceiver.I();
                        FrameLayout frameLayout = this.H;
                        imageReceiver.p0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z12 && aec.h(this.b).n != this.J) {
                            int i11 = this.r;
                            if (i11 != 0 && i11 != i && (ke3Var = this.E) != null) {
                                hm.r(ke3Var);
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
                            ke3 ke3Var2 = this.E;
                            if (ke3Var2 != null) {
                                hm.r(ke3Var2);
                                this.E = null;
                            }
                            ke3 ke3Var3 = new ke3(this, (byte) 29);
                            this.E = ke3Var3;
                            hm.d3(ke3Var3, 500L);
                        }
                        if (z2) {
                            ye7.t1(this.b).Q4(11, 0, this.J, this.K, str);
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
        Integer E1;
        if (i == op7.y0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = op7.W4;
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
                                hm.d3(new vw3(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        } else if (i == 2 && (E1 = ye7.t1(this.b).E1(j, this.K)) != null && E1.intValue() == 5) {
            zt4 zt4Var = this.F;
            if (zt4Var != null) {
                hm.r(zt4Var);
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
        s67 s67Var;
        float f4;
        if (!this.G.isEmpty()) {
            int i = 0;
            while (true) {
                int size = this.G.size();
                arrayList = this.G;
                if (i >= size) {
                    break;
                }
                xw3 xw3Var = (xw3) arrayList.get(i);
                if (this.a != null) {
                    xw3Var.c = false;
                    int i2 = 0;
                    while (true) {
                        if (i2 < this.I.getChildCount()) {
                            View childAt = this.I.getChildAt(i2);
                            if (childAt instanceof bd2) {
                                bd2 bd2Var = (bd2) childAt;
                                s67Var = bd2Var.getMessageObject();
                                imageReceiver = bd2Var.getPhotoImage();
                            } else if (childAt instanceof dm1) {
                                dm1 dm1Var = (dm1) childAt;
                                s67Var = dm1Var.getMessageObject();
                                imageReceiver = dm1Var.getPhotoImage();
                            } else {
                                imageReceiver = null;
                                s67Var = null;
                            }
                            if (s67Var != null && s67Var.e1() == xw3Var.p) {
                                xw3Var.c = true;
                                float x = childAt.getX() + this.I.getX();
                                float y = childAt.getY() + this.I.getY();
                                f3 = childAt.getY();
                                f = 3.0f;
                                float f5 = imageReceiver.N0;
                                xw3Var.d = f5;
                                f2 = 2.0f;
                                xw3Var.e = imageReceiver.O0;
                                if (xw3Var.i && (childAt instanceof bd2)) {
                                    bd2 bd2Var2 = (bd2) childAt;
                                    float f6 = (f() * hm.p) / 1.3f;
                                    float f7 = f6 / 3.0f;
                                    xw3Var.d = f7;
                                    xw3Var.e = f7;
                                    float f8 = f6 / 2.0f;
                                    xw3Var.a = Utilities.i((bd2Var2.getTimeX() + x) - f8, hm.q.x - f6, 0.0f);
                                    xw3Var.b = (bd2Var2.getTimeY() + y) - f8;
                                } else {
                                    boolean z5 = xw3Var.h;
                                    float f9 = x + imageReceiver.L0;
                                    if (z5) {
                                        xw3Var.a = f9;
                                        xw3Var.b = y + imageReceiver.M0;
                                    } else {
                                        float f10 = y + imageReceiver.M0;
                                        if (xw3Var.m) {
                                            f4 = ((-f5) * 2.0f) + hm.L(24.0f) + f9;
                                        } else {
                                            f4 = (-hm.L(24.0f)) + f9;
                                        }
                                        xw3Var.a = f4;
                                        xw3Var.b = f10 - imageReceiver.N0;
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
                    if (!xw3Var.c || xw3Var.e + f3 < this.a.Q9 || f3 > this.I.getMeasuredHeight() - this.a.Za) {
                        xw3Var.n = true;
                    }
                    if (xw3Var.h) {
                        float f11 = xw3Var.e / f2;
                        if (this.I.getMeasuredHeight() - f3 <= f11) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((f3 - this.a.Q9) + f11 <= 0.0f) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z3 || z4) {
                            xw3Var.n = true;
                        }
                    }
                    if (xw3Var.n) {
                        float f12 = xw3Var.o;
                        if (f12 != 1.0f) {
                            float i3 = Utilities.i(f12 + 0.10666667f, 1.0f, 0.0f);
                            xw3Var.o = i3;
                            xw3Var.r.setAlpha(1.0f - i3);
                            this.a.m1.invalidate();
                        }
                    }
                } else {
                    f = 3.0f;
                    f2 = 2.0f;
                    g(xw3Var);
                }
                if (!xw3Var.l && xw3Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (xw3Var.h && !xw3Var.i) {
                        float f13 = xw3Var.e;
                        float f14 = 1.49926f * f13;
                        float f15 = 0.0546875f * f14;
                        float f16 = (((f13 / f2) + xw3Var.b) - (f14 / f2)) - (0.00279f * f14);
                        boolean z6 = xw3Var.m;
                        ImageReceiver imageReceiver2 = xw3Var.r;
                        float f17 = xw3Var.a;
                        if (!z6) {
                            imageReceiver2.i0(f17 - f15, f16, f14, f14);
                        } else {
                            imageReceiver2.i0(((f17 + xw3Var.d) - f14) + f15, f16, f14, f14);
                        }
                        if (!xw3Var.m) {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, xw3Var.r.r(), xw3Var.r.s());
                            xw3Var.r.h(canvas, null);
                            canvas.restore();
                        } else {
                            xw3Var.r.h(canvas, null);
                        }
                    } else {
                        ym ymVar = xw3Var.j;
                        if (ymVar != null) {
                            float f18 = xw3Var.a + xw3Var.f;
                            float f19 = xw3Var.b + xw3Var.g;
                            float f20 = xw3Var.d * f;
                            ymVar.e((int) f18, (int) f19, (int) (f18 + f20), (int) (f19 + f20));
                            xw3Var.j.b(canvas);
                        } else {
                            ImageReceiver imageReceiver3 = xw3Var.r;
                            float f21 = xw3Var.a + xw3Var.f;
                            float f22 = xw3Var.b + xw3Var.g;
                            float f23 = xw3Var.d * f;
                            imageReceiver3.i0(f21, f22, f23, f23);
                            if (!xw3Var.m) {
                                canvas.save();
                                canvas.scale(-1.0f, 1.0f, xw3Var.r.r(), xw3Var.r.s());
                                xw3Var.r.h(canvas, null);
                                canvas.restore();
                            } else {
                                xw3Var.r.h(canvas, null);
                            }
                        }
                    }
                }
                ym ymVar2 = xw3Var.j;
                if (ymVar2 != null) {
                    z2 = ymVar2.c();
                } else if (xw3Var.l && xw3Var.r.y() != null && xw3Var.r.y().b0 >= xw3Var.r.y().e[0] - 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (xw3Var.o != 1.0f && !z2 && !z) {
                    if (xw3Var.r.y() != null && xw3Var.r.y().l0) {
                        xw3Var.l = true;
                    } else if (xw3Var.r.y() != null && !xw3Var.r.y().l0) {
                        xw3Var.r.y().I(0, true, false);
                        xw3Var.r.y().start();
                    }
                } else {
                    xw3 xw3Var2 = (xw3) this.G.remove(i);
                    if (xw3Var.h && xw3Var.r.y() != null) {
                        xw3Var2.r.y().I(0, true, true);
                    }
                    xw3Var2.r.K();
                    ym ymVar3 = xw3Var2.j;
                    if (ymVar3 != null) {
                        ymVar3.d(this.H);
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
        op7.f(this.b).b(this, op7.y0);
        op7.f(this.b).b(this, op7.W4);
        op7.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G;
            if (i < arrayList.size()) {
                ((xw3) arrayList.get(i)).r.I();
                if (((xw3) arrayList.get(i)).j != null) {
                    ((xw3) arrayList.get(i)).j.f(this.H);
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
        op7.f(this.b).n(this, op7.y0);
        op7.f(this.b).n(this, op7.W4);
        op7.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.G;
            if (i < arrayList.size()) {
                ((xw3) arrayList.get(i)).r.K();
                if (((xw3) arrayList.get(i)).j != null) {
                    ((xw3) arrayList.get(i)).j.d(this.H);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final void k(bd2 bd2Var, zv1 zv1Var, boolean z) {
        TLRPC.Document V;
        if (!zv1Var.x() && bd2Var.getMessageObject() != null && bd2Var.getMessageObject().e1() >= 0) {
            if (bd2Var.getMessageObject().V3() || zv1Var.f != null) {
                boolean n = n(bd2Var, -1, z, false);
                if (z && n) {
                    String V1 = bd2Var.getMessageObject().V1();
                    if (!py3.a(V1) && !"🍑".equals(V1) && !"⚰".equals(V1) && !bd2Var.getMessageObject().V3() && !bd2Var.getMessageObject().F2()) {
                        try {
                            bd2Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                }
                if (!bd2Var.getMessageObject().V3() && bd2Var.getEffect() == null && (z || bd2Var.getMessageObject().o == null)) {
                    Integer E1 = ye7.t1(this.b).E1(this.J, this.K);
                    if ((E1 == null || E1.intValue() != 5) && this.F == null && n) {
                        v31 v31Var = v31.x;
                        if ((v31Var == null || !v31Var.m) && rha.Z0 > 0 && aec.h(this.b).e() != zv1Var.f.id) {
                            rha.Z0--;
                            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", rha.Z0).apply();
                            if (bd2Var.getMessageObject().F2()) {
                                V = bd2Var.getMessageObject().F0();
                            } else {
                                V = iu6.d0(this.b).V(bd2Var.getMessageObject().V1());
                            }
                            i6b i6bVar = new i6b(zv1Var.getParentActivity(), null, 1, -1, V, zv1Var.getResourceProvider());
                            i6bVar.c.setVisibility(8);
                            i6bVar.b.setText(uw3.m(hm.S2(nd6.a0("EmojiInteractionTapHint", null, 2131751110, zv1Var.f.first_name)), i6bVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                            i6bVar.b.setTypeface(null);
                            i6bVar.b.setMaxLines(3);
                            i6bVar.b.setSingleLine(false);
                            zt4 zt4Var = new zt4(this, v31.g(zv1Var, i6bVar, 2750), false, (byte) 7);
                            this.F = zt4Var;
                            hm.d3(zt4Var, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                bd2Var.getMessageObject().R = false;
                bd2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                zv1Var.getMessagesStorage().Z1(this.J, bd2Var.getMessageObject().k);
            }
        }
    }

    public final void l(bd2 bd2Var) {
        ArrayList arrayList;
        s67 messageObject = bd2Var.getMessageObject();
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
            iu6.d0(this.b).n1(ep5.b(document), 2);
        }
    }

    public final boolean n(bd2 bd2Var, int i, boolean z, boolean z2) {
        if (bd2Var != null && this.G.size() <= 12) {
            s67 messageObject = bd2Var.getMessageObject();
            if (bd2Var.getEffect() != null || bd2Var.getPhotoImage().E()) {
                String V1 = messageObject.V1();
                if (V1 == null) {
                    V1 = messageObject.k.message;
                }
                if (bd2Var.getEffect() != null || V1 != null) {
                    float f = bd2Var.getPhotoImage().O0;
                    float f2 = bd2Var.getPhotoImage().N0;
                    if (bd2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
                        return d(p(V1), bd2Var.getMessageObject().e1(), bd2Var.getMessageObject().F0(), messageObject, i, z, z2, f2, f, bd2Var.getMessageObject().O3());
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, s67 s67Var) {
        zv1 zv1Var = this.a;
        if (zv1Var != null && !ye7.t1(this.b).N3() && zv1Var.getParentActivity() != null) {
            i6b i6bVar = new i6b(this.H.getContext(), null, 1, -1, s67Var.F0(), zv1Var.getResourceProvider());
            i6bVar.b.setText(tL_messages_stickerSet.set.title);
            i6bVar.c.setText(nd6.M0(2131746645, null));
            t31 t31Var = new t31(zv1Var.getResourceProvider(), zv1Var.getParentActivity(), true);
            i6bVar.setButton(t31Var);
            t31Var.b = new ye3(this, s67Var, (byte) 29);
            t31Var.e(nd6.M0(2131743183, null));
            v31 g = v31.g(zv1Var, i6bVar, 2750);
            g.b = s67Var.e1();
            g.j();
        }
    }

    public void h() {
    }

    public void g(xw3 xw3Var) {
    }

    public yw3(int i, FrameLayout frameLayout) {
        this.H = frameLayout;
        this.b = i;
    }
}
