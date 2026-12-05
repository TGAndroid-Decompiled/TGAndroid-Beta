package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class zq5 implements Runnable {
    public Thread a;
    public final Object b = new Object();
    public final yq5 c;
    public boolean d;
    public final kr5 e;

    public zq5(kr5 kr5Var, yq5 yq5Var) {
        this.e = kr5Var;
        this.c = yq5Var;
    }

    public static Bitmap a(Bitmap bitmap, TLRPC.WallPaper wallPaper) {
        int o;
        int i;
        if (wallPaper.pattern && wallPaper.settings != null) {
            Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            boolean z = true;
            if (wallPaperSettings.second_background_color == 0) {
                i = pl.V0(wallPaperSettings.background_color, false);
                canvas.drawColor(mo2.o(wallPaper.settings.background_color, 255));
            } else {
                int i2 = wallPaperSettings.third_background_color;
                int i3 = wallPaperSettings.background_color;
                if (i2 == 0) {
                    int o2 = mo2.o(i3, 255);
                    int o3 = mo2.o(wallPaper.settings.second_background_color, 255);
                    int x0 = pl.x0(o2, o3);
                    GradientDrawable gradientDrawable = new GradientDrawable(we0.c(wallPaper.settings.rotation), new int[]{o2, o3});
                    gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                    gradientDrawable.draw(canvas);
                    i = x0;
                } else {
                    int o4 = mo2.o(i3, 255);
                    int o5 = mo2.o(wallPaper.settings.second_background_color, 255);
                    int o6 = mo2.o(wallPaper.settings.third_background_color, 255);
                    int i4 = wallPaper.settings.fourth_background_color;
                    if (i4 == 0) {
                        o = 0;
                    } else {
                        o = mo2.o(i4, 255);
                    }
                    if (yl7.i(o4, o5, o6, o)) {
                        i = -1;
                    } else {
                        i = -16777216;
                    }
                    yl7 yl7Var = new yl7();
                    yl7Var.p(true, o4, o5, o6, o);
                    yl7Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                    yl7Var.u(wallPaper.settings.intensity, bitmap);
                    yl7Var.draw(canvas);
                    z = false;
                }
            }
            if (z) {
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                paint.setAlpha((int) ((wallPaper.settings.intensity / 100.0f) * 255.0f));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            }
            return createBitmap;
        }
        TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper.settings;
        if (wallPaperSettings2 != null && wallPaperSettings2.blur) {
            return Utilities.e(bitmap);
        }
        return bitmap;
    }

    public final void b(u89 u89Var, int i, int i2, boolean z, boolean z2) {
        Bitmap.Config config;
        Bitmap createBitmap;
        Canvas canvas;
        int i3;
        BitmapDrawable bitmapDrawable;
        if (z && z2) {
            float f = i * 1.2f;
            float f2 = i2 * 1.2f;
            config = Bitmap.Config.ARGB_8888;
            createBitmap = Bitmap.createBitmap((int) f, (int) f2, config);
            canvas = new Canvas(createBitmap);
            canvas.scale(2.0f, 2.0f, f / 2.0f, f2 / 2.0f);
        } else {
            config = Bitmap.Config.ARGB_8888;
            createBitmap = Bitmap.createBitmap(i, i2, config);
            canvas = new Canvas(createBitmap);
        }
        u89Var.b();
        Bitmap createBitmap2 = Bitmap.createBitmap(u89Var.b, u89Var.c, config);
        if (z) {
            i3 = u89Var.e[0] - 1;
        } else {
            i3 = 0;
        }
        u89Var.D0 = i3;
        u89Var.a(createBitmap2);
        u89Var.c();
        canvas.save();
        if (!z || !z2) {
            canvas.scale(createBitmap2.getWidth() / i, createBitmap2.getHeight() / i2, i / 2.0f, i2 / 2.0f);
        }
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        if (z && z2) {
            canvas.drawBitmap(createBitmap2, (createBitmap.getWidth() - createBitmap2.getWidth()) / 2.0f, (createBitmap.getHeight() - createBitmap2.getHeight()) / 2.0f, paint);
            bitmapDrawable = new BitmapDrawable(createBitmap);
        } else {
            canvas.drawBitmap(createBitmap2, 0.0f, 0.0f, paint);
            bitmapDrawable = new BitmapDrawable(createBitmap);
        }
        u89Var.y(false);
        createBitmap2.recycle();
        c(bitmapDrawable);
    }

    public final void c(BitmapDrawable bitmapDrawable) {
        pl.e3(new oh5(this, bitmapDrawable, (byte) 9));
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq5.d():void");
    }

    @Override
    public final void run() {
        try {
            d();
            synchronized (this.b) {
                this.a = null;
            }
            Thread.interrupted();
        } catch (Throwable th) {
            synchronized (this.b) {
                this.a = null;
                Thread.interrupted();
                throw th;
            }
        }
    }
}
