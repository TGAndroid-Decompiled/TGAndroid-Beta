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
public final class z59 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public ana K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public x59 b;
    public jb6 c;
    public LinearLayout d;
    public ska[] e;
    public wtb[] f;
    public evb h;
    public evb n;
    public aua r;
    public pa9[] s;
    public int w;
    public u59 x;
    public String y;

    public z59() {
        super(null);
        this.e = new ska[3];
        this.f = new wtb[2];
        this.s = new pa9[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new v59(this, (byte) 0);
        this.K = new ana(u59.i);
        this.J = true;
    }

    public final void Z(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(x7d.l(editTextBoldCursor.getText().toString())) || x7d.f(this.a[4].getText().toString()) == null)) {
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
                    this.H.addUpdateListener(new f09(this, (byte) 4));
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
                        i = nwb.q6;
                    } else {
                        i = nwb.z6;
                    }
                    lxb.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.G = z2;
            }
        }
    }

    public final void a0(int i, boolean z, xh7 xh7Var) {
        boolean z2;
        boolean z3;
        pa9[] pa9VarArr = this.s;
        wtb[] wtbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) t63.f).setDuration(250L);
                if (xh7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(xh7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                wtbVarArr[0].setVisibility(0);
                wtbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                wtbVarArr[0].setVisibility(8);
                wtbVarArr[1].setVisibility(0);
                wtbVarArr[1].setText(kh6.M0(2131743365, null) + "\n\n" + kh6.M0(2131743364, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                wtbVarArr[0].setVisibility(8);
                wtbVarArr[1].setVisibility(0);
                wtbVarArr[1].setText(kh6.M0(2131743360, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            pa9 pa9Var = pa9VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            pa9Var.a(z2, z);
            pa9 pa9Var2 = pa9VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            pa9Var2.a(z3, z);
            pa9 pa9Var3 = pa9VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            pa9Var3.a(z4, z);
            Z(z);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.J6));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.h7));
        hashSet.add(Integer.valueOf(nwb.g7));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    public final void b0(Context context, String str) {
        u69 u69Var = new u69(context, kh6.M0(2131745112, null), str, kh6.M0(2131746170, null), true);
        u69Var.m1.setImageBitmap(uob.e(bm.M(60.0f), bm.M(60.0f), bm.y2(null, 2131624171)));
        showDialog(u69Var);
    }

    public final void c0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z59.c0():void");
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        wtb[] wtbVarArr = this.f;
        ana anaVar = this.K;
        ska[] skaVarArr = this.e;
        pa9[] pa9VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(kh6.M0(2131746270, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, kh6.M0(2131745610, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new jb6(context);
        ?? k6aVar = new k6a(context, this.c, this.resourceProvider, true);
        this.b = k6aVar;
        k6aVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        bm.x3(this.b, nwb.x0(null, nwb.s8, false));
        int i2 = -1;
        frameLayout.addView(this.b, k1f.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final z59 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                z59 z59Var = this.b;
                switch (b) {
                    case 0:
                        z59Var.a0(u59.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        u59 u59Var = z59Var.x;
                        if (u59Var != null) {
                            int i3 = u59Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = z59Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = z59Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = z59Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = z59Var.x.d;
                                        } else if (i4 == 3) {
                                            str = z59Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = z59Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                z59Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                z59Var.a[i4].setText(str);
                                            }
                                        } else {
                                            z59Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    z59Var.a0(i3, true, new xh7(z59Var, i3, (byte) 14));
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
            int f2 = u59.f(i3);
            pa9 pa9Var = new pa9(context, null);
            pa9VarArr[i3] = pa9Var;
            lxb.R(pa9Var, nwb.M0(true), lxb.M(nwb.d6), lxb.M(nwb.i6), null);
            pa9VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                pa9 pa9Var2 = pa9VarArr[i3];
                String M0 = kh6.M0(2131743370, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                pa9Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                pa9 pa9Var3 = pa9VarArr[i3];
                String M02 = kh6.M0(2131743367, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                pa9Var3.c(M02, z2, true);
            } else {
                pa9 pa9Var4 = pa9VarArr[i3];
                String M03 = kh6.M0(2131743361, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                pa9Var4.c(M03, z, false);
            }
            this.c.addView(pa9VarArr[i3], k1f.o(-1, 50));
            pa9VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        ska skaVar = new ska(context, (op9) null);
        skaVarArr[0] = skaVar;
        this.c.addView(skaVar, k1f.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(bm.M(1.0f));
        this.d.setOutlineProvider(null);
        int i4 = -1;
        this.c.addView(this.d, k1f.o(-1, -2));
        int i5 = 5;
        this.a = new EditTextBoldCursor[5];
        int i6 = 0;
        while (i6 < i5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, k1f.o(i4, 64));
            this.a[i6] = new EditTextBoldCursor(context);
            this.a[i6].setTag(Integer.valueOf(i6));
            this.a[i6].setTextSize(1, 16.0f);
            lxb.A(this.a[i6], nwb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i6];
            int i7 = nwb.G6;
            lxb.X(editTextBoldCursor, i7, null);
            this.a[i6].setBackground(null);
            lxb.v(this.a[i6], i7, null);
            this.a[i6].setCursorSize(bm.M(20.0f));
            this.a[i6].setCursorWidth(1.5f);
            this.a[i6].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i6];
            if (kh6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            lxb.z(this.a[i6], nwb.L6, null);
            this.a[i6].setTransformHintToHeader(true);
            lxb.F(this.a[i6], nwb.k6, nwb.l6, nwb.p7, null);
            if (i6 == 0) {
                this.a[i6].setInputType(524305);
                this.a[i6].addTextChangedListener(new y59(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i6 == 1) {
                    editTextBoldCursorArr[i6].setInputType(2);
                    this.a[i6].addTextChangedListener(new y59(this, (byte) 1));
                } else if (i6 == 3) {
                    editTextBoldCursorArr[i6].setInputType(129);
                    this.a[i6].setTypeface(Typeface.DEFAULT);
                    this.a[i6].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i6].setInputType(524289);
                }
            }
            if (i6 == 4) {
                this.a[i6].addTextChangedListener(new y59(this, (byte) 2));
            }
            this.a[i6].setImeOptions(268435461);
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 4) {
                                this.a[i6].setHintText(kh6.M0(2131743372, null));
                                this.a[i6].setText(anaVar.a.f);
                            }
                        } else {
                            this.a[i6].setHintText(kh6.M0(2131743375, null));
                            this.a[i6].setText(anaVar.a.e);
                        }
                    } else {
                        this.a[i6].setHintText(kh6.M0(2131743362, null));
                        this.a[i6].setText(anaVar.a.d);
                    }
                } else {
                    this.a[i6].setHintText(kh6.M0(2131743374, null));
                    this.a[i6].setText(Integer.toString(anaVar.a.c));
                }
            } else {
                this.a[i6].setHintText(kh6.M0(2131743379, null));
                this.a[i6].setText(anaVar.a.b);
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
            frameLayout2.addView(editTextBoldCursor4, k1f.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i6].setOnEditorActionListener(new t6(this, (byte) 19));
            i6++;
            i5 = 5;
            i4 = -1;
        }
        for (int i8 = 0; i8 < 2; i8++) {
            wtb wtbVar = new wtb(context);
            wtbVarArr[i8] = wtbVar;
            if (i8 == 0) {
                wtbVar.setText(kh6.M0(2131743376, null));
            } else {
                wtbVar.setText(kh6.M0(2131743365, null) + "\n\n" + kh6.M0(2131743364, null));
                wtbVarArr[i8].setVisibility(8);
            }
            this.c.addView(wtbVarArr[i8], k1f.o(-1, -2));
        }
        evb evbVar = new evb(this.fragmentView.getContext());
        this.n = evbVar;
        pg0 M04 = nwb.M0(true);
        int i9 = nwb.d6;
        hxb M = lxb.M(i9);
        int i10 = nwb.i6;
        hxb M2 = lxb.M(i10);
        evbVar.setBackground(M04);
        lxb.j(evbVar, M04, M, M2, null);
        this.n.b(kh6.M0(2131747100, null), false);
        TextView textView = this.n.getTextView();
        int i11 = nwb.q6;
        lxb.X(textView, i11, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final z59 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                z59 z59Var = this.b;
                switch (b) {
                    case 0:
                        z59Var.a0(u59.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        u59 u59Var = z59Var.x;
                        if (u59Var != null) {
                            int i32 = u59Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = z59Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = z59Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = z59Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = z59Var.x.d;
                                        } else if (i42 == 3) {
                                            str = z59Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = z59Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                z59Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                z59Var.a[i42].setText(str);
                                            }
                                        } else {
                                            z59Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    z59Var.a0(i32, true, new xh7(z59Var, i32, (byte) 14));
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
        this.c.addView(this.n, 0, k1f.o(-1, -2));
        this.n.setVisibility(8);
        ska skaVar2 = new ska(this.fragmentView.getContext(), (op9) null);
        skaVarArr[2] = skaVar2;
        this.c.addView(skaVar2, 1, k1f.o(-1, -2));
        skaVarArr[2].setVisibility(8);
        evb evbVar2 = new evb(context);
        this.h = evbVar2;
        pg0 M05 = nwb.M0(true);
        hxb M3 = lxb.M(i9);
        hxb M4 = lxb.M(i10);
        evbVar2.setBackground(M05);
        lxb.j(evbVar2, M05, M3, M4, null);
        this.h.b(kh6.M0(2131745123, null), false);
        lxb.X(this.h.getTextView(), i11, null);
        this.c.addView(this.h, k1f.o(-1, -2));
        this.h.setOnClickListener(new px8(this, context, (byte) 3));
        ska skaVar3 = new ska(context, (op9) null);
        skaVarArr[1] = skaVar3;
        this.c.addView(skaVar3, k1f.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Z(false);
        this.w = 0;
        a0(anaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        c0();
        return this.fragmentView;
    }

    public final void d0() {
        int x0;
        try {
            int i = 0;
            if (this.b != null && (x0 = nwb.x0(null, nwb.s8, false)) != this.N) {
                this.N = x0;
                bm.x3(this.b, x0);
            }
            if (this.a != null) {
                nwb.v0(nwb.H6);
                nwb.v0(nwb.G6);
                nwb.v0(nwb.L6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            lxb.l(editTextBoldCursor, 34, nwb.H6, null);
                            lxb.v(this.a[i], nwb.G6, null);
                            lxb.z(this.a[i], nwb.L6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final k6a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.s8));
        arrayList.add(new nxb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new nxb(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.H6));
                arrayList.add(new nxb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.L6));
                i2++;
            }
        } else {
            arrayList.add(new nxb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.G6));
            arrayList.add(new nxb((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.H6));
        }
        arrayList.add(new nxb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        int i3 = 0;
        while (true) {
            ska[] skaVarArr = this.e;
            if (i3 >= skaVarArr.length) {
                break;
            }
            ska skaVar = skaVarArr[i3];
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
                    i = nwb.q6;
                } else {
                    i = nwb.z6;
                }
                lxb.X(textView, i, null);
            }
            d0();
        } catch (Exception e) {
            mf4.g(e, true);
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
