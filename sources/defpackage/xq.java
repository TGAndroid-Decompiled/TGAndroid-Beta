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
public class xq extends ImageView {
    public final sz4 a;
    public final wq b;
    public boolean c;

    public xq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        doe.a(context);
        this.c = false;
        dme.a(getContext(), this);
        sz4 sz4Var = new sz4(this);
        this.a = sz4Var;
        sz4Var.h(attributeSet, i);
        wq wqVar = new wq(this);
        this.b = wqVar;
        wqVar.u(attributeSet, i);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            sz4Var.b();
        }
        wq wqVar = this.b;
        if (wqVar != null) {
            wqVar.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            return sz4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            return sz4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        h64 h64Var;
        wq wqVar = this.b;
        if (wqVar == null || (h64Var = (h64) wqVar.d) == null) {
            return null;
        }
        return (ColorStateList) h64Var.d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        h64 h64Var;
        wq wqVar = this.b;
        if (wqVar == null || (h64Var = (h64) wqVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) h64Var.e;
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
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            sz4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            sz4Var.j(i);
        }
    }

    @Override
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        wq wqVar = this.b;
        if (wqVar != null) {
            wqVar.c();
        }
    }

    @Override
    public void setImageDrawable(Drawable drawable) {
        wq wqVar = this.b;
        if (wqVar != null && drawable != null && !this.c) {
            wqVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (wqVar != null) {
            wqVar.c();
            if (!this.c) {
                ImageView imageView = (ImageView) wqVar.c;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(wqVar.b);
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
        wq wqVar = this.b;
        if (wqVar != null) {
            ImageView imageView = (ImageView) wqVar.c;
            if (i != 0) {
                Drawable a = ypg.a(imageView.getContext(), i);
                if (a != null) {
                    su3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            wqVar.c();
        }
    }

    @Override
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        wq wqVar = this.b;
        if (wqVar != null) {
            wqVar.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            sz4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            sz4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        wq wqVar = this.b;
        if (wqVar != null) {
            h64 h64Var = (h64) wqVar.d;
            if (h64Var == null) {
                h64Var = new h64();
                wqVar.d = h64Var;
            }
            h64Var.d = colorStateList;
            h64Var.c = true;
            wqVar.c();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        wq wqVar = this.b;
        if (wqVar != null) {
            h64 h64Var = (h64) wqVar.d;
            if (h64Var == null) {
                h64Var = new h64();
                wqVar.d = h64Var;
            }
            h64Var.e = mode;
            h64Var.b = true;
            wqVar.c();
        }
    }
}
