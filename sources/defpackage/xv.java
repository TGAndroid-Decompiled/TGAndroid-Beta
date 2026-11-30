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
public final class xv extends FrameLayout implements tq3, pob {
    public static final int W = 0;
    public int E;
    public int F;
    public int G;
    public int H;
    public boolean I;
    public int J;
    public boolean K;
    public final int L;
    public TL_iv.pageBlockVideo M;
    public yv N;
    public TL_iv.PageBlock O;
    public TLRPC.Document P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public q57 U;
    public boolean V;
    public final wj5 a;
    public final dx b;
    public bw c;
    public bw d;
    public final ImageReceiver e;
    public final FrameLayout f;
    public final ix h;
    public final TextureView n;
    public final RadialProgress2 r;
    public final eu s;
    public final byte w;
    public boolean x;
    public int y;

    public xv(Context context, wj5 wj5Var, dx dxVar, int i) {
        super(context);
        this.a = wj5Var;
        this.b = dxVar;
        setWillNotDraw(false);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.e = imageReceiver;
        imageReceiver.G0 = true;
        imageReceiver.H0 = true;
        this.w = i;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.r = radialProgress2;
        radialProgress2.d = -1;
        radialProgress2.setColors(1711276032, 2130706432, -1, -2500135);
        this.L = vq3.q(((o) wj5Var).Y).k();
        eu euVar = new eu(context, wj5Var, dxVar, 1);
        this.s = euVar;
        ix ixVar = new ix(context);
        this.h = ixVar;
        ixVar.setResizeMode(0);
        TextureView textureView = new TextureView(context);
        this.n = textureView;
        textureView.setOpaque(false);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f = frameLayout;
        ixVar.addView(textureView, que.e(-1, -2, 1));
        frameLayout.addView(ixVar, que.e(-1, -1, 17));
        addView(frameLayout, que.c(-2.0f, -1));
        addView(euVar, que.c(-2.0f, -1));
    }

    private int getIconForCurrentState() {
        int i = this.J;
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
    public final void B(boolean z) {
        e(false);
    }

    @Override
    public final void M(String str) {
        this.r.o(true, 1.0f);
        if (this.Q) {
            this.J = 2;
            a();
            return;
        }
        e(true);
    }

    public final void a() {
        int i = ((o) this.a).Y;
        int i2 = this.J;
        ImageReceiver imageReceiver = this.e;
        RadialProgress2 radialProgress2 = this.r;
        if (i2 == 0) {
            this.T = false;
            radialProgress2.o(false, 0.0f);
            boolean z = this.Q;
            dx dxVar = this.b;
            if (z) {
                imageReceiver.Z(io5.b(this.P), null, io5.c(tc4.x(this.P.thumbs, 40, false, null, false), this.P), "80_80_b", null, this.P.size, null, dxVar.F, 1);
            } else {
                tc4.H(i).Y(this.P, dxVar.F, 1, 1);
            }
            this.J = 1;
            radialProgress2.setIcon(getIconForCurrentState(), true, true);
            invalidate();
        } else if (i2 == 1) {
            this.T = true;
            if (this.Q) {
                imageReceiver.c();
            } else {
                tc4.H(i).g(this.P);
            }
            this.J = 0;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (i2 == 2) {
            imageReceiver.u0 = true;
            imageReceiver.w0(false);
            this.J = -1;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
        }
    }

    public final void b(TL_iv.pageBlockVideo pageblockvideo, yv yvVar, boolean z, boolean z2) {
        boolean z3;
        wj5 wj5Var;
        VideoPlayerHolderBase videoPlayerHolderBase;
        TL_iv.pageBlockVideo pageblockvideo2 = this.M;
        if (pageblockvideo2 != null && (videoPlayerHolderBase = (wj5Var = this.a).x) != null && wj5Var.y == this) {
            ej6 ej6Var = wj5Var.E;
            long j = pageblockvideo2.video_id;
            yv a = yv.a(videoPlayerHolderBase, this);
            this.N = a;
            ej6Var.k(j, a);
        }
        this.M = pageblockvideo;
        this.N = yvVar;
        TLRPC.Document document = null;
        this.O = null;
        this.R = z;
        dx dxVar = this.b;
        if (dxVar != null) {
            document = cx.a(dxVar.F, pageblockvideo.video_id);
            this.P = document;
        } else {
            this.P = null;
        }
        if (!y57.J4(document) && !y57.s3(this.P, false)) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.Q = z3;
        this.x = z2;
        this.s.setVisibility(4);
        e(false);
        requestLayout();
    }

    public final void c(yv yvVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        yv yvVar2 = this.N;
        if (yvVar2 != null && (bitmap2 = yvVar.b) != null && (bitmap3 = yvVar2.b) != null && bitmap2 != bitmap3) {
            bitmap3.recycle();
            yvVar2 = this.N;
            yvVar2.b = null;
        }
        if (yvVar2 != null && yvVar.b == null && (bitmap = yvVar2.b) != null) {
            yvVar.a = yvVar2.a;
            yvVar.b = bitmap;
        }
        this.N = yvVar;
    }

    public final void d() {
        VideoPlayerHolderBase videoPlayerHolderBase;
        int visibility = getVisibility();
        ImageReceiver imageReceiver = this.e;
        if (visibility == 0 && isAttachedToWindow()) {
            if (!this.V) {
                this.V = true;
                imageReceiver.I();
                e(false);
            }
        } else if (!this.V) {
        } else {
            this.V = false;
            TL_iv.pageBlockVideo pageblockvideo = this.M;
            wj5 wj5Var = this.a;
            if (pageblockvideo != null && (videoPlayerHolderBase = wj5Var.x) != null && wj5Var.y == this) {
                ej6 ej6Var = wj5Var.E;
                long j = pageblockvideo.video_id;
                yv a = yv.a(videoPlayerHolderBase, this);
                c(a);
                ej6Var.k(j, a);
            }
            imageReceiver.K();
            vq3.q(((o) wj5Var).Y).v(this);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean z) {
        boolean z2;
        int i = ((o) this.a).Y;
        String s = tc4.s(null, this.P);
        tc4.H(i);
        File J = tc4.J(this.P);
        tc4.H(i);
        boolean z3 = true;
        File K = tc4.K(this.P, null, true, true);
        if (!J.exists() && !K.exists()) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.r;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z2) {
            vq3.q(i).v(this);
            if (!this.Q) {
                this.J = 3;
            } else {
                this.J = -1;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            vq3.q(i).a(s, null, this);
            yv yvVar = this.N;
            float f = 0.0f;
            if (yvVar != null && yvVar.b != null) {
                this.J = -1;
            } else {
                if (!tc4.H(i).T(s)) {
                    if (!this.T && this.S && this.Q) {
                        this.J = 1;
                    } else {
                        this.J = 0;
                    }
                } else {
                    this.J = 1;
                    Float s2 = ho5.z().s(s);
                    if (s2 != null) {
                        f = s2.floatValue();
                    }
                }
                radialProgress2.setIcon(getIconForCurrentState(), z3, z);
                radialProgress2.o(false, f);
            }
            z3 = false;
            radialProgress2.setIcon(getIconForCurrentState(), z3, z);
            radialProgress2.o(false, f);
        }
        invalidate();
    }

    public View getChannelCell() {
        return this.s;
    }

    public TL_iv.pageBlockVideo getCurrentBlock() {
        return this.M;
    }

    public ImageReceiver getImageView() {
        return this.e;
    }

    @Override
    public int getObserverTag() {
        return this.L;
    }

    public TextureView getTextureView() {
        return this.n;
    }

    @Override
    public final void i(long j, long j2) {
        this.r.o(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.J != 1) {
            e(true);
        }
    }

    @Override
    public final void k(ArrayList arrayList) {
        bw bwVar = this.c;
        if (bwVar != null) {
            arrayList.add(bwVar);
        }
        bw bwVar2 = this.d;
        if (bwVar2 != null) {
            arrayList.add(bwVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
        bw bwVar = this.c;
        if (bwVar != null) {
            bwVar.i(this);
        }
        bw bwVar2 = this.d;
        if (bwVar2 != null) {
            bwVar2.i(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        bw bwVar = this.c;
        if (bwVar != null) {
            bwVar.f(this);
        }
        bw bwVar2 = this.d;
        if (bwVar2 != null) {
            bwVar2.f(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.M != null) {
            ImageReceiver imageReceiver = this.e;
            if (!imageReceiver.B() || imageReceiver.i1 != 1.0f) {
                canvas.drawRect(imageReceiver.Q0, o.q1);
            }
            imageReceiver.h(canvas, null);
            bw bwVar = this.c;
            wj5 wj5Var = this.a;
            int i = 0;
            if (bwVar != null) {
                canvas.save();
                canvas.translate(this.y, this.E);
                o.s(wj5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.y, this.E + this.F);
                o.s(wj5Var, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
            o.r(canvas, wj5Var, this.M, getMeasuredHeight());
            super.onDraw(canvas);
            if (imageReceiver.R0) {
                this.r.draw(canvas);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(sc6.M0(2131753918, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override
    public final void onMeasure(int r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xv.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xv.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        d();
    }

    @Override
    public final void l(long j, long j2) {
    }
}
