package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class z29 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public lka K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public x29 b;
    public n96 c;
    public LinearLayout d;
    public fia[] e;
    public grb[] f;
    public osb h;
    public osb n;
    public era r;
    public s79[] s;
    public int w;
    public t29 x;
    public String y;

    public z29() {
        super(null);
        this.e = new fia[3];
        this.f = new grb[2];
        this.s = new s79[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new u29(this, (byte) 0);
        this.K = new lka(t29.i);
        this.J = true;
    }

    public final void Z(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(h5d.l(editTextBoldCursor.getText().toString())) || h5d.f(this.a[4].getText().toString()) == null)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.G != z2) {
                ValueAnimator valueAnimator = this.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                } else if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.H = ofFloat;
                    ofFloat.setDuration(200L);
                    this.H.addUpdateListener(new mt7(this, (byte) 26));
                }
                float f = 1.0f;
                if (z) {
                    float[] fArr = this.F;
                    fArr[0] = this.E;
                    if (!z2) {
                        f = 0.0f;
                    }
                    fArr[1] = f;
                    this.H.start();
                } else {
                    if (!z2) {
                        f = 0.0f;
                    }
                    this.E = f;
                    TextView textView = this.h.getTextView();
                    if (z2) {
                        i = xtb.q6;
                    } else {
                        i = xtb.z6;
                    }
                    vub.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.G = z2;
            }
        }
    }

    public final void a0(int i, boolean z, ni7 ni7Var) {
        boolean z2;
        boolean z3;
        s79[] s79VarArr = this.s;
        grb[] grbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) j63.f).setDuration(250L);
                if (ni7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(ni7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                grbVarArr[0].setVisibility(0);
                grbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                grbVarArr[0].setVisibility(8);
                grbVarArr[1].setVisibility(0);
                grbVarArr[1].setText(pf6.M0(2131743418, null) + "\n\n" + pf6.M0(2131743417, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                grbVarArr[0].setVisibility(8);
                grbVarArr[1].setVisibility(0);
                grbVarArr[1].setText(pf6.M0(2131743413, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            s79 s79Var = s79VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            s79Var.a(z2, z);
            s79 s79Var2 = s79VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            s79Var2.a(z3, z);
            s79 s79Var3 = s79VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            s79Var3.a(z4, z);
            Z(z);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.J6));
        hashSet.add(Integer.valueOf(xtb.B6));
        hashSet.add(Integer.valueOf(xtb.b7));
        hashSet.add(Integer.valueOf(xtb.h7));
        hashSet.add(Integer.valueOf(xtb.g7));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
    }

    public final void b0(Context context, String str) {
        u39 u39Var = new u39(context, pf6.M0(2131745163, null), str, pf6.M0(2131746218, null), true);
        u39Var.m1.setImageBitmap(dmb.e(ol.M(60.0f), ol.M(60.0f), ol.w2(null, 2131624170)));
        showDialog(u39Var);
    }

    public final void c0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z29.c0():void");
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        grb[] grbVarArr = this.f;
        lka lkaVar = this.K;
        fia[] fiaVarArr = this.e;
        s79[] s79VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(pf6.M0(2131746318, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        ro5 ro5Var = this.parentLayout;
        if (ro5Var != null && ((ActionBarLayout) ro5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 5));
        this.r = this.simpleActionBar.B(1, pf6.M0(2131745661, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new n96(context);
        ?? y3aVar = new y3a(context, this.c, this.resourceProvider, true);
        this.b = y3aVar;
        y3aVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        ol.v3(this.b, xtb.w0(null, xtb.s8, false));
        int i2 = -1;
        frameLayout.addView(this.b, tye.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final z29 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                z29 z29Var = this.b;
                switch (b) {
                    case 0:
                        z29Var.a0(t29.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        t29 t29Var = z29Var.x;
                        if (t29Var != null) {
                            int i3 = t29Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = z29Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = z29Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = z29Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = z29Var.x.d;
                                        } else if (i4 == 3) {
                                            str = z29Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = z29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                z29Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                z29Var.a[i4].setText(str);
                                            }
                                        } else {
                                            z29Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    z29Var.a0(i3, true, new ni7(z29Var, i3, (byte) 11));
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                        break;
                }
            }
        };
        int i3 = 0;
        while (i3 < 3) {
            int f2 = t29.f(i3);
            s79 s79Var = new s79(context, null);
            s79VarArr[i3] = s79Var;
            vub.R(s79Var, xtb.L0(true), vub.M(xtb.d6), vub.M(xtb.i6), null);
            s79VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                s79 s79Var2 = s79VarArr[i3];
                String M0 = pf6.M0(2131743423, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                s79Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                s79 s79Var3 = s79VarArr[i3];
                String M02 = pf6.M0(2131743420, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                s79Var3.c(M02, z2, true);
            } else {
                s79 s79Var4 = s79VarArr[i3];
                String M03 = pf6.M0(2131743414, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                s79Var4.c(M03, z, false);
            }
            this.c.addView(s79VarArr[i3], tye.o(-1, 50));
            s79VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        fia fiaVar = new fia(context, (dn9) null);
        fiaVarArr[0] = fiaVar;
        this.c.addView(fiaVar, tye.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(ol.M(1.0f));
        this.d.setOutlineProvider(null);
        int i4 = -1;
        this.c.addView(this.d, tye.o(-1, -2));
        int i5 = 5;
        this.a = new EditTextBoldCursor[5];
        int i6 = 0;
        while (i6 < i5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, tye.o(i4, 64));
            this.a[i6] = new EditTextBoldCursor(context);
            this.a[i6].setTag(Integer.valueOf(i6));
            this.a[i6].setTextSize(1, 16.0f);
            vub.A(this.a[i6], xtb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i6];
            int i7 = xtb.G6;
            vub.X(editTextBoldCursor, i7, null);
            this.a[i6].setBackground(null);
            vub.v(this.a[i6], i7, null);
            this.a[i6].setCursorSize(ol.M(20.0f));
            this.a[i6].setCursorWidth(1.5f);
            this.a[i6].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i6];
            if (pf6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            vub.z(this.a[i6], xtb.L6, null);
            this.a[i6].setTransformHintToHeader(true);
            vub.F(this.a[i6], xtb.k6, xtb.l6, xtb.p7, null);
            if (i6 == 0) {
                this.a[i6].setInputType(524305);
                this.a[i6].addTextChangedListener(new y29(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i6 == 1) {
                    editTextBoldCursorArr[i6].setInputType(2);
                    this.a[i6].addTextChangedListener(new y29(this, (byte) 1));
                } else if (i6 == 3) {
                    editTextBoldCursorArr[i6].setInputType(129);
                    this.a[i6].setTypeface(Typeface.DEFAULT);
                    this.a[i6].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i6].setInputType(524289);
                }
            }
            if (i6 == 4) {
                this.a[i6].addTextChangedListener(new y29(this, (byte) 2));
            }
            this.a[i6].setImeOptions(268435461);
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 4) {
                                this.a[i6].setHintText(pf6.M0(2131743425, null));
                                this.a[i6].setText(lkaVar.a.f);
                            }
                        } else {
                            this.a[i6].setHintText(pf6.M0(2131743428, null));
                            this.a[i6].setText(lkaVar.a.e);
                        }
                    } else {
                        this.a[i6].setHintText(pf6.M0(2131743415, null));
                        this.a[i6].setText(lkaVar.a.d);
                    }
                } else {
                    this.a[i6].setHintText(pf6.M0(2131743427, null));
                    this.a[i6].setText(Integer.toString(lkaVar.a.c));
                }
            } else {
                this.a[i6].setHintText(pf6.M0(2131743432, null));
                this.a[i6].setText(lkaVar.a.b);
            }
            EditTextBoldCursor editTextBoldCursor3 = this.a[i6];
            editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
            this.a[i6].setPadding(0, 0, 0, 0);
            EditTextBoldCursor editTextBoldCursor4 = this.a[i6];
            if (i6 == 0) {
                f = 12.0f;
            } else {
                f = 0.0f;
            }
            frameLayout2.addView(editTextBoldCursor4, tye.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i6].setOnEditorActionListener(new j(this, (byte) 19));
            i6++;
            i5 = 5;
            i4 = -1;
        }
        for (int i8 = 0; i8 < 2; i8++) {
            grb grbVar = new grb(context);
            grbVarArr[i8] = grbVar;
            if (i8 == 0) {
                grbVar.setText(pf6.M0(2131743429, null));
            } else {
                grbVar.setText(pf6.M0(2131743418, null) + "\n\n" + pf6.M0(2131743417, null));
                grbVarArr[i8].setVisibility(8);
            }
            this.c.addView(grbVarArr[i8], tye.o(-1, -2));
        }
        osb osbVar = new osb(this.fragmentView.getContext());
        this.n = osbVar;
        eg0 L0 = xtb.L0(true);
        int i9 = xtb.d6;
        rub M = vub.M(i9);
        int i10 = xtb.i6;
        rub M2 = vub.M(i10);
        osbVar.setBackground(L0);
        vub.j(osbVar, L0, M, M2, null);
        this.n.b(pf6.M0(2131747148, null), false);
        TextView textView = this.n.getTextView();
        int i11 = xtb.q6;
        vub.X(textView, i11, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final z29 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                z29 z29Var = this.b;
                switch (b) {
                    case 0:
                        z29Var.a0(t29.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        t29 t29Var = z29Var.x;
                        if (t29Var != null) {
                            int i32 = t29Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = z29Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = z29Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = z29Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = z29Var.x.d;
                                        } else if (i42 == 3) {
                                            str = z29Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = z29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                z29Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                z29Var.a[i42].setText(str);
                                            }
                                        } else {
                                            z29Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    z29Var.a0(i32, true, new ni7(z29Var, i32, (byte) 11));
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                        break;
                }
            }
        });
        this.c.addView(this.n, 0, tye.o(-1, -2));
        this.n.setVisibility(8);
        fia fiaVar2 = new fia(this.fragmentView.getContext(), (dn9) null);
        fiaVarArr[2] = fiaVar2;
        this.c.addView(fiaVar2, 1, tye.o(-1, -2));
        fiaVarArr[2].setVisibility(8);
        osb osbVar2 = new osb(context);
        this.h = osbVar2;
        eg0 L02 = xtb.L0(true);
        rub M3 = vub.M(i9);
        rub M4 = vub.M(i10);
        osbVar2.setBackground(L02);
        vub.j(osbVar2, L02, M3, M4, null);
        this.h.b(pf6.M0(2131745174, null), false);
        vub.X(this.h.getTextView(), i11, null);
        this.c.addView(this.h, tye.o(-1, -2));
        this.h.setOnClickListener(new w29(this, context, (byte) 0));
        fia fiaVar3 = new fia(context, (dn9) null);
        fiaVarArr[1] = fiaVar3;
        this.c.addView(fiaVar3, tye.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Z(false);
        this.w = 0;
        a0(lkaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        c0();
        return this.fragmentView;
    }

    public final void d0() {
        int w0;
        try {
            int i = 0;
            if (this.b != null && (w0 = xtb.w0(null, xtb.s8, false)) != this.N) {
                this.N = w0;
                ol.v3(this.b, w0);
            }
            if (this.a != null) {
                xtb.u0(xtb.H6);
                xtb.u0(xtb.G6);
                xtb.u0(xtb.L6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            vub.l(editTextBoldCursor, 34, xtb.H6, null);
                            vub.v(this.a[i], xtb.G6, null);
                            vub.z(this.a[i], xtb.L6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final y3a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xub(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.s8));
        arrayList.add(new xub(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new xub(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.H6));
                arrayList.add(new xub(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.L6));
                i2++;
            }
        } else {
            arrayList.add(new xub((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.G6));
            arrayList.add(new xub((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.H6));
        }
        arrayList.add(new xub((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.d6));
        int i3 = 0;
        while (true) {
            fia[] fiaVarArr = this.e;
            if (i3 >= fiaVarArr.length) {
                break;
            }
            fia fiaVar = fiaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.I.removePrimaryClipChangedListener(this.M);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ol.W2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        c0();
    }

    @Override
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        int i;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.H) == null || !valueAnimator.isRunning())) {
                TextView textView = this.h.getTextView();
                if (this.G) {
                    i = xtb.q6;
                } else {
                    i = xtb.z6;
                }
                vub.X(textView, i, null);
            }
            d0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            ol.F3(this.a[0]);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
