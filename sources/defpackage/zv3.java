package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class zv3 extends FrameLayout implements tue {
    public boolean H;
    public final wue a;
    public int b;
    public boolean c;
    public final yv3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final tm w;
    public int x;
    public final wo y;

    public zv3(Context context, String str, boolean z, boolean z2, int i, wue wueVar) {
        super(context);
        int i2;
        int i3;
        this.h = -1;
        this.w = new tm(this);
        wo woVar = new wo(false, true, true);
        this.y = woVar;
        woVar.n(0.2f, 160L, t43.h);
        woVar.w(pm.M(15.33f));
        woVar.b = 5;
        this.e = i;
        yv3 yv3Var = new yv3(this, context, wueVar, i, wueVar, z2);
        this.d = yv3Var;
        woVar.setCallback(yv3Var);
        yv3Var.setTextSize(1, 17.0f);
        bwe.D(yv3Var, ave.B6, wueVar);
        int i4 = ave.A6;
        bwe.X(yv3Var, i4, wueVar);
        yv3Var.setBackground(null);
        if (z) {
            yv3Var.setMaxLines(5);
            yv3Var.setSingleLine(false);
        } else {
            yv3Var.setMaxLines(1);
            yv3Var.setSingleLine(true);
        }
        int M = pm.M(21.0f);
        int M2 = pm.M(15.0f);
        if (i > 0) {
            i2 = 42;
        } else {
            i2 = 0;
        }
        yv3Var.setPadding(M, M2, pm.M(i2 + 21), pm.M(15.0f));
        yv3Var.setGravity((rf6.a0 ? 5 : 3) | 48);
        if (z) {
            i3 = 131072;
        } else {
            i3 = 0;
        }
        yv3Var.setInputType(i3 | 573441);
        yv3Var.setRawInputType((z ? 131072 : 0) | 573441);
        yv3Var.setHint(str);
        this.a = wueVar;
        int u0 = ave.u0(i4, wueVar);
        this.b = u0;
        yv3Var.setCursorColor(u0);
        yv3Var.setCursorSize(pm.M(19.0f));
        yv3Var.setCursorWidth(1.5f);
        yv3Var.addTextChangedListener(new tj(this, i, z));
        yv3Var.setOnFocusChangeListener(new mv3(this, (byte) 1));
        addView(yv3Var, g2i.e(-1, -1, 48));
        c();
    }

    public final void c() {
        int i;
        String valueOf;
        if (this.d == null) {
            return;
        }
        this.x = this.e - getText().length();
        if ((TextUtils.isEmpty(getText()) && !this.f) || ((this.n && (!this.s || this.r)) || ((i = this.h) != -1 && this.x > i))) {
            valueOf = "";
        } else {
            valueOf = String.valueOf(this.x);
        }
        this.y.t(valueOf, true, true);
    }

    public final void d(Runnable runnable) {
        yv3 yv3Var = this.d;
        yv3Var.setImeOptions(6);
        yv3Var.setOnEditorActionListener(new wx1(runnable, (byte) 2));
    }

    public CharSequence getText() {
        return this.d.getText();
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {getText()};
        tL_textWithEntities.entities = cw6.e0(zhf.w0).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.H) {
            if (rf6.a0) {
                M = 0.0f;
            } else {
                M = pm.M(22.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                i = pm.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ave.h0);
        }
    }

    public void setDivider(boolean z) {
        this.H = z;
        setWillNotDraw(!z);
    }

    public void setShowLimitOnFocus(boolean z) {
        this.n = z;
    }

    public void setShowLimitWhenEmpty(boolean z) {
        this.f = z;
        if (z) {
            c();
        }
    }

    public void setShowLimitWhenNear(int i) {
        this.h = i;
        c();
    }

    public void setText(TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.c = true;
        CharSequence i0 = z77.i0(tL_textWithEntities, false);
        yv3 yv3Var = this.d;
        yv3Var.setText(i0);
        yv3Var.setSelection(yv3Var.getText().length());
        this.c = false;
    }

    @Override
    public final void updateColors() {
        yv3 yv3Var = this.d;
        if (yv3Var != null) {
            try {
                int u0 = ave.u0(ave.A6, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    yv3Var.setCursorColor(u0);
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public void a(boolean z) {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }

    public void setText(CharSequence charSequence) {
        this.c = true;
        yv3 yv3Var = this.d;
        yv3Var.setText(charSequence);
        yv3Var.setSelection(yv3Var.getText().length());
        this.c = false;
    }
}
