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
public final class x3d extends FrameLayout implements bwb {
    public final uc0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final y3d s;

    public x3d(y3d y3dVar, Context context) {
        super(context);
        this.s = y3dVar;
        setWillNotDraw(false);
        uc0 uc0Var = new uc0((byte) 11, context, this);
        this.a = uc0Var;
        addView(uc0Var, b1f.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231278);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, b1f.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(jwb.M0(false));
        addView(view, b1f.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, 2131232702);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(jwb.x0(null, jwb.i7, false), jwb.x0(null, jwb.k7, false));
        addView(checkBox, b1f.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        boolean z;
        int W0;
        long j;
        long j2;
        int W02;
        lf0 lf0Var;
        this.h = obj;
        lf0 lf0Var2 = this.a;
        int i = 0;
        lf0Var2.setVisibility(0);
        this.b.setVisibility(4);
        TLRPC.PhotoSize photoSize = null;
        lf0Var2.setBackgroundDrawable(null);
        lf0Var2.getImageReceiver().p1 = null;
        lf0Var2.getImageReceiver().setAlpha(1.0f);
        lf0Var2.getImageReceiver().P(null);
        lf0Var2.getImageReceiver().W(null);
        if (obj == obj2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize x = gf4.x(tL_wallPaper.document.thumbs, am.M(100.0f), false, null, false);
            TLRPC.PhotoSize x2 = gf4.x(tL_wallPaper.document.thumbs, am.M(180.0f), false, null, false);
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
                    xm7 xm7Var = new xm7(false, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color);
                    if (tL_wallPaper.settings.intensity < 0 && jwb.I.o()) {
                        lf0Var2.getImageReceiver().W(xm7Var.h);
                    } else {
                        lf0Var2.setBackground(xm7Var);
                        if (Build.VERSION.SDK_INT >= 29) {
                            lf0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                        }
                    }
                    TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                    W02 = xm7.f(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
                } else {
                    lf0Var2.setBackgroundColor(jwb.Z0(wallPaperSettings.background_color));
                    W02 = am.W0(tL_wallPaper.settings.background_color, false);
                }
                if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                    lf0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(am.W0(W02, false), PorterDuff.Mode.SRC_IN);
                }
                TLRPC.Document document = tL_wallPaper.document;
                long j3 = j2;
                if (photoSize != null) {
                    vs5 c = vs5.c(photoSize, document);
                    vs5 c2 = vs5.c(x, tL_wallPaper.document);
                    lf0Var = lf0Var2;
                    lf0Var.i(1, j3, c, c2, tL_wallPaper, "180_180", null, "jpg");
                } else {
                    vs5 c3 = vs5.c(x, document);
                    lf0Var = lf0Var2;
                    lf0Var.i(1, j3, c3, null, tL_wallPaper, "180_180", null, "jpg");
                }
                lf0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
                return;
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            if (photoSize != null) {
                lf0Var2.i(1, j2, vs5.c(photoSize, document2), vs5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                return;
            }
            lf0Var2.i(1, j2, vs5.b(document2), vs5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
        } else if (obj instanceof w4d) {
            w4d w4dVar = (w4d) obj;
            int i2 = w4dVar.d;
            int i3 = w4dVar.c;
            int i4 = w4dVar.b;
            if (w4dVar.g == null && !"d".equals(w4dVar.a)) {
                lf0Var2.setImageBitmap(null);
                if (w4dVar.j) {
                    lf0Var2.setBackground(new xm7(false, w4dVar.b, w4dVar.c, w4dVar.d, w4dVar.e));
                    return;
                } else if (i3 != 0) {
                    lf0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i4 | (-16777216), i3 | (-16777216)}));
                    return;
                } else {
                    lf0Var2.setBackgroundColor(i4 | (-16777216));
                    return;
                }
            }
            if (i2 != 0) {
                xm7 xm7Var2 = new xm7(false, w4dVar.b, w4dVar.c, w4dVar.d, w4dVar.e);
                if (w4dVar.h >= 0.0f) {
                    lf0Var2.setBackground(new xm7(false, w4dVar.b, w4dVar.c, w4dVar.d, w4dVar.e));
                    if (Build.VERSION.SDK_INT >= 29) {
                        lf0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    lf0Var2.getImageReceiver().W(xm7Var2.h);
                }
                W0 = xm7.f(i4, i3, i2, w4dVar.e);
            } else {
                lf0Var2.setBackground(new xm7(false, w4dVar.b, w4dVar.c, 0, 0));
                W0 = am.W0(i4, false);
            }
            int i5 = W0;
            if ("d".equals(w4dVar.a)) {
                Bitmap bitmap = w4dVar.l;
                if (bitmap == null) {
                    bitmap = qob.d(2131623998, 100, 180, -16777216);
                    w4dVar.l = bitmap;
                }
                lf0Var2.setImageBitmap(bitmap);
                lf0Var2.getImageReceiver().setAlpha(Math.abs(w4dVar.h));
                return;
            }
            TLRPC.PhotoSize x3 = gf4.x(w4dVar.g.document.thumbs, 100, false, null, false);
            if (x3 != null) {
                j = x3.size;
            } else {
                j = w4dVar.g.document.size;
            }
            lf0Var2.i(1, j, vs5.c(x3, w4dVar.g.document), null, w4dVar.g, "180_180", null, "jpg");
            lf0Var2.getImageReceiver().setAlpha(Math.abs(w4dVar.h));
            if (Build.VERSION.SDK_INT >= 29 && i2 != 0) {
                return;
            }
            lf0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(am.W0(i5, false), PorterDuff.Mode.SRC_IN);
        } else if (obj instanceof x4d) {
            x4d x4dVar = (x4d) obj;
            File file = x4dVar.e;
            if (file != null) {
                lf0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = x4dVar.d;
            if (file2 != null) {
                lf0Var2.p(file2.getAbsolutePath(), "180_180", null);
            } else if ("t".equals(x4dVar.a)) {
                lf0Var2.setImageDrawable(jwb.Y0(true));
            } else {
                lf0Var2.setImageResource(x4dVar.c);
            }
        } else if (obj instanceof zt6) {
            zt6 zt6Var = (zt6) obj;
            TLRPC.Photo photo = zt6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x4 = gf4.x(photo.sizes, am.M(100.0f), false, null, false);
                TLRPC.PhotoSize x5 = gf4.x(zt6Var.K.sizes, am.M(180.0f), false, null, false);
                if (x5 != x4) {
                    photoSize = x5;
                }
                if (photoSize != null) {
                    i = photoSize.size;
                }
                lf0Var2.i(1, i, vs5.i(photoSize, zt6Var.K), vs5.i(x4, zt6Var.K), zt6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            lf0Var2.p(zt6Var.D, "180_180", null);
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
        y3d y3dVar = this.s;
        if (!y3dVar.b || !this.c.y) {
            uc0 uc0Var = this.a;
            if (uc0Var.getImageReceiver().B() && uc0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), y3dVar.s);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        try {
            int x0 = jwb.x0(null, jwb.i7, false);
            int x02 = jwb.x0(null, jwb.k7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (x0 != this.n || x02 != this.r)) {
                this.n = x0;
                this.r = x02;
                checkBox.c(x0, x02);
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
