package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
public final class zo extends CheckedTextView implements xyb {
    public final ap a;
    public final ix4 b;
    public final br c;
    public up d;

    public zo(android.content.Context r8, android.util.AttributeSet r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private up getEmojiTextViewHelper() {
        up upVar = this.d;
        if (upVar == null) {
            up upVar2 = new up(this);
            this.d = upVar2;
            return upVar2;
        }
        return upVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        br brVar = this.c;
        if (brVar != null) {
            brVar.b();
        }
        ix4 ix4Var = this.b;
        if (ix4Var != null) {
            ix4Var.b();
        }
        ap apVar = this.a;
        if (apVar != null) {
            apVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return x6f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        ix4 ix4Var = this.b;
        if (ix4Var != null) {
            return ix4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ix4 ix4Var = this.b;
        if (ix4Var != null) {
            return ix4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        ap apVar = this.a;
        if (apVar != null) {
            return (ColorStateList) apVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        ap apVar = this.a;
        if (apVar != null) {
            return (PorterDuff.Mode) apVar.b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.c.e();
    }

    @Override
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        uxd.a(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    @Override
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ix4 ix4Var = this.b;
        if (ix4Var != null) {
            ix4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ix4 ix4Var = this.b;
        if (ix4Var != null) {
            ix4Var.j(i);
        }
    }

    @Override
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        ap apVar = this.a;
        if (apVar != null) {
            if (apVar.e) {
                apVar.e = false;
                return;
            }
            apVar.e = true;
            apVar.b();
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        br brVar = this.c;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        br brVar = this.c;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(x6f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ix4 ix4Var = this.b;
        if (ix4Var != null) {
            ix4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ix4 ix4Var = this.b;
        if (ix4Var != null) {
            ix4Var.q(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        ap apVar = this.a;
        if (apVar != null) {
            apVar.a = colorStateList;
            apVar.c = true;
            apVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        ap apVar = this.a;
        if (apVar != null) {
            apVar.b = mode;
            apVar.d = true;
            apVar.b();
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        br brVar = this.c;
        brVar.l(colorStateList);
        brVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        br brVar = this.c;
        brVar.m(mode);
        brVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        br brVar = this.c;
        if (brVar != null) {
            brVar.g(context, i);
        }
    }

    @Override
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(vxd.a(getContext(), i));
    }
}
