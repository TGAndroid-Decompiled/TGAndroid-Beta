package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class w8b extends p54 {
    public final TLRPC.Document s0;
    public final Object t0;
    public final int u0;
    public boolean v0;
    public final lm w0;
    public final pra x0;
    public final g56 y0;
    public final ImageReceiver z0;

    public w8b(Context context, PointF pointF, float f, float f2, pra praVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.u0 = -1;
        this.v0 = false;
        this.z0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.s0 = document;
        this.x0 = praVar;
        this.t0 = obj;
        int i = 0;
        while (true) {
            if (i >= document.attributes.size()) {
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                TLRPC.TL_maskCoords tL_maskCoords = documentAttribute.mask_coords;
                if (tL_maskCoords != null) {
                    this.u0 = tL_maskCoords.n;
                }
            } else {
                i++;
            }
        }
        g56 g56Var = new g56(this, context);
        this.y0 = g56Var;
        addView(g56Var, uxe.c(-1.0f, -1));
        this.w0 = new lm(g56Var, 0L, 500L, q53.h);
        ImageReceiver imageReceiver = this.z0;
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(g56Var);
        this.z0.b0(jq5.b(document), null, jq5.c(vd4.x(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.z0.h1 = new cla(this, (byte) 15);
        k();
    }

    @Override
    public final o54 a() {
        i89 i89Var = new i89(this, getContext(), (byte) 2);
        i89Var.r = new RectF();
        return i89Var;
    }

    public int getAnchor() {
        return this.u0;
    }

    public pra getBaseSize() {
        return this.x0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.z0;
        r69 y = imageReceiver.y();
        if (y != null) {
            return y.m();
        }
        km m = imageReceiver.m();
        if (m != null) {
            return m.d[4];
        }
        return 0L;
    }

    public Object getParentObject() {
        return this.t0;
    }

    @Override
    public qa9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new qa9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.s0;
    }

    @Override
    public final void k() {
        pra praVar = this.x0;
        setX(getPositionX() - (praVar.a / 2.0f));
        setY(getPositionY() - (praVar.b / 2.0f));
        m();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.z0.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.z0.K();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        pra praVar = this.x0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) praVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) praVar.b, 1073741824));
    }

    public final void r(boolean z) {
        boolean z2 = !this.v0;
        this.v0 = z2;
        if (!z) {
            this.w0.f(z2, true);
        }
        this.y0.invalidate();
    }

    public void q(r69 r69Var) {
    }

    public w8b(Context context, w8b w8bVar, PointF pointF) {
        this(context, pointF, w8bVar.getRotation(), w8bVar.getScale(), w8bVar.x0, w8bVar.s0, w8bVar.t0);
        if (w8bVar.v0) {
            r(false);
        }
    }
}
