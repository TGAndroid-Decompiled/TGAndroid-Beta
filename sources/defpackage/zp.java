package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
public final class zp extends EditText implements ty7, t0c {
    public final yx4 a;
    public final hr b;
    public final zq c;
    public final nub d;
    public final e27 e;
    public yp f;

    public zp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968776);
        r0c.a(context);
        wyb.a(getContext(), this);
        yx4 yx4Var = new yx4(this);
        this.a = yx4Var;
        yx4Var.h(attributeSet, 2130968776);
        hr hrVar = new hr(this);
        this.b = hrVar;
        hrVar.f(attributeSet, 2130968776);
        hrVar.b();
        ?? obj = new Object();
        obj.a = this;
        this.c = obj;
        this.d = new Object();
        e27 e27Var = new e27(this, (byte) 4);
        this.e = e27Var;
        e27Var.E(attributeSet, 2130968776);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = isFocusable();
            boolean isClickable = isClickable();
            boolean isLongClickable = isLongClickable();
            int inputType = getInputType();
            KeyListener B = e27Var.B(keyListener);
            if (B != keyListener) {
                super.setKeyListener(B);
                setRawInputType(inputType);
                setFocusable(isFocusable);
                setClickable(isClickable);
                setLongClickable(isLongClickable);
            }
        }
    }

    private yp getSuperCaller() {
        yp ypVar = this.f;
        if (ypVar == null) {
            yp ypVar2 = new yp(this);
            this.f = ypVar2;
            return ypVar2;
        }
        return ypVar;
    }

    @Override
    public final dy2 a(dy2 dy2Var) {
        this.d.getClass();
        return nub.a(this, dy2Var);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.b();
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return w8f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            return yx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            return yx4Var.g();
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
    public Editable getText() {
        if (Build.VERSION.SDK_INT >= 28) {
            return super.getText();
        }
        return getEditableText();
    }

    @Override
    public TextClassifier getTextClassifier() {
        zq zqVar;
        if (Build.VERSION.SDK_INT < 28 && (zqVar = this.c) != null) {
            TextClassifier textClassifier = zqVar.b;
            if (textClassifier == null) {
                return yq.a(zqVar.a);
            }
            return textClassifier;
        }
        return super.getTextClassifier();
    }

    @Override
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] g;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        hr.h(editorInfo, onCreateInputConnection, this);
        ozd.a(editorInfo, onCreateInputConnection, this);
        if (onCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (g = gpc.g(this)) != null) {
            cx3.b(editorInfo, g);
            onCreateInputConnection = jye.a(onCreateInputConnection, editorInfo, new d45(this, (byte) 12));
        }
        return this.e.F(onCreateInputConnection, editorInfo);
    }

    @Override
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i < 31 && i >= 24 && dragEvent.getLocalState() == null && gpc.g(this) != null) {
            Context context = getContext();
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    activity = null;
                    break;
                }
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                z = iq.a(dragEvent, this, activity);
            }
        }
        if (z) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override
    public final boolean onTextContextMenuItem(int i) {
        ClipData primaryClip;
        zx2 zx2Var;
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 && gpc.g(this) != null && (i == 16908322 || i == 16908337)) {
            ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager == null) {
                primaryClip = null;
            } else {
                primaryClip = clipboardManager.getPrimaryClip();
            }
            if (primaryClip != null && primaryClip.getItemCount() > 0) {
                if (i3 >= 31) {
                    zx2Var = new yx2(primaryClip, 1);
                } else {
                    ay2 ay2Var = new ay2();
                    ay2Var.b = primaryClip;
                    ay2Var.c = (byte) 1;
                    zx2Var = ay2Var;
                }
                if (i == 16908322) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                zx2Var.d(i2);
                gpc.j(this, zx2Var.build());
            }
            return true;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.j(i);
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(w8f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.e.Q(z);
    }

    @Override
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.e.B(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.q(mode);
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        hr hrVar = this.b;
        hrVar.l(colorStateList);
        hrVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        hr hrVar = this.b;
        hrVar.m(mode);
        hrVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.g(context, i);
        }
    }

    @Override
    public void setTextClassifier(TextClassifier textClassifier) {
        zq zqVar;
        if (Build.VERSION.SDK_INT < 28 && (zqVar = this.c) != null) {
            zqVar.b = textClassifier;
        } else {
            super.setTextClassifier(textClassifier);
        }
    }
}
