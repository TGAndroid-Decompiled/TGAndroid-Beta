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
public class xp extends ImageView {
    public final jx4 a;
    public final wp b;
    public boolean c;

    public xp(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        wyb.a(context);
        this.c = false;
        zwb.a(getContext(), this);
        jx4 jx4Var = new jx4(this);
        this.a = jx4Var;
        jx4Var.h(attributeSet, i);
        wp wpVar = new wp(this);
        this.b = wpVar;
        wpVar.t(attributeSet, i);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.b();
        }
        wp wpVar = this.b;
        if (wpVar != null) {
            wpVar.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            return jx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            return jx4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        f54 f54Var;
        wp wpVar = this.b;
        if (wpVar == null || (f54Var = (f54) wpVar.d) == null) {
            return null;
        }
        return (ColorStateList) f54Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        f54 f54Var;
        wp wpVar = this.b;
        if (wpVar == null || (f54Var = (f54) wpVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) f54Var.d;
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
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.j(i);
        }
    }

    @Override
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        wp wpVar = this.b;
        if (wpVar != null) {
            wpVar.c();
        }
    }

    @Override
    public void setImageDrawable(Drawable drawable) {
        wp wpVar = this.b;
        if (wpVar != null && drawable != null && !this.c) {
            wpVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (wpVar != null) {
            wpVar.c();
            if (!this.c) {
                ImageView imageView = (ImageView) wpVar.c;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(wpVar.b);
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
        wp wpVar = this.b;
        if (wpVar != null) {
            ImageView imageView = (ImageView) wpVar.c;
            if (i != 0) {
                Drawable a = wxd.a(imageView.getContext(), i);
                if (a != null) {
                    dt3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            wpVar.c();
        }
    }

    @Override
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        wp wpVar = this.b;
        if (wpVar != null) {
            wpVar.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        wp wpVar = this.b;
        if (wpVar != null) {
            f54 f54Var = (f54) wpVar.d;
            f54 f54Var2 = f54Var;
            if (f54Var == null) {
                Object obj = new Object();
                wpVar.d = obj;
                f54Var2 = obj;
            }
            f54Var2.c = colorStateList;
            f54Var2.b = true;
            wpVar.c();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        wp wpVar = this.b;
        if (wpVar != null) {
            f54 f54Var = (f54) wpVar.d;
            f54 f54Var2 = f54Var;
            if (f54Var == null) {
                Object obj = new Object();
                wpVar.d = obj;
                f54Var2 = obj;
            }
            f54Var2.d = mode;
            f54Var2.a = true;
            wpVar.c();
        }
    }
}
