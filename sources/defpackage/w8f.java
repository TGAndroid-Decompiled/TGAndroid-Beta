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
public final class w8f extends Drawable implements kn, zz, uv7 {
    public final a95 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final cn h;
    public final v8f n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    public w8f(TLRPC.VideoSize videoSize, boolean z, int i) {
        int i2;
        int i3;
        int i4;
        a95 a95Var = new a95();
        this.a = a95Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = b6f.w0;
        this.b = i;
        this.d = z;
        int p = ro2.p(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i2 = ro2.p(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i2 = 0;
        }
        if (videoSize.background_colors.size() > 2) {
            i3 = ro2.p(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i3 = 0;
        }
        a95Var.d(p, i2, i3, videoSize.background_colors.size() > 3 ? ro2.p(videoSize.background_colors.get(3).intValue(), 255) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = (TLRPC.TL_videoSizeEmojiMarkup) videoSize;
            if (i == 1 && z) {
                i4 = 7;
            } else if (i == 2) {
                i4 = 15;
            } else {
                i4 = 8;
            }
            cn cnVar = new cn(i4, b6f.w0, tL_videoSizeEmojiMarkup.emoji_id);
            this.h = cnVar;
            cnVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            v8f v8fVar = new v8f(this);
            this.n = v8fVar;
            v8fVar.N0 = true;
            if (i == 1) {
                v8fVar.M(2);
            }
            d();
        }
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            cn cnVar = this.h;
            if (cnVar != null) {
                cnVar.n(this);
            }
            v8f v8fVar = this.n;
            if (v8fVar != null) {
                v8fVar.J();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.J();
            }
        }
        if (this.x != null) {
            yv7.f(this.s).n(this, yv7.D0);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.a1[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                cn cnVar = this.h;
                if (cnVar != null) {
                    cnVar.a(this);
                }
                v8f v8fVar = this.n;
                if (v8fVar != null) {
                    v8fVar.H();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.H();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                yv7.f(this.s).b(this, yv7.D0);
            }
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w8f.d():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.D0 && !this.w) {
            d();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        ImageReceiver imageReceiver;
        a95 a95Var = this.a;
        a95Var.b(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
        Paint paint = a95Var.c;
        if (this.e != null) {
            this.c = imageReceiver.a1[0];
        }
        float f = this.c;
        if (f == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(a95Var.h, f, f, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        cn cnVar = this.h;
        if (cnVar != null) {
            tm tmVar = cnVar.k;
            if (tmVar != null) {
                tmVar.o0((int) ((width << 1) * 0.13f));
            }
            cnVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            cnVar.draw(canvas);
        }
        v8f v8fVar = this.n;
        if (v8fVar != null) {
            float f2 = width << 1;
            v8fVar.o0((int) (0.13f * f2));
            v8fVar.g0(centerX - width, centerY - width, f2, f2);
            v8fVar.g(canvas);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this != obj) {
            if (obj != null && w8f.class == obj.getClass()) {
                w8f w8fVar = (w8f) obj;
                cn cnVar = w8fVar.h;
                if (this.b == w8fVar.b) {
                    a95 a95Var = this.a;
                    int i = a95Var.d;
                    a95 a95Var2 = w8fVar.a;
                    if (i == a95Var2.d && a95Var.e == a95Var2.e && a95Var.f == a95Var2.f && a95Var.g == a95Var2.g) {
                        cn cnVar2 = this.h;
                        if (cnVar2 != null && cnVar != null) {
                            if (cnVar2.h() == cnVar.h()) {
                                return true;
                            }
                            return false;
                        }
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
                        if (tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = w8fVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id) {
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
        cn cnVar = this.h;
        if (cnVar != null) {
            cnVar.setAlpha(i);
        }
    }

    @Override
    public final void a(sa9 sa9Var) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
