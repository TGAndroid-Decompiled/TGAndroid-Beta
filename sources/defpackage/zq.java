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
public class zq extends ImageView {
    public final dx4 a;
    public final yq b;
    public boolean c;

    public zq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a0f.a(context);
        this.c = false;
        xxe.a(getContext(), this);
        dx4 dx4Var = new dx4(this);
        this.a = dx4Var;
        dx4Var.h(attributeSet, i);
        yq yqVar = new yq(this);
        this.b = yqVar;
        yqVar.v(attributeSet, i);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.b();
        }
        yq yqVar = this.b;
        if (yqVar != null) {
            yqVar.d();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            return dx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            return dx4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        k44 k44Var;
        yq yqVar = this.b;
        if (yqVar == null || (k44Var = (k44) yqVar.d) == null) {
            return null;
        }
        return (ColorStateList) k44Var.d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        k44 k44Var;
        yq yqVar = this.b;
        if (yqVar == null || (k44Var = (k44) yqVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) k44Var.e;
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
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.j(i);
        }
    }

    @Override
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        yq yqVar = this.b;
        if (yqVar != null) {
            yqVar.d();
        }
    }

    @Override
    public void setImageDrawable(Drawable drawable) {
        yq yqVar = this.b;
        if (yqVar != null && drawable != null && !this.c) {
            yqVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (yqVar != null) {
            yqVar.d();
            if (!this.c) {
                ImageView imageView = (ImageView) yqVar.c;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(yqVar.b);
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
        yq yqVar = this.b;
        if (yqVar != null) {
            ImageView imageView = (ImageView) yqVar.c;
            if (i != 0) {
                Drawable a = h1h.a(imageView.getContext(), i);
                if (a != null) {
                    dt3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            yqVar.d();
        }
    }

    @Override
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        yq yqVar = this.b;
        if (yqVar != null) {
            yqVar.d();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        yq yqVar = this.b;
        if (yqVar != null) {
            k44 k44Var = (k44) yqVar.d;
            if (k44Var == null) {
                k44Var = new k44();
                yqVar.d = k44Var;
            }
            k44Var.d = colorStateList;
            k44Var.c = true;
            yqVar.d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        yq yqVar = this.b;
        if (yqVar != null) {
            k44 k44Var = (k44) yqVar.d;
            if (k44Var == null) {
                k44Var = new k44();
                yqVar.d = k44Var;
            }
            k44Var.e = mode;
            k44Var.b = true;
            yqVar.d();
        }
    }
}
