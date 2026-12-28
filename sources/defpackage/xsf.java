package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class xsf {
    public float f;
    public float g;
    public Bitmap h;
    public boolean i;
    public int j;
    public Bitmap k;
    public int l;
    public float m;
    public int a = 255;
    public final RectF b = new RectF();
    public final Matrix c = new Matrix();
    public final Matrix d = new Matrix();
    public float e = 1.0f;
    public final ftf n = new ftf((byte) 1);
    public final gtf o = new Object();
    public final ftf p = new ftf((byte) 0);
    public final ck9 q = new ck9((byte) 14);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        ftf ftfVar = this.p;
        q8f q8fVar = ftfVar.a;
        int round = Math.round(65535.0f * f);
        if (ftfVar.c == null || q8fVar.c(bitmap) || round != ftfVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = ftfVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || ftfVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                ftfVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, ftfVar.c, f);
            q8fVar.f(bitmap);
            ftfVar.b = round;
        }
        return ftfVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        ck9 ck9Var = this.q;
        q8f q8fVar = (q8f) ck9Var.b;
        if (((Bitmap) ck9Var.c) == null || q8fVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) ck9Var.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) ck9Var.c).getHeight() != height) {
                ck9Var.c = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) ck9Var.c, 255);
            q8fVar.f(bitmap);
        }
        return (Bitmap) ck9Var.c;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        ftf ftfVar = this.n;
        q8f q8fVar = ftfVar.a;
        if (ftfVar.c == null || q8fVar.c(bitmap) || i != ftfVar.b) {
            Bitmap bitmap2 = ftfVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || ftfVar.c.getHeight() != bitmap.getHeight()) {
                ftfVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, ftfVar.c, i);
            q8fVar.f(bitmap);
            ftfVar.b = i;
        }
        return ftfVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        gtf gtfVar = this.o;
        if (!gtfVar.f || i != gtfVar.c || i2 != gtfVar.d) {
            if (gtfVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                gtfVar.a = Bitmap.createBitmap(1, 1, config);
                gtfVar.b = Bitmap.createBitmap(1, 1, config);
            }
            gtfVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(gtfVar.a, gtfVar.b, i2);
            gtfVar.e = gtfVar.b.getPixel(0, 0) | (-16777216);
            gtfVar.c = i;
            gtfVar.d = i2;
            gtfVar.f = true;
        }
        return gtfVar.e;
    }
}
