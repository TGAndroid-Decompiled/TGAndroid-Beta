package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class x0d implements Runnable {
    public final byte a;
    public final e1d b;

    public x0d(e1d e1dVar, byte b) {
        this.a = b;
        this.b = e1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e1d e1dVar = this.b;
        switch (b) {
            case 0:
                a1d a1dVar = e1dVar.g0;
                bic bicVar = e1dVar.a;
                if (bicVar != null && bicVar.c0()) {
                    a1dVar.c((int) (bicVar.S() / 1000));
                    a1dVar.x = (int) (bicVar.N() / 1000);
                    a1dVar.invalidate();
                    gl.e3(e1dVar.j0, 1000L);
                    return;
                }
                return;
            default:
                a1d a1dVar2 = e1dVar.g0;
                ImageView imageView = e1dVar.e;
                TextureView textureView = e1dVar.d;
                e1dVar.a0 = false;
                Bitmap bitmap = e1dVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    e1dVar.h = null;
                }
                e1dVar.T = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = nc1.a(width, height);
                        e1dVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = e1dVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            e1dVar.h = null;
                        }
                        yc4.g(th, true);
                    }
                    if (e1dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(e1dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                e1dVar.V = true;
                e1dVar.n();
                e1dVar.o();
                e1dVar.k();
                e1dVar.m();
                ViewGroup viewGroup = (ViewGroup) a1dVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(a1dVar2);
                }
                b1d b1dVar = e1dVar.w;
                a1d a1dVar3 = e1dVar.g0;
                boolean z = e1dVar.V;
                int i = e1dVar.h0;
                int i2 = e1dVar.i0;
                e1dVar.c.getVideoRotation();
                TextureView f = b1dVar.f(a1dVar3, z, i, i2, e1dVar.J);
                e1dVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                a1dVar2.d(false, false);
                return;
        }
    }
}
