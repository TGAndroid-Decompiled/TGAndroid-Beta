package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.StyleSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public abstract class zs9 implements fp7 {
    public boolean E;
    public int F;
    public int G;
    public TLObject H;
    public boolean J;
    public e61 K;
    public hp7 L;
    public String M;
    public boolean N;
    public ft9 O;
    public float P;
    public int Q;
    public float R;
    public int S;
    public int V;
    public int W;
    public int X;
    public View Y;
    public final du9 a;
    public final Rect b;
    public final int c;
    public StaticLayout d;
    public float e;
    public int f;
    public int h;
    public int n;
    public CheckBoxBase r;
    public float s;
    public int w;
    public boolean x;
    public boolean y;
    public final RectF I = new RectF();
    public boolean T = true;
    public boolean U = true;

    public zs9(du9 du9Var, Rect rect, int i) {
        this.a = du9Var;
        this.b = new Rect(rect);
        this.c = (i - rect.left) - rect.right;
    }

    public static CharSequence i0(CharSequence charSequence) {
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        mwb[] mwbVarArr = (mwb[]) spanned.getSpans(0, spanned.length(), mwb.class);
        if (mwbVarArr != null && mwbVarArr.length != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            Arrays.sort(mwbVarArr, new kn(spanned, (byte) 2));
            for (mwb mwbVar : mwbVarArr) {
                int spanStart = spanned.getSpanStart(mwbVar);
                int spanEnd = spanned.getSpanEnd(mwbVar);
                if (spanStart >= 0 && spanEnd >= 0 && spanStart <= spanEnd && spanEnd <= spannableStringBuilder.length()) {
                    String str = mwbVar.a;
                    if (str == null) {
                        str = "";
                    }
                    spannableStringBuilder.replace(spanStart, spanEnd, (CharSequence) str);
                }
            }
            return spannableStringBuilder;
        }
        return charSequence;
    }

    public static void n(SpannableStringBuilder spannableStringBuilder, cu9 cu9Var, cu9[] cu9VarArr) {
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        if (cu9Var != null && (staticLayout2 = cu9Var.b) != null && !TextUtils.isEmpty(staticLayout2.getText())) {
            spannableStringBuilder.append(i0(staticLayout2.getText()));
        } else if (cu9VarArr != null) {
            for (cu9 cu9Var2 : cu9VarArr) {
                if (cu9Var2 != null && (staticLayout = cu9Var2.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                    if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                        spannableStringBuilder.append('\n');
                    }
                    spannableStringBuilder.append(i0(staticLayout.getText()));
                }
            }
        }
    }

    public float A() {
        return 1.0f;
    }

    public void B(int i, Rect rect) {
        int i2 = this.b.left;
        float f = this.P;
        rect.set(i2, (int) f, this.c + i2, (int) (f + J()));
    }

    public int D() {
        return 0;
    }

    public CharSequence E() {
        return null;
    }

    public CharSequence F(int i) {
        return null;
    }

    public final RectF G() {
        du9 du9Var = this.a;
        float textY = du9Var.E.getTextY() + this.P;
        Rect rect = this.b;
        float f = textY + rect.top;
        return new RectF(bm.M(4.0f) + (du9Var.E.getTextX() - du9Var.S), f, ((du9Var.E.getTextX() + du9Var.C) + du9Var.T) - bm.M(4.0f), ((J() + f) - rect.top) - rect.bottom);
    }

    public final boolean H() {
        TLObject tLObject = this.H;
        if (tLObject instanceof TL_iv.PageListItem) {
            return ((TL_iv.PageListItem) tLObject).checked;
        }
        if (tLObject instanceof TL_iv.PageListOrderedItem) {
            return ((TL_iv.PageListOrderedItem) tLObject).checked;
        }
        CheckBoxBase checkBoxBase = this.r;
        if (checkBoxBase != null && checkBoxBase.q) {
            return true;
        }
        return false;
    }

    public int I() {
        return 0;
    }

    public int J() {
        Rect rect = this.b;
        return bm.M(62.0f) + rect.top + rect.bottom;
    }

    public int K() {
        return L();
    }

    public int L() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    public rwb[] M() {
        return null;
    }

    public final boolean N(int i) {
        if (this.r != null && i == 0 && H()) {
            return true;
        }
        return false;
    }

    public final boolean P(int i) {
        if (this.r != null && i == 0 && !p()) {
            return false;
        }
        return true;
    }

    public final boolean Q(int i) {
        if ((this.r == null || i != 0) && (this instanceof ft9)) {
            return true;
        }
        return false;
    }

    public boolean R() {
        return false;
    }

    public final boolean S() {
        int indexOf;
        du9 du9Var = this.a;
        if (du9Var.h.isEmpty() || (indexOf = du9Var.g.indexOf(this)) < 0) {
            return false;
        }
        for (int i = 0; i < du9Var.h.size(); i++) {
            ws9 ws9Var = (ws9) du9Var.h.get(i);
            if (indexOf >= ws9Var.a && indexOf <= ws9Var.b) {
                return true;
            }
        }
        return false;
    }

    public final boolean T() {
        ft9 ft9Var = this.O;
        if (ft9Var == null) {
            return true;
        }
        if (!ft9Var.Z.open) {
            return false;
        }
        return ft9Var.T();
    }

    public boolean V(int i, View view) {
        return false;
    }

    public void Y(Canvas canvas, int i, float f) {
        X(canvas);
    }

    public boolean Z(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public Layout a() {
        return null;
    }

    public void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        rwb[] M = M();
        if (M != null) {
            for (rwb rwbVar : M) {
                if (rwbVar instanceof cu9) {
                    cu9 cu9Var = (cu9) rwbVar;
                    cu9Var.c = i - cu9Var.f;
                    cu9Var.d = i2;
                    cu9Var.e = i3;
                }
            }
        }
    }

    public final void b(boolean z) {
        b0(z);
    }

    public final void b0(boolean z) {
        View view = this.Y;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                parent.requestDisallowInterceptTouchEvent(z);
            }
        }
    }

    public final void c0(TLObject tLObject, boolean z) {
        this.H = tLObject;
        if (this.r == null) {
            CheckBoxBase checkBoxBase = new CheckBoxBase(20, this.a.D, null);
            this.r = checkBoxBase;
            checkBoxBase.h(eyb.Ql, eyb.t5, eyb.e7);
            this.r.d(10);
            this.r.k(true);
            this.r.i(bm.M(5.0f));
        }
        this.r.f(-1, z, false);
        h0();
    }

    public final void d0(String str) {
        CharSequence text;
        String str2;
        int i;
        Layout.Alignment alignment;
        du9 du9Var = this.a;
        du9Var.x.setTextSize(bm.M(hoa.S0));
        Layout a = a();
        if (a == null) {
            text = null;
        } else {
            text = a.getText();
        }
        if (!TextUtils.isEmpty(str) && (text instanceof Spanned) && text.length() > 0) {
            for (au9 au9Var : (au9[]) ((Spanned) text).getSpans(0, 1, au9.class)) {
                if (TLObject.hasFlag(au9Var.b, 16)) {
                    SpannableString spannableString = new SpannableString(str);
                    spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                    str2 = spannableString;
                    break;
                }
            }
        }
        str2 = str;
        int i2 = this.n;
        if (i2 <= 0) {
            boolean H = du9Var.H();
            Rect rect = this.b;
            if (H) {
                i = rect.right;
            } else {
                i = rect.left;
            }
            i2 = Math.max(i, bm.M(du9Var.M + 4));
        }
        int i3 = i2;
        TextPaint textPaint = du9Var.x;
        if (du9Var.H()) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        this.d = new StaticLayout(str2, textPaint, i3, alignment, 1.0f, 0.0f, false);
        this.f = bm.M(du9Var.M + 4);
        this.h = 0;
        for (int i4 = 0; i4 < this.d.getLineCount(); i4++) {
            this.f = Math.min(this.f, (int) this.d.getLineLeft(i4));
            this.h = Math.max(this.h, (int) this.d.getLineRight(i4));
        }
        h0();
    }

    @Override
    public final boolean e() {
        return this.N;
    }

    public void e0() {
        this.R = this.P;
        this.S = this.Q;
        this.U = this.T;
    }

    @Override
    public final View f() {
        return null;
    }

    public final void f0() {
        if (!p()) {
            return;
        }
        du9 du9Var = this.a;
        if (!mj7.s1(du9Var.a).E4()) {
            new st8(43, du9Var.D, du9Var.E.getContext()).show();
            return;
        }
        boolean z = !H();
        TLObject tLObject = this.H;
        if (tLObject instanceof TL_iv.PageListItem) {
            ((TL_iv.PageListItem) tLObject).checked = z;
        } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
            ((TL_iv.PageListOrderedItem) tLObject).checked = z;
        }
        View view = du9Var.Q;
        if (view != null) {
            this.r.a = view;
        }
        this.r.f(-1, z, true);
        View view2 = du9Var.Q;
        if (view2 != null) {
            view2.invalidate();
        }
        View view3 = du9Var.Q;
        if (view3 != null) {
            view3.performHapticFeedback(3, 2);
        }
        du9Var.F.c2(du9Var.E, new ic8((byte) 5, this, z));
    }

    @Override
    public final String g() {
        return this.M;
    }

    public final boolean g0(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs9.g0(android.view.MotionEvent):boolean");
    }

    public final void h0() {
        StaticLayout staticLayout = this.d;
        Rect rect = this.b;
        du9 du9Var = this.a;
        if (staticLayout != null) {
            if (a() != null && a().getLineCount() > 0 && this.d.getLineCount() > 0) {
                this.e = (a().getLineBaseline(0) + I()) - this.d.getLineBaseline(0);
            } else {
                this.e = (Math.min(bm.M(du9Var.M + 14), (J() - rect.top) - rect.bottom) - this.d.getHeight()) / 2.0f;
            }
        }
        if (this.r != null) {
            if (a() != null && a().getLineCount() > 0) {
                this.s = (a().getLineBaseline(0) + I()) - (bm.M(20.0f) * 0.7f);
                return;
            }
            this.s = (Math.min(bm.M(du9Var.M + 14), (J() - rect.top) - rect.bottom) - bm.M(20.0f)) / 2.0f;
        }
    }

    public final void o(View view) {
        View view2 = this.Y;
        if (view2 == view) {
            return;
        }
        if (view2 != null) {
            W();
            CheckBoxBase checkBoxBase = this.r;
            if (checkBoxBase != null) {
                checkBoxBase.l = false;
            }
            this.Y = null;
        }
        this.Y = view;
        CheckBoxBase checkBoxBase2 = this.r;
        if (checkBoxBase2 != null) {
            checkBoxBase2.a = view;
            checkBoxBase2.l = true;
        }
        U();
    }

    public final boolean p() {
        du9 du9Var;
        yd2 yd2Var;
        sd2 sd2Var;
        if (this.r != null && this.H != null && (yd2Var = (du9Var = this.a).E) != null && (sd2Var = du9Var.F) != null && sd2Var.H0(yd2Var)) {
            return true;
        }
        return false;
    }

    public void q(ArrayList arrayList) {
        arrayList.add(this);
    }

    public void r(Canvas canvas) {
        s(canvas, Integer.MIN_VALUE, 0.0f);
    }

    public final void s(Canvas canvas, int i, float f) {
        int i2;
        float f2;
        int i3;
        float O;
        float f3;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        du9 du9Var = this.a;
        boolean H = du9Var.H();
        TextPaint textPaint = du9Var.x;
        float M = (((du9Var.C + du9Var.T) - bm.M(14.0f)) - rect.right) - rect.left;
        if (this.d != null) {
            textPaint.setTextSize(bm.M(hoa.S0));
            if (du9Var.D()) {
                i3 = eyb.Qc;
            } else {
                i3 = eyb.Pc;
            }
            textPaint.setColor(eyb.u0(i3, du9Var.D));
            canvas.save();
            int i4 = 0;
            if (!this.x && !this.y) {
                float O2 = bm.O(5.0f);
                if (H) {
                    O = (this.n + M) - bm.O(0.5f);
                    f3 = O2 / 2.0f;
                } else {
                    O = (O2 / 2.0f) + bm.O(0.5f);
                    f3 = this.n;
                }
                canvas.drawCircle(O - f3, (this.e + this.d.getLineBaseline(0)) - (bm.M(hoa.S0) * 0.35f), O2 / 2.0f, textPaint);
            } else if (H) {
                float M2 = (bm.M(0.0f) + M) - this.f;
                if (this.r != null) {
                    i4 = bm.M(26.0f);
                }
                canvas.translate(M2 + i4, this.e);
                this.d.draw(canvas);
            } else {
                canvas.translate((bm.M(0.0f) - this.n) - this.f, this.e);
                this.d.draw(canvas);
            }
            canvas.restore();
        }
        if (this.r != null) {
            if (H) {
                i2 = (int) (M + bm.M(6.0f));
            } else {
                i2 = -bm.M(26.0f);
            }
            this.I.set(i2 - bm.M(6.0f), this.s - bm.M(6.0f), bm.M(6.0f) + bm.M(20.0f) + i2, this.s + bm.M(20.0f) + bm.M(6.0f));
            View view = du9Var.Q;
            if (view != null) {
                CheckBoxBase checkBoxBase = this.r;
                if (checkBoxBase.a == null) {
                    checkBoxBase.a = view;
                }
            }
            e61 e61Var = this.K;
            if (e61Var != null) {
                f2 = e61Var.a(0.1f);
            } else {
                f2 = 1.0f;
            }
            canvas.save();
            canvas.scale(f2, f2, bm.M(10.0f) + i2, this.s + bm.M(10.0f));
            this.r.e(i2, (int) this.s, bm.M(20.0f), bm.M(20.0f));
            this.r.a(canvas);
            canvas.restore();
        }
        if (i == Integer.MIN_VALUE) {
            X(canvas);
        } else {
            Y(canvas, i, f);
        }
        canvas.restore();
    }

    public boolean t(Canvas canvas, ColorFilter colorFilter) {
        cu9 cu9Var;
        xm xmVar;
        rwb[] M = M();
        if (M == null) {
            return false;
        }
        boolean z = false;
        for (rwb rwbVar : M) {
            if ((rwbVar instanceof cu9) && (xmVar = (cu9Var = (cu9) rwbVar).F) != null && !xmVar.a.isEmpty()) {
                canvas.save();
                canvas.translate(cu9Var.c, cu9Var.d - this.P);
                bn.drawAnimatedEmojis(canvas, cu9Var.b, cu9Var.F, 0.0f, cu9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                canvas.restore();
                z = true;
            }
        }
        return z;
    }

    public void u(Canvas canvas) {
        int i;
        hp7 hp7Var = this.L;
        if (hp7Var != null && hp7Var.h && hp7Var.d(this) >= 0) {
            if (hp7Var.i(this)) {
                float f = 0.0f;
                if (hp7Var.g(this)) {
                    if (hp7Var.g(this)) {
                        i = hp7Var.e;
                    } else {
                        i = -1;
                    }
                    if (hp7Var.g(this)) {
                        f = hp7Var.f;
                    }
                    s(canvas, i, f);
                    return;
                }
                float c = hp7Var.c(this);
                if (c <= 0.0f) {
                    return;
                }
                if (c < 1.0f) {
                    Rect rect = this.b;
                    int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, rect.left + this.c + rect.right, J(), (int) (c * 255.0f));
                    r(canvas);
                    canvas.restoreToCount(saveLayerAlpha);
                    return;
                }
            } else {
                return;
            }
        }
        r(canvas);
    }

    public boolean v(CharacterStyle characterStyle, int i, rs9 rs9Var) {
        cu9 cu9Var;
        rwb[] M = M();
        if (M != null) {
            for (rwb rwbVar : M) {
                if (rwbVar instanceof cu9) {
                    if (((cu9) rwbVar).o(characterStyle, rs9Var)) {
                        Rect rect = this.b;
                        rs9Var.e = rect.left - cu9Var.f;
                        rs9Var.f = i + rect.top;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean w() {
        if (K() >= L()) {
            return true;
        }
        return false;
    }

    public final void x(int i, Rect rect) {
        int i2;
        CheckBoxBase checkBoxBase = this.r;
        if (checkBoxBase != null && i == 0) {
            int i3 = this.b.left;
            float f = this.P;
            rect.set(i3, (int) f, this.c + i3, (int) (f + J()));
        } else {
            if (checkBoxBase == null) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            B(i - i2, rect);
        }
        du9 du9Var = this.a;
        int i4 = du9Var.C + du9Var.T;
        int min = Math.min(i4, Math.max(rect.left, -du9Var.S));
        rect.left = min;
        rect.right = Math.max(min, Math.min(rect.right, i4));
    }

    public final CharSequence y(int i) {
        int i2;
        CharSequence charSequence;
        StaticLayout staticLayout;
        CheckBoxBase checkBoxBase = this.r;
        if (checkBoxBase != null && i == 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.x && (staticLayout = this.d) != null) {
                charSequence = staticLayout.getText();
            } else {
                charSequence = null;
            }
            CharSequence z = z();
            if (!TextUtils.isEmpty(charSequence)) {
                spannableStringBuilder.append(charSequence).append(' ');
            }
            if (!TextUtils.isEmpty(z)) {
                spannableStringBuilder.append(z).append(", ");
            }
            l(spannableStringBuilder);
            if (spannableStringBuilder.length() > 0) {
                return spannableStringBuilder;
            }
            return ii6.M0(2131754899, null);
        }
        if (checkBoxBase == null) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        return F(i - i2);
    }

    public CharSequence z() {
        String M0;
        int i = this.F;
        String str = null;
        if (i == 0) {
            M0 = null;
        } else {
            M0 = ii6.M0(i, null);
        }
        int i2 = this.G;
        if (i2 != 0) {
            str = ii6.M0(i2, null);
        }
        if (TextUtils.isEmpty(M0)) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            return M0;
        }
        return TextUtils.concat(M0, ", ", str);
    }

    public void U() {
    }

    public void W() {
    }

    public void X(Canvas canvas) {
    }

    public void l(SpannableStringBuilder spannableStringBuilder) {
    }
}
