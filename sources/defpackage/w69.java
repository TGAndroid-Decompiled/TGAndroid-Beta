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
public final class w69 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public ioa K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public u69 b;
    public jc6 c;
    public LinearLayout d;
    public cma[] e;
    public qvb[] f;
    public ywb h;
    public ywb n;
    public hva r;
    public nb9[] s;
    public int w;
    public r69 x;
    public String y;

    public w69() {
        super(null);
        this.e = new cma[3];
        this.f = new qvb[2];
        this.s = new nb9[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new s69(this, (byte) 0);
        this.K = new ioa(r69.i);
        this.J = true;
    }

    public final void a0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(w9d.l(editTextBoldCursor.getText().toString())) || w9d.f(this.a[4].getText().toString()) == null)) {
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
                    this.H.addUpdateListener(new h29(this, (byte) 3));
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
                        i = gyb.k6;
                    } else {
                        i = gyb.t6;
                    }
                    izb.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.G = z2;
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.D6));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.V6));
        hashSet.add(Integer.valueOf(gyb.b7));
        hashSet.add(Integer.valueOf(gyb.a7));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
    }

    public final void b0(int i, boolean z, mi7 mi7Var) {
        boolean z2;
        boolean z3;
        nb9[] nb9VarArr = this.s;
        qvb[] qvbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) f73.f).setDuration(250L);
                if (mi7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(mi7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                qvbVarArr[0].setVisibility(0);
                qvbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                qvbVarArr[0].setVisibility(8);
                qvbVarArr[1].setVisibility(0);
                qvbVarArr[1].setText(ki6.M0(2131743335, null) + "\n\n" + ki6.M0(2131743334, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                qvbVarArr[0].setVisibility(8);
                qvbVarArr[1].setVisibility(0);
                qvbVarArr[1].setText(ki6.M0(2131743330, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            nb9 nb9Var = nb9VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            nb9Var.a(z2, z);
            nb9 nb9Var2 = nb9VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            nb9Var2.a(z3, z);
            nb9 nb9Var3 = nb9VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            nb9Var3.a(z4, z);
            a0(z);
        }
    }

    public final void c0(Context context, String str) {
        r79 r79Var = new r79(context, ki6.M0(2131745082, null), str, ki6.M0(2131746146, null), true);
        r79Var.m1.setImageBitmap(oqb.e(bm.M(60.0f), bm.M(60.0f), bm.y2(null, 2131624171)));
        showDialog(r79Var);
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        qvb[] qvbVarArr = this.f;
        ioa ioaVar = this.K;
        cma[] cmaVarArr = this.e;
        nb9[] nb9VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ki6.M0(2131746246, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && ((ActionBarLayout) ir5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, ki6.M0(2131745586, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new jc6(context);
        ?? m7aVar = new m7a(context, this.c, this.resourceProvider, true);
        this.b = m7aVar;
        m7aVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        bm.x3(this.b, gyb.v0(null, gyb.m8, false));
        int i2 = -1;
        frameLayout.addView(this.b, l3f.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final w69 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                w69 w69Var = this.b;
                switch (b) {
                    case 0:
                        w69Var.b0(r69.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        r69 r69Var = w69Var.x;
                        if (r69Var != null) {
                            int i3 = r69Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = w69Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = w69Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = w69Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = w69Var.x.d;
                                        } else if (i4 == 3) {
                                            str = w69Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = w69Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                w69Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                w69Var.a[i4].setText(str);
                                            }
                                        } else {
                                            w69Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    w69Var.b0(i3, true, new mi7(w69Var, i3, (byte) 14));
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
            int f2 = r69.f(i3);
            nb9 nb9Var = new nb9(context, null);
            nb9VarArr[i3] = nb9Var;
            izb.R(nb9Var, gyb.K0(true), izb.M(gyb.X5), izb.M(gyb.c6), null);
            nb9VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                nb9 nb9Var2 = nb9VarArr[i3];
                String M0 = ki6.M0(2131743340, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                nb9Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                nb9 nb9Var3 = nb9VarArr[i3];
                String M02 = ki6.M0(2131743337, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                nb9Var3.c(M02, z2, true);
            } else {
                nb9 nb9Var4 = nb9VarArr[i3];
                String M03 = ki6.M0(2131743331, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                nb9Var4.c(M03, z, false);
            }
            this.c.addView(nb9VarArr[i3], l3f.o(-1, 50));
            nb9VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        cma cmaVar = new cma(context, (ss9) null);
        cmaVarArr[0] = cmaVar;
        this.c.addView(cmaVar, l3f.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(bm.M(1.0f));
        this.d.setOutlineProvider(null);
        int i4 = -1;
        this.c.addView(this.d, l3f.o(-1, -2));
        int i5 = 5;
        this.a = new EditTextBoldCursor[5];
        int i6 = 0;
        while (i6 < i5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, l3f.o(i4, 64));
            this.a[i6] = new EditTextBoldCursor(context);
            this.a[i6].setTag(Integer.valueOf(i6));
            this.a[i6].setTextSize(1, 16.0f);
            izb.A(this.a[i6], gyb.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i6];
            int i7 = gyb.A6;
            izb.X(editTextBoldCursor, i7, null);
            this.a[i6].setBackground(null);
            izb.v(this.a[i6], i7, null);
            this.a[i6].setCursorSize(bm.M(20.0f));
            this.a[i6].setCursorWidth(1.5f);
            this.a[i6].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i6];
            if (ki6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            izb.z(this.a[i6], gyb.F6, null);
            this.a[i6].setTransformHintToHeader(true);
            izb.F(this.a[i6], gyb.e6, gyb.f6, gyb.j7, null);
            if (i6 == 0) {
                this.a[i6].setInputType(524305);
                this.a[i6].addTextChangedListener(new v69(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i6 == 1) {
                    editTextBoldCursorArr[i6].setInputType(2);
                    this.a[i6].addTextChangedListener(new v69(this, (byte) 1));
                } else if (i6 == 3) {
                    editTextBoldCursorArr[i6].setInputType(129);
                    this.a[i6].setTypeface(Typeface.DEFAULT);
                    this.a[i6].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i6].setInputType(524289);
                }
            }
            if (i6 == 4) {
                this.a[i6].addTextChangedListener(new v69(this, (byte) 2));
            }
            this.a[i6].setImeOptions(268435461);
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 4) {
                                this.a[i6].setHintText(ki6.M0(2131743342, null));
                                this.a[i6].setText(ioaVar.a.f);
                            }
                        } else {
                            this.a[i6].setHintText(ki6.M0(2131743345, null));
                            this.a[i6].setText(ioaVar.a.e);
                        }
                    } else {
                        this.a[i6].setHintText(ki6.M0(2131743332, null));
                        this.a[i6].setText(ioaVar.a.d);
                    }
                } else {
                    this.a[i6].setHintText(ki6.M0(2131743344, null));
                    this.a[i6].setText(Integer.toString(ioaVar.a.c));
                }
            } else {
                this.a[i6].setHintText(ki6.M0(2131743349, null));
                this.a[i6].setText(ioaVar.a.b);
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
            frameLayout2.addView(editTextBoldCursor4, l3f.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i6].setOnEditorActionListener(new t6(this, (byte) 20));
            i6++;
            i5 = 5;
            i4 = -1;
        }
        for (int i8 = 0; i8 < 2; i8++) {
            qvb qvbVar = new qvb(context);
            qvbVarArr[i8] = qvbVar;
            if (i8 == 0) {
                qvbVar.setText(ki6.M0(2131743346, null));
            } else {
                qvbVar.setText(ki6.M0(2131743335, null) + "\n\n" + ki6.M0(2131743334, null));
                qvbVarArr[i8].setVisibility(8);
            }
            this.c.addView(qvbVarArr[i8], l3f.o(-1, -2));
        }
        ywb ywbVar = new ywb(this.fragmentView.getContext());
        this.n = ywbVar;
        zv9 K0 = gyb.K0(true);
        int i9 = gyb.X5;
        ezb M = izb.M(i9);
        int i10 = gyb.c6;
        ezb M2 = izb.M(i10);
        ywbVar.setBackground(K0);
        izb.j(ywbVar, K0, M, M2, null);
        this.n.b(ki6.M0(2131747076, null), false);
        TextView textView = this.n.getTextView();
        int i11 = gyb.k6;
        izb.X(textView, i11, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final w69 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                w69 w69Var = this.b;
                switch (b) {
                    case 0:
                        w69Var.b0(r69.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        r69 r69Var = w69Var.x;
                        if (r69Var != null) {
                            int i32 = r69Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = w69Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = w69Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = w69Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = w69Var.x.d;
                                        } else if (i42 == 3) {
                                            str = w69Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = w69Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                w69Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                w69Var.a[i42].setText(str);
                                            }
                                        } else {
                                            w69Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    w69Var.b0(i32, true, new mi7(w69Var, i32, (byte) 14));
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
        this.c.addView(this.n, 0, l3f.o(-1, -2));
        this.n.setVisibility(8);
        cma cmaVar2 = new cma(this.fragmentView.getContext(), (ss9) null);
        cmaVarArr[2] = cmaVar2;
        this.c.addView(cmaVar2, 1, l3f.o(-1, -2));
        cmaVarArr[2].setVisibility(8);
        ywb ywbVar2 = new ywb(context);
        this.h = ywbVar2;
        zv9 K02 = gyb.K0(true);
        ezb M3 = izb.M(i9);
        ezb M4 = izb.M(i10);
        ywbVar2.setBackground(K02);
        izb.j(ywbVar2, K02, M3, M4, null);
        this.h.b(ki6.M0(2131745093, null), false);
        izb.X(this.h.getTextView(), i11, null);
        this.c.addView(this.h, l3f.o(-1, -2));
        this.h.setOnClickListener(new ny8(this, context, (byte) 3));
        cma cmaVar3 = new cma(context, (ss9) null);
        cmaVarArr[1] = cmaVar3;
        this.c.addView(cmaVar3, l3f.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        a0(false);
        this.w = 0;
        b0(ioaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w69.d0():void");
    }

    public final void e0() {
        int v0;
        try {
            int i = 0;
            if (this.b != null && (v0 = gyb.v0(null, gyb.m8, false)) != this.N) {
                this.N = v0;
                bm.x3(this.b, v0);
            }
            if (this.a != null) {
                gyb.t0(gyb.B6);
                gyb.t0(gyb.A6);
                gyb.t0(gyb.F6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            izb.l(editTextBoldCursor, 34, gyb.B6, null);
                            izb.v(this.a[i], gyb.A6, null);
                            izb.z(this.a[i], gyb.F6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final m7a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.m8));
        arrayList.add(new kzb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new kzb(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.B6));
                arrayList.add(new kzb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.F6));
                i2++;
            }
        } else {
            arrayList.add(new kzb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.A6));
            arrayList.add(new kzb((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.B6));
        }
        arrayList.add(new kzb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.X5));
        int i3 = 0;
        while (true) {
            cma[] cmaVarArr = this.e;
            if (i3 >= cmaVarArr.length) {
                break;
            }
            cma cmaVar = cmaVarArr[i3];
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
        bm.Y2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        d0();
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
                    i = gyb.k6;
                } else {
                    i = gyb.t6;
                }
                izb.X(textView, i, null);
            }
            e0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            bm.H3(this.a[0]);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
