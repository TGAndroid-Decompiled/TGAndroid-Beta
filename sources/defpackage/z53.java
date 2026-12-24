package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
public final class z53 implements i63 {
    public final byte a;
    public final FrameLayout b;

    public z53(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final boolean a() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                b63 b63Var = (b63) frameLayout;
                b63Var.d.invalidate();
                return b63Var.f.j();
            case 1:
                g63 g63Var = (g63) frameLayout;
                g63Var.e.invalidate();
                return g63Var.h.j();
            default:
                ri8 ri8Var = ((si8) frameLayout).a;
                if (ri8Var != null) {
                    PhotoViewer photoViewer = ((dl8) ri8Var).a;
                    Drawable[] drawableArr = PhotoViewer.f9;
                    return photoViewer.K();
                }
                return false;
        }
    }

    @Override
    public final void b() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((b63) frameLayout).f.o();
                return;
            case 1:
                ((g63) frameLayout).h.o();
                return;
            default:
                ((si8) frameLayout).b.o();
                return;
        }
    }

    @Override
    public final void c() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((b63) frameLayout).f.a.g(1, true);
                return;
            case 1:
                ((g63) frameLayout).h.a.g(1, true);
                return;
            default:
                ((si8) frameLayout).b.a.g(1, true);
                return;
        }
    }

    @Override
    public final boolean d() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                b63 b63Var = (b63) frameLayout;
                y53 y53Var = b63Var.f;
                boolean m = y53Var.m(-90.0f);
                y53Var.i();
                b63Var.d.invalidate();
                return m;
            case 1:
                g63 g63Var = (g63) frameLayout;
                y53 y53Var2 = g63Var.h;
                boolean m2 = y53Var2.m(-90.0f);
                y53Var2.i();
                g63Var.e.invalidate();
                return m2;
            default:
                ri8 ri8Var = ((si8) frameLayout).a;
                if (ri8Var == null) {
                    return false;
                }
                PhotoViewer photoViewer = ((dl8) ri8Var).a;
                Drawable[] drawableArr = PhotoViewer.f9;
                return photoViewer.L(-90.0f, false, null);
        }
    }

    @Override
    public final void e() {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((b63) frameLayout).f.k();
                return;
            case 1:
                ((g63) frameLayout).h.k();
                return;
            default:
                ((si8) frameLayout).b.k();
                return;
        }
    }

    @Override
    public final void f(float f) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ((b63) frameLayout).f.setRotation(f);
                return;
            case 1:
                ((g63) frameLayout).h.setRotation(f);
                return;
            default:
                si8 si8Var = (si8) frameLayout;
                si8Var.b.setRotation(f);
                ri8 ri8Var = si8Var.a;
                if (ri8Var != null) {
                    ((dl8) ri8Var).b(false);
                    return;
                }
                return;
        }
    }
}
