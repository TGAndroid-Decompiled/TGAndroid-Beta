package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public abstract class x6a extends FrameLayout implements zr7, otb {
    public static String[] c2;
    public final SparseIntArray A0;
    public boolean A1;
    public final ArrayList B0;
    public String B1;
    public final ArrayList C0;
    public ArrayList C1;
    public boolean D0;
    public ArrayList D1;
    public int E;
    public final ArrayList E0;
    public ArrayList E1;
    public int F;
    public final ArrayList F0;
    public ArrayList F1;
    public int G;
    public final ArrayList G0;
    public ValueAnimator G1;
    public b6a H;
    public final ArrayList H0;
    public boolean H1;
    public v6a I;
    public final ArrayList I0;
    public boolean I1;
    public boolean J;
    public final ArrayList J0;
    public ValueAnimator J1;
    public HashSet K;
    public ArrayList K0;
    public a5a K1;
    public final HashSet L;
    public final ArrayList L0;
    public i27 L1;
    public final Paint M;
    public ArrayList M0;
    public boolean M1;
    public final Paint N;
    public final ArrayList N0;
    public boolean N1;
    public Drawable O;
    public final boolean O0;
    public View O1;
    public g6a P;
    public boolean P0;
    public int P1;
    public boolean Q;
    public Integer Q0;
    public int Q1;
    public boolean R;
    public boolean R0;
    public long R1;
    public boolean S;
    public List S0;
    public p5b S1;
    public final ArrayList T;
    public g6a T0;
    public final a5a T1;
    public boolean U;
    public boolean U0;
    public final a5a U1;
    public x5a V;
    public float V0;
    public m6a V1;
    public final int W;
    public final ImageReceiver W0;
    public ValueAnimator W1;
    public dm X0;
    public ValueAnimator X1;
    public m5a Y0;
    public final bo Y1;
    public final Integer Z0;
    public final Paint Z1;
    public int a;
    public final int a0;
    public final rtb a1;
    public Integer a2;
    public int b;
    public final r5a b0;
    public float b1;
    public int c;
    public final y81 c0;
    public float c1;
    public int d;
    public final a14[] d0;
    public final e d1;
    public int e;
    public a14 e0;
    public final byte e1;
    public int f;
    public final p5a f0;
    public final v5a f1;
    public final o5a g0;
    public int g1;
    public int h;
    public final rw8 h0;
    public boolean h1;
    public final u5a i0;
    public boolean i1;
    public final k5a j0;
    public ValueAnimator j1;
    public final FrameLayout k0;
    public Drawable k1;
    public final eu l0;
    public PorterDuffColorFilter l1;
    public final af0 m0;
    public final boolean m1;
    public int n;
    public final View n0;
    public float n1;
    public final h82 o0;
    public int o1;
    public final View p0;
    public bm p1;
    public final w5a q0;
    public Rect q1;
    public int r;
    public final h6a r0;
    public View r1;
    public int s;
    public final l5a s0;
    public float s1;
    public final d07 t0;
    public g6a t1;
    public final View u0;
    public Rect u1;
    public int v0;
    public final OvershootInterpolator v1;
    public int w;
    public final ArrayList w0;
    public ValueAnimator w1;
    public int x;
    public final SparseIntArray x0;
    public boolean x1;
    public int y;
    public final SparseIntArray y0;
    public boolean y1;
    public final SparseIntArray z0;
    public boolean z1;
    public static final List b2 = Arrays.asList("😖", "😫", "🫠", "😨", "❓");
    public static final boolean[] d2 = new boolean[4];
    public static final HashMap e2 = new HashMap();

    public x6a(org.telegram.ui.ActionBar.e r40, android.content.Context r41, boolean r42, java.lang.Integer r43, int r44, boolean r45, defpackage.rtb r46, int r47, int r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x6a.<init>(org.telegram.ui.ActionBar.e, android.content.Context, boolean, java.lang.Integer, int, boolean, rtb, int, int):void");
    }

    public static void D(int i, af0 af0Var) {
        List list;
        cr5 b;
        String str;
        if (af0Var != null) {
            ArrayList arrayList = new ArrayList(gw6.d0(i).t0[1]);
            Collections.shuffle(arrayList);
            int round = (int) Math.round(Math.random() * 10.0d);
            TLRPC.Document document = null;
            int i2 = 0;
            while (true) {
                int size = arrayList.size();
                list = b2;
                if (i2 >= size) {
                    break;
                }
                if ((arrayList.get(i2) instanceof TLRPC.TL_stickerSetFullCovered) && ((TLRPC.TL_stickerSetFullCovered) arrayList.get(i2)).documents != null) {
                    ArrayList arrayList2 = new ArrayList(((TLRPC.TL_stickerSetFullCovered) arrayList.get(i2)).documents);
                    Collections.shuffle(arrayList2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        TLRPC.Document document2 = (TLRPC.Document) arrayList2.get(i3);
                        if (document2 != null && list.contains(s87.V(document2, null, null))) {
                            int i4 = round - 1;
                            if (round <= 0) {
                                round = i4;
                                document = document2;
                                break;
                            }
                            round = i4;
                            document = document2;
                        }
                        i3++;
                    }
                }
                if (document != null && round <= 0) {
                    break;
                }
                i2++;
            }
            if (document == null || round > 0) {
                ArrayList arrayList3 = new ArrayList(gw6.d0(i).t0(5));
                Collections.shuffle(arrayList3);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    if (arrayList3.get(i5) != null && ((TLRPC.TL_messages_stickerSet) arrayList3.get(i5)).documents != null) {
                        ArrayList arrayList4 = new ArrayList(((TLRPC.TL_messages_stickerSet) arrayList3.get(i5)).documents);
                        Collections.shuffle(arrayList4);
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList4.size()) {
                                break;
                            }
                            TLRPC.Document document3 = (TLRPC.Document) arrayList4.get(i6);
                            if (document3 != null && list.contains(s87.V(document3, null, null))) {
                                int i7 = round - 1;
                                if (round <= 0) {
                                    round = i7;
                                    document = document3;
                                    break;
                                }
                                round = i7;
                                document = document3;
                            }
                            i6++;
                        }
                    }
                    if (document != null && round <= 0) {
                        break;
                    }
                }
            }
            if (document != null) {
                bmb d = mr3.d(document.thumbs, wtb.m6, 0.2f, false);
                TLRPC.PhotoSize x = pe4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = cr5.b(document);
                    if (d != null) {
                        d.e = 512;
                        d.f = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && s87.K2(document, false)) {
                        d.e = 512;
                        d.f = 512;
                    }
                    b = cr5.b(document);
                    str = "36_36";
                }
                af0Var.setLayerNum(7);
                af0Var.setRoundRadius(ol.M(4.0f));
                af0Var.k(b, str, cr5.c(x, document), "36_36", d, document);
            }
        }
    }

    public static void c(x6a x6aVar, dm dmVar) {
        x6aVar.setBigReactionAnimatedEmoji(dmVar);
    }

    public int getCacheType() {
        int i = 13;
        int i2 = this.a0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return dm.f();
            }
            if (i2 != 3 && i2 != 4) {
                i = 2;
                if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10 && i2 != 2) {
                    return 3;
                }
            }
        }
        return i;
    }

    public Drawable getPremiumStar() {
        Drawable e;
        if (this.k1 == null) {
            int i = this.a0;
            if (i != 5 && i != 9 && i != 10 && i != 7) {
                e = z00.e(a.b, 2131232370);
                this.k1 = e;
            } else {
                e = z00.e(a.b, 2131232141);
                this.k1 = e;
            }
            e.setColorFilter(this.l1);
        }
        return this.k1;
    }

    public static ArrayList i(ArrayList arrayList, HashSet hashSet) {
        if (hashSet == null) {
            return arrayList;
        }
        int i = 0;
        while (i < arrayList.size()) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i);
            if (document == null || hashSet.contains(Long.valueOf(document.id))) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        return arrayList;
    }

    public static TLRPC.Document j(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, String str) {
        long j;
        if (tL_messages_stickerSet == null) {
            return null;
        }
        String c = sx3.c(str);
        int i = 0;
        while (true) {
            if (i < tL_messages_stickerSet.packs.size()) {
                if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(sx3.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
                    j = tL_messages_stickerSet.packs.get(i).documents.get(0).longValue();
                    break;
                }
                i++;
            } else {
                j = 0;
                break;
            }
        }
        if (j == 0) {
            return null;
        }
        for (int i2 = 0; i2 < tL_messages_stickerSet.documents.size(); i2++) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(i2);
            if (document.id == j) {
                return document;
            }
        }
        return null;
    }

    public static void s(int i) {
        boolean[] zArr = d2;
        if (!zArr[i]) {
            gw6.d0(i);
            zArr[i] = true;
            gw6.d0(i).D(5);
            gw6.d0(i).N(0, true);
            gw6.d0(i).C();
            gw6.d0(i).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
            gw6.d0(i).R();
            gw6.d0(i).x();
            m8b.F3.c(i, 1, new di3(i, (byte) 1));
        }
    }

    public void setBigReactionAnimatedEmoji(dm dmVar) {
        dm dmVar2;
        if (this.J && (dmVar2 = this.X0) != dmVar) {
            if (dmVar2 != null) {
                dmVar2.o(this);
            }
            this.X0 = dmVar;
            if (dmVar != null) {
                dmVar.setColorFilter(this.l1);
                this.X0.b(this);
            }
        }
    }

    public final void A(Long l) {
        this.L.remove(l);
        u5a u5aVar = this.i0;
        if (u5aVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < u5aVar.getChildCount(); i2++) {
                if (u5aVar.getChildAt(i2) instanceof g6a) {
                    g6a g6aVar = (g6a) u5aVar.getChildAt(i2);
                    om omVar = g6aVar.e;
                    if (omVar != null && omVar.getDocumentId() == l.longValue()) {
                        g6aVar.f();
                    } else {
                        TLRPC.Document document = g6aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            g6aVar.f();
                        }
                    }
                    z = true;
                }
            }
            u5aVar.invalidate();
            if (!z) {
                while (true) {
                    ArrayList arrayList = this.w0;
                    if (i < arrayList.size()) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (longValue == (l.longValue() * 13) + 62425 || longValue == (l.longValue() * 13) + 3212) {
                            break;
                        }
                        i++;
                    } else {
                        return;
                    }
                }
                w5a w5aVar = this.q0;
                if (w5aVar != null) {
                    w5aVar.g(i);
                }
            }
        }
    }

    public final void B(boolean r47, boolean r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x6a.B(boolean, boolean, boolean):void");
    }

    public final void C() {
        o5a o5aVar = this.g0;
        if (o5aVar == null) {
            return;
        }
        if (this.A1) {
            o5aVar.clearAnimation();
            o5aVar.setVisibility(0);
            o5aVar.animate().translationY(0.0f).start();
            return;
        }
        u5a u5aVar = this.i0;
        if (u5aVar.getChildCount() > 0) {
            View childAt = u5aVar.getChildAt(0);
            if (RecyclerView.S(childAt) == this.a && "searchbox".equals(childAt.getTag())) {
                o5aVar.setVisibility(0);
                o5aVar.setTranslationY(childAt.getY());
                return;
            }
            o5aVar.setTranslationY(-ol.M(52.0f));
            return;
        }
        o5aVar.setTranslationY(-ol.M(52.0f));
    }

    public final void E(float f) {
        int i;
        int i2 = -1;
        View view = this.n0;
        if (view != null) {
            float interpolation = j63.g.getInterpolation(yze.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            if (m()) {
                i = -1;
            } else {
                i = 1;
            }
            view.setScaleY(interpolation * i);
        }
        h82 h82Var = this.o0;
        if (h82Var != null) {
            float a = yze.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            h82Var.setAlpha(a);
            h82Var.setScaleX(a);
            if (!m()) {
                i2 = 1;
            }
            h82Var.setScaleY(a * i2);
        }
        float f2 = 800.0f * f;
        float f3 = f2 - 40.0f;
        float a2 = yze.a(f3 / 700.0f, 0.0f, 1.0f);
        float a3 = yze.a((f2 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = yze.a(f3 / 750.0f, 0.0f, 1.0f);
        float a5 = yze.a((f2 - 30.0f) / 120.0f, 0.0f, 1.0f);
        j63 j63Var = j63.h;
        float interpolation2 = j63Var.getInterpolation(a2);
        float interpolation3 = j63Var.getInterpolation(a3);
        this.c0.setAlpha(a5);
        this.g0.setAlpha(a5);
        int i3 = 0;
        for (int i4 = 0; i4 < this.e0.b.getChildCount(); i4++) {
            this.e0.b.getChildAt(i4).setAlpha(a5);
        }
        if (this.p1 != null) {
            invalidate();
        }
        float f4 = 1.0f - a5;
        r5a r5aVar = this.b0;
        r5aVar.setTranslationY(ol.M(-5.0f) * f4);
        if (h82Var != null) {
            h82Var.setTranslationY(ol.M(-5.0f) * f4);
        }
        this.b1 = (interpolation2 * 0.85f) + 0.15f;
        this.c1 = (interpolation3 * 0.925f) + 0.075f;
        r5aVar.invalidateOutline();
        if (h82Var != null) {
            h82Var.setAlpha(a5);
        }
        p5a p5aVar = this.f0;
        p5aVar.setAlpha(a5);
        p5aVar.setScaleX(Math.min(this.b1, 1.0f));
        float pivotX = p5aVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(r5aVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(r5aVar.getHeight(), 2.0d) + Math.pow(r5aVar.getWidth() - pivotX, 2.0d)));
        for (int i5 = 0; i5 < this.e0.b.getChildCount(); i5++) {
            View childAt = this.e0.b.getChildAt(i5);
            if (f == 0.0f) {
                childAt.setLayerType(2, null);
            } else if (f == 1.0f) {
                childAt.setLayerType(0, null);
            }
            float width = ((childAt.getWidth() / 2.0f) + childAt.getLeft()) - pivotX;
            float height = (childAt.getHeight() / 2.0f) + childAt.getTop();
            if (m()) {
                height = getMeasuredHeight() - height;
            }
            float s = ol.s(a4, (float) Math.sqrt(z00.x(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            u5a u5aVar = this.i0;
            if (i3 < u5aVar.getChildCount()) {
                View childAt2 = u5aVar.getChildAt(i3);
                if (childAt2 instanceof g6a) {
                    g6a g6aVar = (g6a) childAt2;
                    float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                    float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                    if (m()) {
                        height2 = getMeasuredHeight() - height2;
                    }
                    float s2 = ol.s(a4, (float) Math.sqrt(z00.x(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                    if (Float.isNaN(s2)) {
                        s2 = 0.0f;
                    }
                    g6aVar.setAnimatedScale(s2);
                }
                i3++;
            } else {
                this.l0.invalidate();
                u5aVar.invalidate();
                return;
            }
        }
    }

    public boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return true;
    }

    public final long d() {
        return Math.max(450L, Math.min(55, this.Q1 - this.P1) * 30);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.x0;
        a5a a5aVar = this.U1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.R)) {
                ol.r(a5aVar);
                ol.d3(a5aVar);
            }
        } else if (i == ds7.A0) {
            ol.r(a5aVar);
            ol.d3(a5aVar);
        } else if (i == ds7.C1) {
            ol.r(a5aVar);
            ol.d3(a5aVar);
        } else if (i == ds7.B0) {
            ol.r(a5aVar);
            ol.d3(a5aVar);
        } else if (i == ds7.l4) {
            ym0 ym0Var = new ym0((byte) 12);
            u5a u5aVar = this.i0;
            ol.e0(u5aVar, ym0Var);
            if (u5aVar != null) {
                u5aVar.invalidate();
            }
        } else if (i == ds7.H3 && ((Long) objArr[0]).longValue() == xgc.h(this.W).e()) {
            ol.r(a5aVar);
            ol.d3(a5aVar);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        float scaleY;
        int i;
        float pivotY;
        float measuredHeight;
        bm bmVar = this.p1;
        if (bmVar != null && (num = this.Z0) != null) {
            Rect bounds = bmVar.getBounds();
            View view = this.r1;
            if (view == null) {
                scaleY = 1.0f;
            } else {
                scaleY = view.getScaleY();
            }
            int alpha = this.p1.getAlpha();
            View view2 = this.r1;
            if (view2 == null) {
                bounds.height();
            } else {
                view2.getHeight();
            }
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.p1.w = (int) (Math.pow(this.b0.getAlpha(), 0.25d) * alpha * this.n1);
            if (this.q1 == null) {
                this.q1 = new Rect();
            }
            if (scaleY > 1.0f && scaleY < 1.5f) {
                i = 2;
            } else {
                i = 0;
            }
            float f = i;
            View view3 = this.r1;
            if (view3 == null) {
                pivotY = 0.0f;
            } else {
                pivotY = view3.getPivotY();
            }
            float intValue = num.intValue() + f;
            float centerY = (scaleY - 1.0f) * (bounds.centerY() - pivotY);
            boolean m = m();
            byte b = this.e1;
            if (!m) {
                measuredHeight = ol.M(b);
            } else {
                measuredHeight = getMeasuredHeight() - (ol.M(b) / 2.0f);
            }
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + centerY + measuredHeight;
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.q1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            bm bmVar2 = this.p1;
            Rect rect = this.q1;
            int i2 = rect.left;
            Rect rect2 = this.q1;
            bmVar2.setBounds(i2, rect.top, (int) ((rect.width() / scaleY) + i2), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.q1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.p1.draw(canvas);
            bm bmVar3 = this.p1;
            bmVar3.w = alpha;
            bmVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        g6a g6aVar = this.t1;
        if (g6aVar != null && this.u1 != null && g6aVar.F != null) {
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.t1.F.setAlpha((int) (this.s1 * 255.0f));
            this.t1.F.setBounds(this.u1);
            this.t1.F.setColorFilter(new PorterDuffColorFilter(lo2.f(1.0f - this.n1, this.g1, this.o1), PorterDuff.Mode.SRC_IN));
            this.t1.F.draw(canvas);
            canvas.restore();
        }
    }

    public final long e() {
        return Math.max(300L, Math.min(45, this.Q1 - this.P1) * 25) + d() + 16;
    }

    public final void f() {
        View view;
        float f;
        if (this.H1) {
            view = this.j0;
        } else {
            view = this.i0;
        }
        boolean canScrollVertically = view.canScrollVertically(1);
        if (canScrollVertically != this.x1) {
            this.x1 = canScrollVertically;
            ViewPropertyAnimator animate = this.p0.animate();
            if (canScrollVertically) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            np8.s(animate, f, 200L);
        }
    }

    public final boolean g() {
        if (!this.U) {
            ValueAnimator valueAnimator = this.W1;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public p5b getCollectionParticles() {
        p5b p5bVar = this.S1;
        if (p5bVar == null) {
            p5b p5bVar2 = new p5b(1, 8);
            this.S1 = p5bVar2;
            return p5bVar2;
        }
        return p5bVar;
    }

    public long getDialogId() {
        return xgc.h(this.W).e();
    }

    public float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    public final void h(int r9, android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x6a.h(int, android.view.View):void");
    }

    public final void k() {
        String str;
        int i = this.a0;
        if (i != 2) {
            StringBuilder sb = new StringBuilder("emoji");
            if (i != 0 && i != 12 && i != 9 && i != 10) {
                str = "reaction";
            } else {
                str = "status";
            }
            String k = z00.k(sb, str, "usehint");
            int i2 = yg7.e1().getInt(k, 0);
            if (i2 <= 3) {
                yg7.e1().edit().putInt(k, i2 + 1).apply();
            }
        }
    }

    public final boolean m() {
        int i = this.a0;
        if (i != 5 && i != 10 && i != 12 && i != 15) {
            return false;
        }
        return true;
    }

    public final void n(android.view.View r14, defpackage.om r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x6a.n(android.view.View, om):void");
    }

    public abstract void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num);

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        int i = this.W;
        ds7.f(i).b(this, ds7.A0);
        ds7.f(i).b(this, ds7.x0);
        ds7.f(i).b(this, ds7.C1);
        ds7.f(i).b(this, ds7.B0);
        ds7.e().b(this, ds7.l4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            ds7.f(i).b(this, ds7.H3);
        }
        bm bmVar = this.p1;
        if (bmVar != null) {
            bmVar.n = this;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.J = false;
        int i = this.W;
        ds7.f(i).n(this, ds7.A0);
        ds7.f(i).n(this, ds7.x0);
        ds7.f(i).n(this, ds7.C1);
        ds7.f(i).n(this, ds7.B0);
        ds7.e().n(this, ds7.l4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            ds7.f(i).n(this, ds7.H3);
        }
        bm bmVar = this.p1;
        if (bmVar != null) {
            bmVar.n = null;
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.a0 == 6) {
            this.s0.x1((getMeasuredWidth() / ol.M(42.0f)) * 5);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.R0;
        int i3 = this.a0;
        if (z && i3 != 3 && i3 != 4) {
            Point point = ol.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(ol.M(324.0f), point.x * 0.95f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.min(ol.M(330.0f), point.y * 0.75f), Integer.MIN_VALUE));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (ol.q.y * 0.35f), Integer.MIN_VALUE));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public final void r(m6a m6aVar) {
        Integer num = this.a2;
        if (num != null) {
            Parcelable parcelable = (Parcelable) e2.get(num);
        }
        this.V1 = m6aVar;
        boolean z = this.R0;
        u5a u5aVar = this.i0;
        if (!z) {
            f();
            for (int i = 0; i < u5aVar.getChildCount(); i++) {
                View childAt = u5aVar.getChildAt(i);
                childAt.setScaleX(1.0f);
                childAt.setScaleY(1.0f);
            }
            return;
        }
        ValueAnimator valueAnimator = this.W1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.W1 = null;
        }
        ValueAnimator valueAnimator2 = this.X1;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.X1 = null;
        }
        int i2 = this.a0;
        if (i2 != 3 && i2 != 4 && i2 != 6) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.W1 = ofFloat;
            ofFloat.addUpdateListener(new z4a(this, (byte) 0));
            this.W1.addListener(new qb9(this, (byte) 9));
            a5a a5aVar = new a5a(this, (byte) 0);
            lm5.f = true;
            lm5.e = true;
            lm5.g = false;
            if (lm5.d) {
                lm5.d = false;
            }
            lm5.c = a5aVar;
            ds7.e().k(ds7.j1, 512);
            this.Y1.d();
            this.W1.setDuration(800L);
            u5aVar.setLayerType(2, null);
            this.g0.setLayerType(2, null);
            this.f0.setLayerType(2, null);
            this.c0.setLayerType(2, null);
            h82 h82Var = this.o0;
            if (h82Var != null) {
                h82Var.setLayerType(2, null);
            }
            View view = this.n0;
            if (view != null) {
                view.setLayerType(2, null);
            }
            this.e0.m(true);
            E(0.0f);
            return;
        }
        f();
        E(1.0f);
    }

    public void setAnimationsEnabled(boolean z) {
        this.Q = z;
    }

    public void setBackgroundDelegate(x5a x5aVar) {
        this.V = x5aVar;
    }

    public void setDrawBackground(boolean z) {
        this.R0 = z;
        this.b0.setClipToOutline(z);
        y81 y81Var = this.c0;
        if (!z) {
            y81Var.setVisibility(8);
        } else {
            y81Var.setVisibility(0);
        }
    }

    public void setEnterAnimationInProgress(boolean z) {
        if (this.U != z) {
            this.U = z;
            if (!z) {
                ol.e0(this.i0, new ym0((byte) 26));
                int i = 0;
                while (true) {
                    int childCount = this.e0.b.getChildCount();
                    a14 a14Var = this.e0;
                    if (i < childCount) {
                        View childAt = a14Var.b.getChildAt(i);
                        childAt.setScaleX(1.0f);
                        childAt.setScaleY(1.0f);
                        i++;
                    } else {
                        a14Var.b.invalidate();
                        return;
                    }
                }
            }
        }
    }

    public void setExpireDateHint(int i) {
        if (i <= 0) {
            return;
        }
        this.P0 = true;
        this.Q0 = Integer.valueOf(i);
        B(true, false, true);
    }

    public void setForUser(boolean z) {
        this.S = z;
        B(false, false, true);
    }

    public void setForumIconDrawable(Drawable drawable) {
        this.O = drawable;
        g6a g6aVar = this.P;
        if (g6aVar != null) {
            g6aVar.h.g0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.i1 = z;
    }

    public void setOnLongPressedListener(v6a v6aVar) {
        this.I = v6aVar;
    }

    public void setRecentReactions(List<ea9> list) {
        this.S0 = list;
        B(false, true, true);
    }

    public void setSaveState(int i) {
        this.a2 = Integer.valueOf(i);
    }

    public void setSelected(Long l) {
        HashSet hashSet = this.L;
        hashSet.clear();
        hashSet.add(l);
        u5a u5aVar = this.i0;
        if (u5aVar != null) {
            for (int i = 0; i < u5aVar.getChildCount(); i++) {
                if (u5aVar.getChildAt(i) instanceof g6a) {
                    g6a g6aVar = (g6a) u5aVar.getChildAt(i);
                    om omVar = g6aVar.e;
                    if (omVar != null) {
                        g6aVar.d(hashSet.contains(Long.valueOf(omVar.getDocumentId())), true);
                    } else {
                        g6aVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            u5aVar.invalidate();
        }
    }

    public void setSelectedReaction(ea9 ea9Var) {
        this.K.clear();
        this.K.add(ea9Var);
        u5a u5aVar = this.i0;
        if (u5aVar != null) {
            for (int i = 0; i < u5aVar.getChildCount(); i++) {
                if (u5aVar.getChildAt(i) instanceof g6a) {
                    g6a g6aVar = (g6a) u5aVar.getChildAt(i);
                    g6aVar.d(this.K.contains(g6aVar.y), true);
                }
            }
            u5aVar.invalidate();
        }
        k5a k5aVar = this.j0;
        if (k5aVar != null) {
            for (int i2 = 0; i2 < k5aVar.getChildCount(); i2++) {
                if (k5aVar.getChildAt(i2) instanceof g6a) {
                    g6a g6aVar2 = (g6a) k5aVar.getChildAt(i2);
                    g6aVar2.d(this.K.contains(g6aVar2.y), true);
                }
            }
            k5aVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.K.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.K.add(ea9.b(str));
        }
        u5a u5aVar = this.i0;
        if (u5aVar != null) {
            for (int i2 = 0; i2 < u5aVar.getChildCount(); i2++) {
                if (u5aVar.getChildAt(i2) instanceof g6a) {
                    g6a g6aVar = (g6a) u5aVar.getChildAt(i2);
                    g6aVar.d(this.K.contains(g6aVar.y), true);
                }
            }
            u5aVar.invalidate();
        }
    }

    public boolean t() {
        return false;
    }

    public final void u(int i, int i2) {
        int i3;
        l5a l5aVar = this.s0;
        View m = l5aVar.m(i);
        int K0 = l5aVar.K0();
        if ((m == null && Math.abs(i - K0) > 72.0f) || !lka.c()) {
            if (l5aVar.K0() < i) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            d07 d07Var = this.t0;
            d07Var.b = i3;
            d07Var.o(i, i2, false, false);
            return;
        }
        ey3 ey3Var = new ey3((byte) 4, this.i0.getContext(), this);
        ey3Var.a = i;
        ey3Var.p = i2;
        l5aVar.v0(ey3Var);
    }

    @Override
    public final void updateColors() {
        int v0;
        try {
            if (!this.m1 || (v0 = wtb.v0(wtb.v6, this.a1)) == this.g1) {
                return;
            }
            this.g1 = v0;
            this.N.setColor(lo2.o(v0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.g1, PorterDuff.Mode.SRC_IN);
            this.l1 = porterDuffColorFilter;
            dm dmVar = this.X0;
            if (dmVar != null) {
                dmVar.setColorFilter(porterDuffColorFilter);
            }
            u5a u5aVar = this.i0;
            if (u5aVar != null) {
                u5aVar.invalidate();
            }
            k5a k5aVar = this.j0;
            if (k5aVar != null) {
                k5aVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void v(String str, boolean z, boolean z2) {
        long j;
        a5a a5aVar = this.K1;
        if (a5aVar != null) {
            ol.r(a5aVar);
            this.K1 = null;
        }
        i27 i27Var = this.L1;
        if (i27Var != null) {
            ol.r(i27Var);
            this.L1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        h6a h6aVar = this.r0;
        o5a o5aVar = this.g0;
        if (isEmpty) {
            this.z1 = false;
            this.A1 = false;
            z(false, z);
            if (o5aVar != null) {
                o5aVar.d(true);
                o5aVar.c(false);
            }
            h6aVar.E(true);
            this.B1 = null;
        } else {
            boolean z3 = this.z1;
            boolean z4 = !z3;
            this.z1 = true;
            this.A1 = false;
            if (o5aVar != null) {
                o5aVar.f.b(2);
            }
            if (!z3) {
                ArrayList arrayList = this.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = this.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = this.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                h6aVar.E(false);
            } else if (!str.equals(this.B1)) {
                a5a a5aVar2 = new a5a(this, (byte) 1);
                this.K1 = a5aVar2;
                ol.e3(a5aVar2, 120L);
            }
            this.B1 = str;
            String[] G0 = ol.G0();
            if (!Arrays.equals(G0, c2)) {
                gw6.d0(this.W).O(G0, false);
            }
            c2 = G0;
            i27 i27Var2 = new i27(this, str, z, z4, G0, (byte) 4);
            this.L1 = i27Var2;
            if (z2) {
                j = 425;
            } else {
                j = 0;
            }
            ol.e3(i27Var2, j);
            if (o5aVar != null) {
                o5aVar.f.b(2);
                o5aVar.c(z);
            }
        }
        C();
    }

    public final void w(float f) {
        ValueAnimator valueAnimator = this.j1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.j1 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.u0.getAlpha(), f * 0.25f);
        this.j1 = ofFloat;
        ofFloat.addUpdateListener(new z4a(this, (byte) 3));
        this.j1.setDuration(200L);
        this.j1.setInterpolator(j63.f);
        this.j1.start();
    }

    public final void x(Long l, boolean z) {
        boolean z2;
        HashSet hashSet = this.L;
        if (!hashSet.contains(l)) {
            hashSet.add(l);
            z2 = true;
        } else {
            hashSet.remove(l);
            z2 = false;
        }
        u5a u5aVar = this.i0;
        if (u5aVar != null) {
            for (int i = 0; i < u5aVar.getChildCount(); i++) {
                if (u5aVar.getChildAt(i) instanceof g6a) {
                    g6a g6aVar = (g6a) u5aVar.getChildAt(i);
                    om omVar = g6aVar.e;
                    if (omVar != null && omVar.getDocumentId() == l.longValue()) {
                        g6aVar.e(z2, z);
                    } else {
                        TLRPC.Document document = g6aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            g6aVar.e(z2, z);
                        }
                    }
                }
            }
            u5aVar.invalidate();
        }
    }

    public final void y(bm bmVar, View view) {
        int i;
        Integer num;
        if (bmVar != null && (num = bmVar.G) != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        this.o1 = i;
        this.p1 = bmVar;
        this.r1 = view;
        if (this.J && bmVar != null) {
            bmVar.n = this;
        }
        invalidate();
    }

    public final void z(boolean z, boolean z2) {
        float f;
        if (this.H1 == z) {
            return;
        }
        this.H1 = z;
        u5a u5aVar = this.i0;
        u5aVar.setVisibility(0);
        k5a k5aVar = this.j0;
        k5aVar.setVisibility(0);
        ValueAnimator valueAnimator = this.G1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.J1;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.J1 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G1 = ofFloat;
        ofFloat.addUpdateListener(new d5a(this, z, (byte) 0));
        this.G1.addListener(new q5a(this, z, (byte) 0));
        this.G1.setDuration(320L);
        this.G1.setInterpolator(j63.h);
        this.G1.start();
        ViewPropertyAnimator animate = ((View) u5aVar.getParent()).animate();
        if (this.H1 && z2) {
            f = -ol.M(36.0f);
        } else {
            f = 0.0f;
        }
        np8.t(animate.translationY(f).setUpdateListener(new z4a(this, (byte) 2)), j63.f, 160L);
        if (this.H1 && z2) {
            k5aVar.setPadding(ol.M(5.0f), ol.M(54.0f), ol.M(5.0f), ol.M(38.0f));
        } else {
            k5aVar.setPadding(ol.M(5.0f), ol.M(54.0f), ol.M(5.0f), ol.M(38.0f));
        }
        f();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void l() {
    }

    public void p() {
    }

    public void setOnRecentClearedListener(w6a w6aVar) {
    }

    @Override
    public void setPressed(boolean z) {
    }

    public void q(g6a g6aVar, ea9 ea9Var) {
    }

    public void setSelectedReactions(HashSet<ea9> hashSet) {
        this.K = hashSet;
        HashSet hashSet2 = this.L;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((ea9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((ea9) arrayList.get(i)).g));
            }
        }
    }

    public x6a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, rtb rtbVar, int i2) {
        this(eVar, context, z, num, i, z2, rtbVar, i2, wtb.v0(wtb.v6, rtbVar));
    }

    public x6a(e eVar, Context context, boolean z, Integer num, int i, rtb rtbVar) {
        this(eVar, context, z, num, i, true, rtbVar, 16);
    }
}
