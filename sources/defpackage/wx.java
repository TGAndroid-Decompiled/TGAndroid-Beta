package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.o;
public final class wx extends FrameLayout implements ex3, e5c {
    public static final int c0 = 0;
    public int H;
    public int I;
    public int J;
    public int K;
    public boolean L;
    public int M;
    public boolean N;
    public final int O;
    public TL_iv.pageBlockVideo P;
    public xx Q;
    public TL_iv.PageBlock R;
    public TLRPC.Document S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final ev5 a;
    public ih7 a0;
    public final dz b;
    public boolean b0;
    public ay c;
    public ay d;
    public final ImageReceiver e;
    public final FrameLayout f;
    public final iz h;
    public final TextureView n;
    public final RadialProgress2 r;
    public final dw s;
    public final byte w;
    public boolean x;
    public int y;

    public wx(Context context, ev5 ev5Var, dz dzVar, int i) {
        super(context);
        this.a = ev5Var;
        this.b = dzVar;
        setWillNotDraw(false);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.e = imageReceiver;
        imageReceiver.J0 = true;
        imageReceiver.K0 = true;
        this.w = i;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.r = radialProgress2;
        radialProgress2.d = -1;
        radialProgress2.setColors(1711276032, 2130706432, -1, -2500135);
        this.O = gx3.q(((o) ev5Var).b0).k();
        dw dwVar = new dw(context, ev5Var, dzVar, 1);
        this.s = dwVar;
        iz izVar = new iz(context);
        this.h = izVar;
        izVar.setResizeMode(0);
        TextureView textureView = new TextureView(context);
        this.n = textureView;
        textureView.setOpaque(false);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f = frameLayout;
        izVar.addView(textureView, eff.e(-1, -2, 1));
        frameLayout.addView(izVar, eff.e(-1, -1, 17));
        addView(frameLayout, eff.c(-2.0f, -1));
        addView(dwVar, eff.c(-2.0f, -1));
    }

    private int getIconForCurrentState() {
        int i = this.M;
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 8;
        }
        if (i == 3) {
            return 0;
        }
        return 4;
    }

    @Override
    public final void G(boolean z) {
        e(false);
    }

    @Override
    public final void S(String str) {
        this.r.n(true, 1.0f);
        if (this.T) {
            this.M = 2;
            a();
            return;
        }
        e(true);
    }

    public final void a() {
        int i = ((o) this.a).b0;
        int i2 = this.M;
        ImageReceiver imageReceiver = this.e;
        RadialProgress2 radialProgress2 = this.r;
        if (i2 == 0) {
            this.W = false;
            radialProgress2.n(false, 0.0f);
            boolean z = this.T;
            dz dzVar = this.b;
            if (z) {
                imageReceiver.Y(tz5.b(this.S), null, tz5.c(mk4.y(this.S.thumbs, 40, false, null, false), this.S), "80_80_b", null, this.S.size, null, dzVar.I, 1);
            } else {
                mk4.I(i).a0(this.S, dzVar.I, 1, 1);
            }
            this.M = 1;
            radialProgress2.setIcon(getIconForCurrentState(), true, true);
            invalidate();
        } else if (i2 == 1) {
            this.W = true;
            if (this.T) {
                imageReceiver.c();
            } else {
                mk4.I(i).g(this.S);
            }
            this.M = 0;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (i2 == 2) {
            imageReceiver.x0 = true;
            imageReceiver.v0(false);
            this.M = -1;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
        }
    }

    public final void b(TL_iv.pageBlockVideo pageblockvideo, xx xxVar, boolean z, boolean z2) {
        boolean z3;
        ev5 ev5Var;
        VideoPlayerHolderBase videoPlayerHolderBase;
        TL_iv.pageBlockVideo pageblockvideo2 = this.P;
        if (pageblockvideo2 != null && (videoPlayerHolderBase = (ev5Var = this.a).x) != null && ev5Var.y == this) {
            jv6 jv6Var = ev5Var.H;
            long j = pageblockvideo2.video_id;
            xx a = xx.a(videoPlayerHolderBase, this);
            this.Q = a;
            jv6Var.k(j, a);
        }
        this.P = pageblockvideo;
        this.Q = xxVar;
        TLRPC.Document document = null;
        this.R = null;
        this.U = z;
        dz dzVar = this.b;
        if (dzVar != null) {
            document = cz.a(dzVar.I, pageblockvideo.video_id);
            this.S = document;
        } else {
            this.S = null;
        }
        if (!qh7.W4(document) && !qh7.E3(this.S, false)) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.T = z3;
        this.x = z2;
        this.s.setVisibility(4);
        e(false);
        requestLayout();
    }

    public final void c(xx xxVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        xx xxVar2 = this.Q;
        if (xxVar2 != null && (bitmap2 = xxVar.b) != null && (bitmap3 = xxVar2.b) != null && bitmap2 != bitmap3) {
            bitmap3.recycle();
            xxVar2 = this.Q;
            xxVar2.b = null;
        }
        if (xxVar2 != null && xxVar.b == null && (bitmap = xxVar2.b) != null) {
            xxVar.a = xxVar2.a;
            xxVar.b = bitmap;
        }
        this.Q = xxVar;
    }

    public final void d() {
        VideoPlayerHolderBase videoPlayerHolderBase;
        int visibility = getVisibility();
        ImageReceiver imageReceiver = this.e;
        if (visibility == 0 && isAttachedToWindow()) {
            if (!this.b0) {
                this.b0 = true;
                imageReceiver.H();
                e(false);
            }
        } else if (!this.b0) {
        } else {
            this.b0 = false;
            TL_iv.pageBlockVideo pageblockvideo = this.P;
            ev5 ev5Var = this.a;
            if (pageblockvideo != null && (videoPlayerHolderBase = ev5Var.x) != null && ev5Var.y == this) {
                jv6 jv6Var = ev5Var.H;
                long j = pageblockvideo.video_id;
                xx a = xx.a(videoPlayerHolderBase, this);
                c(a);
                jv6Var.k(j, a);
            }
            imageReceiver.J();
            gx3.q(((o) ev5Var).b0).v(this);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean z) {
        boolean z2;
        int i = ((o) this.a).b0;
        String t = mk4.t(null, this.S);
        mk4.I(i);
        File L = mk4.L(this.S);
        mk4.I(i);
        boolean z3 = true;
        File M = mk4.M(this.S, null, true, true);
        if (!L.exists() && !M.exists()) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean isEmpty = TextUtils.isEmpty(t);
        RadialProgress2 radialProgress2 = this.r;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z2) {
            gx3.q(i).v(this);
            if (!this.T) {
                this.M = 3;
            } else {
                this.M = -1;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            gx3.q(i).a(t, null, this);
            xx xxVar = this.Q;
            float f = 0.0f;
            if (xxVar != null && xxVar.b != null) {
                this.M = -1;
            } else {
                if (!mk4.I(i).V(t)) {
                    if (!this.W && this.V && this.T) {
                        this.M = 1;
                    } else {
                        this.M = 0;
                    }
                } else {
                    this.M = 1;
                    Float s = sz5.z().s(t);
                    if (s != null) {
                        f = s.floatValue();
                    }
                }
                radialProgress2.setIcon(getIconForCurrentState(), z3, z);
                radialProgress2.n(false, f);
            }
            z3 = false;
            radialProgress2.setIcon(getIconForCurrentState(), z3, z);
            radialProgress2.n(false, f);
        }
        invalidate();
    }

    @Override
    public final void g(ArrayList arrayList) {
        ay ayVar = this.c;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            arrayList.add(ayVar2);
        }
    }

    public View getChannelCell() {
        return this.s;
    }

    public TL_iv.pageBlockVideo getCurrentBlock() {
        return this.P;
    }

    public ImageReceiver getImageView() {
        return this.e;
    }

    @Override
    public int getObserverTag() {
        return this.O;
    }

    public TextureView getTextureView() {
        return this.n;
    }

    @Override
    public final void i(long j, long j2) {
        this.r.n(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.M != 1) {
            e(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.k(this);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            ayVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.h(this);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            ayVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.P != null) {
            ImageReceiver imageReceiver = this.e;
            if (!imageReceiver.A() || imageReceiver.l1 != 1.0f) {
                canvas.drawRect(imageReceiver.T0, o.t1);
            }
            imageReceiver.g(canvas);
            ay ayVar = this.c;
            ev5 ev5Var = this.a;
            int i = 0;
            if (ayVar != null) {
                canvas.save();
                canvas.translate(this.y, this.H);
                o.s(ev5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.y, this.H + this.I);
                o.s(ev5Var, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
            o.r(canvas, ev5Var, this.P, getMeasuredHeight());
            super.onDraw(canvas);
            if (imageReceiver.U0) {
                this.r.draw(canvas);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(uo6.M0(2131753886, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override
    public final void onMeasure(int r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        d();
    }

    @Override
    public final void n(long j, long j2) {
    }
}
