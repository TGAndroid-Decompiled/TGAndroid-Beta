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
public abstract class y3a extends FrameLayout implements ap7, hqb {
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
    public c3a H;
    public final ArrayList H0;
    public boolean H1;
    public w3a I;
    public final ArrayList I0;
    public boolean I1;
    public boolean J;
    public final ArrayList J0;
    public ValueAnimator J1;
    public HashSet K;
    public ArrayList K0;
    public b2a K1;
    public final HashSet L;
    public final ArrayList L0;
    public qz6 L1;
    public final Paint M;
    public ArrayList M0;
    public boolean M1;
    public final Paint N;
    public final ArrayList N0;
    public boolean N1;
    public Drawable O;
    public final boolean O0;
    public View O1;
    public h3a P;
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
    public m2b S1;
    public final ArrayList T;
    public h3a T0;
    public final b2a T1;
    public boolean U;
    public boolean U0;
    public final b2a U1;
    public y2a V;
    public float V0;
    public n3a V1;
    public final int W;
    public final ImageReceiver W0;
    public ValueAnimator W1;
    public vl X0;
    public ValueAnimator X1;
    public n2a Y0;
    public final on Y1;
    public final Integer Z0;
    public final Paint Z1;
    public int a;
    public final int a0;
    public final kqb a1;
    public Integer a2;
    public int b;
    public final s2a b0;
    public float b1;
    public int c;
    public final b81 c0;
    public float c1;
    public int d;
    public final gz3[] d0;
    public final e d1;
    public int e;
    public gz3 e0;
    public final byte e1;
    public int f;
    public final q2a f0;
    public final w2a f1;
    public final p2a g0;
    public int g1;
    public int h;
    public final ot8 h0;
    public boolean h1;
    public final v2a i0;
    public boolean i1;
    public final l2a j0;
    public ValueAnimator j1;
    public final FrameLayout k0;
    public Drawable k1;
    public final st l0;
    public PorterDuffColorFilter l1;
    public final de0 m0;
    public final boolean m1;
    public int n;
    public final View n0;
    public float n1;
    public final z62 o0;
    public int o1;
    public final View p0;
    public tl p1;
    public final x2a q0;
    public Rect q1;
    public int r;
    public final i3a r0;
    public View r1;
    public int s;
    public final m2a s0;
    public float s1;
    public final lx6 t0;
    public h3a t1;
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

    public y3a(org.telegram.ui.ActionBar.e r40, android.content.Context r41, boolean r42, java.lang.Integer r43, int r44, boolean r45, defpackage.kqb r46, int r47, int r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y3a.<init>(org.telegram.ui.ActionBar.e, android.content.Context, boolean, java.lang.Integer, int, boolean, kqb, int, int):void");
    }

    public static void D(int i, de0 de0Var) {
        List list;
        io5 b;
        String str;
        if (de0Var != null) {
            ArrayList arrayList = new ArrayList(ot6.d0(i).t0[1]);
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
                        if (document2 != null && list.contains(y57.V(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(ot6.d0(i).t0(5));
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
                            if (document3 != null && list.contains(y57.V(document3, null, null))) {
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
                wib d = vp3.d(document.thumbs, pqb.m6, 0.2f, false);
                TLRPC.PhotoSize x = tc4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = io5.b(document);
                    if (d != null) {
                        d.e = 512;
                        d.f = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && y57.K2(document, false)) {
                        d.e = 512;
                        d.f = 512;
                    }
                    b = io5.b(document);
                    str = "36_36";
                }
                de0Var.setLayerNum(7);
                de0Var.setRoundRadius(gl.M(4.0f));
                de0Var.k(b, str, io5.c(x, document), "36_36", d, document);
            }
        }
    }

    public static void c(y3a y3aVar, vl vlVar) {
        y3aVar.setBigReactionAnimatedEmoji(vlVar);
    }

    public int getCacheType() {
        int i = 13;
        int i2 = this.a0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return vl.f();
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
                e = b00.e(a.b, 2131232370);
                this.k1 = e;
            } else {
                e = b00.e(a.b, 2131232141);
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
        String c = yv3.c(str);
        int i = 0;
        while (true) {
            if (i < tL_messages_stickerSet.packs.size()) {
                if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(yv3.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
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
            ot6.d0(i);
            zArr[i] = true;
            ot6.d0(i).D(5);
            ot6.d0(i).N(0, true);
            ot6.d0(i).C();
            ot6.d0(i).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
            ot6.d0(i).R();
            ot6.d0(i).x();
            i5b.F3.c(i, 1, new og3(i, (byte) 1));
        }
    }

    public void setBigReactionAnimatedEmoji(vl vlVar) {
        vl vlVar2;
        if (this.J && (vlVar2 = this.X0) != vlVar) {
            if (vlVar2 != null) {
                vlVar2.o(this);
            }
            this.X0 = vlVar;
            if (vlVar != null) {
                vlVar.setColorFilter(this.l1);
                this.X0.b(this);
            }
        }
    }

    public final void A(Long l) {
        this.L.remove(l);
        v2a v2aVar = this.i0;
        if (v2aVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < v2aVar.getChildCount(); i2++) {
                if (v2aVar.getChildAt(i2) instanceof h3a) {
                    h3a h3aVar = (h3a) v2aVar.getChildAt(i2);
                    gm gmVar = h3aVar.e;
                    if (gmVar != null && gmVar.getDocumentId() == l.longValue()) {
                        h3aVar.f();
                    } else {
                        TLRPC.Document document = h3aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            h3aVar.f();
                        }
                    }
                    z = true;
                }
            }
            v2aVar.invalidate();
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
                x2a x2aVar = this.q0;
                if (x2aVar != null) {
                    x2aVar.g(i);
                }
            }
        }
    }

    public final void B(boolean r47, boolean r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y3a.B(boolean, boolean, boolean):void");
    }

    public final void C() {
        p2a p2aVar = this.g0;
        if (p2aVar == null) {
            return;
        }
        if (this.A1) {
            p2aVar.clearAnimation();
            p2aVar.setVisibility(0);
            p2aVar.animate().translationY(0.0f).start();
            return;
        }
        v2a v2aVar = this.i0;
        if (v2aVar.getChildCount() > 0) {
            View childAt = v2aVar.getChildAt(0);
            if (RecyclerView.S(childAt) == this.a && "searchbox".equals(childAt.getTag())) {
                p2aVar.setVisibility(0);
                p2aVar.setTranslationY(childAt.getY());
                return;
            }
            p2aVar.setTranslationY(-gl.M(52.0f));
            return;
        }
        p2aVar.setTranslationY(-gl.M(52.0f));
    }

    public final void E(float f) {
        int i;
        int i2 = -1;
        View view = this.n0;
        if (view != null) {
            float interpolation = t43.g.getInterpolation(bwe.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            if (m()) {
                i = -1;
            } else {
                i = 1;
            }
            view.setScaleY(interpolation * i);
        }
        z62 z62Var = this.o0;
        if (z62Var != null) {
            float a = bwe.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            z62Var.setAlpha(a);
            z62Var.setScaleX(a);
            if (!m()) {
                i2 = 1;
            }
            z62Var.setScaleY(a * i2);
        }
        float f2 = 800.0f * f;
        float f3 = f2 - 40.0f;
        float a2 = bwe.a(f3 / 700.0f, 0.0f, 1.0f);
        float a3 = bwe.a((f2 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = bwe.a(f3 / 750.0f, 0.0f, 1.0f);
        float a5 = bwe.a((f2 - 30.0f) / 120.0f, 0.0f, 1.0f);
        t43 t43Var = t43.h;
        float interpolation2 = t43Var.getInterpolation(a2);
        float interpolation3 = t43Var.getInterpolation(a3);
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
        s2a s2aVar = this.b0;
        s2aVar.setTranslationY(gl.M(-5.0f) * f4);
        if (z62Var != null) {
            z62Var.setTranslationY(gl.M(-5.0f) * f4);
        }
        this.b1 = (interpolation2 * 0.85f) + 0.15f;
        this.c1 = (interpolation3 * 0.925f) + 0.075f;
        s2aVar.invalidateOutline();
        if (z62Var != null) {
            z62Var.setAlpha(a5);
        }
        q2a q2aVar = this.f0;
        q2aVar.setAlpha(a5);
        q2aVar.setScaleX(Math.min(this.b1, 1.0f));
        float pivotX = q2aVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(s2aVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(s2aVar.getHeight(), 2.0d) + Math.pow(s2aVar.getWidth() - pivotX, 2.0d)));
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
            float s = gl.s(a4, (float) Math.sqrt(b00.x(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            v2a v2aVar = this.i0;
            if (i3 < v2aVar.getChildCount()) {
                View childAt2 = v2aVar.getChildAt(i3);
                if (childAt2 instanceof h3a) {
                    h3a h3aVar = (h3a) childAt2;
                    float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                    float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                    if (m()) {
                        height2 = getMeasuredHeight() - height2;
                    }
                    float s2 = gl.s(a4, (float) Math.sqrt(b00.x(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                    if (Float.isNaN(s2)) {
                        s2 = 0.0f;
                    }
                    h3aVar.setAnimatedScale(s2);
                }
                i3++;
            } else {
                this.l0.invalidate();
                v2aVar.invalidate();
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
        int i3 = ep7.x0;
        b2a b2aVar = this.U1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.R)) {
                gl.r(b2aVar);
                gl.d3(b2aVar);
            }
        } else if (i == ep7.A0) {
            gl.r(b2aVar);
            gl.d3(b2aVar);
        } else if (i == ep7.C1) {
            gl.r(b2aVar);
            gl.d3(b2aVar);
        } else if (i == ep7.B0) {
            gl.r(b2aVar);
            gl.d3(b2aVar);
        } else if (i == ep7.l4) {
            bm0 bm0Var = new bm0((byte) 12);
            v2a v2aVar = this.i0;
            gl.e0(v2aVar, bm0Var);
            if (v2aVar != null) {
                v2aVar.invalidate();
            }
        } else if (i == ep7.I3 && ((Long) objArr[0]).longValue() == pdc.h(this.W).e()) {
            gl.r(b2aVar);
            gl.d3(b2aVar);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        float scaleY;
        int i;
        float f;
        float measuredHeight;
        tl tlVar = this.p1;
        if (tlVar != null && (num = this.Z0) != null) {
            Rect bounds = tlVar.getBounds();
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
            float f2 = i;
            if (scaleY > 1.5f) {
                f = (bounds.height() * 0.81f) + 1.0f;
            } else {
                f = 0.0f;
            }
            float intValue = num.intValue() + f2;
            float A = me4.A(scaleY, 1.0f, bounds.centerY(), -f);
            boolean m = m();
            byte b = this.e1;
            if (!m) {
                measuredHeight = gl.M(b);
            } else {
                measuredHeight = getMeasuredHeight() - (gl.M(b) / 2.0f);
            }
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + A + measuredHeight;
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.q1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            tl tlVar2 = this.p1;
            Rect rect = this.q1;
            int i2 = rect.left;
            Rect rect2 = this.q1;
            tlVar2.setBounds(i2, rect.top, (int) ((rect.width() / scaleY) + i2), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.q1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.p1.draw(canvas);
            tl tlVar3 = this.p1;
            tlVar3.w = alpha;
            tlVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        h3a h3aVar = this.t1;
        if (h3aVar != null && this.u1 != null && h3aVar.F != null) {
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.t1.F.setAlpha((int) (this.s1 * 255.0f));
            this.t1.F.setBounds(this.u1);
            this.t1.F.setColorFilter(new PorterDuffColorFilter(en2.f(1.0f - this.n1, this.g1, this.o1), PorterDuff.Mode.SRC_IN));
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
            km8.s(animate, f, 200L);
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

    public m2b getCollectionParticles() {
        m2b m2bVar = this.S1;
        if (m2bVar == null) {
            m2b m2bVar2 = new m2b(1, 8);
            this.S1 = m2bVar2;
            return m2bVar2;
        }
        return m2bVar;
    }

    public long getDialogId() {
        return pdc.h(this.W).e();
    }

    public float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    public final void h(int r9, android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y3a.h(int, android.view.View):void");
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
            String k = b00.k(sb, str, "usehint");
            int i2 = ce7.e1().getInt(k, 0);
            if (i2 <= 3) {
                ce7.e1().edit().putInt(k, i2 + 1).apply();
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

    public final void n(android.view.View r14, defpackage.gm r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y3a.n(android.view.View, gm):void");
    }

    public abstract void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num);

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        int i = this.W;
        ep7.f(i).b(this, ep7.A0);
        ep7.f(i).b(this, ep7.x0);
        ep7.f(i).b(this, ep7.C1);
        ep7.f(i).b(this, ep7.B0);
        ep7.e().b(this, ep7.l4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            ep7.f(i).b(this, ep7.I3);
        }
        tl tlVar = this.p1;
        if (tlVar != null) {
            tlVar.n = this;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.J = false;
        int i = this.W;
        ep7.f(i).n(this, ep7.A0);
        ep7.f(i).n(this, ep7.x0);
        ep7.f(i).n(this, ep7.C1);
        ep7.f(i).n(this, ep7.B0);
        ep7.e().n(this, ep7.l4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            ep7.f(i).n(this, ep7.I3);
        }
        tl tlVar = this.p1;
        if (tlVar != null) {
            tlVar.n = null;
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.a0 == 6) {
            this.s0.x1((getMeasuredWidth() / gl.M(42.0f)) * 5);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.R0;
        int i3 = this.a0;
        if (z && i3 != 3 && i3 != 4) {
            Point point = gl.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(gl.M(324.0f), point.x * 0.95f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.min(gl.M(330.0f), point.y * 0.75f), Integer.MIN_VALUE));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (gl.q.y * 0.35f), Integer.MIN_VALUE));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public final void r(n3a n3aVar) {
        Integer num = this.a2;
        if (num != null) {
            Parcelable parcelable = (Parcelable) e2.get(num);
        }
        this.V1 = n3aVar;
        boolean z = this.R0;
        v2a v2aVar = this.i0;
        if (!z) {
            f();
            for (int i = 0; i < v2aVar.getChildCount(); i++) {
                View childAt = v2aVar.getChildAt(i);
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
            ofFloat.addUpdateListener(new a2a(this, (byte) 0));
            this.W1.addListener(new zq9(this, (byte) 7));
            b2a b2aVar = new b2a(this, (byte) 0);
            qj5.f = true;
            qj5.e = true;
            qj5.g = false;
            if (qj5.d) {
                qj5.d = false;
            }
            qj5.c = b2aVar;
            ep7.e().k(ep7.j1, 512);
            this.Y1.d();
            this.W1.setDuration(800L);
            v2aVar.setLayerType(2, null);
            this.g0.setLayerType(2, null);
            this.f0.setLayerType(2, null);
            this.c0.setLayerType(2, null);
            z62 z62Var = this.o0;
            if (z62Var != null) {
                z62Var.setLayerType(2, null);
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

    public void setBackgroundDelegate(y2a y2aVar) {
        this.V = y2aVar;
    }

    public void setDrawBackground(boolean z) {
        this.R0 = z;
        this.b0.setClipToOutline(z);
        b81 b81Var = this.c0;
        if (!z) {
            b81Var.setVisibility(8);
        } else {
            b81Var.setVisibility(0);
        }
    }

    public void setEnterAnimationInProgress(boolean z) {
        if (this.U != z) {
            this.U = z;
            if (!z) {
                gl.e0(this.i0, new bm0((byte) 26));
                int i = 0;
                while (true) {
                    int childCount = this.e0.b.getChildCount();
                    gz3 gz3Var = this.e0;
                    if (i < childCount) {
                        View childAt = gz3Var.b.getChildAt(i);
                        childAt.setScaleX(1.0f);
                        childAt.setScaleY(1.0f);
                        i++;
                    } else {
                        gz3Var.b.invalidate();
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
        h3a h3aVar = this.P;
        if (h3aVar != null) {
            h3aVar.h.g0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.i1 = z;
    }

    public void setOnLongPressedListener(w3a w3aVar) {
        this.I = w3aVar;
    }

    public void setRecentReactions(List<e79> list) {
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
        v2a v2aVar = this.i0;
        if (v2aVar != null) {
            for (int i = 0; i < v2aVar.getChildCount(); i++) {
                if (v2aVar.getChildAt(i) instanceof h3a) {
                    h3a h3aVar = (h3a) v2aVar.getChildAt(i);
                    gm gmVar = h3aVar.e;
                    if (gmVar != null) {
                        h3aVar.d(hashSet.contains(Long.valueOf(gmVar.getDocumentId())), true);
                    } else {
                        h3aVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            v2aVar.invalidate();
        }
    }

    public void setSelectedReaction(e79 e79Var) {
        this.K.clear();
        this.K.add(e79Var);
        v2a v2aVar = this.i0;
        if (v2aVar != null) {
            for (int i = 0; i < v2aVar.getChildCount(); i++) {
                if (v2aVar.getChildAt(i) instanceof h3a) {
                    h3a h3aVar = (h3a) v2aVar.getChildAt(i);
                    h3aVar.d(this.K.contains(h3aVar.y), true);
                }
            }
            v2aVar.invalidate();
        }
        l2a l2aVar = this.j0;
        if (l2aVar != null) {
            for (int i2 = 0; i2 < l2aVar.getChildCount(); i2++) {
                if (l2aVar.getChildAt(i2) instanceof h3a) {
                    h3a h3aVar2 = (h3a) l2aVar.getChildAt(i2);
                    h3aVar2.d(this.K.contains(h3aVar2.y), true);
                }
            }
            l2aVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.K.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.K.add(e79.b(str));
        }
        v2a v2aVar = this.i0;
        if (v2aVar != null) {
            for (int i2 = 0; i2 < v2aVar.getChildCount(); i2++) {
                if (v2aVar.getChildAt(i2) instanceof h3a) {
                    h3a h3aVar = (h3a) v2aVar.getChildAt(i2);
                    h3aVar.d(this.K.contains(h3aVar.y), true);
                }
            }
            v2aVar.invalidate();
        }
    }

    public boolean t() {
        return false;
    }

    public final void u(int i, int i2) {
        int i3;
        m2a m2aVar = this.s0;
        View m = m2aVar.m(i);
        int K0 = m2aVar.K0();
        if ((m == null && Math.abs(i - K0) > 72.0f) || !kha.c()) {
            if (m2aVar.K0() < i) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            lx6 lx6Var = this.t0;
            lx6Var.b = i3;
            lx6Var.k(i, i2, false, false);
            return;
        }
        jw3 jw3Var = new jw3((byte) 4, this.i0.getContext(), this);
        jw3Var.a = i;
        jw3Var.p = i2;
        m2aVar.v0(jw3Var);
    }

    @Override
    public final void updateColors() {
        int v0;
        try {
            if (!this.m1 || (v0 = pqb.v0(pqb.v6, this.a1)) == this.g1) {
                return;
            }
            this.g1 = v0;
            this.N.setColor(en2.o(v0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.g1, PorterDuff.Mode.SRC_IN);
            this.l1 = porterDuffColorFilter;
            vl vlVar = this.X0;
            if (vlVar != null) {
                vlVar.setColorFilter(porterDuffColorFilter);
            }
            v2a v2aVar = this.i0;
            if (v2aVar != null) {
                v2aVar.invalidate();
            }
            l2a l2aVar = this.j0;
            if (l2aVar != null) {
                l2aVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void v(String str, boolean z, boolean z2) {
        long j;
        b2a b2aVar = this.K1;
        if (b2aVar != null) {
            gl.r(b2aVar);
            this.K1 = null;
        }
        qz6 qz6Var = this.L1;
        if (qz6Var != null) {
            gl.r(qz6Var);
            this.L1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        i3a i3aVar = this.r0;
        p2a p2aVar = this.g0;
        if (isEmpty) {
            this.z1 = false;
            this.A1 = false;
            z(false, z);
            if (p2aVar != null) {
                p2aVar.d(true);
                p2aVar.c(false);
            }
            i3aVar.E(true);
            this.B1 = null;
        } else {
            boolean z3 = this.z1;
            boolean z4 = !z3;
            this.z1 = true;
            this.A1 = false;
            if (p2aVar != null) {
                p2aVar.f.b(2);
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
                i3aVar.E(false);
            } else if (!str.equals(this.B1)) {
                b2a b2aVar2 = new b2a(this, (byte) 1);
                this.K1 = b2aVar2;
                gl.e3(b2aVar2, 120L);
            }
            this.B1 = str;
            String[] G0 = gl.G0();
            if (!Arrays.equals(G0, c2)) {
                ot6.d0(this.W).O(G0, false);
            }
            c2 = G0;
            qz6 qz6Var2 = new qz6(this, str, z, z4, G0, (byte) 4);
            this.L1 = qz6Var2;
            if (z2) {
                j = 425;
            } else {
                j = 0;
            }
            gl.e3(qz6Var2, j);
            if (p2aVar != null) {
                p2aVar.f.b(2);
                p2aVar.c(z);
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
        ofFloat.addUpdateListener(new a2a(this, (byte) 3));
        this.j1.setDuration(200L);
        this.j1.setInterpolator(t43.f);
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
        v2a v2aVar = this.i0;
        if (v2aVar != null) {
            for (int i = 0; i < v2aVar.getChildCount(); i++) {
                if (v2aVar.getChildAt(i) instanceof h3a) {
                    h3a h3aVar = (h3a) v2aVar.getChildAt(i);
                    gm gmVar = h3aVar.e;
                    if (gmVar != null && gmVar.getDocumentId() == l.longValue()) {
                        h3aVar.e(z2, z);
                    } else {
                        TLRPC.Document document = h3aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            h3aVar.e(z2, z);
                        }
                    }
                }
            }
            v2aVar.invalidate();
        }
    }

    public final void y(tl tlVar, View view) {
        int i;
        Integer num;
        if (tlVar != null && (num = tlVar.G) != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        this.o1 = i;
        this.p1 = tlVar;
        this.r1 = view;
        if (this.J && tlVar != null) {
            tlVar.n = this;
        }
        invalidate();
    }

    public final void z(boolean z, boolean z2) {
        float f;
        if (this.H1 == z) {
            return;
        }
        this.H1 = z;
        v2a v2aVar = this.i0;
        v2aVar.setVisibility(0);
        l2a l2aVar = this.j0;
        l2aVar.setVisibility(0);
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
        ofFloat.addUpdateListener(new e2a(this, z, (byte) 0));
        this.G1.addListener(new r2a(this, z, (byte) 0));
        this.G1.setDuration(320L);
        this.G1.setInterpolator(t43.h);
        this.G1.start();
        ViewPropertyAnimator animate = ((View) v2aVar.getParent()).animate();
        if (this.H1 && z2) {
            f = -gl.M(36.0f);
        } else {
            f = 0.0f;
        }
        km8.t(animate.translationY(f).setUpdateListener(new a2a(this, (byte) 2)), t43.f, 160L);
        if (this.H1 && z2) {
            l2aVar.setPadding(gl.M(5.0f), gl.M(54.0f), gl.M(5.0f), gl.M(38.0f));
        } else {
            l2aVar.setPadding(gl.M(5.0f), gl.M(54.0f), gl.M(5.0f), gl.M(38.0f));
        }
        f();
    }

    public void l() {
    }

    public void p() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setOnRecentClearedListener(x3a x3aVar) {
    }

    @Override
    public void setPressed(boolean z) {
    }

    public void q(h3a h3aVar, e79 e79Var) {
    }

    public void setSelectedReactions(HashSet<e79> hashSet) {
        this.K = hashSet;
        HashSet hashSet2 = this.L;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((e79) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((e79) arrayList.get(i)).g));
            }
        }
    }

    public y3a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, kqb kqbVar, int i2) {
        this(eVar, context, z, num, i, z2, kqbVar, i2, pqb.v0(pqb.v6, kqbVar));
    }

    public y3a(e eVar, Context context, boolean z, Integer num, int i, kqb kqbVar) {
        this(eVar, context, z, num, i, true, kqbVar, 16);
    }
}
