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
public final class yv9 extends lz3 implements c6c {
    public final n62 A2;
    public TL_iv.PageBlock B2;
    public long C2;
    public int D2;
    public final vv9 E2;
    public int F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public int J2;
    public final vv9 K2;
    public float L2;
    public float M2;
    public long N2;
    public int O2;
    public yy9 P2;
    public boolean Q2;
    public final sv9 R2;
    public xv9 i2;
    public wv9 j2;
    public final f6c k2;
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
    public ci6 v2;
    public Paint w2;
    public Layout x2;
    public int y2;
    public boolean z2;

    public yv9(Context context, f6c f6cVar) {
        super(context, f6cVar);
        boolean z;
        this.l2 = ztc.w0;
        this.y2 = -1;
        this.z2 = true;
        this.A2 = new n62(this, (byte) 1);
        this.D2 = -1;
        this.E2 = new vv9(this, (byte) 0);
        this.F2 = j6c.A6;
        this.K2 = new vv9(this, (byte) 1);
        this.R2 = new sv9(this, (byte) 0);
        this.k2 = f6cVar;
        this.g2 = true;
        setBackground(null);
        setCursorWidth(1.5f);
        setGravity(8388659);
        setInputType(getInputType() | 147456);
        setImeOptions(5);
        xd8 xd8Var = new xd8((byte) 3);
        bo2 bo2Var = new bo2(this, (byte) 1);
        setCustomSelectionActionModeCallback(xd8Var);
        setCustomInsertionActionModeCallback(bo2Var);
        setOnLongClickListener(new au(this, (byte) 13));
        if (length() == 0) {
            z = true;
        } else {
            z = false;
        }
        setLongClickable(z);
        setOnEditorActionListener(new t6(this, (byte) 22));
        addTextChangedListener(new uv9(this));
        this.G2 = false;
        this.H2 = true;
        updateColors();
    }

    @Override
    public final frc C(String str) {
        return i2a.k(str);
    }

    public final void K() {
        Editable text = getText();
        if (text != null) {
            yy9[] yy9VarArr = (yy9[]) text.getSpans(0, text.length(), yy9.class);
            for (yy9 yy9Var : yy9VarArr) {
                yy9Var.d(text);
            }
            for (yy9 yy9Var2 : yy9VarArr) {
                yy9Var2.a(this.l2, this.k2, this);
            }
        }
    }

    public final void L() {
        ss4 ss4Var = this.c1;
        if (ss4Var != null) {
            try {
                ss4Var.finish();
            } catch (Exception unused) {
            }
        }
    }

    public final yy9 M(float f, float f2) {
        int totalPaddingTop;
        yy9[] yy9VarArr;
        Layout layout = getLayout();
        Editable text = getText();
        if (layout != null && text != null && text.length() != 0 && (totalPaddingTop = (int) ((f2 - getTotalPaddingTop()) + getScrollY())) >= 0 && totalPaddingTop <= layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(totalPaddingTop);
            float totalPaddingLeft = (f - getTotalPaddingLeft()) + getScrollX();
            for (yy9 yy9Var : (yy9[]) text.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), yy9.class)) {
                int spanStart = text.getSpanStart(yy9Var);
                int spanEnd = text.getSpanEnd(yy9Var);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
                    if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - cm.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + cm.M(2.0f)) {
                        return yy9Var;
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
        int M = cm.M(2.0f);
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
        xv9 xv9Var = this.i2;
        if (xv9Var != null) {
            xv9Var.a(this);
        }
        requestFocus();
        cm.H3(this);
    }

    public final void Q() {
        L();
        if (isFocused()) {
            clearFocus();
        }
        P();
        L();
        post(new sv9(this, (byte) 1));
    }

    @Override
    public final void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            i2a.o(text, i2, min, i, true, this.B2);
            if ((i & 256) != 0) {
                h();
            }
            jz3 jz3Var = this.X1;
            if (jz3Var != null) {
                jz3Var.i();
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
            i2a.o(text, i2, min, i, false, this.B2);
            if ((i & 256) != 0) {
                h();
            }
            jz3 jz3Var = this.X1;
            if (jz3Var != null) {
                jz3Var.i();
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
        return i2a.q(max, min, text);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z;
        xv9 xv9Var;
        if (keyEvent.getKeyCode() == 61) {
            if (keyEvent.getAction() == 0 && (xv9Var = this.i2) != null) {
                xv9Var.N1(keyEvent.isShiftPressed());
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
                    this.i2.F1(this);
                }
            } else {
                return super.dispatchKeyEvent(keyEvent);
            }
        }
        return true;
    }

    @Override
    public f6c getResourcesProvider() {
        return this.k2;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K();
    }

    @Override
    public final void onDetachedFromWindow() {
        yy9[] yy9VarArr;
        cm.r(this.R2);
        this.P2 = null;
        this.Q2 = false;
        Editable text = getText();
        if (text != null) {
            for (yy9 yy9Var : (yy9[]) text.getSpans(0, text.length(), yy9.class)) {
                b0a b0aVar = yy9Var.b;
                if (b0aVar != null && yy9Var.c == this) {
                    b0aVar.h = null;
                    b0aVar.a.a.h(this);
                    yy9Var.c = null;
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        b5c[] b5cVarArr;
        int i;
        int i2;
        float f;
        Layout layout = getLayout();
        ci6 ci6Var = null;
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
                    for (b5c b5cVar : (b5c[]) spanned.getSpans(0, spanned.length(), b5c.class)) {
                        int i3 = b5cVar.b.a;
                        if ((65536 & i3) != 0) {
                            int spanStart = spanned.getSpanStart(b5cVar);
                            int spanEnd = spanned.getSpanEnd(b5cVar);
                            if (spanStart >= 0 && spanEnd > spanStart) {
                                if (ci6Var == null) {
                                    ci6Var = new ci6(true);
                                    ci6Var.n = false;
                                }
                                ci6Var.d(layout, spanStart, 0.0f);
                                if ((32768 & i3) != 0) {
                                    i = -cm.M(6.0f);
                                } else if ((i3 & 16384) != 0) {
                                    i = cm.M(2.0f);
                                } else {
                                    i = 0;
                                }
                                if (i != 0) {
                                    if (i > 0) {
                                        f = 5.0f;
                                    } else {
                                        f = -2.0f;
                                    }
                                    i2 = cm.M(f) + i;
                                } else {
                                    i2 = 0;
                                }
                                ci6Var.o = i2;
                                layout.getSelectionPath(spanStart, spanEnd, ci6Var);
                            }
                        }
                    }
                    if (ci6Var != null) {
                        ci6Var.n = true;
                    }
                    this.v2 = ci6Var;
                }
            }
        }
        if (this.v2 != null) {
            if (this.w2 == null) {
                Paint paint = new Paint(1);
                this.w2 = paint;
                paint.setPathEffect(ci6.c());
            }
            this.w2.setColor(j6c.u0(j6c.E6, this.k2) & 872415231);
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
                this.i2.x0();
                return true;
            } else if (getSelectionStart() == 0 && getSelectionEnd() == 0 && this.i2.w0(this)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        xv9 xv9Var = this.i2;
        if (xv9Var != null) {
            xv9Var.F(this, i, i2);
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        O();
    }

    @Override
    public final boolean onTextContextMenuItem(int i) {
        xv9 xv9Var;
        xv9 xv9Var2;
        if (i != 16908319 || (xv9Var2 = this.i2) == null || !xv9Var2.l()) {
            if (i == 16908322 && (xv9Var = this.i2) != null && xv9Var.N(this)) {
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
            cy6 cy6Var = null;
            sv9 sv9Var = this.R2;
            if (action == 0) {
                this.L2 = motionEvent.getX();
                this.M2 = motionEvent.getY();
                this.N2 = motionEvent.getEventTime();
                yy9 M = M(motionEvent.getX(), motionEvent.getY());
                this.P2 = M;
                if (M != null && this.j2 != null) {
                    this.Q2 = false;
                    M.b().a.m(true);
                    cm.r(sv9Var);
                    cm.g3(sv9Var, ViewConfiguration.getLongPressTimeout());
                    return true;
                }
                this.P2 = null;
            } else {
                yy9 yy9Var = this.P2;
                if (yy9Var != null) {
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (motionEvent.getAction() != 3 && M(motionEvent.getX(), motionEvent.getY()) == yy9Var) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2 || z) {
                        yy9Var.b().a.m(false);
                        cm.r(sv9Var);
                    }
                    if (z) {
                        this.P2 = null;
                        if (!this.Q2 && z2 && motionEvent.getAction() == 1) {
                            ((jx9) this.j2).a(this, yy9Var, false);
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
                    int i = this.O2;
                    if (f2 <= i * i && motionEvent.getEventTime() - this.N2 < ViewConfiguration.getLongPressTimeout()) {
                        float x2 = motionEvent.getX();
                        float y2 = motionEvent.getY();
                        Layout layout = getLayout();
                        Editable text = getText();
                        if (layout != null && text != null && text.length() != 0) {
                            int lineForVertical = layout.getLineForVertical((int) ((y2 - getTotalPaddingTop()) + getScrollY()));
                            float totalPaddingLeft = (x2 - getTotalPaddingLeft()) + getScrollX();
                            if (totalPaddingLeft >= layout.getLineLeft(lineForVertical) - cm.M(2.0f) && totalPaddingLeft <= layout.getLineRight(lineForVertical) + cm.M(2.0f)) {
                                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, totalPaddingLeft);
                                cy6[] cy6VarArr = (cy6[]) text.getSpans(Math.max(0, offsetForHorizontal - 1), Math.min(text.length(), offsetForHorizontal + 1), cy6.class);
                                int length = cy6VarArr.length;
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= length) {
                                        break;
                                    }
                                    cy6 cy6Var2 = cy6VarArr[i2];
                                    int spanStart = text.getSpanStart(cy6Var2);
                                    int spanEnd = text.getSpanEnd(cy6Var2);
                                    if (spanStart >= 0 && spanEnd >= 0) {
                                        float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                        if (spanEnd <= text.length()) {
                                            f = layout.getPrimaryHorizontal(spanEnd);
                                        } else {
                                            f = primaryHorizontal;
                                        }
                                        if (totalPaddingLeft >= Math.min(primaryHorizontal, f) - cm.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, f) + cm.M(2.0f)) {
                                            cy6Var = cy6Var2;
                                            break;
                                        }
                                    }
                                    i2++;
                                }
                            }
                        }
                        if (cy6Var != null) {
                            ta2.o0(getContext(), cy6Var.a, new tv9(this, cy6Var, (byte) 0), this.k2);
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
        int M = cm.M(2.0f);
        setPadding(M, getPaddingTop(), M, getPaddingBottom());
    }

    @Override
    public void setGravity(int i) {
        if (!this.t2) {
            this.s2 = false;
        }
        super.setGravity(i);
    }

    public void setInlineButtonClickListener(wv9 wv9Var) {
        this.j2 = wv9Var;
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

    public void setListener(xv9 xv9Var) {
        this.i2 = xv9Var;
    }

    public void setLocked(boolean z) {
        n62 n62Var;
        boolean z2;
        if (this.q2 == z) {
            return;
        }
        this.q2 = z;
        InputFilter[] filters = getFilters();
        int length = filters.length;
        int i = 0;
        while (true) {
            n62Var = this.A2;
            if (i < length) {
                if (filters[i] == n62Var) {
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
            inputFilterArr[filters.length] = n62Var;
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
            f6c f6cVar = this.k2;
            if (!z && getCurrentTextColor() != (u02 = j6c.u0(this.F2, f6cVar))) {
                setTextColor(u02);
            }
            if (this.H2 || getCurrentHintTextColor() == this.J2) {
                this.H2 = false;
                if (this.p2) {
                    u0 = j6c.p1(0.5f, j6c.u0(j6c.xi, f6cVar));
                } else {
                    u0 = j6c.u0(j6c.B6, f6cVar);
                }
                this.J2 = u0;
                int currentHintTextColor = getCurrentHintTextColor();
                int i = this.J2;
                if (currentHintTextColor != i) {
                    setHintTextColor(i);
                }
            }
            this.I2 = false;
            int u03 = j6c.u0(j6c.Rc, f6cVar);
            if (getLinkTextColors() == null || getLinkTextColors().getDefaultColor() != u03) {
                setLinkTextColor(u03);
            }
            setCursorColor(j6c.u0(j6c.A6, f6cVar));
            setHandlesColor(j6c.u0(j6c.f6, f6cVar));
            boolean f1 = j6c.f1();
            vv9 vv9Var = this.K2;
            if (!f1) {
                removeCallbacks(vv9Var);
                K();
                return;
            }
            removeCallbacks(vv9Var);
            postDelayed(vv9Var, 100L);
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
