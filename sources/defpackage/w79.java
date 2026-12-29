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
public final class w79 extends e {
    public float H;
    public float[] I;
    public boolean J;
    public ValueAnimator K;
    public ClipboardManager L;
    public final boolean M;
    public zoa N;
    public boolean O;
    public ClipboardManager.OnPrimaryClipChangedListener P;
    public int Q;
    public EditTextBoldCursor[] a;
    public u79 b;
    public qc6 c;
    public LinearLayout d;
    public tma[] e;
    public fje[] f;
    public nke h;
    public nke n;
    public jva r;
    public pc9[] s;
    public int w;
    public r79 x;
    public String y;

    public w79() {
        super(null);
        this.e = new tma[3];
        this.f = new fje[2];
        this.s = new pc9[3];
        this.H = 1.0f;
        this.I = new float[2];
        this.J = true;
        this.P = new s79(this, (byte) 0);
        this.N = new zoa(r79.i);
        this.M = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.D6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.b7));
        hashSet.add(Integer.valueOf(yle.a7));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        fje[] fjeVarArr = this.f;
        zoa zoaVar = this.N;
        tma[] tmaVarArr = this.e;
        pc9[] pc9VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(fj6.M0(2131746135, null));
        this.simpleActionBar.setBackButtonImage(2131231249);
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 8));
        this.r = this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new qc6(context);
        ?? m8aVar = new m8a(context, this.c, this.resourceProvider, true);
        this.b = m8aVar;
        m8aVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        nm.z3(this.b, yle.v0(null, yle.m8, false));
        int i2 = -1;
        frameLayout.addView(this.b, euh.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final w79 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                w79 w79Var = this.b;
                switch (b) {
                    case 0:
                        w79Var.i0(r79.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        r79 r79Var = w79Var.x;
                        if (r79Var != null) {
                            int i3 = r79Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = w79Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = w79Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = w79Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = w79Var.x.d;
                                        } else if (i4 == 3) {
                                            str = w79Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = w79Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                w79Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                w79Var.a[i4].setText(str);
                                            }
                                        } else {
                                            w79Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    w79Var.i0(i3, true, new yl7(w79Var, i3, (byte) 14));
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
            int f2 = r79.f(i3);
            pc9 pc9Var = new pc9(context, null);
            pc9VarArr[i3] = pc9Var;
            ane.R(pc9Var, yle.L0(true), ane.M(yle.X5), ane.M(yle.c6), null);
            pc9VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                pc9 pc9Var2 = pc9VarArr[i3];
                String M0 = fj6.M0(2131743197, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                pc9Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                pc9 pc9Var3 = pc9VarArr[i3];
                String M02 = fj6.M0(2131743194, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                pc9Var3.c(M02, z2, true);
            } else {
                pc9 pc9Var4 = pc9VarArr[i3];
                String M03 = fj6.M0(2131743188, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                pc9Var4.c(M03, z, false);
            }
            this.c.addView(pc9VarArr[i3], euh.o(-1, 50));
            pc9VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        tma tmaVar = new tma(context, (y69) null);
        tmaVarArr[0] = tmaVar;
        this.c.addView(tmaVar, euh.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(nm.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, euh.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i4 = 0;
        for (int i5 = 5; i4 < i5; i5 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, euh.o(-1, 64));
            this.a[i4] = new EditTextBoldCursor(context);
            this.a[i4].setTag(Integer.valueOf(i4));
            this.a[i4].setTextSize(1, 16.0f);
            ane.A(this.a[i4], yle.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i4];
            int i6 = yle.A6;
            ane.X(editTextBoldCursor, i6, null);
            this.a[i4].setBackground(null);
            ane.v(this.a[i4], i6, null);
            this.a[i4].setCursorSize(nm.M(20.0f));
            this.a[i4].setCursorWidth(1.5f);
            this.a[i4].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i4];
            if (fj6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            ane.z(this.a[i4], yle.F6, null);
            this.a[i4].setTransformHintToHeader(true);
            ane.F(this.a[i4], yle.e6, yle.f6, yle.j7, null);
            if (i4 == 0) {
                this.a[i4].setInputType(524305);
                this.a[i4].addTextChangedListener(new v79(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i4 == 1) {
                    editTextBoldCursorArr[i4].setInputType(2);
                    this.a[i4].addTextChangedListener(new v79(this, (byte) 1));
                } else if (i4 == 3) {
                    editTextBoldCursorArr[i4].setInputType(129);
                    this.a[i4].setTypeface(Typeface.DEFAULT);
                    this.a[i4].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i4].setInputType(524289);
                }
            }
            if (i4 == 4) {
                this.a[i4].addTextChangedListener(new v79(this, (byte) 2));
            }
            this.a[i4].setImeOptions(268435461);
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 4) {
                                this.a[i4].setHintText(fj6.M0(2131743199, null));
                                this.a[i4].setText(zoaVar.a.f);
                            }
                        } else {
                            this.a[i4].setHintText(fj6.M0(2131743202, null));
                            this.a[i4].setText(zoaVar.a.e);
                        }
                    } else {
                        this.a[i4].setHintText(fj6.M0(2131743189, null));
                        this.a[i4].setText(zoaVar.a.d);
                    }
                } else {
                    this.a[i4].setHintText(fj6.M0(2131743201, null));
                    this.a[i4].setText(Integer.toString(zoaVar.a.c));
                }
            } else {
                this.a[i4].setHintText(fj6.M0(2131743206, null));
                this.a[i4].setText(zoaVar.a.b);
            }
            EditTextBoldCursor editTextBoldCursor3 = this.a[i4];
            editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
            this.a[i4].setPadding(0, 0, 0, 0);
            EditTextBoldCursor editTextBoldCursor4 = this.a[i4];
            if (i4 == 0) {
                f = 12.0f;
            } else {
                f = 0.0f;
            }
            frameLayout2.addView(editTextBoldCursor4, euh.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i4].setOnEditorActionListener(new s6(this, (byte) 21));
            i4++;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            fje fjeVar = new fje(context);
            fjeVarArr[i7] = fjeVar;
            if (i7 == 0) {
                fjeVar.setText(fj6.M0(2131743203, null));
            } else {
                fjeVar.setText(fj6.M0(2131743192, null) + "\n\n" + fj6.M0(2131743191, null));
                fjeVarArr[i7].setVisibility(8);
            }
            this.c.addView(fjeVarArr[i7], euh.o(-1, -2));
        }
        nke nkeVar = new nke(this.fragmentView.getContext());
        this.n = nkeVar;
        qw9 L0 = yle.L0(true);
        int i8 = yle.X5;
        wme M = ane.M(i8);
        int i9 = yle.c6;
        wme M2 = ane.M(i9);
        nkeVar.setBackground(L0);
        ane.j(nkeVar, L0, M, M2, null);
        this.n.b(fj6.M0(2131746966, null), false);
        TextView textView = this.n.getTextView();
        int i10 = yle.k6;
        ane.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final w79 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                w79 w79Var = this.b;
                switch (b) {
                    case 0:
                        w79Var.i0(r79.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        r79 r79Var = w79Var.x;
                        if (r79Var != null) {
                            int i32 = r79Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = w79Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = w79Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = w79Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = w79Var.x.d;
                                        } else if (i42 == 3) {
                                            str = w79Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = w79Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                w79Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                w79Var.a[i42].setText(str);
                                            }
                                        } else {
                                            w79Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    w79Var.i0(i32, true, new yl7(w79Var, i32, (byte) 14));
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
        this.c.addView(this.n, 0, euh.o(-1, -2));
        this.n.setVisibility(8);
        tma tmaVar2 = new tma(this.fragmentView.getContext(), (y69) null);
        tmaVarArr[2] = tmaVar2;
        this.c.addView(tmaVar2, 1, euh.o(-1, -2));
        tmaVarArr[2].setVisibility(8);
        nke nkeVar2 = new nke(context);
        this.h = nkeVar2;
        qw9 L02 = yle.L0(true);
        wme M3 = ane.M(i8);
        wme M4 = ane.M(i9);
        nkeVar2.setBackground(L02);
        ane.j(nkeVar2, L02, M3, M4, null);
        this.h.b(fj6.M0(2131744982, null), false);
        ane.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, euh.o(-1, -2));
        this.h.setOnClickListener(new rz8(this, context, (byte) 3));
        tma tmaVar3 = new tma(context, (y69) null);
        tmaVarArr[1] = tmaVar3;
        this.c.addView(tmaVar3, euh.o(-1, -2));
        this.L = (ClipboardManager) context.getSystemService("clipboard");
        this.J = true;
        this.H = 1.0f;
        h0(false);
        this.w = 0;
        i0(zoaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        k0();
        return this.fragmentView;
    }

    @Override
    public final m8a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.m8));
        arrayList.add(new cne(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new cne(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.B6));
                arrayList.add(new cne(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.F6));
                i2++;
            }
        } else {
            arrayList.add(new cne((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A6));
            arrayList.add(new cne((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.B6));
        }
        arrayList.add(new cne((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        int i3 = 0;
        while (true) {
            tma[] tmaVarArr = this.e;
            if (i3 >= tmaVarArr.length) {
                break;
            }
            tma tmaVar = tmaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    public final void h0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.A(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(d0g.l(editTextBoldCursor.getText().toString())) || d0g.f(this.a[4].getText().toString()) == null)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.J != z2) {
                ValueAnimator valueAnimator = this.K;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                } else if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.K = ofFloat;
                    ofFloat.setDuration(200L);
                    this.K.addUpdateListener(new h09(this, (byte) 6));
                }
                float f = 1.0f;
                if (z) {
                    float[] fArr = this.I;
                    fArr[0] = this.H;
                    if (!z2) {
                        f = 0.0f;
                    }
                    fArr[1] = f;
                    this.K.start();
                } else {
                    if (!z2) {
                        f = 0.0f;
                    }
                    this.H = f;
                    TextView textView = this.h.getTextView();
                    if (z2) {
                        i = yle.k6;
                    } else {
                        i = yle.t6;
                    }
                    ane.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.J = z2;
            }
        }
    }

    public final void i0(int i, boolean z, yl7 yl7Var) {
        boolean z2;
        boolean z3;
        pc9[] pc9VarArr = this.s;
        fje[] fjeVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) i63.f).setDuration(250L);
                if (yl7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(yl7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                fjeVarArr[0].setVisibility(0);
                fjeVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                fjeVarArr[0].setVisibility(8);
                fjeVarArr[1].setVisibility(0);
                fjeVarArr[1].setText(fj6.M0(2131743192, null) + "\n\n" + fj6.M0(2131743191, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                fjeVarArr[0].setVisibility(8);
                fjeVarArr[1].setVisibility(0);
                fjeVarArr[1].setText(fj6.M0(2131743187, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            pc9 pc9Var = pc9VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            pc9Var.a(z2, z);
            pc9 pc9Var2 = pc9VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            pc9Var2.a(z3, z);
            pc9 pc9Var3 = pc9VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            pc9Var3.a(z4, z);
            h0(z);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(Context context, String str) {
        s89 s89Var = new s89(context, fj6.M0(2131744971, null), str, fj6.M0(2131746035, null), true);
        s89Var.p1.setImageBitmap(uqb.e(nm.M(60.0f), nm.M(60.0f), nm.z2(null, 2131624188)));
        showDialog(s89Var);
    }

    public final void k0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w79.k0():void");
    }

    public final void l0() {
        int v0;
        try {
            int i = 0;
            if (this.b != null && (v0 = yle.v0(null, yle.m8, false)) != this.Q) {
                this.Q = v0;
                nm.z3(this.b, v0);
            }
            if (this.a != null) {
                yle.t0(yle.B6);
                yle.t0(yle.A6);
                yle.t0(yle.F6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            ane.l(editTextBoldCursor, 34, yle.B6, null);
                            ane.v(this.a[i], yle.A6, null);
                            ane.z(this.a[i], yle.F6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.L.removePrimaryClipChangedListener(this.P);
    }

    @Override
    public final void onResume() {
        super.onResume();
        nm.a3(getParentActivity(), this.classGuid);
        this.L.addPrimaryClipChangedListener(this.P);
        k0();
    }

    @Override
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        int i;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.K) == null || !valueAnimator.isRunning())) {
                TextView textView = this.h.getTextView();
                if (this.J) {
                    i = yle.k6;
                } else {
                    i = yle.t6;
                }
                ane.X(textView, i, null);
            }
            l0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.M) {
            this.a[0].requestFocus();
            nm.J3(this.a[0]);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
