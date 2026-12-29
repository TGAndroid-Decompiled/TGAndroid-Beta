package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
public final class zp extends CheckedTextView implements gre {
    public final aq a;
    public final tz4 b;
    public final bs c;
    public uq d;

    public zp(android.content.Context r8, android.util.AttributeSet r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private uq getEmojiTextViewHelper() {
        uq uqVar = this.d;
        if (uqVar == null) {
            uq uqVar2 = new uq(this);
            this.d = uqVar2;
            return uqVar2;
        }
        return uqVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        bs bsVar = this.c;
        if (bsVar != null) {
            bsVar.b();
        }
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            tz4Var.b();
        }
        aq aqVar = this.a;
        if (aqVar != null) {
            aqVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return w3i.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            return tz4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            return tz4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        aq aqVar = this.a;
        if (aqVar != null) {
            return (ColorStateList) aqVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        aq aqVar = this.a;
        if (aqVar != null) {
            return (PorterDuff.Mode) aqVar.b;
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
        vsg.a(editorInfo, onCreateInputConnection, this);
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
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            tz4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            tz4Var.j(i);
        }
    }

    @Override
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        aq aqVar = this.a;
        if (aqVar != null) {
            if (aqVar.e) {
                aqVar.e = false;
                return;
            }
            aqVar.e = true;
            aqVar.b();
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        bs bsVar = this.c;
        if (bsVar != null) {
            bsVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        bs bsVar = this.c;
        if (bsVar != null) {
            bsVar.b();
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(w3i.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            tz4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            tz4Var.q(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        aq aqVar = this.a;
        if (aqVar != null) {
            aqVar.a = colorStateList;
            aqVar.c = true;
            aqVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        aq aqVar = this.a;
        if (aqVar != null) {
            aqVar.b = mode;
            aqVar.d = true;
            aqVar.b();
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        bs bsVar = this.c;
        bsVar.l(colorStateList);
        bsVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        bs bsVar = this.c;
        bsVar.m(mode);
        bsVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        bs bsVar = this.c;
        if (bsVar != null) {
            bsVar.g(context, i);
        }
    }

    @Override
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(wsg.a(getContext(), i));
    }
}
