package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.o;
public final class yv extends FrameLayout implements ss3, kub {
    public int E;
    public boolean F;
    public int G;
    public boolean H;
    public TLRPC.PhotoSize I;
    public String J;
    public TLRPC.PhotoSize K;
    public String L;
    public TLRPC.Photo M;
    public final int N;
    public TL_iv.pageBlockPhoto O;
    public TLObject P;
    public TL_iv.PageBlock Q;
    public boolean R;
    public u97 S;
    public Drawable T;
    public boolean U;
    public final jo5 a;
    public final zx b;
    public xw c;
    public xw d;
    public final ImageReceiver e;
    public final RadialProgress2 f;
    public final av h;
    public final byte n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public yv(Context context, jo5 jo5Var, zx zxVar, int i) {
        super(context);
        this.a = jo5Var;
        this.b = zxVar;
        setWillNotDraw(false);
        this.e = new ImageReceiver(this);
        av avVar = new av(context, jo5Var, zxVar, 1);
        this.h = avVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.f = radialProgress2;
        radialProgress2.d = -1;
        radialProgress2.setColors(1711276032, 2130706432, -1, -2500135);
        this.N = us3.q(((o) jo5Var).Y).k();
        addView(avVar, b1f.c(-2.0f, -1));
        this.n = i;
    }

    private int getIconForCurrentState() {
        int i = this.G;
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 3;
        }
        return 4;
    }

    @Override
    public final void C(boolean z) {
        b(false);
    }

    @Override
    public final void O(String str) {
        this.f.o(true, 1.0f);
        b(true);
    }

    public final void a(TL_iv.pageBlockPhoto pageblockphoto, TLObject tLObject, boolean z, boolean z2) {
        this.Q = null;
        this.O = pageblockphoto;
        this.P = tLObject;
        this.R = z;
        this.r = z2;
        this.h.setVisibility(4);
        if (!TextUtils.isEmpty(this.O.url)) {
            this.T = getResources().getDrawable(2131232201);
        }
        TL_iv.pageBlockPhoto pageblockphoto2 = this.O;
        if (pageblockphoto2 != null) {
            TLRPC.Photo d = yx.d(pageblockphoto2.photo_id, this.P);
            if (d != null) {
                this.I = gf4.x(d.sizes, am.a1(false), false, null, false);
            } else {
                this.I = null;
            }
        } else {
            this.I = null;
        }
        b(false);
        requestLayout();
    }

    public final void b(boolean z) {
        boolean z2;
        int i = ((o) this.a).Y;
        String s = gf4.s(null, this.I);
        gf4.H(i);
        File L = gf4.L(this.I, null, true, true);
        gf4.H(i);
        File L2 = gf4.L(this.I, null, false, true);
        if (!L.exists() && (L2 == null || !L2.exists())) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.f;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z2) {
            us3.q(i).v(this);
            this.G = -1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            us3.q(i).a(s, null, this);
            float f = 0.0f;
            if (!this.U && !gf4.H(i).U(s)) {
                this.G = 0;
            } else {
                this.G = 1;
                Float s2 = us5.z().s(s);
                if (s2 != null) {
                    f = s2.floatValue();
                }
            }
            radialProgress2.setIcon(getIconForCurrentState(), true, z);
            radialProgress2.o(false, f);
        }
        invalidate();
    }

    public View getChannelCell() {
        return this.h;
    }

    public TL_iv.pageBlockPhoto getCurrentBlock() {
        return this.O;
    }

    public TLObject getCurrentPage() {
        return this.P;
    }

    public ImageReceiver getImageView() {
        return this.e;
    }

    @Override
    public int getObserverTag() {
        return this.N;
    }

    @Override
    public final void h(long j, long j2) {
        this.f.o(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.G != 1) {
            b(true);
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        xw xwVar = this.c;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            arrayList.add(xwVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e.I();
        b(false);
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.k(this);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            xwVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.K();
        us3.q(((o) this.a).Y).v(this);
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.h(this);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            xwVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.O == null) {
            return;
        }
        ImageReceiver imageReceiver = this.e;
        if (imageReceiver.B() && imageReceiver.i1 == 1.0f) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x(), o.q1);
        }
        imageReceiver.h(canvas2, null);
        if (imageReceiver.R0) {
            this.f.draw(canvas2);
        }
        if (!TextUtils.isEmpty(this.O.url) && !(this.M instanceof o6d)) {
            int measuredWidth = getMeasuredWidth() - am.M(35.0f);
            int M = (int) (imageReceiver.M0 + am.M(11.0f));
            this.T.setBounds(measuredWidth, M, am.M(24.0f) + measuredWidth, am.M(24.0f) + M);
            this.T.draw(canvas2);
        }
        xw xwVar = this.c;
        jo5 jo5Var = this.a;
        int i = 0;
        if (xwVar != null) {
            canvas2.save();
            canvas2.translate(this.s, this.w);
            o.s(jo5Var, canvas2, this, 0);
            this.c.d(canvas2, this);
            canvas2.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(this.s, this.w + this.x);
            o.s(jo5Var, canvas2, this, i);
            this.d.d(canvas2, this);
            canvas2.restore();
        }
        o.r(canvas2, jo5Var, this.O, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(jh6.M0(2131753933, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override
    public final void onMeasure(int r30, int r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setParentBlock(TL_iv.PageBlock pageBlock) {
        TL_iv.pageBlockChannel pageblockchannel;
        this.Q = pageBlock;
        zx zxVar = this.b;
        if (zxVar != null && (pageblockchannel = zxVar.G) != null && (pageBlock instanceof TL_iv.pageBlockCover)) {
            av avVar = this.h;
            avVar.setBlock(pageblockchannel);
            avVar.setVisibility(0);
        }
    }

    @Override
    public final void m(long j, long j2) {
    }
}
