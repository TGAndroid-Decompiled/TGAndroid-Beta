package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class z6d implements Runnable {
    public final byte a;
    public final g7d b;

    public z6d(g7d g7dVar, byte b) {
        this.a = b;
        this.b = g7dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g7d g7dVar = this.b;
        switch (b) {
            case 0:
                c7d c7dVar = g7dVar.g0;
                tnc tncVar = g7dVar.a;
                if (tncVar != null && tncVar.c0()) {
                    c7dVar.c((int) (tncVar.S() / 1000));
                    c7dVar.x = (int) (tncVar.N() / 1000);
                    c7dVar.invalidate();
                    am.g3(g7dVar.j0, 1000L);
                    return;
                }
                return;
            default:
                c7d c7dVar2 = g7dVar.g0;
                ImageView imageView = g7dVar.e;
                TextureView textureView = g7dVar.d;
                g7dVar.a0 = false;
                Bitmap bitmap = g7dVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    g7dVar.h = null;
                }
                g7dVar.T = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = wd1.a(width, height);
                        g7dVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = g7dVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            g7dVar.h = null;
                        }
                        lf4.g(th, true);
                    }
                    if (g7dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(g7dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                g7dVar.V = true;
                g7dVar.n();
                g7dVar.o();
                g7dVar.k();
                g7dVar.m();
                ViewGroup viewGroup = (ViewGroup) c7dVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(c7dVar2);
                }
                d7d d7dVar = g7dVar.w;
                c7d c7dVar3 = g7dVar.g0;
                boolean z = g7dVar.V;
                int i = g7dVar.h0;
                int i2 = g7dVar.i0;
                g7dVar.c.getVideoRotation();
                TextureView f = d7dVar.f(c7dVar3, z, i, i2, g7dVar.J);
                g7dVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                c7dVar2.d(false, false);
                return;
        }
    }
}
