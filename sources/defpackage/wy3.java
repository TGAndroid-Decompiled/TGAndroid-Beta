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
public class wy3 implements tw7 {
    public static final HashSet M = new HashSet();
    public static final HashSet N;
    public uf3 E;
    public dx4 F;
    public final FrameLayout H;
    public final yr1 I;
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

    public wy3(zv1 zv1Var, FrameLayout frameLayout, yr1 yr1Var, int i, long j, long j2) {
        this.a = zv1Var;
        this.H = frameLayout;
        this.I = yr1Var;
        this.b = i;
        this.J = j;
        this.K = j2;
    }

    public static boolean a(yd2 yd2Var, float f, int i) {
        float r = yd2Var.getPhotoImage().r() + yd2Var.getY();
        if (r > f && r < i) {
            return true;
        }
        return false;
    }

    public static int f() {
        float min;
        float f;
        if (bm.S1()) {
            min = bm.S0();
            f = 0.4f;
        } else {
            Point point = bm.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / bm.p);
    }

    public static java.lang.String p(java.lang.String r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wy3.p(java.lang.String):java.lang.String");
    }

    public final void b() {
        if (!this.d) {
            TLRPC.TL_messages_stickerSet r0 = uz6.e0(this.b).r0("EmojiAnimations");
            this.c = r0;
            if (r0 == null) {
                r0 = uz6.e0(this.b).p0("EmojiAnimations");
                this.c = r0;
            }
            if (r0 == null) {
                uz6.e0(this.b).f1("EmojiAnimations", false, true);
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
                ((vy3) arrayList.get(i)).r.J();
                if (((vy3) arrayList.get(i)).j != null) {
                    ((vy3) arrayList.get(i)).j.d(this.H);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, fc7 fc7Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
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
        uf3 uf3Var;
        int intValue3;
        String str3;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        int i3 = i2;
        if (fc7Var != null && fc7Var.f4()) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (fc7Var != null && fc7Var.Q0() != null) {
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
                        if (((vy3) arrayList2.get(i4)).p == i) {
                            i5++;
                            if (!z5 && (((vy3) arrayList2.get(i4)).r.x() == null || ((vy3) arrayList2.get(i4)).r.x().u())) {
                                return false;
                            }
                        }
                        if (((vy3) arrayList2.get(i4)).q != null && document != null && ((vy3) arrayList2.get(i4)).q.id == document.id) {
                            i6++;
                        }
                        i4++;
                    } else if (z && z4 && i5 > 0) {
                        b41 b41Var = b41.x;
                        if (b41Var != null && b41Var.b == fc7Var.i1()) {
                            return false;
                        }
                        TLRPC.InputStickerSet n1 = fc7.n1(fc7Var.k);
                        if (n1.short_name != null) {
                            tL_messages_stickerSet = uz6.e0(this.b).r0(n1.short_name);
                        } else {
                            tL_messages_stickerSet = null;
                        }
                        if (tL_messages_stickerSet == null) {
                            tL_messages_stickerSet = uz6.e0(this.b).q0(n1.id);
                        }
                        if (tL_messages_stickerSet == null) {
                            TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
                            tLMethod_messages_getStickerSet.stickerset = n1;
                            ConnectionsManager.getInstance(this.b).sendRequest(tLMethod_messages_getStickerSet, new km(this, fc7Var, (byte) 29));
                            return false;
                        }
                        o(tL_messages_stickerSet, fc7Var);
                        return false;
                    } else if (i5 >= 4) {
                        return false;
                    } else {
                        Random random2 = this.h;
                        if (z5) {
                            TLRPC.TL_availableEffect Q0 = fc7Var.Q0();
                            TLRPC.messages_AvailableEffects E0 = pk7.u1(this.b).E0();
                            if (E0 == null) {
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
                                if (i7 < E0.documents.size()) {
                                    document2 = E0.documents.get(i7);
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
                                J1 = fc7.J1(document2);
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
                                document2 = fc7Var.I0();
                                J1 = fc7.J1(fc7Var.I0());
                            } else {
                                if (fc7Var != null && fc7Var.L2()) {
                                    if (i3 >= 0 && i3 <= arrayList.size() - 1) {
                                        intValue = i3;
                                    } else {
                                        ArrayList arrayList3 = new ArrayList();
                                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                            TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i8);
                                            if (document3 != null) {
                                                HashMap hashMap = this.L;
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
                        vy3 vy3Var = new vy3();
                        vy3Var.h = z4;
                        vy3Var.i = z5;
                        if (!z5) {
                            vy3Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            vy3Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        vy3Var.p = i;
                        vy3Var.q = document2;
                        vy3Var.m = z3;
                        ImageReceiver imageReceiver = vy3Var.r;
                        imageReceiver.u0 = true;
                        imageReceiver.t0 = z;
                        if (hqa.o() > 1) {
                            boolean z7 = l21.a;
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
                            gu5 b = gu5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(i10);
                            sb.append("_");
                            imageReceiver.v1 = nu9.l(sb, vy3Var.p, "_");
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
                            vy3Var.r.b0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.h1 = new uy3(this, vy3Var, z, fc7Var);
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
                                imageReceiver.v1 = nu9.l(sb3, vy3Var.p, "_");
                            }
                            vy3Var.q = document2;
                            gu5 d = gu5.d(J1, document2);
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
                            vy3Var.r.b0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.k0(Integer.MAX_VALUE);
                        imageReceiver.L(0);
                        if (imageReceiver.x() != null) {
                            if (vy3Var.h) {
                                imageReceiver.x().J(0, false, true);
                            }
                            imageReceiver.x().start();
                        }
                        arrayList2.add(vy3Var);
                        imageReceiver.H();
                        FrameLayout frameLayout = this.H;
                        imageReceiver.n0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z8 && znc.h(this.b).n != this.J) {
                            int i11 = this.r;
                            if (i11 != 0 && i11 != i && (uf3Var = this.E) != null) {
                                bm.r(uf3Var);
                                this.E.run();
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
                            uf3 uf3Var2 = this.E;
                            if (uf3Var2 != null) {
                                bm.r(uf3Var2);
                                this.E = null;
                            }
                            uf3 uf3Var3 = new uf3(this, (byte) 27);
                            this.E = uf3Var3;
                            bm.h3(uf3Var3, 500L);
                        }
                        if (z2) {
                            pk7.u1(this.b).S4(11, 0, this.J, this.K, str);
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
        Integer F1;
        if (i == xw7.A0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = xw7.b5;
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
                                bm.h3(new ty3(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        } else if (i == 2 && (F1 = pk7.u1(this.b).F1(j, this.K)) != null && F1.intValue() == 5) {
            dx4 dx4Var = this.F;
            if (dx4Var != null) {
                bm.r(dx4Var);
            }
            this.F = null;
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
        fc7 fc7Var;
        ImageReceiver imageReceiver;
        float f3;
        if (!this.G.isEmpty()) {
            int i = 0;
            while (true) {
                int size = this.G.size();
                arrayList = this.G;
                if (i >= size) {
                    break;
                }
                vy3 vy3Var = (vy3) arrayList.get(i);
                if (this.a != null) {
                    vy3Var.c = false;
                    int i2 = 0;
                    while (true) {
                        if (i2 < this.I.getChildCount()) {
                            View childAt = this.I.getChildAt(i2);
                            if (childAt instanceof yd2) {
                                yd2 yd2Var = (yd2) childAt;
                                fc7Var = yd2Var.getMessageObject();
                                imageReceiver = yd2Var.getPhotoImage();
                            } else if (childAt instanceof im1) {
                                im1 im1Var = (im1) childAt;
                                fc7Var = im1Var.getMessageObject();
                                imageReceiver = im1Var.getPhotoImage();
                            } else {
                                fc7Var = null;
                                imageReceiver = null;
                            }
                            if (fc7Var != null && fc7Var.i1() == vy3Var.p) {
                                vy3Var.c = true;
                                float x = childAt.getX() + this.I.getX();
                                float y = childAt.getY() + this.I.getY();
                                f2 = childAt.getY();
                                float f4 = imageReceiver.N0;
                                vy3Var.d = f4;
                                f = 3.0f;
                                vy3Var.e = imageReceiver.O0;
                                if (vy3Var.i && (childAt instanceof yd2)) {
                                    yd2 yd2Var2 = (yd2) childAt;
                                    float f5 = (f() * bm.p) / 1.3f;
                                    float f6 = f5 / 3.0f;
                                    vy3Var.d = f6;
                                    vy3Var.e = f6;
                                    float timeX = yd2Var2.getTimeX() + x;
                                    float f7 = f5 / 2.0f;
                                    vy3Var.a = Utilities.i(timeX - f7, bm.q.x - f5, 0.0f);
                                    vy3Var.b = (yd2Var2.getTimeY() + y) - f7;
                                } else {
                                    boolean z5 = vy3Var.h;
                                    float f8 = x + imageReceiver.L0;
                                    if (z5) {
                                        vy3Var.a = f8;
                                        vy3Var.b = y + imageReceiver.M0;
                                    } else {
                                        float f9 = y + imageReceiver.M0;
                                        if (vy3Var.m) {
                                            f3 = ((-f4) * 2.0f) + bm.M(24.0f) + f8;
                                        } else {
                                            f3 = (-bm.M(24.0f)) + f8;
                                        }
                                        vy3Var.a = f3;
                                        vy3Var.b = f9 - imageReceiver.N0;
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
                    if (!vy3Var.c || vy3Var.e + f2 < this.a.T9 || f2 > this.I.getMeasuredHeight() - this.a.fb) {
                        vy3Var.n = true;
                    }
                    if (vy3Var.h) {
                        float f10 = vy3Var.e / 2.0f;
                        if (this.I.getMeasuredHeight() - f2 <= f10) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((f2 - this.a.T9) + f10 <= 0.0f) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z3 || z4) {
                            vy3Var.n = true;
                        }
                    }
                    if (vy3Var.n) {
                        float f11 = vy3Var.o;
                        if (f11 != 1.0f) {
                            float i3 = Utilities.i(f11 + 0.10666667f, 1.0f, 0.0f);
                            vy3Var.o = i3;
                            vy3Var.r.setAlpha(1.0f - i3);
                            this.a.n1.invalidate();
                        }
                    }
                } else {
                    f = 3.0f;
                    g(vy3Var);
                }
                if (!vy3Var.l && vy3Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (vy3Var.h && !vy3Var.i) {
                        float f12 = vy3Var.e;
                        float f13 = 1.49926f * f12;
                        float f14 = 0.0546875f * f13;
                        float f15 = (((f12 / 2.0f) + vy3Var.b) - (f13 / 2.0f)) - (0.00279f * f13);
                        boolean z6 = vy3Var.m;
                        ImageReceiver imageReceiver2 = vy3Var.r;
                        float f16 = vy3Var.a;
                        if (!z6) {
                            imageReceiver2.g0(f16 - f14, f15, f13, f13);
                        } else {
                            imageReceiver2.g0(((f16 + vy3Var.d) - f13) + f14, f15, f13, f13);
                        }
                        if (!vy3Var.m) {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, vy3Var.r.q(), vy3Var.r.r());
                            vy3Var.r.g(canvas);
                            canvas.restore();
                        } else {
                            vy3Var.r.g(canvas);
                        }
                    } else {
                        sm smVar = vy3Var.j;
                        if (smVar != null) {
                            float f17 = vy3Var.a + vy3Var.f;
                            float f18 = vy3Var.b + vy3Var.g;
                            float f19 = vy3Var.d * f;
                            smVar.e((int) f17, (int) f18, (int) (f17 + f19), (int) (f18 + f19));
                            vy3Var.j.b(canvas);
                        } else {
                            ImageReceiver imageReceiver3 = vy3Var.r;
                            float f20 = vy3Var.a + vy3Var.f;
                            float f21 = vy3Var.b + vy3Var.g;
                            float f22 = vy3Var.d * f;
                            imageReceiver3.g0(f20, f21, f22, f22);
                            if (!vy3Var.m) {
                                canvas.save();
                                canvas.scale(-1.0f, 1.0f, vy3Var.r.q(), vy3Var.r.r());
                                vy3Var.r.g(canvas);
                                canvas.restore();
                            } else {
                                vy3Var.r.g(canvas);
                            }
                        }
                    }
                }
                sm smVar2 = vy3Var.j;
                if (smVar2 != null) {
                    z2 = smVar2.c();
                } else if (vy3Var.l && vy3Var.r.x() != null && vy3Var.r.x().b0 >= vy3Var.r.x().e[0] - 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (vy3Var.o != 1.0f && !z2 && !z) {
                    if (vy3Var.r.x() != null && vy3Var.r.x().j0) {
                        vy3Var.l = true;
                    } else if (vy3Var.r.x() != null && !vy3Var.r.x().j0) {
                        vy3Var.r.x().J(0, true, false);
                        vy3Var.r.x().start();
                    }
                } else {
                    vy3 vy3Var2 = (vy3) this.G.remove(i);
                    if (vy3Var.h && vy3Var.r.x() != null) {
                        vy3Var2.r.x().J(0, true, true);
                    }
                    vy3Var2.r.J();
                    sm smVar3 = vy3Var2.j;
                    if (smVar3 != null) {
                        smVar3.d(this.H);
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
        xw7.f(this.b).b(this, xw7.A0);
        xw7.f(this.b).b(this, xw7.b5);
        xw7.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G;
            if (i < arrayList.size()) {
                ((vy3) arrayList.get(i)).r.H();
                if (((vy3) arrayList.get(i)).j != null) {
                    ((vy3) arrayList.get(i)).j.f(this.H);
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
        xw7.f(this.b).n(this, xw7.A0);
        xw7.f(this.b).n(this, xw7.b5);
        xw7.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.G;
            if (i < arrayList.size()) {
                ((vy3) arrayList.get(i)).r.J();
                if (((vy3) arrayList.get(i)).j != null) {
                    ((vy3) arrayList.get(i)).j.d(this.H);
                }
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    public final void k(yd2 yd2Var, zv1 zv1Var, boolean z) {
        TLRPC.Document W;
        if (!zv1Var.z() && yd2Var.getMessageObject() != null && yd2Var.getMessageObject().i1() >= 0) {
            if (yd2Var.getMessageObject().f4() || zv1Var.f != null) {
                boolean n = n(yd2Var, -1, z, false);
                if (z && n) {
                    String Z1 = yd2Var.getMessageObject().Z1();
                    if (!l04.a(Z1) && !"🍑".equals(Z1) && !"⚰".equals(Z1) && !yd2Var.getMessageObject().f4() && !yd2Var.getMessageObject().L2()) {
                        try {
                            yd2Var.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                }
                if (!yd2Var.getMessageObject().f4() && yd2Var.getEffect() == null && (z || yd2Var.getMessageObject().o == null)) {
                    Integer F1 = pk7.u1(this.b).F1(this.J, this.K);
                    if ((F1 == null || F1.intValue() != 5) && this.F == null && n) {
                        b41 b41Var = b41.x;
                        if ((b41Var == null || !b41Var.m) && hqa.a1 > 0 && znc.h(this.b).e() != zv1Var.f.id) {
                            hqa.a1--;
                            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", hqa.a1).apply();
                            if (yd2Var.getMessageObject().L2()) {
                                W = yd2Var.getMessageObject().I0();
                            } else {
                                W = uz6.e0(this.b).W(yd2Var.getMessageObject().Z1());
                            }
                            hfb hfbVar = new hfb(zv1Var.getParentActivity(), null, 1, -1, W, zv1Var.getResourceProvider());
                            hfbVar.c.setVisibility(8);
                            hfbVar.b.setText(sy3.m(bm.W2(wi6.a0("EmojiInteractionTapHint", null, 2131751133, zv1Var.f.first_name)), hfbVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                            hfbVar.b.setTypeface(null);
                            hfbVar.b.setMaxLines(3);
                            hfbVar.b.setSingleLine(false);
                            dx4 dx4Var = new dx4(this, b41.g(zv1Var, hfbVar, 2750), false, (byte) 7);
                            this.F = dx4Var;
                            bm.h3(dx4Var, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                yd2Var.getMessageObject().R = false;
                yd2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                zv1Var.getMessagesStorage().c2(this.J, yd2Var.getMessageObject().k);
            }
        }
    }

    public final void l(yd2 yd2Var) {
        ArrayList arrayList;
        fc7 messageObject = yd2Var.getMessageObject();
        if (!messageObject.f4()) {
            String Z1 = messageObject.Z1();
            if (Z1 == null) {
                Z1 = messageObject.k.message;
            }
            String p = p(Z1);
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
            uz6.e0(this.b).o1(gu5.b(document), 2);
        }
    }

    public final boolean n(yd2 yd2Var, int i, boolean z, boolean z2) {
        if (yd2Var != null && this.G.size() <= 12) {
            fc7 messageObject = yd2Var.getMessageObject();
            if (yd2Var.getEffect() != null || yd2Var.getPhotoImage().D()) {
                String Z1 = messageObject.Z1();
                if (Z1 == null) {
                    Z1 = messageObject.k.message;
                }
                if (yd2Var.getEffect() != null || Z1 != null) {
                    float f = yd2Var.getPhotoImage().O0;
                    float f2 = yd2Var.getPhotoImage().N0;
                    if (yd2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
                        return d(p(Z1), yd2Var.getMessageObject().i1(), yd2Var.getMessageObject().I0(), messageObject, i, z, z2, f2, f, yd2Var.getMessageObject().Y3());
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, fc7 fc7Var) {
        zv1 zv1Var = this.a;
        if (zv1Var != null && !pk7.u1(this.b).P3() && zv1Var.getParentActivity() != null) {
            hfb hfbVar = new hfb(this.H.getContext(), null, 1, -1, fc7Var.I0(), zv1Var.getResourceProvider());
            hfbVar.b.setText(tL_messages_stickerSet.set.title);
            hfbVar.c.setText(wi6.M0(2131746542, null));
            z31 z31Var = new z31(zv1Var.getResourceProvider(), zv1Var.getParentActivity(), true);
            hfbVar.setButton(z31Var);
            z31Var.b = new uj3(this, fc7Var, (byte) 26);
            z31Var.e(wi6.M0(2131743037, null));
            b41 g = b41.g(zv1Var, hfbVar, 2750);
            g.b = fc7Var.i1();
            g.j();
        }
    }

    public void h() {
    }

    public void g(vy3 vy3Var) {
    }

    public wy3(int i, FrameLayout frameLayout) {
        this.H = frameLayout;
        this.b = i;
    }
}
