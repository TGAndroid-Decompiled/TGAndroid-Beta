package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class xbb extends n74 {
    public final uua A0;
    public final j1b B0;
    public final ImageReceiver C0;
    public final TLRPC.Document v0;
    public final Object w0;
    public final int x0;
    public boolean y0;
    public final sn z0;

    public xbb(Context context, PointF pointF, float f, float f2, uua uuaVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.x0 = -1;
        this.y0 = false;
        this.C0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.v0 = document;
        this.A0 = uuaVar;
        this.w0 = obj;
        int i = 0;
        while (true) {
            if (i >= document.attributes.size()) {
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                tac tacVar = documentAttribute.mask_coords;
                if (tacVar != null) {
                    this.x0 = tacVar.n;
                }
            } else {
                i++;
            }
        }
        j1b j1bVar = new j1b(this, context);
        this.B0 = j1bVar;
        addView(j1bVar, nqh.c(-1.0f, -1));
        this.z0 = new sn(j1bVar, 0L, 500L, h63.h);
        ImageReceiver imageReceiver = this.C0;
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.n0(j1bVar);
        this.C0.Z(yt5.b(document), null, yt5.c(og4.y(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.C0.k1 = new saa(this, (byte) 20);
        k();
    }

    @Override
    public final m74 a() {
        gc9 gc9Var = new gc9(this, getContext(), (byte) 2);
        gc9Var.r = new RectF();
        return gc9Var;
    }

    public int getAnchor() {
        return this.x0;
    }

    public uua getBaseSize() {
        return this.A0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.C0;
        pa9 x = imageReceiver.x();
        if (x != null) {
            return x.n();
        }
        rn l = imageReceiver.l();
        if (l != null) {
            return l.d[4];
        }
        return 0L;
    }

    public Object getParentObject() {
        return this.w0;
    }

    @Override
    public ie9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new ie9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.v0;
    }

    @Override
    public final void k() {
        uua uuaVar = this.A0;
        setX(getPositionX() - (uuaVar.a / 2.0f));
        setY(getPositionY() - (uuaVar.b / 2.0f));
        m();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.C0.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.C0.J();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        uua uuaVar = this.A0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) uuaVar.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) uuaVar.b, 1073741824));
    }

    public final void r(boolean z) {
        boolean z2 = !this.y0;
        this.y0 = z2;
        if (!z) {
            this.z0.g(z2, true);
        }
        this.B0.invalidate();
    }

    public void q(pa9 pa9Var) {
    }

    public xbb(Context context, xbb xbbVar, PointF pointF) {
        this(context, pointF, xbbVar.getRotation(), xbbVar.getScale(), xbbVar.A0, xbbVar.v0, xbbVar.w0);
        if (xbbVar.y0) {
            r(false);
        }
    }
}
