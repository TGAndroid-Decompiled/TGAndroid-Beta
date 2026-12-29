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
    public final tz4 a;
    public final wq b;
    public boolean c;

    public xq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ere.a(context);
        this.c = false;
        bpe.a(getContext(), this);
        tz4 tz4Var = new tz4(this);
        this.a = tz4Var;
        tz4Var.h(attributeSet, i);
        wq wqVar = new wq(this);
        this.b = wqVar;
        wqVar.u(attributeSet, i);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        tz4 tz4Var = this.a;
        if (tz4Var != null) {
            tz4Var.b();
        }
        wq wqVar = this.b;
        if (wqVar != null) {
            wqVar.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        tz4 tz4Var = this.a;
        if (tz4Var != null) {
            return tz4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        tz4 tz4Var = this.a;
        if (tz4Var != null) {
            return tz4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        i64 i64Var;
        wq wqVar = this.b;
        if (wqVar == null || (i64Var = (i64) wqVar.d) == null) {
            return null;
        }
        return (ColorStateList) i64Var.d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        i64 i64Var;
        wq wqVar = this.b;
        if (wqVar == null || (i64Var = (i64) wqVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) i64Var.e;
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
        tz4 tz4Var = this.a;
        if (tz4Var != null) {
            tz4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        tz4 tz4Var = this.a;
        if (tz4Var != null) {
            tz4Var.j(i);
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
                Drawable a = wsg.a(imageView.getContext(), i);
                if (a != null) {
                    tu3.a(a);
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
        tz4 tz4Var = this.a;
        if (tz4Var != null) {
            tz4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        tz4 tz4Var = this.a;
        if (tz4Var != null) {
            tz4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        wq wqVar = this.b;
        if (wqVar != null) {
            i64 i64Var = (i64) wqVar.d;
            if (i64Var == null) {
                i64Var = new i64();
                wqVar.d = i64Var;
            }
            i64Var.d = colorStateList;
            i64Var.c = true;
            wqVar.c();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        wq wqVar = this.b;
        if (wqVar != null) {
            i64 i64Var = (i64) wqVar.d;
            if (i64Var == null) {
                i64Var = new i64();
                wqVar.d = i64Var;
            }
            i64Var.e = mode;
            i64Var.b = true;
            wqVar.c();
        }
    }
}
