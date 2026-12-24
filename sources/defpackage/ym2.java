package defpackage;

import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.MotionEvent;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class ym2 extends EditTextBoldCursor {
    public static final uxa e2;
    public static final uxa f2;
    public static final uxa g2;
    public static final uxa h2;
    public float N1;
    public float O1;
    public float P1;
    public float Q1;
    public l1b R1;
    public l1b S1;
    public l1b T1;
    public l1b U1;
    public boolean V1;
    public float W1;
    public float X1;
    public boolean Y1;
    public Bitmap Z1;
    public Canvas a2;
    public ValueAnimator b2;
    public ValueAnimator c2;
    public boolean d2;

    static {
        uxa uxaVar = new uxa(new i32((byte) 17), new i32((byte) 18));
        uxaVar.c = 100.0f;
        e2 = uxaVar;
        uxa uxaVar2 = new uxa(new i32((byte) 19), new i32((byte) 20));
        uxaVar2.c = 100.0f;
        f2 = uxaVar2;
        uxa uxaVar3 = new uxa(new i32((byte) 21), new i32((byte) 22));
        uxaVar3.c = 100.0f;
        g2 = uxaVar3;
        uxa uxaVar4 = new uxa(new i32((byte) 23), new i32((byte) 24));
        uxaVar4.c = 100.0f;
        h2 = uxaVar4;
    }

    public static void D(l1b l1bVar, float f) {
        m1b m1bVar = l1bVar.m;
        if (m1bVar != null && f == ((float) m1bVar.i)) {
            return;
        }
        l1bVar.d();
        m1b m1bVar2 = new m1b(f);
        m1bVar2.b(400.0f);
        m1bVar2.a(1.0f);
        m1bVar2.i = f;
        l1bVar.m = m1bVar2;
        l1bVar.h();
    }

    public final void B(float f) {
        D(this.S1, f * 100.0f);
    }

    public final void C(float f) {
        D(this.R1, f * 100.0f);
    }

    public final void E(float f) {
        D(this.T1, f * 100.0f);
        l1b l1bVar = this.U1;
        l1bVar.d();
        if (f != 0.0f) {
            m1b n = xr1.n(1.0f, 500.0f, 0.75f);
            n.i = 100.0d;
            l1bVar.m = n;
            l1bVar.b = 100.0f;
            l1bVar.c = true;
            l1bVar.a = 4000.0f;
            l1bVar.h();
            return;
        }
        this.Q1 = 1.0f;
    }

    public final void F() {
        if (getMeasuredHeight() != 0 && getMeasuredWidth() != 0 && getLayout() != null) {
            Bitmap bitmap = this.Z1;
            if (bitmap == null || bitmap.getHeight() != getMeasuredHeight() || this.Z1.getWidth() != getMeasuredWidth()) {
                Bitmap bitmap2 = this.Z1;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
                this.Z1 = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                this.a2 = new Canvas(this.Z1);
            }
            this.Z1.eraseColor(0);
            CharSequence transformation = getTransformationMethod().getTransformation(getText(), this);
            StaticLayout staticLayout = new StaticLayout(transformation, getLayout().getPaint(), (int) Math.ceil(getLayout().getPaint().measureText(transformation, 0, transformation.length())), Layout.Alignment.ALIGN_NORMAL, getLineSpacingMultiplier(), getLineSpacingExtra(), getIncludeFontPadding());
            this.a2.save();
            this.a2.translate((getMeasuredWidth() - staticLayout.getWidth()) / 2.0f, (getMeasuredHeight() - staticLayout.getHeight()) / 2.0f);
            staticLayout.draw(this.a2);
            this.a2.restore();
            this.X1 = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.c2 = ofFloat;
            ofFloat.addUpdateListener(new a02(this, (byte) 13));
            this.c2.setDuration(220L);
            this.c2.start();
        }
    }

    public float getErrorProgress() {
        return this.O1;
    }

    public float getFocusedProgress() {
        return this.N1;
    }

    public float getSuccessProgress() {
        return this.P1;
    }

    public float getSuccessScaleProgress() {
        return this.Q1;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.R1.d();
        this.S1.d();
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!isFocused()) {
            m();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        lm2 lm2Var;
        ClipDescription primaryClipDescription;
        String str;
        int i;
        if (motionEvent.getAction() == 0) {
            this.d2 = true;
            motionEvent.getX();
            motionEvent.getY();
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (getParent() instanceof lm2) {
                lm2Var = (lm2) getParent();
            } else {
                lm2Var = null;
            }
            if (motionEvent.getAction() == 1 && this.d2) {
                if (isFocused() && lm2Var != null) {
                    ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService(ClipboardManager.class);
                    if (clipboardManager == null || clipboardManager.getPrimaryClipDescription() == null || (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) == null) {
                        return false;
                    }
                    primaryClipDescription.hasMimeType("text/plain");
                    ClipData.Item itemAt = clipboardManager.getPrimaryClip().getItemAt(0);
                    if (itemAt != null && itemAt.getText() != null) {
                        str = itemAt.getText().toString();
                    } else {
                        str = "";
                    }
                    try {
                        i = Integer.parseInt(str);
                    } catch (Exception unused) {
                        i = -1;
                    }
                    if (i > 0) {
                        startActionMode(new xm2(this, (byte) 0));
                    }
                } else {
                    requestFocus();
                }
                setSelection(0);
                if (this.V1) {
                    bm.I3(this);
                }
            }
            this.d2 = false;
        }
        return this.d2;
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        ((ViewGroup) getParent()).invalidate();
        return super.requestFocus(i, rect);
    }

    public void setShowSoftInputOnFocusCompat(boolean z) {
        this.V1 = z;
        setShowSoftInputOnFocus(z);
    }
}
