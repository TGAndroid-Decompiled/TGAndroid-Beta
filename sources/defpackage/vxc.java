package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class vxc extends Drawable implements zn, q00, r28 {
    public final gd5 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final rn h;
    public final uxc n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    public vxc(TLRPC.VideoSize videoSize, boolean z, int i) {
        int i2;
        int i3;
        int i4;
        gd5 gd5Var = new gd5();
        this.a = gd5Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = yuc.w0;
        this.b = i;
        this.d = z;
        int p = mr2.p(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i2 = mr2.p(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i2 = 0;
        }
        if (videoSize.background_colors.size() > 2) {
            i3 = mr2.p(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i3 = 0;
        }
        gd5Var.d(p, i2, i3, videoSize.background_colors.size() > 3 ? mr2.p(videoSize.background_colors.get(3).intValue(), 255) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = (TLRPC.TL_videoSizeEmojiMarkup) videoSize;
            if (i == 1 && z) {
                i4 = 7;
            } else if (i == 2) {
                i4 = 15;
            } else {
                i4 = 8;
            }
            rn rnVar = new rn(i4, yuc.w0, tL_videoSizeEmojiMarkup.emoji_id);
            this.h = rnVar;
            rnVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            uxc uxcVar = new uxc(this);
            this.n = uxcVar;
            uxcVar.N0 = true;
            if (i == 1) {
                uxcVar.M(2);
            }
            d();
        }
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            rn rnVar = this.h;
            if (rnVar != null) {
                rnVar.n(this);
            }
            uxc uxcVar = this.n;
            if (uxcVar != null) {
                uxcVar.J();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.J();
            }
        }
        if (this.x != null) {
            v28.f(this.s).n(this, v28.D0);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.a1[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                rn rnVar = this.h;
                if (rnVar != null) {
                    rnVar.a(this);
                }
                uxc uxcVar = this.n;
                if (uxcVar != null) {
                    uxcVar.H();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.H();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                v28.f(this.s).b(this, v28.D0);
            }
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vxc.d():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.D0 && !this.w) {
            d();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        ImageReceiver imageReceiver;
        gd5 gd5Var = this.a;
        gd5Var.b(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
        Paint paint = gd5Var.c;
        if (this.e != null) {
            this.c = imageReceiver.a1[0];
        }
        float f = this.c;
        if (f == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(gd5Var.h, f, f, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        rn rnVar = this.h;
        if (rnVar != null) {
            in inVar = rnVar.k;
            if (inVar != null) {
                inVar.p0((int) ((width << 1) * 0.13f));
            }
            rnVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            rnVar.draw(canvas);
        }
        uxc uxcVar = this.n;
        if (uxcVar != null) {
            float f2 = width << 1;
            uxcVar.p0((int) (0.13f * f2));
            uxcVar.h0(centerX - width, centerY - width, f2, f2);
            uxcVar.g(canvas);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this != obj) {
            if (obj != null && vxc.class == obj.getClass()) {
                vxc vxcVar = (vxc) obj;
                rn rnVar = vxcVar.h;
                if (this.b == vxcVar.b) {
                    gd5 gd5Var = this.a;
                    int i = gd5Var.d;
                    gd5 gd5Var2 = vxcVar.a;
                    if (i == gd5Var2.d && gd5Var.e == gd5Var2.e && gd5Var.f == gd5Var2.f && gd5Var.g == gd5Var2.g) {
                        rn rnVar2 = this.h;
                        if (rnVar2 != null && rnVar != null) {
                            if (rnVar2.h() == rnVar.h()) {
                                return true;
                            }
                            return false;
                        }
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
                        if (tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = vxcVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void invalidate() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    @Override
    public final void setAlpha(int i) {
        this.a.c.setAlpha(i);
        rn rnVar = this.h;
        if (rnVar != null) {
            rnVar.setAlpha(i);
        }
    }

    @Override
    public final void a(yi9 yi9Var) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
