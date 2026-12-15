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
public final class yo9 extends xw3 implements vxb {
    public int A2;
    public final vo9 B2;
    public int C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public int G2;
    public final vo9 H2;
    public float I2;
    public float J2;
    public long K2;
    public int L2;
    public xr9 M2;
    public boolean N2;
    public final so9 O2;
    public xo9 f2;
    public wo9 g2;
    public final yxb h2;
    public int i2;
    public boolean j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public boolean p2;
    public boolean q2;
    public boolean r2;
    public vc6 s2;
    public Paint t2;
    public Layout u2;
    public int v2;
    public boolean w2;
    public final l52 x2;
    public TL_iv.PageBlock y2;
    public long z2;

    public yo9(Context context, yxb yxbVar) {
        super(context, yxbVar);
        boolean z;
        this.i2 = dlc.t0;
        this.v2 = -1;
        this.w2 = true;
        this.x2 = new l52(this, (byte) 1);
        this.A2 = -1;
        this.B2 = new vo9(this, (byte) 0);
        this.C2 = cyb.A6;
        this.H2 = new vo9(this, (byte) 1);
        this.O2 = new so9(this, (byte) 0);
        this.h2 = yxbVar;
        this.d2 = true;
        setBackground(null);
        setCursorWidth(1.5f);
        setGravity(8388659);
        setInputType(getInputType() | 147456);
        setImeOptions(5);
        f78 f78Var = new f78((byte) 3);
        ym2 ym2Var = new ym2(this, (byte) 1);
        setCustomSelectionActionModeCallback(f78Var);
        setCustomInsertionActionModeCallback(ym2Var);
        setOnLongClickListener(new yt(this, (byte) 12));
        if (length() == 0) {
            z = true;
        } else {
            z = false;
        }
        setLongClickable(z);
        setOnEditorActionListener(new t6(this, (byte) 22));
        addTextChangedListener(new uo9(this));
        this.D2 = false;
        this.E2 = true;
        updateColors();
    }

    @Override
    public final mic C(String str) {
        return hv9.k(str);
    }

    public final void K() {
        Editable text = getText();
        if (text != null) {
            xr9[] xr9VarArr = (xr9[]) text.getSpans(0, text.length(), xr9.class);
            for (xr9 xr9Var : xr9VarArr) {
                xr9Var.d(text);
            }
            for (xr9 xr9Var2 : xr9VarArr) {
                xr9Var2.a(this.i2, this.h2, this);
            }
        }
    }

    public final void L() {
        zo4 zo4Var = this.Z0;
        if (zo4Var != null) {
            try {
                zo4Var.finish();
            } catch (Exception unused) {
            }
        }
    }

    public final xr9 M(float f, float f2) {
        int totalPaddingTop;
        xr9[] xr9VarArr;
        Layout layout = getLayout();
        Editable text = getText();
        if (layout != null && text != null && text.length() != 0 && (totalPaddingTop = (int) ((f2 - getTotalPaddingTop()) + getScrollY())) >= 0 && totalPaddingTop <= layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(totalPaddingTop);
            float totalPaddingLeft = (f - getTotalPaddingLeft()) + getScrollX();
            for (xr9 xr9Var : (xr9[]) text.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), xr9.class)) {
                int spanStart = text.getSpanStart(xr9Var);
                int spanEnd = text.getSpanEnd(xr9Var);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
                    if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - bm.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + bm.M(2.0f)) {
                        return xr9Var;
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
        this.k2 = true;
        getText().replace(max, max2, "\n");
        this.k2 = false;
        setSelection(max + 1);
    }

    public final void O() {
        if (!this.p2) {
            return;
        }
        this.q2 = true;
        int M = bm.M(2.0f);
        CharSequence hint = getHint();
        if (length() == 0 && getWidth() > 0 && !TextUtils.isEmpty(hint)) {
            int max = Math.max(0, Math.round(((getWidth() - (M << 1)) - getPaint().measureText(hint.toString())) / 2.0f));
            super.setGravity(51);
            setPadding(max + M, getPaddingTop(), M, getPaddingBottom());
        } else {
            super.setGravity(17);
            setPadding(M, getPaddingTop(), M, getPaddingBottom());
        }
        this.q2 = false;
    }

    public final void P() {
        xo9 xo9Var = this.f2;
        if (xo9Var != null) {
            xo9Var.d(this);
        }
        requestFocus();
        bm.H3(this);
    }

    public final void Q() {
        L();
        if (isFocused()) {
            clearFocus();
        }
        P();
        L();
        post(new so9(this, (byte) 1));
    }

    @Override
    public final void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            hv9.o(text, i2, min, i, true, this.y2);
            if ((i & 256) != 0) {
                h();
            }
            vw3 vw3Var = this.U1;
            if (vw3Var != null) {
                vw3Var.e();
            }
            this.w2 = true;
            invalidate();
        }
    }

    @Override
    public final void b(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            if ((i & 1) != 0) {
                this.r2 = false;
            }
            hv9.o(text, i2, min, i, false, this.y2);
            if ((i & 256) != 0) {
                h();
            }
            vw3 vw3Var = this.U1;
            if (vw3Var != null) {
                vw3Var.e();
            }
            this.w2 = true;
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
        return hv9.q(max, min, text);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z;
        xo9 xo9Var;
        if (keyEvent.getKeyCode() == 61) {
            if (keyEvent.getAction() == 0 && (xo9Var = this.f2) != null) {
                xo9Var.O1(keyEvent.isShiftPressed());
                return true;
            }
        } else {
            int keyCode = keyEvent.getKeyCode();
            if ((keyCode == 66 || keyCode == 160) && this.f2 != null && !this.o2) {
                if (keyEvent.getAction() == 0) {
                    if ((keyEvent.getFlags() & 2) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.l2 && (z || keyEvent.isShiftPressed())) {
                        N();
                        return true;
                    }
                    this.f2.F1(this);
                }
            } else {
                return super.dispatchKeyEvent(keyEvent);
            }
        }
        return true;
    }

    @Override
    public yxb getResourcesProvider() {
        return this.h2;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K();
    }

    @Override
    public final void onDetachedFromWindow() {
        xr9[] xr9VarArr;
        bm.r(this.O2);
        this.M2 = null;
        this.N2 = false;
        Editable text = getText();
        if (text != null) {
            for (xr9 xr9Var : (xr9[]) text.getSpans(0, text.length(), xr9.class)) {
                bt9 bt9Var = xr9Var.b;
                if (bt9Var != null && xr9Var.c == this) {
                    bt9Var.h = null;
                    bt9Var.a.a.h(this);
                    xr9Var.c = null;
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        wwb[] wwbVarArr;
        int i;
        int i2;
        float f;
        Layout layout = getLayout();
        vc6 vc6Var = null;
        if (layout == null) {
            this.s2 = null;
            this.u2 = null;
            this.v2 = -1;
        } else {
            CharSequence text = layout.getText();
            if (this.w2 || layout != this.u2 || text.length() != this.v2) {
                this.w2 = false;
                this.u2 = layout;
                this.v2 = text.length();
                this.s2 = null;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    for (wwb wwbVar : (wwb[]) spanned.getSpans(0, spanned.length(), wwb.class)) {
                        int i3 = wwbVar.b.a;
                        if ((65536 & i3) != 0) {
                            int spanStart = spanned.getSpanStart(wwbVar);
                            int spanEnd = spanned.getSpanEnd(wwbVar);
                            if (spanStart >= 0 && spanEnd > spanStart) {
                                if (vc6Var == null) {
                                    vc6Var = new vc6(true);
                                    vc6Var.n = false;
                                }
                                vc6Var.d(layout, spanStart, 0.0f);
                                if ((32768 & i3) != 0) {
                                    i = -bm.M(6.0f);
                                } else if ((i3 & 16384) != 0) {
                                    i = bm.M(2.0f);
                                } else {
                                    i = 0;
                                }
                                if (i != 0) {
                                    if (i > 0) {
                                        f = 5.0f;
                                    } else {
                                        f = -2.0f;
                                    }
                                    i2 = bm.M(f) + i;
                                } else {
                                    i2 = 0;
                                }
                                vc6Var.o = i2;
                                layout.getSelectionPath(spanStart, spanEnd, vc6Var);
                            }
                        }
                    }
                    if (vc6Var != null) {
                        vc6Var.n = true;
                    }
                    this.s2 = vc6Var;
                }
            }
        }
        if (this.s2 != null) {
            if (this.t2 == null) {
                Paint paint = new Paint(1);
                this.t2 = paint;
                paint.setPathEffect(vc6.c());
            }
            this.t2.setColor(cyb.u0(cyb.E6, this.h2) & 872415231);
            canvas.save();
            canvas.translate(getPaddingLeft(), this.P);
            canvas.drawPath(this.s2, this.t2);
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 67 && this.f2 != null) {
            this.z2 = SystemClock.uptimeMillis();
            if (length() == 0) {
                this.f2.v0();
                return true;
            } else if (getSelectionStart() == 0 && getSelectionEnd() == 0 && this.f2.s0(this)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        xo9 xo9Var = this.f2;
        if (xo9Var != null) {
            xo9Var.I(this, i, i2);
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        O();
    }

    @Override
    public final boolean onTextContextMenuItem(int i) {
        xo9 xo9Var;
        xo9 xo9Var2;
        if (i != 16908319 || (xo9Var2 = this.f2) == null || !xo9Var2.l()) {
            if (i == 16908322 && (xo9Var = this.f2) != null && xo9Var.U(this)) {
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
        if (motionEvent.getAction() == 0 && this.f2 != null && isEnabled() && isFocusable()) {
            this.f2.d(this);
        }
        if (!this.n2) {
            int action = motionEvent.getAction();
            fs6 fs6Var = null;
            so9 so9Var = this.O2;
            if (action == 0) {
                this.I2 = motionEvent.getX();
                this.J2 = motionEvent.getY();
                this.K2 = motionEvent.getEventTime();
                xr9 M = M(motionEvent.getX(), motionEvent.getY());
                this.M2 = M;
                if (M != null && this.g2 != null) {
                    this.N2 = false;
                    M.b().a.n(true);
                    bm.r(so9Var);
                    bm.g3(so9Var, ViewConfiguration.getLongPressTimeout());
                    return true;
                }
                this.M2 = null;
            } else {
                xr9 xr9Var = this.M2;
                if (xr9Var != null) {
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (motionEvent.getAction() != 3 && M(motionEvent.getX(), motionEvent.getY()) == xr9Var) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2 || z) {
                        xr9Var.b().a.n(false);
                        bm.r(so9Var);
                    }
                    if (z) {
                        this.M2 = null;
                        if (!this.N2 && z2 && motionEvent.getAction() == 1) {
                            ((kq9) this.g2).a(this, xr9Var, false);
                        }
                        this.N2 = false;
                    }
                    return true;
                } else if (motionEvent.getAction() == 1) {
                    if (this.L2 == 0) {
                        this.L2 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                    }
                    float x = motionEvent.getX() - this.I2;
                    float y = motionEvent.getY() - this.J2;
                    float f2 = (y * y) + (x * x);
                    int i = this.L2;
                    if (f2 <= i * i && motionEvent.getEventTime() - this.K2 < ViewConfiguration.getLongPressTimeout()) {
                        float x2 = motionEvent.getX();
                        float y2 = motionEvent.getY();
                        Layout layout = getLayout();
                        Editable text = getText();
                        if (layout != null && text != null && text.length() != 0) {
                            int lineForVertical = layout.getLineForVertical((int) ((y2 - getTotalPaddingTop()) + getScrollY()));
                            float totalPaddingLeft = (x2 - getTotalPaddingLeft()) + getScrollX();
                            if (totalPaddingLeft >= layout.getLineLeft(lineForVertical) - bm.M(2.0f) && totalPaddingLeft <= layout.getLineRight(lineForVertical) + bm.M(2.0f)) {
                                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, totalPaddingLeft);
                                fs6[] fs6VarArr = (fs6[]) text.getSpans(Math.max(0, offsetForHorizontal - 1), Math.min(text.length(), offsetForHorizontal + 1), fs6.class);
                                int length = fs6VarArr.length;
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= length) {
                                        break;
                                    }
                                    fs6 fs6Var2 = fs6VarArr[i2];
                                    int spanStart = text.getSpanStart(fs6Var2);
                                    int spanEnd = text.getSpanEnd(fs6Var2);
                                    if (spanStart >= 0 && spanEnd >= 0) {
                                        float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                        if (spanEnd <= text.length()) {
                                            f = layout.getPrimaryHorizontal(spanEnd);
                                        } else {
                                            f = primaryHorizontal;
                                        }
                                        if (totalPaddingLeft >= Math.min(primaryHorizontal, f) - bm.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, f) + bm.M(2.0f)) {
                                            fs6Var = fs6Var2;
                                            break;
                                        }
                                    }
                                    i2++;
                                }
                            }
                        }
                        if (fs6Var != null) {
                            q92.p0(getContext(), fs6Var.a, new to9(this, fs6Var, (byte) 0), this.h2);
                            return true;
                        }
                    }
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAccentHint(boolean z) {
        if (this.m2 == z) {
            return;
        }
        this.m2 = z;
        this.E2 = true;
        updateColors();
    }

    public void setAllowNewlines(boolean z) {
        this.o2 = z;
    }

    public void setAutoBold(boolean z) {
        this.r2 = z;
    }

    public void setBlock(TL_iv.PageBlock pageBlock) {
        this.y2 = pageBlock;
    }

    public void setCenterEmptyHint(boolean z) {
        if (this.p2 == z) {
            return;
        }
        this.p2 = z;
        if (z) {
            O();
            return;
        }
        int M = bm.M(2.0f);
        setPadding(M, getPaddingTop(), M, getPaddingBottom());
    }

    @Override
    public void setGravity(int i) {
        if (!this.q2) {
            this.p2 = false;
        }
        super.setGravity(i);
    }

    public void setInlineButtonClickListener(wo9 wo9Var) {
        this.g2 = wo9Var;
    }

    public void setInlineButtonContext(int i) {
        this.i2 = i;
        K();
    }

    @Override
    public void setInputType(int i) {
        InputMethodManager inputMethodManager;
        if (getInputType() == i) {
            this.A2 = -1;
        } else if (isFocused() && SystemClock.uptimeMillis() - this.z2 < 500) {
            if (this.A2 < 0) {
                postDelayed(this.B2, 500L);
            }
            this.A2 = i;
        } else {
            this.A2 = -1;
            super.setInputType(i);
            if (isFocused() && (inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method")) != null) {
                inputMethodManager.restartInput(this);
            }
        }
    }

    public void setListener(xo9 xo9Var) {
        this.f2 = xo9Var;
    }

    public void setLocked(boolean z) {
        l52 l52Var;
        boolean z2;
        if (this.n2 == z) {
            return;
        }
        this.n2 = z;
        InputFilter[] filters = getFilters();
        int length = filters.length;
        int i = 0;
        while (true) {
            l52Var = this.x2;
            if (i < length) {
                if (filters[i] == l52Var) {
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
            inputFilterArr[filters.length] = l52Var;
            setFilters(inputFilterArr);
        }
        boolean z3 = !z;
        setAllowDrawCursor(z3);
        setCursorVisible(z3);
    }

    public void setSoftEnterNewline(boolean z) {
        this.l2 = z;
    }

    @Override
    public void setTextColor(int i) {
        super.setTextColor(i);
        if (!this.F2) {
            this.D2 = true;
        }
    }

    public void setTextColorKey(int i) {
        this.C2 = i;
        this.D2 = false;
        updateColors();
    }

    public void setTextSilently(CharSequence charSequence) {
        this.j2 = true;
        setText(charSequence);
        K();
        setSelection(length());
        this.j2 = false;
    }

    @Override
    public final void updateColors() {
        int u0;
        int u02;
        this.F2 = true;
        try {
            boolean z = this.D2;
            yxb yxbVar = this.h2;
            if (!z && getCurrentTextColor() != (u02 = cyb.u0(this.C2, yxbVar))) {
                setTextColor(u02);
            }
            if (this.E2 || getCurrentHintTextColor() == this.G2) {
                this.E2 = false;
                if (this.m2) {
                    u0 = cyb.p1(0.5f, cyb.u0(cyb.xi, yxbVar));
                } else {
                    u0 = cyb.u0(cyb.B6, yxbVar);
                }
                this.G2 = u0;
                int currentHintTextColor = getCurrentHintTextColor();
                int i = this.G2;
                if (currentHintTextColor != i) {
                    setHintTextColor(i);
                }
            }
            this.F2 = false;
            int u03 = cyb.u0(cyb.Rc, yxbVar);
            if (getLinkTextColors() == null || getLinkTextColors().getDefaultColor() != u03) {
                setLinkTextColor(u03);
            }
            setCursorColor(cyb.u0(cyb.A6, yxbVar));
            setHandlesColor(cyb.u0(cyb.f6, yxbVar));
            boolean f1 = cyb.f1();
            vo9 vo9Var = this.H2;
            if (!f1) {
                removeCallbacks(vo9Var);
                K();
                return;
            }
            removeCallbacks(vo9Var);
            postDelayed(vo9Var, 100L);
        } catch (Throwable th) {
            this.F2 = false;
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
