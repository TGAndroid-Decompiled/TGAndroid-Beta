package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class ym9 extends xm9 {
    public final TL_iv.pageBlockPhoto r0;
    public final TLRPC.Photo s0;
    public final TLRPC.PhotoSize t0;
    public final TLRPC.TL_photoStrippedSize u0;

    public ym9(pn9 pn9Var, Rect rect, int i, TL_iv.pageBlockPhoto pageblockphoto, boolean z) {
        super(pn9Var, rect, i, z);
        int i2;
        int i3;
        this.r0 = pageblockphoto;
        TLRPC.Photo u = pn9Var.u(pageblockphoto.photo_id);
        this.s0 = u;
        TLRPC.PhotoSize photoSize = null;
        if (u != null) {
            photoSize = tc4.x(u.sizes, gl.Z0(false), false, null, false);
            this.t0 = photoSize;
            this.u0 = tc4.R(u.sizes);
        } else {
            this.t0 = null;
            this.u0 = null;
        }
        if (photoSize != null) {
            i2 = photoSize.w;
            i3 = photoSize.h;
        } else {
            i2 = 100;
            i3 = 100;
        }
        int i4 = this.c;
        int max = (int) ((i4 / Math.max(1, i2)) * i3);
        Point point = gl.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i4 = (int) ((max2 / Math.max(1, i3)) * i2);
            max = max2;
        }
        this.c0 = i4;
        this.d0 = max;
        l0();
    }

    @Override
    public final void i0(boolean z) {
        TLRPC.PhotoSize photoSize;
        io5 io5Var;
        TLRPC.Photo photo = this.s0;
        if (photo != null && (photoSize = this.t0) != null) {
            TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.u0;
            if (tL_photoStrippedSize != null) {
                io5Var = io5.i(tL_photoStrippedSize, photo);
            } else {
                io5Var = null;
            }
            io5 io5Var2 = io5Var;
            pn9 pn9Var = this.a;
            ImageReceiver imageReceiver = this.Y;
            if (z) {
                imageReceiver.Y(null, null, io5.i(photoSize, photo), null, io5Var2, "b1", null, photoSize.size, null, pn9Var.b, 1);
            } else {
                imageReceiver.Y(null, null, null, null, io5Var2, "b1", null, photoSize.size, null, pn9Var.b, 1);
            }
        }
    }

    @Override
    public final boolean k0() {
        TLRPC.PhotoSize photoSize = this.t0;
        if (photoSize != null) {
            pn9 pn9Var = this.a;
            tc4.H(pn9Var.a);
            File K = tc4.K(photoSize, null, true, true);
            tc4.H(pn9Var.a);
            File K2 = tc4.K(photoSize, null, false, true);
            if (!K.exists() && (K2 == null || !K2.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final TL_iv.PageBlock m0() {
        return this.r0;
    }

    @Override
    public final String n0() {
        return tc4.s(null, this.t0);
    }

    @Override
    public final boolean q0() {
        TL_iv.pageBlockPhoto pageblockphoto = this.r0;
        if (pageblockphoto != null && pageblockphoto.spoiler) {
            return true;
        }
        return false;
    }
}
