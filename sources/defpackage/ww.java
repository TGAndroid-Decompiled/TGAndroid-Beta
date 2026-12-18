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
public final class ww extends FrameLayout implements zv3, j4c {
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
    public xw Q;
    public TL_iv.PageBlock R;
    public TLRPC.Document S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final bu5 a;
    public mg7 a0;
    public final dy b;
    public boolean b0;
    public ax c;
    public ax d;
    public final ImageReceiver e;
    public final FrameLayout f;
    public final iy h;
    public final TextureView n;
    public final RadialProgress2 r;
    public final dv s;
    public final byte w;
    public boolean x;
    public int y;

    public ww(Context context, bu5 bu5Var, dy dyVar, int i) {
        super(context);
        this.a = bu5Var;
        this.b = dyVar;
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
        this.O = bw3.q(((o) bu5Var).b0).k();
        dv dvVar = new dv(context, bu5Var, dyVar, 1);
        this.s = dvVar;
        iy iyVar = new iy(context);
        this.h = iyVar;
        iyVar.setResizeMode(0);
        TextureView textureView = new TextureView(context);
        this.n = textureView;
        textureView.setOpaque(false);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f = frameLayout;
        iyVar.addView(textureView, zdf.e(-1, -2, 1));
        frameLayout.addView(iyVar, zdf.e(-1, -1, 17));
        addView(frameLayout, zdf.c(-2.0f, -1));
        addView(dvVar, zdf.c(-2.0f, -1));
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
    public final void F(boolean z) {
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
            dy dyVar = this.b;
            if (z) {
                imageReceiver.Y(qy5.b(this.S), null, qy5.c(kj4.x(this.S.thumbs, 40, false, null, false), this.S), "80_80_b", null, this.S.size, null, dyVar.I, 1);
            } else {
                kj4.H(i).Z(this.S, dyVar.I, 1, 1);
            }
            this.M = 1;
            radialProgress2.setIcon(getIconForCurrentState(), true, true);
            invalidate();
        } else if (i2 == 1) {
            this.W = true;
            if (this.T) {
                imageReceiver.c();
            } else {
                kj4.H(i).g(this.S);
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

    public final void b(TL_iv.pageBlockVideo pageblockvideo, xw xwVar, boolean z, boolean z2) {
        boolean z3;
        bu5 bu5Var;
        VideoPlayerHolderBase videoPlayerHolderBase;
        TL_iv.pageBlockVideo pageblockvideo2 = this.P;
        if (pageblockvideo2 != null && (videoPlayerHolderBase = (bu5Var = this.a).x) != null && bu5Var.y == this) {
            cu6 cu6Var = bu5Var.H;
            long j = pageblockvideo2.video_id;
            xw a = xw.a(videoPlayerHolderBase, this);
            this.Q = a;
            cu6Var.k(j, a);
        }
        this.P = pageblockvideo;
        this.Q = xwVar;
        TLRPC.Document document = null;
        this.R = null;
        this.U = z;
        dy dyVar = this.b;
        if (dyVar != null) {
            document = cy.a(dyVar.I, pageblockvideo.video_id);
            this.S = document;
        } else {
            this.S = null;
        }
        if (!ug7.P4(document) && !ug7.x3(this.S, false)) {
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

    public final void c(xw xwVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        xw xwVar2 = this.Q;
        if (xwVar2 != null && (bitmap2 = xwVar.b) != null && (bitmap3 = xwVar2.b) != null && bitmap2 != bitmap3) {
            bitmap3.recycle();
            xwVar2 = this.Q;
            xwVar2.b = null;
        }
        if (xwVar2 != null && xwVar.b == null && (bitmap = xwVar2.b) != null) {
            xwVar.a = xwVar2.a;
            xwVar.b = bitmap;
        }
        this.Q = xwVar;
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
            bu5 bu5Var = this.a;
            if (pageblockvideo != null && (videoPlayerHolderBase = bu5Var.x) != null && bu5Var.y == this) {
                cu6 cu6Var = bu5Var.H;
                long j = pageblockvideo.video_id;
                xw a = xw.a(videoPlayerHolderBase, this);
                c(a);
                cu6Var.k(j, a);
            }
            imageReceiver.J();
            bw3.q(((o) bu5Var).b0).v(this);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean z) {
        boolean z2;
        int i = ((o) this.a).b0;
        String s = kj4.s(null, this.S);
        kj4.H(i);
        File K = kj4.K(this.S);
        kj4.H(i);
        boolean z3 = true;
        File L = kj4.L(this.S, null, true, true);
        if (!K.exists() && !L.exists()) {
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
            bw3.q(i).v(this);
            if (!this.T) {
                this.M = 3;
            } else {
                this.M = -1;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            bw3.q(i).a(s, null, this);
            xw xwVar = this.Q;
            float f = 0.0f;
            if (xwVar != null && xwVar.b != null) {
                this.M = -1;
            } else {
                if (!kj4.H(i).U(s)) {
                    if (!this.W && this.V && this.T) {
                        this.M = 1;
                    } else {
                        this.M = 0;
                    }
                } else {
                    this.M = 1;
                    Float s2 = py5.z().s(s);
                    if (s2 != null) {
                        f = s2.floatValue();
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
    public final void j(ArrayList arrayList) {
        ax axVar = this.c;
        if (axVar != null) {
            arrayList.add(axVar);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            arrayList.add(axVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.k(this);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            axVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.h(this);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            axVar2.h(this);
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
            ax axVar = this.c;
            bu5 bu5Var = this.a;
            int i = 0;
            if (axVar != null) {
                canvas.save();
                canvas.translate(this.y, this.H);
                o.s(bu5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.y, this.H + this.I);
                o.s(bu5Var, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
            o.r(canvas, bu5Var, this.P, getMeasuredHeight());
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
        StringBuilder sb = new StringBuilder(on6.M0(2131753918, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override
    public final void onMeasure(int r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ww.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ww.onTouchEvent(android.view.MotionEvent):boolean");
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
