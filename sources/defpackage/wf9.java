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
public final class wf9 {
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
    public final wja K;
    public float O;
    public float P;
    public tf9 Q;
    public boolean R;
    public yc9 S;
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
    public fc7 x;
    public k0c y;
    public Integer z;
    public static final Paint T = new Paint(1);
    public static final Paint U = new Paint(1);
    public static final Paint V = new Paint(1);
    public static final TextPaint W = new TextPaint(1);
    public static final sf9 Y = new Object();
    public static int Z = 1;
    public static final wt7 a0 = new wt7((byte) 18);
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final HashMap u = new HashMap();
    public final HashMap v = new HashMap();
    public final HashMap E = new HashMap();
    public final ArrayList L = new ArrayList();
    public final RectF M = new RectF();
    public final Rect N = new Rect();
    public final int l = znc.t0;

    public wf9(rg0 rg0Var, wja wjaVar) {
        this.w = rg0Var;
        this.K = wjaVar;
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

    public static void n(k0c k0cVar) {
        T.setColor(p0c.u0(p0c.Te, k0cVar));
        int u0 = p0c.u0(p0c.Bi, k0cVar);
        TextPaint textPaint = W;
        textPaint.setColor(u0);
        nu9.p(textPaint, bm.M(12.0f));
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
            ((tf9) arrayList.get(i2)).b();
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
            tf9 tf9Var = (tf9) arrayList2.get(i3);
            String str = tf9Var.n;
            r03 r03Var = tf9Var.E;
            tf9 tf9Var2 = (tf9) hashMap.get(str);
            if (tf9Var2 != null) {
                hashMap.remove(tf9Var.n);
                int i4 = tf9Var.w;
                int i5 = tf9Var2.w;
                if (i4 == i5 && tf9Var.x == tf9Var2.x && tf9Var.z == tf9Var2.z && tf9Var.v == tf9Var2.v && tf9Var.o == tf9Var2.o && tf9Var.S == null && tf9Var2.S == null) {
                    tf9Var.b = (byte) 0;
                    i3++;
                } else {
                    tf9Var.c = i5;
                    tf9Var.d = tf9Var2.x;
                    tf9Var.e = tf9Var2.z;
                    tf9Var.h = tf9Var2.M;
                    tf9Var.f = tf9Var2.N;
                    tf9Var.g = tf9Var2.O;
                    tf9Var.b = (byte) 3;
                    int i6 = tf9Var.v;
                    int i7 = tf9Var2.v;
                    if (i6 != i7 && r03Var != null) {
                        r03Var.c(i7, false);
                        r03Var.c(tf9Var.v, true);
                    }
                    if (tf9Var.S == null) {
                        if (tf9Var2.S != null) {
                            tf9Var.p(new ArrayList());
                        }
                    }
                    if (tf9Var2.S == null) {
                        tf9Var2.p(new ArrayList());
                    }
                    ArrayList arrayList3 = tf9Var2.T;
                    ArrayList arrayList4 = tf9Var.T;
                    if (arrayList3 != null && arrayList4 != null && arrayList3.size() == arrayList4.size()) {
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            TLObject tLObject = (TLObject) arrayList3.get(i8);
                            TLObject tLObject2 = (TLObject) arrayList4.get(i8);
                            if (tLObject != null && tLObject2 != null && j(tLObject) == j(tLObject2)) {
                            }
                        }
                    }
                    rd0 rd0Var2 = tf9Var.S;
                    if (rd0Var2 != null && (rd0Var = tf9Var2.S) != null) {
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
                tf9Var.b = (byte) 1;
            }
            z = true;
            i3++;
        }
        if (!hashMap.isEmpty()) {
            arrayList.addAll(hashMap.values());
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((tf9) arrayList.get(i11)).k = ((tf9) arrayList.get(i11)).m;
                ((tf9) arrayList.get(i11)).a();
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

    public final void b(vf9 vf9Var) {
        int i = 0;
        if (vf9Var.g == 0) {
            HashMap hashMap = this.E;
            if (hashMap.get(vf9Var) == null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.n0(this.w);
                int i2 = X;
                X = i2 + 1;
                imageReceiver.v1 = Integer.toString(i2);
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(this.l).r.get(vf9Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.b0(gu5.b(tL_availableReaction.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction, 1);
                }
                imageReceiver.L(0);
                imageReceiver.H();
                hashMap.put(vf9Var, imageReceiver);
                return;
            }
        }
        if (!this.J || vf9Var.g == 0) {
            return;
        }
        while (true) {
            ArrayList arrayList = this.s;
            if (i < arrayList.size()) {
                if (vf9Var.f(((tf9) arrayList.get(i)).q)) {
                    ((tf9) arrayList.get(i)).q();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean c(MotionEvent motionEvent) {
        fc7 fc7Var;
        TLRPC.Message message;
        int i = 0;
        if (this.p || (fc7Var = this.x) == null || (message = fc7Var.k) == null || message.reactions == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        rg0 rg0Var = this.w;
        float paddingTop = y - rg0Var.getPaddingTop();
        if (rg0Var instanceof im1) {
            x -= ((im1) rg0Var).J / 2.0f;
        }
        float f = x - this.b;
        float f2 = paddingTop - this.c;
        if (motionEvent.getAction() == 0) {
            ArrayList arrayList = this.s;
            int size = arrayList.size();
            while (true) {
                if (i >= size) {
                    break;
                } else if (f > ((tf9) arrayList.get(i)).w && f < ((tf9) arrayList.get(i)).w + ((tf9) arrayList.get(i)).z && f2 > ((tf9) arrayList.get(i)).x && f2 < ((tf9) arrayList.get(i)).x + ((tf9) arrayList.get(i)).A) {
                    this.O = motionEvent.getX();
                    this.P = paddingTop;
                    this.Q = (tf9) arrayList.get(i);
                    yc9 yc9Var = this.S;
                    if (yc9Var != null) {
                        bm.r(yc9Var);
                        this.S = null;
                    }
                    this.Q.X.c(true);
                    yc9 yc9Var2 = new yc9(this, this.Q, (byte) 2);
                    this.S = yc9Var2;
                    bm.h3(yc9Var2, ViewConfiguration.getLongPressTimeout());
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
                tf9 tf9Var = this.Q;
                if (tf9Var != null) {
                    tf9Var.X.c(false);
                }
                this.Q = null;
                yc9 yc9Var3 = this.S;
                if (yc9Var3 != null) {
                    bm.r(yc9Var3);
                    this.S = null;
                }
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            yc9 yc9Var4 = this.S;
            if (yc9Var4 != null) {
                bm.r(yc9Var4);
                this.S = null;
            }
            if (this.R && this.Q != null && motionEvent.getAction() == 1) {
                ((mr5) rg0Var).d(this.Q.a, false, motionEvent.getX(), paddingTop);
            }
            this.R = false;
            tf9 tf9Var2 = this.Q;
            if (tf9Var2 != null) {
                tf9Var2.X.c(false);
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
                tf9 tf9Var = (tf9) arrayList2.get(i2);
                if (this.z == null && num == null && this.A < 0.5f) {
                    tf9Var.c();
                }
                if (!Integer.valueOf(tf9Var.q.hashCode()).equals(this.z) && (num == null || tf9Var.q.hashCode() == num.intValue())) {
                    canvas2.save();
                    float f10 = tf9Var.w;
                    float f11 = tf9Var.x;
                    int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                    if (i3 != 0 && tf9Var.b == 3) {
                        float f12 = 1.0f - f;
                        f10 = (f10 * f) + (tf9Var.c * f12);
                        f11 = (f11 * f) + (tf9Var.d * f12);
                    }
                    if (i3 != 0 && tf9Var.b == 1) {
                        float f13 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f13, f13, (tf9Var.z / 2.0f) + f8 + f10, (tf9Var.A / 2.0f) + f9 + f11);
                        f2 = f;
                    } else {
                        f2 = 1.0f;
                    }
                    float f14 = f10 + f8;
                    float f15 = f11 + f9;
                    if (tf9Var.b == 3) {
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
                    tf9Var.d(canvas2, f14, f15, f4, f3, z, this.B, this.A);
                    canvas2.restore();
                }
                i2++;
            }
            while (i < arrayList.size()) {
                tf9 tf9Var2 = (tf9) arrayList.get(i);
                float f16 = 1.0f - f;
                float f17 = (f16 * 0.5f) + 0.5f;
                canvas2.save();
                canvas2.scale(f17, f17, (tf9Var2.z / 2.0f) + tf9Var2.w + f8, (tf9Var2.A / 2.0f) + tf9Var2.x + f9);
                ((tf9) arrayList.get(i)).d(canvas2, tf9Var2.w + f8, tf9Var2.x + f9, 1.0f, f16, false, this.B, this.A);
                canvas.restore();
                i++;
                canvas2 = canvas;
            }
        }
    }

    public final void e(Canvas canvas, float f) {
        tf9 tf9Var;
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
                tf9 tf9Var2 = (tf9) arrayList2.get(i);
                if (!tf9Var2.l) {
                    f2 = f5;
                } else {
                    canvas.save();
                    float f7 = tf9Var2.w;
                    float f8 = tf9Var2.x;
                    int i2 = (f > f5 ? 1 : (f == f5 ? 0 : -1));
                    if (i2 != 0) {
                        f2 = f5;
                        if (tf9Var2.b == 3) {
                            float f9 = f2 - f;
                            f7 = (f7 * f) + (tf9Var2.c * f9);
                            f8 = (f8 * f) + (tf9Var2.d * f9);
                        }
                    } else {
                        f2 = f5;
                    }
                    if (i2 != 0 && tf9Var2.b == 1) {
                        float f10 = (f * 0.5f) + 0.5f;
                        canvas.scale(f10, f10, (tf9Var2.z / 2.0f) + f3 + f7, (tf9Var2.A / 2.0f) + f4 + f8);
                    }
                    if (!z3 && !tf9Var2.f(canvas, f7 + f3, f8 + f4)) {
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
                if (((tf9) arrayList.get(i3)).l) {
                    float f12 = ((f11 - f) * 0.5f) + 0.5f;
                    canvas.save();
                    canvas.scale(f12, f12, (tf9Var.z / 2.0f) + tf9Var.w + f3, (tf9Var.A / 2.0f) + tf9Var.x + f4);
                    if (!z3 && !((tf9) arrayList.get(i3)).f(canvas, tf9Var.w + f3, tf9Var.x + f4)) {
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

    public final void f(nu1 nu1Var, Canvas canvas, int i, Integer num) {
        int i2;
        if (!this.p || !this.t.isEmpty()) {
            int i3 = 0;
            while (true) {
                ArrayList arrayList = this.s;
                if (i3 < arrayList.size()) {
                    tf9 tf9Var = (tf9) arrayList.get(i3);
                    if (num != null && tf9Var.q.hashCode() == num.intValue()) {
                        RectF rectF = bm.P;
                        rectF.set(tf9Var.s);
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
                        float interpolation = a73.h.getInterpolation(this.A);
                        bm.Z1(interpolation, rectF, rectF2, rectF2);
                        int i5 = tf9Var.U;
                        vf9 vf9Var = tf9Var.r;
                        View view = tf9Var.V;
                        if (tf9Var.e0 == null && tf9Var.f0 == null) {
                            if (view != null && (view.getParent() instanceof View)) {
                                view = (View) view.getParent();
                            }
                            if (tf9Var.q != null && !vf9Var.a) {
                                if (vf9Var.f != null) {
                                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(i5).r.get(vf9Var.f);
                                    if (tL_availableReaction != null && tL_availableReaction.activate_animation != null) {
                                        tsb f4 = os3.f(tL_availableReaction.static_icon, p0c.U6, 1.0f, null);
                                        ImageReceiver imageReceiver = new ImageReceiver(view);
                                        tf9Var.e0 = imageReceiver;
                                        imageReceiver.k0(7);
                                        tf9Var.e0.H();
                                        tf9Var.e0.o0(bm.M(14.0f));
                                        ImageReceiver imageReceiver2 = tf9Var.e0;
                                        imageReceiver2.v0 = true;
                                        imageReceiver2.u0 = true;
                                        imageReceiver2.L(1);
                                        ImageReceiver imageReceiver3 = tf9Var.e0;
                                        imageReceiver3.x0 = true;
                                        imageReceiver3.b0(gu5.b(tL_availableReaction.activate_animation), "140_140", f4, null, tL_availableReaction, 1);
                                    }
                                } else if (vf9Var.g != 0) {
                                    qm qmVar = new qm(24, i5, vf9Var.g);
                                    tf9Var.f0 = qmVar;
                                    qmVar.b(view);
                                }
                            }
                        }
                        this.N.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                        if (interpolation > 0.0f) {
                            ImageReceiver imageReceiver4 = tf9Var.e0;
                            if (imageReceiver4 != null) {
                                imageReceiver4.i0(rectF2);
                                tf9Var.e0.setAlpha(interpolation);
                                tf9Var.e0.g(canvas);
                            } else {
                                qm qmVar2 = tf9Var.f0;
                                if (qmVar2 != null) {
                                    qmVar2.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    tf9Var.f0.setAlpha((int) (interpolation * 255.0f));
                                    tf9Var.f0.draw(canvas);
                                }
                            }
                            nu1Var.invalidate();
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

    public final tf9 k(vf9 vf9Var) {
        String l;
        if (vf9Var.a) {
            l = "stars";
        } else {
            String str = vf9Var.f;
            if (str != null) {
                l = str;
            } else {
                l = Long.toString(vf9Var.g);
            }
        }
        return l(l);
    }

    public final tf9 l(String str) {
        return (tf9) this.u.get(str);
    }

    public final boolean m() {
        if (this.I) {
            if ((!this.p || !this.t.isEmpty()) && nf6.e(8200) && nf6.e(131072)) {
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
            tf9 tf9Var = (tf9) arrayList.get(i4);
            tf9Var.getClass();
            io ioVar = tf9Var.F;
            r03 r03Var = tf9Var.E;
            float f3 = 8.0f;
            if (tf9Var.R) {
                tf9Var.z = bm.M(42.0f);
                tf9Var.A = bm.M(26.0f);
                if (tf9Var.t) {
                    tf9Var.z = (int) (ioVar.d + bm.M(8.0f) + tf9Var.z);
                } else if (r03Var != null && tf9Var.v > 1) {
                    tf9Var.z = nu9.w(8.0f, (int) Math.ceil(r03Var.l), tf9Var.z);
                }
            } else {
                int M2 = bm.M(20.0f) + bm.M(8.0f);
                if (tf9Var.C != null) {
                    f2 = 6.0f;
                } else {
                    f2 = 4.0f;
                }
                tf9Var.z = bm.M(f2) + M2;
                if (tf9Var.S != null && tf9Var.T.size() > 0) {
                    tf9Var.T.size();
                    if (tf9Var.T.size() > 1) {
                        i3 = tf9Var.T.size() - 1;
                    } else {
                        i3 = 0;
                    }
                    tf9Var.z = (int) ((bm.M(20.0f) * i3 * 0.8f) + bm.M(20.0f) + bm.M(2.0f) + bm.M(1.0f) + tf9Var.z);
                    tf9Var.S.o = bm.M(26.0f);
                } else if (tf9Var.t) {
                    tf9Var.z = (int) (ioVar.d + bm.M(8.0f) + tf9Var.z);
                } else {
                    int ceil = (int) Math.ceil(r03Var.l);
                    int i9 = tf9Var.z;
                    if (ceil > 0) {
                        int ceil2 = (int) Math.ceil(r03Var.l);
                        rg0 rg0Var = this.w;
                        if ((rg0Var instanceof yd2) && ((yd2) rg0Var).C2()) {
                            f3 = 9.0f;
                        }
                        tf9Var.z = nu9.w(f3, ceil2, i9);
                    } else {
                        tf9Var.z = i9 - bm.M(1.0f);
                    }
                }
                tf9Var.A = bm.M(26.0f);
            }
            if (tf9Var.z + i5 > i) {
                arrayList2.add(Integer.valueOf(i5));
                i7 = nu9.w(4.0f, tf9Var.A, i7);
                i8++;
                i5 = 0;
            }
            tf9Var.w = i5;
            tf9Var.x = i7;
            tf9Var.y = i8;
            i5 = nu9.w(4.0f, tf9Var.z, i5);
            if (i5 > i6) {
                i6 = i5;
            }
            i4++;
        }
        arrayList2.add(Integer.valueOf(i5));
        if (i2 == 5 && !arrayList.isEmpty()) {
            int i10 = ((tf9) arrayList.get(0)).x;
            int i11 = 0;
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                if (((tf9) arrayList.get(i12)).x != i10) {
                    int i13 = i12 - 1;
                    int i14 = i - (((tf9) arrayList.get(i13)).w + ((tf9) arrayList.get(i13)).z);
                    while (i11 < i12) {
                        ((tf9) arrayList.get(i11)).w += i14;
                        i11++;
                    }
                    i11 = i12;
                }
            }
            int size = arrayList.size() - 1;
            int i15 = i - (((tf9) arrayList.get(size)).w + ((tf9) arrayList.get(size)).z);
            while (i11 <= size) {
                ((tf9) arrayList.get(i11)).w += i15;
                i11++;
            }
        } else if (i2 == 1 && !arrayList.isEmpty()) {
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                tf9 tf9Var2 = (tf9) arrayList.get(i16);
                int i17 = tf9Var2.y;
                if (i17 >= 0 && i17 < arrayList2.size()) {
                    f = ((Integer) arrayList2.get(tf9Var2.y)).intValue();
                } else {
                    f = 0.0f;
                }
                tf9Var2.w = (int) xr1.y(i, f, 2.0f, tf9Var2.w);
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
            ((tf9) arrayList.get(i)).b();
            i++;
        }
        HashMap hashMap = this.E;
        if (!hashMap.isEmpty()) {
            for (ImageReceiver imageReceiver : hashMap.values()) {
                imageReceiver.J();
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
                hashMap.put(((tf9) arrayList.get(i)).n, (tf9) arrayList.get(i));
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

    public final void r(defpackage.fc7 r22, boolean r23, defpackage.k0c r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf9.r(fc7, boolean, k0c):void");
    }
}
