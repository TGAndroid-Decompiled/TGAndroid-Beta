package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
public final class zp extends Button implements c0f {
    public final dx4 a;
    public final ds b;
    public wq c;

    public zp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968648);
        a0f.a(context);
        xxe.a(getContext(), this);
        dx4 dx4Var = new dx4(this);
        this.a = dx4Var;
        dx4Var.h(attributeSet, 2130968648);
        ds dsVar = new ds(this);
        this.b = dsVar;
        dsVar.f(attributeSet, 2130968648);
        dsVar.b();
        getEmojiTextViewHelper().a(attributeSet, 2130968648);
    }

    private wq getEmojiTextViewHelper() {
        wq wqVar = this.c;
        if (wqVar == null) {
            wq wqVar2 = new wq(this);
            this.c = wqVar2;
            return wqVar2;
        }
        return wqVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.b();
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    @Override
    public int getAutoSizeMaxTextSize() {
        if (esf.b) {
            return super.getAutoSizeMaxTextSize();
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            return Math.round(dsVar.i.e);
        }
        return -1;
    }

    @Override
    public int getAutoSizeMinTextSize() {
        if (esf.b) {
            return super.getAutoSizeMinTextSize();
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            return Math.round(dsVar.i.d);
        }
        return -1;
    }

    @Override
    public int getAutoSizeStepGranularity() {
        if (esf.b) {
            return super.getAutoSizeStepGranularity();
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            return Math.round(dsVar.i.c);
        }
        return -1;
    }

    @Override
    public int[] getAutoSizeTextAvailableSizes() {
        if (esf.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            return dsVar.i.f;
        }
        return new int[0];
    }

    @Override
    public int getAutoSizeTextType() {
        if (esf.b) {
            if (super.getAutoSizeTextType() == 1) {
                return 1;
            }
            return 0;
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            return dsVar.i.a;
        }
        return 0;
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return sci.d(super.getCustomSelectionActionModeCallback());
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

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.b.e();
    }

    @Override
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ds dsVar = this.b;
        if (dsVar != null && !esf.b) {
            dsVar.i.a();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        ds dsVar = this.b;
        if (dsVar != null) {
            ns nsVar = dsVar.i;
            if (!esf.b && nsVar.f()) {
                nsVar.a();
            }
        }
    }

    @Override
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (esf.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.i(i, i2, i3, i4);
        }
    }

    @Override
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (esf.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.j(iArr, i);
        }
    }

    @Override
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (esf.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.k(i);
        }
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
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(sci.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((xvh) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.a.setAllCaps(z);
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

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ds dsVar = this.b;
        dsVar.l(colorStateList);
        dsVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        ds dsVar = this.b;
        dsVar.m(mode);
        dsVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.g(context, i);
        }
    }

    @Override
    public final void setTextSize(int i, float f) {
        boolean z = esf.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            ns nsVar = dsVar.i;
            if (!z && !nsVar.f()) {
                nsVar.g(f, i);
            }
        }
    }
}
