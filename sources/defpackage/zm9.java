package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class zm9 extends an9 implements tie, bhe, kn9, uv7, yt3 {
    public final int H;
    public int I;
    public final int J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public int O;
    public StaticLayout P;
    public StaticLayout Q;
    public String R;
    public gq9 S;
    public xa7 T;
    public TLRPC.Document U;
    public byte V;
    public boolean W;
    public boolean a0;
    public final jn9 b0;
    public boolean c0;
    public final int n;
    public final wie r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final x6a y;

    public zm9(int i, wie wieVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.I = nm.M(16.0f);
        int M = nm.M(10.0f);
        this.J = M;
        int M2 = nm.M(44.0f);
        this.K = M2;
        this.n = i;
        this.r = wieVar;
        setWillNotDraw(false);
        this.H = au3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, wieVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(nm.M(24.0f));
        int i2 = this.I;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        x6a x6aVar = new x6a(this);
        this.y = x6aVar;
        x6aVar.h = new f98(this, (byte) 14);
        setMinimumHeight(nm.M(66.0f));
        jn9 jn9Var = new jn9(context, wieVar, new q19(this, (byte) 6));
        this.b0 = jn9Var;
        addView(jn9Var.a, nqh.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        v67 v67Var;
        nm0 nm0Var = this.a;
        if (nm0Var != null && (v67Var = nm0Var.g) != null) {
            TLRPC.Document document = v67Var.h;
            if (document != null) {
                return document;
            }
            return v67Var.i;
        }
        return null;
    }

    private int getIconForCurrentState() {
        if (!l()) {
            byte b = this.V;
            if (b == 1) {
                return 1;
            }
            if (b == 2) {
                return 2;
            }
            if (b != 3) {
                return 0;
            }
        }
        return 3;
    }

    @Override
    public final void H(boolean z) {
        o(true);
    }

    @Override
    public final void T(String str) {
        this.x.n(true, 1.0f);
        o(true);
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.b0.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.fg));
    }

    @Override
    public final void b() {
        this.b0.i();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xa7 xa7Var;
        xa7 xa7Var2 = this.T;
        if (xa7Var2 != null && i2 == this.n) {
            if (i != yv7.j2 && i != yv7.h2 && i != yv7.i2) {
                if (i == yv7.g2 && xa7Var2.j1() == ((Integer) objArr[0]).intValue() && (xa7Var = MediaController.x().y0) != null) {
                    xa7 xa7Var3 = this.T;
                    xa7Var3.b0 = xa7Var.b0;
                    xa7Var3.i0 = xa7Var.i0;
                    xa7Var3.j0 = xa7Var.j0;
                    p();
                    return;
                }
                return;
            }
            o(true);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.b0.c(canvas);
    }

    @Override
    public final void e(int i) {
        int M = nm.M(16.0f);
        if (this.L) {
            i = 0;
        }
        int i2 = M + i;
        this.I = i2;
        int i3 = this.K;
        int i4 = this.J;
        this.x.o(i2, i4, i2 + i3, i3 + i4);
        requestLayout();
        invalidate();
    }

    public final TLRPC.TL_documentAttributeAudio g() {
        TLRPC.Document displayDocument = getDisplayDocument();
        if (displayDocument == null) {
            return null;
        }
        for (int i = 0; i < displayDocument.attributes.size(); i++) {
            if (displayDocument.attributes.get(i) instanceof TLRPC.TL_documentAttributeAudio) {
                return (TLRPC.TL_documentAttributeAudio) displayDocument.attributes.get(i);
            }
        }
        return null;
    }

    @Override
    public do9 getCaptionEditText() {
        return this.b0.a;
    }

    @Override
    public int getObserverTag() {
        return this.H;
    }

    @Override
    public nm0 getRow() {
        return this.a;
    }

    @Override
    public final void h(ArrayList arrayList) {
        this.b0.e(arrayList);
    }

    public final void i(nm0 nm0Var, gq9 gq9Var) {
        v67 v67Var;
        this.a = nm0Var;
        this.S = gq9Var;
        if (nm0Var != null && nm0Var.g == null) {
            nm0Var.g = new v67();
        }
        this.L = ki6.a0;
        c(nm0Var);
        this.b0.b();
        TLRPC.Document displayDocument = getDisplayDocument();
        if (displayDocument != this.U) {
            this.U = displayDocument;
            this.T = null;
            this.R = null;
            this.Q = null;
        }
        if (k() && this.T == null && displayDocument != null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = -Long.valueOf(displayDocument.id).hashCode();
            tL_message.peer_id = new TLObject();
            ?? tLObject = new TLObject();
            tL_message.from_id = tLObject;
            cic cicVar = tL_message.peer_id;
            int i = this.n;
            long e = b6f.h(i).e();
            cicVar.user_id = e;
            tLObject.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = displayDocument;
            tL_message.flags |= 768;
            nm0 nm0Var2 = this.a;
            if (nm0Var2 != null && (v67Var = nm0Var2.g) != null && !TextUtils.isEmpty(v67Var.e)) {
                tL_message.attachPath = this.a.g.e;
            }
            this.T = new xa7(i, tL_message, false, true);
        }
        m();
        if (this.a0) {
            o(false);
        }
        requestLayout();
        invalidate();
    }

    @Override
    public final void j(long j, long j2) {
        float f;
        if (j2 <= 0) {
            f = 0.0f;
        } else {
            f = ((float) j) / ((float) j2);
        }
        this.x.n(true, Math.min(1.0f, f));
        if (this.V != 3) {
            o(true);
        }
    }

    public final boolean k() {
        v67 v67Var;
        nm0 nm0Var = this.a;
        if (nm0Var != null && (v67Var = nm0Var.g) != null && v67Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        v67 v67Var;
        nm0 nm0Var = this.a;
        if (nm0Var != null && (v67Var = nm0Var.g) != null && v67Var.a()) {
            return true;
        }
        return false;
    }

    public final void m() {
        int i;
        int i2;
        String str;
        String str2;
        SpannableStringBuilder spannableStringBuilder;
        int M = nm.M(50.0f) + this.I;
        int i3 = this.K;
        this.M = M + i3;
        if (getMeasuredWidth() > 0) {
            i = getMeasuredWidth();
        } else {
            i = nm.q.x;
        }
        if (this.L) {
            i2 = this.c;
        } else {
            i2 = 0;
        }
        this.O = Math.max(0, ((i - this.M) - nm.M(16.0f)) - i2);
        xa7 xa7Var = this.T;
        if (xa7Var != null) {
            str = xa7Var.B1(false);
        } else if (g() != null) {
            str = g().performer;
        } else {
            str = null;
        }
        xa7 xa7Var2 = this.T;
        if (xa7Var2 != null) {
            str2 = xa7Var2.D1(false);
        } else if (g() != null) {
            str2 = g().title;
        } else {
            str2 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i4 = this.J;
        if (isEmpty && TextUtils.isEmpty(str)) {
            this.P = null;
            this.N = ((i3 - nm.M(30.0f)) / 2) + i4;
        } else {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(rh4.r(str, " - ", str2));
            } else if (!TextUtils.isEmpty(str2)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str);
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.setSpan(new a3f(nm.o()), 0, str.length(), 18);
            }
            TextPaint textPaint = this.w;
            textPaint.setTextSize(nm.M(16.0f));
            this.P = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.O, TextUtils.TruncateAt.END), textPaint, nm.M(50.0f) + this.O, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.N = nm.M(11.0f) + ((i3 - nm.M(30.0f)) / 2) + i4;
        }
        this.y.h(this.O, nm.M(30.0f));
    }

    public final void o(boolean z) {
        TLRPC.Document document;
        boolean z2;
        File M;
        boolean z3;
        v67 v67Var;
        int i = aje.Te;
        int i2 = aje.Ue;
        int i3 = aje.fd;
        int i4 = aje.gd;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.f(i, i2, i3, i4);
        radialProgress2.d = aje.u0(aje.me, this.r);
        byte b = 1;
        this.c0 = true;
        boolean l = l();
        int i5 = this.n;
        if (l) {
            au3.q(i5).v(this);
            radialProgress2.n(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            p();
            return;
        }
        if (k()) {
            document = this.a.g.h;
        } else {
            document = null;
        }
        String t = og4.t(null, document);
        nm0 nm0Var = this.a;
        if (nm0Var != null && (v67Var = nm0Var.g) != null && !TextUtils.isEmpty(v67Var.e) && new File(this.a.g.e).exists()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (document == null) {
            M = null;
        } else {
            og4.I(i5);
            M = og4.M(document, null, true, true);
        }
        if (!z2 && (M == null || !M.exists())) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(t)) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z3) {
            au3.q(i5).v(this);
            if (!MediaController.x().H(this.T) || MediaController.x().G()) {
                b = 0;
            }
            this.V = b;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            au3.q(i5).a(t, null, this);
            boolean V = og4.I(i5).V(t);
            float f = 0.0f;
            if (!V) {
                this.V = (byte) 2;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.V = (byte) 3;
                Float s = xt5.z().s(t);
                if (s != null) {
                    f = s.floatValue();
                }
                radialProgress2.n(z, f);
                radialProgress2.setIcon(getIconForCurrentState(), true, z);
            }
        }
        p();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a0 = true;
        this.x.l(this);
        this.y.s = this;
        o(false);
        int i = this.n;
        yv7.f(i).b(this, yv7.j2);
        yv7.f(i).b(this, yv7.h2);
        yv7.f(i).b(this, yv7.i2);
        yv7.f(i).b(this, yv7.g2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a0 = false;
        int i = this.n;
        au3.q(i).v(this);
        yv7.f(i).n(this, yv7.j2);
        yv7.f(i).n(this, yv7.h2);
        yv7.f(i).n(this, yv7.i2);
        yv7.f(i).n(this, yv7.g2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        che textSelectionHelper;
        int i;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i2 = aje.fe;
            wie wieVar = this.r;
            int u0 = aje.u0(i2, wieVar);
            int u02 = aje.u0(aje.ge, wieVar);
            int i3 = aje.ie;
            int u03 = aje.u0(i3, wieVar);
            int u04 = aje.u0(i3, wieVar);
            int u05 = aje.u0(aje.he, wieVar);
            x6a x6aVar = this.y;
            x6aVar.f(u0, u02, u03, u04, u05);
            if (!l()) {
                canvas.save();
                canvas.translate(this.M, this.N);
                x6aVar.b(canvas);
                canvas.restore();
            }
            int u06 = aje.u0(aje.Yd, wieVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(u06);
            if (this.Q != null) {
                canvas.save();
                canvas.translate(nm.M(54.0f) + this.I, nm.M(6.0f) + this.N);
                this.Q.draw(canvas);
                canvas.restore();
            }
            if (this.P != null) {
                textPaint.setColor(aje.u0(aje.A6, wieVar));
                canvas.save();
                canvas.translate(nm.M(54.0f) + this.I, this.N - nm.M(16.0f));
                this.P.draw(canvas);
                canvas.restore();
            }
            gq9 gq9Var = this.S;
            if (gq9Var != null && (textSelectionHelper = gq9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
                ((RecyclerView) getParent()).getClass();
                int U = RecyclerView.U(this);
                if (U >= 0 && U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                    int i4 = 0;
                    if (this.L) {
                        i = 0;
                    } else {
                        i = this.c;
                    }
                    float M = nm.M(8.0f) + i;
                    float M2 = nm.M(2.0f);
                    int width = getWidth();
                    if (this.L) {
                        i4 = this.c;
                    }
                    canvas.drawRoundRect(M, M2, (width - i4) - nm.M(8.0f), nm.M(64.0f), nm.M(8.0f), nm.M(8.0f), this.s);
                }
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = this.L;
        int i5 = this.c;
        int i6 = 0;
        if (!z2) {
            i6 = i5;
            i5 = 0;
        }
        this.b0.g(i6, i5, i3 - i, nm.M(66.0f));
        m();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.L;
        int i3 = this.c;
        int i4 = 0;
        if (!z) {
            i4 = i3;
            i3 = 0;
        }
        setMeasuredDimension(size, nm.M(66.0f) + this.b0.h(i4, i3, size));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.Document document;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (!l()) {
            if (this.y.e(x - this.M, y - this.N, actionMasked)) {
                if (actionMasked == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                invalidate();
                return true;
            }
        }
        if (actionMasked == 0) {
            int i = this.I;
            if (x >= i) {
                int i2 = this.K;
                if (x <= i + i2) {
                    int i3 = this.J;
                    if (y >= i3 && y <= i3 + i2) {
                        this.W = true;
                        invalidate();
                        return true;
                    }
                }
            }
        } else if (actionMasked == 1) {
            if (this.W) {
                this.W = false;
                playSoundEffect(0);
                if (l()) {
                    gq9 gq9Var = this.S;
                    if (gq9Var != null) {
                        nm0 nm0Var = this.a;
                        mq9 mq9Var = gq9Var.a;
                        ArrayList arrayList = mq9Var.w3;
                        qr9 qr9Var = (qr9) mq9Var.k4.remove(nm0Var.g);
                        if (qr9Var != null) {
                            qr9Var.b();
                        }
                        int indexOf = arrayList.indexOf(nm0Var);
                        if (indexOf >= 0) {
                            bp9 bp9Var = mq9Var.U3;
                            if (bp9Var != null) {
                                bp9Var.d();
                            }
                            arrayList.remove(indexOf);
                            mq9Var.j3.O(true);
                            bp9 bp9Var2 = mq9Var.U3;
                            if (bp9Var2 != null) {
                                bp9Var2.h();
                            }
                        }
                        mq9Var.s3.onContentChanged();
                    }
                } else if (this.T != null) {
                    if (k()) {
                        document = this.a.g.h;
                    } else {
                        document = null;
                    }
                    byte b = this.V;
                    RadialProgress2 radialProgress2 = this.x;
                    if (b == 0) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(this.T);
                        if (MediaController.x().m0(arrayList2, this.T, 0L, false, null, 0L)) {
                            this.V = (byte) 1;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else if (b == 1) {
                        if (MediaController.x().P(this.T, true)) {
                            this.V = (byte) 0;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else {
                        int i4 = this.n;
                        if (b == 2) {
                            radialProgress2.n(false, 0.0f);
                            og4.I(i4).a0(document, this.T, 1, 1);
                            this.V = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            og4.I(i4).g(document);
                            this.V = (byte) 2;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    }
                }
                invalidate();
                return true;
            }
        } else if (actionMasked == 3) {
            this.W = false;
        }
        if (this.W || super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final void p() {
        double d;
        int i;
        xa7 xa7Var;
        if (!l() && (xa7Var = this.T) != null) {
            x6a x6aVar = this.y;
            if (!x6aVar.e) {
                x6aVar.g(xa7Var.b0);
            }
        }
        if (l()) {
            if (g() != null) {
                d = g().duration;
                i = (int) d;
            }
            i = 0;
        } else if (this.T != null && MediaController.x().H(this.T)) {
            i = this.T.i0;
        } else {
            TLRPC.TL_documentAttributeAudio g = g();
            if (g != null) {
                d = g.duration;
                i = (int) d;
            }
            i = 0;
        }
        String h0 = nm.h0(i, false, false);
        String str = this.R;
        if (str == null || !str.equals(h0)) {
            this.R = h0;
            TextPaint textPaint = this.w;
            textPaint.setTextSize(nm.M(16.0f));
            this.Q = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = aje.fg;
        wie wieVar = this.r;
        this.s.setColor(aje.u0(i, wieVar));
        jn9 jn9Var = this.b0;
        if (jn9Var != null) {
            jn9Var.a();
        }
        try {
            if (this.c0 && (radialProgress2 = this.x) != null) {
                radialProgress2.d = aje.u0(aje.me, wieVar);
            }
            if (getBackground() instanceof uo9) {
                ((uo9) getBackground()).a(aje.u0(aje.X5, wieVar));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void n(long j, long j2) {
    }
}
