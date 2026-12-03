package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
public class yp extends ImageView {
    public final kx4 a;
    public final xp b;
    public boolean c;

    public yp(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        vyb.a(context);
        this.c = false;
        ywb.a(getContext(), this);
        kx4 kx4Var = new kx4(this);
        this.a = kx4Var;
        kx4Var.h(attributeSet, i);
        xp xpVar = new xp(this);
        this.b = xpVar;
        xpVar.t(attributeSet, i);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        kx4 kx4Var = this.a;
        if (kx4Var != null) {
            kx4Var.b();
        }
        xp xpVar = this.b;
        if (xpVar != null) {
            xpVar.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        kx4 kx4Var = this.a;
        if (kx4Var != null) {
            return kx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        kx4 kx4Var = this.a;
        if (kx4Var != null) {
            return kx4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        g54 g54Var;
        xp xpVar = this.b;
        if (xpVar == null || (g54Var = (g54) xpVar.d) == null) {
            return null;
        }
        return (ColorStateList) g54Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        g54 g54Var;
        xp xpVar = this.b;
        if (xpVar == null || (g54Var = (g54) xpVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) g54Var.d;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        if (!(((ImageView) this.b.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering()) {
            return true;
        }
        return false;
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        kx4 kx4Var = this.a;
        if (kx4Var != null) {
            kx4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        kx4 kx4Var = this.a;
        if (kx4Var != null) {
            kx4Var.j(i);
        }
    }

    @Override
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        xp xpVar = this.b;
        if (xpVar != null) {
            xpVar.c();
        }
    }

    @Override
    public void setImageDrawable(Drawable drawable) {
        xp xpVar = this.b;
        if (xpVar != null && drawable != null && !this.c) {
            xpVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (xpVar != null) {
            xpVar.c();
            if (!this.c) {
                ImageView imageView = (ImageView) xpVar.c;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(xpVar.b);
                }
            }
        }
    }

    @Override
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.c = true;
    }

    @Override
    public void setImageResource(int i) {
        xp xpVar = this.b;
        if (xpVar != null) {
            ImageView imageView = (ImageView) xpVar.c;
            if (i != 0) {
                Drawable a = vxd.a(imageView.getContext(), i);
                if (a != null) {
                    et3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            xpVar.c();
        }
    }

    @Override
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        xp xpVar = this.b;
        if (xpVar != null) {
            xpVar.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        kx4 kx4Var = this.a;
        if (kx4Var != null) {
            kx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        kx4 kx4Var = this.a;
        if (kx4Var != null) {
            kx4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        xp xpVar = this.b;
        if (xpVar != null) {
            g54 g54Var = (g54) xpVar.d;
            g54 g54Var2 = g54Var;
            if (g54Var == null) {
                Object obj = new Object();
                xpVar.d = obj;
                g54Var2 = obj;
            }
            g54Var2.c = colorStateList;
            g54Var2.b = true;
            xpVar.c();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        xp xpVar = this.b;
        if (xpVar != null) {
            g54 g54Var = (g54) xpVar.d;
            g54 g54Var2 = g54Var;
            if (g54Var == null) {
                Object obj = new Object();
                xpVar.d = obj;
                g54Var2 = obj;
            }
            g54Var2.d = mode;
            g54Var2.a = true;
            xpVar.c();
        }
    }
}
