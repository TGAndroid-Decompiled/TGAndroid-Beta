package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.inputmethod.InputMethodManager;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class wp9 extends ox3 implements rle {
    public final f52 A2;
    public TL_iv.PageBlock B2;
    public long C2;
    public int D2;
    public final tp9 E2;
    public int F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public int J2;
    public final tp9 K2;
    public float L2;
    public float M2;
    public long N2;
    public int O2;
    public ts9 P2;
    public boolean Q2;
    public final rp9 R2;
    public vp9 i2;
    public up9 j2;
    public final ule k2;
    public int l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public boolean p2;
    public boolean q2;
    public boolean r2;
    public boolean s2;
    public boolean t2;
    public boolean u2;
    public ed6 v2;
    public Paint w2;
    public Layout x2;
    public int y2;
    public boolean z2;

    public wp9(Context context, ule uleVar) {
        super(context, uleVar);
        boolean z;
        this.l2 = t9f.w0;
        this.y2 = -1;
        this.z2 = true;
        this.A2 = new f52(this, (byte) 1);
        this.D2 = -1;
        this.E2 = new tp9(this, (byte) 0);
        this.F2 = yle.A6;
        this.K2 = new tp9(this, (byte) 1);
        this.R2 = new rp9(this, (byte) 0);
        this.k2 = uleVar;
        this.g2 = true;
        setBackground(null);
        setCursorWidth(1.5f);
        setGravity(8388659);
        setInputType(getInputType() | 147456);
        setImeOptions(5);
        d98 d98Var = new d98((byte) 3);
        hm2 hm2Var = new hm2(this, (byte) 1);
        setCustomSelectionActionModeCallback(d98Var);
        setCustomInsertionActionModeCallback(hm2Var);
        setOnLongClickListener(new ku(this, (byte) 13));
        if (length() == 0) {
            z = true;
        } else {
            z = false;
        }
        setLongClickable(z);
        setOnEditorActionListener(new s6(this, (byte) 23));
        addTextChangedListener(new sp9(this));
        this.G2 = false;
        this.H2 = true;
        updateColors();
    }

    @Override
    public final b7f C(String str) {
        return dw9.k(str);
    }

    public final void K() {
        Editable text = getText();
        if (text != null) {
            ts9[] ts9VarArr = (ts9[]) text.getSpans(0, text.length(), ts9.class);
            for (ts9 ts9Var : ts9VarArr) {
                ts9Var.d(text);
            }
            for (ts9 ts9Var2 : ts9VarArr) {
                ts9Var2.a(this.l2, this.k2, this);
            }
        }
    }

    public final void L() {
        up4 up4Var = this.c1;
        if (up4Var != null) {
            try {
                up4Var.finish();
            } catch (Exception unused) {
            }
        }
    }

    public final ts9 M(float f, float f2) {
        int totalPaddingTop;
        ts9[] ts9VarArr;
        Layout layout = getLayout();
        Editable text = getText();
        if (layout != null && text != null && text.length() != 0 && (totalPaddingTop = (int) ((f2 - getTotalPaddingTop()) + getScrollY())) >= 0 && totalPaddingTop <= layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(totalPaddingTop);
            float totalPaddingLeft = (f - getTotalPaddingLeft()) + getScrollX();
            for (ts9 ts9Var : (ts9[]) text.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), ts9.class)) {
                int spanStart = text.getSpanStart(ts9Var);
                int spanEnd = text.getSpanEnd(ts9Var);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
                    if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - nm.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + nm.M(2.0f)) {
                        return ts9Var;
                    }
                }
            }
        }
        return null;
    }

    public final void N() {
        int max = Math.max(0, getSelectionStart());
        int max2 = Math.max(0, getSelectionEnd());
        if (max > max2) {
            max2 = max;
            max = max2;
        }
        this.n2 = true;
        getText().replace(max, max2, "\n");
        this.n2 = false;
        setSelection(max + 1);
    }

    public final void O() {
        if (!this.s2) {
            return;
        }
        this.t2 = true;
        int M = nm.M(2.0f);
        CharSequence hint = getHint();
        if (length() == 0 && getWidth() > 0 && !TextUtils.isEmpty(hint)) {
            int max = Math.max(0, Math.round(((getWidth() - (M << 1)) - getPaint().measureText(hint.toString())) / 2.0f));
            super.setGravity(51);
            setPadding(max + M, getPaddingTop(), M, getPaddingBottom());
        } else {
            super.setGravity(17);
            setPadding(M, getPaddingTop(), M, getPaddingBottom());
        }
        this.t2 = false;
    }

    public final void P() {
        vp9 vp9Var = this.i2;
        if (vp9Var != null) {
            vp9Var.a(this);
        }
        requestFocus();
        nm.J3(this);
    }

    public final void Q() {
        L();
        if (isFocused()) {
            clearFocus();
        }
        P();
        L();
        post(new rp9(this, (byte) 1));
    }

    @Override
    public final void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            dw9.o(text, i2, min, i, true, this.B2);
            if ((i & 256) != 0) {
                h();
            }
            mx3 mx3Var = this.X1;
            if (mx3Var != null) {
                mx3Var.l();
            }
            this.z2 = true;
            invalidate();
        }
    }

    @Override
    public final void b(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            if ((i & 1) != 0) {
                this.u2 = false;
            }
            dw9.o(text, i2, min, i, false, this.B2);
            if ((i & 256) != 0) {
                h();
            }
            mx3 mx3Var = this.X1;
            if (mx3Var != null) {
                mx3Var.l();
            }
            this.z2 = true;
            invalidate();
        }
    }

    @Override
    public final int c(int i, int i2) {
        int max;
        int min;
        Editable text = getText();
        if (text == null || (max = Math.max(0, i)) >= (min = Math.min(i2, text.length()))) {
            return 0;
        }
        return dw9.q(max, min, text);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z;
        vp9 vp9Var;
        if (keyEvent.getKeyCode() == 61) {
            if (keyEvent.getAction() == 0 && (vp9Var = this.i2) != null) {
                vp9Var.F1(keyEvent.isShiftPressed());
                return true;
            }
        } else {
            int keyCode = keyEvent.getKeyCode();
            if ((keyCode == 66 || keyCode == 160) && this.i2 != null && !this.r2) {
                if (keyEvent.getAction() == 0) {
                    if ((keyEvent.getFlags() & 2) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.o2 && (z || keyEvent.isShiftPressed())) {
                        N();
                        return true;
                    }
                    this.i2.C1(this);
                }
            } else {
                return super.dispatchKeyEvent(keyEvent);
            }
        }
        return true;
    }

    @Override
    public ule getResourcesProvider() {
        return this.k2;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K();
    }

    @Override
    public final void onDetachedFromWindow() {
        ts9[] ts9VarArr;
        nm.r(this.R2);
        this.P2 = null;
        this.Q2 = false;
        Editable text = getText();
        if (text != null) {
            for (ts9 ts9Var : (ts9[]) text.getSpans(0, text.length(), ts9.class)) {
                wt9 wt9Var = ts9Var.b;
                if (wt9Var != null && ts9Var.c == this) {
                    wt9Var.h = null;
                    wt9Var.a.a.h(this);
                    ts9Var.c = null;
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        pke[] pkeVarArr;
        int i;
        int i2;
        float f;
        Layout layout = getLayout();
        ed6 ed6Var = null;
        if (layout == null) {
            this.v2 = null;
            this.x2 = null;
            this.y2 = -1;
        } else {
            CharSequence text = layout.getText();
            if (this.z2 || layout != this.x2 || text.length() != this.y2) {
                this.z2 = false;
                this.x2 = layout;
                this.y2 = text.length();
                this.v2 = null;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    for (pke pkeVar : (pke[]) spanned.getSpans(0, spanned.length(), pke.class)) {
                        int i3 = pkeVar.b.a;
                        if ((65536 & i3) != 0) {
                            int spanStart = spanned.getSpanStart(pkeVar);
                            int spanEnd = spanned.getSpanEnd(pkeVar);
                            if (spanStart >= 0 && spanEnd > spanStart) {
                                if (ed6Var == null) {
                                    ed6Var = new ed6(true);
                                    ed6Var.n = false;
                                }
                                ed6Var.d(layout, spanStart, 0.0f);
                                if ((32768 & i3) != 0) {
                                    i = -nm.M(6.0f);
                                } else if ((i3 & 16384) != 0) {
                                    i = nm.M(2.0f);
                                } else {
                                    i = 0;
                                }
                                if (i != 0) {
                                    if (i > 0) {
                                        f = 5.0f;
                                    } else {
                                        f = -2.0f;
                                    }
                                    i2 = nm.M(f) + i;
                                } else {
                                    i2 = 0;
                                }
                                ed6Var.o = i2;
                                layout.getSelectionPath(spanStart, spanEnd, ed6Var);
                            }
                        }
                    }
                    if (ed6Var != null) {
                        ed6Var.n = true;
                    }
                    this.v2 = ed6Var;
                }
            }
        }
        if (this.v2 != null) {
            if (this.w2 == null) {
                Paint paint = new Paint(1);
                this.w2 = paint;
                paint.setPathEffect(ed6.c());
            }
            this.w2.setColor(yle.u0(yle.E6, this.k2) & 872415231);
            canvas.save();
            canvas.translate(getPaddingLeft(), this.S);
            canvas.drawPath(this.v2, this.w2);
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 67 && this.i2 != null) {
            this.C2 = SystemClock.uptimeMillis();
            if (length() == 0) {
                this.i2.q0();
                return true;
            } else if (getSelectionStart() == 0 && getSelectionEnd() == 0 && this.i2.p0(this)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        vp9 vp9Var = this.i2;
        if (vp9Var != null) {
            vp9Var.D(this, i, i2);
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        O();
    }

    @Override
    public final boolean onTextContextMenuItem(int i) {
        vp9 vp9Var;
        vp9 vp9Var2;
        if (i != 16908319 || (vp9Var2 = this.i2) == null || !vp9Var2.h()) {
            if (i == 16908322 && (vp9Var = this.i2) != null && vp9Var.M(this)) {
                return true;
            }
            return super.onTextContextMenuItem(i);
        }
        return true;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        boolean z;
        boolean z2;
        if (motionEvent.getAction() == 0 && this.i2 != null && isEnabled() && isFocusable()) {
            this.i2.a(this);
        }
        if (!this.q2) {
            int action = motionEvent.getAction();
            ot6 ot6Var = null;
            rp9 rp9Var = this.R2;
            int i = 0;
            if (action == 0) {
                this.L2 = motionEvent.getX();
                this.M2 = motionEvent.getY();
                this.N2 = motionEvent.getEventTime();
                ts9 M = M(motionEvent.getX(), motionEvent.getY());
                this.P2 = M;
                if (M != null && this.j2 != null) {
                    this.Q2 = false;
                    M.b().a.m(true);
                    nm.r(rp9Var);
                    nm.i3(rp9Var, ViewConfiguration.getLongPressTimeout());
                    return true;
                }
                this.P2 = null;
            } else {
                ts9 ts9Var = this.P2;
                if (ts9Var != null) {
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (motionEvent.getAction() != 3 && M(motionEvent.getX(), motionEvent.getY()) == ts9Var) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2 || z) {
                        ts9Var.b().a.m(false);
                        nm.r(rp9Var);
                    }
                    if (z) {
                        this.P2 = null;
                        if (!this.Q2 && z2 && motionEvent.getAction() == 1) {
                            ((gr9) this.j2).a(this, ts9Var, false);
                        }
                        this.Q2 = false;
                    }
                    return true;
                } else if (motionEvent.getAction() == 1) {
                    if (this.O2 == 0) {
                        this.O2 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                    }
                    float x = motionEvent.getX() - this.L2;
                    float y = motionEvent.getY() - this.M2;
                    float f2 = (y * y) + (x * x);
                    int i2 = this.O2;
                    if (f2 <= i2 * i2 && motionEvent.getEventTime() - this.N2 < ViewConfiguration.getLongPressTimeout()) {
                        float x2 = motionEvent.getX();
                        float y2 = motionEvent.getY();
                        Layout layout = getLayout();
                        Editable text = getText();
                        if (layout != null && text != null && text.length() != 0) {
                            int lineForVertical = layout.getLineForVertical((int) ((y2 - getTotalPaddingTop()) + getScrollY()));
                            float totalPaddingLeft = (x2 - getTotalPaddingLeft()) + getScrollX();
                            if (totalPaddingLeft >= layout.getLineLeft(lineForVertical) - nm.M(2.0f) && totalPaddingLeft <= layout.getLineRight(lineForVertical) + nm.M(2.0f)) {
                                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, totalPaddingLeft);
                                ot6[] ot6VarArr = (ot6[]) text.getSpans(Math.max(0, offsetForHorizontal - 1), Math.min(text.length(), offsetForHorizontal + 1), ot6.class);
                                int length = ot6VarArr.length;
                                while (true) {
                                    if (i >= length) {
                                        break;
                                    }
                                    ot6 ot6Var2 = ot6VarArr[i];
                                    int spanStart = text.getSpanStart(ot6Var2);
                                    int spanEnd = text.getSpanEnd(ot6Var2);
                                    if (spanStart >= 0 && spanEnd >= 0) {
                                        float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                        if (spanEnd <= text.length()) {
                                            f = layout.getPrimaryHorizontal(spanEnd);
                                        } else {
                                            f = primaryHorizontal;
                                        }
                                        if (totalPaddingLeft >= Math.min(primaryHorizontal, f) - nm.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, f) + nm.M(2.0f)) {
                                            ot6Var = ot6Var2;
                                            break;
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        if (ot6Var != null) {
                            i92.p0(getContext(), ot6Var.a, new yn9(this, ot6Var, (byte) 1), this.k2);
                            return true;
                        }
                    }
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAccentHint(boolean z) {
        if (this.p2 == z) {
            return;
        }
        this.p2 = z;
        this.H2 = true;
        updateColors();
    }

    public void setAllowNewlines(boolean z) {
        this.r2 = z;
    }

    public void setAutoBold(boolean z) {
        this.u2 = z;
    }

    public void setBlock(TL_iv.PageBlock pageBlock) {
        this.B2 = pageBlock;
    }

    public void setCenterEmptyHint(boolean z) {
        if (this.s2 == z) {
            return;
        }
        this.s2 = z;
        if (z) {
            O();
            return;
        }
        int M = nm.M(2.0f);
        setPadding(M, getPaddingTop(), M, getPaddingBottom());
    }

    @Override
    public void setGravity(int i) {
        if (!this.t2) {
            this.s2 = false;
        }
        super.setGravity(i);
    }

    public void setInlineButtonClickListener(up9 up9Var) {
        this.j2 = up9Var;
    }

    public void setInlineButtonContext(int i) {
        this.l2 = i;
        K();
    }

    @Override
    public void setInputType(int i) {
        InputMethodManager inputMethodManager;
        if (getInputType() == i) {
            this.D2 = -1;
        } else if (isFocused() && SystemClock.uptimeMillis() - this.C2 < 500) {
            if (this.D2 < 0) {
                postDelayed(this.E2, 500L);
            }
            this.D2 = i;
        } else {
            this.D2 = -1;
            super.setInputType(i);
            if (isFocused() && (inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method")) != null) {
                inputMethodManager.restartInput(this);
            }
        }
    }

    public void setListener(vp9 vp9Var) {
        this.i2 = vp9Var;
    }

    public void setLocked(boolean z) {
        f52 f52Var;
        boolean z2;
        if (this.q2 == z) {
            return;
        }
        this.q2 = z;
        InputFilter[] filters = getFilters();
        int length = filters.length;
        int i = 0;
        while (true) {
            f52Var = this.A2;
            if (i < length) {
                if (filters[i] == f52Var) {
                    z2 = true;
                    break;
                }
                i++;
            } else {
                z2 = false;
                break;
            }
        }
        if (z && !z2) {
            InputFilter[] inputFilterArr = new InputFilter[filters.length + 1];
            System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
            inputFilterArr[filters.length] = f52Var;
            setFilters(inputFilterArr);
        }
        boolean z3 = !z;
        setAllowDrawCursor(z3);
        setCursorVisible(z3);
    }

    public void setSoftEnterNewline(boolean z) {
        this.o2 = z;
    }

    @Override
    public void setTextColor(int i) {
        super.setTextColor(i);
        if (!this.I2) {
            this.G2 = true;
        }
    }

    public void setTextColorKey(int i) {
        this.F2 = i;
        this.G2 = false;
        updateColors();
    }

    public void setTextSilently(CharSequence charSequence) {
        this.m2 = true;
        setText(charSequence);
        K();
        setSelection(length());
        this.m2 = false;
    }

    @Override
    public final void updateColors() {
        int u0;
        int u02;
        this.I2 = true;
        try {
            boolean z = this.G2;
            ule uleVar = this.k2;
            if (!z && getCurrentTextColor() != (u02 = yle.u0(this.F2, uleVar))) {
                setTextColor(u02);
            }
            if (this.H2 || getCurrentHintTextColor() == this.J2) {
                this.H2 = false;
                if (this.p2) {
                    u0 = yle.q1(0.5f, yle.u0(yle.xi, uleVar));
                } else {
                    u0 = yle.u0(yle.B6, uleVar);
                }
                this.J2 = u0;
                int currentHintTextColor = getCurrentHintTextColor();
                int i = this.J2;
                if (currentHintTextColor != i) {
                    setHintTextColor(i);
                }
            }
            this.I2 = false;
            int u03 = yle.u0(yle.Rc, uleVar);
            if (getLinkTextColors() == null || getLinkTextColors().getDefaultColor() != u03) {
                setLinkTextColor(u03);
            }
            setCursorColor(yle.u0(yle.A6, uleVar));
            setHandlesColor(yle.u0(yle.f6, uleVar));
            boolean g1 = yle.g1();
            tp9 tp9Var = this.K2;
            if (!g1) {
                removeCallbacks(tp9Var);
                K();
                return;
            }
            removeCallbacks(tp9Var);
            postDelayed(tp9Var, 100L);
        } catch (Throwable th) {
            this.I2 = false;
            throw th;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
    }
}
