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
public final class xb9 {
    public static int W;
    public float A;
    public boolean B;
    public int C;
    public boolean D;
    public int F;
    public int G;
    public boolean H;
    public boolean I;
    public boolean J;
    public float N;
    public float O;
    public ub9 P;
    public boolean Q;
    public zy8 R;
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
    public final mg0 w;
    public k97 x;
    public nvb y;
    public Integer z;
    public static final Paint S = new Paint(1);
    public static final Paint T = new Paint(1);
    public static final Paint U = new Paint(1);
    public static final TextPaint V = new TextPaint(1);
    public static final tb9 X = new Object();
    public static int Y = 1;
    public static final ir7 Z = new ir7((byte) 15);
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final HashMap u = new HashMap();
    public final HashMap v = new HashMap();
    public final HashMap E = new HashMap();
    public final ArrayList K = new ArrayList();
    public final RectF L = new RectF();
    public final Rect M = new Rect();
    public final int l = uic.t0;

    public xb9(mg0 mg0Var) {
        this.w = mg0Var;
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
        rectF2.set(f2, rectF.top, ul.M(12.0f) + f2, rectF.top + ul.M(12.0f));
        path.arcTo(rectF2, -90.0f, -90.0f, false);
        rectF2.set(rectF.left, rectF.bottom - ul.M(12.0f), rectF.left + ul.M(12.0f), rectF.bottom);
        path.arcTo(rectF2, -180.0f, -90.0f, false);
        if (rectF.height() > ul.M(26.0f)) {
            f = 1.4f;
        } else {
            f = 0.0f;
        }
        float O = rectF.right - ul.O(9.09f);
        float O2 = O - ul.O(0.056f);
        float O3 = ul.O(1.22f) + O;
        float O4 = ul.O(3.07f) + O;
        float O5 = ul.O(2.406f) + O;
        float O6 = ul.O(8.27f + f) + O;
        float O7 = ul.O(8.923f + f) + O;
        float O8 = ul.O(1.753f) + rectF.top;
        float O9 = rectF.bottom - ul.O(1.753f);
        float O10 = ul.O(0.663f) + rectF.top;
        float O11 = rectF.bottom - ul.O(0.663f);
        float f3 = 10.263f + f;
        float O12 = ul.O(f3) + rectF.top;
        float O13 = rectF.bottom - ul.O(f3);
        float f4 = f + 11.333f;
        float O14 = ul.O(f4) + rectF.top;
        float O15 = rectF.bottom - ul.O(f4);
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

    public static void n(nvb nvbVar) {
        S.setColor(svb.w0(svb.Ze, nvbVar));
        int w0 = svb.w0(svb.Hi, nvbVar);
        TextPaint textPaint = V;
        textPaint.setColor(w0);
        to9.p(textPaint, ul.M(12.0f));
        U.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final boolean a() {
        ArrayList arrayList;
        ld0 ld0Var;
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
            ((ub9) arrayList.get(i2)).b();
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
            ub9 ub9Var = (ub9) arrayList2.get(i3);
            String str = ub9Var.n;
            f03 f03Var = ub9Var.E;
            ub9 ub9Var2 = (ub9) hashMap.get(str);
            if (ub9Var2 != null) {
                hashMap.remove(ub9Var.n);
                int i4 = ub9Var.w;
                int i5 = ub9Var2.w;
                if (i4 == i5 && ub9Var.x == ub9Var2.x && ub9Var.z == ub9Var2.z && ub9Var.v == ub9Var2.v && ub9Var.o == ub9Var2.o && ub9Var.S == null && ub9Var2.S == null) {
                    ub9Var.b = (byte) 0;
                    i3++;
                } else {
                    ub9Var.c = i5;
                    ub9Var.d = ub9Var2.x;
                    ub9Var.e = ub9Var2.z;
                    ub9Var.h = ub9Var2.M;
                    ub9Var.f = ub9Var2.N;
                    ub9Var.g = ub9Var2.O;
                    ub9Var.b = (byte) 3;
                    int i6 = ub9Var.v;
                    int i7 = ub9Var2.v;
                    if (i6 != i7 && f03Var != null) {
                        f03Var.c(i7, false);
                        f03Var.c(ub9Var.v, true);
                    }
                    if (ub9Var.S == null) {
                        if (ub9Var2.S != null) {
                            ub9Var.o(new ArrayList());
                        }
                    }
                    if (ub9Var2.S == null) {
                        ub9Var2.o(new ArrayList());
                    }
                    ArrayList arrayList3 = ub9Var2.T;
                    ArrayList arrayList4 = ub9Var.T;
                    if (arrayList3 != null && arrayList4 != null && arrayList3.size() == arrayList4.size()) {
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            TLObject tLObject = (TLObject) arrayList3.get(i8);
                            TLObject tLObject2 = (TLObject) arrayList4.get(i8);
                            if (tLObject != null && tLObject2 != null && j(tLObject) == j(tLObject2)) {
                            }
                        }
                    }
                    ld0 ld0Var2 = ub9Var.S;
                    if (ld0Var2 != null && (ld0Var = ub9Var2.S) != null) {
                        ValueAnimator valueAnimator = ld0Var.f;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            if (ld0Var2.w) {
                                ld0Var2.w = false;
                                ld0Var2.k();
                            }
                        }
                        TLObject[] tLObjectArr = new TLObject[3];
                        int i9 = 0;
                        while (true) {
                            i = this.l;
                            if (i9 >= 3) {
                                break;
                            }
                            tLObjectArr[i9] = ld0Var2.b[i9].h;
                            ld0Var2.j(i9, i, ld0Var.b[i9].h);
                            i9++;
                        }
                        ld0Var2.a(false, true);
                        for (int i10 = 0; i10 < 3; i10++) {
                            ld0Var2.j(i10, i, tLObjectArr[i10]);
                        }
                        ld0Var2.d = true;
                        ld0Var2.a(true, false);
                    }
                }
            } else {
                ub9Var.b = (byte) 1;
            }
            z = true;
            i3++;
        }
        if (!hashMap.isEmpty()) {
            arrayList.addAll(hashMap.values());
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((ub9) arrayList.get(i11)).k = ((ub9) arrayList.get(i11)).m;
                ((ub9) arrayList.get(i11)).a();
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

    public final void b(wb9 wb9Var) {
        int i = 0;
        if (wb9Var.g == 0) {
            HashMap hashMap = this.E;
            if (hashMap.get(wb9Var) == null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.p0(this.w);
                int i2 = W;
                W = i2 + 1;
                imageReceiver.w1 = Integer.toString(i2);
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(this.l).r.get(wb9Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.d0(sr5.b(tL_availableReaction.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction, 1);
                }
                imageReceiver.M(0);
                imageReceiver.I();
                hashMap.put(wb9Var, imageReceiver);
                return;
            }
        }
        if (!this.J || wb9Var.g == 0) {
            return;
        }
        while (true) {
            ArrayList arrayList = this.s;
            if (i < arrayList.size()) {
                if (wb9Var.f(((ub9) arrayList.get(i)).q)) {
                    ((ub9) arrayList.get(i)).p();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean c(MotionEvent motionEvent) {
        k97 k97Var;
        TLRPC.Message message;
        int i = 0;
        if (this.p || (k97Var = this.x) == null || (message = k97Var.k) == null || message.reactions == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        mg0 mg0Var = this.w;
        float paddingTop = y - mg0Var.getPaddingTop();
        if (mg0Var instanceof km1) {
            x -= ((km1) mg0Var).j0 / 2.0f;
        }
        float f = x - this.b;
        float f2 = paddingTop - this.c;
        if (motionEvent.getAction() == 0) {
            ArrayList arrayList = this.s;
            int size = arrayList.size();
            while (true) {
                if (i >= size) {
                    break;
                } else if (f > ((ub9) arrayList.get(i)).w && f < ((ub9) arrayList.get(i)).w + ((ub9) arrayList.get(i)).z && f2 > ((ub9) arrayList.get(i)).x && f2 < ((ub9) arrayList.get(i)).x + ((ub9) arrayList.get(i)).A) {
                    this.N = motionEvent.getX();
                    this.O = paddingTop;
                    this.P = (ub9) arrayList.get(i);
                    zy8 zy8Var = this.R;
                    if (zy8Var != null) {
                        ul.r(zy8Var);
                        this.R = null;
                    }
                    this.P.X.c(true);
                    zy8 zy8Var2 = new zy8(this, this.P, (byte) 23);
                    this.R = zy8Var2;
                    ul.f3(zy8Var2, ViewConfiguration.getLongPressTimeout());
                    this.Q = true;
                } else {
                    i++;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            boolean z = this.Q;
            float f3 = this.q;
            if ((z && Math.abs(motionEvent.getX() - this.N) > f3) || Math.abs(paddingTop - this.O) > f3) {
                this.Q = false;
                ub9 ub9Var = this.P;
                if (ub9Var != null) {
                    ub9Var.X.c(false);
                }
                this.P = null;
                zy8 zy8Var3 = this.R;
                if (zy8Var3 != null) {
                    ul.r(zy8Var3);
                    this.R = null;
                }
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            zy8 zy8Var4 = this.R;
            if (zy8Var4 != null) {
                ul.r(zy8Var4);
                this.R = null;
            }
            if (this.Q && this.P != null && motionEvent.getAction() == 1) {
                ((yo5) mg0Var).c(this.P.a, false, motionEvent.getX(), paddingTop);
            }
            this.Q = false;
            ub9 ub9Var2 = this.P;
            if (ub9Var2 != null) {
                ub9Var2.X.c(false);
            }
            this.P = null;
        }
        return this.Q;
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
                ub9 ub9Var = (ub9) arrayList2.get(i2);
                if (this.z == null && num == null && this.A < 0.5f) {
                    ub9Var.c();
                }
                if (!Integer.valueOf(ub9Var.q.hashCode()).equals(this.z) && (num == null || ub9Var.q.hashCode() == num.intValue())) {
                    canvas2.save();
                    float f10 = ub9Var.w;
                    float f11 = ub9Var.x;
                    int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                    if (i3 != 0 && ub9Var.b == 3) {
                        float f12 = 1.0f - f;
                        f10 = (f10 * f) + (ub9Var.c * f12);
                        f11 = (f11 * f) + (ub9Var.d * f12);
                    }
                    if (i3 != 0 && ub9Var.b == 1) {
                        float f13 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f13, f13, (ub9Var.z / 2.0f) + f8 + f10, (ub9Var.A / 2.0f) + f9 + f11);
                        f2 = f;
                    } else {
                        f2 = 1.0f;
                    }
                    float f14 = f10 + f8;
                    float f15 = f11 + f9;
                    if (ub9Var.b == 3) {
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
                    ub9Var.d(canvas2, f14, f15, f4, f3, z, this.B, this.A);
                    canvas2.restore();
                }
                i2++;
            }
            while (i < arrayList.size()) {
                ub9 ub9Var2 = (ub9) arrayList.get(i);
                float f16 = 1.0f - f;
                float f17 = (f16 * 0.5f) + 0.5f;
                canvas2.save();
                canvas2.scale(f17, f17, (ub9Var2.z / 2.0f) + ub9Var2.w + f8, (ub9Var2.A / 2.0f) + ub9Var2.x + f9);
                ((ub9) arrayList.get(i)).d(canvas2, ub9Var2.w + f8, ub9Var2.x + f9, 1.0f, f16, false, this.B, this.A);
                canvas.restore();
                i++;
                canvas2 = canvas;
            }
        }
    }

    public final void e(Canvas canvas, float f) {
        ub9 ub9Var;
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
                ub9 ub9Var2 = (ub9) arrayList2.get(i);
                if (!ub9Var2.l) {
                    f2 = f5;
                } else {
                    canvas.save();
                    float f7 = ub9Var2.w;
                    float f8 = ub9Var2.x;
                    int i2 = (f > f5 ? 1 : (f == f5 ? 0 : -1));
                    if (i2 != 0) {
                        f2 = f5;
                        if (ub9Var2.b == 3) {
                            float f9 = f2 - f;
                            f7 = (f7 * f) + (ub9Var2.c * f9);
                            f8 = (f8 * f) + (ub9Var2.d * f9);
                        }
                    } else {
                        f2 = f5;
                    }
                    if (i2 != 0 && ub9Var2.b == 1) {
                        float f10 = (f * 0.5f) + 0.5f;
                        canvas.scale(f10, f10, (ub9Var2.z / 2.0f) + f3 + f7, (ub9Var2.A / 2.0f) + f4 + f8);
                    }
                    if (!z3 && !ub9Var2.f(canvas, f7 + f3, f8 + f4)) {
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
                if (((ub9) arrayList.get(i3)).l) {
                    float f12 = ((f11 - f) * 0.5f) + 0.5f;
                    canvas.save();
                    canvas.scale(f12, f12, (ub9Var.z / 2.0f) + ub9Var.w + f3, (ub9Var.A / 2.0f) + ub9Var.x + f4);
                    if (!z3 && !((ub9) arrayList.get(i3)).f(canvas, ub9Var.w + f3, ub9Var.x + f4)) {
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
                    ub9 ub9Var = (ub9) arrayList.get(i3);
                    if (num != null && ub9Var.q.hashCode() == num.intValue()) {
                        RectF rectF = ul.P;
                        rectF.set(ub9Var.s);
                        float M = ul.M(140.0f);
                        float M2 = ul.M(14.0f);
                        mg0 mg0Var = this.w;
                        if (mg0Var instanceof qd2) {
                            i2 = ((qd2) mg0Var).getParentWidth();
                        } else {
                            i2 = ul.q.x;
                        }
                        float i4 = Utilities.i(rectF.left - ul.M(12.0f), (i2 - M) - ul.M(24.0f), ul.M(24.0f));
                        float f = rectF.top - M2;
                        float f2 = i;
                        float f3 = f + f2;
                        RectF rectF2 = this.L;
                        rectF2.set(i4, (f - M) + f2, M + i4, f3);
                        float interpolation = n63.h.getInterpolation(this.A);
                        ul.X1(interpolation, rectF, rectF2, rectF2);
                        int i5 = ub9Var.U;
                        wb9 wb9Var = ub9Var.r;
                        View view = ub9Var.V;
                        if (ub9Var.e0 == null && ub9Var.f0 == null) {
                            if (view != null && (view.getParent() instanceof View)) {
                                view = (View) view.getParent();
                            }
                            if (ub9Var.q != null && !wb9Var.a) {
                                if (wb9Var.f != null) {
                                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(i5).r.get(wb9Var.f);
                                    if (tL_availableReaction != null && tL_availableReaction.activate_animation != null) {
                                        xnb f4 = sr3.f(tL_availableReaction.static_icon, svb.a7, 1.0f, null);
                                        ImageReceiver imageReceiver = new ImageReceiver(view);
                                        ub9Var.e0 = imageReceiver;
                                        imageReceiver.m0(7);
                                        ub9Var.e0.I();
                                        ub9Var.e0.q0(ul.M(14.0f));
                                        ImageReceiver imageReceiver2 = ub9Var.e0;
                                        imageReceiver2.v0 = true;
                                        imageReceiver2.u0 = true;
                                        imageReceiver2.M(1);
                                        ImageReceiver imageReceiver3 = ub9Var.e0;
                                        imageReceiver3.x0 = true;
                                        imageReceiver3.d0(sr5.b(tL_availableReaction.activate_animation), "140_140", f4, null, tL_availableReaction, 1);
                                    }
                                } else if (wb9Var.g != 0) {
                                    jm jmVar = new jm(24, i5, wb9Var.g);
                                    ub9Var.f0 = jmVar;
                                    jmVar.b(view);
                                }
                            }
                        }
                        this.M.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                        if (interpolation > 0.0f) {
                            ImageReceiver imageReceiver4 = ub9Var.e0;
                            if (imageReceiver4 != null) {
                                imageReceiver4.k0(rectF2);
                                ub9Var.e0.setAlpha(interpolation);
                                ub9Var.e0.h(canvas, null);
                            } else {
                                jm jmVar2 = ub9Var.f0;
                                if (jmVar2 != null) {
                                    jmVar2.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    ub9Var.f0.setAlpha((int) (interpolation * 255.0f));
                                    ub9Var.f0.draw(canvas);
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

    public final ub9 k(wb9 wb9Var) {
        String l;
        if (wb9Var.a) {
            l = "stars";
        } else {
            String str = wb9Var.f;
            if (str != null) {
                l = str;
            } else {
                l = Long.toString(wb9Var.g);
            }
        }
        return l(l);
    }

    public final ub9 l(String str) {
        return (ub9) this.u.get(str);
    }

    public final boolean m() {
        if (this.I) {
            if ((!this.p || !this.t.isEmpty()) && wc6.e(8200) && wc6.e(131072)) {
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
        ArrayList arrayList2 = this.K;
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
            ub9 ub9Var = (ub9) arrayList.get(i4);
            ub9Var.getClass();
            zn znVar = ub9Var.F;
            f03 f03Var = ub9Var.E;
            if (ub9Var.R) {
                ub9Var.z = ul.M(42.0f);
                ub9Var.A = ul.M(26.0f);
                if (ub9Var.t) {
                    ub9Var.z = (int) (znVar.d + ul.M(8.0f) + ub9Var.z);
                } else if (f03Var != null && ub9Var.v > 1) {
                    ub9Var.z = to9.w(8.0f, (int) Math.ceil(f03Var.m), ub9Var.z);
                }
            } else {
                int M2 = ul.M(20.0f) + ul.M(8.0f);
                if (ub9Var.C != null) {
                    f2 = 6.0f;
                } else {
                    f2 = 4.0f;
                }
                ub9Var.z = ul.M(f2) + M2;
                if (ub9Var.S != null && ub9Var.T.size() > 0) {
                    ub9Var.T.size();
                    if (ub9Var.T.size() > 1) {
                        i3 = ub9Var.T.size() - 1;
                    } else {
                        i3 = 0;
                    }
                    ub9Var.z = (int) ((ul.M(20.0f) * i3 * 0.8f) + ul.M(20.0f) + ul.M(2.0f) + ul.M(1.0f) + ub9Var.z);
                    ub9Var.S.o = ul.M(26.0f);
                } else if (ub9Var.t) {
                    ub9Var.z = (int) (znVar.d + ul.M(8.0f) + ub9Var.z);
                } else {
                    int ceil = (int) Math.ceil(f03Var.m);
                    int i9 = ub9Var.z;
                    if (ceil > 0) {
                        ub9Var.z = to9.w(8.0f, (int) Math.ceil(f03Var.m), i9);
                    } else {
                        ub9Var.z = i9 - ul.M(1.0f);
                    }
                }
                ub9Var.A = ul.M(26.0f);
            }
            if (ub9Var.z + i5 > i) {
                arrayList2.add(Integer.valueOf(i5));
                i7 = to9.w(4.0f, ub9Var.A, i7);
                i8++;
                i5 = 0;
            }
            ub9Var.w = i5;
            ub9Var.x = i7;
            ub9Var.y = i8;
            i5 = to9.w(4.0f, ub9Var.z, i5);
            if (i5 > i6) {
                i6 = i5;
            }
            i4++;
        }
        arrayList2.add(Integer.valueOf(i5));
        if (i2 == 5 && !arrayList.isEmpty()) {
            int i10 = ((ub9) arrayList.get(0)).x;
            int i11 = 0;
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                if (((ub9) arrayList.get(i12)).x != i10) {
                    int i13 = i12 - 1;
                    int i14 = i - (((ub9) arrayList.get(i13)).w + ((ub9) arrayList.get(i13)).z);
                    while (i11 < i12) {
                        ((ub9) arrayList.get(i11)).w += i14;
                        i11++;
                    }
                    i11 = i12;
                }
            }
            int size = arrayList.size() - 1;
            int i15 = i - (((ub9) arrayList.get(size)).w + ((ub9) arrayList.get(size)).z);
            while (i11 <= size) {
                ((ub9) arrayList.get(i11)).w += i15;
                i11++;
            }
        } else if (i2 == 1 && !arrayList.isEmpty()) {
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                ub9 ub9Var2 = (ub9) arrayList.get(i16);
                int i17 = ub9Var2.y;
                if (i17 >= 0 && i17 < arrayList2.size()) {
                    f = ((Integer) arrayList2.get(ub9Var2.y)).intValue();
                } else {
                    f = 0.0f;
                }
                ub9Var2.w = (int) iq1.y(i, f, 2.0f, ub9Var2.w);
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
            M = ul.M(26.0f);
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
            ((ub9) arrayList.get(i)).b();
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
                hashMap.put(((ub9) arrayList.get(i)).n, (ub9) arrayList.get(i));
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

    public final void r(defpackage.k97 r22, boolean r23, defpackage.nvb r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb9.r(k97, boolean, nvb):void");
    }
}
