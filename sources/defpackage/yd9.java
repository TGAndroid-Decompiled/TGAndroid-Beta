package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yd9 {
    public static int X;
    public float A;
    public boolean B;
    public int C;
    public boolean D;
    public int F;
    public int G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final xha K;
    public float O;
    public float P;
    public vd9 Q;
    public boolean R;
    public wz8 S;
    public float a;
    public int b;
    public int c;
    public float d;
    public float e;
    public float f;
    public float g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int k;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public final float q;
    public int r;
    public final rg0 w;
    public ab7 x;
    public yxb y;
    public Integer z;
    public static final Paint T = new Paint(1);
    public static final Paint U = new Paint(1);
    public static final Paint V = new Paint(1);
    public static final TextPaint W = new TextPaint(1);
    public static final ud9 Y = new Object();
    public static int Z = 1;
    public static final ns7 a0 = new ns7((byte) 16);
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final HashMap u = new HashMap();
    public final HashMap v = new HashMap();
    public final HashMap E = new HashMap();
    public final ArrayList L = new ArrayList();
    public final RectF M = new RectF();
    public final Rect N = new Rect();
    public final int l = dlc.t0;

    public yd9(rg0 rg0Var, xha xhaVar) {
        this.w = rg0Var;
        this.K = xhaVar;
        n(this.y);
        this.q = ViewConfiguration.get(a.b).getScaledTouchSlop();
    }

    public static boolean g(TLRPC.Reaction reaction, TLRPC.Reaction reaction2) {
        if ((reaction instanceof TLRPC.TL_reactionEmoji) && (reaction2 instanceof TLRPC.TL_reactionEmoji)) {
            return TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, ((TLRPC.TL_reactionEmoji) reaction2).emoticon);
        }
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || !(reaction2 instanceof TLRPC.TL_reactionCustomEmoji) || ((TLRPC.TL_reactionCustomEmoji) reaction).document_id != ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id) {
            return false;
        }
        return true;
    }

    public static void h(RectF rectF, RectF rectF2, Path path) {
        float f;
        path.rewind();
        float f2 = rectF.left;
        rectF2.set(f2, rectF.top, bm.M(12.0f) + f2, rectF.top + bm.M(12.0f));
        path.arcTo(rectF2, -90.0f, -90.0f, false);
        rectF2.set(rectF.left, rectF.bottom - bm.M(12.0f), rectF.left + bm.M(12.0f), rectF.bottom);
        path.arcTo(rectF2, -180.0f, -90.0f, false);
        if (rectF.height() > bm.M(26.0f)) {
            f = 1.4f;
        } else {
            f = 0.0f;
        }
        float O = rectF.right - bm.O(9.09f);
        float O2 = O - bm.O(0.056f);
        float O3 = bm.O(1.22f) + O;
        float O4 = bm.O(3.07f) + O;
        float O5 = bm.O(2.406f) + O;
        float O6 = bm.O(8.27f + f) + O;
        float O7 = bm.O(8.923f + f) + O;
        float O8 = bm.O(1.753f) + rectF.top;
        float O9 = rectF.bottom - bm.O(1.753f);
        float O10 = bm.O(0.663f) + rectF.top;
        float O11 = rectF.bottom - bm.O(0.663f);
        float f3 = 10.263f + f;
        float O12 = bm.O(f3) + rectF.top;
        float O13 = rectF.bottom - bm.O(f3);
        float f4 = f + 11.333f;
        float O14 = bm.O(f4) + rectF.top;
        float O15 = rectF.bottom - bm.O(f4);
        path.lineTo(O2, rectF.bottom);
        path.cubicTo(O3, rectF.bottom, O5, O11, O4, O9);
        path.lineTo(O6, O13);
        path.cubicTo(O7, O15, O7, O14, O6, O12);
        path.lineTo(O4, O8);
        float f5 = rectF.top;
        path.cubicTo(O5, O10, O3, f5, O2, f5);
        path.close();
    }

    public static long j(TLObject tLObject) {
        if (tLObject instanceof TLRPC.User) {
            return ((TLRPC.User) tLObject).id;
        }
        if (tLObject instanceof TLRPC.Chat) {
            return ((TLRPC.Chat) tLObject).id;
        }
        return 0L;
    }

    public static void n(yxb yxbVar) {
        T.setColor(cyb.u0(cyb.Te, yxbVar));
        int u0 = cyb.u0(cyb.Bi, yxbVar);
        TextPaint textPaint = W;
        textPaint.setColor(u0);
        ps9.o(textPaint, bm.M(12.0f));
        V.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final boolean a() {
        ArrayList arrayList;
        rd0 rd0Var;
        int i;
        if (this.x == null) {
            return false;
        }
        HashMap hashMap = this.v;
        hashMap.clear();
        int i2 = 0;
        while (true) {
            arrayList = this.t;
            if (i2 >= arrayList.size()) {
                break;
            }
            ((vd9) arrayList.get(i2)).b();
            i2++;
        }
        arrayList.clear();
        hashMap.putAll(this.u);
        int i3 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.s;
            if (i3 >= arrayList2.size()) {
                break;
            }
            vd9 vd9Var = (vd9) arrayList2.get(i3);
            String str = vd9Var.n;
            u03 u03Var = vd9Var.E;
            vd9 vd9Var2 = (vd9) hashMap.get(str);
            if (vd9Var2 != null) {
                hashMap.remove(vd9Var.n);
                int i4 = vd9Var.w;
                int i5 = vd9Var2.w;
                if (i4 == i5 && vd9Var.x == vd9Var2.x && vd9Var.z == vd9Var2.z && vd9Var.v == vd9Var2.v && vd9Var.o == vd9Var2.o && vd9Var.S == null && vd9Var2.S == null) {
                    vd9Var.b = (byte) 0;
                    i3++;
                } else {
                    vd9Var.c = i5;
                    vd9Var.d = vd9Var2.x;
                    vd9Var.e = vd9Var2.z;
                    vd9Var.h = vd9Var2.M;
                    vd9Var.f = vd9Var2.N;
                    vd9Var.g = vd9Var2.O;
                    vd9Var.b = (byte) 3;
                    int i6 = vd9Var.v;
                    int i7 = vd9Var2.v;
                    if (i6 != i7 && u03Var != null) {
                        u03Var.c(i7, false);
                        u03Var.c(vd9Var.v, true);
                    }
                    if (vd9Var.S == null) {
                        if (vd9Var2.S != null) {
                            vd9Var.p(new ArrayList());
                        }
                    }
                    if (vd9Var2.S == null) {
                        vd9Var2.p(new ArrayList());
                    }
                    ArrayList arrayList3 = vd9Var2.T;
                    ArrayList arrayList4 = vd9Var.T;
                    if (arrayList3 != null && arrayList4 != null && arrayList3.size() == arrayList4.size()) {
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            TLObject tLObject = (TLObject) arrayList3.get(i8);
                            TLObject tLObject2 = (TLObject) arrayList4.get(i8);
                            if (tLObject != null && tLObject2 != null && j(tLObject) == j(tLObject2)) {
                            }
                        }
                    }
                    rd0 rd0Var2 = vd9Var.S;
                    if (rd0Var2 != null && (rd0Var = vd9Var2.S) != null) {
                        ValueAnimator valueAnimator = rd0Var.f;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            if (rd0Var2.w) {
                                rd0Var2.w = false;
                                rd0Var2.k();
                            }
                        }
                        TLObject[] tLObjectArr = new TLObject[3];
                        int i9 = 0;
                        while (true) {
                            i = this.l;
                            if (i9 >= 3) {
                                break;
                            }
                            tLObjectArr[i9] = rd0Var2.b[i9].h;
                            rd0Var2.j(i9, i, rd0Var.b[i9].h);
                            i9++;
                        }
                        rd0Var2.a(false, true);
                        for (int i10 = 0; i10 < 3; i10++) {
                            rd0Var2.j(i10, i, tLObjectArr[i10]);
                        }
                        rd0Var2.d = true;
                        rd0Var2.a(true, false);
                    }
                }
            } else {
                vd9Var.b = (byte) 1;
            }
            z = true;
            i3++;
        }
        if (!hashMap.isEmpty()) {
            arrayList.addAll(hashMap.values());
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((vd9) arrayList.get(i11)).k = ((vd9) arrayList.get(i11)).m;
                ((vd9) arrayList.get(i11)).a();
            }
            z = true;
        }
        if (this.h) {
            float f = this.f;
            if (f != this.b || this.g != this.c) {
                this.i = true;
                this.d = f;
                this.e = this.g;
                z = true;
            }
        }
        if (this.C != this.o) {
            z = true;
        }
        int i12 = this.F;
        if (i12 != this.n) {
            this.j = true;
            this.G = i12;
            return true;
        }
        return z;
    }

    public final void b(xd9 xd9Var) {
        int i = 0;
        if (xd9Var.g == 0) {
            HashMap hashMap = this.E;
            if (hashMap.get(xd9Var) == null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.p0(this.w);
                int i2 = X;
                X = i2 + 1;
                imageReceiver.w1 = Integer.toString(i2);
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) py6.d0(this.l).r.get(xd9Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.d0(st5.b(tL_availableReaction.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction, 1);
                }
                imageReceiver.M(0);
                imageReceiver.I();
                hashMap.put(xd9Var, imageReceiver);
                return;
            }
        }
        if (!this.J || xd9Var.g == 0) {
            return;
        }
        while (true) {
            ArrayList arrayList = this.s;
            if (i < arrayList.size()) {
                if (xd9Var.f(((vd9) arrayList.get(i)).q)) {
                    ((vd9) arrayList.get(i)).q();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean c(MotionEvent motionEvent) {
        ab7 ab7Var;
        TLRPC.Message message;
        int i = 0;
        if (this.p || (ab7Var = this.x) == null || (message = ab7Var.k) == null || message.reactions == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        rg0 rg0Var = this.w;
        float paddingTop = y - rg0Var.getPaddingTop();
        if (rg0Var instanceof lm1) {
            x -= ((lm1) rg0Var).J / 2.0f;
        }
        float f = x - this.b;
        float f2 = paddingTop - this.c;
        if (motionEvent.getAction() == 0) {
            ArrayList arrayList = this.s;
            int size = arrayList.size();
            while (true) {
                if (i >= size) {
                    break;
                } else if (f > ((vd9) arrayList.get(i)).w && f < ((vd9) arrayList.get(i)).w + ((vd9) arrayList.get(i)).z && f2 > ((vd9) arrayList.get(i)).x && f2 < ((vd9) arrayList.get(i)).x + ((vd9) arrayList.get(i)).A) {
                    this.O = motionEvent.getX();
                    this.P = paddingTop;
                    this.Q = (vd9) arrayList.get(i);
                    wz8 wz8Var = this.S;
                    if (wz8Var != null) {
                        bm.r(wz8Var);
                        this.S = null;
                    }
                    this.Q.X.c(true);
                    wz8 wz8Var2 = new wz8(this, this.Q, (byte) 27);
                    this.S = wz8Var2;
                    bm.g3(wz8Var2, ViewConfiguration.getLongPressTimeout());
                    this.R = true;
                } else {
                    i++;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            boolean z = this.R;
            float f3 = this.q;
            if ((z && Math.abs(motionEvent.getX() - this.O) > f3) || Math.abs(paddingTop - this.P) > f3) {
                this.R = false;
                vd9 vd9Var = this.Q;
                if (vd9Var != null) {
                    vd9Var.X.c(false);
                }
                this.Q = null;
                wz8 wz8Var3 = this.S;
                if (wz8Var3 != null) {
                    bm.r(wz8Var3);
                    this.S = null;
                }
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            wz8 wz8Var4 = this.S;
            if (wz8Var4 != null) {
                bm.r(wz8Var4);
                this.S = null;
            }
            if (this.R && this.Q != null && motionEvent.getAction() == 1) {
                ((yq5) rg0Var).c(this.Q.a, false, motionEvent.getX(), paddingTop);
            }
            this.R = false;
            vd9 vd9Var2 = this.Q;
            if (vd9Var2 != null) {
                vd9Var2.X.c(false);
            }
            this.Q = null;
        }
        return this.R;
    }

    public final void d(Canvas canvas, float f, Integer num) {
        float f2;
        float f3;
        float f4;
        boolean z;
        Canvas canvas2 = canvas;
        boolean z2 = this.p;
        ArrayList arrayList = this.t;
        if (!z2 || !arrayList.isEmpty()) {
            float f5 = this.b;
            float f6 = this.c;
            if (this.p) {
                f5 = this.f;
                f6 = this.g;
            } else if (this.i) {
                float f7 = 1.0f - f;
                f5 = (f5 * f) + (this.d * f7);
                f6 = (f6 * f) + (this.e * f7);
            }
            float f8 = f5;
            float f9 = f6;
            int i = 0;
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.s;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                vd9 vd9Var = (vd9) arrayList2.get(i2);
                if (this.z == null && num == null && this.A < 0.5f) {
                    vd9Var.c();
                }
                if (!Integer.valueOf(vd9Var.q.hashCode()).equals(this.z) && (num == null || vd9Var.q.hashCode() == num.intValue())) {
                    canvas2.save();
                    float f10 = vd9Var.w;
                    float f11 = vd9Var.x;
                    int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                    if (i3 != 0 && vd9Var.b == 3) {
                        float f12 = 1.0f - f;
                        f10 = (f10 * f) + (vd9Var.c * f12);
                        f11 = (f11 * f) + (vd9Var.d * f12);
                    }
                    if (i3 != 0 && vd9Var.b == 1) {
                        float f13 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f13, f13, (vd9Var.z / 2.0f) + f8 + f10, (vd9Var.A / 2.0f) + f9 + f11);
                        f2 = f;
                    } else {
                        f2 = 1.0f;
                    }
                    float f14 = f10 + f8;
                    float f15 = f11 + f9;
                    if (vd9Var.b == 3) {
                        f3 = f2;
                        f4 = f;
                    } else {
                        f3 = f2;
                        f4 = 1.0f;
                    }
                    if (num != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    vd9Var.d(canvas2, f14, f15, f4, f3, z, this.B, this.A);
                    canvas2.restore();
                }
                i2++;
            }
            while (i < arrayList.size()) {
                vd9 vd9Var2 = (vd9) arrayList.get(i);
                float f16 = 1.0f - f;
                float f17 = (f16 * 0.5f) + 0.5f;
                canvas2.save();
                canvas2.scale(f17, f17, (vd9Var2.z / 2.0f) + vd9Var2.w + f8, (vd9Var2.A / 2.0f) + vd9Var2.x + f9);
                ((vd9) arrayList.get(i)).d(canvas2, vd9Var2.w + f8, vd9Var2.x + f9, 1.0f, f16, false, this.B, this.A);
                canvas.restore();
                i++;
                canvas2 = canvas;
            }
        }
    }

    public final void e(Canvas canvas, float f) {
        vd9 vd9Var;
        boolean z;
        float f2;
        boolean z2 = this.p;
        ArrayList arrayList = this.t;
        if (!z2 || !arrayList.isEmpty()) {
            float f3 = this.b;
            float f4 = this.c;
            float f5 = 1.0f;
            if (this.p) {
                f3 = this.f;
                f4 = this.g;
            } else if (this.i) {
                float f6 = 1.0f - f;
                f3 = (f3 * f) + (this.d * f6);
                f4 = (f4 * f) + (this.e * f6);
            }
            int i = 0;
            boolean z3 = false;
            while (true) {
                ArrayList arrayList2 = this.s;
                if (i >= arrayList2.size()) {
                    break;
                }
                vd9 vd9Var2 = (vd9) arrayList2.get(i);
                if (!vd9Var2.l) {
                    f2 = f5;
                } else {
                    canvas.save();
                    float f7 = vd9Var2.w;
                    float f8 = vd9Var2.x;
                    int i2 = (f > f5 ? 1 : (f == f5 ? 0 : -1));
                    if (i2 != 0) {
                        f2 = f5;
                        if (vd9Var2.b == 3) {
                            float f9 = f2 - f;
                            f7 = (f7 * f) + (vd9Var2.c * f9);
                            f8 = (f8 * f) + (vd9Var2.d * f9);
                        }
                    } else {
                        f2 = f5;
                    }
                    if (i2 != 0 && vd9Var2.b == 1) {
                        float f10 = (f * 0.5f) + 0.5f;
                        canvas.scale(f10, f10, (vd9Var2.z / 2.0f) + f3 + f7, (vd9Var2.A / 2.0f) + f4 + f8);
                    }
                    if (!z3 && !vd9Var2.f(canvas, f7 + f3, f8 + f4)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    canvas.restore();
                }
                i++;
                f5 = f2;
            }
            float f11 = f5;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((vd9) arrayList.get(i3)).l) {
                    float f12 = ((f11 - f) * 0.5f) + 0.5f;
                    canvas.save();
                    canvas.scale(f12, f12, (vd9Var.z / 2.0f) + vd9Var.w + f3, (vd9Var.A / 2.0f) + vd9Var.x + f4);
                    if (!z3 && !((vd9) arrayList.get(i3)).f(canvas, vd9Var.w + f3, vd9Var.x + f4)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    canvas.restore();
                    z3 = z;
                }
            }
        }
    }

    public final void f(uu1 uu1Var, Canvas canvas, int i, Integer num) {
        int i2;
        if (!this.p || !this.t.isEmpty()) {
            int i3 = 0;
            while (true) {
                ArrayList arrayList = this.s;
                if (i3 < arrayList.size()) {
                    vd9 vd9Var = (vd9) arrayList.get(i3);
                    if (num != null && vd9Var.q.hashCode() == num.intValue()) {
                        RectF rectF = bm.P;
                        rectF.set(vd9Var.s);
                        float M = bm.M(140.0f);
                        float M2 = bm.M(14.0f);
                        rg0 rg0Var = this.w;
                        if (rg0Var instanceof yd2) {
                            i2 = ((yd2) rg0Var).getParentWidth();
                        } else {
                            i2 = bm.q.x;
                        }
                        float i4 = Utilities.i(rectF.left - bm.M(12.0f), (i2 - M) - bm.M(24.0f), bm.M(24.0f));
                        float f = rectF.top - M2;
                        float f2 = i;
                        float f3 = f + f2;
                        RectF rectF2 = this.M;
                        rectF2.set(i4, (f - M) + f2, M + i4, f3);
                        float interpolation = f73.h.getInterpolation(this.A);
                        bm.Y1(interpolation, rectF, rectF2, rectF2);
                        int i5 = vd9Var.U;
                        xd9 xd9Var = vd9Var.r;
                        View view = vd9Var.V;
                        if (vd9Var.e0 == null && vd9Var.f0 == null) {
                            if (view != null && (view.getParent() instanceof View)) {
                                view = (View) view.getParent();
                            }
                            if (vd9Var.q != null && !xd9Var.a) {
                                if (xd9Var.f != null) {
                                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) py6.d0(i5).r.get(xd9Var.f);
                                    if (tL_availableReaction != null && tL_availableReaction.activate_animation != null) {
                                        hqb f4 = ks3.f(tL_availableReaction.static_icon, cyb.U6, 1.0f, null);
                                        ImageReceiver imageReceiver = new ImageReceiver(view);
                                        vd9Var.e0 = imageReceiver;
                                        imageReceiver.m0(7);
                                        vd9Var.e0.I();
                                        vd9Var.e0.q0(bm.M(14.0f));
                                        ImageReceiver imageReceiver2 = vd9Var.e0;
                                        imageReceiver2.v0 = true;
                                        imageReceiver2.u0 = true;
                                        imageReceiver2.M(1);
                                        ImageReceiver imageReceiver3 = vd9Var.e0;
                                        imageReceiver3.x0 = true;
                                        imageReceiver3.d0(st5.b(tL_availableReaction.activate_animation), "140_140", f4, null, tL_availableReaction, 1);
                                    }
                                } else if (xd9Var.g != 0) {
                                    qm qmVar = new qm(24, i5, xd9Var.g);
                                    vd9Var.f0 = qmVar;
                                    qmVar.b(view);
                                }
                            }
                        }
                        this.N.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                        if (interpolation > 0.0f) {
                            ImageReceiver imageReceiver4 = vd9Var.e0;
                            if (imageReceiver4 != null) {
                                imageReceiver4.k0(rectF2);
                                vd9Var.e0.setAlpha(interpolation);
                                vd9Var.e0.h(canvas, null);
                            } else {
                                qm qmVar2 = vd9Var.f0;
                                if (qmVar2 != null) {
                                    qmVar2.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    vd9Var.f0.setAlpha((int) (interpolation * 255.0f));
                                    vd9Var.f0.draw(canvas);
                                }
                            }
                            uu1Var.invalidate();
                        }
                    }
                    i3++;
                } else {
                    return;
                }
            }
        }
    }

    public final float i(float f) {
        if (this.j) {
            float f2 = 1.0f - f;
            return (this.n * f) + (f2 * this.G);
        }
        return this.n;
    }

    public final vd9 k(xd9 xd9Var) {
        String l;
        if (xd9Var.a) {
            l = "stars";
        } else {
            String str = xd9Var.f;
            if (str != null) {
                l = str;
            } else {
                l = Long.toString(xd9Var.g);
            }
        }
        return l(l);
    }

    public final vd9 l(String str) {
        return (vd9) this.u.get(str);
    }

    public final boolean m() {
        if (this.I) {
            if ((!this.p || !this.t.isEmpty()) && ye6.e(8200) && ye6.e(131072)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void o(int i, int i2) {
        ArrayList arrayList;
        float f;
        int M;
        float f2;
        int i3;
        this.m = 0;
        this.o = 0;
        this.k = 0;
        this.n = 0;
        if (this.p) {
            return;
        }
        ArrayList arrayList2 = this.L;
        arrayList2.clear();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            arrayList = this.s;
            if (i4 >= arrayList.size()) {
                break;
            }
            vd9 vd9Var = (vd9) arrayList.get(i4);
            vd9Var.getClass();
            io ioVar = vd9Var.F;
            u03 u03Var = vd9Var.E;
            if (vd9Var.R) {
                vd9Var.z = bm.M(42.0f);
                vd9Var.A = bm.M(26.0f);
                if (vd9Var.t) {
                    vd9Var.z = (int) (ioVar.d + bm.M(8.0f) + vd9Var.z);
                } else if (u03Var != null && vd9Var.v > 1) {
                    vd9Var.z = ps9.v(8.0f, (int) Math.ceil(u03Var.l), vd9Var.z);
                }
            } else {
                int M2 = bm.M(20.0f) + bm.M(8.0f);
                if (vd9Var.C != null) {
                    f2 = 6.0f;
                } else {
                    f2 = 4.0f;
                }
                vd9Var.z = bm.M(f2) + M2;
                if (vd9Var.S != null && vd9Var.T.size() > 0) {
                    vd9Var.T.size();
                    if (vd9Var.T.size() > 1) {
                        i3 = vd9Var.T.size() - 1;
                    } else {
                        i3 = 0;
                    }
                    vd9Var.z = (int) ((bm.M(20.0f) * i3 * 0.8f) + bm.M(20.0f) + bm.M(2.0f) + bm.M(1.0f) + vd9Var.z);
                    vd9Var.S.o = bm.M(26.0f);
                } else if (vd9Var.t) {
                    vd9Var.z = (int) (ioVar.d + bm.M(8.0f) + vd9Var.z);
                } else {
                    int ceil = (int) Math.ceil(u03Var.l);
                    int i9 = vd9Var.z;
                    if (ceil > 0) {
                        vd9Var.z = ps9.v(8.0f, (int) Math.ceil(u03Var.l), i9);
                    } else {
                        vd9Var.z = i9 - bm.M(1.0f);
                    }
                }
                vd9Var.A = bm.M(26.0f);
            }
            if (vd9Var.z + i5 > i) {
                arrayList2.add(Integer.valueOf(i5));
                i7 = ps9.v(4.0f, vd9Var.A, i7);
                i8++;
                i5 = 0;
            }
            vd9Var.w = i5;
            vd9Var.x = i7;
            vd9Var.y = i8;
            i5 = ps9.v(4.0f, vd9Var.z, i5);
            if (i5 > i6) {
                i6 = i5;
            }
            i4++;
        }
        arrayList2.add(Integer.valueOf(i5));
        if (i2 == 5 && !arrayList.isEmpty()) {
            int i10 = ((vd9) arrayList.get(0)).x;
            int i11 = 0;
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                if (((vd9) arrayList.get(i12)).x != i10) {
                    int i13 = i12 - 1;
                    int i14 = i - (((vd9) arrayList.get(i13)).w + ((vd9) arrayList.get(i13)).z);
                    while (i11 < i12) {
                        ((vd9) arrayList.get(i11)).w += i14;
                        i11++;
                    }
                    i11 = i12;
                }
            }
            int size = arrayList.size() - 1;
            int i15 = i - (((vd9) arrayList.get(size)).w + ((vd9) arrayList.get(size)).z);
            while (i11 <= size) {
                ((vd9) arrayList.get(i11)).w += i15;
                i11++;
            }
        } else if (i2 == 1 && !arrayList.isEmpty()) {
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                vd9 vd9Var2 = (vd9) arrayList.get(i16);
                int i17 = vd9Var2.y;
                if (i17 >= 0 && i17 < arrayList2.size()) {
                    f = ((Integer) arrayList2.get(vd9Var2.y)).intValue();
                } else {
                    f = 0.0f;
                }
                vd9Var2.w = (int) ds1.y(i, f, 2.0f, vd9Var2.w);
            }
        }
        this.r = i5;
        if (i2 != 5 && i2 != 1) {
            this.o = i6;
        } else {
            this.o = i;
        }
        if (arrayList.size() == 0) {
            M = 0;
        } else {
            M = bm.M(26.0f);
        }
        this.m = i7 + M;
        this.a = 0.0f;
    }

    public final void p() {
        int i = 0;
        this.D = false;
        while (true) {
            ArrayList arrayList = this.s;
            if (i >= arrayList.size()) {
                break;
            }
            ((vd9) arrayList.get(i)).b();
            i++;
        }
        HashMap hashMap = this.E;
        if (!hashMap.isEmpty()) {
            for (ImageReceiver imageReceiver : hashMap.values()) {
                imageReceiver.K();
            }
        }
        hashMap.clear();
    }

    public final void q() {
        HashMap hashMap = this.u;
        hashMap.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i < arrayList.size()) {
                hashMap.put(((vd9) arrayList.get(i)).n, (vd9) arrayList.get(i));
                i++;
            } else {
                this.h = !this.p;
                this.f = this.b;
                this.g = this.c;
                this.C = this.o;
                this.F = this.n;
                return;
            }
        }
    }

    public final void r(defpackage.ab7 r22, boolean r23, defpackage.yxb r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd9.r(ab7, boolean, yxb):void");
    }
}
