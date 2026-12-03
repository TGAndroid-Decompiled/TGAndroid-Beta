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
public final class y29 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public kka K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public w29 b;
    public m96 c;
    public LinearLayout d;
    public eia[] e;
    public frb[] f;
    public nsb h;
    public nsb n;
    public dra r;
    public r79[] s;
    public int w;
    public s29 x;
    public String y;

    public y29() {
        super(null);
        this.e = new eia[3];
        this.f = new frb[2];
        this.s = new r79[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new t29(this, (byte) 0);
        this.K = new kka(s29.i);
        this.J = true;
    }

    public final void Z(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(g5d.l(editTextBoldCursor.getText().toString())) || g5d.f(this.a[4].getText().toString()) == null)) {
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
                    this.H.addUpdateListener(new lt7(this, (byte) 26));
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
                        i = wtb.q6;
                    } else {
                        i = wtb.z6;
                    }
                    uub.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.G = z2;
            }
        }
    }

    public final void a0(int i, boolean z, mi7 mi7Var) {
        boolean z2;
        boolean z3;
        r79[] r79VarArr = this.s;
        frb[] frbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) j63.f).setDuration(250L);
                if (mi7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(mi7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                frbVarArr[0].setVisibility(0);
                frbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                frbVarArr[0].setVisibility(8);
                frbVarArr[1].setVisibility(0);
                frbVarArr[1].setText(of6.M0(2131743418, null) + "\n\n" + of6.M0(2131743417, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                frbVarArr[0].setVisibility(8);
                frbVarArr[1].setVisibility(0);
                frbVarArr[1].setText(of6.M0(2131743413, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            r79 r79Var = r79VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            r79Var.a(z2, z);
            r79 r79Var2 = r79VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            r79Var2.a(z3, z);
            r79 r79Var3 = r79VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            r79Var3.a(z4, z);
            Z(z);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.J6));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.h7));
        hashSet.add(Integer.valueOf(wtb.g7));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    public final void b0(Context context, String str) {
        t39 t39Var = new t39(context, of6.M0(2131745163, null), str, of6.M0(2131746218, null), true);
        t39Var.m1.setImageBitmap(cmb.e(ol.M(60.0f), ol.M(60.0f), ol.w2(null, 2131624170)));
        showDialog(t39Var);
    }

    public final void c0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y29.c0():void");
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        frb[] frbVarArr = this.f;
        kka kkaVar = this.K;
        eia[] eiaVarArr = this.e;
        r79[] r79VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(of6.M0(2131746318, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        qo5 qo5Var = this.parentLayout;
        if (qo5Var != null && ((ActionBarLayout) qo5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new at8(this, (byte) 5));
        this.r = this.simpleActionBar.B(1, of6.M0(2131745661, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new m96(context);
        ?? x3aVar = new x3a(context, this.c, this.resourceProvider, true);
        this.b = x3aVar;
        x3aVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        ol.v3(this.b, wtb.w0(null, wtb.s8, false));
        int i2 = -1;
        frameLayout.addView(this.b, sye.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final y29 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                y29 y29Var = this.b;
                switch (b) {
                    case 0:
                        y29Var.a0(s29.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        s29 s29Var = y29Var.x;
                        if (s29Var != null) {
                            int i3 = s29Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = y29Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = y29Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = y29Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = y29Var.x.d;
                                        } else if (i4 == 3) {
                                            str = y29Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = y29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                y29Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                y29Var.a[i4].setText(str);
                                            }
                                        } else {
                                            y29Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    y29Var.a0(i3, true, new mi7(y29Var, i3, (byte) 11));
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
            int f2 = s29.f(i3);
            r79 r79Var = new r79(context, null);
            r79VarArr[i3] = r79Var;
            uub.R(r79Var, wtb.L0(true), uub.M(wtb.d6), uub.M(wtb.i6), null);
            r79VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                r79 r79Var2 = r79VarArr[i3];
                String M0 = of6.M0(2131743423, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                r79Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                r79 r79Var3 = r79VarArr[i3];
                String M02 = of6.M0(2131743420, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r79Var3.c(M02, z2, true);
            } else {
                r79 r79Var4 = r79VarArr[i3];
                String M03 = of6.M0(2131743414, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                r79Var4.c(M03, z, false);
            }
            this.c.addView(r79VarArr[i3], sye.o(-1, 50));
            r79VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        eia eiaVar = new eia(context, (cn9) null);
        eiaVarArr[0] = eiaVar;
        this.c.addView(eiaVar, sye.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(ol.M(1.0f));
        this.d.setOutlineProvider(null);
        int i4 = -1;
        this.c.addView(this.d, sye.o(-1, -2));
        int i5 = 5;
        this.a = new EditTextBoldCursor[5];
        int i6 = 0;
        while (i6 < i5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, sye.o(i4, 64));
            this.a[i6] = new EditTextBoldCursor(context);
            this.a[i6].setTag(Integer.valueOf(i6));
            this.a[i6].setTextSize(1, 16.0f);
            uub.A(this.a[i6], wtb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i6];
            int i7 = wtb.G6;
            uub.X(editTextBoldCursor, i7, null);
            this.a[i6].setBackground(null);
            uub.v(this.a[i6], i7, null);
            this.a[i6].setCursorSize(ol.M(20.0f));
            this.a[i6].setCursorWidth(1.5f);
            this.a[i6].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i6];
            if (of6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            uub.z(this.a[i6], wtb.L6, null);
            this.a[i6].setTransformHintToHeader(true);
            uub.F(this.a[i6], wtb.k6, wtb.l6, wtb.p7, null);
            if (i6 == 0) {
                this.a[i6].setInputType(524305);
                this.a[i6].addTextChangedListener(new x29(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i6 == 1) {
                    editTextBoldCursorArr[i6].setInputType(2);
                    this.a[i6].addTextChangedListener(new x29(this, (byte) 1));
                } else if (i6 == 3) {
                    editTextBoldCursorArr[i6].setInputType(129);
                    this.a[i6].setTypeface(Typeface.DEFAULT);
                    this.a[i6].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i6].setInputType(524289);
                }
            }
            if (i6 == 4) {
                this.a[i6].addTextChangedListener(new x29(this, (byte) 2));
            }
            this.a[i6].setImeOptions(268435461);
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 4) {
                                this.a[i6].setHintText(of6.M0(2131743425, null));
                                this.a[i6].setText(kkaVar.a.f);
                            }
                        } else {
                            this.a[i6].setHintText(of6.M0(2131743428, null));
                            this.a[i6].setText(kkaVar.a.e);
                        }
                    } else {
                        this.a[i6].setHintText(of6.M0(2131743415, null));
                        this.a[i6].setText(kkaVar.a.d);
                    }
                } else {
                    this.a[i6].setHintText(of6.M0(2131743427, null));
                    this.a[i6].setText(Integer.toString(kkaVar.a.c));
                }
            } else {
                this.a[i6].setHintText(of6.M0(2131743432, null));
                this.a[i6].setText(kkaVar.a.b);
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
            frameLayout2.addView(editTextBoldCursor4, sye.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i6].setOnEditorActionListener(new j(this, (byte) 19));
            i6++;
            i5 = 5;
            i4 = -1;
        }
        for (int i8 = 0; i8 < 2; i8++) {
            frb frbVar = new frb(context);
            frbVarArr[i8] = frbVar;
            if (i8 == 0) {
                frbVar.setText(of6.M0(2131743429, null));
            } else {
                frbVar.setText(of6.M0(2131743418, null) + "\n\n" + of6.M0(2131743417, null));
                frbVarArr[i8].setVisibility(8);
            }
            this.c.addView(frbVarArr[i8], sye.o(-1, -2));
        }
        nsb nsbVar = new nsb(this.fragmentView.getContext());
        this.n = nsbVar;
        eg0 L0 = wtb.L0(true);
        int i9 = wtb.d6;
        qub M = uub.M(i9);
        int i10 = wtb.i6;
        qub M2 = uub.M(i10);
        nsbVar.setBackground(L0);
        uub.j(nsbVar, L0, M, M2, null);
        this.n.b(of6.M0(2131747148, null), false);
        TextView textView = this.n.getTextView();
        int i11 = wtb.q6;
        uub.X(textView, i11, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final y29 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                y29 y29Var = this.b;
                switch (b) {
                    case 0:
                        y29Var.a0(s29.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        s29 s29Var = y29Var.x;
                        if (s29Var != null) {
                            int i32 = s29Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = y29Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = y29Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = y29Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = y29Var.x.d;
                                        } else if (i42 == 3) {
                                            str = y29Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = y29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                y29Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                y29Var.a[i42].setText(str);
                                            }
                                        } else {
                                            y29Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    y29Var.a0(i32, true, new mi7(y29Var, i32, (byte) 11));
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
        this.c.addView(this.n, 0, sye.o(-1, -2));
        this.n.setVisibility(8);
        eia eiaVar2 = new eia(this.fragmentView.getContext(), (cn9) null);
        eiaVarArr[2] = eiaVar2;
        this.c.addView(eiaVar2, 1, sye.o(-1, -2));
        eiaVarArr[2].setVisibility(8);
        nsb nsbVar2 = new nsb(context);
        this.h = nsbVar2;
        eg0 L02 = wtb.L0(true);
        qub M3 = uub.M(i9);
        qub M4 = uub.M(i10);
        nsbVar2.setBackground(L02);
        uub.j(nsbVar2, L02, M3, M4, null);
        this.h.b(of6.M0(2131745174, null), false);
        uub.X(this.h.getTextView(), i11, null);
        this.c.addView(this.h, sye.o(-1, -2));
        this.h.setOnClickListener(new v29(this, context, (byte) 0));
        eia eiaVar3 = new eia(context, (cn9) null);
        eiaVarArr[1] = eiaVar3;
        this.c.addView(eiaVar3, sye.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Z(false);
        this.w = 0;
        a0(kkaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        c0();
        return this.fragmentView;
    }

    public final void d0() {
        int w0;
        try {
            int i = 0;
            if (this.b != null && (w0 = wtb.w0(null, wtb.s8, false)) != this.N) {
                this.N = w0;
                ol.v3(this.b, w0);
            }
            if (this.a != null) {
                wtb.u0(wtb.H6);
                wtb.u0(wtb.G6);
                wtb.u0(wtb.L6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            uub.l(editTextBoldCursor, 34, wtb.H6, null);
                            uub.v(this.a[i], wtb.G6, null);
                            uub.z(this.a[i], wtb.L6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final x3a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.s8));
        arrayList.add(new wub(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new wub(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.H6));
                arrayList.add(new wub(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.L6));
                i2++;
            }
        } else {
            arrayList.add(new wub((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G6));
            arrayList.add(new wub((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.H6));
        }
        arrayList.add(new wub((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        int i3 = 0;
        while (true) {
            eia[] eiaVarArr = this.e;
            if (i3 >= eiaVarArr.length) {
                break;
            }
            eia eiaVar = eiaVarArr[i3];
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
                    i = wtb.q6;
                } else {
                    i = wtb.z6;
                }
                uub.X(textView, i, null);
            }
            d0();
        } catch (Exception e) {
            ue4.g(e, true);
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
