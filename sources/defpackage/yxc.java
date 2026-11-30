package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBox;
public final class yxc extends FrameLayout implements hqb {
    public final mb0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final zxc s;

    public yxc(zxc zxcVar, Context context) {
        super(context);
        this.s = zxcVar;
        setWillNotDraw(false);
        mb0 mb0Var = new mb0((byte) 11, context, this);
        this.a = mb0Var;
        addView(mb0Var, que.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231278);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, que.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(pqb.L0(false));
        addView(view, que.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, 2131232695);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(pqb.w0(null, pqb.i7, false), pqb.w0(null, pqb.k7, false));
        addView(checkBox, que.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        boolean z;
        int V0;
        long j;
        long j2;
        int V02;
        de0 de0Var;
        this.h = obj;
        de0 de0Var2 = this.a;
        int i = 0;
        de0Var2.setVisibility(0);
        this.b.setVisibility(4);
        TLRPC.PhotoSize photoSize = null;
        de0Var2.setBackgroundDrawable(null);
        de0Var2.getImageReceiver().p1 = null;
        de0Var2.getImageReceiver().setAlpha(1.0f);
        de0Var2.getImageReceiver().P(null);
        de0Var2.getImageReceiver().W(null);
        if (obj == obj2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize x = tc4.x(tL_wallPaper.document.thumbs, gl.M(100.0f), false, null, false);
            TLRPC.PhotoSize x2 = tc4.x(tL_wallPaper.document.thumbs, gl.M(180.0f), false, null, false);
            if (x2 != x) {
                photoSize = x2;
            }
            if (photoSize != null) {
                j2 = photoSize.size;
            } else {
                j2 = tL_wallPaper.document.size;
            }
            if (tL_wallPaper.pattern) {
                TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
                if (wallPaperSettings.third_background_color != 0) {
                    TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                    pi7 pi7Var = new pi7(wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, true, false);
                    if (tL_wallPaper.settings.intensity < 0 && pqb.I.o()) {
                        de0Var2.getImageReceiver().W(pi7Var.k);
                    } else {
                        de0Var2.setBackground(pi7Var);
                        if (Build.VERSION.SDK_INT >= 29) {
                            de0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                        }
                    }
                    TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                    V02 = pi7.g(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
                } else {
                    de0Var2.setBackgroundColor(pqb.Y0(wallPaperSettings.background_color));
                    V02 = gl.V0(tL_wallPaper.settings.background_color, false);
                }
                if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                    de0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(gl.V0(V02, false), PorterDuff.Mode.SRC_IN);
                }
                TLRPC.Document document = tL_wallPaper.document;
                long j3 = j2;
                if (photoSize != null) {
                    io5 c = io5.c(photoSize, document);
                    io5 c2 = io5.c(x, tL_wallPaper.document);
                    de0Var = de0Var2;
                    de0Var.h(1, j3, c, c2, tL_wallPaper, "180_180", null, "jpg");
                } else {
                    io5 c3 = io5.c(x, document);
                    de0Var = de0Var2;
                    de0Var.h(1, j3, c3, null, tL_wallPaper, "180_180", null, "jpg");
                }
                de0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
                return;
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            if (photoSize != null) {
                de0Var2.h(1, j2, io5.c(photoSize, document2), io5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                return;
            }
            de0Var2.h(1, j2, io5.b(document2), io5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
        } else if (obj instanceof uyc) {
            uyc uycVar = (uyc) obj;
            int i2 = uycVar.d;
            int i3 = uycVar.c;
            int i4 = uycVar.b;
            if (uycVar.g == null && !"d".equals(uycVar.a)) {
                de0Var2.setImageBitmap(null);
                if (uycVar.j) {
                    de0Var2.setBackground(new pi7(uycVar.b, uycVar.c, uycVar.d, uycVar.e, true, false));
                    return;
                } else if (i3 != 0) {
                    de0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i4 | (-16777216), i3 | (-16777216)}));
                    return;
                } else {
                    de0Var2.setBackgroundColor(i4 | (-16777216));
                    return;
                }
            }
            if (i2 != 0) {
                pi7 pi7Var2 = new pi7(uycVar.b, uycVar.c, uycVar.d, uycVar.e, true, false);
                if (uycVar.h >= 0.0f) {
                    de0Var2.setBackground(new pi7(uycVar.b, uycVar.c, uycVar.d, uycVar.e, true, false));
                    if (Build.VERSION.SDK_INT >= 29) {
                        de0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    de0Var2.getImageReceiver().W(pi7Var2.k);
                }
                V0 = pi7.g(i4, i3, i2, uycVar.e);
            } else {
                de0Var2.setBackground(new pi7(uycVar.b, uycVar.c, 0, 0, true, false));
                V0 = gl.V0(i4, false);
            }
            int i5 = V0;
            if ("d".equals(uycVar.a)) {
                Bitmap bitmap = uycVar.l;
                if (bitmap == null) {
                    bitmap = xib.d(2131623998, 100, 180, -16777216);
                    uycVar.l = bitmap;
                }
                de0Var2.setImageBitmap(bitmap);
                de0Var2.getImageReceiver().setAlpha(Math.abs(uycVar.h));
                return;
            }
            TLRPC.PhotoSize x3 = tc4.x(uycVar.g.document.thumbs, 100, false, null, false);
            if (x3 != null) {
                j = x3.size;
            } else {
                j = uycVar.g.document.size;
            }
            de0Var2.h(1, j, io5.c(x3, uycVar.g.document), null, uycVar.g, "180_180", null, "jpg");
            de0Var2.getImageReceiver().setAlpha(Math.abs(uycVar.h));
            if (Build.VERSION.SDK_INT >= 29 && i2 != 0) {
                return;
            }
            de0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(gl.V0(i5, false), PorterDuff.Mode.SRC_IN);
        } else if (obj instanceof vyc) {
            vyc vycVar = (vyc) obj;
            File file = vycVar.e;
            if (file != null) {
                de0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = vycVar.d;
            if (file2 != null) {
                de0Var2.p(file2.getAbsolutePath(), "180_180", null);
            } else if ("t".equals(vycVar.a)) {
                de0Var2.setImageDrawable(pqb.X0(true));
            } else {
                de0Var2.setImageResource(vycVar.c);
            }
        } else if (obj instanceof vp6) {
            vp6 vp6Var = (vp6) obj;
            TLRPC.Photo photo = vp6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x4 = tc4.x(photo.sizes, gl.M(100.0f), false, null, false);
                TLRPC.PhotoSize x5 = tc4.x(vp6Var.K.sizes, gl.M(180.0f), false, null, false);
                if (x5 != x4) {
                    photoSize = x5;
                }
                if (photoSize != null) {
                    i = photoSize.size;
                }
                de0Var2.h(1, i, io5.i(photoSize, vp6Var.K), io5.i(x4, vp6Var.K), vp6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            de0Var2.p(vp6Var.D, "180_180", null);
        } else {
            this.e = false;
        }
    }

    @Override
    public final void clearAnimation() {
        super.clearAnimation();
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f = null;
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        zxc zxcVar = this.s;
        if (!zxcVar.b || !this.c.y) {
            mb0 mb0Var = this.a;
            if (mb0Var.getImageReceiver().B() && mb0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), zxcVar.s);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = pqb.w0(null, pqb.i7, false);
            int w02 = pqb.w0(null, pqb.k7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (w0 != this.n || w02 != this.r)) {
                this.n = w0;
                this.r = w02;
                checkBox.c(w0, w02);
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
